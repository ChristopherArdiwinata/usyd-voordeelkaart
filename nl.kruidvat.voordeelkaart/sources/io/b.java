package io;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: JacksonInject.java */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface b {

    /* JADX INFO: compiled from: JacksonInject.java */
    public static class a implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected static final a f38606c = new a(null, null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Object f38607a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final Boolean f38608b;

        protected a(Object obj, Boolean bool) {
            this.f38607a = obj;
            this.f38608b = bool;
        }

        private static boolean a(Object obj, Boolean bool) {
            return obj == null && bool == null;
        }

        public static a b(Object obj, Boolean bool) {
            if ("".equals(obj)) {
                obj = null;
            }
            return a(obj, bool) ? f38606c : new a(obj, bool);
        }

        public static a c(Object obj) {
            return b(obj, null);
        }

        public static a d(b bVar) {
            return bVar == null ? f38606c : b(bVar.value(), bVar.useInput().a());
        }

        public Object e() {
            return this.f38607a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj != null && obj.getClass() == getClass()) {
                a aVar = (a) obj;
                if (p0.b(this.f38608b, aVar.f38608b)) {
                    Object obj2 = this.f38607a;
                    return obj2 == null ? aVar.f38607a == null : obj2.equals(aVar.f38607a);
                }
            }
            return false;
        }

        public boolean f() {
            return this.f38607a != null;
        }

        public boolean g(boolean z11) {
            Boolean bool = this.f38608b;
            return bool == null ? z11 : bool.booleanValue();
        }

        public a h(Object obj) {
            return (obj != null ? !obj.equals(this.f38607a) : this.f38607a != null) ? new a(obj, this.f38608b) : this;
        }

        public int hashCode() {
            Object obj = this.f38607a;
            int iHashCode = obj != null ? 1 + obj.hashCode() : 1;
            Boolean bool = this.f38608b;
            return bool != null ? iHashCode + bool.hashCode() : iHashCode;
        }

        public String toString() {
            return String.format("JacksonInject.Value(id=%s,useInput=%s)", this.f38607a, this.f38608b);
        }
    }

    p0 useInput() default p0.DEFAULT;

    String value() default "";
}
