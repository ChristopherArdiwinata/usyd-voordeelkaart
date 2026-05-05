package io.grpc.internal;

import io.grpc.x;
import java.util.Set;

/* JADX INFO: compiled from: RetryPolicy.java */
/* JADX INFO: loaded from: classes5.dex */
final class d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f39000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f39001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f39002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final double f39003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Long f39004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Set<x.b> f39005f;

    d2(int i11, long j11, long j12, double d11, Long l11, Set<x.b> set) {
        this.f39000a = i11;
        this.f39001b = j11;
        this.f39002c = j12;
        this.f39003d = d11;
        this.f39004e = l11;
        this.f39005f = dt.m.l(set);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d2)) {
            return false;
        }
        d2 d2Var = (d2) obj;
        return this.f39000a == d2Var.f39000a && this.f39001b == d2Var.f39001b && this.f39002c == d2Var.f39002c && Double.compare(this.f39003d, d2Var.f39003d) == 0 && ct.k.a(this.f39004e, d2Var.f39004e) && ct.k.a(this.f39005f, d2Var.f39005f);
    }

    public int hashCode() {
        return ct.k.b(Integer.valueOf(this.f39000a), Long.valueOf(this.f39001b), Long.valueOf(this.f39002c), Double.valueOf(this.f39003d), this.f39004e, this.f39005f);
    }

    public String toString() {
        return ct.i.c(this).b("maxAttempts", this.f39000a).c("initialBackoffNanos", this.f39001b).c("maxBackoffNanos", this.f39002c).a("backoffMultiplier", this.f39003d).d("perAttemptRecvTimeoutNanos", this.f39004e).d("retryableStatusCodes", this.f39005f).toString();
    }
}
