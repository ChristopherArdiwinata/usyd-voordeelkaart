package o20;

import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: PDFontFactory.java */
/* JADX INFO: loaded from: classes5.dex */
public final class s {
    static m a(g20.d dVar, z zVar) throws IOException {
        g20.i iVar = g20.i.Oa;
        g20.i iVar2 = g20.i.f31072r5;
        g20.i iVarR1 = dVar.R1(iVar, iVar2);
        if (!iVar2.equals(iVarR1)) {
            throw new IOException("Expected 'Font' dictionary but found '" + iVarR1.A0() + "'");
        }
        g20.i iVarD1 = dVar.d1(g20.i.f30978ia);
        if (g20.i.V2.equals(iVarD1)) {
            return new n(dVar, zVar);
        }
        if (g20.i.W2.equals(iVarD1)) {
            return new o(dVar, zVar);
        }
        throw new IOException("Invalid font type: " + iVarR1);
    }

    public static q b(g20.d dVar) throws IOException {
        return c(dVar, null);
    }

    public static q c(g20.d dVar, k20.h hVar) throws IOException {
        g20.i iVar = g20.i.Oa;
        g20.i iVar2 = g20.i.f31072r5;
        g20.i iVarR1 = dVar.R1(iVar, iVar2);
        if (!iVar2.equals(iVarR1)) {
            Log.e("PdfBox-Android", "Expected 'Font' dictionary but found '" + iVarR1.A0() + "'");
        }
        g20.i iVarD1 = dVar.d1(g20.i.f30978ia);
        if (g20.i.Qa.equals(iVarD1)) {
            g20.b bVarU1 = dVar.U1(g20.i.f31093t5);
            return ((bVarU1 instanceof g20.d) && ((g20.d) bVarU1).A0(g20.i.f31135x5)) ? new a0(dVar) : new b0(dVar);
        }
        if (g20.i.f31085s7.equals(iVarD1)) {
            g20.b bVarU12 = dVar.U1(g20.i.f31093t5);
            return ((bVarU12 instanceof g20.d) && ((g20.d) bVarU12).A0(g20.i.f31135x5)) ? new a0(dVar) : new u(dVar);
        }
        if (g20.i.Ka.equals(iVarD1)) {
            return new y(dVar);
        }
        if (g20.i.Ra.equals(iVarD1)) {
            return new e0(dVar, hVar);
        }
        if (g20.i.Pa.equals(iVarD1)) {
            return new z(dVar);
        }
        if (g20.i.V2.equals(iVarD1)) {
            throw new IOException("Type 0 descendant font not allowed");
        }
        if (g20.i.W2.equals(iVarD1)) {
            throw new IOException("Type 2 descendant font not allowed");
        }
        Log.w("PdfBox-Android", "Invalid font subtype '" + iVarD1 + "'");
        return new b0(dVar);
    }
}
