package io.grpc.internal;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ForwardingReadableBuffer.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class o0 implements y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y1 f39365a;

    protected o0(y1 y1Var) {
        this.f39365a = (y1) ct.o.o(y1Var, "buf");
    }

    @Override // io.grpc.internal.y1
    public void C1(OutputStream outputStream, int i11) throws IOException {
        this.f39365a.C1(outputStream, i11);
    }

    @Override // io.grpc.internal.y1
    public void L0(ByteBuffer byteBuffer) {
        this.f39365a.L0(byteBuffer);
    }

    @Override // io.grpc.internal.y1
    public y1 N(int i11) {
        return this.f39365a.N(i11);
    }

    @Override // io.grpc.internal.y1
    public boolean markSupported() {
        return this.f39365a.markSupported();
    }

    @Override // io.grpc.internal.y1
    public int n() {
        return this.f39365a.n();
    }

    @Override // io.grpc.internal.y1
    public void p1(byte[] bArr, int i11, int i12) {
        this.f39365a.p1(bArr, i11, i12);
    }

    @Override // io.grpc.internal.y1
    public int readUnsignedByte() {
        return this.f39365a.readUnsignedByte();
    }

    @Override // io.grpc.internal.y1
    public void reset() {
        this.f39365a.reset();
    }

    @Override // io.grpc.internal.y1
    public void skipBytes(int i11) {
        this.f39365a.skipBytes(i11);
    }

    public String toString() {
        return ct.i.c(this).d("delegate", this.f39365a).toString();
    }

    @Override // io.grpc.internal.y1
    public void u1() {
        this.f39365a.u1();
    }
}
