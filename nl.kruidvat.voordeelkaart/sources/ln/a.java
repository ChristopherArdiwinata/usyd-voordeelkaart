package ln;

/* JADX INFO: compiled from: DiskCacheStrategy.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f48706a = new C0713a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f48707b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f48708c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f48709d = new d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f48710e = new e();

    /* JADX INFO: renamed from: ln.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DiskCacheStrategy.java */
    class C0713a extends a {
        C0713a() {
        }

        @Override // ln.a
        public boolean a() {
            return true;
        }

        @Override // ln.a
        public boolean b() {
            return true;
        }

        @Override // ln.a
        public boolean c(jn.a aVar) {
            return aVar == jn.a.REMOTE;
        }

        @Override // ln.a
        public boolean d(boolean z11, jn.a aVar, jn.c cVar) {
            return (aVar == jn.a.RESOURCE_DISK_CACHE || aVar == jn.a.MEMORY_CACHE) ? false : true;
        }
    }

    /* JADX INFO: compiled from: DiskCacheStrategy.java */
    class b extends a {
        b() {
        }

        @Override // ln.a
        public boolean a() {
            return false;
        }

        @Override // ln.a
        public boolean b() {
            return false;
        }

        @Override // ln.a
        public boolean c(jn.a aVar) {
            return false;
        }

        @Override // ln.a
        public boolean d(boolean z11, jn.a aVar, jn.c cVar) {
            return false;
        }
    }

    /* JADX INFO: compiled from: DiskCacheStrategy.java */
    class c extends a {
        c() {
        }

        @Override // ln.a
        public boolean a() {
            return true;
        }

        @Override // ln.a
        public boolean b() {
            return false;
        }

        @Override // ln.a
        public boolean c(jn.a aVar) {
            return (aVar == jn.a.DATA_DISK_CACHE || aVar == jn.a.MEMORY_CACHE) ? false : true;
        }

        @Override // ln.a
        public boolean d(boolean z11, jn.a aVar, jn.c cVar) {
            return false;
        }
    }

    /* JADX INFO: compiled from: DiskCacheStrategy.java */
    class d extends a {
        d() {
        }

        @Override // ln.a
        public boolean a() {
            return false;
        }

        @Override // ln.a
        public boolean b() {
            return true;
        }

        @Override // ln.a
        public boolean c(jn.a aVar) {
            return false;
        }

        @Override // ln.a
        public boolean d(boolean z11, jn.a aVar, jn.c cVar) {
            return (aVar == jn.a.RESOURCE_DISK_CACHE || aVar == jn.a.MEMORY_CACHE) ? false : true;
        }
    }

    /* JADX INFO: compiled from: DiskCacheStrategy.java */
    class e extends a {
        e() {
        }

        @Override // ln.a
        public boolean a() {
            return true;
        }

        @Override // ln.a
        public boolean b() {
            return true;
        }

        @Override // ln.a
        public boolean c(jn.a aVar) {
            return aVar == jn.a.REMOTE;
        }

        @Override // ln.a
        public boolean d(boolean z11, jn.a aVar, jn.c cVar) {
            return ((z11 && aVar == jn.a.DATA_DISK_CACHE) || aVar == jn.a.LOCAL) && cVar == jn.c.TRANSFORMED;
        }
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(jn.a aVar);

    public abstract boolean d(boolean z11, jn.a aVar, jn.c cVar);
}
