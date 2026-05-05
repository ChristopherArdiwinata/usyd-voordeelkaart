package za;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SystemIdInfoDao_Impl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018¨\u0006\u001b"}, d2 = {"Lza/u;", "Lza/p;", "Lu9/t;", "__db", "<init>", "(Lu9/t;)V", "Lza/o;", "systemIdInfo", "Ll30/j0;", "d", "(Lza/o;)V", "", "workSpecId", "", "generation", "a", "(Ljava/lang/String;I)Lza/o;", "", "b", "()Ljava/util/List;", "e", "(Ljava/lang/String;)V", "Lu9/t;", "Lu9/f;", "Lu9/f;", "__insertAdapterOfSystemIdInfo", "c", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u implements p {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final u9.t __db;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final u9.f<SystemIdInfo> __insertAdapterOfSystemIdInfo;

    /* JADX INFO: compiled from: SystemIdInfoDao_Impl.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"za/u$a", "Lu9/f;", "Lza/o;", "", "b", "()Ljava/lang/String;", "Lfa/d;", "statement", "entity", "Ll30/j0;", "d", "(Lfa/d;Lza/o;)V", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends u9.f<SystemIdInfo> {
        a() {
        }

        @Override // u9.f
        protected String b() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // u9.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(fa.d statement, SystemIdInfo entity) {
            kotlin.jvm.internal.s.i(statement, "statement");
            kotlin.jvm.internal.s.i(entity, "entity");
            statement.T(1, entity.workSpecId);
            statement.q(2, entity.getGeneration());
            statement.q(3, entity.systemId);
        }
    }

    /* JADX INFO: renamed from: za.u$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SystemIdInfoDao_Impl.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lza/u$b;", "", "<init>", "()V", "", "Lg40/d;", "a", "()Ljava/util/List;", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<g40.d<?>> a() {
            return kotlin.collections.u.n();
        }

        private Companion() {
        }
    }

    public u(u9.t __db) {
        kotlin.jvm.internal.s.i(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfSystemIdInfo = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SystemIdInfo j(String str, String str2, int i11, fa.b _connection) {
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        try {
            dVarP1.T(1, str2);
            dVarP1.q(2, i11);
            return dVarP1.K1() ? new SystemIdInfo(dVarP1.s1(aa.l.d(dVarP1, "work_spec_id")), (int) dVarP1.getLong(aa.l.d(dVarP1, "generation")), (int) dVarP1.getLong(aa.l.d(dVarP1, "system_id"))) : null;
        } finally {
            dVarP1.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List k(String str, fa.b _connection) {
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        try {
            ArrayList arrayList = new ArrayList();
            while (dVarP1.K1()) {
                arrayList.add(dVarP1.s1(0));
            }
            return arrayList;
        } finally {
            dVarP1.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(u uVar, SystemIdInfo systemIdInfo, fa.b _connection) throws Exception {
        kotlin.jvm.internal.s.i(_connection, "_connection");
        uVar.__insertAdapterOfSystemIdInfo.c(_connection, systemIdInfo);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(String str, String str2, fa.b _connection) {
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        try {
            dVarP1.T(1, str2);
            dVarP1.K1();
            dVarP1.close();
            return l30.j0.f45804a;
        } catch (Throwable th2) {
            dVarP1.close();
            throw th2;
        }
    }

    @Override // za.p
    public SystemIdInfo a(final String workSpecId, final int generation) {
        kotlin.jvm.internal.s.i(workSpecId, "workSpecId");
        final String str = "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?";
        return (SystemIdInfo) aa.a.c(this.__db, true, false, new z30.l() { // from class: za.s
            @Override // z30.l
            public final Object invoke(Object obj) {
                return u.j(str, workSpecId, generation, (fa.b) obj);
            }
        });
    }

    @Override // za.p
    public List<String> b() {
        final String str = "SELECT DISTINCT work_spec_id FROM SystemIdInfo";
        return (List) aa.a.c(this.__db, true, false, new z30.l() { // from class: za.r
            @Override // z30.l
            public final Object invoke(Object obj) {
                return u.k(str, (fa.b) obj);
            }
        });
    }

    @Override // za.p
    public void d(final SystemIdInfo systemIdInfo) {
        kotlin.jvm.internal.s.i(systemIdInfo, "systemIdInfo");
        aa.a.c(this.__db, false, true, new z30.l() { // from class: za.q
            @Override // z30.l
            public final Object invoke(Object obj) {
                return u.l(this.f92233a, systemIdInfo, (fa.b) obj);
            }
        });
    }

    @Override // za.p
    public void e(final String workSpecId) {
        kotlin.jvm.internal.s.i(workSpecId, "workSpecId");
        final String str = "DELETE FROM SystemIdInfo where work_spec_id=?";
        aa.a.c(this.__db, false, true, new z30.l() { // from class: za.t
            @Override // z30.l
            public final Object invoke(Object obj) {
                return u.m(str, workSpecId, (fa.b) obj);
            }
        });
    }
}
