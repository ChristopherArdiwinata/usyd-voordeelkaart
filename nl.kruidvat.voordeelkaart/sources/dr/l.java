package dr;

import android.app.Activity;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;
import jq.p;
import jq.r;
import nr.a2;
import nr.q0;
import nr.s0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends com.google.android.gms.common.api.b implements nr.c {
    public l(@NonNull Activity activity) {
        super(activity, (com.google.android.gms.common.api.a<a.d.c>) nr.b.f55080f, a.d.f15065a, b.a.f15077c);
    }

    @Override // nr.c
    public final void a(String str, Activity activity, int i11) {
        q0 q0Var = new q0();
        q0Var.a(str);
        final s0 s0VarB = q0Var.b();
        final n nVar = new n(activity, i11);
        l(r.a().b(new p() { // from class: dr.j
            /* JADX WARN: Multi-variable type inference failed */
            @Override // jq.p
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((i) ((c) obj).D()).C(s0VarB, nVar);
            }
        }).d(a2.B).c(false).e(7288).a()).f(new sr.f() { // from class: dr.k
            @Override // sr.f
            public final void d(Exception exc) throws RemoteException {
                n nVar2 = nVar;
                if (exc instanceof UnsupportedApiCallException) {
                    nVar2.n2(new Status(1));
                } else {
                    nVar2.n2(new Status(3));
                }
            }
        });
    }
}
