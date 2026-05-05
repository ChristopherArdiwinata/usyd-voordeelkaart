package com.google.android.material.carousel;

import androidx.annotation.NonNull;
import com.google.android.material.carousel.c;
import com.google.android.material.carousel.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: KeylineStateList.java */
/* JADX INFO: loaded from: classes4.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f17450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<e> f17451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<e> f17452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float[] f17453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float[] f17454e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f17455f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f17456g;

    /* JADX INFO: compiled from: KeylineStateList.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17457a;

        static {
            int[] iArr = new int[c.a.values().length];
            f17457a = iArr;
            try {
                iArr[c.a.CONTAINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private f(@NonNull e eVar, List<e> list, List<e> list2) {
        this.f17450a = eVar;
        this.f17451b = Collections.unmodifiableList(list);
        this.f17452c = Collections.unmodifiableList(list2);
        float f11 = list.get(list.size() - 1).d().f17442a - eVar.d().f17442a;
        this.f17455f = f11;
        float f12 = eVar.k().f17442a - list2.get(list2.size() - 1).k().f17442a;
        this.f17456g = f12;
        this.f17453d = m(f11, list, true);
        this.f17454e = m(f12, list2, false);
    }

    private e a(List<e> list, float f11, float[] fArr) {
        float[] fArrO = o(list, f11, fArr);
        return fArrO[0] >= 0.5f ? list.get((int) fArrO[2]) : list.get((int) fArrO[1]);
    }

    private static int b(e eVar, float f11) {
        for (int iJ = eVar.j(); iJ < eVar.h().size(); iJ++) {
            if (f11 == eVar.h().get(iJ).f17444c) {
                return iJ;
            }
        }
        return eVar.h().size() - 1;
    }

    private static int c(e eVar) {
        for (int i11 = 0; i11 < eVar.h().size(); i11++) {
            if (!eVar.h().get(i11).f17446e) {
                return i11;
            }
        }
        return -1;
    }

    private static int d(e eVar, float f11) {
        for (int iC = eVar.c() - 1; iC >= 0; iC--) {
            if (f11 == eVar.h().get(iC).f17444c) {
                return iC;
            }
        }
        return 0;
    }

    private static int e(e eVar) {
        for (int size = eVar.h().size() - 1; size >= 0; size--) {
            if (!eVar.h().get(size).f17446e) {
                return size;
            }
        }
        return -1;
    }

    static f f(bs.a aVar, e eVar, float f11, float f12, float f13, c.a aVar2) {
        return new f(eVar, p(aVar, eVar, f11, f12, aVar2), n(aVar, eVar, f11, f13, aVar2));
    }

    private static float[] m(float f11, List<e> list, boolean z11) {
        int size = list.size();
        float[] fArr = new float[size];
        int i11 = 1;
        while (i11 < size) {
            int i12 = i11 - 1;
            e eVar = list.get(i12);
            e eVar2 = list.get(i11);
            fArr[i11] = i11 == size + (-1) ? 1.0f : fArr[i12] + ((z11 ? eVar2.d().f17442a - eVar.d().f17442a : eVar.k().f17442a - eVar2.k().f17442a) / f11);
            i11++;
        }
        return fArr;
    }

    private static List<e> n(bs.a aVar, e eVar, float f11, float f12, c.a aVar2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(eVar);
        int iE = e(eVar);
        int iF = aVar.e() ? aVar.f() : aVar.g();
        if (!r(aVar, eVar) && iE != -1) {
            int iJ = iE - eVar.j();
            float f13 = eVar.d().f17443b - (eVar.d().f17445d / 2.0f);
            if (iJ <= 0 && eVar.i().f17447f > 0.0f) {
                arrayList.add(x(eVar, (f13 - eVar.i().f17447f) - f12, iF));
                return arrayList;
            }
            float f14 = 0.0f;
            int i11 = 0;
            while (i11 < iJ) {
                e eVar2 = (e) arrayList.get(arrayList.size() - 1);
                int i12 = iE - i11;
                float f15 = f14 + eVar.h().get(i12).f17447f;
                int i13 = i12 + 1;
                int i14 = iF;
                e eVarT = t(eVar2, iE, i13 < eVar.h().size() ? d(eVar2, eVar.h().get(i13).f17444c) + 1 : 0, f13 - f15, eVar.c() + i11 + 1, eVar.j() + i11 + 1, i14);
                if (i11 == iJ - 1 && f12 > 0.0f) {
                    eVarT = u(eVarT, f12, i14, false, f11, aVar2);
                    i14 = i14;
                }
                arrayList.add(eVarT);
                i11++;
                iF = i14;
                f14 = f15;
            }
        } else if (f12 > 0.0f) {
            arrayList.add(u(eVar, f12, iF, false, f11, aVar2));
        }
        return arrayList;
    }

    private static float[] o(List<e> list, float f11, float[] fArr) {
        int size = list.size();
        float f12 = fArr[0];
        int i11 = 1;
        while (i11 < size) {
            float f13 = fArr[i11];
            if (f11 <= f13) {
                return new float[]{yr.b.b(0.0f, 1.0f, f12, f13, f11), i11 - 1, i11};
            }
            i11++;
            f12 = f13;
        }
        return new float[]{0.0f, 0.0f, 0.0f};
    }

    private static List<e> p(bs.a aVar, e eVar, float f11, float f12, c.a aVar2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(eVar);
        int iC = c(eVar);
        int iF = aVar.e() ? aVar.f() : aVar.g();
        if (!q(eVar) && iC != -1) {
            int iC2 = eVar.c() - iC;
            float f13 = eVar.d().f17443b - (eVar.d().f17445d / 2.0f);
            if (iC2 <= 0 && eVar.b().f17447f > 0.0f) {
                arrayList.add(x(eVar, f13 + eVar.b().f17447f + f12, iF));
                return arrayList;
            }
            float f14 = 0.0f;
            for (int i11 = 0; i11 < iC2; i11++) {
                e eVar2 = (e) arrayList.get(arrayList.size() - 1);
                int i12 = iC + i11;
                int size = eVar.h().size() - 1;
                f14 += eVar.h().get(i12).f17447f;
                int i13 = i12 - 1;
                if (i13 >= 0) {
                    size = b(eVar2, eVar.h().get(i13).f17444c) - 1;
                }
                int i14 = iF;
                e eVarT = t(eVar2, iC, size, f13 + f14, (eVar.c() - i11) - 1, (eVar.j() - i11) - 1, i14);
                iF = i14;
                if (i11 == iC2 - 1 && f12 > 0.0f) {
                    eVarT = u(eVarT, f12, iF, true, f11, aVar2);
                }
                arrayList.add(eVarT);
            }
        } else if (f12 > 0.0f) {
            arrayList.add(u(eVar, f12, iF, true, f11, aVar2));
        }
        return arrayList;
    }

    private static boolean q(e eVar) {
        return eVar.b().f17443b - (eVar.b().f17445d / 2.0f) >= 0.0f && eVar.b() == eVar.e();
    }

    private static boolean r(bs.a aVar, e eVar) {
        int iG = aVar.g();
        if (aVar.e()) {
            iG = aVar.f();
        }
        return eVar.i().f17443b + (eVar.i().f17445d / 2.0f) <= ((float) iG) && eVar.i() == eVar.l();
    }

    private static e s(List<e> list, float f11, float[] fArr) {
        float[] fArrO = o(list, f11, fArr);
        return e.o(list.get((int) fArrO[1]), list.get((int) fArrO[2]), fArrO[0]);
    }

    private static e t(e eVar, int i11, int i12, float f11, int i13, int i14, int i15) {
        ArrayList arrayList = new ArrayList(eVar.h());
        arrayList.add(i12, (e.c) arrayList.remove(i11));
        e.b bVar = new e.b(eVar.g(), i15);
        int i16 = 0;
        while (i16 < arrayList.size()) {
            e.c cVar = (e.c) arrayList.get(i16);
            float f12 = cVar.f17445d;
            bVar.e(f11 + (f12 / 2.0f), cVar.f17444c, f12, i16 >= i13 && i16 <= i14, cVar.f17446e, cVar.f17447f);
            f11 += cVar.f17445d;
            i16++;
        }
        return bVar.i();
    }

    @NonNull
    private static e u(@NonNull e eVar, float f11, int i11, boolean z11, float f12, c.a aVar) {
        return a.f17457a[aVar.ordinal()] != 1 ? w(eVar, f11, i11, z11) : v(eVar, f11, i11, z11, f12);
    }

    private static e v(e eVar, float f11, int i11, boolean z11, float f12) {
        ArrayList arrayList = new ArrayList(eVar.h());
        e.b bVar = new e.b(eVar.g(), i11);
        float fM = f11 / eVar.m();
        float f13 = z11 ? f11 : 0.0f;
        int i12 = 0;
        while (i12 < arrayList.size()) {
            e.c cVar = (e.c) arrayList.get(i12);
            if (cVar.f17446e) {
                bVar.e(cVar.f17443b, cVar.f17444c, cVar.f17445d, false, true, cVar.f17447f);
            } else {
                boolean z12 = i12 >= eVar.c() && i12 <= eVar.j();
                float f14 = cVar.f17445d - fM;
                float fB = c.b(f14, eVar.g(), f12);
                float f15 = (f14 / 2.0f) + f13;
                float fAbs = Math.abs(f15 - cVar.f17443b);
                bVar.f(f15, fB, f14, z12, false, cVar.f17447f, z11 ? fAbs : 0.0f, z11 ? 0.0f : fAbs);
                f13 += f14;
            }
            i12++;
        }
        return bVar.i();
    }

    @NonNull
    private static e w(@NonNull e eVar, float f11, int i11, boolean z11) {
        ArrayList arrayList = new ArrayList(eVar.h());
        e.b bVar = new e.b(eVar.g(), i11);
        boolean z12 = true;
        int size = z11 ? 0 : arrayList.size() - 1;
        int i12 = 0;
        while (i12 < arrayList.size()) {
            e.c cVar = (e.c) arrayList.get(i12);
            if (cVar.f17446e && i12 == size) {
                bVar.e(cVar.f17443b, cVar.f17444c, cVar.f17445d, false, true, cVar.f17447f);
            } else {
                float f12 = cVar.f17443b;
                float f13 = z11 ? f12 + f11 : f12 - f11;
                float f14 = z11 ? f11 : 0.0f;
                float f15 = z11 ? 0.0f : f11;
                boolean z13 = (i12 < eVar.c() || i12 > eVar.j()) ? false : z12;
                float f16 = f13;
                float f17 = cVar.f17444c;
                float f18 = cVar.f17445d;
                bVar.f(f16, f17, f18, z13, cVar.f17446e, Math.abs(z11 ? Math.max(0.0f, ((f18 / 2.0f) + f16) - i11) : Math.min(0.0f, f16 - (f18 / 2.0f))), f14, f15);
            }
            i12++;
            z12 = true;
        }
        return bVar.i();
    }

    private static e x(e eVar, float f11, int i11) {
        return t(eVar, 0, 0, f11, eVar.c(), eVar.j(), i11);
    }

    e g() {
        return this.f17450a;
    }

    e h() {
        return this.f17452c.get(r0.size() - 1);
    }

    Map<Integer, e> i(int i11, int i12, int i13, boolean z11) {
        float fG = this.f17450a.g();
        HashMap map = new HashMap();
        int i14 = 0;
        int i15 = 0;
        while (true) {
            if (i14 >= i11) {
                break;
            }
            int i16 = z11 ? (i11 - i14) - 1 : i14;
            if (i16 * fG * (z11 ? -1 : 1) > i13 - this.f17456g || i14 >= i11 - this.f17452c.size()) {
                Integer numValueOf = Integer.valueOf(i16);
                List<e> list = this.f17452c;
                map.put(numValueOf, list.get(h7.a.b(i15, 0, list.size() - 1)));
                i15++;
            }
            i14++;
        }
        int i17 = 0;
        for (int i18 = i11 - 1; i18 >= 0; i18--) {
            int i19 = z11 ? (i11 - i18) - 1 : i18;
            if (i19 * fG * (z11 ? -1 : 1) < i12 + this.f17455f || i18 < this.f17451b.size()) {
                Integer numValueOf2 = Integer.valueOf(i19);
                List<e> list2 = this.f17451b;
                map.put(numValueOf2, list2.get(h7.a.b(i17, 0, list2.size() - 1)));
                i17++;
            }
        }
        return map;
    }

    @NonNull
    public e j(float f11, float f12, float f13) {
        return k(f11, f12, f13, false);
    }

    e k(float f11, float f12, float f13, boolean z11) {
        float fB;
        List<e> list;
        float[] fArr;
        float f14 = this.f17455f + f12;
        float f15 = f13 - this.f17456g;
        float f16 = l().b().f17448g;
        float f17 = h().b().f17449h;
        if (this.f17455f == f16) {
            f14 += f16;
        }
        if (this.f17456g == f17) {
            f15 -= f17;
        }
        if (f11 < f14) {
            fB = yr.b.b(1.0f, 0.0f, f12, f14, f11);
            list = this.f17451b;
            fArr = this.f17453d;
        } else {
            if (f11 <= f15) {
                return this.f17450a;
            }
            fB = yr.b.b(0.0f, 1.0f, f15, f13, f11);
            list = this.f17452c;
            fArr = this.f17454e;
        }
        return z11 ? a(list, fB, fArr) : s(list, fB, fArr);
    }

    e l() {
        return this.f17451b.get(r0.size() - 1);
    }
}
