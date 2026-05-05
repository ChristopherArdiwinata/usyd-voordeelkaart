package org.jsoup.nodes;

import org.jsoup.nodes.f;

/* JADX INFO: compiled from: Comment.java */
/* JADX INFO: loaded from: classes6.dex */
public class d extends s {
    public d(String str) {
        super(str);
    }

    @Override // org.jsoup.nodes.t
    public String J() {
        return "#comment";
    }

    @Override // org.jsoup.nodes.t
    void Q(aj0.g gVar, f.a aVar) {
        gVar.b("<!--").b(y0()).b("-->");
    }

    @Override // org.jsoup.nodes.t
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public d q() {
        return (d) super.q();
    }

    public String y0() {
        return s0();
    }
}
