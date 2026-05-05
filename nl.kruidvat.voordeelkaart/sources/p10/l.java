package p10;

import com.adyen.checkout.components.core.Address;
import java.io.IOException;

/* JADX INFO: compiled from: JsonUtf8Writer.java */
/* JADX INFO: loaded from: classes5.dex */
final class l extends n {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String[] f59284m = new String[128];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final jf0.f f59285j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f59286k = ":";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f59287l;

    static {
        for (int i11 = 0; i11 <= 31; i11++) {
            f59284m[i11] = String.format("\\u%04x", Integer.valueOf(i11));
        }
        String[] strArr = f59284m;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    l(jf0.f fVar) {
        if (fVar == null) {
            throw new NullPointerException("sink == null");
        }
        this.f59285j = fVar;
        S(6);
    }

    private n A0(int i11, int i12, char c11) throws IOException {
        int i13 = this.f59289a;
        int i14 = this.f59297i;
        if (i13 == i14) {
            int[] iArr = this.f59290b;
            if (iArr[i13 - 1] == i11 || iArr[i13 - 1] == i12) {
                this.f59297i = ~i14;
                return this;
            }
        }
        p0();
        g();
        S(i11);
        this.f59292d[this.f59289a - 1] = 0;
        this.f59285j.writeByte(c11);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static void C0(jf0.f r7, java.lang.String r8) throws java.io.IOException {
        /*
            java.lang.String[] r0 = p10.l.f59284m
            r1 = 34
            r7.writeByte(r1)
            int r2 = r8.length()
            r3 = 0
            r4 = r3
        Ld:
            if (r3 >= r2) goto L36
            char r5 = r8.charAt(r3)
            r6 = 128(0x80, float:1.8E-43)
            if (r5 >= r6) goto L1c
            r5 = r0[r5]
            if (r5 != 0) goto L29
            goto L33
        L1c:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L23
            java.lang.String r5 = "\\u2028"
            goto L29
        L23:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L33
            java.lang.String r5 = "\\u2029"
        L29:
            if (r4 >= r3) goto L2e
            r7.l0(r8, r4, r3)
        L2e:
            r7.f0(r5)
            int r4 = r3 + 1
        L33:
            int r3 = r3 + 1
            goto Ld
        L36:
            if (r4 >= r2) goto L3b
            r7.l0(r8, r4, r2)
        L3b:
            r7.writeByte(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p10.l.C0(jf0.f, java.lang.String):void");
    }

    private void D0() throws IOException {
        if (this.f59287l != null) {
            o0();
            C0(this.f59285j, this.f59287l);
            this.f59287l = null;
        }
    }

    private void o0() throws IOException {
        int iE = E();
        if (iE == 5) {
            this.f59285j.writeByte(44);
        } else if (iE != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        v0();
        a0(4);
    }

    private void p0() throws IOException {
        int iE = E();
        int i11 = 2;
        if (iE == 1) {
            v0();
        } else if (iE == 2) {
            this.f59285j.writeByte(44);
            v0();
        } else if (iE == 4) {
            this.f59285j.f0(this.f59286k);
            i11 = 5;
        } else {
            if (iE == 9) {
                throw new IllegalStateException("Sink from valueSink() was not closed");
            }
            i11 = 7;
            if (iE != 6) {
                if (iE != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f59294f) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
        }
        a0(i11);
    }

    private n r0(int i11, int i12, char c11) throws IOException {
        int iE = E();
        if (iE != i12 && iE != i11) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f59287l != null) {
            throw new IllegalStateException("Dangling name: " + this.f59287l);
        }
        int i13 = this.f59289a;
        int i14 = this.f59297i;
        if (i13 == (~i14)) {
            this.f59297i = ~i14;
            return this;
        }
        int i15 = i13 - 1;
        this.f59289a = i15;
        this.f59291c[i15] = null;
        int[] iArr = this.f59292d;
        int i16 = i13 - 2;
        iArr[i16] = iArr[i16] + 1;
        if (iE == i12) {
            v0();
        }
        this.f59285j.writeByte(c11);
        return this;
    }

    private void v0() throws IOException {
        if (this.f59293e == null) {
            return;
        }
        this.f59285j.writeByte(10);
        int i11 = this.f59289a;
        for (int i12 = 1; i12 < i11; i12++) {
            this.f59285j.f0(this.f59293e);
        }
    }

    @Override // p10.n
    public n b0(double d11) throws IOException {
        if (!this.f59294f && (Double.isNaN(d11) || Double.isInfinite(d11))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d11);
        }
        if (this.f59296h) {
            this.f59296h = false;
            return u(Double.toString(d11));
        }
        D0();
        p0();
        this.f59285j.f0(Double.toString(d11));
        int[] iArr = this.f59292d;
        int i11 = this.f59289a - 1;
        iArr[i11] = iArr[i11] + 1;
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f59285j.close();
        int i11 = this.f59289a;
        if (i11 > 1 || (i11 == 1 && this.f59290b[i11 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f59289a = 0;
    }

    @Override // p10.n
    public n d0(long j11) throws IOException {
        if (this.f59296h) {
            this.f59296h = false;
            return u(Long.toString(j11));
        }
        D0();
        p0();
        this.f59285j.f0(Long.toString(j11));
        int[] iArr = this.f59292d;
        int i11 = this.f59289a - 1;
        iArr[i11] = iArr[i11] + 1;
        return this;
    }

    @Override // p10.n
    public n e() throws IOException {
        if (!this.f59296h) {
            D0();
            return A0(1, 2, '[');
        }
        throw new IllegalStateException("Array cannot be used as a map key in JSON at path " + getPath());
    }

    @Override // p10.n
    public n f() throws IOException {
        if (!this.f59296h) {
            D0();
            return A0(3, 5, '{');
        }
        throw new IllegalStateException("Object cannot be used as a map key in JSON at path " + getPath());
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this.f59289a == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f59285j.flush();
    }

    @Override // p10.n
    public n h0(Number number) throws IOException {
        if (number == null) {
            return z();
        }
        String string = number.toString();
        if (!this.f59294f && (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
        }
        if (this.f59296h) {
            this.f59296h = false;
            return u(string);
        }
        D0();
        p0();
        this.f59285j.f0(string);
        int[] iArr = this.f59292d;
        int i11 = this.f59289a - 1;
        iArr[i11] = iArr[i11] + 1;
        return this;
    }

    @Override // p10.n
    public n i0(String str) throws IOException {
        if (str == null) {
            return z();
        }
        if (this.f59296h) {
            this.f59296h = false;
            return u(str);
        }
        D0();
        p0();
        C0(this.f59285j, str);
        int[] iArr = this.f59292d;
        int i11 = this.f59289a - 1;
        iArr[i11] = iArr[i11] + 1;
        return this;
    }

    @Override // p10.n
    public n k() throws IOException {
        return r0(1, 2, ']');
    }

    @Override // p10.n
    public n n0(boolean z11) throws IOException {
        if (this.f59296h) {
            throw new IllegalStateException("Boolean cannot be used as a map key in JSON at path " + getPath());
        }
        D0();
        p0();
        this.f59285j.f0(z11 ? "true" : "false");
        int[] iArr = this.f59292d;
        int i11 = this.f59289a - 1;
        iArr[i11] = iArr[i11] + 1;
        return this;
    }

    @Override // p10.n
    public n s() throws IOException {
        this.f59296h = false;
        return r0(3, 5, '}');
    }

    @Override // p10.n
    public n u(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.f59289a == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        int iE = E();
        if ((iE != 3 && iE != 5) || this.f59287l != null || this.f59296h) {
            throw new IllegalStateException("Nesting problem.");
        }
        this.f59287l = str;
        this.f59291c[this.f59289a - 1] = str;
        return this;
    }

    @Override // p10.n
    public n z() throws IOException {
        if (this.f59296h) {
            throw new IllegalStateException("null cannot be used as a map key in JSON at path " + getPath());
        }
        if (this.f59287l != null) {
            if (!this.f59295g) {
                this.f59287l = null;
                return this;
            }
            D0();
        }
        p0();
        this.f59285j.f0(Address.ADDRESS_NULL_PLACEHOLDER);
        int[] iArr = this.f59292d;
        int i11 = this.f59289a - 1;
        iArr[i11] = iArr[i11] + 1;
        return this;
    }
}
