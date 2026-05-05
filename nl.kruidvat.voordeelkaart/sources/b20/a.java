package b20;

import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: ImageInputStreamImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements DataInput {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b f9597f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f9598g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ByteOrder f9592a = ByteOrder.BIG_ENDIAN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected long f9593b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected long f9594c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f9595d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f9596e = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final byte[] f9599h = new byte[8];

    /* JADX INFO: compiled from: ImageInputStreamImpl.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long[] f9600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f9601b;

        private b() {
            this.f9600a = new long[10];
            this.f9601b = 0;
        }
    }

    public a() {
        this.f9597f = new b();
        this.f9598g = new b();
    }

    protected final void a() throws IOException {
        if (this.f9596e) {
            throw new IOException("stream is closed");
        }
    }

    public ByteOrder b() {
        return this.f9592a;
    }

    public long c() {
        return this.f9594c;
    }

    public void close() throws IOException {
        a();
        this.f9596e = true;
    }

    public long d() throws IOException {
        a();
        return this.f9593b;
    }

    public int e() throws IOException {
        a();
        int i11 = this.f9595d;
        int i12 = read();
        if (i12 == -1) {
            throw new EOFException();
        }
        int i13 = (i11 + 1) & 7;
        if (i13 != 0) {
            i12 >>= 8 - i13;
            g(d() - 1);
        }
        this.f9595d = i13;
        return i12 & 1;
    }

    public long f(int i11) throws IOException {
        a();
        if (i11 < 0 || i11 > 64) {
            throw new IllegalArgumentException();
        }
        long jE = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            jE = (jE << 1) | ((long) e());
        }
        return jE;
    }

    protected void finalize() throws Throwable {
        if (this.f9596e) {
            return;
        }
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    public void g(long j11) throws IOException {
        a();
        if (j11 < c()) {
            throw new IllegalArgumentException("trying to seek before flushed pos");
        }
        this.f9595d = 0;
        this.f9593b = j11;
    }

    public void h(ByteOrder byteOrder) {
        this.f9592a = byteOrder;
    }

    public long i(long j11) throws IOException {
        g(d() + j11);
        return j11;
    }

    public abstract int read() throws IOException;

    public abstract int read(byte[] bArr, int i11, int i12) throws IOException;

    @Override // java.io.DataInput
    public boolean readBoolean() throws IOException {
        int i11 = read();
        if (i11 >= 0) {
            return i11 != 0;
        }
        throw new EOFException("EOF reached");
    }

    @Override // java.io.DataInput
    public byte readByte() throws IOException {
        int i11 = read();
        if (i11 >= 0) {
            return (byte) i11;
        }
        throw new EOFException("EOF reached");
    }

    @Override // java.io.DataInput
    public char readChar() throws IOException {
        return (char) readShort();
    }

    @Override // java.io.DataInput
    public double readDouble() throws IOException {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public float readFloat() throws IOException {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr, int i11, int i12) throws IOException {
        if (i11 < 0 || i12 < 0 || i11 + i12 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        while (i12 > 0) {
            int i13 = read(bArr, i11, i12);
            if (i13 == -1) {
                throw new EOFException();
            }
            i11 += i13;
            i12 -= i13;
        }
    }

    @Override // java.io.DataInput
    public int readInt() throws IOException {
        int i11;
        byte b11;
        if (read(this.f9599h, 0, 4) < 0) {
            throw new EOFException();
        }
        if (this.f9592a == ByteOrder.BIG_ENDIAN) {
            byte[] bArr = this.f9599h;
            i11 = ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
            b11 = bArr[3];
        } else {
            byte[] bArr2 = this.f9599h;
            i11 = ((bArr2[3] & 255) << 24) | ((bArr2[2] & 255) << 16) | ((bArr2[1] & 255) << 8);
            b11 = bArr2[0];
        }
        return (b11 & 255) | i11;
    }

    @Override // java.io.DataInput
    public String readLine() throws IOException {
        StringBuilder sb2 = new StringBuilder(80);
        boolean z11 = true;
        while (true) {
            int i11 = read();
            if (i11 != -1) {
                if (i11 == 10) {
                    break;
                }
                if (i11 == 13) {
                    int i12 = read();
                    if (i12 != 10 && i12 != -1) {
                        g(d() - 1);
                    }
                } else {
                    sb2.append((char) i11);
                    z11 = false;
                }
            } else {
                break;
            }
        }
        z11 = false;
        if (z11) {
            return null;
        }
        return sb2.toString();
    }

    @Override // java.io.DataInput
    public long readLong() throws IOException {
        if (read(this.f9599h, 0, 8) < 0) {
            throw new EOFException();
        }
        if (this.f9592a == ByteOrder.BIG_ENDIAN) {
            byte[] bArr = this.f9599h;
            return ((((long) (((((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16)) | ((bArr[2] & 255) << 8)) | (bArr[3] & 255))) & 4294967295L) << 32) | (((long) ((bArr[7] & 255) | ((bArr[6] & 255) << 8) | ((bArr[4] & 255) << 24) | ((bArr[5] & 255) << 16))) & 4294967295L);
        }
        byte[] bArr2 = this.f9599h;
        int i11 = (bArr2[0] & 255) | ((bArr2[3] & 255) << 24) | ((bArr2[2] & 255) << 16) | ((bArr2[1] & 255) << 8);
        return (((long) i11) & 4294967295L) | ((((long) ((bArr2[4] & 255) | (((bArr2[5] & 255) << 8) | (((bArr2[7] & 255) << 24) | ((bArr2[6] & 255) << 16))))) & 4294967295L) << 32);
    }

    @Override // java.io.DataInput
    public short readShort() throws IOException {
        int i11;
        byte b11;
        if (read(this.f9599h, 0, 2) < 0) {
            throw new EOFException();
        }
        if (this.f9592a == ByteOrder.BIG_ENDIAN) {
            byte[] bArr = this.f9599h;
            i11 = bArr[0] << 8;
            b11 = bArr[1];
        } else {
            byte[] bArr2 = this.f9599h;
            i11 = bArr2[1] << 8;
            b11 = bArr2[0];
        }
        return (short) ((b11 & 255) | i11);
    }

    @Override // java.io.DataInput
    public String readUTF() throws IOException {
        ByteOrder byteOrderB = b();
        h(ByteOrder.BIG_ENDIAN);
        int unsignedShort = readUnsignedShort();
        char[] cArr = new char[unsignedShort];
        readFully(new byte[unsignedShort], 0, unsignedShort);
        h(byteOrderB);
        return new DataInputStream(new ByteArrayInputStream(this.f9599h)).readUTF();
    }

    @Override // java.io.DataInput
    public int readUnsignedByte() throws IOException {
        int i11 = read();
        if (i11 >= 0) {
            return i11;
        }
        throw new EOFException("EOF reached");
    }

    @Override // java.io.DataInput
    public int readUnsignedShort() throws IOException {
        return readShort() & 65535;
    }

    @Override // java.io.DataInput
    public int skipBytes(int i11) throws IOException {
        return (int) i(i11);
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr) throws IOException {
        readFully(bArr, 0, bArr.length);
    }
}
