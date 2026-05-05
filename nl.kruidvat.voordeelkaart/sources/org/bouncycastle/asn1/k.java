package org.bouncycastle.asn1;

import com.adjust.sdk.Constants;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.SimpleTimeZone;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes6.dex */
public class k extends ASN1Primitive {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final k0 f58579b = new a(k.class, 24);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final byte[] f58580a;

    static class a extends k0 {
        a(Class cls, int i11) {
            super(cls, i11);
        }

        @Override // org.bouncycastle.asn1.k0
        ASN1Primitive d(l1 l1Var) {
            return k.x(l1Var.x());
        }
    }

    k(byte[] bArr) {
        if (bArr.length < 4) {
            throw new IllegalArgumentException("GeneralizedTime string too short");
        }
        this.f58580a = bArr;
        if (!F(0) || !F(1) || !F(2) || !F(3)) {
            throw new IllegalArgumentException("illegal characters in GeneralizedTime string");
        }
    }

    private boolean F(int i11) {
        byte b11;
        byte[] bArr = this.f58580a;
        return bArr.length > i11 && (b11 = bArr[i11]) >= 48 && b11 <= 57;
    }

    private String G(String str) {
        String str2;
        StringBuilder sb2;
        char cCharAt;
        String strSubstring = str.substring(14);
        int i11 = 1;
        while (i11 < strSubstring.length() && '0' <= (cCharAt = strSubstring.charAt(i11)) && cCharAt <= '9') {
            i11++;
        }
        int i12 = i11 - 1;
        if (i12 > 3) {
            str2 = strSubstring.substring(0, 4) + strSubstring.substring(i11);
            sb2 = new StringBuilder();
        } else if (i12 == 1) {
            str2 = strSubstring.substring(0, i11) + "00" + strSubstring.substring(i11);
            sb2 = new StringBuilder();
        } else {
            if (i12 != 2) {
                return str;
            }
            str2 = strSubstring.substring(0, i11) + com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2 + strSubstring.substring(i11);
            sb2 = new StringBuilder();
        }
        sb2.append(str.substring(0, 14));
        sb2.append(str2);
        return sb2.toString();
    }

    private SimpleDateFormat t() {
        SimpleDateFormat simpleDateFormat = B() ? new SimpleDateFormat("yyyyMMddHHmmss.SSSz") : D() ? new SimpleDateFormat("yyyyMMddHHmmssz") : C() ? new SimpleDateFormat("yyyyMMddHHmmz") : new SimpleDateFormat("yyyyMMddHHz");
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        return simpleDateFormat;
    }

    private String v(String str) {
        String str2;
        TimeZone timeZone = TimeZone.getDefault();
        int rawOffset = timeZone.getRawOffset();
        if (rawOffset < 0) {
            rawOffset = -rawOffset;
            str2 = "-";
        } else {
            str2 = "+";
        }
        int i11 = rawOffset / Constants.ONE_HOUR;
        int i12 = (rawOffset - (Constants.ONE_HOUR * i11)) / 60000;
        try {
            if (timeZone.useDaylightTime()) {
                if (B()) {
                    str = G(str);
                }
                if (timeZone.inDaylightTime(t().parse(str + "GMT" + str2 + w(i11) + ":" + w(i12)))) {
                    i11 += str2.equals("+") ? 1 : -1;
                }
            }
        } catch (ParseException unused) {
        }
        return "GMT" + str2 + w(i11) + ":" + w(i12);
    }

    private String w(int i11) {
        if (i11 >= 10) {
            return Integer.toString(i11);
        }
        return com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2 + i11;
    }

    static k x(byte[] bArr) {
        return new k(bArr);
    }

    public static k y(Object obj) {
        if (obj == null || (obj instanceof k)) {
            return (k) obj;
        }
        if (obj instanceof f) {
            ASN1Primitive aSN1PrimitiveD = ((f) obj).d();
            if (aSN1PrimitiveD instanceof k) {
                return (k) aSN1PrimitiveD;
            }
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (k) f58579b.b((byte[]) obj);
        } catch (Exception e11) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e11.toString());
        }
    }

    public String A() {
        String strB = ti0.j.b(this.f58580a);
        if (strB.charAt(strB.length() - 1) == 'Z') {
            return strB.substring(0, strB.length() - 1) + "GMT+00:00";
        }
        int length = strB.length();
        char cCharAt = strB.charAt(length - 6);
        if ((cCharAt == '-' || cCharAt == '+') && strB.indexOf("GMT") == length - 9) {
            return strB;
        }
        int length2 = strB.length();
        int i11 = length2 - 5;
        char cCharAt2 = strB.charAt(i11);
        if (cCharAt2 == '-' || cCharAt2 == '+') {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strB.substring(0, i11));
            sb2.append("GMT");
            int i12 = length2 - 2;
            sb2.append(strB.substring(i11, i12));
            sb2.append(":");
            sb2.append(strB.substring(i12));
            return sb2.toString();
        }
        int length3 = strB.length() - 3;
        char cCharAt3 = strB.charAt(length3);
        if (cCharAt3 != '-' && cCharAt3 != '+') {
            return strB + v(strB);
        }
        return strB.substring(0, length3) + "GMT" + strB.substring(length3) + ":00";
    }

    protected boolean B() {
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f58580a;
            if (i11 == bArr.length) {
                return false;
            }
            if (bArr[i11] == 46 && i11 == 14) {
                return true;
            }
            i11++;
        }
    }

    protected boolean C() {
        return F(10) && F(11);
    }

    protected boolean D() {
        return F(12) && F(13);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean h(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive instanceof k) {
            return ti0.a.c(this.f58580a, ((k) aSN1Primitive).f58580a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.r
    public int hashCode() {
        return ti0.a.r(this.f58580a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void i(w wVar, boolean z11) throws IOException {
        wVar.o(z11, 24, this.f58580a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    final boolean j() {
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int n(boolean z11) {
        return w.g(z11, this.f58580a.length);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive q() {
        return new g1(this.f58580a);
    }
}
