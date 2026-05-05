package io.grpc.internal;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ClientTransport.java */
/* JADX INFO: loaded from: classes5.dex */
public interface t extends c30.b0<Object> {

    /* JADX INFO: compiled from: ClientTransport.java */
    public interface a {
        void a(long j11);

        void b(Throwable th2);
    }

    r c(c30.h0<?, ?> h0Var, io.grpc.r rVar, io.grpc.b bVar, io.grpc.c[] cVarArr);

    void e(a aVar, Executor executor);
}
