package io.grpc;

import io.grpc.n;
import io.grpc.s;
import java.util.Map;

/* JADX INFO: compiled from: LoadBalancerProvider.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class o extends n.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final s.c f39687a = s.c.a(new a());

    /* JADX INFO: compiled from: LoadBalancerProvider.java */
    private static final class a {
        a() {
        }

        public String toString() {
            return "service config is unused";
        }
    }

    public abstract String b();

    public abstract int c();

    public abstract boolean d();

    public s.c e(Map<String, ?> map) {
        return f39687a;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final String toString() {
        return ct.i.c(this).d("policy", b()).b("priority", c()).e("available", d()).toString();
    }
}
