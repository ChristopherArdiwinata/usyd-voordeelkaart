package io.grpc.internal;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: StatsTraceContext.java */
/* JADX INFO: loaded from: classes5.dex */
public final class o2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o2 f39367c = new o2(new c30.m0[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c30.m0[] f39368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f39369b = new AtomicBoolean(false);

    o2(c30.m0[] m0VarArr) {
        this.f39368a = m0VarArr;
    }

    public static o2 h(io.grpc.c[] cVarArr, io.grpc.a aVar, io.grpc.r rVar) {
        o2 o2Var = new o2(cVarArr);
        for (io.grpc.c cVar : cVarArr) {
            cVar.n(aVar, rVar);
        }
        return o2Var;
    }

    public void a() {
        for (c30.m0 m0Var : this.f39368a) {
            ((io.grpc.c) m0Var).k();
        }
    }

    public void b(io.grpc.r rVar) {
        for (c30.m0 m0Var : this.f39368a) {
            ((io.grpc.c) m0Var).l(rVar);
        }
    }

    public void c() {
        for (c30.m0 m0Var : this.f39368a) {
            ((io.grpc.c) m0Var).m();
        }
    }

    public void d(int i11) {
        for (c30.m0 m0Var : this.f39368a) {
            m0Var.a(i11);
        }
    }

    public void e(int i11, long j11, long j12) {
        for (c30.m0 m0Var : this.f39368a) {
            m0Var.b(i11, j11, j12);
        }
    }

    public void f(long j11) {
        for (c30.m0 m0Var : this.f39368a) {
            m0Var.c(j11);
        }
    }

    public void g(long j11) {
        for (c30.m0 m0Var : this.f39368a) {
            m0Var.d(j11);
        }
    }

    public void i(int i11) {
        for (c30.m0 m0Var : this.f39368a) {
            m0Var.e(i11);
        }
    }

    public void j(int i11, long j11, long j12) {
        for (c30.m0 m0Var : this.f39368a) {
            m0Var.f(i11, j11, j12);
        }
    }

    public void k(long j11) {
        for (c30.m0 m0Var : this.f39368a) {
            m0Var.g(j11);
        }
    }

    public void l(long j11) {
        for (c30.m0 m0Var : this.f39368a) {
            m0Var.h(j11);
        }
    }

    public void m(io.grpc.x xVar) {
        if (this.f39369b.compareAndSet(false, true)) {
            for (c30.m0 m0Var : this.f39368a) {
                m0Var.i(xVar);
            }
        }
    }
}
