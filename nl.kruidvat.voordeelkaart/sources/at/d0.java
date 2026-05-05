package at;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class d0 extends a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ sr.k f9082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ a0 f9083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ f f9084d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    d0(f fVar, sr.k kVar, sr.k kVar2, a0 a0Var) {
        super(kVar);
        this.f9082b = kVar2;
        this.f9083c = a0Var;
        this.f9084d = fVar;
    }

    @Override // at.a0
    public final void b() {
        synchronized (this.f9084d.f9093f) {
            try {
                f.o(this.f9084d, this.f9082b);
                if (this.f9084d.f9099l.getAndIncrement() > 0) {
                    this.f9084d.f9089b.c("Already connected to the service.", new Object[0]);
                }
                f.q(this.f9084d, this.f9083c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
