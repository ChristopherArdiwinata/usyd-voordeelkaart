package tr;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.b;
import tr.v;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public class m extends com.google.android.gms.common.api.b<v.a> {
    m(@NonNull Context context, @NonNull v.a aVar) {
        super(context, v.f74160a, aVar, b.a.f15077c);
    }

    @NonNull
    public sr.j<Boolean> x(@NonNull final e eVar) {
        return l(jq.r.a().e(23705).b(new jq.p() { // from class: tr.c0
            @Override // jq.p
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((gr.v) obj).n0(eVar, (sr.k) obj2);
            }
        }).a());
    }

    @NonNull
    public sr.j<i> y(@NonNull final j jVar) {
        return o(jq.r.a().b(new jq.p() { // from class: tr.d0
            @Override // jq.p
            public final void accept(Object obj, Object obj2) {
                ((gr.v) obj).o0(jVar, (sr.k) obj2);
            }
        }).d(p0.f74140c).c(true).e(23707).a());
    }
}
