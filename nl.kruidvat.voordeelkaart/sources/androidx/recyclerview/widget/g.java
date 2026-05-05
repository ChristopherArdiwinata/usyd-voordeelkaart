package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: DefaultItemAnimator.java */
/* JADX INFO: loaded from: classes3.dex */
public class g extends u {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static TimeInterpolator f8265s;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList<RecyclerView.g0> f8266h = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList<RecyclerView.g0> f8267i = new ArrayList<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList<j> f8268j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ArrayList<i> f8269k = new ArrayList<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    ArrayList<ArrayList<RecyclerView.g0>> f8270l = new ArrayList<>();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    ArrayList<ArrayList<j>> f8271m = new ArrayList<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    ArrayList<ArrayList<i>> f8272n = new ArrayList<>();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ArrayList<RecyclerView.g0> f8273o = new ArrayList<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ArrayList<RecyclerView.g0> f8274p = new ArrayList<>();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ArrayList<RecyclerView.g0> f8275q = new ArrayList<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    ArrayList<RecyclerView.g0> f8276r = new ArrayList<>();

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f8277a;

        a(ArrayList arrayList) {
            this.f8277a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (j jVar : this.f8277a) {
                g.this.S(jVar.f8311a, jVar.f8312b, jVar.f8313c, jVar.f8314d, jVar.f8315e);
            }
            this.f8277a.clear();
            g.this.f8271m.remove(this.f8277a);
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f8279a;

        b(ArrayList arrayList) {
            this.f8279a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f8279a.iterator();
            while (it.hasNext()) {
                g.this.R((i) it.next());
            }
            this.f8279a.clear();
            g.this.f8272n.remove(this.f8279a);
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f8281a;

        c(ArrayList arrayList) {
            this.f8281a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f8281a.iterator();
            while (it.hasNext()) {
                g.this.Q((RecyclerView.g0) it.next());
            }
            this.f8281a.clear();
            g.this.f8270l.remove(this.f8281a);
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.g0 f8283a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f8284b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f8285c;

        d(RecyclerView.g0 g0Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f8283a = g0Var;
            this.f8284b = viewPropertyAnimator;
            this.f8285c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f8284b.setListener(null);
            this.f8285c.setAlpha(1.0f);
            g.this.G(this.f8283a);
            g.this.f8275q.remove(this.f8283a);
            g.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g.this.H(this.f8283a);
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.g0 f8287a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f8288b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f8289c;

        e(RecyclerView.g0 g0Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.f8287a = g0Var;
            this.f8288b = view;
            this.f8289c = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f8288b.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f8289c.setListener(null);
            g.this.A(this.f8287a);
            g.this.f8273o.remove(this.f8287a);
            g.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g.this.B(this.f8287a);
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.g0 f8291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f8292b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f8293c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f8294d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f8295e;

        f(RecyclerView.g0 g0Var, int i11, View view, int i12, ViewPropertyAnimator viewPropertyAnimator) {
            this.f8291a = g0Var;
            this.f8292b = i11;
            this.f8293c = view;
            this.f8294d = i12;
            this.f8295e = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f8292b != 0) {
                this.f8293c.setTranslationX(0.0f);
            }
            if (this.f8294d != 0) {
                this.f8293c.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f8295e.setListener(null);
            g.this.E(this.f8291a);
            g.this.f8274p.remove(this.f8291a);
            g.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g.this.F(this.f8291a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class C0111g extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f8297a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f8298b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f8299c;

        C0111g(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f8297a = iVar;
            this.f8298b = viewPropertyAnimator;
            this.f8299c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f8298b.setListener(null);
            this.f8299c.setAlpha(1.0f);
            this.f8299c.setTranslationX(0.0f);
            this.f8299c.setTranslationY(0.0f);
            g.this.C(this.f8297a.f8305a, true);
            g.this.f8276r.remove(this.f8297a.f8305a);
            g.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g.this.D(this.f8297a.f8305a, true);
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class h extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f8301a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f8302b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f8303c;

        h(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f8301a = iVar;
            this.f8302b = viewPropertyAnimator;
            this.f8303c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f8302b.setListener(null);
            this.f8303c.setAlpha(1.0f);
            this.f8303c.setTranslationX(0.0f);
            this.f8303c.setTranslationY(0.0f);
            g.this.C(this.f8301a.f8306b, false);
            g.this.f8276r.remove(this.f8301a.f8306b);
            g.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g.this.D(this.f8301a.f8306b, false);
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    private static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.g0 f8311a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f8312b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f8313c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f8314d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f8315e;

        j(RecyclerView.g0 g0Var, int i11, int i12, int i13, int i14) {
            this.f8311a = g0Var;
            this.f8312b = i11;
            this.f8313c = i12;
            this.f8314d = i13;
            this.f8315e = i14;
        }
    }

    private void T(RecyclerView.g0 g0Var) {
        View view = g0Var.f8100a;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f8275q.add(g0Var);
        viewPropertyAnimatorAnimate.setDuration(o()).alpha(0.0f).setListener(new d(g0Var, viewPropertyAnimatorAnimate, view)).start();
    }

    private void W(List<i> list, RecyclerView.g0 g0Var) {
        for (int size = list.size() - 1; size >= 0; size--) {
            i iVar = list.get(size);
            if (Y(iVar, g0Var) && iVar.f8305a == null && iVar.f8306b == null) {
                list.remove(iVar);
            }
        }
    }

    private void X(i iVar) {
        RecyclerView.g0 g0Var = iVar.f8305a;
        if (g0Var != null) {
            Y(iVar, g0Var);
        }
        RecyclerView.g0 g0Var2 = iVar.f8306b;
        if (g0Var2 != null) {
            Y(iVar, g0Var2);
        }
    }

    private boolean Y(i iVar, RecyclerView.g0 g0Var) {
        boolean z11 = false;
        if (iVar.f8306b == g0Var) {
            iVar.f8306b = null;
        } else {
            if (iVar.f8305a != g0Var) {
                return false;
            }
            iVar.f8305a = null;
            z11 = true;
        }
        g0Var.f8100a.setAlpha(1.0f);
        g0Var.f8100a.setTranslationX(0.0f);
        g0Var.f8100a.setTranslationY(0.0f);
        C(g0Var, z11);
        return true;
    }

    private void Z(RecyclerView.g0 g0Var) {
        if (f8265s == null) {
            f8265s = new ValueAnimator().getInterpolator();
        }
        g0Var.f8100a.animate().setInterpolator(f8265s);
        j(g0Var);
    }

    void Q(RecyclerView.g0 g0Var) {
        View view = g0Var.f8100a;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f8273o.add(g0Var);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(l()).setListener(new e(g0Var, view, viewPropertyAnimatorAnimate)).start();
    }

    void R(i iVar) {
        RecyclerView.g0 g0Var = iVar.f8305a;
        View view = g0Var == null ? null : g0Var.f8100a;
        RecyclerView.g0 g0Var2 = iVar.f8306b;
        View view2 = g0Var2 != null ? g0Var2.f8100a : null;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(m());
            this.f8276r.add(iVar.f8305a);
            duration.translationX(iVar.f8309e - iVar.f8307c);
            duration.translationY(iVar.f8310f - iVar.f8308d);
            duration.alpha(0.0f).setListener(new C0111g(iVar, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.f8276r.add(iVar.f8306b);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(m()).alpha(1.0f).setListener(new h(iVar, viewPropertyAnimatorAnimate, view2)).start();
        }
    }

    void S(RecyclerView.g0 g0Var, int i11, int i12, int i13, int i14) {
        View view = g0Var.f8100a;
        int i15 = i13 - i11;
        int i16 = i14 - i12;
        if (i15 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i16 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f8274p.add(g0Var);
        viewPropertyAnimatorAnimate.setDuration(n()).setListener(new f(g0Var, i15, view, i16, viewPropertyAnimatorAnimate)).start();
    }

    void U(List<RecyclerView.g0> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).f8100a.animate().cancel();
        }
    }

    void V() {
        if (p()) {
            return;
        }
        i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public boolean g(@NonNull RecyclerView.g0 g0Var, @NonNull List<Object> list) {
        return !list.isEmpty() || super.g(g0Var, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void j(RecyclerView.g0 g0Var) {
        View view = g0Var.f8100a;
        view.animate().cancel();
        int size = this.f8268j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (this.f8268j.get(size).f8311a == g0Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                E(g0Var);
                this.f8268j.remove(size);
            }
        }
        W(this.f8269k, g0Var);
        if (this.f8266h.remove(g0Var)) {
            view.setAlpha(1.0f);
            G(g0Var);
        }
        if (this.f8267i.remove(g0Var)) {
            view.setAlpha(1.0f);
            A(g0Var);
        }
        for (int size2 = this.f8272n.size() - 1; size2 >= 0; size2--) {
            ArrayList<i> arrayList = this.f8272n.get(size2);
            W(arrayList, g0Var);
            if (arrayList.isEmpty()) {
                this.f8272n.remove(size2);
            }
        }
        for (int size3 = this.f8271m.size() - 1; size3 >= 0; size3--) {
            ArrayList<j> arrayList2 = this.f8271m.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (arrayList2.get(size4).f8311a == g0Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    E(g0Var);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.f8271m.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.f8270l.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.g0> arrayList3 = this.f8270l.get(size5);
            if (arrayList3.remove(g0Var)) {
                view.setAlpha(1.0f);
                A(g0Var);
                if (arrayList3.isEmpty()) {
                    this.f8270l.remove(size5);
                }
            }
        }
        this.f8275q.remove(g0Var);
        this.f8273o.remove(g0Var);
        this.f8276r.remove(g0Var);
        this.f8274p.remove(g0Var);
        V();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void k() {
        int size = this.f8268j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j jVar = this.f8268j.get(size);
            View view = jVar.f8311a.f8100a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            E(jVar.f8311a);
            this.f8268j.remove(size);
        }
        for (int size2 = this.f8266h.size() - 1; size2 >= 0; size2--) {
            G(this.f8266h.get(size2));
            this.f8266h.remove(size2);
        }
        int size3 = this.f8267i.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.g0 g0Var = this.f8267i.get(size3);
            g0Var.f8100a.setAlpha(1.0f);
            A(g0Var);
            this.f8267i.remove(size3);
        }
        for (int size4 = this.f8269k.size() - 1; size4 >= 0; size4--) {
            X(this.f8269k.get(size4));
        }
        this.f8269k.clear();
        if (p()) {
            for (int size5 = this.f8271m.size() - 1; size5 >= 0; size5--) {
                ArrayList<j> arrayList = this.f8271m.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    j jVar2 = arrayList.get(size6);
                    View view2 = jVar2.f8311a.f8100a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    E(jVar2.f8311a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f8271m.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f8270l.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.g0> arrayList2 = this.f8270l.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.g0 g0Var2 = arrayList2.get(size8);
                    g0Var2.f8100a.setAlpha(1.0f);
                    A(g0Var2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f8270l.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f8272n.size() - 1; size9 >= 0; size9--) {
                ArrayList<i> arrayList3 = this.f8272n.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    X(arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f8272n.remove(arrayList3);
                    }
                }
            }
            U(this.f8275q);
            U(this.f8274p);
            U(this.f8273o);
            U(this.f8276r);
            i();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public boolean p() {
        return (this.f8267i.isEmpty() && this.f8269k.isEmpty() && this.f8268j.isEmpty() && this.f8266h.isEmpty() && this.f8274p.isEmpty() && this.f8275q.isEmpty() && this.f8273o.isEmpty() && this.f8276r.isEmpty() && this.f8271m.isEmpty() && this.f8270l.isEmpty() && this.f8272n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void u() {
        boolean zIsEmpty = this.f8266h.isEmpty();
        boolean zIsEmpty2 = this.f8268j.isEmpty();
        boolean zIsEmpty3 = this.f8269k.isEmpty();
        boolean zIsEmpty4 = this.f8267i.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        Iterator<RecyclerView.g0> it = this.f8266h.iterator();
        while (it.hasNext()) {
            T(it.next());
        }
        this.f8266h.clear();
        if (!zIsEmpty2) {
            ArrayList<j> arrayList = new ArrayList<>();
            arrayList.addAll(this.f8268j);
            this.f8271m.add(arrayList);
            this.f8268j.clear();
            a aVar = new a(arrayList);
            if (zIsEmpty) {
                aVar.run();
            } else {
                ViewCompat.c0(arrayList.get(0).f8311a.f8100a, aVar, o());
            }
        }
        if (!zIsEmpty3) {
            ArrayList<i> arrayList2 = new ArrayList<>();
            arrayList2.addAll(this.f8269k);
            this.f8272n.add(arrayList2);
            this.f8269k.clear();
            b bVar = new b(arrayList2);
            if (zIsEmpty) {
                bVar.run();
            } else {
                ViewCompat.c0(arrayList2.get(0).f8305a.f8100a, bVar, o());
            }
        }
        if (zIsEmpty4) {
            return;
        }
        ArrayList<RecyclerView.g0> arrayList3 = new ArrayList<>();
        arrayList3.addAll(this.f8267i);
        this.f8270l.add(arrayList3);
        this.f8267i.clear();
        c cVar = new c(arrayList3);
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            cVar.run();
        } else {
            ViewCompat.c0(arrayList3.get(0).f8100a, cVar, (!zIsEmpty ? o() : 0L) + Math.max(!zIsEmpty2 ? n() : 0L, zIsEmpty3 ? 0L : m()));
        }
    }

    @Override // androidx.recyclerview.widget.u
    public boolean w(RecyclerView.g0 g0Var) {
        Z(g0Var);
        g0Var.f8100a.setAlpha(0.0f);
        this.f8267i.add(g0Var);
        return true;
    }

    @Override // androidx.recyclerview.widget.u
    public boolean x(RecyclerView.g0 g0Var, RecyclerView.g0 g0Var2, int i11, int i12, int i13, int i14) {
        if (g0Var == g0Var2) {
            return y(g0Var, i11, i12, i13, i14);
        }
        float translationX = g0Var.f8100a.getTranslationX();
        float translationY = g0Var.f8100a.getTranslationY();
        float alpha = g0Var.f8100a.getAlpha();
        Z(g0Var);
        int i15 = (int) ((i13 - i11) - translationX);
        int i16 = (int) ((i14 - i12) - translationY);
        g0Var.f8100a.setTranslationX(translationX);
        g0Var.f8100a.setTranslationY(translationY);
        g0Var.f8100a.setAlpha(alpha);
        if (g0Var2 != null) {
            Z(g0Var2);
            g0Var2.f8100a.setTranslationX(-i15);
            g0Var2.f8100a.setTranslationY(-i16);
            g0Var2.f8100a.setAlpha(0.0f);
        }
        this.f8269k.add(new i(g0Var, g0Var2, i11, i12, i13, i14));
        return true;
    }

    @Override // androidx.recyclerview.widget.u
    public boolean y(RecyclerView.g0 g0Var, int i11, int i12, int i13, int i14) {
        View view = g0Var.f8100a;
        int translationX = i11 + ((int) view.getTranslationX());
        int translationY = i12 + ((int) g0Var.f8100a.getTranslationY());
        Z(g0Var);
        int i15 = i13 - translationX;
        int i16 = i14 - translationY;
        if (i15 == 0 && i16 == 0) {
            E(g0Var);
            return false;
        }
        if (i15 != 0) {
            view.setTranslationX(-i15);
        }
        if (i16 != 0) {
            view.setTranslationY(-i16);
        }
        this.f8268j.add(new j(g0Var, translationX, translationY, i13, i14));
        return true;
    }

    @Override // androidx.recyclerview.widget.u
    public boolean z(RecyclerView.g0 g0Var) {
        Z(g0Var);
        this.f8266h.add(g0Var);
        return true;
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    private static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.g0 f8305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView.g0 f8306b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f8307c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f8308d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f8309e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f8310f;

        private i(RecyclerView.g0 g0Var, RecyclerView.g0 g0Var2) {
            this.f8305a = g0Var;
            this.f8306b = g0Var2;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f8305a + ", newHolder=" + this.f8306b + ", fromX=" + this.f8307c + ", fromY=" + this.f8308d + ", toX=" + this.f8309e + ", toY=" + this.f8310f + '}';
        }

        i(RecyclerView.g0 g0Var, RecyclerView.g0 g0Var2, int i11, int i12, int i13, int i14) {
            this(g0Var, g0Var2);
            this.f8307c = i11;
            this.f8308d = i12;
            this.f8309e = i13;
            this.f8310f = i14;
        }
    }
}
