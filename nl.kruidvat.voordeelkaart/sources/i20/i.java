package i20;

import android.util.Log;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: ScratchFileBuffer.java */
/* JADX INFO: loaded from: classes5.dex */
class i implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f36499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h f36500b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f36502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f36503e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f36504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f36505g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f36501c = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f36506h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f36507i = new int[16];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f36508j = 0;

    i(h hVar) throws IOException {
        hVar.e();
        this.f36500b = hVar;
        this.f36499a = hVar.z();
        e();
    }

    private void e() throws IOException {
        int i11 = this.f36508j;
        int i12 = i11 + 1;
        int[] iArr = this.f36507i;
        if (i12 >= iArr.length) {
            int length = iArr.length * 2;
            if (length < iArr.length) {
                if (iArr.length == Integer.MAX_VALUE) {
                    throw new IOException("Maximum buffer size reached.");
                }
                length = Integer.MAX_VALUE;
            }
            int[] iArr2 = new int[length];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f36507i = iArr2;
        }
        int iU = this.f36500b.u();
        int[] iArr3 = this.f36507i;
        int i13 = this.f36508j;
        iArr3[i13] = iU;
        this.f36502d = i13;
        int i14 = this.f36499a;
        this.f36503e = ((long) i13) * ((long) i14);
        this.f36508j = i13 + 1;
        this.f36504f = new byte[i14];
        this.f36505g = 0;
    }

    private void f() throws IOException {
        h hVar = this.f36500b;
        if (hVar == null) {
            throw new IOException("Buffer already closed");
        }
        hVar.e();
    }

    private boolean g(boolean z11) throws IOException {
        if (this.f36505g >= this.f36499a) {
            if (this.f36506h) {
                this.f36500b.I(this.f36507i[this.f36502d], this.f36504f);
                this.f36506h = false;
            }
            int i11 = this.f36502d;
            if (i11 + 1 < this.f36508j) {
                h hVar = this.f36500b;
                int[] iArr = this.f36507i;
                int i12 = i11 + 1;
                this.f36502d = i12;
                this.f36504f = hVar.E(iArr[i12]);
                this.f36503e = ((long) this.f36502d) * ((long) this.f36499a);
                this.f36505g = 0;
            } else {
                if (!z11) {
                    return false;
                }
                e();
            }
        }
        return true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        h hVar = this.f36500b;
        if (hVar != null) {
            hVar.A(this.f36507i, 0, this.f36508j);
            this.f36500b = null;
            this.f36507i = null;
            this.f36504f = null;
            this.f36503e = 0L;
            this.f36502d = -1;
            this.f36505g = 0;
            this.f36501c = 0L;
        }
    }

    protected void finalize() throws Throwable {
        try {
            if (this.f36500b != null && c20.a.b()) {
                Log.d("PdfBox-Android", "ScratchFileBuffer not closed!");
            }
            close();
            super.finalize();
        } catch (Throwable th2) {
            super.finalize();
            throw th2;
        }
    }

    @Override // i20.f
    public long getPosition() throws IOException {
        f();
        return this.f36503e + ((long) this.f36505g);
    }

    @Override // i20.f
    public boolean isClosed() {
        return this.f36500b == null;
    }

    @Override // i20.f
    public void j1(int i11) throws IOException {
        seek((this.f36503e + ((long) this.f36505g)) - ((long) i11));
    }

    @Override // i20.f
    public long length() throws IOException {
        return this.f36501c;
    }

    @Override // i20.f
    public int peek() throws IOException {
        int i11 = read();
        if (i11 != -1) {
            j1(1);
        }
        return i11;
    }

    @Override // i20.f
    public int read() throws IOException {
        f();
        if (this.f36503e + ((long) this.f36505g) >= this.f36501c) {
            return -1;
        }
        if (!g(false)) {
            throw new IOException("Unexpectedly no bytes available for read in buffer.");
        }
        byte[] bArr = this.f36504f;
        int i11 = this.f36505g;
        this.f36505g = i11 + 1;
        return bArr[i11] & 255;
    }

    @Override // i20.f
    public void seek(long j11) throws IOException {
        f();
        if (j11 > this.f36501c) {
            throw new EOFException();
        }
        if (j11 < 0) {
            throw new IOException("Negative seek offset: " + j11);
        }
        long j12 = this.f36503e;
        if (j11 >= j12 && j11 <= ((long) this.f36499a) + j12) {
            this.f36505g = (int) (j11 - j12);
            return;
        }
        if (this.f36506h) {
            this.f36500b.I(this.f36507i[this.f36502d], this.f36504f);
            this.f36506h = false;
        }
        int i11 = this.f36499a;
        int i12 = (int) (j11 / ((long) i11));
        if (j11 % ((long) i11) == 0 && j11 == this.f36501c) {
            i12--;
        }
        this.f36504f = this.f36500b.E(this.f36507i[i12]);
        this.f36502d = i12;
        long j13 = ((long) i12) * ((long) this.f36499a);
        this.f36503e = j13;
        this.f36505g = (int) (j11 - j13);
    }

    @Override // i20.f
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

    @Override // i20.g
    public void write(int i11) throws IOException {
        f();
        g(true);
        byte[] bArr = this.f36504f;
        int i12 = this.f36505g;
        int i13 = i12 + 1;
        this.f36505g = i13;
        bArr[i12] = (byte) i11;
        this.f36506h = true;
        long j11 = this.f36503e;
        if (((long) i13) + j11 > this.f36501c) {
            this.f36501c = j11 + ((long) i13);
        }
    }

    @Override // i20.f
    public boolean x() throws IOException {
        f();
        return this.f36503e + ((long) this.f36505g) >= this.f36501c;
    }

    @Override // i20.f
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // i20.f
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        f();
        long j11 = this.f36503e;
        int i13 = this.f36505g;
        long j12 = ((long) i13) + j11;
        long j13 = this.f36501c;
        if (j12 >= j13) {
            return -1;
        }
        int iMin = (int) Math.min(i12, j13 - (j11 + ((long) i13)));
        int i14 = 0;
        while (iMin > 0) {
            if (g(false)) {
                int iMin2 = Math.min(iMin, this.f36499a - this.f36505g);
                System.arraycopy(this.f36504f, this.f36505g, bArr, i11, iMin2);
                this.f36505g += iMin2;
                i14 += iMin2;
                i11 += iMin2;
                iMin -= iMin2;
            } else {
                throw new IOException("Unexpectedly no bytes available for read in buffer.");
            }
        }
        return i14;
    }

    @Override // i20.g
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // i20.g
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        f();
        while (i12 > 0) {
            g(true);
            int iMin = Math.min(i12, this.f36499a - this.f36505g);
            System.arraycopy(bArr, i11, this.f36504f, this.f36505g, iMin);
            this.f36505g += iMin;
            this.f36506h = true;
            i11 += iMin;
            i12 -= iMin;
        }
        long j11 = this.f36503e;
        int i13 = this.f36505g;
        if (((long) i13) + j11 > this.f36501c) {
            this.f36501c = j11 + ((long) i13);
        }
    }
}
