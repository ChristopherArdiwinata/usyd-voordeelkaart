package e30;

import io.grpc.internal.y1;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: OkHttpReadableBuffer.java */
/* JADX INFO: loaded from: classes5.dex */
class l extends io.grpc.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final jf0.e f24859a;

    l(jf0.e eVar) {
        this.f24859a = eVar;
    }

    @Override // io.grpc.internal.y1
    public void C1(OutputStream outputStream, int i11) throws IOException {
        this.f24859a.f2(outputStream, i11);
    }

    @Override // io.grpc.internal.y1
    public void L0(ByteBuffer byteBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // io.grpc.internal.y1
    public y1 N(int i11) {
        jf0.e eVar = new jf0.e();
        eVar.c0(this.f24859a, i11);
        return new l(eVar);
    }

    @Override // io.grpc.internal.b, io.grpc.internal.y1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws EOFException {
        this.f24859a.e();
    }

    @Override // io.grpc.internal.y1
    public int n() {
        return (int) this.f24859a.getSize();
    }

    @Override // io.grpc.internal.y1
    public void p1(byte[] bArr, int i11, int i12) {
        while (i12 > 0) {
            int i13 = this.f24859a.read(bArr, i11, i12);
            if (i13 == -1) {
                throw new IndexOutOfBoundsException("EOF trying to read " + i12 + " bytes");
            }
            i12 -= i13;
            i11 += i13;
        }
    }

    @Override // io.grpc.internal.y1
    public int readUnsignedByte() {
        try {
            f();
            return this.f24859a.readByte() & 255;
        } catch (EOFException e11) {
            throw new IndexOutOfBoundsException(e11.getMessage());
        }
    }

    @Override // io.grpc.internal.y1
    public void skipBytes(int i11) {
        try {
            this.f24859a.skip(i11);
        } catch (EOFException e11) {
            throw new IndexOutOfBoundsException(e11.getMessage());
        }
    }

    private void f() throws EOFException {
    }
}
