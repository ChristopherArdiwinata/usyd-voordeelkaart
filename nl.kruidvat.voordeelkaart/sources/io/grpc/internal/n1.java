package io.grpc.internal;

import c30.a;

/* JADX INFO: compiled from: MetadataApplierImpl.java */
/* JADX INFO: loaded from: classes5.dex */
final class n1 extends a.AbstractC0189a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t f39349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c30.h0<?, ?> f39350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.grpc.r f39351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final io.grpc.b f39352d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f39354f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final io.grpc.c[] f39355g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private r f39357i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f39358j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    c0 f39359k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f39356h = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c30.p f39353e = c30.p.e();

    /* JADX INFO: compiled from: MetadataApplierImpl.java */
    public interface a {
        void onComplete();
    }

    n1(t tVar, c30.h0<?, ?> h0Var, io.grpc.r rVar, io.grpc.b bVar, a aVar, io.grpc.c[] cVarArr) {
        this.f39349a = tVar;
        this.f39350b = h0Var;
        this.f39351c = rVar;
        this.f39352d = bVar;
        this.f39354f = aVar;
        this.f39355g = cVarArr;
    }

    private void c(r rVar) {
        boolean z11;
        ct.o.u(!this.f39358j, "already finalized");
        this.f39358j = true;
        synchronized (this.f39356h) {
            try {
                if (this.f39357i == null) {
                    this.f39357i = rVar;
                    z11 = true;
                } else {
                    z11 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z11) {
            this.f39354f.onComplete();
            return;
        }
        ct.o.u(this.f39359k != null, "delayedStream is null");
        Runnable runnableW = this.f39359k.w(rVar);
        if (runnableW != null) {
            runnableW.run();
        }
        this.f39354f.onComplete();
    }

    @Override // c30.a.AbstractC0189a
    public void a(io.grpc.r rVar) {
        ct.o.u(!this.f39358j, "apply() or fail() already called");
        ct.o.o(rVar, "headers");
        this.f39351c.m(rVar);
        c30.p pVarB = this.f39353e.b();
        try {
            r rVarC = this.f39349a.c(this.f39350b, this.f39351c, this.f39352d, this.f39355g);
            this.f39353e.f(pVarB);
            c(rVarC);
        } catch (Throwable th2) {
            this.f39353e.f(pVarB);
            throw th2;
        }
    }

    @Override // c30.a.AbstractC0189a
    public void b(io.grpc.x xVar) {
        ct.o.e(!xVar.o(), "Cannot fail with OK status");
        ct.o.u(!this.f39358j, "apply() or fail() already called");
        c(new g0(r0.o(xVar), this.f39355g));
    }

    r d() {
        synchronized (this.f39356h) {
            try {
                r rVar = this.f39357i;
                if (rVar != null) {
                    return rVar;
                }
                c0 c0Var = new c0();
                this.f39359k = c0Var;
                this.f39357i = c0Var;
                return c0Var;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
