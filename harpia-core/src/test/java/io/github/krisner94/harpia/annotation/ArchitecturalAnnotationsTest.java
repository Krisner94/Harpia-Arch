package io.github.krisner94.harpia.annotation;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import org.junit.jupiter.api.Test;

class ArchitecturalAnnotationsTest {

    private static final List<Class<?>> STEREOTYPES = List.of(
            Controller.class,
            Service.class,
            Repository.class,
            Activity.class,
            WorkflowDefinition.class,
            Component.class);

    @Test
    void rolesAreFrameworkAgnosticAnnotations() {
        for (Class<?> role : STEREOTYPES) {
            assertTrue(role.isAnnotationPresent(Documented.class),
                    role.getSimpleName() + " must be @Documented");
            assertTrue(role.isAnnotationPresent(Retention.class),
                    role.getSimpleName() + " must have @Retention");
            assertTrue(role.isAnnotationPresent(Target.class),
                    role.getSimpleName() + " must have @Target");

            Retention retention = role.getAnnotation(Retention.class);
            assertTrue(retention.value() == RetentionPolicy.RUNTIME,
                    role.getSimpleName() + " must be RUNTIME retention");

            Target target = role.getAnnotation(Target.class);
            boolean hasTypeTarget = java.util.Arrays.stream(target.value())
                    .anyMatch(t -> t == ElementType.TYPE);
            assertTrue(hasTypeTarget,
                    role.getSimpleName() + " must target TYPE");
        }
    }

    @Test
    void applicationMarkerIsFrameworkAgnostic() {
        // HarpiaApplication is a plain marker annotation: no CDI stereotype, no @ApplicationScoped
        assertTrue(HarpiaApplication.class.isAnnotationPresent(Documented.class));
        assertTrue(HarpiaApplication.class.isAnnotationPresent(Retention.class));
        assertTrue(HarpiaApplication.class.isAnnotationPresent(Target.class));

        Retention retention = HarpiaApplication.class.getAnnotation(Retention.class);
        assertTrue(retention.value() == RetentionPolicy.RUNTIME);

        Target target = HarpiaApplication.class.getAnnotation(Target.class);
        boolean hasTypeTarget = java.util.Arrays.stream(target.value())
                .anyMatch(t -> t == ElementType.TYPE);
        assertTrue(hasTypeTarget);
    }
}
