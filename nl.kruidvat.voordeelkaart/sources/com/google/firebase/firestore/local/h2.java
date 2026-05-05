package com.google.firebase.firestore.local;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.google.firebase.Timestamp;
import com.google.firebase.firestore.local.o2;
import com.google.protobuf.InvalidProtocolBufferException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: SQLiteMutationQueue.java */
/* JADX INFO: loaded from: classes4.dex */
final class h2 implements v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o2 f19178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f19179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f19180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f19181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f19182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.protobuf.i f19183f;

    /* JADX INFO: compiled from: SQLiteMutationQueue.java */
    private static class a implements vv.k<Cursor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ArrayList<com.google.protobuf.i> f19184a = new ArrayList<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f19185b = true;

        a(byte[] bArr) {
            c(bArr);
        }

        private void c(byte[] bArr) {
            this.f19184a.add(com.google.protobuf.i.j(bArr));
        }

        @Override // vv.k
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Cursor cursor) {
            byte[] blob = cursor.getBlob(0);
            c(blob);
            if (blob.length < 1000000) {
                this.f19185b = false;
            }
        }

        int d() {
            return this.f19184a.size();
        }

        com.google.protobuf.i e() {
            return com.google.protobuf.i.i(this.f19184a);
        }
    }

    h2(o2 o2Var, p pVar, lv.j jVar, m mVar) {
        this.f19178a = o2Var;
        this.f19179b = pVar;
        this.f19181d = jVar.b() ? jVar.a() : "";
        this.f19183f = com.google.firebase.firestore.remote.f0.f19487v;
        this.f19180c = mVar;
    }

    public static /* synthetic */ void l(h2 h2Var, Cursor cursor) {
        h2Var.getClass();
        h2Var.f19183f = com.google.protobuf.i.j(cursor.getBlob(0));
    }

    public static /* synthetic */ qv.g m(h2 h2Var, Cursor cursor) {
        h2Var.getClass();
        return h2Var.t(cursor.getInt(0), cursor.getBlob(1));
    }

    public static /* synthetic */ qv.g n(h2 h2Var, int i11, Cursor cursor) {
        h2Var.getClass();
        return h2Var.t(i11, cursor.getBlob(0));
    }

    public static /* synthetic */ void p(h2 h2Var, List list, Cursor cursor) {
        h2Var.getClass();
        list.add(h2Var.t(cursor.getInt(0), cursor.getBlob(1)));
    }

    public static /* synthetic */ void q(h2 h2Var, Set set, List list, Cursor cursor) {
        h2Var.getClass();
        int i11 = cursor.getInt(0);
        if (set.contains(Integer.valueOf(i11))) {
            return;
        }
        set.add(Integer.valueOf(i11));
        list.add(h2Var.t(i11, cursor.getBlob(1)));
    }

    private qv.g t(int i11, byte[] bArr) {
        try {
            if (bArr.length < 1000000) {
                return this.f19179b.e(tv.e.q0(bArr));
            }
            a aVar = new a(bArr);
            while (aVar.f19185b) {
                this.f19178a.B("SELECT SUBSTR(mutations, ?, ?) FROM mutations WHERE uid = ? AND batch_id = ?").b(Integer.valueOf((aVar.d() * 1000000) + 1), 1000000, this.f19181d, Integer.valueOf(i11)).c(aVar);
            }
            return this.f19179b.e(tv.e.p0(aVar.e()));
        } catch (InvalidProtocolBufferException e11) {
            throw vv.b.a("MutationBatch failed to parse: %s", e11);
        }
    }

    private void v() {
        final ArrayList arrayList = new ArrayList();
        this.f19178a.B("SELECT uid FROM mutation_queues").e(new vv.k() { // from class: com.google.firebase.firestore.local.e2
            @Override // vv.k
            public final void accept(Object obj) {
                arrayList.add(((Cursor) obj).getString(0));
            }
        });
        this.f19182e = 0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.f19178a.B("SELECT MAX(batch_id) FROM mutations WHERE uid = ?").b((String) it.next()).e(new vv.k() { // from class: com.google.firebase.firestore.local.f2
                @Override // vv.k
                public final void accept(Object obj) {
                    h2 h2Var = this.f19146a;
                    h2Var.f19182e = Math.max(h2Var.f19182e, ((Cursor) obj).getInt(0));
                }
            });
        }
        this.f19182e++;
    }

    private void w() {
        this.f19178a.u("INSERT OR REPLACE INTO mutation_queues (uid, last_acknowledged_batch_id, last_stream_token) VALUES (?, ?, ?)", this.f19181d, -1, this.f19183f.G());
    }

    @Override // com.google.firebase.firestore.local.v0
    public void a() {
        if (u()) {
            final ArrayList arrayList = new ArrayList();
            this.f19178a.B("SELECT path FROM document_mutations WHERE uid = ?").b(this.f19181d).e(new vv.k() { // from class: com.google.firebase.firestore.local.d2
                @Override // vv.k
                public final void accept(Object obj) {
                    arrayList.add(f.b(((Cursor) obj).getString(0)));
                }
            });
            vv.b.c(arrayList.isEmpty(), "Document leak -- detected dangling mutation references when queue is empty. Dangling keys: %s", arrayList);
        }
    }

    @Override // com.google.firebase.firestore.local.v0
    public List<qv.g> b(Iterable<pv.k> iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator<pv.k> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(f.c(it.next().n()));
        }
        o2.b bVar = new o2.b(this.f19178a, "SELECT DISTINCT dm.batch_id, SUBSTR(m.mutations, 1, ?) FROM document_mutations dm, mutations m WHERE dm.uid = ? AND dm.path IN (", Arrays.asList(1000000, this.f19181d), arrayList, ") AND dm.uid = m.uid AND dm.batch_id = m.batch_id ORDER BY dm.batch_id");
        final ArrayList arrayList2 = new ArrayList();
        final HashSet hashSet = new HashSet();
        while (bVar.d()) {
            bVar.e().e(new vv.k() { // from class: com.google.firebase.firestore.local.z1
                @Override // vv.k
                public final void accept(Object obj) {
                    h2.q(this.f19410a, hashSet, arrayList2, (Cursor) obj);
                }
            });
        }
        if (bVar.c() > 1) {
            Collections.sort(arrayList2, new Comparator() { // from class: com.google.firebase.firestore.local.a2
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Integer.compare(((qv.g) obj).e(), ((qv.g) obj2).e());
                }
            });
        }
        return arrayList2;
    }

    @Override // com.google.firebase.firestore.local.v0
    public void c(qv.g gVar) {
        SQLiteStatement sQLiteStatementA = this.f19178a.A("DELETE FROM mutations WHERE uid = ? AND batch_id = ?");
        SQLiteStatement sQLiteStatementA2 = this.f19178a.A("DELETE FROM document_mutations WHERE uid = ? AND path = ? AND batch_id = ?");
        int iE = gVar.e();
        vv.b.c(this.f19178a.t(sQLiteStatementA, this.f19181d, Integer.valueOf(iE)) != 0, "Mutation batch (%s, %d) did not exist", this.f19181d, Integer.valueOf(gVar.e()));
        Iterator<qv.f> it = gVar.h().iterator();
        while (it.hasNext()) {
            pv.k kVarG = it.next().g();
            this.f19178a.t(sQLiteStatementA2, this.f19181d, f.c(kVarG.n()), Integer.valueOf(iE));
            this.f19178a.g().c(kVarG);
        }
    }

    @Override // com.google.firebase.firestore.local.v0
    public qv.g d(int i11) {
        return (qv.g) this.f19178a.B("SELECT batch_id, SUBSTR(mutations, 1, ?) FROM mutations WHERE uid = ? AND batch_id >= ? ORDER BY batch_id ASC LIMIT 1").b(1000000, this.f19181d, Integer.valueOf(i11 + 1)).d(new vv.p() { // from class: com.google.firebase.firestore.local.y1
            @Override // vv.p
            public final Object apply(Object obj) {
                return h2.m(this.f19406a, (Cursor) obj);
            }
        });
    }

    @Override // com.google.firebase.firestore.local.v0
    public qv.g e(final int i11) {
        return (qv.g) this.f19178a.B("SELECT SUBSTR(mutations, 1, ?) FROM mutations WHERE uid = ? AND batch_id = ?").b(1000000, this.f19181d, Integer.valueOf(i11)).d(new vv.p() { // from class: com.google.firebase.firestore.local.g2
            @Override // vv.p
            public final Object apply(Object obj) {
                return h2.n(this.f19170a, i11, (Cursor) obj);
            }
        });
    }

    @Override // com.google.firebase.firestore.local.v0
    public com.google.protobuf.i f() {
        return this.f19183f;
    }

    @Override // com.google.firebase.firestore.local.v0
    public void g(qv.g gVar, com.google.protobuf.i iVar) {
        this.f19183f = (com.google.protobuf.i) vv.s.b(iVar);
        w();
    }

    @Override // com.google.firebase.firestore.local.v0
    public qv.g h(Timestamp timestamp, List<qv.f> list, List<qv.f> list2) {
        int i11 = this.f19182e;
        this.f19182e = i11 + 1;
        qv.g gVar = new qv.g(i11, timestamp, list, list2);
        this.f19178a.u("INSERT INTO mutations (uid, batch_id, mutations) VALUES (?, ?, ?)", this.f19181d, Integer.valueOf(i11), this.f19179b.l(gVar).toByteArray());
        HashSet hashSet = new HashSet();
        SQLiteStatement sQLiteStatementA = this.f19178a.A("INSERT INTO document_mutations (uid, path, batch_id) VALUES (?, ?, ?)");
        Iterator<qv.f> it = list2.iterator();
        while (it.hasNext()) {
            pv.k kVarG = it.next().g();
            if (hashSet.add(kVarG)) {
                this.f19178a.t(sQLiteStatementA, this.f19181d, f.c(kVarG.n()), Integer.valueOf(i11));
                this.f19180c.d(kVarG.l());
            }
        }
        return gVar;
    }

    @Override // com.google.firebase.firestore.local.v0
    public void i(com.google.protobuf.i iVar) {
        this.f19183f = (com.google.protobuf.i) vv.s.b(iVar);
        w();
    }

    @Override // com.google.firebase.firestore.local.v0
    public List<qv.g> j() {
        final ArrayList arrayList = new ArrayList();
        this.f19178a.B("SELECT batch_id, SUBSTR(mutations, 1, ?) FROM mutations WHERE uid = ? ORDER BY batch_id ASC").b(1000000, this.f19181d).e(new vv.k() { // from class: com.google.firebase.firestore.local.c2
            @Override // vv.k
            public final void accept(Object obj) {
                h2.p(this.f19126a, arrayList, (Cursor) obj);
            }
        });
        return arrayList;
    }

    @Override // com.google.firebase.firestore.local.v0
    public void start() {
        v();
        if (this.f19178a.B("SELECT last_stream_token FROM mutation_queues WHERE uid = ?").b(this.f19181d).c(new vv.k() { // from class: com.google.firebase.firestore.local.b2
            @Override // vv.k
            public final void accept(Object obj) {
                h2.l(this.f19124a, (Cursor) obj);
            }
        }) == 0) {
            w();
        }
    }

    public boolean u() {
        return this.f19178a.B("SELECT batch_id FROM mutations WHERE uid = ? LIMIT 1").b(this.f19181d).f();
    }
}
