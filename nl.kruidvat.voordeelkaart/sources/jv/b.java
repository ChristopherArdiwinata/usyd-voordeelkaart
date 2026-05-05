package jv;

import androidx.annotation.NonNull;
import java.io.OutputStream;

/* JADX INFO: compiled from: LengthCountingOutputStream.java */
/* JADX INFO: loaded from: classes4.dex */
final class b extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f42749a = 0;

    b() {
    }

    long e() {
        return this.f42749a;
    }

    @Override // java.io.OutputStream
    public void write(int i11) {
        this.f42749a++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.f42749a += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] bArr, int i11, int i12) {
        int i13;
        if (i11 >= 0 && i11 <= bArr.length && i12 >= 0 && (i13 = i11 + i12) <= bArr.length && i13 >= 0) {
            this.f42749a += (long) i12;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
