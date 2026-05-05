package j30;

import io.grpc.r;

/* JADX INFO: compiled from: ForwardingClientStreamTracer.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a extends io.grpc.c {
    @Override // c30.m0
    public void a(int i11) {
        o().a(i11);
    }

    @Override // c30.m0
    public void b(int i11, long j11, long j12) {
        o().b(i11, j11, j12);
    }

    @Override // c30.m0
    public void c(long j11) {
        o().c(j11);
    }

    @Override // c30.m0
    public void d(long j11) {
        o().d(j11);
    }

    @Override // c30.m0
    public void e(int i11) {
        o().e(i11);
    }

    @Override // c30.m0
    public void f(int i11, long j11, long j12) {
        o().f(i11, j11, j12);
    }

    @Override // c30.m0
    public void g(long j11) {
        o().g(j11);
    }

    @Override // c30.m0
    public void h(long j11) {
        o().h(j11);
    }

    @Override // io.grpc.c
    public void j() {
        o().j();
    }

    @Override // io.grpc.c
    public void k() {
        o().k();
    }

    @Override // io.grpc.c
    public void l(r rVar) {
        o().l(rVar);
    }

    @Override // io.grpc.c
    public void m() {
        o().m();
    }

    @Override // io.grpc.c
    public void n(io.grpc.a aVar, r rVar) {
        o().n(aVar, rVar);
    }

    protected abstract io.grpc.c o();

    public String toString() {
        return ct.i.c(this).d("delegate", o()).toString();
    }
}
