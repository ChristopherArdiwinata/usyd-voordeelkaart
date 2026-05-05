package gb;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d;
import db.AnalyticsOptions;
import fb.AnalyticEntry;
import fb.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;

/* JADX INFO: compiled from: AnalyticsSQLiteDataSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0011\u0018\u0000 -2\u00020\u0001:\u0001\u0017B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0017\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ=\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001dH\u0016¢\u0006\u0004\b!\u0010\"J%\u0010$\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010#\u001a\u00020\u001dH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0016H\u0016¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010*R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"Lgb/a;", "Lfb/b;", "Lgb/b;", "sqLiteHelper", "Ldb/b;", "options", "Lub/b;", "cashAppLogger", "Ldb/a;", "analyticsLogger", "<init>", "(Lgb/b;Ldb/b;Lub/b;Ldb/a;)V", "", "type", "content", "metaData", "", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)J", "", "Lfb/a;", "entries", "Ll30/j0;", "a", "(Ljava/util/List;)V", "processId", "entryType", "h", "(Ljava/lang/String;Ljava/lang/String;)V", "", "state", "offset", "limit", "c", "(Ljava/lang/String;Ljava/lang/String;III)Ljava/util/List;", "status", "j", "(Ljava/util/List;I)V", "i", "()V", "b", "Lgb/b;", "Lub/b;", "d", "Ldb/a;", "e", "analytics-core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends fb.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final b sqLiteHelper;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ub.b cashAppLogger;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final db.a analyticsLogger;

    public /* synthetic */ a(b bVar, AnalyticsOptions analyticsOptions, ub.b bVar2, db.a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, analyticsOptions, bVar2, (i11 & 8) != 0 ? new db.a(analyticsOptions, bVar2) : aVar);
    }

    @Override // fb.b
    public synchronized void a(List<AnalyticEntry> entries) {
        s.i(entries, "entries");
        SQLiteDatabase sQLiteDatabaseF = this.sqLiteHelper.f();
        try {
            sQLiteDatabaseF.delete("entries", "id IN (" + c.a(entries) + ")", null);
        } catch (Exception e11) {
            this.analyticsLogger.a("AnalyticsSQLiteDataSource", "Unable to delete entries", e11);
        }
    }

    @Override // fb.b
    public synchronized List<AnalyticEntry> c(String processId, String entryType, int state, int offset, int limit) {
        ArrayList arrayList;
        String strValueOf;
        try {
            s.i(processId, "processId");
            s.i(entryType, "entryType");
            arrayList = new ArrayList();
            SQLiteDatabase sQLiteDatabaseF = this.sqLiteHelper.f();
            String[] strArr = {String.valueOf(state), processId, entryType};
            if (offset > 0) {
                strValueOf = offset + "," + limit;
            } else {
                strValueOf = String.valueOf(limit);
            }
            Cursor cursor = sQLiteDatabaseF.query(true, "entries", null, "state=? AND process_id=? AND type=?", strArr, null, null, "id ASC", strValueOf);
            try {
                cursor.moveToFirst();
                while (!cursor.isAfterLast()) {
                    AnalyticEntry.Companion companion = AnalyticEntry.INSTANCE;
                    s.h(cursor, "cursor");
                    arrayList.add(companion.a(cursor));
                    cursor.moveToNext();
                }
                j0 j0Var = j0.f45804a;
                v30.b.a(cursor, null);
            } finally {
            }
        } catch (Exception e11) {
            this.analyticsLogger.a("AnalyticsSQLiteDataSource", "Unable to get entries with process id " + processId + ", entryType " + entryType + " and " + state + " state", e11);
        } finally {
        }
        return arrayList;
    }

    @Override // fb.b
    public synchronized long g(String type, String content, String metaData) {
        long jInsert;
        try {
            s.i(type, "type");
            s.i(content, "content");
            jInsert = -1;
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("type", type);
                contentValues.put("content", content);
                contentValues.put("state", (Integer) 0);
                if (metaData != null) {
                    contentValues.put("meta_data", metaData);
                }
                contentValues.put("version", String.valueOf(getOptions().getApplicationVersionCode()));
                jInsert = this.sqLiteHelper.f().insert("entries", null, contentValues);
                if (jInsert < 0) {
                    db.a.b(this.analyticsLogger, "AnalyticsSQLiteDataSource", "Unable to insert record into the entries, values: " + content, null, 4, null);
                }
            } catch (Exception e11) {
                this.analyticsLogger.a("AnalyticsSQLiteDataSource", "Exception when trying to insert record into the entries, values: " + content, e11);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return jInsert;
    }

    @Override // fb.b
    public synchronized void h(String processId, String entryType) {
        s.i(processId, "processId");
        s.i(entryType, "entryType");
        try {
            Cursor cursorQuery = this.sqLiteHelper.f().query(true, "entries", new String[]{"id"}, "(state=? OR state=? OR (state=? AND process_id IS NULL)) AND type=?", new String[]{d.R2, "3", "1", entryType}, null, null, "id ASC", String.valueOf(getOptions().getMaxEntryCountPerProcess()));
            if (cursorQuery != null) {
                try {
                    SQLiteStatement sQLiteStatementCompileStatement = this.sqLiteHelper.f().compileStatement("UPDATE entries SET state=1, process_id='" + processId + "' WHERE id=?;");
                    cursorQuery.moveToFirst();
                    while (!cursorQuery.isAfterLast()) {
                        sQLiteStatementCompileStatement.bindLong(1, cursorQuery.getLong(0));
                        sQLiteStatementCompileStatement.execute();
                        cursorQuery.moveToNext();
                    }
                    j0 j0Var = j0.f45804a;
                    v30.b.a(cursorQuery, null);
                } finally {
                }
            }
        } catch (Exception e11) {
            this.analyticsLogger.a("AnalyticsSQLiteDataSource", "Unable to mark entries for delivery", e11);
        }
    }

    @Override // fb.b
    public synchronized void i() {
        try {
            this.sqLiteHelper.f().execSQL("UPDATE entries SET state=0, process_id=NULL;");
        } catch (Exception e11) {
            this.analyticsLogger.a("AnalyticsSQLiteDataSource", "Unable to reset entries", e11);
        }
    }

    @Override // fb.b
    public synchronized void j(List<AnalyticEntry> entries, int status) {
        s.i(entries, "entries");
        SQLiteDatabase sQLiteDatabaseF = this.sqLiteHelper.f();
        try {
            sQLiteDatabaseF.execSQL("UPDATE entries SET state=" + status + " WHERE id IN (" + c.a(entries) + ");");
        } catch (Exception e11) {
            this.analyticsLogger.a("AnalyticsSQLiteDataSource", "Unable to update statuses", e11);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b sqLiteHelper, AnalyticsOptions options, ub.b cashAppLogger, db.a analyticsLogger) {
        super(options);
        s.i(sqLiteHelper, "sqLiteHelper");
        s.i(options, "options");
        s.i(cashAppLogger, "cashAppLogger");
        s.i(analyticsLogger, "analyticsLogger");
        this.sqLiteHelper = sqLiteHelper;
        this.cashAppLogger = cashAppLogger;
        this.analyticsLogger = analyticsLogger;
    }
}
