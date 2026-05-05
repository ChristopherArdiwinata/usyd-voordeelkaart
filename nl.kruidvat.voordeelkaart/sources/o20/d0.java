package o20;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: PDType3CharProc.java */
/* JADX INFO: loaded from: classes5.dex */
public final class d0 implements l20.c, d20.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0 f55573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g20.n f55574b;

    public d0(e0 e0Var, g20.n nVar) {
        this.f55573a = e0Var;
        this.f55574b = nVar;
    }

    private float i(e20.b bVar, List<g20.b> list) throws IOException {
        if (!bVar.b().equals("d0") && !bVar.b().equals("d1")) {
            throw new IOException("First operator must be d0 or d1");
        }
        g20.b bVar2 = list.get(0);
        if (bVar2 instanceof g20.k) {
            return ((g20.k) bVar2).r0();
        }
        throw new IOException("Unexpected argument type: " + bVar2.getClass().getName());
    }

    @Override // d20.a
    public a30.c a() {
        return this.f55573a.e();
    }

    @Override // d20.a
    public l20.g b() {
        return this.f55573a.I();
    }

    @Override // d20.a
    public InputStream c() throws IOException {
        return this.f55574b.J2();
    }

    @Override // d20.a
    public k20.f d() {
        g20.n nVar = this.f55574b;
        g20.i iVar = g20.i.f30988j9;
        if (!nVar.A0(iVar)) {
            return this.f55573a.J();
        }
        Log.w("PdfBox-Android", "Using resources dictionary found in charproc entry");
        Log.w("PdfBox-Android", "This should have been in the font or in the page dictionary");
        return new k20.f((g20.d) this.f55574b.U1(iVar));
    }

    @Override // l20.c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public g20.n d0() {
        return this.f55574b;
    }

    public l20.h f() {
        return new l20.h(this.f55574b);
    }

    public l20.g g() throws IOException {
        ArrayList arrayList = new ArrayList();
        j20.g gVar = new j20.g(this);
        for (Object objO = gVar.O(); objO != null; objO = gVar.O()) {
            if (objO instanceof e20.b) {
                if (!((e20.b) objO).b().equals("d1") || arrayList.size() != 6) {
                    return null;
                }
                for (int i11 = 0; i11 < 6; i11++) {
                    if (!(arrayList.get(i11) instanceof g20.k)) {
                        return null;
                    }
                }
                float fR0 = ((g20.k) arrayList.get(2)).r0();
                float fR02 = ((g20.k) arrayList.get(3)).r0();
                return new l20.g(fR0, fR02, ((g20.k) arrayList.get(4)).r0() - fR0, ((g20.k) arrayList.get(5)).r0() - fR02);
            }
            arrayList.add((g20.b) objO);
        }
        return null;
    }

    public float h() throws IOException {
        ArrayList arrayList = new ArrayList();
        j20.g gVar = new j20.g(this);
        for (Object objO = gVar.O(); objO != null; objO = gVar.O()) {
            if (objO instanceof e20.b) {
                return i((e20.b) objO, arrayList);
            }
            arrayList.add((g20.b) objO);
        }
        throw new IOException("Unexpected end of stream");
    }
}
