package s40;

/* JADX INFO: compiled from: PackageViewDescriptorFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f67148a = a.f67149a;

    /* JADX INFO: compiled from: PackageViewDescriptorFactory.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f67149a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final p40.g0<i0> f67150b = new p40.g0<>("PackageViewDescriptorFactory");

        private a() {
        }

        public final p40.g0<i0> a() {
            return f67150b;
        }
    }

    /* JADX INFO: compiled from: PackageViewDescriptorFactory.kt */
    public static final class b implements i0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f67151b = new b();

        private b() {
        }

        @Override // s40.i0
        public p40.u0 a(f0 module, t50.c fqName, j60.n storageManager) {
            kotlin.jvm.internal.s.i(module, "module");
            kotlin.jvm.internal.s.i(fqName, "fqName");
            kotlin.jvm.internal.s.i(storageManager, "storageManager");
            return new x(module, fqName, storageManager);
        }
    }

    p40.u0 a(f0 f0Var, t50.c cVar, j60.n nVar);
}
