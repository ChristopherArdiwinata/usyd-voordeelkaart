package x10;

import j$.util.DesugarTimeZone;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Calendar;

/* JADX INFO: compiled from: TTFDataStream.java */
/* JADX INFO: loaded from: classes5.dex */
abstract class c0 implements Closeable {
    c0() {
    }

    public abstract short A() throws IOException;

    public String E(int i11) throws IOException {
        return I(i11, z10.b.f91334a);
    }

    public String I(int i11, Charset charset) throws IOException {
        return new String(g(i11), charset);
    }

    public String S() throws IOException {
        return new String(g(4), z10.b.f91337d);
    }

    public int[] a0(int i11) throws IOException {
        int[] iArr = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            iArr[i12] = read();
        }
        return iArr;
    }

    public long b0() throws IOException {
        long j11 = read();
        long j12 = read();
        long j13 = read();
        long j14 = read();
        if (j14 >= 0) {
            return (j11 << 24) + (j12 << 16) + (j13 << 8) + j14;
        }
        throw new EOFException();
    }

    public abstract int d0() throws IOException;

    public abstract long e() throws IOException;

    public abstract long f();

    public byte[] g(int i11) throws IOException {
        byte[] bArr = new byte[i11];
        int i12 = 0;
        while (i12 < i11) {
            int i13 = read(bArr, i12, i11 - i12);
            if (i13 == -1) {
                break;
            }
            i12 += i13;
        }
        if (i12 == i11) {
            return bArr;
        }
        throw new IOException("Unexpected end of TTF stream reached");
    }

    public int[] h0(int i11) throws IOException {
        int[] iArr = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            iArr[i12] = d0();
        }
        return iArr;
    }

    public float k() throws IOException {
        return A() + (d0() / 65536.0f);
    }

    public abstract int read() throws IOException;

    public abstract int read(byte[] bArr, int i11, int i12) throws IOException;

    public int readUnsignedByte() throws IOException {
        int i11 = read();
        if (i11 != -1) {
            return i11;
        }
        throw new EOFException("premature EOF");
    }

    public Calendar s() throws IOException {
        long jU = u();
        Calendar calendar = Calendar.getInstance(DesugarTimeZone.getTimeZone("UTC"));
        calendar.set(1904, 0, 1, 0, 0, 0);
        calendar.set(14, 0);
        calendar.setTimeInMillis(calendar.getTimeInMillis() + (jU * 1000));
        return calendar;
    }

    public abstract void seek(long j11) throws IOException;

    public abstract long u() throws IOException;

    public int z() throws IOException {
        int i11 = read();
        return i11 <= 127 ? i11 : i11 - 256;
    }
}
