package io.grpc.internal;

import io.grpc.n;

/* JADX INFO: compiled from: PickSubchannelArgsImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public final class w1 extends n.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.grpc.b f39575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.grpc.r f39576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c30.h0<?, ?> f39577c;

    public w1(c30.h0<?, ?> h0Var, io.grpc.r rVar, io.grpc.b bVar) {
        this.f39577c = (c30.h0) ct.o.o(h0Var, "method");
        this.f39576b = (io.grpc.r) ct.o.o(rVar, "headers");
        this.f39575a = (io.grpc.b) ct.o.o(bVar, "callOptions");
    }

    @Override // io.grpc.n.g
    public io.grpc.b a() {
        return this.f39575a;
    }

    @Override // io.grpc.n.g
    public io.grpc.r b() {
        return this.f39576b;
    }

    @Override // io.grpc.n.g
    public c30.h0<?, ?> c() {
        return this.f39577c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && w1.class == obj.getClass()) {
            w1 w1Var = (w1) obj;
            if (ct.k.a(this.f39575a, w1Var.f39575a) && ct.k.a(this.f39576b, w1Var.f39576b) && ct.k.a(this.f39577c, w1Var.f39577c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ct.k.b(this.f39575a, this.f39576b, this.f39577c);
    }

    public final String toString() {
        return "[method=" + this.f39577c + " headers=" + this.f39576b + " callOptions=" + this.f39575a + "]";
    }
}
