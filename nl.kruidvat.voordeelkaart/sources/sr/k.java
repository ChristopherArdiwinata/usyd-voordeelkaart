package sr;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public class k<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l0 f69332a = new l0();

    public k() {
    }

    @NonNull
    public j<TResult> a() {
        return this.f69332a;
    }

    public void b(@NonNull Exception exc) {
        this.f69332a.u(exc);
    }

    public void c(TResult tresult) {
        this.f69332a.s(tresult);
    }

    public boolean d(@NonNull Exception exc) {
        return this.f69332a.v(exc);
    }

    public boolean e(TResult tresult) {
        return this.f69332a.t(tresult);
    }

    final /* synthetic */ l0 f() {
        return this.f69332a;
    }

    public k(@NonNull a aVar) {
        aVar.b(new i0(this));
    }
}
