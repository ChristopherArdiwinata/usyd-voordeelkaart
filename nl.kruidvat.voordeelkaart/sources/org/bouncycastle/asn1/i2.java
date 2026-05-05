package org.bouncycastle.asn1;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
class i2 extends n2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f58569e = new byte[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f58570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f58571d;

    i2(InputStream inputStream, int i11, int i12) {
        super(inputStream, i12);
        if (i11 <= 0) {
            if (i11 < 0) {
                throw new IllegalArgumentException("negative lengths not allowed");
            }
            f(true);
        }
        this.f58570c = i11;
        this.f58571d = i11;
    }

    int g() {
        return this.f58571d;
    }

    void k(byte[] bArr) throws IOException {
        int i11 = this.f58571d;
        if (i11 != bArr.length) {
            throw new IllegalArgumentException("buffer length not right for data");
        }
        if (i11 == 0) {
            return;
        }
        int iE = e();
        int i12 = this.f58571d;
        if (i12 >= iE) {
            throw new IOException("corrupted stream - out of bounds length found: " + this.f58571d + " >= " + iE);
        }
        int iD = i12 - vi0.a.d(this.f58601a, bArr, 0, bArr.length);
        this.f58571d = iD;
        if (iD == 0) {
            f(true);
            return;
        }
        throw new EOFException("DEF length " + this.f58570c + " object truncated by " + this.f58571d);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f58571d == 0) {
            return -1;
        }
        int i11 = this.f58601a.read();
        if (i11 >= 0) {
            int i12 = this.f58571d - 1;
            this.f58571d = i12;
            if (i12 == 0) {
                f(true);
            }
            return i11;
        }
        throw new EOFException("DEF length " + this.f58570c + " object truncated by " + this.f58571d);
    }

    byte[] s() throws IOException {
        if (this.f58571d == 0) {
            return f58569e;
        }
        int iE = e();
        int i11 = this.f58571d;
        if (i11 >= iE) {
            throw new IOException("corrupted stream - out of bounds length found: " + this.f58571d + " >= " + iE);
        }
        byte[] bArr = new byte[i11];
        int iD = i11 - vi0.a.d(this.f58601a, bArr, 0, i11);
        this.f58571d = iD;
        if (iD == 0) {
            f(true);
            return bArr;
        }
        throw new EOFException("DEF length " + this.f58570c + " object truncated by " + this.f58571d);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = this.f58571d;
        if (i13 == 0) {
            return -1;
        }
        int i14 = this.f58601a.read(bArr, i11, Math.min(i12, i13));
        if (i14 >= 0) {
            int i15 = this.f58571d - i14;
            this.f58571d = i15;
            if (i15 == 0) {
                f(true);
            }
            return i14;
        }
        throw new EOFException("DEF length " + this.f58570c + " object truncated by " + this.f58571d);
    }
}
