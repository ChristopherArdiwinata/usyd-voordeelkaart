package fo;

import android.os.SystemClock;

/* JADX INFO: compiled from: LogTime.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final double f30550a = 1.0d / Math.pow(10.0d, 6.0d);

    public static double a(long j11) {
        return (b() - j11) * f30550a;
    }

    public static long b() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
