package pp;

/* JADX INFO: compiled from: TransportImpl.java */
/* JADX INFO: loaded from: classes4.dex */
final class s<T> implements np.i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f61860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f61861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final np.c f61862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final np.h<T, byte[]> f61863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t f61864e;

    s(p pVar, String str, np.c cVar, np.h<T, byte[]> hVar, t tVar) {
        this.f61860a = pVar;
        this.f61861b = str;
        this.f61862c = cVar;
        this.f61863d = hVar;
        this.f61864e = tVar;
    }

    @Override // np.i
    public void a(np.d<T> dVar) {
        b(dVar, new np.k() { // from class: pp.r
            @Override // np.k
            public final void a(Exception exc) {
                s.c(exc);
            }
        });
    }

    @Override // np.i
    public void b(np.d<T> dVar, np.k kVar) {
        this.f61864e.a(o.a().e(this.f61860a).c(dVar).f(this.f61861b).d(this.f61863d).b(this.f61862c).a(), kVar);
    }

    p d() {
        return this.f61860a;
    }

    public static /* synthetic */ void c(Exception exc) {
    }
}
