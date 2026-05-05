package io.grpc.internal;

import io.grpc.internal.f0;
import java.lang.reflect.Method;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: ManagedChannelImplBuilder.java */
/* JADX INFO: loaded from: classes5.dex */
public final class h1 extends io.grpc.q<h1> {
    private static final Logger H = Logger.getLogger(h1.class.getName());
    static final long I = TimeUnit.MINUTES.toMillis(30);
    static final long J = TimeUnit.SECONDS.toMillis(1);
    private static final p1<? extends Executor> K = m2.c(r0.f39456u);
    private static final c30.s L = c30.s.c();
    private static final c30.m M = c30.m.a();
    private static final Method N;
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private boolean E;
    private final c F;
    private final b G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    p1<? extends Executor> f39189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    p1<? extends Executor> f39190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<c30.f> f39191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    io.grpc.u f39192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final List<c30.i> f39193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final String f39194f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final c30.a f39195g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final SocketAddress f39196h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    String f39197i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    String f39198j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    String f39199k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f39200l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    c30.s f39201m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    c30.m f39202n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    long f39203o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f39204p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f39205q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    long f39206r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    long f39207s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f39208t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    c30.x f39209u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f39210v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    Map<String, ?> f39211w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f39212x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    c30.k0 f39213y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f39214z;

    /* JADX INFO: compiled from: ManagedChannelImplBuilder.java */
    public interface b {
        int a();
    }

    /* JADX INFO: compiled from: ManagedChannelImplBuilder.java */
    public interface c {
        u a();
    }

    /* JADX INFO: compiled from: ManagedChannelImplBuilder.java */
    private static final class d implements b {
        private d() {
        }

        @Override // io.grpc.internal.h1.b
        public int a() {
            return 443;
        }
    }

    static {
        Method declaredMethod;
        try {
            Class<?> cls = Class.forName("io.grpc.census.InternalCensusStatsAccessor");
            Class cls2 = Boolean.TYPE;
            declaredMethod = cls.getDeclaredMethod("getClientInterceptor", cls2, cls2, cls2, cls2);
        } catch (ClassNotFoundException e11) {
            H.log(Level.FINE, "Unable to apply census stats", (Throwable) e11);
            declaredMethod = null;
        } catch (NoSuchMethodException e12) {
            H.log(Level.FINE, "Unable to apply census stats", (Throwable) e12);
            declaredMethod = null;
        }
        N = declaredMethod;
    }

    public h1(String str, c cVar, b bVar) {
        this(str, null, null, cVar, bVar);
    }

    @Override // io.grpc.q
    public c30.g0 a() {
        return new i1(new g1(this, this.F.a(), new f0.a(), m2.c(r0.f39456u), r0.f39458w, f(), r2.f39463a));
    }

