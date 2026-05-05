package io.grpc.internal;

import io.grpc.internal.q;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.logging.Logger;

/* JADX INFO: compiled from: OobChannel.java */
/* JADX INFO: loaded from: classes5.dex */
final class q1 extends c30.g0 implements c30.b0<Object> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Logger f39426j = Logger.getLogger(q1.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private y0 f39427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c30.c0 f39428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f39429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b0 f39430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f39431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ScheduledExecutorService f39432f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile boolean f39433g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final n f39434h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final q.e f39435i;

    @Override // c30.b
    public String a() {
        return this.f39429c;
    }

    @Override // c30.e0
    public c30.c0 d() {
        return this.f39428b;
    }

    @Override // c30.b
    public <RequestT, ResponseT> c30.e<RequestT, ResponseT> h(c30.h0<RequestT, ResponseT> h0Var, io.grpc.b bVar) {
        return new q(h0Var, bVar.e() == null ? this.f39431e : bVar.e(), bVar, this.f39435i, this.f39432f, this.f39434h, null);
    }

    @Override // c30.g0
    public c30.n j(boolean z11) {
        y0 y0Var = this.f39427a;
        return y0Var == null ? c30.n.IDLE : y0Var.N();
    }

    @Override // c30.g0
    public c30.g0 l() {
        this.f39433g = true;
        this.f39430d.b(io.grpc.x.f39811t.q("OobChannel.shutdownNow() called"));
        return this;
    }

    y0 m() {
        return this.f39427a;
    }

    public String toString() {
        return ct.i.c(this).c("logId", this.f39428b.d()).d("authority", this.f39429c).toString();
    }
}
