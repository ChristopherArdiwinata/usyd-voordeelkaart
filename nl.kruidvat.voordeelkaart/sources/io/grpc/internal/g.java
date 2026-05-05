package io.grpc.internal;

import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: AtomicBackoff.java */
/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f39047c = Logger.getLogger(g.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f39048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicLong f39049b;

    /* JADX INFO: compiled from: AtomicBackoff.java */
    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f39050a;

        public void a() {
            long j11 = this.f39050a;
            long jMax = Math.max(2 * j11, j11);
            if (g.this.f39049b.compareAndSet(this.f39050a, jMax)) {
                g.f39047c.log(Level.WARNING, "Increased {0} to {1}", new Object[]{g.this.f39048a, Long.valueOf(jMax)});
            }
        }

        public long b() {
            return this.f39050a;
        }

        private b(long j11) {
            this.f39050a = j11;
        }
    }

    public g(String str, long j11) {
        AtomicLong atomicLong = new AtomicLong();
        this.f39049b = atomicLong;
        ct.o.e(j11 > 0, "value must be positive");
        this.f39048a = str;
        atomicLong.set(j11);
    }

    public b d() {
        return new b(this.f39049b.get());
    }
}
