package x20;

import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: PDAnnotation.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements l20.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g20.d f85666a;

    public a(g20.d dVar) {
        this.f85666a = dVar;
        g20.i iVar = g20.i.Oa;
        g20.b bVarU1 = dVar.U1(iVar);
        if (bVarU1 == null) {
            dVar.x2(iVar, g20.i.F);
            return;
        }
        if (g20.i.F.equals(bVarU1)) {
            return;
        }
        Log.w("PdfBox-Android", "Annotation has type " + bVarU1 + ", further mayhem may follow");
    }

    public static a a(g20.b bVar) throws IOException {
        if (!(bVar instanceof g20.d)) {
            throw new IOException("Error: Unknown annotation type " + bVar);
        }
        g20.d dVar = (g20.d) bVar;
        String strI2 = dVar.i2(g20.i.f30978ia);
        if ("FileAttachment".equals(strI2)) {
            return new b(dVar);
        }
        if ("Line".equals(strI2)) {
            return new c(dVar);
        }
        if (com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.L.equals(strI2)) {
            return new d(dVar);
        }
        if ("Popup".equals(strI2)) {
            return new f(dVar);
        }
        if ("Stamp".equals(strI2)) {
            return new g(dVar);
        }
        if (com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.e.f21716l.equals(strI2) || com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.e.f21710f.equals(strI2)) {
            return new h(dVar);
        }
        if ("Text".equals(strI2)) {
            return new i(dVar);
        }
        if ("Highlight".equals(strI2) || com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.C2.equals(strI2) || "Squiggly".equals(strI2) || "StrikeOut".equals(strI2)) {
            return new j(dVar);
        }
        if ("Widget".equals(strI2)) {
            return new l(dVar);
        }
        if ("FreeText".equals(strI2) || "Polygon".equals(strI2) || "PolyLine".equals(strI2) || "Caret".equals(strI2) || "Ink".equals(strI2) || "Sound".equals(strI2)) {
            return new e(dVar);
        }
        k kVar = new k(dVar);
        Log.d("PdfBox-Android", "Unknown or unsupported annotation subtype " + strI2);
        return kVar;
    }

    @Override // l20.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g20.d d0() {
        return this.f85666a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            return ((a) obj).d0().equals(d0());
        }
        return false;
    }

    public int hashCode() {
        return this.f85666a.hashCode();
    }
}
