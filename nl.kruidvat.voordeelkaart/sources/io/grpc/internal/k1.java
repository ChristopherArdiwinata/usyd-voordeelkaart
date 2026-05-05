package io.grpc.internal;

/* JADX INFO: compiled from: ManagedClientTransport.java */
/* JADX INFO: loaded from: classes5.dex */
public interface k1 extends t {
    void b(io.grpc.x xVar);

    void f(io.grpc.x xVar);

    Runnable g(a aVar);

    /* JADX INFO: compiled from: ManagedClientTransport.java */
    public interface a {
        void a(io.grpc.x xVar);

        void b();

        void c(boolean z11);

        void e();

        default io.grpc.a d(io.grpc.a aVar) {
            return aVar;
        }
    }
}
