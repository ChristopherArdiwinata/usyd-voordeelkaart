package io.grpc.internal;

import io.grpc.internal.s;

/* JADX INFO: compiled from: FailingClientTransport.java */
/* JADX INFO: loaded from: classes5.dex */
class h0 implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.grpc.x f39187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s.a f39188b;

    h0(io.grpc.x xVar, s.a aVar) {
        ct.o.e(!xVar.o(), "error must not be OK");
        this.f39187a = xVar;
        this.f39188b = aVar;
    }

    @Override // io.grpc.internal.t
    public r c(c30.h0<?, ?> h0Var, io.grpc.r rVar, io.grpc.b bVar, io.grpc.c[] cVarArr) {
        return new g0(this.f39187a, this.f39188b, cVarArr);
    }

    @Override // c30.e0
    public c30.c0 d() {
        throw new UnsupportedOperationException("Not a real transport");
    }
}
