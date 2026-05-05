package j30;

import c30.d;
import c30.n0;
import ct.o;
import dt.k;
import io.grpc.a;
import io.grpc.c;
import io.grpc.internal.k2;
import io.grpc.internal.r2;
import io.grpc.n;
import io.grpc.r;
import io.grpc.x;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: OutlierDetectionLoadBalancer.java */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends n {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final a.c<b> f41064p = a.c.a("addressTrackerKey");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final c f41065g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final n0 f41066h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final n.e f41067i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final j30.e f41068j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private r2 f41069k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ScheduledExecutorService f41070l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private n0.d f41071m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Long f41072n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final c30.d f41073o;

    /* JADX INFO: compiled from: OutlierDetectionLoadBalancer.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private g f41074a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile a f41075b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private a f41076c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f41077d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f41078e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Set<i> f41079f = new HashSet();

        /* JADX INFO: compiled from: OutlierDetectionLoadBalancer.java */
        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            AtomicLong f41080a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            AtomicLong f41081b;

            private a() {
                this.f41080a = new AtomicLong();
                this.f41081b = new AtomicLong();
            }

            void a() {
                this.f41080a.set(0L);
                this.f41081b.set(0L);
            }
        }

        b(g gVar) {
            this.f41075b = new a();
            this.f41076c = new a();
            this.f41074a = gVar;
        }

        boolean b(i iVar) {
            if (m() && !iVar.o()) {
                iVar.n();
            } else if (!m() && iVar.o()) {
                iVar.q();
            }
            iVar.p(this);
            return this.f41079f.add(iVar);
        }

        void c() {
            int i11 = this.f41078e;
            this.f41078e = i11 == 0 ? 0 : i11 - 1;
        }

        void d(long j11) {
            this.f41077d = Long.valueOf(j11);
            this.f41078e++;
            Iterator<i> it = this.f41079f.iterator();
            while (it.hasNext()) {
                it.next().n();
            }
        }

        double e() {
            return this.f41076c.f41081b.get() / f();
        }

        long f() {
            return this.f41076c.f41080a.get() + this.f41076c.f41081b.get();
        }

        void g(boolean z11) {
            g gVar = this.f41074a;
            if (gVar.f41094e == null && gVar.f41095f == null) {
                return;
            }
            if (z11) {
                this.f41075b.f41080a.getAndIncrement();
            } else {
                this.f41075b.f41081b.getAndIncrement();
            }
        }

        public boolean h(long j11) {
            return j11 > this.f41077d.longValue() + Math.min(this.f41074a.f41091b.longValue() * ((long) this.f41078e), Math.max(this.f41074a.f41091b.longValue(), this.f41074a.f41092c.longValue()));
        }

        boolean i(i iVar) {
            iVar.m();
            return this.f41079f.remove(iVar);
        }

        void j() {
            this.f41075b.a();
            this.f41076c.a();
        }

        void k() {
            this.f41078e = 0;
        }

        void l(g gVar) {
            this.f41074a = gVar;
        }

        boolean m() {
            return this.f41077d != null;
        }

        double n() {
            return this.f41076c.f41080a.get() / f();
        }

        void o() {
            this.f41076c.a();
            a aVar = this.f41075b;
            this.f41075b = this.f41076c;
            this.f41076c = aVar;
        }

        void p() {
            o.u(this.f41077d != null, "not currently ejected");
            this.f41077d = null;
            Iterator<i> it = this.f41079f.iterator();
            while (it.hasNext()) {
                it.next().q();
            }
        }

        public String toString() {
            return "AddressTracker{subchannels=" + this.f41079f + '}';
        }
    }

    /* JADX INFO: compiled from: OutlierDetectionLoadBalancer.java */
    static class c extends dt.g<SocketAddress, b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<SocketAddress, b> f41082a = new HashMap();

        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // dt.h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map<SocketAddress, b> b() {
            return this.f41082a;
        }

        void d() {
            for (b bVar : this.f41082a.values()) {
                if (bVar.m()) {
                    bVar.p();
                }
                bVar.k();
            }
        }

        double e() {
            if (this.f41082a.isEmpty()) {
                return 0.0d;
            }
            Iterator<b> it = this.f41082a.values().iterator();
            int i11 = 0;
            int i12 = 0;
            while (it.hasNext()) {
                i12++;
                if (it.next().m()) {
                    i11++;
                }
            }
            return (((double) i11) / ((double) i12)) * 100.0d;
        }

        void f(Long l11) {
            for (b bVar : this.f41082a.values()) {
                if (!bVar.m()) {
                    bVar.c();
                }
                if (bVar.m() && bVar.h(l11.longValue())) {
                    bVar.p();
                }
            }
        }

        void g(g gVar, Collection<SocketAddress> collection) {
            for (SocketAddress socketAddress : collection) {
                if (!this.f41082a.containsKey(socketAddress)) {
                    this.f41082a.put(socketAddress, new b(gVar));
                }
            }
        }

        void h() {
            Iterator<b> it = this.f41082a.values().iterator();
            while (it.hasNext()) {
                it.next().j();
            }
        }

        void j() {
            Iterator<b> it = this.f41082a.values().iterator();
            while (it.hasNext()) {
                it.next().o();
            }
        }

        void k(g gVar) {
            Iterator<b> it = this.f41082a.values().iterator();
            while (it.hasNext()) {
                it.next().l(gVar);
            }
        }
    }

    /* JADX INFO: compiled from: OutlierDetectionLoadBalancer.java */
    class d extends j30.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private n.e f41083a;

        d(n.e eVar) {
            this.f41083a = new j30.f(eVar);
        }

        @Override // j30.c, io.grpc.n.e
        public n.i a(n.b bVar) {
            i iVar = h.this.new i(bVar, this.f41083a);
            List<io.grpc.e> listA = bVar.a();
            if (h.m(listA) && h.this.f41065g.containsKey(listA.get(0).a().get(0))) {
                b bVar2 = h.this.f41065g.get(listA.get(0).a().get(0));
                bVar2.b(iVar);
                if (bVar2.f41077d != null) {
                    iVar.n();
                }
            }
            return iVar;
        }

        @Override // j30.c, io.grpc.n.e
        public void f(c30.n nVar, n.j jVar) {
            this.f41083a.f(nVar, h.this.new C0577h(jVar));
        }

        @Override // j30.c
        protected n.e g() {
            return this.f41083a;
        }
    }

    /* JADX INFO: compiled from: OutlierDetectionLoadBalancer.java */
    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g f41085a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        c30.d f41086b;

        e(g gVar, c30.d dVar) {
            this.f41085a = gVar;
            this.f41086b = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            h hVar = h.this;
            hVar.f41072n = Long.valueOf(hVar.f41069k.a());
            h.this.f41065g.j();
            for (j jVar : j.a(this.f41085a, this.f41086b)) {
                h hVar2 = h.this;
                jVar.b(hVar2.f41065g, hVar2.f41072n.longValue());
            }
            h hVar3 = h.this;
            hVar3.f41065g.f(hVar3.f41072n);
        }
    }

    /* JADX INFO: compiled from: OutlierDetectionLoadBalancer.java */
    static class f implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g f41088a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c30.d f41089b;

        f(g gVar, c30.d dVar) {
            this.f41088a = gVar;
            this.f41089b = dVar;
        }

        @Override // j30.h.j
        public void b(c cVar, long j11) {
            List<b> listN = h.n(cVar, this.f41088a.f41095f.f41107d.intValue());
            if (listN.size() < this.f41088a.f41095f.f41106c.intValue() || listN.size() == 0) {
                return;
            }
            for (b bVar : listN) {
                if (cVar.e() >= this.f41088a.f41093d.intValue()) {
                    return;
                }
                if (bVar.f() >= this.f41088a.f41095f.f41107d.intValue()) {
                    if (bVar.e() > ((double) this.f41088a.f41095f.f41104a.intValue()) / 100.0d) {
                        this.f41089b.b(d.a.DEBUG, "FailurePercentage algorithm detected outlier: {0}, failureRate={1}", bVar, Double.valueOf(bVar.e()));
                        if (new Random().nextInt(100) < this.f41088a.f41095f.f41105b.intValue()) {
                            bVar.d(j11);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: OutlierDetectionLoadBalancer.java */
    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Long f41090a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Long f41091b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Long f41092c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Integer f41093d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final c f41094e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final b f41095f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final k2.b f41096g;

        /* JADX INFO: compiled from: OutlierDetectionLoadBalancer.java */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Long f41097a = 10000000000L;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Long f41098b = 30000000000L;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Long f41099c = 300000000000L;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Integer f41100d = 10;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            c f41101e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            b f41102f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            k2.b f41103g;

            public g a() {
                o.t(this.f41103g != null);
                return new g(this.f41097a, this.f41098b, this.f41099c, this.f41100d, this.f41101e, this.f41102f, this.f41103g);
            }

            public a b(Long l11) {
                o.d(l11 != null);
                this.f41098b = l11;
                return this;
            }

            public a c(k2.b bVar) {
                o.t(bVar != null);
                this.f41103g = bVar;
                return this;
            }

            public a d(b bVar) {
                this.f41102f = bVar;
                return this;
            }

            public a e(Long l11) {
                o.d(l11 != null);
                this.f41097a = l11;
                return this;
            }

            public a f(Integer num) {
                o.d(num != null);
                this.f41100d = num;
                return this;
            }

            public a g(Long l11) {
                o.d(l11 != null);
                this.f41099c = l11;
                return this;
            }

            public a h(c cVar) {
                this.f41101e = cVar;
                return this;
            }
        }

        /* JADX INFO: compiled from: OutlierDetectionLoadBalancer.java */
        public static class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Integer f41104a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Integer f41105b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final Integer f41106c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final Integer f41107d;

            /* JADX INFO: compiled from: OutlierDetectionLoadBalancer.java */
            public static class a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Integer f41108a = 85;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Integer f41109b = 100;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Integer f41110c = 5;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                Integer f41111d = 50;

                public b a() {
                    return new b(this.f41108a, this.f41109b, this.f41110c, this.f41111d);
                }

                public a b(Integer num) {
                    boolean z11 = false;
                    o.d(num != null);
                    if (num.intValue() >= 0 && num.intValue() <= 100) {
                        z11 = true;
                    }
                    o.d(z11);
                    this.f41109b = num;
                    return this;
                }

                public a c(Integer num) {
                    o.d(num != null);
                    o.d(num.intValue() >= 0);
                    this.f41110c = num;
                    return this;
                }

                public a d(Integer num) {
                    o.d(num != null);
                    o.d(num.intValue() >= 0);
                    this.f41111d = num;
                    return this;
                }

                public a e(Integer num) {
                    boolean z11 = false;
                    o.d(num != null);
                    if (num.intValue() >= 0 && num.intValue() <= 100) {
                        z11 = true;
                    }
                    o.d(z11);
                    this.f41108a = num;
                    return this;
                }
            }

            b(Integer num, Integer num2, Integer num3, Integer num4) {
                this.f41104a = num;
                this.f41105b = num2;
                this.f41106c = num3;
                this.f41107d = num4;
            }
        }

        /* JADX INFO: compiled from: OutlierDetectionLoadBalancer.java */
        public static class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Integer f41112a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Integer f41113b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final Integer f41114c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final Integer f41115d;

            /* JADX INFO: compiled from: OutlierDetectionLoadBalancer.java */
            public static final class a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Integer f41116a = 1900;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Integer f41117b = 100;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Integer f41118c = 5;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                Integer f41119d = 100;

                public c a() {
                    return new c(this.f41116a, this.f41117b, this.f41118c, this.f41119d);
                }

                public a b(Integer num) {
                    boolean z11 = false;
                    o.d(num != null);
                    if (num.intValue() >= 0 && num.intValue() <= 100) {
                        z11 = true;
                    }
                    o.d(z11);
                    this.f41117b = num;
                    return this;
                }

                public a c(Integer num) {
                    o.d(num != null);
                    o.d(num.intValue() >= 0);
                    this.f41118c = num;
                    return this;
                }

                public a d(Integer num) {
                    o.d(num != null);
                    o.d(num.intValue() >= 0);
                    this.f41119d = num;
                    return this;
                }

                public a e(Integer num) {
                    o.d(num != null);
                    this.f41116a = num;
                    return this;
                }
            }

            c(Integer num, Integer num2, Integer num3, Integer num4) {
                this.f41112a = num;
                this.f41113b = num2;
                this.f41114c = num3;
                this.f41115d = num4;
            }
        }

        boolean a() {
            return (this.f41094e == null && this.f41095f == null) ? false : true;
        }

        private g(Long l11, Long l12, Long l13, Integer num, c cVar, b bVar, k2.b bVar2) {
            this.f41090a = l11;
            this.f41091b = l12;
            this.f41092c = l13;
            this.f41093d = num;
            this.f41094e = cVar;
            this.f41095f = bVar;
            this.f41096g = bVar2;
        }
    }

    /* JADX INFO: renamed from: j30.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: OutlierDetectionLoadBalancer.java */
    class C0577h extends n.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n.j f41120a;

        /* JADX INFO: renamed from: j30.h$h$a */
        /* JADX INFO: compiled from: OutlierDetectionLoadBalancer.java */
        class a extends c.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final b f41122a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final c.a f41123b;

            /* JADX INFO: renamed from: j30.h$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: OutlierDetectionLoadBalancer.java */
            class C0578a extends j30.a {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ io.grpc.c f41125b;

                C0578a(io.grpc.c cVar) {
                    this.f41125b = cVar;
                }

                @Override // c30.m0
                public void i(x xVar) {
                    a.this.f41122a.g(xVar.o());
                    o().i(xVar);
                }

                @Override // j30.a
                protected io.grpc.c o() {
                    return this.f41125b;
                }
            }

            /* JADX INFO: renamed from: j30.h$h$a$b */
            /* JADX INFO: compiled from: OutlierDetectionLoadBalancer.java */
            class b extends io.grpc.c {
                b() {
                }

                @Override // c30.m0
                public void i(x xVar) {
                    a.this.f41122a.g(xVar.o());
                }
            }

            a(b bVar, c.a aVar) {
                this.f41122a = bVar;
                this.f41123b = aVar;
            }

            @Override // io.grpc.c.a
            public io.grpc.c a(c.b bVar, r rVar) {
                c.a aVar = this.f41123b;
                return aVar != null ? new C0578a(aVar.a(bVar, rVar)) : new b();
            }
        }

        C0577h(n.j jVar) {
            this.f41120a = jVar;
        }

        @Override // io.grpc.n.j
        public n.f a(n.g gVar) {
            n.f fVarA = this.f41120a.a(gVar);
            n.i iVarC = fVarA.c();
            return iVarC != null ? n.f.i(iVarC, new a((b) iVarC.c().b(h.f41064p), fVarA.b())) : fVarA;
        }
    }

    /* JADX INFO: compiled from: OutlierDetectionLoadBalancer.java */
    class i extends j30.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n.i f41128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b f41129b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f41130c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c30.o f41131d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private n.k f41132e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final c30.d f41133f;

        /* JADX INFO: compiled from: OutlierDetectionLoadBalancer.java */
        class a implements n.k {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final n.k f41135a;

            a(n.k kVar) {
                this.f41135a = kVar;
            }

            @Override // io.grpc.n.k
            public void a(c30.o oVar) {
                i.this.f41131d = oVar;
                if (i.this.f41130c) {
                    return;
                }
                this.f41135a.a(oVar);
            }
        }

        i(n.b bVar, n.e eVar) {
            n.b.C0563b<n.k> c0563b = n.f39662c;
            n.k kVar = (n.k) bVar.c(c0563b);
            if (kVar != null) {
                this.f41132e = kVar;
                this.f41128a = eVar.a(bVar.e().b(c0563b, new a(kVar)).c());
            } else {
                this.f41128a = eVar.a(bVar);
            }
            this.f41133f = this.f41128a.d();
        }

        @Override // j30.d, io.grpc.n.i
        public io.grpc.a c() {
            return this.f41129b != null ? this.f41128a.c().d().d(h.f41064p, this.f41129b).a() : this.f41128a.c();
        }

        @Override // j30.d, io.grpc.n.i
        public void g() {
            b bVar = this.f41129b;
            if (bVar != null) {
                bVar.i(this);
            }
            super.g();
        }

        @Override // j30.d, io.grpc.n.i
        public void h(n.k kVar) {
            if (this.f41132e != null) {
                super.h(kVar);
            } else {
                this.f41132e = kVar;
                super.h(new a(kVar));
            }
        }

        @Override // j30.d, io.grpc.n.i
        public void i(List<io.grpc.e> list) {
            if (h.m(b()) && h.m(list)) {
                if (h.this.f41065g.containsValue(this.f41129b)) {
                    this.f41129b.i(this);
                }
                SocketAddress socketAddress = list.get(0).a().get(0);
                if (h.this.f41065g.containsKey(socketAddress)) {
                    h.this.f41065g.get(socketAddress).b(this);
                }
            } else if (!h.m(b()) || h.m(list)) {
                if (!h.m(b()) && h.m(list)) {
                    SocketAddress socketAddress2 = list.get(0).a().get(0);
                    if (h.this.f41065g.containsKey(socketAddress2)) {
                        h.this.f41065g.get(socketAddress2).b(this);
                    }
                }
            } else if (h.this.f41065g.containsKey(a().a().get(0))) {
                b bVar = h.this.f41065g.get(a().a().get(0));
                bVar.i(this);
                bVar.j();
            }
            this.f41128a.i(list);
        }

        @Override // j30.d
        protected n.i j() {
            return this.f41128a;
        }

        void m() {
            this.f41129b = null;
        }

        void n() {
            this.f41130c = true;
            this.f41132e.a(c30.o.b(x.f39811t));
            this.f41133f.b(d.a.INFO, "Subchannel ejected: {0}", this);
        }

        boolean o() {
            return this.f41130c;
        }

        void p(b bVar) {
            this.f41129b = bVar;
        }

        void q() {
            this.f41130c = false;
            c30.o oVar = this.f41131d;
            if (oVar != null) {
                this.f41132e.a(oVar);
                this.f41133f.b(d.a.INFO, "Subchannel unejected: {0}", this);
            }
        }

        @Override // j30.d
        public String toString() {
            return "OutlierDetectionSubchannel{addresses=" + this.f41128a.b() + '}';
        }
    }

    /* JADX INFO: compiled from: OutlierDetectionLoadBalancer.java */
    interface j {
        static List<j> a(g gVar, c30.d dVar) {
            k.a aVarL = dt.k.l();
            if (gVar.f41094e != null) {
                aVarL.a(new k(gVar, dVar));
            }
            if (gVar.f41095f != null) {
                aVarL.a(new f(gVar, dVar));
            }
            return aVarL.k();
        }

        void b(c cVar, long j11);
    }

    /* JADX INFO: compiled from: OutlierDetectionLoadBalancer.java */
    static class k implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g f41137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c30.d f41138b;

        k(g gVar, c30.d dVar) {
            o.e(gVar.f41094e != null, "success rate ejection config is null");
            this.f41137a = gVar;
            this.f41138b = dVar;
        }

        static double c(Collection<Double> collection) {
            Iterator<Double> it = collection.iterator();
            double dDoubleValue = 0.0d;
            while (it.hasNext()) {
                dDoubleValue += it.next().doubleValue();
            }
            return dDoubleValue / ((double) collection.size());
        }

        static double d(Collection<Double> collection, double d11) {
            Iterator<Double> it = collection.iterator();
            double d12 = 0.0d;
            while (it.hasNext()) {
                double dDoubleValue = it.next().doubleValue() - d11;
                d12 += dDoubleValue * dDoubleValue;
            }
            return Math.sqrt(d12 / ((double) collection.size()));
        }

        @Override // j30.h.j
        public void b(c cVar, long j11) {
            List<b> listN = h.n(cVar, this.f41137a.f41094e.f41115d.intValue());
            if (listN.size() < this.f41137a.f41094e.f41114c.intValue() || listN.size() == 0) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = listN.iterator();
            while (it.hasNext()) {
                arrayList.add(Double.valueOf(((b) it.next()).n()));
            }
            double dC = c(arrayList);
            double d11 = d(arrayList, dC);
            double dIntValue = dC - (((double) (this.f41137a.f41094e.f41112a.intValue() / 1000.0f)) * d11);
            for (b bVar : listN) {
                if (cVar.e() >= this.f41137a.f41093d.intValue()) {
                    return;
                }
                if (bVar.n() < dIntValue) {
                    this.f41138b.b(d.a.DEBUG, "SuccessRate algorithm detected outlier: {0}. Parameters: successRate={1}, mean={2}, stdev={3}, requiredSuccessRate={4}", bVar, Double.valueOf(bVar.n()), Double.valueOf(dC), Double.valueOf(d11), Double.valueOf(dIntValue));
                    if (new Random().nextInt(100) < this.f41137a.f41094e.f41113b.intValue()) {
                        bVar.d(j11);
                    }
                }
            }
        }
    }

    public h(n.e eVar, r2 r2Var) {
        c30.d dVarB = eVar.b();
        this.f41073o = dVarB;
        d dVar = new d((n.e) o.o(eVar, "helper"));
        this.f41067i = dVar;
        this.f41068j = new j30.e(dVar);
        this.f41065g = new c();
        this.f41066h = (n0) o.o(eVar.d(), "syncContext");
        this.f41070l = (ScheduledExecutorService) o.o(eVar.c(), "timeService");
        this.f41069k = r2Var;
        dVarB.a(d.a.DEBUG, "OutlierDetection lb created.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean m(List<io.grpc.e> list) {
        Iterator<io.grpc.e> it = list.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().a().size();
            if (size > 1) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<b> n(c cVar, int i11) {
        ArrayList arrayList = new ArrayList();
        for (b bVar : cVar.values()) {
            if (bVar.f() >= i11) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    @Override // io.grpc.n
    public x a(n.h hVar) {
        this.f41073o.b(d.a.DEBUG, "Received resolution result: {0}", hVar);
        g gVar = (g) hVar.c();
        ArrayList arrayList = new ArrayList();
        Iterator<io.grpc.e> it = hVar.a().iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().a());
        }
        this.f41065g.keySet().retainAll(arrayList);
        this.f41065g.k(gVar);
        this.f41065g.g(gVar, arrayList);
        this.f41068j.r(gVar.f41096g.b());
        if (gVar.a()) {
            Long lValueOf = this.f41072n == null ? gVar.f41090a : Long.valueOf(Math.max(0L, gVar.f41090a.longValue() - (this.f41069k.a() - this.f41072n.longValue())));
            n0.d dVar = this.f41071m;
            if (dVar != null) {
                dVar.a();
                this.f41065g.h();
            }
            this.f41071m = this.f41066h.d(new e(gVar, this.f41073o), lValueOf.longValue(), gVar.f41090a.longValue(), TimeUnit.NANOSECONDS, this.f41070l);
        } else {
            n0.d dVar2 = this.f41071m;
            if (dVar2 != null) {
                dVar2.a();
                this.f41072n = null;
                this.f41065g.d();
            }
        }
        this.f41068j.d(hVar.e().d(gVar.f41096g.a()).a());
        return x.f39796e;
    }

    @Override // io.grpc.n
    public void c(x xVar) {
        this.f41068j.c(xVar);
    }

    @Override // io.grpc.n
    public void f() {
        this.f41068j.f();
    }
}
