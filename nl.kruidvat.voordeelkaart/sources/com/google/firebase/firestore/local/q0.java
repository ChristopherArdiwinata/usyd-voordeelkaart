package com.google.firebase.firestore.local;

import com.google.firebase.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MemoryMutationQueue.java */
/* JADX INFO: loaded from: classes4.dex */
final class q0 implements v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<qv.g> f19284a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private cv.e<e> f19285b = new cv.e<>(Collections.EMPTY_LIST, e.f19135c);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f19286c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.protobuf.i f19287d = com.google.firebase.firestore.remote.f0.f19487v;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s0 f19288e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final m0 f19289f;

    q0(s0 s0Var, lv.j jVar) {
        this.f19288e = s0Var;
        this.f19289f = s0Var.d(jVar);
    }

    private int m(int i11) {
        if (this.f19284a.isEmpty()) {
            return 0;
        }
        return i11 - this.f19284a.get(0).e();
    }

    private int n(int i11, String str) {
        int iM = m(i11);
        vv.b.c(iM >= 0 && iM < this.f19284a.size(), "Batches must exist to be %s", str);
        return iM;
    }

    private List<qv.g> p(cv.e<Integer> eVar) {
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = eVar.iterator();
        while (it.hasNext()) {
            qv.g gVarE = e(it.next().intValue());
            if (gVarE != null) {
                arrayList.add(gVarE);
            }
        }
        return arrayList;
    }

    @Override // com.google.firebase.firestore.local.v0
    public void a() {
        if (this.f19284a.isEmpty()) {
            vv.b.c(this.f19285b.isEmpty(), "Document leak -- detected dangling mutation references when queue is empty.", new Object[0]);
        }
    }

    @Override // com.google.firebase.firestore.local.v0
    public List<qv.g> b(Iterable<pv.k> iterable) {
        cv.e<Integer> eVar = new cv.e<>(Collections.EMPTY_LIST, new Comparator() { // from class: com.google.firebase.firestore.local.p0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((Integer) obj).compareTo((Integer) obj2);
            }
        });
        for (pv.k kVar : iterable) {
            Iterator<e> itB = this.f19285b.b(new e(kVar, 0));
            while (itB.hasNext()) {
                e next = itB.next();
                if (!kVar.equals(next.d())) {
                    break;
                }
                eVar = eVar.a(Integer.valueOf(next.c()));
            }
        }
        return p(eVar);
    }

    @Override // com.google.firebase.firestore.local.v0
    public void c(qv.g gVar) {
        vv.b.c(n(gVar.e(), "removed") == 0, "Can only remove the first entry of the mutation queue", new Object[0]);
        this.f19284a.remove(0);
        cv.e<e> eVarC = this.f19285b;
        Iterator<qv.f> it = gVar.h().iterator();
        while (it.hasNext()) {
            pv.k kVarG = it.next().g();
            this.f19288e.g().c(kVarG);
            eVarC = eVarC.c(new e(kVarG, gVar.e()));
        }
        this.f19285b = eVarC;
    }

    @Override // com.google.firebase.firestore.local.v0
    public qv.g d(int i11) {
        int iM = m(i11 + 1);
        if (iM < 0) {
            iM = 0;
        }
        if (this.f19284a.size() > iM) {
            return this.f19284a.get(iM);
        }
        return null;
    }

    @Override // com.google.firebase.firestore.local.v0
    public qv.g e(int i11) {
        int iM = m(i11);
        if (iM < 0 || iM >= this.f19284a.size()) {
            return null;
        }
        qv.g gVar = this.f19284a.get(iM);
        vv.b.c(gVar.e() == i11, "If found batch must match", new Object[0]);
        return gVar;
    }

    @Override // com.google.firebase.firestore.local.v0
    public com.google.protobuf.i f() {
        return this.f19287d;
    }

    @Override // com.google.firebase.firestore.local.v0
    public void g(qv.g gVar, com.google.protobuf.i iVar) {
        int iE = gVar.e();
        int iN = n(iE, "acknowledged");
        vv.b.c(iN == 0, "Can only acknowledge the first batch in the mutation queue", new Object[0]);
        qv.g gVar2 = this.f19284a.get(iN);
        vv.b.c(iE == gVar2.e(), "Queue ordering failure: expected batch %d, got batch %d", Integer.valueOf(iE), Integer.valueOf(gVar2.e()));
        this.f19287d = (com.google.protobuf.i) vv.s.b(iVar);
    }

    @Override // com.google.firebase.firestore.local.v0
    public qv.g h(Timestamp timestamp, List<qv.f> list, List<qv.f> list2) {
        vv.b.c(!list2.isEmpty(), "Mutation batches should not be empty", new Object[0]);
        int i11 = this.f19286c;
        this.f19286c = i11 + 1;
        int size = this.f19284a.size();
        if (size > 0) {
            vv.b.c(this.f19284a.get(size - 1).e() < i11, "Mutation batchIds must be monotonically increasing order", new Object[0]);
        }
        qv.g gVar = new qv.g(i11, timestamp, list, list2);
        this.f19284a.add(gVar);
        for (qv.f fVar : list2) {
            this.f19285b = this.f19285b.a(new e(fVar.g(), i11));
            this.f19289f.d(fVar.g().l());
        }
        return gVar;
    }

    @Override // com.google.firebase.firestore.local.v0
    public void i(com.google.protobuf.i iVar) {
        this.f19287d = (com.google.protobuf.i) vv.s.b(iVar);
    }

    @Override // com.google.firebase.firestore.local.v0
    public List<qv.g> j() {
        return Collections.unmodifiableList(this.f19284a);
    }

    boolean k(pv.k kVar) {
        Iterator<e> itB = this.f19285b.b(new e(kVar, 0));
        if (itB.hasNext()) {
            return itB.next().d().equals(kVar);
        }
        return false;
    }

    long l(p pVar) {
        Iterator<qv.g> it = this.f19284a.iterator();
        long serializedSize = 0;
        while (it.hasNext()) {
            serializedSize += (long) pVar.l(it.next()).getSerializedSize();
        }
        return serializedSize;
    }

    public boolean o() {
        return this.f19284a.isEmpty();
    }

    @Override // com.google.firebase.firestore.local.v0
    public void start() {
        if (o()) {
            this.f19286c = 1;
        }
    }
}
