package sr;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class t implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f69358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f69359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l0 f69360c;

    public t(@NonNull Executor executor, @NonNull c cVar, @NonNull l0 l0Var) {
        this.f69358a = executor;
        this.f69359b = cVar;
        this.f69360c = l0Var;
    }

    final /* synthetic */ c a() {
        return this.f69359b;
    }

    final /* synthetic */ l0 b() {
        return this.f69360c;
    }

    @Override // sr.g0
    public final void c(@NonNull j jVar) {
        this.f69358a.execute(new s(this, jVar));
    }
}
