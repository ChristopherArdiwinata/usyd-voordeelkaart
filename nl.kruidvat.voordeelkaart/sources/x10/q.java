package x10;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: MemoryTTFDataStream.java */
/* JADX INFO: loaded from: classes5.dex */
class q extends c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f85252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f85253b = 0;

    q(InputStream inputStream) throws IOException {
        this.f85252a = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(inputStream.available());
            byte[] bArr = new byte[WXMediaMessage.DESCRIPTION_LENGTH_LIMIT];
            while (true) {
                int i11 = inputStream.read(bArr);
                if (i11 == -1) {
                    this.f85252a = byteArrayOutputStream.toByteArray();
                    inputStream.close();
                    return;
                }
                byteArrayOutputStream.write(bArr, 0, i11);
            }
        } catch (Throwable th2) {
            inputStream.close();
            throw th2;
        }
    }

    @Override // x10.c0
    public short A() throws IOException {
        int i11 = read();
        int i12 = read();
        if ((i11 | i12) >= 0) {
            return (short) ((i11 << 8) + i12);
        }
        throw new EOFException();
    }

    @Override // x10.c0
    public int d0() throws IOException {
        int i11 = read();
        int i12 = read();
        if ((i11 | i12) >= 0) {
            return (i11 << 8) + i12;
        }
        throw new EOFException();
    }

    @Override // x10.c0
    public long e() throws IOException {
        return this.f85253b;
    }

    @Override // x10.c0
    public long f() {
        return this.f85252a.length;
    }

    public int i0() throws IOException {
        int i11 = read();
        int i12 = read();
        int i13 = read();
        int i14 = read();
        if ((i11 | i12 | i13 | i14) >= 0) {
            return (i11 << 24) + (i12 << 16) + (i13 << 8) + i14;
        }
        throw new EOFException();
    }

    @Override // x10.c0
    public int read() throws IOException {
        int i11 = this.f85253b;
        byte[] bArr = this.f85252a;
        if (i11 >= bArr.length) {
            return -1;
        }
        byte b11 = bArr[i11];
        this.f85253b = i11 + 1;
        return (b11 + 256) % 256;
    }

    @Override // x10.c0
    public void seek(long j11) throws IOException {
        if (j11 >= 0 && j11 <= 2147483647L) {
            this.f85253b = (int) j11;
            return;
        }
        throw new IOException("Illegal seek position: " + j11);
    }

    @Override // x10.c0
    public long u() throws IOException {
        return (((long) i0()) << 32) + (((long) i0()) & 4294967295L);
    }

    @Override // x10.c0
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = this.f85253b;
        byte[] bArr2 = this.f85252a;
        if (i13 >= bArr2.length) {
            return -1;
        }
        int iMin = Math.min(i12, bArr2.length - i13);
        System.arraycopy(this.f85252a, this.f85253b, bArr, i11, iMin);
        this.f85253b += iMin;
        return iMin;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }
}
