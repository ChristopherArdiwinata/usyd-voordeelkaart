package ct;

/* JADX INFO: compiled from: Splitter.java */
/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f22739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f22740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f22741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f22742d;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Splitter.java */
    interface a {
    }

    private r(a aVar) {
        this(aVar, false, c.d(), Integer.MAX_VALUE);
    }

    public static r a(char c11) {
        return b(c.b(c11));
    }

    public static r b(final c cVar) {
        o.n(cVar);
        return new r(new a() { // from class: ct.q
        });
    }

    public r c() {
        return d(c.g());
    }

    public r d(c cVar) {
        o.n(cVar);
        return new r(this.f22741c, this.f22740b, cVar, this.f22742d);
    }

    private r(a aVar, boolean z11, c cVar, int i11) {
        this.f22741c = aVar;
        this.f22740b = z11;
        this.f22739a = cVar;
        this.f22742d = i11;
    }
}
