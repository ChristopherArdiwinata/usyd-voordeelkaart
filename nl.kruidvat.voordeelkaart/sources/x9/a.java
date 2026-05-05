package x9;

import com.adyen.threeds2.R;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: SupportSQLiteConnection.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lx9/a;", "Lfa/b;", "Lga/c;", "db", "<init>", "(Lga/c;)V", "", "sql", "Lx9/e;", "f", "(Ljava/lang/String;)Lx9/e;", "Ll30/j0;", "close", "()V", "a", "Lga/c;", "e", "()Lga/c;", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements fa.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ga.c db;

    public a(ga.c db2) {
        s.i(db2, "db");
        this.db = db2;
    }

    @Override // fa.b, java.lang.AutoCloseable
    public void close() throws IOException {
        this.db.close();
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final ga.c getDb() {
        return this.db;
    }

    @Override // fa.b
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public e P1(String sql) {
        s.i(sql, "sql");
        return e.INSTANCE.a(this.db, sql);
    }
}
