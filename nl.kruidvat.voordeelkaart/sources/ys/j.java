package ys;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.2 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final sr.k f91179a;

    j() {
        this.f91179a = null;
    }

    protected abstract void a();

    final sr.k b() {
        return this.f91179a;
    }

    public final void c(Exception exc) {
        sr.k kVar = this.f91179a;
        if (kVar != null) {
            kVar.d(exc);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e11) {
            c(e11);
        }
    }

    public j(sr.k kVar) {
        this.f91179a = kVar;
    }
}
