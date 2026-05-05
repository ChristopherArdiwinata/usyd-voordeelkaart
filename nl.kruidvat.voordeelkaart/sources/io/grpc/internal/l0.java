package io.grpc.internal;

import io.grpc.internal.l1;
import io.grpc.internal.q2;

/* JADX INFO: compiled from: ForwardingDeframerListener.java */
/* JADX INFO: loaded from: classes5.dex */
abstract class l0 implements l1.b {
    l0() {
    }

    @Override // io.grpc.internal.l1.b
    public void a(q2.a aVar) {
        b().a(aVar);
    }

    protected abstract l1.b b();

    @Override // io.grpc.internal.l1.b
    public void c(int i11) {
        b().c(i11);
    }

    @Override // io.grpc.internal.l1.b
    public void d(Throwable th2) {
        b().d(th2);
    }

    @Override // io.grpc.internal.l1.b
    public void e(boolean z11) {
        b().e(z11);
    }
}
