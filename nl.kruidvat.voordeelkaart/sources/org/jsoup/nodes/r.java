package org.jsoup.nodes;

import org.jsoup.select.Selector;

/* JADX INFO: compiled from: FormElement.java */
/* JADX INFO: loaded from: classes6.dex */
public class r extends m {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final org.jsoup.select.d f58775l = Selector.a(aj0.t.r(aj0.k.f2376a, ", "));

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final cj0.d f58776k;

    public r(org.jsoup.parser.s sVar, String str, b bVar) {
        super(sVar, str, bVar);
        this.f58776k = new cj0.d();
    }

    public r C1(m mVar) {
        this.f58776k.add(mVar);
        return this;
    }

    @Override // org.jsoup.nodes.m, org.jsoup.nodes.t
    /* JADX INFO: renamed from: D1, reason: merged with bridge method [inline-methods] */
    public r q() {
        return (r) super.q();
    }

    @Override // org.jsoup.nodes.t
    protected void Z(t tVar) {
        super.Z(tVar);
        this.f58776k.remove(tVar);
    }
}
