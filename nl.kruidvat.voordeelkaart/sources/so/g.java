package so;

import ip.j;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import ro.o;

/* JADX INFO: compiled from: JsonSerialize.java */
/* JADX INFO: loaded from: classes4.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.TYPE, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface g {

    /* JADX INFO: compiled from: JsonSerialize.java */
    @Deprecated
    public enum a {
        ALWAYS,
        NON_NULL,
        NON_DEFAULT,
        NON_EMPTY,
        DEFAULT_INCLUSION
    }

    /* JADX INFO: compiled from: JsonSerialize.java */
    public enum b {
        DYNAMIC,
        STATIC,
        DEFAULT_TYPING
    }

    Class<?> as() default Void.class;

    Class<?> contentAs() default Void.class;

    Class<? extends ip.j> contentConverter() default j.a.class;

    Class<? extends o> contentUsing() default o.a.class;

    Class<? extends ip.j> converter() default j.a.class;

    @Deprecated
    a include() default a.DEFAULT_INCLUSION;

    Class<?> keyAs() default Void.class;

    Class<? extends o> keyUsing() default o.a.class;

    Class<? extends o> nullsUsing() default o.a.class;

    b typing() default b.DEFAULT_TYPING;

    Class<? extends o> using() default o.a.class;
}
