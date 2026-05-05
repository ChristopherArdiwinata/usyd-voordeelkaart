package com.google.protobuf;

import com.google.protobuf.b0;
import com.google.protobuf.y;
import com.google.protobuf.z1;
import java.io.IOException;

/* JADX INFO: compiled from: ArrayDecoders.java */
/* JADX INFO: loaded from: classes4.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile int f20310a = 100;

    /* JADX INFO: compiled from: ArrayDecoders.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20311a;

        static {
            int[] iArr = new int[z1.b.values().length];
            f20311a = iArr;
            try {
                iArr[z1.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20311a[z1.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20311a[z1.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20311a[z1.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20311a[z1.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20311a[z1.b.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f20311a[z1.b.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f20311a[z1.b.SFIXED64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f20311a[z1.b.FIXED32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f20311a[z1.b.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f20311a[z1.b.BOOL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f20311a[z1.b.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f20311a[z1.b.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f20311a[z1.b.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f20311a[z1.b.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f20311a[z1.b.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f20311a[z1.b.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f20311a[z1.b.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    /* JADX INFO: compiled from: ArrayDecoders.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f20312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f20313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f20314c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p f20315d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f20316e;

        b(p pVar) {
            pVar.getClass();
            this.f20315d = pVar;
        }
    }

    static int A(byte[] bArr, int i11, b0.i<?> iVar, b bVar) throws IOException {
        l0 l0Var = (l0) iVar;
        int iJ = J(bArr, i11, bVar);
        int i12 = bVar.f20312a + iJ;
        while (iJ < i12) {
            iJ = M(bArr, iJ, bVar);
            l0Var.addLong(bVar.f20313b);
        }
        if (iJ == i12) {
            return iJ;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int B(int i11, byte[] bArr, int i12, int i13, b0.i<?> iVar, b bVar) {
        a0 a0Var = (a0) iVar;
        int iJ = J(bArr, i12, bVar);
        a0Var.addInt(j.c(bVar.f20312a));
        while (iJ < i13) {
            int iJ2 = J(bArr, iJ, bVar);
            if (i11 != bVar.f20312a) {
                break;
            }
            iJ = J(bArr, iJ2, bVar);
            a0Var.addInt(j.c(bVar.f20312a));
        }
        return iJ;
    }

    static int C(int i11, byte[] bArr, int i12, int i13, b0.i<?> iVar, b bVar) {
        l0 l0Var = (l0) iVar;
        int iM = M(bArr, i12, bVar);
        l0Var.addLong(j.d(bVar.f20313b));
        while (iM < i13) {
            int iJ = J(bArr, iM, bVar);
            if (i11 != bVar.f20312a) {
                break;
            }
            iM = M(bArr, iJ, bVar);
            l0Var.addLong(j.d(bVar.f20313b));
        }
        return iM;
    }

    static int D(byte[] bArr, int i11, b bVar) throws InvalidProtocolBufferException {
        int iJ = J(bArr, i11, bVar);
        int i12 = bVar.f20312a;
        if (i12 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i12 == 0) {
            bVar.f20314c = "";
            return iJ;
        }
        bVar.f20314c = new String(bArr, iJ, i12, b0.f20288b);
        return iJ + i12;
    }

    static int E(int i11, byte[] bArr, int i12, int i13, b0.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        int iJ = J(bArr, i12, bVar);
        int i14 = bVar.f20312a;
        if (i14 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i14 == 0) {
            iVar.add("");
        } else {
            iVar.add(new String(bArr, iJ, i14, b0.f20288b));
            iJ += i14;
        }
        while (iJ < i13) {
            int iJ2 = J(bArr, iJ, bVar);
            if (i11 != bVar.f20312a) {
                break;
            }
            iJ = J(bArr, iJ2, bVar);
            int i15 = bVar.f20312a;
            if (i15 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            if (i15 == 0) {
                iVar.add("");
            } else {
                iVar.add(new String(bArr, iJ, i15, b0.f20288b));
                iJ += i15;
            }
        }
        return iJ;
    }

    static int F(int i11, byte[] bArr, int i12, int i13, b0.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        int iJ = J(bArr, i12, bVar);
        int i14 = bVar.f20312a;
        if (i14 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i14 == 0) {
            iVar.add("");
        } else {
            int i15 = iJ + i14;
            if (!y1.t(bArr, iJ, i15)) {
                throw InvalidProtocolBufferException.d();
            }
            iVar.add(new String(bArr, iJ, i14, b0.f20288b));
            iJ = i15;
        }
        while (iJ < i13) {
            int iJ2 = J(bArr, iJ, bVar);
            if (i11 != bVar.f20312a) {
                break;
            }
            iJ = J(bArr, iJ2, bVar);
            int i16 = bVar.f20312a;
            if (i16 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            if (i16 == 0) {
                iVar.add("");
            } else {
                int i17 = iJ + i16;
                if (!y1.t(bArr, iJ, i17)) {
                    throw InvalidProtocolBufferException.d();
                }
                iVar.add(new String(bArr, iJ, i16, b0.f20288b));
                iJ = i17;
            }
        }
        return iJ;
    }

    static int G(byte[] bArr, int i11, b bVar) throws InvalidProtocolBufferException {
        int iJ = J(bArr, i11, bVar);
        int i12 = bVar.f20312a;
        if (i12 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i12 == 0) {
            bVar.f20314c = "";
            return iJ;
        }
        bVar.f20314c = y1.h(bArr, iJ, i12);
        return iJ + i12;
    }

    static int H(int i11, byte[] bArr, int i12, int i13, u1 u1Var, b bVar) throws InvalidProtocolBufferException {
        if (z1.a(i11) == 0) {
            throw InvalidProtocolBufferException.c();
        }
        int iB = z1.b(i11);
        if (iB == 0) {
            int iM = M(bArr, i12, bVar);
            u1Var.n(i11, Long.valueOf(bVar.f20313b));
            return iM;
        }
        if (iB == 1) {
            u1Var.n(i11, Long.valueOf(k(bArr, i12)));
            return i12 + 8;
        }
        if (iB == 2) {
            int iJ = J(bArr, i12, bVar);
            int i14 = bVar.f20312a;
            if (i14 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            if (i14 > bArr.length - iJ) {
                throw InvalidProtocolBufferException.m();
            }
            if (i14 == 0) {
                u1Var.n(i11, i.f20331b);
            } else {
                u1Var.n(i11, i.l(bArr, iJ, i14));
            }
            return iJ + i14;
        }
        if (iB != 3) {
            if (iB != 5) {
                throw InvalidProtocolBufferException.c();
            }
            u1Var.n(i11, Integer.valueOf(i(bArr, i12)));
            return i12 + 4;
        }
        u1 u1VarK = u1.k();
        int i15 = (i11 & (-8)) | 4;
        int i16 = bVar.f20316e + 1;
        bVar.f20316e = i16;
        a(i16);
        int i17 = 0;
        while (true) {
            if (i12 >= i13) {
                break;
            }
            int iJ2 = J(bArr, i12, bVar);
            i17 = bVar.f20312a;
            if (i17 == i15) {
                i12 = iJ2;
                break;
            }
            i12 = H(i17, bArr, iJ2, i13, u1VarK, bVar);
        }
        bVar.f20316e--;
        if (i12 > i13 || i17 != i15) {
            throw InvalidProtocolBufferException.h();
        }
        u1Var.n(i11, u1VarK);
        return i12;
    }

    static int I(int i11, byte[] bArr, int i12, b bVar) {
        int i13 = i11 & 127;
        int i14 = i12 + 1;
        byte b11 = bArr[i12];
        if (b11 >= 0) {
            bVar.f20312a = i13 | (b11 << 7);
            return i14;
        }
        int i15 = i13 | ((b11 & 127) << 7);
        int i16 = i12 + 2;
        byte b12 = bArr[i14];
        if (b12 >= 0) {
            bVar.f20312a = i15 | (b12 << 14);
            return i16;
        }
        int i17 = i15 | ((b12 & 127) << 14);
        int i18 = i12 + 3;
        byte b13 = bArr[i16];
        if (b13 >= 0) {
            bVar.f20312a = i17 | (b13 << 21);
            return i18;
        }
        int i19 = i17 | ((b13 & 127) << 21);
        int i21 = i12 + 4;
        byte b14 = bArr[i18];
        if (b14 >= 0) {
            bVar.f20312a = i19 | (b14 << 28);
            return i21;
        }
        int i22 = i19 | ((b14 & 127) << 28);
        while (true) {
            int i23 = i21 + 1;
            if (bArr[i21] >= 0) {
                bVar.f20312a = i22;
                return i23;
            }
            i21 = i23;
        }
    }

    static int J(byte[] bArr, int i11, b bVar) {
        int i12 = i11 + 1;
        byte b11 = bArr[i11];
        if (b11 < 0) {
            return I(b11, bArr, i12, bVar);
        }
        bVar.f20312a = b11;
        return i12;
    }

    static int K(int i11, byte[] bArr, int i12, int i13, b0.i<?> iVar, b bVar) {
        a0 a0Var = (a0) iVar;
        int iJ = J(bArr, i12, bVar);
        a0Var.addInt(bVar.f20312a);
        while (iJ < i13) {
            int iJ2 = J(bArr, iJ, bVar);
            if (i11 != bVar.f20312a) {
                break;
            }
            iJ = J(bArr, iJ2, bVar);
            a0Var.addInt(bVar.f20312a);
        }
        return iJ;
    }

    static int L(long j11, byte[] bArr, int i11, b bVar) {
        int i12 = i11 + 1;
        byte b11 = bArr[i11];
        long j12 = (j11 & 127) | (((long) (b11 & 127)) << 7);
        int i13 = 7;
        while (b11 < 0) {
            int i14 = i12 + 1;
            byte b12 = bArr[i12];
            i13 += 7;
            j12 |= ((long) (b12 & 127)) << i13;
            i12 = i14;
            b11 = b12;
        }
        bVar.f20313b = j12;
        return i12;
    }

    static int M(byte[] bArr, int i11, b bVar) {
        int i12 = i11 + 1;
        long j11 = bArr[i11];
        if (j11 < 0) {
            return L(j11, bArr, i12, bVar);
        }
        bVar.f20313b = j11;
        return i12;
    }

    static int N(int i11, byte[] bArr, int i12, int i13, b0.i<?> iVar, b bVar) {
        l0 l0Var = (l0) iVar;
        int iM = M(bArr, i12, bVar);
        l0Var.addLong(bVar.f20313b);
        while (iM < i13) {
            int iJ = J(bArr, iM, bVar);
            if (i11 != bVar.f20312a) {
                break;
            }
            iM = M(bArr, iJ, bVar);
            l0Var.addLong(bVar.f20313b);
        }
        return iM;
    }

    static int O(Object obj, m1 m1Var, byte[] bArr, int i11, int i12, int i13, b bVar) throws IOException {
        int i14 = bVar.f20316e + 1;
        bVar.f20316e = i14;
        a(i14);
        int iX = ((x0) m1Var).X(obj, bArr, i11, i12, i13, bVar);
        bVar.f20316e--;
        bVar.f20314c = obj;
        return iX;
    }

    static int P(Object obj, m1 m1Var, byte[] bArr, int i11, int i12, b bVar) throws IOException {
        int I = i11 + 1;
        int i13 = bArr[i11];
        if (i13 < 0) {
            I = I(i13, bArr, I, bVar);
            i13 = bVar.f20312a;
        }
        int i14 = I;
        if (i13 < 0 || i13 > i12 - i14) {
            throw InvalidProtocolBufferException.m();
        }
        int i15 = bVar.f20316e + 1;
        bVar.f20316e = i15;
        a(i15);
        int i16 = i14 + i13;
        m1Var.c(obj, bArr, i14, i16, bVar);
        bVar.f20316e--;
        bVar.f20314c = obj;
        return i16;
    }

    static int Q(int i11, byte[] bArr, int i12, int i13, b bVar) throws InvalidProtocolBufferException {
        if (z1.a(i11) == 0) {
            throw InvalidProtocolBufferException.c();
        }
        int iB = z1.b(i11);
        if (iB == 0) {
            return M(bArr, i12, bVar);
        }
        if (iB == 1) {
            return i12 + 8;
        }
        if (iB == 2) {
            return J(bArr, i12, bVar) + bVar.f20312a;
        }
        if (iB != 3) {
            if (iB == 5) {
                return i12 + 4;
            }
            throw InvalidProtocolBufferException.c();
        }
        int i14 = (i11 & (-8)) | 4;
        int i15 = 0;
        while (i12 < i13) {
            i12 = J(bArr, i12, bVar);
            i15 = bVar.f20312a;
            if (i15 == i14) {
                break;
            }
            i12 = Q(i15, bArr, i12, i13, bVar);
        }
        if (i12 > i13 || i15 != i14) {
            throw InvalidProtocolBufferException.h();
        }
        return i12;
    }

    private static void a(int i11) throws InvalidProtocolBufferException {
        if (i11 >= f20310a) {
            throw InvalidProtocolBufferException.i();
        }
    }

    static int b(int i11, byte[] bArr, int i12, int i13, b0.i<?> iVar, b bVar) {
        g gVar = (g) iVar;
        int iM = M(bArr, i12, bVar);
        gVar.addBoolean(bVar.f20313b != 0);
        while (iM < i13) {
            int iJ = J(bArr, iM, bVar);
            if (i11 != bVar.f20312a) {
                break;
            }
            iM = M(bArr, iJ, bVar);
            gVar.addBoolean(bVar.f20313b != 0);
        }
        return iM;
    }

    static int c(byte[] bArr, int i11, b bVar) throws InvalidProtocolBufferException {
        int iJ = J(bArr, i11, bVar);
        int i12 = bVar.f20312a;
        if (i12 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i12 > bArr.length - iJ) {
            throw InvalidProtocolBufferException.m();
        }
        if (i12 == 0) {
            bVar.f20314c = i.f20331b;
            return iJ;
        }
        bVar.f20314c = i.l(bArr, iJ, i12);
        return iJ + i12;
    }

    static int d(int i11, byte[] bArr, int i12, int i13, b0.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        int iJ = J(bArr, i12, bVar);
        int i14 = bVar.f20312a;
        if (i14 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i14 > bArr.length - iJ) {
            throw InvalidProtocolBufferException.m();
        }
        if (i14 == 0) {
            iVar.add(i.f20331b);
        } else {
            iVar.add(i.l(bArr, iJ, i14));
            iJ += i14;
        }
        while (iJ < i13) {
            int iJ2 = J(bArr, iJ, bVar);
            if (i11 != bVar.f20312a) {
                break;
            }
            iJ = J(bArr, iJ2, bVar);
            int i15 = bVar.f20312a;
            if (i15 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            if (i15 > bArr.length - iJ) {
                throw InvalidProtocolBufferException.m();
            }
            if (i15 == 0) {
                iVar.add(i.f20331b);
            } else {
                iVar.add(i.l(bArr, iJ, i15));
                iJ += i15;
            }
        }
        return iJ;
    }

    static double e(byte[] bArr, int i11) {
        return Double.longBitsToDouble(k(bArr, i11));
    }

    static int f(int i11, byte[] bArr, int i12, int i13, b0.i<?> iVar, b bVar) {
        m mVar = (m) iVar;
        mVar.addDouble(e(bArr, i12));
        int i14 = i12 + 8;
        while (i14 < i13) {
            int iJ = J(bArr, i14, bVar);
            if (i11 != bVar.f20312a) {
                break;
            }
            mVar.addDouble(e(bArr, iJ));
            i14 = iJ + 8;
        }
        return i14;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    static int g(int i11, byte[] bArr, int i12, int i13, y.c<?, ?> cVar, y.e<?, ?> eVar, t1<u1, u1> t1Var, b bVar) throws IOException {
        int i14;
        int i15;
        u<y.d> uVar = cVar.extensions;
        int i16 = i11 >>> 3;
        if (eVar.f20565b.isRepeated() && eVar.f20565b.isPacked()) {
            switch (a.f20311a[eVar.a().ordinal()]) {
                case 1:
                    m mVar = new m();
                    int iT = t(bArr, i12, mVar, bVar);
                    uVar.y(eVar.f20565b, mVar);
                    return iT;
                case 2:
                    w wVar = new w();
                    int iW = w(bArr, i12, wVar, bVar);
                    uVar.y(eVar.f20565b, wVar);
                    return iW;
                case 3:
                case 4:
                    l0 l0Var = new l0();
                    int iA = A(bArr, i12, l0Var, bVar);
                    uVar.y(eVar.f20565b, l0Var);
                    return iA;
                case 5:
                case 6:
                    a0 a0Var = new a0();
                    int iZ = z(bArr, i12, a0Var, bVar);
                    uVar.y(eVar.f20565b, a0Var);
                    return iZ;
                case 7:
                case 8:
                    l0 l0Var2 = new l0();
                    int iV = v(bArr, i12, l0Var2, bVar);
                    uVar.y(eVar.f20565b, l0Var2);
                    return iV;
                case 9:
                case 10:
                    a0 a0Var2 = new a0();
                    int iU = u(bArr, i12, a0Var2, bVar);
                    uVar.y(eVar.f20565b, a0Var2);
                    return iU;
                case 11:
                    g gVar = new g();
                    int iS = s(bArr, i12, gVar, bVar);
                    uVar.y(eVar.f20565b, gVar);
                    return iS;
                case 12:
                    a0 a0Var3 = new a0();
                    int iX = x(bArr, i12, a0Var3, bVar);
                    uVar.y(eVar.f20565b, a0Var3);
                    return iX;
                case 13:
                    l0 l0Var3 = new l0();
                    int iY = y(bArr, i12, l0Var3, bVar);
                    uVar.y(eVar.f20565b, l0Var3);
                    return iY;
                case 14:
                    a0 a0Var4 = new a0();
                    int iZ2 = z(bArr, i12, a0Var4, bVar);
                    o1.z(cVar, i16, a0Var4, eVar.f20565b.b(), null, t1Var);
                    uVar.y(eVar.f20565b, a0Var4);
                    return iZ2;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + eVar.f20565b.getLiteType());
            }
        }
        Object objValueOf = null;
        if (eVar.a() == z1.b.ENUM) {
            i12 = J(bArr, i12, bVar);
            if (eVar.f20565b.b().findValueByNumber(bVar.f20312a) == null) {
                o1.J(cVar, i16, bVar.f20312a, null, t1Var);
                return i12;
            }
            objValueOf = Integer.valueOf(bVar.f20312a);
        } else {
            switch (a.f20311a[eVar.a().ordinal()]) {
                case 1:
                    i14 = i12;
                    objValueOf = Double.valueOf(e(bArr, i14));
                    i12 = i14 + 8;
                    break;
                case 2:
                    i15 = i12;
                    objValueOf = Float.valueOf(m(bArr, i15));
                    i12 = i15 + 4;
                    break;
                case 3:
                case 4:
                    i12 = M(bArr, i12, bVar);
                    objValueOf = Long.valueOf(bVar.f20313b);
                    break;
                case 5:
                case 6:
                    i12 = J(bArr, i12, bVar);
                    objValueOf = Integer.valueOf(bVar.f20312a);
                    break;
                case 7:
                case 8:
                    i14 = i12;
                    objValueOf = Long.valueOf(k(bArr, i14));
                    i12 = i14 + 8;
                    break;
                case 9:
                case 10:
                    i15 = i12;
                    objValueOf = Integer.valueOf(i(bArr, i15));
                    i12 = i15 + 4;
                    break;
                case 11:
                    i12 = M(bArr, i12, bVar);
                    objValueOf = Boolean.valueOf(bVar.f20313b != 0);
                    break;
                case 12:
                    i12 = J(bArr, i12, bVar);
                    objValueOf = Integer.valueOf(j.c(bVar.f20312a));
                    break;
                case 13:
                    i12 = M(bArr, i12, bVar);
                    objValueOf = Long.valueOf(j.d(bVar.f20313b));
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    i12 = c(bArr, i12, bVar);
                    objValueOf = bVar.f20314c;
                    break;
                case 16:
                    i12 = D(bArr, i12, bVar);
                    objValueOf = bVar.f20314c;
                    break;
                case 17:
                    int i17 = (i16 << 3) | 4;
                    m1 m1VarC = h1.a().c(eVar.b().getClass());
                    if (eVar.d()) {
                        int iO = o(m1VarC, bArr, i12, i13, i17, bVar);
                        uVar.a(eVar.f20565b, bVar.f20314c);
                        return iO;
                    }
                    Object objI = uVar.i(eVar.f20565b);
                    if (objI == null) {
                        objI = m1VarC.newInstance();
                        uVar.y(eVar.f20565b, objI);
                    }
                    return O(objI, m1VarC, bArr, i12, i13, i17, bVar);
                case 18:
                    m1 m1VarC2 = h1.a().c(eVar.b().getClass());
                    if (eVar.d()) {
                        int iQ = q(m1VarC2, bArr, i12, i13, bVar);
                        uVar.a(eVar.f20565b, bVar.f20314c);
                        return iQ;
                    }
                    Object objI2 = uVar.i(eVar.f20565b);
                    if (objI2 == null) {
                        objI2 = m1VarC2.newInstance();
                        uVar.y(eVar.f20565b, objI2);
                    }
                    return P(objI2, m1VarC2, bArr, i12, i13, bVar);
            }
        }
        if (eVar.d()) {
            uVar.a(eVar.f20565b, objValueOf);
            return i12;
        }
        uVar.y(eVar.f20565b, objValueOf);
        return i12;
    }

    static int h(int i11, byte[] bArr, int i12, int i13, Object obj, u0 u0Var, t1<u1, u1> t1Var, b bVar) throws IOException {
        y.e eVarA = bVar.f20315d.a(u0Var, i11 >>> 3);
        if (eVarA == null) {
            return H(i11, bArr, i12, i13, x0.q(obj), bVar);
        }
        y.c cVar = (y.c) obj;
        cVar.X();
        return g(i11, bArr, i12, i13, cVar, eVarA, t1Var, bVar);
    }

    static int i(byte[] bArr, int i11) {
        return ((bArr[i11 + 3] & 255) << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
    }

    static int j(int i11, byte[] bArr, int i12, int i13, b0.i<?> iVar, b bVar) {
        a0 a0Var = (a0) iVar;
        a0Var.addInt(i(bArr, i12));
        int i14 = i12 + 4;
        while (i14 < i13) {
            int iJ = J(bArr, i14, bVar);
            if (i11 != bVar.f20312a) {
                break;
            }
            a0Var.addInt(i(bArr, iJ));
            i14 = iJ + 4;
        }
        return i14;
    }

    static long k(byte[] bArr, int i11) {
        return ((((long) bArr[i11 + 7]) & 255) << 56) | (((long) bArr[i11]) & 255) | ((((long) bArr[i11 + 1]) & 255) << 8) | ((((long) bArr[i11 + 2]) & 255) << 16) | ((((long) bArr[i11 + 3]) & 255) << 24) | ((((long) bArr[i11 + 4]) & 255) << 32) | ((((long) bArr[i11 + 5]) & 255) << 40) | ((((long) bArr[i11 + 6]) & 255) << 48);
    }

    static int l(int i11, byte[] bArr, int i12, int i13, b0.i<?> iVar, b bVar) {
        l0 l0Var = (l0) iVar;
        l0Var.addLong(k(bArr, i12));
        int i14 = i12 + 8;
        while (i14 < i13) {
            int iJ = J(bArr, i14, bVar);
            if (i11 != bVar.f20312a) {
                break;
            }
            l0Var.addLong(k(bArr, iJ));
            i14 = iJ + 8;
        }
        return i14;
    }

    static float m(byte[] bArr, int i11) {
        return Float.intBitsToFloat(i(bArr, i11));
    }

    static int n(int i11, byte[] bArr, int i12, int i13, b0.i<?> iVar, b bVar) {
        w wVar = (w) iVar;
        wVar.addFloat(m(bArr, i12));
        int i14 = i12 + 4;
        while (i14 < i13) {
            int iJ = J(bArr, i14, bVar);
            if (i11 != bVar.f20312a) {
                break;
            }
            wVar.addFloat(m(bArr, iJ));
            i14 = iJ + 4;
        }
        return i14;
    }

    static int o(m1 m1Var, byte[] bArr, int i11, int i12, int i13, b bVar) throws IOException {
        Object objNewInstance = m1Var.newInstance();
        int iO = O(objNewInstance, m1Var, bArr, i11, i12, i13, bVar);
        m1Var.makeImmutable(objNewInstance);
        bVar.f20314c = objNewInstance;
        return iO;
    }

    static int p(m1 m1Var, int i11, byte[] bArr, int i12, int i13, b0.i<?> iVar, b bVar) throws IOException {
        int i14 = (i11 & (-8)) | 4;
        int iO = o(m1Var, bArr, i12, i13, i14, bVar);
        iVar.add(bVar.f20314c);
        while (iO < i13) {
            int iJ = J(bArr, iO, bVar);
            if (i11 != bVar.f20312a) {
                break;
            }
            iO = o(m1Var, bArr, iJ, i13, i14, bVar);
            iVar.add(bVar.f20314c);
        }
        return iO;
    }

    static int q(m1 m1Var, byte[] bArr, int i11, int i12, b bVar) throws IOException {
        Object objNewInstance = m1Var.newInstance();
        int iP = P(objNewInstance, m1Var, bArr, i11, i12, bVar);
        m1Var.makeImmutable(objNewInstance);
        bVar.f20314c = objNewInstance;
        return iP;
    }

    static int r(m1<?> m1Var, int i11, byte[] bArr, int i12, int i13, b0.i<?> iVar, b bVar) throws IOException {
        int iQ = q(m1Var, bArr, i12, i13, bVar);
        iVar.add(bVar.f20314c);
        while (iQ < i13) {
            int iJ = J(bArr, iQ, bVar);
            if (i11 != bVar.f20312a) {
                break;
            }
            iQ = q(m1Var, bArr, iJ, i13, bVar);
            iVar.add(bVar.f20314c);
        }
        return iQ;
    }

    static int s(byte[] bArr, int i11, b0.i<?> iVar, b bVar) throws IOException {
        g gVar = (g) iVar;
        int iJ = J(bArr, i11, bVar);
        int i12 = bVar.f20312a + iJ;
        while (iJ < i12) {
            iJ = M(bArr, iJ, bVar);
            gVar.addBoolean(bVar.f20313b != 0);
        }
        if (iJ == i12) {
            return iJ;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int t(byte[] bArr, int i11, b0.i<?> iVar, b bVar) throws IOException {
        m mVar = (m) iVar;
        int iJ = J(bArr, i11, bVar);
        int i12 = bVar.f20312a + iJ;
        while (iJ < i12) {
            mVar.addDouble(e(bArr, iJ));
            iJ += 8;
        }
        if (iJ == i12) {
            return iJ;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int u(byte[] bArr, int i11, b0.i<?> iVar, b bVar) throws IOException {
        a0 a0Var = (a0) iVar;
        int iJ = J(bArr, i11, bVar);
        int i12 = bVar.f20312a + iJ;
        while (iJ < i12) {
            a0Var.addInt(i(bArr, iJ));
            iJ += 4;
        }
        if (iJ == i12) {
            return iJ;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int v(byte[] bArr, int i11, b0.i<?> iVar, b bVar) throws IOException {
        l0 l0Var = (l0) iVar;
        int iJ = J(bArr, i11, bVar);
        int i12 = bVar.f20312a + iJ;
        while (iJ < i12) {
            l0Var.addLong(k(bArr, iJ));
            iJ += 8;
        }
        if (iJ == i12) {
            return iJ;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int w(byte[] bArr, int i11, b0.i<?> iVar, b bVar) throws IOException {
        w wVar = (w) iVar;
        int iJ = J(bArr, i11, bVar);
        int i12 = bVar.f20312a + iJ;
        while (iJ < i12) {
            wVar.addFloat(m(bArr, iJ));
            iJ += 4;
        }
        if (iJ == i12) {
            return iJ;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int x(byte[] bArr, int i11, b0.i<?> iVar, b bVar) throws IOException {
        a0 a0Var = (a0) iVar;
        int iJ = J(bArr, i11, bVar);
        int i12 = bVar.f20312a + iJ;
        while (iJ < i12) {
            iJ = J(bArr, iJ, bVar);
            a0Var.addInt(j.c(bVar.f20312a));
        }
        if (iJ == i12) {
            return iJ;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int y(byte[] bArr, int i11, b0.i<?> iVar, b bVar) throws IOException {
        l0 l0Var = (l0) iVar;
        int iJ = J(bArr, i11, bVar);
        int i12 = bVar.f20312a + iJ;
        while (iJ < i12) {
            iJ = M(bArr, iJ, bVar);
            l0Var.addLong(j.d(bVar.f20313b));
        }
        if (iJ == i12) {
            return iJ;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int z(byte[] bArr, int i11, b0.i<?> iVar, b bVar) throws IOException {
        a0 a0Var = (a0) iVar;
        int iJ = J(bArr, i11, bVar);
        int i12 = bVar.f20312a + iJ;
        while (iJ < i12) {
            iJ = J(bArr, iJ, bVar);
            a0Var.addInt(bVar.f20312a);
        }
        if (iJ == i12) {
            return iJ;
        }
        throw InvalidProtocolBufferException.m();
    }
}
