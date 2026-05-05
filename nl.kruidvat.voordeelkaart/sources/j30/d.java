package j30;

import io.grpc.n;
import java.util.List;

/* JADX INFO: compiled from: ForwardingSubchannel.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d extends n.i {
    @Override // io.grpc.n.i
    public List<io.grpc.e> b() {
        return j().b();
    }

    @Override // io.grpc.n.i
    public io.grpc.a c() {
        return j().c();
    }

    @Override // io.grpc.n.i
    public c30.d d() {
        return j().d();
    }

    @Override // io.grpc.n.i
    public Object e() {
        return j().e();
    }

    @Override // io.grpc.n.i
    public void f() {
        j().f();
    }

    @Override // io.grpc.n.i
    public void g() {
        j().g();
    }

    @Override // io.grpc.n.i
    public void h(n.k kVar) {
        j().h(kVar);
    }

    @Override // io.grpc.n.i
    public void i(List<io.grpc.e> list) {
        j().i(list);
    }

    protected abstract n.i j();

    public String toString() {
        return ct.i.c(this).d("delegate", j()).toString();
    }
}
