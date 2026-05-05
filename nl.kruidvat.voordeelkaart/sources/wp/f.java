package wp;

import android.app.job.JobInfo;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import wp.c;

/* JADX INFO: compiled from: SchedulerConfig.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f {

    /* JADX INFO: compiled from: SchedulerConfig.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private zp.a f84568a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<np.f, b> f84569b = new HashMap();

        public a a(np.f fVar, b bVar) {
            this.f84569b.put(fVar, bVar);
            return this;
        }

        public f b() {
            if (this.f84568a == null) {
                throw new NullPointerException("missing required property: clock");
            }
            if (this.f84569b.keySet().size() < np.f.values().length) {
                throw new IllegalStateException("Not all priorities have been configured");
            }
            Map<np.f, b> map = this.f84569b;
            this.f84569b = new HashMap();
            return f.d(this.f84568a, map);
        }

        public a c(zp.a aVar) {
            this.f84568a = aVar;
            return this;
        }
    }

    /* JADX INFO: compiled from: SchedulerConfig.java */
    public static abstract class b {

        /* JADX INFO: compiled from: SchedulerConfig.java */
        public static abstract class a {
            public abstract b a();

            public abstract a b(long j11);

            public abstract a c(Set<c> set);

            public abstract a d(long j11);
        }

        public static a a() {
            return new c.b().c(Collections.EMPTY_SET);
        }

        abstract long b();

        abstract Set<c> c();

        abstract long d();
    }

    /* JADX INFO: compiled from: SchedulerConfig.java */
    public enum c {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    private long a(int i11, long j11) {
        return (long) (Math.pow(3.0d, i11 - 1) * j11 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j11 > 1 ? j11 : 2L) * ((long) r7))));
    }

    public static a b() {
        return new a();
    }

    static f d(zp.a aVar, Map<np.f, b> map) {
        return new wp.b(aVar, map);
    }

    public static f f(zp.a aVar) {
        return b().a(np.f.DEFAULT, b.a().b(30000L).d(86400000L).a()).a(np.f.HIGHEST, b.a().b(1000L).d(86400000L).a()).a(np.f.VERY_LOW, b.a().b(86400000L).d(86400000L).c(i(c.DEVICE_IDLE)).a()).c(aVar).b();
    }

    private static <T> Set<T> i(T... tArr) {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(tArr)));
    }

    private void j(JobInfo.Builder builder, Set<c> set) {
        if (set.contains(c.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (set.contains(c.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (set.contains(c.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
    }

    public JobInfo.Builder c(JobInfo.Builder builder, np.f fVar, long j11, int i11) {
        builder.setMinimumLatency(g(fVar, j11, i11));
        j(builder, h().get(fVar).c());
        return builder;
    }

    abstract zp.a e();

    public long g(np.f fVar, long j11, int i11) {
        long jA = j11 - e().a();
        b bVar = h().get(fVar);
        return Math.min(Math.max(a(i11, bVar.b()), jA), bVar.d());
    }

    abstract Map<np.f, b> h();
}
