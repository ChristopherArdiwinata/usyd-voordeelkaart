package at;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final sr.k f9075a;

    a0() {
        this.f9075a = null;
    }

    public void a(Exception exc) {
        sr.k kVar = this.f9075a;
        if (kVar != null) {
            kVar.d(exc);
        }
    }

    protected abstract void b();

    final sr.k c() {
        return this.f9075a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            b();
        } catch (Exception e11) {
            a(e11);
        }
    }

    public a0(sr.k kVar) {
        this.f9075a = kVar;
    }
}
