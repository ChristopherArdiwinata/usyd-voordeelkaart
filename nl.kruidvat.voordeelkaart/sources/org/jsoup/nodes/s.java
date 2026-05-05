package org.jsoup.nodes;

import java.util.List;

/* JADX INFO: compiled from: LeafNode.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class s extends t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Object f58777d;

    public s() {
        this.f58777d = "";
    }

    private void u0() {
        if (C()) {
            return;
        }
        String str = (String) this.f58777d;
        b bVar = new b();
        this.f58777d = bVar;
        bVar.G(J(), str);
    }

    @Override // org.jsoup.nodes.t
    protected final boolean C() {
        return this.f58777d instanceof b;
    }

    @Override // org.jsoup.nodes.t
    public String M() {
        return s0();
    }

    @Override // org.jsoup.nodes.t
    public String a(String str) {
        u0();
        return super.a(str);
    }

    @Override // org.jsoup.nodes.t
    public String c(String str) {
        return !C() ? J().equals(str) ? (String) this.f58777d : "" : super.c(str);
    }

    @Override // org.jsoup.nodes.t
    public t d(String str, String str2) {
        if (!C() && str.equals(J())) {
            this.f58777d = str2;
            return this;
        }
        u0();
        super.d(str, str2);
        return this;
    }

    @Override // org.jsoup.nodes.t
    public final b i() {
        u0();
        return (b) this.f58777d;
    }

    @Override // org.jsoup.nodes.t
    public String j() {
        m mVar = this.f58779a;
        return mVar != null ? mVar.j() : "";
    }

    @Override // org.jsoup.nodes.t
    public int n() {
        return 0;
    }

    String s0() {
        return c(J());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.jsoup.nodes.t
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public s r(t tVar) {
        s sVar = (s) super.r(tVar);
        if (C()) {
            sVar.f58777d = ((b) this.f58777d).clone();
        }
        return sVar;
    }

    @Override // org.jsoup.nodes.t
    protected List<t> w() {
        return t.f58778c;
    }

    @Override // org.jsoup.nodes.t
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public m T() {
        return this.f58779a;
    }

    protected s(String str) {
        zi0.b.i(str);
        this.f58777d = str;
    }

    @Override // org.jsoup.nodes.t
    public t v() {
        return this;
    }

    @Override // org.jsoup.nodes.t
    protected void t(String str) {
    }
}
