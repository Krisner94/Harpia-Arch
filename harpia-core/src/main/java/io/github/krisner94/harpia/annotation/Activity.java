package io.github.krisner94.harpia.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Identifies a single step of a workflow.
 *
 * <p>Every class annotated with {@code @Activity} must implement
 * {@code io.github.krisner94.harpia.core.FlowItem<I, O>}, must have a single
 * responsibility, must not expose HTTP endpoints and must not know the workflow
 * structure.</p>
 *
 * <p>This is a framework-agnostic architectural marker: it carries no CDI or
 * container lifecycle semantics.</p>
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Activity {
}
