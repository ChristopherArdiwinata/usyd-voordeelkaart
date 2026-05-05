package mq;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;
import jq.p;
import jq.r;
import kq.a0;
import kq.c0;
import sr.k;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends com.google.android.gms.common.api.b implements c0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final a.g f49993l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final a.AbstractC0243a f49994m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a f49995n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f49996o = 0;

    static {
        a.g gVar = new a.g();
        f49993l = gVar;
        d dVar = new d();
        f49994m = dVar;
        f49995n = new com.google.android.gms.common.api.a("ClientNotification.API", dVar, gVar);
    }

    public f(Context context) {
        super(context, (com.google.android.gms.common.api.a<a.d.c>) f49995n, a.d.f15065a, b.a.f15077c);
    }

    @Override // kq.c0
    public final sr.j e(final a0 a0Var) {
        r.a aVarA = r.a();
        aVarA.d(vq.d.f81526b);
        aVarA.c(false);
        aVarA.b(new p() { // from class: mq.e
            /* JADX WARN: Multi-variable type inference failed */
            @Override // jq.p
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                int i11 = f.f49996o;
                ((b) ((a) obj).D()).t3(a0Var);
                ((k) obj2).c(null);
            }
        });
        return k(aVarA.a());
    }
}
