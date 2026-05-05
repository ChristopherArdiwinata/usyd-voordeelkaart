package jq;

import android.os.RemoteException;
import com.google.android.gms.common.api.a;
import java.util.Objects;
import jq.j;
import jq.o;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class t0 extends t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ o.a f42647b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    t0(o.a aVar, j.a aVar2) {
        super(aVar2);
        Objects.requireNonNull(aVar);
        this.f42647b = aVar;
    }

    @Override // jq.t
    protected final void b(a.b bVar, sr.k<Boolean> kVar) throws RemoteException {
        this.f42647b.i().accept(bVar, kVar);
    }
}
