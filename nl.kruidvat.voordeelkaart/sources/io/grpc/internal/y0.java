package io.grpc.internal;

import c30.d;
import c30.n0;
import io.grpc.internal.j;
import io.grpc.internal.k1;
import io.grpc.internal.s;
import io.grpc.internal.u;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: InternalSubchannel.java */
/* JADX INFO: loaded from: classes5.dex */
final class y0 implements c30.b0<Object>, t2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c30.c0 f39590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f39591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f39592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j.a f39593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j f39594e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final u f39595f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ScheduledExecutorService f39596g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c30.x f39597h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final n f39598i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p f39599j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final c30.d f39600k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<c30.i> f39601l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final c30.n0 f39602m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final k f39603n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private volatile List<io.grpc.e> f39604o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private io.grpc.internal.j f39605p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ct.s f39606q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private n0.d f39607r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private n0.d f39608s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private k1 f39609t;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private w f39612w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private volatile k1 f39613x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private io.grpc.x f39615z;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Collection<w> f39610u = new ArrayList();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final w0<w> f39611v = new a();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private volatile c30.o f39614y = c30.o.a(c30.n.IDLE);

    /* JADX INFO: compiled from: InternalSubchannel.java */
    class a extends w0<w> {
        a() {
        }

        @Override // io.grpc.internal.w0
        protected void b() {
            y0.this.f39594e.a(y0.this);
        }

        @Override // io.grpc.internal.w0
        protected void c() {
            y0.this.f39594e.b(y0.this);
        }
    }

    /* JADX INFO: compiled from: InternalSubchannel.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            y0.this.f39607r = null;
            y0.this.f39600k.a(d.a.INFO, "CONNECTING after backoff");
            y0.this.O(c30.n.CONNECTING);
            y0.this.U();
        }
    }

    /* JADX INFO: compiled from: InternalSubchannel.java */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.this.f39614y.c() == c30.n.IDLE) {
                y0.this.f39600k.a(d.a.INFO, "CONNECTING as requested");
                y0.this.O(c30.n.CONNECTING);
                y0.this.U();
            }
        }
    }

    /* JADX INFO: compiled from: InternalSubchannel.java */
    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f39619a;

        /* JADX INFO: compiled from: InternalSubchannel.java */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                k1 k1Var = y0.this.f39609t;
                y0.this.f39608s = null;
                y0.this.f39609t = null;
                k1Var.f(io.grpc.x.f39811t.q("InternalSubchannel closed transport due to address change"));
            }
        }

        d(List list) {
            this.f39619a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            k1 k1Var;
            SocketAddress socketAddressA = y0.this.f39603n.a();
            y0.this.f39603n.h(this.f39619a);
            y0.this.f39604o = this.f39619a;
            c30.n nVarC = y0.this.f39614y.c();
            c30.n nVar = c30.n.READY;
            if ((nVarC != nVar && y0.this.f39614y.c() != c30.n.CONNECTING) || y0.this.f39603n.g(socketAddressA)) {
                k1Var = null;
            } else if (y0.this.f39614y.c() == nVar) {
                k1Var = y0.this.f39613x;
                y0.this.f39613x = null;
                y0.this.f39603n.f();
                y0.this.O(c30.n.IDLE);
            } else {
                y0.this.f39612w.f(io.grpc.x.f39811t.q("InternalSubchannel closed pending transport due to address change"));
                y0.this.f39612w = null;
                y0.this.f39603n.f();
                y0.this.U();
                k1Var = null;
            }
            if (k1Var != null) {
                if (y0.this.f39608s != null) {
                    y0.this.f39609t.f(io.grpc.x.f39811t.q("InternalSubchannel closed transport early due to address change"));
                    y0.this.f39608s.a();
                    y0.this.f39608s = null;
                    y0.this.f39609t = null;
                }
                y0.this.f39609t = k1Var;
                y0 y0Var = y0.this;
                y0Var.f39608s = y0Var.f39602m.c(new a(), 5L, TimeUnit.SECONDS, y0.this.f39596g);
            }
        }
    }

    /* JADX INFO: compiled from: InternalSubchannel.java */
    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ io.grpc.x f39622a;

        e(io.grpc.x xVar) {
            this.f39622a = xVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c30.n nVarC = y0.this.f39614y.c();
            c30.n nVar = c30.n.SHUTDOWN;
            if (nVarC == nVar) {
                return;
            }
            y0.this.f39615z = this.f39622a;
            k1 k1Var = y0.this.f39613x;
            w wVar = y0.this.f39612w;
            y0.this.f39613x = null;
            y0.this.f39612w = null;
            y0.this.O(nVar);
            y0.this.f39603n.f();
            if (y0.this.f39610u.isEmpty()) {
                y0.this.Q();
            }
            y0.this.L();
            if (y0.this.f39608s != null) {
                y0.this.f39608s.a();
                y0.this.f39609t.f(this.f39622a);
                y0.this.f39608s = null;
                y0.this.f39609t = null;
            }
            if (k1Var != null) {
                k1Var.f(this.f39622a);
            }
            if (wVar != null) {
                wVar.f(this.f39622a);
            }
        }
    }

    /* JADX INFO: compiled from: InternalSubchannel.java */
    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            y0.this.f39600k.a(d.a.INFO, "Terminated");
            y0.this.f39594e.d(y0.this);
        }
    }

    /* JADX INFO: compiled from: InternalSubchannel.java */
    class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w f39625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f39626b;

        g(w wVar, boolean z11) {
            this.f39625a = wVar;
            this.f39626b = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            y0.this.f39611v.e(this.f39625a, this.f39626b);
        }
    }

    /* JADX INFO: compiled from: InternalSubchannel.java */
    class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ io.grpc.x f39628a;

        h(io.grpc.x xVar) {
            this.f39628a = xVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = new ArrayList(y0.this.f39610u).iterator();
            while (it.hasNext()) {
                ((k1) it.next()).b(this.f39628a);
            }
        }
    }

    /* JADX INFO: compiled from: InternalSubchannel.java */
    static final class i extends k0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final w f39630a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final n f39631b;

        /* JADX INFO: compiled from: InternalSubchannel.java */
        class a extends i0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ r f39632a;

            /* JADX INFO: renamed from: io.grpc.internal.y0$i$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: InternalSubchannel.java */
            class C0562a extends j0 {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ s f39634a;

                C0562a(s sVar) {
                    this.f39634a = sVar;
                }

                @Override // io.grpc.internal.j0, io.grpc.internal.s
                public void d(io.grpc.x xVar, s.a aVar, io.grpc.r rVar) {
                    i.this.f39631b.a(xVar.o());
                    super.d(xVar, aVar, rVar);
                }

                @Override // io.grpc.internal.j0
                protected s e() {
                    return this.f39634a;
                }
            }

            a(r rVar) {
                this.f39632a = rVar;
            }

            @Override // io.grpc.internal.i0, io.grpc.internal.r
            public void o(s sVar) {
                i.this.f39631b.b();
                super.o(new C0562a(sVar));
            }

            @Override // io.grpc.internal.i0
            protected r p() {
                return this.f39632a;
            }
        }

        /* synthetic */ i(w wVar, n nVar, a aVar) {
            this(wVar, nVar);
        }

        @Override // io.grpc.internal.k0
        protected w a() {
            return this.f39630a;
        }

        @Override // io.grpc.internal.k0, io.grpc.internal.t
        public r c(c30.h0<?, ?> h0Var, io.grpc.r rVar, io.grpc.b bVar, io.grpc.c[] cVarArr) {
            return new a(super.c(h0Var, rVar, bVar, cVarArr));
        }

        private i(w wVar, n nVar) {
            this.f39630a = wVar;
            this.f39631b = nVar;
        }
    }

    /* JADX INFO: compiled from: InternalSubchannel.java */
    static abstract class j {
        j() {
        }

        abstract void a(y0 y0Var);

        abstract void b(y0 y0Var);

        abstract void c(y0 y0Var, c30.o oVar);

        abstract void d(y0 y0Var);
    }

    /* JADX INFO: compiled from: InternalSubchannel.java */
    static final class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<io.grpc.e> f39636a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f39637b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f39638c;

        public k(List<io.grpc.e> list) {
            this.f39636a = list;
        }

        public SocketAddress a() {
            return this.f39636a.get(this.f39637b).a().get(this.f39638c);
        }

        public io.grpc.a b() {
            return this.f39636a.get(this.f39637b).b();
        }

        public void c() {
            io.grpc.e eVar = this.f39636a.get(this.f39637b);
            int i11 = this.f39638c + 1;
            this.f39638c = i11;
            if (i11 >= eVar.a().size()) {
                this.f39637b++;
                this.f39638c = 0;
            }
        }

        public boolean d() {
            return this.f39637b == 0 && this.f39638c == 0;
        }

        public boolean e() {
            return this.f39637b < this.f39636a.size();
        }

        public void f() {
            this.f39637b = 0;
            this.f39638c = 0;
        }

        public boolean g(SocketAddress socketAddress) {
            for (int i11 = 0; i11 < this.f39636a.size(); i11++) {
                int iIndexOf = this.f39636a.get(i11).a().indexOf(socketAddress);
                if (iIndexOf != -1) {
                    this.f39637b = i11;
                    this.f39638c = iIndexOf;
                    return true;
                }
            }
            return false;
        }

        public void h(List<io.grpc.e> list) {
            this.f39636a = list;
            f();
        }
    }

    /* JADX INFO: compiled from: InternalSubchannel.java */
    private class l implements k1.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final w f39639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f39640b = false;

        /* JADX INFO: compiled from: InternalSubchannel.java */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                y0.this.f39605p = null;
                if (y0.this.f39615z != null) {
                    ct.o.u(y0.this.f39613x == null, "Unexpected non-null activeTransport");
                    l lVar = l.this;
                    lVar.f39639a.f(y0.this.f39615z);
                    return;
                }
                w wVar = y0.this.f39612w;
                l lVar2 = l.this;
                w wVar2 = lVar2.f39639a;
                if (wVar == wVar2) {
                    y0.this.f39613x = wVar2;
                    y0.this.f39612w = null;
                    y0.this.O(c30.n.READY);
                }
            }
        }

        /* JADX INFO: compiled from: InternalSubchannel.java */
        class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ io.grpc.x f39643a;

            b(io.grpc.x xVar) {
                this.f39643a = xVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (y0.this.f39614y.c() == c30.n.SHUTDOWN) {
                    return;
                }
                k1 k1Var = y0.this.f39613x;
                l lVar = l.this;
                if (k1Var == lVar.f39639a) {
                    y0.this.f39613x = null;
                    y0.this.f39603n.f();
                    y0.this.O(c30.n.IDLE);
                    return;
                }
                w wVar = y0.this.f39612w;
                l lVar2 = l.this;
                if (wVar == lVar2.f39639a) {
                    ct.o.w(y0.this.f39614y.c() == c30.n.CONNECTING, "Expected state is CONNECTING, actual state is %s", y0.this.f39614y.c());
                    y0.this.f39603n.c();
                    if (y0.this.f39603n.e()) {
                        y0.this.U();
                        return;
                    }
                    y0.this.f39612w = null;
                    y0.this.f39603n.f();
                    y0.this.T(this.f39643a);
                }
            }
        }

        /* JADX INFO: compiled from: InternalSubchannel.java */
        class c implements Runnable {
            c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                y0.this.f39610u.remove(l.this.f39639a);
                if (y0.this.f39614y.c() == c30.n.SHUTDOWN && y0.this.f39610u.isEmpty()) {
                    y0.this.Q();
                }
            }
        }

        l(w wVar) {
            this.f39639a = wVar;
        }

        @Override // io.grpc.internal.k1.a
        public void a(io.grpc.x xVar) {
            y0.this.f39600k.b(d.a.INFO, "{0} SHUTDOWN with {1}", this.f39639a.d(), y0.this.S(xVar));
            this.f39640b = true;
            y0.this.f39602m.execute(new b(xVar));
        }

        @Override // io.grpc.internal.k1.a
        public void b() {
            y0.this.f39600k.a(d.a.INFO, "READY");
            y0.this.f39602m.execute(new a());
        }

        @Override // io.grpc.internal.k1.a
        public void c(boolean z11) {
            y0.this.R(this.f39639a, z11);
        }

        @Override // io.grpc.internal.k1.a
        public io.grpc.a d(io.grpc.a aVar) {
            for (c30.i iVar : y0.this.f39601l) {
                aVar = (io.grpc.a) ct.o.p(iVar.a(aVar), "Filter %s returned null", iVar);
            }
            return aVar;
        }

        @Override // io.grpc.internal.k1.a
        public void e() {
            ct.o.u(this.f39640b, "transportShutdown() must be called before transportTerminated().");
            y0.this.f39600k.b(d.a.INFO, "{0} Terminated", this.f39639a.d());
            y0.this.f39597h.i(this.f39639a);
            y0.this.R(this.f39639a, false);
            Iterator it = y0.this.f39601l.iterator();
            while (it.hasNext()) {
                ((c30.i) it.next()).b(this.f39639a.getAttributes());
            }
            y0.this.f39602m.execute(new c());
        }
    }

    /* JADX INFO: compiled from: InternalSubchannel.java */
    static final class m extends c30.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c30.c0 f39646a;

        m() {
        }

        @Override // c30.d
        public void a(d.a aVar, String str) {
            o.d(this.f39646a, aVar, str);
        }

        @Override // c30.d
        public void b(d.a aVar, String str, Object... objArr) {
            o.e(this.f39646a, aVar, str, objArr);
        }
    }

    y0(List<io.grpc.e> list, String str, String str2, j.a aVar, u uVar, ScheduledExecutorService scheduledExecutorService, ct.u<ct.s> uVar2, c30.n0 n0Var, j jVar, c30.x xVar, n nVar, p pVar, c30.c0 c0Var, c30.d dVar, List<c30.i> list2) {
        ct.o.o(list, "addressGroups");
        ct.o.e(!list.isEmpty(), "addressGroups is empty");
        M(list, "addressGroups contains null entry");
        List<io.grpc.e> listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.f39604o = listUnmodifiableList;
        this.f39603n = new k(listUnmodifiableList);
        this.f39591b = str;
        this.f39592c = str2;
        this.f39593d = aVar;
        this.f39595f = uVar;
        this.f39596g = scheduledExecutorService;
        this.f39606q = uVar2.get();
        this.f39602m = n0Var;
        this.f39594e = jVar;
        this.f39597h = xVar;
        this.f39598i = nVar;
        this.f39599j = (p) ct.o.o(pVar, "channelTracer");
        this.f39590a = (c30.c0) ct.o.o(c0Var, "logId");
        this.f39600k = (c30.d) ct.o.o(dVar, "channelLogger");
        this.f39601l = list2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        this.f39602m.e();
        n0.d dVar = this.f39607r;
        if (dVar != null) {
            dVar.a();
            this.f39607r = null;
            this.f39605p = null;
        }
    }

    private static void M(List<?> list, String str) {
        Iterator<?> it = list.iterator();
        while (it.hasNext()) {
            ct.o.o(it.next(), str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(c30.n nVar) {
        this.f39602m.e();
        P(c30.o.a(nVar));
    }

    private void P(c30.o oVar) {
        this.f39602m.e();
        if (this.f39614y.c() != oVar.c()) {
            ct.o.u(this.f39614y.c() != c30.n.SHUTDOWN, "Cannot transition out of SHUTDOWN to " + oVar);
            this.f39614y = oVar;
            this.f39594e.c(this, oVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        this.f39602m.execute(new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(w wVar, boolean z11) {
        this.f39602m.execute(new g(wVar, z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String S(io.grpc.x xVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(xVar.m());
        if (xVar.n() != null) {
            sb2.append("(");
            sb2.append(xVar.n());
            sb2.append(")");
        }
        if (xVar.l() != null) {
            sb2.append("[");
            sb2.append(xVar.l());
            sb2.append("]");
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(io.grpc.x xVar) {
        this.f39602m.e();
        P(c30.o.b(xVar));
        if (this.f39605p == null) {
            this.f39605p = this.f39593d.get();
        }
        long jA = this.f39605p.a();
        ct.s sVar = this.f39606q;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        long jD = jA - sVar.d(timeUnit);
        this.f39600k.b(d.a.INFO, "TRANSIENT_FAILURE ({0}). Will reconnect after {1} ns", S(xVar), Long.valueOf(jD));
        ct.o.u(this.f39607r == null, "previous reconnectTask is not done");
        this.f39607r = this.f39602m.c(new b(), jD, timeUnit, this.f39596g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U() {
        SocketAddress socketAddressC;
        c30.w wVar;
        this.f39602m.e();
        ct.o.u(this.f39607r == null, "Should have no reconnectTask scheduled");
        if (this.f39603n.d()) {
            this.f39606q.f().g();
        }
        SocketAddress socketAddressA = this.f39603n.a();
        a aVar = null;
        if (socketAddressA instanceof c30.w) {
            wVar = (c30.w) socketAddressA;
            socketAddressC = wVar.c();
        } else {
            socketAddressC = socketAddressA;
            wVar = null;
        }
        io.grpc.a aVarB = this.f39603n.b();
        String str = (String) aVarB.b(io.grpc.e.f38661d);
        u.a aVar2 = new u.a();
        if (str == null) {
            str = this.f39591b;
        }
        u.a aVarG = aVar2.e(str).f(aVarB).h(this.f39592c).g(wVar);
        m mVar = new m();
        mVar.f39646a = d();
        i iVar = new i(this.f39595f.n1(socketAddressC, aVarG, mVar), this.f39598i, aVar);
        mVar.f39646a = iVar.d();
        this.f39597h.c(iVar);
        this.f39612w = iVar;
        this.f39610u.add(iVar);
        Runnable runnableG = iVar.g(new l(iVar));
        if (runnableG != null) {
            this.f39602m.b(runnableG);
        }
        this.f39600k.b(d.a.INFO, "Started transport {0}", mVar.f39646a);
    }

    c30.n N() {
        return this.f39614y.c();
    }

    public void V(List<io.grpc.e> list) {
        ct.o.o(list, "newAddressGroups");
        M(list, "newAddressGroups contains null entry");
        ct.o.e(!list.isEmpty(), "newAddressGroups is empty");
        this.f39602m.execute(new d(Collections.unmodifiableList(new ArrayList(list))));
    }

    @Override // io.grpc.internal.t2
    public t a() {
        k1 k1Var = this.f39613x;
        if (k1Var != null) {
            return k1Var;
        }
        this.f39602m.execute(new c());
        return null;
    }

    void b(io.grpc.x xVar) {
        f(xVar);
        this.f39602m.execute(new h(xVar));
    }

    @Override // c30.e0
    public c30.c0 d() {
        return this.f39590a;
    }

    public void f(io.grpc.x xVar) {
        this.f39602m.execute(new e(xVar));
    }

    public String toString() {
        return ct.i.c(this).c("logId", this.f39590a.d()).d("addressGroups", this.f39604o).toString();
    }
}
