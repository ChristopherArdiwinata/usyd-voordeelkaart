package jq;

import android.os.RemoteException;
import com.google.android.gms.common.api.a;
import java.util.Objects;
import jq.o;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class s0 extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ o.a f42645e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    s0(o.a aVar, j jVar, hq.c[] cVarArr, boolean z11, int i11) {
        super(jVar, cVarArr, z11, i11);
        Objects.requireNonNull(aVar);
        this.f42645e = aVar;
    }

    @Override // jq.n
    protected final void d(a.b bVar, sr.k<Void> kVar) throws RemoteException {
        this.f42645e.h().accept(bVar, kVar);
    }
}
