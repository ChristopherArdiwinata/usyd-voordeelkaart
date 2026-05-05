package com.fasterxml.jackson.core;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: Base64Variant.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient int[] f14782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient char[] f14783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient byte[] f14784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f14785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final char f14786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f14787f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f14788g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final EnumC0241a f14789h;

    /* JADX INFO: renamed from: com.fasterxml.jackson.core.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Base64Variant.java */
    public enum EnumC0241a {
        PADDING_FORBIDDEN,
        PADDING_REQUIRED,
        PADDING_ALLOWED
    }

    public a(String str, String str2, boolean z11, char c11, int i11) {
        int[] iArr = new int[128];
        this.f14782a = iArr;
        char[] cArr = new char[64];
        this.f14783b = cArr;
        this.f14784c = new byte[64];
        this.f14785d = str;
        this.f14788g = z11;
        this.f14786e = c11;
        this.f14787f = i11;
        int length = str2.length();
        if (length != 64) {
            throw new IllegalArgumentException("Base64Alphabet length must be exactly 64 (was " + length + ")");
        }
        str2.getChars(0, length, cArr, 0);
        Arrays.fill(iArr, -1);
        for (int i12 = 0; i12 < length; i12++) {
            char c12 = this.f14783b[i12];
            this.f14784c[i12] = (byte) c12;
            this.f14782a[c12] = i12;
        }
        if (z11) {
            this.f14782a[c11] = -2;
        }
        this.f14789h = z11 ? EnumC0241a.PADDING_REQUIRED : EnumC0241a.PADDING_FORBIDDEN;
    }

    protected void a() throws IllegalArgumentException {
        throw new IllegalArgumentException(q());
    }

    protected void b() throws IllegalArgumentException {
        throw new IllegalArgumentException(s());
    }

    protected void c(char c11, int i11, String str) throws IllegalArgumentException {
        String str2;
        if (c11 <= ' ') {
            str2 = "Illegal white space character (code 0x" + Integer.toHexString(c11) + ") as character #" + (i11 + 1) + " of 4-char base64 unit: can only used between units";
        } else if (u(c11)) {
            str2 = "Unexpected padding character ('" + p() + "') as character #" + (i11 + 1) + " of 4-char base64 unit: padding only legal as 3rd or 4th character";
        } else if (!Character.isDefined(c11) || Character.isISOControl(c11)) {
            str2 = "Illegal character (code 0x" + Integer.toHexString(c11) + ") in base64 content";
        } else {
            str2 = "Illegal character '" + c11 + "' (code 0x" + Integer.toHexString(c11) + ") in base64 content";
        }
        if (str != null) {
            str2 = str2 + ": " + str;
        }
        throw new IllegalArgumentException(str2);
    }

    public boolean d() {
        return this.f14789h != EnumC0241a.PADDING_FORBIDDEN;
    }

    public void e(String str, qo.c cVar) throws IllegalArgumentException {
        int length = str.length();
        int i11 = 0;
        while (i11 < length) {
            int i12 = i11 + 1;
            char cCharAt = str.charAt(i11);
            if (cCharAt > ' ') {
                int iG = g(cCharAt);
                if (iG < 0) {
                    c(cCharAt, 0, null);
                }
                if (i12 >= length) {
                    a();
                }
                int i13 = i11 + 2;
                char cCharAt2 = str.charAt(i12);
                int iG2 = g(cCharAt2);
                if (iG2 < 0) {
                    c(cCharAt2, 1, null);
                }
                int i14 = (iG << 6) | iG2;
                if (i13 >= length) {
                    if (!r()) {
                        cVar.f(i14 >> 4);
                        return;
                    }
                    a();
                }
                int i15 = i11 + 3;
                char cCharAt3 = str.charAt(i13);
                int iG3 = g(cCharAt3);
                if (iG3 < 0) {
                    if (iG3 != -2) {
                        c(cCharAt3, 2, null);
                    }
                    if (!d()) {
                        b();
                    }
                    if (i15 >= length) {
                        a();
                    }
                    i11 += 4;
                    char cCharAt4 = str.charAt(i15);
                    if (!u(cCharAt4)) {
                        c(cCharAt4, 3, "expected padding character '" + p() + "'");
                    }
                    cVar.f(i14 >> 4);
                } else {
                    int i16 = (i14 << 6) | iG3;
                    if (i15 >= length) {
                        if (!r()) {
                            cVar.k(i16 >> 2);
                            return;
                        }
                        a();
                    }
                    i11 += 4;
                    char cCharAt5 = str.charAt(i15);
                    int iG4 = g(cCharAt5);
                    if (iG4 < 0) {
                        if (iG4 != -2) {
                            c(cCharAt5, 3, null);
                        }
                        if (!d()) {
                            b();
                        }
                        cVar.k(i16 >> 2);
                    } else {
                        cVar.g((i16 << 6) | iG4);
                    }
                }
            } else {
                i11 = i12;
            }
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == a.class) {
            a aVar = (a) obj;
            if (aVar.f14786e == this.f14786e && aVar.f14787f == this.f14787f && aVar.f14788g == this.f14788g && aVar.f14789h == this.f14789h && this.f14785d.equals(aVar.f14785d)) {
                return true;
            }
        }
        return false;
    }

    public byte[] f(String str) throws IllegalArgumentException {
        qo.c cVar = new qo.c();
        e(str, cVar);
        return cVar.s();
    }

    public int g(char c11) {
        if (c11 <= 127) {
            return this.f14782a[c11];
        }
        return -1;
    }

    public String h(byte[] bArr) {
        return i(bArr, false);
    }

    public int hashCode() {
        return this.f14785d.hashCode();
    }

    public String i(byte[] bArr, boolean z11) {
        int length = bArr.length;
        StringBuilder sb2 = new StringBuilder((length >> 2) + length + (length >> 3));
        if (z11) {
            sb2.append('\"');
        }
        int iN = n() >> 2;
        int i11 = length - 3;
        int i12 = 0;
        while (i12 <= i11) {
            int i13 = i12 + 2;
            int i14 = ((bArr[i12 + 1] & 255) | (bArr[i12] << 8)) << 8;
            i12 += 3;
            k(sb2, i14 | (bArr[i13] & 255));
            iN--;
            if (iN <= 0) {
                sb2.append('\\');
                sb2.append('n');
                iN = n() >> 2;
            }
        }
        int i15 = length - i12;
        if (i15 > 0) {
            int i16 = i12 + 1;
            int i17 = bArr[i12] << 16;
            if (i15 == 2) {
                i17 |= (bArr[i16] & 255) << 8;
            }
            m(sb2, i17, i15);
        }
        if (z11) {
            sb2.append('\"');
        }
        return sb2.toString();
    }

    public int j(int i11, char[] cArr, int i12) {
        char[] cArr2 = this.f14783b;
        cArr[i12] = cArr2[(i11 >> 18) & 63];
        cArr[i12 + 1] = cArr2[(i11 >> 12) & 63];
        int i13 = i12 + 3;
        cArr[i12 + 2] = cArr2[(i11 >> 6) & 63];
        int i14 = i12 + 4;
        cArr[i13] = cArr2[i11 & 63];
        return i14;
    }

    public void k(StringBuilder sb2, int i11) {
        sb2.append(this.f14783b[(i11 >> 18) & 63]);
        sb2.append(this.f14783b[(i11 >> 12) & 63]);
        sb2.append(this.f14783b[(i11 >> 6) & 63]);
        sb2.append(this.f14783b[i11 & 63]);
    }

    public int l(int i11, int i12, char[] cArr, int i13) {
        char[] cArr2 = this.f14783b;
        cArr[i13] = cArr2[(i11 >> 18) & 63];
        int i14 = i13 + 2;
        cArr[i13 + 1] = cArr2[(i11 >> 12) & 63];
        if (t()) {
            int i15 = i13 + 3;
            cArr[i14] = i12 == 2 ? this.f14783b[(i11 >> 6) & 63] : this.f14786e;
            int i16 = i13 + 4;
            cArr[i15] = this.f14786e;
            return i16;
        }
        if (i12 != 2) {
            return i14;
        }
        int i17 = i13 + 3;
        cArr[i14] = this.f14783b[(i11 >> 6) & 63];
        return i17;
    }

    public void m(StringBuilder sb2, int i11, int i12) {
        sb2.append(this.f14783b[(i11 >> 18) & 63]);
        sb2.append(this.f14783b[(i11 >> 12) & 63]);
        if (t()) {
            sb2.append(i12 == 2 ? this.f14783b[(i11 >> 6) & 63] : this.f14786e);
            sb2.append(this.f14786e);
        } else if (i12 == 2) {
            sb2.append(this.f14783b[(i11 >> 6) & 63]);
        }
    }

    public int n() {
        return this.f14787f;
    }

    public String o() {
        return this.f14785d;
    }

    public char p() {
        return this.f14786e;
    }

    public String q() {
        return String.format("Unexpected end of base64-encoded String: base64 variant '%s' expects padding (one or more '%c' characters) at the end. This Base64Variant might have been incorrectly configured", o(), Character.valueOf(p()));
    }

    public boolean r() {
        return this.f14789h == EnumC0241a.PADDING_REQUIRED;
    }

    protected String s() {
        return String.format("Unexpected end of base64-encoded String: base64 variant '%s' expects no padding at the end while decoding. This Base64Variant might have been incorrectly configured", o());
    }

    public boolean t() {
        return this.f14788g;
    }

    public String toString() {
        return this.f14785d;
    }

    public boolean u(char c11) {
        return c11 == this.f14786e;
    }

    public boolean v(int i11) {
        return i11 == this.f14786e;
    }

    public a(a aVar, String str, int i11) {
        this(aVar, str, aVar.f14788g, aVar.f14786e, i11);
    }

    public a(a aVar, String str, boolean z11, char c11, int i11) {
        this(aVar, str, z11, c11, aVar.f14789h, i11);
    }

    private a(a aVar, String str, boolean z11, char c11, EnumC0241a enumC0241a, int i11) {
        int[] iArr = new int[128];
        this.f14782a = iArr;
        char[] cArr = new char[64];
        this.f14783b = cArr;
        byte[] bArr = new byte[64];
        this.f14784c = bArr;
        this.f14785d = str;
        byte[] bArr2 = aVar.f14784c;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        char[] cArr2 = aVar.f14783b;
        System.arraycopy(cArr2, 0, cArr, 0, cArr2.length);
        int[] iArr2 = aVar.f14782a;
        System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
        this.f14788g = z11;
        this.f14786e = c11;
        this.f14787f = i11;
        this.f14789h = enumC0241a;
    }
}
