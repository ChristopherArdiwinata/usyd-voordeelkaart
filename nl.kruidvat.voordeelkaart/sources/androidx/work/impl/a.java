package androidx.work.impl;

import ab.r;
import android.content.Context;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import ra.w;
import sa.e;
import sa.s;
import sa.u;
import ua.f;
import za.WorkGenerationalId;
import za.i0;
import za.j0;

/* JADX INFO: compiled from: Schedulers.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f8717a = w.i("Schedulers");

    public static /* synthetic */ void b(List list, WorkGenerationalId workGenerationalId, androidx.work.a aVar, WorkDatabase workDatabase) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((u) it.next()).a(workGenerationalId.getWorkSpecId());
        }
        f(aVar, workDatabase, list);
    }

    static u c(Context context, WorkDatabase workDatabase, androidx.work.a aVar) {
        f fVar = new f(context, workDatabase, aVar);
        r.c(context, SystemJobService.class, true);
        w.e().a(f8717a, "Created SystemJobScheduler and enabled SystemJobService");
        return fVar;
    }

    private static void d(j0 j0Var, ra.b bVar, List<i0> list) {
        if (list.size() > 0) {
            long jA = bVar.a();
            Iterator<i0> it = list.iterator();
            while (it.hasNext()) {
                j0Var.q(it.next().id, jA);
            }
        }
    }

    public static void e(final List<u> list, s sVar, final Executor executor, final WorkDatabase workDatabase, final androidx.work.a aVar) {
        sVar.e(new e() { // from class: sa.v
            @Override // sa.e
            public final void e(WorkGenerationalId workGenerationalId, boolean z11) {
                executor.execute(new Runnable() { // from class: sa.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.work.impl.a.b(list, workGenerationalId, aVar, workDatabase);
                    }
                });
            }
        });
    }

    public static void f(androidx.work.a aVar, WorkDatabase workDatabase, List<u> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        j0 j0VarW = workDatabase.W();
        workDatabase.h();
        try {
            List<i0> listX = j0VarW.x();
            d(j0VarW, aVar.getClock(), listX);
            List<i0> listT = j0VarW.t(aVar.getMaxSchedulerLimit());
            d(j0VarW, aVar.getClock(), listT);
            if (listX != null) {
                listT.addAll(listX);
            }
            List<i0> listN = j0VarW.n(200);
            workDatabase.P();
            workDatabase.p();
            if (listT.size() > 0) {
                i0[] i0VarArr = (i0[]) listT.toArray(new i0[listT.size()]);
                for (u uVar : list) {
                    if (uVar.c()) {
                        uVar.d(i0VarArr);
                    }
                }
            }
            if (listN.size() > 0) {
                i0[] i0VarArr2 = (i0[]) listN.toArray(new i0[listN.size()]);
                for (u uVar2 : list) {
                    if (!uVar2.c()) {
                        uVar2.d(i0VarArr2);
                    }
                }
            }
        } catch (Throwable th2) {
            workDatabase.p();
            throw th2;
        }
    }
}
