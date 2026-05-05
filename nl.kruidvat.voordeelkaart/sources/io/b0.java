package io;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: JsonSetter.java */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface b0 {

    /* JADX INFO: compiled from: JsonSetter.java */
    public static class a implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected static final a f38609c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j0 f38610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final j0 f38611b;

        static {
            j0 j0Var = j0.DEFAULT;
            f38609c = new a(j0Var, j0Var);
        }

        protected a(j0 j0Var, j0 j0Var2) {
            this.f38610a = j0Var;
            this.f38611b = j0Var2;
        }

        private static boolean a(j0 j0Var, j0 j0Var2) {
            j0 j0Var3 = j0.DEFAULT;
            return j0Var == j0Var3 && j0Var2 == j0Var3;
        }

        public static a b(j0 j0Var, j0 j0Var2) {
            if (j0Var == null) {
                j0Var = j0.DEFAULT;
            }
            if (j0Var2 == null) {
                j0Var2 = j0.DEFAULT;
            }
            return a(j0Var, j0Var2) ? f38609c : new a(j0Var, j0Var2);
        }

        public static a c() {
            return f38609c;
        }

        public static a d(b0 b0Var) {
            return b0Var == null ? f38609c : b(b0Var.nulls(), b0Var.contentNulls());
        }

        public j0 e() {
            return this.f38611b;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj != null && obj.getClass() == getClass()) {
                a aVar = (a) obj;
                if (aVar.f38610a == this.f38610a && aVar.f38611b == this.f38611b) {
                    return true;
                }
            }
            return false;
        }

        public j0 f() {
            j0 j0Var = this.f38611b;
            if (j0Var == j0.DEFAULT) {
                return null;
            }
            return j0Var;
        }

        public j0 g() {
            j0 j0Var = this.f38610a;
            if (j0Var == j0.DEFAULT) {
                return null;
            }
            return j0Var;
        }

        public int hashCode() {
            return this.f38610a.ordinal() + (this.f38611b.ordinal() << 2);
        }

        public String toString() {
            return String.format("JsonSetter.Value(valueNulls=%s,contentNulls=%s)", this.f38610a, this.f38611b);
        }
    }

    j0 contentNulls() default j0.DEFAULT;

    j0 nulls() default j0.DEFAULT;

    String value() default "";
}
