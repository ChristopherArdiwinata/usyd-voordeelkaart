package io.grpc.internal;

/* JADX INFO: compiled from: ClientStreamListener.java */
/* JADX INFO: loaded from: classes5.dex */
public interface s extends q2 {

    /* JADX INFO: compiled from: ClientStreamListener.java */
    public enum a {
        PROCESSED,
        REFUSED,
        DROPPED,
        MISCARRIED
    }

    void b(io.grpc.r rVar);

    void d(io.grpc.x xVar, a aVar, io.grpc.r rVar);
}
