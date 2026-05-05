package p40;

import java.util.Collection;
import java.util.List;
import k60.g2;
import k60.i2;
import p40.a;
import p40.b;

/* JADX INFO: compiled from: FunctionDescriptor.java */
/* JADX INFO: loaded from: classes5.dex */
public interface z extends b {

    /* JADX INFO: compiled from: FunctionDescriptor.java */
    public interface a<D extends z> {
        a<D> a();

        a<D> b(List<s1> list);

        D build();

        a<D> c(b.a aVar);

        <V> a<D> d(a.InterfaceC0933a<V> interfaceC0933a, V v11);

        a<D> e(q40.h hVar);

        a<D> f(g2 g2Var);

        a<D> g();

        a<D> h();

        a<D> i(t50.f fVar);

        a<D> j(b bVar);

        a<D> k(k60.t0 t0Var);

        a<D> l(m mVar);

        a<D> m();

        a<D> n(u uVar);

        a<D> o(boolean z11);

        a<D> p(List<l1> list);

        a<D> q(b1 b1Var);

        a<D> r(e0 e0Var);

        a<D> s(b1 b1Var);

        a<D> t();
    }

    boolean B0();

    boolean E0();

    boolean G0();

    @Override // p40.b, p40.a, p40.m
    z a();

    @Override // p40.n, p40.m
    m b();

    z c(i2 i2Var);

    @Override // p40.b, p40.a
    Collection<? extends z> d();

    boolean h();

    boolean h0();

    boolean isSuspend();

    z n0();

    a<? extends z> t();

    boolean y();
}
