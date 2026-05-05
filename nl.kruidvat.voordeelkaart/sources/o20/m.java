package o20;

import android.util.Log;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: PDCIDFont.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class m implements l20.c, t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final z f55595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<Integer, Float> f55596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f55597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f55598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<Integer, Float> f55599e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<Integer, a30.e> f55600f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float[] f55601g = {880.0f, -1000.0f};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final g20.d f55602h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private r f55603i;

    m(g20.d dVar, z zVar) {
        this.f55602h = dVar;
        this.f55595a = zVar;
        t();
        s();
    }

    private a30.e k(int i11) {
        return new a30.e(q(i11) / 2.0f, this.f55601g[0]);
    }

    private float l() {
        if (this.f55597c == 0.0f) {
            g20.b bVarU1 = this.f55602h.U1(g20.i.D4);
            if (bVarU1 instanceof g20.k) {
                this.f55597c = ((g20.k) bVarU1).r0();
            } else {
                this.f55597c = 1000.0f;
            }
        }
        return this.f55597c;
    }

    private float q(int i11) {
        Float fValueOf = this.f55596b.get(Integer.valueOf(i11));
        if (fValueOf == null) {
            fValueOf = Float.valueOf(l());
        }
        return fValueOf.floatValue();
    }

    private void s() {
        g20.b bVarU1 = this.f55602h.U1(g20.i.E4);
        if (bVarU1 instanceof g20.a) {
            g20.a aVar = (g20.a) bVarU1;
            g20.b bVarR1 = aVar.R1(0);
            g20.b bVarR12 = aVar.R1(1);
            if ((bVarR1 instanceof g20.k) && (bVarR12 instanceof g20.k)) {
                this.f55601g[0] = ((g20.k) bVarR1).r0();
                this.f55601g[1] = ((g20.k) bVarR12).r0();
            }
        }
        g20.b bVarU12 = this.f55602h.U1(g20.i.f31045ob);
        if (bVarU12 instanceof g20.a) {
            g20.a aVar2 = (g20.a) bVarU12;
            int i11 = 0;
            while (i11 < aVar2.size()) {
                g20.k kVar = (g20.k) aVar2.R1(i11);
                int i12 = i11 + 1;
                g20.b bVarR13 = aVar2.R1(i12);
                if (bVarR13 instanceof g20.a) {
                    g20.a aVar3 = (g20.a) bVarR13;
                    for (int i13 = 0; i13 < aVar3.size(); i13 += 3) {
                        int iD0 = kVar.D0() + (i13 / 3);
                        g20.k kVar2 = (g20.k) aVar3.R1(i13);
                        g20.k kVar3 = (g20.k) aVar3.R1(i13 + 1);
                        g20.k kVar4 = (g20.k) aVar3.R1(i13 + 2);
                        this.f55599e.put(Integer.valueOf(iD0), Float.valueOf(kVar2.r0()));
                        this.f55600f.put(Integer.valueOf(iD0), new a30.e(kVar3.r0(), kVar4.r0()));
                    }
                } else {
                    int iD02 = ((g20.k) bVarR13).D0();
                    g20.k kVar5 = (g20.k) aVar2.R1(i11 + 2);
                    g20.k kVar6 = (g20.k) aVar2.R1(i11 + 3);
                    int i14 = i11 + 4;
                    g20.k kVar7 = (g20.k) aVar2.R1(i14);
                    for (int iD03 = kVar.D0(); iD03 <= iD02; iD03++) {
                        this.f55599e.put(Integer.valueOf(iD03), Float.valueOf(kVar5.r0()));
                        this.f55600f.put(Integer.valueOf(iD03), new a30.e(kVar6.r0(), kVar7.r0()));
                    }
                    i12 = i14;
                }
                i11 = i12 + 1;
            }
        }
    }

    private void t() {
        this.f55596b = new HashMap();
        g20.b bVarU1 = this.f55602h.U1(g20.i.f31034nb);
        if (bVarU1 instanceof g20.a) {
            g20.a aVar = (g20.a) bVarU1;
            int size = aVar.size();
            int i11 = 0;
            while (i11 < size - 1) {
                int i12 = i11 + 1;
                g20.b bVarR1 = aVar.R1(i11);
                if (bVarR1 instanceof g20.k) {
                    g20.k kVar = (g20.k) bVarR1;
                    int i13 = i11 + 2;
                    g20.b bVarR12 = aVar.R1(i12);
                    if (bVarR12 instanceof g20.a) {
                        g20.a aVar2 = (g20.a) bVarR12;
                        int iD0 = kVar.D0();
                        int size2 = aVar2.size();
                        for (int i14 = 0; i14 < size2; i14++) {
                            g20.b bVarR13 = aVar2.R1(i14);
                            if (bVarR13 instanceof g20.k) {
                                this.f55596b.put(Integer.valueOf(iD0 + i14), Float.valueOf(((g20.k) bVarR13).r0()));
                            } else {
                                Log.w("PdfBox-Android", "Expected a number array member, got " + bVarR13);
                            }
                        }
                        i11 = i13;
                    } else {
                        if (i13 >= size) {
                            Log.w("PdfBox-Android", "premature end of widths array");
                            return;
                        }
                        i11 += 3;
                        g20.b bVarR14 = aVar.R1(i13);
                        if ((bVarR12 instanceof g20.k) && (bVarR14 instanceof g20.k)) {
                            int iD02 = ((g20.k) bVarR12).D0();
                            float fR0 = ((g20.k) bVarR14).r0();
                            for (int iD03 = kVar.D0(); iD03 <= iD02; iD03++) {
                                this.f55596b.put(Integer.valueOf(iD03), Float.valueOf(fR0));
                            }
                        } else {
                            Log.w("PdfBox-Android", "Expected two numbers, got " + bVarR12 + " and " + bVarR14);
                        }
                    }
                } else {
                    Log.w("PdfBox-Android", "Expected a number array member, got " + bVarR1);
                    i11 = i12;
                }
            }
        }
    }

    public abstract int a(int i11);

    public abstract int b(int i11) throws IOException;

    public float c() {
        float fFloatValue;
        if (this.f55598d == 0.0f) {
            Map<Integer, Float> map = this.f55596b;
            int i11 = 0;
            if (map != null) {
                fFloatValue = 0.0f;
                for (Float f11 : map.values()) {
                    if (f11.floatValue() > 0.0f) {
                        fFloatValue += f11.floatValue();
                        i11++;
                    }
                }
            } else {
                fFloatValue = 0.0f;
            }
            if (i11 != 0) {
                this.f55598d = fFloatValue / i11;
            }
            float f12 = this.f55598d;
            if (f12 <= 0.0f || Float.isNaN(f12)) {
                this.f55598d = l();
            }
        }
        return this.f55598d;
    }

    public String d() {
        return this.f55602h.i2(g20.i.f30937f2);
    }

    @Override // o20.t
    public String getName() {
        return d();
    }

    public p i() {
        g20.b bVarU1 = this.f55602h.U1(g20.i.Z2);
        if (bVarU1 instanceof g20.d) {
            return new p((g20.d) bVarU1);
        }
        return null;
    }

    @Override // l20.c
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public g20.d d0() {
        return this.f55602h;
    }

    public r m() {
        g20.d dVar;
        if (this.f55603i == null && (dVar = (g20.d) this.f55602h.U1(g20.i.f31093t5)) != null) {
            this.f55603i = new r(dVar);
        }
        return this.f55603i;
    }

    public a30.e n(int i11) {
        int iA = a(i11);
        a30.e eVar = this.f55600f.get(Integer.valueOf(iA));
        return eVar == null ? k(iA) : eVar;
    }

    public float o(int i11) {
        Float fValueOf = this.f55599e.get(Integer.valueOf(a(i11)));
        if (fValueOf == null) {
            fValueOf = Float.valueOf(this.f55601g[1]);
        }
        return fValueOf.floatValue();
    }

    public float p(int i11) throws IOException {
        return q(a(i11));
    }

    final int[] r() throws IOException {
        g20.b bVarU1 = this.f55602h.U1(g20.i.X2);
        if (!(bVarU1 instanceof g20.n)) {
            return null;
        }
        g20.g gVarJ2 = ((g20.n) bVarU1).J2();
        byte[] bArrE = i20.a.e(gVarJ2);
        i20.a.b(gVarJ2);
        int length = bArrE.length / 2;
        int[] iArr = new int[length];
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            iArr[i12] = ((bArrE[i11] & 255) << 8) | (bArrE[i11 + 1] & 255);
            i11 += 2;
        }
        return iArr;
    }
}
