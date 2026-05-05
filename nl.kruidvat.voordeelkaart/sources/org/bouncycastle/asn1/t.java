package org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes6.dex */
public class t extends ASN1Primitive {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final k0 f58624c = new a(t.class, 6);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ConcurrentMap<b, t> f58625d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f58626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f58627b;

    static class a extends k0 {
        a(Class cls, int i11) {
            super(cls, i11);
        }

        @Override // org.bouncycastle.asn1.k0
        ASN1Primitive d(l1 l1Var) {
            return t.x(l1Var.x(), false);
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f58628a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f58629b;

        b(byte[] bArr) {
            this.f58628a = ti0.a.r(bArr);
            this.f58629b = bArr;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return ti0.a.c(this.f58629b, ((b) obj).f58629b);
            }
            return false;
        }

        public int hashCode() {
            return this.f58628a;
        }
    }

    public t(String str) {
        w(str);
        byte[] bArrG = G(str);
        v(bArrG.length);
        this.f58626a = bArrG;
        this.f58627b = str;
    }

    public static t A(Object obj) {
        if (obj == null || (obj instanceof t)) {
            return (t) obj;
        }
        if (obj instanceof f) {
            ASN1Primitive aSN1PrimitiveD = ((f) obj).d();
            if (aSN1PrimitiveD instanceof t) {
                return (t) aSN1PrimitiveD;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (t) f58624c.b((byte[]) obj);
            } catch (IOException e11) {
                throw new IllegalArgumentException("failed to construct object identifier from byte[]: " + e11.getMessage());
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    private static boolean C(String str) {
        char cCharAt;
        if (str.length() < 3 || str.charAt(1) != '.' || (cCharAt = str.charAt(0)) < '0' || cCharAt > '2' || !y.A(str, 2)) {
            return false;
        }
        if (cCharAt == '2' || str.length() == 3 || str.charAt(3) == '.') {
            return true;
        }
        return (str.length() == 4 || str.charAt(4) == '.') && str.charAt(2) < '4';
    }

    private static String F(byte[] bArr) {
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
                        if (j12 < 40) {
                            sb2.append('0');
                        } else if (j12 < 80) {
                            sb2.append('1');
                            j12 -= 40;
                        } else {
                            sb2.append('2');
                            j12 -= 80;
                        }
                        z11 = false;
                    }
                    sb2.append(com.modiface.mfecommon.utils.h.f20778d);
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
                        sb2.append('2');
                        bigIntegerOr = bigIntegerOr.subtract(BigInteger.valueOf(80L));
                        z11 = false;
                    }
                    sb2.append(com.modiface.mfecommon.utils.h.f20778d);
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

    private static byte[] G(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        o2 o2Var = new o2(str);
        int i11 = Integer.parseInt(o2Var.b()) * 40;
        String strB = o2Var.b();
        if (strB.length() <= 18) {
            y.D(byteArrayOutputStream, ((long) i11) + Long.parseLong(strB));
        } else {
            y.F(byteArrayOutputStream, new BigInteger(strB).add(BigInteger.valueOf(i11)));
        }
        while (o2Var.a()) {
            String strB2 = o2Var.b();
            if (strB2.length() <= 18) {
                y.D(byteArrayOutputStream, Long.parseLong(strB2));
            } else {
                y.F(byteArrayOutputStream, new BigInteger(strB2));
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    static void v(int i11) {
        if (i11 > 4096) {
            throw new IllegalArgumentException("exceeded OID contents length limit");
        }
    }

    static void w(String str) {
        if (str == null) {
            throw new NullPointerException("'identifier' cannot be null");
        }
        if (str.length() > 16385) {
            throw new IllegalArgumentException("exceeded OID contents length limit");
        }
        if (C(str)) {
            return;
        }
        throw new IllegalArgumentException("string " + str + " not a valid OID");
    }

    static t x(byte[] bArr, boolean z11) {
        v(bArr.length);
        t tVar = f58625d.get(new b(bArr));
        if (tVar != null) {
            return tVar;
        }
        if (!y.y(bArr)) {
            throw new IllegalArgumentException("invalid OID contents");
        }
        if (z11) {
            bArr = ti0.a.f(bArr);
        }
        return new t(bArr, null);
    }

    public t B() {
        b bVar = new b(this.f58626a);
        ConcurrentMap<b, t> concurrentMap = f58625d;
        t tVar = concurrentMap.get(bVar);
        if (tVar != null) {
            return tVar;
        }
        synchronized (concurrentMap) {
            try {
                if (concurrentMap.containsKey(bVar)) {
                    return concurrentMap.get(bVar);
                }
                concurrentMap.put(bVar, this);
                return this;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean D(t tVar) {
        byte[] bArr = this.f58626a;
        byte[] bArr2 = tVar.f58626a;
        int length = bArr2.length;
        return bArr.length > length && ti0.a.b(bArr, 0, length, bArr2, 0, length);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean h(ASN1Primitive aSN1Primitive) {
        if (this == aSN1Primitive) {
            return true;
        }
        if (aSN1Primitive instanceof t) {
            return ti0.a.c(this.f58626a, ((t) aSN1Primitive).f58626a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.r
    public int hashCode() {
        return ti0.a.r(this.f58626a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void i(w wVar, boolean z11) throws IOException {
        wVar.o(z11, 6, this.f58626a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean j() {
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int n(boolean z11) {
        return w.g(z11, this.f58626a.length);
    }

    public t t(String str) {
        byte[] bArrH;
        y.v(str);
        if (str.length() <= 2) {
            v(this.f58626a.length + 1);
            int iCharAt = str.charAt(0) - '0';
            if (str.length() == 2) {
                iCharAt = (iCharAt * 10) + (str.charAt(1) - '0');
            }
            bArrH = ti0.a.a(this.f58626a, (byte) iCharAt);
        } else {
            byte[] bArrC = y.C(str);
            v(this.f58626a.length + bArrC.length);
            bArrH = ti0.a.h(this.f58626a, bArrC);
        }
        return new t(bArrH, y() + "." + str);
    }

    public String toString() {
        return y();
    }

    public synchronized String y() {
        try {
            if (this.f58627b == null) {
                this.f58627b = F(this.f58626a);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f58627b;
    }

    private t(byte[] bArr, String str) {
        this.f58626a = bArr;
        this.f58627b = str;
    }
}
