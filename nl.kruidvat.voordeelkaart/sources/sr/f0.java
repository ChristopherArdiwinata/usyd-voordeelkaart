package sr;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class f0<TResult, TContinuationResult> implements g<TContinuationResult>, f, d, g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f69325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f69326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l0 f69327c;

    public f0(@NonNull Executor executor, @NonNull i iVar, @NonNull l0 l0Var) {
        this.f69325a = executor;
        this.f69326b = iVar;
        this.f69327c = l0Var;
    }

    @Override // sr.g
    public final void a(TContinuationResult tcontinuationresult) {
        this.f69327c.s(tcontinuationresult);
    }

    @Override // sr.d
    public final void b() {
        this.f69327c.w();
    }

    @Override // sr.g0
    public final void c(@NonNull j jVar) {
        this.f69325a.execute(new e0(this, jVar));
    }

    @Override // sr.f
    public final void d(@NonNull Exception exc) {
        this.f69327c.u(exc);
    }

    final /* synthetic */ i e() {
        return this.f69326b;
    }
}
