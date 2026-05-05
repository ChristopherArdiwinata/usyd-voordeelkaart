package ys;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.2 */
/* JADX INFO: loaded from: classes4.dex */
final class m extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ sr.k f91183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ j f91184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ t f91185d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    m(t tVar, sr.k kVar, sr.k kVar2, j jVar) {
        super(kVar);
        this.f91183b = kVar2;
        this.f91184c = jVar;
        this.f91185d = tVar;
    }

    @Override // ys.j
    public final void a() {
        synchronized (this.f91185d.f91197f) {
            try {
                t.n(this.f91185d, this.f91183b);
                if (this.f91185d.f91202k.getAndIncrement() > 0) {
                    this.f91185d.f91193b.c("Already connected to the service.", new Object[0]);
                }
                t.p(this.f91185d, this.f91184c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
