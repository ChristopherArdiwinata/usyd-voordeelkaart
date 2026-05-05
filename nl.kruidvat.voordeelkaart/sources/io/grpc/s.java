package io.grpc;

import c30.k0;
import c30.n0;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: NameResolver.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class s {

    /* JADX INFO: compiled from: NameResolver.java */
    class a extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f39761a;

        a(f fVar) {
            this.f39761a = fVar;
        }

        @Override // io.grpc.s.e, io.grpc.s.f
        public void a(x xVar) {
            this.f39761a.a(xVar);
        }

        @Override // io.grpc.s.e
        public void c(g gVar) {
            this.f39761a.b(gVar.a(), gVar.b());
        }
    }

    /* JADX INFO: compiled from: NameResolver.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f39763a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final k0 f39764b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final n0 f39765c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final h f39766d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ScheduledExecutorService f39767e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final c30.d f39768f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Executor f39769g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final String f39770h;

        /* JADX INFO: compiled from: NameResolver.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Integer f39771a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private k0 f39772b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private n0 f39773c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private h f39774d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private ScheduledExecutorService f39775e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private c30.d f39776f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private Executor f39777g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private String f39778h;

            a() {
            }

            public b a() {
                return new b(this.f39771a, this.f39772b, this.f39773c, this.f39774d, this.f39775e, this.f39776f, this.f39777g, this.f39778h, null);
            }

            public a b(c30.d dVar) {
                this.f39776f = (c30.d) ct.o.n(dVar);
                return this;
            }

            public a c(int i11) {
                this.f39771a = Integer.valueOf(i11);
                return this;
            }

            public a d(Executor executor) {
                this.f39777g = executor;
                return this;
            }

            public a e(String str) {
                this.f39778h = str;
                return this;
            }

            public a f(k0 k0Var) {
                this.f39772b = (k0) ct.o.n(k0Var);
                return this;
            }

            public a g(ScheduledExecutorService scheduledExecutorService) {
                this.f39775e = (ScheduledExecutorService) ct.o.n(scheduledExecutorService);
                return this;
            }

            public a h(h hVar) {
                this.f39774d = (h) ct.o.n(hVar);
                return this;
            }

            public a i(n0 n0Var) {
                this.f39773c = (n0) ct.o.n(n0Var);
                return this;
            }
        }

        /* synthetic */ b(Integer num, k0 k0Var, n0 n0Var, h hVar, ScheduledExecutorService scheduledExecutorService, c30.d dVar, Executor executor, String str, a aVar) {
            this(num, k0Var, n0Var, hVar, scheduledExecutorService, dVar, executor, str);
        }

        public static a g() {
            return new a();
        }

        public int a() {
            return this.f39763a;
        }

        public Executor b() {
            return this.f39769g;
        }

        public k0 c() {
            return this.f39764b;
        }

        public ScheduledExecutorService d() {
            ScheduledExecutorService scheduledExecutorService = this.f39767e;
            if (scheduledExecutorService != null) {
                return scheduledExecutorService;
            }
            throw new IllegalStateException("ScheduledExecutorService not set in Builder");
        }

        public h e() {
            return this.f39766d;
        }

        public n0 f() {
            return this.f39765c;
        }

        public String toString() {
            return ct.i.c(this).b("defaultPort", this.f39763a).d("proxyDetector", this.f39764b).d("syncContext", this.f39765c).d("serviceConfigParser", this.f39766d).d("scheduledExecutorService", this.f39767e).d("channelLogger", this.f39768f).d("executor", this.f39769g).d("overrideAuthority", this.f39770h).toString();
        }

        private b(Integer num, k0 k0Var, n0 n0Var, h hVar, ScheduledExecutorService scheduledExecutorService, c30.d dVar, Executor executor, String str) {
            this.f39763a = ((Integer) ct.o.o(num, "defaultPort not set")).intValue();
            this.f39764b = (k0) ct.o.o(k0Var, "proxyDetector not set");
            this.f39765c = (n0) ct.o.o(n0Var, "syncContext not set");
            this.f39766d = (h) ct.o.o(hVar, "serviceConfigParser not set");
            this.f39767e = scheduledExecutorService;
            this.f39768f = dVar;
            this.f39769g = executor;
            this.f39770h = str;
        }
    }

    /* JADX INFO: compiled from: NameResolver.java */
    public static abstract class d {
        public abstract String a();

        public abstract s b(URI uri, b bVar);
    }

    /* JADX INFO: compiled from: NameResolver.java */
    public static abstract class e implements f {
        @Override // io.grpc.s.f
        public abstract void a(x xVar);

        @Override // io.grpc.s.f
        @Deprecated
        public final void b(List<io.grpc.e> list, io.grpc.a aVar) {
            c(g.d().b(list).c(aVar).a());
        }

        public abstract void c(g gVar);
    }

    /* JADX INFO: compiled from: NameResolver.java */
    public interface f {
        void a(x xVar);

        void b(List<io.grpc.e> list, io.grpc.a aVar);
    }

    /* JADX INFO: compiled from: NameResolver.java */
    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<io.grpc.e> f39781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final io.grpc.a f39782b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final c f39783c;

        /* JADX INFO: compiled from: NameResolver.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private List<io.grpc.e> f39784a = Collections.EMPTY_LIST;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private io.grpc.a f39785b = io.grpc.a.f38626c;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private c f39786c;

            a() {
            }

            public g a() {
                return new g(this.f39784a, this.f39785b, this.f39786c);
            }

            public a b(List<io.grpc.e> list) {
                this.f39784a = list;
                return this;
            }

            public a c(io.grpc.a aVar) {
                this.f39785b = aVar;
                return this;
            }

            public a d(c cVar) {
                this.f39786c = cVar;
                return this;
            }
        }

        g(List<io.grpc.e> list, io.grpc.a aVar, c cVar) {
            this.f39781a = Collections.unmodifiableList(new ArrayList(list));
            this.f39782b = (io.grpc.a) ct.o.o(aVar, "attributes");
            this.f39783c = cVar;
        }

        public static a d() {
            return new a();
        }

        public List<io.grpc.e> a() {
            return this.f39781a;
        }

        public io.grpc.a b() {
            return this.f39782b;
        }

        public c c() {
            return this.f39783c;
        }

        public a e() {
            return d().b(this.f39781a).c(this.f39782b).d(this.f39783c);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return ct.k.a(this.f39781a, gVar.f39781a) && ct.k.a(this.f39782b, gVar.f39782b) && ct.k.a(this.f39783c, gVar.f39783c);
        }

        public int hashCode() {
            return ct.k.b(this.f39781a, this.f39782b, this.f39783c);
        }

        public String toString() {
            return ct.i.c(this).d("addresses", this.f39781a).d("attributes", this.f39782b).d("serviceConfig", this.f39783c).toString();
        }
    }

    /* JADX INFO: compiled from: NameResolver.java */
    public static abstract class h {
        public abstract c a(Map<String, ?> map);
    }

    public abstract String a();

    public abstract void c();

    public void d(e eVar) {
        e(eVar);
    }

    public void e(f fVar) {
        if (fVar instanceof e) {
            d((e) fVar);
        } else {
            d(new a(fVar));
        }
    }

    /* JADX INFO: compiled from: NameResolver.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x f39779a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f39780b;

        private c(Object obj) {
            this.f39780b = ct.o.o(obj, "config");
            this.f39779a = null;
        }

        public static c a(Object obj) {
            return new c(obj);
        }

        public static c b(x xVar) {
            return new c(xVar);
        }

        public Object c() {
            return this.f39780b;
        }

        public x d() {
            return this.f39779a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && c.class == obj.getClass()) {
                c cVar = (c) obj;
                if (ct.k.a(this.f39779a, cVar.f39779a) && ct.k.a(this.f39780b, cVar.f39780b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ct.k.b(this.f39779a, this.f39780b);
        }

        public String toString() {
            return this.f39780b != null ? ct.i.c(this).d("config", this.f39780b).toString() : ct.i.c(this).d("error", this.f39779a).toString();
        }

        private c(x xVar) {
            this.f39780b = null;
            this.f39779a = (x) ct.o.o(xVar, "status");
            ct.o.j(!xVar.o(), "cannot use OK status: %s", xVar);
        }
    }

    public void b() {
    }
}
