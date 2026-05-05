package io.grpc.internal;

import c30.n0;
import io.grpc.n;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: PickFirstLeafLoadBalancer.java */
/* JADX INFO: loaded from: classes5.dex */
final class s1 extends io.grpc.n {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Logger f39481p = Logger.getLogger(s1.class.getName());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final n.e f39482g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private d f39484i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private n0.d f39487l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private c30.n f39488m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private c30.n f39489n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f39490o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map<SocketAddress, h> f39483h = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f39485j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f39486k = true;

    /* JADX INFO: compiled from: PickFirstLeafLoadBalancer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f39491a;

        static {
            int[] iArr = new int[c30.n.values().length];
            f39491a = iArr;
            try {
                iArr[c30.n.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39491a[c30.n.CONNECTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f39491a[c30.n.READY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f39491a[c30.n.TRANSIENT_FAILURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f39491a[c30.n.SHUTDOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: compiled from: PickFirstLeafLoadBalancer.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            s1.this.f39487l = null;
            if (s1.this.f39484i.b()) {
                s1.this.e();
            }
        }
    }

    /* JADX INFO: compiled from: PickFirstLeafLoadBalancer.java */
    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<io.grpc.e> f39496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f39497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f39498c;

        public d(List<io.grpc.e> list) {
            this.f39496a = list == null ? Collections.EMPTY_LIST : list;
        }

        public SocketAddress a() {
            if (c()) {
                return this.f39496a.get(this.f39497b).a().get(this.f39498c);
            }
            throw new IllegalStateException("Index is past the end of the address group list");
        }

        public boolean b() {
            if (!c()) {
                return false;
            }
            io.grpc.e eVar = this.f39496a.get(this.f39497b);
            int i11 = this.f39498c + 1;
            this.f39498c = i11;
            if (i11 < eVar.a().size()) {
                return true;
            }
            int i12 = this.f39497b + 1;
            this.f39497b = i12;
            this.f39498c = 0;
            return i12 < this.f39496a.size();
        }

        public boolean c() {
            return this.f39497b < this.f39496a.size();
        }

        public void d() {
            this.f39497b = 0;
            this.f39498c = 0;
        }

        public boolean e(SocketAddress socketAddress) {
            for (int i11 = 0; i11 < this.f39496a.size(); i11++) {
                int iIndexOf = this.f39496a.get(i11).a().indexOf(socketAddress);
                if (iIndexOf != -1) {
                    this.f39497b = i11;
                    this.f39498c = iIndexOf;
                    return true;
                }
            }
            return false;
        }

        public int f() {
            List<io.grpc.e> list = this.f39496a;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public void g(dt.k<io.grpc.e> kVar) {
            List<io.grpc.e> list = kVar;
            if (kVar == null) {
                list = Collections.EMPTY_LIST;
            }
            this.f39496a = list;
            d();
        }
    }

