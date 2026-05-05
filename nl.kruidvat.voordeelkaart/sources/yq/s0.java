package yq;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
final class s0 extends q0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u0 f91134c;

    s0(u0 u0Var, int i11) {
        super(u0Var.size(), i11);
        this.f91134c = u0Var;
    }

    @Override // yq.q0
    protected final Object a(int i11) {
        return this.f91134c.get(i11);
    }
}
