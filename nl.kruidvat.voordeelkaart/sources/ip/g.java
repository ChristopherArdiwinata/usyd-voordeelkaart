package ip;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ByteBufferBackedOutputStream.java */
/* JADX INFO: loaded from: classes4.dex */
public class g extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final ByteBuffer f39917a;

    public g(ByteBuffer byteBuffer) {
        this.f39917a = byteBuffer;
    }

    @Override // java.io.OutputStream
    public void write(int i11) throws IOException {
        this.f39917a.put((byte) i11);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        this.f39917a.put(bArr, i11, i12);
    }
}
