package io.grpc.internal;

import io.grpc.internal.l1;
import io.grpc.internal.q2;
import java.io.Closeable;

/* JADX INFO: compiled from: SquelchLateMessagesAvailableDeframerListener.java */
/* JADX INFO: loaded from: classes5.dex */
final class n2 extends l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l1.b f39360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f39361b;

    public n2(l1.b bVar) {
        this.f39360a = bVar;
    }

    @Override // io.grpc.internal.l0, io.grpc.internal.l1.b
    public void a(q2.a aVar) {
        if (!this.f39361b) {
            super.a(aVar);
        } else if (aVar instanceof Closeable) {
            r0.e((Closeable) aVar);
        }
    }

    @Override // io.grpc.internal.l0
    protected l1.b b() {
        return this.f39360a;
    }

    @Override // io.grpc.internal.l0, io.grpc.internal.l1.b
    public void d(Throwable th2) {
        this.f39361b = true;
        super.d(th2);
    }

    @Override // io.grpc.internal.l0, io.grpc.internal.l1.b
    public void e(boolean z11) {
        this.f39361b = true;
        super.e(z11);
    }
}
