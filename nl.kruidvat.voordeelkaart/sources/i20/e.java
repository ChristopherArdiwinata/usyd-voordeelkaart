package i20;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: RandomAccessOutputStream.java */
/* JADX INFO: loaded from: classes5.dex */
public class e extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f36486a;

    public e(g gVar) {
        this.f36486a = gVar;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        this.f36486a.write(bArr, i11, i12);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.f36486a.write(bArr);
    }

    @Override // java.io.OutputStream
    public void write(int i11) throws IOException {
        this.f36486a.write(i11);
    }
}
