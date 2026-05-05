package kq;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class d1 extends q0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ c f45322g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(c cVar, int i11, Bundle bundle) {
        super(cVar, i11, bundle);
        Objects.requireNonNull(cVar);
        this.f45322g = cVar;
    }

    @Override // kq.q0
    protected final boolean e() {
        this.f45322g.f45311p.a(ConnectionResult.f15024f);
        return true;
    }

    @Override // kq.q0
    protected final void f(ConnectionResult connectionResult) {
        c cVar = this.f45322g;
        if (cVar.t() && cVar.a0()) {
            cVar.Z(16);
        } else {
            cVar.f45311p.a(connectionResult);
            cVar.L(connectionResult);
        }
    }
}
