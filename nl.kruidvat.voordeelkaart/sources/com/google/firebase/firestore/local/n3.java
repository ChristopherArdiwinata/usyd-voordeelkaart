package com.google.firebase.firestore.local;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import com.google.firebase.firestore.local.m0;
import com.google.firebase.firestore.local.o2;
import com.google.protobuf.InvalidProtocolBufferException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: SQLiteSchema.java */
/* JADX INFO: loaded from: classes4.dex */
class n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteDatabase f19237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f19238b;

    n3(SQLiteDatabase sQLiteDatabase, p pVar) {
        this.f19237a = sQLiteDatabase;
        this.f19238b = pVar;
    }

    private void A() {
        Q(new String[]{"data_migrations"}, new Runnable() { // from class: com.google.firebase.firestore.local.h3
            @Override // java.lang.Runnable
            public final void run() {
                this.f19186a.f19237a.execSQL("CREATE TABLE data_migrations (migration_name TEXT, PRIMARY KEY (migration_name))");
            }
        });
    }

    private void B() {
        Q(new String[]{"index_configuration", "index_state", "index_entries"}, new Runnable() { // from class: com.google.firebase.firestore.local.b3
            @Override // java.lang.Runnable
            public final void run() {
                n3.q(this.f19125a);
            }
        });
    }

    private void C() {
        Q(new String[]{"globals"}, new Runnable() { // from class: com.google.firebase.firestore.local.i3
            @Override // java.lang.Runnable
            public final void run() {
                this.f19197a.f19237a.execSQL("CREATE TABLE globals (name TEXT PRIMARY KEY, value BLOB)");
            }
        });
    }

    private void D() {
        Q(new String[]{"document_overlays"}, new Runnable() { // from class: com.google.firebase.firestore.local.x2
            @Override // java.lang.Runnable
            public final void run() {
                n3.k(this.f19401a);
            }
        });
    }

    private void E() {
        Q(new String[]{"mutation_queues", "mutations", "document_mutations"}, new Runnable() { // from class: com.google.firebase.firestore.local.y2
            @Override // java.lang.Runnable
            public final void run() {
                n3.n(this.f19407a);
            }
        });
    }

    private void F() {
        Q(new String[]{"remote_documents"}, new Runnable() { // from class: com.google.firebase.firestore.local.k3
            @Override // java.lang.Runnable
            public final void run() {
                this.f19214a.f19237a.execSQL("CREATE TABLE remote_documents (path TEXT PRIMARY KEY, contents BLOB)");
            }
        });
    }

    private void G() {
        Q(new String[]{"targets", "target_globals", "target_documents"}, new Runnable() { // from class: com.google.firebase.firestore.local.c3
            @Override // java.lang.Runnable
            public final void run() {
                n3.j(this.f19128a);
            }
        });
    }

    private void H() {
        Q(new String[]{"collection_parents"}, new Runnable() { // from class: com.google.firebase.firestore.local.u2
            @Override // java.lang.Runnable
            public final void run() {
                this.f19375a.f19237a.execSQL("CREATE TABLE collection_parents (collection_id TEXT, parent TEXT, PRIMARY KEY(collection_id, parent))");
            }
        });
        final m0.a aVar = new m0.a();
        final SQLiteStatement sQLiteStatementCompileStatement = this.f19237a.compileStatement("INSERT OR REPLACE INTO collection_parents (collection_id, parent) VALUES (?, ?)");
        final vv.k kVar = new vv.k() { // from class: com.google.firebase.firestore.local.e3
            @Override // vv.k
            public final void accept(Object obj) {
                n3.h(aVar, sQLiteStatementCompileStatement, (pv.t) obj);
            }
        };
        new o2.d(this.f19237a, "SELECT path FROM remote_documents").e(new vv.k() { // from class: com.google.firebase.firestore.local.f3
            @Override // vv.k
            public final void accept(Object obj) {
                kVar.accept(f.b(((Cursor) obj).getString(0)).r());
            }
        });
        new o2.d(this.f19237a, "SELECT path FROM document_mutations").e(new vv.k() { // from class: com.google.firebase.firestore.local.g3
            @Override // vv.k
            public final void accept(Object obj) {
                kVar.accept(f.b(((Cursor) obj).getString(0)).r());
            }
        });
    }

    private void I() {
        new o2.d(this.f19237a, "SELECT target_id, target_proto FROM targets").e(new vv.k() { // from class: com.google.firebase.firestore.local.j3
            @Override // vv.k
            public final void accept(Object obj) {
                n3.s(this.f19205a, (Cursor) obj);
            }
        });
    }

    private void J() {
        if (X("targets")) {
            this.f19237a.execSQL("DROP TABLE targets");
        }
        if (X("target_globals")) {
            this.f19237a.execSQL("DROP TABLE target_globals");
        }
        if (X("target_documents")) {
            this.f19237a.execSQL("DROP TABLE target_documents");
        }
    }

    private void K() {
        final boolean[] zArr;
        o2.d dVarB = new o2.d(this.f19237a, "SELECT path FROM remote_documents WHERE path_length IS NULL LIMIT ?").b(100);
        final SQLiteStatement sQLiteStatementCompileStatement = this.f19237a.compileStatement("UPDATE remote_documents SET path_length = ? WHERE path = ?");
        do {
            zArr = new boolean[]{false};
            dVarB.e(new vv.k() { // from class: com.google.firebase.firestore.local.m3
                @Override // vv.k
                public final void accept(Object obj) {
                    n3.m(zArr, sQLiteStatementCompileStatement, (Cursor) obj);
                }
            });
        } while (zArr[0]);
    }

    private void L() {
        this.f19237a.execSQL("UPDATE remote_documents SET read_time_seconds = 0, read_time_nanos = 0 WHERE read_time_seconds IS NULL");
    }

    private void M() {
        final boolean[] zArr;
        Long l11 = (Long) new o2.d(this.f19237a, "SELECT highest_listen_sequence_number FROM target_globals LIMIT 1").d(new vv.p() { // from class: com.google.firebase.firestore.local.z2
            @Override // vv.p
            public final Object apply(Object obj) {
                return Long.valueOf(((Cursor) obj).getLong(0));
            }
        });
        vv.b.c(l11 != null, "Missing highest sequence number", new Object[0]);
        final long jLongValue = l11.longValue();
        final SQLiteStatement sQLiteStatementCompileStatement = this.f19237a.compileStatement("INSERT INTO target_documents (target_id, path, sequence_number) VALUES (0, ?, ?)");
        o2.d dVarB = new o2.d(this.f19237a, "SELECT RD.path FROM remote_documents AS RD WHERE NOT EXISTS (SELECT TD.path FROM target_documents AS TD WHERE RD.path = TD.path AND TD.target_id = 0) LIMIT ?").b(100);
        do {
            zArr = new boolean[]{false};
            dVarB.e(new vv.k() { // from class: com.google.firebase.firestore.local.a3
                @Override // vv.k
                public final void accept(Object obj) {
                    n3.l(zArr, sQLiteStatementCompileStatement, jLongValue, (Cursor) obj);
                }
            });
        } while (zArr[0]);
    }

    private void N() {
        if (DatabaseUtils.queryNumEntries(this.f19237a, "target_globals") == 1) {
            return;
        }
        this.f19237a.execSQL("INSERT INTO target_globals (highest_target_id, highest_listen_sequence_number, last_remote_snapshot_version_seconds, last_remote_snapshot_version_nanos) VALUES (?, ?, ?, ?)", new String[]{com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2, com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2, com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2, com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2});
    }

    private boolean P() {
        boolean zW = W("remote_documents", "read_time_seconds");
        boolean zW2 = W("remote_documents", "read_time_nanos");
        vv.b.c(zW == zW2, "Table contained just one of read_time_seconds or read_time_nanos", new Object[0]);
        return zW && zW2;
    }

    private void Q(String[] strArr, Runnable runnable) {
        String str = "[" + TextUtils.join(", ", strArr) + "]";
        boolean z11 = false;
        for (int i11 = 0; i11 < strArr.length; i11++) {
            String str2 = strArr[i11];
            boolean zX = X(str2);
            if (i11 == 0) {
                z11 = zX;
            } else if (zX != z11) {
                String str3 = "Expected all of " + str + " to either exist or not, but ";
                throw new IllegalStateException(z11 ? str3 + strArr[0] + " exists and " + str2 + " does not" : str3 + strArr[0] + " does not exist and " + str2 + " does");
            }
        }
        if (!z11) {
            runnable.run();
            return;
        }
        vv.r.a("SQLiteSchema", "Skipping migration because all of " + str + " already exist", new Object[0]);
    }

    private void R() {
        new o2.d(this.f19237a, "SELECT uid, last_acknowledged_batch_id FROM mutation_queues").e(new vv.k() { // from class: com.google.firebase.firestore.local.w2
            @Override // vv.k
            public final void accept(Object obj) {
                n3.i(this.f19390a, (Cursor) obj);
            }
        });
    }

    private void S(String str, int i11) {
        SQLiteStatement sQLiteStatementCompileStatement = this.f19237a.compileStatement("DELETE FROM mutations WHERE uid = ? AND batch_id = ?");
        sQLiteStatementCompileStatement.bindString(1, str);
        sQLiteStatementCompileStatement.bindLong(2, i11);
        vv.b.c(sQLiteStatementCompileStatement.executeUpdateDelete() != 0, "Mutation batch (%s, %d) did not exist", str, Integer.valueOf(i11));
        this.f19237a.execSQL("DELETE FROM document_mutations WHERE uid = ? AND batch_id = ?", new Object[]{str, Integer.valueOf(i11)});
    }

    private void T() {
        new o2.d(this.f19237a, "SELECT target_id, target_proto FROM targets").e(new vv.k() { // from class: com.google.firebase.firestore.local.l3
            @Override // vv.k
            public final void accept(Object obj) {
                n3.g(this.f19228a, (Cursor) obj);
            }
        });
    }

    private boolean W(String str, String str2) {
        return O(str).indexOf(str2) != -1;
    }

    private boolean X(String str) {
        return !new o2.d(this.f19237a, "SELECT 1=1 FROM sqlite_master WHERE tbl_name = ?").b(str).f();
    }

    public static /* synthetic */ void d(n3 n3Var, String str, Cursor cursor) {
        n3Var.getClass();
        n3Var.S(str, cursor.getInt(0));
    }

    public static /* synthetic */ void f(n3 n3Var) {
        n3Var.f19237a.execSQL("CREATE TABLE bundles (bundle_id TEXT PRIMARY KEY, create_time_seconds INTEGER, create_time_nanos INTEGER, schema_version INTEGER, total_documents INTEGER, total_bytes INTEGER)");
        n3Var.f19237a.execSQL("CREATE TABLE named_queries (name TEXT PRIMARY KEY, read_time_seconds INTEGER, read_time_nanos INTEGER, bundled_query_proto BLOB)");
    }

    public static /* synthetic */ void g(n3 n3Var, Cursor cursor) {
        n3Var.getClass();
        int i11 = cursor.getInt(0);
        try {
            n3Var.f19237a.execSQL("UPDATE targets SET canonical_id  = ? WHERE target_id = ?", new Object[]{n3Var.f19238b.g(tv.c.u0(cursor.getBlob(1))).g().a(), Integer.valueOf(i11)});
        } catch (InvalidProtocolBufferException unused) {
            throw vv.b.a("Failed to decode Query data for target %s", Integer.valueOf(i11));
        }
    }

    public static /* synthetic */ void h(m0.a aVar, SQLiteStatement sQLiteStatement, pv.t tVar) {
        if (aVar.a(tVar)) {
            String strL = tVar.l();
            pv.t tVarR = tVar.r();
            sQLiteStatement.clearBindings();
            sQLiteStatement.bindString(1, strL);
            sQLiteStatement.bindString(2, f.c(tVarR));
            sQLiteStatement.execute();
        }
    }

    public static /* synthetic */ void i(final n3 n3Var, Cursor cursor) {
        n3Var.getClass();
        final String string = cursor.getString(0);
        new o2.d(n3Var.f19237a, "SELECT batch_id FROM mutations WHERE uid = ? AND batch_id <= ?").b(string, Long.valueOf(cursor.getLong(1))).e(new vv.k() { // from class: com.google.firebase.firestore.local.d3
            @Override // vv.k
            public final void accept(Object obj) {
                n3.d(this.f19133a, string, (Cursor) obj);
            }
        });
    }

    public static /* synthetic */ void j(n3 n3Var) {
        n3Var.f19237a.execSQL("CREATE TABLE targets (target_id INTEGER PRIMARY KEY, canonical_id TEXT, snapshot_version_seconds INTEGER, snapshot_version_nanos INTEGER, resume_token BLOB, last_listen_sequence_number INTEGER,target_proto BLOB)");
        n3Var.f19237a.execSQL("CREATE INDEX query_targets ON targets (canonical_id, target_id)");
        n3Var.f19237a.execSQL("CREATE TABLE target_globals (highest_target_id INTEGER, highest_listen_sequence_number INTEGER, last_remote_snapshot_version_seconds INTEGER, last_remote_snapshot_version_nanos INTEGER)");
        n3Var.f19237a.execSQL("CREATE TABLE target_documents (target_id INTEGER, path TEXT, PRIMARY KEY (target_id, path))");
        n3Var.f19237a.execSQL("CREATE INDEX document_targets ON target_documents (path, target_id)");
    }

    public static /* synthetic */ void k(n3 n3Var) {
        n3Var.f19237a.execSQL("CREATE TABLE document_overlays (uid TEXT, collection_path TEXT, document_id TEXT, collection_group TEXT, largest_batch_id INTEGER, overlay_mutation BLOB, PRIMARY KEY (uid, collection_path, document_id))");
        n3Var.f19237a.execSQL("CREATE INDEX batch_id_overlay ON document_overlays (uid, largest_batch_id)");
        n3Var.f19237a.execSQL("CREATE INDEX collection_group_overlay ON document_overlays (uid, collection_group)");
    }

    public static /* synthetic */ void l(boolean[] zArr, SQLiteStatement sQLiteStatement, long j11, Cursor cursor) {
        zArr[0] = true;
        sQLiteStatement.clearBindings();
        sQLiteStatement.bindString(1, cursor.getString(0));
        sQLiteStatement.bindLong(2, j11);
        vv.b.c(sQLiteStatement.executeInsert() != -1, "Failed to insert a sentinel row", new Object[0]);
    }

    public static /* synthetic */ void m(boolean[] zArr, SQLiteStatement sQLiteStatement, Cursor cursor) {
        zArr[0] = true;
        String string = cursor.getString(0);
        pv.t tVarB = f.b(string);
        sQLiteStatement.clearBindings();
        sQLiteStatement.bindLong(1, tVarB.p());
        sQLiteStatement.bindString(2, string);
        vv.b.c(sQLiteStatement.executeUpdateDelete() != -1, "Failed to update document path", new Object[0]);
    }

    public static /* synthetic */ void n(n3 n3Var) {
        n3Var.f19237a.execSQL("CREATE TABLE mutation_queues (uid TEXT PRIMARY KEY, last_acknowledged_batch_id INTEGER, last_stream_token BLOB)");
        n3Var.f19237a.execSQL("CREATE TABLE mutations (uid TEXT, batch_id INTEGER, mutations BLOB, PRIMARY KEY (uid, batch_id))");
        n3Var.f19237a.execSQL("CREATE TABLE document_mutations (uid TEXT, path TEXT, batch_id INTEGER, PRIMARY KEY (uid, path, batch_id))");
    }

    public static /* synthetic */ void q(n3 n3Var) {
        n3Var.f19237a.execSQL("CREATE TABLE index_configuration (index_id INTEGER, collection_group TEXT, index_proto BLOB, PRIMARY KEY (index_id))");
        n3Var.f19237a.execSQL("CREATE TABLE index_state (index_id INTEGER, uid TEXT, sequence_number INTEGER, read_time_seconds INTEGER, read_time_nanos INTEGER, document_key TEXT, largest_batch_id INTEGER, PRIMARY KEY (index_id, uid))");
        n3Var.f19237a.execSQL("CREATE TABLE index_entries (index_id INTEGER, uid TEXT, array_value BLOB, directional_value BLOB, document_key TEXT, PRIMARY KEY (index_id, uid, array_value, directional_value, document_key))");
        n3Var.f19237a.execSQL("CREATE INDEX read_time ON remote_documents(read_time_seconds, read_time_nanos)");
    }

    public static /* synthetic */ void s(n3 n3Var, Cursor cursor) {
        n3Var.getClass();
        int i11 = cursor.getInt(0);
        try {
            n3Var.f19237a.execSQL("UPDATE targets SET target_proto = ? WHERE target_id = ?", new Object[]{tv.c.u0(cursor.getBlob(1)).toBuilder().B().build().toByteArray(), Integer.valueOf(i11)});
        } catch (InvalidProtocolBufferException unused) {
            throw vv.b.a("Failed to decode Query data for target %s", Integer.valueOf(i11));
        }
    }

    private void t() {
        if (W("remote_documents", "document_type")) {
            return;
        }
        this.f19237a.execSQL("ALTER TABLE remote_documents ADD COLUMN document_type INTEGER");
    }

    private void u() {
        if (W("remote_documents", "path_length")) {
            return;
        }
        this.f19237a.execSQL("ALTER TABLE remote_documents ADD COLUMN path_length INTEGER");
    }

    private void v(String str) {
        this.f19237a.execSQL("INSERT OR IGNORE INTO data_migrations (migration_name) VALUES (?)", new String[]{str});
    }

    private void w() {
        this.f19237a.execSQL("ALTER TABLE remote_documents ADD COLUMN read_time_seconds INTEGER");
        this.f19237a.execSQL("ALTER TABLE remote_documents ADD COLUMN read_time_nanos INTEGER");
    }

    private void x() {
        if (W("target_documents", "sequence_number")) {
            return;
        }
        this.f19237a.execSQL("ALTER TABLE target_documents ADD COLUMN sequence_number INTEGER");
    }

    private void y() {
        if (!W("target_globals", "target_count")) {
            this.f19237a.execSQL("ALTER TABLE target_globals ADD COLUMN target_count INTEGER");
        }
        long jQueryNumEntries = DatabaseUtils.queryNumEntries(this.f19237a, "targets");
        ContentValues contentValues = new ContentValues();
        contentValues.put("target_count", Long.valueOf(jQueryNumEntries));
        this.f19237a.update("target_globals", contentValues, null, null);
    }

    private void z() {
        Q(new String[]{"bundles", "named_queries"}, new Runnable() { // from class: com.google.firebase.firestore.local.v2
            @Override // java.lang.Runnable
            public final void run() {
                n3.f(this.f19386a);
            }
        });
    }

    List<String> O(String str) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = this.f19237a.rawQuery("PRAGMA table_info(" + str + ")", null);
            int columnIndex = cursorRawQuery.getColumnIndex("name");
            while (cursorRawQuery.moveToNext()) {
                arrayList.add(cursorRawQuery.getString(columnIndex));
            }
            cursorRawQuery.close();
            return arrayList;
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th2;
        }
    }

    void U(int i11) {
        V(i11, 18);
    }

    void V(int i11, int i12) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i11 < 1 && i12 >= 1) {
            E();
            G();
            F();
        }
        if (i11 < 3 && i12 >= 3 && i11 != 0) {
            J();
            G();
        }
        if (i11 < 4 && i12 >= 4) {
            N();
            y();
        }
        if (i11 < 5 && i12 >= 5) {
            x();
        }
        if (i11 < 6 && i12 >= 6) {
            R();
        }
        if (i11 < 7 && i12 >= 7) {
            M();
        }
        if (i11 < 8 && i12 >= 8) {
            H();
        }
        if (i11 < 9 && i12 >= 9) {
            if (P()) {
                I();
            } else {
                w();
            }
        }
        if (i11 == 9 && i12 >= 10) {
            I();
        }
        if (i11 < 11 && i12 >= 11) {
            T();
        }
        if (i11 < 12 && i12 >= 12) {
            z();
        }
        if (i11 < 13 && i12 >= 13) {
            u();
            K();
        }
        if (i11 < 14 && i12 >= 14) {
            D();
            A();
            v(y0.f19405b);
        }
        if (i11 < 15 && i12 >= 15) {
            L();
        }
        if (i11 < 16 && i12 >= 16) {
            B();
        }
        if (i11 < 17 && i12 >= 17) {
            C();
        }
        if (i11 < 18 && i12 >= 18) {
            t();
        }
        vv.r.a("SQLiteSchema", "Migration from version %s to %s took %s milliseconds", Integer.valueOf(i11), Integer.valueOf(i12), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }
}
