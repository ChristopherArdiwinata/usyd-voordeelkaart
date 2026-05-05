package y40;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o0;
import q50.b;

/* JADX INFO: compiled from: Nodes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class s {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f89871s = {o0.f(new kotlin.jvm.internal.z(s.class, "_hasSetter", "get_hasSetter()Z", 0)), o0.f(new kotlin.jvm.internal.z(s.class, "_hasGetter", "get_hasGetter()Z", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f89872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f89873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z40.a f89874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final z40.a f89875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t f89876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private t f89877f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<w> f89878g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private u f89879h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<d> f89880i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List<u> f89881j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List<y> f89882k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private y f89883l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public u f89884m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final List<b0> f89885n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final List<d> f89886o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List<d> f89887p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List<d> f89888q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List<a50.h> f89889r;

    public s(int i11, String name, int i12, int i13) {
        kotlin.jvm.internal.s.i(name, "name");
        this.f89872a = i11;
        this.f89873b = name;
        b.C0970b HAS_SETTER = q50.b.C;
        kotlin.jvm.internal.s.h(HAS_SETTER, "HAS_SETTER");
        this.f89874c = z40.c.g(new z40.d(HAS_SETTER));
        b.C0970b HAS_GETTER = q50.b.B;
        kotlin.jvm.internal.s.h(HAS_GETTER, "HAS_GETTER");
        this.f89875d = z40.c.g(new z40.d(HAS_GETTER));
        t tVar = new t(i12);
        q(true);
        this.f89876e = tVar;
        this.f89877f = l() ? new t(i13) : null;
        this.f89878g = new ArrayList(0);
        this.f89880i = new ArrayList(0);
        this.f89881j = new ArrayList(0);
        this.f89882k = new ArrayList();
        this.f89885n = new ArrayList(0);
        this.f89886o = new ArrayList(0);
        this.f89887p = new ArrayList(0);
        this.f89888q = new ArrayList(0);
        List<a50.n> listC = a50.n.f856a.c();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listC, 10));
        Iterator<T> it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add(((a50.n) it.next()).i());
        }
        this.f89889r = arrayList;
    }

    private final boolean l() {
        return this.f89874c.a(this, f89871s[0]);
    }

    private final void q(boolean z11) {
        this.f89875d.b(this, f89871s[1], z11);
    }

    public final List<d> a() {
        return this.f89886o;
    }

    public final List<d> b() {
        return this.f89887p;
    }

    public final List<y> c() {
        return this.f89882k;
    }

    public final List<d> d() {
        return this.f89888q;
    }

    public final List<d> e() {
        return this.f89880i;
    }

    public final List<a50.h> f() {
        return this.f89889r;
    }

    public final int g() {
        return this.f89872a;
    }

    public final t h() {
        return this.f89876e;
    }

    public final t i() {
        return this.f89877f;
    }

    public final List<w> j() {
        return this.f89878g;
    }

    public final List<b0> k() {
        return this.f89885n;
    }

    public final void m(int i11) {
        this.f89872a = i11;
    }

    public final void n(u uVar) {
        this.f89879h = uVar;
    }

    public final void o(u uVar) {
        kotlin.jvm.internal.s.i(uVar, "<set-?>");
        this.f89884m = uVar;
    }

    public final void p(y yVar) {
        this.f89883l = yVar;
    }
}
