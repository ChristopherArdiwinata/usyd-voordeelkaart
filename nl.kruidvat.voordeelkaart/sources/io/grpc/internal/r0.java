package io.grpc.internal;

import io.grpc.b;
import io.grpc.c;
import io.grpc.internal.l2;
import io.grpc.internal.q2;
import io.grpc.internal.s;
import io.grpc.k;
import io.grpc.n;
import io.grpc.r;
import io.grpc.x;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: GrpcUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f39436a = Logger.getLogger(r0.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<x.b> f39437b = Collections.unmodifiableSet(EnumSet.of(x.b.OK, x.b.INVALID_ARGUMENT, x.b.NOT_FOUND, x.b.ALREADY_EXISTS, x.b.FAILED_PRECONDITION, x.b.ABORTED, x.b.OUT_OF_RANGE, x.b.DATA_LOSS));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f39438c = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r.g<Long> f39439d = r.g.e("grpc-timeout", new i());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r.g<String> f39440e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final r.g<byte[]> f39441f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final r.g<String> f39442g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final r.g<byte[]> f39443h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final r.g<String> f39444i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final r.g<String> f39445j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final r.g<String> f39446k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final r.g<String> f39447l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ct.r f39448m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final long f39449n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final long f39450o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final long f39451p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final c30.k0 f39452q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final c30.k0 f39453r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final b.c<Boolean> f39454s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final io.grpc.c f39455t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final l2.d<Executor> f39456u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final l2.d<ScheduledExecutorService> f39457v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final ct.u<ct.s> f39458w;

    /* JADX INFO: compiled from: GrpcUtil.java */
    class a implements c30.k0 {
        a() {
        }

        @Override // c30.k0
        public c30.j0 a(SocketAddress socketAddress) {
            return null;
        }
    }

    /* JADX INFO: compiled from: GrpcUtil.java */
    class b extends io.grpc.c {
        b() {
        }
    }

    /* JADX INFO: compiled from: GrpcUtil.java */
    class c implements l2.d<Executor> {
        c() {
        }

        @Override // io.grpc.internal.l2.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(Executor executor) {
            ((ExecutorService) executor).shutdown();
        }

        @Override // io.grpc.internal.l2.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Executor a() {
            return Executors.newCachedThreadPool(r0.j("grpc-default-executor-%d", true));
        }

        public String toString() {
            return "grpc-default-executor";
        }
    }

    /* JADX INFO: compiled from: GrpcUtil.java */
    class d implements l2.d<ScheduledExecutorService> {
        d() {
        }

        @Override // io.grpc.internal.l2.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(ScheduledExecutorService scheduledExecutorService) {
            scheduledExecutorService.shutdown();
        }

        @Override // io.grpc.internal.l2.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public ScheduledExecutorService a() {
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, r0.j("grpc-timer-%d", true));
            try {
                scheduledExecutorServiceNewScheduledThreadPool.getClass().getMethod("setRemoveOnCancelPolicy", Boolean.TYPE).invoke(scheduledExecutorServiceNewScheduledThreadPool, Boolean.TRUE);
            } catch (NoSuchMethodException unused) {
            } catch (RuntimeException e11) {
                throw e11;
            } catch (Exception e12) {
                throw new RuntimeException(e12);
            }
            return Executors.unconfigurableScheduledExecutorService(scheduledExecutorServiceNewScheduledThreadPool);
        }
    }

    /* JADX INFO: compiled from: GrpcUtil.java */
    class e implements ct.u<ct.s> {
        e() {
        }

        @Override // ct.u
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ct.s get() {
            return ct.s.c();
        }
    }

    /* JADX INFO: compiled from: GrpcUtil.java */
    class f implements t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c.a f39459a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t f39460b;

        f(c.a aVar, t tVar) {
            this.f39459a = aVar;
            this.f39460b = tVar;
        }

        @Override // io.grpc.internal.t
        public r c(c30.h0<?, ?> h0Var, io.grpc.r rVar, io.grpc.b bVar, io.grpc.c[] cVarArr) {
            io.grpc.c cVarA = this.f39459a.a(c.b.a().b(bVar).a(), rVar);
            ct.o.u(cVarArr[cVarArr.length - 1] == r0.f39455t, "lb tracer already assigned");
            cVarArr[cVarArr.length - 1] = cVarA;
            return this.f39460b.c(h0Var, rVar, bVar, cVarArr);
        }

        @Override // c30.e0
        public c30.c0 d() {
            return this.f39460b.d();
        }
    }

    /* JADX INFO: compiled from: GrpcUtil.java */
    private static final class g implements k.a<byte[]> {
        private g() {
        }

        /* synthetic */ g(a aVar) {
            this();
        }

        @Override // io.grpc.r.j
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public byte[] b(byte[] bArr) {
            return bArr;
        }

        @Override // io.grpc.r.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public byte[] a(byte[] bArr) {
            return bArr;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'NO_ERROR' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: GrpcUtil.java */
    public static final class h {
        private static final /* synthetic */ h[] $VALUES;
        public static final h CANCEL;
        public static final h COMPRESSION_ERROR;
        public static final h CONNECT_ERROR;
        public static final h ENHANCE_YOUR_CALM;
        public static final h FLOW_CONTROL_ERROR;
        public static final h FRAME_SIZE_ERROR;
        public static final h HTTP_1_1_REQUIRED;
        public static final h INADEQUATE_SECURITY;
        public static final h INTERNAL_ERROR;
        public static final h NO_ERROR;
        public static final h PROTOCOL_ERROR;
        public static final h REFUSED_STREAM;
        public static final h SETTINGS_TIMEOUT;
        public static final h STREAM_CLOSED;
        private static final h[] codeMap;
        private final int code;
        private final io.grpc.x status;

        static {
            io.grpc.x xVar = io.grpc.x.f39811t;
            h hVar = new h("NO_ERROR", 0, 0, xVar);
            NO_ERROR = hVar;
            io.grpc.x xVar2 = io.grpc.x.f39810s;
            h hVar2 = new h("PROTOCOL_ERROR", 1, 1, xVar2);
            PROTOCOL_ERROR = hVar2;
            h hVar3 = new h("INTERNAL_ERROR", 2, 2, xVar2);
            INTERNAL_ERROR = hVar3;
            h hVar4 = new h("FLOW_CONTROL_ERROR", 3, 3, xVar2);
            FLOW_CONTROL_ERROR = hVar4;
            h hVar5 = new h("SETTINGS_TIMEOUT", 4, 4, xVar2);
            SETTINGS_TIMEOUT = hVar5;
            h hVar6 = new h("STREAM_CLOSED", 5, 5, xVar2);
            STREAM_CLOSED = hVar6;
            h hVar7 = new h("FRAME_SIZE_ERROR", 6, 6, xVar2);
            FRAME_SIZE_ERROR = hVar7;
            h hVar8 = new h("REFUSED_STREAM", 7, 7, xVar);
            REFUSED_STREAM = hVar8;
            h hVar9 = new h("CANCEL", 8, 8, io.grpc.x.f39797f);
            CANCEL = hVar9;
            h hVar10 = new h("COMPRESSION_ERROR", 9, 9, xVar2);
            COMPRESSION_ERROR = hVar10;
            h hVar11 = new h("CONNECT_ERROR", 10, 10, xVar2);
            CONNECT_ERROR = hVar11;
            h hVar12 = new h("ENHANCE_YOUR_CALM", 11, 11, io.grpc.x.f39805n.q("Bandwidth exhausted"));
            ENHANCE_YOUR_CALM = hVar12;
            h hVar13 = new h("INADEQUATE_SECURITY", 12, 12, io.grpc.x.f39803l.q("Permission denied as protocol is not secure enough to call"));
            INADEQUATE_SECURITY = hVar13;
            h hVar14 = new h("HTTP_1_1_REQUIRED", 13, 13, io.grpc.x.f39798g);
            HTTP_1_1_REQUIRED = hVar14;
            $VALUES = new h[]{hVar, hVar2, hVar3, hVar4, hVar5, hVar6, hVar7, hVar8, hVar9, hVar10, hVar11, hVar12, hVar13, hVar14};
            codeMap = a();
        }

        private h(String str, int i11, int i12, io.grpc.x xVar) {
            this.code = i12;
            String str2 = "HTTP/2 error code: " + name();
            if (xVar.n() != null) {
                str2 = str2 + " (" + xVar.n() + ")";
            }
            this.status = xVar.q(str2);
        }

        private static h[] a() {
            h[] hVarArrValues = values();
            h[] hVarArr = new h[((int) hVarArrValues[hVarArrValues.length - 1].b()) + 1];
            for (h hVar : hVarArrValues) {
                hVarArr[(int) hVar.b()] = hVar;
            }
            return hVarArr;
        }

        public static h c(long j11) {
            h[] hVarArr = codeMap;
            if (j11 >= hVarArr.length || j11 < 0) {
                return null;
            }
            return hVarArr[(int) j11];
        }

        public static io.grpc.x h(long j11) {
            h hVarC = c(j11);
            if (hVarC != null) {
                return hVarC.d();
            }
            return io.grpc.x.h(INTERNAL_ERROR.d().m().c()).q("Unrecognized HTTP/2 error code: " + j11);
        }

        public static h valueOf(String str) {
            return (h) Enum.valueOf(h.class, str);
        }

        public static h[] values() {
            return (h[]) $VALUES.clone();
        }

        public long b() {
            return this.code;
        }

        public io.grpc.x d() {
            return this.status;
        }
    }

    /* JADX INFO: compiled from: GrpcUtil.java */
    static class i implements r.d<Long> {
        i() {
        }

        @Override // io.grpc.r.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Long b(String str) {
            ct.o.e(str.length() > 0, "empty timeout");
            ct.o.e(str.length() <= 9, "bad timeout format");
            long j11 = Long.parseLong(str.substring(0, str.length() - 1));
            char cCharAt = str.charAt(str.length() - 1);
            if (cCharAt == 'H') {
                return Long.valueOf(TimeUnit.HOURS.toNanos(j11));
            }
            if (cCharAt == 'M') {
                return Long.valueOf(TimeUnit.MINUTES.toNanos(j11));
            }
            if (cCharAt == 'S') {
                return Long.valueOf(TimeUnit.SECONDS.toNanos(j11));
            }
            if (cCharAt == 'u') {
                return Long.valueOf(TimeUnit.MICROSECONDS.toNanos(j11));
            }
            if (cCharAt == 'm') {
                return Long.valueOf(TimeUnit.MILLISECONDS.toNanos(j11));
            }
            if (cCharAt == 'n') {
                return Long.valueOf(j11);
            }
            throw new IllegalArgumentException(String.format("Invalid timeout unit: %s", Character.valueOf(cCharAt)));
        }

        @Override // io.grpc.r.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public String a(Long l11) {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            if (l11.longValue() < 0) {
                throw new IllegalArgumentException("Timeout too small");
            }
            if (l11.longValue() < 100000000) {
                return l11 + "n";
            }
            if (l11.longValue() < 100000000000L) {
                return timeUnit.toMicros(l11.longValue()) + "u";
            }
            if (l11.longValue() < 100000000000000L) {
                return timeUnit.toMillis(l11.longValue()) + "m";
            }
            if (l11.longValue() < 100000000000000000L) {
                return timeUnit.toSeconds(l11.longValue()) + m20.a.f49005b;
            }
            if (l11.longValue() < 6000000000000000000L) {
                return timeUnit.toMinutes(l11.longValue()) + "M";
            }
            return timeUnit.toHours(l11.longValue()) + com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n;
        }
    }

    static {
        r.d<String> dVar = io.grpc.r.f39747e;
        f39440e = r.g.e("grpc-encoding", dVar);
        a aVar = null;
        f39441f = io.grpc.k.b("grpc-accept-encoding", new g(aVar));
        f39442g = r.g.e("content-encoding", dVar);
        f39443h = io.grpc.k.b("accept-encoding", new g(aVar));
        f39444i = r.g.e("content-length", dVar);
        f39445j = r.g.e("content-type", dVar);
        f39446k = r.g.e("te", dVar);
        f39447l = r.g.e("user-agent", dVar);
        f39448m = ct.r.a(',').c();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f39449n = timeUnit.toNanos(20L);
        f39450o = TimeUnit.HOURS.toNanos(2L);
        f39451p = timeUnit.toNanos(20L);
        f39452q = new x1();
        f39453r = new a();
        f39454s = b.c.b("io.grpc.internal.CALL_OPTIONS_RPC_OWNED_BY_BALANCER");
        f39455t = new b();
        f39456u = new c();
        f39457v = new d();
        f39458w = new e();
    }

    private r0() {
    }

    public static URI b(String str) {
        String str2;
        ct.o.o(str, "authority");
        try {
            str2 = str;
            try {
                return new URI(null, str2, null, null, null);
            } catch (URISyntaxException e11) {
                e = e11;
                throw new IllegalArgumentException("Invalid authority: " + str2, e);
            }
        } catch (URISyntaxException e12) {
            e = e12;
            str2 = str;
        }
    }

    public static String c(String str) {
        ct.o.j(b(str).getAuthority().indexOf(64) == -1, "Userinfo must not be present on authority: '%s'", str);
        return str;
    }

    static void d(q2.a aVar) {
        while (true) {
            InputStream next = aVar.next();
            if (next == null) {
                return;
            } else {
                e(next);
            }
        }
    }

    public static void e(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e11) {
            f39436a.log(Level.WARNING, "exception caught in closeQuietly", (Throwable) e11);
        }
    }

    public static io.grpc.c[] f(io.grpc.b bVar, io.grpc.r rVar, int i11, boolean z11) {
        List<c.a> listI = bVar.i();
        int size = listI.size();
        io.grpc.c[] cVarArr = new io.grpc.c[size + 1];
        c.b bVarA = c.b.a().b(bVar).d(i11).c(z11).a();
        for (int i12 = 0; i12 < listI.size(); i12++) {
            cVarArr[i12] = listI.get(i12).a(bVarA, rVar);
        }
        cVarArr[size] = f39455t;
        return cVarArr;
    }

    public static boolean g(String str, boolean z11) {
        String property = System.getenv(str);
        if (property == null) {
            property = System.getProperty(str);
        }
        return z11 ? ct.t.a(property) || Boolean.parseBoolean(property) : !ct.t.a(property) && Boolean.parseBoolean(property);
    }

    public static String h(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        if (str2 != null) {
            sb2.append(str2);
            sb2.append(' ');
        }
        sb2.append("grpc-java-");
        sb2.append(str);
        sb2.append('/');
        sb2.append("1.62.2");
        return sb2.toString();
    }

    public static String i(InetSocketAddress inetSocketAddress) {
        try {
            return (String) InetSocketAddress.class.getMethod("getHostString", null).invoke(inetSocketAddress, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return inetSocketAddress.getHostName();
        }
    }

    public static ThreadFactory j(String str, boolean z11) {
        return new com.google.common.util.concurrent.h().e(z11).f(str).b();
    }

    static t k(n.f fVar, boolean z11) {
        n.i iVarC = fVar.c();
        t tVarA = iVarC != null ? ((t2) iVarC.e()).a() : null;
        if (tVarA != null) {
            c.a aVarB = fVar.b();
            return aVarB == null ? tVarA : new f(aVarB, tVarA);
        }
        if (!fVar.a().o()) {
            if (fVar.d()) {
                return new h0(o(fVar.a()), s.a.DROPPED);
            }
            if (!z11) {
                return new h0(o(fVar.a()), s.a.PROCESSED);
            }
        }
        return null;
    }

    private static x.b l(int i11) {
        if (i11 >= 100 && i11 < 200) {
            return x.b.INTERNAL;
        }
        if (i11 != 400) {
            if (i11 == 401) {
                return x.b.UNAUTHENTICATED;
            }
            if (i11 == 403) {
                return x.b.PERMISSION_DENIED;
            }
            if (i11 == 404) {
                return x.b.UNIMPLEMENTED;
            }
            if (i11 != 429) {
                if (i11 != 431) {
                    switch (i11) {
                        case 502:
                        case 503:
                        case 504:
                            break;
                        default:
                            return x.b.UNKNOWN;
                    }
                }
            }
            return x.b.UNAVAILABLE;
        }
        return x.b.INTERNAL;
    }

    public static io.grpc.x m(int i11) {
        return l(i11).b().q("HTTP status code " + i11);
    }

    public static boolean n(String str) {
        char cCharAt;
        if (str == null || 16 > str.length()) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        if (lowerCase.startsWith("application/grpc")) {
            return lowerCase.length() == 16 || (cCharAt = lowerCase.charAt(16)) == '+' || cCharAt == ';';
        }
        return false;
    }

    public static io.grpc.x o(io.grpc.x xVar) {
        ct.o.d(xVar != null);
        if (!f39437b.contains(xVar.m())) {
            return xVar;
        }
        return io.grpc.x.f39810s.q("Inappropriate status code from control plane: " + xVar.m() + " " + xVar.n()).p(xVar.l());
    }

    public static boolean p(io.grpc.b bVar) {
        return !Boolean.TRUE.equals(bVar.h(f39454s));
    }
}
