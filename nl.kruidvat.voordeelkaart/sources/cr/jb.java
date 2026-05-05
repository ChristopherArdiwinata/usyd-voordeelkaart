package cr;

import android.os.SystemClock;
import java.io.Closeable;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public class jb implements Closeable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Map f22135h = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f22138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f22139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f22140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f22141f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f22142g;

    private jb(String str) {
        this.f22141f = 2147483647L;
        this.f22142g = -2147483648L;
        this.f22136a = str;
    }

    private final void e() {
        this.f22137b = 0;
        this.f22138c = 0.0d;
        this.f22139d = 0L;
        this.f22141f = 2147483647L;
        this.f22142g = -2147483648L;
    }

    public static jb s(String str) {
        jc.a();
        if (!jc.b()) {
            return hb.f22066i;
        }
        Map map = f22135h;
        if (map.get("detectorTaskWithResource#run") == null) {
            map.put("detectorTaskWithResource#run", new jb("detectorTaskWithResource#run"));
        }
        return (jb) map.get("detectorTaskWithResource#run");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j11 = this.f22139d;
        if (j11 == 0) {
            throw new IllegalStateException("Did you forget to call start()?");
        }
        k(j11);
    }

    public jb f() {
        this.f22139d = SystemClock.elapsedRealtimeNanos() / 1000;
        return this;
    }

    public void g(long j11) {
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        long j12 = this.f22140e;
        if (j12 != 0 && jElapsedRealtimeNanos - j12 >= 1000000) {
            e();
        }
        this.f22140e = jElapsedRealtimeNanos;
        this.f22137b++;
        this.f22138c += j11;
        this.f22141f = Math.min(this.f22141f, j11);
        this.f22142g = Math.max(this.f22142g, j11);
        if (this.f22137b % 50 == 0) {
            String.format(Locale.US, "[%s] cur=%dus, counts=%d, min=%dus, max=%dus, avg=%dus", this.f22136a, Long.valueOf(j11), Integer.valueOf(this.f22137b), Long.valueOf(this.f22141f), Long.valueOf(this.f22142g), Integer.valueOf((int) (this.f22138c / ((double) this.f22137b))));
            jc.a();
        }
        if (this.f22137b % 500 == 0) {
            e();
        }
    }

    public void k(long j11) {
        g((SystemClock.elapsedRealtimeNanos() / 1000) - j11);
    }
}
