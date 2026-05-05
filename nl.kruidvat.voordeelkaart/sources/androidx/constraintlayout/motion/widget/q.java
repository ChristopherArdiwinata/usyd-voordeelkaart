package androidx.constraintlayout.motion.widget;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.d;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: MotionPaths.java */
/* JADX INFO: loaded from: classes.dex */
class q implements Comparable<q> {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static String[] f5576y = {"position", "x", "y", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "pathRotate"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    r6.c f5577a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    float f5579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f5580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f5581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f5582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f5583g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f5584h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f5587k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f5588l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f5589m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    m f5590n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    LinkedHashMap<String, androidx.constraintlayout.widget.a> f5591o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f5592p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f5593q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    double[] f5594r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    double[] f5595x;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f5578b = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f5585i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f5586j = Float.NaN;

    q() {
        int i11 = d.f5327f;
        this.f5587k = i11;
        this.f5588l = i11;
        this.f5589m = Float.NaN;
        this.f5590n = null;
        this.f5591o = new LinkedHashMap<>();
        this.f5592p = 0;
        this.f5594r = new double[18];
        this.f5595x = new double[18];
    }

    private boolean c(float f11, float f12) {
        return (Float.isNaN(f11) || Float.isNaN(f12)) ? Float.isNaN(f11) != Float.isNaN(f12) : Math.abs(f11 - f12) > 1.0E-6f;
    }

