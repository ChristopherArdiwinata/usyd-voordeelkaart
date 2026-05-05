package qo;

import java.io.OutputStream;
import java.util.LinkedList;

/* JADX INFO: compiled from: ByteArrayBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends OutputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f63513f = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f63514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LinkedList<byte[]> f63515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f63516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f63517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f63518e;

    public c() {
        this((a) null);
    }

    private void e() {
        int length = this.f63516c + this.f63517d.length;
        if (length < 0) {
            throw new IllegalStateException("Maximum Java array size (2GB) exceeded by `ByteArrayBuilder`");
        }
        this.f63516c = length;
        int iMax = Math.max(length >> 1, 1000);
        if (iMax > 131072) {
            iMax = 131072;
        }
        this.f63515b.add(this.f63517d);
        this.f63517d = new byte[iMax];
        this.f63518e = 0;
    }

    public void f(int i11) {
        if (this.f63518e >= this.f63517d.length) {
            e();
        }
        byte[] bArr = this.f63517d;
        int i12 = this.f63518e;
        this.f63518e = i12 + 1;
        bArr[i12] = (byte) i11;
    }

    public void g(int i11) {
        int i12 = this.f63518e;
        int i13 = i12 + 2;
        byte[] bArr = this.f63517d;
        if (i13 >= bArr.length) {
            f(i11 >> 16);
            f(i11 >> 8);
            f(i11);
            return;
        }
        int i14 = i12 + 1;
        this.f63518e = i14;
        bArr[i12] = (byte) (i11 >> 16);
        int i15 = i12 + 2;
        this.f63518e = i15;
        bArr[i14] = (byte) (i11 >> 8);
        this.f63518e = i12 + 3;
        bArr[i15] = (byte) i11;
    }

    public void k(int i11) {
        int i12 = this.f63518e;
        int i13 = i12 + 1;
        byte[] bArr = this.f63517d;
        if (i13 >= bArr.length) {
            f(i11 >> 8);
            f(i11);
            return;
        }
        int i14 = i12 + 1;
        this.f63518e = i14;
        bArr[i12] = (byte) (i11 >> 8);
        this.f63518e = i12 + 2;
        bArr[i14] = (byte) i11;
    }

    public void reset() {
        this.f63516c = 0;
        this.f63518e = 0;
        if (this.f63515b.isEmpty()) {
            return;
        }
        this.f63515b.clear();
    }

    public byte[] s() {
        int i11 = this.f63516c + this.f63518e;
        if (i11 == 0) {
            return f63513f;
        }
        byte[] bArr = new byte[i11];
        int i12 = 0;
        for (byte[] bArr2 : this.f63515b) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i12, length);
            i12 += length;
        }
        System.arraycopy(this.f63517d, 0, bArr, i12, this.f63518e);
        int i13 = i12 + this.f63518e;
        if (i13 == i11) {
            if (!this.f63515b.isEmpty()) {
                reset();
            }
            return bArr;
        }
        throw new RuntimeException("Internal error: total len assumed to be " + i11 + ", copied " + i13 + " bytes");
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    public c(a aVar) {
        this(aVar, 500);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) {
        while (true) {
            int iMin = Math.min(this.f63517d.length - this.f63518e, i12);
            if (iMin > 0) {
                System.arraycopy(bArr, i11, this.f63517d, this.f63518e, iMin);
                i11 += iMin;
                this.f63518e += iMin;
                i12 -= iMin;
            }
            if (i12 <= 0) {
                return;
            } else {
                e();
            }
        }
    }

    public c(int i11) {
        this(null, i11);
    }

    public c(a aVar, int i11) {
        this.f63515b = new LinkedList<>();
        this.f63514a = aVar;
        this.f63517d = aVar == null ? new byte[i11 > 131072 ? 131072 : i11] : aVar.a(2);
    }

    @Override // java.io.OutputStream
    public void write(int i11) {
        f(i11);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
    }
}
