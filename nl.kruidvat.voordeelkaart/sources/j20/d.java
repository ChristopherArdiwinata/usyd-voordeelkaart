package j20;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;

/* JADX INFO: compiled from: InputStreamSource.java */
/* JADX INFO: loaded from: classes5.dex */
final class d implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PushbackInputStream f40973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f40974b = 0;

    d(InputStream inputStream) {
        this.f40973a = new PushbackInputStream(inputStream, 32767);
    }

    @Override // j20.j
    public void H0(byte[] bArr) throws IOException {
        this.f40973a.unread(bArr);
        this.f40974b -= bArr.length;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f40973a.close();
    }

    @Override // j20.j
    public long getPosition() throws IOException {
        return this.f40974b;
    }

    @Override // j20.j
    public int peek() throws IOException {
        int i11 = this.f40973a.read();
        if (i11 != -1) {
            this.f40973a.unread(i11);
        }
        return i11;
    }

    @Override // j20.j
    public void q1(byte[] bArr, int i11, int i12) throws IOException {
        this.f40973a.unread(bArr, i11, i12);
        this.f40974b -= i12;
    }

    @Override // j20.j
    public int read() throws IOException {
        int i11 = this.f40973a.read();
        this.f40974b++;
        return i11;
    }

    @Override // j20.j
    public void t0(int i11) throws IOException {
        this.f40973a.unread(i11);
        this.f40974b--;
    }

    @Override // j20.j
    public byte[] w(int i11) throws IOException {
        byte[] bArr = new byte[i11];
        int i12 = 0;
        do {
            int i13 = read(bArr, i12, i11 - i12);
            if (i13 < 0) {
                throw new EOFException();
            }
            i12 += i13;
        } while (i12 < i11);
        return bArr;
    }

    @Override // j20.j
    public boolean x() throws IOException {
        return peek() == -1;
    }

    @Override // j20.j
    public int read(byte[] bArr) throws IOException {
        int i11 = this.f40973a.read(bArr);
        if (i11 <= 0) {
            return -1;
        }
        this.f40974b += i11;
        return i11;
    }

    @Override // j20.j
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = this.f40973a.read(bArr, i11, i12);
        if (i13 <= 0) {
            return -1;
        }
        this.f40974b += i13;
        return i13;
    }
}
