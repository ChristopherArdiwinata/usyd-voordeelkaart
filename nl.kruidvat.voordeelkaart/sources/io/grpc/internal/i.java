package io.grpc.internal;

import c30.d;
import io.grpc.internal.k2;
import io.grpc.n;
import io.grpc.s;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: AutoConfiguredLoadBalancerFactory.java */
/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.grpc.p f39219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f39220b;

    /* JADX INFO: compiled from: AutoConfiguredLoadBalancerFactory.java */
    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n.e f39221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private io.grpc.n f39222b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private io.grpc.o f39223c;

        b(n.e eVar) {
            this.f39221a = eVar;
            io.grpc.o oVarD = i.this.f39219a.d(i.this.f39220b);
            this.f39223c = oVarD;
            if (oVarD != null) {
                this.f39222b = oVarD.a(eVar);
                return;
            }
            throw new IllegalStateException("Could not find policy '" + i.this.f39220b + "'. Make sure its implementation is either registered to LoadBalancerRegistry or included in META-INF/services/io.grpc.LoadBalancerProvider from your jar files.");
        }

        public io.grpc.n a() {
            return this.f39222b;
        }

        void b(io.grpc.x xVar) {
            a().c(xVar);
        }

        void c() {
            a().e();
        }

        void d() {
            this.f39222b.f();
            this.f39222b = null;
        }

        io.grpc.x e(n.h hVar) {
            k2.b bVar = (k2.b) hVar.c();
            if (bVar == null) {
                try {
                    i iVar = i.this;
                    bVar = new k2.b(iVar.d(iVar.f39220b, "using default policy"), null);
                } catch (f e11) {
                    this.f39221a.f(c30.n.TRANSIENT_FAILURE, new d(io.grpc.x.f39810s.q(e11.getMessage())));
                    this.f39222b.f();
                    this.f39223c = null;
                    this.f39222b = new e();
                    return io.grpc.x.f39796e;
                }
            }
            if (this.f39223c == null || !bVar.f39263a.b().equals(this.f39223c.b())) {
                this.f39221a.f(c30.n.CONNECTING, new c());
                this.f39222b.f();
                io.grpc.o oVar = bVar.f39263a;
                this.f39223c = oVar;
                io.grpc.n nVar = this.f39222b;
                this.f39222b = oVar.a(this.f39221a);
                this.f39221a.b().b(d.a.INFO, "Load balancer changed from {0} to {1}", nVar.getClass().getSimpleName(), this.f39222b.getClass().getSimpleName());
            }
            Object obj = bVar.f39264b;
            if (obj != null) {
                this.f39221a.b().b(d.a.DEBUG, "Load-balancing config: {0}", bVar.f39264b);
            }
            return a().a(n.h.d().b(hVar.a()).c(hVar.b()).d(obj).a());
        }
    }

    /* JADX INFO: compiled from: AutoConfiguredLoadBalancerFactory.java */
    private static final class c extends n.j {
        private c() {
        }

        @Override // io.grpc.n.j
        public n.f a(n.g gVar) {
            return n.f.g();
        }

        public String toString() {
            return ct.i.b(c.class).toString();
        }
    }

    /* JADX INFO: compiled from: AutoConfiguredLoadBalancerFactory.java */
    private static final class d extends n.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.grpc.x f39225a;

        d(io.grpc.x xVar) {
            this.f39225a = xVar;
        }

        @Override // io.grpc.n.j
        public n.f a(n.g gVar) {
            return n.f.f(this.f39225a);
        }
    }

    /* JADX INFO: compiled from: AutoConfiguredLoadBalancerFactory.java */
    static final class f extends Exception {
        private f(String str) {
            super(str);
        }
    }

    public i(String str) {
        this(io.grpc.p.b(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public io.grpc.o d(String str, String str2) throws f {
        io.grpc.o oVarD = this.f39219a.d(str);
        if (oVarD != null) {
            return oVarD;
        }
        throw new f("Trying to load '" + str + "' because " + str2 + ", but it's unavailable");
    }

    public b e(n.e eVar) {
        return new b(eVar);
    }

    s.c f(Map<String, ?> map) {
        List<k2.a> listA;
        if (map != null) {
            try {
                listA = k2.A(k2.g(map));
            } catch (RuntimeException e11) {
                return s.c.b(io.grpc.x.f39798g.q("can't parse load balancer configuration").p(e11));
            }
        } else {
            listA = null;
        }
        if (listA == null || listA.isEmpty()) {
            return null;
        }
        return k2.y(listA, this.f39219a);
    }

    i(io.grpc.p pVar, String str) {
        this.f39219a = (io.grpc.p) ct.o.o(pVar, "registry");
        this.f39220b = (String) ct.o.o(str, "defaultPolicy");
    }

    /* JADX INFO: compiled from: AutoConfiguredLoadBalancerFactory.java */
    private static final class e extends io.grpc.n {
        private e() {
        }

        @Override // io.grpc.n
        public io.grpc.x a(n.h hVar) {
            return io.grpc.x.f39796e;
        }

        @Override // io.grpc.n
        public void f() {
        }

        @Override // io.grpc.n
        public void c(io.grpc.x xVar) {
        }

        @Override // io.grpc.n
        @Deprecated
        public void d(n.h hVar) {
        }
    }
}
