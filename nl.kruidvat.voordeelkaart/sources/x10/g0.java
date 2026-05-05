package x10;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: TrueTypeFont.java */
/* JADX INFO: loaded from: classes5.dex */
public class g0 implements r10.b, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f85119a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c0 f85123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, Integer> f85124f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f85120b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f85121c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Map<String, e0> f85122d = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<String> f85125g = new ArrayList();

    g0(c0 c0Var) {
        this.f85123e = c0Var;
    }

    private d D0(boolean z11) throws IOException {
        e eVarZ = z();
        if (eVarZ == null) {
            if (!z11) {
                return null;
            }
            throw new IOException("The TrueType font " + getName() + " does not contain a 'cmap' table");
        }
        d dVarK = eVarZ.k(0, 4);
        if (dVarK == null) {
            dVarK = eVarZ.k(3, 10);
        }
        if (dVarK == null) {
            dVarK = eVarZ.k(0, 3);
        }
        if (dVarK == null) {
            dVarK = eVarZ.k(3, 1);
        }
        if (dVarK == null) {
            dVarK = eVarZ.k(3, 0);
        }
        if (dVarK == null) {
            if (z11) {
                throw new IOException("The TrueType font does not contain a Unicode cmap");
            }
            if (eVarZ.j().length > 0) {
                return eVarZ.j()[0];
            }
        }
        return dVarK;
    }

    private int b1(String str) {
        if (str.startsWith("uni") && str.length() == 7) {
            int length = str.length();
            StringBuilder sb2 = new StringBuilder();
            int i11 = 3;
            while (true) {
                int i12 = i11 + 4;
                if (i12 > length) {
                    break;
                }
                try {
                    int i13 = Integer.parseInt(str.substring(i11, i12), 16);
                    if (i13 <= 55295 || i13 >= 57344) {
                        sb2.append((char) i13);
                    }
                    i11 = i12;
                } catch (NumberFormatException unused) {
                }
            }
            String string = sb2.toString();
            if (string.length() == 0) {
                return -1;
            }
            return string.codePointAt(0);
        }
        return -1;
    }

    private synchronized void c1() throws IOException {
        try {
            if (this.f85124f == null && p0() != null) {
                String[] strArrJ = p0().j();
                if (strArrJ != null) {
                    this.f85124f = new HashMap(strArrJ.length);
                    for (int i11 = 0; i11 < strArrJ.length; i11++) {
                        this.f85124f.put(strArrJ[i11], Integer.valueOf(i11));
                    }
                } else {
                    this.f85124f = new HashMap();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public i A() throws IOException {
        return (i) r0("glyf");
    }

    public Map<String, e0> A0() {
        return this.f85122d;
    }

    public Collection<e0> C0() {
        return this.f85122d.values();
    }

    public h E() throws IOException {
        return (h) r0("GSUB");
    }

    public j I() throws IOException {
        return (j) r0("head");
    }

    public c P0(boolean z11) throws IOException {
        h hVarE;
        d dVarD0 = D0(z11);
        return (this.f85125g.isEmpty() || (hVarE = E()) == null) ? dVarD0 : new a0(dVarD0, hVarE, Collections.unmodifiableList(this.f85125g));
    }

    void R1(float f11) {
        this.f85119a = f11;
    }

    public k S() throws IOException {
        return (k) r0("hhea");
    }

    public int T0() throws IOException {
        if (this.f85121c == -1) {
            j jVarI = I();
            if (jVarI != null) {
                this.f85121c = jVarI.l();
            } else {
                this.f85121c = 0;
            }
        }
        return this.f85121c;
    }

    public h0 W0() throws IOException {
        return (h0) r0("vhea");
    }

    public int X0(String str) throws IOException {
        Integer num;
        c1();
        Map<String, Integer> map = this.f85124f;
        if (map != null && (num = map.get(str)) != null && num.intValue() > 0 && num.intValue() < d0().j()) {
            return num.intValue();
        }
        int iB1 = b1(str);
        if (iB1 > -1) {
            return P0(false).b(iB1);
        }
        return 0;
    }

    public l a0() throws IOException {
        return (l) r0("hmtx");
    }

    public m b0() throws IOException {
        return (m) r0("loca");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f85123e.close();
    }

    public p d0() throws IOException {
        return (p) r0("maxp");
    }

    void d1(e0 e0Var) throws IOException {
        synchronized (this.f85123e) {
            long jE = this.f85123e.e();
            this.f85123e.seek(e0Var.c());
            e0Var.e(this, this.f85123e);
            this.f85123e.seek(jE);
        }
    }

    @Override // r10.b
    public List<Number> e() throws IOException {
        float fT0 = (1000.0f / T0()) * 0.001f;
        return Arrays.asList(Float.valueOf(fT0), 0, 0, Float.valueOf(fT0), 0, 0);
    }

    @Override // r10.b
    public z10.a f() throws IOException {
        j jVarI = I();
        short sN = jVarI.n();
        short sM = jVarI.m();
        float fT0 = 1000.0f / T0();
        return new z10.a(sN * fT0, jVarI.p() * fT0, sM * fT0, jVarI.o() * fT0);
    }

    protected void finalize() throws Throwable {
        super.finalize();
        close();
    }

    @Override // r10.b
    public boolean g(String str) throws IOException {
        return X0(str) != 0;
    }

    @Override // r10.b
    public String getName() throws IOException {
        s sVarH0 = h0();
        if (sVarH0 != null) {
            return sVarH0.n();
        }
        return null;
    }

    public s h0() throws IOException {
        return (s) r0("name");
    }

    public int i0() throws IOException {
        if (this.f85120b == -1) {
            p pVarD0 = d0();
            if (pVarD0 != null) {
                this.f85120b = pVarD0.j();
            } else {
                this.f85120b = 0;
            }
        }
        return this.f85120b;
    }

    @Override // r10.b
    public float k(String str) throws IOException {
        return u(X0(str));
    }

    public t n0() throws IOException {
        return (t) r0("OS/2");
    }

    public long o0() {
        return this.f85123e.f();
    }

    public y p0() throws IOException {
        return (y) r0("post");
    }

    protected synchronized e0 r0(String str) throws IOException {
        e0 e0Var;
        e0Var = this.f85122d.get(str);
        if (e0Var != null && !e0Var.a()) {
            d1(e0Var);
        }
        return e0Var;
    }

    void s(e0 e0Var) {
        this.f85122d.put(e0Var.d(), e0Var);
    }

    public String toString() {
        try {
            s sVarH0 = h0();
            return sVarH0 != null ? sVarH0.n() : "(null)";
        } catch (IOException e11) {
            return "(null - " + e11.getMessage() + ")";
        }
    }

    public int u(int i11) throws IOException {
        l lVarA0 = a0();
        if (lVarA0 != null) {
            return lVarA0.j(i11);
        }
        return 250;
    }

    public synchronized byte[] v0(e0 e0Var) throws IOException {
        byte[] bArrG;
        long jE = this.f85123e.e();
        this.f85123e.seek(e0Var.c());
        bArrG = this.f85123e.g((int) e0Var.b());
        this.f85123e.seek(jE);
        return bArrG;
    }

    public e z() throws IOException {
        return (e) r0("cmap");
    }
}