    public void a(d.a aVar) {
        this.f5577a = r6.c.c(aVar.f5828d.f5893d);
        d.c cVar = aVar.f5828d;
        this.f5587k = cVar.f5894e;
        this.f5588l = cVar.f5891b;
        this.f5585i = cVar.f5898i;
        this.f5578b = cVar.f5895f;
        this.f5593q = cVar.f5892c;
        this.f5586j = aVar.f5827c.f5908e;
        this.f5589m = aVar.f5829e.D;
        for (String str : aVar.f5831g.keySet()) {
            androidx.constraintlayout.widget.a aVar2 = aVar.f5831g.get(str);
            if (aVar2 != null && aVar2.g()) {
                this.f5591o.put(str, aVar2);
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull q qVar) {
        return Float.compare(this.f5580d, qVar.f5580d);
    }

    void d(q qVar, boolean[] zArr, String[] strArr, boolean z11) {
        boolean zC = c(this.f5581e, qVar.f5581e);
        boolean zC2 = c(this.f5582f, qVar.f5582f);
        zArr[0] = zArr[0] | c(this.f5580d, qVar.f5580d);
        boolean z12 = zC | zC2 | z11;
        zArr[1] = zArr[1] | z12;
        zArr[2] = z12 | zArr[2];
        zArr[3] = zArr[3] | c(this.f5583g, qVar.f5583g);
        zArr[4] = c(this.f5584h, qVar.f5584h) | zArr[4];
    }

    void h(double[] dArr, int[] iArr) {
        float[] fArr = {this.f5580d, this.f5581e, this.f5582f, this.f5583g, this.f5584h, this.f5585i};
        int i11 = 0;
        for (int i12 : iArr) {
            if (i12 < 6) {
                dArr[i11] = fArr[r1];
                i11++;
            }
        }
    }

    void i(double d11, int[] iArr, double[] dArr, float[] fArr, int i11) {
        float fSin = this.f5581e;
        float fCos = this.f5582f;
        float f11 = this.f5583g;
        float f12 = this.f5584h;
        for (int i12 = 0; i12 < iArr.length; i12++) {
            float f13 = (float) dArr[i12];
            int i13 = iArr[i12];
            if (i13 == 1) {
                fSin = f13;
            } else if (i13 == 2) {
                fCos = f13;
            } else if (i13 == 3) {
                f11 = f13;
            } else if (i13 == 4) {
                f12 = f13;
            }
        }
        m mVar = this.f5590n;
        if (mVar != null) {
            float[] fArr2 = new float[2];
            mVar.i(d11, fArr2, new float[2]);
            float f14 = fArr2[0];
            float f15 = fArr2[1];
            double d12 = f14;
            double d13 = fSin;
            double d14 = fCos;
            fSin = (float) ((d12 + (Math.sin(d14) * d13)) - ((double) (f11 / 2.0f)));
            fCos = (float) ((((double) f15) - (d13 * Math.cos(d14))) - ((double) (f12 / 2.0f)));
        }
        fArr[i11] = fSin + (f11 / 2.0f) + 0.0f;
        fArr[i11 + 1] = fCos + (f12 / 2.0f) + 0.0f;
    }

    void j(double d11, int[] iArr, double[] dArr, float[] fArr, double[] dArr2, float[] fArr2) {
        float f11;
        float fSin = this.f5581e;
        float fCos = this.f5582f;
        float f12 = this.f5583g;
        float f13 = this.f5584h;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            float f18 = (float) dArr[i11];
            float f19 = (float) dArr2[i11];
            int i12 = iArr[i11];
            if (i12 == 1) {
                fSin = f18;
                f14 = f19;
            } else if (i12 == 2) {
                fCos = f18;
                f16 = f19;
            } else if (i12 == 3) {
                f12 = f18;
                f15 = f19;
            } else if (i12 == 4) {
                f13 = f18;
                f17 = f19;
            }
        }
        float f21 = (f15 / 2.0f) + f14;
        float fCos2 = (f17 / 2.0f) + f16;
        m mVar = this.f5590n;
        if (mVar != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            mVar.i(d11, fArr3, fArr4);
            float f22 = fArr3[0];
            float f23 = fArr3[1];
            float f24 = fArr4[0];
            float f25 = fArr4[1];
            f11 = 2.0f;
            double d12 = fSin;
            double d13 = fCos;
            fSin = (float) ((((double) f22) + (Math.sin(d13) * d12)) - ((double) (f12 / 2.0f)));
            fCos = (float) ((((double) f23) - (Math.cos(d13) * d12)) - ((double) (f13 / 2.0f)));
            double d14 = f14;
            double dSin = ((double) f24) + (Math.sin(d13) * d14);
            double d15 = f16;
            float fCos3 = (float) (dSin + (Math.cos(d13) * d15));
            fCos2 = (float) ((((double) f25) - (d14 * Math.cos(d13))) + (Math.sin(d13) * d15));
            f21 = fCos3;
        } else {
            f11 = 2.0f;
        }
        fArr[0] = fSin + (f12 / f11) + 0.0f;
        fArr[1] = fCos + (f13 / f11) + 0.0f;
        fArr2[0] = f21;
        fArr2[1] = fCos2;
    }

    int k(String str, double[] dArr, int i11) {
        androidx.constraintlayout.widget.a aVar = this.f5591o.get(str);
        int i12 = 0;
        if (aVar == null) {
            return 0;
        }
        if (aVar.h() == 1) {
            dArr[i11] = aVar.e();
            return 1;
        }
        int iH = aVar.h();
        aVar.f(new float[iH]);
        while (i12 < iH) {
            dArr[i11] = r2[i12];
            i12++;
            i11++;
        }
        return iH;
    }

    int l(String str) {
        androidx.constraintlayout.widget.a aVar = this.f5591o.get(str);
        if (aVar == null) {
            return 0;
        }
        return aVar.h();
    }

    void m(int[] iArr, double[] dArr, float[] fArr, int i11) {
        float f11 = this.f5581e;
        float fCos = this.f5582f;
        float f12 = this.f5583g;
        float f13 = this.f5584h;
        for (int i12 = 0; i12 < iArr.length; i12++) {
            float f14 = (float) dArr[i12];
            int i13 = iArr[i12];
            if (i13 == 1) {
                f11 = f14;
            } else if (i13 == 2) {
                fCos = f14;
            } else if (i13 == 3) {
                f12 = f14;
            } else if (i13 == 4) {
                f13 = f14;
            }
        }
        m mVar = this.f5590n;
        if (mVar != null) {
            float fJ = mVar.j();
            float fK = this.f5590n.k();
            double d11 = f11;
            double d12 = fCos;
            float fSin = (float) ((((double) fJ) + (Math.sin(d12) * d11)) - ((double) (f12 / 2.0f)));
            fCos = (float) ((((double) fK) - (d11 * Math.cos(d12))) - ((double) (f13 / 2.0f)));
            f11 = fSin;
        }
        float f15 = f12 + f11;
        float f16 = f13 + fCos;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        fArr[i11] = f11 + 0.0f;
        fArr[i11 + 1] = fCos + 0.0f;
        fArr[i11 + 2] = f15 + 0.0f;
        fArr[i11 + 3] = fCos + 0.0f;
        fArr[i11 + 4] = f15 + 0.0f;
        fArr[i11 + 5] = f16 + 0.0f;
        fArr[i11 + 6] = f11 + 0.0f;
        fArr[i11 + 7] = f16 + 0.0f;
    }

    boolean n(String str) {
        return this.f5591o.containsKey(str);
    }

    void o(h hVar, q qVar, q qVar2) {
        float f11 = hVar.f5328a / 100.0f;
        this.f5579c = f11;
        this.f5578b = hVar.f5376j;
        float f12 = Float.isNaN(hVar.f5377k) ? f11 : hVar.f5377k;
        float f13 = Float.isNaN(hVar.f5378l) ? f11 : hVar.f5378l;
        float f14 = qVar2.f5583g;
        float f15 = qVar.f5583g;
        float f16 = f14 - f15;
        float f17 = qVar2.f5584h;
        float f18 = qVar.f5584h;
        float f19 = f17 - f18;
        this.f5580d = this.f5579c;
        float f21 = (f15 / 2.0f) + qVar.f5581e;
        float f22 = qVar.f5582f + (f18 / 2.0f);
        float f23 = f11;
        float f24 = qVar2.f5581e + (f14 / 2.0f);
        float f25 = qVar2.f5582f + (f17 / 2.0f);
        if (f21 > f24) {
            f21 = f24;
            f24 = f21;
        }
        if (f22 <= f25) {
            f22 = f25;
            f25 = f22;
        }
        float f26 = f24 - f21;
        float f27 = f22 - f25;
        float f28 = (f16 * f12) / 2.0f;
        this.f5581e = (int) ((r13 + (f26 * f23)) - f28);
        float f29 = (f19 * f13) / 2.0f;
        this.f5582f = (int) ((r14 + (f27 * f23)) - f29);
        this.f5583g = (int) (f15 + r9);
        this.f5584h = (int) (f18 + r12);
        float f31 = Float.isNaN(hVar.f5379m) ? f23 : hVar.f5379m;
        float f32 = Float.isNaN(hVar.f5382p) ? 0.0f : hVar.f5382p;
        if (!Float.isNaN(hVar.f5380n)) {
            f23 = hVar.f5380n;
        }
        float f33 = Float.isNaN(hVar.f5381o) ? 0.0f : hVar.f5381o;
        this.f5592p = 0;
        this.f5581e = (int) (((qVar.f5581e + (f31 * f26)) + (f33 * f27)) - f28);
        this.f5582f = (int) (((qVar.f5582f + (f26 * f32)) + (f27 * f23)) - f29);
        this.f5577a = r6.c.c(hVar.f5374h);
        this.f5587k = hVar.f5375i;
    }

    void p(h hVar, q qVar, q qVar2) {
        float f11 = hVar.f5328a / 100.0f;
        this.f5579c = f11;
        this.f5578b = hVar.f5376j;
        float f12 = Float.isNaN(hVar.f5377k) ? f11 : hVar.f5377k;
        float f13 = Float.isNaN(hVar.f5378l) ? f11 : hVar.f5378l;
        float f14 = qVar2.f5583g;
        float f15 = qVar.f5583g;
        float f16 = qVar2.f5584h;
        float f17 = qVar.f5584h;
        this.f5580d = this.f5579c;
        float f18 = qVar.f5581e;
        float f19 = qVar.f5582f;
        float f21 = f11;
        float f22 = (qVar2.f5581e + (f14 / 2.0f)) - ((f15 / 2.0f) + f18);
        float f23 = (qVar2.f5582f + (f16 / 2.0f)) - (f19 + (f17 / 2.0f));
        float f24 = ((f14 - f15) * f12) / 2.0f;
        this.f5581e = (int) ((f18 + (f22 * f21)) - f24);
        float f25 = ((f16 - f17) * f13) / 2.0f;
        this.f5582f = (int) ((f19 + (f23 * f21)) - f25);
        this.f5583g = (int) (f15 + r9);
        this.f5584h = (int) (f17 + r12);
        float f26 = Float.isNaN(hVar.f5379m) ? f21 : hVar.f5379m;
        float f27 = Float.isNaN(hVar.f5382p) ? 0.0f : hVar.f5382p;
        if (!Float.isNaN(hVar.f5380n)) {
            f21 = hVar.f5380n;
        }
        float f28 = Float.isNaN(hVar.f5381o) ? 0.0f : hVar.f5381o;
        this.f5592p = 0;
        this.f5581e = (int) (((qVar.f5581e + (f26 * f22)) + (f28 * f23)) - f24);
        this.f5582f = (int) (((qVar.f5582f + (f22 * f27)) + (f23 * f21)) - f25);
        this.f5577a = r6.c.c(hVar.f5374h);
        this.f5587k = hVar.f5375i;
    }

    void q(h hVar, q qVar, q qVar2) {
        float f11 = hVar.f5328a / 100.0f;
        this.f5579c = f11;
        this.f5578b = hVar.f5376j;
        float f12 = Float.isNaN(hVar.f5377k) ? f11 : hVar.f5377k;
        float f13 = Float.isNaN(hVar.f5378l) ? f11 : hVar.f5378l;
        float f14 = qVar2.f5583g - qVar.f5583g;
        float f15 = qVar2.f5584h - qVar.f5584h;
        this.f5580d = this.f5579c;
        if (!Float.isNaN(hVar.f5379m)) {
            f11 = hVar.f5379m;
        }
        float f16 = qVar.f5581e;
        float f17 = qVar.f5583g;
        float f18 = qVar.f5582f;
        float f19 = qVar.f5584h;
        float f21 = f11;
        float f22 = (qVar2.f5581e + (qVar2.f5583g / 2.0f)) - ((f17 / 2.0f) + f16);
        float f23 = (qVar2.f5582f + (qVar2.f5584h / 2.0f)) - ((f19 / 2.0f) + f18);
        float f24 = f22 * f21;
        float f25 = (f14 * f12) / 2.0f;
        this.f5581e = (int) ((f16 + f24) - f25);
        float f26 = f23 * f21;
        float f27 = (f15 * f13) / 2.0f;
        this.f5582f = (int) ((f18 + f26) - f27);
        this.f5583g = (int) (f17 + r7);
        this.f5584h = (int) (f19 + r8);
        float f28 = Float.isNaN(hVar.f5380n) ? 0.0f : hVar.f5380n;
        this.f5592p = 1;
        float f29 = (int) ((qVar.f5581e + f24) - f25);
        float f31 = (int) ((qVar.f5582f + f26) - f27);
        this.f5581e = f29 + ((-f23) * f28);
        this.f5582f = f31 + (f22 * f28);
        this.f5588l = this.f5588l;
        this.f5577a = r6.c.c(hVar.f5374h);
        this.f5587k = hVar.f5375i;
    }

    void r(int i11, int i12, h hVar, q qVar, q qVar2) {
        float fMin;
        float f11;
        float f12 = hVar.f5328a / 100.0f;
        this.f5579c = f12;
        this.f5578b = hVar.f5376j;
        this.f5592p = hVar.f5383q;
        float f13 = Float.isNaN(hVar.f5377k) ? f12 : hVar.f5377k;
        float f14 = Float.isNaN(hVar.f5378l) ? f12 : hVar.f5378l;
        float f15 = qVar2.f5583g;
        float f16 = qVar.f5583g;
        float f17 = qVar2.f5584h;
        float f18 = qVar.f5584h;
        this.f5580d = this.f5579c;
        this.f5583g = (int) (f16 + ((f15 - f16) * f13));
        this.f5584h = (int) (f18 + ((f17 - f18) * f14));
        if (hVar.f5383q != 2) {
            float f19 = Float.isNaN(hVar.f5379m) ? f12 : hVar.f5379m;
            float f21 = qVar2.f5581e;
            float f22 = qVar.f5581e;
            this.f5581e = (f19 * (f21 - f22)) + f22;
            if (!Float.isNaN(hVar.f5380n)) {
                f12 = hVar.f5380n;
            }
            float f23 = qVar2.f5582f;
            float f24 = qVar.f5582f;
            this.f5582f = (f12 * (f23 - f24)) + f24;
        } else {
            if (Float.isNaN(hVar.f5379m)) {
                float f25 = qVar2.f5581e;
                float f26 = qVar.f5581e;
                fMin = ((f25 - f26) * f12) + f26;
            } else {
                fMin = Math.min(f14, f13) * hVar.f5379m;
            }
            this.f5581e = fMin;
            if (Float.isNaN(hVar.f5380n)) {
                float f27 = qVar2.f5582f;
                float f28 = qVar.f5582f;
                f11 = (f12 * (f27 - f28)) + f28;
            } else {
                f11 = hVar.f5380n;
            }
            this.f5582f = f11;
        }
        this.f5588l = qVar.f5588l;
        this.f5577a = r6.c.c(hVar.f5374h);
        this.f5587k = hVar.f5375i;
    }

    void s(int i11, int i12, h hVar, q qVar, q qVar2) {
        float f11 = hVar.f5328a / 100.0f;
        this.f5579c = f11;
        this.f5578b = hVar.f5376j;
        float f12 = Float.isNaN(hVar.f5377k) ? f11 : hVar.f5377k;
        float f13 = Float.isNaN(hVar.f5378l) ? f11 : hVar.f5378l;
        float f14 = qVar2.f5583g;
        float f15 = qVar.f5583g;
        float f16 = qVar2.f5584h;
        float f17 = qVar.f5584h;
        this.f5580d = this.f5579c;
        float f18 = qVar.f5581e;
        float f19 = qVar.f5582f;
        float f21 = qVar2.f5581e + (f14 / 2.0f);
        float f22 = qVar2.f5582f + (f16 / 2.0f);
        float f23 = (f14 - f15) * f12;
        this.f5581e = (int) ((f18 + ((f21 - ((f15 / 2.0f) + f18)) * f11)) - (f23 / 2.0f));
        float f24 = (f16 - f17) * f13;
        this.f5582f = (int) ((f19 + ((f22 - (f19 + (f17 / 2.0f))) * f11)) - (f24 / 2.0f));
        this.f5583g = (int) (f15 + f23);
        this.f5584h = (int) (f17 + f24);
        this.f5592p = 2;
        if (!Float.isNaN(hVar.f5379m)) {
            this.f5581e = (int) (hVar.f5379m * (i11 - ((int) this.f5583g)));
        }
        if (!Float.isNaN(hVar.f5380n)) {
            this.f5582f = (int) (hVar.f5380n * (i12 - ((int) this.f5584h)));
        }
        this.f5588l = this.f5588l;
        this.f5577a = r6.c.c(hVar.f5374h);
        this.f5587k = hVar.f5375i;
    }

    void t(float f11, float f12, float f13, float f14) {
        this.f5581e = f11;
        this.f5582f = f12;
        this.f5583g = f13;
        this.f5584h = f14;
    }

    void u(float f11, float f12, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            float f17 = (float) dArr[i11];
            double d11 = dArr2[i11];
            int i12 = iArr[i11];
            if (i12 == 1) {
                f13 = f17;
            } else if (i12 == 2) {
                f15 = f17;
            } else if (i12 == 3) {
                f14 = f17;
            } else if (i12 == 4) {
                f16 = f17;
            }
        }
        float f18 = f13 - ((0.0f * f14) / 2.0f);
        float f19 = f15 - ((0.0f * f16) / 2.0f);
        fArr[0] = (f18 * (1.0f - f11)) + (((f14 * 1.0f) + f18) * f11) + 0.0f;
        fArr[1] = (f19 * (1.0f - f12)) + (((f16 * 1.0f) + f19) * f12) + 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    void v(float f11, View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3, boolean z11) {
        float f12;
        float fSin = this.f5581e;
        float fCos = this.f5582f;
        float f13 = this.f5583g;
        float f14 = this.f5584h;
        if (iArr.length != 0 && this.f5594r.length <= iArr[iArr.length - 1]) {
            int i11 = iArr[iArr.length - 1] + 1;
            this.f5594r = new double[i11];
            this.f5595x = new double[i11];
        }
        Arrays.fill(this.f5594r, Double.NaN);
        for (int i12 = 0; i12 < iArr.length; i12++) {
            double[] dArr4 = this.f5594r;
            int i13 = iArr[i12];
            dArr4[i13] = dArr[i12];
            this.f5595x[i13] = dArr2[i12];
        }
        float f15 = Float.NaN;
        int i14 = 0;
        float f16 = 0.0f;
        float f17 = 0.0f;
        float f18 = 0.0f;
        float f19 = 0.0f;
        while (true) {
            double[] dArr5 = this.f5594r;
            if (i14 >= dArr5.length) {
                break;
            }
            if (Double.isNaN(dArr5[i14]) && (dArr3 == null || dArr3[i14] == 0.0d)) {
                f12 = f15;
            } else {
                double d11 = dArr3 != null ? dArr3[i14] : 0.0d;
                if (!Double.isNaN(this.f5594r[i14])) {
                    d11 = this.f5594r[i14] + d11;
                }
                f12 = f15;
                float f21 = (float) d11;
                float f22 = (float) this.f5595x[i14];
                if (i14 == 1) {
                    f15 = f12;
                    f16 = f22;
                    fSin = f21;
                } else if (i14 == 2) {
                    f15 = f12;
                    f17 = f22;
                    fCos = f21;
                } else if (i14 == 3) {
                    f15 = f12;
                    f18 = f22;
                    f13 = f21;
                } else if (i14 == 4) {
                    f15 = f12;
                    f19 = f22;
                    f14 = f21;
                } else if (i14 == 5) {
                    f15 = f21;
                }
                i14++;
            }
            f15 = f12;
            i14++;
        }
        float f23 = f15;
        m mVar = this.f5590n;
        if (mVar != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            mVar.i(f11, fArr, fArr2);
            float f24 = fArr[0];
            float f25 = fArr[1];
            float f26 = fArr2[0];
            float f27 = fArr2[1];
            double d12 = f24;
            double d13 = fSin;
            double d14 = fCos;
            fSin = (float) ((d12 + (Math.sin(d14) * d13)) - ((double) (f13 / 2.0f)));
            fCos = (float) ((((double) f25) - (Math.cos(d14) * d13)) - ((double) (f14 / 2.0f)));
            double d15 = f26;
            double d16 = f16;
            double dSin = d15 + (Math.sin(d14) * d16);
            double dCos = Math.cos(d14) * d13;
            double d17 = f17;
            float f28 = (float) (dSin + (dCos * d17));
            float fCos2 = (float) ((((double) f27) - (d16 * Math.cos(d14))) + (Math.sin(d14) * d13 * d17));
            if (dArr2.length >= 2) {
                dArr2[0] = f28;
                dArr2[1] = fCos2;
            }
            if (!Float.isNaN(f23)) {
                view.setRotation((float) (((double) f23) + Math.toDegrees(Math.atan2(fCos2, f28))));
            }
        } else if (!Float.isNaN(f23)) {
            view.setRotation(f23 + ((float) Math.toDegrees(Math.atan2(f17 + (f19 / 2.0f), f16 + (f18 / 2.0f)))) + 0.0f);
        }
        if (view instanceof c) {
            ((c) view).a(fSin, fCos, f13 + fSin, f14 + fCos);
            return;
        }
        float f29 = fSin + 0.5f;
        int i15 = (int) f29;
        float f31 = fCos + 0.5f;
        int i16 = (int) f31;
        int i17 = (int) (f29 + f13);
        int i18 = (int) (f31 + f14);
        int i19 = i17 - i15;
        int i21 = i18 - i16;
        if (i19 != view.getMeasuredWidth() || i21 != view.getMeasuredHeight() || z11) {
            view.measure(View.MeasureSpec.makeMeasureSpec(i19, WXVideoFileObject.FILE_SIZE_LIMIT), View.MeasureSpec.makeMeasureSpec(i21, WXVideoFileObject.FILE_SIZE_LIMIT));
        }
        view.layout(i15, i16, i17, i18);
    }

    public void w(m mVar, q qVar) {
        double d11 = ((this.f5581e + (this.f5583g / 2.0f)) - qVar.f5581e) - (qVar.f5583g / 2.0f);
        double d12 = ((this.f5582f + (this.f5584h / 2.0f)) - qVar.f5582f) - (qVar.f5584h / 2.0f);
        this.f5590n = mVar;
        this.f5581e = (float) Math.hypot(d12, d11);
        if (Float.isNaN(this.f5589m)) {
            this.f5582f = (float) (Math.atan2(d12, d11) + 1.5707963267948966d);
        } else {
            this.f5582f = (float) Math.toRadians(this.f5589m);
        }
    }

    q(int i11, int i12, h hVar, q qVar, q qVar2) {
        int i13 = d.f5327f;
        this.f5587k = i13;
        this.f5588l = i13;
        this.f5589m = Float.NaN;
        this.f5590n = null;
        this.f5591o = new LinkedHashMap<>();
        this.f5592p = 0;
        this.f5594r = new double[18];
        this.f5595x = new double[18];
        if (qVar.f5588l != d.f5327f) {
            r(i11, i12, hVar, qVar, qVar2);
            return;
        }
        int i14 = hVar.f5383q;
        if (i14 == 1) {
            q(hVar, qVar, qVar2);
            return;
        }
        if (i14 == 2) {
            s(i11, i12, hVar, qVar, qVar2);
        } else if (i14 != 3) {
            p(hVar, qVar, qVar2);
        } else {
            o(hVar, qVar, qVar2);
        }
    }
}
