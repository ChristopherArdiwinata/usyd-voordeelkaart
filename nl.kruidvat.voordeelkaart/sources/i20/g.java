package i20;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: compiled from: RandomAccessWrite.java */
/* JADX INFO: loaded from: classes5.dex */
public interface g extends Closeable {
    void write(int i11) throws IOException;

    void write(byte[] bArr) throws IOException;

    void write(byte[] bArr, int i11, int i12) throws IOException;
}
