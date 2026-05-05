package org.jsoup.parser;

import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import org.jsoup.nodes.y;
import org.jsoup.parser.i0;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: TreeBuilder.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected r f58918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    l f58919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    m0 f58920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    org.jsoup.nodes.f f58921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList<org.jsoup.nodes.m> f58922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f58923f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    i0 f58924g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    q f58925h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    h0 f58926i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    cj0.h f58927j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private i0.h f58928k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final i0.g f58929l = new i0.g(this);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f58930m;

    o0() {
    }

    void a() {
        l lVar = this.f58919b;
        if (lVar == null) {
            return;
        }
        lVar.close();
        this.f58919b = null;
        this.f58920c = null;
        this.f58922e = null;
    }

    abstract List<org.jsoup.nodes.t> b();

    org.jsoup.nodes.m c() {
        int size = this.f58922e.size();
        return size > 0 ? this.f58922e.get(size - 1) : this.f58921d;
    }

    boolean d(String str) {
        org.jsoup.nodes.m mVarC;
        return this.f58922e.size() != 0 && (mVarC = c()) != null && mVarC.N().equals(str) && mVarC.u1().l().equals("http://www.w3.org/1999/xhtml");
    }

    boolean e(String str, String str2) {
        org.jsoup.nodes.m mVarC;
        return this.f58922e.size() != 0 && (mVarC = c()) != null && mVarC.N().equals(str) && mVarC.u1().l().equals(str2);
    }

    String f() {
        return "http://www.w3.org/1999/xhtml";
    }

    abstract q g();

    h0 h() {
        return h0.o();
    }

    void i(String str, Object... objArr) {
        p pVarC = this.f58918a.c();
        if (pVarC.a()) {
            pVarC.add(new o(this.f58919b, str, objArr));
        }
    }

    void j(Reader reader, String str, r rVar) {
        zi0.b.k(reader, "input");
        zi0.b.k(str, "baseUri");
        zi0.b.i(rVar);
        org.jsoup.nodes.f fVar = new org.jsoup.nodes.f(rVar.b(), str);
        this.f58921d = fVar;
        fVar.I1(rVar);
        this.f58918a = rVar;
        this.f58925h = rVar.n();
        this.f58919b = new l(reader);
        this.f58930m = rVar.j();
        this.f58919b.q2(rVar.i() || this.f58930m);
        if (rVar.i()) {
            rVar.c().clear();
        }
        this.f58920c = new m0(this);
        this.f58922e = new ArrayList<>(32);
        this.f58926i = rVar.o();
        i0.h hVar = new i0.h(this);
        this.f58928k = hVar;
        this.f58924g = hVar;
        this.f58923f = str;
        n(this.f58921d);
    }

    abstract void k(org.jsoup.nodes.m mVar);

    abstract o0 l();

    void m(org.jsoup.nodes.t tVar) {
        z(tVar, false);
        cj0.h hVar = this.f58927j;
        if (hVar != null) {
            hVar.a(tVar, this.f58922e.size());
        }
    }

    void n(org.jsoup.nodes.t tVar) {
        z(tVar, true);
        cj0.h hVar = this.f58927j;
        if (hVar != null) {
            hVar.c(tVar, this.f58922e.size());
        }
    }

    org.jsoup.nodes.f o(Reader reader, String str, r rVar) {
        j(reader, str, rVar);
        v();
        return this.f58921d;
    }

    List<org.jsoup.nodes.t> p(Reader reader, org.jsoup.nodes.m mVar, String str, r rVar) {
        j(reader, str, rVar);
        k(mVar);
        v();
        return b();
    }

    org.jsoup.nodes.m q() {
        org.jsoup.nodes.m mVarRemove = this.f58922e.remove(this.f58922e.size() - 1);
        m(mVarRemove);
        return mVarRemove;
    }

    abstract boolean r(i0 i0Var);

    boolean s(String str) {
        i0 i0Var = this.f58924g;
        i0.g gVar = this.f58929l;
        return i0Var == gVar ? r(new i0.g(this).G(str)) : r(gVar.o().G(str));
    }

    boolean t(String str) {
        i0.h hVar = this.f58928k;
        return this.f58924g == hVar ? r(new i0.h(this).G(str)) : r(hVar.o().G(str));
    }

    final void u(org.jsoup.nodes.m mVar) {
        this.f58922e.add(mVar);
        n(mVar);
    }

    void v() {
        while (w()) {
        }
        a();
    }

    boolean w() {
        if (this.f58924g.f58808a != i0.j.EOF) {
            i0 i0VarW = this.f58920c.w();
            this.f58924g = i0VarW;
            r(i0VarW);
            i0VarW.o();
            return true;
        }
        ArrayList<org.jsoup.nodes.m> arrayList = this.f58922e;
        if (arrayList == null) {
            return false;
        }
        if (!arrayList.isEmpty()) {
            q();
            return true;
        }
        m(this.f58921d);
        this.f58922e = null;
        return true;
    }

    s x(String str, String str2, String str3, q qVar) {
        return this.f58926i.u(str, str2, str3, qVar.f());
    }

    s y(i0.i iVar) {
        return this.f58926i.u(iVar.F(), iVar.f58820e, f(), this.f58925h.f());
    }

    void z(org.jsoup.nodes.t tVar, boolean z11) {
        if (this.f58930m) {
            i0 i0Var = this.f58924g;
            int iP = i0Var.p();
            int iF = i0Var.f();
            if (tVar instanceof org.jsoup.nodes.m) {
                org.jsoup.nodes.m mVar = (org.jsoup.nodes.m) tVar;
                if (i0Var.l()) {
                    if (mVar.Q0().a()) {
                        return;
                    } else {
                        iP = this.f58919b.k2();
                    }
                } else if (!z11 ? !(mVar.u1().e() || mVar.u1().k() || (i0Var.m() && mVar.N().equals(i0Var.d().f58820e))) : !(i0Var.n() && mVar.N().equals(i0Var.e().f58820e))) {
                }
                iF = iP;
            }
            tVar.i().Q(z11 ? "jsoup.start" : "jsoup.end", new org.jsoup.nodes.y(new y.b(iP, this.f58919b.Y1(iP), this.f58919b.d0(iP)), new y.b(iF, this.f58919b.Y1(iF), this.f58919b.d0(iF))));
        }
    }
}
