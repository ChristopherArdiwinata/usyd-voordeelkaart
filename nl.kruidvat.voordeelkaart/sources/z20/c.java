package z20;

import android.util.Log;
import com.adyen.threeds2.R;
import java.text.Normalizer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import o20.q;

/* JADX INFO: compiled from: TextPosition.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Map<Integer, String> f91400r = c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a30.c f91401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f91402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f91403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f91404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f91405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f91406f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f91407g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f91408h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f91409i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f91410j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int[] f91411k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final q f91412l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final float f91413m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f91414n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float[] f91415o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f91416p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f91417q = -1.0f;

    public c(int i11, float f11, float f12, a30.c cVar, float f13, float f14, float f15, float f16, float f17, String str, int[] iArr, q qVar, float f18, int i12) {
        this.f91401a = cVar;
        this.f91402b = f13;
        this.f91403c = f14;
        this.f91405e = i11;
        this.f91404d = f15;
        this.f91408h = f12;
        this.f91409i = f11;
        this.f91415o = new float[]{f16};
        this.f91410j = f17;
        this.f91416p = str;
        this.f91411k = iArr;
        this.f91412l = qVar;
        this.f91413m = f18;
        this.f91414n = i12;
        this.f91406f = q(i11);
        if (i11 == 0 || i11 == 180) {
            this.f91407g = f12 - t(i11);
        } else {
            this.f91407g = f11 - t(i11);
        }
    }

    private String a(String str) {
        int iCodePointAt = str.codePointAt(0);
        Map<Integer, String> map = f91400r;
        return map.containsKey(Integer.valueOf(iCodePointAt)) ? map.get(Integer.valueOf(iCodePointAt)) : Normalizer.normalize(str, Normalizer.Form.NFKC).trim();
    }

    private static Map<Integer, String> c() {
        HashMap map = new HashMap(31);
        map.put(96, "̀");
        map.put(715, "̀");
        map.put(39, "́");
        map.put(697, "́");
        map.put(714, "́");
        map.put(94, "̂");
        map.put(710, "̂");
        map.put(Integer.valueOf(R.styleable.AppCompatTheme_windowNoTitle), "̃");
        map.put(713, "̄");
        map.put(176, "̊");
        map.put(698, "̋");
        map.put(711, "̌");
        map.put(712, "̍");
        map.put(34, "̎");
        map.put(699, "̒");
        map.put(700, "̓");
        map.put(1158, "̓");
        map.put(1370, "̓");
        map.put(701, "̔");
        map.put(1157, "̔");
        map.put(1369, "̔");
        map.put(724, "̝");
        map.put(725, "̞");
        map.put(726, "̟");
        map.put(727, "̠");
        map.put(690, "̡");
        map.put(716, "̩");
        map.put(695, "̫");
        map.put(717, "̱");
        map.put(95, "̲");
        map.put(8270, "͙");
        return map;
    }

    private float n(float f11) {
        return (f11 == 90.0f || f11 == 270.0f) ? Math.abs(this.f91403c - this.f91401a.q()) : Math.abs(this.f91402b - this.f91401a.p());
    }

    private float q(float f11) {
        if (f11 == 0.0f) {
            return this.f91401a.p();
        }
        if (f11 == 90.0f) {
            return this.f91401a.q();
        }
        if (f11 == 180.0f) {
            return this.f91409i - this.f91401a.p();
        }
        if (f11 == 270.0f) {
            return this.f91408h - this.f91401a.q();
        }
        return 0.0f;
    }

    private float t(float f11) {
        if (f11 == 0.0f) {
            return this.f91401a.q();
        }
        if (f11 == 90.0f) {
            return this.f91409i - this.f91401a.p();
        }
        if (f11 == 180.0f) {
            return this.f91408h - this.f91401a.q();
        }
        if (f11 == 270.0f) {
            return this.f91401a.p();
        }
        return 0.0f;
    }

    private void u(int i11, c cVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) this.f91416p, 0, i11);
        float[] fArr = this.f91415o;
        float[] fArr2 = new float[fArr.length + 1];
        System.arraycopy(fArr, 0, fArr2, 0, i11);
        sb2.append(this.f91416p.charAt(i11));
        fArr2[i11] = this.f91415o[i11];
        sb2.append(a(cVar.j()));
        int i12 = i11 + 1;
        fArr2[i12] = 0.0f;
        sb2.append(this.f91416p.substring(i12));
        System.arraycopy(this.f91415o, i12, fArr2, i11 + 2, (r1.length - i11) - 1);
        this.f91416p = sb2.toString();
        this.f91415o = fArr2;
    }

    public boolean b(c cVar) {
        double dP = p();
        double dL = l();
        double d11 = dP + dL;
        double dP2 = cVar.p();
        double dL2 = ((double) cVar.l()) + dP2;
        if (dL2 <= dP || dP2 >= d11) {
            return false;
        }
        double dS = s();
        double dS2 = cVar.s();
        if (((double) cVar.h()) + dS2 < dS || dS2 > dS + ((double) h())) {
            return false;
        }
        return (dP2 <= dP || dL2 <= d11) ? dP2 >= dP || dL2 >= d11 || (dL2 - dP) / dL > 0.15d : (d11 - dP2) / dL > 0.15d;
    }

    public float d() {
        if (this.f91417q < 0.0f) {
            float fJ = this.f91401a.j();
            float fN = this.f91401a.n();
            float fM = this.f91401a.m();
            float fI = this.f91401a.i();
            if (fJ > 0.0f && Math.abs(fN) < fI && Math.abs(fM) < fJ && fI > 0.0f) {
                this.f91417q = 0.0f;
            } else if (fJ < 0.0f && Math.abs(fN) < Math.abs(fI) && Math.abs(fM) < Math.abs(fJ) && fI < 0.0f) {
                this.f91417q = 180.0f;
            } else if (Math.abs(fJ) < Math.abs(fM) && fN > 0.0f && fM < 0.0f && Math.abs(fI) < fN) {
                this.f91417q = 90.0f;
            } else if (Math.abs(fJ) >= fM || fN >= 0.0f || fM <= 0.0f || Math.abs(fI) >= Math.abs(fN)) {
                this.f91417q = 0.0f;
            } else {
                this.f91417q = 270.0f;
            }
        }
        return this.f91417q;
    }

    public q e() {
        return this.f91412l;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (Float.compare(cVar.f91402b, this.f91402b) != 0 || Float.compare(cVar.f91403c, this.f91403c) != 0 || Float.compare(cVar.f91404d, this.f91404d) != 0 || this.f91405e != cVar.f91405e || Float.compare(cVar.f91406f, this.f91406f) != 0 || Float.compare(cVar.f91407g, this.f91407g) != 0 || Float.compare(cVar.f91408h, this.f91408h) != 0 || Float.compare(cVar.f91409i, this.f91409i) != 0 || Float.compare(cVar.f91410j, this.f91410j) != 0 || Float.compare(cVar.f91413m, this.f91413m) != 0 || this.f91414n != cVar.f91414n) {
            return false;
        }
        a30.c cVar2 = this.f91401a;
        if (cVar2 == null ? cVar.f91401a != null : !cVar2.equals(cVar.f91401a)) {
            return false;
        }
        if (!Arrays.equals(this.f91411k, cVar.f91411k)) {
            return false;
        }
        q qVar = this.f91412l;
        q qVar2 = cVar.f91412l;
        return qVar != null ? qVar.equals(qVar2) : qVar2 == null;
    }

    public float f() {
        return this.f91413m;
    }

    public float g() {
        return this.f91404d;
    }

    public float h() {
        return this.f91404d;
    }

    public int hashCode() {
        a30.c cVar = this.f91401a;
        int iHashCode = (((((((((((((((((((((cVar != null ? cVar.hashCode() : 0) * 31) + Float.floatToIntBits(this.f91402b)) * 31) + Float.floatToIntBits(this.f91403c)) * 31) + Float.floatToIntBits(this.f91404d)) * 31) + this.f91405e) * 31) + Float.floatToIntBits(this.f91406f)) * 31) + Float.floatToIntBits(this.f91407g)) * 31) + Float.floatToIntBits(this.f91408h)) * 31) + Float.floatToIntBits(this.f91409i)) * 31) + Float.floatToIntBits(this.f91410j)) * 31) + Arrays.hashCode(this.f91411k)) * 31;
        q qVar = this.f91412l;
        return ((((iHashCode + (qVar != null ? qVar.hashCode() : 0)) * 31) + Float.floatToIntBits(this.f91413m)) * 31) + this.f91414n;
    }

    public float[] i() {
        return this.f91415o;
    }

    public String j() {
        return this.f91416p;
    }

    public float k() {
        return n(this.f91405e);
    }

    public float l() {
        return n(d());
    }

    public float m() {
        return this.f91410j;
    }

    public float o() {
        return this.f91406f;
    }

    public float p() {
        return q(d());
    }

    public float r() {
        return this.f91407g;
    }

    public float s() {
        float f11;
        float fT;
        float fD = d();
        if (fD == 0.0f || fD == 180.0f) {
            f11 = this.f91408h;
            fT = t(fD);
        } else {
            f11 = this.f91409i;
            fT = t(fD);
        }
        return f11 - fT;
    }

    public String toString() {
        return j();
    }

    public boolean v() {
        String strJ = j();
        if (strJ.length() != 1 || "ー".equals(strJ)) {
            return false;
        }
        int type = Character.getType(strJ.charAt(0));
        return type == 6 || type == 27 || type == 4;
    }

    public void w(c cVar) {
        if (cVar.j().length() > 1) {
            return;
        }
        float fP = cVar.p();
        int i11 = 0;
        float f11 = cVar.f91415o[0] + fP;
        float fP2 = p();
        int length = this.f91416p.length();
        float f12 = fP2;
        boolean z11 = false;
        while (i11 < length && !z11) {
            float[] fArr = this.f91415o;
            if (i11 >= fArr.length) {
                Log.i("PdfBox-Android", "diacritic " + cVar.j() + " on ligature " + this.f91416p + " is not supported yet and is ignored (PDFBOX-2831)");
                return;
            }
            float f13 = fArr[i11];
            float f14 = f12 + f13;
            if (fP >= f12 || f11 > f14) {
                if (fP >= f12 && f11 > f14 && i11 != length - 1) {
                    f12 += this.f91415o[i11];
                    i11++;
                } else {
                    u(i11, cVar);
                }
            } else if (i11 == 0) {
                u(i11, cVar);
            } else {
                int i12 = i11 - 1;
                if ((f11 - f12) / f13 >= (f12 - fP) / fArr[i12]) {
                    u(i11, cVar);
                } else {
                    u(i12, cVar);
                }
            }
            z11 = true;
            f12 += this.f91415o[i11];
            i11++;
        }
    }
}
