package sr;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class v<TResult, TContinuationResult> implements g<TContinuationResult>, f, d, g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f69363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f69364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l0 f69365c;

    public v(@NonNull Executor executor, @NonNull c cVar, @NonNull l0 l0Var) {
        this.f69363a = executor;
        this.f69364b = cVar;
        this.f69365c = l0Var;
    }

    @Override // sr.g
    public final void a(TContinuationResult tcontinuationresult) {
        this.f69365c.s(tcontinuationresult);
    }

    @Override // sr.d
    public final void b() {
        this.f69365c.w();
    }

    @Override // sr.g0
    public final void c(@NonNull j jVar) {
        this.f69363a.execute(new u(this, jVar));
    }

    @Override // sr.f
    public final void d(@NonNull Exception exc) {
        this.f69365c.u(exc);
    }

    final /* synthetic */ c e() {
        return this.f69364b;
    }

    final /* synthetic */ l0 f() {
        return this.f69365c;
    }
}
