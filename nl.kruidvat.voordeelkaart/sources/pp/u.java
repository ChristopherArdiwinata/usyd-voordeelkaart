package pp;

import android.content.Context;
import java.util.Collections;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import pp.i;

/* JADX INFO: compiled from: TransportRuntime.java */
/* JADX INFO: loaded from: classes4.dex */
@Singleton
public class u implements t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile v f61865e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zp.a f61866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zp.a f61867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final vp.e f61868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final wp.r f61869d;

    @Inject
    u(zp.a aVar, zp.a aVar2, vp.e eVar, wp.r rVar, wp.v vVar) {
        this.f61866a = aVar;
        this.f61867b = aVar2;
        this.f61868c = eVar;
        this.f61869d = rVar;
        vVar.c();
    }

    private i b(o oVar) {
        i.a aVarG = i.a().i(this.f61866a.a()).o(this.f61867b.a()).n(oVar.g()).h(new h(oVar.b(), oVar.d())).g(oVar.c().a());
        if (oVar.c().e() != null && oVar.c().e().a() != null) {
            aVarG.l(oVar.c().e().a());
        }
        oVar.c().b();
        return aVarG.d();
    }

    public static u c() {
        v vVar = f61865e;
        if (vVar != null) {
            return vVar.f();
        }
        throw new IllegalStateException("Not initialized!");
    }

    private static Set<np.c> d(f fVar) {
        return fVar instanceof g ? Collections.unmodifiableSet(((g) fVar).a()) : Collections.singleton(np.c.b("proto"));
    }

    public static void f(Context context) {
        if (f61865e == null) {
            synchronized (u.class) {
                try {
                    if (f61865e == null) {
                        f61865e = e.a().a(context).build();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // pp.t
    public void a(o oVar, np.k kVar) {
        this.f61868c.a(oVar.f().f(oVar.c().d()), b(oVar), kVar);
    }

    public wp.r e() {
        return this.f61869d;
    }

    public np.j g(f fVar) {
        return new q(d(fVar), p.a().b(fVar.getName()).c(fVar.getExtras()).a(), this);
    }
}
