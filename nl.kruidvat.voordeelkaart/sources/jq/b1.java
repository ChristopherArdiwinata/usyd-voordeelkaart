package jq;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import jq.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class b1 extends a1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r0 f42514c;

    public b1(r0 r0Var, sr.k kVar) {
        super(3, kVar);
        this.f42514c = r0Var;
    }

    @Override // jq.p0
    public final hq.c[] f(d0 d0Var) {
        return this.f42514c.f42642a.c();
    }

    @Override // jq.p0
    public final boolean g(d0 d0Var) {
        return this.f42514c.f42642a.e();
    }

    @Override // jq.p0
    public final int h(d0 d0Var) {
        return this.f42514c.f42642a.f();
    }

    @Override // jq.a1
    public final void i(d0 d0Var) throws RemoteException {
        r0 r0Var = this.f42514c;
        n nVar = r0Var.f42642a;
        nVar.d(d0Var.t(), this.f42508b);
        j.a aVarB = nVar.b();
        if (aVarB != null) {
            d0Var.u().put(aVarB, r0Var);
        }
    }

    @Override // jq.e1
    public final /* bridge */ /* synthetic */ void c(@NonNull u uVar, boolean z11) {
    }
}
