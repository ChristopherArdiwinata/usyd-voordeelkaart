package nw;

import com.google.firebase.perf.util.l;
import java.io.IOException;
import java.io.InputStream;
import lw.g;

/* JADX INFO: compiled from: InstrHttpInputStream.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f55368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f55369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f55370c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f55372e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f55371d = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f55373f = -1;

    public a(InputStream inputStream, g gVar, l lVar) {
        this.f55370c = lVar;
        this.f55368a = inputStream;
        this.f55369b = gVar;
        this.f55372e = gVar.i();
    }

    private void e(long j11) {
        long j12 = this.f55371d;
        if (j12 == -1) {
            this.f55371d = j11;
        } else {
            this.f55371d = j12 + j11;
        }
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        try {
            return this.f55368a.available();
        } catch (IOException e11) {
            this.f55369b.J(this.f55370c.f());
            d.d(this.f55369b);
            throw e11;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        long jF = this.f55370c.f();
        if (this.f55373f == -1) {
            this.f55373f = jF;
        }
        try {
            this.f55368a.close();
            long j11 = this.f55371d;
            if (j11 != -1) {
                this.f55369b.H(j11);
            }
            long j12 = this.f55372e;
            if (j12 != -1) {
                this.f55369b.K(j12);
            }
            this.f55369b.J(this.f55373f);
            this.f55369b.e();
        } catch (IOException e11) {
            this.f55369b.J(this.f55370c.f());
            d.d(this.f55369b);
            throw e11;
        }
    }

    @Override // java.io.InputStream
    public void mark(int i11) {
        this.f55368a.mark(i11);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f55368a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            int i11 = this.f55368a.read();
            long jF = this.f55370c.f();
            if (this.f55372e == -1) {
                this.f55372e = jF;
            }
            if (i11 != -1 || this.f55373f != -1) {
                e(1L);
                this.f55369b.H(this.f55371d);
                return i11;
            }
            this.f55373f = jF;
            this.f55369b.J(jF);
            this.f55369b.e();
            return i11;
        } catch (IOException e11) {
            this.f55369b.J(this.f55370c.f());
            d.d(this.f55369b);
            throw e11;
        }
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        try {
            this.f55368a.reset();
        } catch (IOException e11) {
            this.f55369b.J(this.f55370c.f());
            d.d(this.f55369b);
            throw e11;
        }
    }

    @Override // java.io.InputStream
    public long skip(long j11) throws IOException {
        try {
            long jSkip = this.f55368a.skip(j11);
            long jF = this.f55370c.f();
            if (this.f55372e == -1) {
                this.f55372e = jF;
            }
            if (jSkip == 0 && j11 != 0 && this.f55373f == -1) {
                this.f55373f = jF;
                this.f55369b.J(jF);
                return jSkip;
            }
            e(jSkip);
            this.f55369b.H(this.f55371d);
            return jSkip;
        } catch (IOException e11) {
            this.f55369b.J(this.f55370c.f());
            d.d(this.f55369b);
            throw e11;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        try {
            int i13 = this.f55368a.read(bArr, i11, i12);
            long jF = this.f55370c.f();
            if (this.f55372e == -1) {
                this.f55372e = jF;
            }
            if (i13 == -1 && this.f55373f == -1) {
                this.f55373f = jF;
                this.f55369b.J(jF);
                this.f55369b.e();
                return i13;
            }
            e(i13);
            this.f55369b.H(this.f55371d);
            return i13;
        } catch (IOException e11) {
            this.f55369b.J(this.f55370c.f());
            d.d(this.f55369b);
            throw e11;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            int i11 = this.f55368a.read(bArr);
            long jF = this.f55370c.f();
            if (this.f55372e == -1) {
                this.f55372e = jF;
            }
            if (i11 == -1 && this.f55373f == -1) {
                this.f55373f = jF;
                this.f55369b.J(jF);
                this.f55369b.e();
                return i11;
            }
            e(i11);
            this.f55369b.H(this.f55371d);
            return i11;
        } catch (IOException e11) {
            this.f55369b.J(this.f55370c.f());
            d.d(this.f55369b);
            throw e11;
        }
    }
}
