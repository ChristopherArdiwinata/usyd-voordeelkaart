package j20;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: compiled from: SequentialSource.java */
/* JADX INFO: loaded from: classes5.dex */
interface j extends Closeable {
    void H0(byte[] bArr) throws IOException;

    long getPosition() throws IOException;

    int peek() throws IOException;

    void q1(byte[] bArr, int i11, int i12) throws IOException;

    int read() throws IOException;

    int read(byte[] bArr) throws IOException;

    int read(byte[] bArr, int i11, int i12) throws IOException;

    void t0(int i11) throws IOException;

    byte[] w(int i11) throws IOException;

    boolean x() throws IOException;
}
