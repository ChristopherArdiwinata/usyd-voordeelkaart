package i20;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: RandomAccessInputStream.java */
/* JADX INFO: loaded from: classes5.dex */
public class d extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f36484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f36485b = 0;

    public d(f fVar) {
        this.f36484a = fVar;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        e();
        long length = this.f36484a.length() - this.f36484a.getPosition();
        if (length > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) length;
    }

    void e() throws IOException {
        this.f36484a.seek(this.f36485b);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        e();
        if (this.f36484a.x()) {
            return -1;
        }
        int i11 = this.f36484a.read();
        if (i11 != -1) {
            this.f36485b++;
            return i11;
        }
        Log.e("PdfBox-Android", "read() returns -1, assumed position: " + this.f36485b + ", actual position: " + this.f36484a.getPosition());
        return i11;
    }

    @Override // java.io.InputStream
    public long skip(long j11) throws IOException {
        e();
        this.f36484a.seek(this.f36485b + j11);
        this.f36485b += j11;
        return j11;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        e();
        if (this.f36484a.x()) {
            return -1;
        }
        int i13 = this.f36484a.read(bArr, i11, i12);
        if (i13 != -1) {
            this.f36485b += (long) i13;
            return i13;
        }
        Log.e("PdfBox-Android", "read() returns -1, assumed position: " + this.f36485b + ", actual position: " + this.f36484a.getPosition());
        return i13;
    }
}
