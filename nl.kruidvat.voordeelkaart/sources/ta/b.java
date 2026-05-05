package ta;

import ab.t;
import android.content.Context;
import android.text.TextUtils;
import f70.b2;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import ra.j0;
import ra.o0;
import ra.w;
import sa.a1;
import sa.e;
import sa.s;
import sa.u;
import sa.x;
import sa.y;
import va.b;
import va.i;
import va.m;
import xa.n;
import za.WorkGenerationalId;
import za.i0;
import za.p1;

/* JADX INFO: compiled from: GreedyScheduler.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements u, i, e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f71336o = w.i("GreedyScheduler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f71337a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ta.a f71339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f71340d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final s f71343g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a1 f71344h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final androidx.work.a f71345i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    Boolean f71347k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final m f71348l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final bb.b f71349m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final d f71350n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<WorkGenerationalId, b2> f71338b = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f71341e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final y f71342f = y.a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map<WorkGenerationalId, C1087b> f71346j = new HashMap();

    /* JADX INFO: renamed from: ta.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GreedyScheduler.java */
    private static class C1087b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f71351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f71352b;

        private C1087b(int i11, long j11) {
            this.f71351a = i11;
            this.f71352b = j11;
        }
    }

    public b(Context context, androidx.work.a aVar, n nVar, s sVar, a1 a1Var, bb.b bVar) {
        this.f71337a = context;
        j0 runnableScheduler = aVar.getRunnableScheduler();
        this.f71339c = new ta.a(this, runnableScheduler, aVar.getClock());
        this.f71350n = new d(runnableScheduler, a1Var);
        this.f71349m = bVar;
        this.f71348l = new m(nVar);
        this.f71345i = aVar;
        this.f71343g = sVar;
        this.f71344h = a1Var;
    }

    private void f() {
        this.f71347k = Boolean.valueOf(t.b(this.f71337a, this.f71345i));
    }

    private void g() {
        if (this.f71340d) {
            return;
        }
        this.f71343g.e(this);
        this.f71340d = true;
    }

    private void h(WorkGenerationalId workGenerationalId) {
        b2 b2VarRemove;
        synchronized (this.f71341e) {
            b2VarRemove = this.f71338b.remove(workGenerationalId);
        }
        if (b2VarRemove != null) {
            w.e().a(f71336o, "Stopping tracking for " + workGenerationalId);
            b2VarRemove.k(null);
        }
    }

    private long i(i0 i0Var) {
        long jMax;
        synchronized (this.f71341e) {
            try {
                WorkGenerationalId workGenerationalIdA = p1.a(i0Var);
                C1087b c1087b = this.f71346j.get(workGenerationalIdA);
                if (c1087b == null) {
                    c1087b = new C1087b(i0Var.runAttemptCount, this.f71345i.getClock().a());
                    this.f71346j.put(workGenerationalIdA, c1087b);
                }
                jMax = c1087b.f71352b + (((long) Math.max((i0Var.runAttemptCount - c1087b.f71351a) - 5, 0)) * 30000);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return jMax;
    }

    @Override // sa.u
    public void a(String str) {
        if (this.f71347k == null) {
            f();
        }
        if (!this.f71347k.booleanValue()) {
            w.e().f(f71336o, "Ignoring schedule request in non-main process");
            return;
        }
        g();
        w.e().a(f71336o, "Cancelling work ID " + str);
        ta.a aVar = this.f71339c;
        if (aVar != null) {
            aVar.b(str);
        }
        for (x xVar : this.f71342f.remove(str)) {
            this.f71350n.b(xVar);
            this.f71344h.c(xVar);
        }
    }

    @Override // va.i
    public void b(i0 i0Var, va.b bVar) {
        WorkGenerationalId workGenerationalIdA = p1.a(i0Var);
        if (bVar instanceof b.a) {
            if (this.f71342f.e(workGenerationalIdA)) {
                return;
            }
            w.e().a(f71336o, "Constraints met: Scheduling work ID " + workGenerationalIdA);
            x xVarF = this.f71342f.f(workGenerationalIdA);
            this.f71350n.c(xVarF);
            this.f71344h.d(xVarF);
            return;
        }
        w.e().a(f71336o, "Constraints not met: Cancelling work ID " + workGenerationalIdA);
        x xVarB = this.f71342f.b(workGenerationalIdA);
        if (xVarB != null) {
            this.f71350n.b(xVarB);
            this.f71344h.b(xVarB, ((b.ConstraintsNotMet) bVar).getReason());
        }
    }

    @Override // sa.u
    public boolean c() {
        return false;
    }

    @Override // sa.u
    public void d(i0... i0VarArr) {
        if (this.f71347k == null) {
            f();
        }
        if (!this.f71347k.booleanValue()) {
            w.e().f(f71336o, "Ignoring schedule request in a secondary process");
            return;
        }
        g();
        HashSet<i0> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (i0 i0Var : i0VarArr) {
            if (!this.f71342f.e(p1.a(i0Var))) {
                long jMax = Math.max(i0Var.c(), i(i0Var));
                long jA = this.f71345i.getClock().a();
                if (i0Var.state == o0.c.ENQUEUED) {
                    if (jA < jMax) {
                        ta.a aVar = this.f71339c;
                        if (aVar != null) {
                            aVar.a(i0Var, jMax);
                        }
                    } else if (i0Var.m()) {
                        ra.d dVar = i0Var.constraints;
                        if (dVar.getRequiresDeviceIdle()) {
                            w.e().a(f71336o, "Ignoring " + i0Var + ". Requires device idle.");
                        } else if (dVar.g()) {
                            w.e().a(f71336o, "Ignoring " + i0Var + ". Requires ContentUri triggers.");
                        } else {
                            hashSet.add(i0Var);
                            hashSet2.add(i0Var.id);
                        }
                    } else if (!this.f71342f.e(p1.a(i0Var))) {
                        w.e().a(f71336o, "Starting work for " + i0Var.id);
                        x xVarD = this.f71342f.d(i0Var);
                        this.f71350n.c(xVarD);
                        this.f71344h.d(xVarD);
                    }
                }
            }
        }
        synchronized (this.f71341e) {
            try {
                if (!hashSet.isEmpty()) {
                    w.e().a(f71336o, "Starting tracking for " + TextUtils.join(",", hashSet2));
                    for (i0 i0Var2 : hashSet) {
                        WorkGenerationalId workGenerationalIdA = p1.a(i0Var2);
                        if (!this.f71338b.containsKey(workGenerationalIdA)) {
                            this.f71338b.put(workGenerationalIdA, va.n.c(this.f71348l, i0Var2, this.f71349m.b(), this));
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // sa.e
    public void e(WorkGenerationalId workGenerationalId, boolean z11) {
        x xVarB = this.f71342f.b(workGenerationalId);
        if (xVarB != null) {
            this.f71350n.b(xVarB);
        }
        h(workGenerationalId);
        if (z11) {
            return;
        }
        synchronized (this.f71341e) {
            this.f71346j.remove(workGenerationalId);
        }
    }
}
