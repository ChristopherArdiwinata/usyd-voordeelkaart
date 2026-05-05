package la;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.os.Build;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import androidx.core.util.Consumer;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import la.l;
import x7.e;

/* JADX INFO: compiled from: Transition.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class l implements Cloneable {
    private ArrayList<y> A;
    private h[] B;
    private e X;
    private f2.a<String, String> Y;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    long f47139d1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    g f47154s1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    long f47156x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ArrayList<y> f47157y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private static final Animator[] f47134y1 = new Animator[0];
    private static final int[] W1 = {2, 1, 3, 4};
    private static final la.g X1 = new a();
    private static ThreadLocal<f2.a<Animator, d>> Y1 = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f47135a = getClass().getName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f47136b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f47137c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TimeInterpolator f47138d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList<Integer> f47140e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ArrayList<View> f47141f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<String> f47142g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList<Class<?>> f47143h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList<Integer> f47144i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList<View> f47145j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ArrayList<Class<?>> f47146k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ArrayList<String> f47147l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ArrayList<Integer> f47148m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ArrayList<View> f47149n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ArrayList<Class<?>> f47150o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private z f47151p = new z();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private z f47152q = new z();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    w f47153r = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int[] f47155x = W1;
    boolean C = false;
    ArrayList<Animator> D = new ArrayList<>();
    private Animator[] E = f47134y1;
    int F = 0;
    private boolean H = false;
    boolean L = false;
    private l M = null;
    private ArrayList<h> N = null;
    ArrayList<Animator> Q = new ArrayList<>();
    private la.g Z = X1;

    /* JADX INFO: compiled from: Transition.java */
    class a extends la.g {
        a() {
        }

        @Override // la.g
        public Path a(float f11, float f12, float f13, float f14) {
            Path path = new Path();
            path.moveTo(f11, f12);
            path.lineTo(f13, f14);
            return path;
        }
    }

    /* JADX INFO: compiled from: Transition.java */
    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f2.a f47158a;

        b(f2.a aVar) {
            this.f47158a = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f47158a.remove(animator);
            l.this.D.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            l.this.D.add(animator);
        }
    }

    /* JADX INFO: compiled from: Transition.java */
    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            l.this.v();
            animator.removeListener(this);
        }
    }

    /* JADX INFO: compiled from: Transition.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        View f47161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f47162b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        y f47163c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        WindowId f47164d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        l f47165e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Animator f47166f;

        d(View view, String str, l lVar, WindowId windowId, y yVar, Animator animator) {
            this.f47161a = view;
            this.f47162b = str;
            this.f47163c = yVar;
            this.f47164d = windowId;
            this.f47165e = lVar;
            this.f47166f = animator;
        }
    }

    /* JADX INFO: compiled from: Transition.java */
    public static abstract class e {
    }

    /* JADX INFO: compiled from: Transition.java */
    private static class f {
        static long a(Animator animator) {
            return animator.getTotalDuration();
        }

        static void b(Animator animator, long j11) {
            ((AnimatorSet) animator).setCurrentPlayTime(j11);
        }
    }

    /* JADX INFO: compiled from: Transition.java */
    class g extends s implements v, e.r {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f47170d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f47171e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private x7.i f47173g;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Runnable f47176j;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f47167a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ArrayList<Consumer<v>> f47168b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ArrayList<Consumer<v>> f47169c = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f47172f = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Consumer<v>[] f47174h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final a0 f47175i = new a0();

        g() {
        }

        public static /* synthetic */ void n(g gVar, x7.e eVar, boolean z11, float f11, float f12) {
            if (z11) {
                gVar.getClass();
                return;
            }
            if (f11 >= 1.0f) {
                l.this.e0(i.f47179b, false);
                return;
            }
            long jB = gVar.b();
            l lVarH0 = ((w) l.this).H0(0);
            l lVar = lVarH0.M;
            lVarH0.M = null;
            l.this.q0(-1L, gVar.f47167a);
            l.this.q0(jB, -1L);
            gVar.f47167a = jB;
            Runnable runnable = gVar.f47176j;
            if (runnable != null) {
                runnable.run();
            }
            l.this.Q.clear();
            if (lVar != null) {
                lVar.e0(i.f47179b, true);
            }
        }

        private void o() {
            ArrayList<Consumer<v>> arrayList = this.f47169c;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            int size = this.f47169c.size();
            if (this.f47174h == null) {
                this.f47174h = new Consumer[size];
            }
            Consumer<v>[] consumerArr = (Consumer[]) this.f47169c.toArray(this.f47174h);
            this.f47174h = null;
            for (int i11 = 0; i11 < size; i11++) {
                consumerArr[i11].accept(this);
                consumerArr[i11] = null;
            }
            this.f47174h = consumerArr;
        }

        private void p() {
            if (this.f47173g != null) {
                return;
            }
            this.f47175i.a(AnimationUtils.currentAnimationTimeMillis(), this.f47167a);
            this.f47173g = new x7.i(new x7.g());
            x7.j jVar = new x7.j();
            jVar.f(1.0f);
            jVar.h(200.0f);
            this.f47173g.x(jVar);
            this.f47173g.n(this.f47167a);
            this.f47173g.c(this);
            this.f47173g.o(this.f47175i.b());
            this.f47173g.j(b() + 1);
            this.f47173g.k(-1.0f);
            this.f47173g.l(4.0f);
            this.f47173g.b(new e.q() { // from class: la.m
                @Override // x7.e.q
                public final void a(x7.e eVar, boolean z11, float f11, float f12) {
                    l.g.n(this.f47183a, eVar, z11, f11, f12);
                }
            });
        }

        @Override // la.v
        public boolean a() {
            return this.f47170d;
        }

        @Override // la.v
        public long b() {
            return l.this.M();
        }

        @Override // la.v
        public void e() {
            if (this.f47170d) {
                p();
                this.f47173g.t(b() + 1);
            } else {
                this.f47172f = 1;
                this.f47176j = null;
            }
        }

        @Override // la.s, la.l.h
        public void h(l lVar) {
            this.f47171e = true;
        }

        @Override // la.v
        public void j(long j11) {
            if (this.f47173g != null) {
                throw new IllegalStateException("setCurrentPlayTimeMillis() called after animation has been started");
            }
            if (j11 == this.f47167a || !a()) {
                return;
            }
            if (!this.f47171e) {
                if (j11 != 0 || this.f47167a <= 0) {
                    long jB = b();
                    if (j11 == jB && this.f47167a < jB) {
                        j11 = 1 + jB;
                    }
                } else {
                    j11 = -1;
                }
                long j12 = this.f47167a;
                if (j11 != j12) {
                    l.this.q0(j11, j12);
                    this.f47167a = j11;
                }
            }
            o();
            this.f47175i.a(AnimationUtils.currentAnimationTimeMillis(), j11);
        }

        @Override // la.v
        public void k(Runnable runnable) {
            this.f47176j = runnable;
            if (!this.f47170d) {
                this.f47172f = 2;
            } else {
                p();
                this.f47173g.t(0.0f);
            }
        }

        @Override // x7.e.r
        public void m(x7.e eVar, float f11, float f12) {
            long jMax = Math.max(-1L, Math.min(b() + 1, Math.round(f11)));
            l.this.q0(jMax, this.f47167a);
            this.f47167a = jMax;
            o();
        }

        void q() {
            long j11 = b() == 0 ? 1L : 0L;
            l.this.q0(j11, this.f47167a);
            this.f47167a = j11;
        }

        public void r() {
            this.f47170d = true;
            ArrayList<Consumer<v>> arrayList = this.f47168b;
            if (arrayList != null) {
                this.f47168b = null;
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    arrayList.get(i11).accept(this);
                }
            }
            o();
            int i12 = this.f47172f;
            if (i12 == 1) {
                this.f47172f = 0;
                e();
            } else if (i12 == 2) {
                this.f47172f = 0;
                k(this.f47176j);
            }
        }
    }

    /* JADX INFO: compiled from: Transition.java */
    public interface h {
        default void c(l lVar, boolean z11) {
            l(lVar);
        }

        default void d(l lVar, boolean z11) {
            f(lVar);
        }

        void f(l lVar);

        void g(l lVar);

        void h(l lVar);

        void i(l lVar);

        void l(l lVar);
    }

    /* JADX INFO: compiled from: Transition.java */
    interface i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f47178a = new i() { // from class: la.n
            @Override // la.l.i
            public final void b(l.h hVar, l lVar, boolean z11) {
                hVar.c(lVar, z11);
            }
        };

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final i f47179b = new i() { // from class: la.o
            @Override // la.l.i
            public final void b(l.h hVar, l lVar, boolean z11) {
                hVar.d(lVar, z11);
            }
        };

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final i f47180c = new i() { // from class: la.p
            @Override // la.l.i
            public final void b(l.h hVar, l lVar, boolean z11) {
                hVar.h(lVar);
            }
        };

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final i f47181d = new i() { // from class: la.q
            @Override // la.l.i
            public final void b(l.h hVar, l lVar, boolean z11) {
                hVar.i(lVar);
            }
        };

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final i f47182e = new i() { // from class: la.r
            @Override // la.l.i
            public final void b(l.h hVar, l lVar, boolean z11) {
                hVar.g(lVar);
            }
        };

        void b(h hVar, l lVar, boolean z11);
    }

    public l() {
    }

    private static f2.a<Animator, d> F() {
        f2.a<Animator, d> aVar = Y1.get();
        if (aVar != null) {
            return aVar;
        }
        f2.a<Animator, d> aVar2 = new f2.a<>();
        Y1.set(aVar2);
        return aVar2;
    }

    private static boolean S(int i11) {
        return i11 >= 1 && i11 <= 4;
    }

    private static boolean U(y yVar, y yVar2, String str) {
        Object obj = yVar.f47201a.get(str);
        Object obj2 = yVar2.f47201a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    private void V(f2.a<View, y> aVar, f2.a<View, y> aVar2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i11 = 0; i11 < size; i11++) {
            View viewValueAt = sparseArray.valueAt(i11);
            if (viewValueAt != null && T(viewValueAt) && (view = sparseArray2.get(sparseArray.keyAt(i11))) != null && T(view)) {
                y yVar = aVar.get(viewValueAt);
                y yVar2 = aVar2.get(view);
                if (yVar != null && yVar2 != null) {
                    this.f47157y.add(yVar);
                    this.A.add(yVar2);
                    aVar.remove(viewValueAt);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void W(f2.a<View, y> aVar, f2.a<View, y> aVar2) {
        y yVarRemove;
        for (int size = aVar.getSize() - 1; size >= 0; size--) {
            View viewG = aVar.g(size);
            if (viewG != null && T(viewG) && (yVarRemove = aVar2.remove(viewG)) != null && T(yVarRemove.f47202b)) {
                this.f47157y.add(aVar.j(size));
                this.A.add(yVarRemove);
            }
        }
    }

    private void X(f2.a<View, y> aVar, f2.a<View, y> aVar2, f2.a0<View> a0Var, f2.a0<View> a0Var2) {
        View viewD;
        int iN = a0Var.n();
        for (int i11 = 0; i11 < iN; i11++) {
            View viewO = a0Var.o(i11);
            if (viewO != null && T(viewO) && (viewD = a0Var2.d(a0Var.j(i11))) != null && T(viewD)) {
                y yVar = aVar.get(viewO);
                y yVar2 = aVar2.get(viewD);
                if (yVar != null && yVar2 != null) {
                    this.f47157y.add(yVar);
                    this.A.add(yVar2);
                    aVar.remove(viewO);
                    aVar2.remove(viewD);
                }
            }
        }
    }

    private void Y(f2.a<View, y> aVar, f2.a<View, y> aVar2, f2.a<String, View> aVar3, f2.a<String, View> aVar4) {
        View view;
        int size = aVar3.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            View viewL = aVar3.l(i11);
            if (viewL != null && T(viewL) && (view = aVar4.get(aVar3.g(i11))) != null && T(view)) {
                y yVar = aVar.get(viewL);
                y yVar2 = aVar2.get(view);
                if (yVar != null && yVar2 != null) {
                    this.f47157y.add(yVar);
                    this.A.add(yVar2);
                    aVar.remove(viewL);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void Z(z zVar, z zVar2) {
        f2.a<View, y> aVar = new f2.a<>(zVar.f47204a);
        f2.a<View, y> aVar2 = new f2.a<>(zVar2.f47204a);
        int i11 = 0;
        while (true) {
            int[] iArr = this.f47155x;
            if (i11 >= iArr.length) {
                e(aVar, aVar2);
                return;
            }
            int i12 = iArr[i11];
            if (i12 == 1) {
                W(aVar, aVar2);
            } else if (i12 == 2) {
                Y(aVar, aVar2, zVar.f47207d, zVar2.f47207d);
            } else if (i12 == 3) {
                V(aVar, aVar2, zVar.f47205b, zVar2.f47205b);
            } else if (i12 == 4) {
                X(aVar, aVar2, zVar.f47206c, zVar2.f47206c);
            }
            i11++;
        }
    }

    private void c0(l lVar, i iVar, boolean z11) {
        l lVar2 = this.M;
        if (lVar2 != null) {
            lVar2.c0(lVar, iVar, z11);
        }
        ArrayList<h> arrayList = this.N;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.N.size();
        h[] hVarArr = this.B;
        if (hVarArr == null) {
            hVarArr = new h[size];
        }
        this.B = null;
        h[] hVarArr2 = (h[]) this.N.toArray(hVarArr);
        for (int i11 = 0; i11 < size; i11++) {
            iVar.b(hVarArr2[i11], lVar, z11);
            hVarArr2[i11] = null;
        }
        this.B = hVarArr2;
    }

    private void e(f2.a<View, y> aVar, f2.a<View, y> aVar2) {
        for (int i11 = 0; i11 < aVar.getSize(); i11++) {
            y yVarL = aVar.l(i11);
            if (T(yVarL.f47202b)) {
                this.f47157y.add(yVarL);
                this.A.add(null);
            }
        }
        for (int i12 = 0; i12 < aVar2.getSize(); i12++) {
            y yVarL2 = aVar2.l(i12);
            if (T(yVarL2.f47202b)) {
                this.A.add(yVarL2);
                this.f47157y.add(null);
            }
        }
    }

    private static int[] f0(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, ",");
        int[] iArr = new int[stringTokenizer.countTokens()];
        int i11 = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String strTrim = stringTokenizer.nextToken().trim();
            if ("id".equalsIgnoreCase(strTrim)) {
                iArr[i11] = 3;
            } else if ("instance".equalsIgnoreCase(strTrim)) {
                iArr[i11] = 1;
            } else if ("name".equalsIgnoreCase(strTrim)) {
                iArr[i11] = 2;
            } else if ("itemId".equalsIgnoreCase(strTrim)) {
                iArr[i11] = 4;
            } else {
                if (!strTrim.isEmpty()) {
                    throw new InflateException("Unknown match type in matchOrder: '" + strTrim + "'");
                }
                int[] iArr2 = new int[iArr.length - 1];
                System.arraycopy(iArr, 0, iArr2, 0, i11);
                i11--;
                iArr = iArr2;
            }
            i11++;
        }
        return iArr;
    }

    private static void i(z zVar, View view, y yVar) {
        zVar.f47204a.put(view, yVar);
        int id2 = view.getId();
        if (id2 >= 0) {
            if (zVar.f47205b.indexOfKey(id2) >= 0) {
                zVar.f47205b.put(id2, null);
            } else {
                zVar.f47205b.put(id2, view);
            }
        }
        String strG = ViewCompat.G(view);
        if (strG != null) {
            if (zVar.f47207d.containsKey(strG)) {
                zVar.f47207d.put(strG, null);
            } else {
                zVar.f47207d.put(strG, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (zVar.f47206c.e(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    zVar.f47206c.k(itemIdAtPosition, view);
                    return;
                }
                View viewD = zVar.f47206c.d(itemIdAtPosition);
                if (viewD != null) {
                    viewD.setHasTransientState(false);
                    zVar.f47206c.k(itemIdAtPosition, null);
                }
            }
        }
    }

    private static boolean j(int[] iArr, int i11) {
        int i12 = iArr[i11];
        for (int i13 = 0; i13 < i11; i13++) {
            if (iArr[i13] == i12) {
                return true;
            }
        }
        return false;
    }

    private void m(View view, boolean z11) {
        if (view == null) {
            return;
        }
        int id2 = view.getId();
        ArrayList<Integer> arrayList = this.f47144i;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id2))) {
            ArrayList<View> arrayList2 = this.f47145j;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList<Class<?>> arrayList3 = this.f47146k;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        if (this.f47146k.get(i11).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    y yVar = new y(view);
                    if (z11) {
                        o(yVar);
                    } else {
                        l(yVar);
                    }
                    yVar.f47203c.add(this);
                    n(yVar);
                    if (z11) {
                        i(this.f47151p, view, yVar);
                    } else {
                        i(this.f47152q, view, yVar);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList<Integer> arrayList4 = this.f47148m;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id2))) {
                        ArrayList<View> arrayList5 = this.f47149n;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList<Class<?>> arrayList6 = this.f47150o;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i12 = 0; i12 < size2; i12++) {
                                    if (this.f47150o.get(i12).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i13 = 0; i13 < viewGroup.getChildCount(); i13++) {
                                m(viewGroup.getChildAt(i13), z11);
                            }
                        }
                    }
                }
            }
        }
    }

    private void m0(Animator animator, f2.a<Animator, d> aVar) {
        if (animator != null) {
            animator.addListener(new b(aVar));
            k(animator);
        }
    }

    public String B() {
        return this.f47135a;
    }

    String B0(String str) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(getClass().getSimpleName());
        sb2.append("@");
        sb2.append(Integer.toHexString(hashCode()));
        sb2.append(": ");
        if (this.f47137c != -1) {
            sb2.append("dur(");
            sb2.append(this.f47137c);
            sb2.append(") ");
        }
        if (this.f47136b != -1) {
            sb2.append("dly(");
            sb2.append(this.f47136b);
            sb2.append(") ");
        }
        if (this.f47138d != null) {
            sb2.append("interp(");
            sb2.append(this.f47138d);
            sb2.append(") ");
        }
        if (this.f47140e.size() > 0 || this.f47141f.size() > 0) {
            sb2.append("tgts(");
            if (this.f47140e.size() > 0) {
                for (int i11 = 0; i11 < this.f47140e.size(); i11++) {
                    if (i11 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(this.f47140e.get(i11));
                }
            }
            if (this.f47141f.size() > 0) {
                for (int i12 = 0; i12 < this.f47141f.size(); i12++) {
                    if (i12 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(this.f47141f.get(i12));
                }
            }
            sb2.append(")");
        }
        return sb2.toString();
    }

    public la.g C() {
        return this.Z;
    }

    public u D() {
        return null;
    }

    public final l E() {
        w wVar = this.f47153r;
        return wVar != null ? wVar.E() : this;
    }

    public long G() {
        return this.f47136b;
    }

    public List<Integer> H() {
        return this.f47140e;
    }

    public List<String> J() {
        return this.f47142g;
    }

    public List<Class<?>> K() {
        return this.f47143h;
    }

    public List<View> L() {
        return this.f47141f;
    }

    final long M() {
        return this.f47139d1;
    }

    public String[] N() {
        return null;
    }

    public y O(View view, boolean z11) {
        w wVar = this.f47153r;
        if (wVar != null) {
            return wVar.O(view, z11);
        }
        return (z11 ? this.f47151p : this.f47152q).f47204a.get(view);
    }

    boolean P() {
        return !this.D.isEmpty();
    }

    public boolean Q() {
        return false;
    }

    public boolean R(y yVar, y yVar2) {
        if (yVar != null && yVar2 != null) {
            String[] strArrN = N();
            if (strArrN != null) {
                for (String str : strArrN) {
                    if (U(yVar, yVar2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator<String> it = yVar.f47201a.keySet().iterator();
                while (it.hasNext()) {
                    if (U(yVar, yVar2, it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    boolean T(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id2 = view.getId();
        ArrayList<Integer> arrayList3 = this.f47144i;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id2))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.f47145j;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class<?>> arrayList5 = this.f47146k;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (this.f47146k.get(i11).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.f47147l != null && ViewCompat.G(view) != null && this.f47147l.contains(ViewCompat.G(view))) {
            return false;
        }
        if ((this.f47140e.size() == 0 && this.f47141f.size() == 0 && (((arrayList = this.f47143h) == null || arrayList.isEmpty()) && ((arrayList2 = this.f47142g) == null || arrayList2.isEmpty()))) || this.f47140e.contains(Integer.valueOf(id2)) || this.f47141f.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.f47142g;
        if (arrayList6 != null && arrayList6.contains(ViewCompat.G(view))) {
            return true;
        }
        if (this.f47143h != null) {
            for (int i12 = 0; i12 < this.f47143h.size(); i12++) {
                if (this.f47143h.get(i12).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public l c(h hVar) {
        if (this.N == null) {
            this.N = new ArrayList<>();
        }
        this.N.add(hVar);
        return this;
    }

    protected void cancel() {
        int size = this.D.size();
        Animator[] animatorArr = (Animator[]) this.D.toArray(this.E);
        this.E = f47134y1;
        for (int i11 = size - 1; i11 >= 0; i11--) {
            Animator animator = animatorArr[i11];
            animatorArr[i11] = null;
            animator.cancel();
        }
        this.E = animatorArr;
        e0(i.f47180c, false);
    }

    public l d(View view) {
        this.f47141f.add(view);
        return this;
    }

    void e0(i iVar, boolean z11) {
        c0(this, iVar, z11);
    }

    public void g0(View view) {
        if (this.L) {
            return;
        }
        int size = this.D.size();
        Animator[] animatorArr = (Animator[]) this.D.toArray(this.E);
        this.E = f47134y1;
        for (int i11 = size - 1; i11 >= 0; i11--) {
            Animator animator = animatorArr[i11];
            animatorArr[i11] = null;
            animator.pause();
        }
        this.E = animatorArr;
        e0(i.f47181d, false);
        this.H = true;
    }

    void h0(ViewGroup viewGroup) {
        d dVar;
        this.f47157y = new ArrayList<>();
        this.A = new ArrayList<>();
        Z(this.f47151p, this.f47152q);
        f2.a<Animator, d> aVarF = F();
        int size = aVarF.getSize();
        WindowId windowId = viewGroup.getWindowId();
        ArrayList arrayList = new ArrayList();
        for (int i11 = size - 1; i11 >= 0; i11--) {
            Animator animatorG = aVarF.g(i11);
            if (animatorG != null && (dVar = aVarF.get(animatorG)) != null && dVar.f47161a != null && windowId.equals(dVar.f47164d)) {
                y yVar = dVar.f47163c;
                View view = dVar.f47161a;
                y yVarO = O(view, true);
                y yVarZ = z(view, true);
                if (yVarO == null && yVarZ == null) {
                    yVarZ = this.f47152q.f47204a.get(view);
                }
                if ((yVarO != null || yVarZ != null) && dVar.f47165e.R(yVar, yVarZ)) {
                    l lVar = dVar.f47165e;
                    if (lVar.E().f47154s1 != null) {
                        animatorG.cancel();
                        lVar.D.remove(animatorG);
                        aVarF.j(i11);
                        if (lVar.D.size() == 0) {
                            arrayList.add(lVar);
                        }
                    } else if (animatorG.isRunning() || animatorG.isStarted()) {
                        animatorG.cancel();
                    } else {
                        aVarF.j(i11);
                    }
                }
            }
        }
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            l lVar2 = (l) arrayList.get(i12);
            lVar2.e0(i.f47180c, false);
            if (!lVar2.L) {
                lVar2.L = true;
                lVar2.e0(i.f47179b, false);
            }
        }
        t(viewGroup, this.f47151p, this.f47152q, this.f47157y, this.A);
        if (this.f47154s1 == null) {
            n0();
        } else if (Build.VERSION.SDK_INT >= 34) {
            i0();
            this.f47154s1.q();
            this.f47154s1.r();
        }
    }

    void i0() {
        f2.a<Animator, d> aVarF = F();
        this.f47139d1 = 0L;
        for (int i11 = 0; i11 < this.Q.size(); i11++) {
            Animator animator = this.Q.get(i11);
            d dVar = aVarF.get(animator);
            if (animator != null && dVar != null) {
                if (w() >= 0) {
                    dVar.f47166f.setDuration(w());
                }
                if (G() >= 0) {
                    dVar.f47166f.setStartDelay(G() + dVar.f47166f.getStartDelay());
                }
                if (y() != null) {
                    dVar.f47166f.setInterpolator(y());
                }
                this.D.add(animator);
                this.f47139d1 = Math.max(this.f47139d1, f.a(animator));
            }
        }
        this.Q.clear();
    }

    public l j0(h hVar) {
        l lVar;
        ArrayList<h> arrayList = this.N;
        if (arrayList != null) {
            if (!arrayList.remove(hVar) && (lVar = this.M) != null) {
                lVar.j0(hVar);
            }
            if (this.N.size() == 0) {
                this.N = null;
            }
        }
        return this;
    }

    protected void k(Animator animator) {
        if (animator == null) {
            v();
            return;
        }
        if (w() >= 0) {
            animator.setDuration(w());
        }
        if (G() >= 0) {
            animator.setStartDelay(G() + animator.getStartDelay());
        }
        if (y() != null) {
            animator.setInterpolator(y());
        }
        animator.addListener(new c());
        animator.start();
    }

    public l k0(View view) {
        this.f47141f.remove(view);
        return this;
    }

    public abstract void l(y yVar);

    public void l0(View view) {
        if (this.H) {
            if (!this.L) {
                int size = this.D.size();
                Animator[] animatorArr = (Animator[]) this.D.toArray(this.E);
                this.E = f47134y1;
                for (int i11 = size - 1; i11 >= 0; i11--) {
                    Animator animator = animatorArr[i11];
                    animatorArr[i11] = null;
                    animator.resume();
                }
                this.E = animatorArr;
                e0(i.f47182e, false);
            }
            this.H = false;
        }
    }

    protected void n0() {
        z0();
        f2.a<Animator, d> aVarF = F();
        for (Animator animator : this.Q) {
            if (aVarF.containsKey(animator)) {
                z0();
                m0(animator, aVarF);
            }
        }
        this.Q.clear();
        v();
    }

    public abstract void o(y yVar);

    void p(ViewGroup viewGroup, boolean z11) {
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        f2.a<String, String> aVar;
        q(z11);
        if ((this.f47140e.size() > 0 || this.f47141f.size() > 0) && (((arrayList = this.f47142g) == null || arrayList.isEmpty()) && ((arrayList2 = this.f47143h) == null || arrayList2.isEmpty()))) {
            for (int i11 = 0; i11 < this.f47140e.size(); i11++) {
                View viewFindViewById = viewGroup.findViewById(this.f47140e.get(i11).intValue());
                if (viewFindViewById != null) {
                    y yVar = new y(viewFindViewById);
                    if (z11) {
                        o(yVar);
                    } else {
                        l(yVar);
                    }
                    yVar.f47203c.add(this);
                    n(yVar);
                    if (z11) {
                        i(this.f47151p, viewFindViewById, yVar);
                    } else {
                        i(this.f47152q, viewFindViewById, yVar);
                    }
                }
            }
            for (int i12 = 0; i12 < this.f47141f.size(); i12++) {
                View view = this.f47141f.get(i12);
                y yVar2 = new y(view);
                if (z11) {
                    o(yVar2);
                } else {
                    l(yVar2);
                }
                yVar2.f47203c.add(this);
                n(yVar2);
                if (z11) {
                    i(this.f47151p, view, yVar2);
                } else {
                    i(this.f47152q, view, yVar2);
                }
            }
        } else {
            m(viewGroup, z11);
        }
        if (z11 || (aVar = this.Y) == null) {
            return;
        }
        int size = aVar.getSize();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i13 = 0; i13 < size; i13++) {
            arrayList3.add(this.f47151p.f47207d.remove(this.Y.g(i13)));
        }
        for (int i14 = 0; i14 < size; i14++) {
            View view2 = (View) arrayList3.get(i14);
            if (view2 != null) {
                this.f47151p.f47207d.put(this.Y.l(i14), view2);
            }
        }
    }

    void q(boolean z11) {
        if (z11) {
            this.f47151p.f47204a.clear();
            this.f47151p.f47205b.clear();
            this.f47151p.f47206c.a();
        } else {
            this.f47152q.f47204a.clear();
            this.f47152q.f47205b.clear();
            this.f47152q.f47206c.a();
        }
    }

    void q0(long j11, long j12) {
        long jM = M();
        int i11 = 0;
        boolean z11 = j11 < j12;
        if ((j12 < 0 && j11 >= 0) || (j12 > jM && j11 <= jM)) {
            this.L = false;
            e0(i.f47178a, z11);
        }
        int size = this.D.size();
        Animator[] animatorArr = (Animator[]) this.D.toArray(this.E);
        this.E = f47134y1;
        while (i11 < size) {
            Animator animator = animatorArr[i11];
            animatorArr[i11] = null;
            f.b(animator, Math.min(Math.max(0L, j11), f.a(animator)));
            i11++;
            jM = jM;
        }
        long j13 = jM;
        this.E = animatorArr;
        if ((j11 <= j13 || j12 > j13) && (j11 >= 0 || j12 < 0)) {
            return;
        }
        if (j11 > j13) {
            this.L = true;
        }
        e0(i.f47179b, z11);
    }

    @Override // 
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public l clone() {
        try {
            l lVar = (l) super.clone();
            lVar.Q = new ArrayList<>();
            lVar.f47151p = new z();
            lVar.f47152q = new z();
            lVar.f47157y = null;
            lVar.A = null;
            lVar.f47154s1 = null;
            lVar.M = this;
            lVar.N = null;
            return lVar;
        } catch (CloneNotSupportedException e11) {
            throw new RuntimeException(e11);
        }
    }

    public Animator s(ViewGroup viewGroup, y yVar, y yVar2) {
        return null;
    }

    public l s0(long j11) {
        this.f47137c = j11;
        return this;
    }

    void t(ViewGroup viewGroup, z zVar, z zVar2, ArrayList<y> arrayList, ArrayList<y> arrayList2) {
        View view;
        y yVar;
        Animator animator;
        Animator animator2;
        l lVar = this;
        f2.a<Animator, d> aVarF = F();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        boolean z11 = lVar.E().f47154s1 != null;
        for (int i11 = 0; i11 < size; i11++) {
            y yVar2 = arrayList.get(i11);
            y yVar3 = arrayList2.get(i11);
            if (yVar2 != null && !yVar2.f47203c.contains(lVar)) {
                yVar2 = null;
            }
            if (yVar3 != null && !yVar3.f47203c.contains(lVar)) {
                yVar3 = null;
            }
            if ((yVar2 != null || yVar3 != null) && (yVar2 == null || yVar3 == null || lVar.R(yVar2, yVar3))) {
                Animator animatorS = lVar.s(viewGroup, yVar2, yVar3);
                if (animatorS != null) {
                    if (yVar3 != null) {
                        view = yVar3.f47202b;
                        String[] strArrN = lVar.N();
                        if (strArrN != null && strArrN.length > 0) {
                            yVar = new y(view);
                            y yVar4 = zVar2.f47204a.get(view);
                            if (yVar4 != null) {
                                int i12 = 0;
                                while (i12 < strArrN.length) {
                                    Map<String, Object> map = yVar.f47201a;
                                    String[] strArr = strArrN;
                                    String str = strArr[i12];
                                    map.put(str, yVar4.f47201a.get(str));
                                    i12++;
                                    strArrN = strArr;
                                    animatorS = animatorS;
                                }
                            }
                            Animator animator3 = animatorS;
                            int size2 = aVarF.getSize();
                            int i13 = 0;
                            while (true) {
                                if (i13 >= size2) {
                                    animator2 = animator3;
                                    break;
                                }
                                d dVar = aVarF.get(aVarF.g(i13));
                                if (dVar.f47163c != null && dVar.f47161a == view && dVar.f47162b.equals(B()) && dVar.f47163c.equals(yVar)) {
                                    animator2 = null;
                                    break;
                                }
                                i13++;
                            }
                        } else {
                            animator2 = animatorS;
                            yVar = null;
                        }
                        animatorS = animator2;
                    } else {
                        view = yVar2.f47202b;
                        yVar = null;
                    }
                    View view2 = view;
                    if (animatorS != null) {
                        Animator animator4 = animatorS;
                        lVar = this;
                        d dVar2 = new d(view2, B(), lVar, viewGroup.getWindowId(), yVar, animator4);
                        if (z11) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.play(animator4);
                            animator = animatorSet;
                        } else {
                            animator = animator4;
                        }
                        aVarF.put(animator, dVar2);
                        lVar.Q.add(animator);
                    } else {
                        lVar = this;
                    }
                }
            }
        }
        if (sparseIntArray.size() != 0) {
            for (int i14 = 0; i14 < sparseIntArray.size(); i14++) {
                d dVar3 = aVarF.get(lVar.Q.get(sparseIntArray.keyAt(i14)));
                dVar3.f47166f.setStartDelay((((long) sparseIntArray.valueAt(i14)) - Long.MAX_VALUE) + dVar3.f47166f.getStartDelay());
            }
        }
    }

    public void t0(e eVar) {
        this.X = eVar;
    }

    public String toString() {
        return B0("");
    }

    v u() {
        g gVar = new g();
        this.f47154s1 = gVar;
        c(gVar);
        return this.f47154s1;
    }

    public l u0(TimeInterpolator timeInterpolator) {
        this.f47138d = timeInterpolator;
        return this;
    }

    protected void v() {
        int i11 = this.F - 1;
        this.F = i11;
        if (i11 == 0) {
            e0(i.f47179b, false);
            for (int i12 = 0; i12 < this.f47151p.f47206c.n(); i12++) {
                View viewO = this.f47151p.f47206c.o(i12);
                if (viewO != null) {
                    viewO.setHasTransientState(false);
                }
            }
            for (int i13 = 0; i13 < this.f47152q.f47206c.n(); i13++) {
                View viewO2 = this.f47152q.f47206c.o(i13);
                if (viewO2 != null) {
                    viewO2.setHasTransientState(false);
                }
            }
            this.L = true;
        }
    }

    public void v0(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            this.f47155x = W1;
            return;
        }
        for (int i11 = 0; i11 < iArr.length; i11++) {
            if (!S(iArr[i11])) {
                throw new IllegalArgumentException("matches contains invalid value");
            }
            if (j(iArr, i11)) {
                throw new IllegalArgumentException("matches contains a duplicate value");
            }
        }
        this.f47155x = (int[]) iArr.clone();
    }

    public long w() {
        return this.f47137c;
    }

    public void w0(la.g gVar) {
        if (gVar == null) {
            this.Z = X1;
        } else {
            this.Z = gVar;
        }
    }

    public e x() {
        return this.X;
    }

    public TimeInterpolator y() {
        return this.f47138d;
    }

    public l y0(long j11) {
        this.f47136b = j11;
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x002d, code lost:
    
        if (r3 < 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x002f, code lost:
    
        if (r7 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0031, code lost:
    
        r6 = r5.A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0034, code lost:
    
        r6 = r5.f47157y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003c, code lost:
    
        return r6.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x003d, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    la.y z(android.view.View r6, boolean r7) {
        /*
            r5 = this;
            la.w r0 = r5.f47153r
            if (r0 == 0) goto L9
            la.y r6 = r0.z(r6, r7)
            return r6
        L9:
            if (r7 == 0) goto Le
            java.util.ArrayList<la.y> r0 = r5.f47157y
            goto L10
        Le:
            java.util.ArrayList<la.y> r0 = r5.A
        L10:
            r1 = 0
            if (r0 != 0) goto L14
            return r1
        L14:
            int r2 = r0.size()
            r3 = 0
        L19:
            if (r3 >= r2) goto L2c
            java.lang.Object r4 = r0.get(r3)
            la.y r4 = (la.y) r4
            if (r4 != 0) goto L24
            return r1
        L24:
            android.view.View r4 = r4.f47202b
            if (r4 != r6) goto L29
            goto L2d
        L29:
            int r3 = r3 + 1
            goto L19
        L2c:
            r3 = -1
        L2d:
            if (r3 < 0) goto L3d
            if (r7 == 0) goto L34
            java.util.ArrayList<la.y> r6 = r5.A
            goto L36
        L34:
            java.util.ArrayList<la.y> r6 = r5.f47157y
        L36:
            java.lang.Object r6 = r6.get(r3)
            la.y r6 = (la.y) r6
            return r6
        L3d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: la.l.z(android.view.View, boolean):la.y");
    }

    protected void z0() {
        if (this.F == 0) {
            e0(i.f47178a, false);
            this.L = false;
        }
        this.F++;
    }

    void n(y yVar) {
    }

    public void x0(u uVar) {
    }

    public l(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.f47125c);
        XmlResourceParser xmlResourceParser = (XmlResourceParser) attributeSet;
        long jK = d7.k.k(typedArrayObtainStyledAttributes, xmlResourceParser, "duration", 1, -1);
        if (jK >= 0) {
            s0(jK);
        }
        long jK2 = d7.k.k(typedArrayObtainStyledAttributes, xmlResourceParser, "startDelay", 2, -1);
        if (jK2 > 0) {
            y0(jK2);
        }
        int iL = d7.k.l(typedArrayObtainStyledAttributes, xmlResourceParser, "interpolator", 0, 0);
        if (iL > 0) {
            u0(AnimationUtils.loadInterpolator(context, iL));
        }
        String strM = d7.k.m(typedArrayObtainStyledAttributes, xmlResourceParser, "matchOrder", 3);
        if (strM != null) {
            v0(f0(strM));
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
