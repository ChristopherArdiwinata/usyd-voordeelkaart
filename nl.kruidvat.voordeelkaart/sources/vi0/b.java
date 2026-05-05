package vi0;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public class b extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f81102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final OutputStream f81103b;

    public b(InputStream inputStream, OutputStream outputStream) {
        this.f81102a = inputStream;
        this.f81103b = outputStream;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f81102a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f81102a.close();
        this.f81103b.close();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i11 = this.f81102a.read();
        if (i11 >= 0) {
            this.f81103b.write(i11);
        }
        return i11;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = this.f81102a.read(bArr, i11, i12);
        if (i13 > 0) {
            this.f81103b.write(bArr, i11, i13);
        }
        return i13;
    }
}
