package y40;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Nodes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f89858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f89859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<w> f89860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private u f89861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<d> f89862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<u> f89863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<y> f89864g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<y> f89865h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public u f89866i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List<b0> f89867j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private j f89868k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<d> f89869l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List<a50.g> f89870m;

    public r(int i11, String name) {
        kotlin.jvm.internal.s.i(name, "name");
        this.f89858a = i11;
        this.f89859b = name;
        this.f89860c = new ArrayList(0);
        this.f89862e = new ArrayList(0);
        this.f89863f = new ArrayList(0);
        this.f89864g = new ArrayList();
        this.f89865h = new ArrayList();
        this.f89867j = new ArrayList(0);
        this.f89869l = new ArrayList(0);
        List<a50.n> listC = a50.n.f856a.c();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listC, 10));
        Iterator<T> it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add(((a50.n) it.next()).m());
        }
        this.f89870m = arrayList;
    }

    public final List<d> a() {
        return this.f89869l;
    }

    public final List<y> b() {
        return this.f89865h;
    }

    public final List<d> c() {
        return this.f89862e;
    }

    public final List<a50.g> d() {
        return this.f89870m;
    }

    public final int e() {
        return this.f89858a;
    }

    public final List<w> f() {
        return this.f89860c;
    }

    public final List<y> g() {
        return this.f89864g;
    }

    public final List<b0> h() {
        return this.f89867j;
    }

    public final void i(j jVar) {
        this.f89868k = jVar;
    }

    public final void j(int i11) {
        this.f89858a = i11;
    }

    public final void k(u uVar) {
        this.f89861d = uVar;
    }

    public final void l(u uVar) {
        kotlin.jvm.internal.s.i(uVar, "<set-?>");
        this.f89866i = uVar;
    }
}
