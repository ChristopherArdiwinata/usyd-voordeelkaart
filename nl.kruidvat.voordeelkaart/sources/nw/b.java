package nw;

import com.google.firebase.perf.util.l;
import java.io.IOException;
import java.io.OutputStream;
import lw.g;

/* JADX INFO: compiled from: InstrHttpOutputStream.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OutputStream f55374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f55375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    g f55376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f55377d = -1;

    public b(OutputStream outputStream, g gVar, l lVar) {
        this.f55374a = outputStream;
        this.f55376c = gVar;
        this.f55375b = lVar;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        long j11 = this.f55377d;
        if (j11 != -1) {
            this.f55376c.C(j11);
        }
        this.f55376c.I(this.f55375b.f());
        try {
            this.f55374a.close();
        } catch (IOException e11) {
            this.f55376c.J(this.f55375b.f());
            d.d(this.f55376c);
            throw e11;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        try {
            this.f55374a.flush();
        } catch (IOException e11) {
            this.f55376c.J(this.f55375b.f());
            d.d(this.f55376c);
            throw e11;
        }
    }

    @Override // java.io.OutputStream
    public void write(int i11) throws IOException {
        try {
            this.f55374a.write(i11);
            long j11 = this.f55377d + 1;
            this.f55377d = j11;
            this.f55376c.C(j11);
        } catch (IOException e11) {
            this.f55376c.J(this.f55375b.f());
            d.d(this.f55376c);
            throw e11;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        try {
            this.f55374a.write(bArr);
            long length = this.f55377d + ((long) bArr.length);
            this.f55377d = length;
            this.f55376c.C(length);
        } catch (IOException e11) {
            this.f55376c.J(this.f55375b.f());
            d.d(this.f55376c);
            throw e11;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        try {
            this.f55374a.write(bArr, i11, i12);
            long j11 = this.f55377d + ((long) i12);
            this.f55377d = j11;
            this.f55376c.C(j11);
        } catch (IOException e11) {
            this.f55376c.J(this.f55375b.f());
            d.d(this.f55376c);
            throw e11;
        }
    }
}
