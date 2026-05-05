package io;

import java.io.Serializable;

/* JADX INFO: compiled from: ObjectIdGenerator.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class k0<T> implements Serializable {

    /* JADX INFO: compiled from: ObjectIdGenerator.java */
    public static final class a implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<?> f39831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class<?> f39832b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Object f39833c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f39834d;

        public a(Class<?> cls, Class<?> cls2, Object obj) {
            if (obj == null) {
                throw new IllegalArgumentException("Can not construct IdKey for null key");
            }
            this.f39831a = cls;
            this.f39832b = cls2;
            this.f39833c = obj;
            int iHashCode = obj.hashCode() + cls.getName().hashCode();
            this.f39834d = cls2 != null ? iHashCode ^ cls2.getName().hashCode() : iHashCode;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != a.class) {
                return false;
            }
            a aVar = (a) obj;
            return aVar.f39833c.equals(this.f39833c) && aVar.f39831a == this.f39831a && aVar.f39832b == this.f39832b;
        }

        public int hashCode() {
            return this.f39834d;
        }

        public String toString() {
            Object obj = this.f39833c;
            Class<?> cls = this.f39831a;
            String name = cls == null ? "NONE" : cls.getName();
            Class<?> cls2 = this.f39832b;
            return String.format("[ObjectId: key=%s, type=%s, scope=%s]", obj, name, cls2 != null ? cls2.getName() : "NONE");
        }
    }

    public abstract boolean a(k0<?> k0Var);

    public abstract k0<T> b(Class<?> cls);

    public abstract T c(Object obj);

    public abstract Class<?> d();

    public boolean e(String str, Object obj) {
        return false;
    }

    public abstract a f(Object obj);

    public boolean g() {
        return false;
    }

    public abstract k0<T> h(Object obj);
}
