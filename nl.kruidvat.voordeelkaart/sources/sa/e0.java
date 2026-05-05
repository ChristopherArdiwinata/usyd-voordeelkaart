package sa;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: WorkContinuationImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class e0 extends ra.n0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f67460j = ra.w.i("WorkContinuationImpl");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e1 f67461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f67462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ra.j f67463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<? extends ra.q0> f67464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<String> f67465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<String> f67466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<e0> f67467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f67468h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ra.a0 f67469i;

    public e0(e1 e1Var, List<? extends ra.q0> list) {
        this(e1Var, null, ra.j.KEEP, list, null);
    }

    public static /* synthetic */ l30.j0 a(e0 e0Var) {
        e0Var.getClass();
        ab.g.b(e0Var);
        return l30.j0.f45804a;
    }

    private static boolean j(e0 e0Var, Set<String> set) {
        set.addAll(e0Var.d());
        Set<String> setM = m(e0Var);
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            if (setM.contains(it.next())) {
                return true;
            }
        }
        List<e0> listF = e0Var.f();
        if (listF != null && !listF.isEmpty()) {
            Iterator<e0> it2 = listF.iterator();
            while (it2.hasNext()) {
                if (j(it2.next(), set)) {
                    return true;
                }
            }
        }
        set.removeAll(e0Var.d());
        return false;
    }

    public static Set<String> m(e0 e0Var) {
        HashSet hashSet = new HashSet();
        List<e0> listF = e0Var.f();
        if (listF != null && !listF.isEmpty()) {
            Iterator<e0> it = listF.iterator();
            while (it.hasNext()) {
                hashSet.addAll(it.next().d());
            }
        }
        return hashSet;
    }

    public ra.a0 b() {
        if (this.f67468h) {
            ra.w.e().k(f67460j, "Already enqueued work ids (" + TextUtils.join(", ", this.f67465e) + ")");
        } else {
            this.f67469i = ra.e0.c(this.f67461a.n().getTracer(), "EnqueueRunnable_" + c().name(), this.f67461a.v().c(), new z30.a() { // from class: sa.d0
                @Override // z30.a
                public final Object invoke() {
                    return e0.a(this.f67458a);
                }
            });
        }
        return this.f67469i;
    }

    public ra.j c() {
        return this.f67463c;
    }

    public List<String> d() {
        return this.f67465e;
    }

    public String e() {
        return this.f67462b;
    }

    public List<e0> f() {
        return this.f67467g;
    }

    public List<? extends ra.q0> g() {
        return this.f67464d;
    }

    public e1 h() {
        return this.f67461a;
    }

    public boolean i() {
        return j(this, new HashSet());
    }

    public boolean k() {
        return this.f67468h;
    }

    public void l() {
        this.f67468h = true;
    }

    public e0(e1 e1Var, String str, ra.j jVar, List<? extends ra.q0> list) {
        this(e1Var, str, jVar, list, null);
    }

    public e0(e1 e1Var, String str, ra.j jVar, List<? extends ra.q0> list, List<e0> list2) {
        this.f67461a = e1Var;
        this.f67462b = str;
        this.f67463c = jVar;
        this.f67464d = list;
        this.f67467g = list2;
        this.f67465e = new ArrayList(list.size());
        this.f67466f = new ArrayList();
        if (list2 != null) {
            Iterator<e0> it = list2.iterator();
            while (it.hasNext()) {
                this.f67466f.addAll(it.next().f67466f);
            }
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (jVar == ra.j.REPLACE && list.get(i11).getWorkSpec().getNextScheduleTimeOverride() != Long.MAX_VALUE) {
                throw new IllegalArgumentException("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
            }
            String strB = list.get(i11).b();
            this.f67465e.add(strB);
            this.f67466f.add(strB);
        }
    }
}
