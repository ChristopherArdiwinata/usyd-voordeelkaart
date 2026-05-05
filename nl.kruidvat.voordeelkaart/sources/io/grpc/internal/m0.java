package io.grpc.internal;

/* JADX INFO: compiled from: ForwardingManagedChannel.java */
/* JADX INFO: loaded from: classes5.dex */
abstract class m0 extends c30.g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c30.g0 f39323a;

    m0(c30.g0 g0Var) {
        this.f39323a = g0Var;
    }

    @Override // c30.b
    public String a() {
        return this.f39323a.a();
    }

    @Override // c30.b
    public <RequestT, ResponseT> c30.e<RequestT, ResponseT> h(c30.h0<RequestT, ResponseT> h0Var, io.grpc.b bVar) {
        return this.f39323a.h(h0Var, bVar);
    }

    @Override // c30.g0
    public void i() {
        this.f39323a.i();
    }

    @Override // c30.g0
    public c30.n j(boolean z11) {
        return this.f39323a.j(z11);
    }

    @Override // c30.g0
    public void k(c30.n nVar, Runnable runnable) {
        this.f39323a.k(nVar, runnable);
    }

    @Override // c30.g0
    public c30.g0 l() {
        return this.f39323a.l();
    }

    public String toString() {
        return ct.i.c(this).d("delegate", this.f39323a).toString();
    }
}
