package ta;

import java.util.HashMap;
import java.util.Map;
import ra.j0;
import ra.w;
import sa.u;
import za.i0;

/* JADX INFO: compiled from: DelayedWorkTracker.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final String f71329e = w.i("DelayedWorkTracker");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final u f71330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j0 f71331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ra.b f71332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, Runnable> f71333d = new HashMap();

    /* JADX INFO: renamed from: ta.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DelayedWorkTracker.java */
    class RunnableC1086a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i0 f71334a;

        RunnableC1086a(i0 i0Var) {
            this.f71334a = i0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            w.e().a(a.f71329e, "Scheduling work " + this.f71334a.id);
            a.this.f71330a.d(this.f71334a);
        }
    }

    public a(u uVar, j0 j0Var, ra.b bVar) {
        this.f71330a = uVar;
        this.f71331b = j0Var;
        this.f71332c = bVar;
    }

    public void a(i0 i0Var, long j11) {
        Runnable runnableRemove = this.f71333d.remove(i0Var.id);
        if (runnableRemove != null) {
            this.f71331b.a(runnableRemove);
        }
        RunnableC1086a runnableC1086a = new RunnableC1086a(i0Var);
        this.f71333d.put(i0Var.id, runnableC1086a);
        this.f71331b.b(j11 - this.f71332c.a(), runnableC1086a);
    }

    public void b(String str) {
        Runnable runnableRemove = this.f71333d.remove(str);
        if (runnableRemove != null) {
            this.f71331b.a(runnableRemove);
        }
    }
}
