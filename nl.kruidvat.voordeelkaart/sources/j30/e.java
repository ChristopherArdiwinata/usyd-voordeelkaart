package j30;

import ct.o;
import io.grpc.n;
import io.grpc.x;

/* JADX INFO: compiled from: GracefulSwitchLoadBalancer.java */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends j30.b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final n.j f41026p = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final n f41027g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final n.e f41028h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private n.c f41029i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private n f41030j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private n.c f41031k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private n f41032l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private c30.n f41033m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private n.j f41034n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f41035o;

    /* JADX INFO: compiled from: GracefulSwitchLoadBalancer.java */
    class b extends j30.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        n f41037a;

        b() {
        }

        @Override // j30.c, io.grpc.n.e
        public void f(c30.n nVar, n.j jVar) {
            if (this.f41037a == e.this.f41032l) {
                o.u(e.this.f41035o, "there's pending lb while current lb has been out of READY");
                e.this.f41033m = nVar;
                e.this.f41034n = jVar;
                if (nVar == c30.n.READY) {
                    e.this.q();
                    return;
                }
                return;
            }
            if (this.f41037a == e.this.f41030j) {
                e.this.f41035o = nVar == c30.n.READY;
                if (e.this.f41035o || e.this.f41032l == e.this.f41027g) {
                    e.this.f41028h.f(nVar, jVar);
                } else {
                    e.this.q();
                }
            }
        }

        @Override // j30.c
        protected n.e g() {
            return e.this.f41028h;
        }
    }

    /* JADX INFO: compiled from: GracefulSwitchLoadBalancer.java */
    class c extends n.j {
        c() {
        }

        @Override // io.grpc.n.j
        public n.f a(n.g gVar) {
            return n.f.g();
        }

        public String toString() {
            return "BUFFER_PICKER";
        }
    }

    public e(n.e eVar) {
        a aVar = new a();
        this.f41027g = aVar;
        this.f41030j = aVar;
        this.f41032l = aVar;
        this.f41028h = (n.e) o.o(eVar, "helper");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        this.f41028h.f(this.f41033m, this.f41034n);
        this.f41030j.f();
        this.f41030j = this.f41032l;
        this.f41029i = this.f41031k;
        this.f41032l = this.f41027g;
        this.f41031k = null;
    }

    @Override // io.grpc.n
    public void f() {
        this.f41032l.f();
        this.f41030j.f();
    }

    @Override // j30.b
    protected n g() {
        n nVar = this.f41032l;
        return nVar == this.f41027g ? this.f41030j : nVar;
    }

    public void r(n.c cVar) {
        o.o(cVar, "newBalancerFactory");
        if (cVar.equals(this.f41031k)) {
            return;
        }
        this.f41032l.f();
        this.f41032l = this.f41027g;
        this.f41031k = null;
        this.f41033m = c30.n.CONNECTING;
        this.f41034n = f41026p;
        if (cVar.equals(this.f41029i)) {
            return;
        }
        b bVar = new b();
        n nVarA = cVar.a(bVar);
        bVar.f41037a = nVarA;
        this.f41032l = nVarA;
        this.f41031k = cVar;
        if (this.f41035o) {
            return;
        }
        q();
    }

    /* JADX INFO: compiled from: GracefulSwitchLoadBalancer.java */
    class a extends n {
        a() {
        }

        @Override // io.grpc.n
        public void c(x xVar) {
            e.this.f41028h.f(c30.n.TRANSIENT_FAILURE, new n.d(n.f.f(xVar)));
        }

        @Override // io.grpc.n
        public void d(n.h hVar) {
            throw new IllegalStateException("GracefulSwitchLoadBalancer must switch to a load balancing policy before handling ResolvedAddresses");
        }

        @Override // io.grpc.n
        public void f() {
        }
    }
}
