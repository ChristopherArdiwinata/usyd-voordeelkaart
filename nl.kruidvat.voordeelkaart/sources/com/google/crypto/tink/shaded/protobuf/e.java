package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.q1;
import com.google.crypto.tink.shaded.protobuf.x;
import com.google.crypto.tink.shaded.protobuf.z;
import java.io.IOException;

/* JADX INFO: compiled from: ArrayDecoders.java */
/* JADX INFO: loaded from: classes4.dex */
final class e {

    /* JADX INFO: compiled from: ArrayDecoders.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18738a;

        static {
            int[] iArr = new int[q1.b.values().length];
            f18738a = iArr;
            try {
                iArr[q1.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18738a[q1.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18738a[q1.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18738a[q1.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18738a[q1.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f18738a[q1.b.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f18738a[q1.b.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f18738a[q1.b.SFIXED64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f18738a[q1.b.FIXED32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f18738a[q1.b.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f18738a[q1.b.BOOL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f18738a[q1.b.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f18738a[q1.b.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f18738a[q1.b.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f18738a[q1.b.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f18738a[q1.b.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f18738a[q1.b.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f18738a[q1.b.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    /* JADX INFO: compiled from: ArrayDecoders.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f18739a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f18740b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f18741c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final o f18742d;

        b(o oVar) {
            oVar.getClass();
            this.f18742d = oVar;
        }
    }

    static int A(int i11, byte[] bArr, int i12, int i13, z.i<?> iVar, b bVar) {
        y yVar = (y) iVar;
        int I = I(bArr, i12, bVar);
        yVar.addInt(i.b(bVar.f18739a));
        while (I < i13) {
            int I2 = I(bArr, I, bVar);
            if (i11 != bVar.f18739a) {
                break;
            }
            I = I(bArr, I2, bVar);
            yVar.addInt(i.b(bVar.f18739a));
        }
        return I;
    }

    static int B(int i11, byte[] bArr, int i12, int i13, z.i<?> iVar, b bVar) {
        g0 g0Var = (g0) iVar;
        int iL = L(bArr, i12, bVar);
        g0Var.addLong(i.c(bVar.f18740b));
        while (iL < i13) {
            int I = I(bArr, iL, bVar);
            if (i11 != bVar.f18739a) {
                break;
            }
            iL = L(bArr, I, bVar);
            g0Var.addLong(i.c(bVar.f18740b));
        }
        return iL;
    }

    static int C(byte[] bArr, int i11, b bVar) throws InvalidProtocolBufferException {
        int I = I(bArr, i11, bVar);
        int i12 = bVar.f18739a;
        if (i12 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i12 == 0) {
            bVar.f18741c = "";
            return I;
        }
        bVar.f18741c = new String(bArr, I, i12, z.f18938b);
        return I + i12;
    }

    static int D(int i11, byte[] bArr, int i12, int i13, z.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        int I = I(bArr, i12, bVar);
        int i14 = bVar.f18739a;
        if (i14 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i14 == 0) {
            iVar.add("");
        } else {
            iVar.add(new String(bArr, I, i14, z.f18938b));
            I += i14;
        }
        while (I < i13) {
            int I2 = I(bArr, I, bVar);
            if (i11 != bVar.f18739a) {
                break;
            }
            I = I(bArr, I2, bVar);
            int i15 = bVar.f18739a;
            if (i15 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            if (i15 == 0) {
                iVar.add("");
            } else {
                iVar.add(new String(bArr, I, i15, z.f18938b));
                I += i15;
            }
        }
        return I;
    }

    static int E(int i11, byte[] bArr, int i12, int i13, z.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        int I = I(bArr, i12, bVar);
        int i14 = bVar.f18739a;
        if (i14 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i14 == 0) {
            iVar.add("");
        } else {
            int i15 = I + i14;
            if (!p1.n(bArr, I, i15)) {
                throw InvalidProtocolBufferException.d();
            }
            iVar.add(new String(bArr, I, i14, z.f18938b));
            I = i15;
        }
        while (I < i13) {
            int I2 = I(bArr, I, bVar);
            if (i11 != bVar.f18739a) {
                break;
            }
            I = I(bArr, I2, bVar);
            int i16 = bVar.f18739a;
            if (i16 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            if (i16 == 0) {
                iVar.add("");
            } else {
                int i17 = I + i16;
                if (!p1.n(bArr, I, i17)) {
                    throw InvalidProtocolBufferException.d();
                }
                iVar.add(new String(bArr, I, i16, z.f18938b));
                I = i17;
            }
        }
        return I;
    }

    static int F(byte[] bArr, int i11, b bVar) throws InvalidProtocolBufferException {
        int I = I(bArr, i11, bVar);
        int i12 = bVar.f18739a;
        if (i12 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i12 == 0) {
            bVar.f18741c = "";
            return I;
        }
        bVar.f18741c = p1.e(bArr, I, i12);
        return I + i12;
    }

    static int G(int i11, byte[] bArr, int i12, int i13, l1 l1Var, b bVar) throws InvalidProtocolBufferException {
        if (q1.a(i11) == 0) {
            throw InvalidProtocolBufferException.c();
        }
        int iB = q1.b(i11);
        if (iB == 0) {
            int iL = L(bArr, i12, bVar);
            l1Var.n(i11, Long.valueOf(bVar.f18740b));
            return iL;
        }
        if (iB == 1) {
            l1Var.n(i11, Long.valueOf(j(bArr, i12)));
            return i12 + 8;
        }
        if (iB == 2) {
            int I = I(bArr, i12, bVar);
            int i14 = bVar.f18739a;
            if (i14 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            if (i14 > bArr.length - I) {
                throw InvalidProtocolBufferException.m();
            }
            if (i14 == 0) {
                l1Var.n(i11, h.f18756b);
            } else {
                l1Var.n(i11, h.g(bArr, I, i14));
            }
            return I + i14;
        }
        if (iB != 3) {
            if (iB != 5) {
                throw InvalidProtocolBufferException.c();
            }
            l1Var.n(i11, Integer.valueOf(h(bArr, i12)));
            return i12 + 4;
        }
        l1 l1VarK = l1.k();
        int i15 = (i11 & (-8)) | 4;
        int i16 = 0;
        while (true) {
            if (i12 >= i13) {
                break;
            }
            int I2 = I(bArr, i12, bVar);
            i16 = bVar.f18739a;
            if (i16 == i15) {
                i12 = I2;
                break;
            }
            i12 = G(i16, bArr, I2, i13, l1VarK, bVar);
        }
        if (i12 > i13 || i16 != i15) {
            throw InvalidProtocolBufferException.h();
        }
        l1Var.n(i11, l1VarK);
        return i12;
    }

    static int H(int i11, byte[] bArr, int i12, b bVar) {
        int i13 = i11 & 127;
        int i14 = i12 + 1;
        byte b11 = bArr[i12];
        if (b11 >= 0) {
            bVar.f18739a = i13 | (b11 << 7);
            return i14;
        }
        int i15 = i13 | ((b11 & 127) << 7);
        int i16 = i12 + 2;
        byte b12 = bArr[i14];
        if (b12 >= 0) {
            bVar.f18739a = i15 | (b12 << 14);
            return i16;
        }
        int i17 = i15 | ((b12 & 127) << 14);
        int i18 = i12 + 3;
        byte b13 = bArr[i16];
        if (b13 >= 0) {
            bVar.f18739a = i17 | (b13 << 21);
            return i18;
        }
        int i19 = i17 | ((b13 & 127) << 21);
        int i21 = i12 + 4;
        byte b14 = bArr[i18];
        if (b14 >= 0) {
            bVar.f18739a = i19 | (b14 << 28);
            return i21;
        }
        int i22 = i19 | ((b14 & 127) << 28);
        while (true) {
            int i23 = i21 + 1;
            if (bArr[i21] >= 0) {
                bVar.f18739a = i22;
                return i23;
            }
            i21 = i23;
        }
    }

    static int I(byte[] bArr, int i11, b bVar) {
        int i12 = i11 + 1;
        byte b11 = bArr[i11];
        if (b11 < 0) {
            return H(b11, bArr, i12, bVar);
        }
        bVar.f18739a = b11;
        return i12;
    }

    static int J(int i11, byte[] bArr, int i12, int i13, z.i<?> iVar, b bVar) {
        y yVar = (y) iVar;
        int I = I(bArr, i12, bVar);
        yVar.addInt(bVar.f18739a);
        while (I < i13) {
            int I2 = I(bArr, I, bVar);
            if (i11 != bVar.f18739a) {
                break;
            }
            I = I(bArr, I2, bVar);
            yVar.addInt(bVar.f18739a);
        }
        return I;
    }

    static int K(long j11, byte[] bArr, int i11, b bVar) {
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
        bVar.f18740b = j12;
        return i12;
    }

    static int L(byte[] bArr, int i11, b bVar) {
        int i12 = i11 + 1;
        long j11 = bArr[i11];
        if (j11 < 0) {
            return K(j11, bArr, i12, bVar);
        }
        bVar.f18740b = j11;
        return i12;
    }

    static int M(int i11, byte[] bArr, int i12, int i13, z.i<?> iVar, b bVar) {
        g0 g0Var = (g0) iVar;
        int iL = L(bArr, i12, bVar);
        g0Var.addLong(bVar.f18740b);
        while (iL < i13) {
            int I = I(bArr, iL, bVar);
            if (i11 != bVar.f18739a) {
                break;
            }
            iL = L(bArr, I, bVar);
            g0Var.addLong(bVar.f18740b);
        }
        return iL;
    }

    static int N(Object obj, e1 e1Var, byte[] bArr, int i11, int i12, int i13, b bVar) throws IOException {
        int iZ = ((s0) e1Var).Z(obj, bArr, i11, i12, i13, bVar);
        bVar.f18741c = obj;
        return iZ;
    }

    static int O(Object obj, e1 e1Var, byte[] bArr, int i11, int i12, b bVar) throws IOException {
        int iH = i11 + 1;
        int i13 = bArr[i11];
        if (i13 < 0) {
            iH = H(i13, bArr, iH, bVar);
            i13 = bVar.f18739a;
        }
        int i14 = iH;
        if (i13 < 0 || i13 > i12 - i14) {
            throw InvalidProtocolBufferException.m();
        }
        int i15 = i14 + i13;
        e1Var.a(obj, bArr, i14, i15, bVar);
        bVar.f18741c = obj;
        return i15;
    }

    static int P(int i11, byte[] bArr, int i12, int i13, b bVar) throws InvalidProtocolBufferException {
        if (q1.a(i11) == 0) {
            throw InvalidProtocolBufferException.c();
        }
        int iB = q1.b(i11);
        if (iB == 0) {
            return L(bArr, i12, bVar);
        }
        if (iB == 1) {
            return i12 + 8;
        }
        if (iB == 2) {
            return I(bArr, i12, bVar) + bVar.f18739a;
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
            i12 = I(bArr, i12, bVar);
            i15 = bVar.f18739a;
            if (i15 == i14) {
                break;
            }
            i12 = P(i15, bArr, i12, i13, bVar);
        }
        if (i12 > i13 || i15 != i14) {
            throw InvalidProtocolBufferException.h();
        }
        return i12;
    }

    static int a(int i11, byte[] bArr, int i12, int i13, z.i<?> iVar, b bVar) {
        f fVar = (f) iVar;
        int iL = L(bArr, i12, bVar);
        fVar.addBoolean(bVar.f18740b != 0);
        while (iL < i13) {
            int I = I(bArr, iL, bVar);
            if (i11 != bVar.f18739a) {
                break;
            }
            iL = L(bArr, I, bVar);
            fVar.addBoolean(bVar.f18740b != 0);
        }
        return iL;
    }

    static int b(byte[] bArr, int i11, b bVar) throws InvalidProtocolBufferException {
        int I = I(bArr, i11, bVar);
        int i12 = bVar.f18739a;
        if (i12 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i12 > bArr.length - I) {
            throw InvalidProtocolBufferException.m();
        }
        if (i12 == 0) {
            bVar.f18741c = h.f18756b;
            return I;
        }
        bVar.f18741c = h.g(bArr, I, i12);
        return I + i12;
    }

    static int c(int i11, byte[] bArr, int i12, int i13, z.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        int I = I(bArr, i12, bVar);
        int i14 = bVar.f18739a;
        if (i14 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i14 > bArr.length - I) {
            throw InvalidProtocolBufferException.m();
        }
        if (i14 == 0) {
            iVar.add(h.f18756b);
        } else {
            iVar.add(h.g(bArr, I, i14));
            I += i14;
        }
        while (I < i13) {
            int I2 = I(bArr, I, bVar);
            if (i11 != bVar.f18739a) {
                break;
            }
            I = I(bArr, I2, bVar);
            int i15 = bVar.f18739a;
            if (i15 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            if (i15 > bArr.length - I) {
                throw InvalidProtocolBufferException.m();
            }
            if (i15 == 0) {
                iVar.add(h.f18756b);
            } else {
                iVar.add(h.g(bArr, I, i15));
                I += i15;
            }
        }
        return I;
    }

    static double d(byte[] bArr, int i11) {
        return Double.longBitsToDouble(j(bArr, i11));
    }

    static int e(int i11, byte[] bArr, int i12, int i13, z.i<?> iVar, b bVar) {
        l lVar = (l) iVar;
        lVar.addDouble(d(bArr, i12));
        int i14 = i12 + 8;
        while (i14 < i13) {
            int I = I(bArr, i14, bVar);
            if (i11 != bVar.f18739a) {
                break;
            }
            lVar.addDouble(d(bArr, I));
            i14 = I + 8;
        }
        return i14;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    static int f(int i11, byte[] bArr, int i12, int i13, x.c<?, ?> cVar, x.e<?, ?> eVar, k1<l1, l1> k1Var, b bVar) throws IOException {
        int i14;
        int i15;
        t<x.d> tVar = cVar.extensions;
        int i16 = i11 >>> 3;
        if (eVar.f18933b.isRepeated() && eVar.f18933b.isPacked()) {
            switch (a.f18738a[eVar.a().ordinal()]) {
                case 1:
                    l lVar = new l();
                    int iS = s(bArr, i12, lVar, bVar);
                    tVar.x(eVar.f18933b, lVar);
                    return iS;
                case 2:
                    v vVar = new v();
                    int iV = v(bArr, i12, vVar, bVar);
                    tVar.x(eVar.f18933b, vVar);
                    return iV;
                case 3:
                case 4:
                    g0 g0Var = new g0();
                    int iZ = z(bArr, i12, g0Var, bVar);
                    tVar.x(eVar.f18933b, g0Var);
                    return iZ;
                case 5:
                case 6:
                    y yVar = new y();
                    int iY = y(bArr, i12, yVar, bVar);
                    tVar.x(eVar.f18933b, yVar);
                    return iY;
                case 7:
                case 8:
                    g0 g0Var2 = new g0();
                    int iU = u(bArr, i12, g0Var2, bVar);
                    tVar.x(eVar.f18933b, g0Var2);
                    return iU;
                case 9:
                case 10:
                    y yVar2 = new y();
                    int iT = t(bArr, i12, yVar2, bVar);
                    tVar.x(eVar.f18933b, yVar2);
                    return iT;
                case 11:
                    f fVar = new f();
                    int iR = r(bArr, i12, fVar, bVar);
                    tVar.x(eVar.f18933b, fVar);
                    return iR;
                case 12:
                    y yVar3 = new y();
                    int iW = w(bArr, i12, yVar3, bVar);
                    tVar.x(eVar.f18933b, yVar3);
                    return iW;
                case 13:
                    g0 g0Var3 = new g0();
                    int iX = x(bArr, i12, g0Var3, bVar);
                    tVar.x(eVar.f18933b, g0Var3);
                    return iX;
                case 14:
                    y yVar4 = new y();
                    int iY2 = y(bArr, i12, yVar4, bVar);
                    g1.z(cVar, i16, yVar4, eVar.f18933b.b(), null, k1Var);
                    tVar.x(eVar.f18933b, yVar4);
                    return iY2;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + eVar.f18933b.getLiteType());
            }
        }
        Object objValueOf = null;
        if (eVar.a() == q1.b.ENUM) {
            i12 = I(bArr, i12, bVar);
            if (eVar.f18933b.b().findValueByNumber(bVar.f18739a) == null) {
                g1.L(cVar, i16, bVar.f18739a, null, k1Var);
                return i12;
            }
            objValueOf = Integer.valueOf(bVar.f18739a);
        } else {
            switch (a.f18738a[eVar.a().ordinal()]) {
                case 1:
                    i14 = i12;
                    objValueOf = Double.valueOf(d(bArr, i14));
                    i12 = i14 + 8;
                    break;
                case 2:
                    i15 = i12;
                    objValueOf = Float.valueOf(l(bArr, i15));
                    i12 = i15 + 4;
                    break;
                case 3:
                case 4:
                    i12 = L(bArr, i12, bVar);
                    objValueOf = Long.valueOf(bVar.f18740b);
                    break;
                case 5:
                case 6:
                    i12 = I(bArr, i12, bVar);
                    objValueOf = Integer.valueOf(bVar.f18739a);
                    break;
                case 7:
                case 8:
                    i14 = i12;
                    objValueOf = Long.valueOf(j(bArr, i14));
                    i12 = i14 + 8;
                    break;
                case 9:
                case 10:
                    i15 = i12;
                    objValueOf = Integer.valueOf(h(bArr, i15));
                    i12 = i15 + 4;
                    break;
                case 11:
                    i12 = L(bArr, i12, bVar);
                    objValueOf = Boolean.valueOf(bVar.f18740b != 0);
                    break;
                case 12:
                    i12 = I(bArr, i12, bVar);
                    objValueOf = Integer.valueOf(i.b(bVar.f18739a));
                    break;
                case 13:
                    i12 = L(bArr, i12, bVar);
                    objValueOf = Long.valueOf(i.c(bVar.f18740b));
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    i12 = b(bArr, i12, bVar);
                    objValueOf = bVar.f18741c;
                    break;
                case 16:
                    i12 = C(bArr, i12, bVar);
                    objValueOf = bVar.f18741c;
                    break;
                case 17:
                    int i17 = (i16 << 3) | 4;
                    e1 e1VarC = a1.a().c(eVar.b().getClass());
                    if (eVar.d()) {
                        int iN = n(e1VarC, bArr, i12, i13, i17, bVar);
                        tVar.a(eVar.f18933b, bVar.f18741c);
                        return iN;
                    }
                    Object objI = tVar.i(eVar.f18933b);
                    if (objI == null) {
                        objI = e1VarC.newInstance();
                        tVar.x(eVar.f18933b, objI);
                    }
                    return N(objI, e1VarC, bArr, i12, i13, i17, bVar);
                case 18:
                    e1 e1VarC2 = a1.a().c(eVar.b().getClass());
                    if (eVar.d()) {
                        int iP = p(e1VarC2, bArr, i12, i13, bVar);
                        tVar.a(eVar.f18933b, bVar.f18741c);
                        return iP;
                    }
                    Object objI2 = tVar.i(eVar.f18933b);
                    if (objI2 == null) {
                        objI2 = e1VarC2.newInstance();
                        tVar.x(eVar.f18933b, objI2);
                    }
                    return O(objI2, e1VarC2, bArr, i12, i13, bVar);
            }
        }
        if (eVar.d()) {
            tVar.a(eVar.f18933b, objValueOf);
            return i12;
        }
        tVar.x(eVar.f18933b, objValueOf);
        return i12;
    }

    static int g(int i11, byte[] bArr, int i12, int i13, Object obj, p0 p0Var, k1<l1, l1> k1Var, b bVar) throws IOException {
        x.e eVarA = bVar.f18742d.a(p0Var, i11 >>> 3);
        if (eVarA == null) {
            return G(i11, bArr, i12, i13, s0.p(obj), bVar);
        }
        x.c cVar = (x.c) obj;
        cVar.N();
        return f(i11, bArr, i12, i13, cVar, eVarA, k1Var, bVar);
    }

    static int h(byte[] bArr, int i11) {
        return ((bArr[i11 + 3] & 255) << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
    }

    static int i(int i11, byte[] bArr, int i12, int i13, z.i<?> iVar, b bVar) {
        y yVar = (y) iVar;
        yVar.addInt(h(bArr, i12));
        int i14 = i12 + 4;
        while (i14 < i13) {
            int I = I(bArr, i14, bVar);
            if (i11 != bVar.f18739a) {
                break;
            }
            yVar.addInt(h(bArr, I));
            i14 = I + 4;
        }
        return i14;
    }

    static long j(byte[] bArr, int i11) {
        return ((((long) bArr[i11 + 7]) & 255) << 56) | (((long) bArr[i11]) & 255) | ((((long) bArr[i11 + 1]) & 255) << 8) | ((((long) bArr[i11 + 2]) & 255) << 16) | ((((long) bArr[i11 + 3]) & 255) << 24) | ((((long) bArr[i11 + 4]) & 255) << 32) | ((((long) bArr[i11 + 5]) & 255) << 40) | ((((long) bArr[i11 + 6]) & 255) << 48);
    }

    static int k(int i11, byte[] bArr, int i12, int i13, z.i<?> iVar, b bVar) {
        g0 g0Var = (g0) iVar;
        g0Var.addLong(j(bArr, i12));
        int i14 = i12 + 8;
        while (i14 < i13) {
            int I = I(bArr, i14, bVar);
            if (i11 != bVar.f18739a) {
                break;
            }
            g0Var.addLong(j(bArr, I));
            i14 = I + 8;
        }
        return i14;
    }

    static float l(byte[] bArr, int i11) {
        return Float.intBitsToFloat(h(bArr, i11));
    }

    static int m(int i11, byte[] bArr, int i12, int i13, z.i<?> iVar, b bVar) {
        v vVar = (v) iVar;
        vVar.addFloat(l(bArr, i12));
        int i14 = i12 + 4;
        while (i14 < i13) {
            int I = I(bArr, i14, bVar);
            if (i11 != bVar.f18739a) {
                break;
            }
            vVar.addFloat(l(bArr, I));
            i14 = I + 4;
        }
        return i14;
    }

    static int n(e1 e1Var, byte[] bArr, int i11, int i12, int i13, b bVar) throws IOException {
        Object objNewInstance = e1Var.newInstance();
        int iN = N(objNewInstance, e1Var, bArr, i11, i12, i13, bVar);
        e1Var.makeImmutable(objNewInstance);
        bVar.f18741c = objNewInstance;
        return iN;
    }

    static int o(e1 e1Var, int i11, byte[] bArr, int i12, int i13, z.i<?> iVar, b bVar) throws IOException {
        int i14 = (i11 & (-8)) | 4;
        int iN = n(e1Var, bArr, i12, i13, i14, bVar);
        iVar.add(bVar.f18741c);
        while (iN < i13) {
            int I = I(bArr, iN, bVar);
            if (i11 != bVar.f18739a) {
                break;
            }
            iN = n(e1Var, bArr, I, i13, i14, bVar);
            iVar.add(bVar.f18741c);
        }
        return iN;
    }

    static int p(e1 e1Var, byte[] bArr, int i11, int i12, b bVar) throws IOException {
        Object objNewInstance = e1Var.newInstance();
        int iO = O(objNewInstance, e1Var, bArr, i11, i12, bVar);
        e1Var.makeImmutable(objNewInstance);
        bVar.f18741c = objNewInstance;
        return iO;
    }

    static int q(e1<?> e1Var, int i11, byte[] bArr, int i12, int i13, z.i<?> iVar, b bVar) throws IOException {
        int iP = p(e1Var, bArr, i12, i13, bVar);
        iVar.add(bVar.f18741c);
        while (iP < i13) {
            int I = I(bArr, iP, bVar);
            if (i11 != bVar.f18739a) {
                break;
            }
            iP = p(e1Var, bArr, I, i13, bVar);
            iVar.add(bVar.f18741c);
        }
        return iP;
    }

    static int r(byte[] bArr, int i11, z.i<?> iVar, b bVar) throws IOException {
        f fVar = (f) iVar;
        int I = I(bArr, i11, bVar);
        int i12 = bVar.f18739a + I;
        while (I < i12) {
            I = L(bArr, I, bVar);
            fVar.addBoolean(bVar.f18740b != 0);
        }
        if (I == i12) {
            return I;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int s(byte[] bArr, int i11, z.i<?> iVar, b bVar) throws IOException {
        l lVar = (l) iVar;
        int I = I(bArr, i11, bVar);
        int i12 = bVar.f18739a + I;
        while (I < i12) {
            lVar.addDouble(d(bArr, I));
            I += 8;
        }
        if (I == i12) {
            return I;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int t(byte[] bArr, int i11, z.i<?> iVar, b bVar) throws IOException {
        y yVar = (y) iVar;
        int I = I(bArr, i11, bVar);
        int i12 = bVar.f18739a + I;
        while (I < i12) {
            yVar.addInt(h(bArr, I));
            I += 4;
        }
        if (I == i12) {
            return I;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int u(byte[] bArr, int i11, z.i<?> iVar, b bVar) throws IOException {
        g0 g0Var = (g0) iVar;
        int I = I(bArr, i11, bVar);
        int i12 = bVar.f18739a + I;
        while (I < i12) {
            g0Var.addLong(j(bArr, I));
            I += 8;
        }
        if (I == i12) {
            return I;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int v(byte[] bArr, int i11, z.i<?> iVar, b bVar) throws IOException {
        v vVar = (v) iVar;
        int I = I(bArr, i11, bVar);
        int i12 = bVar.f18739a + I;
        while (I < i12) {
            vVar.addFloat(l(bArr, I));
            I += 4;
        }
        if (I == i12) {
            return I;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int w(byte[] bArr, int i11, z.i<?> iVar, b bVar) throws IOException {
        y yVar = (y) iVar;
        int I = I(bArr, i11, bVar);
        int i12 = bVar.f18739a + I;
        while (I < i12) {
            I = I(bArr, I, bVar);
            yVar.addInt(i.b(bVar.f18739a));
        }
        if (I == i12) {
            return I;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int x(byte[] bArr, int i11, z.i<?> iVar, b bVar) throws IOException {
        g0 g0Var = (g0) iVar;
        int I = I(bArr, i11, bVar);
        int i12 = bVar.f18739a + I;
        while (I < i12) {
            I = L(bArr, I, bVar);
            g0Var.addLong(i.c(bVar.f18740b));
        }
        if (I == i12) {
            return I;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int y(byte[] bArr, int i11, z.i<?> iVar, b bVar) throws IOException {
        y yVar = (y) iVar;
        int I = I(bArr, i11, bVar);
        int i12 = bVar.f18739a + I;
        while (I < i12) {
            I = I(bArr, I, bVar);
            yVar.addInt(bVar.f18739a);
        }
        if (I == i12) {
            return I;
        }
        throw InvalidProtocolBufferException.m();
    }

    static int z(byte[] bArr, int i11, z.i<?> iVar, b bVar) throws IOException {
        g0 g0Var = (g0) iVar;
        int I = I(bArr, i11, bVar);
        int i12 = bVar.f18739a + I;
        while (I < i12) {
            I = L(bArr, I, bVar);
            g0Var.addLong(bVar.f18740b);
        }
        if (I == i12) {
            return I;
        }
        throw InvalidProtocolBufferException.m();
    }
}
