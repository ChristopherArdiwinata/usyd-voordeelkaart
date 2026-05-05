package io.grpc.internal;

import com.google.common.base.VerifyException;
import io.grpc.internal.l2;
import io.grpc.s;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: DnsNameResolver.java */
/* JADX INFO: loaded from: classes5.dex */
public class d0 extends io.grpc.s {
    private static final g A;
    private static String B;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Logger f38964s = Logger.getLogger(d0.class.getName());

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Set<String> f38965t = Collections.unmodifiableSet(new HashSet(Arrays.asList("clientLanguage", "percentage", "clientHostname", "serviceConfig")));

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f38966u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f38967v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f38968w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static boolean f38969x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static boolean f38970y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected static boolean f38971z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final c30.k0 f38972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Random f38973b = new Random();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected volatile b f38974c = d.INSTANCE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicReference<f> f38975d = new AtomicReference<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f38976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f38977f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f38978g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final l2.d<Executor> f38979h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f38980i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final c30.n0 f38981j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ct.s f38982k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected boolean f38983l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f38984m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Executor f38985n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f38986o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final s.h f38987p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f38988q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private s.e f38989r;

    /* JADX INFO: compiled from: DnsNameResolver.java */
    public interface b {
        List<InetAddress> a(String str) throws Exception;
    }

    /* JADX INFO: compiled from: DnsNameResolver.java */
    protected static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private io.grpc.x f38990a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<io.grpc.e> f38991b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private s.c f38992c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public io.grpc.a f38993d;

