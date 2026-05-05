package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.d;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import y6.c;
import y6.d;
import y6.f;

/* JADX INFO: compiled from: MotionController.java */
/* JADX INFO: loaded from: classes.dex */
public class m {
    private HashMap<String, y6.f> B;
    private HashMap<String, y6.d> C;
    private HashMap<String, y6.c> D;
    private k[] E;
    private int F;
    private int G;
    private View H;
    private int I;
    private float J;
    private Interpolator K;
    private boolean L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    View f5449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f5450c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f5452e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private r6.b[] f5458k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private r6.b f5459l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f5463p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    float f5464q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int[] f5465r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private double[] f5466s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private double[] f5467t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String[] f5468u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int[] f5469v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Rect f5448a = new Rect();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f5451d = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5453f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private q f5454g = new q();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private q f5455h = new q();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private l f5456i = new l();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private l f5457j = new l();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f5460m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    float f5461n = 0.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    float f5462o = 1.0f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f5470w = 4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float[] f5471x = new float[4];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ArrayList<q> f5472y = new ArrayList<>();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float[] f5473z = new float[1];
    private ArrayList<d> A = new ArrayList<>();

    /* JADX INFO: compiled from: MotionController.java */
    class a implements Interpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r6.c f5474a;

        a(r6.c cVar) {
            this.f5474a = cVar;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f11) {
            return (float) this.f5474a.a(f11);
        }
    }

    m(View view) {
        int i11 = d.f5327f;
        this.F = i11;
        this.G = i11;
        this.H = null;
        this.I = i11;
        this.J = Float.NaN;
        this.K = null;
        this.L = false;
        E(view);
    }

    private float g(float f11, float[] fArr) {
        float f12 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f13 = this.f5462o;
            if (f13 != 1.0d) {
                float f14 = this.f5461n;
                if (f11 < f14) {
                    f11 = 0.0f;
                }
                if (f11 > f14 && f11 < 1.0d) {
                    f11 = Math.min((f11 - f14) * f13, 1.0f);
                }
            }
        }
        r6.c cVar = this.f5454g.f5577a;
        float f15 = Float.NaN;
        for (q qVar : this.f5472y) {
            r6.c cVar2 = qVar.f5577a;
            if (cVar2 != null) {
                float f16 = qVar.f5579c;
                if (f16 < f11) {
                    cVar = cVar2;
                    f12 = f16;
                } else if (Float.isNaN(f15)) {
                    f15 = qVar.f5579c;
                }
            }
        }
        if (cVar != null) {
            float f17 = (Float.isNaN(f15) ? 1.0f : f15) - f12;
            double d11 = (f11 - f12) / f17;
            f11 = (((float) cVar.a(d11)) * f17) + f12;
            if (fArr != null) {
                fArr[0] = (float) cVar.b(d11);
            }
        }
        return f11;
    }

    private static Interpolator p(Context context, int i11, String str, int i12) {
        if (i11 == -2) {
            return AnimationUtils.loadInterpolator(context, i12);
        }
        if (i11 == -1) {
            return new a(r6.c.c(str));
        }
        if (i11 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i11 == 1) {
            return new AccelerateInterpolator();
        }
        if (i11 == 2) {
            return new DecelerateInterpolator();
        }
        if (i11 == 4) {
            return new BounceInterpolator();
        }
        if (i11 != 5) {
            return null;
        }
        return new OvershootInterpolator();
    }

    private float r() {
        float[] fArr = new float[2];
        float f11 = 1.0f / 99;
        double d11 = 0.0d;
        double d12 = 0.0d;
        int i11 = 0;
        float fHypot = 0.0f;
        while (i11 < 100) {
            float f12 = i11 * f11;
            double dA = f12;
            r6.c cVar = this.f5454g.f5577a;
            float f13 = Float.NaN;
            float f14 = 0.0f;
            for (q qVar : this.f5472y) {
                r6.c cVar2 = qVar.f5577a;
                if (cVar2 != null) {
                    float f15 = qVar.f5579c;
                    if (f15 < f12) {
                        cVar = cVar2;
                        f14 = f15;
                    } else if (Float.isNaN(f13)) {
                        f13 = qVar.f5579c;
                    }
                }
            }
            if (cVar != null) {
                if (Float.isNaN(f13)) {
                    f13 = 1.0f;
                }
                dA = (((float) cVar.a((f12 - f14) / r17)) * (f13 - f14)) + f14;
            }
            double d13 = dA;
            this.f5458k[0].d(d13, this.f5466s);
            int i12 = i11;
            this.f5454g.i(d13, this.f5465r, this.f5466s, fArr, 0);
            if (i12 > 0) {
                fHypot += (float) Math.hypot(d12 - ((double) fArr[1]), d11 - ((double) fArr[0]));
            }
            d11 = fArr[0];
            d12 = fArr[1];
            i11 = i12 + 1;
        }
        return fHypot;
    }

    private void t(q qVar) {
        if (Collections.binarySearch(this.f5472y, qVar) == 0) {
            Log.e("MotionController", " KeyPath position \"" + qVar.f5580d + "\" outside of range");
        }
        this.f5472y.add((-r0) - 1, qVar);
    }

    private void v(q qVar) {
        qVar.t((int) this.f5449b.getX(), (int) this.f5449b.getY(), this.f5449b.getWidth(), this.f5449b.getHeight());
    }

    public void A(int i11) {
        this.F = i11;
    }

    void B(View view) {
        q qVar = this.f5454g;
        qVar.f5579c = 0.0f;
        qVar.f5580d = 0.0f;
        qVar.t(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f5456i.m(view);
    }

    void C(Rect rect, androidx.constraintlayout.widget.d dVar, int i11, int i12) {
        m mVar;
        Rect rect2;
        int i13 = dVar.f5821e;
        if (i13 != 0) {
            mVar = this;
            rect2 = rect;
            mVar.x(rect2, this.f5448a, i13, i11, i12);
        } else {
            mVar = this;
            rect2 = rect;
        }
        q qVar = mVar.f5454g;
        qVar.f5579c = 0.0f;
        qVar.f5580d = 0.0f;
        v(qVar);
        mVar.f5454g.t(rect2.left, rect2.top, rect2.width(), rect2.height());
        d.a aVarY = dVar.y(mVar.f5450c);
        mVar.f5454g.a(aVarY);
        mVar.f5460m = aVarY.f5828d.f5896g;
        mVar.f5456i.l(rect2, dVar, i13, mVar.f5450c);
        mVar.G = aVarY.f5830f.f5918i;
        d.c cVar = aVarY.f5828d;
        mVar.I = cVar.f5900k;
        mVar.J = cVar.f5899j;
        Context context = mVar.f5449b.getContext();
        d.c cVar2 = aVarY.f5828d;
        mVar.K = p(context, cVar2.f5902m, cVar2.f5901l, cVar2.f5903n);
    }

    public void D(y6.e eVar, View view, int i11, int i12, int i13) {
        q qVar = this.f5454g;
        qVar.f5579c = 0.0f;
        qVar.f5580d = 0.0f;
        Rect rect = new Rect();
        if (i11 == 1) {
            int i14 = eVar.f90053b + eVar.f90055d;
            rect.left = ((eVar.f90054c + eVar.f90056e) - eVar.b()) / 2;
            rect.top = i12 - ((i14 + eVar.a()) / 2);
            rect.right = rect.left + eVar.b();
            rect.bottom = rect.top + eVar.a();
        } else if (i11 == 2) {
            int i15 = eVar.f90053b + eVar.f90055d;
            rect.left = i13 - (((eVar.f90054c + eVar.f90056e) + eVar.b()) / 2);
            rect.top = (i15 - eVar.a()) / 2;
            rect.right = rect.left + eVar.b();
            rect.bottom = rect.top + eVar.a();
        }
        this.f5454g.t(rect.left, rect.top, rect.width(), rect.height());
        this.f5456i.k(rect, view, i11, eVar.f90052a);
    }

    public void E(View view) {
        this.f5449b = view;
        this.f5450c = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            this.f5452e = ((ConstraintLayout.b) layoutParams).a();
        }
    }

    public void F(int i11, int i12, float f11, long j11) {
        ArrayList arrayList;
        String[] strArr;
        q[] qVarArr;
        androidx.constraintlayout.widget.a aVar;
        y6.f fVarH;
        androidx.constraintlayout.widget.a aVar2;
        Integer num;
        y6.d dVarF;
        androidx.constraintlayout.widget.a aVar3;
        new HashSet();
        HashSet<String> hashSet = new HashSet<>();
        HashSet<String> hashSet2 = new HashSet<>();
        HashSet<String> hashSet3 = new HashSet<>();
        HashMap<String, Integer> map = new HashMap<>();
        int i13 = this.F;
        if (i13 != d.f5327f) {
            this.f5454g.f5587k = i13;
        }
        this.f5456i.i(this.f5457j, hashSet2);
        ArrayList<d> arrayList2 = this.A;
        if (arrayList2 != null) {
            arrayList = null;
            for (d dVar : arrayList2) {
                if (dVar instanceof h) {
                    h hVar = (h) dVar;
                    t(new q(i11, i12, hVar, this.f5454g, this.f5455h));
                    int i14 = hVar.f5387g;
                    if (i14 != d.f5327f) {
                        this.f5453f = i14;
                    }
                } else if (dVar instanceof f) {
                    dVar.d(hashSet3);
                } else if (dVar instanceof j) {
                    dVar.d(hashSet);
                } else if (dVar instanceof k) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((k) dVar);
                } else {
                    dVar.g(map);
                    dVar.d(hashSet2);
                }
            }
        } else {
            arrayList = null;
        }
        int i15 = 0;
        if (arrayList != null) {
            this.E = (k[]) arrayList.toArray(new k[0]);
        }
        char c11 = 1;
        if (!hashSet2.isEmpty()) {
            this.C = new HashMap<>();
            for (String str : hashSet2) {
                if (str.startsWith("CUSTOM,")) {
                    SparseArray sparseArray = new SparseArray();
                    String str2 = str.split(",")[1];
                    for (d dVar2 : this.A) {
                        HashMap<String, androidx.constraintlayout.widget.a> map2 = dVar2.f5332e;
                        if (map2 != null && (aVar3 = map2.get(str2)) != null) {
                            sparseArray.append(dVar2.f5328a, aVar3);
                        }
                    }
                    dVarF = y6.d.e(str, sparseArray);
                } else {
                    dVarF = y6.d.f(str);
                }
                if (dVarF != null) {
                    dVarF.c(str);
                    this.C.put(str, dVarF);
                }
            }
            ArrayList<d> arrayList3 = this.A;
            if (arrayList3 != null) {
                for (d dVar3 : arrayList3) {
                    if (dVar3 instanceof e) {
                        dVar3.a(this.C);
                    }
                }
            }
            this.f5456i.a(this.C, 0);
            this.f5457j.a(this.C, 100);
            for (String str3 : this.C.keySet()) {
                int iIntValue = (!map.containsKey(str3) || (num = map.get(str3)) == null) ? 0 : num.intValue();
                y6.d dVar4 = this.C.get(str3);
                if (dVar4 != null) {
                    dVar4.d(iIntValue);
                }
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.B == null) {
                this.B = new HashMap<>();
            }
            for (String str4 : hashSet) {
                if (!this.B.containsKey(str4)) {
                    if (str4.startsWith("CUSTOM,")) {
                        SparseArray sparseArray2 = new SparseArray();
                        String str5 = str4.split(",")[1];
                        for (d dVar5 : this.A) {
                            HashMap<String, androidx.constraintlayout.widget.a> map3 = dVar5.f5332e;
                            if (map3 != null && (aVar2 = map3.get(str5)) != null) {
                                sparseArray2.append(dVar5.f5328a, aVar2);
                            }
                        }
                        fVarH = y6.f.g(str4, sparseArray2);
                    } else {
                        fVarH = y6.f.h(str4, j11);
                    }
                    if (fVarH != null) {
                        fVarH.d(str4);
                        this.B.put(str4, fVarH);
                    }
                }
            }
            ArrayList<d> arrayList4 = this.A;
            if (arrayList4 != null) {
                for (d dVar6 : arrayList4) {
                    if (dVar6 instanceof j) {
                        ((j) dVar6).Q(this.B);
                    }
                }
            }
            for (String str6 : this.B.keySet()) {
                this.B.get(str6).e(map.containsKey(str6) ? map.get(str6).intValue() : 0);
            }
        }
        int size = this.f5472y.size();
        int i16 = size + 2;
        q[] qVarArr2 = new q[i16];
        qVarArr2[0] = this.f5454g;
        qVarArr2[size + 1] = this.f5455h;
        if (this.f5472y.size() > 0 && this.f5453f == -1) {
            this.f5453f = 0;
        }
        Iterator<q> it = this.f5472y.iterator();
        int i17 = 1;
        while (it.hasNext()) {
            qVarArr2[i17] = it.next();
            i17++;
        }
        HashSet hashSet4 = new HashSet();
        for (String str7 : this.f5455h.f5591o.keySet()) {
            if (this.f5454g.f5591o.containsKey(str7)) {
                if (!hashSet2.contains("CUSTOM," + str7)) {
                    hashSet4.add(str7);
                }
            }
        }
        String[] strArr2 = (String[]) hashSet4.toArray(new String[0]);
        this.f5468u = strArr2;
        this.f5469v = new int[strArr2.length];
        int i18 = 0;
        while (true) {
            strArr = this.f5468u;
            if (i18 >= strArr.length) {
                break;
            }
            String str8 = strArr[i18];
            this.f5469v[i18] = 0;
            int i19 = 0;
            while (true) {
                if (i19 >= i16) {
                    break;
                }
                if (qVarArr2[i19].f5591o.containsKey(str8) && (aVar = qVarArr2[i19].f5591o.get(str8)) != null) {
                    int[] iArr = this.f5469v;
                    iArr[i18] = iArr[i18] + aVar.h();
                    break;
                }
                i19++;
            }
            i18++;
        }
        boolean z11 = qVarArr2[0].f5587k != d.f5327f;
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i21 = 1; i21 < i16; i21++) {
            qVarArr2[i21].d(qVarArr2[i21 - 1], zArr, this.f5468u, z11);
        }
        int i22 = 0;
        for (int i23 = 1; i23 < length; i23++) {
            if (zArr[i23]) {
                i22++;
            }
        }
        this.f5465r = new int[i22];
        int i24 = 2;
        int iMax = Math.max(2, i22);
        this.f5466s = new double[iMax];
        this.f5467t = new double[iMax];
        int i25 = 0;
        for (int i26 = 1; i26 < length; i26++) {
            if (zArr[i26]) {
                this.f5465r[i25] = i26;
                i25++;
            }
        }
        int[] iArr2 = {i16, this.f5465r.length};
        Class cls = Double.TYPE;
        double[][] dArr = (double[][]) Array.newInstance((Class<?>) cls, iArr2);
        double[] dArr2 = new double[i16];
        for (int i27 = 0; i27 < i16; i27++) {
            qVarArr2[i27].h(dArr[i27], this.f5465r);
            dArr2[i27] = qVarArr2[i27].f5579c;
        }
        int i28 = 0;
        while (true) {
            int[] iArr3 = this.f5465r;
            if (i28 >= iArr3.length) {
                break;
            }
            if (iArr3[i28] < q.f5576y.length) {
                String str9 = q.f5576y[this.f5465r[i28]] + " [";
                for (int i29 = 0; i29 < i16; i29++) {
                    str9 = str9 + dArr[i29][i28];
                }
            }
            i28++;
        }
        this.f5458k = new r6.b[this.f5468u.length + 1];
        int i31 = 0;
        while (true) {
            String[] strArr3 = this.f5468u;
            if (i31 >= strArr3.length) {
                break;
            }
            String str10 = strArr3[i31];
            int i32 = i15;
            int i33 = i32;
            double[] dArr3 = null;
            double[][] dArr4 = null;
            while (i32 < i16) {
                char c12 = c11;
                if (qVarArr2[i32].n(str10)) {
                    if (dArr4 == null) {
                        dArr3 = new double[i16];
                        int[] iArr4 = new int[i24];
                        iArr4[c12] = qVarArr2[i32].l(str10);
                        iArr4[i15] = i16;
                        dArr4 = (double[][]) Array.newInstance((Class<?>) cls, iArr4);
                    }
                    q qVar = qVarArr2[i32];
                    qVarArr = qVarArr2;
                    dArr3[i33] = qVar.f5579c;
                    qVar.k(str10, dArr4[i33], 0);
                    i33++;
                } else {
                    qVarArr = qVarArr2;
                }
                i32++;
                c11 = c12;
                qVarArr2 = qVarArr;
                i24 = 2;
                i15 = 0;
            }
            i31++;
            this.f5458k[i31] = r6.b.a(this.f5453f, Arrays.copyOf(dArr3, i33), (double[][]) Arrays.copyOf(dArr4, i33));
            c11 = c11;
            qVarArr2 = qVarArr2;
            i24 = 2;
            i15 = 0;
        }
        q[] qVarArr3 = qVarArr2;
        char c13 = c11;
        this.f5458k[0] = r6.b.a(this.f5453f, dArr2, dArr);
        if (qVarArr3[0].f5587k != d.f5327f) {
            int[] iArr5 = new int[i16];
            double[] dArr5 = new double[i16];
            int[] iArr6 = new int[2];
            iArr6[c13] = 2;
            iArr6[0] = i16;
            double[][] dArr6 = (double[][]) Array.newInstance((Class<?>) cls, iArr6);
            for (int i34 = 0; i34 < i16; i34++) {
                iArr5[i34] = qVarArr3[i34].f5587k;
                dArr5[i34] = r7.f5579c;
                double[] dArr7 = dArr6[i34];
                dArr7[0] = r7.f5581e;
                dArr7[c13] = r7.f5582f;
            }
            this.f5459l = r6.b.b(iArr5, dArr5, dArr6);
        }
        this.D = new HashMap<>();
        if (this.A != null) {
            float fR = Float.NaN;
            for (String str11 : hashSet3) {
                y6.c cVarH = y6.c.h(str11);
                if (cVarH != null) {
                    if (cVarH.g() && Float.isNaN(fR)) {
                        fR = r();
                    }
                    cVarH.e(str11);
                    this.D.put(str11, cVarH);
                }
            }
            for (d dVar7 : this.A) {
                if (dVar7 instanceof f) {
                    ((f) dVar7).U(this.D);
                }
            }
            Iterator<y6.c> it2 = this.D.values().iterator();
            while (it2.hasNext()) {
                it2.next().f(fR);
            }
        }
    }

    public void G(m mVar) {
        this.f5454g.w(mVar, mVar.f5454g);
        this.f5455h.w(mVar, mVar.f5455h);
    }

    public void a(d dVar) {
        this.A.add(dVar);
    }

    void b(ArrayList<d> arrayList) {
        this.A.addAll(arrayList);
    }

    int c(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] dArrG = this.f5458k[0].g();
        if (iArr != null) {
            Iterator<q> it = this.f5472y.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                iArr[i11] = it.next().f5592p;
                i11++;
            }
        }
        int i12 = 0;
        for (int i13 = 0; i13 < dArrG.length; i13++) {
            this.f5458k[0].d(dArrG[i13], this.f5466s);
            this.f5454g.i(dArrG[i13], this.f5465r, this.f5466s, fArr, i12);
            i12 += 2;
        }
        return i12 / 2;
    }

    void d(float[] fArr, int i11) {
        int i12 = i11;
        float f11 = 1.0f;
        float f12 = 1.0f / (i12 - 1);
        HashMap<String, y6.d> map = this.C;
        y6.d dVar = map == null ? null : map.get("translationX");
        HashMap<String, y6.d> map2 = this.C;
        y6.d dVar2 = map2 == null ? null : map2.get("translationY");
        HashMap<String, y6.c> map3 = this.D;
        y6.c cVar = map3 == null ? null : map3.get("translationX");
        HashMap<String, y6.c> map4 = this.D;
        y6.c cVar2 = map4 != null ? map4.get("translationY") : null;
        int i13 = 0;
        while (i13 < i12) {
            float fMin = i13 * f12;
            float f13 = this.f5462o;
            float f14 = 0.0f;
            if (f13 != f11) {
                float f15 = this.f5461n;
                if (fMin < f15) {
                    fMin = 0.0f;
                }
                if (fMin > f15 && fMin < 1.0d) {
                    fMin = Math.min((fMin - f15) * f13, f11);
                }
            }
            double dA = fMin;
            r6.c cVar3 = this.f5454g.f5577a;
            float f16 = Float.NaN;
            for (q qVar : this.f5472y) {
                r6.c cVar4 = qVar.f5577a;
                if (cVar4 != null) {
                    float f17 = qVar.f5579c;
                    if (f17 < fMin) {
                        f14 = f17;
                        cVar3 = cVar4;
                    } else if (Float.isNaN(f16)) {
                        f16 = qVar.f5579c;
                    }
                }
            }
            if (cVar3 != null) {
                if (Float.isNaN(f16)) {
                    f16 = 1.0f;
                }
                dA = (((float) cVar3.a((fMin - f14) / r16)) * (f16 - f14)) + f14;
            }
            this.f5458k[0].d(dA, this.f5466s);
            r6.b bVar = this.f5459l;
            if (bVar != null) {
                double[] dArr = this.f5466s;
                if (dArr.length > 0) {
                    bVar.d(dA, dArr);
                }
            }
            int i14 = i13 * 2;
            this.f5454g.i(dA, this.f5465r, this.f5466s, fArr, i14);
            if (cVar != null) {
                fArr[i14] = fArr[i14] + cVar.a(fMin);
            } else if (dVar != null) {
                fArr[i14] = fArr[i14] + dVar.a(fMin);
            }
            if (cVar2 != null) {
                int i15 = i14 + 1;
                fArr[i15] = fArr[i15] + cVar2.a(fMin);
            } else if (dVar2 != null) {
                int i16 = i14 + 1;
                fArr[i16] = fArr[i16] + dVar2.a(fMin);
            }
            i13++;
            i12 = i11;
            f11 = 1.0f;
        }
    }

    void e(float f11, float[] fArr, int i11) {
        this.f5458k[0].d(g(f11, null), this.f5466s);
        this.f5454g.m(this.f5465r, this.f5466s, fArr, i11);
    }

    void f(boolean z11) {
        if (!"button".equals(androidx.constraintlayout.motion.widget.a.d(this.f5449b)) || this.E == null) {
            return;
        }
        int i11 = 0;
        while (true) {
            k[] kVarArr = this.E;
            if (i11 >= kVarArr.length) {
                return;
            }
            kVarArr[i11].u(z11 ? -100.0f : 100.0f, this.f5449b);
            i11++;
        }
    }

    public int h() {
        return this.f5454g.f5588l;
    }

    public void i(double d11, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.f5458k[0].d(d11, dArr);
        this.f5458k[0].f(d11, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.f5454g.j(d11, this.f5465r, dArr, fArr, dArr2, fArr2);
    }

    public float j() {
        return this.f5463p;
    }

    public float k() {
        return this.f5464q;
    }

    void l(float f11, float f12, float f13, float[] fArr) {
        double[] dArr;
        float fG = g(f11, this.f5473z);
        r6.b[] bVarArr = this.f5458k;
        int i11 = 0;
        if (bVarArr == null) {
            q qVar = this.f5455h;
            float f14 = qVar.f5581e;
            q qVar2 = this.f5454g;
            float f15 = f14 - qVar2.f5581e;
            float f16 = qVar.f5582f - qVar2.f5582f;
            float f17 = (qVar.f5583g - qVar2.f5583g) + f15;
            float f18 = (qVar.f5584h - qVar2.f5584h) + f16;
            fArr[0] = (f15 * (1.0f - f12)) + (f17 * f12);
            fArr[1] = (f16 * (1.0f - f13)) + (f18 * f13);
            return;
        }
        double d11 = fG;
        bVarArr[0].f(d11, this.f5467t);
        this.f5458k[0].d(d11, this.f5466s);
        float f19 = this.f5473z[0];
        while (true) {
            dArr = this.f5467t;
            if (i11 >= dArr.length) {
                break;
            }
            dArr[i11] = dArr[i11] * ((double) f19);
            i11++;
        }
        r6.b bVar = this.f5459l;
        if (bVar == null) {
            this.f5454g.u(f12, f13, fArr, this.f5465r, dArr, this.f5466s);
            return;
        }
        double[] dArr2 = this.f5466s;
        if (dArr2.length > 0) {
            bVar.d(d11, dArr2);
            this.f5459l.f(d11, this.f5467t);
            this.f5454g.u(f12, f13, fArr, this.f5465r, this.f5467t, this.f5466s);
        }
    }

    public int m() {
        int iMax = this.f5454g.f5578b;
        Iterator<q> it = this.f5472y.iterator();
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().f5578b);
        }
        return Math.max(iMax, this.f5455h.f5578b);
    }

    public float n() {
        return this.f5455h.f5581e;
    }

    public float o() {
        return this.f5455h.f5582f;
    }

    q q(int i11) {
        return this.f5472y.get(i11);
    }

    public View s() {
        return this.f5449b;
    }

    public String toString() {
        return " start: x: " + this.f5454g.f5581e + " y: " + this.f5454g.f5582f + " end: x: " + this.f5455h.f5581e + " y: " + this.f5455h.f5582f;
    }

    boolean u(View view, float f11, long j11, r6.d dVar) {
        f.d dVar2;
        boolean zJ;
        View view2;
        View view3;
        float f12;
        float f13;
        double d11;
        View view4 = view;
        float fG = g(f11, null);
        int i11 = this.I;
        if (i11 != d.f5327f) {
            float f14 = 1.0f / i11;
            float fFloor = ((float) Math.floor(fG / f14)) * f14;
            float f15 = (fG % f14) / f14;
            if (!Float.isNaN(this.J)) {
                f15 = (f15 + this.J) % 1.0f;
            }
            Interpolator interpolator = this.K;
            fG = ((interpolator != null ? interpolator.getInterpolation(f15) : ((double) f15) > 0.5d ? 1.0f : 0.0f) * f14) + fFloor;
        }
        HashMap<String, y6.d> map = this.C;
        if (map != null) {
            Iterator<y6.d> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().g(view4, fG);
            }
        }
        HashMap<String, y6.f> map2 = this.B;
        if (map2 != null) {
            f.d dVar3 = null;
            boolean zI = false;
            for (y6.f fVar : map2.values()) {
                if (fVar instanceof f.d) {
                    dVar3 = (f.d) fVar;
                } else {
                    zI |= fVar.i(view4, fG, j11, dVar);
                    view4 = view;
                }
            }
            zJ = zI;
            dVar2 = dVar3;
        } else {
            dVar2 = null;
            zJ = false;
        }
        r6.b[] bVarArr = this.f5458k;
        if (bVarArr != null) {
            double d12 = fG;
            bVarArr[0].d(d12, this.f5466s);
            this.f5458k[0].f(d12, this.f5467t);
            r6.b bVar = this.f5459l;
            if (bVar != null) {
                double[] dArr = this.f5466s;
                if (dArr.length > 0) {
                    bVar.d(d12, dArr);
                    this.f5459l.f(d12, this.f5467t);
                }
            }
            if (this.L) {
                view3 = view;
                f12 = 1.0f;
                f13 = 0.0f;
                d11 = d12;
            } else {
                float f16 = fG;
                f12 = 1.0f;
                d11 = d12;
                f13 = 0.0f;
                this.f5454g.v(f16, view, this.f5465r, this.f5466s, this.f5467t, null, this.f5451d);
                fG = f16;
                view3 = view;
                this.f5451d = false;
            }
            if (this.G != d.f5327f) {
                if (this.H == null) {
                    this.H = ((View) view3.getParent()).findViewById(this.G);
                }
                if (this.H != null) {
                    float top = (r1.getTop() + this.H.getBottom()) / 2.0f;
                    float left = (this.H.getLeft() + this.H.getRight()) / 2.0f;
                    if (view3.getRight() - view3.getLeft() > 0 && view3.getBottom() - view3.getTop() > 0) {
                        view3.setPivotX(left - view3.getLeft());
                        view3.setPivotY(top - view3.getTop());
                    }
                }
            }
            HashMap<String, y6.d> map3 = this.C;
            if (map3 != null) {
                for (y6.d dVar4 : map3.values()) {
                    if (dVar4 instanceof d.C1318d) {
                        double[] dArr2 = this.f5467t;
                        if (dArr2.length > 1) {
                            ((d.C1318d) dVar4).h(view3, fG, dArr2[0], dArr2[1]);
                        }
                    }
                    view3 = view;
                }
            }
            if (dVar2 != null) {
                double[] dArr3 = this.f5467t;
                view2 = view;
                float f17 = fG;
                fG = f17;
                zJ |= dVar2.j(view2, dVar, f17, j11, dArr3[0], dArr3[1]);
            } else {
                view2 = view;
            }
            int i12 = 1;
            while (true) {
                r6.b[] bVarArr2 = this.f5458k;
                if (i12 >= bVarArr2.length) {
                    break;
                }
                bVarArr2[i12].e(d11, this.f5471x);
                y6.a.b(this.f5454g.f5591o.get(this.f5468u[i12 - 1]), view2, this.f5471x);
                i12++;
            }
            l lVar = this.f5456i;
            if (lVar.f5429b == 0) {
                if (fG <= f13) {
                    view2.setVisibility(lVar.f5430c);
                } else if (fG >= f12) {
                    view2.setVisibility(this.f5457j.f5430c);
                } else if (this.f5457j.f5430c != lVar.f5430c) {
                    view2.setVisibility(0);
                }
            }
            if (this.E != null) {
                int i13 = 0;
                while (true) {
                    k[] kVarArr = this.E;
                    if (i13 >= kVarArr.length) {
                        break;
                    }
                    kVarArr[i13].u(fG, view2);
                    i13++;
                }
            }
        } else {
            view2 = view;
            q qVar = this.f5454g;
            float f18 = qVar.f5581e;
            q qVar2 = this.f5455h;
            float f19 = f18 + ((qVar2.f5581e - f18) * fG);
            float f21 = qVar.f5582f;
            float f22 = f21 + ((qVar2.f5582f - f21) * fG);
            float f23 = qVar.f5583g;
            float f24 = qVar2.f5583g;
            float f25 = qVar.f5584h;
            float f26 = qVar2.f5584h;
            float f27 = f19 + 0.5f;
            int i14 = (int) f27;
            float f28 = f22 + 0.5f;
            int i15 = (int) f28;
            int i16 = (int) (f27 + ((f24 - f23) * fG) + f23);
            int i17 = (int) (f28 + ((f26 - f25) * fG) + f25);
            int i18 = i16 - i14;
            int i19 = i17 - i15;
            if (f24 != f23 || f26 != f25 || this.f5451d) {
                view2.measure(View.MeasureSpec.makeMeasureSpec(i18, WXVideoFileObject.FILE_SIZE_LIMIT), View.MeasureSpec.makeMeasureSpec(i19, WXVideoFileObject.FILE_SIZE_LIMIT));
                this.f5451d = false;
            }
            view2.layout(i14, i15, i16, i17);
        }
        HashMap<String, y6.c> map4 = this.D;
        if (map4 != null) {
            for (y6.c cVar : map4.values()) {
                if (cVar instanceof c.d) {
                    double[] dArr4 = this.f5467t;
                    ((c.d) cVar).j(view2, fG, dArr4[0], dArr4[1]);
                } else {
                    cVar.i(view2, fG);
                }
            }
        }
        return zJ;
    }

    public void w() {
        this.f5451d = true;
    }

    void x(Rect rect, Rect rect2, int i11, int i12, int i13) {
        if (i11 == 1) {
            int i14 = rect.left + rect.right;
            rect2.left = ((rect.top + rect.bottom) - rect.width()) / 2;
            rect2.top = i13 - ((i14 + rect.height()) / 2);
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i11 == 2) {
            int i15 = rect.left + rect.right;
            rect2.left = i12 - (((rect.top + rect.bottom) + rect.width()) / 2);
            rect2.top = (i15 - rect.height()) / 2;
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i11 == 3) {
            int i16 = rect.left + rect.right;
            rect2.left = ((rect.height() / 2) + rect.top) - (i16 / 2);
            rect2.top = i13 - ((i16 + rect.height()) / 2);
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i11 != 4) {
            return;
        }
        int i17 = rect.left + rect.right;
        rect2.left = i12 - (((rect.bottom + rect.top) + rect.width()) / 2);
        rect2.top = (i17 - rect.height()) / 2;
        rect2.right = rect2.left + rect.width();
        rect2.bottom = rect2.top + rect.height();
    }

    void y(View view) {
        q qVar = this.f5454g;
        qVar.f5579c = 0.0f;
        qVar.f5580d = 0.0f;
        this.L = true;
        qVar.t(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f5455h.t(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f5456i.m(view);
        this.f5457j.m(view);
    }

    void z(Rect rect, androidx.constraintlayout.widget.d dVar, int i11, int i12) {
        m mVar;
        int i13 = dVar.f5821e;
        if (i13 != 0) {
            mVar = this;
            mVar.x(rect, this.f5448a, i13, i11, i12);
            rect = mVar.f5448a;
        } else {
            mVar = this;
        }
        q qVar = mVar.f5455h;
        qVar.f5579c = 1.0f;
        qVar.f5580d = 1.0f;
        v(qVar);
        mVar.f5455h.t(rect.left, rect.top, rect.width(), rect.height());
        mVar.f5455h.a(dVar.y(mVar.f5450c));
        mVar.f5457j.l(rect, dVar, i13, mVar.f5450c);
    }
}