    int e() {
        return this.G.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    java.util.List<c30.f> f() {
        /*
            r10 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List<c30.f> r1 = r10.f39191c
            r0.<init>(r1)
            java.util.List r1 = c30.a0.a()
            r2 = 0
            if (r1 == 0) goto L13
            r0.addAll(r1)
            r1 = 1
            goto L14
        L13:
            r1 = r2
        L14:
            java.lang.String r3 = "Unable to apply census stats"
            r4 = 0
            if (r1 != 0) goto L5d
            boolean r5 = r10.f39214z
            if (r5 == 0) goto L5d
            java.lang.reflect.Method r5 = io.grpc.internal.h1.N
            if (r5 == 0) goto L57
            boolean r6 = r10.A     // Catch: java.lang.reflect.InvocationTargetException -> L44 java.lang.IllegalAccessException -> L46
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)     // Catch: java.lang.reflect.InvocationTargetException -> L44 java.lang.IllegalAccessException -> L46
            boolean r7 = r10.B     // Catch: java.lang.reflect.InvocationTargetException -> L44 java.lang.IllegalAccessException -> L46
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)     // Catch: java.lang.reflect.InvocationTargetException -> L44 java.lang.IllegalAccessException -> L46
            boolean r8 = r10.C     // Catch: java.lang.reflect.InvocationTargetException -> L44 java.lang.IllegalAccessException -> L46
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)     // Catch: java.lang.reflect.InvocationTargetException -> L44 java.lang.IllegalAccessException -> L46
            boolean r9 = r10.D     // Catch: java.lang.reflect.InvocationTargetException -> L44 java.lang.IllegalAccessException -> L46
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)     // Catch: java.lang.reflect.InvocationTargetException -> L44 java.lang.IllegalAccessException -> L46
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r7, r8, r9}     // Catch: java.lang.reflect.InvocationTargetException -> L44 java.lang.IllegalAccessException -> L46
            java.lang.Object r5 = r5.invoke(r4, r6)     // Catch: java.lang.reflect.InvocationTargetException -> L44 java.lang.IllegalAccessException -> L46
            c30.f r5 = (c30.f) r5     // Catch: java.lang.reflect.InvocationTargetException -> L44 java.lang.IllegalAccessException -> L46
            goto L58
        L44:
            r5 = move-exception
            goto L48
        L46:
            r5 = move-exception
            goto L50
        L48:
            java.util.logging.Logger r6 = io.grpc.internal.h1.H
            java.util.logging.Level r7 = java.util.logging.Level.FINE
            r6.log(r7, r3, r5)
            goto L57
        L50:
            java.util.logging.Logger r6 = io.grpc.internal.h1.H
            java.util.logging.Level r7 = java.util.logging.Level.FINE
            r6.log(r7, r3, r5)
        L57:
            r5 = r4
        L58:
            if (r5 == 0) goto L5d
            r0.add(r2, r5)
        L5d:
            if (r1 != 0) goto La3
            boolean r1 = r10.E
            if (r1 == 0) goto La3
            java.lang.String r1 = "io.grpc.census.InternalCensusTracingAccessor"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.reflect.InvocationTargetException -> L77 java.lang.IllegalAccessException -> L79 java.lang.NoSuchMethodException -> L7b java.lang.ClassNotFoundException -> L7d
            java.lang.String r5 = "getClientInterceptor"
            java.lang.reflect.Method r1 = r1.getDeclaredMethod(r5, r4)     // Catch: java.lang.reflect.InvocationTargetException -> L77 java.lang.IllegalAccessException -> L79 java.lang.NoSuchMethodException -> L7b java.lang.ClassNotFoundException -> L7d
            java.lang.Object r1 = r1.invoke(r4, r4)     // Catch: java.lang.reflect.InvocationTargetException -> L77 java.lang.IllegalAccessException -> L79 java.lang.NoSuchMethodException -> L7b java.lang.ClassNotFoundException -> L7d
            c30.f r1 = (c30.f) r1     // Catch: java.lang.reflect.InvocationTargetException -> L77 java.lang.IllegalAccessException -> L79 java.lang.NoSuchMethodException -> L7b java.lang.ClassNotFoundException -> L7d
            r4 = r1
            goto L9e
        L77:
            r1 = move-exception
            goto L7f
        L79:
            r1 = move-exception
            goto L87
        L7b:
            r1 = move-exception
            goto L8f
        L7d:
            r1 = move-exception
            goto L97
        L7f:
            java.util.logging.Logger r5 = io.grpc.internal.h1.H
            java.util.logging.Level r6 = java.util.logging.Level.FINE
            r5.log(r6, r3, r1)
            goto L9e
        L87:
            java.util.logging.Logger r5 = io.grpc.internal.h1.H
            java.util.logging.Level r6 = java.util.logging.Level.FINE
            r5.log(r6, r3, r1)
            goto L9e
        L8f:
            java.util.logging.Logger r5 = io.grpc.internal.h1.H
            java.util.logging.Level r6 = java.util.logging.Level.FINE
            r5.log(r6, r3, r1)
            goto L9e
        L97:
            java.util.logging.Logger r5 = io.grpc.internal.h1.H
            java.util.logging.Level r6 = java.util.logging.Level.FINE
            r5.log(r6, r3, r1)
        L9e:
            if (r4 == 0) goto La3
            r0.add(r2, r4)
        La3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.h1.f():java.util.List");
    }

    public h1(String str, c30.c cVar, c30.a aVar, c cVar2, b bVar) {
        p1<? extends Executor> p1Var = K;
        this.f39189a = p1Var;
        this.f39190b = p1Var;
        this.f39191c = new ArrayList();
        this.f39192d = io.grpc.u.b();
        this.f39193e = new ArrayList();
        this.f39199k = "pick_first";
        this.f39201m = L;
        this.f39202n = M;
        this.f39203o = I;
        this.f39204p = 5;
        this.f39205q = 5;
        this.f39206r = 16777216L;
        this.f39207s = 1048576L;
        this.f39208t = true;
        this.f39209u = c30.x.g();
        this.f39212x = true;
        this.f39214z = true;
        this.A = true;
        this.B = true;
        this.C = false;
        this.D = true;
        this.E = true;
        this.f39194f = (String) ct.o.o(str, "target");
        this.f39195g = aVar;
        this.F = (c) ct.o.o(cVar2, "clientTransportFactoryBuilder");
        this.f39196h = null;
        if (bVar != null) {
            this.G = bVar;
        } else {
            this.G = new d();
        }
    }
}
