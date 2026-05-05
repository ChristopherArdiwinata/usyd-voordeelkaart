package io.grpc;

import c30.g0;
import io.grpc.q;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ManagedChannelBuilder.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class q<T extends q<T>> {
    public static q<?> b(String str) {
        return ManagedChannelProvider.d().a(str);
    }

    public abstract g0 a();

    public T c(long j11, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    public T d() {
        throw new UnsupportedOperationException();
    }
}
