package io.github.krisner94.harpia.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Identifies a generic application component that does not fit a more specific
 * architectural role.
 *
 * <p>This is a framework-agnostic architectural marker: it carries no CDI or
 * container lifecycle semantics.</p>
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Component {
}
