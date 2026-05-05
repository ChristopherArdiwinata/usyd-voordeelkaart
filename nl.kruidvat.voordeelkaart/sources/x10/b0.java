package x10;

import java.io.IOException;

/* JADX INFO: compiled from: TTCDataStream.java */
/* JADX INFO: loaded from: classes5.dex */
class b0 extends c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c0 f85096a;

    b0(c0 c0Var) {
        this.f85096a = c0Var;
    }

    @Override // x10.c0
    public short A() throws IOException {
        return this.f85096a.A();
    }

    @Override // x10.c0
    public int d0() throws IOException {
        return this.f85096a.d0();
    }

    @Override // x10.c0
    public long e() throws IOException {
        return this.f85096a.e();
    }

    @Override // x10.c0
    public long f() {
        return this.f85096a.f();
    }

    @Override // x10.c0
    public int read() throws IOException {
        return this.f85096a.read();
    }

    @Override // x10.c0
    public void seek(long j11) throws IOException {
        this.f85096a.seek(j11);
    }

    @Override // x10.c0
    public long u() throws IOException {
        return this.f85096a.u();
    }

    @Override // x10.c0
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        return this.f85096a.read(bArr, i11, i12);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }
}
