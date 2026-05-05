package com.tom_roush.pdfbox.pdmodel.documentinterchange.logicalstructure;

/* JADX INFO: compiled from: PDMarkedContentReference.java */
/* JADX INFO: loaded from: classes5.dex */
public class d implements l20.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f21641b = "MCR";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g20.d f21642a;

    public d() {
        g20.d dVar = new g20.d();
        this.f21642a = dVar;
        dVar.C2(g20.i.Oa, f21641b);
    }

    @Override // l20.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public g20.d d0() {
        return this.f21642a;
    }

    public int b() {
        return d0().b2(g20.i.f30986j7);
    }

    public k20.d c() {
        g20.d dVar = (g20.d) d0().U1(g20.i.E8);
        if (dVar != null) {
            return new k20.d(dVar);
        }
        return null;
    }

    public void d(int i11) {
        d0().v2(g20.i.f30986j7, i11);
    }

    public void e(k20.d dVar) {
        d0().y2(g20.i.E8, dVar);
    }

    public String toString() {
        return "mcid=" + b();
    }

    public d(g20.d dVar) {
        this.f21642a = dVar;
    }
}
