package com.bumptech.glide.load.resource.bitmap;

import androidx.annotation.NonNull;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: RecyclableBufferedInputStream.java */
/* JADX INFO: loaded from: classes3.dex */
public class c0 extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile byte[] f14306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f14307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final mn.b f14311f;

    /* JADX INFO: compiled from: RecyclableBufferedInputStream.java */
    static class a extends IOException {
        a(String str) {
            super(str);
        }
    }

    public c0(@NonNull InputStream inputStream, @NonNull mn.b bVar) {
        this(inputStream, bVar, WXMediaMessage.THUMB_LENGTH_LIMIT);
    }

    private int e(InputStream inputStream, byte[] bArr) throws IOException {
        int i11 = this.f14309d;
        if (i11 != -1) {
            int i12 = this.f14310e - i11;
            int i13 = this.f14308c;
            if (i12 < i13) {
                if (i11 == 0 && i13 > bArr.length && this.f14307b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i13) {
                        i13 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f14311f.c(i13, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f14306a = bArr2;
                    this.f14311f.put(bArr);
                    bArr = bArr2;
                } else if (i11 > 0) {
                    System.arraycopy(bArr, i11, bArr, 0, bArr.length - i11);
                }
                int i14 = this.f14310e - this.f14309d;
                this.f14310e = i14;
                this.f14309d = 0;
                this.f14307b = 0;
                int i15 = inputStream.read(bArr, i14, bArr.length - i14);
                int i16 = this.f14310e;
                if (i15 > 0) {
                    i16 += i15;
                }
                this.f14307b = i16;
                return i15;
            }
        }
        int i17 = inputStream.read(bArr);
        if (i17 > 0) {
            this.f14309d = -1;
            this.f14310e = 0;
            this.f14307b = i17;
        }
        return i17;
    }

    private static IOException k() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f14306a == null || inputStream == null) {
            throw k();
        }
        return (this.f14307b - this.f14310e) + inputStream.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f14306a != null) {
            this.f14311f.put(this.f14306a);
            this.f14306a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public synchronized void f() {
        this.f14308c = this.f14306a.length;
    }

    public synchronized void g() {
        if (this.f14306a != null) {
            this.f14311f.put(this.f14306a);
            this.f14306a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i11) {
        this.f14308c = Math.max(this.f14308c, i11);
        this.f14309d = this.f14310e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        byte[] bArr = this.f14306a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            throw k();
        }
        if (this.f14310e >= this.f14307b && e(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f14306a && (bArr = this.f14306a) == null) {
            throw k();
        }
        int i11 = this.f14307b;
        int i12 = this.f14310e;
        if (i11 - i12 <= 0) {
            return -1;
        }
        this.f14310e = i12 + 1;
        return bArr[i12] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        if (this.f14306a == null) {
            throw new IOException("Stream is closed");
        }
        int i11 = this.f14309d;
        if (-1 == i11) {
            throw new a("Mark has been invalidated, pos: " + this.f14310e + " markLimit: " + this.f14308c);
        }
        this.f14310e = i11;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j11) throws IOException {
        if (j11 < 1) {
            return 0L;
        }
        byte[] bArr = this.f14306a;
        if (bArr == null) {
            throw k();
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            throw k();
        }
        int i11 = this.f14307b;
        int i12 = this.f14310e;
        if (i11 - i12 >= j11) {
            this.f14310e = (int) (((long) i12) + j11);
            return j11;
        }
        long j12 = ((long) i11) - ((long) i12);
        this.f14310e = i11;
        if (this.f14309d == -1 || j11 > this.f14308c) {
            long jSkip = inputStream.skip(j11 - j12);
            if (jSkip > 0) {
                this.f14309d = -1;
            }
            return j12 + jSkip;
        }
        if (e(inputStream, bArr) == -1) {
            return j12;
        }
        int i13 = this.f14307b;
        int i14 = this.f14310e;
        if (i13 - i14 >= j11 - j12) {
            this.f14310e = (int) ((((long) i14) + j11) - j12);
            return j11;
        }
        long j13 = (j12 + ((long) i13)) - ((long) i14);
        this.f14310e = i13;
        return j13;
    }

    c0(@NonNull InputStream inputStream, @NonNull mn.b bVar, int i11) {
        super(inputStream);
        this.f14309d = -1;
        this.f14311f = bVar;
        this.f14306a = (byte[]) bVar.c(i11, byte[].class);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(@NonNull byte[] bArr, int i11, int i12) throws IOException {
        int i13;
        int i14;
        byte[] bArr2 = this.f14306a;
        if (bArr2 == null) {
            throw k();
        }
        if (i12 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream != null) {
            int i15 = this.f14310e;
            int i16 = this.f14307b;
            if (i15 < i16) {
                int i17 = i16 - i15 >= i12 ? i12 : i16 - i15;
                System.arraycopy(bArr2, i15, bArr, i11, i17);
                this.f14310e += i17;
                if (i17 == i12 || inputStream.available() == 0) {
                    return i17;
                }
                i11 += i17;
                i13 = i12 - i17;
            } else {
                i13 = i12;
            }
            while (true) {
                if (this.f14309d == -1 && i13 >= bArr2.length) {
                    i14 = inputStream.read(bArr, i11, i13);
                    if (i14 == -1) {
                        return i13 != i12 ? i12 - i13 : -1;
                    }
                } else {
                    if (e(inputStream, bArr2) == -1) {
                        return i13 != i12 ? i12 - i13 : -1;
                    }
                    if (bArr2 != this.f14306a && (bArr2 = this.f14306a) == null) {
                        throw k();
                    }
                    int i18 = this.f14307b;
                    int i19 = this.f14310e;
                    i14 = i18 - i19 >= i13 ? i13 : i18 - i19;
                    System.arraycopy(bArr2, i19, bArr, i11, i14);
                    this.f14310e += i14;
                }
                i13 -= i14;
                if (i13 == 0) {
                    return i12;
                }
                if (inputStream.available() == 0) {
                    return i12 - i13;
                }
                i11 += i14;
            }
        } else {
            throw k();
        }
    }
}
