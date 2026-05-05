package yq;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class s extends com.google.android.gms.common.api.b implements hr.l {
    public s(@NonNull Context context) {
        super(context, (com.google.android.gms.common.api.a<a.d.c>) i.f91112m, a.d.f15065a, b.a.f15077c);
    }

    @Override // hr.l
    public final sr.j<hr.h> c(final hr.g gVar) {
        return l(jq.r.a().b(new jq.p() { // from class: yq.t
            @Override // jq.p
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                sr.k kVar = (sr.k) obj2;
                d0 d0Var = (d0) obj;
                hr.g gVar2 = gVar;
                kq.q.b(gVar2 != null, "locationSettingsRequest can't be null");
                ((f1) d0Var.D()).z1(gVar2, new u(kVar), null);
            }
        }).e(2426).a());
    }
}
