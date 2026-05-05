package androidx.glance.appwidget.protobuf;

import androidx.glance.appwidget.protobuf.q1;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: UnknownFieldSetLite.java */
/* JADX INFO: loaded from: classes3.dex */
public final class l1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final l1 f7446f = new l1(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f7448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f7449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f7450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f7451e;

    private l1() {
        this(0, new int[8], new Object[8], true);
    }

    private void b(int i11) {
        int[] iArr = this.f7448b;
        if (i11 > iArr.length) {
            int i12 = this.f7447a;
            int i13 = i12 + (i12 / 2);
            if (i13 >= i11) {
                i11 = i13;
            }
            if (i11 < 8) {
                i11 = 8;
            }
            this.f7448b = Arrays.copyOf(iArr, i11);
            this.f7449c = Arrays.copyOf(this.f7449c, i11);
        }
    }

    public static l1 c() {
        return f7446f;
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
        int i11 = l1Var.f7447a + l1Var2.f7447a;
        int[] iArrCopyOf = Arrays.copyOf(l1Var.f7448b, i11);
        System.arraycopy(l1Var2.f7448b, 0, iArrCopyOf, l1Var.f7447a, l1Var2.f7447a);
        Object[] objArrCopyOf = Arrays.copyOf(l1Var.f7449c, i11);
        System.arraycopy(l1Var2.f7449c, 0, objArrCopyOf, l1Var.f7447a, l1Var2.f7447a);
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

    private static void q(int i11, Object obj, q1 q1Var) throws IOException {
        int iA = p1.a(i11);
        int iB = p1.b(i11);
        if (iB == 0) {
            q1Var.writeInt64(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 1) {
            q1Var.writeFixed64(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 2) {
            q1Var.c(iA, (g) obj);
            return;
        }
        if (iB != 3) {
            if (iB != 5) {
                throw new RuntimeException(InvalidProtocolBufferException.e());
            }
            q1Var.writeFixed32(iA, ((Integer) obj).intValue());
        } else if (q1Var.fieldOrder() == q1.a.ASCENDING) {
            q1Var.writeStartGroup(iA);
            ((l1) obj).r(q1Var);
            q1Var.writeEndGroup(iA);
        } else {
            q1Var.writeEndGroup(iA);
            ((l1) obj).r(q1Var);
            q1Var.writeStartGroup(iA);
        }
    }

    void a() {
        if (!this.f7451e) {
            throw new UnsupportedOperationException();
        }
    }

    public int d() {
        int iX;
        int i11 = this.f7450d;
        if (i11 != -1) {
            return i11;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f7447a; i13++) {
            int i14 = this.f7448b[i13];
            int iA = p1.a(i14);
            int iB = p1.b(i14);
            if (iB == 0) {
                iX = CodedOutputStream.X(iA, ((Long) this.f7449c[i13]).longValue());
            } else if (iB == 1) {
                iX = CodedOutputStream.o(iA, ((Long) this.f7449c[i13]).longValue());
            } else if (iB == 2) {
                iX = CodedOutputStream.g(iA, (g) this.f7449c[i13]);
            } else if (iB == 3) {
                iX = (CodedOutputStream.U(iA) * 2) + ((l1) this.f7449c[i13]).d();
            } else {
                if (iB != 5) {
                    throw new IllegalStateException(InvalidProtocolBufferException.e());
                }
                iX = CodedOutputStream.m(iA, ((Integer) this.f7449c[i13]).intValue());
            }
            i12 += iX;
        }
        this.f7450d = i12;
        return i12;
    }

    public int e() {
        int i11 = this.f7450d;
        if (i11 != -1) {
            return i11;
        }
        int iJ = 0;
        for (int i12 = 0; i12 < this.f7447a; i12++) {
            iJ += CodedOutputStream.J(p1.a(this.f7448b[i12]), (g) this.f7449c[i12]);
        }
        this.f7450d = iJ;
        return iJ;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof l1)) {
            return false;
        }
        l1 l1Var = (l1) obj;
        int i11 = this.f7447a;
        return i11 == l1Var.f7447a && o(this.f7448b, l1Var.f7448b, i11) && l(this.f7449c, l1Var.f7449c, this.f7447a);
    }

    public void h() {
        if (this.f7451e) {
            this.f7451e = false;
        }
    }

    public int hashCode() {
        int i11 = this.f7447a;
        return ((((527 + i11) * 31) + f(this.f7448b, i11)) * 31) + g(this.f7449c, this.f7447a);
    }

    l1 i(l1 l1Var) {
        if (l1Var.equals(c())) {
            return this;
        }
        a();
        int i11 = this.f7447a + l1Var.f7447a;
        b(i11);
        System.arraycopy(l1Var.f7448b, 0, this.f7448b, this.f7447a, l1Var.f7447a);
        System.arraycopy(l1Var.f7449c, 0, this.f7449c, this.f7447a, l1Var.f7447a);
        this.f7447a = i11;
        return this;
    }

    final void m(StringBuilder sb2, int i11) {
        for (int i12 = 0; i12 < this.f7447a; i12++) {
            r0.d(sb2, i11, String.valueOf(p1.a(this.f7448b[i12])), this.f7449c[i12]);
        }
    }

    void n(int i11, Object obj) {
        a();
        b(this.f7447a + 1);
        int[] iArr = this.f7448b;
        int i12 = this.f7447a;
        iArr[i12] = i11;
        this.f7449c[i12] = obj;
        this.f7447a = i12 + 1;
    }

    void p(q1 q1Var) throws IOException {
        if (q1Var.fieldOrder() == q1.a.DESCENDING) {
            for (int i11 = this.f7447a - 1; i11 >= 0; i11--) {
                q1Var.writeMessageSetItem(p1.a(this.f7448b[i11]), this.f7449c[i11]);
            }
            return;
        }
        for (int i12 = 0; i12 < this.f7447a; i12++) {
            q1Var.writeMessageSetItem(p1.a(this.f7448b[i12]), this.f7449c[i12]);
        }
    }

    public void r(q1 q1Var) throws IOException {
        if (this.f7447a == 0) {
            return;
        }
        if (q1Var.fieldOrder() == q1.a.ASCENDING) {
            for (int i11 = 0; i11 < this.f7447a; i11++) {
                q(this.f7448b[i11], this.f7449c[i11], q1Var);
            }
            return;
        }
        for (int i12 = this.f7447a - 1; i12 >= 0; i12--) {
            q(this.f7448b[i12], this.f7449c[i12], q1Var);
        }
    }

    private l1(int i11, int[] iArr, Object[] objArr, boolean z11) {
        this.f7450d = -1;
        this.f7447a = i11;
        this.f7448b = iArr;
        this.f7449c = objArr;
        this.f7451e = z11;
    }
}
