package sa;

import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.work.a;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.ForceStopRunnable;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import ra.w;
import za.WorkGenerationalId;

/* JADX INFO: compiled from: WorkManagerImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class e1 extends ra.p0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f67470m = ra.w.i("WorkManagerImpl");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static e1 f67471n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static e1 f67472o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Object f67473p = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f67474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.work.a f67475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WorkDatabase f67476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private bb.b f67477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<u> f67478f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private s f67479g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ab.s f67480h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f67481i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private BroadcastReceiver.PendingResult f67482j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final xa.n f67483k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final f70.o0 f67484l;

    /* JADX INFO: compiled from: WorkManagerImpl.java */
    static class a {
        static boolean a(Context context) {
            return context.isDeviceProtectedStorage();
        }
    }

    public e1(Context context, androidx.work.a aVar, bb.b bVar, WorkDatabase workDatabase, List<u> list, s sVar, xa.n nVar) {
        Context applicationContext = context.getApplicationContext();
        if (a.a(applicationContext)) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        ra.w.h(new w.a(aVar.getMinimumLoggingLevel()));
        this.f67474b = applicationContext;
        this.f67477e = bVar;
        this.f67476d = workDatabase;
        this.f67479g = sVar;
        this.f67483k = nVar;
        this.f67475c = aVar;
        this.f67478f = list;
        f70.o0 o0VarF = androidx.work.impl.b.f(bVar);
        this.f67484l = o0VarF;
        this.f67480h = new ab.s(this.f67476d);
        androidx.work.impl.a.e(list, this.f67479g, bVar.c(), this.f67476d, aVar);
        this.f67477e.d(new ForceStopRunnable(applicationContext, this));
        c0.c(o0VarF, this.f67474b, aVar, workDatabase);
    }

    public static void i(Context context, androidx.work.a aVar) {
        synchronized (f67473p) {
            try {
                e1 e1Var = f67471n;
                if (e1Var != null && f67472o != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (e1Var == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (f67472o == null) {
                        f67472o = androidx.work.impl.b.c(applicationContext, aVar);
                    }
                    f67471n = f67472o;
                }
            } finally {
            }
        }
    }

    public static /* synthetic */ l30.j0 j(e1 e1Var) {
        ua.f.b(e1Var.m());
        e1Var.u().W().o();
        androidx.work.impl.a.f(e1Var.n(), e1Var.u(), e1Var.s());
        return l30.j0.f45804a;
    }

    @Deprecated
    public static e1 o() {
        synchronized (f67473p) {
            try {
                e1 e1Var = f67471n;
                if (e1Var != null) {
                    return e1Var;
                }
                return f67472o;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static e1 p(Context context) {
        e1 e1VarO;
        synchronized (f67473p) {
            try {
                e1VarO = o();
                if (e1VarO == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (!(applicationContext instanceof a.c)) {
                        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                    }
                    i(applicationContext, ((a.c) applicationContext).a());
                    e1VarO = p(applicationContext);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return e1VarO;
    }

    @Override // ra.p0
    public ra.a0 a(String str) {
        return ab.f.i(str, this);
    }

    @Override // ra.p0
    public ra.a0 b(List<? extends ra.q0> list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        return new e0(this, list).b();
    }

    @Override // ra.p0
    public ra.a0 d(String str, ra.i iVar, ra.g0 g0Var) {
        return iVar == ra.i.UPDATE ? k1.e(this, str, g0Var) : l(str, iVar, g0Var).b();
    }

    @Override // ra.p0
    public ra.a0 e(String str, ra.j jVar, List<ra.z> list) {
        return new e0(this, str, jVar, list).b();
    }

    @Override // ra.p0
    public com.google.common.util.concurrent.f<List<ra.o0>> h(String str) {
        return ab.x.c(this.f67476d, this.f67477e, str);
    }

    public ra.a0 k(UUID uuid) {
        return ab.f.f(uuid, this);
    }

    public e0 l(String str, ra.i iVar, ra.g0 g0Var) {
        return new e0(this, str, iVar == ra.i.KEEP ? ra.j.KEEP : ra.j.REPLACE, Collections.singletonList(g0Var));
    }

    public Context m() {
        return this.f67474b;
    }

    public androidx.work.a n() {
        return this.f67475c;
    }

    public ab.s q() {
        return this.f67480h;
    }

    public s r() {
        return this.f67479g;
    }

    public List<u> s() {
        return this.f67478f;
    }

    public xa.n t() {
        return this.f67483k;
    }

    public WorkDatabase u() {
        return this.f67476d;
    }

    public bb.b v() {
        return this.f67477e;
    }

    public void w() {
        synchronized (f67473p) {
            try {
                this.f67481i = true;
                BroadcastReceiver.PendingResult pendingResult = this.f67482j;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f67482j = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void x() {
        ra.m0.a(n().getTracer(), "ReschedulingWork", new z30.a() { // from class: sa.d1
            @Override // z30.a
            public final Object invoke() {
                return e1.j(this.f67459a);
            }
        });
    }

    public void y(BroadcastReceiver.PendingResult pendingResult) {
        synchronized (f67473p) {
            try {
                BroadcastReceiver.PendingResult pendingResult2 = this.f67482j;
                if (pendingResult2 != null) {
                    pendingResult2.finish();
                }
                this.f67482j = pendingResult;
                if (this.f67481i) {
                    pendingResult.finish();
                    this.f67482j = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void z(WorkGenerationalId workGenerationalId, int i11) {
        this.f67477e.d(new ab.y(this.f67479g, new x(workGenerationalId), true, i11));
    }
}
