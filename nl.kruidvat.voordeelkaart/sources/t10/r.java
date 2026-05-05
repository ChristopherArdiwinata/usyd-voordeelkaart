package t10;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: DataInput.java */
/* JADX INFO: loaded from: classes5.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f70436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f70437b = 0;

    public r(byte[] bArr) {
        this.f70436a = bArr;
    }

    private int d(int i11) {
        try {
            return this.f70436a[this.f70437b + i11] & 255;
        } catch (RuntimeException unused) {
            return -1;
        }
    }

    private int f() {
        try {
            byte[] bArr = this.f70436a;
            int i11 = this.f70437b;
            int i12 = bArr[i11] & 255;
            this.f70437b = i11 + 1;
            return i12;
        } catch (RuntimeException unused) {
            return -1;
        }
    }

    public int a() {
        return this.f70437b;
    }

    public boolean b() {
        return this.f70437b < this.f70436a.length;
    }

    public int c() {
        return this.f70436a.length;
    }

    public int e(int i11) throws IOException {
        int iD = d(i11);
        if (iD >= 0) {
            return iD;
        }
        throw new EOFException();
    }

    public byte g() throws IOException {
        try {
            byte[] bArr = this.f70436a;
            int i11 = this.f70437b;
            byte b11 = bArr[i11];
            this.f70437b = i11 + 1;
            return b11;
        } catch (RuntimeException unused) {
            return (byte) -1;
        }
    }

    public byte[] h(int i11) throws IOException {
        if (i11 < 0) {
            throw new IOException("length is negative");
        }
        byte[] bArr = this.f70436a;
        int length = bArr.length;
        int i12 = this.f70437b;
        if (length - i12 < i11) {
            throw new EOFException();
        }
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i12, bArr2, 0, i11);
        this.f70437b += i11;
        return bArr2;
    }

    public int i() throws IOException {
        int iF = f();
        int iF2 = f();
        int iF3 = f();
        int iF4 = f();
        if ((iF | iF2 | iF3 | iF4) >= 0) {
            return (iF << 24) | (iF2 << 16) | (iF3 << 8) | iF4;
        }
        throw new EOFException();
    }

    public short j() throws IOException {
        return (short) l();
    }

    public int k() throws IOException {
        int iF = f();
        if (iF >= 0) {
            return iF;
        }
        throw new EOFException();
    }

    public int l() throws IOException {
        int iF = f();
        int iF2 = f();
        if ((iF | iF2) >= 0) {
            return (iF << 8) | iF2;
        }
        throw new EOFException();
    }

    public void m(int i11) {
        this.f70437b = i11;
    }
}
