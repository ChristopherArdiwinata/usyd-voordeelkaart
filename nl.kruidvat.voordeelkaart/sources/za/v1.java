package za;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: WorkTagDao_Impl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \t2\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014¨\u0006\u0016"}, d2 = {"Lza/v1;", "Lza/r1;", "Lu9/t;", "__db", "<init>", "(Lu9/t;)V", "Lza/q1;", "workTag", "Ll30/j0;", "c", "(Lza/q1;)V", "", "id", "", "a", "(Ljava/lang/String;)Ljava/util/List;", "b", "(Ljava/lang/String;)V", "Lu9/t;", "Lu9/f;", "Lu9/f;", "__insertAdapterOfWorkTag", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v1 implements r1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final u9.t __db;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final u9.f<q1> __insertAdapterOfWorkTag;

    /* JADX INFO: compiled from: WorkTagDao_Impl.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"za/v1$a", "Lu9/f;", "Lza/q1;", "", "b", "()Ljava/lang/String;", "Lfa/d;", "statement", "entity", "Ll30/j0;", "d", "(Lfa/d;Lza/q1;)V", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends u9.f<q1> {
        a() {
        }

        @Override // u9.f
        protected String b() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // u9.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(fa.d statement, q1 entity) {
            kotlin.jvm.internal.s.i(statement, "statement");
            kotlin.jvm.internal.s.i(entity, "entity");
            statement.T(1, entity.getTag());
            statement.T(2, entity.getWorkSpecId());
        }
    }

    /* JADX INFO: renamed from: za.v1$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WorkTagDao_Impl.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lza/v1$b;", "", "<init>", "()V", "", "Lg40/d;", "a", "()Ljava/util/List;", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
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

    public v1(u9.t __db) {
        kotlin.jvm.internal.s.i(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfWorkTag = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h(String str, String str2, fa.b _connection) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final List i(String str, String str2, fa.b _connection) {
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        try {
            dVarP1.T(1, str2);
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
    public static final l30.j0 j(v1 v1Var, q1 q1Var, fa.b _connection) throws Exception {
        kotlin.jvm.internal.s.i(_connection, "_connection");
        v1Var.__insertAdapterOfWorkTag.c(_connection, q1Var);
        return l30.j0.f45804a;
    }

    @Override // za.r1
    public List<String> a(final String id2) {
        kotlin.jvm.internal.s.i(id2, "id");
        final String str = "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?";
        return (List) aa.a.c(this.__db, true, false, new z30.l() { // from class: za.t1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return v1.i(str, id2, (fa.b) obj);
            }
        });
    }

    @Override // za.r1
    public void b(final String id2) {
        kotlin.jvm.internal.s.i(id2, "id");
        final String str = "DELETE FROM worktag WHERE work_spec_id=?";
        aa.a.c(this.__db, false, true, new z30.l() { // from class: za.u1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return v1.h(str, id2, (fa.b) obj);
            }
        });
    }

    @Override // za.r1
    public void c(final q1 workTag) {
        kotlin.jvm.internal.s.i(workTag, "workTag");
        aa.a.c(this.__db, false, true, new z30.l() { // from class: za.s1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return v1.j(this.f92248a, workTag, (fa.b) obj);
            }
        });
    }
}
