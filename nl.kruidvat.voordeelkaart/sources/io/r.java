package io;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: JsonInclude.java */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.TYPE, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface r {

    /* JADX INFO: compiled from: JsonInclude.java */
    public enum a {
        ALWAYS,
        NON_NULL,
        NON_ABSENT,
        NON_EMPTY,
        NON_DEFAULT,
        CUSTOM,
        USE_DEFAULTS
    }

    /* JADX INFO: compiled from: JsonInclude.java */
    public static class b implements Serializable {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected static final b f39842e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final a f39843a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final a f39844b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final Class<?> f39845c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final Class<?> f39846d;

        static {
            a aVar = a.USE_DEFAULTS;
            f39842e = new b(aVar, aVar, null, null);
        }

        protected b(a aVar, a aVar2, Class<?> cls, Class<?> cls2) {
            this.f39843a = aVar == null ? a.USE_DEFAULTS : aVar;
            this.f39844b = aVar2 == null ? a.USE_DEFAULTS : aVar2;
            this.f39845c = cls == Void.class ? null : cls;
            this.f39846d = cls2 == Void.class ? null : cls2;
        }

        public static b a(a aVar, a aVar2) {
            a aVar3 = a.USE_DEFAULTS;
            return ((aVar == aVar3 || aVar == null) && (aVar2 == aVar3 || aVar2 == null)) ? f39842e : new b(aVar, aVar2, null, null);
        }

        public static b b(a aVar, a aVar2, Class<?> cls, Class<?> cls2) {
            if (cls == Void.class) {
                cls = null;
            }
            if (cls2 == Void.class) {
                cls2 = null;
            }
            a aVar3 = a.USE_DEFAULTS;
            return ((aVar == aVar3 || aVar == null) && (aVar2 == aVar3 || aVar2 == null) && cls == null && cls2 == null) ? f39842e : new b(aVar, aVar2, cls, cls2);
        }

        public static b c() {
            return f39842e;
        }

        public static b d(r rVar) {
            if (rVar == null) {
                return f39842e;
            }
            a aVarValue = rVar.value();
            a aVarContent = rVar.content();
            a aVar = a.USE_DEFAULTS;
            if (aVarValue == aVar && aVarContent == aVar) {
                return f39842e;
            }
            Class<?> clsValueFilter = rVar.valueFilter();
            if (clsValueFilter == Void.class) {
                clsValueFilter = null;
            }
            Class<?> clsContentFilter = rVar.contentFilter();
            return new b(aVarValue, aVarContent, clsValueFilter, clsContentFilter != Void.class ? clsContentFilter : null);
        }

        public static b i(b bVar, b bVar2) {
            return bVar == null ? bVar2 : bVar.m(bVar2);
        }

        public static b j(b... bVarArr) {
            b bVar = null;
            for (b bVarM : bVarArr) {
                if (bVarM != null) {
                    if (bVar != null) {
                        bVarM = bVar.m(bVarM);
                    }
                    bVar = bVarM;
                }
            }
            return bVar;
        }

        public Class<?> e() {
            return this.f39846d;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return bVar.f39843a == this.f39843a && bVar.f39844b == this.f39844b && bVar.f39845c == this.f39845c && bVar.f39846d == this.f39846d;
        }

        public a f() {
            return this.f39844b;
        }

        public Class<?> g() {
            return this.f39845c;
        }

        public a h() {
            return this.f39843a;
        }

        public int hashCode() {
            return (this.f39843a.hashCode() << 2) + this.f39844b.hashCode();
        }

        public b k(Class<?> cls) {
            a aVar;
            if (cls == null || cls == Void.class) {
                aVar = a.USE_DEFAULTS;
                cls = null;
            } else {
                aVar = a.CUSTOM;
            }
            return b(this.f39843a, aVar, this.f39845c, cls);
        }

        public b l(a aVar) {
            return aVar == this.f39844b ? this : new b(this.f39843a, aVar, this.f39845c, this.f39846d);
        }

        public b m(b bVar) {
            if (bVar != null && bVar != f39842e) {
                a aVar = bVar.f39843a;
                a aVar2 = bVar.f39844b;
                Class<?> cls = bVar.f39845c;
                Class<?> cls2 = bVar.f39846d;
                a aVar3 = this.f39843a;
                boolean z11 = (aVar == aVar3 || aVar == a.USE_DEFAULTS) ? false : true;
                a aVar4 = this.f39844b;
                boolean z12 = (aVar2 == aVar4 || aVar2 == a.USE_DEFAULTS) ? false : true;
                Class<?> cls3 = this.f39845c;
                boolean z13 = (cls == cls3 && cls2 == cls3) ? false : true;
                if (z11) {
                    return z12 ? new b(aVar, aVar2, cls, cls2) : new b(aVar, aVar4, cls, cls2);
                }
                if (z12) {
                    return new b(aVar3, aVar2, cls, cls2);
                }
                if (z13) {
                    return new b(aVar3, aVar4, cls, cls2);
                }
            }
            return this;
        }

        public b n(a aVar) {
            return aVar == this.f39843a ? this : new b(aVar, this.f39844b, this.f39845c, this.f39846d);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(80);
            sb2.append("JsonInclude.Value(value=");
            sb2.append(this.f39843a);
            sb2.append(",content=");
            sb2.append(this.f39844b);
            if (this.f39845c != null) {
                sb2.append(",valueFilter=");
                sb2.append(this.f39845c.getName());
                sb2.append(".class");
            }
            if (this.f39846d != null) {
                sb2.append(",contentFilter=");
                sb2.append(this.f39846d.getName());
                sb2.append(".class");
            }
            sb2.append(')');
            return sb2.toString();
        }
    }

    a content() default a.ALWAYS;

    Class<?> contentFilter() default Void.class;

    a value() default a.ALWAYS;

    Class<?> valueFilter() default Void.class;
}
