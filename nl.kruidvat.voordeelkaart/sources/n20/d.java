package n20;

import g20.o;
import java.io.IOException;

/* JADX INFO: compiled from: PDEncryption.java */
/* JADX INFO: loaded from: classes5.dex */
public class d implements l20.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g20.d f50870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.tom_roush.pdfbox.pdmodel.encryption.e f50871b = h.f50878c.b(d());

    public d(g20.d dVar) {
        this.f50870a = dVar;
    }

    @Override // l20.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public g20.d d0() {
        return this.f50870a;
    }

    public c b(g20.i iVar) {
        g20.b bVarU1 = this.f50870a.U1(g20.i.O2);
        if (!(bVarU1 instanceof g20.d)) {
            return null;
        }
        g20.b bVarU12 = ((g20.d) bVarU1).U1(iVar);
        if (bVarU12 instanceof g20.d) {
            return new c((g20.d) bVarU12);
        }
        return null;
    }

    public c c() {
        return b(g20.i.Q3);
    }

    public final String d() {
        return this.f50870a.i2(g20.i.f30973i5);
    }

    public int e() {
        return this.f50870a.c2(g20.i.L6, 40);
    }

    public byte[] f() throws IOException {
        o oVar = (o) this.f50870a.U1(g20.i.Q7);
        if (oVar != null) {
            return oVar.r0();
        }
        return null;
    }

    public byte[] g() throws IOException {
        o oVar = (o) this.f50870a.U1(g20.i.I7);
        if (oVar != null) {
            return oVar.r0();
        }
        return null;
    }

    public int h() {
        return this.f50870a.c2(g20.i.f30998k8, 0);
    }

    public byte[] i() throws IOException {
        o oVar = (o) this.f50870a.U1(g20.i.B8);
        if (oVar != null) {
            return oVar.r0();
        }
        return null;
    }

    public int j() {
        return this.f50870a.c2(g20.i.V8, 0);
    }

    public com.tom_roush.pdfbox.pdmodel.encryption.e k() throws IOException {
        com.tom_roush.pdfbox.pdmodel.encryption.e eVar = this.f50871b;
        if (eVar != null) {
            return eVar;
        }
        throw new IOException("No security handler for filter " + d());
    }

    public c l() {
        return b(g20.i.U9);
    }

    public g20.i m() {
        g20.i iVar = (g20.i) this.f50870a.U1(g20.i.X9);
        return iVar == null ? g20.i.f30887a6 : iVar;
    }

    public g20.i n() {
        g20.i iVar = (g20.i) this.f50870a.U1(g20.i.Y9);
        return iVar == null ? g20.i.f30887a6 : iVar;
    }

    public byte[] o() throws IOException {
        o oVar = (o) this.f50870a.U1(g20.i.Ta);
        if (oVar != null) {
            return oVar.r0();
        }
        return null;
    }

    public byte[] p() throws IOException {
        o oVar = (o) this.f50870a.U1(g20.i.Sa);
        if (oVar != null) {
            return oVar.r0();
        }
        return null;
    }

    public int q() {
        return this.f50870a.c2(g20.i.f30902bb, 0);
    }

    public boolean r() {
        g20.b bVarU1 = this.f50870a.U1(g20.i.T4);
        if (bVarU1 instanceof g20.c) {
            return ((g20.c) bVarU1).A0();
        }
        return true;
    }
}
