package io.grpc.internal;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: ReadableBuffers.java */
/* JADX INFO: loaded from: classes5.dex */
public final class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final y1 f39651a = new c(new byte[0]);

    /* JADX INFO: compiled from: ReadableBuffers.java */
    private static class c extends io.grpc.internal.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f39653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f39654b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final byte[] f39655c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f39656d;

        c(byte[] bArr) {
            this(bArr, 0, bArr.length);
        }

        @Override // io.grpc.internal.y1
        public void C1(OutputStream outputStream, int i11) throws IOException {
            e(i11);
            outputStream.write(this.f39655c, this.f39653a, i11);
            this.f39653a += i11;
        }

        @Override // io.grpc.internal.y1
        public void L0(ByteBuffer byteBuffer) {
            ct.o.o(byteBuffer, "dest");
            int iRemaining = byteBuffer.remaining();
            e(iRemaining);
            byteBuffer.put(this.f39655c, this.f39653a, iRemaining);
            this.f39653a += iRemaining;
        }

        @Override // io.grpc.internal.y1
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public c N(int i11) {
            e(i11);
            int i12 = this.f39653a;
            this.f39653a = i12 + i11;
            return new c(this.f39655c, i12, i11);
        }

        @Override // io.grpc.internal.b, io.grpc.internal.y1
        public boolean markSupported() {
            return true;
        }

        @Override // io.grpc.internal.y1
        public int n() {
            return this.f39654b - this.f39653a;
        }

        @Override // io.grpc.internal.y1
        public void p1(byte[] bArr, int i11, int i12) {
            System.arraycopy(this.f39655c, this.f39653a, bArr, i11, i12);
            this.f39653a += i12;
        }

        @Override // io.grpc.internal.y1
        public int readUnsignedByte() {
            e(1);
            byte[] bArr = this.f39655c;
            int i11 = this.f39653a;
            this.f39653a = i11 + 1;
            return bArr[i11] & 255;
        }

        @Override // io.grpc.internal.b, io.grpc.internal.y1
        public void reset() {
            int i11 = this.f39656d;
            if (i11 == -1) {
                throw new InvalidMarkException();
            }
            this.f39653a = i11;
        }

        @Override // io.grpc.internal.y1
        public void skipBytes(int i11) {
            e(i11);
            this.f39653a += i11;
        }

        @Override // io.grpc.internal.b, io.grpc.internal.y1
        public void u1() {
            this.f39656d = this.f39653a;
        }

        c(byte[] bArr, int i11, int i12) {
            this.f39656d = -1;
            ct.o.e(i11 >= 0, "offset must be >= 0");
            ct.o.e(i12 >= 0, "length must be >= 0");
            int i13 = i12 + i11;
            ct.o.e(i13 <= bArr.length, "offset + length exceeds array boundary");
            this.f39655c = (byte[]) ct.o.o(bArr, "bytes");
            this.f39653a = i11;
            this.f39654b = i13;
        }
    }

    public static y1 a() {
        return f39651a;
    }

    public static y1 b(y1 y1Var) {
        return new a(y1Var);
    }

    public static InputStream c(y1 y1Var, boolean z11) {
        if (!z11) {
            y1Var = b(y1Var);
        }
        return new b(y1Var);
    }

    public static byte[] d(y1 y1Var) {
        ct.o.o(y1Var, "buffer");
        int iN = y1Var.n();
        byte[] bArr = new byte[iN];
        y1Var.p1(bArr, 0, iN);
        return bArr;
    }

    public static String e(y1 y1Var, Charset charset) {
        ct.o.o(charset, "charset");
        return new String(d(y1Var), charset);
    }

    public static y1 f(byte[] bArr, int i11, int i12) {
        return new c(bArr, i11, i12);
    }

    /* JADX INFO: compiled from: ReadableBuffers.java */
    private static final class b extends InputStream implements c30.f0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private y1 f39652a;

        public b(y1 y1Var) {
            this.f39652a = (y1) ct.o.o(y1Var, "buffer");
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.f39652a.n();
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f39652a.close();
        }

        @Override // java.io.InputStream
        public void mark(int i11) {
            this.f39652a.u1();
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return this.f39652a.markSupported();
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.f39652a.n() == 0) {
                return -1;
            }
            return this.f39652a.readUnsignedByte();
        }

        @Override // java.io.InputStream
        public void reset() throws IOException {
            this.f39652a.reset();
        }

        @Override // java.io.InputStream
        public long skip(long j11) throws IOException {
            int iMin = (int) Math.min(this.f39652a.n(), j11);
            this.f39652a.skipBytes(iMin);
            return iMin;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i11, int i12) throws IOException {
            if (this.f39652a.n() == 0) {
                return -1;
            }
            int iMin = Math.min(this.f39652a.n(), i12);
            this.f39652a.p1(bArr, i11, iMin);
            return iMin;
        }
    }

    /* JADX INFO: compiled from: ReadableBuffers.java */
    class a extends o0 {
        a(y1 y1Var) {
            super(y1Var);
        }

        @Override // io.grpc.internal.y1, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
