package vp;

import java.util.concurrent.Executor;
import java.util.logging.Logger;
import javax.inject.Inject;
import np.k;
import pp.p;
import pp.u;
import qp.m;
import wp.x;
import yp.a;

/* JADX INFO: compiled from: DefaultScheduler.java */
/* JADX INFO: loaded from: classes4.dex */
public class c implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f81506f = Logger.getLogger(u.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f81507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f81508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final qp.e f81509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final xp.d f81510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final yp.a f81511e;

    @Inject
    public c(Executor executor, qp.e eVar, x xVar, xp.d dVar, yp.a aVar) {
        this.f81508b = executor;
        this.f81509c = eVar;
        this.f81507a = xVar;
        this.f81510d = dVar;
        this.f81511e = aVar;
    }

    public static /* synthetic */ Object b(c cVar, p pVar, pp.i iVar) {
        cVar.f81510d.E1(pVar, iVar);
        cVar.f81507a.b(pVar, 1);
        return null;
    }

    public static /* synthetic */ void c(final c cVar, final p pVar, k kVar, pp.i iVar) {
        cVar.getClass();
        try {
            m mVarA = cVar.f81509c.a(pVar.b());
            if (mVarA == null) {
                String str = String.format("Transport backend '%s' is not registered", pVar.b());
                f81506f.warning(str);
                kVar.a(new IllegalArgumentException(str));
            } else {
                final pp.i iVarA = mVarA.a(iVar);
                cVar.f81511e.f(new a.InterfaceC1332a() { // from class: vp.b
                    @Override // yp.a.InterfaceC1332a
                    public final Object h() {
                        return c.b(this.f81503a, pVar, iVarA);
                    }
                });
                kVar.a(null);
            }
        } catch (Exception e11) {
            f81506f.warning("Error scheduling event " + e11.getMessage());
            kVar.a(e11);
        }
    }

    @Override // vp.e
    public void a(final p pVar, final pp.i iVar, final k kVar) {
        this.f81508b.execute(new Runnable() { // from class: vp.a
            @Override // java.lang.Runnable
            public final void run() {
                c.c(this.f81499a, pVar, kVar, iVar);
            }
        });
    }
}
