package io.grpc;

import io.grpc.g;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ForwardingChannelBuilder.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g<T extends g<T>> extends f<T> {
    protected g() {
    }

    @Override // io.grpc.f
    @Deprecated
    protected abstract q<?> e();

    @Override // io.grpc.q
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public T c(long j11, TimeUnit timeUnit) {
        e().c(j11, timeUnit);
        return (T) g();
    }

    @Override // io.grpc.q
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public T d() {
        e().d();
        return (T) g();
    }

    private T g() {
        return this;
    }
}
