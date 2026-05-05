package com.google.firebase.firestore.remote;

import android.content.Context;
import c30.g0;
import c30.h0;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.firebase.firestore.remote.s;
import cx.m;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import vv.e;

/* JADX INFO: compiled from: GrpcCallProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public class s {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static vv.t<io.grpc.q<?>> f19549h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private sr.j<g0> f19550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final vv.e f19551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.grpc.b f19552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private e.b f19553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f19554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final nv.f f19555f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c30.a f19556g;

    s(vv.e eVar, Context context, nv.f fVar, c30.a aVar) {
        this.f19551b = eVar;
        this.f19554e = context;
        this.f19555f = fVar;
        this.f19556g = aVar;
        k();
    }

    public static /* synthetic */ void a(s sVar, g0 g0Var) {
        sVar.getClass();
        g0Var.l();
        sVar.k();
    }

    public static /* synthetic */ void e(s sVar, g0 g0Var) {
        sVar.getClass();
        vv.r.a("GrpcCallProvider", "connectivityAttemptTimer elapsed. Resetting the channel.", new Object[0]);
        sVar.h();
        sVar.m(g0Var);
    }

    public static /* synthetic */ sr.j f(s sVar, h0 h0Var, sr.j jVar) {
        sVar.getClass();
        return sr.m.f(((g0) jVar.l()).h(h0Var, sVar.f19552c));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ g0 g(final s sVar) {
        final g0 g0VarJ = sVar.j(sVar.f19554e, sVar.f19555f);
        sVar.f19551b.i(new Runnable() { // from class: uv.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f76570a.l(g0VarJ);
            }
        });
        sVar.f19552c = ((m.b) ((m.b) cx.m.c(g0VarJ).c(sVar.f19556g)).d(sVar.f19551b.j())).b();
        vv.r.a("GrpcCallProvider", "Channel successfully reset.", new Object[0]);
        return g0VarJ;
    }

    private void h() {
        if (this.f19553d != null) {
            vv.r.a("GrpcCallProvider", "Clearing the connectivityAttemptTimer", new Object[0]);
            this.f19553d.c();
            this.f19553d = null;
        }
    }

    private g0 j(Context context, nv.f fVar) {
        io.grpc.q<?> qVar;
        try {
            or.a.a(context);
        } catch (GooglePlayServicesNotAvailableException | GooglePlayServicesRepairableException | IllegalStateException e11) {
            vv.r.d("GrpcCallProvider", "Failed to update ssl context: %s", e11);
        }
        vv.t<io.grpc.q<?>> tVar = f19549h;
        if (tVar != null) {
            qVar = tVar.get();
        } else {
            io.grpc.q<?> qVarB = io.grpc.q.b(fVar.b());
            if (!fVar.d()) {
                qVarB.d();
            }
            qVar = qVarB;
        }
        qVar.c(30L, TimeUnit.SECONDS);
        return d30.a.k(qVar).i(context).a();
    }

    private void k() {
        this.f19550a = sr.m.c(vv.m.f82019c, new Callable() { // from class: uv.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return s.g(this.f76569a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(final g0 g0Var) {
        c30.n nVarJ = g0Var.j(true);
        vv.r.a("GrpcCallProvider", "Current gRPC connectivity state: " + nVarJ, new Object[0]);
        h();
        if (nVarJ == c30.n.CONNECTING) {
            vv.r.a("GrpcCallProvider", "Setting the connectivityAttemptTimer", new Object[0]);
            this.f19553d = this.f19551b.h(e.d.CONNECTIVITY_ATTEMPT_TIMER, 15000L, new Runnable() { // from class: uv.f
                @Override // java.lang.Runnable
                public final void run() {
                    s.e(this.f76572a, g0Var);
                }
            });
        }
        g0Var.k(nVarJ, new Runnable() { // from class: uv.g
            @Override // java.lang.Runnable
            public final void run() {
                s sVar = this.f76574a;
                sVar.f19551b.i(new Runnable() { // from class: uv.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        sVar.l(g0Var);
                    }
                });
            }
        });
    }

    private void m(final g0 g0Var) {
        this.f19551b.i(new Runnable() { // from class: uv.j
            @Override // java.lang.Runnable
            public final void run() {
                s.a(this.f76580a, g0Var);
            }
        });
    }

    public <ReqT, RespT> sr.j<c30.e<ReqT, RespT>> i(final h0<ReqT, RespT> h0Var) {
        return (sr.j<c30.e<ReqT, RespT>>) this.f19550a.j(this.f19551b.j(), new sr.c() { // from class: uv.h
            @Override // sr.c
            public final Object a(sr.j jVar) {
                return s.f(this.f76576a, h0Var, jVar);
            }
        });
    }
}
