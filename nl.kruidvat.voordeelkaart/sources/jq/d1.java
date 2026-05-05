package jq;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import jq.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class d1 extends a1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j.a f42537c;

    public d1(j.a aVar, sr.k kVar) {
        super(4, kVar);
        this.f42537c = aVar;
    }

    @Override // jq.p0
    public final hq.c[] f(d0 d0Var) {
        r0 r0Var = (r0) d0Var.u().get(this.f42537c);
        if (r0Var == null) {
            return null;
        }
        return r0Var.f42642a.c();
    }

    @Override // jq.p0
    public final boolean g(d0 d0Var) {
        r0 r0Var = (r0) d0Var.u().get(this.f42537c);
        return r0Var != null && r0Var.f42642a.e();
    }

    @Override // jq.p0
    public final int h(d0 d0Var) {
        r0 r0Var = (r0) d0Var.u().get(this.f42537c);
        if (r0Var != null) {
            return r0Var.f42642a.f();
        }
        return -1;
    }

    @Override // jq.a1
    public final void i(d0 d0Var) throws RemoteException {
        r0 r0Var = (r0) d0Var.u().remove(this.f42537c);
        if (r0Var == null) {
            this.f42508b.e(Boolean.FALSE);
            return;
        }
        r0Var.f42643b.b(d0Var.t(), this.f42508b);
        r0Var.f42642a.a();
    }

    @Override // jq.e1
    public final /* bridge */ /* synthetic */ void c(@NonNull u uVar, boolean z11) {
    }
}
