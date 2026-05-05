package x10;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: TTFParser.java */
/* JADX INFO: loaded from: classes5.dex */
public class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f85107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f85108b;

    public d0() {
        this(false);
    }

    private void f(g0 g0Var) throws IOException {
        for (e0 e0Var : g0Var.C0()) {
            if (!e0Var.a()) {
                g0Var.d1(e0Var);
            }
        }
        boolean zContainsKey = g0Var.f85122d.containsKey("CFF ");
        boolean z11 = a() && zContainsKey;
        if (g0Var.I() == null) {
            throw new IOException("'head' table is mandatory");
        }
        if (g0Var.S() == null) {
            throw new IOException("'hhea' table is mandatory");
        }
        if (g0Var.d0() == null) {
            throw new IOException("'maxp' table is mandatory");
        }
        if (g0Var.p0() == null && !this.f85107a) {
            throw new IOException("'post' table is mandatory");
        }
        if (!z11) {
            String str = zContainsKey ? "; this an OpenType CFF font, but we expected a TrueType font here" : "";
            if (g0Var.b0() == null) {
                throw new IOException("'loca' table is mandatory" + str);
            }
            if (g0Var.A() == null) {
                throw new IOException("'glyf' table is mandatory" + str);
            }
        }
        if (g0Var.h0() == null && !this.f85107a) {
            throw new IOException("'name' table is mandatory");
        }
        if (g0Var.a0() == null) {
            throw new IOException("'hmtx' table is mandatory");
        }
        if (!this.f85107a && g0Var.z() == null) {
            throw new IOException("'cmap' table is mandatory");
        }
    }

    private e0 h(g0 g0Var, c0 c0Var) throws IOException {
        String strE = c0Var.E(4);
        e0 eVar = strE.equals("cmap") ? new e(g0Var) : strE.equals("glyf") ? new i(g0Var) : strE.equals("head") ? new j(g0Var) : strE.equals("hhea") ? new k(g0Var) : strE.equals("hmtx") ? new l(g0Var) : strE.equals("loca") ? new m(g0Var) : strE.equals("maxp") ? new p(g0Var) : strE.equals("name") ? new s(g0Var) : strE.equals("OS/2") ? new t(g0Var) : strE.equals("post") ? new y(g0Var) : strE.equals("DSIG") ? new f(g0Var) : strE.equals("kern") ? new o(g0Var) : strE.equals("vhea") ? new h0(g0Var) : strE.equals("vmtx") ? new i0(g0Var) : strE.equals("VORG") ? new j0(g0Var) : strE.equals("GSUB") ? new h(g0Var) : g(g0Var, strE);
        eVar.i(strE);
        eVar.f(c0Var.b0());
        eVar.h(c0Var.b0());
        eVar.g(c0Var.b0());
        if (eVar.b() != 0 || strE.equals("glyf")) {
            return eVar;
        }
        return null;
    }

    protected boolean a() {
        return false;
    }

    g0 b(c0 c0Var) {
        return new g0(c0Var);
    }

    public g0 c(File file) throws IOException {
        z zVar = new z(file, "r");
        try {
            return e(zVar);
        } catch (IOException e11) {
            zVar.close();
            throw e11;
        }
    }

    public g0 d(InputStream inputStream) throws IOException {
        return e(new q(inputStream));
    }

    g0 e(c0 c0Var) throws IOException {
        g0 g0VarB = b(c0Var);
        g0VarB.R1(c0Var.k());
        int iD0 = c0Var.d0();
        c0Var.d0();
        c0Var.d0();
        c0Var.d0();
        for (int i11 = 0; i11 < iD0; i11++) {
            e0 e0VarH = h(g0VarB, c0Var);
            if (e0VarH != null) {
                if (e0VarH.c() + e0VarH.b() > g0VarB.o0()) {
                    Log.w("PdfBox-Android", "Skip table '" + e0VarH.d() + "' which goes past the file size; offset: " + e0VarH.c() + ", size: " + e0VarH.b() + ", font size: " + g0VarB.o0());
                } else {
                    g0VarB.s(e0VarH);
                }
            }
        }
        if (!this.f85108b) {
            f(g0VarB);
        }
        return g0VarB;
    }

    protected e0 g(g0 g0Var, String str) {
        return new e0(g0Var);
    }

    public d0(boolean z11) {
        this(z11, false);
    }

    public d0(boolean z11, boolean z12) {
        this.f85107a = z11;
        this.f85108b = z12;
    }
}
