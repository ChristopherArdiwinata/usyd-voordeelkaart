package io.grpc.internal;

import io.grpc.internal.q2;
import io.grpc.internal.s;

/* JADX INFO: compiled from: ForwardingClientStreamListener.java */
/* JADX INFO: loaded from: classes5.dex */
abstract class j0 implements s {
    j0() {
    }

    @Override // io.grpc.internal.q2
    public void a(q2.a aVar) {
        e().a(aVar);
    }

    @Override // io.grpc.internal.s
    public void b(io.grpc.r rVar) {
        e().b(rVar);
    }

    @Override // io.grpc.internal.q2
    public void c() {
        e().c();
    }

    @Override // io.grpc.internal.s
    public void d(io.grpc.x xVar, s.a aVar, io.grpc.r rVar) {
        e().d(xVar, aVar, rVar);
    }

    protected abstract s e();

    public String toString() {
        return ct.i.c(this).d("delegate", e()).toString();
    }
}
