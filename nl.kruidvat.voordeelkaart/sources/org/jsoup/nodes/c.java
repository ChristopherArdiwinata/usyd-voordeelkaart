package org.jsoup.nodes;

import org.jsoup.nodes.f;

/* JADX INFO: compiled from: CDataNode.java */
/* JADX INFO: loaded from: classes6.dex */
public class c extends z {
    public c(String str) {
        super(str);
    }

    @Override // org.jsoup.nodes.z
    /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
    public c q() {
        return (c) super.q();
    }

    @Override // org.jsoup.nodes.z, org.jsoup.nodes.t
    public String J() {
        return "#cdata";
    }

    @Override // org.jsoup.nodes.z, org.jsoup.nodes.t
    void Q(aj0.g gVar, f.a aVar) {
        gVar.b("<![CDATA[").b(y0()).b("]]>");
    }
}
