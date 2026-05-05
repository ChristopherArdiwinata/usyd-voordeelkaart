package j30;

import io.grpc.n;
import io.grpc.x;

/* JADX INFO: compiled from: ForwardingLoadBalancer.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b extends n {
    @Override // io.grpc.n
    public boolean b() {
        return g().b();
    }

    @Override // io.grpc.n
    public void c(x xVar) {
        g().c(xVar);
    }

    @Override // io.grpc.n
    public void d(n.h hVar) {
        g().d(hVar);
    }

    @Override // io.grpc.n
    public void e() {
        g().e();
    }

    protected abstract n g();

    public String toString() {
        return ct.i.c(this).d("delegate", g()).toString();
    }
}
