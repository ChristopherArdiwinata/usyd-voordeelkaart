package wp;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import javax.inject.Inject;
import qp.g;
import sp.c;
import yp.a;

/* JADX INFO: compiled from: Uploader.java */
/* JADX INFO: loaded from: classes4.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f84595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final qp.e f84596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final xp.d f84597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x f84598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f84599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final yp.a f84600f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final zp.a f84601g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final zp.a f84602h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final xp.c f84603i;

    @Inject
    public r(Context context, qp.e eVar, xp.d dVar, x xVar, Executor executor, yp.a aVar, zp.a aVar2, zp.a aVar3, xp.c cVar) {
        this.f84595a = context;
        this.f84596b = eVar;
        this.f84597c = dVar;
        this.f84598d = xVar;
        this.f84599e = executor;
        this.f84600f = aVar;
        this.f84601g = aVar2;
        this.f84602h = aVar3;
        this.f84603i = cVar;
    }

    public static /* synthetic */ Object b(r rVar, Iterable iterable, pp.p pVar, long j11) {
        rVar.f84597c.I0(iterable);
        rVar.f84597c.t1(pVar, rVar.f84601g.a() + j11);
        return null;
    }

    public static /* synthetic */ Object c(r rVar) {
        rVar.f84603i.e();
        return null;
    }

    public static /* synthetic */ Object e(r rVar, Iterable iterable) {
        rVar.f84597c.D(iterable);
        return null;
    }

    public static /* synthetic */ Object f(r rVar, pp.p pVar, int i11) {
        rVar.f84598d.b(pVar, i11 + 1);
        return null;
    }

    public static /* synthetic */ Object g(r rVar, pp.p pVar, long j11) {
        rVar.f84597c.t1(pVar, rVar.f84601g.a() + j11);
        return null;
    }

    public static /* synthetic */ Object h(r rVar, Map map) {
        rVar.getClass();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            rVar.f84603i.k(((Integer) r0.getValue()).intValue(), c.b.INVALID_PAYLOD, (String) ((Map.Entry) it.next()).getKey());
        }
        return null;
    }

    public static /* synthetic */ void i(final r rVar, final pp.p pVar, final int i11, Runnable runnable) {
        rVar.getClass();
        try {
            try {
                yp.a aVar = rVar.f84600f;
                final xp.d dVar = rVar.f84597c;
                Objects.requireNonNull(dVar);
                aVar.f(new a.InterfaceC1332a() { // from class: wp.i
                    @Override // yp.a.InterfaceC1332a
                    public final Object h() {
                        return Integer.valueOf(dVar.C());
                    }
                });
                if (rVar.k()) {
                    rVar.l(pVar, i11);
                } else {
                    rVar.f84600f.f(new a.InterfaceC1332a() { // from class: wp.j
                        @Override // yp.a.InterfaceC1332a
                        public final Object h() {
                            return r.f(this.f84576a, pVar, i11);
                        }
                    });
                }
                runnable.run();
            } catch (SynchronizationException unused) {
                rVar.f84598d.b(pVar, i11 + 1);
                runnable.run();
            }
        } catch (Throwable th2) {
            runnable.run();
            throw th2;
        }
    }

    public pp.i j(qp.m mVar) {
        yp.a aVar = this.f84600f;
        final xp.c cVar = this.f84603i;
        Objects.requireNonNull(cVar);
        return mVar.a(pp.i.a().i(this.f84601g.a()).o(this.f84602h.a()).n("GDT_CLIENT_METRICS").h(new pp.h(np.c.b("proto"), ((sp.a) aVar.f(new a.InterfaceC1332a() { // from class: wp.h
            @Override // yp.a.InterfaceC1332a
            public final Object h() {
                return cVar.g();
            }
        })).f())).d());
    }

    boolean k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f84595a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public qp.g l(final pp.p pVar, int i11) {
        qp.g gVarB;
        qp.m mVarA = this.f84596b.a(pVar.b());
        qp.g gVarE = qp.g.e(0L);
        final long j11 = 0;
        while (((Boolean) this.f84600f.f(new a.InterfaceC1332a() { // from class: wp.k
            @Override // yp.a.InterfaceC1332a
            public final Object h() {
                return Boolean.valueOf(this.f84579a.f84597c.M1(pVar));
            }
        })).booleanValue()) {
            final Iterable iterable = (Iterable) this.f84600f.f(new a.InterfaceC1332a() { // from class: wp.l
                @Override // yp.a.InterfaceC1332a
                public final Object h() {
                    return this.f84581a.f84597c.A1(pVar);
                }
            });
            if (!iterable.iterator().hasNext()) {
                return gVarE;
            }
            if (mVarA == null) {
                tp.a.b("Uploader", "Unknown backend for %s, deleting event batch for it...", pVar);
                gVarB = qp.g.a();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((xp.k) it.next()).b());
                }
                if (pVar.e()) {
                    arrayList.add(j(mVarA));
                }
                gVarB = mVarA.b(qp.f.a().b(arrayList).c(pVar.c()).a());
            }
            gVarE = gVarB;
            if (gVarE.c() == g.a.TRANSIENT_ERROR) {
                final pp.p pVar2 = pVar;
                this.f84600f.f(new a.InterfaceC1332a() { // from class: wp.m
                    @Override // yp.a.InterfaceC1332a
                    public final Object h() {
                        return r.b(this.f84583a, iterable, pVar2, j11);
                    }
                });
                this.f84598d.a(pVar2, i11 + 1, true);
                return gVarE;
            }
            pp.p pVar3 = pVar;
            this.f84600f.f(new a.InterfaceC1332a() { // from class: wp.n
                @Override // yp.a.InterfaceC1332a
                public final Object h() {
                    return r.e(this.f84587a, iterable);
                }
            });
            if (gVarE.c() == g.a.OK) {
                long jMax = Math.max(j11, gVarE.b());
                if (pVar3.e()) {
                    this.f84600f.f(new a.InterfaceC1332a() { // from class: wp.o
                        @Override // yp.a.InterfaceC1332a
                        public final Object h() {
                            return r.c(this.f84589a);
                        }
                    });
                }
                j11 = jMax;
            } else if (gVarE.c() == g.a.INVALID_PAYLOAD) {
                final HashMap map = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String strN = ((xp.k) it2.next()).b().n();
                    if (map.containsKey(strN)) {
                        map.put(strN, Integer.valueOf(((Integer) map.get(strN)).intValue() + 1));
                    } else {
                        map.put(strN, 1);
                    }
                }
                this.f84600f.f(new a.InterfaceC1332a() { // from class: wp.p
                    @Override // yp.a.InterfaceC1332a
                    public final Object h() {
                        return r.h(this.f84590a, map);
                    }
                });
            }
            pVar = pVar3;
        }
        final pp.p pVar4 = pVar;
        this.f84600f.f(new a.InterfaceC1332a() { // from class: wp.q
            @Override // yp.a.InterfaceC1332a
            public final Object h() {
                return r.g(this.f84592a, pVar4, j11);
            }
        });
        return gVarE;
    }

    public void m(final pp.p pVar, final int i11, final Runnable runnable) {
        this.f84599e.execute(new Runnable() { // from class: wp.g
            @Override // java.lang.Runnable
            public final void run() {
                r.i(this.f84570a, pVar, i11, runnable);
            }
        });
    }
}
