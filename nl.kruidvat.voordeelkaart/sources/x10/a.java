package x10;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: BufferedRandomAccessFile.java */
/* JADX INFO: loaded from: classes5.dex */
public class a extends RandomAccessFile {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f85087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f85088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f85089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f85090d;

    public a(File file, String str, int i11) throws FileNotFoundException {
        super(file, str);
        this.f85088b = 0;
        this.f85089c = 0;
        this.f85090d = 0L;
        this.f85087a = new byte[i11];
    }

    private int e() throws IOException {
        int i11 = super.read(this.f85087a);
        if (i11 >= 0) {
            this.f85090d += (long) i11;
            this.f85088b = i11;
            this.f85089c = 0;
        }
        return i11;
    }

    private void f() throws IOException {
        this.f85088b = 0;
        this.f85089c = 0;
        this.f85090d = super.getFilePointer();
    }

    @Override // java.io.RandomAccessFile
    public long getFilePointer() throws IOException {
        return (this.f85090d - ((long) this.f85088b)) + ((long) this.f85089c);
    }

    @Override // java.io.RandomAccessFile
    public final int read() throws IOException {
        if ((this.f85089c >= this.f85088b && e() < 0) || this.f85088b == 0) {
            return -1;
        }
        byte[] bArr = this.f85087a;
        int i11 = this.f85089c;
        this.f85089c = i11 + 1;
        return (bArr[i11] + 256) & 255;
    }

    @Override // java.io.RandomAccessFile
    public void seek(long j11) throws IOException {
        int i11;
        int i12 = (int) (this.f85090d - j11);
        if (i12 >= 0 && i12 <= (i11 = this.f85088b)) {
            this.f85089c = i11 - i12;
        } else {
            super.seek(j11);
            f();
        }
    }

    @Override // java.io.RandomAccessFile
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = 0;
        while (true) {
            int i14 = this.f85088b;
            int i15 = this.f85089c;
            int i16 = i14 - i15;
            if (i12 <= i16) {
                System.arraycopy(this.f85087a, i15, bArr, i11, i12);
                this.f85089c += i12;
                return i13 + i12;
            }
            System.arraycopy(this.f85087a, i15, bArr, i11, i16);
            i13 += i16;
            this.f85089c += i16;
            if (e() <= 0) {
                if (i13 == 0) {
                    return -1;
                }
                return i13;
            }
            i11 += i16;
            i12 -= i16;
        }
    }
}
