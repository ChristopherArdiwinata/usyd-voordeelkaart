package j40;

import java.lang.ref.SoftReference;

/* JADX INFO: compiled from: ReflectProperties.java */
/* JADX INFO: loaded from: classes5.dex */
public class l3 {

    /* JADX INFO: compiled from: ReflectProperties.java */
    public static class a<T> extends b<T> implements z30.a<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final z30.a<T> f41284b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile SoftReference<Object> f41285c;

        public a(T t11, z30.a<T> aVar) {
            if (aVar == null) {
                d(0);
            }
            this.f41285c = null;
            this.f41284b = aVar;
            if (t11 != null) {
                this.f41285c = new SoftReference<>(a(t11));
            }
        }

        private static /* synthetic */ void d(int i11) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal", "<init>"));
        }

        @Override // j40.l3.b, z30.a
        public T invoke() {
            Object obj;
            SoftReference<Object> softReference = this.f41285c;
            if (softReference != null && (obj = softReference.get()) != null) {
                return c(obj);
            }
            T tInvoke = this.f41284b.invoke();
            this.f41285c = new SoftReference<>(a(tInvoke));
            return tInvoke;
        }
    }

    /* JADX INFO: compiled from: ReflectProperties.java */
    public static abstract class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Object f41286a = new a();

        /* JADX INFO: compiled from: ReflectProperties.java */
        static class a {
            a() {
            }
        }

        protected Object a(T t11) {
            return t11 == null ? f41286a : t11;
        }

        public final T b(Object obj, Object obj2) {
            return invoke();
        }

        /* JADX WARN: Multi-variable type inference failed */
        protected T c(Object obj) {
            if (obj == f41286a) {
                return null;
            }
            return obj;
        }

        public abstract T invoke();
    }

    private static /* synthetic */ void a(int i11) {
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties", "lazySoft"));
    }

    public static <T> a<T> b(T t11, z30.a<T> aVar) {
        if (aVar == null) {
            a(0);
        }
        return new a<>(t11, aVar);
    }

    public static <T> a<T> c(z30.a<T> aVar) {
        if (aVar == null) {
            a(1);
        }
        return b(null, aVar);
    }
}
