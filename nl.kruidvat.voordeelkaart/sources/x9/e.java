package x9;

import android.database.Cursor;
import com.adyen.threeds2.R;
import ga.f;
import ga.g;
import java.io.IOException;
import java.util.Arrays;
import java.util.Locale;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import x60.r;

/* JADX INFO: compiled from: SupportSQLiteStatement.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u001a2\u00020\u0001:\u0003\u000b\u000f\u0014B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0004¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0016\u001a\u00020\u00138\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019\u0082\u0001\u0002\u001b\u001c¨\u0006\u001d"}, d2 = {"Lx9/e;", "Lfa/d;", "Lga/c;", "db", "", "sql", "<init>", "(Lga/c;Ljava/lang/String;)V", "Ll30/j0;", "k", "()V", "a", "Lga/c;", "e", "()Lga/c;", "b", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "", "c", "Z", "isClosed", "()Z", "g", "(Z)V", "d", "Lx9/e$b;", "Lx9/e$c;", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class e implements fa.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ga.c db;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String sql;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean isClosed;

    /* JADX INFO: renamed from: x9.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SupportSQLiteStatement.android.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lx9/e$a;", "", "<init>", "()V", "", "sql", "", "b", "(Ljava/lang/String;)Z", "Lga/c;", "db", "Lx9/e;", "a", "(Lga/c;Ljava/lang/String;)Lx9/e;", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean b(String sql) {
            String string = r.m1(sql).toString();
            if (string.length() < 3) {
                return false;
            }
            String strSubstring = string.substring(0, 3);
            s.h(strSubstring, "substring(...)");
            String upperCase = strSubstring.toUpperCase(Locale.ROOT);
            s.h(upperCase, "toUpperCase(...)");
            int iHashCode = upperCase.hashCode();
            if (iHashCode != 79487) {
                if (iHashCode != 81978) {
                    if (iHashCode == 85954 && upperCase.equals("WIT")) {
                        return true;
                    }
                } else if (upperCase.equals("SEL")) {
                    return true;
                }
            } else if (upperCase.equals("PRA")) {
                return true;
            }
            return false;
        }

        public final e a(ga.c db2, String sql) {
            s.i(db2, "db");
            s.i(sql, "sql");
            return b(sql) ? new b(db2, sql) : new c(db2, sql);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SupportSQLiteStatement.android.kt */
    @Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\f\b\u0002\u0018\u0000 H2\u00020\u0001:\u0001IB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u001a2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020'2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\bH\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b,\u0010&J\u000f\u0010-\u001a\u00020'H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u000bH\u0016¢\u0006\u0004\b/\u0010\u000fJ\u000f\u00100\u001a\u00020\u000bH\u0016¢\u0006\u0004\b0\u0010\u000fJ\u000f\u00101\u001a\u00020\u000bH\u0016¢\u0006\u0004\b1\u0010\u000fR\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u001e\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001e\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006J"}, d2 = {"Lx9/e$b;", "Lx9/e;", "Lga/c;", "db", "", "sql", "<init>", "(Lga/c;Ljava/lang/String;)V", "", "columnType", "index", "Ll30/j0;", m20.a.f49005b, "(II)V", "a0", "()V", "Landroid/database/Cursor;", "d0", "()Landroid/database/Cursor;", "c", "b0", "(Landroid/database/Cursor;I)V", "", "value", "t", "(I[B)V", "", "q", "(IJ)V", "T", "(ILjava/lang/String;)V", "v", "(I)V", "getBlob", "(I)[B", "getLong", "(I)J", "s1", "(I)Ljava/lang/String;", "", "isNull", "(I)Z", "getColumnCount", "()I", "getColumnName", "K1", "()Z", "reset", "I", "close", "", "e", "[I", "bindingTypes", "", "f", "[J", "longBindings", "", "g", "[D", "doubleBindings", "", "h", "[Ljava/lang/String;", "stringBindings", "i", "[[B", "blobBindings", "j", "Landroid/database/Cursor;", "cursor", "k", "a", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class b extends e {

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private int[] bindingTypes;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private long[] longBindings;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private double[] doubleBindings;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private String[] stringBindings;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private byte[][] blobBindings;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private Cursor cursor;

        /* JADX INFO: renamed from: x9.e$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SupportSQLiteStatement.android.kt */
        @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"x9/e$b$b", "Lga/f;", "Lga/e;", "statement", "Ll30/j0;", "b", "(Lga/e;)V", "", "a", "()Ljava/lang/String;", "sql", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C1276b implements f {
            C1276b() {
            }

            @Override // ga.f
            public String a() {
                return b.this.getSql();
            }

            @Override // ga.f
            public void b(ga.e statement) {
                s.i(statement, "statement");
                int length = b.this.bindingTypes.length;
                for (int i11 = 1; i11 < length; i11++) {
                    int i12 = b.this.bindingTypes[i11];
                    if (i12 == 1) {
                        statement.q(i11, b.this.longBindings[i11]);
                    } else if (i12 == 2) {
                        statement.O(i11, b.this.doubleBindings[i11]);
                    } else if (i12 == 3) {
                        String str = b.this.stringBindings[i11];
                        s.f(str);
                        statement.R0(i11, str);
                    } else if (i12 == 4) {
                        byte[] bArr = b.this.blobBindings[i11];
                        s.f(bArr);
                        statement.t(i11, bArr);
                    } else if (i12 == 5) {
                        statement.v(i11);
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ga.c db2, String sql) {
            super(db2, sql, null);
            s.i(db2, "db");
            s.i(sql, "sql");
            this.bindingTypes = new int[0];
            this.longBindings = new long[0];
            this.doubleBindings = new double[0];
            this.stringBindings = new String[0];
            this.blobBindings = new byte[0][];
        }

        private final void S(int columnType, int index) {
            int i11 = index + 1;
            int[] iArr = this.bindingTypes;
            if (iArr.length < i11) {
                int[] iArrCopyOf = Arrays.copyOf(iArr, i11);
                s.h(iArrCopyOf, "copyOf(...)");
                this.bindingTypes = iArrCopyOf;
            }
            if (columnType == 1) {
                long[] jArr = this.longBindings;
                if (jArr.length < i11) {
                    long[] jArrCopyOf = Arrays.copyOf(jArr, i11);
                    s.h(jArrCopyOf, "copyOf(...)");
                    this.longBindings = jArrCopyOf;
                    return;
                }
                return;
            }
            if (columnType == 2) {
                double[] dArr = this.doubleBindings;
                if (dArr.length < i11) {
                    double[] dArrCopyOf = Arrays.copyOf(dArr, i11);
                    s.h(dArrCopyOf, "copyOf(...)");
                    this.doubleBindings = dArrCopyOf;
                    return;
                }
                return;
            }
            if (columnType == 3) {
                String[] strArr = this.stringBindings;
                if (strArr.length < i11) {
                    Object[] objArrCopyOf = Arrays.copyOf(strArr, i11);
                    s.h(objArrCopyOf, "copyOf(...)");
                    this.stringBindings = (String[]) objArrCopyOf;
                    return;
                }
                return;
            }
            if (columnType != 4) {
                return;
            }
            byte[][] bArr = this.blobBindings;
            if (bArr.length < i11) {
                Object[] objArrCopyOf2 = Arrays.copyOf(bArr, i11);
                s.h(objArrCopyOf2, "copyOf(...)");
                this.blobBindings = (byte[][]) objArrCopyOf2;
            }
        }

        private final void a0() {
            if (this.cursor == null) {
                this.cursor = getDb().B1(new C1276b());
            }
        }

        private final void b0(Cursor c11, int index) {
            if (index < 0 || index >= c11.getColumnCount()) {
                fa.a.b(25, "column index out of range");
                throw new KotlinNothingValueException();
            }
        }

        private final Cursor d0() {
            Cursor cursor = this.cursor;
            if (cursor != null) {
                return cursor;
            }
            fa.a.b(21, "no row");
            throw new KotlinNothingValueException();
        }

        public void I() {
            k();
            this.bindingTypes = new int[0];
            this.longBindings = new long[0];
            this.doubleBindings = new double[0];
            this.stringBindings = new String[0];
            this.blobBindings = new byte[0][];
        }

        @Override // fa.d
        public boolean K1() {
            k();
            a0();
            Cursor cursor = this.cursor;
            if (cursor != null) {
                return cursor.moveToNext();
            }
            throw new IllegalStateException("Required value was null.");
        }

        @Override // fa.d
        public void T(int index, String value) {
            s.i(value, "value");
            k();
            S(3, index);
            this.bindingTypes[index] = 3;
            this.stringBindings[index] = value;
        }

        @Override // fa.d, java.lang.AutoCloseable
        public void close() {
            if (!getIsClosed()) {
                I();
                reset();
            }
            g(true);
        }

        @Override // fa.d
        public byte[] getBlob(int index) {
            k();
            Cursor cursorD0 = d0();
            b0(cursorD0, index);
            byte[] blob = cursorD0.getBlob(index);
            s.h(blob, "getBlob(...)");
            return blob;
        }

        @Override // fa.d
        public int getColumnCount() {
            k();
            a0();
            Cursor cursor = this.cursor;
            if (cursor != null) {
                return cursor.getColumnCount();
            }
            return 0;
        }

        @Override // fa.d
        public String getColumnName(int index) {
            k();
            a0();
            Cursor cursor = this.cursor;
            if (cursor == null) {
                throw new IllegalStateException("Required value was null.");
            }
            b0(cursor, index);
            String columnName = cursor.getColumnName(index);
            s.h(columnName, "getColumnName(...)");
            return columnName;
        }

        @Override // fa.d
        public long getLong(int index) {
            k();
            Cursor cursorD0 = d0();
            b0(cursorD0, index);
            return cursorD0.getLong(index);
        }

        @Override // fa.d
        public boolean isNull(int index) {
            k();
            Cursor cursorD0 = d0();
            b0(cursorD0, index);
            return cursorD0.isNull(index);
        }

        @Override // fa.d
        public void q(int index, long value) {
            k();
            S(1, index);
            this.bindingTypes[index] = 1;
            this.longBindings[index] = value;
        }

        @Override // fa.d
        public void reset() {
            k();
            Cursor cursor = this.cursor;
            if (cursor != null) {
                cursor.close();
            }
            this.cursor = null;
        }

        @Override // fa.d
        public String s1(int index) {
            k();
            Cursor cursorD0 = d0();
            b0(cursorD0, index);
            String string = cursorD0.getString(index);
            s.h(string, "getString(...)");
            return string;
        }

        @Override // fa.d
        public void t(int index, byte[] value) {
            s.i(value, "value");
            k();
            S(4, index);
            this.bindingTypes[index] = 4;
            this.blobBindings[index] = value;
        }

        @Override // fa.d
        public void v(int index) {
            k();
            S(5, index);
            this.bindingTypes[index] = 5;
        }
    }

    public /* synthetic */ e(ga.c cVar, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, str);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    protected final ga.c getDb() {
        return this.db;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    protected final String getSql() {
        return this.sql;
    }

    protected final void g(boolean z11) {
        this.isClosed = z11;
    }

    /* JADX INFO: renamed from: isClosed, reason: from getter */
    protected final boolean getIsClosed() {
        return this.isClosed;
    }

    protected final void k() {
        if (this.isClosed) {
            fa.a.b(21, "statement is closed");
            throw new KotlinNothingValueException();
        }
    }

    private e(ga.c cVar, String str) {
        this.db = cVar;
        this.sql = str;
    }

    /* JADX INFO: compiled from: SupportSQLiteStatement.android.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\u001bJ\u000f\u0010\"\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\fH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\fH\u0016¢\u0006\u0004\b&\u0010%R\u0018\u0010+\u001a\u00060'j\u0002`(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lx9/e$c;", "Lx9/e;", "Lga/c;", "db", "", "sql", "<init>", "(Lga/c;Ljava/lang/String;)V", "", "index", "", "value", "Ll30/j0;", "t", "(I[B)V", "", "q", "(IJ)V", "T", "(ILjava/lang/String;)V", "v", "(I)V", "getBlob", "(I)[B", "getLong", "(I)J", "s1", "(I)Ljava/lang/String;", "", "isNull", "(I)Z", "getColumnCount", "()I", "getColumnName", "K1", "()Z", "reset", "()V", "close", "Lga/g;", "Landroidx/room/driver/SupportStatement;", "e", "Lga/g;", "delegate", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class c extends e {

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final g delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ga.c db2, String sql) {
            super(db2, sql, null);
            s.i(db2, "db");
            s.i(sql, "sql");
            this.delegate = db2.V0(sql);
        }

        @Override // fa.d
        public boolean K1() {
            k();
            this.delegate.h();
            return false;
        }

        @Override // fa.d
        public void T(int index, String value) {
            s.i(value, "value");
            k();
            this.delegate.R0(index, value);
        }

        @Override // fa.d, java.lang.AutoCloseable
        public void close() throws IOException {
            this.delegate.close();
            g(true);
        }

        @Override // fa.d
        public byte[] getBlob(int index) {
            k();
            fa.a.b(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // fa.d
        public int getColumnCount() {
            k();
            return 0;
        }

        @Override // fa.d
        public String getColumnName(int index) {
            k();
            fa.a.b(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // fa.d
        public long getLong(int index) {
            k();
            fa.a.b(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // fa.d
        public boolean isNull(int index) {
            k();
            fa.a.b(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // fa.d
        public void q(int index, long value) {
            k();
            this.delegate.q(index, value);
        }

        @Override // fa.d
        public String s1(int index) {
            k();
            fa.a.b(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // fa.d
        public void t(int index, byte[] value) {
            s.i(value, "value");
            k();
            this.delegate.t(index, value);
        }

        @Override // fa.d
        public void v(int index) {
            k();
            this.delegate.v(index);
        }

        @Override // fa.d
        public void reset() {
        }
    }
}
