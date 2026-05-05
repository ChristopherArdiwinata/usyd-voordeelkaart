package ys;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.2 */
/* JADX INFO: loaded from: classes4.dex */
final class n extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ t f91186b;

    n(t tVar) {
        this.f91186b = tVar;
    }

    @Override // ys.j
    public final void a() {
        synchronized (this.f91186b.f91197f) {
            try {
                if (this.f91186b.f91202k.get() > 0 && this.f91186b.f91202k.decrementAndGet() > 0) {
                    this.f91186b.f91193b.c("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                t tVar = this.f91186b;
                if (tVar.f91204m != null) {
                    tVar.f91193b.c("Unbind from service.", new Object[0]);
                    t tVar2 = this.f91186b;
                    tVar2.f91192a.unbindService(tVar2.f91203l);
                    this.f91186b.f91198g = false;
                    this.f91186b.f91204m = null;
                    this.f91186b.f91203l = null;
                }
                this.f91186b.w();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
