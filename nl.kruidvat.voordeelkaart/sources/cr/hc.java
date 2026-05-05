package cr;

import android.os.SystemClock;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class hc {
    public static void a(wb wbVar, int i11, int i12, long j11, int i13, int i14, int i15, int i16) {
        wbVar.c(b(i11, i12, j11, i13, i14, i15, i16), e8.INPUT_IMAGE_CONSTRUCTION);
    }

    private static gc b(int i11, int i12, long j11, int i13, int i14, int i15, int i16) {
        return new gc(i11, i12, i15, i13, i14, SystemClock.elapsedRealtime() - j11, i16);
    }
}
