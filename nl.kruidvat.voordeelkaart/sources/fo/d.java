package fo;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* JADX INFO: compiled from: ExceptionPassthroughInputStream.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends InputStream {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Queue<d> f30542c = l.g(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InputStream f30543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOException f30544b;

    d() {
    }

    @NonNull
    public static d f(@NonNull InputStream inputStream) {
        d dVarPoll;
        Queue<d> queue = f30542c;
        synchronized (queue) {
            dVarPoll = queue.poll();
        }
        if (dVarPoll == null) {
            dVarPoll = new d();
        }
        dVarPoll.k(inputStream);
        return dVarPoll;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f30543a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f30543a.close();
    }

    public IOException e() {
        return this.f30544b;
    }

    public void g() {
        this.f30544b = null;
        this.f30543a = null;
        Queue<d> queue = f30542c;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    void k(@NonNull InputStream inputStream) {
        this.f30543a = inputStream;
    }

    @Override // java.io.InputStream
    public void mark(int i11) {
        this.f30543a.mark(i11);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f30543a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            return this.f30543a.read();
        } catch (IOException e11) {
            this.f30544b = e11;
            throw e11;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f30543a.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j11) throws IOException {
        try {
            return this.f30543a.skip(j11);
        } catch (IOException e11) {
            this.f30544b = e11;
            throw e11;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            return this.f30543a.read(bArr);
        } catch (IOException e11) {
            this.f30544b = e11;
            throw e11;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        try {
            return this.f30543a.read(bArr, i11, i12);
        } catch (IOException e11) {
            this.f30544b = e11;
            throw e11;
        }
    }
}
