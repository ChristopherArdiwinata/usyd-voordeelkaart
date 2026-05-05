package at;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class e0 extends a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ f f9086b;

    e0(f fVar) {
        this.f9086b = fVar;
    }

    @Override // at.a0
    public final void b() {
        synchronized (this.f9086b.f9093f) {
            try {
                if (this.f9086b.f9099l.get() > 0 && this.f9086b.f9099l.decrementAndGet() > 0) {
                    this.f9086b.f9089b.c("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                f fVar = this.f9086b;
                if (fVar.f9101n != null) {
                    fVar.f9089b.c("Unbind from service.", new Object[0]);
                    f fVar2 = this.f9086b;
                    fVar2.f9088a.unbindService(fVar2.f9100m);
                    this.f9086b.f9094g = false;
                    this.f9086b.f9101n = null;
                    this.f9086b.f9100m = null;
                }
                this.f9086b.x();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
