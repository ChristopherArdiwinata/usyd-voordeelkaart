package org.bouncycastle.asn1;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
class k2 extends n2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f58582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f58583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f58584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f58585f;

    k2(InputStream inputStream, int i11) throws IOException {
        super(inputStream, i11);
        this.f58584e = false;
        this.f58585f = true;
        this.f58582c = inputStream.read();
        int i12 = inputStream.read();
        this.f58583d = i12;
        if (i12 < 0) {
            throw new EOFException();
        }
        g();
    }

    private boolean g() {
        if (!this.f58584e && this.f58585f && this.f58582c == 0 && this.f58583d == 0) {
            this.f58584e = true;
            f(true);
        }
        return this.f58584e;
    }

    void k(boolean z11) {
        this.f58585f = z11;
        g();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (g()) {
            return -1;
        }
        int i11 = this.f58601a.read();
        if (i11 < 0) {
            throw new EOFException();
        }
        int i12 = this.f58582c;
        this.f58582c = this.f58583d;
        this.f58583d = i11;
        return i12;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        if (this.f58585f || i12 < 3) {
            return super.read(bArr, i11, i12);
        }
        if (this.f58584e) {
            return -1;
        }
        int i13 = this.f58601a.read(bArr, i11 + 2, i12 - 2);
        if (i13 < 0) {
            throw new EOFException();
        }
        bArr[i11] = (byte) this.f58582c;
        bArr[i11 + 1] = (byte) this.f58583d;
        this.f58582c = this.f58601a.read();
        int i14 = this.f58601a.read();
        this.f58583d = i14;
        if (i14 >= 0) {
            return i13 + 2;
        }
        throw new EOFException();
    }
}
