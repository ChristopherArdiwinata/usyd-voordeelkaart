package com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf;

/* JADX INFO: compiled from: PDArtifactMarkedContent.java */
/* JADX INFO: loaded from: classes5.dex */
public class a extends com.tom_roush.pdfbox.pdmodel.documentinterchange.markedcontent.a {
    public a(g20.d dVar) {
        super(g20.i.f30914d1, dVar);
    }

    private boolean p(String str) {
        g20.a aVar = (g20.a) k().U1(g20.i.Z1);
        if (aVar != null) {
            for (int i11 = 0; i11 < aVar.size(); i11++) {
                if (str.equals(aVar.c1(i11))) {
                    return true;
                }
            }
        }
        return false;
    }

    public l20.g m() {
        g20.a aVar = (g20.a) k().U1(g20.i.f30959h2);
        if (aVar != null) {
            return new l20.g(aVar);
        }
        return null;
    }

    public String n() {
        return k().i2(g20.i.f30978ia);
    }

    public String o() {
        return k().i2(g20.i.Oa);
    }

    public boolean q() {
        return p("Bottom");
    }

    public boolean r() {
        return p("Left");
    }

    public boolean s() {
        return p("Right");
    }

    public boolean t() {
        return p("Top");
    }
}
