package io.grpc.internal;

import io.grpc.x;
import java.util.Set;

/* JADX INFO: compiled from: HedgingPolicy.java */
/* JADX INFO: loaded from: classes5.dex */
final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f39511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f39512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Set<x.b> f39513c;

    t0(int i11, long j11, Set<x.b> set) {
        this.f39511a = i11;
        this.f39512b = j11;
        this.f39513c = dt.m.l(set);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t0.class == obj.getClass()) {
            t0 t0Var = (t0) obj;
            if (this.f39511a == t0Var.f39511a && this.f39512b == t0Var.f39512b && ct.k.a(this.f39513c, t0Var.f39513c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ct.k.b(Integer.valueOf(this.f39511a), Long.valueOf(this.f39512b), this.f39513c);
    }

    public String toString() {
        return ct.i.c(this).b("maxAttempts", this.f39511a).c("hedgingDelayNanos", this.f39512b).d("nonFatalStatusCodes", this.f39513c).toString();
    }
}
