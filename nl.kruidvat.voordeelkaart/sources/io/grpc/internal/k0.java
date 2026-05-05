package io.grpc.internal;

import io.grpc.internal.k1;
import io.grpc.internal.t;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ForwardingConnectionClientTransport.java */
/* JADX INFO: loaded from: classes5.dex */
abstract class k0 implements w {
    k0() {
    }

    protected abstract w a();

    @Override // io.grpc.internal.k1
    public void b(io.grpc.x xVar) {
        a().b(xVar);
    }

    @Override // io.grpc.internal.t
    public r c(c30.h0<?, ?> h0Var, io.grpc.r rVar, io.grpc.b bVar, io.grpc.c[] cVarArr) {
        return a().c(h0Var, rVar, bVar, cVarArr);
    }

    @Override // c30.e0
    public c30.c0 d() {
        return a().d();
    }

    @Override // io.grpc.internal.t
    public void e(t.a aVar, Executor executor) {
        a().e(aVar, executor);
    }

    @Override // io.grpc.internal.k1
    public void f(io.grpc.x xVar) {
        a().f(xVar);
    }

    @Override // io.grpc.internal.k1
    public Runnable g(k1.a aVar) {
        return a().g(aVar);
    }

    @Override // io.grpc.internal.w
    public io.grpc.a getAttributes() {
        return a().getAttributes();
    }

    public String toString() {
        return ct.i.c(this).d("delegate", a()).toString();
    }
}
