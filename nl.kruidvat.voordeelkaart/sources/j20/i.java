package j20;

import java.io.IOException;

/* JADX INFO: compiled from: RandomAccessSource.java */
/* JADX INFO: loaded from: classes5.dex */
final class i implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i20.f f40989a;

    i(i20.f fVar) {
        this.f40989a = fVar;
    }

    @Override // j20.j
    public void H0(byte[] bArr) throws IOException {
        this.f40989a.j1(bArr.length);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f40989a.close();
    }

    @Override // j20.j
    public long getPosition() throws IOException {
        return this.f40989a.getPosition();
    }

    @Override // j20.j
    public int peek() throws IOException {
        return this.f40989a.peek();
    }

    @Override // j20.j
    public void q1(byte[] bArr, int i11, int i12) throws IOException {
        this.f40989a.j1(i12);
    }

    @Override // j20.j
    public int read() throws IOException {
        return this.f40989a.read();
    }

    @Override // j20.j
    public void t0(int i11) throws IOException {
        this.f40989a.j1(1);
    }

    @Override // j20.j
    public byte[] w(int i11) throws IOException {
        return this.f40989a.w(i11);
    }

    @Override // j20.j
    public boolean x() throws IOException {
        return this.f40989a.x();
    }

    @Override // j20.j
    public int read(byte[] bArr) throws IOException {
        return this.f40989a.read(bArr);
    }

    @Override // j20.j
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        return this.f40989a.read(bArr, i11, i12);
    }
}
