package io;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: JsonSubTypes.java */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface c0 {

    /* JADX INFO: compiled from: JsonSubTypes.java */
    public @interface a {
        String name() default "";

        String[] names() default {};

        Class<?> value();
    }

    boolean failOnRepeatedNames() default false;

    a[] value();
}
