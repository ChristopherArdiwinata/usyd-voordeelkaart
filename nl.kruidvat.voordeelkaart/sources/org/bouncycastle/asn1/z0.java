package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
class z0 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b0 f58651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f58652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f58653c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f58654d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f58655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private InputStream f58656f;

    z0(b0 b0Var, boolean z11) {
        this.f58651a = b0Var;
        this.f58652b = z11;
    }

    private c e() throws IOException {
        f fVarG = this.f58651a.g();
        if (fVarG == null) {
            if (!this.f58652b || this.f58654d == 0) {
                return null;
            }
            throw new IOException("expected octet-aligned bitstring, but found padBits: " + this.f58654d);
        }
        if (fVarG instanceof c) {
            if (this.f58654d == 0) {
                return (c) fVarG;
            }
            throw new IOException("only the last nested bitstring can have padding");
        }
        throw new IOException("unknown object encountered: " + fVarG.getClass());
    }

    int f() {
        return this.f58654d;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f58656f == null) {
            if (!this.f58653c) {
                return -1;
            }
            c cVarE = e();
            this.f58655e = cVarE;
            if (cVarE == null) {
                return -1;
            }
            this.f58653c = false;
            this.f58656f = cVarE.f();
        }
        while (true) {
            int i11 = this.f58656f.read();
            if (i11 >= 0) {
                return i11;
            }
            this.f58654d = this.f58655e.b();
            c cVarE2 = e();
            this.f58655e = cVarE2;
            if (cVarE2 == null) {
                this.f58656f = null;
                return -1;
            }
            this.f58656f = cVarE2.f();
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = 0;
        if (this.f58656f == null) {
            if (!this.f58653c) {
                return -1;
            }
            c cVarE = e();
            this.f58655e = cVarE;
            if (cVarE == null) {
                return -1;
            }
            this.f58653c = false;
            this.f58656f = cVarE.f();
        }
        while (true) {
            int i14 = this.f58656f.read(bArr, i11 + i13, i12 - i13);
            if (i14 >= 0) {
                i13 += i14;
                if (i13 == i12) {
                    return i13;
                }
            } else {
                this.f58654d = this.f58655e.b();
                c cVarE2 = e();
                this.f58655e = cVarE2;
                if (cVarE2 == null) {
                    this.f58656f = null;
                    if (i13 < 1) {
                        return -1;
                    }
                    return i13;
                }
                this.f58656f = cVarE2.f();
            }
        }
    }
}
