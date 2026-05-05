package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class h0 extends ASN1Primitive {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final k0 f58558b = new a(h0.class, 23);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final byte[] f58559a;

    static class a extends k0 {
        a(Class cls, int i11) {
            super(cls, i11);
        }

        @Override // org.bouncycastle.asn1.k0
        ASN1Primitive d(l1 l1Var) {
            return h0.t(l1Var.x());
        }
    }

    h0(byte[] bArr) {
        if (bArr.length < 2) {
            throw new IllegalArgumentException("UTCTime string too short");
        }
        this.f58559a = bArr;
        if (!x(0) || !x(1)) {
            throw new IllegalArgumentException("illegal characters in UTCTime string");
        }
    }

    static h0 t(byte[] bArr) {
        return new h0(bArr);
    }

    private boolean x(int i11) {
        byte b11;
        byte[] bArr = this.f58559a;
        return bArr.length > i11 && (b11 = bArr[i11]) >= 48 && b11 <= 57;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean h(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive instanceof h0) {
            return ti0.a.c(this.f58559a, ((h0) aSN1Primitive).f58559a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.r
    public int hashCode() {
        return ti0.a.r(this.f58559a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void i(w wVar, boolean z11) throws IOException {
        wVar.o(z11, 23, this.f58559a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    final boolean j() {
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int n(boolean z11) {
        return w.g(z11, this.f58559a.length);
    }

    public String toString() {
        return ti0.j.b(this.f58559a);
    }

    public String v() {
        StringBuilder sb2;
        String str;
        String strW = w();
        if (strW.charAt(0) < '5') {
            sb2 = new StringBuilder();
            str = "20";
        } else {
            sb2 = new StringBuilder();
            str = "19";
        }
        sb2.append(str);
        sb2.append(strW);
        return sb2.toString();
    }

    public String w() {
        StringBuilder sb2;
        String strSubstring;
        String strB = ti0.j.b(this.f58559a);
        if (strB.indexOf(45) >= 0 || strB.indexOf(43) >= 0) {
            int iIndexOf = strB.indexOf(45);
            if (iIndexOf < 0) {
                iIndexOf = strB.indexOf(43);
            }
            if (iIndexOf == strB.length() - 3) {
                strB = strB + "00";
            }
            if (iIndexOf == 10) {
                sb2 = new StringBuilder();
                sb2.append(strB.substring(0, 10));
                sb2.append("00GMT");
                sb2.append(strB.substring(10, 13));
                sb2.append(":");
                strSubstring = strB.substring(13, 15);
            } else {
                sb2 = new StringBuilder();
                sb2.append(strB.substring(0, 12));
                sb2.append("GMT");
                sb2.append(strB.substring(12, 15));
                sb2.append(":");
                strSubstring = strB.substring(15, 17);
            }
        } else if (strB.length() == 11) {
            sb2 = new StringBuilder();
            sb2.append(strB.substring(0, 10));
            strSubstring = "00GMT+00:00";
        } else {
            sb2 = new StringBuilder();
            sb2.append(strB.substring(0, 12));
            strSubstring = "GMT+00:00";
        }
        sb2.append(strSubstring);
        return sb2.toString();
    }
}
