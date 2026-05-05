package gb;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import com.adyen.threeds2.R;
import db.AnalyticsOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: AnalyticsSqLiteHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0012\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001d\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lgb/b;", "Landroid/database/sqlite/SQLiteOpenHelper;", "Landroid/content/Context;", "context", "Ldb/b;", "options", "<init>", "(Landroid/content/Context;Ldb/b;)V", "Ll30/j0;", "e", "()V", "Landroid/database/sqlite/SQLiteDatabase;", "sqLiteDatabase", "onCreate", "(Landroid/database/sqlite/SQLiteDatabase;)V", "", "oldVersion", "newVersion", "onUpgrade", "(Landroid/database/sqlite/SQLiteDatabase;II)V", "a", "Landroid/database/sqlite/SQLiteDatabase;", "_database", "", "g", "()Z", "isDatabaseOpened", "f", "()Landroid/database/sqlite/SQLiteDatabase;", "database", "b", "analytics-core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private SQLiteDatabase _database;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, AnalyticsOptions options) {
        super(context, options.getDatabaseName(), (SQLiteDatabase.CursorFactory) null, 1);
        s.i(context, "context");
        s.i(options, "options");
        e();
    }

    private final void e() {
        if (g()) {
            return;
        }
        this._database = getWritableDatabase();
        Log.d("AnalyticsSQLiteHelper", "database opened.");
    }

    private final boolean g() {
        SQLiteDatabase sQLiteDatabase = this._database;
        return sQLiteDatabase != null && sQLiteDatabase.isOpen();
    }

    public final synchronized SQLiteDatabase f() {
        SQLiteDatabase sQLiteDatabase;
        e();
        sQLiteDatabase = this._database;
        s.f(sQLiteDatabase);
        return sQLiteDatabase;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        s.i(sqLiteDatabase, "sqLiteDatabase");
        sqLiteDatabase.execSQL("CREATE TABLE 'entries' ('id' INTEGER NOT NULL,'type' TEXT,'content' TEXT,'state' INTEGER,'meta_data' TEXT,'process_id' TEXT,'version' TEXT, PRIMARY KEY ('id'));");
        sqLiteDatabase.execSQL("CREATE INDEX 'state_index' ON entries ('state');");
        sqLiteDatabase.execSQL("CREATE INDEX 'type_index' ON entries ('type');");
        sqLiteDatabase.execSQL("CREATE INDEX 'process_id_index' ON entries ('process_id');");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int oldVersion, int newVersion) {
        s.i(sqLiteDatabase, "sqLiteDatabase");
    }
}
