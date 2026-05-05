package io.grpc.internal;

import java.io.InputStream;

/* JADX INFO: compiled from: ForwardingClientStream.java */
/* JADX INFO: loaded from: classes5.dex */
abstract class i0 implements r {
    i0() {
    }

    @Override // io.grpc.internal.p2
    public boolean a() {
        return p().a();
    }

    @Override // io.grpc.internal.p2
    public void b(c30.l lVar) {
        p().b(lVar);
    }

    @Override // io.grpc.internal.r
    public void c(io.grpc.x xVar) {
        p().c(xVar);
    }

    @Override // io.grpc.internal.p2
    public void d(InputStream inputStream) {
        p().d(inputStream);
    }

    @Override // io.grpc.internal.p2
    public void e(int i11) {
        p().e(i11);
    }

    @Override // io.grpc.internal.r
    public void f(int i11) {
        p().f(i11);
    }

    @Override // io.grpc.internal.p2
    public void flush() {
        p().flush();
    }

    @Override // io.grpc.internal.r
    public void g(int i11) {
        p().g(i11);
    }

    @Override // io.grpc.internal.r
    public void h(c30.q qVar) {
        p().h(qVar);
    }

    @Override // io.grpc.internal.p2
    public void i() {
        p().i();
    }

    @Override // io.grpc.internal.r
    public void j(boolean z11) {
        p().j(z11);
    }

    @Override // io.grpc.internal.r
    public void k(c30.s sVar) {
        p().k(sVar);
    }

    @Override // io.grpc.internal.r
    public void l(String str) {
        p().l(str);
    }

    @Override // io.grpc.internal.r
    public void m(x0 x0Var) {
        p().m(x0Var);
    }

    @Override // io.grpc.internal.r
    public void n() {
        p().n();
    }

    @Override // io.grpc.internal.r
    public void o(s sVar) {
        p().o(sVar);
    }

    protected abstract r p();

    public String toString() {
        return ct.i.c(this).d("delegate", p()).toString();
    }
}
