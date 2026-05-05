package sa;

import android.content.Context;
import android.os.PowerManager;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import sa.o1;
import za.WorkGenerationalId;

/* JADX INFO: compiled from: Processor.java */
/* JADX INFO: loaded from: classes3.dex */
public class s implements ya.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f67575l = ra.w.i("Processor");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f67577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.work.a f67578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private bb.b f67579d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WorkDatabase f67580e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Map<String, o1> f67582g = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, o1> f67581f = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Set<String> f67584i = new HashSet();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List<e> f67585j = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PowerManager.WakeLock f67576a = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Object f67586k = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Map<String, Set<x>> f67583h = new HashMap();

    public s(Context context, androidx.work.a aVar, bb.b bVar, WorkDatabase workDatabase) {
        this.f67577b = context;
        this.f67578c = aVar;
        this.f67579d = bVar;
        this.f67580e = workDatabase;
    }

    public static /* synthetic */ za.i0 b(s sVar, ArrayList arrayList, String str) {
        arrayList.addAll(sVar.f67580e.X().a(str));
        return sVar.f67580e.W().i(str);
    }

    public static /* synthetic */ void c(s sVar, WorkGenerationalId workGenerationalId, boolean z11) {
        synchronized (sVar.f67586k) {
            try {
                Iterator<e> it = sVar.f67585j.iterator();
                while (it.hasNext()) {
                    it.next().e(workGenerationalId, z11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void d(s sVar, com.google.common.util.concurrent.f fVar, o1 o1Var) {
        boolean zBooleanValue;
        sVar.getClass();
        try {
            zBooleanValue = ((Boolean) fVar.get()).booleanValue();
        } catch (InterruptedException | ExecutionException unused) {
            zBooleanValue = true;
        }
        sVar.l(o1Var, zBooleanValue);
    }

    private o1 f(String str) {
        o1 o1VarRemove = this.f67581f.remove(str);
        boolean z11 = o1VarRemove != null;
        if (!z11) {
            o1VarRemove = this.f67582g.remove(str);
        }
        this.f67583h.remove(str);
        if (z11) {
            q();
        }
        return o1VarRemove;
    }

    private o1 h(String str) {
        o1 o1Var = this.f67581f.get(str);
        return o1Var == null ? this.f67582g.get(str) : o1Var;
    }

    private static boolean i(String str, o1 o1Var, int i11) {
        if (o1Var == null) {
            ra.w.e().a(f67575l, "WorkerWrapper could not be found for " + str);
            return false;
        }
        o1Var.o(i11);
        ra.w.e().a(f67575l, "WorkerWrapper interrupted for " + str);
        return true;
    }

    private void l(o1 o1Var, boolean z11) {
        synchronized (this.f67586k) {
            try {
                WorkGenerationalId workGenerationalIdL = o1Var.l();
                String workSpecId = workGenerationalIdL.getWorkSpecId();
                if (h(workSpecId) == o1Var) {
                    f(workSpecId);
                }
                ra.w.e().a(f67575l, getClass().getSimpleName() + " " + workSpecId + " executed; reschedule = " + z11);
                Iterator<e> it = this.f67585j.iterator();
                while (it.hasNext()) {
                    it.next().e(workGenerationalIdL, z11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void n(final WorkGenerationalId workGenerationalId, final boolean z11) {
        this.f67579d.a().execute(new Runnable() { // from class: sa.r
            @Override // java.lang.Runnable
            public final void run() {
                s.c(this.f67572a, workGenerationalId, z11);
            }
        });
    }

    private void q() {
        synchronized (this.f67586k) {
            try {
                if (this.f67581f.isEmpty()) {
                    try {
                        this.f67577b.startService(androidx.work.impl.foreground.a.g(this.f67577b));
                    } catch (Throwable th2) {
                        ra.w.e().d(f67575l, "Unable to stop foreground service", th2);
                    }
                    PowerManager.WakeLock wakeLock = this.f67576a;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.f67576a = null;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // ya.a
    public void a(String str, ra.k kVar) {
        synchronized (this.f67586k) {
            try {
                ra.w.e().f(f67575l, "Moving WorkSpec (" + str + ") to the foreground");
                o1 o1VarRemove = this.f67582g.remove(str);
                if (o1VarRemove != null) {
                    if (this.f67576a == null) {
                        PowerManager.WakeLock wakeLockA = ab.z.a(this.f67577b, "ProcessorForegroundLck");
                        this.f67576a = wakeLockA;
                        wakeLockA.acquire();
                    }
                    this.f67581f.put(str, o1VarRemove);
                    b7.a.q(this.f67577b, androidx.work.impl.foreground.a.f(this.f67577b, o1VarRemove.l(), kVar));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void e(e eVar) {
        synchronized (this.f67586k) {
            this.f67585j.add(eVar);
        }
    }

    public za.i0 g(String str) {
        synchronized (this.f67586k) {
            try {
                o1 o1VarH = h(str);
                if (o1VarH == null) {
                    return null;
                }
                return o1VarH.getWorkSpec();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean j(String str) {
        boolean zContains;
        synchronized (this.f67586k) {
            zContains = this.f67584i.contains(str);
        }
        return zContains;
    }

    public boolean k(String str) {
        boolean z11;
        synchronized (this.f67586k) {
            z11 = h(str) != null;
        }
        return z11;
    }

    public void m(e eVar) {
        synchronized (this.f67586k) {
            this.f67585j.remove(eVar);
        }
    }

    public boolean o(x xVar, WorkerParameters.a aVar) throws Throwable {
        Throwable th2;
        WorkGenerationalId id2 = xVar.getId();
        final String workSpecId = id2.getWorkSpecId();
        final ArrayList arrayList = new ArrayList();
        za.i0 i0Var = (za.i0) this.f67580e.N(new Callable() { // from class: sa.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return s.b(this.f67561a, arrayList, workSpecId);
            }
        });
        if (i0Var == null) {
            ra.w.e().k(f67575l, "Didn't find WorkSpec for id " + id2);
            n(id2, false);
            return false;
        }
        synchronized (this.f67586k) {
            try {
                try {
                    try {
                        if (k(workSpecId)) {
                            Set<x> set = this.f67583h.get(workSpecId);
                            if (set.iterator().next().getId().getGeneration() == id2.getGeneration()) {
                                set.add(xVar);
                                ra.w.e().a(f67575l, "Work " + id2 + " is already enqueued for processing");
                            } else {
                                n(id2, false);
                            }
                            return false;
                        }
                        if (i0Var.getGeneration() != id2.getGeneration()) {
                            n(id2, false);
                            return false;
                        }
                        final o1 o1VarA = new o1.a(this.f67577b, this.f67578c, this.f67579d, this, this.f67580e, i0Var, arrayList).k(aVar).a();
                        final com.google.common.util.concurrent.f<Boolean> fVarQ = o1VarA.q();
                        fVarQ.h(new Runnable() { // from class: sa.q
                            @Override // java.lang.Runnable
                            public final void run() {
                                s.d(this.f67566a, fVarQ, o1VarA);
                            }
                        }, this.f67579d.a());
                        this.f67582g.put(workSpecId, o1VarA);
                        HashSet hashSet = new HashSet();
                        hashSet.add(xVar);
                        this.f67583h.put(workSpecId, hashSet);
                        ra.w.e().a(f67575l, getClass().getSimpleName() + ": processing " + id2);
                        return true;
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            th2 = th;
            throw th2;
        }
    }

    public boolean p(String str, int i11) {
        o1 o1VarF;
        synchronized (this.f67586k) {
            ra.w.e().a(f67575l, "Processor cancelling " + str);
            this.f67584i.add(str);
            o1VarF = f(str);
        }
        return i(str, o1VarF, i11);
    }

    public boolean r(x xVar, int i11) {
        o1 o1VarF;
        String workSpecId = xVar.getId().getWorkSpecId();
        synchronized (this.f67586k) {
            o1VarF = f(workSpecId);
        }
        return i(workSpecId, o1VarF, i11);
    }

    public boolean s(x xVar, int i11) {
        String workSpecId = xVar.getId().getWorkSpecId();
        synchronized (this.f67586k) {
            try {
                if (this.f67581f.get(workSpecId) == null) {
                    Set<x> set = this.f67583h.get(workSpecId);
                    if (set != null && set.contains(xVar)) {
                        return i(workSpecId, f(workSpecId), i11);
                    }
                    return false;
                }
                ra.w.e().a(f67575l, "Ignored stopWork. WorkerWrapper " + workSpecId + " is in foreground");
                return false;
            } finally {
            }
        }
    }
}
