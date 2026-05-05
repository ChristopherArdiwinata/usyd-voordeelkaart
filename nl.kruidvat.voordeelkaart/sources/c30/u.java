package c30;

import c30.e;

/* JADX INFO: compiled from: ForwardingClientCall.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class u<ReqT, RespT> extends i0<ReqT, RespT> {
    @Override // c30.i0, c30.e
    public /* bridge */ /* synthetic */ void a(String str, Throwable th2) {
        super.a(str, th2);
    }

    @Override // c30.i0, c30.e
    public /* bridge */ /* synthetic */ void b() {
        super.b();
    }

    @Override // c30.i0, c30.e
    public /* bridge */ /* synthetic */ void c(int i11) {
        super.c(i11);
    }

    @Override // c30.e
    public void d(ReqT reqt) {
        f().d(reqt);
    }

    @Override // c30.e
    public void e(e.a<RespT> aVar, io.grpc.r rVar) {
        f().e(aVar, rVar);
    }

    @Override // c30.i0
    protected abstract e<ReqT, RespT> f();

    @Override // c30.i0
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
