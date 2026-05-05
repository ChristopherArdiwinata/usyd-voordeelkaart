package e30;

import c30.c0;
import c30.h0;
import c30.l0;
import c30.x;
import com.adjust.sdk.Constants;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import ct.u;
import e30.b;
import e30.f;
import e30.h;
import e30.j;
import e30.r;
import f30.b;
import g30.a;
import g30.b;
import io.grpc.StatusException;
import io.grpc.internal.c1;
import io.grpc.internal.j2;
import io.grpc.internal.k1;
import io.grpc.internal.o2;
import io.grpc.internal.q0;
import io.grpc.internal.r0;
import io.grpc.internal.s;
import io.grpc.internal.t;
import io.grpc.internal.u2;
import io.grpc.internal.v0;
import io.grpc.internal.w;
import io.grpc.internal.w0;
import io.grpc.x;
import java.io.EOFException;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.URI;
import java.util.Collections;
import java.util.Deque;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import jf0.n0;
import jf0.o0;
import jf0.z;
import org.json.HTTP;

/* JADX INFO: compiled from: OkHttpClientTransport.java */
/* JADX INFO: loaded from: classes5.dex */
class i implements w, b.a, r.d {
    private static final Map<f30.a, x> V = Q();
    private static final Logger W = Logger.getLogger(i.class.getName());
    private final SocketFactory A;
    private SSLSocketFactory B;
    private HostnameVerifier C;
    private Socket D;
    private int E;
    private final Deque<h> F;
    private final io.grpc.okhttp.internal.b G;
    private c1 H;
    private boolean I;
    private long J;
    private long K;
    private boolean L;
    private final Runnable M;
    private final int N;
    private final boolean O;
    private final u2 P;
    private final w0<h> Q;
    private x.b R;
    final c30.w S;
    int T;
    Runnable U;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InetSocketAddress f24803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f24804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f24805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Random f24806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final u<ct.s> f24807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f24808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final f30.j f24809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private k1.a f24810h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private e30.b f24811i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private r f24812j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Object f24813k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final c0 f24814l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f24815m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Map<Integer, h> f24816n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Executor f24817o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final j2 f24818p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ScheduledExecutorService f24819q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f24820r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f24821s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private e f24822t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private io.grpc.a f24823u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private io.grpc.x f24824v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f24825w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private v0 f24826x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f24827y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f24828z;

    /* JADX INFO: compiled from: OkHttpClientTransport.java */
    class a extends w0<h> {
        a() {
        }

        @Override // io.grpc.internal.w0
        protected void b() {
            i.this.f24810h.c(true);
        }

        @Override // io.grpc.internal.w0
        protected void c() {
            i.this.f24810h.c(false);
        }
    }

    /* JADX INFO: compiled from: OkHttpClientTransport.java */
    class b implements u2.c {
        b() {
        }
    }

