package ir;

import android.os.RemoteException;
import ir.c;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class h0 extends jr.i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c.t f39996a;

    h0(c cVar, c.t tVar) {
        this.f39996a = tVar;
        Objects.requireNonNull(cVar);
    }

    @Override // jr.j0
    public final void B0(kr.j jVar) throws RemoteException {
        this.f39996a.a(jVar);
    }
}
