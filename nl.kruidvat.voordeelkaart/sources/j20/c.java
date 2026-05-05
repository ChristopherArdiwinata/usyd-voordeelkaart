package j20;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: EndstreamOutputStream.java */
/* JADX INFO: loaded from: classes5.dex */
class c extends BufferedOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f40969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f40970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f40972d;

    c(OutputStream outputStream) {
        super(outputStream);
        this.f40969a = false;
        this.f40970b = false;
        this.f40971c = 0;
        this.f40972d = true;
    }

    @Override // java.io.BufferedOutputStream, java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public synchronized void flush() throws IOException {
        try {
            if (this.f40969a && !this.f40970b) {
                super.write(13);
                this.f40971c++;
            }
            this.f40969a = false;
            this.f40970b = false;
            super.flush();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.BufferedOutputStream, java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(byte[] bArr, int i11, int i12) throws IOException {
        try {
            if (this.f40971c == 0 && i12 > 10) {
                this.f40972d = false;
                for (int i13 = 0; i13 < 10; i13++) {
                    byte b11 = bArr[i13];
                    if (b11 >= 9 && (b11 <= 10 || b11 >= 32 || b11 == 13)) {
                    }
                    this.f40972d = true;
                    break;
                }
            }
            if (this.f40972d) {
                if (this.f40969a) {
                    this.f40969a = false;
                    if (!this.f40970b && i12 == 1 && bArr[i11] == 10) {
                        return;
                    } else {
                        super.write(13);
                    }
                }
                if (this.f40970b) {
                    super.write(10);
                    this.f40970b = false;
                }
                if (i12 > 0) {
                    byte b12 = bArr[(i11 + i12) - 1];
                    if (b12 == 13) {
                        this.f40969a = true;
                        i12--;
                    } else if (b12 == 10) {
                        this.f40970b = true;
                        int i14 = i12 - 1;
                        if (i14 <= 0 || bArr[(i11 + i14) - 1] != 13) {
                            i12 = i14;
                        } else {
                            this.f40969a = true;
                            i12 -= 2;
                        }
                    }
                }
            }
            super.write(bArr, i11, i12);
            this.f40971c += i12;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
