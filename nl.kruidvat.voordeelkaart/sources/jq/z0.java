package jq;

import android.os.RemoteException;
import com.google.android.gms.common.api.a;
import java.util.Objects;
import jq.r;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class z0 extends r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ r.a f42669d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    z0(r.a aVar, hq.c[] cVarArr, boolean z11, int i11) {
        super(cVarArr, z11, i11);
        Objects.requireNonNull(aVar);
        this.f42669d = aVar;
    }

    @Override // jq.r
    protected final void b(a.b bVar, sr.k kVar) throws RemoteException {
        this.f42669d.f().accept(bVar, kVar);
    }
}
