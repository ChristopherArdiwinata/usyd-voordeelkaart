package ro;

import io.h;
import io.k;
import io.r;
import java.util.List;
import java.util.Map;
import java.util.Set;
import so.f;
import yo.e0;

/* JADX INFO: compiled from: BeanDescription.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final k f66104a;

    protected c(k kVar) {
        this.f66104a = kVar;
    }

    public abstract boolean A();

    public abstract Object B(boolean z11);

    public boolean C() {
        return s().t();
    }

    public boolean D() {
        return this.f66104a.M();
    }

    public abstract yo.k a();

    public abstract yo.k b();

    public abstract List<yo.u> c();

    public abstract yo.f d();

    public abstract Class<?>[] e();

    public abstract ip.j<Object, Object> f();

    public abstract k.d g(k.d dVar);

    public abstract Map<Object, yo.k> h();

    public abstract yo.k i();

    public abstract yo.k j();

    public abstract yo.l k(String str, Class<?>[] clsArr);

    public abstract Class<?> l();

    public abstract f.a m();

    public abstract List<yo.u> n();

    public abstract r.b o(r.b bVar);

    public abstract ip.j<Object, Object> p();

    public Class<?> q() {
        return this.f66104a.q();
    }

    public abstract ip.b r();

    public abstract yo.d s();

    public abstract List<yo.f> t();

    public abstract List<yo.c<yo.f, h.a>> u();

    public abstract List<yo.l> v();

    public abstract List<yo.c<yo.l, h.a>> w();

    public abstract Set<String> x();

    public abstract e0 y();

    public k z() {
        return this.f66104a;
    }
}
