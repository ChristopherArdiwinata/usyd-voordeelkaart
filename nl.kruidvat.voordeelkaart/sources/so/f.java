package so;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: JsonPOJOBuilder.java */
/* JADX INFO: loaded from: classes4.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface f {

    /* JADX INFO: compiled from: JsonPOJOBuilder.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f69266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f69267b;

        public a(f fVar) {
            this(fVar.buildMethodName(), fVar.withPrefix());
        }

        public a(String str, String str2) {
            this.f69266a = str;
            this.f69267b = str2;
        }
    }

    String buildMethodName() default "build";

    String withPrefix() default "with";
}
