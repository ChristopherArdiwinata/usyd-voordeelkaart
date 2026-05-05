package ip;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ByteBufferBackedInputStream.java */
/* JADX INFO: loaded from: classes4.dex */
public class f extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final ByteBuffer f39916a;

    public f(ByteBuffer byteBuffer) {
        this.f39916a = byteBuffer;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f39916a.remaining();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f39916a.hasRemaining()) {
            return this.f39916a.get() & 255;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        if (!this.f39916a.hasRemaining()) {
            return -1;
        }
        int iMin = Math.min(i12, this.f39916a.remaining());
        this.f39916a.get(bArr, i11, iMin);
        return iMin;
    }
}
