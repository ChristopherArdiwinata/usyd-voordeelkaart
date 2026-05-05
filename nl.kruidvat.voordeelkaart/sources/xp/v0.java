package xp;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: compiled from: SchemaManager.java */
/* JADX INFO: loaded from: classes4.dex */
final class v0 extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f87778c = "INSERT INTO global_log_event_state VALUES (" + System.currentTimeMillis() + ")";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static int f87779d = 7;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f87780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final a f87781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final a f87782g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final a f87783h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a f87784i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final a f87785j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final a f87786k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final List<a> f87787l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f87788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f87789b;

    /* JADX INFO: compiled from: SchemaManager.java */
    public interface a {
        void a(SQLiteDatabase sQLiteDatabase);
    }

    static {
        a aVar = new a() { // from class: xp.o0
            @Override // xp.v0.a
            public final void a(SQLiteDatabase sQLiteDatabase) {
                v0.e(sQLiteDatabase);
            }
        };
        f87780e = aVar;
        a aVar2 = new a() { // from class: xp.p0
            @Override // xp.v0.a
            public final void a(SQLiteDatabase sQLiteDatabase) {
                v0.u(sQLiteDatabase);
            }
        };
        f87781f = aVar2;
        a aVar3 = new a() { // from class: xp.q0
            @Override // xp.v0.a
            public final void a(SQLiteDatabase sQLiteDatabase) {
                sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN payload_encoding TEXT");
            }
        };
        f87782g = aVar3;
        a aVar4 = new a() { // from class: xp.r0
            @Override // xp.v0.a
            public final void a(SQLiteDatabase sQLiteDatabase) {
                v0.z(sQLiteDatabase);
            }
        };
        f87783h = aVar4;
        a aVar5 = new a() { // from class: xp.s0
            @Override // xp.v0.a
            public final void a(SQLiteDatabase sQLiteDatabase) {
                v0.k(sQLiteDatabase);
            }
        };
        f87784i = aVar5;
        a aVar6 = new a() { // from class: xp.t0
            @Override // xp.v0.a
            public final void a(SQLiteDatabase sQLiteDatabase) {
                sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN product_id INTEGER");
            }
        };
        f87785j = aVar6;
        a aVar7 = new a() { // from class: xp.u0
            @Override // xp.v0.a
            public final void a(SQLiteDatabase sQLiteDatabase) {
                v0.f(sQLiteDatabase);
            }
        };
        f87786k = aVar7;
        f87787l = Arrays.asList(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7);
    }

    @Inject
    v0(Context context, @Named("SQLITE_DB_NAME") String str, @Named("SCHEMA_VERSION") int i11) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i11);
        this.f87789b = false;
        this.f87788a = i11;
    }

    private void A(SQLiteDatabase sQLiteDatabase) {
        if (this.f87789b) {
            return;
        }
        onConfigure(sQLiteDatabase);
    }

    private void E(SQLiteDatabase sQLiteDatabase, int i11) {
        A(sQLiteDatabase);
        I(sQLiteDatabase, 0, i11);
    }

    private void I(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
        List<a> list = f87787l;
        if (i12 <= list.size()) {
            while (i11 < i12) {
                f87787l.get(i11).a(sQLiteDatabase);
                i11++;
            }
            return;
        }
        throw new IllegalArgumentException("Migration from " + i11 + " to " + i12 + " was requested, but cannot be performed. Only " + list.size() + " migrations are provided");
    }

    public static /* synthetic */ void e(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE events (_id INTEGER PRIMARY KEY, context_id INTEGER NOT NULL, transport_name TEXT NOT NULL, timestamp_ms INTEGER NOT NULL, uptime_ms INTEGER NOT NULL, payload BLOB NOT NULL, code INTEGER, num_attempts INTEGER NOT NULL,FOREIGN KEY (context_id) REFERENCES transport_contexts(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE event_metadata (_id INTEGER PRIMARY KEY, event_id INTEGER NOT NULL, name TEXT NOT NULL, value TEXT NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE transport_contexts (_id INTEGER PRIMARY KEY, backend_name TEXT NOT NULL, priority INTEGER NOT NULL, next_request_ms INTEGER NOT NULL)");
        sQLiteDatabase.execSQL("CREATE INDEX events_backend_id on events(context_id)");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority on transport_contexts(backend_name, priority)");
    }

    public static /* synthetic */ void f(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN pseudonymous_id TEXT");
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN experiment_ids_clear_blob BLOB");
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN experiment_ids_encrypted_blob BLOB");
    }

    public static /* synthetic */ void k(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        sQLiteDatabase.execSQL("CREATE TABLE log_event_dropped (log_source VARCHAR(45) NOT NULL,reason INTEGER NOT NULL,events_dropped_count BIGINT NOT NULL,PRIMARY KEY(log_source, reason))");
        sQLiteDatabase.execSQL("CREATE TABLE global_log_event_state (last_metrics_upload_ms BIGINT PRIMARY KEY)");
        sQLiteDatabase.execSQL(f87778c);
    }

    public static /* synthetic */ void u(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE transport_contexts ADD COLUMN extras BLOB");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority_extras on transport_contexts(backend_name, priority, extras)");
        sQLiteDatabase.execSQL("DROP INDEX contexts_backend_priority");
    }

    public static /* synthetic */ void z(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN inline BOOLEAN NOT NULL DEFAULT 1");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        sQLiteDatabase.execSQL("CREATE TABLE event_payloads (sequence_num INTEGER NOT NULL, event_id INTEGER NOT NULL, bytes BLOB NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE,PRIMARY KEY (sequence_num, event_id))");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.f87789b = true;
        sQLiteDatabase.rawQuery("PRAGMA busy_timeout=0;", new String[0]).close();
        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        E(sQLiteDatabase, this.f87788a);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
        sQLiteDatabase.execSQL("DROP TABLE events");
        sQLiteDatabase.execSQL("DROP TABLE event_metadata");
        sQLiteDatabase.execSQL("DROP TABLE transport_contexts");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        E(sQLiteDatabase, i12);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        A(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
        A(sQLiteDatabase);
        I(sQLiteDatabase, i11, i12);
    }
}
