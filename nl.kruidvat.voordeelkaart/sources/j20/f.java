package j20;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: PDFParser.java */
/* JADX INFO: loaded from: classes5.dex */
public class f extends b {
    public f(i20.f fVar, String str, InputStream inputStream, String str2, i20.h hVar) throws IOException {
        super(fVar, str, inputStream, str2);
        this.f40956l = fVar.length();
        T0(hVar);
    }

    private void T0(i20.h hVar) {
        String property = System.getProperty("com.tom_roush.pdfbox.pdfparser.nonSequentialPDFParser.eofLookupRange");
        if (property != null) {
            try {
                P0(Integer.parseInt(property));
            } catch (NumberFormatException unused) {
                Log.w("PdfBox-Android", "System property com.tom_roush.pdfbox.pdfparser.nonSequentialPDFParser.eofLookupRange does not contain an integer value, but: '" + property + "'");
            }
        }
        this.f40946c = new g20.e(hVar);
    }

    public k20.b S0() throws IOException {
        k20.b bVar = new k20.b(e0(), this.f40950f, d0());
        bVar.z(f0());
        return bVar;
    }

    protected void U0() throws IOException {
        g20.d dVarM0 = M0();
        g20.b bVarB0 = B0(dVarM0);
        if (!(bVarB0 instanceof g20.d)) {
            throw new IOException("Expected root dictionary, but got this: " + bVarB0);
        }
        g20.d dVar = (g20.d) bVarB0;
        if (l0()) {
            g20.i iVar = g20.i.Oa;
            if (!dVar.A0(iVar)) {
                dVar.x2(iVar, g20.i.J2);
            }
        }
        q0(dVar, null);
        g20.b bVarU1 = dVarM0.U1(g20.i.f30996k6);
        if (bVarU1 instanceof g20.d) {
            q0((g20.d) bVarU1, null);
        }
        W(dVar);
        if (!(dVar.U1(g20.i.f31053p8) instanceof g20.d)) {
            throw new IOException("Page tree root must be a dictionary");
        }
        this.f40946c.R1();
        this.f40958n = true;
    }

    public void V0() throws IOException {
        try {
            if (!y0() && !s0()) {
                throw new IOException("Error: Header doesn't contain versioninfo");
            }
            if (this.f40958n) {
                return;
            }
            U0();
        } catch (Throwable th2) {
            g20.e eVar = this.f40946c;
            if (eVar != null) {
                i20.a.b(eVar);
                this.f40946c = null;
            }
            throw th2;
        }
    }
}
