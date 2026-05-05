package fo;

/* JADX INFO: compiled from: GlideSuppliers.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: GlideSuppliers.java */
    class a<T> implements b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile T f30548a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f30549b;

        a(b bVar) {
            this.f30549b = bVar;
        }

        @Override // fo.f.b
        public T get() {
            if (this.f30548a == null) {
                synchronized (this) {
                    try {
                        if (this.f30548a == null) {
                            this.f30548a = (T) k.e(this.f30549b.get());
                        }
                    } finally {
                    }
                }
            }
            return this.f30548a;
        }
    }

    /* JADX INFO: compiled from: GlideSuppliers.java */
    public interface b<T> {
        T get();
    }

    public static <T> b<T> a(b<T> bVar) {
        return new a(bVar);
    }
}
