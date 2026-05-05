package io.grpc.internal;

import io.grpc.internal.s;

/* JADX INFO: compiled from: FailingClientStream.java */
/* JADX INFO: loaded from: classes5.dex */
public final class g0 extends o1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f39052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.grpc.x f39053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s.a f39054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final io.grpc.c[] f39055e;

    public g0(io.grpc.x xVar, io.grpc.c[] cVarArr) {
        this(xVar, s.a.PROCESSED, cVarArr);
    }

    @Override // io.grpc.internal.o1, io.grpc.internal.r
    public void m(x0 x0Var) {
        x0Var.b("error", this.f39053c).b("progress", this.f39054d);
    }

    @Override // io.grpc.internal.o1, io.grpc.internal.r
    public void o(s sVar) {
        ct.o.u(!this.f39052b, "already started");
        this.f39052b = true;
        for (io.grpc.c cVar : this.f39055e) {
            cVar.i(this.f39053c);
        }
        sVar.d(this.f39053c, this.f39054d, new io.grpc.r());
    }

    public g0(io.grpc.x xVar, s.a aVar, io.grpc.c[] cVarArr) {
        ct.o.e(!xVar.o(), "error must not be OK");
        this.f39053c = xVar;
        this.f39054d = aVar;
        this.f39055e = cVarArr;
    }
}
