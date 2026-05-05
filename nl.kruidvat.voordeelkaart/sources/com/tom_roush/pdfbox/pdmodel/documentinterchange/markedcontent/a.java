package com.tom_roush.pdfbox.pdmodel.documentinterchange.markedcontent;

import g20.d;
import g20.i;
import java.util.ArrayList;
import java.util.List;
import z20.c;

/* JADX INFO: compiled from: PDMarkedContent.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f21653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f21654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<Object> f21655c;

    public a(i iVar, d dVar) {
        this.f21653a = iVar == null ? null : iVar.A0();
        this.f21654b = dVar;
        this.f21655c = new ArrayList();
    }

    public static a d(i iVar, d dVar) {
        return i.f30914d1.equals(iVar) ? new com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.a(dVar) : new a(iVar, dVar);
    }

    public void a(a aVar) {
        g().add(aVar);
    }

    public void b(c cVar) {
        g().add(cVar);
    }

    public void c(q20.d dVar) {
        g().add(dVar);
    }

    public String e() {
        if (k() == null) {
            return null;
        }
        return k().m2(i.f30991k);
    }

    public String f() {
        if (k() == null) {
            return null;
        }
        return k().m2(i.C);
    }

    public List<Object> g() {
        return this.f21655c;
    }

    public String h() {
        if (k() == null) {
            return null;
        }
        return k().m2(i.F4);
    }

    public String i() {
        if (k() == null) {
            return null;
        }
        return k().i2(i.D6);
    }

    public int j() {
        if (k() == null) {
            return -1;
        }
        return k().b2(i.f30986j7);
    }

    public d k() {
        return this.f21654b;
    }

    public String l() {
        return this.f21653a;
    }

    public String toString() {
        return "tag=" + this.f21653a + ", properties=" + this.f21654b + ", contents=" + this.f21655c;
    }
}
