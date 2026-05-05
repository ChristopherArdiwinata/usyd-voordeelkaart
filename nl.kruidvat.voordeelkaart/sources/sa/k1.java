package sa;

import androidx.work.impl.WorkDatabase;
import com.adyen.threeds2.R;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import ra.o0;
import ra.p0;
import za.i0;
import za.r1;

/* JADX INFO: compiled from: WorkerUpdater.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aK\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\u0016\u001a\u00020\u0015*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lsa/s;", "processor", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "Landroidx/work/a;", "configuration", "", "Lsa/u;", "schedulers", "Lza/i0;", "newWorkSpec", "", "", "tags", "Lra/p0$b;", "h", "(Lsa/s;Landroidx/work/impl/WorkDatabase;Landroidx/work/a;Ljava/util/List;Lza/i0;Ljava/util/Set;)Lra/p0$b;", "Lsa/e1;", "name", "Lra/q0;", "workRequest", "Lra/a0;", "e", "(Lsa/e1;Ljava/lang/String;Lra/q0;)Lra/a0;", "work-runtime_release"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k1 {
    public static final ra.a0 e(final e1 e1Var, final String name, final ra.q0 workRequest) {
        kotlin.jvm.internal.s.i(e1Var, "<this>");
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(workRequest, "workRequest");
        ra.l0 tracer = e1Var.n().getTracer();
        String str = "enqueueUniquePeriodic_" + name;
        bb.a aVarC = e1Var.v().c();
        kotlin.jvm.internal.s.h(aVarC, "getSerialTaskExecutor(...)");
        return ra.e0.c(tracer, str, aVarC, new z30.a() { // from class: sa.g1
            @Override // z30.a
            public final Object invoke() {
                return k1.f(e1Var, name, workRequest);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(final e1 e1Var, final String str, final ra.q0 q0Var) {
        z30.a aVar = new z30.a() { // from class: sa.h1
            @Override // z30.a
            public final Object invoke() {
                return k1.g(q0Var, e1Var, str);
            }
        };
        za.j0 j0VarW = e1Var.u().W();
        List<i0.IdAndState> listR = j0VarW.r(str);
        if (listR.size() > 1) {
            throw new UnsupportedOperationException("Can't apply UPDATE policy to the chains of work.");
        }
        i0.IdAndState idAndState = (i0.IdAndState) kotlin.collections.u.u0(listR);
        if (idAndState == null) {
            aVar.invoke();
            return l30.j0.f45804a;
        }
        za.i0 i0VarI = j0VarW.i(idAndState.id);
        if (i0VarI == null) {
            throw new IllegalStateException("WorkSpec with " + idAndState.id + ", that matches a name \"" + str + "\", wasn't found");
        }
        if (!i0VarI.o()) {
            throw new UnsupportedOperationException("Can't update OneTimeWorker to Periodic Worker. Update operation must preserve worker's type.");
        }
        if (idAndState.state == o0.c.CANCELLED) {
            j0VarW.a(idAndState.id);
            aVar.invoke();
            return l30.j0.f45804a;
        }
        za.i0 i0VarE = za.i0.e(q0Var.getWorkSpec(), idAndState.id, null, null, null, null, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, null, 33554430, null);
        s sVarR = e1Var.r();
        kotlin.jvm.internal.s.h(sVarR, "getProcessor(...)");
        WorkDatabase workDatabaseU = e1Var.u();
        kotlin.jvm.internal.s.h(workDatabaseU, "getWorkDatabase(...)");
        androidx.work.a aVarN = e1Var.n();
        kotlin.jvm.internal.s.h(aVarN, "<get-configuration>(...)");
        List<u> listS = e1Var.s();
        kotlin.jvm.internal.s.h(listS, "getSchedulers(...)");
        h(sVarR, workDatabaseU, aVarN, listS, i0VarE, q0Var.c());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(ra.q0 q0Var, e1 e1Var, String str) {
        ab.g.b(new e0(e1Var, str, ra.j.KEEP, kotlin.collections.u.e(q0Var)));
        return l30.j0.f45804a;
    }

    private static final p0.b h(s sVar, final WorkDatabase workDatabase, androidx.work.a aVar, final List<? extends u> list, final za.i0 i0Var, final Set<String> set) {
        final String str = i0Var.id;
        final za.i0 i0VarI = workDatabase.W().i(str);
        if (i0VarI == null) {
            throw new IllegalArgumentException("Worker with " + str + " doesn't exist");
        }
        if (i0VarI.state.b()) {
            return p0.b.NOT_APPLIED;
        }
        if (i0VarI.o() ^ i0Var.o()) {
            z30.l lVar = new z30.l() { // from class: sa.i1
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return k1.i((za.i0) obj);
                }
            };
            throw new UnsupportedOperationException("Can't update " + ((String) lVar.invoke(i0VarI)) + " Worker to " + ((String) lVar.invoke(i0Var)) + " Worker. Update operation must preserve worker's type.");
        }
        final boolean zK = sVar.k(str);
        if (!zK) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((u) it.next()).a(str);
            }
        }
        workDatabase.O(new Runnable() { // from class: sa.j1
            @Override // java.lang.Runnable
            public final void run() {
                k1.j(workDatabase, i0VarI, i0Var, list, str, set, zK);
            }
        });
        if (!zK) {
            androidx.work.impl.a.f(aVar, workDatabase, list);
        }
        return zK ? p0.b.APPLIED_FOR_NEXT_RUN : p0.b.APPLIED_IMMEDIATELY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String i(za.i0 spec) {
        kotlin.jvm.internal.s.i(spec, "spec");
        return spec.o() ? "Periodic" : "OneTime";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(WorkDatabase workDatabase, za.i0 i0Var, za.i0 i0Var2, List list, String str, Set set, boolean z11) {
        za.j0 j0VarW = workDatabase.W();
        r1 r1VarX = workDatabase.X();
        za.i0 i0VarE = za.i0.e(i0Var2, null, i0Var.state, null, null, null, null, 0L, 0L, 0L, null, i0Var.runAttemptCount, null, 0L, i0Var.lastEnqueueTime, 0L, 0L, false, null, i0Var.getPeriodCount(), i0Var.getGeneration() + 1, i0Var.getNextScheduleTimeOverride(), i0Var.getNextScheduleTimeOverrideGeneration(), 0, null, null, 29613053, null);
        if (i0Var2.getNextScheduleTimeOverrideGeneration() == 1) {
            i0VarE.q(i0Var2.getNextScheduleTimeOverride());
            i0VarE.r(i0VarE.getNextScheduleTimeOverrideGeneration() + 1);
        }
        j0VarW.p(ab.h.d(list, i0VarE));
        r1VarX.b(str);
        r1VarX.d(str, set);
        if (z11) {
            return;
        }
        j0VarW.q(str, -1L);
        workDatabase.V().a(str);
    }
}