    /* JADX INFO: compiled from: PickFirstLeafLoadBalancer.java */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Boolean f39499a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Long f39500b;
    }

    /* JADX INFO: compiled from: PickFirstLeafLoadBalancer.java */
    private static final class f extends n.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n.f f39501a;

        f(n.f fVar) {
            this.f39501a = (n.f) ct.o.o(fVar, "result");
        }

        @Override // io.grpc.n.j
        public n.f a(n.g gVar) {
            return this.f39501a;
        }

        public String toString() {
            return ct.i.b(f.class).d("result", this.f39501a).toString();
        }
    }

    /* JADX INFO: compiled from: PickFirstLeafLoadBalancer.java */
    private final class g extends n.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s1 f39502a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicBoolean f39503b = new AtomicBoolean(false);

        g(s1 s1Var) {
            this.f39502a = (s1) ct.o.o(s1Var, "pickFirstLeafLoadBalancer");
        }

        @Override // io.grpc.n.j
        public n.f a(n.g gVar) {
            if (this.f39503b.compareAndSet(false, true)) {
                c30.n0 n0VarD = s1.this.f39482g.d();
                final s1 s1Var = this.f39502a;
                Objects.requireNonNull(s1Var);
                n0VarD.execute(new Runnable() { // from class: io.grpc.internal.t1
                    @Override // java.lang.Runnable
                    public final void run() {
                        s1Var.e();
                    }
                });
            }
            return n.f.g();
        }
    }

    /* JADX INFO: compiled from: PickFirstLeafLoadBalancer.java */
    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n.i f39505a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c30.n f39506b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final c f39507c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f39508d = false;

        public h(n.i iVar, c30.n nVar, c cVar) {
            this.f39505a = iVar;
            this.f39506b = nVar;
            this.f39507c = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public c30.n f() {
            return this.f39507c.f39493a.c();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(c30.n nVar) {
            this.f39506b = nVar;
            if (nVar == c30.n.READY || nVar == c30.n.TRANSIENT_FAILURE) {
                this.f39508d = true;
            } else if (nVar == c30.n.IDLE) {
                this.f39508d = false;
            }
        }

        public c30.n g() {
            return this.f39506b;
        }

        public n.i h() {
            return this.f39505a;
        }

        public boolean i() {
            return this.f39508d;
        }
    }

    s1(n.e eVar) {
        c30.n nVar = c30.n.IDLE;
        this.f39488m = nVar;
        this.f39489n = nVar;
        this.f39490o = r0.g("GRPC_EXPERIMENTAL_XDS_DUALSTACK_ENDPOINTS", false);
        this.f39482g = (n.e) ct.o.o(eVar, "helper");
    }

    private void n() {
        n0.d dVar = this.f39487l;
        if (dVar != null) {
            dVar.a();
            this.f39487l = null;
        }
    }

    private n.i o(SocketAddress socketAddress) {
        c cVar = new c(this, null);
        final n.i iVarA = this.f39482g.a(n.b.d().e(dt.o.g(new io.grpc.e(socketAddress))).b(io.grpc.n.f39662c, cVar).c());
        if (iVarA == null) {
            f39481p.warning("Was not able to create subchannel for " + socketAddress);
            throw new IllegalStateException("Can't create subchannel");
        }
        h hVar = new h(iVarA, c30.n.IDLE, cVar);
        cVar.f39494b = hVar;
        this.f39483h.put(socketAddress, hVar);
        if (iVarA.c().b(io.grpc.n.f39663d) == null) {
            cVar.f39493a = c30.o.a(c30.n.READY);
        }
        iVarA.h(new n.k() { // from class: io.grpc.internal.r1
            @Override // io.grpc.n.k
            public final void a(c30.o oVar) {
                this.f39461a.r(iVarA, oVar);
            }
        });
        return iVarA;
    }

    private SocketAddress p(n.i iVar) {
        return iVar.a().a().get(0);
    }

    private boolean q() {
        d dVar = this.f39484i;
        if (dVar == null || dVar.c() || this.f39483h.size() < this.f39484i.f()) {
            return false;
        }
        Iterator<h> it = this.f39483h.values().iterator();
        while (it.hasNext()) {
            if (!it.next().i()) {
                return false;
            }
        }
        return true;
    }

    private void s() {
        if (this.f39490o) {
            n0.d dVar = this.f39487l;
            if (dVar == null || !dVar.b()) {
                this.f39487l = this.f39482g.d().c(new b(), 250L, TimeUnit.MILLISECONDS, this.f39482g.c());
            }
        }
    }

    private void t(h hVar) {
        n();
        for (h hVar2 : this.f39483h.values()) {
            if (!hVar2.h().equals(hVar.f39505a)) {
                hVar2.h().g();
            }
        }
        this.f39483h.clear();
        hVar.j(c30.n.READY);
        this.f39483h.put(p(hVar.f39505a), hVar);
    }

    private void u(c30.n nVar, n.j jVar) {
        if (nVar == this.f39489n && (nVar == c30.n.IDLE || nVar == c30.n.CONNECTING)) {
            return;
        }
        this.f39489n = nVar;
        this.f39482g.f(nVar, jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(h hVar) {
        c30.n nVar = hVar.f39506b;
        c30.n nVar2 = c30.n.READY;
        if (nVar != nVar2) {
            return;
        }
        if (hVar.f() == nVar2) {
            u(nVar2, new n.d(n.f.h(hVar.f39505a)));
            return;
        }
        c30.n nVarF = hVar.f();
        c30.n nVar3 = c30.n.TRANSIENT_FAILURE;
        if (nVarF == nVar3) {
            u(nVar3, new f(n.f.f(hVar.f39507c.f39493a.d())));
        } else if (this.f39489n != nVar3) {
            u(hVar.f(), new f(n.f.g()));
        }
    }

    @Override // io.grpc.n
    public io.grpc.x a(n.h hVar) {
        c30.n nVar;
        e eVar;
        Boolean bool;
        if (this.f39488m == c30.n.SHUTDOWN) {
            return io.grpc.x.f39806o.q("Already shut down");
        }
        List<io.grpc.e> listA = hVar.a();
        if (listA.isEmpty()) {
            io.grpc.x xVarQ = io.grpc.x.f39811t.q("NameResolver returned no usable address. addrs=" + hVar.a() + ", attrs=" + hVar.b());
            c(xVarQ);
            return xVarQ;
        }
        Iterator<io.grpc.e> it = listA.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                io.grpc.x xVarQ2 = io.grpc.x.f39811t.q("NameResolver returned address list with null endpoint. addrs=" + hVar.a() + ", attrs=" + hVar.b());
                c(xVarQ2);
                return xVarQ2;
            }
        }
        this.f39486k = true;
        if ((hVar.c() instanceof e) && (bool = (eVar = (e) hVar.c()).f39499a) != null && bool.booleanValue()) {
            ArrayList arrayList = new ArrayList(listA);
            Collections.shuffle(arrayList, eVar.f39500b != null ? new Random(eVar.f39500b.longValue()) : new Random());
            listA = arrayList;
        }
        dt.k<io.grpc.e> kVarK = dt.k.l().j(listA).k();
        d dVar = this.f39484i;
        if (dVar == null) {
            this.f39484i = new d(kVarK);
        } else if (this.f39488m == c30.n.READY) {
            SocketAddress socketAddressA = dVar.a();
            this.f39484i.g(kVarK);
            if (this.f39484i.e(socketAddressA)) {
                return io.grpc.x.f39796e;
            }
            this.f39484i.d();
        } else {
            dVar.g(kVarK);
        }
        HashSet<SocketAddress> hashSet = new HashSet(this.f39483h.keySet());
        HashSet hashSet2 = new HashSet();
        dt.d0<io.grpc.e> it2 = kVarK.iterator();
        while (it2.hasNext()) {
            hashSet2.addAll(it2.next().a());
        }
        for (SocketAddress socketAddress : hashSet) {
            if (!hashSet2.contains(socketAddress)) {
                this.f39483h.remove(socketAddress).h().g();
            }
        }
        if (hashSet.size() == 0 || (nVar = this.f39488m) == c30.n.CONNECTING || nVar == c30.n.READY) {
            c30.n nVar2 = c30.n.CONNECTING;
            this.f39488m = nVar2;
            u(nVar2, new f(n.f.g()));
            n();
            e();
        } else {
            c30.n nVar3 = c30.n.IDLE;
            if (nVar == nVar3) {
                u(nVar3, new g(this));
            } else if (nVar == c30.n.TRANSIENT_FAILURE) {
                n();
                e();
            }
        }
        return io.grpc.x.f39796e;
    }

    @Override // io.grpc.n
    public void c(io.grpc.x xVar) {
        Iterator<h> it = this.f39483h.values().iterator();
        while (it.hasNext()) {
            it.next().h().g();
        }
        this.f39483h.clear();
        u(c30.n.TRANSIENT_FAILURE, new f(n.f.f(xVar)));
    }

    @Override // io.grpc.n
    public void e() {
        d dVar = this.f39484i;
        if (dVar == null || !dVar.c() || this.f39488m == c30.n.SHUTDOWN) {
            return;
        }
        SocketAddress socketAddressA = this.f39484i.a();
        n.i iVarH = this.f39483h.containsKey(socketAddressA) ? this.f39483h.get(socketAddressA).h() : o(socketAddressA);
        int i11 = a.f39491a[this.f39483h.get(socketAddressA).g().ordinal()];
        if (i11 == 1) {
            iVarH.f();
            this.f39483h.get(socketAddressA).j(c30.n.CONNECTING);
            s();
        } else {
            if (i11 == 2) {
                if (this.f39490o) {
                    s();
                    return;
                } else {
                    iVarH.f();
                    return;
                }
            }
            if (i11 == 3) {
                f39481p.warning("Requesting a connection even though we have a READY subchannel");
            } else {
                if (i11 != 4) {
                    return;
                }
                this.f39484i.b();
                e();
            }
        }
    }

    @Override // io.grpc.n
    public void f() {
        f39481p.log(Level.FINE, "Shutting down, currently have {} subchannels created", Integer.valueOf(this.f39483h.size()));
        c30.n nVar = c30.n.SHUTDOWN;
        this.f39488m = nVar;
        this.f39489n = nVar;
        n();
        Iterator<h> it = this.f39483h.values().iterator();
        while (it.hasNext()) {
            it.next().h().g();
        }
        this.f39483h.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(n.i iVar, c30.o oVar) {
        c30.n nVarC = oVar.c();
        h hVar = this.f39483h.get(p(iVar));
        if (hVar == null || hVar.h() != iVar || nVarC == c30.n.SHUTDOWN) {
            return;
        }
        c30.n nVar = c30.n.IDLE;
        if (nVarC == nVar) {
            this.f39482g.e();
        }
        hVar.j(nVarC);
        c30.n nVar2 = this.f39488m;
        c30.n nVar3 = c30.n.TRANSIENT_FAILURE;
        if (nVar2 == nVar3 || this.f39489n == nVar3) {
            if (nVarC == c30.n.CONNECTING) {
                return;
            }
            if (nVarC == nVar) {
                e();
                return;
            }
        }
        int i11 = a.f39491a[nVarC.ordinal()];
        if (i11 == 1) {
            this.f39484i.d();
            this.f39488m = nVar;
            u(nVar, new g(this));
            return;
        }
        if (i11 == 2) {
            c30.n nVar4 = c30.n.CONNECTING;
            this.f39488m = nVar4;
            u(nVar4, new f(n.f.g()));
            return;
        }
        if (i11 == 3) {
            t(hVar);
            this.f39484i.e(p(iVar));
            this.f39488m = c30.n.READY;
            v(hVar);
            return;
        }
        if (i11 != 4) {
            throw new IllegalArgumentException("Unsupported state:" + nVarC);
        }
        if (this.f39484i.c() && this.f39483h.get(this.f39484i.a()).h() == iVar && this.f39484i.b()) {
            n();
            e();
        }
        if (q()) {
            this.f39488m = nVar3;
            u(nVar3, new f(n.f.f(oVar.d())));
            int i12 = this.f39485j + 1;
            this.f39485j = i12;
            if (i12 >= this.f39484i.f() || this.f39486k) {
                this.f39486k = false;
                this.f39485j = 0;
                this.f39482g.e();
            }
        }
    }

    /* JADX INFO: compiled from: PickFirstLeafLoadBalancer.java */
    private final class c implements n.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c30.o f39493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private h f39494b;

        private c() {
            this.f39493a = c30.o.a(c30.n.IDLE);
        }

        @Override // io.grpc.n.k
        public void a(c30.o oVar) {
            s1.f39481p.log(Level.FINE, "Received health status {0} for subchannel {1}", new Object[]{oVar, this.f39494b.f39505a});
            this.f39493a = oVar;
            if (s1.this.f39484i.c() && ((h) s1.this.f39483h.get(s1.this.f39484i.a())).f39507c == this) {
                s1.this.v(this.f39494b);
            }
        }

        /* synthetic */ c(s1 s1Var, a aVar) {
            this();
        }
    }
}
