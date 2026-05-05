package y40;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Nodes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f89892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f89893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<x> f89894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private u f89895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private u f89896e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private q f89897f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<a50.j> f89898g;

    public u(int i11) {
        this.f89892a = i11;
        this.f89894c = new ArrayList(0);
        List<a50.n> listC = a50.n.f856a.c();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listC, 10));
        Iterator<T> it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add(((a50.n) it.next()).j());
        }
        this.f89898g = arrayList;
    }

    public final List<x> a() {
        return this.f89894c;
    }

    public final g b() {
        g gVar = this.f89893b;
        if (gVar != null) {
            return gVar;
        }
        kotlin.jvm.internal.s.y("classifier");
        return null;
    }

    public final List<a50.j> c() {
        return this.f89898g;
    }

    public final int d() {
        return this.f89892a;
    }

    public final void e(u uVar) {
        this.f89895d = uVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.s.e(u.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.metadata.KmType");
        u uVar = (u) obj;
        return this.f89892a == uVar.f89892a && kotlin.jvm.internal.s.e(b(), uVar.b()) && kotlin.jvm.internal.s.e(this.f89894c, uVar.f89894c) && kotlin.jvm.internal.s.e(this.f89896e, uVar.f89896e) && kotlin.jvm.internal.s.e(this.f89895d, uVar.f89895d) && kotlin.jvm.internal.s.e(this.f89897f, uVar.f89897f) && kotlin.jvm.internal.s.e(this.f89898g, uVar.f89898g);
    }

    public final void f(g gVar) {
        kotlin.jvm.internal.s.i(gVar, "<set-?>");
        this.f89893b = gVar;
    }

    public final void g(int i11) {
        this.f89892a = i11;
    }

    public final void h(q qVar) {
        this.f89897f = qVar;
    }

    public int hashCode() {
        return (((this.f89892a * 31) + b().hashCode()) * 31) + this.f89894c.hashCode();
    }

    public final void i(u uVar) {
        this.f89896e = uVar;
    }

    public u() {
        this(0);
    }
}
