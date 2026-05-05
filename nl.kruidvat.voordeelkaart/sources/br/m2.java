package br;

import androidx.annotation.NonNull;
import java.io.OutputStream;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class m2 extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f10996a = 0;

    m2() {
    }

    final long e() {
        return this.f10996a;
    }

    @Override // java.io.OutputStream
    public final void write(int i11) {
        this.f10996a++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f10996a += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(@NonNull byte[] bArr, int i11, int i12) {
        int length;
        int i13;
        if (i11 >= 0 && i11 <= (length = bArr.length) && i12 >= 0 && (i13 = i11 + i12) <= length && i13 >= 0) {
            this.f10996a += (long) i12;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
