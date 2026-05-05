package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.core.view.WindowInsetsCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class WindowInsetsAnimationCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f6493a;

    private static class b extends d {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Interpolator f6498f = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final Interpolator f6499g = new t8.a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final Interpolator f6500h = new DecelerateInterpolator(1.5f);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final Interpolator f6501i = new AccelerateInterpolator(1.5f);

        private static class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final Callback f6502a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private WindowInsetsCompat f6503b;

            /* JADX INFO: renamed from: androidx.core.view.WindowInsetsAnimationCompat$b$a$a, reason: collision with other inner class name */
            class C0070a implements ValueAnimator.AnimatorUpdateListener {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ WindowInsetsAnimationCompat f6504a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ WindowInsetsCompat f6505b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ WindowInsetsCompat f6506c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ int f6507d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ View f6508e;

                C0070a(WindowInsetsAnimationCompat windowInsetsAnimationCompat, WindowInsetsCompat windowInsetsCompat, WindowInsetsCompat windowInsetsCompat2, int i11, View view) {
                    this.f6504a = windowInsetsAnimationCompat;
                    this.f6505b = windowInsetsCompat;
                    this.f6506c = windowInsetsCompat2;
                    this.f6507d = i11;
                    this.f6508e = view;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f6504a.f(valueAnimator.getAnimatedFraction());
                    b.l(this.f6508e, b.p(this.f6505b, this.f6506c, this.f6504a.c(), this.f6507d), Collections.singletonList(this.f6504a));
                }
            }

            /* JADX INFO: renamed from: androidx.core.view.WindowInsetsAnimationCompat$b$a$b, reason: collision with other inner class name */
            class C0071b extends AnimatorListenerAdapter {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ WindowInsetsAnimationCompat f6510a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ View f6511b;

                C0071b(WindowInsetsAnimationCompat windowInsetsAnimationCompat, View view) {
                    this.f6510a = windowInsetsAnimationCompat;
                    this.f6511b = view;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    this.f6510a.f(1.0f);
                    b.j(this.f6511b, this.f6510a);
                }
            }

            class c implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ View f6513a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ WindowInsetsAnimationCompat f6514b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ a f6515c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ ValueAnimator f6516d;

                c(View view, WindowInsetsAnimationCompat windowInsetsAnimationCompat, a aVar, ValueAnimator valueAnimator) {
                    this.f6513a = view;
                    this.f6514b = windowInsetsAnimationCompat;
                    this.f6515c = aVar;
                    this.f6516d = valueAnimator;
                }

                @Override // java.lang.Runnable
                public void run() {
                    b.m(this.f6513a, this.f6514b, this.f6515c);
                    this.f6516d.start();
                }
            }

            a(View view, Callback callback) {
                this.f6502a = callback;
                WindowInsetsCompat windowInsetsCompatE = ViewCompat.E(view);
                this.f6503b = windowInsetsCompatE != null ? new WindowInsetsCompat.a(windowInsetsCompatE).a() : null;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                if (!view.isLaidOut()) {
                    this.f6503b = WindowInsetsCompat.z(windowInsets, view);
                    return b.n(view, windowInsets);
                }
                WindowInsetsCompat windowInsetsCompatZ = WindowInsetsCompat.z(windowInsets, view);
                if (this.f6503b == null) {
                    this.f6503b = ViewCompat.E(view);
                }
                if (this.f6503b == null) {
                    this.f6503b = windowInsetsCompatZ;
                    return b.n(view, windowInsets);
                }
                Callback callbackO = b.o(view);
                if (callbackO != null && Objects.equals(callbackO.f6494a, windowInsetsCompatZ)) {
                    return b.n(view, windowInsets);
                }
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                b.f(windowInsetsCompatZ, this.f6503b, iArr, iArr2);
                int i11 = iArr[0];
                int i12 = iArr2[0];
                int i13 = i11 | i12;
                if (i13 == 0) {
                    this.f6503b = windowInsetsCompatZ;
                    return b.n(view, windowInsets);
                }
                WindowInsetsCompat windowInsetsCompat = this.f6503b;
                WindowInsetsAnimationCompat windowInsetsAnimationCompat = new WindowInsetsAnimationCompat(i13, b.h(i11, i12), (WindowInsetsCompat.p.d() & i13) != 0 ? 160L : 250L);
                windowInsetsAnimationCompat.f(0.0f);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(windowInsetsAnimationCompat.b());
                a aVarG = b.g(windowInsetsCompatZ, windowInsetsCompat, i13);
                b.k(view, windowInsetsAnimationCompat, windowInsetsCompatZ, false);
                duration.addUpdateListener(new C0070a(windowInsetsAnimationCompat, windowInsetsCompatZ, windowInsetsCompat, i13, view));
                duration.addListener(new C0071b(windowInsetsAnimationCompat, view));
                e0.a(view, new c(view, windowInsetsAnimationCompat, aVarG, duration));
                this.f6503b = windowInsetsCompatZ;
                return b.n(view, windowInsets);
            }
        }

        b(int i11, Interpolator interpolator, long j11) {
            super(i11, interpolator, j11);
        }

        static void f(WindowInsetsCompat windowInsetsCompat, WindowInsetsCompat windowInsetsCompat2, int[] iArr, int[] iArr2) {
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                e7.d dVarF = windowInsetsCompat.f(i11);
                e7.d dVarF2 = windowInsetsCompat2.f(i11);
                int i12 = dVarF.f25006a;
                int i13 = dVarF2.f25006a;
                boolean z11 = i12 > i13 || dVarF.f25007b > dVarF2.f25007b || dVarF.f25008c > dVarF2.f25008c || dVarF.f25009d > dVarF2.f25009d;
                if (z11 != (i12 < i13 || dVarF.f25007b < dVarF2.f25007b || dVarF.f25008c < dVarF2.f25008c || dVarF.f25009d < dVarF2.f25009d)) {
                    if (z11) {
                        iArr[0] = iArr[0] | i11;
                    } else {
                        iArr2[0] = iArr2[0] | i11;
                    }
                }
            }
        }

        static a g(WindowInsetsCompat windowInsetsCompat, WindowInsetsCompat windowInsetsCompat2, int i11) {
            e7.d dVarF = windowInsetsCompat.f(i11);
            e7.d dVarF2 = windowInsetsCompat2.f(i11);
            return new a(e7.d.b(Math.min(dVarF.f25006a, dVarF2.f25006a), Math.min(dVarF.f25007b, dVarF2.f25007b), Math.min(dVarF.f25008c, dVarF2.f25008c), Math.min(dVarF.f25009d, dVarF2.f25009d)), e7.d.b(Math.max(dVarF.f25006a, dVarF2.f25006a), Math.max(dVarF.f25007b, dVarF2.f25007b), Math.max(dVarF.f25008c, dVarF2.f25008c), Math.max(dVarF.f25009d, dVarF2.f25009d)));
        }

        static Interpolator h(int i11, int i12) {
            if ((WindowInsetsCompat.p.d() & i11) != 0) {
                return f6498f;
            }
            if ((WindowInsetsCompat.p.d() & i12) != 0) {
                return f6499g;
            }
            if ((i11 & WindowInsetsCompat.p.i()) != 0) {
                return f6500h;
            }
            if ((WindowInsetsCompat.p.i() & i12) != 0) {
                return f6501i;
            }
            return null;
        }

        private static View.OnApplyWindowInsetsListener i(View view, Callback callback) {
            return new a(view, callback);
        }

        static void j(View view, WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
            Callback callbackO = o(view);
            if (callbackO != null) {
                callbackO.b(windowInsetsAnimationCompat);
                if (callbackO.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                    j(viewGroup.getChildAt(i11), windowInsetsAnimationCompat);
                }
            }
        }

        static void k(View view, WindowInsetsAnimationCompat windowInsetsAnimationCompat, WindowInsetsCompat windowInsetsCompat, boolean z11) {
            Callback callbackO = o(view);
            if (callbackO != null) {
                callbackO.f6494a = windowInsetsCompat;
                if (!z11) {
                    callbackO.c(windowInsetsAnimationCompat);
                    z11 = callbackO.a() == 0;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                    k(viewGroup.getChildAt(i11), windowInsetsAnimationCompat, windowInsetsCompat, z11);
                }
            }
        }

        static void l(View view, WindowInsetsCompat windowInsetsCompat, List<WindowInsetsAnimationCompat> list) {
            Callback callbackO = o(view);
            if (callbackO != null) {
                windowInsetsCompat = callbackO.d(windowInsetsCompat, list);
                if (callbackO.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                    l(viewGroup.getChildAt(i11), windowInsetsCompat, list);
                }
            }
        }

        static void m(View view, WindowInsetsAnimationCompat windowInsetsAnimationCompat, a aVar) {
            Callback callbackO = o(view);
            if (callbackO != null) {
                callbackO.e(windowInsetsAnimationCompat, aVar);
                if (callbackO.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                    m(viewGroup.getChildAt(i11), windowInsetsAnimationCompat, aVar);
                }
            }
        }

        static WindowInsets n(View view, WindowInsets windowInsets) {
            return view.getTag(a7.e.M) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        static Callback o(View view) {
            Object tag = view.getTag(a7.e.T);
            if (tag instanceof a) {
                return ((a) tag).f6502a;
            }
            return null;
        }

        static WindowInsetsCompat p(WindowInsetsCompat windowInsetsCompat, WindowInsetsCompat windowInsetsCompat2, float f11, int i11) {
            WindowInsetsCompat.a aVar = new WindowInsetsCompat.a(windowInsetsCompat);
            for (int i12 = 1; i12 <= 512; i12 <<= 1) {
                if ((i11 & i12) == 0) {
                    aVar.b(i12, windowInsetsCompat.f(i12));
                } else {
                    e7.d dVarF = windowInsetsCompat.f(i12);
                    e7.d dVarF2 = windowInsetsCompat2.f(i12);
                    float f12 = 1.0f - f11;
                    aVar.b(i12, WindowInsetsCompat.o(dVarF, (int) (((double) ((dVarF.f25006a - dVarF2.f25006a) * f12)) + 0.5d), (int) (((double) ((dVarF.f25007b - dVarF2.f25007b) * f12)) + 0.5d), (int) (((double) ((dVarF.f25008c - dVarF2.f25008c) * f12)) + 0.5d), (int) (((double) ((dVarF.f25009d - dVarF2.f25009d) * f12)) + 0.5d)));
                }
            }
            return aVar.a();
        }

        static void q(View view, Callback callback) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListenerI = callback != null ? i(view, callback) : null;
            view.setTag(a7.e.T, onApplyWindowInsetsListenerI);
            if (view.getTag(a7.e.L) == null && view.getTag(a7.e.M) == null) {
                view.setOnApplyWindowInsetsListener(onApplyWindowInsetsListenerI);
            }
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f6523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f6524b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Interpolator f6525c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f6526d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f6527e = 1.0f;

        d(int i11, Interpolator interpolator, long j11) {
            this.f6523a = i11;
            this.f6525c = interpolator;
            this.f6526d = j11;
        }

        public float a() {
            return this.f6527e;
        }

        public long b() {
            return this.f6526d;
        }

        public float c() {
            Interpolator interpolator = this.f6525c;
            return interpolator != null ? interpolator.getInterpolation(this.f6524b) : this.f6524b;
        }

        public int d() {
            return this.f6523a;
        }

        public void e(float f11) {
            this.f6524b = f11;
        }
    }

    public WindowInsetsAnimationCompat(int i11, Interpolator interpolator, long j11) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f6493a = new c(i11, interpolator, j11);
        } else {
            this.f6493a = new b(i11, interpolator, j11);
        }
    }

    static void e(View view, Callback callback) {
        if (Build.VERSION.SDK_INT >= 30) {
            c.i(view, callback);
        } else {
            b.q(view, callback);
        }
    }

    static WindowInsetsAnimationCompat g(WindowInsetsAnimation windowInsetsAnimation) {
        return new WindowInsetsAnimationCompat(windowInsetsAnimation);
    }

    public float a() {
        return this.f6493a.a();
    }

    public long b() {
        return this.f6493a.b();
    }

    public float c() {
        return this.f6493a.c();
    }

    public int d() {
        return this.f6493a.d();
    }

    public void f(float f11) {
        this.f6493a.e(f11);
    }

    private static class c extends d {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final WindowInsetsAnimation f6518f;

        private static class a extends WindowInsetsAnimation$Callback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Callback f6519a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private List<WindowInsetsAnimationCompat> f6520b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private ArrayList<WindowInsetsAnimationCompat> f6521c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final HashMap<WindowInsetsAnimation, WindowInsetsAnimationCompat> f6522d;

            a(Callback callback) {
                super(callback.a());
                this.f6522d = new HashMap<>();
                this.f6519a = callback;
            }

            private WindowInsetsAnimationCompat a(WindowInsetsAnimation windowInsetsAnimation) {
                WindowInsetsAnimationCompat windowInsetsAnimationCompat = this.f6522d.get(windowInsetsAnimation);
                if (windowInsetsAnimationCompat != null) {
                    return windowInsetsAnimationCompat;
                }
                WindowInsetsAnimationCompat windowInsetsAnimationCompatG = WindowInsetsAnimationCompat.g(windowInsetsAnimation);
                this.f6522d.put(windowInsetsAnimation, windowInsetsAnimationCompatG);
                return windowInsetsAnimationCompatG;
            }

            public void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.f6519a.b(a(windowInsetsAnimation));
                this.f6522d.remove(windowInsetsAnimation);
            }

            public void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                this.f6519a.c(a(windowInsetsAnimation));
            }

            public WindowInsets onProgress(WindowInsets windowInsets, List<WindowInsetsAnimation> list) {
                ArrayList<WindowInsetsAnimationCompat> arrayList = this.f6521c;
                if (arrayList == null) {
                    ArrayList<WindowInsetsAnimationCompat> arrayList2 = new ArrayList<>(list.size());
                    this.f6521c = arrayList2;
                    this.f6520b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimationA = d1.a(list.get(size));
                    WindowInsetsAnimationCompat windowInsetsAnimationCompatA = a(windowInsetsAnimationA);
                    windowInsetsAnimationCompatA.f(windowInsetsAnimationA.getFraction());
                    this.f6521c.add(windowInsetsAnimationCompatA);
                }
                return this.f6519a.d(WindowInsetsCompat.y(windowInsets), this.f6520b).x();
            }

            public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                return this.f6519a.e(a(windowInsetsAnimation), a.e(bounds)).d();
            }
        }

        c(WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.f6518f = windowInsetsAnimation;
        }

        public static WindowInsetsAnimation.Bounds f(a aVar) {
            c1.a();
            return b1.a(aVar.a().e(), aVar.b().e());
        }

        public static e7.d g(WindowInsetsAnimation.Bounds bounds) {
            return e7.d.d(bounds.getUpperBound());
        }

        public static e7.d h(WindowInsetsAnimation.Bounds bounds) {
            return e7.d.d(bounds.getLowerBound());
        }

        public static void i(View view, Callback callback) {
            view.setWindowInsetsAnimationCallback(callback != null ? new a(callback) : null);
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.d
        public float a() {
            return this.f6518f.getAlpha();
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.d
        public long b() {
            return this.f6518f.getDurationMillis();
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.d
        public float c() {
            return this.f6518f.getInterpolatedFraction();
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.d
        public int d() {
            return this.f6518f.getTypeMask();
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.d
        public void e(float f11) {
            this.f6518f.setFraction(f11);
        }

        c(int i11, Interpolator interpolator, long j11) {
            this(a1.a(i11, interpolator, j11));
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e7.d f6496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e7.d f6497b;

        public a(e7.d dVar, e7.d dVar2) {
            this.f6496a = dVar;
            this.f6497b = dVar2;
        }

        public static a e(WindowInsetsAnimation.Bounds bounds) {
            return new a(bounds);
        }

        public e7.d a() {
            return this.f6496a;
        }

        public e7.d b() {
            return this.f6497b;
        }

        public a c(e7.d dVar) {
            return new a(WindowInsetsCompat.o(this.f6496a, dVar.f25006a, dVar.f25007b, dVar.f25008c, dVar.f25009d), WindowInsetsCompat.o(this.f6497b, dVar.f25006a, dVar.f25007b, dVar.f25008c, dVar.f25009d));
        }

        public WindowInsetsAnimation.Bounds d() {
            return c.f(this);
        }

        public String toString() {
            return "Bounds{lower=" + this.f6496a + " upper=" + this.f6497b + "}";
        }

        private a(WindowInsetsAnimation.Bounds bounds) {
            this.f6496a = c.h(bounds);
            this.f6497b = c.g(bounds);
        }
    }

    private WindowInsetsAnimationCompat(WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        if (Build.VERSION.SDK_INT >= 30) {
            this.f6493a = new c(windowInsetsAnimation);
        }
    }

    public static abstract class Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        WindowInsetsCompat f6494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f6495b;

        public Callback(int i11) {
            this.f6495b = i11;
        }

        public final int a() {
            return this.f6495b;
        }

        public abstract WindowInsetsCompat d(WindowInsetsCompat windowInsetsCompat, List<WindowInsetsAnimationCompat> list);

        public void b(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        }

        public void c(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        }

        public a e(WindowInsetsAnimationCompat windowInsetsAnimationCompat, a aVar) {
            return aVar;
        }
    }
}
