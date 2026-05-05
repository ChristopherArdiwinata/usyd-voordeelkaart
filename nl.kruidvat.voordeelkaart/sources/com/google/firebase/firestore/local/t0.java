package com.google.firebase.firestore.local;

import androidx.annotation.NonNull;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import pv.p;

/* JADX INFO: compiled from: MemoryRemoteDocumentCache.java */
/* JADX INFO: loaded from: classes4.dex */
final class t0 implements e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private cv.c<pv.k, pv.h> f19335a = pv.i.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private m f19336b;

    /* JADX INFO: compiled from: MemoryRemoteDocumentCache.java */
    private class b implements Iterable<pv.h> {

        /* JADX INFO: compiled from: MemoryRemoteDocumentCache.java */
        class a implements Iterator<pv.h> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Iterator f19338a;

            a(Iterator it) {
                this.f19338a = it;
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public pv.h next() {
                return (pv.h) ((Map.Entry) this.f19338a.next()).getValue();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f19338a.hasNext();
            }
        }

        private b() {
        }

        @Override // java.lang.Iterable
        @NonNull
        public Iterator<pv.h> iterator() {
            return new a(t0.this.f19335a.iterator());
        }
    }

    t0() {
    }

    @Override // com.google.firebase.firestore.local.e1
    public void a(pv.r rVar, pv.v vVar) {
        vv.b.c(this.f19336b != null, "setIndexManager() not called", new Object[0]);
        vv.b.c(!vVar.equals(pv.v.f61980b), "Cannot add document to the RemoteDocumentCache with a read time of zero", new Object[0]);
        this.f19335a = this.f19335a.f(rVar.getKey(), rVar.a().v(vVar));
        this.f19336b.d(rVar.getKey().l());
    }

    @Override // com.google.firebase.firestore.local.e1
    public Map<pv.k, pv.r> b(String str, p.a aVar, int i11) {
        throw new UnsupportedOperationException("getAll(String, IndexOffset, int) is not supported.");
    }

    @Override // com.google.firebase.firestore.local.e1
    public Map<pv.k, pv.r> c(Iterable<pv.k> iterable) {
        HashMap map = new HashMap();
        for (pv.k kVar : iterable) {
            map.put(kVar, d(kVar));
        }
        return map;
    }

    @Override // com.google.firebase.firestore.local.e1
    public pv.r d(pv.k kVar) {
        pv.h hVarB = this.f19335a.b(kVar);
        return hVarB != null ? hVarB.a() : pv.r.q(kVar);
    }

    @Override // com.google.firebase.firestore.local.e1
    public void e(m mVar) {
        this.f19336b = mVar;
    }

    long g(p pVar) {
        Iterator<pv.h> it = new b().iterator();
        long serializedSize = 0;
        while (it.hasNext()) {
            serializedSize += (long) pVar.j(it.next()).getSerializedSize();
        }
        return serializedSize;
    }

    Iterable<pv.h> h() {
        return new b();
    }

    @Override // com.google.firebase.firestore.local.e1
    public void removeAll(Collection<pv.k> collection) {
        vv.b.c(this.f19336b != null, "setIndexManager() not called", new Object[0]);
        cv.c<pv.k, pv.h> cVarA = pv.i.a();
        for (pv.k kVar : collection) {
            this.f19335a = this.f19335a.h(kVar);
            cVarA = cVarA.f(kVar, pv.r.r(kVar, pv.v.f61980b));
        }
        this.f19336b.c(cVarA);
    }
}
