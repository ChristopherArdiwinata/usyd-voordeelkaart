package com.google.firebase.firestore.local;

import com.google.firebase.Timestamp;
import java.util.List;

/* JADX INFO: compiled from: MutationQueue.java */
/* JADX INFO: loaded from: classes4.dex */
interface v0 {
    void a();

    List<qv.g> b(Iterable<pv.k> iterable);

    void c(qv.g gVar);

    qv.g d(int i11);

    qv.g e(int i11);

    com.google.protobuf.i f();

    void g(qv.g gVar, com.google.protobuf.i iVar);

    qv.g h(Timestamp timestamp, List<qv.f> list, List<qv.f> list2);

    void i(com.google.protobuf.i iVar);

    List<qv.g> j();

    void start();
}
