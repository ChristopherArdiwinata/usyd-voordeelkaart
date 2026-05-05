package com.google.firebase.firestore.local;

import android.database.Cursor;
import com.google.firebase.Timestamp;
import com.google.firebase.firestore.local.m0;
import com.google.protobuf.InvalidProtocolBufferException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.SortedSet;
import java.util.TreeSet;
import pv.p;

/* JADX INFO: compiled from: SQLiteIndexManager.java */
/* JADX INFO: loaded from: classes4.dex */
final class t1 implements m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f19340k = "t1";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final byte[] f19341l = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o2 f19342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f19343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f19344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<nv.h0, List<nv.h0>> f19345d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m0.a f19346e = new m0.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<String, Map<Integer, pv.p>> f19347f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Queue<pv.p> f19348g = new PriorityQueue(10, new Comparator() { // from class: com.google.firebase.firestore.local.m1
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return t1.k((pv.p) obj, (pv.p) obj2);
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f19349h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f19350i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f19351j = -1;

    t1(o2 o2Var, p pVar, lv.j jVar) {
        this.f19342a = o2Var;
        this.f19343b = pVar;
        this.f19344c = jVar.b() ? jVar.a() : "";
    }

    public static /* synthetic */ void i(t1 t1Var, Map map, Cursor cursor) {
        t1Var.getClass();
        try {
            int i11 = cursor.getInt(0);
            t1Var.v(pv.p.b(i11, cursor.getString(1), t1Var.f19343b.b(bx.a.Z(cursor.getBlob(2))), map.containsKey(Integer.valueOf(i11)) ? (p.b) map.get(Integer.valueOf(i11)) : pv.p.f61960a));
        } catch (InvalidProtocolBufferException e11) {
            throw vv.b.a("Failed to decode index: " + e11, new Object[0]);
        }
    }

    public static /* synthetic */ int k(pv.p pVar, pv.p pVar2) {
        int iCompare = Long.compare(pVar.g().d(), pVar2.g().d());
        return iCompare == 0 ? pVar.d().compareTo(pVar2.d()) : iCompare;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(pv.h hVar, ov.e eVar) {
        this.f19342a.u("INSERT INTO index_entries (index_id, uid, array_value, directional_value, document_key) VALUES(?, ?, ?, ?, ?)", Integer.valueOf(eVar.i()), this.f19344c, eVar.c(), eVar.d(), hVar.getKey().toString());
    }

    private SortedSet<ov.e> o(pv.h hVar, pv.p pVar) {
        TreeSet treeSet = new TreeSet();
        byte[] bArrQ = q(pVar, hVar);
        if (bArrQ != null) {
            p.c cVarC = pVar.c();
            if (cVarC == null) {
                treeSet.add(ov.e.b(pVar.f(), hVar.getKey(), new byte[0], bArrQ));
                return treeSet;
            }
            cx.x xVarD = hVar.d(cVarC.c());
            if (pv.w.O(xVarD)) {
                Iterator<cx.x> it = xVarD.n0().getValuesList().iterator();
                while (it.hasNext()) {
                    treeSet.add(ov.e.b(pVar.f(), hVar.getKey(), r(it.next()), bArrQ));
                }
            }
        }
        return treeSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(pv.h hVar, ov.e eVar) {
        this.f19342a.u("DELETE FROM index_entries WHERE index_id = ? AND uid = ? AND array_value = ? AND directional_value = ? AND document_key = ?", Integer.valueOf(eVar.i()), this.f19344c, eVar.c(), eVar.d(), hVar.getKey().toString());
    }

    private byte[] q(pv.p pVar, pv.h hVar) {
        ov.d dVar = new ov.d();
        for (p.c cVar : pVar.e()) {
            cx.x xVarD = hVar.d(cVar.c());
            if (xVarD == null) {
                return null;
            }
            ov.c.f59034a.e(xVarD, dVar.b(cVar.d()));
        }
        return dVar.c();
    }

    private byte[] r(cx.x xVar) {
        ov.d dVar = new ov.d();
        ov.c.f59034a.e(xVar, dVar.b(p.c.a.ASCENDING));
        return dVar.c();
    }

    private SortedSet<ov.e> s(final pv.k kVar, final pv.p pVar) {
        final TreeSet treeSet = new TreeSet();
        this.f19342a.B("SELECT array_value, directional_value FROM index_entries WHERE index_id = ? AND document_key = ? AND uid = ?").b(Integer.valueOf(pVar.f()), kVar.toString(), this.f19344c).e(new vv.k() { // from class: com.google.firebase.firestore.local.q1
            @Override // vv.k
            public final void accept(Object obj) {
                Cursor cursor = (Cursor) obj;
                treeSet.add(ov.e.b(pVar.f(), kVar, cursor.getBlob(0), cursor.getBlob(1)));
            }
        });
        return treeSet;
    }

    private p.a u(Collection<pv.p> collection) {
        vv.b.c(!collection.isEmpty(), "Found empty index group when looking for least recent index offset.", new Object[0]);
        Iterator<pv.p> it = collection.iterator();
        p.a aVarC = it.next().g().c();
        int i11 = aVarC.i();
        while (it.hasNext()) {
            p.a aVarC2 = it.next().g().c();
            if (aVarC2.compareTo(aVarC) < 0) {
                aVarC = aVarC2;
            }
            i11 = Math.max(aVarC2.i(), i11);
        }
        return p.a.c(aVarC.j(), aVarC.h(), i11);
    }

    private void v(pv.p pVar) {
        Map<Integer, pv.p> map = this.f19347f.get(pVar.d());
        if (map == null) {
            map = new HashMap<>();
            this.f19347f.put(pVar.d(), map);
        }
        pv.p pVar2 = map.get(Integer.valueOf(pVar.f()));
        if (pVar2 != null) {
            this.f19348g.remove(pVar2);
        }
        map.put(Integer.valueOf(pVar.f()), pVar);
        this.f19348g.add(pVar);
        this.f19350i = Math.max(this.f19350i, pVar.f());
        this.f19351j = Math.max(this.f19351j, pVar.g().d());
    }

    private void w(final pv.h hVar, SortedSet<ov.e> sortedSet, SortedSet<ov.e> sortedSet2) {
        vv.r.a(f19340k, "Updating index entries for document '%s'", hVar.getKey());
        vv.a0.l(sortedSet, sortedSet2, new vv.k() { // from class: com.google.firebase.firestore.local.o1
            @Override // vv.k
            public final void accept(Object obj) {
                this.f19250a.n(hVar, (ov.e) obj);
            }
        }, new vv.k() { // from class: com.google.firebase.firestore.local.p1
            @Override // vv.k
            public final void accept(Object obj) {
                this.f19277a.p(hVar, (ov.e) obj);
            }
        });
    }

    @Override // com.google.firebase.firestore.local.m
    public String a() {
        vv.b.c(this.f19349h, "IndexManager not started", new Object[0]);
        pv.p pVarPeek = this.f19348g.peek();
        if (pVarPeek != null) {
            return pVarPeek.d();
        }
        return null;
    }

    @Override // com.google.firebase.firestore.local.m
    public p.a b(String str) {
        Collection<pv.p> collectionT = t(str);
        vv.b.c(!collectionT.isEmpty(), "minOffset was called for collection without indexes", new Object[0]);
        return u(collectionT);
    }

    @Override // com.google.firebase.firestore.local.m
    public void c(cv.c<pv.k, pv.h> cVar) {
        vv.b.c(this.f19349h, "IndexManager not started", new Object[0]);
        for (Map.Entry<pv.k, pv.h> entry : cVar) {
            for (pv.p pVar : t(entry.getKey().k())) {
                SortedSet<ov.e> sortedSetS = s(entry.getKey(), pVar);
                SortedSet<ov.e> sortedSetO = o(entry.getValue(), pVar);
                if (!sortedSetS.equals(sortedSetO)) {
                    w(entry.getValue(), sortedSetS, sortedSetO);
                }
            }
        }
    }

    @Override // com.google.firebase.firestore.local.m
    public void d(pv.t tVar) {
        vv.b.c(this.f19349h, "IndexManager not started", new Object[0]);
        vv.b.c(tVar.p() % 2 == 1, "Expected a collection path.", new Object[0]);
        if (this.f19346e.a(tVar)) {
            this.f19342a.u("INSERT OR REPLACE INTO collection_parents (collection_id, parent) VALUES (?, ?)", tVar.l(), f.c(tVar.r()));
        }
    }

    @Override // com.google.firebase.firestore.local.m
    public void e(String str, p.a aVar) {
        vv.b.c(this.f19349h, "IndexManager not started", new Object[0]);
        this.f19351j++;
        for (pv.p pVar : t(str)) {
            pv.p pVarB = pv.p.b(pVar.f(), pVar.d(), pVar.h(), p.b.a(this.f19351j, aVar));
            this.f19342a.u("REPLACE INTO index_state (index_id, uid,  sequence_number, read_time_seconds, read_time_nanos, document_key, largest_batch_id) VALUES(?, ?, ?, ?, ?, ?, ?)", Integer.valueOf(pVar.f()), this.f19344c, Long.valueOf(this.f19351j), Long.valueOf(aVar.j().b().getSeconds()), Integer.valueOf(aVar.j().b().getNanoseconds()), f.c(aVar.h().n()), Integer.valueOf(aVar.i()));
            v(pVarB);
        }
    }

    @Override // com.google.firebase.firestore.local.m
    public List<pv.t> f(String str) {
        vv.b.c(this.f19349h, "IndexManager not started", new Object[0]);
        final ArrayList arrayList = new ArrayList();
        this.f19342a.B("SELECT parent FROM collection_parents WHERE collection_id = ?").b(str).e(new vv.k() { // from class: com.google.firebase.firestore.local.n1
            @Override // vv.k
            public final void accept(Object obj) {
                arrayList.add(f.b(((Cursor) obj).getString(0)));
            }
        });
        return arrayList;
    }

    @Override // com.google.firebase.firestore.local.m
    public void start() {
        final HashMap map = new HashMap();
        this.f19342a.B("SELECT index_id, sequence_number, read_time_seconds, read_time_nanos, document_key, largest_batch_id FROM index_state WHERE uid = ?").b(this.f19344c).e(new vv.k() { // from class: com.google.firebase.firestore.local.r1
            @Override // vv.k
            public final void accept(Object obj) {
                Cursor cursor = (Cursor) obj;
                map.put(Integer.valueOf(cursor.getInt(0)), p.b.b(cursor.getLong(1), new pv.v(new Timestamp(cursor.getLong(2), cursor.getInt(3))), pv.k.i(f.b(cursor.getString(4))), cursor.getInt(5)));
            }
        });
        this.f19342a.B("SELECT index_id, collection_group, index_proto FROM index_configuration").e(new vv.k() { // from class: com.google.firebase.firestore.local.s1
            @Override // vv.k
            public final void accept(Object obj) {
                t1.i(this.f19325a, map, (Cursor) obj);
            }
        });
        this.f19349h = true;
    }

    public Collection<pv.p> t(String str) {
        vv.b.c(this.f19349h, "IndexManager not started", new Object[0]);
        Map<Integer, pv.p> map = this.f19347f.get(str);
        return map == null ? Collections.EMPTY_LIST : map.values();
    }
}
