#!/usr/bin/env python3
"""Compute SemVer from Conventional Commits since the most recent v* tag."""
import os
import re
import subprocess
import sys
import xml.etree.ElementTree as ET

try:
    last_tag = subprocess.check_output(
        ["git", "describe", "--tags", "--match", "v[0-9]*", "--abbrev=0"],
        text=True, stderr=subprocess.DEVNULL,
    ).strip()
except subprocess.CalledProcessError:
    last_tag = ""

commit_range = f"{last_tag}..HEAD" if last_tag else "HEAD"
messages = subprocess.check_output(
    ["git", "log", "--format=%s%n%b%x00", commit_range], text=True
).split("\0")
messages = [message.strip() for message in messages if message.strip()]

breaking = any(re.search(r"^[a-z]+(?:\([^\n)]*\))?!:", msg, re.M) or
               re.search(r"^BREAKING CHANGE:", msg, re.M) for msg in messages)
features = any(re.match(r"^feat(?:\([^)]*\))?:", msg) for msg in messages)

root = ET.parse("pom.xml")
ns = {"m": "http://maven.apache.org/POM/4.0.0"}
revision_node = root.find("m:properties/m:revision", ns)
revision = revision_node.text.strip() if revision_node is not None else root.findtext("m:version", namespaces=ns)
if not revision:
    raise SystemExit("<revision> não encontrado no POM raiz")
base = revision.removesuffix("-SNAPSHOT")
match = re.fullmatch(r"(\d+)\.(\d+)\.(\d+)", base)
if not match:
    raise SystemExit(f"Versão base inválida: {revision}")
major, minor, patch = map(int, match.groups())
if breaking:
    major, minor, patch = major + 1, 0, 0
elif features:
    minor, patch = minor + 1, 0
else:
    patch += 1
new_version = f"{major}.{minor}.{patch}"
if revision_node is None:
    properties = root.find("m:properties", ns)
    if properties is None:
        properties = ET.SubElement(root, "{http://maven.apache.org/POM/4.0.0}properties")
    revision_node = ET.SubElement(properties, "{http://maven.apache.org/POM/4.0.0}revision")
revision_node.text = new_version + "-SNAPSHOT"
root.write("pom.xml", encoding="UTF-8", xml_declaration=True)
print(f"{base} -> {new_version}-SNAPSHOT")
if messages:
    open(os.environ.get("GITHUB_OUTPUT", "/dev/null"), "a").write(f"version={new_version}\n")
