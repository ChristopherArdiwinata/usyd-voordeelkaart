package fo;

import androidx.annotation.NonNull;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: ContentLengthInputStream.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f30540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30541b;

    private c(@NonNull InputStream inputStream, long j11) {
        super(inputStream);
        this.f30540a = j11;
    }

    private int e(int i11) throws IOException {
        if (i11 >= 0) {
            this.f30541b += i11;
            return i11;
        }
        if (this.f30540a - ((long) this.f30541b) <= 0) {
            return i11;
        }
        throw new IOException("Failed to read all expected data, expected: " + this.f30540a + ", but read: " + this.f30541b);
    }

    @NonNull
    public static InputStream f(@NonNull InputStream inputStream, long j11) {
        return new c(inputStream, j11);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        return (int) Math.max(this.f30540a - ((long) this.f30541b), ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        int i11;
        i11 = super.read();
        e(i11 >= 0 ? 1 : -1);
        return i11;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i11, int i12) throws IOException {
        return e(super.read(bArr, i11, i12));
    }
}
