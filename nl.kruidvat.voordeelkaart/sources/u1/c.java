package u1;

/* JADX INFO: compiled from: ResolutionSelector.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u1.a f74957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f74958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f74959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f74960d;

    c(u1.a aVar, d dVar, b bVar, int i11) {
        this.f74957a = aVar;
        this.f74958b = dVar;
        this.f74959c = bVar;
        this.f74960d = i11;
    }

    public int a() {
        return this.f74960d;
    }

    public u1.a b() {
        return this.f74957a;
    }

    public b c() {
        return this.f74959c;
    }

    public d d() {
        return this.f74958b;
    }

    /* JADX INFO: compiled from: ResolutionSelector.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private u1.a f74961a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d f74962b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b f74963c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f74964d;

        public a() {
            this.f74961a = u1.a.f74953c;
            this.f74962b = null;
            this.f74963c = null;
            this.f74964d = 0;
        }

        public static a b(c cVar) {
            return new a(cVar);
        }

        public c a() {
            return new c(this.f74961a, this.f74962b, this.f74963c, this.f74964d);
        }

        public a c(int i11) {
            this.f74964d = i11;
            return this;
        }

        public a d(u1.a aVar) {
            this.f74961a = aVar;
            return this;
        }

        public a e(b bVar) {
            this.f74963c = bVar;
            return this;
        }

        public a f(d dVar) {
            this.f74962b = dVar;
            return this;
        }

        private a(c cVar) {
            this.f74961a = u1.a.f74953c;
            this.f74962b = null;
            this.f74963c = null;
            this.f74964d = 0;
            this.f74961a = cVar.b();
            this.f74962b = cVar.d();
            this.f74963c = cVar.c();
            this.f74964d = cVar.a();
        }
    }
}
