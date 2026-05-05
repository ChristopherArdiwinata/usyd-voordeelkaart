package i20;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: compiled from: RandomAccessRead.java */
/* JADX INFO: loaded from: classes5.dex */
public interface f extends Closeable {
    long getPosition() throws IOException;

    boolean isClosed();

    void j1(int i11) throws IOException;

    long length() throws IOException;

    int peek() throws IOException;

    int read() throws IOException;

    int read(byte[] bArr) throws IOException;

    int read(byte[] bArr, int i11, int i12) throws IOException;

    void seek(long j11) throws IOException;

    byte[] w(int i11) throws IOException;

    boolean x() throws IOException;
}
