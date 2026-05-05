package com.google.protobuf;

import com.google.protobuf.a2;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: UnknownFieldSetLite.java */
/* JADX INFO: loaded from: classes4.dex */
public final class u1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final u1 f20492f = new u1(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f20493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f20494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f20495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f20496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f20497e;

    private u1() {
        this(0, new int[8], new Object[8], true);
    }

    private void b(int i11) {
        int[] iArr = this.f20494b;
        if (i11 > iArr.length) {
            int i12 = this.f20493a;
            int i13 = i12 + (i12 / 2);
            if (i13 >= i11) {
                i11 = i13;
            }
            if (i11 < 8) {
                i11 = 8;
            }
            this.f20494b = Arrays.copyOf(iArr, i11);
            this.f20495c = Arrays.copyOf(this.f20495c, i11);
        }
    }

    public static u1 c() {
        return f20492f;
    }

    private static int f(int[] iArr, int i11) {
        int i12 = 17;
        for (int i13 = 0; i13 < i11; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        return i12;
    }

    private static int g(Object[] objArr, int i11) {
        int iHashCode = 17;
        for (int i12 = 0; i12 < i11; i12++) {
            iHashCode = (iHashCode * 31) + objArr[i12].hashCode();
        }
        return iHashCode;
    }

    static u1 j(u1 u1Var, u1 u1Var2) {
        int i11 = u1Var.f20493a + u1Var2.f20493a;
        int[] iArrCopyOf = Arrays.copyOf(u1Var.f20494b, i11);
        System.arraycopy(u1Var2.f20494b, 0, iArrCopyOf, u1Var.f20493a, u1Var2.f20493a);
        Object[] objArrCopyOf = Arrays.copyOf(u1Var.f20495c, i11);
        System.arraycopy(u1Var2.f20495c, 0, objArrCopyOf, u1Var.f20493a, u1Var2.f20493a);
        return new u1(i11, iArrCopyOf, objArrCopyOf, true);
    }

    static u1 k() {
        return new u1();
    }

    private static boolean l(Object[] objArr, Object[] objArr2, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (!objArr[i12].equals(objArr2[i12])) {
                return false;
            }
        }
        return true;
    }

    private static boolean o(int[] iArr, int[] iArr2, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (iArr[i12] != iArr2[i12]) {
                return false;
            }
        }
        return true;
    }

    private static void q(int i11, Object obj, a2 a2Var) throws IOException {
        int iA = z1.a(i11);
        int iB = z1.b(i11);
        if (iB == 0) {
            a2Var.writeInt64(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 1) {
            a2Var.writeFixed64(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 2) {
            a2Var.c(iA, (i) obj);
            return;
        }
        if (iB != 3) {
            if (iB != 5) {
                throw new RuntimeException(InvalidProtocolBufferException.e());
            }
            a2Var.writeFixed32(iA, ((Integer) obj).intValue());
        } else if (a2Var.fieldOrder() == a2.a.ASCENDING) {
            a2Var.writeStartGroup(iA);
            ((u1) obj).r(a2Var);
            a2Var.writeEndGroup(iA);
        } else {
            a2Var.writeEndGroup(iA);
            ((u1) obj).r(a2Var);
            a2Var.writeStartGroup(iA);
        }
    }

    void a() {
        if (!this.f20497e) {
            throw new UnsupportedOperationException();
        }
    }

    public int d() {
        int iY;
        int i11 = this.f20496d;
        if (i11 != -1) {
            return i11;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f20493a; i13++) {
            int i14 = this.f20494b[i13];
            int iA = z1.a(i14);
            int iB = z1.b(i14);
            if (iB == 0) {
                iY = CodedOutputStream.Y(iA, ((Long) this.f20495c[i13]).longValue());
            } else if (iB == 1) {
                iY = CodedOutputStream.p(iA, ((Long) this.f20495c[i13]).longValue());
            } else if (iB == 2) {
                iY = CodedOutputStream.h(iA, (i) this.f20495c[i13]);
            } else if (iB == 3) {
                iY = (CodedOutputStream.V(iA) * 2) + ((u1) this.f20495c[i13]).d();
            } else {
                if (iB != 5) {
                    throw new IllegalStateException(InvalidProtocolBufferException.e());
                }
                iY = CodedOutputStream.n(iA, ((Integer) this.f20495c[i13]).intValue());
            }
            i12 += iY;
        }
        this.f20496d = i12;
        return i12;
    }

    public int e() {
        int i11 = this.f20496d;
        if (i11 != -1) {
            return i11;
        }
        int iK = 0;
        for (int i12 = 0; i12 < this.f20493a; i12++) {
            iK += CodedOutputStream.K(z1.a(this.f20494b[i12]), (i) this.f20495c[i12]);
        }
        this.f20496d = iK;
        return iK;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof u1)) {
            return false;
        }
        u1 u1Var = (u1) obj;
        int i11 = this.f20493a;
        return i11 == u1Var.f20493a && o(this.f20494b, u1Var.f20494b, i11) && l(this.f20495c, u1Var.f20495c, this.f20493a);
    }

    public void h() {
        if (this.f20497e) {
            this.f20497e = false;
        }
    }

    public int hashCode() {
        int i11 = this.f20493a;
        return ((((527 + i11) * 31) + f(this.f20494b, i11)) * 31) + g(this.f20495c, this.f20493a);
    }

    u1 i(u1 u1Var) {
        if (u1Var.equals(c())) {
            return this;
        }
        a();
        int i11 = this.f20493a + u1Var.f20493a;
        b(i11);
        System.arraycopy(u1Var.f20494b, 0, this.f20494b, this.f20493a, u1Var.f20493a);
        System.arraycopy(u1Var.f20495c, 0, this.f20495c, this.f20493a, u1Var.f20493a);
        this.f20493a = i11;
        return this;
    }

    final void m(StringBuilder sb2, int i11) {
        for (int i12 = 0; i12 < this.f20493a; i12++) {
            w0.d(sb2, i11, String.valueOf(z1.a(this.f20494b[i12])), this.f20495c[i12]);
        }
    }

    void n(int i11, Object obj) {
        a();
        b(this.f20493a + 1);
        int[] iArr = this.f20494b;
        int i12 = this.f20493a;
        iArr[i12] = i11;
        this.f20495c[i12] = obj;
        this.f20493a = i12 + 1;
    }

    void p(a2 a2Var) throws IOException {
        if (a2Var.fieldOrder() == a2.a.DESCENDING) {
            for (int i11 = this.f20493a - 1; i11 >= 0; i11--) {
                a2Var.writeMessageSetItem(z1.a(this.f20494b[i11]), this.f20495c[i11]);
            }
            return;
        }
        for (int i12 = 0; i12 < this.f20493a; i12++) {
            a2Var.writeMessageSetItem(z1.a(this.f20494b[i12]), this.f20495c[i12]);
        }
    }

    public void r(a2 a2Var) throws IOException {
        if (this.f20493a == 0) {
            return;
        }
        if (a2Var.fieldOrder() == a2.a.ASCENDING) {
            for (int i11 = 0; i11 < this.f20493a; i11++) {
                q(this.f20494b[i11], this.f20495c[i11], a2Var);
            }
            return;
        }
        for (int i12 = this.f20493a - 1; i12 >= 0; i12--) {
            q(this.f20494b[i12], this.f20495c[i12], a2Var);
        }
    }

    private u1(int i11, int[] iArr, Object[] objArr, boolean z11) {
        this.f20496d = -1;
        this.f20493a = i11;
        this.f20494b = iArr;
        this.f20495c = objArr;
        this.f20497e = z11;
    }
}
