package com.google.common.io;

import ct.o;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseEncoding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final BaseEncoding f18663a = new c("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final BaseEncoding f18664b = new c("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final BaseEncoding f18665c = new d("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final BaseEncoding f18666d = new d("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final BaseEncoding f18667e = new b("base16()", "0123456789ABCDEF");

    public static final class DecodingException extends IOException {
        DecodingException(String str) {
            super(str);
        }
    }

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f18668a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final char[] f18669b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f18670c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f18671d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f18672e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f18673f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final byte[] f18674g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean[] f18675h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f18676i;

        a(String str, char[] cArr) {
            this(str, cArr, b(cArr), false);
        }

        private static byte[] b(char[] cArr) {
            byte[] bArr = new byte[128];
            Arrays.fill(bArr, (byte) -1);
            for (int i11 = 0; i11 < cArr.length; i11++) {
                char c11 = cArr[i11];
                boolean z11 = true;
                o.f(c11 < 128, "Non-ASCII character: %s", c11);
                if (bArr[c11] != -1) {
                    z11 = false;
                }
                o.f(z11, "Duplicate character: %s", c11);
                bArr[c11] = (byte) i11;
            }
            return bArr;
        }

        int c(char c11) throws DecodingException {
            if (c11 > 127) {
                throw new DecodingException("Unrecognized character: 0x" + Integer.toHexString(c11));
            }
            byte b11 = this.f18674g[c11];
            if (b11 != -1) {
                return b11;
            }
            if (c11 <= ' ' || c11 == 127) {
                throw new DecodingException("Unrecognized character: 0x" + Integer.toHexString(c11));
            }
            throw new DecodingException("Unrecognized character: " + c11);
        }

        char d(int i11) {
            return this.f18669b[i11];
        }

        boolean e(int i11) {
            return this.f18675h[i11 % this.f18672e];
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f18676i == aVar.f18676i && Arrays.equals(this.f18669b, aVar.f18669b)) {
                    return true;
                }
            }
            return false;
        }

        public boolean f(char c11) {
            byte[] bArr = this.f18674g;
            return c11 < bArr.length && bArr[c11] != -1;
        }

        public int hashCode() {
            return Arrays.hashCode(this.f18669b) + (this.f18676i ? 1231 : 1237);
        }

        public String toString() {
            return this.f18668a;
        }

        private a(String str, char[] cArr, byte[] bArr, boolean z11) {
            this.f18668a = (String) o.n(str);
            this.f18669b = (char[]) o.n(cArr);
            try {
                int iD = ft.c.d(cArr.length, RoundingMode.UNNECESSARY);
                this.f18671d = iD;
                int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iD);
                int i11 = 1 << (3 - iNumberOfTrailingZeros);
                this.f18672e = i11;
                this.f18673f = iD >> iNumberOfTrailingZeros;
                this.f18670c = cArr.length - 1;
                this.f18674g = bArr;
                boolean[] zArr = new boolean[i11];
                for (int i12 = 0; i12 < this.f18673f; i12++) {
                    zArr[ft.c.a(i12 * 8, this.f18671d, RoundingMode.CEILING)] = true;
                }
                this.f18675h = zArr;
                this.f18676i = z11;
            } catch (ArithmeticException e11) {
                throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e11);
            }
        }
    }

    private static final class b extends d {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final char[] f18677h;

        b(String str, String str2) {
            this(new a(str, str2.toCharArray()));
        }

        @Override // com.google.common.io.BaseEncoding.d, com.google.common.io.BaseEncoding
        int d(byte[] bArr, CharSequence charSequence) throws DecodingException {
            o.n(bArr);
            if (charSequence.length() % 2 == 1) {
                throw new DecodingException("Invalid input length " + charSequence.length());
            }
            int i11 = 0;
            int i12 = 0;
            while (i11 < charSequence.length()) {
                bArr[i12] = (byte) ((this.f18678f.c(charSequence.charAt(i11)) << 4) | this.f18678f.c(charSequence.charAt(i11 + 1)));
                i11 += 2;
                i12++;
            }
            return i12;
        }

        @Override // com.google.common.io.BaseEncoding.d, com.google.common.io.BaseEncoding
        void g(Appendable appendable, byte[] bArr, int i11, int i12) throws IOException {
            o.n(appendable);
            o.s(i11, i11 + i12, bArr.length);
            for (int i13 = 0; i13 < i12; i13++) {
                int i14 = bArr[i11 + i13] & 255;
                appendable.append(this.f18677h[i14]);
                appendable.append(this.f18677h[i14 | 256]);
            }
        }

        @Override // com.google.common.io.BaseEncoding.d
        BaseEncoding n(a aVar, Character ch2) {
            return new b(aVar);
        }

        private b(a aVar) {
            super(aVar, null);
            this.f18677h = new char[512];
            o.d(aVar.f18669b.length == 16);
            for (int i11 = 0; i11 < 256; i11++) {
                this.f18677h[i11] = aVar.d(i11 >>> 4);
                this.f18677h[i11 | 256] = aVar.d(i11 & 15);
            }
        }
    }

    private static final class c extends d {
        c(String str, String str2, Character ch2) {
            this(new a(str, str2.toCharArray()), ch2);
        }

        @Override // com.google.common.io.BaseEncoding.d, com.google.common.io.BaseEncoding
        int d(byte[] bArr, CharSequence charSequence) throws DecodingException {
            o.n(bArr);
            CharSequence charSequenceL = l(charSequence);
            if (!this.f18678f.e(charSequenceL.length())) {
                throw new DecodingException("Invalid input length " + charSequenceL.length());
            }
            int i11 = 0;
            int i12 = 0;
            while (i11 < charSequenceL.length()) {
                int i13 = i11 + 2;
                int iC = (this.f18678f.c(charSequenceL.charAt(i11)) << 18) | (this.f18678f.c(charSequenceL.charAt(i11 + 1)) << 12);
                int i14 = i12 + 1;
                bArr[i12] = (byte) (iC >>> 16);
                if (i13 < charSequenceL.length()) {
                    int i15 = i11 + 3;
                    int iC2 = iC | (this.f18678f.c(charSequenceL.charAt(i13)) << 6);
                    int i16 = i12 + 2;
                    bArr[i14] = (byte) ((iC2 >>> 8) & 255);
                    if (i15 < charSequenceL.length()) {
                        i11 += 4;
                        i12 += 3;
                        bArr[i16] = (byte) ((iC2 | this.f18678f.c(charSequenceL.charAt(i15))) & 255);
                    } else {
                        i12 = i16;
                        i11 = i15;
                    }
                } else {
                    i12 = i14;
                    i11 = i13;
                }
            }
            return i12;
        }

        @Override // com.google.common.io.BaseEncoding.d, com.google.common.io.BaseEncoding
        void g(Appendable appendable, byte[] bArr, int i11, int i12) throws IOException {
            o.n(appendable);
            int i13 = i11 + i12;
            o.s(i11, i13, bArr.length);
            while (i12 >= 3) {
                int i14 = i11 + 2;
                int i15 = ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11] & 255) << 16);
                i11 += 3;
                int i16 = i15 | (bArr[i14] & 255);
                appendable.append(this.f18678f.d(i16 >>> 18));
                appendable.append(this.f18678f.d((i16 >>> 12) & 63));
                appendable.append(this.f18678f.d((i16 >>> 6) & 63));
                appendable.append(this.f18678f.d(i16 & 63));
                i12 -= 3;
            }
            if (i11 < i13) {
                m(appendable, bArr, i11, i13 - i11);
            }
        }

        @Override // com.google.common.io.BaseEncoding.d
        BaseEncoding n(a aVar, Character ch2) {
            return new c(aVar, ch2);
        }

        private c(a aVar, Character ch2) {
            super(aVar, ch2);
            o.d(aVar.f18669b.length == 64);
        }
    }

    private static class d extends BaseEncoding {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final a f18678f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final Character f18679g;

        d(String str, String str2, Character ch2) {
            this(new a(str, str2.toCharArray()), ch2);
        }

        @Override // com.google.common.io.BaseEncoding
        int d(byte[] bArr, CharSequence charSequence) throws DecodingException {
            a aVar;
            o.n(bArr);
            CharSequence charSequenceL = l(charSequence);
            if (!this.f18678f.e(charSequenceL.length())) {
                throw new DecodingException("Invalid input length " + charSequenceL.length());
            }
            int i11 = 0;
            int i12 = 0;
            while (i11 < charSequenceL.length()) {
                long jC = 0;
                int i13 = 0;
                int i14 = 0;
                while (true) {
                    aVar = this.f18678f;
                    if (i13 >= aVar.f18672e) {
                        break;
                    }
                    jC <<= aVar.f18671d;
                    if (i11 + i13 < charSequenceL.length()) {
                        jC |= (long) this.f18678f.c(charSequenceL.charAt(i14 + i11));
                        i14++;
                    }
                    i13++;
                }
                int i15 = aVar.f18673f;
                int i16 = (i15 * 8) - (i14 * aVar.f18671d);
                int i17 = (i15 - 1) * 8;
                while (i17 >= i16) {
                    bArr[i12] = (byte) ((jC >>> i17) & 255);
                    i17 -= 8;
                    i12++;
                }
                i11 += this.f18678f.f18672e;
            }
            return i12;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                d dVar = (d) obj;
                if (this.f18678f.equals(dVar.f18678f) && Objects.equals(this.f18679g, dVar.f18679g)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.io.BaseEncoding
        void g(Appendable appendable, byte[] bArr, int i11, int i12) throws IOException {
            o.n(appendable);
            o.s(i11, i11 + i12, bArr.length);
            int i13 = 0;
            while (i13 < i12) {
                m(appendable, bArr, i11 + i13, Math.min(this.f18678f.f18673f, i12 - i13));
                i13 += this.f18678f.f18673f;
            }
        }

        public int hashCode() {
            return this.f18678f.hashCode() ^ Objects.hashCode(this.f18679g);
        }

        @Override // com.google.common.io.BaseEncoding
        int i(int i11) {
            return (int) (((((long) this.f18678f.f18671d) * ((long) i11)) + 7) / 8);
        }

        @Override // com.google.common.io.BaseEncoding
        int j(int i11) {
            a aVar = this.f18678f;
            return aVar.f18672e * ft.c.a(i11, aVar.f18673f, RoundingMode.CEILING);
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding k() {
            return this.f18679g == null ? this : n(this.f18678f, null);
        }

        @Override // com.google.common.io.BaseEncoding
        CharSequence l(CharSequence charSequence) {
            o.n(charSequence);
            Character ch2 = this.f18679g;
            if (ch2 == null) {
                return charSequence;
            }
            char cCharValue = ch2.charValue();
            int length = charSequence.length() - 1;
            while (length >= 0 && charSequence.charAt(length) == cCharValue) {
                length--;
            }
            return charSequence.subSequence(0, length + 1);
        }

        void m(Appendable appendable, byte[] bArr, int i11, int i12) throws IOException {
            o.n(appendable);
            o.s(i11, i11 + i12, bArr.length);
            int i13 = 0;
            o.d(i12 <= this.f18678f.f18673f);
            long j11 = 0;
            for (int i14 = 0; i14 < i12; i14++) {
                j11 = (j11 | ((long) (bArr[i11 + i14] & 255))) << 8;
            }
            int i15 = ((i12 + 1) * 8) - this.f18678f.f18671d;
            while (i13 < i12 * 8) {
                a aVar = this.f18678f;
                appendable.append(aVar.d(((int) (j11 >>> (i15 - i13))) & aVar.f18670c));
                i13 += this.f18678f.f18671d;
            }
            if (this.f18679g != null) {
                while (i13 < this.f18678f.f18673f * 8) {
                    appendable.append(this.f18679g.charValue());
                    i13 += this.f18678f.f18671d;
                }
            }
        }

        BaseEncoding n(a aVar, Character ch2) {
            return new d(aVar, ch2);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("BaseEncoding.");
            sb2.append(this.f18678f);
            if (8 % this.f18678f.f18671d != 0) {
                if (this.f18679g == null) {
                    sb2.append(".omitPadding()");
                } else {
                    sb2.append(".withPadChar('");
                    sb2.append(this.f18679g);
                    sb2.append("')");
                }
            }
            return sb2.toString();
        }

        d(a aVar, Character ch2) {
            this.f18678f = (a) o.n(aVar);
            o.j(ch2 == null || !aVar.f(ch2.charValue()), "Padding character %s was already in alphabet", ch2);
            this.f18679g = ch2;
        }
    }

    BaseEncoding() {
    }

    public static BaseEncoding a() {
        return f18663a;
    }

    private static byte[] h(byte[] bArr, int i11) {
        if (i11 == bArr.length) {
            return bArr;
        }
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, 0, bArr2, 0, i11);
        return bArr2;
    }

    public final byte[] b(CharSequence charSequence) {
        try {
            return c(charSequence);
        } catch (DecodingException e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    final byte[] c(CharSequence charSequence) throws DecodingException {
        CharSequence charSequenceL = l(charSequence);
        byte[] bArr = new byte[i(charSequenceL.length())];
        return h(bArr, d(bArr, charSequenceL));
    }

    abstract int d(byte[] bArr, CharSequence charSequence) throws DecodingException;

    public String e(byte[] bArr) {
        return f(bArr, 0, bArr.length);
    }

    public final String f(byte[] bArr, int i11, int i12) {
        o.s(i11, i11 + i12, bArr.length);
        StringBuilder sb2 = new StringBuilder(j(i12));
        try {
            g(sb2, bArr, i11, i12);
            return sb2.toString();
        } catch (IOException e11) {
            throw new AssertionError(e11);
        }
    }

    abstract void g(Appendable appendable, byte[] bArr, int i11, int i12) throws IOException;

    abstract int i(int i11);

    abstract int j(int i11);

    public abstract BaseEncoding k();

    abstract CharSequence l(CharSequence charSequence);
}
