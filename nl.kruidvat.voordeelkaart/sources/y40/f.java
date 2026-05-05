package y40;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Nodes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f89813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f89814b;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f89821i;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f89826n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private u f89827o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final List<a50.b> f89831s;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<w> f89815c = new ArrayList(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<u> f89816d = new ArrayList(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<r> f89817e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<s> f89818f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<v> f89819g = new ArrayList(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<i> f89820h = new ArrayList(1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List<String> f89822j = new ArrayList(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List<String> f89823k = new ArrayList(0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<p> f89824l = new ArrayList(0);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List<String> f89825m = new ArrayList(0);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List<d> f89828p = new ArrayList(0);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List<u> f89829q = new ArrayList(0);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List<b0> f89830r = new ArrayList(0);

    public f() {
        List<a50.n> listC = a50.n.f856a.c();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listC, 10));
        Iterator<T> it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add(((a50.n) it.next()).e());
        }
        this.f89831s = arrayList;
    }

    @Override // y40.k
    public List<s> a() {
        return this.f89818f;
    }

    @Override // y40.k
    public List<v> b() {
        return this.f89819g;
    }

    @Override // y40.k
    public List<r> c() {
        return this.f89817e;
    }

    public final List<d> d() {
        return this.f89828p;
    }

    public final List<i> e() {
        return this.f89820h;
    }

    public final List<u> f() {
        return this.f89829q;
    }

    public final List<String> g() {
        return this.f89823k;
    }

    public final List<a50.b> h() {
        return this.f89831s;
    }

    public final int i() {
        return this.f89813a;
    }

    public final u j() {
        return this.f89827o;
    }

    public final List<p> k() {
        return this.f89824l;
    }

    public final String l() {
        String str = this.f89814b;
        if (str != null) {
            return str;
        }
        kotlin.jvm.internal.s.y("name");
        return null;
    }

    public final List<String> m() {
        return this.f89822j;
    }

    public final List<String> n() {
        return this.f89825m;
    }

    public final List<u> o() {
        return this.f89816d;
    }

    public final List<w> p() {
        return this.f89815c;
    }

    public final List<b0> q() {
        return this.f89830r;
    }

    public final void r(String str) {
        this.f89821i = str;
    }

    public final void s(int i11) {
        this.f89813a = i11;
    }

    public final void t(String str) {
        this.f89826n = str;
    }

    public final void u(u uVar) {
        this.f89827o = uVar;
    }

    public final void v(String str) {
        kotlin.jvm.internal.s.i(str, "<set-?>");
        this.f89814b = str;
    }
}
