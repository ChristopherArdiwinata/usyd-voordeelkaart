package io.grpc.internal;

import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ReadableBuffer.java */
/* JADX INFO: loaded from: classes5.dex */
public interface y1 extends Closeable {
    void C1(OutputStream outputStream, int i11) throws IOException;

    void L0(ByteBuffer byteBuffer);

    y1 N(int i11);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    boolean markSupported();

    int n();

    void p1(byte[] bArr, int i11, int i12);

    int readUnsignedByte();

    void reset();

    void skipBytes(int i11);

    void u1();

    default void y0() {
    }
}
