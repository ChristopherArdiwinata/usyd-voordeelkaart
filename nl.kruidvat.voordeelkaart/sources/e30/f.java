package e30;

import c30.p0;
import io.grpc.internal.c1;
import io.grpc.internal.g;
import io.grpc.internal.h1;
import io.grpc.internal.l2;
import io.grpc.internal.m2;
import io.grpc.internal.p1;
import io.grpc.internal.r0;
import io.grpc.internal.u;
import io.grpc.internal.u2;
import io.grpc.internal.w;
import io.grpc.okhttp.internal.b;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.security.GeneralSecurityException;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: OkHttpChannelBuilder.java */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends io.grpc.f<f> {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Logger f24743r = Logger.getLogger(f.class.getName());

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final io.grpc.okhttp.internal.b f24744s = new b.C0564b(io.grpc.okhttp.internal.b.f39689f).f(io.grpc.okhttp.internal.a.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, io.grpc.okhttp.internal.a.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, io.grpc.okhttp.internal.a.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, io.grpc.okhttp.internal.a.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, io.grpc.okhttp.internal.a.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, io.grpc.okhttp.internal.a.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256).i(io.grpc.okhttp.internal.k.TLS_1_2).h(true).e();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final long f24745t = TimeUnit.DAYS.toNanos(1000);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final l2.d<Executor> f24746u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final p1<Executor> f24747v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final EnumSet<p0> f24748w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h1 f24749a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SocketFactory f24753e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SSLSocketFactory f24754f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private HostnameVerifier f24756h;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f24762n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private u2.b f24750b = u2.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p1<Executor> f24751c = f24747v;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p1<ScheduledExecutorService> f24752d = m2.c(r0.f39457v);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private io.grpc.okhttp.internal.b f24757i = f24744s;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c f24758j = c.TLS;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f24759k = Long.MAX_VALUE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f24760l = r0.f39449n;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f24761m = 65535;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f24763o = 4194304;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f24764p = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f24765q = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f24755g = false;

    /* JADX INFO: compiled from: OkHttpChannelBuilder.java */
    class a implements l2.d<Executor> {
        a() {
        }

        @Override // io.grpc.internal.l2.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(Executor executor) {
            ((ExecutorService) executor).shutdown();
        }

        @Override // io.grpc.internal.l2.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Executor a() {
            return Executors.newCachedThreadPool(r0.j("grpc-okhttp-%d", true));
        }
    }

    /* JADX INFO: compiled from: OkHttpChannelBuilder.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f24766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f24767b;

        static {
            int[] iArr = new int[c.values().length];
            f24767b = iArr;
            try {
                iArr[c.PLAINTEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24767b[c.TLS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[e30.e.values().length];
            f24766a = iArr2;
            try {
                iArr2[e30.e.TLS.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24766a[e30.e.PLAINTEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: OkHttpChannelBuilder.java */
    private enum c {
        TLS,
        PLAINTEXT
    }

    /* JADX INFO: compiled from: OkHttpChannelBuilder.java */
    private final class d implements h1.b {
        private d() {
        }

        @Override // io.grpc.internal.h1.b
        public int a() {
            return f.this.i();
        }

        /* synthetic */ d(f fVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: OkHttpChannelBuilder.java */
    private final class e implements h1.c {
        private e() {
        }

        @Override // io.grpc.internal.h1.c
        public u a() {
            return f.this.f();
        }

        /* synthetic */ e(f fVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: e30.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: OkHttpChannelBuilder.java */
    static final class C0354f implements u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p1<Executor> f24770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f24771b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p1<ScheduledExecutorService> f24772c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final ScheduledExecutorService f24773d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final u2.b f24774e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final SocketFactory f24775f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final SSLSocketFactory f24776g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final HostnameVerifier f24777h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final io.grpc.okhttp.internal.b f24778i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final int f24779j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final boolean f24780k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final long f24781l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final io.grpc.internal.g f24782m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final long f24783n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final int f24784o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final boolean f24785p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final int f24786q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final boolean f24787r;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private boolean f24788x;

        /* JADX INFO: renamed from: e30.f$f$a */
        /* JADX INFO: compiled from: OkHttpChannelBuilder.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ g.b f24789a;

            a(g.b bVar) {
                this.f24789a = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f24789a.a();
            }
        }

        /* synthetic */ C0354f(p1 p1Var, p1 p1Var2, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, io.grpc.okhttp.internal.b bVar, int i11, boolean z11, long j11, long j12, int i12, boolean z12, int i13, u2.b bVar2, boolean z13, a aVar) {
            this(p1Var, p1Var2, socketFactory, sSLSocketFactory, hostnameVerifier, bVar, i11, z11, j11, j12, i12, z12, i13, bVar2, z13);
        }

        @Override // io.grpc.internal.u
        public ScheduledExecutorService G0() {
            return this.f24773d;
        }

        @Override // io.grpc.internal.u
        public Collection<Class<? extends SocketAddress>> O1() {
            return f.j();
        }

        @Override // io.grpc.internal.u, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f24788x) {
                return;
            }
            this.f24788x = true;
            this.f24770a.b(this.f24771b);
            this.f24772c.b(this.f24773d);
        }

        @Override // io.grpc.internal.u
        public w n1(SocketAddress socketAddress, u.a aVar, c30.d dVar) {
            if (this.f24788x) {
                throw new IllegalStateException("The transport factory is closed.");
            }
            g.b bVarD = this.f24782m.d();
            i iVar = new i(this, (InetSocketAddress) socketAddress, aVar.a(), aVar.d(), aVar.b(), aVar.c(), new a(bVarD));
            if (this.f24780k) {
                iVar.T(true, bVarD.b(), this.f24783n, this.f24785p);
            }
            return iVar;
        }

        private C0354f(p1<Executor> p1Var, p1<ScheduledExecutorService> p1Var2, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, io.grpc.okhttp.internal.b bVar, int i11, boolean z11, long j11, long j12, int i12, boolean z12, int i13, u2.b bVar2, boolean z13) {
            this.f24770a = p1Var;
            this.f24771b = p1Var.a();
            this.f24772c = p1Var2;
            this.f24773d = p1Var2.a();
            this.f24775f = socketFactory;
            this.f24776g = sSLSocketFactory;
            this.f24777h = hostnameVerifier;
            this.f24778i = bVar;
            this.f24779j = i11;
            this.f24780k = z11;
            this.f24781l = j11;
            this.f24782m = new io.grpc.internal.g("keepalive time nanos", j11);
            this.f24783n = j12;
            this.f24784o = i12;
            this.f24785p = z12;
            this.f24786q = i13;
            this.f24787r = z13;
            this.f24774e = (u2.b) ct.o.o(bVar2, "transportTracerFactory");
        }
    }

    static {
        a aVar = new a();
        f24746u = aVar;
        f24747v = m2.c(aVar);
        f24748w = EnumSet.of(p0.MTLS, p0.CUSTOM_MANAGERS);
    }

    private f(String str) {
        a aVar = null;
        this.f24749a = new h1(str, new e(this, aVar), new d(this, aVar));
    }

    public static f h(String str) {
        return new f(str);
    }

    static Collection<Class<? extends SocketAddress>> j() {
        return Collections.singleton(InetSocketAddress.class);
    }

    @Override // io.grpc.f
    protected io.grpc.q<?> e() {
        return this.f24749a;
    }

    C0354f f() {
        return new C0354f(this.f24751c, this.f24752d, this.f24753e, g(), this.f24756h, this.f24757i, this.f24763o, this.f24759k != Long.MAX_VALUE, this.f24759k, this.f24760l, this.f24761m, this.f24762n, this.f24764p, this.f24750b, false, null);
    }

    SSLSocketFactory g() {
        int i11 = b.f24767b[this.f24758j.ordinal()];
        if (i11 == 1) {
            return null;
        }
        if (i11 != 2) {
            throw new RuntimeException("Unknown negotiation type: " + this.f24758j);
        }
        try {
            if (this.f24754f == null) {
                this.f24754f = SSLContext.getInstance("Default", io.grpc.okhttp.internal.h.e().g()).getSocketFactory();
            }
            return this.f24754f;
        } catch (GeneralSecurityException e11) {
            throw new RuntimeException("TLS Provider failure", e11);
        }
    }

    int i() {
        int i11 = b.f24767b[this.f24758j.ordinal()];
        if (i11 == 1) {
            return 80;
        }
        if (i11 == 2) {
            return 443;
        }
        throw new AssertionError(this.f24758j + " not handled");
    }

    @Override // io.grpc.q
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public f c(long j11, TimeUnit timeUnit) {
        ct.o.e(j11 > 0, "keepalive time must be positive");
        long nanos = timeUnit.toNanos(j11);
        this.f24759k = nanos;
        long jL = c1.l(nanos);
        this.f24759k = jL;
        if (jL >= f24745t) {
            this.f24759k = Long.MAX_VALUE;
        }
        return this;
    }

    @Override // io.grpc.q
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public f d() {
        ct.o.u(!this.f24755g, "Cannot change security when using ChannelCredentials");
        this.f24758j = c.PLAINTEXT;
        return this;
    }
}
