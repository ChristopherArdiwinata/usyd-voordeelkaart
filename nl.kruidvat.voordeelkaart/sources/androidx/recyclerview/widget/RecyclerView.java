package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.p0;
import androidx.recyclerview.widget.a;
import androidx.recyclerview.widget.f;
import androidx.recyclerview.widget.k;
import androidx.recyclerview.widget.s;
import androidx.recyclerview.widget.w;
import androidx.recyclerview.widget.x;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class RecyclerView extends ViewGroup implements androidx.core.view.w {
    static boolean P2 = false;
    static boolean Q2 = false;
    private static final int[] R2 = {R.attr.nestedScrollingEnabled};
    private static final float S2 = (float) (Math.log(0.78d) / Math.log(0.9d));
    static final boolean T2 = false;
    static final boolean U2 = true;
    static final boolean V2 = true;
    private static final Class<?>[] W2;
    static final Interpolator X2;
    static final d0 Y2;
    boolean A;
    androidx.recyclerview.widget.s A2;
    boolean B;
    private final int[] B2;
    boolean C;
    private androidx.core.view.x C2;
    private int D;
    private final int[] D2;
    boolean E;
    private final int[] E2;
    boolean F;
    final int[] F2;
    final List<g0> G2;
    private boolean H;
    private Runnable H2;
    private boolean I2;
    private int J2;
    private int K2;
    private int L;
    boolean L2;
    boolean M;
    private final x.b M2;
    private final AccessibilityManager N;
    private final androidx.core.view.i N2;
    androidx.core.view.h O2;
    private List<s> Q;

    @NonNull
    private m W1;
    private EdgeEffect X1;
    private EdgeEffect Y1;
    private EdgeEffect Z1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f8003a;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    private EdgeEffect f8004a2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z f8005b;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    n f8006b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final x f8007c;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    private int f8008c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    a0 f8009d;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    boolean f8010d1;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    private int f8011d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    androidx.recyclerview.widget.a f8012e;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    private VelocityTracker f8013e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    androidx.recyclerview.widget.f f8014f;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    private int f8015f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final androidx.recyclerview.widget.x f8016g;

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    private int f8017g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f8018h;

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    private int f8019h2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Runnable f8020i;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private int f8021i2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final Rect f8022j;

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    private int f8023j2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Rect f8024k;

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    private t f8025k2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final RectF f8026l;

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    private final int f8027l2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    h f8028m;

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    private final int f8029m2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    q f8030n;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    float f8031n2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    y f8032o;

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    float f8033o2;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final List<y> f8034p;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private boolean f8035p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final ArrayList<p> f8036q;

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    final f0 f8037q2;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ArrayList<u> f8038r;

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    androidx.recyclerview.widget.k f8039r2;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    boolean f8040s1;

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    k.b f8041s2;

    /* JADX INFO: renamed from: t2, reason: collision with root package name */
    final c0 f8042t2;

    /* JADX INFO: renamed from: u2, reason: collision with root package name */
    private v f8043u2;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private List<v> f8044v2;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    boolean f8045w2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private u f8046x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private int f8047x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    boolean f8048x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    boolean f8049y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private int f8050y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private n.b f8051y2;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    boolean f8052z2;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.C || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.f8049y) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.F) {
                recyclerView2.E = true;
            } else {
                recyclerView2.z();
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            n nVar = RecyclerView.this.f8006b2;
            if (nVar != null) {
                nVar.u();
            }
            RecyclerView.this.f8052z2 = false;
        }
    }

    public static abstract class b0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private RecyclerView f8057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private q f8058c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f8059d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f8060e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private View f8061f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f8063h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f8056a = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final a f8062g = new a(0, 0);

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f8064a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f8065b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f8066c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f8067d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private Interpolator f8068e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f8069f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f8070g;

            public a(int i11, int i12) {
                this(i11, i12, Integer.MIN_VALUE, null);
            }

            private void e() {
                if (this.f8068e != null && this.f8066c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.f8066c < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            boolean a() {
                return this.f8067d >= 0;
            }

            public void b(int i11) {
                this.f8067d = i11;
            }

            void c(RecyclerView recyclerView) {
                int i11 = this.f8067d;
                if (i11 >= 0) {
                    this.f8067d = -1;
                    recyclerView.E0(i11);
                    this.f8069f = false;
                } else {
                    if (!this.f8069f) {
                        this.f8070g = 0;
                        return;
                    }
                    e();
                    recyclerView.f8037q2.e(this.f8064a, this.f8065b, this.f8066c, this.f8068e);
                    int i12 = this.f8070g + 1;
                    this.f8070g = i12;
                    if (i12 > 10) {
                        Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f8069f = false;
                }
            }

            public void d(int i11, int i12, int i13, Interpolator interpolator) {
                this.f8064a = i11;
                this.f8065b = i12;
                this.f8066c = i13;
                this.f8068e = interpolator;
                this.f8069f = true;
            }

            public a(int i11, int i12, int i13, Interpolator interpolator) {
                this.f8067d = -1;
                this.f8069f = false;
                this.f8070g = 0;
                this.f8064a = i11;
                this.f8065b = i12;
                this.f8066c = i13;
                this.f8068e = interpolator;
            }
        }

        public interface b {
            PointF b(int i11);
        }

        public PointF a(int i11) {
            Object objE = e();
            if (objE instanceof b) {
                return ((b) objE).b(i11);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b.class.getCanonicalName());
            return null;
        }

        public View b(int i11) {
            return this.f8057b.f8030n.R(i11);
        }

        public int c() {
            return this.f8057b.f8030n.Y();
        }

        public int d(View view) {
            return this.f8057b.k0(view);
        }

        public q e() {
            return this.f8058c;
        }

        public int f() {
            return this.f8056a;
        }

        public boolean g() {
            return this.f8059d;
        }

        public boolean h() {
            return this.f8060e;
        }

        protected void i(@NonNull PointF pointF) {
            float f11 = pointF.x;
            float f12 = pointF.y;
            float fSqrt = (float) Math.sqrt((f11 * f11) + (f12 * f12));
            pointF.x /= fSqrt;
            pointF.y /= fSqrt;
        }

        void j(int i11, int i12) {
            PointF pointFA;
            RecyclerView recyclerView = this.f8057b;
            if (this.f8056a == -1 || recyclerView == null) {
                r();
            }
            if (this.f8059d && this.f8061f == null && this.f8058c != null && (pointFA = a(this.f8056a)) != null) {
                float f11 = pointFA.x;
                if (f11 != 0.0f || pointFA.y != 0.0f) {
                    recyclerView.r1((int) Math.signum(f11), (int) Math.signum(pointFA.y), null);
                }
            }
            this.f8059d = false;
            View view = this.f8061f;
            if (view != null) {
                if (d(view) == this.f8056a) {
                    o(this.f8061f, recyclerView.f8042t2, this.f8062g);
                    this.f8062g.c(recyclerView);
                    r();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f8061f = null;
                }
            }
            if (this.f8060e) {
                l(i11, i12, recyclerView.f8042t2, this.f8062g);
                boolean zA = this.f8062g.a();
                this.f8062g.c(recyclerView);
                if (zA && this.f8060e) {
                    this.f8059d = true;
                    recyclerView.f8037q2.d();
                }
            }
        }

        protected void k(View view) {
            if (d(view) == f()) {
                this.f8061f = view;
                if (RecyclerView.Q2) {
                    Log.d("RecyclerView", "smooth scroll target view has been attached");
                }
            }
        }

        protected abstract void l(int i11, int i12, @NonNull c0 c0Var, @NonNull a aVar);

        protected abstract void m();

        protected abstract void n();

        protected abstract void o(@NonNull View view, @NonNull c0 c0Var, @NonNull a aVar);

        public void p(int i11) {
            this.f8056a = i11;
        }

        void q(RecyclerView recyclerView, q qVar) {
            recyclerView.f8037q2.f();
            if (this.f8063h) {
                Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.f8057b = recyclerView;
            this.f8058c = qVar;
            int i11 = this.f8056a;
            if (i11 == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.f8042t2.f8071a = i11;
            this.f8060e = true;
            this.f8059d = true;
            this.f8061f = b(f());
            m();
            this.f8057b.f8037q2.d();
            this.f8063h = true;
        }

        protected final void r() {
            if (this.f8060e) {
                this.f8060e = false;
                n();
                this.f8057b.f8042t2.f8071a = -1;
                this.f8061f = null;
                this.f8056a = -1;
                this.f8059d = false;
                this.f8058c.r1(this);
                this.f8058c = null;
                this.f8057b = null;
            }
        }
    }

    class c implements Interpolator {
        c() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f11) {
            float f12 = f11 - 1.0f;
            return (f12 * f12 * f12 * f12 * f12) + 1.0f;
        }
    }

    public static class c0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SparseArray<Object> f8072b;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f8083m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        long f8084n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f8085o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f8086p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f8087q;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8071a = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8073c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f8074d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f8075e = 1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f8076f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f8077g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f8078h = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f8079i = false;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f8080j = false;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f8081k = false;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f8082l = false;

        void a(int i11) {
            if ((this.f8075e & i11) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i11) + " but it is " + Integer.toBinaryString(this.f8075e));
        }

        public int b() {
            return this.f8078h ? this.f8073c - this.f8074d : this.f8076f;
        }

        public int c() {
            return this.f8071a;
        }

        public boolean d() {
            return this.f8071a != -1;
        }

        public boolean e() {
            return this.f8078h;
        }

        void f(h hVar) {
            this.f8075e = 1;
            this.f8076f = hVar.e();
            this.f8078h = false;
            this.f8079i = false;
            this.f8080j = false;
        }

        public boolean g() {
            return this.f8082l;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f8071a + ", mData=" + this.f8072b + ", mItemCount=" + this.f8076f + ", mIsMeasuring=" + this.f8080j + ", mPreviousLayoutItemCount=" + this.f8073c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f8074d + ", mStructureChanged=" + this.f8077g + ", mInPreLayout=" + this.f8078h + ", mRunSimpleAnimations=" + this.f8081k + ", mRunPredictiveAnimations=" + this.f8082l + '}';
        }
    }

    class d implements x.b {
        d() {
        }

        @Override // androidx.recyclerview.widget.x.b
        public void a(g0 g0Var, n.c cVar, n.c cVar2) {
            RecyclerView.this.n(g0Var, cVar, cVar2);
        }

        @Override // androidx.recyclerview.widget.x.b
        public void b(g0 g0Var) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f8030n.z1(g0Var.f8100a, recyclerView.f8007c);
        }

        @Override // androidx.recyclerview.widget.x.b
        public void c(g0 g0Var, @NonNull n.c cVar, n.c cVar2) {
            RecyclerView.this.f8007c.O(g0Var);
            RecyclerView.this.p(g0Var, cVar, cVar2);
        }

        @Override // androidx.recyclerview.widget.x.b
        public void d(g0 g0Var, @NonNull n.c cVar, @NonNull n.c cVar2) {
            g0Var.I(false);
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f8010d1) {
                if (recyclerView.f8006b2.b(g0Var, g0Var, cVar, cVar2)) {
                    RecyclerView.this.V0();
                }
            } else if (recyclerView.f8006b2.d(g0Var, cVar, cVar2)) {
                RecyclerView.this.V0();
            }
        }
    }

    static class d0 extends m {
        d0() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m
        @NonNull
        protected EdgeEffect a(@NonNull RecyclerView recyclerView, int i11) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    class e implements androidx.core.view.i {
        e() {
        }

        @Override // androidx.core.view.i
        public boolean a(float f11) {
            int i11;
            int i12;
            if (RecyclerView.this.f8030n.A()) {
                i12 = (int) f11;
                i11 = 0;
            } else if (RecyclerView.this.f8030n.z()) {
                i11 = (int) f11;
                i12 = 0;
            } else {
                i11 = 0;
                i12 = 0;
            }
            if (i11 == 0 && i12 == 0) {
                return false;
            }
            RecyclerView.this.I1();
            return RecyclerView.this.h0(i11, i12);
        }

        @Override // androidx.core.view.i
        public float b() {
            float f11;
            if (RecyclerView.this.f8030n.A()) {
                f11 = RecyclerView.this.f8033o2;
            } else {
                if (!RecyclerView.this.f8030n.z()) {
                    return 0.0f;
                }
                f11 = RecyclerView.this.f8031n2;
            }
            return -f11;
        }

        @Override // androidx.core.view.i
        public void c() {
            RecyclerView.this.I1();
        }
    }

    public static abstract class e0 {
    }

    class f implements f.b {
        f() {
        }

        @Override // androidx.recyclerview.widget.f.b
        public View a(int i11) {
            return RecyclerView.this.getChildAt(i11);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void b(View view) {
            g0 g0VarM0 = RecyclerView.m0(view);
            if (g0VarM0 != null) {
                g0VarM0.D(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.f.b
        public int c() {
            return RecyclerView.this.getChildCount();
        }

        @Override // androidx.recyclerview.widget.f.b
        public g0 d(View view) {
            return RecyclerView.m0(view);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void e(int i11) {
            View viewA = a(i11);
            if (viewA != null) {
                g0 g0VarM0 = RecyclerView.m0(viewA);
                if (g0VarM0 != null) {
                    if (g0VarM0.z() && !g0VarM0.L()) {
                        throw new IllegalArgumentException("called detach on an already detached child " + g0VarM0 + RecyclerView.this.U());
                    }
                    if (RecyclerView.Q2) {
                        Log.d("RecyclerView", "tmpDetach " + g0VarM0);
                    }
                    g0VarM0.b(256);
                }
            } else if (RecyclerView.P2) {
                throw new IllegalArgumentException("No view at offset " + i11 + RecyclerView.this.U());
            }
            RecyclerView.this.detachViewFromParent(i11);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void f(View view, int i11) {
            RecyclerView.this.addView(view, i11);
            RecyclerView.this.D(view);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void g() {
            int iC = c();
            for (int i11 = 0; i11 < iC; i11++) {
                View viewA = a(i11);
                RecyclerView.this.E(viewA);
                viewA.clearAnimation();
            }
            RecyclerView.this.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.f.b
        public int h(View view) {
            return RecyclerView.this.indexOfChild(view);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void i(View view) {
            g0 g0VarM0 = RecyclerView.m0(view);
            if (g0VarM0 != null) {
                g0VarM0.E(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.f.b
        public void j(int i11) {
            View childAt = RecyclerView.this.getChildAt(i11);
            if (childAt != null) {
                RecyclerView.this.E(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i11);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void k(View view, int i11, ViewGroup.LayoutParams layoutParams) {
            g0 g0VarM0 = RecyclerView.m0(view);
            if (g0VarM0 != null) {
                if (!g0VarM0.z() && !g0VarM0.L()) {
                    throw new IllegalArgumentException("Called attach on a child which is not detached: " + g0VarM0 + RecyclerView.this.U());
                }
                if (RecyclerView.Q2) {
                    Log.d("RecyclerView", "reAttach " + g0VarM0);
                }
                g0VarM0.f();
            } else if (RecyclerView.P2) {
                throw new IllegalArgumentException("No ViewHolder found for child: " + view + ", index: " + i11 + RecyclerView.this.U());
            }
            RecyclerView.this.attachViewToParent(view, i11, layoutParams);
        }
    }

    class f0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f8091a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f8092b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        OverScroller f8093c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Interpolator f8094d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f8095e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f8096f;

        f0() {
            Interpolator interpolator = RecyclerView.X2;
            this.f8094d = interpolator;
            this.f8095e = false;
            this.f8096f = false;
            this.f8093c = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        private int a(int i11, int i12) {
            int iAbs = Math.abs(i11);
            int iAbs2 = Math.abs(i12);
            boolean z11 = iAbs > iAbs2;
            RecyclerView recyclerView = RecyclerView.this;
            int width = z11 ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z11) {
                iAbs = iAbs2;
            }
            return Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
        }

        private void c() {
            RecyclerView.this.removeCallbacks(this);
            ViewCompat.b0(RecyclerView.this, this);
        }

        public void b(int i11, int i12) {
            RecyclerView.this.setScrollState(2);
            this.f8092b = 0;
            this.f8091a = 0;
            Interpolator interpolator = this.f8094d;
            Interpolator interpolator2 = RecyclerView.X2;
            if (interpolator != interpolator2) {
                this.f8094d = interpolator2;
                this.f8093c = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.f8093c.fling(0, 0, i11, i12, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            d();
        }

        void d() {
            if (this.f8095e) {
                this.f8096f = true;
            } else {
                c();
            }
        }

        public void e(int i11, int i12, int i13, Interpolator interpolator) {
            if (i13 == Integer.MIN_VALUE) {
                i13 = a(i11, i12);
            }
            int i14 = i13;
            if (interpolator == null) {
                interpolator = RecyclerView.X2;
            }
            if (this.f8094d != interpolator) {
                this.f8094d = interpolator;
                this.f8093c = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f8092b = 0;
            this.f8091a = 0;
            RecyclerView.this.setScrollState(2);
            this.f8093c.startScroll(0, 0, i11, i12, i14);
            d();
        }

        public void f() {
            RecyclerView.this.removeCallbacks(this);
            this.f8093c.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i11;
            int i12;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f8030n == null) {
                f();
                return;
            }
            this.f8096f = false;
            this.f8095e = true;
            recyclerView.z();
            OverScroller overScroller = this.f8093c;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i13 = currX - this.f8091a;
                int i14 = currY - this.f8092b;
                this.f8091a = currX;
                this.f8092b = currY;
                int iW = RecyclerView.this.w(i13);
                int iY = RecyclerView.this.y(i14);
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.F2;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.K(iW, iY, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.F2;
                    iW -= iArr2[0];
                    iY -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.v(iW, iY);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.f8028m != null) {
                    int[] iArr3 = recyclerView3.F2;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.r1(iW, iY, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.F2;
                    int i15 = iArr4[0];
                    int i16 = iArr4[1];
                    iW -= i15;
                    iY -= i16;
                    b0 b0Var = recyclerView4.f8030n.f8139g;
                    if (b0Var != null && !b0Var.g() && b0Var.h()) {
                        int iB = RecyclerView.this.f8042t2.b();
                        if (iB == 0) {
                            b0Var.r();
                        } else if (b0Var.f() >= iB) {
                            b0Var.p(iB - 1);
                            b0Var.j(i15, i16);
                        } else {
                            b0Var.j(i15, i16);
                        }
                    }
                    i12 = i16;
                    i11 = i15;
                } else {
                    i11 = 0;
                    i12 = 0;
                }
                int i17 = iW;
                int i18 = iY;
                if (!RecyclerView.this.f8036q.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.F2;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.L(i11, i12, i17, i18, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.F2;
                int i19 = i17 - iArr6[0];
                int i21 = i18 - iArr6[1];
                if (i11 != 0 || i12 != 0) {
                    recyclerView6.N(i11, i12);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z11 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i19 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i21 != 0));
                b0 b0Var2 = RecyclerView.this.f8030n.f8139g;
                if ((b0Var2 == null || !b0Var2.g()) && z11) {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        int i22 = i19 < 0 ? -currVelocity : i19 > 0 ? currVelocity : 0;
                        if (i21 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i21 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.b(i22, currVelocity);
                    }
                    if (RecyclerView.V2) {
                        RecyclerView.this.f8041s2.b();
                    }
                } else {
                    d();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    androidx.recyclerview.widget.k kVar = recyclerView7.f8039r2;
                    if (kVar != null) {
                        kVar.f(recyclerView7, i11, i12);
                    }
                }
                if (Build.VERSION.SDK_INT >= 35) {
                    k.a(RecyclerView.this, Math.abs(overScroller.getCurrVelocity()));
                }
            }
            b0 b0Var3 = RecyclerView.this.f8030n.f8139g;
            if (b0Var3 != null && b0Var3.g()) {
                b0Var3.j(0, 0);
            }
            this.f8095e = false;
            if (this.f8096f) {
                c();
            } else {
                RecyclerView.this.setScrollState(0);
                RecyclerView.this.H1(1);
            }
        }
    }

    class g implements a.InterfaceC0109a {
        g() {
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0109a
        public void a(int i11, int i12) {
            RecyclerView.this.L0(i11, i12);
            RecyclerView.this.f8045w2 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0109a
        public void b(a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0109a
        public void c(a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0109a
        public void d(int i11, int i12) {
            RecyclerView.this.M0(i11, i12, false);
            RecyclerView.this.f8045w2 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0109a
        public void e(int i11, int i12, Object obj) {
            RecyclerView.this.K1(i11, i12, obj);
            RecyclerView.this.f8048x2 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0109a
        public g0 f(int i11) {
            g0 g0VarE0 = RecyclerView.this.e0(i11, true);
            if (g0VarE0 == null) {
                return null;
            }
            if (!RecyclerView.this.f8014f.n(g0VarE0.f8100a)) {
                return g0VarE0;
            }
            if (RecyclerView.Q2) {
                Log.d("RecyclerView", "assuming view holder cannot be find because it is hidden");
            }
            return null;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0109a
        public void g(int i11, int i12) {
            RecyclerView.this.K0(i11, i12);
            RecyclerView.this.f8045w2 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0109a
        public void h(int i11, int i12) {
            RecyclerView.this.M0(i11, i12, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f8045w2 = true;
            recyclerView.f8042t2.f8074d += i12;
        }

        void i(a.b bVar) {
            int i11 = bVar.f8223a;
            if (i11 == 1) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.f8030n.d1(recyclerView, bVar.f8224b, bVar.f8226d);
                return;
            }
            if (i11 == 2) {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.f8030n.g1(recyclerView2, bVar.f8224b, bVar.f8226d);
            } else if (i11 == 4) {
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.f8030n.i1(recyclerView3, bVar.f8224b, bVar.f8226d, bVar.f8225c);
            } else {
                if (i11 != 8) {
                    return;
                }
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.f8030n.f1(recyclerView4, bVar.f8224b, bVar.f8226d, 1);
            }
        }
    }

    public static abstract class g0 {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final List<Object> f8099t = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final View f8100a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        WeakReference<RecyclerView> f8101b;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f8109j;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        RecyclerView f8117r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        h<? extends g0> f8118s;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8102c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f8103d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f8104e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f8105f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f8106g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        g0 f8107h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        g0 f8108i = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        List<Object> f8110k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        List<Object> f8111l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f8112m = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        x f8113n = null;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f8114o = false;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f8115p = 0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f8116q = -1;

        public g0(@NonNull View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.f8100a = view;
        }

        private void g() {
            if (this.f8110k == null) {
                ArrayList arrayList = new ArrayList();
                this.f8110k = arrayList;
                this.f8111l = Collections.unmodifiableList(arrayList);
            }
        }

        boolean A() {
            return (this.f8109j & 2) != 0;
        }

        boolean B() {
            return (this.f8109j & 2) != 0;
        }

        void C(int i11, boolean z11) {
            if (this.f8103d == -1) {
                this.f8103d = this.f8102c;
            }
            if (this.f8106g == -1) {
                this.f8106g = this.f8102c;
            }
            if (z11) {
                this.f8106g += i11;
            }
            this.f8102c += i11;
            if (this.f8100a.getLayoutParams() != null) {
                ((r) this.f8100a.getLayoutParams()).f8159c = true;
            }
        }

        void D(RecyclerView recyclerView) {
            int i11 = this.f8116q;
            if (i11 != -1) {
                this.f8115p = i11;
            } else {
                this.f8115p = this.f8100a.getImportantForAccessibility();
            }
            recyclerView.u1(this, 4);
        }

        void E(RecyclerView recyclerView) {
            recyclerView.u1(this, this.f8115p);
            this.f8115p = 0;
        }

        void F() {
            if (RecyclerView.P2 && z()) {
                throw new IllegalStateException("Attempting to reset temp-detached ViewHolder: " + this + ". ViewHolders should be fully detached before resetting.");
            }
            this.f8109j = 0;
            this.f8102c = -1;
            this.f8103d = -1;
            this.f8104e = -1L;
            this.f8106g = -1;
            this.f8112m = 0;
            this.f8107h = null;
            this.f8108i = null;
            d();
            this.f8115p = 0;
            this.f8116q = -1;
            RecyclerView.t(this);
        }

        void G() {
            if (this.f8103d == -1) {
                this.f8103d = this.f8102c;
            }
        }

        void H(int i11, int i12) {
            this.f8109j = (i11 & i12) | (this.f8109j & (~i12));
        }

        public final void I(boolean z11) {
            int i11 = this.f8112m;
            int i12 = z11 ? i11 - 1 : i11 + 1;
            this.f8112m = i12;
            if (i12 < 0) {
                this.f8112m = 0;
                if (RecyclerView.P2) {
                    throw new RuntimeException("isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                }
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
            } else if (!z11 && i12 == 1) {
                this.f8109j |= 16;
            } else if (z11 && i12 == 0) {
                this.f8109j &= -17;
            }
            if (RecyclerView.Q2) {
                Log.d("RecyclerView", "setIsRecyclable val:" + z11 + ":" + this);
            }
        }

        void J(x xVar, boolean z11) {
            this.f8113n = xVar;
            this.f8114o = z11;
        }

        boolean K() {
            return (this.f8109j & 16) != 0;
        }

        boolean L() {
            return (this.f8109j & 128) != 0;
        }

        void M() {
            this.f8113n.O(this);
        }

        boolean N() {
            return (this.f8109j & 32) != 0;
        }

        void a(Object obj) {
            if (obj == null) {
                b(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
            } else if ((1024 & this.f8109j) == 0) {
                g();
                this.f8110k.add(obj);
            }
        }

        void b(int i11) {
            this.f8109j = i11 | this.f8109j;
        }

        void c() {
            this.f8103d = -1;
            this.f8106g = -1;
        }

        void d() {
            List<Object> list = this.f8110k;
            if (list != null) {
                list.clear();
            }
            this.f8109j &= -1025;
        }

        void e() {
            this.f8109j &= -33;
        }

        void f() {
            this.f8109j &= -257;
        }

        boolean h() {
            return (this.f8109j & 16) == 0 && ViewCompat.M(this.f8100a);
        }

        void i(int i11, int i12, boolean z11) {
            b(8);
            C(i12, z11);
            this.f8102c = i11;
        }

        public final int j() {
            RecyclerView recyclerView = this.f8117r;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.i0(this);
        }

        @Deprecated
        public final int k() {
            return l();
        }

        public final int l() {
            RecyclerView recyclerView;
            h adapter;
            int iI0;
            if (this.f8118s == null || (recyclerView = this.f8117r) == null || (adapter = recyclerView.getAdapter()) == null || (iI0 = this.f8117r.i0(this)) == -1) {
                return -1;
            }
            return adapter.d(this.f8118s, this, iI0);
        }

        public final long m() {
            return this.f8104e;
        }

        public final int n() {
            return this.f8105f;
        }

        public final int o() {
            int i11 = this.f8106g;
            return i11 == -1 ? this.f8102c : i11;
        }

        public final int p() {
            return this.f8103d;
        }

        List<Object> q() {
            if ((this.f8109j & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0) {
                return f8099t;
            }
            List<Object> list = this.f8110k;
            return (list == null || list.size() == 0) ? f8099t : this.f8111l;
        }

        boolean r(int i11) {
            return (i11 & this.f8109j) != 0;
        }

        boolean s() {
            return (this.f8109j & 512) != 0 || v();
        }

        boolean t() {
            return (this.f8100a.getParent() == null || this.f8100a.getParent() == this.f8117r) ? false : true;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.f8102c + " id=" + this.f8104e + ", oldPos=" + this.f8103d + ", pLpos:" + this.f8106g);
            if (y()) {
                sb2.append(" scrap ");
                sb2.append(this.f8114o ? "[changeScrap]" : "[attachedScrap]");
            }
            if (v()) {
                sb2.append(" invalid");
            }
            if (!u()) {
                sb2.append(" unbound");
            }
            if (B()) {
                sb2.append(" update");
            }
            if (x()) {
                sb2.append(" removed");
            }
            if (L()) {
                sb2.append(" ignored");
            }
            if (z()) {
                sb2.append(" tmpDetached");
            }
            if (!w()) {
                sb2.append(" not recyclable(" + this.f8112m + ")");
            }
            if (s()) {
                sb2.append(" undefined adapter position");
            }
            if (this.f8100a.getParent() == null) {
                sb2.append(" no parent");
            }
            sb2.append("}");
            return sb2.toString();
        }

        boolean u() {
            return (this.f8109j & 1) != 0;
        }

        boolean v() {
            return (this.f8109j & 4) != 0;
        }

        public final boolean w() {
            return (this.f8109j & 16) == 0 && !ViewCompat.M(this.f8100a);
        }

        boolean x() {
            return (this.f8109j & 8) != 0;
        }

        boolean y() {
            return this.f8113n != null;
        }

        boolean z() {
            return (this.f8109j & 256) != 0;
        }
    }

    static class i extends Observable<j> {
        i() {
        }

        public boolean a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public void b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).a();
            }
        }

        public void c(int i11, int i12) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).e(i11, i12, 1);
            }
        }

        public void d(int i11, int i12, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).c(i11, i12, obj);
            }
        }

        public void e(int i11, int i12) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).d(i11, i12);
            }
        }

        public void f(int i11, int i12) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).f(i11, i12);
            }
        }
    }

    private static final class k {
        public static void a(View view, float f11) {
            try {
                view.setFrameContentVelocity(f11);
            } catch (LinkageError unused) {
            }
        }
    }

    public interface l {
    }

    public static class m {
        @NonNull
        protected EdgeEffect a(@NonNull RecyclerView recyclerView, int i11) {
            throw null;
        }
    }

    private class o implements n.b {
        o() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n.b
        public void a(g0 g0Var) {
            g0Var.I(true);
            if (g0Var.f8107h != null && g0Var.f8108i == null) {
                g0Var.f8107h = null;
            }
            g0Var.f8108i = null;
            if (g0Var.K() || RecyclerView.this.g1(g0Var.f8100a) || !g0Var.z()) {
                return;
            }
            RecyclerView.this.removeDetachedView(g0Var.f8100a, false);
        }
    }

    public interface s {
        void a(@NonNull View view);

        void b(@NonNull View view);
    }

    public static abstract class t {
        public abstract boolean a(int i11, int i12);
    }

    public interface u {
        void a(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent);

        boolean b(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent);

        void c(boolean z11);
    }

    public static class w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        SparseArray<a> f8161a = new SparseArray<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f8162b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Set<h<?>> f8163c = Collections.newSetFromMap(new IdentityHashMap());

        static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final ArrayList<g0> f8164a = new ArrayList<>();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f8165b = 5;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            long f8166c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            long f8167d = 0;

            a() {
            }
        }

        private a i(int i11) {
            a aVar = this.f8161a.get(i11);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.f8161a.put(i11, aVar2);
            return aVar2;
        }

        void a() {
            this.f8162b++;
        }

        void b(@NonNull h<?> hVar) {
            this.f8163c.add(hVar);
        }

        public void c() {
            for (int i11 = 0; i11 < this.f8161a.size(); i11++) {
                a aVarValueAt = this.f8161a.valueAt(i11);
                Iterator<g0> it = aVarValueAt.f8164a.iterator();
                while (it.hasNext()) {
                    t7.a.b(it.next().f8100a);
                }
                aVarValueAt.f8164a.clear();
            }
        }

        void d() {
            this.f8162b--;
        }

        void e(@NonNull h<?> hVar, boolean z11) {
            this.f8163c.remove(hVar);
            if (this.f8163c.size() != 0 || z11) {
                return;
            }
            for (int i11 = 0; i11 < this.f8161a.size(); i11++) {
                SparseArray<a> sparseArray = this.f8161a;
                ArrayList<g0> arrayList = sparseArray.get(sparseArray.keyAt(i11)).f8164a;
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    t7.a.b(arrayList.get(i12).f8100a);
                }
            }
        }

        void f(int i11, long j11) {
            a aVarI = i(i11);
            aVarI.f8167d = l(aVarI.f8167d, j11);
        }

        void g(int i11, long j11) {
            a aVarI = i(i11);
            aVarI.f8166c = l(aVarI.f8166c, j11);
        }

        public g0 h(int i11) {
            a aVar = this.f8161a.get(i11);
            if (aVar == null || aVar.f8164a.isEmpty()) {
                return null;
            }
            ArrayList<g0> arrayList = aVar.f8164a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!arrayList.get(size).t()) {
                    return arrayList.remove(size);
                }
            }
            return null;
        }

        void j(h<?> hVar, h<?> hVar2, boolean z11) {
            if (hVar != null) {
                d();
            }
            if (!z11 && this.f8162b == 0) {
                c();
            }
            if (hVar2 != null) {
                a();
            }
        }

        public void k(g0 g0Var) {
            int iN = g0Var.n();
            ArrayList<g0> arrayList = i(iN).f8164a;
            if (this.f8161a.get(iN).f8165b <= arrayList.size()) {
                t7.a.b(g0Var.f8100a);
            } else {
                if (RecyclerView.P2 && arrayList.contains(g0Var)) {
                    throw new IllegalArgumentException("this scrap item already exists");
                }
                g0Var.F();
                arrayList.add(g0Var);
            }
        }

        long l(long j11, long j12) {
            return j11 == 0 ? j12 : ((j11 / 4) * 3) + (j12 / 4);
        }

        boolean m(int i11, long j11, long j12) {
            long j13 = i(i11).f8167d;
            return j13 == 0 || j11 + j13 < j12;
        }

        boolean n(int i11, long j11, long j12) {
            long j13 = i(i11).f8166c;
            return j13 == 0 || j11 + j13 < j12;
        }
    }

    public interface y {
        void a(@NonNull g0 g0Var);
    }

    private class z extends j {
        z() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void a() {
            RecyclerView.this.q(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f8042t2.f8077g = true;
            recyclerView.Y0(true);
            if (RecyclerView.this.f8012e.p()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void c(int i11, int i12, Object obj) {
            RecyclerView.this.q(null);
            if (RecyclerView.this.f8012e.r(i11, i12, obj)) {
                g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void d(int i11, int i12) {
            RecyclerView.this.q(null);
            if (RecyclerView.this.f8012e.s(i11, i12)) {
                g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void e(int i11, int i12, int i13) {
            RecyclerView.this.q(null);
            if (RecyclerView.this.f8012e.t(i11, i12, i13)) {
                g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void f(int i11, int i12) {
            RecyclerView.this.q(null);
            if (RecyclerView.this.f8012e.u(i11, i12)) {
                g();
            }
        }

        void g() {
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.A && recyclerView.f8049y) {
                ViewCompat.b0(recyclerView, recyclerView.f8020i);
            } else {
                recyclerView.M = true;
                recyclerView.requestLayout();
            }
        }
    }

    static {
        Class cls = Integer.TYPE;
        W2 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        X2 = new c();
        Y2 = new d0();
    }

    public RecyclerView(@NonNull Context context) {
        this(context, null);
    }

    private void A(Context context, String str, AttributeSet attributeSet, int i11, int i12) {
        Object[] objArr;
        Constructor constructor;
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            String strQ0 = q0(context, strTrim);
            try {
                Class<? extends U> clsAsSubclass = Class.forName(strQ0, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(q.class);
                try {
                    constructor = clsAsSubclass.getConstructor(W2);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i11), Integer.valueOf(i12)};
                } catch (NoSuchMethodException e11) {
                    objArr = null;
                    try {
                        constructor = clsAsSubclass.getConstructor(null);
                    } catch (NoSuchMethodException e12) {
                        e12.initCause(e11);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + strQ0, e12);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((q) constructor.newInstance(objArr));
            } catch (ClassCastException e13) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + strQ0, e13);
            } catch (ClassNotFoundException e14) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + strQ0, e14);
            } catch (IllegalAccessException e15) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + strQ0, e15);
            } catch (InstantiationException e16) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strQ0, e16);
            } catch (InvocationTargetException e17) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strQ0, e17);
            }
        }
    }

    private boolean C(int i11, int i12) {
        Z(this.B2);
        int[] iArr = this.B2;
        return (iArr[0] == i11 && iArr[1] == i12) ? false : true;
    }

    private boolean D0(View view, View view2, int i11) {
        int i12;
        if (view2 == null || view2 == this || view2 == view || W(view2) == null) {
            return false;
        }
        if (view == null || W(view) == null) {
            return true;
        }
        this.f8022j.set(0, 0, view.getWidth(), view.getHeight());
        this.f8024k.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.f8022j);
        offsetDescendantRectToMyCoords(view2, this.f8024k);
        byte b11 = -1;
        int i13 = this.f8030n.n0() == 1 ? -1 : 1;
        Rect rect = this.f8022j;
        int i14 = rect.left;
        Rect rect2 = this.f8024k;
        int i15 = rect2.left;
        if ((i14 < i15 || rect.right <= i15) && rect.right < rect2.right) {
            i12 = 1;
        } else {
            int i16 = rect.right;
            int i17 = rect2.right;
            i12 = ((i16 > i17 || i14 >= i17) && i14 > i15) ? -1 : 0;
        }
        int i18 = rect.top;
        int i19 = rect2.top;
        if ((i18 < i19 || rect.bottom <= i19) && rect.bottom < rect2.bottom) {
            b11 = 1;
        } else {
            int i21 = rect.bottom;
            int i22 = rect2.bottom;
            if ((i21 <= i22 && i18 < i22) || i18 <= i19) {
                b11 = 0;
            }
        }
        if (i11 == 1) {
            return b11 < 0 || (b11 == 0 && i12 * i13 < 0);
        }
        if (i11 == 2) {
            return b11 > 0 || (b11 == 0 && i12 * i13 > 0);
        }
        if (i11 == 17) {
            return i12 < 0;
        }
        if (i11 == 33) {
            return b11 < 0;
        }
        if (i11 == 66) {
            return i12 > 0;
        }
        if (i11 == 130) {
            return b11 > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i11 + U());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void E1(int i11) {
        boolean z11 = this.f8030n.z();
        int i12 = z11;
        if (this.f8030n.A()) {
            i12 = (z11 ? 1 : 0) | 2;
        }
        D1(i12, i11);
    }

    private void F() {
        int i11 = this.L;
        this.L = 0;
        if (i11 == 0 || !B0()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(2048);
        o7.b.c(accessibilityEventObtain, i11);
        sendAccessibilityEventUnchecked(accessibilityEventObtain);
    }

    private boolean F1(MotionEvent motionEvent) {
        boolean z11;
        EdgeEffect edgeEffect = this.X1;
        if (edgeEffect == null || androidx.core.widget.h.b(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
            z11 = false;
        } else {
            androidx.core.widget.h.d(this.X1, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
            z11 = true;
        }
        EdgeEffect edgeEffect2 = this.Z1;
        if (edgeEffect2 != null && androidx.core.widget.h.b(edgeEffect2) != 0.0f && !canScrollHorizontally(1)) {
            androidx.core.widget.h.d(this.Z1, 0.0f, motionEvent.getY() / getHeight());
            z11 = true;
        }
        EdgeEffect edgeEffect3 = this.Y1;
        if (edgeEffect3 != null && androidx.core.widget.h.b(edgeEffect3) != 0.0f && !canScrollVertically(-1)) {
            androidx.core.widget.h.d(this.Y1, 0.0f, motionEvent.getX() / getWidth());
            z11 = true;
        }
        EdgeEffect edgeEffect4 = this.f8004a2;
        if (edgeEffect4 == null || androidx.core.widget.h.b(edgeEffect4) == 0.0f || canScrollVertically(1)) {
            return z11;
        }
        androidx.core.widget.h.d(this.f8004a2, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    private void H() {
        this.f8042t2.a(1);
        V(this.f8042t2);
        this.f8042t2.f8080j = false;
        C1();
        this.f8016g.f();
        P0();
        X0();
        o1();
        c0 c0Var = this.f8042t2;
        c0Var.f8079i = c0Var.f8081k && this.f8048x2;
        this.f8048x2 = false;
        this.f8045w2 = false;
        c0Var.f8078h = c0Var.f8082l;
        c0Var.f8076f = this.f8028m.e();
        Z(this.B2);
        if (this.f8042t2.f8081k) {
            int iG = this.f8014f.g();
            for (int i11 = 0; i11 < iG; i11++) {
                g0 g0VarM0 = m0(this.f8014f.f(i11));
                if (!g0VarM0.L() && (!g0VarM0.v() || this.f8028m.i())) {
                    this.f8016g.e(g0VarM0, this.f8006b2.t(this.f8042t2, g0VarM0, n.e(g0VarM0), g0VarM0.q()));
                    if (this.f8042t2.f8079i && g0VarM0.A() && !g0VarM0.x() && !g0VarM0.L() && !g0VarM0.v()) {
                        this.f8016g.c(j0(g0VarM0), g0VarM0);
                    }
                }
            }
        }
        if (this.f8042t2.f8082l) {
            p1();
            c0 c0Var2 = this.f8042t2;
            boolean z11 = c0Var2.f8077g;
            c0Var2.f8077g = false;
            this.f8030n.j1(this.f8007c, c0Var2);
            this.f8042t2.f8077g = z11;
            for (int i12 = 0; i12 < this.f8014f.g(); i12++) {
                g0 g0VarM02 = m0(this.f8014f.f(i12));
                if (!g0VarM02.L() && !this.f8016g.i(g0VarM02)) {
                    int iE = n.e(g0VarM02);
                    boolean zR = g0VarM02.r(8192);
                    if (!zR) {
                        iE |= 4096;
                    }
                    n.c cVarT = this.f8006b2.t(this.f8042t2, g0VarM02, iE, g0VarM02.q());
                    if (zR) {
                        a1(g0VarM02, cVarT);
                    } else {
                        this.f8016g.a(g0VarM02, cVarT);
                    }
                }
            }
            u();
        } else {
            u();
        }
        Q0();
        G1(false);
        this.f8042t2.f8075e = 2;
    }

    private void H0(int i11, int i12, MotionEvent motionEvent, int i13) {
        q qVar = this.f8030n;
        if (qVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.F) {
            return;
        }
        int[] iArr = this.F2;
        iArr[0] = 0;
        iArr[1] = 0;
        boolean z11 = qVar.z();
        boolean zA = this.f8030n.A();
        int i14 = zA ? (z11 ? 1 : 0) | 2 : z11 ? 1 : 0;
        float height = motionEvent == null ? getHeight() / 2.0f : motionEvent.getY();
        float width = motionEvent == null ? getWidth() / 2.0f : motionEvent.getX();
        int iD1 = i11 - d1(i11, height);
        int iE1 = i12 - e1(i12, width);
        D1(i14, i13);
        if (K(z11 ? iD1 : 0, zA ? iE1 : 0, this.F2, this.D2, i13)) {
            int[] iArr2 = this.F2;
            iD1 -= iArr2[0];
            iE1 -= iArr2[1];
        }
        q1(z11 ? iD1 : 0, zA ? iE1 : 0, motionEvent, i13);
        androidx.recyclerview.widget.k kVar = this.f8039r2;
        if (kVar != null && (iD1 != 0 || iE1 != 0)) {
            kVar.f(this, iD1, iE1);
        }
        H1(i13);
    }

    private void I() {
        C1();
        P0();
        this.f8042t2.a(6);
        this.f8012e.j();
        this.f8042t2.f8076f = this.f8028m.e();
        this.f8042t2.f8074d = 0;
        if (this.f8009d != null && this.f8028m.b()) {
            Parcelable parcelable = this.f8009d.f8054c;
            if (parcelable != null) {
                this.f8030n.o1(parcelable);
            }
            this.f8009d = null;
        }
        c0 c0Var = this.f8042t2;
        c0Var.f8078h = false;
        this.f8030n.j1(this.f8007c, c0Var);
        c0 c0Var2 = this.f8042t2;
        c0Var2.f8077g = false;
        c0Var2.f8081k = c0Var2.f8081k && this.f8006b2 != null;
        c0Var2.f8075e = 4;
        Q0();
        G1(false);
    }

    private void J() {
        RecyclerView recyclerView;
        this.f8042t2.a(4);
        C1();
        P0();
        c0 c0Var = this.f8042t2;
        c0Var.f8075e = 1;
        if (c0Var.f8081k) {
            for (int iG = this.f8014f.g() - 1; iG >= 0; iG--) {
                g0 g0VarM0 = m0(this.f8014f.f(iG));
                if (!g0VarM0.L()) {
                    long jJ0 = j0(g0VarM0);
                    n.c cVarS = this.f8006b2.s(this.f8042t2, g0VarM0);
                    g0 g0VarG = this.f8016g.g(jJ0);
                    if (g0VarG == null || g0VarG.L()) {
                        this.f8016g.d(g0VarM0, cVarS);
                    } else {
                        boolean zH = this.f8016g.h(g0VarG);
                        boolean zH2 = this.f8016g.h(g0VarM0);
                        if (zH && g0VarG == g0VarM0) {
                            this.f8016g.d(g0VarM0, cVarS);
                        } else {
                            n.c cVarN = this.f8016g.n(g0VarG);
                            this.f8016g.d(g0VarM0, cVarS);
                            n.c cVarM = this.f8016g.m(g0VarM0);
                            if (cVarN == null) {
                                t0(jJ0, g0VarM0, g0VarG);
                            } else {
                                o(g0VarG, g0VarM0, cVarN, cVarM, zH, zH2);
                            }
                        }
                    }
                }
            }
            recyclerView = this;
            recyclerView.f8016g.o(recyclerView.M2);
        } else {
            recyclerView = this;
        }
        recyclerView.f8030n.y1(recyclerView.f8007c);
        c0 c0Var2 = recyclerView.f8042t2;
        c0Var2.f8073c = c0Var2.f8076f;
        recyclerView.f8010d1 = false;
        recyclerView.f8040s1 = false;
        c0Var2.f8081k = false;
        c0Var2.f8082l = false;
        recyclerView.f8030n.f8140h = false;
        ArrayList<g0> arrayList = recyclerView.f8007c.f8169b;
        if (arrayList != null) {
            arrayList.clear();
        }
        q qVar = recyclerView.f8030n;
        if (qVar.f8146n) {
            qVar.f8145m = 0;
            qVar.f8146n = false;
            recyclerView.f8007c.P();
        }
        recyclerView.f8030n.k1(recyclerView.f8042t2);
        Q0();
        G1(false);
        recyclerView.f8016g.f();
        int[] iArr = recyclerView.B2;
        if (C(iArr[0], iArr[1])) {
            N(0, 0);
        }
        b1();
        m1();
    }

    private void J1() {
        this.f8037q2.f();
        q qVar = this.f8030n;
        if (qVar != null) {
            qVar.X1();
        }
    }

    private boolean P(MotionEvent motionEvent) {
        u uVar = this.f8046x;
        if (uVar == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return Y(motionEvent);
        }
        uVar.a(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.f8046x = null;
        }
        return true;
    }

    private void S0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f8011d2) {
            int i11 = actionIndex == 0 ? 1 : 0;
            this.f8011d2 = motionEvent.getPointerId(i11);
            int x11 = (int) (motionEvent.getX(i11) + 0.5f);
            this.f8019h2 = x11;
            this.f8015f2 = x11;
            int y11 = (int) (motionEvent.getY(i11) + 0.5f);
            this.f8021i2 = y11;
            this.f8017g2 = y11;
        }
    }

    private boolean W0() {
        return this.f8006b2 != null && this.f8030n.Y1();
    }

    private void X0() {
        boolean z11;
        if (this.f8010d1) {
            this.f8012e.y();
            if (this.f8040s1) {
                this.f8030n.e1(this);
            }
        }
        if (W0()) {
            this.f8012e.w();
        } else {
            this.f8012e.j();
        }
        boolean z12 = this.f8045w2 || this.f8048x2;
        this.f8042t2.f8081k = this.C && this.f8006b2 != null && ((z11 = this.f8010d1) || z12 || this.f8030n.f8140h) && (!z11 || this.f8028m.i());
        c0 c0Var = this.f8042t2;
        c0Var.f8082l = c0Var.f8081k && z12 && !this.f8010d1 && W0();
    }

    private boolean Y(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.f8038r.size();
        for (int i11 = 0; i11 < size; i11++) {
            u uVar = this.f8038r.get(i11);
            if (uVar.b(this, motionEvent) && action != 3) {
                this.f8046x = uVar;
                return true;
            }
        }
        return false;
    }

    private void Z(int[] iArr) {
        int iG = this.f8014f.g();
        if (iG == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i11 = Integer.MAX_VALUE;
        int i12 = Integer.MIN_VALUE;
        for (int i13 = 0; i13 < iG; i13++) {
            g0 g0VarM0 = m0(this.f8014f.f(i13));
            if (!g0VarM0.L()) {
                int iO = g0VarM0.o();
                if (iO < i11) {
                    i11 = iO;
                }
                if (iO > i12) {
                    i12 = iO;
                }
            }
        }
        iArr[0] = i11;
        iArr[1] = i12;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void Z0(float r7, float r8, float r9, float r10) {
        /*
            r6 = this;
            r0 = 0
            int r1 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 1
            if (r1 >= 0) goto L21
            r6.R()
            android.widget.EdgeEffect r1 = r6.X1
            float r4 = -r8
            int r5 = r6.getWidth()
            float r5 = (float) r5
            float r4 = r4 / r5
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            float r9 = r2 - r9
            androidx.core.widget.h.d(r1, r4, r9)
        L1f:
            r9 = r3
            goto L3c
        L21:
            int r1 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r1 <= 0) goto L3b
            r6.S()
            android.widget.EdgeEffect r1 = r6.Z1
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r4 = r8 / r4
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            androidx.core.widget.h.d(r1, r4, r9)
            goto L1f
        L3b:
            r9 = 0
        L3c:
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r1 >= 0) goto L56
            r6.T()
            android.widget.EdgeEffect r9 = r6.Y1
            float r1 = -r10
            int r2 = r6.getHeight()
            float r2 = (float) r2
            float r1 = r1 / r2
            int r2 = r6.getWidth()
            float r2 = (float) r2
            float r7 = r7 / r2
            androidx.core.widget.h.d(r9, r1, r7)
            goto L72
        L56:
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r1 <= 0) goto L71
            r6.Q()
            android.widget.EdgeEffect r9 = r6.f8004a2
            int r1 = r6.getHeight()
            float r1 = (float) r1
            float r1 = r10 / r1
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r7 = r7 / r4
            float r2 = r2 - r7
            androidx.core.widget.h.d(r9, r1, r2)
            goto L72
        L71:
            r3 = r9
        L72:
            if (r3 != 0) goto L7e
            int r7 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r7 != 0) goto L7e
            int r7 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r7 == 0) goto L7d
            goto L7e
        L7d:
            return
        L7e:
            r6.postInvalidateOnAnimation()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.Z0(float, float, float, float):void");
    }

    static RecyclerView a0(@NonNull View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            RecyclerView recyclerViewA0 = a0(viewGroup.getChildAt(i11));
            if (recyclerViewA0 != null) {
                return recyclerViewA0;
            }
        }
        return null;
    }

    private View b0() {
        g0 g0VarC0;
        c0 c0Var = this.f8042t2;
        int i11 = c0Var.f8083m;
        if (i11 == -1) {
            i11 = 0;
        }
        int iB = c0Var.b();
        for (int i12 = i11; i12 < iB; i12++) {
            g0 g0VarC02 = c0(i12);
            if (g0VarC02 == null) {
                break;
            }
            if (g0VarC02.f8100a.hasFocusable()) {
                return g0VarC02.f8100a;
            }
        }
        int iMin = Math.min(iB, i11);
        do {
            iMin--;
            if (iMin < 0 || (g0VarC0 = c0(iMin)) == null) {
                return null;
            }
        } while (!g0VarC0.f8100a.hasFocusable());
        return g0VarC0.f8100a;
    }

    private void b1() {
        View viewFindViewById;
        if (!this.f8035p2 || this.f8028m == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            if (!this.f8014f.n(getFocusedChild())) {
                return;
            }
        }
        View viewB0 = null;
        g0 g0VarD0 = (this.f8042t2.f8084n == -1 || !this.f8028m.i()) ? null : d0(this.f8042t2.f8084n);
        if (g0VarD0 != null && !this.f8014f.n(g0VarD0.f8100a) && g0VarD0.f8100a.hasFocusable()) {
            viewB0 = g0VarD0.f8100a;
        } else if (this.f8014f.g() > 0) {
            viewB0 = b0();
        }
        if (viewB0 != null) {
            int i11 = this.f8042t2.f8085o;
            if (i11 != -1 && (viewFindViewById = viewB0.findViewById(i11)) != null && viewFindViewById.isFocusable()) {
                viewB0 = viewFindViewById;
            }
            viewB0.requestFocus();
        }
    }

    private void c1() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.X1;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.X1.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.Y1;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.Y1.isFinished();
        }
        EdgeEffect edgeEffect3 = this.Z1;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.Z1.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f8004a2;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.f8004a2.isFinished();
        }
        if (zIsFinished) {
            postInvalidateOnAnimation();
        }
    }

    private int d1(int i11, float f11) {
        float height = f11 / getHeight();
        float width = i11 / getWidth();
        EdgeEffect edgeEffect = this.X1;
        float f12 = 0.0f;
        if (edgeEffect == null || androidx.core.widget.h.b(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.Z1;
            if (edgeEffect2 != null && androidx.core.widget.h.b(edgeEffect2) != 0.0f) {
                if (canScrollHorizontally(1)) {
                    this.Z1.onRelease();
                } else {
                    float fD = androidx.core.widget.h.d(this.Z1, width, height);
                    if (androidx.core.widget.h.b(this.Z1) == 0.0f) {
                        this.Z1.onRelease();
                    }
                    f12 = fD;
                }
                invalidate();
            }
        } else {
            if (canScrollHorizontally(-1)) {
                this.X1.onRelease();
            } else {
                float f13 = -androidx.core.widget.h.d(this.X1, -width, 1.0f - height);
                if (androidx.core.widget.h.b(this.X1) == 0.0f) {
                    this.X1.onRelease();
                }
                f12 = f13;
            }
            invalidate();
        }
        return Math.round(f12 * getWidth());
    }

    private int e1(int i11, float f11) {
        float width = f11 / getWidth();
        float height = i11 / getHeight();
        EdgeEffect edgeEffect = this.Y1;
        float f12 = 0.0f;
        if (edgeEffect == null || androidx.core.widget.h.b(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.f8004a2;
            if (edgeEffect2 != null && androidx.core.widget.h.b(edgeEffect2) != 0.0f) {
                if (canScrollVertically(1)) {
                    this.f8004a2.onRelease();
                } else {
                    float fD = androidx.core.widget.h.d(this.f8004a2, height, 1.0f - width);
                    if (androidx.core.widget.h.b(this.f8004a2) == 0.0f) {
                        this.f8004a2.onRelease();
                    }
                    f12 = fD;
                }
                invalidate();
            }
        } else {
            if (canScrollVertically(-1)) {
                this.Y1.onRelease();
            } else {
                float f13 = -androidx.core.widget.h.d(this.Y1, -height, width);
                if (androidx.core.widget.h.b(this.Y1) == 0.0f) {
                    this.Y1.onRelease();
                }
                f12 = f13;
            }
            invalidate();
        }
        return Math.round(f12 * getHeight());
    }

    private boolean g0(int i11, int i12, int i13, int i14) {
        int iMax;
        int i15;
        q qVar = this.f8030n;
        if (qVar == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.F) {
            return false;
        }
        boolean z11 = qVar.z();
        boolean zA = this.f8030n.A();
        if (!z11 || Math.abs(i11) < i13) {
            i11 = 0;
        }
        if (!zA || Math.abs(i12) < i13) {
            i12 = 0;
        }
        if (i11 == 0 && i12 == 0) {
            return false;
        }
        if (i11 == 0) {
            iMax = 0;
        } else {
            EdgeEffect edgeEffect = this.X1;
            if (edgeEffect == null || androidx.core.widget.h.b(edgeEffect) == 0.0f) {
                EdgeEffect edgeEffect2 = this.Z1;
                if (edgeEffect2 != null && androidx.core.widget.h.b(edgeEffect2) != 0.0f) {
                    if (v1(this.Z1, i11, getWidth())) {
                        this.Z1.onAbsorb(i11);
                        i11 = 0;
                    }
                    iMax = i11;
                    i11 = 0;
                }
                iMax = 0;
            } else {
                int i16 = -i11;
                if (v1(this.X1, i16, getWidth())) {
                    this.X1.onAbsorb(i16);
                    i11 = 0;
                }
                iMax = i11;
                i11 = 0;
            }
        }
        if (i12 == 0) {
            i15 = i12;
            i12 = 0;
        } else {
            EdgeEffect edgeEffect3 = this.Y1;
            if (edgeEffect3 == null || androidx.core.widget.h.b(edgeEffect3) == 0.0f) {
                EdgeEffect edgeEffect4 = this.f8004a2;
                if (edgeEffect4 != null && androidx.core.widget.h.b(edgeEffect4) != 0.0f) {
                    if (v1(this.f8004a2, i12, getHeight())) {
                        this.f8004a2.onAbsorb(i12);
                        i12 = 0;
                    }
                    i15 = 0;
                }
                i15 = i12;
                i12 = 0;
            } else {
                int i17 = -i12;
                if (v1(this.Y1, i17, getHeight())) {
                    this.Y1.onAbsorb(i17);
                    i12 = 0;
                }
                i15 = 0;
            }
        }
        if (iMax != 0 || i12 != 0) {
            int i18 = -i14;
            iMax = Math.max(i18, Math.min(iMax, i14));
            i12 = Math.max(i18, Math.min(i12, i14));
            E1(1);
            this.f8037q2.b(iMax, i12);
        }
        if (i11 == 0 && i15 == 0) {
            return (iMax == 0 && i12 == 0) ? false : true;
        }
        float f11 = i11;
        float f12 = i15;
        if (!dispatchNestedPreFling(f11, f12)) {
            boolean z12 = z11 || zA;
            dispatchNestedFling(f11, f12, z12);
            t tVar = this.f8025k2;
            if (tVar != null && tVar.a(i11, i15)) {
                return true;
            }
            if (z12) {
                E1(1);
                int i19 = -i14;
                this.f8037q2.b(Math.max(i19, Math.min(i11, i14)), Math.max(i19, Math.min(i15, i14)));
                return true;
            }
        }
        return false;
    }

    private androidx.core.view.x getScrollingChildHelper() {
        if (this.C2 == null) {
            this.C2 = new androidx.core.view.x(this);
        }
        return this.C2;
    }

    private void i(g0 g0Var) {
        View view = g0Var.f8100a;
        boolean z11 = view.getParent() == this;
        this.f8007c.O(l0(view));
        if (g0Var.z()) {
            this.f8014f.c(view, -1, view.getLayoutParams(), true);
        } else if (z11) {
            this.f8014f.k(view);
        } else {
            this.f8014f.b(view, true);
        }
    }

    private void l1(@NonNull View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.f8022j.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof r) {
            r rVar = (r) layoutParams;
            if (!rVar.f8159c) {
                Rect rect = rVar.f8158b;
                Rect rect2 = this.f8022j;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.f8022j);
            offsetRectIntoDescendantCoords(view, this.f8022j);
        }
        this.f8030n.F1(this, view, this.f8022j, !this.C, view2 == null);
    }

    static g0 m0(View view) {
        if (view == null) {
            return null;
        }
        return ((r) view.getLayoutParams()).f8157a;
    }

    private void m1() {
        c0 c0Var = this.f8042t2;
        c0Var.f8084n = -1L;
        c0Var.f8083m = -1;
        c0Var.f8085o = -1;
    }

    private void n1() {
        VelocityTracker velocityTracker = this.f8013e2;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        H1(0);
        c1();
    }

    private void o(@NonNull g0 g0Var, @NonNull g0 g0Var2, @NonNull n.c cVar, @NonNull n.c cVar2, boolean z11, boolean z12) {
        g0Var.I(false);
        if (z11) {
            i(g0Var);
        }
        if (g0Var != g0Var2) {
            if (z12) {
                i(g0Var2);
            }
            g0Var.f8107h = g0Var2;
            i(g0Var);
            this.f8007c.O(g0Var);
            g0Var2.I(false);
            g0Var2.f8108i = g0Var;
        }
        if (this.f8006b2.b(g0Var, g0Var2, cVar, cVar2)) {
            V0();
        }
    }

    static void o0(View view, Rect rect) {
        r rVar = (r) view.getLayoutParams();
        Rect rect2 = rVar.f8158b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) rVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) rVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) rVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) rVar).bottomMargin);
    }

    private void o1() {
        View focusedChild = (this.f8035p2 && hasFocus() && this.f8028m != null) ? getFocusedChild() : null;
        g0 g0VarX = focusedChild != null ? X(focusedChild) : null;
        if (g0VarX == null) {
            m1();
            return;
        }
        this.f8042t2.f8084n = this.f8028m.i() ? g0VarX.m() : -1L;
        this.f8042t2.f8083m = this.f8010d1 ? -1 : g0VarX.x() ? g0VarX.f8103d : g0VarX.j();
        this.f8042t2.f8085o = p0(g0VarX.f8100a);
    }

    private int p0(View view) {
        int id2 = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id2 = view.getId();
            }
        }
        return id2;
    }

    private String q0(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + com.modiface.mfecommon.utils.h.f20778d + str;
    }

    private void s() {
        n1();
        setScrollState(0);
    }

    private float s0(int i11) {
        double dLog = Math.log((Math.abs(i11) * 0.35f) / (this.f8003a * 0.015f));
        float f11 = S2;
        return (float) (((double) (this.f8003a * 0.015f)) * Math.exp((((double) f11) / (((double) f11) - 1.0d)) * dLog));
    }

    public static void setDebugAssertionsEnabled(boolean z11) {
        P2 = z11;
    }

    public static void setVerboseLoggingEnabled(boolean z11) {
        Q2 = z11;
    }

    static void t(@NonNull g0 g0Var) {
        WeakReference<RecyclerView> weakReference = g0Var.f8101b;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == g0Var.f8100a) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            g0Var.f8101b = null;
        }
    }

    private void t0(long j11, g0 g0Var, g0 g0Var2) {
        int iG = this.f8014f.g();
        for (int i11 = 0; i11 < iG; i11++) {
            g0 g0VarM0 = m0(this.f8014f.f(i11));
            if (g0VarM0 != g0Var && j0(g0VarM0) == j11) {
                h hVar = this.f8028m;
                if (hVar == null || !hVar.i()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + g0VarM0 + " \n View Holder 2:" + g0Var + U());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + g0VarM0 + " \n View Holder 2:" + g0Var + U());
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + g0Var2 + " cannot be found but it is necessary for " + g0Var + U());
    }

    private void t1(h<?> hVar, boolean z11, boolean z12) {
        h hVar2 = this.f8028m;
        if (hVar2 != null) {
            hVar2.A(this.f8005b);
            this.f8028m.t(this);
        }
        if (!z11 || z12) {
            f1();
        }
        this.f8012e.y();
        h<?> hVar3 = this.f8028m;
        this.f8028m = hVar;
        if (hVar != null) {
            hVar.y(this.f8005b);
            hVar.p(this);
        }
        q qVar = this.f8030n;
        if (qVar != null) {
            qVar.Q0(hVar3, this.f8028m);
        }
        this.f8007c.y(hVar3, this.f8028m, z11);
        this.f8042t2.f8077g = true;
    }

    private boolean v0() {
        int iG = this.f8014f.g();
        for (int i11 = 0; i11 < iG; i11++) {
            g0 g0VarM0 = m0(this.f8014f.f(i11));
            if (g0VarM0 != null && !g0VarM0.L() && g0VarM0.A()) {
                return true;
            }
        }
        return false;
    }

    private boolean v1(@NonNull EdgeEffect edgeEffect, int i11, int i12) {
        if (i11 > 0) {
            return true;
        }
        return s0(-i11) < androidx.core.widget.h.b(edgeEffect) * ((float) i12);
    }

    private int x(int i11, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i12) {
        if (i11 > 0 && edgeEffect != null && androidx.core.widget.h.b(edgeEffect) != 0.0f) {
            int iRound = Math.round(((-i12) / 4.0f) * androidx.core.widget.h.d(edgeEffect, ((-i11) * 4.0f) / i12, 0.5f));
            if (iRound != i11) {
                edgeEffect.finish();
            }
            return i11 - iRound;
        }
        if (i11 >= 0 || edgeEffect2 == null || androidx.core.widget.h.b(edgeEffect2) == 0.0f) {
            return i11;
        }
        float f11 = i12;
        int iRound2 = Math.round((f11 / 4.0f) * androidx.core.widget.h.d(edgeEffect2, (i11 * 4.0f) / f11, 0.5f));
        if (iRound2 != i11) {
            edgeEffect2.finish();
        }
        return i11 - iRound2;
    }

    private void x0() {
        if (ViewCompat.x(this) == 0) {
            ViewCompat.s0(this, 8);
        }
    }

    private void y0() {
        this.f8014f = new androidx.recyclerview.widget.f(new f());
    }

    void A0() {
        this.f8004a2 = null;
        this.Y1 = null;
        this.Z1 = null;
        this.X1 = null;
    }

    void A1(int i11, int i12, Interpolator interpolator, int i13, boolean z11) {
        q qVar = this.f8030n;
        if (qVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.F) {
            return;
        }
        if (!qVar.z()) {
            i11 = 0;
        }
        if (!this.f8030n.A()) {
            i12 = 0;
        }
        if (i11 == 0 && i12 == 0) {
            return;
        }
        if (i13 != Integer.MIN_VALUE && i13 <= 0) {
            scrollBy(i11, i12);
            return;
        }
        if (z11) {
            int i14 = i11 != 0 ? 1 : 0;
            if (i12 != 0) {
                i14 |= 2;
            }
            D1(i14, 1);
        }
        this.f8037q2.e(i11, i12, i13, interpolator);
    }

    void B(int i11, int i12) {
        setMeasuredDimension(q.C(i11, getPaddingLeft() + getPaddingRight(), ViewCompat.A(this)), q.C(i12, getPaddingTop() + getPaddingBottom(), ViewCompat.z(this)));
    }

    boolean B0() {
        AccessibilityManager accessibilityManager = this.N;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    public void B1(int i11) {
        if (this.F) {
            return;
        }
        q qVar = this.f8030n;
        if (qVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            qVar.V1(this, this.f8042t2, i11);
        }
    }

    public boolean C0() {
        return this.f8047x1 > 0;
    }

    void C1() {
        int i11 = this.D + 1;
        this.D = i11;
        if (i11 != 1 || this.F) {
            return;
        }
        this.E = false;
    }

    void D(View view) {
        g0 g0VarM0 = m0(view);
        N0(view);
        h hVar = this.f8028m;
        if (hVar != null && g0VarM0 != null) {
            hVar.v(g0VarM0);
        }
        List<s> list = this.Q;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.Q.get(size).b(view);
            }
        }
    }

    public boolean D1(int i11, int i12) {
        return getScrollingChildHelper().p(i11, i12);
    }

    void E(View view) {
        g0 g0VarM0 = m0(view);
        O0(view);
        h hVar = this.f8028m;
        if (hVar != null && g0VarM0 != null) {
            hVar.w(g0VarM0);
        }
        List<s> list = this.Q;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.Q.get(size).a(view);
            }
        }
    }

    void E0(int i11) {
        if (this.f8030n == null) {
            return;
        }
        setScrollState(2);
        this.f8030n.K1(i11);
        awakenScrollBars();
    }

    void F0() {
        int iJ = this.f8014f.j();
        for (int i11 = 0; i11 < iJ; i11++) {
            ((r) this.f8014f.i(i11).getLayoutParams()).f8159c = true;
        }
        this.f8007c.s();
    }

    void G() {
        if (this.f8028m == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.f8030n == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        this.f8042t2.f8080j = false;
        boolean z11 = this.I2 && !(this.J2 == getWidth() && this.K2 == getHeight());
        this.J2 = 0;
        this.K2 = 0;
        this.I2 = false;
        if (this.f8042t2.f8075e == 1) {
            H();
            this.f8030n.M1(this);
            I();
        } else if (this.f8012e.q() || z11 || this.f8030n.y0() != getWidth() || this.f8030n.l0() != getHeight()) {
            this.f8030n.M1(this);
            I();
        } else {
            this.f8030n.M1(this);
        }
        J();
    }

    void G0() {
        int iJ = this.f8014f.j();
        for (int i11 = 0; i11 < iJ; i11++) {
            g0 g0VarM0 = m0(this.f8014f.i(i11));
            if (g0VarM0 != null && !g0VarM0.L()) {
                g0VarM0.b(6);
            }
        }
        F0();
        this.f8007c.t();
    }

    void G1(boolean z11) {
        if (this.D < 1) {
            if (P2) {
                throw new IllegalStateException("stopInterceptRequestLayout was called more times than startInterceptRequestLayout." + U());
            }
            this.D = 1;
        }
        if (!z11 && !this.F) {
            this.E = false;
        }
        if (this.D == 1) {
            if (z11 && this.E && !this.F && this.f8030n != null && this.f8028m != null) {
                G();
            }
            if (!this.F) {
                this.E = false;
            }
        }
        this.D--;
    }

    public void H1(int i11) {
        getScrollingChildHelper().r(i11);
    }

    public void I0(int i11) {
        int iG = this.f8014f.g();
        for (int i12 = 0; i12 < iG; i12++) {
            this.f8014f.f(i12).offsetLeftAndRight(i11);
        }
    }

    public void I1() {
        setScrollState(0);
        J1();
    }

    public void J0(int i11) {
        int iG = this.f8014f.g();
        for (int i12 = 0; i12 < iG; i12++) {
            this.f8014f.f(i12).offsetTopAndBottom(i11);
        }
    }

    public boolean K(int i11, int i12, int[] iArr, int[] iArr2, int i13) {
        return getScrollingChildHelper().d(i11, i12, iArr, iArr2, i13);
    }

    void K0(int i11, int i12) {
        int iJ = this.f8014f.j();
        for (int i13 = 0; i13 < iJ; i13++) {
            g0 g0VarM0 = m0(this.f8014f.i(i13));
            if (g0VarM0 != null && !g0VarM0.L() && g0VarM0.f8102c >= i11) {
                if (Q2) {
                    Log.d("RecyclerView", "offsetPositionRecordsForInsert attached child " + i13 + " holder " + g0VarM0 + " now at position " + (g0VarM0.f8102c + i12));
                }
                g0VarM0.C(i12, false);
                this.f8042t2.f8077g = true;
            }
        }
        this.f8007c.v(i11, i12);
        requestLayout();
    }

    void K1(int i11, int i12, Object obj) {
        int i13;
        int iJ = this.f8014f.j();
        int i14 = i11 + i12;
        for (int i15 = 0; i15 < iJ; i15++) {
            View viewI = this.f8014f.i(i15);
            g0 g0VarM0 = m0(viewI);
            if (g0VarM0 != null && !g0VarM0.L() && (i13 = g0VarM0.f8102c) >= i11 && i13 < i14) {
                g0VarM0.b(2);
                g0VarM0.a(obj);
                ((r) viewI.getLayoutParams()).f8159c = true;
            }
        }
        this.f8007c.R(i11, i12);
    }

    public final void L(int i11, int i12, int i13, int i14, int[] iArr, int i15, @NonNull int[] iArr2) {
        getScrollingChildHelper().e(i11, i12, i13, i14, iArr, i15, iArr2);
    }

    void L0(int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        int iJ = this.f8014f.j();
        if (i11 < i12) {
            i15 = -1;
            i14 = i11;
            i13 = i12;
        } else {
            i13 = i11;
            i14 = i12;
            i15 = 1;
        }
        for (int i17 = 0; i17 < iJ; i17++) {
            g0 g0VarM0 = m0(this.f8014f.i(i17));
            if (g0VarM0 != null && (i16 = g0VarM0.f8102c) >= i14 && i16 <= i13) {
                if (Q2) {
                    Log.d("RecyclerView", "offsetPositionRecordsForMove attached child " + i17 + " holder " + g0VarM0);
                }
                if (g0VarM0.f8102c == i11) {
                    g0VarM0.C(i12 - i11, false);
                } else {
                    g0VarM0.C(i15, false);
                }
                this.f8042t2.f8077g = true;
            }
        }
        this.f8007c.w(i11, i12);
        requestLayout();
    }

    void M(int i11) {
        q qVar = this.f8030n;
        if (qVar != null) {
            qVar.q1(i11);
        }
        T0(i11);
        v vVar = this.f8043u2;
        if (vVar != null) {
            vVar.a(this, i11);
        }
        List<v> list = this.f8044v2;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f8044v2.get(size).a(this, i11);
            }
        }
    }

    void M0(int i11, int i12, boolean z11) {
        int i13 = i11 + i12;
        int iJ = this.f8014f.j();
        for (int i14 = 0; i14 < iJ; i14++) {
            g0 g0VarM0 = m0(this.f8014f.i(i14));
            if (g0VarM0 != null && !g0VarM0.L()) {
                int i15 = g0VarM0.f8102c;
                if (i15 >= i13) {
                    if (Q2) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove attached child " + i14 + " holder " + g0VarM0 + " now at position " + (g0VarM0.f8102c - i12));
                    }
                    g0VarM0.C(-i12, z11);
                    this.f8042t2.f8077g = true;
                } else if (i15 >= i11) {
                    if (Q2) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove attached child " + i14 + " holder " + g0VarM0 + " now REMOVED");
                    }
                    g0VarM0.i(i11 - 1, -i12, z11);
                    this.f8042t2.f8077g = true;
                }
            }
        }
        this.f8007c.x(i11, i12, z11);
        requestLayout();
    }

    void N(int i11, int i12) {
        this.f8050y1++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i11, scrollY - i12);
        U0(i11, i12);
        v vVar = this.f8043u2;
        if (vVar != null) {
            vVar.b(this, i11, i12);
        }
        List<v> list = this.f8044v2;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f8044v2.get(size).b(this, i11, i12);
            }
        }
        this.f8050y1--;
    }

    void O() {
        int i11;
        for (int size = this.G2.size() - 1; size >= 0; size--) {
            g0 g0Var = this.G2.get(size);
            if (g0Var.f8100a.getParent() == this && !g0Var.L() && (i11 = g0Var.f8116q) != -1) {
                g0Var.f8100a.setImportantForAccessibility(i11);
                g0Var.f8116q = -1;
            }
        }
        this.G2.clear();
    }

    void P0() {
        this.f8047x1++;
    }

    void Q() {
        if (this.f8004a2 != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.W1.a(this, 3);
        this.f8004a2 = edgeEffectA;
        if (this.f8018h) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    void Q0() {
        R0(true);
    }

    void R() {
        if (this.X1 != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.W1.a(this, 0);
        this.X1 = edgeEffectA;
        if (this.f8018h) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void R0(boolean z11) {
        int i11 = this.f8047x1 - 1;
        this.f8047x1 = i11;
        if (i11 < 1) {
            if (P2 && i11 < 0) {
                throw new IllegalStateException("layout or scroll counter cannot go below zero.Some calls are not matching" + U());
            }
            this.f8047x1 = 0;
            if (z11) {
                F();
                O();
            }
        }
    }

    void S() {
        if (this.Z1 != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.W1.a(this, 2);
        this.Z1 = edgeEffectA;
        if (this.f8018h) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void T() {
        if (this.Y1 != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.W1.a(this, 1);
        this.Y1 = edgeEffectA;
        if (this.f8018h) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    String U() {
        return " " + super.toString() + ", adapter:" + this.f8028m + ", layout:" + this.f8030n + ", context:" + getContext();
    }

    final void V(c0 c0Var) {
        if (getScrollState() != 2) {
            c0Var.f8086p = 0;
            c0Var.f8087q = 0;
        } else {
            OverScroller overScroller = this.f8037q2.f8093c;
            c0Var.f8086p = overScroller.getFinalX() - overScroller.getCurrX();
            c0Var.f8087q = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    void V0() {
        if (this.f8052z2 || !this.f8049y) {
            return;
        }
        ViewCompat.b0(this, this.H2);
        this.f8052z2 = true;
    }

    public View W(@NonNull View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public g0 X(@NonNull View view) {
        View viewW = W(view);
        if (viewW == null) {
            return null;
        }
        return l0(viewW);
    }

    void Y0(boolean z11) {
        this.f8040s1 = z11 | this.f8040s1;
        this.f8010d1 = true;
        G0();
    }

    void a1(g0 g0Var, n.c cVar) {
        g0Var.H(0, 8192);
        if (this.f8042t2.f8079i && g0Var.A() && !g0Var.x() && !g0Var.L()) {
            this.f8016g.c(j0(g0Var), g0Var);
        }
        this.f8016g.e(g0Var, cVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i11, int i12) {
        q qVar = this.f8030n;
        if (qVar == null || !qVar.R0(this, arrayList, i11, i12)) {
            super.addFocusables(arrayList, i11, i12);
        }
    }

    void b(int i11, int i12) {
        if (i11 < 0) {
            R();
            if (this.X1.isFinished()) {
                this.X1.onAbsorb(-i11);
            }
        } else if (i11 > 0) {
            S();
            if (this.Z1.isFinished()) {
                this.Z1.onAbsorb(i11);
            }
        }
        if (i12 < 0) {
            T();
            if (this.Y1.isFinished()) {
                this.Y1.onAbsorb(-i12);
            }
        } else if (i12 > 0) {
            Q();
            if (this.f8004a2.isFinished()) {
                this.f8004a2.onAbsorb(i12);
            }
        }
        if (i11 == 0 && i12 == 0) {
            return;
        }
        postInvalidateOnAnimation();
    }

    public g0 c0(int i11) {
        g0 g0Var = null;
        if (this.f8010d1) {
            return null;
        }
        int iJ = this.f8014f.j();
        for (int i12 = 0; i12 < iJ; i12++) {
            g0 g0VarM0 = m0(this.f8014f.i(i12));
            if (g0VarM0 != null && !g0VarM0.x() && i0(g0VarM0) == i11) {
                if (!this.f8014f.n(g0VarM0.f8100a)) {
                    return g0VarM0;
                }
                g0Var = g0VarM0;
            }
        }
        return g0Var;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof r) && this.f8030n.B((r) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        q qVar = this.f8030n;
        if (qVar != null && qVar.z()) {
            return this.f8030n.F(this.f8042t2);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        q qVar = this.f8030n;
        if (qVar != null && qVar.z()) {
            return this.f8030n.G(this.f8042t2);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        q qVar = this.f8030n;
        if (qVar != null && qVar.z()) {
            return this.f8030n.H(this.f8042t2);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        q qVar = this.f8030n;
        if (qVar != null && qVar.A()) {
            return this.f8030n.I(this.f8042t2);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        q qVar = this.f8030n;
        if (qVar != null && qVar.A()) {
            return this.f8030n.J(this.f8042t2);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        q qVar = this.f8030n;
        if (qVar != null && qVar.A()) {
            return this.f8030n.K(this.f8042t2);
        }
        return 0;
    }

    public g0 d0(long j11) {
        h hVar = this.f8028m;
        g0 g0Var = null;
        if (hVar != null && hVar.i()) {
            int iJ = this.f8014f.j();
            for (int i11 = 0; i11 < iJ; i11++) {
                g0 g0VarM0 = m0(this.f8014f.i(i11));
                if (g0VarM0 != null && !g0VarM0.x() && g0VarM0.m() == j11) {
                    if (!this.f8014f.n(g0VarM0.f8100a)) {
                        return g0VarM0;
                    }
                    g0Var = g0VarM0;
                }
            }
        }
        return g0Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        q layoutManager = getLayoutManager();
        int iE = 0;
        if (layoutManager == null) {
            return false;
        }
        if (layoutManager.A()) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 92 || keyCode == 93) {
                int measuredHeight = getMeasuredHeight();
                if (keyCode == 93) {
                    z1(0, measuredHeight, null, Integer.MIN_VALUE);
                } else {
                    z1(0, -measuredHeight, null, Integer.MIN_VALUE);
                }
                return true;
            }
            if (keyCode == 122 || keyCode == 123) {
                boolean zG0 = layoutManager.G0();
                if (keyCode == 122) {
                    if (zG0) {
                        iE = getAdapter().e();
                    }
                } else if (!zG0) {
                    iE = getAdapter().e();
                }
                B1(iE);
                return true;
            }
        } else if (layoutManager.z()) {
            int keyCode2 = keyEvent.getKeyCode();
            if (keyCode2 == 92 || keyCode2 == 93) {
                int measuredWidth = getMeasuredWidth();
                if (keyCode2 == 93) {
                    z1(measuredWidth, 0, null, Integer.MIN_VALUE);
                } else {
                    z1(-measuredWidth, 0, null, Integer.MIN_VALUE);
                }
                return true;
            }
            if (keyCode2 == 122 || keyCode2 == 123) {
                boolean zG02 = layoutManager.G0();
                if (keyCode2 == 122) {
                    if (zG02) {
                        iE = getAdapter().e();
                    }
                } else if (!zG02) {
                    iE = getAdapter().e();
                }
                B1(iE);
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f11, float f12, boolean z11) {
        return getScrollingChildHelper().a(f11, f12, z11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f11, float f12) {
        return getScrollingChildHelper().b(f11, f12);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i11, int i12, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i11, i12, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i11, int i12, int i13, int i14, int[] iArr) {
        return getScrollingChildHelper().f(i11, i12, i13, i14, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        boolean z11;
        super.draw(canvas);
        int size = this.f8036q.size();
        boolean z12 = false;
        for (int i11 = 0; i11 < size; i11++) {
            this.f8036q.get(i11).i(canvas, this, this.f8042t2);
        }
        EdgeEffect edgeEffect = this.X1;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z11 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f8018h ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.X1;
            z11 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.Y1;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f8018h) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.Y1;
            z11 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.Z1;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f8018h ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.Z1;
            z11 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.f8004a2;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f8018h) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f8004a2;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z12 = true;
            }
            z11 |= z12;
            canvas.restoreToCount(iSave4);
        }
        if ((z11 || this.f8006b2 == null || this.f8036q.size() <= 0 || !this.f8006b2.p()) ? z11 : true) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(@NonNull Canvas canvas, View view, long j11) {
        return super.drawChild(canvas, view, j11);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    androidx.recyclerview.widget.RecyclerView.g0 e0(int r6, boolean r7) {
        /*
            r5 = this;
            androidx.recyclerview.widget.f r0 = r5.f8014f
            int r0 = r0.j()
            r1 = 0
            r2 = 0
        L8:
            if (r2 >= r0) goto L3a
            androidx.recyclerview.widget.f r3 = r5.f8014f
            android.view.View r3 = r3.i(r2)
            androidx.recyclerview.widget.RecyclerView$g0 r3 = m0(r3)
            if (r3 == 0) goto L37
            boolean r4 = r3.x()
            if (r4 != 0) goto L37
            if (r7 == 0) goto L23
            int r4 = r3.f8102c
            if (r4 == r6) goto L2a
            goto L37
        L23:
            int r4 = r3.o()
            if (r4 == r6) goto L2a
            goto L37
        L2a:
            androidx.recyclerview.widget.f r1 = r5.f8014f
            android.view.View r4 = r3.f8100a
            boolean r1 = r1.n(r4)
            if (r1 == 0) goto L36
            r1 = r3
            goto L37
        L36:
            return r3
        L37:
            int r2 = r2 + 1
            goto L8
        L3a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.e0(int, boolean):androidx.recyclerview.widget.RecyclerView$g0");
    }

    public boolean f0(int i11, int i12) {
        return g0(i11, i12, this.f8027l2, this.f8029m2);
    }

    void f1() {
        n nVar = this.f8006b2;
        if (nVar != null) {
            nVar.k();
        }
        q qVar = this.f8030n;
        if (qVar != null) {
            qVar.x1(this.f8007c);
            this.f8030n.y1(this.f8007c);
        }
        this.f8007c.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0071  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View focusSearch(android.view.View r8, int r9) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.focusSearch(android.view.View, int):android.view.View");
    }

    boolean g1(View view) {
        C1();
        boolean zR = this.f8014f.r(view);
        if (zR) {
            g0 g0VarM0 = m0(view);
            this.f8007c.O(g0VarM0);
            this.f8007c.H(g0VarM0);
            if (Q2) {
                Log.d("RecyclerView", "after removing animated view: " + view + ", " + this);
            }
        }
        G1(!zR);
        return zR;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        q qVar = this.f8030n;
        if (qVar != null) {
            return qVar.S();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + U());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        q qVar = this.f8030n;
        if (qVar != null) {
            return qVar.T(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + U());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public h getAdapter() {
        return this.f8028m;
    }

    @Override // android.view.View
    public int getBaseline() {
        q qVar = this.f8030n;
        return qVar != null ? qVar.V() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i11, int i12) {
        return super.getChildDrawingOrder(i11, i12);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f8018h;
    }

    public androidx.recyclerview.widget.s getCompatAccessibilityDelegate() {
        return this.A2;
    }

    @NonNull
    public m getEdgeEffectFactory() {
        return this.W1;
    }

    public n getItemAnimator() {
        return this.f8006b2;
    }

    public int getItemDecorationCount() {
        return this.f8036q.size();
    }

    public q getLayoutManager() {
        return this.f8030n;
    }

    public int getMaxFlingVelocity() {
        return this.f8029m2;
    }

    public int getMinFlingVelocity() {
        return this.f8027l2;
    }

    long getNanoTime() {
        if (V2) {
            return System.nanoTime();
        }
        return 0L;
    }

    public t getOnFlingListener() {
        return this.f8025k2;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f8035p2;
    }

    @NonNull
    public w getRecycledViewPool() {
        return this.f8007c.i();
    }

    public int getScrollState() {
        return this.f8008c2;
    }

    boolean h0(int i11, int i12) {
        return g0(i11, i12, 0, Integer.MAX_VALUE);
    }

    public void h1(@NonNull p pVar) {
        q qVar = this.f8030n;
        if (qVar != null) {
            qVar.v("Cannot remove item decoration during a scroll  or layout");
        }
        this.f8036q.remove(pVar);
        if (this.f8036q.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        F0();
        requestLayout();
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().j();
    }

    int i0(g0 g0Var) {
        if (g0Var.r(524) || !g0Var.u()) {
            return -1;
        }
        return this.f8012e.e(g0Var.f8102c);
    }

    public void i1(@NonNull u uVar) {
        this.f8038r.remove(uVar);
        if (this.f8046x == uVar) {
            this.f8046x = null;
        }
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.f8049y;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.F;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().l();
    }

    public void j(@NonNull p pVar) {
        k(pVar, -1);
    }

    long j0(g0 g0Var) {
        return this.f8028m.i() ? g0Var.m() : g0Var.f8102c;
    }

    public void j1(@NonNull v vVar) {
        List<v> list = this.f8044v2;
        if (list != null) {
            list.remove(vVar);
        }
    }

    public void k(@NonNull p pVar, int i11) {
        q qVar = this.f8030n;
        if (qVar != null) {
            qVar.v("Cannot add item decoration during a scroll  or layout");
        }
        if (this.f8036q.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i11 < 0) {
            this.f8036q.add(pVar);
        } else {
            this.f8036q.add(i11, pVar);
        }
        F0();
        requestLayout();
    }

    public int k0(@NonNull View view) {
        g0 g0VarM0 = m0(view);
        if (g0VarM0 != null) {
            return g0VarM0.o();
        }
        return -1;
    }

    void k1() {
        g0 g0Var;
        int iG = this.f8014f.g();
        for (int i11 = 0; i11 < iG; i11++) {
            View viewF = this.f8014f.f(i11);
            g0 g0VarL0 = l0(viewF);
            if (g0VarL0 != null && (g0Var = g0VarL0.f8108i) != null) {
                View view = g0Var.f8100a;
                int left = viewF.getLeft();
                int top = viewF.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    public void l(@NonNull u uVar) {
        this.f8038r.add(uVar);
    }

    public g0 l0(@NonNull View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return m0(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public void m(@NonNull v vVar) {
        if (this.f8044v2 == null) {
            this.f8044v2 = new ArrayList();
        }
        this.f8044v2.add(vVar);
    }

    void n(@NonNull g0 g0Var, n.c cVar, @NonNull n.c cVar2) {
        g0Var.I(false);
        if (this.f8006b2.a(g0Var, cVar, cVar2)) {
            V0();
        }
    }

    public void n0(@NonNull View view, @NonNull Rect rect) {
        o0(view, rect);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            r0 = 0
            r5.f8047x1 = r0
            r1 = 1
            r5.f8049y = r1
            boolean r2 = r5.C
            if (r2 == 0) goto L14
            boolean r2 = r5.isLayoutRequested()
            if (r2 != 0) goto L14
            goto L15
        L14:
            r1 = r0
        L15:
            r5.C = r1
            androidx.recyclerview.widget.RecyclerView$x r1 = r5.f8007c
            r1.z()
            androidx.recyclerview.widget.RecyclerView$q r1 = r5.f8030n
            if (r1 == 0) goto L23
            r1.O(r5)
        L23:
            r5.f8052z2 = r0
            boolean r0 = androidx.recyclerview.widget.RecyclerView.V2
            if (r0 == 0) goto L66
            java.lang.ThreadLocal<androidx.recyclerview.widget.k> r0 = androidx.recyclerview.widget.k.f8376e
            java.lang.Object r1 = r0.get()
            androidx.recyclerview.widget.k r1 = (androidx.recyclerview.widget.k) r1
            r5.f8039r2 = r1
            if (r1 != 0) goto L61
            androidx.recyclerview.widget.k r1 = new androidx.recyclerview.widget.k
            r1.<init>()
            r5.f8039r2 = r1
            android.view.Display r1 = androidx.core.view.ViewCompat.t(r5)
            boolean r2 = r5.isInEditMode()
            if (r2 != 0) goto L53
            if (r1 == 0) goto L53
            float r1 = r1.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L53
            goto L55
        L53:
            r1 = 1114636288(0x42700000, float:60.0)
        L55:
            androidx.recyclerview.widget.k r2 = r5.f8039r2
            r3 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r3 = r3 / r1
            long r3 = (long) r3
            r2.f8380c = r3
            r0.set(r2)
        L61:
            androidx.recyclerview.widget.k r0 = r5.f8039r2
            r0.a(r5)
        L66:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        androidx.recyclerview.widget.k kVar;
        super.onDetachedFromWindow();
        n nVar = this.f8006b2;
        if (nVar != null) {
            nVar.k();
        }
        I1();
        this.f8049y = false;
        q qVar = this.f8030n;
        if (qVar != null) {
            qVar.P(this, this.f8007c);
        }
        this.G2.clear();
        removeCallbacks(this.H2);
        this.f8016g.j();
        this.f8007c.A();
        t7.a.c(this);
        if (!V2 || (kVar = this.f8039r2) == null) {
            return;
        }
        kVar.j(this);
        this.f8039r2 = null;
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        int size = this.f8036q.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.f8036q.get(i11).g(canvas, this, this.f8042t2);
        }
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        int i11;
        boolean z11;
        float axisValue;
        RecyclerView recyclerView;
        if (this.f8030n != null && !this.F && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                float f11 = this.f8030n.A() ? -motionEvent.getAxisValue(9) : 0.0f;
                z11 = false;
                axisValue = this.f8030n.z() ? motionEvent.getAxisValue(10) : 0.0f;
                f = f11;
                i11 = 0;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                i11 = 26;
                axisValue = motionEvent.getAxisValue(26);
                if (this.f8030n.A()) {
                    float f12 = -axisValue;
                    axisValue = 0.0f;
                    f = f12;
                } else if (!this.f8030n.z()) {
                    axisValue = 0.0f;
                }
                z11 = this.L2;
            } else {
                i11 = 0;
                z11 = false;
                axisValue = 0.0f;
            }
            int i12 = (int) (f * this.f8033o2);
            int i13 = (int) (axisValue * this.f8031n2);
            if (z11) {
                OverScroller overScroller = this.f8037q2.f8093c;
                recyclerView = this;
                recyclerView.A1(i13 + (overScroller.getFinalX() - overScroller.getCurrX()), i12 + (overScroller.getFinalY() - overScroller.getCurrY()), null, Integer.MIN_VALUE, true);
            } else {
                recyclerView = this;
                H0(i13, i12, motionEvent, 1);
            }
            if (i11 != 0 && !z11) {
                recyclerView.O2.g(motionEvent, i11);
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z11;
        if (this.F) {
            return false;
        }
        this.f8046x = null;
        if (Y(motionEvent)) {
            s();
            return true;
        }
        q qVar = this.f8030n;
        if (qVar == null) {
            return false;
        }
        boolean z12 = qVar.z();
        boolean zA = this.f8030n.A();
        if (this.f8013e2 == null) {
            this.f8013e2 = VelocityTracker.obtain();
        }
        this.f8013e2.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.H) {
                this.H = false;
            }
            this.f8011d2 = motionEvent.getPointerId(0);
            int x11 = (int) (motionEvent.getX() + 0.5f);
            this.f8019h2 = x11;
            this.f8015f2 = x11;
            int y11 = (int) (motionEvent.getY() + 0.5f);
            this.f8021i2 = y11;
            this.f8017g2 = y11;
            if (F1(motionEvent) || this.f8008c2 == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                H1(1);
            }
            int[] iArr = this.E2;
            iArr[1] = 0;
            iArr[0] = 0;
            E1(0);
        } else if (actionMasked == 1) {
            this.f8013e2.clear();
            H1(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f8011d2);
            if (iFindPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f8011d2 + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x12 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y12 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.f8008c2 != 1) {
                int i11 = x12 - this.f8015f2;
                int i12 = y12 - this.f8017g2;
                if (!z12 || Math.abs(i11) <= this.f8023j2) {
                    z11 = false;
                } else {
                    this.f8019h2 = x12;
                    z11 = true;
                }
                if (zA && Math.abs(i12) > this.f8023j2) {
                    this.f8021i2 = y12;
                    z11 = true;
                }
                if (z11) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            s();
        } else if (actionMasked == 5) {
            this.f8011d2 = motionEvent.getPointerId(actionIndex);
            int x13 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f8019h2 = x13;
            this.f8015f2 = x13;
            int y13 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f8021i2 = y13;
            this.f8017g2 = y13;
        } else if (actionMasked == 6) {
            S0(motionEvent);
        }
        return this.f8008c2 == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        Trace.beginSection("RV OnLayout");
        G();
        Trace.endSection();
        this.C = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        q qVar = this.f8030n;
        if (qVar == null) {
            B(i11, i12);
            return;
        }
        boolean z11 = false;
        if (qVar.C0()) {
            int mode = View.MeasureSpec.getMode(i11);
            int mode2 = View.MeasureSpec.getMode(i12);
            this.f8030n.l1(this.f8007c, this.f8042t2, i11, i12);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z11 = true;
            }
            this.I2 = z11;
            if (z11 || this.f8028m == null) {
                return;
            }
            if (this.f8042t2.f8075e == 1) {
                H();
            }
            this.f8030n.N1(i11, i12);
            this.f8042t2.f8080j = true;
            I();
            this.f8030n.Q1(i11, i12);
            if (this.f8030n.T1()) {
                this.f8030n.N1(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), WXVideoFileObject.FILE_SIZE_LIMIT), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), WXVideoFileObject.FILE_SIZE_LIMIT));
                this.f8042t2.f8080j = true;
                I();
                this.f8030n.Q1(i11, i12);
            }
            this.J2 = getMeasuredWidth();
            this.K2 = getMeasuredHeight();
            return;
        }
        if (this.A) {
            this.f8030n.l1(this.f8007c, this.f8042t2, i11, i12);
            return;
        }
        if (this.M) {
            C1();
            P0();
            X0();
            Q0();
            c0 c0Var = this.f8042t2;
            if (c0Var.f8082l) {
                c0Var.f8078h = true;
            } else {
                this.f8012e.j();
                this.f8042t2.f8078h = false;
            }
            this.M = false;
            G1(false);
        } else if (this.f8042t2.f8082l) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        h hVar = this.f8028m;
        if (hVar != null) {
            this.f8042t2.f8076f = hVar.e();
        } else {
            this.f8042t2.f8076f = 0;
        }
        C1();
        this.f8030n.l1(this.f8007c, this.f8042t2, i11, i12);
        G1(false);
        this.f8042t2.f8078h = false;
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i11, Rect rect) {
        if (C0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i11, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a0 a0Var = (a0) parcelable;
        this.f8009d = a0Var;
        super.onRestoreInstanceState(a0Var.a());
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        a0 a0Var = new a0(super.onSaveInstanceState());
        a0 a0Var2 = this.f8009d;
        if (a0Var2 != null) {
            a0Var.e(a0Var2);
            return a0Var;
        }
        q qVar = this.f8030n;
        if (qVar != null) {
            a0Var.f8054c = qVar.p1();
            return a0Var;
        }
        a0Var.f8054c = null;
        return a0Var;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        if (i11 == i13 && i12 == i14) {
            return;
        }
        A0();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00df A[PHI: r1
      0x00df: PHI (r1v46 int) = (r1v26 int), (r1v50 int) binds: [B:41:0x00c8, B:45:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f8  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instruction units count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    void p(@NonNull g0 g0Var, @NonNull n.c cVar, n.c cVar2) {
        i(g0Var);
        g0Var.I(false);
        if (this.f8006b2.c(g0Var, cVar, cVar2)) {
            V0();
        }
    }

    void p1() {
        int iJ = this.f8014f.j();
        for (int i11 = 0; i11 < iJ; i11++) {
            g0 g0VarM0 = m0(this.f8014f.i(i11));
            if (P2 && g0VarM0.f8102c == -1 && !g0VarM0.x()) {
                throw new IllegalStateException("view holder cannot have position -1 unless it is removed" + U());
            }
            if (!g0VarM0.L()) {
                g0VarM0.G();
            }
        }
    }

    void q(String str) {
        if (C0()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + U());
        }
        if (this.f8050y1 > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + U()));
        }
    }

    boolean q1(int i11, int i12, MotionEvent motionEvent, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        z();
        if (this.f8028m != null) {
            int[] iArr = this.F2;
            iArr[0] = 0;
            iArr[1] = 0;
            r1(i11, i12, iArr);
            int[] iArr2 = this.F2;
            int i18 = iArr2[0];
            int i19 = iArr2[1];
            i16 = i11 - i18;
            i17 = i12 - i19;
            i15 = i19;
            i14 = i18;
        } else {
            i14 = 0;
            i15 = 0;
            i16 = 0;
            i17 = 0;
        }
        if (!this.f8036q.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.F2;
        iArr3[0] = 0;
        iArr3[1] = 0;
        L(i14, i15, i16, i17, this.D2, i13, iArr3);
        int[] iArr4 = this.F2;
        int i21 = iArr4[0];
        int i22 = i16 - i21;
        int i23 = iArr4[1];
        int i24 = i17 - i23;
        boolean z11 = (i21 == 0 && i23 == 0) ? false : true;
        int i25 = this.f8019h2;
        int[] iArr5 = this.D2;
        int i26 = iArr5[0];
        this.f8019h2 = i25 - i26;
        int i27 = this.f8021i2;
        int i28 = iArr5[1];
        this.f8021i2 = i27 - i28;
        int[] iArr6 = this.E2;
        iArr6[0] = iArr6[0] + i26;
        iArr6[1] = iArr6[1] + i28;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !androidx.core.view.v.a(motionEvent, 8194)) {
                Z0(motionEvent.getX(), i22, motionEvent.getY(), i24);
                if (Build.VERSION.SDK_INT >= 31 && androidx.core.view.v.a(motionEvent, 4194304)) {
                    c1();
                }
            }
            v(i11, i12);
        }
        if (i14 != 0 || i15 != 0) {
            N(i14, i15);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z11 && i14 == 0 && i15 == 0) ? false : true;
    }

    boolean r(g0 g0Var) {
        n nVar = this.f8006b2;
        return nVar == null || nVar.g(g0Var, g0Var.q());
    }

    Rect r0(View view) {
        r rVar = (r) view.getLayoutParams();
        if (!rVar.f8159c) {
            return rVar.f8158b;
        }
        if (this.f8042t2.e() && (rVar.e() || rVar.g())) {
            return rVar.f8158b;
        }
        Rect rect = rVar.f8158b;
        rect.set(0, 0, 0, 0);
        int size = this.f8036q.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.f8022j.set(0, 0, 0, 0);
            this.f8036q.get(i11).e(this.f8022j, view, this, this.f8042t2);
            int i12 = rect.left;
            Rect rect2 = this.f8022j;
            rect.left = i12 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        rVar.f8159c = false;
        return rect;
    }

    void r1(int i11, int i12, int[] iArr) {
        C1();
        P0();
        Trace.beginSection("RV Scroll");
        V(this.f8042t2);
        int iJ1 = i11 != 0 ? this.f8030n.J1(i11, this.f8007c, this.f8042t2) : 0;
        int iL1 = i12 != 0 ? this.f8030n.L1(i12, this.f8007c, this.f8042t2) : 0;
        Trace.endSection();
        k1();
        Q0();
        G1(false);
        if (iArr != null) {
            iArr[0] = iJ1;
            iArr[1] = iL1;
        }
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View view, boolean z11) {
        g0 g0VarM0 = m0(view);
        if (g0VarM0 != null) {
            if (g0VarM0.z()) {
                g0VarM0.f();
            } else if (!g0VarM0.L()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + g0VarM0 + U());
            }
        } else if (P2) {
            throw new IllegalArgumentException("No ViewHolder found for child: " + view + U());
        }
        view.clearAnimation();
        E(view);
        super.removeDetachedView(view, z11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f8030n.n1(this, this.f8042t2, view, view2) && view2 != null) {
            l1(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z11) {
        return this.f8030n.E1(this, view, rect, z11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z11) {
        int size = this.f8038r.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.f8038r.get(i11).c(z11);
        }
        super.requestDisallowInterceptTouchEvent(z11);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.D != 0 || this.F) {
            this.E = true;
        } else {
            super.requestLayout();
        }
    }

    public void s1(int i11) {
        if (this.F) {
            return;
        }
        I1();
        q qVar = this.f8030n;
        if (qVar == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            qVar.K1(i11);
            awakenScrollBars();
        }
    }

    @Override // android.view.View
    public void scrollBy(int i11, int i12) {
        q qVar = this.f8030n;
        if (qVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.F) {
            return;
        }
        boolean z11 = qVar.z();
        boolean zA = this.f8030n.A();
        if (z11 || zA) {
            if (!z11) {
                i11 = 0;
            }
            if (!zA) {
                i12 = 0;
            }
            q1(i11, i12, null, 0);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i11, int i12) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (w1(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(androidx.recyclerview.widget.s sVar) {
        this.A2 = sVar;
        ViewCompat.j0(this, sVar);
    }

    public void setAdapter(h hVar) {
        setLayoutFrozen(false);
        t1(hVar, false, true);
        Y0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(l lVar) {
        if (lVar == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z11) {
        if (z11 != this.f8018h) {
            A0();
        }
        this.f8018h = z11;
        super.setClipToPadding(z11);
        if (this.C) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(@NonNull m mVar) {
        n7.g.g(mVar);
        this.W1 = mVar;
        A0();
    }

    public void setHasFixedSize(boolean z11) {
        this.A = z11;
    }

    public void setItemAnimator(n nVar) {
        n nVar2 = this.f8006b2;
        if (nVar2 != null) {
            nVar2.k();
            this.f8006b2.v(null);
        }
        this.f8006b2 = nVar;
        if (nVar != null) {
            nVar.v(this.f8051y2);
        }
    }

    public void setItemViewCacheSize(int i11) {
        this.f8007c.L(i11);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z11) {
        suppressLayout(z11);
    }

    public void setLayoutManager(q qVar) {
        if (qVar == this.f8030n) {
            return;
        }
        I1();
        if (this.f8030n != null) {
            n nVar = this.f8006b2;
            if (nVar != null) {
                nVar.k();
            }
            this.f8030n.x1(this.f8007c);
            this.f8030n.y1(this.f8007c);
            this.f8007c.c();
            if (this.f8049y) {
                this.f8030n.P(this, this.f8007c);
            }
            this.f8030n.R1(null);
            this.f8030n = null;
        } else {
            this.f8007c.c();
        }
        this.f8014f.o();
        this.f8030n = qVar;
        if (qVar != null) {
            if (qVar.f8134b != null) {
                throw new IllegalArgumentException("LayoutManager " + qVar + " is already attached to a RecyclerView:" + qVar.f8134b.U());
            }
            qVar.R1(this);
            if (this.f8049y) {
                this.f8030n.O(this);
            }
        }
        this.f8007c.P();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z11) {
        getScrollingChildHelper().m(z11);
    }

    public void setOnFlingListener(t tVar) {
        this.f8025k2 = tVar;
    }

    @Deprecated
    public void setOnScrollListener(v vVar) {
        this.f8043u2 = vVar;
    }

    public void setPreserveFocusAfterLayout(boolean z11) {
        this.f8035p2 = z11;
    }

    public void setRecycledViewPool(w wVar) {
        this.f8007c.J(wVar);
    }

    @Deprecated
    public void setRecyclerListener(y yVar) {
        this.f8032o = yVar;
    }

    void setScrollState(int i11) {
        if (i11 == this.f8008c2) {
            return;
        }
        if (Q2) {
            Log.d("RecyclerView", "setting scroll state to " + i11 + " from " + this.f8008c2, new Exception());
        }
        this.f8008c2 = i11;
        if (i11 != 2) {
            J1();
        }
        M(i11);
    }

    public void setScrollingTouchSlop(int i11) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i11 != 0) {
            if (i11 == 1) {
                this.f8023j2 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i11 + "; using default value");
        }
        this.f8023j2 = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(e0 e0Var) {
        this.f8007c.K(e0Var);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i11) {
        return getScrollingChildHelper().o(i11);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().q();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z11) {
        if (z11 != this.F) {
            q("Do not suppressLayout in layout or scroll");
            if (z11) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.F = true;
                this.H = true;
                I1();
                return;
            }
            this.F = false;
            if (this.E && this.f8030n != null && this.f8028m != null) {
                requestLayout();
            }
            this.E = false;
        }
    }

    void u() {
        int iJ = this.f8014f.j();
        for (int i11 = 0; i11 < iJ; i11++) {
            g0 g0VarM0 = m0(this.f8014f.i(i11));
            if (!g0VarM0.L()) {
                g0VarM0.c();
            }
        }
        this.f8007c.d();
    }

    public boolean u0() {
        return !this.C || this.f8010d1 || this.f8012e.p();
    }

    boolean u1(g0 g0Var, int i11) {
        if (!C0()) {
            g0Var.f8100a.setImportantForAccessibility(i11);
            return true;
        }
        g0Var.f8116q = i11;
        this.G2.add(g0Var);
        return false;
    }

    void v(int i11, int i12) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.X1;
        if (edgeEffect == null || edgeEffect.isFinished() || i11 <= 0) {
            zIsFinished = false;
        } else {
            this.X1.onRelease();
            zIsFinished = this.X1.isFinished();
        }
        EdgeEffect edgeEffect2 = this.Z1;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i11 < 0) {
            this.Z1.onRelease();
            zIsFinished |= this.Z1.isFinished();
        }
        EdgeEffect edgeEffect3 = this.Y1;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i12 > 0) {
            this.Y1.onRelease();
            zIsFinished |= this.Y1.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f8004a2;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i12 < 0) {
            this.f8004a2.onRelease();
            zIsFinished |= this.f8004a2.isFinished();
        }
        if (zIsFinished) {
            postInvalidateOnAnimation();
        }
    }

    int w(int i11) {
        return x(i11, this.X1, this.Z1, getWidth());
    }

    void w0() {
        this.f8012e = new androidx.recyclerview.widget.a(new g());
    }

    boolean w1(AccessibilityEvent accessibilityEvent) {
        if (!C0()) {
            return false;
        }
        int iA = accessibilityEvent != null ? o7.b.a(accessibilityEvent) : 0;
        this.L |= iA != 0 ? iA : 0;
        return true;
    }

    public void x1(int i11, int i12) {
        y1(i11, i12, null);
    }

    int y(int i11) {
        return x(i11, this.Y1, this.f8004a2, getHeight());
    }

    public void y1(int i11, int i12, Interpolator interpolator) {
        z1(i11, i12, interpolator, Integer.MIN_VALUE);
    }

    void z() {
        if (!this.C || this.f8010d1) {
            Trace.beginSection("RV FullInvalidate");
            G();
            Trace.endSection();
            return;
        }
        if (this.f8012e.p()) {
            if (!this.f8012e.o(4) || this.f8012e.o(11)) {
                if (this.f8012e.p()) {
                    Trace.beginSection("RV FullInvalidate");
                    G();
                    Trace.endSection();
                    return;
                }
                return;
            }
            Trace.beginSection("RV PartialInvalidate");
            C1();
            P0();
            this.f8012e.w();
            if (!this.E) {
                if (v0()) {
                    G();
                } else {
                    this.f8012e.i();
                }
            }
            G1(true);
            Q0();
            Trace.endSection();
        }
    }

    void z0(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
            Resources resources = getContext().getResources();
            new androidx.recyclerview.widget.j(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(t9.b.f71303a), resources.getDimensionPixelSize(t9.b.f71305c), resources.getDimensionPixelOffset(t9.b.f71304b));
        } else {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + U());
        }
    }

    public void z1(int i11, int i12, Interpolator interpolator, int i13) {
        A1(i11, i12, interpolator, i13, false);
    }

    public RecyclerView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, t9.a.f71302a);
    }

    public static class a0 extends u7.a {
        public static final Parcelable.Creator<a0> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Parcelable f8054c;

        class a implements Parcelable.ClassLoaderCreator<a0> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public a0 createFromParcel(Parcel parcel) {
                return new a0(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public a0 createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new a0(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public a0[] newArray(int i11) {
                return new a0[i11];
            }
        }

        a0(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f8054c = parcel.readParcelable(classLoader == null ? q.class.getClassLoader() : classLoader);
        }

        void e(a0 a0Var) {
            this.f8054c = a0Var.f8054c;
        }

        @Override // u7.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeParcelable(this.f8054c, 0);
        }

        a0(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public RecyclerView(@NonNull Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f8005b = new z();
        this.f8007c = new x();
        this.f8016g = new androidx.recyclerview.widget.x();
        this.f8020i = new a();
        this.f8022j = new Rect();
        this.f8024k = new Rect();
        this.f8026l = new RectF();
        this.f8034p = new ArrayList();
        this.f8036q = new ArrayList<>();
        this.f8038r = new ArrayList<>();
        this.D = 0;
        this.f8010d1 = false;
        this.f8040s1 = false;
        this.f8047x1 = 0;
        this.f8050y1 = 0;
        this.W1 = Y2;
        this.f8006b2 = new androidx.recyclerview.widget.g();
        this.f8008c2 = 0;
        this.f8011d2 = -1;
        this.f8031n2 = Float.MIN_VALUE;
        this.f8033o2 = Float.MIN_VALUE;
        this.f8035p2 = true;
        this.f8037q2 = new f0();
        this.f8041s2 = V2 ? new k.b() : null;
        this.f8042t2 = new c0();
        this.f8045w2 = false;
        this.f8048x2 = false;
        this.f8051y2 = new o();
        this.f8052z2 = false;
        this.B2 = new int[2];
        this.D2 = new int[2];
        this.E2 = new int[2];
        this.F2 = new int[2];
        this.G2 = new ArrayList();
        this.H2 = new b();
        this.J2 = 0;
        this.K2 = 0;
        this.M2 = new d();
        e eVar = new e();
        this.N2 = eVar;
        this.O2 = new androidx.core.view.h(getContext(), eVar);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f8023j2 = viewConfiguration.getScaledTouchSlop();
        this.f8031n2 = p0.f(viewConfiguration, context);
        this.f8033o2 = p0.j(viewConfiguration, context);
        this.f8027l2 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f8029m2 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f8003a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.f8006b2.v(this.f8051y2);
        w0();
        y0();
        x0();
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.N = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new androidx.recyclerview.widget.s(this));
        int[] iArr = t9.c.f71306a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i11, 0);
        ViewCompat.h0(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i11, 0);
        String string = typedArrayObtainStyledAttributes.getString(t9.c.f71315j);
        if (typedArrayObtainStyledAttributes.getInt(t9.c.f71309d, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f8018h = typedArrayObtainStyledAttributes.getBoolean(t9.c.f71308c, true);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(t9.c.f71310e, false);
        this.B = z11;
        if (z11) {
            z0((StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(t9.c.f71313h), typedArrayObtainStyledAttributes.getDrawable(t9.c.f71314i), (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(t9.c.f71311f), typedArrayObtainStyledAttributes.getDrawable(t9.c.f71312g));
        }
        typedArrayObtainStyledAttributes.recycle();
        this.L2 = context.getPackageManager().hasSystemFeature("android.hardware.rotaryencoder.lowres");
        A(context, string, attributeSet, i11, 0);
        int[] iArr2 = R2;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i11, 0);
        ViewCompat.h0(this, context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i11, 0);
        boolean z12 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z12);
        t7.a.h(this, true);
    }

    public static class r extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g0 f8157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Rect f8158b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f8159c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f8160d;

        public r(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f8158b = new Rect();
            this.f8159c = true;
            this.f8160d = false;
        }

        public int a() {
            return this.f8157a.o();
        }

        public boolean e() {
            return this.f8157a.A();
        }

        public boolean f() {
            return this.f8157a.x();
        }

        public boolean g() {
            return this.f8157a.v();
        }

        public r(int i11, int i12) {
            super(i11, i12);
            this.f8158b = new Rect();
            this.f8159c = true;
            this.f8160d = false;
        }

        public r(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f8158b = new Rect();
            this.f8159c = true;
            this.f8160d = false;
        }

        public r(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f8158b = new Rect();
            this.f8159c = true;
            this.f8160d = false;
        }

        public r(r rVar) {
            super((ViewGroup.LayoutParams) rVar);
            this.f8158b = new Rect();
            this.f8159c = true;
            this.f8160d = false;
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        q qVar = this.f8030n;
        if (qVar != null) {
            return qVar.U(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + U());
    }

    public static abstract class j {
        public void c(int i11, int i12, Object obj) {
            b(i11, i12);
        }

        public void a() {
        }

        public void b(int i11, int i12) {
        }

        public void d(int i11, int i12) {
        }

        public void f(int i11, int i12) {
        }

        public void e(int i11, int i12, int i13) {
        }
    }

    public static abstract class h<VH extends g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i f8119a = new i();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f8120b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private a f8121c = a.ALLOW;

        public enum a {
            ALLOW,
            PREVENT_WHEN_EMPTY,
            PREVENT
        }

        public void A(@NonNull j jVar) {
            this.f8119a.unregisterObserver(jVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(@NonNull VH vh2, int i11) {
            boolean z11 = vh2.f8118s == null;
            if (z11) {
                vh2.f8102c = i11;
                if (i()) {
                    vh2.f8104e = f(i11);
                }
                vh2.H(1, 519);
                if (j7.j.c()) {
                    Trace.beginSection(String.format("RV onBindViewHolder type=0x%X", Integer.valueOf(vh2.f8105f)));
                }
            }
            vh2.f8118s = this;
            if (RecyclerView.P2) {
                if (vh2.f8100a.getParent() == null && vh2.f8100a.isAttachedToWindow() != vh2.z()) {
                    throw new IllegalStateException("Temp-detached state out of sync with reality. holder.isTmpDetached(): " + vh2.z() + ", attached to window: " + vh2.f8100a.isAttachedToWindow() + ", holder: " + vh2);
                }
                if (vh2.f8100a.getParent() == null && vh2.f8100a.isAttachedToWindow()) {
                    throw new IllegalStateException("Attempting to bind attached holder with no parent (AKA temp detached): " + vh2);
                }
            }
            r(vh2, i11, vh2.q());
            if (z11) {
                vh2.d();
                ViewGroup.LayoutParams layoutParams = vh2.f8100a.getLayoutParams();
                if (layoutParams instanceof r) {
                    ((r) layoutParams).f8159c = true;
                }
                Trace.endSection();
            }
        }

        boolean b() {
            int iOrdinal = this.f8121c.ordinal();
            return iOrdinal != 1 ? iOrdinal != 2 : e() > 0;
        }

        @NonNull
        public final VH c(@NonNull ViewGroup viewGroup, int i11) {
            try {
                if (j7.j.c()) {
                    Trace.beginSection(String.format("RV onCreateViewHolder type=0x%X", Integer.valueOf(i11)));
                }
                VH vh2 = (VH) s(viewGroup, i11);
                if (vh2.f8100a.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                vh2.f8105f = i11;
                Trace.endSection();
                return vh2;
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        }

        public int d(@NonNull h<? extends g0> hVar, @NonNull g0 g0Var, int i11) {
            if (hVar == this) {
                return i11;
            }
            return -1;
        }

        public abstract int e();

        public long f(int i11) {
            return -1L;
        }

        public int g(int i11) {
            return 0;
        }

        public final boolean h() {
            return this.f8119a.a();
        }

        public final boolean i() {
            return this.f8120b;
        }

        public final void j() {
            this.f8119a.b();
        }

        public final void k(int i11, int i12) {
            this.f8119a.c(i11, i12);
        }

        public final void l(int i11, int i12, Object obj) {
            this.f8119a.d(i11, i12, obj);
        }

        public final void n(int i11, int i12) {
            this.f8119a.e(i11, i12);
        }

        public final void o(int i11, int i12) {
            this.f8119a.f(i11, i12);
        }

        public abstract void q(@NonNull VH vh2, int i11);

        public void r(@NonNull VH vh2, int i11, @NonNull List<Object> list) {
            q(vh2, i11);
        }

        @NonNull
        public abstract VH s(@NonNull ViewGroup viewGroup, int i11);

        public boolean u(@NonNull VH vh2) {
            return false;
        }

        public void y(@NonNull j jVar) {
            this.f8119a.registerObserver(jVar);
        }

        public void z(boolean z11) {
            if (h()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.f8120b = z11;
        }

        public void p(@NonNull RecyclerView recyclerView) {
        }

        public void t(@NonNull RecyclerView recyclerView) {
        }

        public void v(@NonNull VH vh2) {
        }

        public void w(@NonNull VH vh2) {
        }

        public void x(@NonNull VH vh2) {
        }
    }

    public static abstract class n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private b f8122a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ArrayList<a> f8123b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f8124c = 120;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f8125d = 120;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f8126e = 250;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f8127f = 250;

        public interface a {
            void a();
        }

        interface b {
            void a(@NonNull g0 g0Var);
        }

        public static class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f8128a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f8129b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f8130c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f8131d;

            @NonNull
            public c a(@NonNull g0 g0Var) {
                return b(g0Var, 0);
            }

            @NonNull
            public c b(@NonNull g0 g0Var, int i11) {
                View view = g0Var.f8100a;
                this.f8128a = view.getLeft();
                this.f8129b = view.getTop();
                this.f8130c = view.getRight();
                this.f8131d = view.getBottom();
                return this;
            }
        }

        static int e(g0 g0Var) {
            int i11 = g0Var.f8109j;
            int i12 = i11 & 14;
            if (g0Var.v()) {
                return 4;
            }
            if ((i11 & 4) == 0) {
                int iP = g0Var.p();
                int iJ = g0Var.j();
                if (iP != -1 && iJ != -1 && iP != iJ) {
                    return i12 | 2048;
                }
            }
            return i12;
        }

        public abstract boolean a(@NonNull g0 g0Var, c cVar, @NonNull c cVar2);

        public abstract boolean b(@NonNull g0 g0Var, @NonNull g0 g0Var2, @NonNull c cVar, @NonNull c cVar2);

        public abstract boolean c(@NonNull g0 g0Var, @NonNull c cVar, c cVar2);

        public abstract boolean d(@NonNull g0 g0Var, @NonNull c cVar, @NonNull c cVar2);

        public abstract boolean f(@NonNull g0 g0Var);

        public boolean g(@NonNull g0 g0Var, @NonNull List<Object> list) {
            return f(g0Var);
        }

        public final void h(@NonNull g0 g0Var) {
            r(g0Var);
            b bVar = this.f8122a;
            if (bVar != null) {
                bVar.a(g0Var);
            }
        }

        public final void i() {
            int size = this.f8123b.size();
            for (int i11 = 0; i11 < size; i11++) {
                this.f8123b.get(i11).a();
            }
            this.f8123b.clear();
        }

        public abstract void j(@NonNull g0 g0Var);

        public abstract void k();

        public long l() {
            return this.f8124c;
        }

        public long m() {
            return this.f8127f;
        }

        public long n() {
            return this.f8126e;
        }

        public long o() {
            return this.f8125d;
        }

        public abstract boolean p();

        @NonNull
        public c q() {
            return new c();
        }

        @NonNull
        public c s(@NonNull c0 c0Var, @NonNull g0 g0Var) {
            return q().a(g0Var);
        }

        @NonNull
        public c t(@NonNull c0 c0Var, @NonNull g0 g0Var, int i11, @NonNull List<Object> list) {
            return q().a(g0Var);
        }

        public abstract void u();

        void v(b bVar) {
            this.f8122a = bVar;
        }

        public void r(@NonNull g0 g0Var) {
        }
    }

    public static abstract class q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        androidx.recyclerview.widget.f f8133a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        RecyclerView f8134b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final w.b f8135c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final w.b f8136d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        androidx.recyclerview.widget.w f8137e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        androidx.recyclerview.widget.w f8138f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        b0 f8139g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f8140h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f8141i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f8142j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f8143k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f8144l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f8145m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f8146n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f8147o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f8148p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f8149q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f8150r;

        class a implements w.b {
            a() {
            }

            @Override // androidx.recyclerview.widget.w.b
            public View a(int i11) {
                return q.this.X(i11);
            }

            @Override // androidx.recyclerview.widget.w.b
            public int b(View view) {
                return q.this.f0(view) - ((ViewGroup.MarginLayoutParams) ((r) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.w.b
            public int c() {
                return q.this.getPaddingLeft();
            }

            @Override // androidx.recyclerview.widget.w.b
            public int d() {
                return q.this.y0() - q.this.getPaddingRight();
            }

            @Override // androidx.recyclerview.widget.w.b
            public int e(View view) {
                return q.this.i0(view) + ((ViewGroup.MarginLayoutParams) ((r) view.getLayoutParams())).rightMargin;
            }
        }

        class b implements w.b {
            b() {
            }

            @Override // androidx.recyclerview.widget.w.b
            public View a(int i11) {
                return q.this.X(i11);
            }

            @Override // androidx.recyclerview.widget.w.b
            public int b(View view) {
                return q.this.j0(view) - ((ViewGroup.MarginLayoutParams) ((r) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.w.b
            public int c() {
                return q.this.getPaddingTop();
            }

            @Override // androidx.recyclerview.widget.w.b
            public int d() {
                return q.this.l0() - q.this.getPaddingBottom();
            }

            @Override // androidx.recyclerview.widget.w.b
            public int e(View view) {
                return q.this.d0(view) + ((ViewGroup.MarginLayoutParams) ((r) view.getLayoutParams())).bottomMargin;
            }
        }

        public interface c {
            void a(int i11, int i12);
        }

        public static class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f8153a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f8154b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f8155c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f8156d;
        }

        public q() {
            a aVar = new a();
            this.f8135c = aVar;
            b bVar = new b();
            this.f8136d = bVar;
            this.f8137e = new androidx.recyclerview.widget.w(aVar);
            this.f8138f = new androidx.recyclerview.widget.w(bVar);
            this.f8140h = false;
            this.f8141i = false;
            this.f8142j = false;
            this.f8143k = true;
            this.f8144l = true;
        }

        public static int C(int i11, int i12, int i13) {
            int mode = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i12, i13) : size : Math.min(size, Math.max(i12, i13));
        }

        private boolean D0(RecyclerView recyclerView, int i11, int i12) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int iY0 = y0() - getPaddingRight();
            int iL0 = l0() - getPaddingBottom();
            Rect rect = this.f8134b.f8022j;
            e0(focusedChild, rect);
            return rect.left - i11 < iY0 && rect.right - i11 > paddingLeft && rect.top - i12 < iL0 && rect.bottom - i12 > paddingTop;
        }

        private static boolean I0(int i11, int i12, int i13) {
            int mode = View.MeasureSpec.getMode(i12);
            int size = View.MeasureSpec.getSize(i12);
            if (i13 > 0 && i11 != i13) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i11;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i11;
            }
            return true;
        }

        private void I1(x xVar, int i11, View view) {
            g0 g0VarM0 = RecyclerView.m0(view);
            if (g0VarM0.L()) {
                if (RecyclerView.Q2) {
                    Log.d("RecyclerView", "ignoring view " + g0VarM0);
                    return;
                }
                return;
            }
            if (g0VarM0.v() && !g0VarM0.x() && !this.f8134b.f8028m.i()) {
                D1(i11);
                xVar.H(g0VarM0);
            } else {
                M(i11);
                xVar.I(view);
                this.f8134b.f8016g.k(g0VarM0);
            }
        }

        private void N(int i11, @NonNull View view) {
            this.f8133a.d(i11);
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static int Z(int r4, int r5, int r6, int r7, boolean r8) {
            /*
                int r4 = r4 - r6
                r6 = 0
                int r4 = java.lang.Math.max(r6, r4)
                r0 = -2
                r1 = -1
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = 1073741824(0x40000000, float:2.0)
                if (r8 == 0) goto L1d
                if (r7 < 0) goto L12
            L10:
                r5 = r3
                goto L30
            L12:
                if (r7 != r1) goto L1a
                if (r5 == r2) goto L22
                if (r5 == 0) goto L1a
                if (r5 == r3) goto L22
            L1a:
                r5 = r6
                r7 = r5
                goto L30
            L1d:
                if (r7 < 0) goto L20
                goto L10
            L20:
                if (r7 != r1) goto L24
            L22:
                r7 = r4
                goto L30
            L24:
                if (r7 != r0) goto L1a
                if (r5 == r2) goto L2e
                if (r5 != r3) goto L2b
                goto L2e
            L2b:
                r7 = r4
                r5 = r6
                goto L30
            L2e:
                r7 = r4
                r5 = r2
            L30:
                int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r5)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.q.Z(int, int, int, int, boolean):int");
        }

        private int[] a0(View view, Rect rect) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int iY0 = y0() - getPaddingRight();
            int iL0 = l0() - getPaddingBottom();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i11 = left - paddingLeft;
            int iMin = Math.min(0, i11);
            int i12 = top - paddingTop;
            int iMin2 = Math.min(0, i12);
            int i13 = iWidth - iY0;
            int iMax = Math.max(0, i13);
            int iMax2 = Math.max(0, iHeight - iL0);
            if (n0() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i11, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i13);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i12, iMax2);
            }
            return new int[]{iMax, iMin2};
        }

        public static d s0(@NonNull Context context, AttributeSet attributeSet, int i11, int i12) {
            d dVar = new d();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t9.c.f71306a, i11, i12);
            dVar.f8153a = typedArrayObtainStyledAttributes.getInt(t9.c.f71307b, 1);
            dVar.f8154b = typedArrayObtainStyledAttributes.getInt(t9.c.f71317l, 1);
            dVar.f8155c = typedArrayObtainStyledAttributes.getBoolean(t9.c.f71316k, false);
            dVar.f8156d = typedArrayObtainStyledAttributes.getBoolean(t9.c.f71318m, false);
            typedArrayObtainStyledAttributes.recycle();
            return dVar;
        }

        private void u(View view, int i11, boolean z11) {
            g0 g0VarM0 = RecyclerView.m0(view);
            if (z11 || g0VarM0.x()) {
                this.f8134b.f8016g.b(g0VarM0);
            } else {
                this.f8134b.f8016g.p(g0VarM0);
            }
            r rVar = (r) view.getLayoutParams();
            if (g0VarM0.N() || g0VarM0.y()) {
                if (g0VarM0.y()) {
                    g0VarM0.M();
                } else {
                    g0VarM0.e();
                }
                this.f8133a.c(view, i11, view.getLayoutParams(), false);
            } else if (view.getParent() == this.f8134b) {
                int iM = this.f8133a.m(view);
                if (i11 == -1) {
                    i11 = this.f8133a.g();
                }
                if (iM == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f8134b.indexOfChild(view) + this.f8134b.U());
                }
                if (iM != i11) {
                    this.f8134b.f8030n.N0(iM, i11);
                }
            } else {
                this.f8133a.a(view, i11, false);
                rVar.f8159c = true;
                b0 b0Var = this.f8139g;
                if (b0Var != null && b0Var.h()) {
                    this.f8139g.k(view);
                }
            }
            if (rVar.f8160d) {
                if (RecyclerView.Q2) {
                    Log.d("RecyclerView", "consuming pending invalidate on child " + rVar.f8157a);
                }
                g0VarM0.f8100a.invalidate();
                rVar.f8160d = false;
            }
        }

        public boolean A() {
            return false;
        }

        boolean A0() {
            int iY = Y();
            for (int i11 = 0; i11 < iY; i11++) {
                ViewGroup.LayoutParams layoutParams = X(i11).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        public void A1(int i11, @NonNull x xVar) {
            View viewX = X(i11);
            D1(i11);
            xVar.G(viewX);
        }

        public boolean B(r rVar) {
            return rVar != null;
        }

        public boolean B0() {
            return this.f8141i;
        }

        public boolean B1(Runnable runnable) {
            RecyclerView recyclerView = this.f8134b;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        public boolean C0() {
            return this.f8142j;
        }

        public void C1(View view) {
            this.f8133a.p(view);
        }

        public void D1(int i11) {
            if (X(i11) != null) {
                this.f8133a.q(i11);
            }
        }

        public final boolean E0() {
            return this.f8144l;
        }

        public boolean E1(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z11) {
            return F1(recyclerView, view, rect, z11, false);
        }

        public int F(@NonNull c0 c0Var) {
            return 0;
        }

        public boolean F0(@NonNull x xVar, @NonNull c0 c0Var) {
            return false;
        }

        public boolean F1(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z11, boolean z12) {
            int[] iArrA0 = a0(view, rect);
            int i11 = iArrA0[0];
            int i12 = iArrA0[1];
            if ((z12 && !D0(recyclerView, i11, i12)) || (i11 == 0 && i12 == 0)) {
                return false;
            }
            if (z11) {
                recyclerView.scrollBy(i11, i12);
            } else {
                recyclerView.x1(i11, i12);
            }
            return true;
        }

        public int G(@NonNull c0 c0Var) {
            return 0;
        }

        public boolean G0() {
            return false;
        }

        public void G1() {
            RecyclerView recyclerView = this.f8134b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public int H(@NonNull c0 c0Var) {
            return 0;
        }

        public boolean H0() {
            return this.f8143k;
        }

        public void H1() {
            this.f8140h = true;
        }

        public int I(@NonNull c0 c0Var) {
            return 0;
        }

        public int J(@NonNull c0 c0Var) {
            return 0;
        }

        public boolean J0() {
            b0 b0Var = this.f8139g;
            return b0Var != null && b0Var.h();
        }

        public int J1(int i11, x xVar, c0 c0Var) {
            return 0;
        }

        public int K(@NonNull c0 c0Var) {
            return 0;
        }

        public boolean K0(@NonNull View view, boolean z11, boolean z12) {
            boolean z13 = this.f8137e.b(view, 24579) && this.f8138f.b(view, 24579);
            return z11 ? z13 : !z13;
        }

        public void K1(int i11) {
            if (RecyclerView.Q2) {
                Log.e("RecyclerView", "You MUST implement scrollToPosition. It will soon become abstract");
            }
        }

        public void L(@NonNull x xVar) {
            for (int iY = Y() - 1; iY >= 0; iY--) {
                I1(xVar, iY, X(iY));
            }
        }

        public void L0(@NonNull View view, int i11, int i12, int i13, int i14) {
            r rVar = (r) view.getLayoutParams();
            Rect rect = rVar.f8158b;
            view.layout(i11 + rect.left + ((ViewGroup.MarginLayoutParams) rVar).leftMargin, i12 + rect.top + ((ViewGroup.MarginLayoutParams) rVar).topMargin, (i13 - rect.right) - ((ViewGroup.MarginLayoutParams) rVar).rightMargin, (i14 - rect.bottom) - ((ViewGroup.MarginLayoutParams) rVar).bottomMargin);
        }

        public int L1(int i11, x xVar, c0 c0Var) {
            return 0;
        }

        public void M(int i11) {
            N(i11, X(i11));
        }

        public void M0(@NonNull View view, int i11, int i12) {
            r rVar = (r) view.getLayoutParams();
            Rect rectR0 = this.f8134b.r0(view);
            int i13 = i11 + rectR0.left + rectR0.right;
            int i14 = i12 + rectR0.top + rectR0.bottom;
            int iZ = Z(y0(), z0(), getPaddingLeft() + getPaddingRight() + ((ViewGroup.MarginLayoutParams) rVar).leftMargin + ((ViewGroup.MarginLayoutParams) rVar).rightMargin + i13, ((ViewGroup.MarginLayoutParams) rVar).width, z());
            int iZ2 = Z(l0(), m0(), getPaddingTop() + getPaddingBottom() + ((ViewGroup.MarginLayoutParams) rVar).topMargin + ((ViewGroup.MarginLayoutParams) rVar).bottomMargin + i14, ((ViewGroup.MarginLayoutParams) rVar).height, A());
            if (S1(view, iZ, iZ2, rVar)) {
                view.measure(iZ, iZ2);
            }
        }

        void M1(RecyclerView recyclerView) {
            N1(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), WXVideoFileObject.FILE_SIZE_LIMIT), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), WXVideoFileObject.FILE_SIZE_LIMIT));
        }

        public void N0(int i11, int i12) {
            View viewX = X(i11);
            if (viewX != null) {
                M(i11);
                w(viewX, i12);
            } else {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i11 + this.f8134b.toString());
            }
        }

        void N1(int i11, int i12) {
            this.f8149q = View.MeasureSpec.getSize(i11);
            int mode = View.MeasureSpec.getMode(i11);
            this.f8147o = mode;
            if (mode == 0 && !RecyclerView.U2) {
                this.f8149q = 0;
            }
            this.f8150r = View.MeasureSpec.getSize(i12);
            int mode2 = View.MeasureSpec.getMode(i12);
            this.f8148p = mode2;
            if (mode2 != 0 || RecyclerView.U2) {
                return;
            }
            this.f8150r = 0;
        }

        void O(RecyclerView recyclerView) {
            this.f8141i = true;
            S0(recyclerView);
        }

        public void O0(int i11) {
            RecyclerView recyclerView = this.f8134b;
            if (recyclerView != null) {
                recyclerView.I0(i11);
            }
        }

        public void O1(int i11, int i12) {
            this.f8134b.setMeasuredDimension(i11, i12);
        }

        void P(RecyclerView recyclerView, x xVar) {
            this.f8141i = false;
            U0(recyclerView, xVar);
        }

        public void P0(int i11) {
            RecyclerView recyclerView = this.f8134b;
            if (recyclerView != null) {
                recyclerView.J0(i11);
            }
        }

        public void P1(Rect rect, int i11, int i12) {
            O1(C(i11, rect.width() + getPaddingLeft() + getPaddingRight(), q0()), C(i12, rect.height() + getPaddingTop() + getPaddingBottom(), p0()));
        }

        public View Q(@NonNull View view) {
            View viewW;
            RecyclerView recyclerView = this.f8134b;
            if (recyclerView == null || (viewW = recyclerView.W(view)) == null || this.f8133a.n(viewW)) {
                return null;
            }
            return viewW;
        }

        void Q1(int i11, int i12) {
            int iY = Y();
            if (iY == 0) {
                this.f8134b.B(i11, i12);
                return;
            }
            int i13 = Integer.MIN_VALUE;
            int i14 = Integer.MAX_VALUE;
            int i15 = Integer.MIN_VALUE;
            int i16 = Integer.MAX_VALUE;
            for (int i17 = 0; i17 < iY; i17++) {
                View viewX = X(i17);
                Rect rect = this.f8134b.f8022j;
                e0(viewX, rect);
                int i18 = rect.left;
                if (i18 < i16) {
                    i16 = i18;
                }
                int i19 = rect.right;
                if (i19 > i13) {
                    i13 = i19;
                }
                int i21 = rect.top;
                if (i21 < i14) {
                    i14 = i21;
                }
                int i22 = rect.bottom;
                if (i22 > i15) {
                    i15 = i22;
                }
            }
            this.f8134b.f8022j.set(i16, i14, i13, i15);
            P1(this.f8134b.f8022j, i11, i12);
        }

        public View R(int i11) {
            int iY = Y();
            for (int i12 = 0; i12 < iY; i12++) {
                View viewX = X(i12);
                g0 g0VarM0 = RecyclerView.m0(viewX);
                if (g0VarM0 != null && g0VarM0.o() == i11 && !g0VarM0.L() && (this.f8134b.f8042t2.e() || !g0VarM0.x())) {
                    return viewX;
                }
            }
            return null;
        }

        public boolean R0(@NonNull RecyclerView recyclerView, @NonNull ArrayList<View> arrayList, int i11, int i12) {
            return false;
        }

        void R1(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.f8134b = null;
                this.f8133a = null;
                this.f8149q = 0;
                this.f8150r = 0;
            } else {
                this.f8134b = recyclerView;
                this.f8133a = recyclerView.f8014f;
                this.f8149q = recyclerView.getWidth();
                this.f8150r = recyclerView.getHeight();
            }
            this.f8147o = WXVideoFileObject.FILE_SIZE_LIMIT;
            this.f8148p = WXVideoFileObject.FILE_SIZE_LIMIT;
        }

        public abstract r S();

        boolean S1(View view, int i11, int i12, r rVar) {
            return (!view.isLayoutRequested() && this.f8143k && I0(view.getWidth(), i11, ((ViewGroup.MarginLayoutParams) rVar).width) && I0(view.getHeight(), i12, ((ViewGroup.MarginLayoutParams) rVar).height)) ? false : true;
        }

        public r T(Context context, AttributeSet attributeSet) {
            return new r(context, attributeSet);
        }

        boolean T1() {
            return false;
        }

        public r U(ViewGroup.LayoutParams layoutParams) {
            return layoutParams instanceof r ? new r((r) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new r((ViewGroup.MarginLayoutParams) layoutParams) : new r(layoutParams);
        }

        public void U0(RecyclerView recyclerView, x xVar) {
            T0(recyclerView);
        }

        boolean U1(View view, int i11, int i12, r rVar) {
            return (this.f8143k && I0(view.getMeasuredWidth(), i11, ((ViewGroup.MarginLayoutParams) rVar).width) && I0(view.getMeasuredHeight(), i12, ((ViewGroup.MarginLayoutParams) rVar).height)) ? false : true;
        }

        public int V() {
            return -1;
        }

        public View V0(@NonNull View view, int i11, @NonNull x xVar, @NonNull c0 c0Var) {
            return null;
        }

        public void V1(RecyclerView recyclerView, c0 c0Var, int i11) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public int W(@NonNull View view) {
            return ((r) view.getLayoutParams()).f8158b.bottom;
        }

        public void W0(@NonNull AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f8134b;
            X0(recyclerView.f8007c, recyclerView.f8042t2, accessibilityEvent);
        }

        public void W1(b0 b0Var) {
            b0 b0Var2 = this.f8139g;
            if (b0Var2 != null && b0Var != b0Var2 && b0Var2.h()) {
                this.f8139g.r();
            }
            this.f8139g = b0Var;
            b0Var.q(this.f8134b, this);
        }

        public View X(int i11) {
            androidx.recyclerview.widget.f fVar = this.f8133a;
            if (fVar != null) {
                return fVar.f(i11);
            }
            return null;
        }

        public void X0(@NonNull x xVar, @NonNull c0 c0Var, @NonNull AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f8134b;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z11 = true;
            if (!recyclerView.canScrollVertically(1) && !this.f8134b.canScrollVertically(-1) && !this.f8134b.canScrollHorizontally(-1) && !this.f8134b.canScrollHorizontally(1)) {
                z11 = false;
            }
            accessibilityEvent.setScrollable(z11);
            h hVar = this.f8134b.f8028m;
            if (hVar != null) {
                accessibilityEvent.setItemCount(hVar.e());
            }
        }

        void X1() {
            b0 b0Var = this.f8139g;
            if (b0Var != null) {
                b0Var.r();
            }
        }

        public int Y() {
            androidx.recyclerview.widget.f fVar = this.f8133a;
            if (fVar != null) {
                return fVar.g();
            }
            return 0;
        }

        void Y0(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            RecyclerView recyclerView = this.f8134b;
            Z0(recyclerView.f8007c, recyclerView.f8042t2, accessibilityNodeInfoCompat);
        }

        public boolean Y1() {
            return false;
        }

        public void Z0(@NonNull x xVar, @NonNull c0 c0Var, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (this.f8134b.canScrollVertically(-1) || this.f8134b.canScrollHorizontally(-1)) {
                accessibilityNodeInfoCompat.a(8192);
                accessibilityNodeInfoCompat.X0(true);
                accessibilityNodeInfoCompat.G0(true);
            }
            if (this.f8134b.canScrollVertically(1) || this.f8134b.canScrollHorizontally(1)) {
                accessibilityNodeInfoCompat.a(4096);
                accessibilityNodeInfoCompat.X0(true);
                accessibilityNodeInfoCompat.G0(true);
            }
            accessibilityNodeInfoCompat.v0(AccessibilityNodeInfoCompat.e.a(u0(xVar, c0Var), c0(xVar, c0Var), F0(xVar, c0Var), v0(xVar, c0Var)));
        }

        public int a() {
            RecyclerView recyclerView = this.f8134b;
            h adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.e();
            }
            return 0;
        }

        void a1(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            g0 g0VarM0 = RecyclerView.m0(view);
            if (g0VarM0 == null || g0VarM0.x() || this.f8133a.n(g0VarM0.f8100a)) {
                return;
            }
            RecyclerView recyclerView = this.f8134b;
            b1(recyclerView.f8007c, recyclerView.f8042t2, view, accessibilityNodeInfoCompat);
        }

        public boolean b0() {
            RecyclerView recyclerView = this.f8134b;
            return recyclerView != null && recyclerView.f8018h;
        }

        public void b1(@NonNull x xVar, @NonNull c0 c0Var, @NonNull View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            accessibilityNodeInfoCompat.w0(AccessibilityNodeInfoCompat.f.a(A() ? r0(view) : 0, 1, z() ? r0(view) : 0, 1, false, false));
        }

        public int c0(@NonNull x xVar, @NonNull c0 c0Var) {
            RecyclerView recyclerView = this.f8134b;
            if (recyclerView == null || recyclerView.f8028m == null || !z()) {
                return 1;
            }
            return this.f8134b.f8028m.e();
        }

        public View c1(@NonNull View view, int i11) {
            return null;
        }

        public int d0(@NonNull View view) {
            return view.getBottom() + W(view);
        }

        public void e0(@NonNull View view, @NonNull Rect rect) {
            RecyclerView.o0(view, rect);
        }

        public int f0(@NonNull View view) {
            return view.getLeft() - o0(view);
        }

        public int g0(@NonNull View view) {
            Rect rect = ((r) view.getLayoutParams()).f8158b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public int getPaddingBottom() {
            RecyclerView recyclerView = this.f8134b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public int getPaddingEnd() {
            RecyclerView recyclerView = this.f8134b;
            if (recyclerView != null) {
                return ViewCompat.C(recyclerView);
            }
            return 0;
        }

        public int getPaddingLeft() {
            RecyclerView recyclerView = this.f8134b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public int getPaddingRight() {
            RecyclerView recyclerView = this.f8134b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public int getPaddingStart() {
            RecyclerView recyclerView = this.f8134b;
            if (recyclerView != null) {
                return ViewCompat.D(recyclerView);
            }
            return 0;
        }

        public int getPaddingTop() {
            RecyclerView recyclerView = this.f8134b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public int h0(@NonNull View view) {
            Rect rect = ((r) view.getLayoutParams()).f8158b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public int i0(@NonNull View view) {
            return view.getRight() + t0(view);
        }

        public void i1(@NonNull RecyclerView recyclerView, int i11, int i12, Object obj) {
            h1(recyclerView, i11, i12);
        }

        public int j0(@NonNull View view) {
            return view.getTop() - w0(view);
        }

        public void j1(x xVar, c0 c0Var) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public View k0() {
            View focusedChild;
            RecyclerView recyclerView = this.f8134b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f8133a.n(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public int l0() {
            return this.f8150r;
        }

        public void l1(@NonNull x xVar, @NonNull c0 c0Var, int i11, int i12) {
            this.f8134b.B(i11, i12);
        }

        public int m0() {
            return this.f8148p;
        }

        @Deprecated
        public boolean m1(@NonNull RecyclerView recyclerView, @NonNull View view, View view2) {
            return J0() || recyclerView.C0();
        }

        public int n0() {
            return this.f8134b.getLayoutDirection();
        }

        public boolean n1(@NonNull RecyclerView recyclerView, @NonNull c0 c0Var, @NonNull View view, View view2) {
            return m1(recyclerView, view, view2);
        }

        public int o0(@NonNull View view) {
            return ((r) view.getLayoutParams()).f8158b.left;
        }

        public int p0() {
            return ViewCompat.z(this.f8134b);
        }

        public Parcelable p1() {
            return null;
        }

        public void q(View view) {
            r(view, -1);
        }

        public int q0() {
            return ViewCompat.A(this.f8134b);
        }

        public void r(View view, int i11) {
            u(view, i11, true);
        }

        public int r0(@NonNull View view) {
            return ((r) view.getLayoutParams()).a();
        }

        void r1(b0 b0Var) {
            if (this.f8139g == b0Var) {
                this.f8139g = null;
            }
        }

        public void s(View view) {
            t(view, -1);
        }

        boolean s1(int i11, Bundle bundle) {
            RecyclerView recyclerView = this.f8134b;
            return t1(recyclerView.f8007c, recyclerView.f8042t2, i11, bundle);
        }

        public void t(View view, int i11) {
            u(view, i11, false);
        }

        public int t0(@NonNull View view) {
            return ((r) view.getLayoutParams()).f8158b.right;
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0065 A[PHI: r11
          0x0065: PHI (r11v8 int) = (r11v5 int), (r11v18 int) binds: [B:27:0x0081, B:19:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean t1(@androidx.annotation.NonNull androidx.recyclerview.widget.RecyclerView.x r11, @androidx.annotation.NonNull androidx.recyclerview.widget.RecyclerView.c0 r12, int r13, android.os.Bundle r14) {
            /*
                Method dump skipped, instruction units count: 258
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.q.t1(androidx.recyclerview.widget.RecyclerView$x, androidx.recyclerview.widget.RecyclerView$c0, int, android.os.Bundle):boolean");
        }

        public int u0(@NonNull x xVar, @NonNull c0 c0Var) {
            RecyclerView recyclerView = this.f8134b;
            if (recyclerView == null || recyclerView.f8028m == null || !A()) {
                return 1;
            }
            return this.f8134b.f8028m.e();
        }

        boolean u1(@NonNull View view, int i11, Bundle bundle) {
            RecyclerView recyclerView = this.f8134b;
            return v1(recyclerView.f8007c, recyclerView.f8042t2, view, i11, bundle);
        }

        public void v(String str) {
            RecyclerView recyclerView = this.f8134b;
            if (recyclerView != null) {
                recyclerView.q(str);
            }
        }

        public int v0(@NonNull x xVar, @NonNull c0 c0Var) {
            return 0;
        }

        public boolean v1(@NonNull x xVar, @NonNull c0 c0Var, @NonNull View view, int i11, Bundle bundle) {
            return false;
        }

        public void w(@NonNull View view, int i11) {
            x(view, i11, (r) view.getLayoutParams());
        }

        public int w0(@NonNull View view) {
            return ((r) view.getLayoutParams()).f8158b.top;
        }

        public void w1() {
            for (int iY = Y() - 1; iY >= 0; iY--) {
                this.f8133a.q(iY);
            }
        }

        public void x(@NonNull View view, int i11, r rVar) {
            g0 g0VarM0 = RecyclerView.m0(view);
            if (g0VarM0.x()) {
                this.f8134b.f8016g.b(g0VarM0);
            } else {
                this.f8134b.f8016g.p(g0VarM0);
            }
            this.f8133a.c(view, i11, rVar, g0VarM0.x());
        }

        public void x0(@NonNull View view, boolean z11, @NonNull Rect rect) {
            Matrix matrix;
            if (z11) {
                Rect rect2 = ((r) view.getLayoutParams()).f8158b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.f8134b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f8134b.f8026l;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public void x1(@NonNull x xVar) {
            for (int iY = Y() - 1; iY >= 0; iY--) {
                if (!RecyclerView.m0(X(iY)).L()) {
                    A1(iY, xVar);
                }
            }
        }

        public void y(@NonNull View view, @NonNull Rect rect) {
            RecyclerView recyclerView = this.f8134b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.r0(view));
            }
        }

        public int y0() {
            return this.f8149q;
        }

        void y1(x xVar) {
            int iJ = xVar.j();
            for (int i11 = iJ - 1; i11 >= 0; i11--) {
                View viewN = xVar.n(i11);
                g0 g0VarM0 = RecyclerView.m0(viewN);
                if (!g0VarM0.L()) {
                    g0VarM0.I(false);
                    if (g0VarM0.z()) {
                        this.f8134b.removeDetachedView(viewN, false);
                    }
                    n nVar = this.f8134b.f8006b2;
                    if (nVar != null) {
                        nVar.j(g0VarM0);
                    }
                    g0VarM0.I(true);
                    xVar.D(viewN);
                }
            }
            xVar.e();
            if (iJ > 0) {
                this.f8134b.invalidate();
            }
        }

        public boolean z() {
            return false;
        }

        public int z0() {
            return this.f8147o;
        }

        public void z1(@NonNull View view, @NonNull x xVar) {
            C1(view);
            xVar.G(view);
        }

        public void S0(RecyclerView recyclerView) {
        }

        @Deprecated
        public void T0(RecyclerView recyclerView) {
        }

        public void e1(@NonNull RecyclerView recyclerView) {
        }

        public void k1(c0 c0Var) {
        }

        public void o1(Parcelable parcelable) {
        }

        public void q1(int i11) {
        }

        public void E(int i11, c cVar) {
        }

        public void Q0(h hVar, h hVar2) {
        }

        public void d1(@NonNull RecyclerView recyclerView, int i11, int i12) {
        }

        public void g1(@NonNull RecyclerView recyclerView, int i11, int i12) {
        }

        public void h1(@NonNull RecyclerView recyclerView, int i11, int i12) {
        }

        public void D(int i11, int i12, c0 c0Var, c cVar) {
        }

        public void f1(@NonNull RecyclerView recyclerView, int i11, int i12, int i13) {
        }
    }

    public final class x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ArrayList<g0> f8168a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList<g0> f8169b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ArrayList<g0> f8170c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<g0> f8171d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f8172e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f8173f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        w f8174g;

        public x() {
            ArrayList<g0> arrayList = new ArrayList<>();
            this.f8168a = arrayList;
            this.f8169b = null;
            this.f8170c = new ArrayList<>();
            this.f8171d = Collections.unmodifiableList(arrayList);
            this.f8172e = 2;
            this.f8173f = 2;
        }

        private void B(h<?> hVar) {
            C(hVar, false);
        }

        private void C(h<?> hVar, boolean z11) {
            w wVar = this.f8174g;
            if (wVar != null) {
                wVar.e(hVar, z11);
            }
        }

        private boolean M(@NonNull g0 g0Var, int i11, int i12, long j11) {
            g0Var.f8118s = null;
            g0Var.f8117r = RecyclerView.this;
            int iN = g0Var.n();
            long nanoTime = RecyclerView.this.getNanoTime();
            boolean z11 = false;
            if (j11 != Long.MAX_VALUE && !this.f8174g.m(iN, nanoTime, j11)) {
                return false;
            }
            if (g0Var.z()) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.attachViewToParent(g0Var.f8100a, recyclerView.getChildCount(), g0Var.f8100a.getLayoutParams());
                z11 = true;
            }
            RecyclerView.this.f8028m.a(g0Var, i11);
            if (z11) {
                RecyclerView.this.detachViewFromParent(g0Var.f8100a);
            }
            this.f8174g.f(g0Var.n(), RecyclerView.this.getNanoTime() - nanoTime);
            b(g0Var);
            if (RecyclerView.this.f8042t2.e()) {
                g0Var.f8106g = i12;
            }
            return true;
        }

        private void b(g0 g0Var) {
            if (RecyclerView.this.B0()) {
                View view = g0Var.f8100a;
                if (view.getImportantForAccessibility() == 0) {
                    view.setImportantForAccessibility(1);
                }
                androidx.recyclerview.widget.s sVar = RecyclerView.this.A2;
                if (sVar == null) {
                    return;
                }
                androidx.core.view.a aVarA = sVar.a();
                if (aVarA instanceof s.a) {
                    ((s.a) aVarA).b(view);
                }
                ViewCompat.j0(view, aVarA);
            }
        }

        private void q(ViewGroup viewGroup, boolean z11) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    q((ViewGroup) childAt, true);
                }
            }
            if (z11) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        private void r(g0 g0Var) {
            View view = g0Var.f8100a;
            if (view instanceof ViewGroup) {
                q((ViewGroup) view, false);
            }
        }

        private void u() {
            if (this.f8174g != null) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f8028m == null || !recyclerView.isAttachedToWindow()) {
                    return;
                }
                this.f8174g.b(RecyclerView.this.f8028m);
            }
        }

        void A() {
            for (int i11 = 0; i11 < this.f8170c.size(); i11++) {
                t7.a.b(this.f8170c.get(i11).f8100a);
            }
            B(RecyclerView.this.f8028m);
        }

        void D(View view) {
            g0 g0VarM0 = RecyclerView.m0(view);
            g0VarM0.f8113n = null;
            g0VarM0.f8114o = false;
            g0VarM0.e();
            H(g0VarM0);
        }

        void E() {
            for (int size = this.f8170c.size() - 1; size >= 0; size--) {
                F(size);
            }
            this.f8170c.clear();
            if (RecyclerView.V2) {
                RecyclerView.this.f8041s2.b();
            }
        }

        void F(int i11) {
            if (RecyclerView.Q2) {
                Log.d("RecyclerView", "Recycling cached view at index " + i11);
            }
            g0 g0Var = this.f8170c.get(i11);
            if (RecyclerView.Q2) {
                Log.d("RecyclerView", "CachedViewHolder to be recycled: " + g0Var);
            }
            a(g0Var, true);
            this.f8170c.remove(i11);
        }

        public void G(@NonNull View view) {
            g0 g0VarM0 = RecyclerView.m0(view);
            if (g0VarM0.z()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (g0VarM0.y()) {
                g0VarM0.M();
            } else if (g0VarM0.N()) {
                g0VarM0.e();
            }
            H(g0VarM0);
            if (RecyclerView.this.f8006b2 == null || g0VarM0.w()) {
                return;
            }
            RecyclerView.this.f8006b2.j(g0VarM0);
        }

        void H(g0 g0Var) {
            boolean z11;
            boolean z12 = true;
            if (g0Var.y() || g0Var.f8100a.getParent() != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Scrapped or attached views may not be recycled. isScrap:");
                sb2.append(g0Var.y());
                sb2.append(" isAttached:");
                sb2.append(g0Var.f8100a.getParent() != null);
                sb2.append(RecyclerView.this.U());
                throw new IllegalArgumentException(sb2.toString());
            }
            if (g0Var.z()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + g0Var + RecyclerView.this.U());
            }
            if (g0Var.L()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.U());
            }
            boolean zH = g0Var.h();
            h hVar = RecyclerView.this.f8028m;
            boolean z13 = hVar != null && zH && hVar.u(g0Var);
            if (RecyclerView.P2 && this.f8170c.contains(g0Var)) {
                throw new IllegalArgumentException("cached view received recycle internal? " + g0Var + RecyclerView.this.U());
            }
            if (z13 || g0Var.w()) {
                if (this.f8173f <= 0 || g0Var.r(526)) {
                    z11 = false;
                } else {
                    int size = this.f8170c.size();
                    if (size >= this.f8173f && size > 0) {
                        F(0);
                        size--;
                    }
                    if (RecyclerView.V2 && size > 0 && !RecyclerView.this.f8041s2.d(g0Var.f8102c)) {
                        int i11 = size - 1;
                        while (i11 >= 0) {
                            if (!RecyclerView.this.f8041s2.d(this.f8170c.get(i11).f8102c)) {
                                break;
                            } else {
                                i11--;
                            }
                        }
                        size = i11 + 1;
                    }
                    this.f8170c.add(size, g0Var);
                    z11 = true;
                }
                if (z11) {
                    z12 = false;
                } else {
                    a(g0Var, true);
                }
                z = z11;
            } else {
                if (RecyclerView.Q2) {
                    Log.d("RecyclerView", "trying to recycle a non-recycleable holder. Hopefully, it will re-visit here. We are still removing it from animation lists" + RecyclerView.this.U());
                }
                z12 = false;
            }
            RecyclerView.this.f8016g.q(g0Var);
            if (z || z12 || !zH) {
                return;
            }
            t7.a.b(g0Var.f8100a);
            g0Var.f8118s = null;
            g0Var.f8117r = null;
        }

        void I(View view) {
            g0 g0VarM0 = RecyclerView.m0(view);
            if (!g0VarM0.r(12) && g0VarM0.A() && !RecyclerView.this.r(g0VarM0)) {
                if (this.f8169b == null) {
                    this.f8169b = new ArrayList<>();
                }
                g0VarM0.J(this, true);
                this.f8169b.add(g0VarM0);
                return;
            }
            if (!g0VarM0.v() || g0VarM0.x() || RecyclerView.this.f8028m.i()) {
                g0VarM0.J(this, false);
                this.f8168a.add(g0VarM0);
            } else {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.U());
            }
        }

        void J(w wVar) {
            B(RecyclerView.this.f8028m);
            w wVar2 = this.f8174g;
            if (wVar2 != null) {
                wVar2.d();
            }
            this.f8174g = wVar;
            if (wVar != null && RecyclerView.this.getAdapter() != null) {
                this.f8174g.a();
            }
            u();
        }

        public void L(int i11) {
            this.f8172e = i11;
            P();
        }

        /* JADX WARN: Removed duplicated region for block: B:103:0x021d A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:105:0x0220  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x0171  */
        /* JADX WARN: Removed duplicated region for block: B:78:0x019d  */
        /* JADX WARN: Removed duplicated region for block: B:96:0x01f3  */
        /* JADX WARN: Removed duplicated region for block: B:97:0x0201  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        androidx.recyclerview.widget.RecyclerView.g0 N(int r17, boolean r18, long r19) {
            /*
                Method dump skipped, instruction units count: 604
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.x.N(int, boolean, long):androidx.recyclerview.widget.RecyclerView$g0");
        }

        void O(g0 g0Var) {
            if (g0Var.f8114o) {
                this.f8169b.remove(g0Var);
            } else {
                this.f8168a.remove(g0Var);
            }
            g0Var.f8113n = null;
            g0Var.f8114o = false;
            g0Var.e();
        }

        void P() {
            q qVar = RecyclerView.this.f8030n;
            this.f8173f = this.f8172e + (qVar != null ? qVar.f8145m : 0);
            for (int size = this.f8170c.size() - 1; size >= 0 && this.f8170c.size() > this.f8173f; size--) {
                F(size);
            }
        }

        boolean Q(g0 g0Var) {
            if (g0Var.x()) {
                if (!RecyclerView.P2 || RecyclerView.this.f8042t2.e()) {
                    return RecyclerView.this.f8042t2.e();
                }
                throw new IllegalStateException("should not receive a removed view unless it is pre layout" + RecyclerView.this.U());
            }
            int i11 = g0Var.f8102c;
            if (i11 >= 0 && i11 < RecyclerView.this.f8028m.e()) {
                if (RecyclerView.this.f8042t2.e() || RecyclerView.this.f8028m.g(g0Var.f8102c) == g0Var.n()) {
                    return !RecyclerView.this.f8028m.i() || g0Var.m() == RecyclerView.this.f8028m.f(g0Var.f8102c);
                }
                return false;
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + g0Var + RecyclerView.this.U());
        }

        void R(int i11, int i12) {
            int i13;
            int i14 = i12 + i11;
            for (int size = this.f8170c.size() - 1; size >= 0; size--) {
                g0 g0Var = this.f8170c.get(size);
                if (g0Var != null && (i13 = g0Var.f8102c) >= i11 && i13 < i14) {
                    g0Var.b(2);
                    F(size);
                }
            }
        }

        void a(@NonNull g0 g0Var, boolean z11) {
            RecyclerView.t(g0Var);
            View view = g0Var.f8100a;
            androidx.recyclerview.widget.s sVar = RecyclerView.this.A2;
            if (sVar != null) {
                androidx.core.view.a aVarA = sVar.a();
                ViewCompat.j0(view, aVarA instanceof s.a ? ((s.a) aVarA).a(view) : null);
            }
            if (z11) {
                g(g0Var);
            }
            g0Var.f8118s = null;
            g0Var.f8117r = null;
            i().k(g0Var);
        }

        public void c() {
            this.f8168a.clear();
            E();
        }

        void d() {
            int size = this.f8170c.size();
            for (int i11 = 0; i11 < size; i11++) {
                this.f8170c.get(i11).c();
            }
            int size2 = this.f8168a.size();
            for (int i12 = 0; i12 < size2; i12++) {
                this.f8168a.get(i12).c();
            }
            ArrayList<g0> arrayList = this.f8169b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i13 = 0; i13 < size3; i13++) {
                    this.f8169b.get(i13).c();
                }
            }
        }

        void e() {
            this.f8168a.clear();
            ArrayList<g0> arrayList = this.f8169b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        public int f(int i11) {
            if (i11 >= 0 && i11 < RecyclerView.this.f8042t2.b()) {
                return !RecyclerView.this.f8042t2.e() ? i11 : RecyclerView.this.f8012e.m(i11);
            }
            throw new IndexOutOfBoundsException("invalid position " + i11 + ". State item count is " + RecyclerView.this.f8042t2.b() + RecyclerView.this.U());
        }

        void g(@NonNull g0 g0Var) {
            y yVar = RecyclerView.this.f8032o;
            if (yVar != null) {
                yVar.a(g0Var);
            }
            int size = RecyclerView.this.f8034p.size();
            for (int i11 = 0; i11 < size; i11++) {
                RecyclerView.this.f8034p.get(i11).a(g0Var);
            }
            h hVar = RecyclerView.this.f8028m;
            if (hVar != null) {
                hVar.x(g0Var);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f8042t2 != null) {
                recyclerView.f8016g.q(g0Var);
            }
            if (RecyclerView.Q2) {
                Log.d("RecyclerView", "dispatchViewRecycled: " + g0Var);
            }
        }

        g0 h(int i11) {
            int size;
            int iM;
            ArrayList<g0> arrayList = this.f8169b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i12 = 0; i12 < size; i12++) {
                    g0 g0Var = this.f8169b.get(i12);
                    if (!g0Var.N() && g0Var.o() == i11) {
                        g0Var.b(32);
                        return g0Var;
                    }
                }
                if (RecyclerView.this.f8028m.i() && (iM = RecyclerView.this.f8012e.m(i11)) > 0 && iM < RecyclerView.this.f8028m.e()) {
                    long jF = RecyclerView.this.f8028m.f(iM);
                    for (int i13 = 0; i13 < size; i13++) {
                        g0 g0Var2 = this.f8169b.get(i13);
                        if (!g0Var2.N() && g0Var2.m() == jF) {
                            g0Var2.b(32);
                            return g0Var2;
                        }
                    }
                }
            }
            return null;
        }

        w i() {
            if (this.f8174g == null) {
                this.f8174g = new w();
                u();
            }
            return this.f8174g;
        }

        int j() {
            return this.f8168a.size();
        }

        @NonNull
        public List<g0> k() {
            return this.f8171d;
        }

        g0 l(long j11, int i11, boolean z11) {
            for (int size = this.f8168a.size() - 1; size >= 0; size--) {
                g0 g0Var = this.f8168a.get(size);
                if (g0Var.m() == j11 && !g0Var.N()) {
                    if (i11 == g0Var.n()) {
                        g0Var.b(32);
                        if (g0Var.x() && !RecyclerView.this.f8042t2.e()) {
                            g0Var.H(2, 14);
                        }
                        return g0Var;
                    }
                    if (!z11) {
                        this.f8168a.remove(size);
                        RecyclerView.this.removeDetachedView(g0Var.f8100a, false);
                        D(g0Var.f8100a);
                    }
                }
            }
            int size2 = this.f8170c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                g0 g0Var2 = this.f8170c.get(size2);
                if (g0Var2.m() == j11 && !g0Var2.t()) {
                    if (i11 == g0Var2.n()) {
                        if (!z11) {
                            this.f8170c.remove(size2);
                        }
                        return g0Var2;
                    }
                    if (!z11) {
                        F(size2);
                        return null;
                    }
                }
            }
        }

        g0 m(int i11, boolean z11) {
            View viewE;
            int size = this.f8168a.size();
            for (int i12 = 0; i12 < size; i12++) {
                g0 g0Var = this.f8168a.get(i12);
                if (!g0Var.N() && g0Var.o() == i11 && !g0Var.v() && (RecyclerView.this.f8042t2.f8078h || !g0Var.x())) {
                    g0Var.b(32);
                    return g0Var;
                }
            }
            if (!z11 && (viewE = RecyclerView.this.f8014f.e(i11)) != null) {
                g0 g0VarM0 = RecyclerView.m0(viewE);
                RecyclerView.this.f8014f.s(viewE);
                int iM = RecyclerView.this.f8014f.m(viewE);
                if (iM != -1) {
                    RecyclerView.this.f8014f.d(iM);
                    I(viewE);
                    g0VarM0.b(8224);
                    return g0VarM0;
                }
                throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + g0VarM0 + RecyclerView.this.U());
            }
            int size2 = this.f8170c.size();
            for (int i13 = 0; i13 < size2; i13++) {
                g0 g0Var2 = this.f8170c.get(i13);
                if (!g0Var2.v() && g0Var2.o() == i11 && !g0Var2.t()) {
                    if (!z11) {
                        this.f8170c.remove(i13);
                    }
                    if (RecyclerView.Q2) {
                        Log.d("RecyclerView", "getScrapOrHiddenOrCachedHolderForPosition(" + i11 + ") found match in cache: " + g0Var2);
                    }
                    return g0Var2;
                }
            }
            return null;
        }

        View n(int i11) {
            return this.f8168a.get(i11).f8100a;
        }

        @NonNull
        public View o(int i11) {
            return p(i11, false);
        }

        View p(int i11, boolean z11) {
            return N(i11, z11, Long.MAX_VALUE).f8100a;
        }

        void s() {
            int size = this.f8170c.size();
            for (int i11 = 0; i11 < size; i11++) {
                r rVar = (r) this.f8170c.get(i11).f8100a.getLayoutParams();
                if (rVar != null) {
                    rVar.f8159c = true;
                }
            }
        }

        void t() {
            int size = this.f8170c.size();
            for (int i11 = 0; i11 < size; i11++) {
                g0 g0Var = this.f8170c.get(i11);
                if (g0Var != null) {
                    g0Var.b(6);
                    g0Var.a(null);
                }
            }
            h hVar = RecyclerView.this.f8028m;
            if (hVar == null || !hVar.i()) {
                E();
            }
        }

        void v(int i11, int i12) {
            int size = this.f8170c.size();
            for (int i13 = 0; i13 < size; i13++) {
                g0 g0Var = this.f8170c.get(i13);
                if (g0Var != null && g0Var.f8102c >= i11) {
                    if (RecyclerView.Q2) {
                        Log.d("RecyclerView", "offsetPositionRecordsForInsert cached " + i13 + " holder " + g0Var + " now at position " + (g0Var.f8102c + i12));
                    }
                    g0Var.C(i12, false);
                }
            }
        }

        void w(int i11, int i12) {
            int i13;
            int i14;
            int i15;
            int i16;
            if (i11 < i12) {
                i13 = -1;
                i15 = i11;
                i14 = i12;
            } else {
                i13 = 1;
                i14 = i11;
                i15 = i12;
            }
            int size = this.f8170c.size();
            for (int i17 = 0; i17 < size; i17++) {
                g0 g0Var = this.f8170c.get(i17);
                if (g0Var != null && (i16 = g0Var.f8102c) >= i15 && i16 <= i14) {
                    if (i16 == i11) {
                        g0Var.C(i12 - i11, false);
                    } else {
                        g0Var.C(i13, false);
                    }
                    if (RecyclerView.Q2) {
                        Log.d("RecyclerView", "offsetPositionRecordsForMove cached child " + i17 + " holder " + g0Var);
                    }
                }
            }
        }

        void x(int i11, int i12, boolean z11) {
            int i13 = i11 + i12;
            for (int size = this.f8170c.size() - 1; size >= 0; size--) {
                g0 g0Var = this.f8170c.get(size);
                if (g0Var != null) {
                    int i14 = g0Var.f8102c;
                    if (i14 >= i13) {
                        if (RecyclerView.Q2) {
                            Log.d("RecyclerView", "offsetPositionRecordsForRemove cached " + size + " holder " + g0Var + " now at position " + (g0Var.f8102c - i12));
                        }
                        g0Var.C(-i12, z11);
                    } else if (i14 >= i11) {
                        g0Var.b(8);
                        F(size);
                    }
                }
            }
        }

        void y(h<?> hVar, h<?> hVar2, boolean z11) {
            c();
            C(hVar, true);
            i().j(hVar, hVar2, z11);
            u();
        }

        void z() {
            u();
        }

        void K(e0 e0Var) {
        }
    }

    public void N0(@NonNull View view) {
    }

    public void O0(@NonNull View view) {
    }

    public void T0(int i11) {
    }

    public static abstract class p {
        @Deprecated
        public void d(@NonNull Rect rect, int i11, @NonNull RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        public void e(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull c0 c0Var) {
            d(rect, ((r) view.getLayoutParams()).a(), recyclerView);
        }

        public void g(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull c0 c0Var) {
            f(canvas, recyclerView);
        }

        public void i(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull c0 c0Var) {
            h(canvas, recyclerView);
        }

        @Deprecated
        public void f(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView) {
        }

        @Deprecated
        public void h(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView) {
        }
    }

    public static abstract class v {
        public void a(@NonNull RecyclerView recyclerView, int i11) {
        }

        public void b(@NonNull RecyclerView recyclerView, int i11, int i12) {
        }
    }

    public void U0(int i11, int i12) {
    }
}
