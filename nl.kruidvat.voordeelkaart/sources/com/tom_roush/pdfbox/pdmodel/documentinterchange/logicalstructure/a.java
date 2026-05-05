package com.tom_roush.pdfbox.pdmodel.documentinterchange.logicalstructure;

/* JADX INFO: compiled from: PDAttributeObject.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a extends l20.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g f21639b;

    public a() {
    }

    protected static String b(float[] fArr) {
        StringBuilder sb2 = new StringBuilder("[");
        for (int i11 = 0; i11 < fArr.length; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(fArr[i11]);
        }
        sb2.append(']');
        return sb2.toString();
    }

    protected static String c(Object[] objArr) {
        StringBuilder sb2 = new StringBuilder("[");
        for (int i11 = 0; i11 < objArr.length; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(objArr[i11]);
        }
        sb2.append(']');
        return sb2.toString();
    }

    public static a d(g20.d dVar) {
        String strI2 = dVar.i2(g20.i.I7);
        return j.f21649c.equals(strI2) ? new j(dVar) : com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.e.f21708d.equals(strI2) ? new com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.e(dVar) : com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.f.f21719d.equals(strI2) ? new com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.f(dVar) : "Table".equals(strI2) ? new com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.h(dVar) : com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.f21664d.equals(strI2) ? new com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d(dVar) : (com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.b.W2.equals(strI2) || com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.b.X2.equals(strI2) || com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.b.Y2.equals(strI2) || com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.b.Z2.equals(strI2) || com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.b.f21657a3.equals(strI2) || com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.b.f21658b3.equals(strI2) || com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.b.f21659c3.equals(strI2)) ? new com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.b(dVar) : new b(dVar);
    }

    private g f() {
        return this.f21639b;
    }

    private boolean h(g20.b bVar, g20.b bVar2) {
        return bVar == null ? bVar2 != null : !bVar.equals(bVar2);
    }

    public String e() {
        return d0().i2(g20.i.I7);
    }

    public boolean g() {
        return d0().size() == 1 && e() != null;
    }

    protected void i() {
        if (f() != null) {
            f().v(this);
        }
    }

    protected void j(g20.b bVar, g20.b bVar2) {
        if (h(bVar, bVar2)) {
            i();
        }
    }

    protected void k(String str) {
        d0().C2(g20.i.I7, str);
    }

    protected void l(g gVar) {
        this.f21639b = gVar;
    }

    public String toString() {
        return "O=" + e();
    }

    public a(g20.d dVar) {
        super(dVar);
    }
}
