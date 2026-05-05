package ab;

import androidx.work.impl.WorkDatabase;
import com.adyen.threeds2.R;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import l30.j0;
import ra.l0;
import ra.o0;
import sa.e1;

/* JADX INFO: compiled from: CancelWorkRunnable.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001d\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001d\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lsa/e1;", "workManagerImpl", "", "workSpecId", "Ll30/j0;", "e", "(Lsa/e1;Ljava/lang/String;)V", "n", "(Lsa/e1;)V", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "m", "(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;)V", "Ljava/util/UUID;", "id", "Lra/a0;", "f", "(Ljava/util/UUID;Lsa/e1;)Lra/a0;", "name", "i", "(Ljava/lang/String;Lsa/e1;)Lra/a0;", "k", "(Ljava/lang/String;Lsa/e1;)V", "work-runtime_release"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {
    private static final void e(e1 e1Var, String str) {
        WorkDatabase workDatabaseU = e1Var.u();
        kotlin.jvm.internal.s.h(workDatabaseU, "getWorkDatabase(...)");
        m(workDatabaseU, str);
        sa.s sVarR = e1Var.r();
        kotlin.jvm.internal.s.h(sVarR, "getProcessor(...)");
        sVarR.p(str, 1);
        Iterator<sa.u> it = e1Var.s().iterator();
        while (it.hasNext()) {
            it.next().a(str);
        }
    }

    public static final ra.a0 f(final UUID id2, final e1 workManagerImpl) {
        kotlin.jvm.internal.s.i(id2, "id");
        kotlin.jvm.internal.s.i(workManagerImpl, "workManagerImpl");
        l0 tracer = workManagerImpl.n().getTracer();
        bb.a aVarC = workManagerImpl.v().c();
        kotlin.jvm.internal.s.h(aVarC, "getSerialTaskExecutor(...)");
        return ra.e0.c(tracer, "CancelWorkById", aVarC, new z30.a() { // from class: ab.b
            @Override // z30.a
            public final Object invoke() {
                return f.g(workManagerImpl, id2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(final e1 e1Var, final UUID uuid) {
        WorkDatabase workDatabaseU = e1Var.u();
        kotlin.jvm.internal.s.h(workDatabaseU, "getWorkDatabase(...)");
        workDatabaseU.O(new Runnable() { // from class: ab.d
            @Override // java.lang.Runnable
            public final void run() {
                f.h(e1Var, uuid);
            }
        });
        n(e1Var);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(e1 e1Var, UUID uuid) {
        String string = uuid.toString();
        kotlin.jvm.internal.s.h(string, "toString(...)");
        e(e1Var, string);
    }

    public static final ra.a0 i(final String name, final e1 workManagerImpl) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(workManagerImpl, "workManagerImpl");
        l0 tracer = workManagerImpl.n().getTracer();
        String str = "CancelWorkByName_" + name;
        bb.a aVarC = workManagerImpl.v().c();
        kotlin.jvm.internal.s.h(aVarC, "getSerialTaskExecutor(...)");
        return ra.e0.c(tracer, str, aVarC, new z30.a() { // from class: ab.e
            @Override // z30.a
            public final Object invoke() {
                return f.j(name, workManagerImpl);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(String str, e1 e1Var) {
        k(str, e1Var);
        n(e1Var);
        return j0.f45804a;
    }

    public static final void k(final String name, final e1 workManagerImpl) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(workManagerImpl, "workManagerImpl");
        final WorkDatabase workDatabaseU = workManagerImpl.u();
        kotlin.jvm.internal.s.h(workDatabaseU, "getWorkDatabase(...)");
        workDatabaseU.O(new Runnable() { // from class: ab.c
            @Override // java.lang.Runnable
            public final void run() {
                f.l(workDatabaseU, name, workManagerImpl);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(WorkDatabase workDatabase, String str, e1 e1Var) {
        Iterator<String> it = workDatabase.W().f(str).iterator();
        while (it.hasNext()) {
            e(e1Var, it.next());
        }
    }

    private static final void m(WorkDatabase workDatabase, String str) {
        za.j0 j0VarW = workDatabase.W();
        za.b bVarR = workDatabase.R();
        List listT = kotlin.collections.u.t(str);
        while (!listT.isEmpty()) {
            String str2 = (String) kotlin.collections.u.N(listT);
            o0.c cVarG = j0VarW.g(str2);
            if (cVarG != o0.c.SUCCEEDED && cVarG != o0.c.FAILED) {
                j0VarW.k(str2);
            }
            listT.addAll(bVarR.a(str2));
        }
    }

    private static final void n(e1 e1Var) {
        androidx.work.impl.a.f(e1Var.n(), e1Var.u(), e1Var.s());
    }
}
