package io.grpc.internal;

import io.grpc.s;

/* JADX INFO: compiled from: ForwardingNameResolver.java */
/* JADX INFO: loaded from: classes5.dex */
abstract class n0 extends io.grpc.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.grpc.s f39348a;

    n0(io.grpc.s sVar) {
        ct.o.o(sVar, "delegate can not be null");
        this.f39348a = sVar;
    }

    @Override // io.grpc.s
    public String a() {
        return this.f39348a.a();
    }

    @Override // io.grpc.s
    public void b() {
        this.f39348a.b();
    }

    @Override // io.grpc.s
    public void c() {
        this.f39348a.c();
    }

    @Override // io.grpc.s
    public void d(s.e eVar) {
        this.f39348a.d(eVar);
    }

    @Override // io.grpc.s
    @Deprecated
    public void e(s.f fVar) {
        this.f39348a.e(fVar);
    }

    public String toString() {
        return ct.i.c(this).d("delegate", this.f39348a).toString();
    }
}
