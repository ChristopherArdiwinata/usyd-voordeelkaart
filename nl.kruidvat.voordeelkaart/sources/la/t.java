package la;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: TransitionManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static l f47184a = new la.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ThreadLocal<WeakReference<f2.a<ViewGroup, ArrayList<l>>>> f47185b = new ThreadLocal<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static ArrayList<ViewGroup> f47186c = new ArrayList<>();

    public static void a(ViewGroup viewGroup, l lVar) {
        if (f47186c.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        f47186c.add(viewGroup);
        if (lVar == null) {
            lVar = f47184a;
        }
        l lVarClone = lVar.clone();
        e(viewGroup, lVarClone);
        j.c(viewGroup, null);
        d(viewGroup, lVarClone);
    }

    public static v b(ViewGroup viewGroup, l lVar) {
        if (f47186c.contains(viewGroup) || !viewGroup.isLaidOut() || Build.VERSION.SDK_INT < 34) {
            return null;
        }
        if (!lVar.Q()) {
            throw new IllegalArgumentException("The Transition must support seeking.");
        }
        f47186c.add(viewGroup);
        l lVarClone = lVar.clone();
        w wVar = new w();
        wVar.F0(lVarClone);
        e(viewGroup, wVar);
        j.c(viewGroup, null);
        d(viewGroup, wVar);
        viewGroup.invalidate();
        return wVar.u();
    }

    static f2.a<ViewGroup, ArrayList<l>> c() {
        f2.a<ViewGroup, ArrayList<l>> aVar;
        WeakReference<f2.a<ViewGroup, ArrayList<l>>> weakReference = f47185b.get();
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            return aVar;
        }
        f2.a<ViewGroup, ArrayList<l>> aVar2 = new f2.a<>();
        f47185b.set(new WeakReference<>(aVar2));
        return aVar2;
    }

    private static void d(ViewGroup viewGroup, l lVar) {
        if (lVar == null || viewGroup == null) {
            return;
        }
        a aVar = new a(lVar, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    private static void e(ViewGroup viewGroup, l lVar) {
        ArrayList<l> arrayList = c().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<l> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().g0(viewGroup);
            }
        }
        if (lVar != null) {
            lVar.p(viewGroup, true);
        }
        j jVarB = j.b(viewGroup);
        if (jVarB != null) {
            jVarB.a();
        }
    }

    /* JADX INFO: compiled from: TransitionManager.java */
    private static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        l f47187a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ViewGroup f47188b;

        /* JADX INFO: renamed from: la.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TransitionManager.java */
        class C0695a extends s {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ f2.a f47189a;

            C0695a(f2.a aVar) {
                this.f47189a = aVar;
            }

            @Override // la.s, la.l.h
            public void f(l lVar) {
                ((ArrayList) this.f47189a.get(a.this.f47188b)).remove(lVar);
                lVar.j0(this);
            }
        }

        a(l lVar, ViewGroup viewGroup) {
            this.f47187a = lVar;
            this.f47188b = viewGroup;
        }

        private void a() {
            this.f47188b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f47188b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a();
            if (!t.f47186c.remove(this.f47188b)) {
                return true;
            }
            f2.a<ViewGroup, ArrayList<l>> aVarC = t.c();
            ArrayList<l> arrayList = aVarC.get(this.f47188b);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                aVarC.put(this.f47188b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f47187a);
            this.f47187a.c(new C0695a(aVarC));
            this.f47187a.p(this.f47188b, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((l) it.next()).l0(this.f47188b);
                }
            }
            this.f47187a.h0(this.f47188b);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            a();
            t.f47186c.remove(this.f47188b);
            ArrayList<l> arrayList = t.c().get(this.f47188b);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<l> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().l0(this.f47188b);
                }
            }
            this.f47187a.q(true);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
