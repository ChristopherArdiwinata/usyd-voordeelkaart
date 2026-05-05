package cr;

import androidx.annotation.NonNull;
import java.io.OutputStream;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
final class g extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f22005a = 0;

    g() {
    }

    final long e() {
        return this.f22005a;
    }

    @Override // java.io.OutputStream
    public final void write(int i11) {
        this.f22005a++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f22005a += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(@NonNull byte[] bArr, int i11, int i12) {
        int length;
        int i13;
        if (i11 >= 0 && i11 <= (length = bArr.length) && i12 >= 0 && (i13 = i11 + i12) <= length && i13 >= 0) {
            this.f22005a += (long) i12;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
