package org.jsoup.nodes;

import org.jsoup.nodes.f;

/* JADX INFO: compiled from: DataNode.java */
/* JADX INFO: loaded from: classes6.dex */
public class e extends s {
    public e(String str) {
        super(str);
    }

    @Override // org.jsoup.nodes.t
    public String J() {
        return "#data";
    }

    @Override // org.jsoup.nodes.t
    void Q(aj0.g gVar, f.a aVar) {
        String strY0 = y0();
        if (aVar.m() != f.a.EnumC0907a.xml || strY0.contains("<![CDATA[")) {
            gVar.b(strY0);
            return;
        }
        if (U("script")) {
            gVar.b("//<![CDATA[\n").b(strY0).b("\n//]]>");
        } else if (U("style")) {
            gVar.b("/*<![CDATA[*/\n").b(strY0).b("\n/*]]>*/");
        } else {
            gVar.b("<![CDATA[").b(strY0).b("]]>");
        }
    }

    @Override // org.jsoup.nodes.t
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public e q() {
        return (e) super.q();
    }

    public String y0() {
        return s0();
    }
}
