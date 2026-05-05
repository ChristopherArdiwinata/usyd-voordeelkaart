package u9;

import com.adyen.threeds2.R;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import l30.j0;
import l30.u;
import u9.a;
import u9.t;
import u9.x;

/* JADX INFO: compiled from: RoomConnectionManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 92\u00020\u0001:\u0002*'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\bJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\bJ\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\bJ\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\bJ\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\bJ\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\bJ\u0017\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u001c\u0010\bJ'\u0010 \u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dH\u0004¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\"\u0010\bJ\u0013\u0010$\u001a\u00020\u001d*\u00020#H\u0004¢\u0006\u0004\b$\u0010%J\u0013\u0010&\u001a\u00020\u001d*\u00020#H\u0004¢\u0006\u0004\b&\u0010%R\u0016\u0010)\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\u0014\u0010/\u001a\u00020,8$X¤\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008$X¤\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u001a\u00108\u001a\b\u0012\u0004\u0012\u000205048$X¤\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006:"}, d2 = {"Lu9/a;", "", "<init>", "()V", "Lfa/b;", "connection", "Ll30/j0;", "i", "(Lfa/b;)V", "g", "j", "k", "h", "", "s", "(Lfa/b;)Z", "B", "l", "m", "f", "t", "u", "v", "w", "", "fileName", "A", "(Ljava/lang/String;)Ljava/lang/String;", "x", "", "oldVersion", "newVersion", "y", "(Lfa/b;II)V", "z", "Lu9/t$d;", "p", "(Lu9/t$d;)I", "q", "a", "Z", "isConfigured", "b", "isInitializing", "Lu9/c;", "o", "()Lu9/c;", "configuration", "Lu9/x;", "r", "()Lu9/x;", "openDelegate", "", "Lu9/t$b;", "n", "()Ljava/util/List;", "callbacks", "c", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean isConfigured;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean isInitializing;

    /* JADX INFO: compiled from: RoomConnectionManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0084\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\tR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lu9/a$b;", "Lfa/c;", "actual", "<init>", "(Lu9/a;Lfa/c;)V", "", "filename", "Lfa/b;", "c", "(Ljava/lang/String;)Lfa/b;", "fileName", "a", "Lfa/c;", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    protected final class b implements fa.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final fa.c actual;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f75391b;

        /* JADX INFO: renamed from: u9.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RoomConnectionManager.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C1130a implements z30.l {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f75392a;

            C1130a(String str) {
                this.f75392a = str;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Void invoke(Throwable error) {
                kotlin.jvm.internal.s.i(error, "error");
                throw new IllegalStateException("Unable to open database '" + this.f75392a + "'. Was a proper path / name used in Room's database builder?", error);
            }
        }

        public b(a aVar, fa.c actual) {
            kotlin.jvm.internal.s.i(actual, "actual");
            this.f75391b = aVar;
            this.actual = actual;
        }

        private final fa.b c(final String filename) {
            v9.b bVar = new v9.b(filename, (this.f75391b.isConfigured || this.f75391b.isInitializing || kotlin.jvm.internal.s.e(filename, ":memory:")) ? false : true);
            final a aVar = this.f75391b;
            return (fa.b) bVar.b(new z30.a() { // from class: u9.b
                @Override // z30.a
                public final Object invoke() {
                    return a.b.d(aVar, this, filename);
                }
            }, new C1130a(filename));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final fa.b d(a aVar, b bVar, String str) throws Exception {
            if (aVar.isInitializing) {
                throw new IllegalStateException("Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?");
            }
            fa.b bVarA = bVar.actual.a(str);
            if (aVar.isConfigured) {
                aVar.g(bVarA);
                return bVarA;
            }
            try {
                aVar.isInitializing = true;
                aVar.i(bVarA);
                return bVarA;
            } finally {
                aVar.isInitializing = false;
            }
        }

        @Override // fa.c
        public fa.b a(String fileName) {
            kotlin.jvm.internal.s.i(fileName, "fileName");
            return c(this.f75391b.A(fileName));
        }
    }

    /* JADX INFO: compiled from: RoomConnectionManager.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f75393a;

        static {
            int[] iArr = new int[t.d.values().length];
            try {
                iArr[t.d.TRUNCATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[t.d.WRITE_AHEAD_LOGGING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f75393a = iArr;
        }
    }

    private final void B(fa.b connection) throws Exception {
        l(connection);
        fa.a.a(connection, w.a(getOpenDelegate().getIdentityHash()));
    }

    private final void f(fa.b connection) throws Exception {
        Object objB;
        x.a aVarJ;
        if (t(connection)) {
            fa.d dVarP1 = connection.P1("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
            try {
                String strS1 = dVarP1.K1() ? dVarP1.s1(0) : null;
                x30.a.a(dVarP1, null);
                if (kotlin.jvm.internal.s.e(getOpenDelegate().getIdentityHash(), strS1) || kotlin.jvm.internal.s.e(getOpenDelegate().getLegacyIdentityHash(), strS1)) {
                    return;
                }
                throw new IllegalStateException(("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + getOpenDelegate().getIdentityHash() + ", found: " + strS1).toString());
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    x30.a.a(dVarP1, th2);
                    throw th3;
                }
            }
        }
        fa.a.a(connection, "BEGIN EXCLUSIVE TRANSACTION");
        try {
            u.Companion companion = l30.u.INSTANCE;
            aVarJ = getOpenDelegate().j(connection);
        } catch (Throwable th4) {
            u.Companion companion2 = l30.u.INSTANCE;
            objB = l30.u.b(l30.v.a(th4));
        }
        if (!aVarJ.isValid) {
            throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + aVarJ.expectedFoundMsg).toString());
        }
        getOpenDelegate().h(connection);
        B(connection);
        objB = l30.u.b(j0.f45804a);
        if (l30.u.h(objB)) {
            fa.a.a(connection, "END TRANSACTION");
        }
        Throwable thE = l30.u.e(objB);
        if (thE == null) {
            l30.u.a(objB);
        } else {
            fa.a.a(connection, "ROLLBACK TRANSACTION");
            throw thE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(fa.b connection) throws Exception {
        k(connection);
        h(connection);
        getOpenDelegate().g(connection);
    }

    private final void h(fa.b connection) throws Exception {
        fa.d dVarP1 = connection.P1("PRAGMA busy_timeout");
        try {
            dVarP1.K1();
            long j11 = dVarP1.getLong(0);
            x30.a.a(dVarP1, null);
            if (j11 < 3000) {
                fa.a.a(connection, "PRAGMA busy_timeout = 3000");
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                x30.a.a(dVarP1, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i(fa.b connection) throws Exception {
        Object objB;
        j(connection);
        k(connection);
        h(connection);
        fa.d dVarP1 = connection.P1("PRAGMA user_version");
        try {
            dVarP1.K1();
            int i11 = (int) dVarP1.getLong(0);
            x30.a.a(dVarP1, null);
            if (i11 != getOpenDelegate().getVersion()) {
                fa.a.a(connection, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    u.Companion companion = l30.u.INSTANCE;
                    if (i11 == 0) {
                        x(connection);
                    } else {
                        y(connection, i11, getOpenDelegate().getVersion());
                    }
                    fa.a.a(connection, "PRAGMA user_version = " + getOpenDelegate().getVersion());
                    objB = l30.u.b(j0.f45804a);
                } catch (Throwable th2) {
                    u.Companion companion2 = l30.u.INSTANCE;
                    objB = l30.u.b(l30.v.a(th2));
                }
                if (l30.u.h(objB)) {
                    fa.a.a(connection, "END TRANSACTION");
                }
                Throwable thE = l30.u.e(objB);
                if (thE != null) {
                    fa.a.a(connection, "ROLLBACK TRANSACTION");
                    throw thE;
                }
            }
            z(connection);
        } finally {
        }
    }

    private final void j(fa.b connection) throws Exception {
        if (getConfiguration().journalMode == t.d.WRITE_AHEAD_LOGGING) {
            fa.a.a(connection, "PRAGMA journal_mode = WAL");
        } else {
            fa.a.a(connection, "PRAGMA journal_mode = TRUNCATE");
        }
    }

    private final void k(fa.b connection) throws Exception {
        if (getConfiguration().journalMode == t.d.WRITE_AHEAD_LOGGING) {
            fa.a.a(connection, "PRAGMA synchronous = NORMAL");
        } else {
            fa.a.a(connection, "PRAGMA synchronous = FULL");
        }
    }

    private final void l(fa.b connection) throws Exception {
        fa.a.a(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    private final void m(fa.b connection) throws Exception {
        if (!getConfiguration().allowDestructiveMigrationForAllTables) {
            getOpenDelegate().b(connection);
            return;
        }
        fa.d dVarP1 = connection.P1("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
        try {
            List listC = kotlin.collections.u.c();
            while (dVarP1.K1()) {
                String strS1 = dVarP1.s1(0);
                if (!x60.r.V(strS1, "sqlite_", false, 2, null) && !kotlin.jvm.internal.s.e(strS1, "android_metadata")) {
                    listC.add(l30.z.a(strS1, Boolean.valueOf(kotlin.jvm.internal.s.e(dVarP1.s1(1), "view"))));
                }
            }
            List<l30.s> listA = kotlin.collections.u.a(listC);
            x30.a.a(dVarP1, null);
            for (l30.s sVar : listA) {
                String str = (String) sVar.a();
                if (((Boolean) sVar.b()).booleanValue()) {
                    fa.a.a(connection, "DROP VIEW IF EXISTS " + str);
                } else {
                    fa.a.a(connection, "DROP TABLE IF EXISTS " + str);
                }
            }
        } finally {
        }
    }

    private final boolean s(fa.b connection) throws Exception {
        fa.d dVarP1 = connection.P1("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z11 = false;
            if (dVarP1.K1()) {
                if (dVarP1.getLong(0) == 0) {
                    z11 = true;
                }
            }
            x30.a.a(dVarP1, null);
            return z11;
        } finally {
        }
    }

    private final boolean t(fa.b connection) throws Exception {
        fa.d dVarP1 = connection.P1("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'");
        try {
            boolean z11 = false;
            if (dVarP1.K1()) {
                if (dVarP1.getLong(0) != 0) {
                    z11 = true;
                }
            }
            x30.a.a(dVarP1, null);
            return z11;
        } finally {
        }
    }

    private final void u(fa.b connection) {
        Iterator<T> it = n().iterator();
        while (it.hasNext()) {
            ((t.b) it.next()).a(connection);
        }
    }

    private final void v(fa.b connection) {
        Iterator<T> it = n().iterator();
        while (it.hasNext()) {
            ((t.b) it.next()).c(connection);
        }
    }

    private final void w(fa.b connection) {
        Iterator<T> it = n().iterator();
        while (it.hasNext()) {
            ((t.b) it.next()).e(connection);
        }
    }

    public abstract String A(String fileName);

    protected abstract List<t.b> n();

    /* JADX INFO: renamed from: o */
    protected abstract u9.c getConfiguration();

    protected final int p(t.d dVar) {
        kotlin.jvm.internal.s.i(dVar, "<this>");
        int i11 = c.f75393a[dVar.ordinal()];
        if (i11 == 1) {
            return 1;
        }
        if (i11 == 2) {
            return 4;
        }
        throw new IllegalStateException(("Can't get max number of reader for journal mode '" + dVar + '\'').toString());
    }

    protected final int q(t.d dVar) {
        kotlin.jvm.internal.s.i(dVar, "<this>");
        int i11 = c.f75393a[dVar.ordinal()];
        if (i11 == 1 || i11 == 2) {
            return 1;
        }
        throw new IllegalStateException(("Can't get max number of writers for journal mode '" + dVar + '\'').toString());
    }

    /* JADX INFO: renamed from: r */
    protected abstract x getOpenDelegate();

    protected final void x(fa.b connection) {
        kotlin.jvm.internal.s.i(connection, "connection");
        boolean zS = s(connection);
        getOpenDelegate().a(connection);
        if (!zS) {
            x.a aVarJ = getOpenDelegate().j(connection);
            if (!aVarJ.isValid) {
                throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + aVarJ.expectedFoundMsg).toString());
            }
        }
        B(connection);
        getOpenDelegate().f(connection);
        u(connection);
    }

    protected final void y(fa.b connection, int oldVersion, int newVersion) {
        kotlin.jvm.internal.s.i(connection, "connection");
        List<y9.b> listB = aa.h.b(getConfiguration().migrationContainer, oldVersion, newVersion);
        if (listB == null) {
            if (!aa.h.d(getConfiguration(), oldVersion, newVersion)) {
                m(connection);
                v(connection);
                getOpenDelegate().a(connection);
                return;
            } else {
                throw new IllegalStateException(("A migration from " + oldVersion + " to " + newVersion + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.").toString());
            }
        }
        getOpenDelegate().i(connection);
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            ((y9.b) it.next()).a(connection);
        }
        x.a aVarJ = getOpenDelegate().j(connection);
        if (aVarJ.isValid) {
            getOpenDelegate().h(connection);
            B(connection);
        } else {
            throw new IllegalStateException(("Migration didn't properly handle: " + aVarJ.expectedFoundMsg).toString());
        }
    }

    protected final void z(fa.b connection) {
        kotlin.jvm.internal.s.i(connection, "connection");
        f(connection);
        getOpenDelegate().g(connection);
        w(connection);
        this.isConfigured = true;
    }
}
