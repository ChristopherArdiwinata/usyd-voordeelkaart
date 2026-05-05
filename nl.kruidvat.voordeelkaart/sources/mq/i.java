package mq;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;
import jq.p;
import jq.r;
import kq.u;
import kq.w;
import kq.x;
import sr.k;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends com.google.android.gms.common.api.b implements w {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final a.g f49998l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final a.AbstractC0243a f49999m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a f50000n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f50001o = 0;

    static {
        a.g gVar = new a.g();
        f49998l = gVar;
        g gVar2 = new g();
        f49999m = gVar2;
        f50000n = new com.google.android.gms.common.api.a("ClientTelemetry.API", gVar2, gVar);
    }

    public i(Context context, x xVar) {
        super(context, (com.google.android.gms.common.api.a<x>) f50000n, xVar, b.a.f15077c);
    }

    @Override // kq.w
    public final sr.j<Void> h(final u uVar) {
        r.a aVarA = r.a();
        aVarA.d(vq.d.f81525a);
        aVarA.c(false);
        aVarA.b(new p() { // from class: mq.h
            /* JADX WARN: Multi-variable type inference failed */
            @Override // jq.p
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                int i11 = i.f50001o;
                ((c) ((j) obj).D()).t3(uVar);
                ((k) obj2).c(null);
            }
        });
        return k(aVarA.a());
    }
}
