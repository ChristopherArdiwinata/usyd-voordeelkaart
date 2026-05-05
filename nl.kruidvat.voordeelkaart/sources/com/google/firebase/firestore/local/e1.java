package com.google.firebase.firestore.local;

import java.util.Collection;
import java.util.Map;
import pv.p;

/* JADX INFO: compiled from: RemoteDocumentCache.java */
/* JADX INFO: loaded from: classes4.dex */
interface e1 {
    void a(pv.r rVar, pv.v vVar);

    Map<pv.k, pv.r> b(String str, p.a aVar, int i11);

    Map<pv.k, pv.r> c(Iterable<pv.k> iterable);

    pv.r d(pv.k kVar);

    void e(m mVar);

    void removeAll(Collection<pv.k> collection);
}
