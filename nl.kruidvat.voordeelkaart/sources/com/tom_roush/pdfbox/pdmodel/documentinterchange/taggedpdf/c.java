package com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf;

import g20.j;

/* JADX INFO: compiled from: PDFourColours.java */
/* JADX INFO: loaded from: classes5.dex */
public class c implements l20.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g20.a f21660a;

    public c() {
        g20.a aVar = new g20.a();
        this.f21660a = aVar;
        j jVar = j.f31167c;
        aVar.A0(jVar);
        aVar.A0(jVar);
        aVar.A0(jVar);
        aVar.A0(jVar);
    }

    private s20.f c(int i11) {
        g20.b bVarR1 = this.f21660a.R1(i11);
        if (bVarR1 instanceof g20.a) {
            return new s20.f((g20.a) bVarR1);
        }
        return null;
    }

    private void h(int i11, s20.f fVar) {
        this.f21660a.W1(i11, fVar == null ? j.f31167c : fVar.a());
    }

    public s20.f a() {
        return c(1);
    }

    public s20.f b() {
        return c(0);
    }

    public s20.f d() {
        return c(3);
    }

    @Override // l20.c
    public g20.b d0() {
        return this.f21660a;
    }

    public s20.f e() {
        return c(2);
    }

    public void f(s20.f fVar) {
        h(1, fVar);
    }

    public void g(s20.f fVar) {
        h(0, fVar);
    }

    public void i(s20.f fVar) {
        h(3, fVar);
    }

    public void j(s20.f fVar) {
        h(2, fVar);
    }

    public c(g20.a aVar) {
        this.f21660a = aVar;
        if (aVar.size() < 4) {
            for (int size = aVar.size() - 1; size < 4; size++) {
                this.f21660a.A0(j.f31167c);
            }
        }
    }
}
