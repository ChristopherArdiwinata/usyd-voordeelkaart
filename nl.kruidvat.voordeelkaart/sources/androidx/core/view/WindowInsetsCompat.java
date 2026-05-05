package androidx.core.view;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class WindowInsetsCompat {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WindowInsetsCompat f6528b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f6529a;

    private static class d extends c {
        d() {
        }

        @Override // androidx.core.view.WindowInsetsCompat.g
        void c(int i11, e7.d dVar) {
            this.f6537c.setInsets(q.a(i11), dVar.e());
        }

        d(WindowInsetsCompat windowInsetsCompat) {
            super(windowInsetsCompat);
        }
    }

    private static class e extends d {
        e() {
        }

        e(WindowInsetsCompat windowInsetsCompat) {
            super(windowInsetsCompat);
        }
    }

    private static class f extends e {
        f() {
        }

        @Override // androidx.core.view.WindowInsetsCompat.d, androidx.core.view.WindowInsetsCompat.g
        void c(int i11, e7.d dVar) {
            this.f6537c.setInsets(r.a(i11), dVar.e());
        }

        f(WindowInsetsCompat windowInsetsCompat) {
            super(windowInsetsCompat);
        }
    }

    private static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WindowInsetsCompat f6538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        e7.d[] f6539b;

        g() {
            this(new WindowInsetsCompat((WindowInsetsCompat) null));
        }

        protected final void a() {
            e7.d[] dVarArr = this.f6539b;
            if (dVarArr != null) {
                e7.d dVarF = dVarArr[p.e(1)];
                e7.d dVarF2 = this.f6539b[p.e(2)];
                if (dVarF2 == null) {
                    dVarF2 = this.f6538a.f(2);
                }
                if (dVarF == null) {
                    dVarF = this.f6538a.f(1);
                }
                g(e7.d.a(dVarF, dVarF2));
                e7.d dVar = this.f6539b[p.e(16)];
                if (dVar != null) {
                    f(dVar);
                }
                e7.d dVar2 = this.f6539b[p.e(32)];
                if (dVar2 != null) {
                    d(dVar2);
                }
                e7.d dVar3 = this.f6539b[p.e(64)];
                if (dVar3 != null) {
                    h(dVar3);
                }
            }
        }

        WindowInsetsCompat b() {
            throw null;
        }

        void c(int i11, e7.d dVar) {
            if (this.f6539b == null) {
                this.f6539b = new e7.d[10];
            }
            for (int i12 = 1; i12 <= 512; i12 <<= 1) {
                if ((i11 & i12) != 0) {
                    this.f6539b[p.e(i12)] = dVar;
                }
            }
        }

        void e(e7.d dVar) {
            throw null;
        }

        void g(e7.d dVar) {
            throw null;
        }

        g(WindowInsetsCompat windowInsetsCompat) {
            this.f6538a = windowInsetsCompat;
        }

        void d(e7.d dVar) {
        }

        void f(e7.d dVar) {
        }

        void h(e7.d dVar) {
        }
    }

    private static class j extends i {
        j(WindowInsetsCompat windowInsetsCompat, WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
        }

        @Override // androidx.core.view.WindowInsetsCompat.o
        WindowInsetsCompat a() {
            return WindowInsetsCompat.y(this.f6545c.consumeDisplayCutout());
        }

        @Override // androidx.core.view.WindowInsetsCompat.h, androidx.core.view.WindowInsetsCompat.o
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return Objects.equals(this.f6545c, jVar.f6545c) && Objects.equals(this.f6549g, jVar.f6549g) && h.C(this.f6550h, jVar.f6550h);
        }

        @Override // androidx.core.view.WindowInsetsCompat.o
        androidx.core.view.j f() {
            return androidx.core.view.j.h(this.f6545c.getDisplayCutout());
        }

        @Override // androidx.core.view.WindowInsetsCompat.o
        public int hashCode() {
            return this.f6545c.hashCode();
        }

        j(WindowInsetsCompat windowInsetsCompat, j jVar) {
            super(windowInsetsCompat, jVar);
        }
    }

    private static class l extends k {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        static final WindowInsetsCompat f6555r = WindowInsetsCompat.y(WindowInsets.CONSUMED);

        l(WindowInsetsCompat windowInsetsCompat, WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
        }

        @Override // androidx.core.view.WindowInsetsCompat.h, androidx.core.view.WindowInsetsCompat.o
        public e7.d g(int i11) {
            return e7.d.d(this.f6545c.getInsets(q.a(i11)));
        }

        @Override // androidx.core.view.WindowInsetsCompat.h, androidx.core.view.WindowInsetsCompat.o
        public e7.d h(int i11) {
            return e7.d.d(this.f6545c.getInsetsIgnoringVisibility(q.a(i11)));
        }

        @Override // androidx.core.view.WindowInsetsCompat.h, androidx.core.view.WindowInsetsCompat.o
        public boolean q(int i11) {
            return this.f6545c.isVisible(q.a(i11));
        }

        l(WindowInsetsCompat windowInsetsCompat, l lVar) {
            super(windowInsetsCompat, lVar);
        }

        @Override // androidx.core.view.WindowInsetsCompat.h, androidx.core.view.WindowInsetsCompat.o
        final void d(View view) {
        }
    }

    private static class m extends l {
        m(WindowInsetsCompat windowInsetsCompat, WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
        }

        m(WindowInsetsCompat windowInsetsCompat, m mVar) {
            super(windowInsetsCompat, mVar);
        }
    }

    private static class n extends m {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        static final WindowInsetsCompat f6556s = WindowInsetsCompat.y(WindowInsets.CONSUMED);

        n(WindowInsetsCompat windowInsetsCompat, WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
        }

        @Override // androidx.core.view.WindowInsetsCompat.l, androidx.core.view.WindowInsetsCompat.h, androidx.core.view.WindowInsetsCompat.o
        public e7.d g(int i11) {
            return e7.d.d(this.f6545c.getInsets(r.a(i11)));
        }

        @Override // androidx.core.view.WindowInsetsCompat.l, androidx.core.view.WindowInsetsCompat.h, androidx.core.view.WindowInsetsCompat.o
        public e7.d h(int i11) {
            return e7.d.d(this.f6545c.getInsetsIgnoringVisibility(r.a(i11)));
        }

        @Override // androidx.core.view.WindowInsetsCompat.l, androidx.core.view.WindowInsetsCompat.h, androidx.core.view.WindowInsetsCompat.o
        public boolean q(int i11) {
            return this.f6545c.isVisible(r.a(i11));
        }

        n(WindowInsetsCompat windowInsetsCompat, n nVar) {
            super(windowInsetsCompat, nVar);
        }
    }

    public static final class p {
        static int a() {
            return -1;
        }

        public static int b() {
            return 4;
        }

        public static int c() {
            return 128;
        }

        public static int d() {
            return 8;
        }

        static int e(int i11) {
            if (i11 == 1) {
                return 0;
            }
            if (i11 == 2) {
                return 1;
            }
            if (i11 == 4) {
                return 2;
            }
            if (i11 == 8) {
                return 3;
            }
            if (i11 == 16) {
                return 4;
            }
            if (i11 == 32) {
                return 5;
            }
            if (i11 == 64) {
                return 6;
            }
            if (i11 == 128) {
                return 7;
            }
            if (i11 == 256) {
                return 8;
            }
            if (i11 == 512) {
                return 9;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i11);
        }

        public static int f() {
            return 32;
        }

        public static int g() {
            return 2;
        }

        public static int h() {
            return 1;
        }

        public static int i() {
            return 519;
        }

        public static int j() {
            return 16;
        }

        public static int k() {
            return 64;
        }
    }

    private static final class q {
        static int a(int i11) {
            int iStatusBars;
            int i12 = 0;
            for (int i13 = 1; i13 <= 512; i13 <<= 1) {
                if ((i11 & i13) != 0) {
                    if (i13 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i13 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i13 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i13 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i13 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i13 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i13 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i13 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i12 |= iStatusBars;
                }
            }
            return i12;
        }
    }

    private static final class r {
        static int a(int i11) {
            int iStatusBars;
            int i12 = 0;
            for (int i13 = 1; i13 <= 512; i13 <<= 1) {
                if ((i11 & i13) != 0) {
                    if (i13 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i13 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i13 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i13 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i13 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i13 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i13 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i13 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    } else if (i13 == 512) {
                        iStatusBars = WindowInsets.Type.systemOverlays();
                    }
                    i12 |= iStatusBars;
                }
            }
            return i12;
        }
    }

    static {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 34) {
            f6528b = n.f6556s;
        } else if (i11 >= 30) {
            f6528b = l.f6555r;
        } else {
            f6528b = o.f6557b;
        }
    }

    private WindowInsetsCompat(WindowInsets windowInsets) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 34) {
            this.f6529a = new n(this, windowInsets);
            return;
        }
        if (i11 >= 31) {
            this.f6529a = new m(this, windowInsets);
            return;
        }
        if (i11 >= 30) {
            this.f6529a = new l(this, windowInsets);
            return;
        }
        if (i11 >= 29) {
            this.f6529a = new k(this, windowInsets);
        } else if (i11 >= 28) {
            this.f6529a = new j(this, windowInsets);
        } else {
            this.f6529a = new i(this, windowInsets);
        }
    }

    static e7.d o(e7.d dVar, int i11, int i12, int i13, int i14) {
        int iMax = Math.max(0, dVar.f25006a - i11);
        int iMax2 = Math.max(0, dVar.f25007b - i12);
        int iMax3 = Math.max(0, dVar.f25008c - i13);
        int iMax4 = Math.max(0, dVar.f25009d - i14);
        return (iMax == i11 && iMax2 == i12 && iMax3 == i13 && iMax4 == i14) ? dVar : e7.d.b(iMax, iMax2, iMax3, iMax4);
    }

    public static WindowInsetsCompat y(WindowInsets windowInsets) {
        return z(windowInsets, null);
    }

    public static WindowInsetsCompat z(WindowInsets windowInsets, View view) {
        WindowInsetsCompat windowInsetsCompat = new WindowInsetsCompat((WindowInsets) n7.g.g(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            windowInsetsCompat.u(ViewCompat.E(view));
            windowInsetsCompat.d(view.getRootView());
            windowInsetsCompat.w(view.getWindowSystemUiVisibility());
        }
        return windowInsetsCompat;
    }

    @Deprecated
    public WindowInsetsCompat a() {
        return this.f6529a.a();
    }

    @Deprecated
    public WindowInsetsCompat b() {
        return this.f6529a.b();
    }

    @Deprecated
    public WindowInsetsCompat c() {
        return this.f6529a.c();
    }

    void d(View view) {
        this.f6529a.d(view);
    }

    public androidx.core.view.j e() {
        return this.f6529a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof WindowInsetsCompat) {
            return n7.b.a(this.f6529a, ((WindowInsetsCompat) obj).f6529a);
        }
        return false;
    }

    public e7.d f(int i11) {
        return this.f6529a.g(i11);
    }

    public e7.d g(int i11) {
        return this.f6529a.h(i11);
    }

    @Deprecated
    public e7.d h() {
        return this.f6529a.j();
    }

    public int hashCode() {
        o oVar = this.f6529a;
        if (oVar == null) {
            return 0;
        }
        return oVar.hashCode();
    }

    @Deprecated
    public int i() {
        return this.f6529a.l().f25009d;
    }

    @Deprecated
    public int j() {
        return this.f6529a.l().f25006a;
    }

    @Deprecated
    public int k() {
        return this.f6529a.l().f25008c;
    }

    @Deprecated
    public int l() {
        return this.f6529a.l().f25007b;
    }

    public boolean m() {
        e7.d dVarF = f(p.a());
        e7.d dVar = e7.d.f25005e;
        return (dVarF.equals(dVar) && g(p.a() ^ p.d()).equals(dVar) && e() == null) ? false : true;
    }

    public WindowInsetsCompat n(int i11, int i12, int i13, int i14) {
        return this.f6529a.n(i11, i12, i13, i14);
    }

    public boolean p() {
        return this.f6529a.o();
    }

    public boolean q(int i11) {
        return this.f6529a.q(i11);
    }

    @Deprecated
    public WindowInsetsCompat r(int i11, int i12, int i13, int i14) {
        return new a(this).d(e7.d.b(i11, i12, i13, i14)).a();
    }

    void s(e7.d[] dVarArr) {
        this.f6529a.r(dVarArr);
    }

    void t(e7.d dVar) {
        this.f6529a.s(dVar);
    }

    void u(WindowInsetsCompat windowInsetsCompat) {
        this.f6529a.t(windowInsetsCompat);
    }

    void v(e7.d dVar) {
        this.f6529a.u(dVar);
    }

    void w(int i11) {
        this.f6529a.v(i11);
    }

    public WindowInsets x() {
        o oVar = this.f6529a;
        if (oVar instanceof h) {
            return ((h) oVar).f6545c;
        }
        return null;
    }

    private static class b extends g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static Field f6531e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static boolean f6532f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static Constructor<WindowInsets> f6533g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static boolean f6534h = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private WindowInsets f6535c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private e7.d f6536d;

        b() {
            this.f6535c = i();
        }

        private static WindowInsets i() {
            if (!f6532f) {
                try {
                    f6531e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e11) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e11);
                }
                f6532f = true;
            }
            Field field = f6531e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e12) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e12);
                }
            }
            if (!f6534h) {
                try {
                    f6533g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e13) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e13);
                }
                f6534h = true;
            }
            Constructor<WindowInsets> constructor = f6533g;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e14) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e14);
                }
            }
            return null;
        }

        @Override // androidx.core.view.WindowInsetsCompat.g
        WindowInsetsCompat b() {
            a();
            WindowInsetsCompat windowInsetsCompatY = WindowInsetsCompat.y(this.f6535c);
            windowInsetsCompatY.s(this.f6539b);
            windowInsetsCompatY.v(this.f6536d);
            return windowInsetsCompatY;
        }

        @Override // androidx.core.view.WindowInsetsCompat.g
        void e(e7.d dVar) {
            this.f6536d = dVar;
        }

        @Override // androidx.core.view.WindowInsetsCompat.g
        void g(e7.d dVar) {
            WindowInsets windowInsets = this.f6535c;
            if (windowInsets != null) {
                this.f6535c = windowInsets.replaceSystemWindowInsets(dVar.f25006a, dVar.f25007b, dVar.f25008c, dVar.f25009d);
            }
        }

        b(WindowInsetsCompat windowInsetsCompat) {
            super(windowInsetsCompat);
            this.f6535c = windowInsetsCompat.x();
        }
    }

    private static class c extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WindowInsets.Builder f6537c;

        c() {
            this.f6537c = f1.a();
        }

        @Override // androidx.core.view.WindowInsetsCompat.g
        WindowInsetsCompat b() {
            a();
            WindowInsetsCompat windowInsetsCompatY = WindowInsetsCompat.y(this.f6537c.build());
            windowInsetsCompatY.s(this.f6539b);
            return windowInsetsCompatY;
        }

        @Override // androidx.core.view.WindowInsetsCompat.g
        void d(e7.d dVar) {
            this.f6537c.setMandatorySystemGestureInsets(dVar.e());
        }

        @Override // androidx.core.view.WindowInsetsCompat.g
        void e(e7.d dVar) {
            this.f6537c.setStableInsets(dVar.e());
        }

        @Override // androidx.core.view.WindowInsetsCompat.g
        void f(e7.d dVar) {
            this.f6537c.setSystemGestureInsets(dVar.e());
        }

        @Override // androidx.core.view.WindowInsetsCompat.g
        void g(e7.d dVar) {
            this.f6537c.setSystemWindowInsets(dVar.e());
        }

        @Override // androidx.core.view.WindowInsetsCompat.g
        void h(e7.d dVar) {
            this.f6537c.setTappableElementInsets(dVar.e());
        }

        c(WindowInsetsCompat windowInsetsCompat) {
            WindowInsets.Builder builderA;
            super(windowInsetsCompat);
            WindowInsets windowInsetsX = windowInsetsCompat.x();
            if (windowInsetsX != null) {
                builderA = e1.a(windowInsetsX);
            } else {
                builderA = f1.a();
            }
            this.f6537c = builderA;
        }
    }

    private static class i extends h {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private e7.d f6551n;

        i(WindowInsetsCompat windowInsetsCompat, WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
            this.f6551n = null;
        }

        @Override // androidx.core.view.WindowInsetsCompat.o
        WindowInsetsCompat b() {
            return WindowInsetsCompat.y(this.f6545c.consumeStableInsets());
        }

        @Override // androidx.core.view.WindowInsetsCompat.o
        WindowInsetsCompat c() {
            return WindowInsetsCompat.y(this.f6545c.consumeSystemWindowInsets());
        }

        @Override // androidx.core.view.WindowInsetsCompat.o
        final e7.d j() {
            if (this.f6551n == null) {
                this.f6551n = e7.d.b(this.f6545c.getStableInsetLeft(), this.f6545c.getStableInsetTop(), this.f6545c.getStableInsetRight(), this.f6545c.getStableInsetBottom());
            }
            return this.f6551n;
        }

        @Override // androidx.core.view.WindowInsetsCompat.o
        boolean o() {
            return this.f6545c.isConsumed();
        }

        @Override // androidx.core.view.WindowInsetsCompat.o
        public void u(e7.d dVar) {
            this.f6551n = dVar;
        }

        i(WindowInsetsCompat windowInsetsCompat, i iVar) {
            super(windowInsetsCompat, iVar);
            this.f6551n = null;
            this.f6551n = iVar.f6551n;
        }
    }

    private static class h extends o {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static boolean f6540i = false;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static Method f6541j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static Class<?> f6542k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static Field f6543l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static Field f6544m;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WindowInsets f6545c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private e7.d[] f6546d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private e7.d f6547e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private WindowInsetsCompat f6548f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        e7.d f6549g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f6550h;

        h(WindowInsetsCompat windowInsetsCompat, WindowInsets windowInsets) {
            super(windowInsetsCompat);
            this.f6547e = null;
            this.f6545c = windowInsets;
        }

        private static void B() {
            try {
                f6541j = View.class.getDeclaredMethod("getViewRootImpl", null);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f6542k = cls;
                f6543l = cls.getDeclaredField("mVisibleInsets");
                f6544m = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f6543l.setAccessible(true);
                f6544m.setAccessible(true);
            } catch (ReflectiveOperationException e11) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e11.getMessage(), e11);
            }
            f6540i = true;
        }

        static boolean C(int i11, int i12) {
            return (i11 & 6) == (i12 & 6);
        }

        private e7.d w(int i11, boolean z11) {
            e7.d dVarA = e7.d.f25005e;
            for (int i12 = 1; i12 <= 512; i12 <<= 1) {
                if ((i11 & i12) != 0) {
                    dVarA = e7.d.a(dVarA, x(i12, z11));
                }
            }
            return dVarA;
        }

        private e7.d y() {
            WindowInsetsCompat windowInsetsCompat = this.f6548f;
            return windowInsetsCompat != null ? windowInsetsCompat.h() : e7.d.f25005e;
        }

        private e7.d z(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f6540i) {
                B();
            }
            Method method = f6541j;
            if (method != null && f6542k != null && f6543l != null) {
                try {
                    Object objInvoke = method.invoke(view, null);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f6543l.get(f6544m.get(objInvoke));
                    if (rect != null) {
                        return e7.d.c(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e11) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e11.getMessage(), e11);
                }
            }
            return null;
        }

        protected boolean A(int i11) {
            if (i11 != 1 && i11 != 2) {
                if (i11 == 4) {
                    return false;
                }
                if (i11 != 8 && i11 != 128) {
                    return true;
                }
            }
            return !x(i11, false).equals(e7.d.f25005e);
        }

        @Override // androidx.core.view.WindowInsetsCompat.o
        void d(View view) {
            e7.d dVarZ = z(view);
            if (dVarZ == null) {
                dVarZ = e7.d.f25005e;
            }
            s(dVarZ);
        }

        @Override // androidx.core.view.WindowInsetsCompat.o
        void e(WindowInsetsCompat windowInsetsCompat) {
            windowInsetsCompat.u(this.f6548f);
            windowInsetsCompat.t(this.f6549g);
            windowInsetsCompat.w(this.f6550h);
        }

        @Override // androidx.core.view.WindowInsetsCompat.o
        public boolean equals(Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            h hVar = (h) obj;
            return Objects.equals(this.f6549g, hVar.f6549g) && C(this.f6550h, hVar.f6550h);
        }

        @Override // androidx.core.view.WindowInsetsCompat.o
        public e7.d g(int i11) {
            return w(i11, false);
        }

        @Override // androidx.core.view.WindowInsetsCompat.o
        public e7.d h(int i11) {
            return w(i11, true);
        }

        @Override // androidx.core.view.WindowInsetsCompat.o
        final e7.d l() {
            if (this.f6547e == null) {
                this.f6547e = e7.d.b(this.f6545c.getSystemWindowInsetLeft(), this.f6545c.getSystemWindowInsetTop(), this.f6545c.getSystemWindowInsetRight(), this.f6545c.getSystemWindowInsetBottom());
            }
            return this.f6547e;
        }

        @Override // androidx.core.view.WindowInsetsCompat.o
        WindowInsetsCompat n(int i11, int i12, int i13, int i14) {
            a aVar = new a(WindowInsetsCompat.y(this.f6545c));
            aVar.d(WindowInsetsCompat.o(l(), i11, i12, i13, i14));
            aVar.c(WindowInsetsCompat.o(j(), i11, i12, i13, i14));
            return aVar.a();
        }

        @Override // androidx.core.view.WindowInsetsCompat.o
        boolean p() {
            return this.f6545c.isRound();
        }

        @Override // androidx.core.view.WindowInsetsCompat.o
        boolean q(int i11) {
            for (int i12 = 1; i12 <= 512; i12 <<= 1) {
                if ((i11 & i12) != 0 && !A(i12)) {
                    return false;
                }
            }
            return true;
        }

        @Override // androidx.core.view.WindowInsetsCompat.o
        public void r(e7.d[] dVarArr) {
            this.f6546d = dVarArr;
        }

        @Override // androidx.core.view.WindowInsetsCompat.o
        void s(e7.d dVar) {
            this.f6549g = dVar;
        }

        @Override // androidx.core.view.WindowInsetsCompat.o
        void t(WindowInsetsCompat windowInsetsCompat) {
            this.f6548f = windowInsetsCompat;
        }

        @Override // androidx.core.view.WindowInsetsCompat.o
        void v(int i11) {
            this.f6550h = i11;
        }

        protected e7.d x(int i11, boolean z11) {
            e7.d dVarH;
            int i12;
            if (i11 == 1) {
                return z11 ? e7.d.b(0, Math.max(y().f25007b, l().f25007b), 0, 0) : (this.f6550h & 4) != 0 ? e7.d.f25005e : e7.d.b(0, l().f25007b, 0, 0);
            }
            if (i11 == 2) {
                if (z11) {
                    e7.d dVarY = y();
                    e7.d dVarJ = j();
                    return e7.d.b(Math.max(dVarY.f25006a, dVarJ.f25006a), 0, Math.max(dVarY.f25008c, dVarJ.f25008c), Math.max(dVarY.f25009d, dVarJ.f25009d));
                }
                if ((this.f6550h & 2) != 0) {
                    return e7.d.f25005e;
                }
                e7.d dVarL = l();
                WindowInsetsCompat windowInsetsCompat = this.f6548f;
                dVarH = windowInsetsCompat != null ? windowInsetsCompat.h() : null;
                int iMin = dVarL.f25009d;
                if (dVarH != null) {
                    iMin = Math.min(iMin, dVarH.f25009d);
                }
                return e7.d.b(dVarL.f25006a, 0, dVarL.f25008c, iMin);
            }
            if (i11 != 8) {
                if (i11 == 16) {
                    return k();
                }
                if (i11 == 32) {
                    return i();
                }
                if (i11 == 64) {
                    return m();
                }
                if (i11 != 128) {
                    return e7.d.f25005e;
                }
                WindowInsetsCompat windowInsetsCompat2 = this.f6548f;
                androidx.core.view.j jVarE = windowInsetsCompat2 != null ? windowInsetsCompat2.e() : f();
                return jVarE != null ? e7.d.b(jVarE.d(), jVarE.f(), jVarE.e(), jVarE.c()) : e7.d.f25005e;
            }
            e7.d[] dVarArr = this.f6546d;
            dVarH = dVarArr != null ? dVarArr[p.e(8)] : null;
            if (dVarH != null) {
                return dVarH;
            }
            e7.d dVarL2 = l();
            e7.d dVarY2 = y();
            int i13 = dVarL2.f25009d;
            if (i13 > dVarY2.f25009d) {
                return e7.d.b(0, 0, 0, i13);
            }
            e7.d dVar = this.f6549g;
            return (dVar == null || dVar.equals(e7.d.f25005e) || (i12 = this.f6549g.f25009d) <= dVarY2.f25009d) ? e7.d.f25005e : e7.d.b(0, 0, 0, i12);
        }

        h(WindowInsetsCompat windowInsetsCompat, h hVar) {
            this(windowInsetsCompat, new WindowInsets(hVar.f6545c));
        }
    }

    private static class k extends j {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private e7.d f6552o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private e7.d f6553p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private e7.d f6554q;

        k(WindowInsetsCompat windowInsetsCompat, WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
            this.f6552o = null;
            this.f6553p = null;
            this.f6554q = null;
        }

        @Override // androidx.core.view.WindowInsetsCompat.o
        e7.d i() {
            if (this.f6553p == null) {
                this.f6553p = e7.d.d(this.f6545c.getMandatorySystemGestureInsets());
            }
            return this.f6553p;
        }

        @Override // androidx.core.view.WindowInsetsCompat.o
        e7.d k() {
            if (this.f6552o == null) {
                this.f6552o = e7.d.d(this.f6545c.getSystemGestureInsets());
            }
            return this.f6552o;
        }

        @Override // androidx.core.view.WindowInsetsCompat.o
        e7.d m() {
            if (this.f6554q == null) {
                this.f6554q = e7.d.d(this.f6545c.getTappableElementInsets());
            }
            return this.f6554q;
        }

        @Override // androidx.core.view.WindowInsetsCompat.h, androidx.core.view.WindowInsetsCompat.o
        WindowInsetsCompat n(int i11, int i12, int i13, int i14) {
            return WindowInsetsCompat.y(this.f6545c.inset(i11, i12, i13, i14));
        }

        k(WindowInsetsCompat windowInsetsCompat, k kVar) {
            super(windowInsetsCompat, kVar);
            this.f6552o = null;
            this.f6553p = null;
            this.f6554q = null;
        }

        @Override // androidx.core.view.WindowInsetsCompat.i, androidx.core.view.WindowInsetsCompat.o
        public void u(e7.d dVar) {
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g f6530a;

        public a() {
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 34) {
                this.f6530a = new f();
                return;
            }
            if (i11 >= 31) {
                this.f6530a = new e();
                return;
            }
            if (i11 >= 30) {
                this.f6530a = new d();
            } else if (i11 >= 29) {
                this.f6530a = new c();
            } else {
                this.f6530a = new b();
            }
        }

        public WindowInsetsCompat a() {
            return this.f6530a.b();
        }

        public a b(int i11, e7.d dVar) {
            this.f6530a.c(i11, dVar);
            return this;
        }

        @Deprecated
        public a c(e7.d dVar) {
            this.f6530a.e(dVar);
            return this;
        }

        @Deprecated
        public a d(e7.d dVar) {
            this.f6530a.g(dVar);
            return this;
        }

        public a(WindowInsetsCompat windowInsetsCompat) {
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 34) {
                this.f6530a = new f(windowInsetsCompat);
                return;
            }
            if (i11 >= 31) {
                this.f6530a = new e(windowInsetsCompat);
                return;
            }
            if (i11 >= 30) {
                this.f6530a = new d(windowInsetsCompat);
            } else if (i11 >= 29) {
                this.f6530a = new c(windowInsetsCompat);
            } else {
                this.f6530a = new b(windowInsetsCompat);
            }
        }
    }

    public WindowInsetsCompat(WindowInsetsCompat windowInsetsCompat) {
        if (windowInsetsCompat != null) {
            o oVar = windowInsetsCompat.f6529a;
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 34 && (oVar instanceof n)) {
                this.f6529a = new n(this, (n) oVar);
            } else if (i11 >= 31 && (oVar instanceof m)) {
                this.f6529a = new m(this, (m) oVar);
            } else if (i11 >= 30 && (oVar instanceof l)) {
                this.f6529a = new l(this, (l) oVar);
            } else if (i11 >= 29 && (oVar instanceof k)) {
                this.f6529a = new k(this, (k) oVar);
            } else if (i11 >= 28 && (oVar instanceof j)) {
                this.f6529a = new j(this, (j) oVar);
            } else if (oVar instanceof i) {
                this.f6529a = new i(this, (i) oVar);
            } else if (oVar instanceof h) {
                this.f6529a = new h(this, (h) oVar);
            } else {
                this.f6529a = new o(this);
            }
            oVar.e(this);
            return;
        }
        this.f6529a = new o(this);
    }

    private static class o {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final WindowInsetsCompat f6557b = new a().a().a().b().c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final WindowInsetsCompat f6558a;

        o(WindowInsetsCompat windowInsetsCompat) {
            this.f6558a = windowInsetsCompat;
        }

        WindowInsetsCompat a() {
            return this.f6558a;
        }

        WindowInsetsCompat b() {
            return this.f6558a;
        }

        WindowInsetsCompat c() {
            return this.f6558a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof o)) {
                return false;
            }
            o oVar = (o) obj;
            return p() == oVar.p() && o() == oVar.o() && n7.b.a(l(), oVar.l()) && n7.b.a(j(), oVar.j()) && n7.b.a(f(), oVar.f());
        }

        androidx.core.view.j f() {
            return null;
        }

        e7.d g(int i11) {
            return e7.d.f25005e;
        }

        e7.d h(int i11) {
            if ((i11 & 8) == 0) {
                return e7.d.f25005e;
            }
            throw new IllegalArgumentException("Unable to query the maximum insets for IME");
        }

        public int hashCode() {
            return n7.b.b(Boolean.valueOf(p()), Boolean.valueOf(o()), l(), j(), f());
        }

        e7.d i() {
            return l();
        }

        e7.d j() {
            return e7.d.f25005e;
        }

        e7.d k() {
            return l();
        }

        e7.d l() {
            return e7.d.f25005e;
        }

        e7.d m() {
            return l();
        }

        WindowInsetsCompat n(int i11, int i12, int i13, int i14) {
            return f6557b;
        }

        boolean o() {
            return false;
        }

        boolean p() {
            return false;
        }

        boolean q(int i11) {
            return true;
        }

        void d(View view) {
        }

        void e(WindowInsetsCompat windowInsetsCompat) {
        }

        public void r(e7.d[] dVarArr) {
        }

        void s(e7.d dVar) {
        }

        void t(WindowInsetsCompat windowInsetsCompat) {
        }

        public void u(e7.d dVar) {
        }

        void v(int i11) {
        }
    }
}
