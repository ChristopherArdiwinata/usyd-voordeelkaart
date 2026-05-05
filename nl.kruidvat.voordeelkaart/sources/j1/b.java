package j1;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: ByteOrderedDataOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
class b extends FilterOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final OutputStream f40873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteOrder f40874b;

    b(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.f40873a = outputStream;
        this.f40874b = byteOrder;
    }

    public void e(ByteOrder byteOrder) {
        this.f40874b = byteOrder;
    }

    public void f(int i11) throws IOException {
        this.f40873a.write(i11);
    }

    public void g(int i11) throws IOException {
        ByteOrder byteOrder = this.f40874b;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.f40873a.write(i11 & 255);
            this.f40873a.write((i11 >>> 8) & 255);
            this.f40873a.write((i11 >>> 16) & 255);
            this.f40873a.write((i11 >>> 24) & 255);
            return;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.f40873a.write((i11 >>> 24) & 255);
            this.f40873a.write((i11 >>> 16) & 255);
            this.f40873a.write((i11 >>> 8) & 255);
            this.f40873a.write(i11 & 255);
        }
    }

    public void k(short s11) throws IOException {
        ByteOrder byteOrder = this.f40874b;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.f40873a.write(s11 & 255);
            this.f40873a.write((s11 >>> 8) & 255);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.f40873a.write((s11 >>> 8) & 255);
            this.f40873a.write(s11 & 255);
        }
    }

    public void s(long j11) throws IOException {
        g((int) j11);
    }

    public void u(int i11) throws IOException {
        k((short) i11);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.f40873a.write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        this.f40873a.write(bArr, i11, i12);
    }
}
