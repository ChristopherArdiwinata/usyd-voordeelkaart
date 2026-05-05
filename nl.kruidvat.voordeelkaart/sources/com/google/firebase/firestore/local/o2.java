package com.google.firebase.firestore.local;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteProgram;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import android.database.sqlite.SQLiteTransactionListener;
import com.google.firebase.firestore.local.g0;
import com.google.firebase.firestore.local.o2;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: SQLitePersistence.java */
/* JADX INFO: loaded from: classes4.dex */
public final class o2 extends y0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f19252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p f19253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final r3 f19254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f1 f19255f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final t2 f19256g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final x1 f19257h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final SQLiteTransactionListener f19258i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private SQLiteDatabase f19259j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f19260k;

    /* JADX INFO: compiled from: SQLitePersistence.java */
    static class c extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p f19268a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f19269b;

        /* synthetic */ c(Context context, p pVar, String str, a aVar) {
            this(context, pVar, str);
        }

        private void e(SQLiteDatabase sQLiteDatabase) {
            if (this.f19269b) {
                return;
            }
            onConfigure(sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase sQLiteDatabase) {
            this.f19269b = true;
            sQLiteDatabase.rawQuery("PRAGMA locking_mode = EXCLUSIVE", new String[0]).close();
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            e(sQLiteDatabase);
            new n3(sQLiteDatabase, this.f19268a).U(0);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
            e(sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            e(sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
            e(sQLiteDatabase);
            new n3(sQLiteDatabase, this.f19268a).U(i11);
        }

        private c(Context context, p pVar, String str) {
            this(context, pVar, str, 18);
        }

        c(Context context, p pVar, String str, int i11) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, i11);
            this.f19268a = pVar;
        }
    }

    /* JADX INFO: compiled from: SQLitePersistence.java */
    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SQLiteDatabase f19270a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f19271b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private SQLiteDatabase.CursorFactory f19272c;

        d(SQLiteDatabase sQLiteDatabase, String str) {
            this.f19270a = sQLiteDatabase;
            this.f19271b = str;
        }

        public static /* synthetic */ Cursor a(Object[] objArr, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            o2.r(sQLiteQuery, objArr);
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }

        private Cursor g() {
            SQLiteDatabase.CursorFactory cursorFactory = this.f19272c;
            return cursorFactory != null ? this.f19270a.rawQueryWithFactory(cursorFactory, this.f19271b, null, null) : this.f19270a.rawQuery(this.f19271b, null);
        }

        d b(final Object... objArr) {
            this.f19272c = new SQLiteDatabase.CursorFactory() { // from class: com.google.firebase.firestore.local.p2
                @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
                public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                    return o2.d.a(objArr, sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
                }
            };
            return this;
        }

        int c(vv.k<Cursor> kVar) {
            Cursor cursorG = g();
            try {
                if (!cursorG.moveToFirst()) {
                    cursorG.close();
                    return 0;
                }
                kVar.accept(cursorG);
                cursorG.close();
                return 1;
            } catch (Throwable th2) {
                if (cursorG != null) {
                    try {
                        cursorG.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }

        <T> T d(vv.p<Cursor, T> pVar) {
            Cursor cursorG = g();
            try {
                if (!cursorG.moveToFirst()) {
                    cursorG.close();
                    return null;
                }
                T tApply = pVar.apply(cursorG);
                cursorG.close();
                return tApply;
            } catch (Throwable th2) {
                if (cursorG != null) {
                    try {
                        cursorG.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }

        int e(vv.k<Cursor> kVar) {
            Cursor cursorG = g();
            int i11 = 0;
            while (cursorG.moveToNext()) {
                try {
                    i11++;
                    kVar.accept(cursorG);
                } catch (Throwable th2) {
                    if (cursorG != null) {
                        try {
                            cursorG.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            }
            cursorG.close();
            return i11;
        }

        boolean f() {
            Cursor cursorG = g();
            try {
                boolean z11 = !cursorG.moveToFirst();
                cursorG.close();
                return z11;
            } catch (Throwable th2) {
                if (cursorG != null) {
                    try {
                        cursorG.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
    }

    public o2(Context context, String str, pv.f fVar, p pVar, g0.b bVar) {
        this(pVar, bVar, new c(context, pVar, s(str, fVar), (a) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void r(SQLiteProgram sQLiteProgram, Object[] objArr) {
        for (int i11 = 0; i11 < objArr.length; i11++) {
            Object obj = objArr[i11];
            if (obj == null) {
                sQLiteProgram.bindNull(i11 + 1);
            } else if (obj instanceof String) {
                sQLiteProgram.bindString(i11 + 1, (String) obj);
            } else if (obj instanceof Integer) {
                sQLiteProgram.bindLong(i11 + 1, ((Integer) obj).intValue());
            } else if (obj instanceof Long) {
                sQLiteProgram.bindLong(i11 + 1, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                sQLiteProgram.bindDouble(i11 + 1, ((Double) obj).doubleValue());
            } else {
                if (!(obj instanceof byte[])) {
                    throw vv.b.a("Unknown argument %s of type %s", obj, obj.getClass());
                }
                sQLiteProgram.bindBlob(i11 + 1, (byte[]) obj);
            }
        }
    }

    public static String s(String str, pv.f fVar) {
        try {
            return "firestore." + URLEncoder.encode(str, "utf-8") + "." + URLEncoder.encode(fVar.d(), "utf-8") + "." + URLEncoder.encode(fVar.c(), "utf-8");
        } catch (UnsupportedEncodingException e11) {
            throw new AssertionError(e11);
        }
    }

    private long w() {
        return ((Long) B("PRAGMA page_count").d(new vv.p() { // from class: com.google.firebase.firestore.local.m2
            @Override // vv.p
            public final Object apply(Object obj) {
                return Long.valueOf(((Cursor) obj).getLong(0));
            }
        })).longValue();
    }

    private long x() {
        return ((Long) B("PRAGMA page_size").d(new vv.p() { // from class: com.google.firebase.firestore.local.n2
            @Override // vv.p
            public final Object apply(Object obj) {
                return Long.valueOf(((Cursor) obj).getLong(0));
            }
        })).longValue();
    }

    SQLiteStatement A(String str) {
        return this.f19259j.compileStatement(str);
    }

    d B(String str) {
        return new d(this.f19259j, str);
    }

    @Override // com.google.firebase.firestore.local.y0
    com.google.firebase.firestore.local.a a() {
        return this.f19255f;
    }

    @Override // com.google.firebase.firestore.local.y0
    com.google.firebase.firestore.local.b b(lv.j jVar) {
        return new k1(this, this.f19253d, jVar);
    }

    @Override // com.google.firebase.firestore.local.y0
    g c() {
        return new l1(this);
    }

    @Override // com.google.firebase.firestore.local.y0
    m d(lv.j jVar) {
        return new t1(this, this.f19253d, jVar);
    }

    @Override // com.google.firebase.firestore.local.y0
    v0 e(lv.j jVar, m mVar) {
        return new h2(this, this.f19253d, jVar, mVar);
    }

    @Override // com.google.firebase.firestore.local.y0
    w0 f() {
        return new l2(this);
    }

    @Override // com.google.firebase.firestore.local.y0
    e1 h() {
        return this.f19256g;
    }

    @Override // com.google.firebase.firestore.local.y0
    public boolean j() {
        return this.f19260k;
    }

    @Override // com.google.firebase.firestore.local.y0
    <T> T k(String str, vv.t<T> tVar) {
        vv.r.a(y0.f19404a, "Starting transaction: %s", str);
        this.f19259j.beginTransactionWithListener(this.f19258i);
        try {
            T t11 = tVar.get();
            this.f19259j.setTransactionSuccessful();
            return t11;
        } finally {
            this.f19259j.endTransaction();
        }
    }

    @Override // com.google.firebase.firestore.local.y0
    void l(String str, Runnable runnable) {
        vv.r.a(y0.f19404a, "Starting transaction: %s", str);
        this.f19259j.beginTransactionWithListener(this.f19258i);
        try {
            runnable.run();
            this.f19259j.setTransactionSuccessful();
        } finally {
            this.f19259j.endTransaction();
        }
    }

    @Override // com.google.firebase.firestore.local.y0
    public void m() {
        vv.b.c(!this.f19260k, "SQLitePersistence double-started!", new Object[0]);
        this.f19260k = true;
        try {
            this.f19259j = this.f19252c.getWritableDatabase();
            this.f19254e.r();
            this.f19257h.w(this.f19254e.l());
        } catch (SQLiteDatabaseLockedException e11) {
            throw new RuntimeException("Failed to gain exclusive lock to the Cloud Firestore client's offline persistence. This generally means you are using Cloud Firestore from multiple processes in your app. Keep in mind that multi-process Android apps execute the code in your Application class in all processes, so you may need to avoid initializing Cloud Firestore in your Application class. If you are intentionally using Cloud Firestore from multiple processes, you can only enable offline persistence (that is, call setPersistenceEnabled(true)) in one of them.", e11);
        }
    }

    int t(SQLiteStatement sQLiteStatement, Object... objArr) {
        sQLiteStatement.clearBindings();
        r(sQLiteStatement, objArr);
        return sQLiteStatement.executeUpdateDelete();
    }

    void u(String str, Object... objArr) {
        this.f19259j.execSQL(str, objArr);
    }

    long v() {
        return w() * x();
    }

    @Override // com.google.firebase.firestore.local.y0
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public x1 g() {
        return this.f19257h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.firestore.local.y0
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public r3 i() {
        return this.f19254e;
    }

    public o2(p pVar, g0.b bVar, c cVar) {
        this.f19258i = new a();
        this.f19252c = cVar;
        this.f19253d = pVar;
        this.f19254e = new r3(this, pVar);
        this.f19255f = new f1(this, pVar);
        this.f19256g = new t2(this, pVar);
        this.f19257h = new x1(this, bVar);
    }

    /* JADX INFO: compiled from: SQLitePersistence.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o2 f19262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f19263b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f19264c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<Object> f19265d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f19266e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Iterator<Object> f19267f;

        b(o2 o2Var, String str, List<Object> list, String str2) {
            this.f19266e = 0;
            this.f19262a = o2Var;
            this.f19263b = str;
            this.f19265d = Collections.EMPTY_LIST;
            this.f19264c = str2;
            this.f19267f = list.iterator();
        }

        private Object[] b() {
            ArrayList arrayList = new ArrayList(this.f19265d);
            for (int i11 = 0; this.f19267f.hasNext() && i11 < 900 - this.f19265d.size(); i11++) {
                arrayList.add(this.f19267f.next());
            }
            return arrayList.toArray();
        }

        void a() {
            this.f19266e++;
            Object[] objArrB = b();
            this.f19262a.u(this.f19263b + ((Object) vv.a0.o("?", objArrB.length, ", ")) + this.f19264c, objArrB);
        }

        int c() {
            return this.f19266e;
        }

        boolean d() {
            return this.f19267f.hasNext();
        }

        d e() {
            this.f19266e++;
            Object[] objArrB = b();
            return this.f19262a.B(this.f19263b + ((Object) vv.a0.o("?", objArrB.length, ", ")) + this.f19264c).b(objArrB);
        }

        b(o2 o2Var, String str, List<Object> list, List<Object> list2, String str2) {
            this.f19266e = 0;
            this.f19262a = o2Var;
            this.f19263b = str;
            this.f19265d = list;
            this.f19264c = str2;
            this.f19267f = list2.iterator();
        }
    }

    /* JADX INFO: compiled from: SQLitePersistence.java */
    class a implements SQLiteTransactionListener {
        a() {
        }

        @Override // android.database.sqlite.SQLiteTransactionListener
        public void onBegin() {
            o2.this.f19257h.l();
        }

        @Override // android.database.sqlite.SQLiteTransactionListener
        public void onCommit() {
            o2.this.f19257h.k();
        }

        @Override // android.database.sqlite.SQLiteTransactionListener
        public void onRollback() {
        }
    }
}
