package yx;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import kq.j;
import kq.q;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final j f91230c = new j("StreamingFormatChecker", "");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedList f91231a = new LinkedList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f91232b = -1;

    public void a(@NonNull xx.a aVar) {
        if (aVar.e() != -1) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f91231a.add(Long.valueOf(jElapsedRealtime));
        if (this.f91231a.size() > 5) {
            this.f91231a.removeFirst();
        }
        if (this.f91231a.size() != 5 || jElapsedRealtime - ((Long) q.l((Long) this.f91231a.peekFirst())).longValue() >= 5000) {
            return;
        }
        long j11 = this.f91232b;
        if (j11 == -1 || jElapsedRealtime - j11 >= TimeUnit.SECONDS.toMillis(5L)) {
            this.f91232b = jElapsedRealtime;
            f91230c.f("StreamingFormatChecker", "ML Kit has detected that you seem to pass camera frames to the detector as a Bitmap object. This is inefficient. Please use YUV_420_888 format for camera2 API or NV21 format for (legacy) camera API and directly pass down the byte array to ML Kit.");
        }
    }
}
