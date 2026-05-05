package com.google.firebase.firestore.remote;

/* JADX INFO: compiled from: IncomingStreamObserver.java */
/* JADX INFO: loaded from: classes4.dex */
interface t<RespT> {
    void a(io.grpc.x xVar);

    void b();

    void c(io.grpc.r rVar);

    void onNext(RespT respt);
}
