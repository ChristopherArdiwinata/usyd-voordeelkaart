package c30;

import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Deadline.java */
/* JADX INFO: loaded from: classes5.dex */
public final class q implements Comparable<q> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final b f12224d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f12225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f12226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f12227g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f12228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f12229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f12230c;

    /* JADX INFO: compiled from: Deadline.java */
    private static class b extends c {
        private b() {
        }

        @Override // c30.q.c
        public long a() {
            return System.nanoTime();
        }
    }

    /* JADX INFO: compiled from: Deadline.java */
    public static abstract class c {
        public abstract long a();
    }

    static {
        long nanos = TimeUnit.DAYS.toNanos(36500L);
        f12225e = nanos;
        f12226f = -nanos;
        f12227g = TimeUnit.SECONDS.toNanos(1L);
    }

    private q(c cVar, long j11, boolean z11) {
        this(cVar, cVar.a(), j11, z11);
    }

    public static q a(long j11, TimeUnit timeUnit) {
        return b(j11, timeUnit, f12224d);
    }

    public static q b(long j11, TimeUnit timeUnit, c cVar) {
        c(timeUnit, "units");
        return new q(cVar, timeUnit.toNanos(j11), true);
    }

    private static <T> T c(T t11, Object obj) {
        if (t11 != null) {
            return t11;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    private void d(q qVar) {
        if (this.f12228a == qVar.f12228a) {
            return;
        }
        throw new AssertionError("Tickers (" + this.f12228a + " and " + qVar.f12228a + ") don't match. Custom Ticker should only be used in tests!");
    }

    public static c i() {
        return f12224d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        c cVar = this.f12228a;
        if (cVar != null ? cVar == qVar.f12228a : qVar.f12228a == null) {
            return this.f12229b == qVar.f12229b;
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public int compareTo(q qVar) {
        d(qVar);
        long j11 = this.f12229b - qVar.f12229b;
        if (j11 < 0) {
            return -1;
        }
        return j11 > 0 ? 1 : 0;
    }

    public int hashCode() {
        return Arrays.asList(this.f12228a, Long.valueOf(this.f12229b)).hashCode();
    }

    public boolean j(q qVar) {
        d(qVar);
        return this.f12229b - qVar.f12229b < 0;
    }

    public boolean k() {
        if (!this.f12230c) {
            if (this.f12229b - this.f12228a.a() > 0) {
                return false;
            }
            this.f12230c = true;
        }
        return true;
    }

    public q l(q qVar) {
        d(qVar);
        return j(qVar) ? this : qVar;
    }

    public long m(TimeUnit timeUnit) {
        long jA = this.f12228a.a();
        if (!this.f12230c && this.f12229b - jA <= 0) {
            this.f12230c = true;
        }
        return timeUnit.convert(this.f12229b - jA, TimeUnit.NANOSECONDS);
    }

    public String toString() {
        long jM = m(TimeUnit.NANOSECONDS);
        long jAbs = Math.abs(jM);
        long j11 = f12227g;
        long j12 = jAbs / j11;
        long jAbs2 = Math.abs(jM) % j11;
        StringBuilder sb2 = new StringBuilder();
        if (jM < 0) {
            sb2.append('-');
        }
        sb2.append(j12);
        if (jAbs2 > 0) {
            sb2.append(String.format(Locale.US, ".%09d", Long.valueOf(jAbs2)));
        }
        sb2.append("s from now");
        if (this.f12228a != f12224d) {
            sb2.append(" (ticker=" + this.f12228a + ")");
        }
        return sb2.toString();
    }

    private q(c cVar, long j11, long j12, boolean z11) {
        this.f12228a = cVar;
        long jMin = Math.min(f12225e, Math.max(f12226f, j12));
        this.f12229b = j11 + jMin;
        this.f12230c = z11 && jMin <= 0;
    }
}
