package pg0;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import org.bouncycastle.crypto.io.InvalidCipherTextIOException;

/* JADX INFO: loaded from: classes6.dex */
public class a extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Cipher f61491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f61492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f61493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f61494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f61495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f61496f;

    public a(InputStream inputStream, Cipher cipher) {
        super(inputStream);
        this.f61492b = new byte[512];
        this.f61493c = false;
        this.f61491a = cipher;
    }

    private byte[] e() throws InvalidCipherTextIOException {
        try {
            if (this.f61493c) {
                return null;
            }
            this.f61493c = true;
            return this.f61491a.doFinal();
        } catch (GeneralSecurityException e11) {
            throw new InvalidCipherTextIOException("Error finalising cipher", e11);
        }
    }

    private int f() throws IOException {
        if (this.f61493c) {
            return -1;
        }
        this.f61496f = 0;
        this.f61495e = 0;
        while (true) {
            int i11 = this.f61495e;
            if (i11 != 0) {
                return i11;
            }
            int i12 = ((FilterInputStream) this).in.read(this.f61492b);
            if (i12 == -1) {
                byte[] bArrE = e();
                this.f61494d = bArrE;
                if (bArrE == null || bArrE.length == 0) {
                    return -1;
                }
                int length = bArrE.length;
                this.f61495e = length;
                return length;
            }
            byte[] bArrUpdate = this.f61491a.update(this.f61492b, 0, i12);
            this.f61494d = bArrUpdate;
            if (bArrUpdate != null) {
                this.f61495e = bArrUpdate.length;
            }
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        return this.f61495e - this.f61496f;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            ((FilterInputStream) this).in.close();
            this.f61496f = 0;
            this.f61495e = 0;
        } finally {
            if (!this.f61493c) {
                e();
            }
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (this.f61496f >= this.f61495e && f() < 0) {
            return -1;
        }
        byte[] bArr = this.f61494d;
        int i11 = this.f61496f;
        this.f61496f = i11 + 1;
        return bArr[i11] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j11) throws IOException {
        if (j11 <= 0) {
            return 0L;
        }
        int iMin = (int) Math.min(j11, available());
        this.f61496f += iMin;
        return iMin;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        if (this.f61496f >= this.f61495e && f() < 0) {
            return -1;
        }
        int iMin = Math.min(i12, available());
        System.arraycopy(this.f61494d, this.f61496f, bArr, i11, iMin);
        this.f61496f += iMin;
        return iMin;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i11) {
    }
}
