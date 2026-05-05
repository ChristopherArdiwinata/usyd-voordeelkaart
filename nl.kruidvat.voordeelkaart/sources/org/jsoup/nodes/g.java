package org.jsoup.nodes;

import org.jsoup.nodes.f;

/* JADX INFO: compiled from: DocumentType.java */
/* JADX INFO: loaded from: classes6.dex */
public class g extends s {
    public g(String str, String str2, String str3) {
        super(str);
        zi0.b.i(str2);
        zi0.b.i(str3);
        i().b("name", str).b("publicId", str2).b("systemId", str3);
        E0();
    }

    private void E0() {
        if (x0("publicId")) {
            i().b("pubSysKey", "PUBLIC");
        } else if (x0("systemId")) {
            i().b("pubSysKey", "SYSTEM");
        }
    }

    private boolean x0(String str) {
        return !aj0.t.j(c(str));
    }

    public void B0(String str) {
        if (str != null) {
            d("pubSysKey", str);
        }
    }

    @Override // org.jsoup.nodes.t
    public String J() {
        return "#doctype";
    }

    @Override // org.jsoup.nodes.t
    void Q(aj0.g gVar, f.a aVar) {
        if (aVar.m() != f.a.EnumC0907a.html || x0("publicId") || x0("systemId")) {
            gVar.b("<!DOCTYPE");
        } else {
            gVar.b("<!doctype");
        }
        if (x0("name")) {
            gVar.b(" ").b(c("name"));
        }
        if (x0("pubSysKey")) {
            gVar.b(" ").b(c("pubSysKey"));
        }
        if (x0("publicId")) {
            gVar.b(" \"").b(c("publicId")).a('\"');
        }
        if (x0("systemId")) {
            gVar.b(" \"").b(c("systemId")).a('\"');
        }
        gVar.a('>');
    }

    public String y0() {
        return c("name");
    }

    public String z0() {
        return c("publicId");
    }
}
