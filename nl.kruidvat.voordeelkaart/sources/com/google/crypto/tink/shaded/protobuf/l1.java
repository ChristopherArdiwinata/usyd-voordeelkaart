package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.r1;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: UnknownFieldSetLite.java */
/* JADX INFO: loaded from: classes4.dex */
public final class l1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final l1 f18832f = new l1(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f18833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f18834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f18835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f18836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f18837e;

    private l1() {
        this(0, new int[8], new Object[8], true);
    }

    private void b(int i11) {
        int[] iArr = this.f18834b;
        if (i11 > iArr.length) {
            int i12 = this.f18833a;
            int i13 = i12 + (i12 / 2);
            if (i13 >= i11) {
                i11 = i13;
            }
            if (i11 < 8) {
                i11 = 8;
            }
            this.f18834b = Arrays.copyOf(iArr, i11);
            this.f18835c = Arrays.copyOf(this.f18835c, i11);
        }
    }

    public static l1 c() {
        return f18832f;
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

    static l1 j(l1 l1Var, l1 l1Var2) {
        int i11 = l1Var.f18833a + l1Var2.f18833a;
        int[] iArrCopyOf = Arrays.copyOf(l1Var.f18834b, i11);
        System.arraycopy(l1Var2.f18834b, 0, iArrCopyOf, l1Var.f18833a, l1Var2.f18833a);
        Object[] objArrCopyOf = Arrays.copyOf(l1Var.f18835c, i11);
        System.arraycopy(l1Var2.f18835c, 0, objArrCopyOf, l1Var.f18833a, l1Var2.f18833a);
        return new l1(i11, iArrCopyOf, objArrCopyOf, true);
    }

    static l1 k() {
        return new l1();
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

    private static void q(int i11, Object obj, r1 r1Var) throws IOException {
        int iA = q1.a(i11);
        int iB = q1.b(i11);
        if (iB == 0) {
            r1Var.writeInt64(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 1) {
            r1Var.writeFixed64(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 2) {
            r1Var.d(iA, (h) obj);
            return;
        }
        if (iB != 3) {
            if (iB != 5) {
                throw new RuntimeException(InvalidProtocolBufferException.e());
            }
            r1Var.writeFixed32(iA, ((Integer) obj).intValue());
        } else if (r1Var.fieldOrder() == r1.a.ASCENDING) {
            r1Var.writeStartGroup(iA);
            ((l1) obj).r(r1Var);
            r1Var.writeEndGroup(iA);
        } else {
            r1Var.writeEndGroup(iA);
            ((l1) obj).r(r1Var);
            r1Var.writeStartGroup(iA);
        }
    }

    void a() {
        if (!this.f18837e) {
            throw new UnsupportedOperationException();
        }
    }

    public int d() {
        int iW;
        int i11 = this.f18836d;
        if (i11 != -1) {
            return i11;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f18833a; i13++) {
            int i14 = this.f18834b[i13];
            int iA = q1.a(i14);
            int iB = q1.b(i14);
            if (iB == 0) {
                iW = CodedOutputStream.W(iA, ((Long) this.f18835c[i13]).longValue());
            } else if (iB == 1) {
                iW = CodedOutputStream.o(iA, ((Long) this.f18835c[i13]).longValue());
            } else if (iB == 2) {
                iW = CodedOutputStream.g(iA, (h) this.f18835c[i13]);
            } else if (iB == 3) {
                iW = (CodedOutputStream.T(iA) * 2) + ((l1) this.f18835c[i13]).d();
            } else {
                if (iB != 5) {
                    throw new IllegalStateException(InvalidProtocolBufferException.e());
                }
                iW = CodedOutputStream.m(iA, ((Integer) this.f18835c[i13]).intValue());
            }
            i12 += iW;
        }
        this.f18836d = i12;
        return i12;
    }

    public int e() {
        int i11 = this.f18836d;
        if (i11 != -1) {
            return i11;
        }
        int I = 0;
        for (int i12 = 0; i12 < this.f18833a; i12++) {
            I += CodedOutputStream.I(q1.a(this.f18834b[i12]), (h) this.f18835c[i12]);
        }
        this.f18836d = I;
        return I;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof l1)) {
            return false;
        }
        l1 l1Var = (l1) obj;
        int i11 = this.f18833a;
        return i11 == l1Var.f18833a && o(this.f18834b, l1Var.f18834b, i11) && l(this.f18835c, l1Var.f18835c, this.f18833a);
    }

    public void h() {
        this.f18837e = false;
    }

    public int hashCode() {
        int i11 = this.f18833a;
        return ((((527 + i11) * 31) + f(this.f18834b, i11)) * 31) + g(this.f18835c, this.f18833a);
    }

    l1 i(l1 l1Var) {
        if (l1Var.equals(c())) {
            return this;
        }
        a();
        int i11 = this.f18833a + l1Var.f18833a;
        b(i11);
        System.arraycopy(l1Var.f18834b, 0, this.f18834b, this.f18833a, l1Var.f18833a);
        System.arraycopy(l1Var.f18835c, 0, this.f18835c, this.f18833a, l1Var.f18833a);
        this.f18833a = i11;
        return this;
    }

    final void m(StringBuilder sb2, int i11) {
        for (int i12 = 0; i12 < this.f18833a; i12++) {
            r0.d(sb2, i11, String.valueOf(q1.a(this.f18834b[i12])), this.f18835c[i12]);
        }
    }

    void n(int i11, Object obj) {
        a();
        b(this.f18833a + 1);
        int[] iArr = this.f18834b;
        int i12 = this.f18833a;
        iArr[i12] = i11;
        this.f18835c[i12] = obj;
        this.f18833a = i12 + 1;
    }

    void p(r1 r1Var) throws IOException {
        if (r1Var.fieldOrder() == r1.a.DESCENDING) {
            for (int i11 = this.f18833a - 1; i11 >= 0; i11--) {
                r1Var.writeMessageSetItem(q1.a(this.f18834b[i11]), this.f18835c[i11]);
            }
            return;
        }
        for (int i12 = 0; i12 < this.f18833a; i12++) {
            r1Var.writeMessageSetItem(q1.a(this.f18834b[i12]), this.f18835c[i12]);
        }
    }

    public void r(r1 r1Var) throws IOException {
        if (this.f18833a == 0) {
            return;
        }
        if (r1Var.fieldOrder() == r1.a.ASCENDING) {
            for (int i11 = 0; i11 < this.f18833a; i11++) {
                q(this.f18834b[i11], this.f18835c[i11], r1Var);
            }
            return;
        }
        for (int i12 = this.f18833a - 1; i12 >= 0; i12--) {
            q(this.f18834b[i12], this.f18835c[i12], r1Var);
        }
    }

    private l1(int i11, int[] iArr, Object[] objArr, boolean z11) {
        this.f18836d = -1;
        this.f18833a = i11;
        this.f18834b = iArr;
        this.f18835c = objArr;
        this.f18837e = z11;
    }
}
