package d20;

import a30.c;
import a30.e;
import android.util.Log;
import com.tom_roush.pdfbox.contentstream.operator.MissingOperandException;
import com.tom_roush.pdfbox.contentstream.operator.state.EmptyGraphicsStackException;
import com.tom_roush.pdfbox.filter.MissingImageReaderException;
import com.tom_roush.pdfbox.pdmodel.MissingResourceException;
import g20.k;
import g20.o;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import k20.d;
import k20.f;
import l20.g;
import o20.b0;
import o20.q;

/* JADX INFO: compiled from: PDFStreamEngine.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f23011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f23012c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f f23014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f23015f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f23016g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private c f23017h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, e20.c> f23010a = new HashMap(80);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Deque<w20.b> f23013d = new ArrayDeque();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f23018i = 0;

    protected b() {
    }

    private void d(g gVar) {
        if (gVar != null) {
            w20.b bVarH = h();
            bVarH.d(gVar.n(bVarH.b()));
        }
    }

    private void n(d dVar) {
        if (dVar == null) {
            throw new IllegalArgumentException("Page cannot be null");
        }
        this.f23015f = dVar;
        this.f23013d.clear();
        this.f23013d.push(new w20.b(dVar.g()));
        this.f23011b = null;
        this.f23012c = null;
        this.f23014e = null;
        this.f23017h = dVar.a();
    }

    private void p(f fVar) {
        this.f23014e = fVar;
    }

    private void t(a aVar) throws IOException {
        f fVarW = w(aVar);
        Deque<w20.b> dequeZ = z();
        c cVar = this.f23017h;
        w20.b bVarH = h();
        bVarH.b().c(aVar.a());
        this.f23017h = bVarH.b().clone();
        d(aVar.b());
        try {
            u(aVar);
        } finally {
            this.f23017h = cVar;
            x(dequeZ);
            p(fVarW);
        }
    }

    private void u(a aVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        j20.g gVar = new j20.g(aVar);
        for (Object objO = gVar.O(); objO != null; objO = gVar.O()) {
            if (objO instanceof e20.b) {
                q((e20.b) objO, arrayList);
                arrayList.clear();
            } else {
                arrayList.add((g20.b) objO);
            }
        }
    }

    private f w(a aVar) {
        f fVar = this.f23014e;
        f fVarD = aVar.d();
        if (fVarD != null) {
            this.f23014e = fVarD;
            return fVar;
        }
        if (this.f23014e == null) {
            f fVarD2 = this.f23015f.d();
            this.f23014e = fVarD2;
            if (fVarD2 == null) {
                this.f23014e = new f();
            }
        }
        return fVar;
    }

    public void A() {
        Deque<w20.b> deque = this.f23013d;
        deque.push(deque.peek().clone());
    }

    public void B(c cVar) {
        this.f23012c = cVar;
    }

    public void C(c cVar) {
        this.f23011b = cVar;
    }

    public void D(t20.a aVar) throws IOException {
        if (this.f23015f == null) {
            throw new IllegalStateException("No current page, call #processChildStream(PDContentStream, PDPage) instead");
        }
        if (aVar.d0().Q2() > 0) {
            t(aVar);
        }
    }

    protected void E(c cVar, q qVar, int i11, e eVar) throws IOException {
        F(cVar, qVar, i11, qVar.u(i11), eVar);
    }

    protected abstract void F(c cVar, q qVar, int i11, String str, e eVar) throws IOException;

    protected void G(byte[] bArr) throws IOException {
        float fB;
        w20.b bVarH = h();
        w20.d dVarC = bVarH.c();
        q qVarC = dVarC.c();
        if (qVarC == null) {
            Log.w("PdfBox-Android", "No current font, will use default");
            qVarC = b0.H;
        }
        float fD = dVarC.d();
        float fE = dVarC.e() / 100.0f;
        float fB2 = dVarC.b();
        c cVar = new c(fD * fE, 0.0f, 0.0f, fD, 0.0f, dVarC.j());
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        while (byteArrayInputStream.available() > 0) {
            int iAvailable = byteArrayInputStream.available();
            int iT = qVarC.t(byteArrayInputStream);
            float fA = 0.0f;
            float fK = (iAvailable - byteArrayInputStream.available() == 1 && iT == 32) ? dVarC.k() + 0.0f : 0.0f;
            c cVarS = cVar.s(this.f23011b).s(bVarH.b());
            if (qVarC.p()) {
                cVarS.x(qVarC.i(iT));
            }
            e eVarC = qVarC.c(iT);
            E(cVarS, qVarC, iT, eVarC);
            if (qVarC.p()) {
                fB = (eVarC.b() * fD) + fB2 + fK;
            } else {
                fA = ((eVarC.a() * fD) + fB2 + fK) * fE;
                fB = 0.0f;
            }
            this.f23011b.c(c.o(fA, fB));
        }
    }

    public void H(byte[] bArr) throws IOException {
        G(bArr);
    }

    public void I(g20.a aVar) throws IOException {
        float f11;
        w20.d dVarC = h().c();
        float fD = dVarC.d();
        float fE = dVarC.e() / 100.0f;
        q qVarC = dVarC.c();
        boolean zP = qVarC != null ? qVarC.p() : false;
        for (g20.b bVar : aVar) {
            if (bVar instanceof k) {
                float fR0 = ((k) bVar).r0();
                float f12 = 0.0f;
                if (zP) {
                    f11 = ((-fR0) / 1000.0f) * fD;
                } else {
                    f12 = ((-fR0) / 1000.0f) * fD * fE;
                    f11 = 0.0f;
                }
                b(f12, f11);
            } else if (bVar instanceof o) {
                G(((o) bVar).r0());
            } else if (bVar instanceof g20.a) {
                Log.e("PdfBox-Android", "Nested arrays are not allowed in an array for TJ operation: " + bVar);
            } else {
                Log.e("PdfBox-Android", "Unknown type " + bVar.getClass().getSimpleName() + " in array for TJ operation: " + bVar);
            }
        }
    }

    public void J(t20.b bVar) throws IOException {
        v(bVar);
    }

    public final void a(e20.c cVar) {
        cVar.d(this);
        this.f23010a.put(cVar.b(), cVar);
    }

    protected void b(float f11, float f12) throws IOException {
        this.f23011b.c(c.o(f11, f12));
    }

    public void e() {
        int i11 = this.f23018i - 1;
        this.f23018i = i11;
        if (i11 < 0) {
            Log.e("PdfBox-Android", "level is " + this.f23018i);
        }
    }

    public int g() {
        return this.f23013d.size();
    }

    public w20.b h() {
        return this.f23013d.peek();
    }

    public int i() {
        return this.f23018i;
    }

    public f j() {
        return this.f23014e;
    }

    public c k() {
        return this.f23012c;
    }

    public c l() {
        return this.f23011b;
    }

    public void m() {
        this.f23018i++;
    }

    protected void o(e20.b bVar, List<g20.b> list, IOException iOException) throws IOException {
        if ((iOException instanceof MissingOperandException) || (iOException instanceof MissingResourceException) || (iOException instanceof MissingImageReaderException)) {
            Log.e("PdfBox-Android", iOException.getMessage());
        } else if (iOException instanceof EmptyGraphicsStackException) {
            Log.w("PdfBox-Android", iOException.getMessage());
        } else {
            if (!bVar.b().equals("Do")) {
                throw iOException;
            }
            Log.w("PdfBox-Android", iOException.getMessage());
        }
    }

    protected void q(e20.b bVar, List<g20.b> list) throws IOException {
        e20.c cVar = this.f23010a.get(bVar.b());
        if (cVar == null) {
            K(bVar, list);
            return;
        }
        cVar.d(this);
        try {
            cVar.c(bVar, list);
        } catch (IOException e11) {
            o(bVar, list, e11);
        }
    }

    public void r(String str, List<g20.b> list) throws IOException {
        q(e20.b.c(str), list);
    }

    public void s(d dVar) throws IOException {
        n(dVar);
        if (dVar.k()) {
            this.f23016g = true;
            t(dVar);
            this.f23016g = false;
        }
    }

    protected void v(t20.b bVar) throws IOException {
        if (this.f23015f == null) {
            throw new IllegalStateException("No current page, call #processChildStream(PDContentStream, PDPage) instead");
        }
        f fVarW = w(bVar);
        Deque<w20.b> dequeZ = z();
        c cVar = this.f23017h;
        w20.b bVarH = h();
        this.f23017h = bVarH.b().clone();
        bVarH.b().c(bVar.a());
        bVarH.k(r20.a.f64450a);
        bVarH.i(1.0d);
        bVarH.r(1.0d);
        bVarH.x(null);
        d(bVar.b());
        try {
            u(bVar);
        } finally {
            this.f23017h = cVar;
            x(dequeZ);
            p(fVarW);
        }
    }

    protected final void x(Deque<w20.b> deque) {
        this.f23013d = deque;
    }

    public void y() {
        this.f23013d.pop();
    }

    protected final Deque<w20.b> z() {
        Deque<w20.b> deque = this.f23013d;
        ArrayDeque arrayDeque = new ArrayDeque(1);
        this.f23013d = arrayDeque;
        arrayDeque.add(deque.peek().clone());
        return deque;
    }

    public void c() throws IOException {
    }

    public void f() throws IOException {
    }

    protected void K(e20.b bVar, List<g20.b> list) throws IOException {
    }
}
