package org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.bouncycastle.asn1.t;

/* JADX INFO: loaded from: classes6.dex */
public class y extends ASN1Primitive {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final k0 f58638c = new a(y.class, 13);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ConcurrentMap<t.b, y> f58639d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f58640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f58641b;

    static class a extends k0 {
        a(Class cls, int i11) {
            super(cls, i11);
        }

        @Override // org.bouncycastle.asn1.k0
        ASN1Primitive d(l1 l1Var) {
            return y.w(l1Var.x(), false);
        }
    }

    private y(byte[] bArr, String str) {
        this.f58640a = bArr;
        this.f58641b = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0022, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static boolean A(java.lang.String r8, int r9) {
        /*
            int r0 = r8.length()
            r1 = 0
            r2 = r1
        L6:
            int r3 = r0 + (-1)
            r4 = 48
            r5 = 1
            if (r3 < r9) goto L2e
            char r6 = r8.charAt(r3)
            r7 = 46
            if (r6 != r7) goto L23
            if (r2 == 0) goto L22
            if (r2 <= r5) goto L20
            char r0 = r8.charAt(r0)
            if (r0 != r4) goto L20
            goto L22
        L20:
            r2 = r1
            goto L2b
        L22:
            return r1
        L23:
            if (r4 > r6) goto L2d
            r0 = 57
            if (r6 > r0) goto L2d
            int r2 = r2 + 1
        L2b:
            r0 = r3
            goto L6
        L2d:
            return r1
        L2e:
            if (r2 == 0) goto L3a
            if (r2 <= r5) goto L39
            char r8 = r8.charAt(r0)
            if (r8 != r4) goto L39
            goto L3a
        L39:
            return r5
        L3a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.y.A(java.lang.String, int):boolean");
    }

    static String B(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        boolean z11 = true;
        BigInteger bigIntegerShiftLeft = null;
        long j11 = 0;
        for (int i11 = 0; i11 != bArr.length; i11++) {
            byte b11 = bArr[i11];
            if (j11 <= 72057594037927808L) {
                long j12 = j11 + ((long) (b11 & 127));
                if ((b11 & 128) == 0) {
                    if (z11) {
                        z11 = false;
                    } else {
                        sb2.append(com.modiface.mfecommon.utils.h.f20778d);
                    }
                    sb2.append(j12);
                    j11 = 0;
                } else {
                    j11 = j12 << 7;
                }
            } else {
                if (bigIntegerShiftLeft == null) {
                    bigIntegerShiftLeft = BigInteger.valueOf(j11);
                }
                BigInteger bigIntegerOr = bigIntegerShiftLeft.or(BigInteger.valueOf(b11 & 127));
                if ((b11 & 128) == 0) {
                    if (z11) {
                        z11 = false;
                    } else {
                        sb2.append(com.modiface.mfecommon.utils.h.f20778d);
                    }
                    sb2.append(bigIntegerOr);
                    bigIntegerShiftLeft = null;
                    j11 = 0;
                } else {
                    bigIntegerShiftLeft = bigIntegerOr.shiftLeft(7);
                }
            }
        }
        return sb2.toString();
    }

    static byte[] C(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        o2 o2Var = new o2(str);
        while (o2Var.a()) {
            String strB = o2Var.b();
            if (strB.length() <= 18) {
                D(byteArrayOutputStream, Long.parseLong(strB));
            } else {
                F(byteArrayOutputStream, new BigInteger(strB));
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    static void D(ByteArrayOutputStream byteArrayOutputStream, long j11) {
        byte[] bArr = new byte[9];
        int i11 = 8;
        bArr[8] = (byte) (((int) j11) & 127);
        while (j11 >= 128) {
            j11 >>= 7;
            i11--;
            bArr[i11] = (byte) (((int) j11) | 128);
        }
        byteArrayOutputStream.write(bArr, i11, 9 - i11);
    }

    static void F(ByteArrayOutputStream byteArrayOutputStream, BigInteger bigInteger) {
        int iBitLength = (bigInteger.bitLength() + 6) / 7;
        if (iBitLength == 0) {
            byteArrayOutputStream.write(0);
            return;
        }
        byte[] bArr = new byte[iBitLength];
        int i11 = iBitLength - 1;
        for (int i12 = i11; i12 >= 0; i12--) {
            bArr[i12] = (byte) (bigInteger.intValue() | 128);
            bigInteger = bigInteger.shiftRight(7);
        }
        bArr[i11] = (byte) (bArr[i11] & 127);
        byteArrayOutputStream.write(bArr, 0, iBitLength);
    }

    static void t(int i11) {
        if (i11 > 4096) {
            throw new IllegalArgumentException("exceeded relative OID contents length limit");
        }
    }

    static void v(String str) {
        if (str == null) {
            throw new NullPointerException("'identifier' cannot be null");
        }
        if (str.length() > 16383) {
            throw new IllegalArgumentException("exceeded relative OID contents length limit");
        }
        if (A(str, 0)) {
            return;
        }
        throw new IllegalArgumentException("string " + str + " not a valid relative OID");
    }

    static y w(byte[] bArr, boolean z11) {
        t(bArr.length);
        y yVar = f58639d.get(new t.b(bArr));
        if (yVar != null) {
            return yVar;
        }
        if (!y(bArr)) {
            throw new IllegalArgumentException("invalid relative OID contents");
        }
        if (z11) {
            bArr = ti0.a.f(bArr);
        }
        return new y(bArr, null);
    }

    static boolean y(byte[] bArr) {
        if (ti0.h.c("org.bouncycastle.asn1.allow_wrong_oid_enc")) {
            return true;
        }
        if (bArr.length < 1) {
            return false;
        }
        boolean z11 = true;
        for (int i11 = 0; i11 < bArr.length; i11++) {
            if (z11 && (bArr[i11] & 255) == 128) {
                return false;
            }
            z11 = (bArr[i11] & 128) == 0;
        }
        return z11;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean h(ASN1Primitive aSN1Primitive) {
        if (this == aSN1Primitive) {
            return true;
        }
        if (aSN1Primitive instanceof y) {
            return ti0.a.c(this.f58640a, ((y) aSN1Primitive).f58640a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.r
    public int hashCode() {
        return ti0.a.r(this.f58640a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void i(w wVar, boolean z11) throws IOException {
        wVar.o(z11, 13, this.f58640a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean j() {
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int n(boolean z11) {
        return w.g(z11, this.f58640a.length);
    }

    public String toString() {
        return x();
    }

    public synchronized String x() {
        try {
            if (this.f58641b == null) {
                this.f58641b = B(this.f58640a);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f58641b;
    }
}
