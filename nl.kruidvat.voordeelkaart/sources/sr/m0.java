package sr;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class m0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ l0 f69342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Callable f69343b;

    m0(l0 l0Var, Callable callable) {
        this.f69342a = l0Var;
        this.f69343b = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f69342a.s(this.f69343b.call());
        } catch (Exception e11) {
            this.f69342a.u(e11);
        } catch (Throwable th2) {
            this.f69342a.u(new RuntimeException(th2));
        }
    }
}