        private c() {
        }
    }

    /* JADX INFO: compiled from: DnsNameResolver.java */
    private enum d implements b {
        INSTANCE;

        @Override // io.grpc.internal.d0.b
        public List<InetAddress> a(String str) throws UnknownHostException {
            return Collections.unmodifiableList(Arrays.asList(InetAddress.getAllByName(str)));
        }
    }

    /* JADX INFO: compiled from: DnsNameResolver.java */
    private final class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s.e f38994a;

        /* JADX INFO: compiled from: DnsNameResolver.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ boolean f38996a;

            a(boolean z11) {
                this.f38996a = z11;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f38996a) {
                    d0 d0Var = d0.this;
                    d0Var.f38983l = true;
                    if (d0Var.f38980i > 0) {
                        d0.this.f38982k.f().g();
                    }
                }
                d0.this.f38988q = false;
            }
        }

        e(s.e eVar) {
            this.f38994a = (s.e) ct.o.o(eVar, "savedListener");
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z11;
            c30.n0 n0Var;
            a aVar;
            io.grpc.e eVarN;
            s.g.a aVarD;
            Logger logger = d0.f38964s;
            Level level = Level.FINER;
            if (logger.isLoggable(level)) {
                d0.f38964s.finer("Attempting DNS resolution of " + d0.this.f38977f);
            }
            c cVarO = null;
            try {
                try {
                    eVarN = d0.this.n();
                    aVarD = s.g.d();
                } catch (IOException e11) {
                    this.f38994a.a(io.grpc.x.f39811t.q("Unable to resolve host " + d0.this.f38977f).p(e11));
                    z11 = 0 != 0 && null.f38990a == null;
                    n0Var = d0.this.f38981j;
                    aVar = new a(z11);
                }
                if (eVarN != null) {
                    if (d0.f38964s.isLoggable(level)) {
                        d0.f38964s.finer("Using proxy address " + eVarN);
                    }
                    aVarD.b(Collections.singletonList(eVarN));
                } else {
                    cVarO = d0.this.o(false);
                    if (cVarO.f38990a != null) {
                        this.f38994a.a(cVarO.f38990a);
                        z11 = cVarO != null && cVarO.f38990a == null;
                        n0Var = d0.this.f38981j;
                        aVar = new a(z11);
                        n0Var.execute(aVar);
                    }
                    if (cVarO.f38991b != null) {
                        aVarD.b(cVarO.f38991b);
                    }
                    if (cVarO.f38992c != null) {
                        aVarD.d(cVarO.f38992c);
                    }
                    io.grpc.a aVar2 = cVarO.f38993d;
                    if (aVar2 != null) {
                        aVarD.c(aVar2);
                    }
                }
                this.f38994a.c(aVarD.a());
                z11 = cVarO != null && cVarO.f38990a == null;
                n0Var = d0.this.f38981j;
                aVar = new a(z11);
                n0Var.execute(aVar);
            } catch (Throwable th2) {
                d0.this.f38981j.execute(new a(0 != 0 && null.f38990a == null));
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: DnsNameResolver.java */
    public interface f {
        List<String> a(String str) throws Exception;
    }

    /* JADX INFO: compiled from: DnsNameResolver.java */
    interface g {
        f a();

        Throwable b();
    }

    static {
        String property = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi", "true");
        f38966u = property;
        String property2 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi_localhost", "false");
        f38967v = property2;
        String property3 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_service_config", "false");
        f38968w = property3;
        f38969x = Boolean.parseBoolean(property);
        f38970y = Boolean.parseBoolean(property2);
        f38971z = Boolean.parseBoolean(property3);
        A = v(d0.class.getClassLoader());
    }

    protected d0(String str, String str2, s.b bVar, l2.d<Executor> dVar, ct.s sVar, boolean z11) {
        ct.o.o(bVar, "args");
        this.f38979h = dVar;
        URI uriCreate = URI.create("//" + ((String) ct.o.o(str2, "name")));
        ct.o.j(uriCreate.getHost() != null, "Invalid DNS name: %s", str2);
        this.f38976e = (String) ct.o.p(uriCreate.getAuthority(), "nameUri (%s) doesn't have an authority", uriCreate);
        this.f38977f = uriCreate.getHost();
        if (uriCreate.getPort() == -1) {
            this.f38978g = bVar.a();
        } else {
            this.f38978g = uriCreate.getPort();
        }
        this.f38972a = (c30.k0) ct.o.o(bVar.c(), "proxyDetector");
        this.f38980i = s(z11);
        this.f38982k = (ct.s) ct.o.o(sVar, "stopwatch");
        this.f38981j = (c30.n0) ct.o.o(bVar.f(), "syncContext");
        Executor executorB = bVar.b();
        this.f38985n = executorB;
        this.f38986o = executorB == null;
        this.f38987p = (s.h) ct.o.o(bVar.e(), "serviceConfigParser");
    }

    private List<io.grpc.e> A() {
        Exception e11 = null;
        try {
            try {
                List<InetAddress> listA = this.f38974c.a(this.f38977f);
                ArrayList arrayList = new ArrayList(listA.size());
                Iterator<InetAddress> it = listA.iterator();
                while (it.hasNext()) {
                    arrayList.add(new io.grpc.e(new InetSocketAddress(it.next(), this.f38978g)));
                }
                return Collections.unmodifiableList(arrayList);
            } catch (Exception e12) {
                e11 = e12;
                ct.x.f(e11);
                throw new RuntimeException(e11);
            }
        } catch (Throwable th2) {
            if (e11 != null) {
                f38964s.log(Level.FINE, "Address resolution failure", (Throwable) e11);
            }
            throw th2;
        }
    }

    private s.c B() {
        List<String> listA = Collections.EMPTY_LIST;
        f fVarU = u();
        if (fVarU != null) {
            try {
                listA = fVarU.a("_grpc_config." + this.f38977f);
            } catch (Exception e11) {
                f38964s.log(Level.FINE, "ServiceConfig resolution failure", (Throwable) e11);
            }
        }
        if (listA.isEmpty()) {
            f38964s.log(Level.FINE, "No TXT records found for {0}", new Object[]{this.f38977f});
            return null;
        }
        s.c cVarX = x(listA, this.f38973b, r());
        if (cVarX == null) {
            return null;
        }
        if (cVarX.d() != null) {
            return s.c.b(cVarX.d());
        }
        return this.f38987p.a((Map) cVarX.c());
    }

    protected static boolean C(boolean z11, boolean z12, String str) {
        if (!z11) {
            return false;
        }
        if ("localhost".equalsIgnoreCase(str)) {
            return z12;
        }
        if (str.contains(":")) {
            return false;
        }
        boolean z13 = true;
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt != '.') {
                z13 &= cCharAt >= '0' && cCharAt <= '9';
            }
        }
        return true ^ z13;
    }

    private boolean m() {
        if (!this.f38983l) {
            return true;
        }
        long j11 = this.f38980i;
        if (j11 != 0) {
            return j11 > 0 && this.f38982k.d(TimeUnit.NANOSECONDS) > this.f38980i;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public io.grpc.e n() throws IOException {
        c30.j0 j0VarA = this.f38972a.a(InetSocketAddress.createUnresolved(this.f38977f, this.f38978g));
        if (j0VarA != null) {
            return new io.grpc.e(j0VarA);
        }
        return null;
    }

    private static final List<String> p(Map<String, ?> map) {
        return b1.g(map, "clientLanguage");
    }

    private static final List<String> q(Map<String, ?> map) {
        return b1.g(map, "clientHostname");
    }

    private static String r() {
        if (B == null) {
            try {
                B = InetAddress.getLocalHost().getHostName();
            } catch (UnknownHostException e11) {
                throw new RuntimeException(e11);
            }
        }
        return B;
    }

    private static long s(boolean z11) {
        if (z11) {
            return 0L;
        }
        String property = System.getProperty("networkaddress.cache.ttl");
        long j11 = 30;
        if (property != null) {
            try {
                j11 = Long.parseLong(property);
            } catch (NumberFormatException unused) {
                f38964s.log(Level.WARNING, "Property({0}) valid is not valid number format({1}), fall back to default({2})", new Object[]{"networkaddress.cache.ttl", property, 30L});
            }
        }
        return j11 > 0 ? TimeUnit.SECONDS.toNanos(j11) : j11;
    }

    private static final Double t(Map<String, ?> map) {
        return b1.h(map, "percentage");
    }

    static g v(ClassLoader classLoader) {
        try {
            try {
                try {
                    g gVar = (g) Class.forName("io.grpc.internal.z0", true, classLoader).asSubclass(g.class).getConstructor(null).newInstance(null);
                    if (gVar.b() == null) {
                        return gVar;
                    }
                    f38964s.log(Level.FINE, "JndiResourceResolverFactory not available, skipping.", gVar.b());
                    return null;
                } catch (Exception e11) {
                    f38964s.log(Level.FINE, "Can't construct JndiResourceResolverFactory, skipping.", (Throwable) e11);
                    return null;
                }
            } catch (Exception e12) {
                f38964s.log(Level.FINE, "Can't find JndiResourceResolverFactory ctor, skipping.", (Throwable) e12);
                return null;
            }
        } catch (ClassCastException e13) {
            f38964s.log(Level.FINE, "Unable to cast JndiResourceResolverFactory, skipping.", (Throwable) e13);
            return null;
        } catch (ClassNotFoundException e14) {
            f38964s.log(Level.FINE, "Unable to find JndiResourceResolverFactory, skipping.", (Throwable) e14);
            return null;
        }
    }

    static Map<String, ?> w(Map<String, ?> map, Random random, String str) {
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            ct.z.a(f38965t.contains(entry.getKey()), "Bad key: %s", entry);
        }
        List<String> listP = p(map);
        if (listP != null && !listP.isEmpty()) {
            Iterator<String> it = listP.iterator();
            while (it.hasNext()) {
                if ("java".equalsIgnoreCase(it.next())) {
                }
            }
            return null;
        }
        Double dT = t(map);
        if (dT != null) {
            int iIntValue = dT.intValue();
            ct.z.a(iIntValue >= 0 && iIntValue <= 100, "Bad percentage: %s", dT);
            if (random.nextInt(100) >= iIntValue) {
                return null;
            }
        }
        List<String> listQ = q(map);
        if (listQ != null && !listQ.isEmpty()) {
            Iterator<String> it2 = listQ.iterator();
            while (it2.hasNext()) {
                if (it2.next().equals(str)) {
                }
            }
            return null;
        }
        Map<String, ?> mapJ = b1.j(map, "serviceConfig");
        if (mapJ != null) {
            return mapJ;
        }
        throw new VerifyException(String.format("key '%s' missing in '%s'", map, "serviceConfig"));
    }

    static s.c x(List<String> list, Random random, String str) {
        try {
            Iterator<Map<String, ?>> it = y(list).iterator();
            Map<String, ?> mapW = null;
            while (it.hasNext()) {
                try {
                    mapW = w(it.next(), random, str);
                    if (mapW != null) {
                        break;
                    }
                } catch (RuntimeException e11) {
                    return s.c.b(io.grpc.x.f39798g.q("failed to pick service config choice").p(e11));
                }
            }
            if (mapW == null) {
                return null;
            }
            return s.c.a(mapW);
        } catch (IOException | RuntimeException e12) {
            return s.c.b(io.grpc.x.f39798g.q("failed to parse TXT records").p(e12));
        }
    }

    static List<Map<String, ?>> y(List<String> list) throws IOException {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str.startsWith("grpc_config=")) {
                Object objA = a1.a(str.substring(12));
                if (!(objA instanceof List)) {
                    throw new ClassCastException("wrong type " + objA);
                }
                arrayList.addAll(b1.a((List) objA));
            } else {
                f38964s.log(Level.FINE, "Ignoring non service config {0}", new Object[]{str});
            }
        }
        return arrayList;
    }

    private void z() {
        if (this.f38988q || this.f38984m || !m()) {
            return;
        }
        this.f38988q = true;
        this.f38985n.execute(new e(this.f38989r));
    }

    @Override // io.grpc.s
    public String a() {
        return this.f38976e;
    }

    @Override // io.grpc.s
    public void b() {
        ct.o.u(this.f38989r != null, "not started");
        z();
    }

    @Override // io.grpc.s
    public void c() {
        if (this.f38984m) {
            return;
        }
        this.f38984m = true;
        Executor executor = this.f38985n;
        if (executor == null || !this.f38986o) {
            return;
        }
        this.f38985n = (Executor) l2.f(this.f38979h, executor);
    }

    @Override // io.grpc.s
    public void d(s.e eVar) {
        ct.o.u(this.f38989r == null, "already started");
        if (this.f38986o) {
            this.f38985n = (Executor) l2.d(this.f38979h);
        }
        this.f38989r = (s.e) ct.o.o(eVar, "listener");
        z();
    }

    protected c o(boolean z11) {
        c cVar = new c();
        try {
            cVar.f38991b = A();
        } catch (Exception e11) {
            if (!z11) {
                cVar.f38990a = io.grpc.x.f39811t.q("Unable to resolve host " + this.f38977f).p(e11);
                return cVar;
            }
        }
        if (f38971z) {
            cVar.f38992c = B();
        }
        return cVar;
    }

    protected f u() {
        g gVar;
        if (!C(f38969x, f38970y, this.f38977f)) {
            return null;
        }
        f fVar = this.f38975d.get();
        return (fVar != null || (gVar = A) == null) ? fVar : gVar.a();
    }
}
