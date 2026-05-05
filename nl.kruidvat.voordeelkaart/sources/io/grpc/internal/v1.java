package io.grpc.internal;

import io.grpc.internal.u1;
import io.grpc.n;
import io.grpc.s;
import java.util.Map;

/* JADX INFO: compiled from: PickFirstLoadBalancerProvider.java */
/* JADX INFO: loaded from: classes5.dex */
public final class v1 extends io.grpc.o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static boolean f39572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f39573c = 0;

    static {
        f39572b = !ct.t.a(System.getenv("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST")) && Boolean.parseBoolean(System.getenv("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST"));
    }

    @Override // io.grpc.n.c
    public io.grpc.n a(n.e eVar) {
        return f39572b ? new s1(eVar) : new u1(eVar);
    }

    @Override // io.grpc.o
    public String b() {
        return "pick_first";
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
        try {
            return s.c.a(new u1.c(b1.d(map, "shuffleAddressList")));
        } catch (RuntimeException e11) {
            return s.c.b(io.grpc.x.f39811t.p(e11).q("Failed parsing configuration for " + b()));
        }
    }
}
