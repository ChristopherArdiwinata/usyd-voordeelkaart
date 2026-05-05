package com.google.firebase.firestore.local;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import android.util.SparseArray;
import com.google.firebase.Timestamp;
import com.google.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: SQLiteTargetCache.java */
/* JADX INFO: loaded from: classes4.dex */
final class r3 implements t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o2 f19308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f19309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f19310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f19311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private pv.v f19312e = pv.v.f61980b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f19313f;

    r3(o2 o2Var, p pVar) {
        this.f19308a = o2Var;
        this.f19309b = pVar;
    }

    public static /* synthetic */ void g(r3 r3Var, Cursor cursor) {
        r3Var.getClass();
        r3Var.f19310c = cursor.getInt(0);
        r3Var.f19311d = cursor.getInt(1);
        r3Var.f19312e = new pv.v(new Timestamp(cursor.getLong(2), cursor.getInt(3)));
        r3Var.f19313f = cursor.getLong(4);
    }

    public static /* synthetic */ void h(r3 r3Var, SparseArray sparseArray, int[] iArr, Cursor cursor) {
        r3Var.getClass();
        int i11 = cursor.getInt(0);
        if (sparseArray.get(i11) == null) {
            r3Var.p(i11);
            iArr[0] = iArr[0] + 1;
        }
    }

    public static /* synthetic */ void i(r3 r3Var, vv.k kVar, Cursor cursor) {
        r3Var.getClass();
        kVar.accept(r3Var.j(cursor.getBlob(0)));
    }

    private u3 j(byte[] bArr) {
        try {
            return this.f19309b.g(tv.c.u0(bArr));
        } catch (InvalidProtocolBufferException e11) {
            throw vv.b.a("TargetData failed to parse: %s", e11);
        }
    }

    private void p(int i11) {
        n(i11);
        this.f19308a.u("DELETE FROM targets WHERE target_id = ?", Integer.valueOf(i11));
        this.f19313f--;
    }

    private void q(u3 u3Var) {
        int iH = u3Var.h();
        String strA = u3Var.g().a();
        Timestamp timestampB = u3Var.f().b();
        this.f19308a.u("INSERT OR REPLACE INTO targets (target_id, canonical_id, snapshot_version_seconds, snapshot_version_nanos, resume_token, last_listen_sequence_number, target_proto) VALUES (?, ?, ?, ?, ?, ?, ?)", Integer.valueOf(iH), strA, Long.valueOf(timestampB.getSeconds()), Integer.valueOf(timestampB.getNanoseconds()), u3Var.d().G(), Long.valueOf(u3Var.e()), this.f19309b.n(u3Var).toByteArray());
    }

    private boolean s(u3 u3Var) {
        boolean z11;
        if (u3Var.h() > this.f19310c) {
            this.f19310c = u3Var.h();
            z11 = true;
        } else {
            z11 = false;
        }
        if (u3Var.e() <= this.f19311d) {
            return z11;
        }
        this.f19311d = u3Var.e();
        return true;
    }

    private void t() {
        this.f19308a.u("UPDATE target_globals SET highest_target_id = ?, highest_listen_sequence_number = ?, last_remote_snapshot_version_seconds = ?, last_remote_snapshot_version_nanos = ?, target_count = ?", Integer.valueOf(this.f19310c), Long.valueOf(this.f19311d), Long.valueOf(this.f19312e.b().getSeconds()), Integer.valueOf(this.f19312e.b().getNanoseconds()), Long.valueOf(this.f19313f));
    }

    @Override // com.google.firebase.firestore.local.t3
    public void a(u3 u3Var) {
        q(u3Var);
        if (s(u3Var)) {
            t();
        }
    }

    @Override // com.google.firebase.firestore.local.t3
    public void b(cv.e<pv.k> eVar, int i11) {
        SQLiteStatement sQLiteStatementA = this.f19308a.A("INSERT OR IGNORE INTO target_documents (target_id, path) VALUES (?, ?)");
        x1 x1VarY = this.f19308a.g();
        for (pv.k kVar : eVar) {
            this.f19308a.t(sQLiteStatementA, Integer.valueOf(i11), f.c(kVar.n()));
            x1VarY.i(kVar);
        }
    }

    @Override // com.google.firebase.firestore.local.t3
    public int c() {
        return this.f19310c;
    }

    @Override // com.google.firebase.firestore.local.t3
    public pv.v d() {
        return this.f19312e;
    }

    @Override // com.google.firebase.firestore.local.t3
    public void e(pv.v vVar) {
        this.f19312e = vVar;
        t();
    }

    @Override // com.google.firebase.firestore.local.t3
    public void f(cv.e<pv.k> eVar, int i11) {
        SQLiteStatement sQLiteStatementA = this.f19308a.A("DELETE FROM target_documents WHERE target_id = ? AND path = ?");
        x1 x1VarY = this.f19308a.g();
        for (pv.k kVar : eVar) {
            this.f19308a.t(sQLiteStatementA, Integer.valueOf(i11), f.c(kVar.n()));
            x1VarY.h(kVar);
        }
    }

    public void k(final vv.k<u3> kVar) {
        this.f19308a.B("SELECT target_proto FROM targets").e(new vv.k() { // from class: com.google.firebase.firestore.local.q3
            @Override // vv.k
            public final void accept(Object obj) {
                r3.i(this.f19296a, kVar, (Cursor) obj);
            }
        });
    }

    public long l() {
        return this.f19311d;
    }

    public long m() {
        return this.f19313f;
    }

    public void n(int i11) {
        this.f19308a.u("DELETE FROM target_documents WHERE target_id = ?", Integer.valueOf(i11));
    }

    int o(long j11, final SparseArray<?> sparseArray) {
        final int[] iArr = new int[1];
        this.f19308a.B("SELECT target_id FROM targets WHERE last_listen_sequence_number <= ?").b(Long.valueOf(j11)).e(new vv.k() { // from class: com.google.firebase.firestore.local.p3
            @Override // vv.k
            public final void accept(Object obj) {
                r3.h(this.f19280a, sparseArray, iArr, (Cursor) obj);
            }
        });
        t();
        return iArr[0];
    }

    void r() {
        vv.b.c(this.f19308a.B("SELECT highest_target_id, highest_listen_sequence_number, last_remote_snapshot_version_seconds, last_remote_snapshot_version_nanos, target_count FROM target_globals LIMIT 1").c(new vv.k() { // from class: com.google.firebase.firestore.local.o3
            @Override // vv.k
            public final void accept(Object obj) {
                r3.g(this.f19273a, (Cursor) obj);
            }
        }) == 1, "Missing target_globals entry", new Object[0]);
    }
}
