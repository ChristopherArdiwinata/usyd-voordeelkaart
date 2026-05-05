package y40;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Nodes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f89899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f89900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<w> f89901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u f89902d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public u f89903e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<d> f89904f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<b0> f89905g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<a50.i> f89906h;

    public v(int i11, String name) {
        kotlin.jvm.internal.s.i(name, "name");
        this.f89899a = i11;
        this.f89900b = name;
        this.f89901c = new ArrayList(0);
        this.f89904f = new ArrayList(0);
        this.f89905g = new ArrayList(0);
        List<a50.n> listC = a50.n.f856a.c();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listC.iterator();
        while (it.hasNext()) {
            ((a50.n) it.next()).a();
        }
        this.f89906h = arrayList;
    }

    public final List<d> a() {
        return this.f89904f;
    }

    public final int b() {
        return this.f89899a;
    }

    public final List<w> c() {
        return this.f89901c;
    }

    public final List<b0> d() {
        return this.f89905g;
    }

    public final void e(u uVar) {
        kotlin.jvm.internal.s.i(uVar, "<set-?>");
        this.f89903e = uVar;
    }

    public final void f(int i11) {
        this.f89899a = i11;
    }

    public final void g(u uVar) {
        kotlin.jvm.internal.s.i(uVar, "<set-?>");
        this.f89902d = uVar;
    }
}
