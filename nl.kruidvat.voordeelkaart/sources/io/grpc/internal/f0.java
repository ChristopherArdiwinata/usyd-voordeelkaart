package io.grpc.internal;

import io.grpc.internal.j;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ExponentialBackoffPolicy.java */
/* JADX INFO: loaded from: classes5.dex */
public final class f0 implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Random f39033a = new Random();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f39034b = TimeUnit.SECONDS.toNanos(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f39035c = TimeUnit.MINUTES.toNanos(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f39036d = 1.6d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f39037e = 0.2d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f39038f = this.f39034b;

    /* JADX INFO: compiled from: ExponentialBackoffPolicy.java */
    public static final class a implements j.a {
        @Override // io.grpc.internal.j.a
        public j get() {
            return new f0();
        }
    }

    private long b(double d11, double d12) {
        ct.o.d(d12 >= d11);
        return (long) ((this.f39033a.nextDouble() * (d12 - d11)) + d11);
    }

    @Override // io.grpc.internal.j
    public long a() {
        long j11 = this.f39038f;
        double d11 = j11;
        this.f39038f = Math.min((long) (this.f39036d * d11), this.f39035c);
        double d12 = this.f39037e;
        return j11 + b((-d12) * d11, d12 * d11);
    }
}
