package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class gd {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final gd f15386f = new gd(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f15387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f15388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f15389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f15390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f15391e;

    private gd(int i11, int[] iArr, Object[] objArr, boolean z11) {
        this.f15390d = -1;
        this.f15387a = i11;
        this.f15388b = iArr;
        this.f15389c = objArr;
        this.f15391e = z11;
    }

    public static gd a() {
        return f15386f;
    }

    static gd b() {
        return new gd(0, new int[8], new Object[8], true);
    }

    static gd c(gd gdVar, gd gdVar2) {
        int i11 = gdVar.f15387a + gdVar2.f15387a;
        int[] iArrCopyOf = Arrays.copyOf(gdVar.f15388b, i11);
        System.arraycopy(gdVar2.f15388b, 0, iArrCopyOf, gdVar.f15387a, gdVar2.f15387a);
        Object[] objArrCopyOf = Arrays.copyOf(gdVar.f15389c, i11);
        System.arraycopy(gdVar2.f15389c, 0, objArrCopyOf, gdVar.f15387a, gdVar2.f15387a);
        return new gd(i11, iArrCopyOf, objArrCopyOf, true);
    }

    private final void m(int i11) {
        int[] iArr = this.f15388b;
        if (i11 > iArr.length) {
            int i12 = this.f15387a;
            int i13 = i12 + (i12 / 2);
            if (i13 >= i11) {
                i11 = i13;
            }
            if (i11 < 8) {
                i11 = 8;
            }
            this.f15388b = Arrays.copyOf(iArr, i11);
            this.f15389c = Arrays.copyOf(this.f15389c, i11);
        }
    }

    public final void d() {
        if (this.f15391e) {
            this.f15391e = false;
        }
    }

    final void e() {
        if (!this.f15391e) {
            throw new UnsupportedOperationException();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof gd)) {
            return false;
        }
        gd gdVar = (gd) obj;
        int i11 = this.f15387a;
        if (i11 == gdVar.f15387a) {
            int[] iArr = this.f15388b;
            int[] iArr2 = gdVar.f15388b;
            int i12 = 0;
            while (true) {
                if (i12 >= i11) {
                    Object[] objArr = this.f15389c;
                    Object[] objArr2 = gdVar.f15389c;
                    int i13 = this.f15387a;
                    for (int i14 = 0; i14 < i13; i14++) {
                        if (objArr[i14].equals(objArr2[i14])) {
                        }
                    }
                    return true;
                }
                if (iArr[i12] != iArr2[i12]) {
                    break;
                }
                i12++;
            }
        }
        return false;
    }

    final void f(sd sdVar) throws IOException {
        for (int i11 = 0; i11 < this.f15387a; i11++) {
            sdVar.I(this.f15388b[i11] >>> 3, this.f15389c[i11]);
        }
    }

    public final void g(sd sdVar) throws IOException {
        if (this.f15387a != 0) {
            for (int i11 = 0; i11 < this.f15387a; i11++) {
                int i12 = this.f15388b[i11];
                Object obj = this.f15389c[i11];
                int i13 = i12 & 7;
                int i14 = i12 >>> 3;
                if (i13 == 0) {
                    sdVar.d(i14, ((Long) obj).longValue());
                } else if (i13 == 1) {
                    sdVar.r(i14, ((Long) obj).longValue());
                } else if (i13 == 2) {
                    sdVar.q(i14, (fa) obj);
                } else if (i13 == 3) {
                    sdVar.g(i14);
                    ((gd) obj).g(sdVar);
                    sdVar.h(i14);
                } else {
                    if (i13 != 5) {
                        throw new RuntimeException(new zzmq("Protocol message tag had invalid wire type."));
                    }
                    sdVar.u(i14, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final int h() {
        int i11 = this.f15390d;
        if (i11 != -1) {
            return i11;
        }
        int iG = 0;
        for (int i12 = 0; i12 < this.f15387a; i12++) {
            int i13 = this.f15388b[i12] >>> 3;
            fa faVar = (fa) this.f15389c[i12];
            int iG2 = ja.G(8);
            int iG3 = ja.G(16) + ja.G(i13);
            int iG4 = ja.G(24);
            int iC = faVar.c();
            iG += iG2 + iG2 + iG3 + iG4 + ja.G(iC) + iC;
        }
        this.f15390d = iG;
        return iG;
    }

    public final int hashCode() {
        int i11 = this.f15387a;
        int i12 = i11 + 527;
        int[] iArr = this.f15388b;
        int iHashCode = 17;
        int i13 = 17;
        for (int i14 = 0; i14 < i11; i14++) {
            i13 = (i13 * 31) + iArr[i14];
        }
        int i15 = ((i12 * 31) + i13) * 31;
        Object[] objArr = this.f15389c;
        int i16 = this.f15387a;
        for (int i17 = 0; i17 < i16; i17++) {
            iHashCode = (iHashCode * 31) + objArr[i17].hashCode();
        }
        return i15 + iHashCode;
    }

    public final int i() {
        int iG;
        int iA;
        int iG2;
        int i11 = this.f15390d;
        if (i11 != -1) {
            return i11;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f15387a; i13++) {
            int i14 = this.f15388b[i13];
            int i15 = i14 >>> 3;
            int i16 = i14 & 7;
            if (i16 != 0) {
                if (i16 == 1) {
                    ((Long) this.f15389c[i13]).getClass();
                    iG2 = ja.G(i15 << 3) + 8;
                } else if (i16 == 2) {
                    int i17 = i15 << 3;
                    fa faVar = (fa) this.f15389c[i13];
                    int iG3 = ja.G(i17);
                    int iC = faVar.c();
                    iG2 = iG3 + ja.G(iC) + iC;
                } else if (i16 == 3) {
                    int iG4 = ja.G(i15 << 3);
                    iG = iG4 + iG4;
                    iA = ((gd) this.f15389c[i13]).i();
                } else {
                    if (i16 != 5) {
                        throw new IllegalStateException(new zzmq("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.f15389c[i13]).getClass();
                    iG2 = ja.G(i15 << 3) + 4;
                }
                i12 += iG2;
            } else {
                int i18 = i15 << 3;
                long jLongValue = ((Long) this.f15389c[i13]).longValue();
                iG = ja.G(i18);
                iA = ja.a(jLongValue);
            }
            iG2 = iG + iA;
            i12 += iG2;
        }
        this.f15390d = i12;
        return i12;
    }

    final void j(StringBuilder sb2, int i11) {
        for (int i12 = 0; i12 < this.f15387a; i12++) {
            lc.b(sb2, i11, String.valueOf(this.f15388b[i12] >>> 3), this.f15389c[i12]);
        }
    }

    final void k(int i11, Object obj) {
        e();
        m(this.f15387a + 1);
        int[] iArr = this.f15388b;
        int i12 = this.f15387a;
        iArr[i12] = i11;
        this.f15389c[i12] = obj;
        this.f15387a = i12 + 1;
    }

    final gd l(gd gdVar) {
        if (gdVar.equals(f15386f)) {
            return this;
        }
        e();
        int i11 = this.f15387a + gdVar.f15387a;
        m(i11);
        System.arraycopy(gdVar.f15388b, 0, this.f15388b, this.f15387a, gdVar.f15387a);
        System.arraycopy(gdVar.f15389c, 0, this.f15389c, this.f15387a, gdVar.f15387a);
        this.f15387a = i11;
        return this;
    }

    private gd() {
        this(0, new int[8], new Object[8], true);
    }
}
