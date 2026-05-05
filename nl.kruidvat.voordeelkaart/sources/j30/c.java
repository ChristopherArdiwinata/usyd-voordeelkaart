package j30;

import c30.n0;
import io.grpc.n;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: ForwardingLoadBalancerHelper.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c extends n.e {
    @Override // io.grpc.n.e
    public n.i a(n.b bVar) {
        return g().a(bVar);
    }

    @Override // io.grpc.n.e
    public c30.d b() {
        return g().b();
    }

    @Override // io.grpc.n.e
    public ScheduledExecutorService c() {
        return g().c();
    }

    @Override // io.grpc.n.e
    public n0 d() {
        return g().d();
    }

    @Override // io.grpc.n.e
    public void e() {
        g().e();
    }

    @Override // io.grpc.n.e
    public void f(c30.n nVar, n.j jVar) {
        g().f(nVar, jVar);
    }

    protected abstract n.e g();

    public String toString() {
        return ct.i.c(this).d("delegate", g()).toString();
    }
}
