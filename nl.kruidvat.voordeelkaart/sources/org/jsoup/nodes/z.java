package org.jsoup.nodes;

import org.jsoup.nodes.f;

/* JADX INFO: compiled from: TextNode.java */
/* JADX INFO: loaded from: classes6.dex */
public class z extends s {
    public z(String str) {
        super(str);
    }

    static boolean B0(StringBuilder sb2) {
        return sb2.length() != 0 && sb2.charAt(sb2.length() - 1) == ' ';
    }

    @Override // org.jsoup.nodes.t
    public String J() {
        return "#text";
    }

    @Override // org.jsoup.nodes.t
    void Q(aj0.g gVar, f.a aVar) {
        o.l(gVar, s0(), aVar, 1);
    }

    @Override // org.jsoup.nodes.t
    public String toString() {
        return O();
    }

    @Override // org.jsoup.nodes.t
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public z q() {
        return (z) super.q();
    }

    public String y0() {
        return s0();
    }

    public boolean z0() {
        return aj0.t.j(s0());
    }
}
