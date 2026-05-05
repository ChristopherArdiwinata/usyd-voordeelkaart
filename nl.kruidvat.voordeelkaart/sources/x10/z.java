package x10;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: RAFDataStream.java */
/* JADX INFO: loaded from: classes5.dex */
class z extends c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RandomAccessFile f85300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private File f85301b;

    z(File file, String str) throws IOException {
        this.f85300a = null;
        this.f85301b = null;
        this.f85300a = new a(file, str, 16384);
        this.f85301b = file;
    }

    @Override // x10.c0
    public short A() throws IOException {
        return this.f85300a.readShort();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        RandomAccessFile randomAccessFile = this.f85300a;
        if (randomAccessFile != null) {
            randomAccessFile.close();
            this.f85300a = null;
        }
    }

    @Override // x10.c0
    public int d0() throws IOException {
        return this.f85300a.readUnsignedShort();
    }

    @Override // x10.c0
    public long e() throws IOException {
        return this.f85300a.getFilePointer();
    }

    @Override // x10.c0
    public long f() {
        return this.f85301b.length();
    }

    @Override // x10.c0
    public int read() throws IOException {
        return this.f85300a.read();
    }

    @Override // x10.c0
    public void seek(long j11) throws IOException {
        this.f85300a.seek(j11);
    }

    @Override // x10.c0
    public long u() throws IOException {
        return this.f85300a.readLong();
    }

    @Override // x10.c0
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        return this.f85300a.read(bArr, i11, i12);
    }
}
