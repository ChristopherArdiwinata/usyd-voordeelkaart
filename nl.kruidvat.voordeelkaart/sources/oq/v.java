package oq;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import jq.o;
import jq.r;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends com.google.android.gms.common.api.b implements nq.d {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final a.g f58506l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final a.AbstractC0243a f58507m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a f58508n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f58509o = 0;

    static {
        a.g gVar = new a.g();
        f58506l = gVar;
        l lVar = new l();
        f58507m = lVar;
        f58508n = new com.google.android.gms.common.api.a("ModuleInstall.API", lVar, gVar);
    }

    public v(Context context) {
        super(context, (com.google.android.gms.common.api.a<a.d.c>) f58508n, a.d.f15065a, b.a.f15077c);
    }

    static final a x(boolean z11, iq.b... bVarArr) {
        kq.q.m(bVarArr, "Requested APIs must not be null.");
        kq.q.b(bVarArr.length > 0, "Please provide at least one OptionalModuleApi.");
        for (iq.b bVar : bVarArr) {
            kq.q.m(bVar, "Requested API must not be null.");
        }
        return a.i(Arrays.asList(bVarArr), z11);
    }

    @Override // nq.d
    public final sr.j<nq.g> b(nq.f fVar) {
        final a aVarF = a.f(fVar);
        final nq.a aVarB = fVar.b();
        Executor executorC = fVar.c();
        if (aVarF.g().isEmpty()) {
            return sr.m.f(new nq.g(0));
        }
        if (aVarB == null) {
            r.a aVarA = jq.r.a();
            aVarA.d(vq.g.f81530a);
            aVarA.c(true);
            aVarA.e(27304);
            aVarA.b(new jq.p() { // from class: oq.q
                /* JADX WARN: Multi-variable type inference failed */
                @Override // jq.p
                public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                    ((i) ((w) obj).D()).u3(new n(this.f58494a, (sr.k) obj2), aVarF, null);
                }
            });
            return l(aVarA.a());
        }
        kq.q.l(aVarB);
        jq.j jVarS = executorC == null ? s(aVarB, nq.a.class.getSimpleName()) : jq.k.b(aVarB, executorC, nq.a.class.getSimpleName());
        final d dVar = new d(jVarS);
        final AtomicReference atomicReference = new AtomicReference();
        jq.p pVar = new jq.p() { // from class: oq.r
            /* JADX WARN: Multi-variable type inference failed */
            @Override // jq.p
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((i) ((w) obj).D()).u3(new o(this.f58496a, atomicReference, (sr.k) obj2, aVarB), aVarF, dVar);
            }
        };
        jq.p pVar2 = new jq.p() { // from class: oq.s
            /* JADX WARN: Multi-variable type inference failed */
            @Override // jq.p
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((i) ((w) obj).D()).v3(new p(this.f58501a, (sr.k) obj2), dVar);
            }
        };
        o.a aVarA2 = jq.o.a();
        aVarA2.g(jVarS);
        aVarA2.d(vq.g.f81530a);
        aVarA2.c(true);
        aVarA2.b(pVar);
        aVarA2.f(pVar2);
        aVarA2.e(27305);
        return m(aVarA2.a()).r(new sr.i() { // from class: oq.t
            @Override // sr.i
            public final /* synthetic */ sr.j a(Object obj) {
                int i11 = v.f58509o;
                AtomicReference atomicReference2 = atomicReference;
                return atomicReference2.get() != null ? sr.m.f((nq.g) atomicReference2.get()) : sr.m.e(new ApiException(Status.f15052h));
            }
        });
    }

    @Override // nq.d
    public final sr.j<nq.b> f(iq.b... bVarArr) {
        final a aVarX = x(false, bVarArr);
        if (aVarX.g().isEmpty()) {
            return sr.m.f(new nq.b(true, 0));
        }
        r.a aVarA = jq.r.a();
        aVarA.d(vq.g.f81530a);
        aVarA.e(27301);
        aVarA.c(false);
        aVarA.b(new jq.p() { // from class: oq.u
            /* JADX WARN: Multi-variable type inference failed */
            @Override // jq.p
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((i) ((w) obj).D()).t3(new m(this.f58504a, (sr.k) obj2), aVarX);
            }
        });
        return l(aVarA.a());
    }
}
