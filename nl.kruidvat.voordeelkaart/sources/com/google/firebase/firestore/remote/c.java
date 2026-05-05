package com.google.firebase.firestore.remote;

import c30.h0;
import com.google.firebase.firestore.remote.c;
import io.grpc.r;
import io.grpc.x;
import java.net.ConnectException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import uv.p;
import vv.e;

/* JADX INFO: compiled from: AbstractStream.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class c<ReqT, RespT, CallbackT extends uv.p> {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f19438n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f19439o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f19440p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final long f19441q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f19442r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e.b f19443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e.b f19444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r f19445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final h0<ReqT, RespT> f19446d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final vv.e f19448f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e.d f19449g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final e.d f19450h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private c30.e<ReqT, RespT> f19453k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final vv.o f19454l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final CallbackT f19455m;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private uv.o f19451i = uv.o.Initial;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f19452j = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c<ReqT, RespT, CallbackT>.b f19447e = new b();

    /* JADX INFO: compiled from: AbstractStream.java */
    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f19456a;

        a(long j11) {
            this.f19456a = j11;
        }

        void a(Runnable runnable) {
            c.this.f19448f.n();
            if (c.this.f19452j == this.f19456a) {
                runnable.run();
            } else {
                vv.r.a(c.this.getClass().getSimpleName(), "stream callback skipped by CloseGuardedRunner.", new Object[0]);
            }
        }
    }

    /* JADX INFO: compiled from: AbstractStream.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.j();
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.firestore.remote.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractStream.java */
    class C0265c implements t<RespT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c<ReqT, RespT, CallbackT>.a f19459a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f19460b = 0;

        C0265c(c<ReqT, RespT, CallbackT>.a aVar) {
            this.f19459a = aVar;
        }

        public static /* synthetic */ void d(C0265c c0265c, io.grpc.x xVar) {
            c0265c.getClass();
            if (xVar.o()) {
                vv.r.a(c.this.getClass().getSimpleName(), "(%x) Stream closed.", Integer.valueOf(System.identityHashCode(c.this)));
            } else {
                vv.r.d(c.this.getClass().getSimpleName(), "(%x) Stream closed with status: %s.", Integer.valueOf(System.identityHashCode(c.this)), xVar);
            }
            c.this.k(xVar);
        }

        public static /* synthetic */ void e(C0265c c0265c, io.grpc.r rVar) {
            c0265c.getClass();
            if (vv.r.c()) {
                HashMap map = new HashMap();
                for (String str : rVar.j()) {
                    if (n.f19518d.contains(str.toLowerCase(Locale.ENGLISH))) {
                        map.put(str, (String) rVar.g(r.g.e(str, io.grpc.r.f39747e)));
                    }
                }
                if (map.isEmpty()) {
                    return;
                }
                vv.r.a(c.this.getClass().getSimpleName(), "(%x) Stream received headers: %s", Integer.valueOf(System.identityHashCode(c.this)), map);
            }
        }

        public static /* synthetic */ void f(C0265c c0265c, int i11, Object obj) {
            c0265c.getClass();
            if (vv.r.c()) {
                vv.r.a(c.this.getClass().getSimpleName(), "(%x) Stream received (%s): %s", Integer.valueOf(System.identityHashCode(c.this)), Integer.valueOf(i11), obj);
            }
            if (i11 == 1) {
                c.this.p(obj);
            } else {
                c.this.q(obj);
            }
        }

        public static /* synthetic */ void g(C0265c c0265c) {
            vv.r.a(c.this.getClass().getSimpleName(), "(%x) Stream is open", Integer.valueOf(System.identityHashCode(c.this)));
            c.this.r();
        }

        @Override // com.google.firebase.firestore.remote.t
        public void a(final io.grpc.x xVar) {
            this.f19459a.a(new Runnable() { // from class: com.google.firebase.firestore.remote.g
                @Override // java.lang.Runnable
                public final void run() {
                    c.C0265c.d(this.f19491a, xVar);
                }
            });
        }

        @Override // com.google.firebase.firestore.remote.t
        public void b() {
            this.f19459a.a(new Runnable() { // from class: com.google.firebase.firestore.remote.f
                @Override // java.lang.Runnable
                public final void run() {
                    c.C0265c.g(this.f19486a);
                }
            });
        }

        @Override // com.google.firebase.firestore.remote.t
        public void c(final io.grpc.r rVar) {
            this.f19459a.a(new Runnable() { // from class: com.google.firebase.firestore.remote.e
                @Override // java.lang.Runnable
                public final void run() {
                    c.C0265c.e(this.f19482a, rVar);
                }
            });
        }

        @Override // com.google.firebase.firestore.remote.t
        public void onNext(final RespT respt) {
            final int i11 = this.f19460b + 1;
            this.f19459a.a(new Runnable() { // from class: com.google.firebase.firestore.remote.d
                @Override // java.lang.Runnable
                public final void run() {
                    c.C0265c.f(this.f19472a, i11, respt);
                }
            });
            this.f19460b = i11;
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f19438n = timeUnit.toMillis(1L);
        TimeUnit timeUnit2 = TimeUnit.MINUTES;
        f19439o = timeUnit2.toMillis(1L);
        f19440p = timeUnit2.toMillis(1L);
        f19441q = timeUnit.toMillis(10L);
        f19442r = timeUnit.toMillis(10L);
    }

    c(r rVar, h0<ReqT, RespT> h0Var, vv.e eVar, e.d dVar, e.d dVar2, e.d dVar3, CallbackT callbackt) {
        this.f19445c = rVar;
        this.f19446d = h0Var;
        this.f19448f = eVar;
        this.f19449g = dVar2;
        this.f19450h = dVar3;
        this.f19455m = callbackt;
        this.f19454l = new vv.o(eVar, dVar, f19438n, 1.5d, f19439o);
    }

    public static /* synthetic */ void a(c cVar) {
        uv.o oVar = cVar.f19451i;
        vv.b.c(oVar == uv.o.Backoff, "State should still be backoff but was %s", oVar);
        cVar.f19451i = uv.o.Initial;
        cVar.t();
        vv.b.c(cVar.n(), "Stream should have started", new Object[0]);
    }

    public static /* synthetic */ void b(c cVar) {
        if (cVar.m()) {
            cVar.f19451i = uv.o.Healthy;
        }
    }

    private void g() {
        e.b bVar = this.f19443a;
        if (bVar != null) {
            bVar.c();
            this.f19443a = null;
        }
    }

    private void h() {
        e.b bVar = this.f19444b;
        if (bVar != null) {
            bVar.c();
            this.f19444b = null;
        }
    }

    private void i(uv.o oVar, io.grpc.x xVar) {
        vv.b.c(n(), "Only started streams should be closed.", new Object[0]);
        uv.o oVar2 = uv.o.Error;
        vv.b.c(oVar == oVar2 || xVar.o(), "Can't provide an error when not in an error state.", new Object[0]);
        this.f19448f.n();
        if (n.c(xVar)) {
            vv.a0.j(new IllegalStateException("The Cloud Firestore client failed to establish a secure connection. This is likely a problem with your app, rather than with Cloud Firestore itself. See https://bit.ly/2XFpdma for instructions on how to enable TLS on Android 4.x devices.", xVar.l()));
        }
        h();
        g();
        this.f19454l.c();
        this.f19452j++;
        x.b bVarM = xVar.m();
        if (bVarM == x.b.OK) {
            this.f19454l.e();
        } else if (bVarM == x.b.RESOURCE_EXHAUSTED) {
            vv.r.a(getClass().getSimpleName(), "(%x) Using maximum backoff delay to prevent overloading the backend.", Integer.valueOf(System.identityHashCode(this)));
            this.f19454l.f();
        } else if (bVarM == x.b.UNAUTHENTICATED && this.f19451i != uv.o.Healthy) {
            this.f19445c.d();
        } else if (bVarM == x.b.UNAVAILABLE && ((xVar.l() instanceof UnknownHostException) || (xVar.l() instanceof ConnectException))) {
            this.f19454l.g(f19442r);
        }
        if (oVar != oVar2) {
            vv.r.a(getClass().getSimpleName(), "(%x) Performing stream teardown", Integer.valueOf(System.identityHashCode(this)));
            v();
        }
        if (this.f19453k != null) {
            if (xVar.o()) {
                vv.r.a(getClass().getSimpleName(), "(%x) Closing stream client-side", Integer.valueOf(System.identityHashCode(this)));
                try {
                    this.f19453k.b();
                } catch (IllegalStateException e11) {
                    vv.r.a(getClass().getSimpleName(), "(%x) Closing stream client-side result in exception: [%s]", Integer.valueOf(System.identityHashCode(this)), e11);
                }
            }
            this.f19453k = null;
        }
        this.f19451i = oVar;
        this.f19455m.a(xVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        if (m()) {
            i(uv.o.Initial, io.grpc.x.f39796e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        this.f19451i = uv.o.Open;
        this.f19455m.b();
        if (this.f19443a == null) {
            this.f19443a = this.f19448f.h(this.f19450h, f19441q, new Runnable() { // from class: com.google.firebase.firestore.remote.b
                @Override // java.lang.Runnable
                public final void run() {
                    c.b(this.f19435a);
                }
            });
        }
    }

    private void s() {
        vv.b.c(this.f19451i == uv.o.Error, "Should only perform backoff in an error state", new Object[0]);
        this.f19451i = uv.o.Backoff;
        this.f19454l.b(new Runnable() { // from class: com.google.firebase.firestore.remote.a
            @Override // java.lang.Runnable
            public final void run() {
                c.a(this.f19428a);
            }
        });
    }

    void k(io.grpc.x xVar) {
        vv.b.c(n(), "Can't handle server close on non-started stream!", new Object[0]);
        i(uv.o.Error, xVar);
    }

    public void l() {
        vv.b.c(!n(), "Can only inhibit backoff after in a stopped state", new Object[0]);
        this.f19448f.n();
        this.f19451i = uv.o.Initial;
        this.f19454l.e();
    }

    public boolean m() {
        this.f19448f.n();
        uv.o oVar = this.f19451i;
        return oVar == uv.o.Open || oVar == uv.o.Healthy;
    }

    public boolean n() {
        this.f19448f.n();
        uv.o oVar = this.f19451i;
        return oVar == uv.o.Starting || oVar == uv.o.Backoff || m();
    }

    void o() {
        if (m() && this.f19444b == null) {
            this.f19444b = this.f19448f.h(this.f19449g, f19440p, this.f19447e);
        }
    }

    public abstract void p(RespT respt);

    public abstract void q(RespT respt);

    public void t() {
        this.f19448f.n();
        vv.b.c(this.f19453k == null, "Last call still set", new Object[0]);
        vv.b.c(this.f19444b == null, "Idle timer still set", new Object[0]);
        uv.o oVar = this.f19451i;
        if (oVar == uv.o.Error) {
            s();
            return;
        }
        vv.b.c(oVar == uv.o.Initial, "Already started", new Object[0]);
        this.f19453k = this.f19445c.f(this.f19446d, new C0265c(new a(this.f19452j)));
        this.f19451i = uv.o.Starting;
    }

    public void u() {
        if (n()) {
            i(uv.o.Initial, io.grpc.x.f39796e);
        }
    }

    protected void w(ReqT reqt) {
        this.f19448f.n();
        vv.r.a(getClass().getSimpleName(), "(%x) Stream sending: %s", Integer.valueOf(System.identityHashCode(this)), reqt);
        h();
        this.f19453k.d(reqt);
    }

    protected void v() {
    }
}
