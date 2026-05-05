package s40;

import d60.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: LazyPackageViewDescriptorImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public class x extends m implements p40.u0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f67289h = {kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(x.class, "fragments", "getFragments()Ljava/util/List;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(x.class, "empty", "getEmpty()Z", 0))};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f0 f67290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t50.c f67291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j60.i f67292e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final j60.i f67293f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d60.k f67294g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(f0 module, t50.c fqName, j60.n storageManager) {
        super(q40.h.f62446x0.b(), fqName.g());
        kotlin.jvm.internal.s.i(module, "module");
        kotlin.jvm.internal.s.i(fqName, "fqName");
        kotlin.jvm.internal.s.i(storageManager, "storageManager");
        this.f67290c = module;
        this.f67291d = fqName;
        this.f67292e = storageManager.f(new u(this));
        this.f67293f = storageManager.f(new v(this));
        this.f67294g = new d60.i(storageManager, new w(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean K0(x xVar) {
        return p40.s0.b(xVar.A0().L0(), xVar.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List L0(x xVar) {
        return p40.s0.c(xVar.A0().L0(), xVar.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d60.k P0(x xVar) {
        if (xVar.isEmpty()) {
            return k.b.f23280b;
        }
        List<p40.n0> listF0 = xVar.f0();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listF0, 10));
        Iterator<T> it = listF0.iterator();
        while (it.hasNext()) {
            arrayList.add(((p40.n0) it.next()).m());
        }
        List listQ0 = kotlin.collections.u.Q0(arrayList, new p0(xVar.A0(), xVar.e()));
        return d60.b.f23233d.a("package view scope for " + xVar.e() + " in " + xVar.A0().getName(), listQ0);
    }

    @Override // p40.m
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public p40.u0 b() {
        if (e().c()) {
            return null;
        }
        return A0().p0(e().d());
    }

    protected final boolean N0() {
        return ((Boolean) j60.m.a(this.f67293f, this, f67289h[1])).booleanValue();
    }

    @Override // p40.u0
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
    public f0 A0() {
        return this.f67290c;
    }

    @Override // p40.u0
    public t50.c e() {
        return this.f67291d;
    }

    public boolean equals(Object obj) {
        p40.u0 u0Var = obj instanceof p40.u0 ? (p40.u0) obj : null;
        return u0Var != null && kotlin.jvm.internal.s.e(e(), u0Var.e()) && kotlin.jvm.internal.s.e(A0(), u0Var.A0());
    }

    @Override // p40.u0
    public List<p40.n0> f0() {
        return (List) j60.m.a(this.f67292e, this, f67289h[0]);
    }

    public int hashCode() {
        return (A0().hashCode() * 31) + e().hashCode();
    }

    @Override // p40.u0
    public boolean isEmpty() {
        return N0();
    }

    @Override // p40.u0
    public d60.k m() {
        return this.f67294g;
    }

    @Override // p40.m
    public <R, D> R r0(p40.o<R, D> visitor, D d11) {
        kotlin.jvm.internal.s.i(visitor, "visitor");
        return visitor.d(this, d11);
    }
}
