package androidx.work.impl;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import com.adyen.threeds2.R;
import ga.d;
import ha.i;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import sa.c;
import sa.f;
import sa.f1;
import sa.g;
import sa.h;
import sa.j;
import sa.k;
import sa.l;
import sa.m;
import sa.o;
import u9.n;
import u9.t;
import za.d0;
import za.j0;
import za.p;
import za.r1;
import za.y;

/* JADX INFO: compiled from: WorkDatabase.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Landroidx/work/impl/WorkDatabase;", "Lu9/t;", "<init>", "()V", "Lza/j0;", "W", "()Lza/j0;", "Lza/b;", "R", "()Lza/b;", "Lza/r1;", "X", "()Lza/r1;", "Lza/p;", "T", "()Lza/p;", "Lza/y;", "U", "()Lza/y;", "Lza/d0;", "V", "()Lza/d0;", "Lza/i;", m20.a.f49005b, "()Lza/i;", "n", "a", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class WorkDatabase extends t {

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: androidx.work.impl.WorkDatabase$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WorkDatabase.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/work/impl/WorkDatabase$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/util/concurrent/Executor;", "queryExecutor", "Lra/b;", "clock", "", "useTestDatabase", "Landroidx/work/impl/WorkDatabase;", "b", "(Landroid/content/Context;Ljava/util/concurrent/Executor;Lra/b;Z)Landroidx/work/impl/WorkDatabase;", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final d c(Context context, d.b configuration) {
            s.i(configuration, "configuration");
            d.b.a aVarA = d.b.INSTANCE.a(context);
            aVarA.d(configuration.name).c(configuration.callback).e(true).a(true);
            return new i().a(aVarA.b());
        }

        public final WorkDatabase b(final Context context, Executor queryExecutor, ra.b clock, boolean useTestDatabase) {
            s.i(context, "context");
            s.i(queryExecutor, "queryExecutor");
            s.i(clock, "clock");
            return (WorkDatabase) (useTestDatabase ? n.b(context, WorkDatabase.class).c() : n.a(context, WorkDatabase.class, "androidx.work.workdb").f(new d.c() { // from class: sa.f0
                @Override // ga.d.c
                public final ga.d a(d.b bVar) {
                    return WorkDatabase.Companion.c(context, bVar);
                }
            })).g(queryExecutor).a(new c(clock)).b(j.f67501c).b(new sa.t(context, 2, 3)).b(k.f67509c).b(l.f67511c).b(new sa.t(context, 5, 6)).b(m.f67513c).b(sa.n.f67518c).b(o.f67520c).b(new f1(context)).b(new sa.t(context, 10, 11)).b(f.f67485c).b(g.f67488c).b(h.f67493c).b(sa.i.f67498c).b(new sa.t(context, 21, 22)).e(true).d();
        }

        private Companion() {
        }
    }

    public abstract za.b R();

    public abstract za.i S();

    public abstract p T();

    public abstract y U();

    public abstract d0 V();

    public abstract j0 W();

    public abstract r1 X();
}
