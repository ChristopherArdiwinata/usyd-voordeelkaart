package wp;

import java.util.Iterator;
import java.util.concurrent.Executor;
import javax.inject.Inject;
import yp.a;

/* JADX INFO: compiled from: WorkInitializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f84615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final xp.d f84616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x f84617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final yp.a f84618d;

    @Inject
    v(Executor executor, xp.d dVar, x xVar, yp.a aVar) {
        this.f84615a = executor;
        this.f84616b = dVar;
        this.f84617c = xVar;
        this.f84618d = aVar;
    }

    public static /* synthetic */ Object a(v vVar) {
        Iterator<pp.p> it = vVar.f84616b.R().iterator();
        while (it.hasNext()) {
            vVar.f84617c.b(it.next(), 1);
        }
        return null;
    }

    public void c() {
        this.f84615a.execute(new Runnable() { // from class: wp.t
            @Override // java.lang.Runnable
            public final void run() {
                v vVar = this.f84613a;
                vVar.f84618d.f(new a.InterfaceC1332a() { // from class: wp.u
                    @Override // yp.a.InterfaceC1332a
                    public final Object h() {
                        return v.a(vVar);
                    }
                });
            }
        });
    }
}
