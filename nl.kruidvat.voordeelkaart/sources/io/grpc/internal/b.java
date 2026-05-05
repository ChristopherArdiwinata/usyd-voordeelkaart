package io.grpc.internal;

/* JADX INFO: compiled from: AbstractReadableBuffer.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b implements y1 {
    protected final void e(int i11) {
        if (n() < i11) {
            throw new IndexOutOfBoundsException();
        }
    }

    @Override // io.grpc.internal.y1
    public boolean markSupported() {
        return false;
    }

    public final int readInt() {
        e(4);
        return (readUnsignedByte() << 24) | (readUnsignedByte() << 16) | (readUnsignedByte() << 8) | readUnsignedByte();
    }

    @Override // io.grpc.internal.y1
    public void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // io.grpc.internal.y1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // io.grpc.internal.y1
    public void u1() {
    }
}
