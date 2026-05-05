package j30;

import io.grpc.n;
import io.grpc.o;
import io.grpc.s;
import java.util.Map;

/* JADX INFO: compiled from: SecretRoundRobinLoadBalancerProvider.java */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f41144b = 0;

    @Override // io.grpc.n.c
    public n a(n.e eVar) {
        return new j(eVar);
    }

    @Override // io.grpc.o
    public String b() {
        return "round_robin";
    }

    @Override // io.grpc.o
    public int c() {
        return 5;
    }

    @Override // io.grpc.o
    public boolean d() {
        return true;
    }

    @Override // io.grpc.o
    public s.c e(Map<String, ?> map) {
        return s.c.a("no service config");
    }
}
