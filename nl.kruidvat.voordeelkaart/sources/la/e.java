package la;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s0;
import j7.d;
import java.util.ArrayList;
import java.util.List;
import la.l;

/* JADX INFO: compiled from: FragmentTransitionSupport.java */
/* JADX INFO: loaded from: classes3.dex */
public class e extends s0 {

    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class a extends l.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Rect f47078a;

        a(Rect rect) {
            this.f47078a = rect;
        }
    }

    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class c extends s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f47083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f47084b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f47085c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ArrayList f47086d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Object f47087e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ArrayList f47088f;

        c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f47083a = obj;
            this.f47084b = arrayList;
            this.f47085c = obj2;
            this.f47086d = arrayList2;
            this.f47087e = obj3;
            this.f47088f = arrayList3;
        }

        @Override // la.s, la.l.h
        public void f(l lVar) {
            lVar.j0(this);
        }

        @Override // la.s, la.l.h
        public void l(l lVar) {
            Object obj = this.f47083a;
            if (obj != null) {
                e.this.E(obj, this.f47084b, null);
            }
            Object obj2 = this.f47085c;
            if (obj2 != null) {
                e.this.E(obj2, this.f47086d, null);
            }
            Object obj3 = this.f47087e;
            if (obj3 != null) {
                e.this.E(obj3, this.f47088f, null);
            }
        }
    }

    /* JADX INFO: renamed from: la.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class C0694e extends l.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Rect f47092a;

        C0694e(Rect rect) {
            this.f47092a = rect;
        }
    }

    public static /* synthetic */ void C(Runnable runnable, l lVar, Runnable runnable2) {
        if (runnable != null) {
            runnable.run();
        } else {
            lVar.cancel();
            runnable2.run();
        }
    }

    private static boolean D(l lVar) {
        return (s0.l(lVar.H()) && s0.l(lVar.J()) && s0.l(lVar.K())) ? false : true;
    }

    @Override // androidx.fragment.app.s0
    public void A(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        w wVar = (w) obj;
        if (wVar != null) {
            wVar.L().clear();
            wVar.L().addAll(arrayList2);
            E(wVar, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.s0
    public Object B(Object obj) {
        if (obj == null) {
            return null;
        }
        w wVar = new w();
        wVar.F0((l) obj);
        return wVar;
    }

    public void E(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        l lVar = (l) obj;
        int i11 = 0;
        if (lVar instanceof w) {
            w wVar = (w) lVar;
            int iI0 = wVar.I0();
            while (i11 < iI0) {
                E(wVar.H0(i11), arrayList, arrayList2);
                i11++;
            }
            return;
        }
        if (D(lVar)) {
            return;
        }
        List<View> listL = lVar.L();
        if (listL.size() == arrayList.size() && listL.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i11 < size) {
                lVar.d(arrayList2.get(i11));
                i11++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                lVar.k0(arrayList.get(size2));
            }
        }
    }

    @Override // androidx.fragment.app.s0
    public void a(Object obj, View view) {
        if (obj != null) {
            ((l) obj).d(view);
        }
    }

    @Override // androidx.fragment.app.s0
    public void b(Object obj, ArrayList<View> arrayList) {
        l lVar = (l) obj;
        if (lVar == null) {
            return;
        }
        int i11 = 0;
        if (lVar instanceof w) {
            w wVar = (w) lVar;
            int iI0 = wVar.I0();
            while (i11 < iI0) {
                b(wVar.H0(i11), arrayList);
                i11++;
            }
            return;
        }
        if (D(lVar) || !s0.l(lVar.L())) {
            return;
        }
        int size = arrayList.size();
        while (i11 < size) {
            lVar.d(arrayList.get(i11));
            i11++;
        }
    }

    @Override // androidx.fragment.app.s0
    public void c(Object obj) {
        ((v) obj).e();
    }

    @Override // androidx.fragment.app.s0
    public void d(Object obj, Runnable runnable) {
        ((v) obj).k(runnable);
    }

    @Override // androidx.fragment.app.s0
    public void e(ViewGroup viewGroup, Object obj) {
        t.a(viewGroup, (l) obj);
    }

    @Override // androidx.fragment.app.s0
    public boolean g(Object obj) {
        return obj instanceof l;
    }

    @Override // androidx.fragment.app.s0
    public Object h(Object obj) {
        if (obj != null) {
            return ((l) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.s0
    public Object j(ViewGroup viewGroup, Object obj) {
        return t.b(viewGroup, (l) obj);
    }

    @Override // androidx.fragment.app.s0
    public boolean m() {
        return true;
    }

    @Override // androidx.fragment.app.s0
    public boolean n(Object obj) {
        boolean zQ = ((l) obj).Q();
        if (!zQ) {
            Log.v("FragmentManager", "Predictive back not available for AndroidX Transition " + obj + ". Please enable seeking support for the designated transition by overriding isSeekingSupported().");
        }
        return zQ;
    }

    @Override // androidx.fragment.app.s0
    public Object o(Object obj, Object obj2, Object obj3) {
        l lVarQ0 = (l) obj;
        l lVar = (l) obj2;
        l lVar2 = (l) obj3;
        if (lVarQ0 != null && lVar != null) {
            lVarQ0 = new w().F0(lVarQ0).F0(lVar).Q0(1);
        } else if (lVarQ0 == null) {
            lVarQ0 = lVar != null ? lVar : null;
        }
        if (lVar2 == null) {
            return lVarQ0;
        }
        w wVar = new w();
        if (lVarQ0 != null) {
            wVar.F0(lVarQ0);
        }
        wVar.F0(lVar2);
        return wVar;
    }

    @Override // androidx.fragment.app.s0
    public Object p(Object obj, Object obj2, Object obj3) {
        w wVar = new w();
        if (obj != null) {
            wVar.F0((l) obj);
        }
        if (obj2 != null) {
            wVar.F0((l) obj2);
        }
        if (obj3 != null) {
            wVar.F0((l) obj3);
        }
        return wVar;
    }

    @Override // androidx.fragment.app.s0
    public void r(Object obj, View view, ArrayList<View> arrayList) {
        ((l) obj).c(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.s0
    public void s(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((l) obj).c(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.s0
    public void t(Object obj, float f11) {
        v vVar = (v) obj;
        if (vVar.a()) {
            long jB = (long) (f11 * vVar.b());
            if (jB == 0) {
                jB = 1;
            }
            if (jB == vVar.b()) {
                jB = vVar.b() - 1;
            }
            vVar.j(jB);
        }
    }

    @Override // androidx.fragment.app.s0
    public void u(Object obj, Rect rect) {
        if (obj != null) {
            ((l) obj).t0(new C0694e(rect));
        }
    }

    @Override // androidx.fragment.app.s0
    public void v(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            k(view, rect);
            ((l) obj).t0(new a(rect));
        }
    }

    @Override // androidx.fragment.app.s0
    public void w(Fragment fragment, Object obj, j7.d dVar, Runnable runnable) {
        x(fragment, obj, dVar, null, runnable);
    }

    @Override // androidx.fragment.app.s0
    public void x(Fragment fragment, Object obj, j7.d dVar, final Runnable runnable, final Runnable runnable2) {
        final l lVar = (l) obj;
        dVar.b(new d.a() { // from class: la.d
            @Override // j7.d.a
            public final void onCancel() {
                e.C(runnable, lVar, runnable2);
            }
        });
        lVar.c(new d(runnable2));
    }

    @Override // androidx.fragment.app.s0
    public void z(Object obj, View view, ArrayList<View> arrayList) {
        w wVar = (w) obj;
        List<View> listL = wVar.L();
        listL.clear();
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            s0.f(listL, arrayList.get(i11));
        }
        listL.add(view);
        arrayList.add(view);
        b(wVar, arrayList);
    }

    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class b implements l.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f47080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f47081b;

        b(View view, ArrayList arrayList) {
            this.f47080a = view;
            this.f47081b = arrayList;
        }

        @Override // la.l.h
        public void f(l lVar) {
            lVar.j0(this);
            this.f47080a.setVisibility(8);
            int size = this.f47081b.size();
            for (int i11 = 0; i11 < size; i11++) {
                ((View) this.f47081b.get(i11)).setVisibility(0);
            }
        }

        @Override // la.l.h
        public void l(l lVar) {
            lVar.j0(this);
            lVar.c(this);
        }

        @Override // la.l.h
        public void g(l lVar) {
        }

        @Override // la.l.h
        public void h(l lVar) {
        }

        @Override // la.l.h
        public void i(l lVar) {
        }
    }

    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class d implements l.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f47090a;

        d(Runnable runnable) {
            this.f47090a = runnable;
        }

        @Override // la.l.h
        public void f(l lVar) {
            this.f47090a.run();
        }

        @Override // la.l.h
        public void g(l lVar) {
        }

        @Override // la.l.h
        public void h(l lVar) {
        }

        @Override // la.l.h
        public void i(l lVar) {
        }

        @Override // la.l.h
        public void l(l lVar) {
        }
    }
}
