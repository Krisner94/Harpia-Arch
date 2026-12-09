package io.github.krisner94.harpia.vault;

import io.github.krisner94.harpia.config.HarpiaConfigSource;
import io.github.krisner94.harpia.config.HarpiaConfigSourceContext;
import io.github.krisner94.harpia.config.HarpiaConfigSourceProvider;

import java.util.ServiceLoader;

/**
 * Registra o {@link VaultConfigSource} quando o Vault est\u00e1 habilitado, escolhendo o
 * {@link SecretResolver} pelo provedor configurado em {@code harpia.vault.provider}.
 *
 * <p>Ativação (qualquer uma):</p>
 * <ul>
 *   <li>{@code harpia.vault.enabled=true};</li>
 *   <li>perfil {@code local} ativo (conveniência para desenvolvimento).</li>
 * </ul>
 *
 * <p>Configuração genérica:</p>
 * <ul>
 *   <li>{@code harpia.vault.provider} — provedor (padrão: {@code oci});</li>
 *   <li>{@code harpia.vault.secret-prefix} — prefixo do nome dos secrets (padrão: {@code quarkus.application.name});</li>
 * </ul>
 */
public class VaultConfigSourceFactory implements HarpiaConfigSourceProvider {

    @Override
    public java.util.Set<io.github.krisner94.harpia.config.HarpiaConfigSource> getConfigSources(HarpiaConfigSourceContext context) {
        boolean enabled = "true".equalsIgnoreCase(value(context, "harpia.vault.enabled"));
        if (!enabled) {
            enabled = context.getProfiles().contains("local");
        }
        if (!enabled) {
            return java.util.Set.of();
        }

        String provider = value(context, "harpia.vault.provider");
        if (provider == null || provider.isBlank()) {
            provider = "oci";
        }

        SecretResolver resolver = loadResolver(provider);
        if (resolver == null) {
            System.err.println("[harpia-vault] provedor '" + provider + "' nao encontrado no classpath");
            return java.util.Set.of();
        }
        resolver.configure(context);

        String prefix = value(context, "harpia.vault.secret-prefix");
        if (prefix == null || prefix.isBlank()) {
            prefix = value(context, "quarkus.application.name");
        }
        if (prefix == null) {
            prefix = "";
        }

        return java.util.Set.of(new VaultConfigSource(prefix, resolver));
    }

    private static SecretResolver loadResolver(String provider) {
        for (SecretResolver resolver : ServiceLoader.load(SecretResolver.class)) {
            if (resolver.provider().equalsIgnoreCase(provider)) {
                return resolver;
            }
        }
        return null;
    }

    private static String value(HarpiaConfigSourceContext context, String name) {
        return context.getValue(name);
    }
}