    /* JADX INFO: compiled from: OkHttpClientTransport.java */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = i.this.U;
            if (runnable != null) {
                runnable.run();
            }
            i.this.f24817o.execute(i.this.f24822t);
            synchronized (i.this.f24813k) {
                i.this.E = Integer.MAX_VALUE;
                i.this.k0();
            }
            i.this.getClass();
        }
    }

    public i(f.C0354f c0354f, InetSocketAddress inetSocketAddress, String str, String str2, io.grpc.a aVar, c30.w wVar, Runnable runnable) {
        this(c0354f, inetSocketAddress, str, str2, aVar, r0.f39458w, new f30.g(), wVar, runnable);
    }

    static /* synthetic */ int D(i iVar, int i11) {
        int i12 = iVar.f24821s + i11;
        iVar.f24821s = i12;
        return i12;
    }

    private static Map<f30.a, io.grpc.x> Q() {
        EnumMap enumMap = new EnumMap(f30.a.class);
        f30.a aVar = f30.a.NO_ERROR;
        io.grpc.x xVar = io.grpc.x.f39810s;
        enumMap.put(aVar, xVar.q("No error: A GRPC status of OK should have been sent"));
        enumMap.put(f30.a.PROTOCOL_ERROR, xVar.q("Protocol error"));
        enumMap.put(f30.a.INTERNAL_ERROR, xVar.q("Internal error"));
        enumMap.put(f30.a.FLOW_CONTROL_ERROR, xVar.q("Flow control error"));
        enumMap.put(f30.a.STREAM_CLOSED, xVar.q("Stream closed"));
        enumMap.put(f30.a.FRAME_TOO_LARGE, xVar.q("Frame too large"));
        enumMap.put(f30.a.REFUSED_STREAM, io.grpc.x.f39811t.q("Refused stream"));
        enumMap.put(f30.a.CANCEL, io.grpc.x.f39797f.q("Cancelled"));
        enumMap.put(f30.a.COMPRESSION_ERROR, xVar.q("Compression error"));
        enumMap.put(f30.a.CONNECT_ERROR, xVar.q("Connect error"));
        enumMap.put(f30.a.ENHANCE_YOUR_CALM, io.grpc.x.f39805n.q("Enhance your calm"));
        enumMap.put(f30.a.INADEQUATE_SECURITY, io.grpc.x.f39803l.q("Inadequate security"));
        return Collections.unmodifiableMap(enumMap);
    }

    private g30.b R(InetSocketAddress inetSocketAddress, String str, String str2) {
        g30.a aVarA = new a.b().k(Constants.SCHEME).h(inetSocketAddress.getHostName()).j(inetSocketAddress.getPort()).a();
        b.C0432b c0432bD = new b.C0432b().e(aVarA).d("Host", aVarA.c() + ":" + aVarA.f()).d("User-Agent", this.f24805c);
        if (str != null && str2 != null) {
            c0432bD.d("Proxy-Authorization", io.grpc.okhttp.internal.c.a(str, str2));
        }
        return c0432bD.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Socket S(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, String str, String str2) throws StatusException {
        Socket socketCreateSocket = null;
        try {
            socketCreateSocket = inetSocketAddress2.getAddress() != null ? this.A.createSocket(inetSocketAddress2.getAddress(), inetSocketAddress2.getPort()) : this.A.createSocket(inetSocketAddress2.getHostName(), inetSocketAddress2.getPort());
            socketCreateSocket.setTcpNoDelay(true);
            socketCreateSocket.setSoTimeout(this.T);
            n0 n0VarK = z.k(socketCreateSocket);
            jf0.f fVarB = z.b(z.g(socketCreateSocket));
            g30.b bVarR = R(inetSocketAddress, str, str2);
            g30.a aVarB = bVarR.b();
            fVarB.f0(String.format(Locale.US, "CONNECT %s:%d HTTP/1.1", aVarB.c(), Integer.valueOf(aVarB.f()))).f0(HTTP.CRLF);
            int iB = bVarR.a().b();
            for (int i11 = 0; i11 < iB; i11++) {
                fVarB.f0(bVarR.a().a(i11)).f0(": ").f0(bVarR.a().c(i11)).f0(HTTP.CRLF);
            }
            fVarB.f0(HTTP.CRLF);
            fVarB.flush();
            io.grpc.okhttp.internal.j jVarA = io.grpc.okhttp.internal.j.a(f0(n0VarK));
            while (!f0(n0VarK).equals("")) {
            }
            int i12 = jVarA.f39736b;
            if (i12 >= 200 && i12 < 300) {
                socketCreateSocket.setSoTimeout(0);
                return socketCreateSocket;
            }
            jf0.e eVar = new jf0.e();
            try {
                socketCreateSocket.shutdownOutput();
                n0VarK.H1(eVar, ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS);
            } catch (IOException e11) {
                eVar.f0("Unable to read body: " + e11.toString());
            }
            try {
                socketCreateSocket.close();
            } catch (IOException unused) {
            }
            throw io.grpc.x.f39811t.q(String.format(Locale.US, "Response returned from proxy was not successful (expected 2xx, got %d %s). Response body:\n%s", Integer.valueOf(jVarA.f39736b), jVarA.f39737c, eVar.c1())).c();
        } catch (IOException e12) {
            if (socketCreateSocket != null) {
                r0.e(socketCreateSocket);
            }
            throw io.grpc.x.f39811t.q("Failed trying to connect with proxy").p(e12).c();
        }
    }

    private Throwable X() {
        synchronized (this.f24813k) {
            try {
                io.grpc.x xVar = this.f24824v;
                if (xVar != null) {
                    return xVar.c();
                }
                return io.grpc.x.f39811t.q("Connection closed").c();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void Z() {
        synchronized (this.f24813k) {
            this.P.g(new b());
        }
    }

    private void c0(h hVar) {
        if (this.f24828z && this.F.isEmpty() && this.f24816n.isEmpty()) {
            this.f24828z = false;
            c1 c1Var = this.H;
            if (c1Var != null) {
                c1Var.o();
            }
        }
        if (hVar.x()) {
            this.Q.e(hVar, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e0(f30.a aVar, String str) {
        j0(0, aVar, o0(aVar).e(str));
    }

    private static String f0(n0 n0Var) throws IOException {
        jf0.e eVar = new jf0.e();
        while (n0Var.H1(eVar, 1L) != -1) {
            if (eVar.E(eVar.getSize() - 1) == 10) {
                return eVar.s0();
            }
        }
        throw new EOFException("\\n not found: " + eVar.v0().n());
    }

    private void h0() {
        synchronized (this.f24813k) {
            try {
                this.f24811i.P();
                f30.i iVar = new f30.i();
                n.c(iVar, 7, this.f24808f);
                this.f24811i.F0(iVar);
                if (this.f24808f > 65535) {
                    this.f24811i.l(0, r1 - 65535);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void i0(h hVar) {
        if (!this.f24828z) {
            this.f24828z = true;
            c1 c1Var = this.H;
            if (c1Var != null) {
                c1Var.n();
            }
        }
        if (hVar.x()) {
            this.Q.e(hVar, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0(int i11, f30.a aVar, io.grpc.x xVar) {
        synchronized (this.f24813k) {
            try {
                if (this.f24824v == null) {
                    this.f24824v = xVar;
                    this.f24810h.a(xVar);
                }
                if (aVar != null && !this.f24825w) {
                    this.f24825w = true;
                    this.f24811i.e1(0, aVar, new byte[0]);
                }
                Iterator<Map.Entry<Integer, h>> it = this.f24816n.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<Integer, h> next = it.next();
                    if (next.getKey().intValue() > i11) {
                        it.remove();
                        next.getValue().t().M(xVar, s.a.REFUSED, false, new io.grpc.r());
                        c0(next.getValue());
                    }
                }
                for (h hVar : this.F) {
                    hVar.t().M(xVar, s.a.MISCARRIED, true, new io.grpc.r());
                    c0(hVar);
                }
                this.F.clear();
                m0();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean k0() {
        boolean z11 = false;
        while (!this.F.isEmpty() && this.f24816n.size() < this.E) {
            l0(this.F.poll());
            z11 = true;
        }
        return z11;
    }

    private void l0(h hVar) {
        ct.o.u(hVar.t().c0() == -1, "StreamId already assigned");
        this.f24816n.put(Integer.valueOf(this.f24815m), hVar);
        i0(hVar);
        hVar.t().f0(this.f24815m);
        if ((hVar.L() != h0.d.UNARY && hVar.L() != h0.d.SERVER_STREAMING) || hVar.N()) {
            this.f24811i.flush();
        }
        int i11 = this.f24815m;
        if (i11 < 2147483645) {
            this.f24815m = i11 + 2;
        } else {
            this.f24815m = Integer.MAX_VALUE;
            j0(Integer.MAX_VALUE, f30.a.NO_ERROR, io.grpc.x.f39811t.q("Stream ids exhausted"));
        }
    }

    private void m0() {
        if (this.f24824v == null || !this.f24816n.isEmpty() || !this.F.isEmpty() || this.f24827y) {
            return;
        }
        this.f24827y = true;
        c1 c1Var = this.H;
        if (c1Var != null) {
            c1Var.q();
        }
        v0 v0Var = this.f24826x;
        if (v0Var != null) {
            v0Var.f(X());
            this.f24826x = null;
        }
        if (!this.f24825w) {
            this.f24825w = true;
            this.f24811i.e1(0, f30.a.NO_ERROR, new byte[0]);
        }
        this.f24811i.close();
    }

    static io.grpc.x o0(f30.a aVar) {
        io.grpc.x xVar = V.get(aVar);
        if (xVar != null) {
            return xVar;
        }
        return io.grpc.x.f39798g.q("Unknown http2 error code: " + aVar.httpCode);
    }

    void T(boolean z11, long j11, long j12, boolean z12) {
        this.I = z11;
        this.J = j11;
        this.K = j12;
        this.L = z12;
    }

    void U(int i11, io.grpc.x xVar, s.a aVar, boolean z11, f30.a aVar2, io.grpc.r rVar) {
        synchronized (this.f24813k) {
            try {
                h hVarRemove = this.f24816n.remove(Integer.valueOf(i11));
                if (hVarRemove != null) {
                    if (aVar2 != null) {
                        this.f24811i.r(i11, f30.a.CANCEL);
                    }
                    if (xVar != null) {
                        h.b bVarM = hVarRemove.t();
                        if (rVar == null) {
                            rVar = new io.grpc.r();
                        }
                        bVarM.M(xVar, aVar, z11, rVar);
                    }
                    if (!k0()) {
                        m0();
                        c0(hVarRemove);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    String V() {
        URI uriB = r0.b(this.f24804b);
        return uriB.getHost() != null ? uriB.getHost() : this.f24804b;
    }

    int W() {
        URI uriB = r0.b(this.f24804b);
        return uriB.getPort() != -1 ? uriB.getPort() : this.f24803a.getPort();
    }

    h Y(int i11) {
        h hVar;
        synchronized (this.f24813k) {
            hVar = this.f24816n.get(Integer.valueOf(i11));
        }
        return hVar;
    }

    @Override // e30.r.d
    public r.c[] a() {
        r.c[] cVarArr;
        synchronized (this.f24813k) {
            try {
                cVarArr = new r.c[this.f24816n.size()];
                Iterator<h> it = this.f24816n.values().iterator();
                int i11 = 0;
                while (it.hasNext()) {
                    cVarArr[i11] = it.next().t().b0();
                    i11++;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cVarArr;
    }

    boolean a0() {
        return this.B == null;
    }

    @Override // io.grpc.internal.k1
    public void b(io.grpc.x xVar) {
        f(xVar);
        synchronized (this.f24813k) {
            try {
                Iterator<Map.Entry<Integer, h>> it = this.f24816n.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<Integer, h> next = it.next();
                    it.remove();
                    next.getValue().t().N(xVar, false, new io.grpc.r());
                    c0(next.getValue());
                }
                for (h hVar : this.F) {
                    hVar.t().M(xVar, s.a.MISCARRIED, true, new io.grpc.r());
                    c0(hVar);
                }
                this.F.clear();
                m0();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    boolean b0(int r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.f24813k
            monitor-enter(r0)
            int r1 = r2.f24815m     // Catch: java.lang.Throwable -> Lf
            if (r3 >= r1) goto Lc
            r1 = 1
            r3 = r3 & r1
            if (r3 != r1) goto Lc
            goto Ld
        Lc:
            r1 = 0
        Ld:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return r1
        Lf:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: e30.i.b0(int):boolean");
    }

    @Override // c30.e0
    public c0 d() {
        return this.f24814l;
    }

    @Override // io.grpc.internal.t
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public h c(h0<?, ?> h0Var, io.grpc.r rVar, io.grpc.b bVar, io.grpc.c[] cVarArr) {
        h hVar;
        ct.o.o(h0Var, "method");
        ct.o.o(rVar, "headers");
        o2 o2VarH = o2.h(cVarArr, getAttributes(), rVar);
        synchronized (this.f24813k) {
            hVar = new h(h0Var, rVar, this.f24811i, this, this.f24812j, this.f24813k, this.f24820r, this.f24808f, this.f24804b, this.f24805c, o2VarH, this.P, bVar, this.O);
        }
        return hVar;
    }

    @Override // io.grpc.internal.t
    public void e(t.a aVar, Executor executor) {
        long jNextLong;
        synchronized (this.f24813k) {
            try {
                boolean z11 = true;
                ct.o.t(this.f24811i != null);
                if (this.f24827y) {
                    v0.g(aVar, executor, X());
                    return;
                }
                v0 v0Var = this.f24826x;
                if (v0Var != null) {
                    jNextLong = 0;
                    z11 = false;
                } else {
                    jNextLong = this.f24806d.nextLong();
                    ct.s sVar = this.f24807e.get();
                    sVar.g();
                    v0 v0Var2 = new v0(jNextLong, sVar);
                    this.f24826x = v0Var2;
                    this.P.b();
                    v0Var = v0Var2;
                }
                if (z11) {
                    this.f24811i.m(false, (int) (jNextLong >>> 32), (int) jNextLong);
                }
                v0Var.a(aVar, executor);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.grpc.internal.k1
    public void f(io.grpc.x xVar) {
        synchronized (this.f24813k) {
            try {
                if (this.f24824v != null) {
                    return;
                }
                this.f24824v = xVar;
                this.f24810h.a(xVar);
                m0();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.grpc.internal.k1
    public Runnable g(k1.a aVar) {
        this.f24810h = (k1.a) ct.o.o(aVar, "listener");
        if (this.I) {
            c1 c1Var = new c1(new c1.c(this), this.f24819q, this.J, this.K, this.L);
            this.H = c1Var;
            c1Var.p();
        }
        e30.a aVarB0 = e30.a.b0(this.f24818p, this, 10000);
        f30.c cVarA0 = aVarB0.a0(this.f24809g.b(z.b(aVarB0), true));
        synchronized (this.f24813k) {
            e30.b bVar = new e30.b(this, cVarA0);
            this.f24811i = bVar;
            this.f24812j = new r(this, bVar);
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.f24818p.execute(new c(countDownLatch, aVarB0));
        try {
            h0();
            countDownLatch.countDown();
            this.f24818p.execute(new d());
            return null;
        } catch (Throwable th2) {
            countDownLatch.countDown();
            throw th2;
        }
    }

    void g0(h hVar) {
        this.F.remove(hVar);
        c0(hVar);
    }

    @Override // io.grpc.internal.w
    public io.grpc.a getAttributes() {
        return this.f24823u;
    }

    @Override // e30.b.a
    public void h(Throwable th2) {
        ct.o.o(th2, "failureCause");
        j0(0, f30.a.INTERNAL_ERROR, io.grpc.x.f39811t.p(th2));
    }

    void n0(h hVar) {
        if (this.f24824v != null) {
            hVar.t().M(this.f24824v, s.a.MISCARRIED, true, new io.grpc.r());
        } else if (this.f24816n.size() < this.E) {
            l0(hVar);
        } else {
            this.F.add(hVar);
            i0(hVar);
        }
    }

    public String toString() {
        return ct.i.c(this).c("logId", this.f24814l.d()).d("address", this.f24803a).toString();
    }

    private i(f.C0354f c0354f, InetSocketAddress inetSocketAddress, String str, String str2, io.grpc.a aVar, u<ct.s> uVar, f30.j jVar, c30.w wVar, Runnable runnable) {
        this.f24806d = new Random();
        this.f24813k = new Object();
        this.f24816n = new HashMap();
        this.E = 0;
        this.F = new LinkedList();
        this.Q = new a();
        this.T = Constants.CONNECTION_TIMEOUT_VERIFY;
        this.f24803a = (InetSocketAddress) ct.o.o(inetSocketAddress, "address");
        this.f24804b = str;
        this.f24820r = c0354f.f24779j;
        this.f24808f = c0354f.f24784o;
        this.f24817o = (Executor) ct.o.o(c0354f.f24771b, "executor");
        this.f24818p = new j2(c0354f.f24771b);
        this.f24819q = (ScheduledExecutorService) ct.o.o(c0354f.f24773d, "scheduledExecutorService");
        this.f24815m = 3;
        SocketFactory socketFactory = c0354f.f24775f;
        this.A = socketFactory == null ? SocketFactory.getDefault() : socketFactory;
        this.B = c0354f.f24776g;
        this.C = c0354f.f24777h;
        this.G = (io.grpc.okhttp.internal.b) ct.o.o(c0354f.f24778i, "connectionSpec");
        this.f24807e = (u) ct.o.o(uVar, "stopwatchFactory");
        this.f24809g = (f30.j) ct.o.o(jVar, "variant");
        this.f24805c = r0.h("okhttp", str2);
        this.S = wVar;
        this.M = (Runnable) ct.o.o(runnable, "tooManyPingsRunnable");
        this.N = c0354f.f24786q;
        this.P = c0354f.f24774e.a();
        this.f24814l = c0.a(getClass(), inetSocketAddress.toString());
        this.f24823u = io.grpc.a.c().d(q0.f39425b, aVar).a();
        this.O = c0354f.f24787r;
        Z();
    }

    /* JADX INFO: compiled from: OkHttpClientTransport.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CountDownLatch f24831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e30.a f24832b;

        c(CountDownLatch countDownLatch, e30.a aVar) {
            this.f24831a = countDownLatch;
            this.f24832b = aVar;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.lang.Runnable
        public void run() {
            i iVar;
            e eVar;
            Socket socketS;
            SSLSession session;
            Socket socket;
            try {
                this.f24831a.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            jf0.g gVarC = z.c(new a());
            try {
                try {
                    i iVar2 = i.this;
                    c30.w wVar = iVar2.S;
                    if (wVar == null) {
                        socketS = iVar2.A.createSocket(i.this.f24803a.getAddress(), i.this.f24803a.getPort());
                    } else {
                        if (!(wVar.b() instanceof InetSocketAddress)) {
                            throw io.grpc.x.f39810s.q("Unsupported SocketAddress implementation " + i.this.S.b().getClass()).c();
                        }
                        i iVar3 = i.this;
                        socketS = iVar3.S(iVar3.S.c(), (InetSocketAddress) i.this.S.b(), i.this.S.d(), i.this.S.a());
                    }
                    Socket socket2 = socketS;
                    if (i.this.B != null) {
                        SSLSocket sSLSocketB = o.b(i.this.B, i.this.C, socket2, i.this.V(), i.this.W(), i.this.G);
                        session = sSLSocketB.getSession();
                        socket = sSLSocketB;
                    } else {
                        session = null;
                        socket = socket2;
                    }
                    socket.setTcpNoDelay(true);
                    jf0.g gVarC2 = z.c(z.k(socket));
                    this.f24832b.S(z.g(socket), socket);
                    i iVar4 = i.this;
                    iVar4.f24823u = iVar4.f24823u.d().d(io.grpc.h.f38665a, socket.getRemoteSocketAddress()).d(io.grpc.h.f38666b, socket.getLocalSocketAddress()).d(io.grpc.h.f38667c, session).d(q0.f39424a, session == null ? l0.NONE : l0.PRIVACY_AND_INTEGRITY).a();
                    i iVar5 = i.this;
                    iVar5.f24822t = iVar5.new e(iVar5.f24809g.a(gVarC2, true));
                    synchronized (i.this.f24813k) {
                        try {
                            i.this.D = (Socket) ct.o.o(socket, "socket");
                            if (session != null) {
                                i.this.R = new x.b(new x.c(session));
                            }
                        } finally {
                        }
                    }
                } catch (StatusException e11) {
                    i.this.j0(0, f30.a.INTERNAL_ERROR, e11.a());
                    iVar = i.this;
                    eVar = iVar.new e(iVar.f24809g.a(gVarC, true));
                    iVar.f24822t = eVar;
                } catch (Exception e12) {
                    i.this.h(e12);
                    iVar = i.this;
                    eVar = iVar.new e(iVar.f24809g.a(gVarC, true));
                    iVar.f24822t = eVar;
                }
            } catch (Throwable th2) {
                i iVar6 = i.this;
                iVar6.f24822t = iVar6.new e(iVar6.f24809g.a(gVarC, true));
                throw th2;
            }
        }

        /* JADX INFO: compiled from: OkHttpClientTransport.java */
        class a implements n0 {
            a() {
            }

            @Override // jf0.n0
            public long H1(jf0.e eVar, long j11) {
                return -1L;
            }

            @Override // jf0.n0
            /* JADX INFO: renamed from: o */
            public o0 getTimeout() {
                return o0.f42079e;
            }

            @Override // jf0.n0, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }
        }
    }

    /* JADX INFO: compiled from: OkHttpClientTransport.java */
    class e implements b.a, Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        f30.b f24837b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f24836a = new j(Level.FINE, (Class<?>) i.class);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f24838c = true;

        e(f30.b bVar) {
            this.f24837b = bVar;
        }

        private int a(List<f30.d> list) {
            long jF = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                f30.d dVar = list.get(i11);
                jF += (long) (dVar.f27134a.F() + 32 + dVar.f27135b.F());
            }
            return (int) Math.min(jF, 2147483647L);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
        /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
        @Override // f30.b.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void l(int r8, long r9) {
            /*
                r7 = this;
                e30.j r0 = r7.f24836a
                e30.j$a r1 = e30.j.a.INBOUND
                r0.k(r1, r8, r9)
                r0 = 0
                int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
                if (r0 != 0) goto L2c
                java.lang.String r9 = "Received 0 flow control window increment."
                if (r8 != 0) goto L19
                e30.i r8 = e30.i.this
                f30.a r10 = f30.a.PROTOCOL_ERROR
                e30.i.A(r8, r10, r9)
                return
            L19:
                e30.i r0 = e30.i.this
                io.grpc.x r10 = io.grpc.x.f39810s
                io.grpc.x r2 = r10.q(r9)
                io.grpc.internal.s$a r3 = io.grpc.internal.s.a.PROCESSED
                f30.a r5 = f30.a.PROTOCOL_ERROR
                r6 = 0
                r4 = 0
                r1 = r8
                r0.U(r1, r2, r3, r4, r5, r6)
                return
            L2c:
                r1 = r8
                e30.i r8 = e30.i.this
                java.lang.Object r8 = e30.i.j(r8)
                monitor-enter(r8)
                if (r1 != 0) goto L46
                e30.i r0 = e30.i.this     // Catch: java.lang.Throwable -> L43
                e30.r r0 = e30.i.w(r0)     // Catch: java.lang.Throwable -> L43
                r1 = 0
                int r9 = (int) r9     // Catch: java.lang.Throwable -> L43
                r0.g(r1, r9)     // Catch: java.lang.Throwable -> L43
                monitor-exit(r8)     // Catch: java.lang.Throwable -> L43
                return
            L43:
                r0 = move-exception
                r9 = r0
                goto L92
            L46:
                e30.i r0 = e30.i.this     // Catch: java.lang.Throwable -> L43
                java.util.Map r0 = e30.i.F(r0)     // Catch: java.lang.Throwable -> L43
                java.lang.Integer r2 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L43
                java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> L43
                e30.h r0 = (e30.h) r0     // Catch: java.lang.Throwable -> L43
                if (r0 == 0) goto L6b
                e30.i r2 = e30.i.this     // Catch: java.lang.Throwable -> L43
                e30.r r2 = e30.i.w(r2)     // Catch: java.lang.Throwable -> L43
                e30.h$b r0 = r0.t()     // Catch: java.lang.Throwable -> L43
                e30.r$c r0 = r0.b0()     // Catch: java.lang.Throwable -> L43
                int r9 = (int) r9     // Catch: java.lang.Throwable -> L43
                r2.g(r0, r9)     // Catch: java.lang.Throwable -> L43
                goto L75
            L6b:
                e30.i r9 = e30.i.this     // Catch: java.lang.Throwable -> L43
                boolean r9 = r9.b0(r1)     // Catch: java.lang.Throwable -> L43
                if (r9 != 0) goto L75
                r9 = 1
                goto L76
            L75:
                r9 = 0
            L76:
                monitor-exit(r8)     // Catch: java.lang.Throwable -> L43
                if (r9 == 0) goto L91
                e30.i r8 = e30.i.this
                f30.a r9 = f30.a.PROTOCOL_ERROR
                java.lang.StringBuilder r10 = new java.lang.StringBuilder
                r10.<init>()
                java.lang.String r0 = "Received window_update for unknown stream: "
                r10.append(r0)
                r10.append(r1)
                java.lang.String r10 = r10.toString()
                e30.i.A(r8, r9, r10)
            L91:
                return
            L92:
                monitor-exit(r8)     // Catch: java.lang.Throwable -> L43
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: e30.i.e.l(int, long):void");
        }

        @Override // f30.b.a
        public void m(boolean z11, int i11, int i12) {
            v0 v0Var;
            long j11 = (((long) i11) << 32) | (((long) i12) & 4294967295L);
            this.f24836a.e(j.a.INBOUND, j11);
            if (!z11) {
                synchronized (i.this.f24813k) {
                    i.this.f24811i.m(true, i11, i12);
                }
                return;
            }
            synchronized (i.this.f24813k) {
                try {
                    v0Var = null;
                    if (i.this.f24826x == null) {
                        i.W.warning("Received unexpected ping ack. No ping outstanding");
                    } else if (i.this.f24826x.h() == j11) {
                        v0 v0Var2 = i.this.f24826x;
                        i.this.f24826x = null;
                        v0Var = v0Var2;
                    } else {
                        i.W.log(Level.WARNING, String.format(Locale.US, "Received unexpected ping ack. Expecting %d, got %d", Long.valueOf(i.this.f24826x.h()), Long.valueOf(j11)));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (v0Var != null) {
                v0Var.d();
            }
        }

        @Override // f30.b.a
        public void n(int i11, int i12, List<f30.d> list) throws IOException {
            this.f24836a.g(j.a.INBOUND, i11, i12, list);
            synchronized (i.this.f24813k) {
                i.this.f24811i.r(i11, f30.a.PROTOCOL_ERROR);
            }
        }

        @Override // f30.b.a
        public void r(int i11, f30.a aVar) {
            this.f24836a.h(j.a.INBOUND, i11, aVar);
            io.grpc.x xVarE = i.o0(aVar).e("Rst Stream");
            boolean z11 = xVarE.m() == x.b.CANCELLED || xVarE.m() == x.b.DEADLINE_EXCEEDED;
            synchronized (i.this.f24813k) {
                try {
                    h hVar = (h) i.this.f24816n.get(Integer.valueOf(i11));
                    if (hVar != null) {
                        k30.c.d("OkHttpClientTransport$ClientFrameHandler.rstStream", hVar.t().h0());
                        i.this.U(i11, xVarE, aVar == f30.a.REFUSED_STREAM ? s.a.REFUSED : s.a.PROCESSED, z11, null, null);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            io.grpc.x xVarQ;
            String name = Thread.currentThread().getName();
            Thread.currentThread().setName("OkHttpClientTransport");
            while (this.f24837b.z0(this)) {
                try {
                    if (i.this.H != null) {
                        i.this.H.m();
                    }
                } catch (Throwable th2) {
                    try {
                        i.this.j0(0, f30.a.PROTOCOL_ERROR, io.grpc.x.f39810s.q("error in frame handler").p(th2));
                        try {
                            this.f24837b.close();
                        } catch (IOException e11) {
                            e = e11;
                            i.W.log(Level.INFO, "Exception closing frame reader", (Throwable) e);
                        } catch (RuntimeException e12) {
                            if (!"bio == null".equals(e12.getMessage())) {
                                throw e12;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            this.f24837b.close();
                        } catch (IOException e13) {
                            i.W.log(Level.INFO, "Exception closing frame reader", (Throwable) e13);
                        } catch (RuntimeException e14) {
                            if (!"bio == null".equals(e14.getMessage())) {
                                throw e14;
                            }
                        }
                        i.this.f24810h.e();
                        Thread.currentThread().setName(name);
                        throw th3;
                    }
                }
            }
            synchronized (i.this.f24813k) {
                xVarQ = i.this.f24824v;
            }
            if (xVarQ == null) {
                xVarQ = io.grpc.x.f39811t.q("End of stream or IOException");
            }
            i.this.j0(0, f30.a.INTERNAL_ERROR, xVarQ);
            try {
                this.f24837b.close();
            } catch (IOException e15) {
                e = e15;
                i.W.log(Level.INFO, "Exception closing frame reader", (Throwable) e);
            } catch (RuntimeException e16) {
                if (!"bio == null".equals(e16.getMessage())) {
                    throw e16;
                }
            }
            i.this.f24810h.e();
            Thread.currentThread().setName(name);
        }

        @Override // f30.b.a
        public void s(int i11, f30.a aVar, jf0.h hVar) {
            this.f24836a.c(j.a.INBOUND, i11, aVar, hVar);
            if (aVar == f30.a.ENHANCE_YOUR_CALM) {
                String strM = hVar.M();
                i.W.log(Level.WARNING, String.format("%s: Received GOAWAY with ENHANCE_YOUR_CALM. Debug data: %s", this, strM));
                if ("too_many_pings".equals(strM)) {
                    i.this.M.run();
                }
            }
            io.grpc.x xVarE = r0.h.h(aVar.httpCode).e("Received Goaway");
            if (hVar.F() > 0) {
                xVarE = xVarE.e(hVar.M());
            }
            i.this.j0(i11, null, xVarE);
        }

        @Override // f30.b.a
        public void t(boolean z11, int i11, jf0.g gVar, int i12, int i13) throws IOException {
            this.f24836a.b(j.a.INBOUND, i11, gVar.getBufferField(), i12, z11);
            h hVarY = i.this.Y(i11);
            if (hVarY != null) {
                long j11 = i12;
                gVar.K0(j11);
                jf0.e eVar = new jf0.e();
                eVar.c0(gVar.getBufferField(), j11);
                k30.c.d("OkHttpClientTransport$ClientFrameHandler.data", hVarY.t().h0());
                synchronized (i.this.f24813k) {
                    hVarY.t().i0(eVar, z11, i13 - i12);
                }
            } else {
                if (!i.this.b0(i11)) {
                    i.this.e0(f30.a.PROTOCOL_ERROR, "Received data for unknown stream: " + i11);
                    return;
                }
                synchronized (i.this.f24813k) {
                    i.this.f24811i.r(i11, f30.a.STREAM_CLOSED);
                }
                gVar.skip(i12);
            }
            i.D(i.this, i13);
            if (i.this.f24821s >= i.this.f24808f * 0.5f) {
                synchronized (i.this.f24813k) {
                    i.this.f24811i.l(0, i.this.f24821s);
                }
                i.this.f24821s = 0;
            }
        }

        @Override // f30.b.a
        public void u(boolean z11, boolean z12, int i11, int i12, List<f30.d> list, f30.e eVar) {
            io.grpc.x xVarQ;
            boolean z13;
            int iA;
            this.f24836a.d(j.a.INBOUND, i11, list, z12);
            if (i.this.N == Integer.MAX_VALUE || (iA = a(list)) <= i.this.N) {
                xVarQ = null;
            } else {
                xVarQ = io.grpc.x.f39805n.q(String.format(Locale.US, "Response %s metadata larger than %d: %d", z12 ? "trailer" : "header", Integer.valueOf(i.this.N), Integer.valueOf(iA)));
            }
            synchronized (i.this.f24813k) {
                try {
                    h hVar = (h) i.this.f24816n.get(Integer.valueOf(i11));
                    z13 = false;
                    if (hVar == null) {
                        if (i.this.b0(i11)) {
                            i.this.f24811i.r(i11, f30.a.STREAM_CLOSED);
                        } else {
                            z13 = true;
                        }
                    } else if (xVarQ == null) {
                        k30.c.d("OkHttpClientTransport$ClientFrameHandler.headers", hVar.t().h0());
                        hVar.t().j0(list, z12);
                    } else {
                        if (!z12) {
                            i.this.f24811i.r(i11, f30.a.CANCEL);
                        }
                        hVar.t().N(xVarQ, false, new io.grpc.r());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (z13) {
                i.this.e0(f30.a.PROTOCOL_ERROR, "Received header for unknown stream: " + i11);
            }
        }

        @Override // f30.b.a
        public void v(boolean z11, f30.i iVar) {
            boolean zF;
            this.f24836a.i(j.a.INBOUND, iVar);
            synchronized (i.this.f24813k) {
                try {
                    if (n.b(iVar, 4)) {
                        i.this.E = n.a(iVar, 4);
                    }
                    if (n.b(iVar, 7)) {
                        zF = i.this.f24812j.f(n.a(iVar, 7));
                    } else {
                        zF = false;
                    }
                    if (this.f24838c) {
                        i iVar2 = i.this;
                        iVar2.f24823u = iVar2.f24810h.d(i.this.f24823u);
                        i.this.f24810h.b();
                        this.f24838c = false;
                    }
                    i.this.f24811i.g1(iVar);
                    if (zF) {
                        i.this.f24812j.h();
                    }
                    i.this.k0();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // f30.b.a
        public void o() {
        }

        @Override // f30.b.a
        public void p(int i11, int i12, int i13, boolean z11) {
        }
    }
}
