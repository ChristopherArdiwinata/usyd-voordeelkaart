package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import f2.l1;

/* JADX INFO: loaded from: classes.dex */
public final class WindowInsetsControllerCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f6559a;

    private static class a extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Window f6560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final h0 f6561b;

        a(Window window, h0 h0Var) {
            this.f6560a = window;
            this.f6561b = h0Var;
        }

        private void f(int i11) {
            if (i11 == 1) {
                g(4);
            } else if (i11 == 2) {
                g(2);
            } else {
                if (i11 != 8) {
                    return;
                }
                this.f6561b.a();
            }
        }

        private void i(int i11) {
            if (i11 == 1) {
                j(4);
                k(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
            } else if (i11 == 2) {
                j(2);
            } else {
                if (i11 != 8) {
                    return;
                }
                this.f6561b.b();
            }
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.g
        void a(int i11) {
            for (int i12 = 1; i12 <= 512; i12 <<= 1) {
                if ((i11 & i12) != 0) {
                    f(i12);
                }
            }
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.g
        void e(int i11) {
            for (int i12 = 1; i12 <= 512; i12 <<= 1) {
                if ((i11 & i12) != 0) {
                    i(i12);
                }
            }
        }

        protected void g(int i11) {
            View decorView = this.f6560a.getDecorView();
            decorView.setSystemUiVisibility(i11 | decorView.getSystemUiVisibility());
        }

        protected void h(int i11) {
            this.f6560a.addFlags(i11);
        }

        protected void j(int i11) {
            View decorView = this.f6560a.getDecorView();
            decorView.setSystemUiVisibility((~i11) & decorView.getSystemUiVisibility());
        }

        protected void k(int i11) {
            this.f6560a.clearFlags(i11);
        }
    }

    private static class b extends a {
        b(Window window, h0 h0Var) {
            super(window, h0Var);
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.g
        public boolean b() {
            return (this.f6560a.getDecorView().getSystemUiVisibility() & 8192) != 0;
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.g
        public void d(boolean z11) {
            if (!z11) {
                j(8192);
                return;
            }
            k(67108864);
            h(Integer.MIN_VALUE);
            g(8192);
        }
    }

    private static class c extends b {
        c(Window window, h0 h0Var) {
            super(window, h0Var);
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.g
        public void c(boolean z11) {
            if (!z11) {
                j(16);
                return;
            }
            k(134217728);
            h(Integer.MIN_VALUE);
            g(16);
        }
    }

    private static class e extends d {
        e(Window window, WindowInsetsControllerCompat windowInsetsControllerCompat, h0 h0Var) {
            super(window, windowInsetsControllerCompat, h0Var);
        }

        e(WindowInsetsController windowInsetsController, WindowInsetsControllerCompat windowInsetsControllerCompat, h0 h0Var) {
            super(windowInsetsController, windowInsetsControllerCompat, h0Var);
        }
    }

    private static class f extends e {
        f(Window window, WindowInsetsControllerCompat windowInsetsControllerCompat, h0 h0Var) {
            super(window, windowInsetsControllerCompat, h0Var);
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.d, androidx.core.view.WindowInsetsControllerCompat.g
        public boolean b() {
            return (this.f6563b.getSystemBarsAppearance() & 8) != 0;
        }

        f(WindowInsetsController windowInsetsController, WindowInsetsControllerCompat windowInsetsControllerCompat, h0 h0Var) {
            super(windowInsetsController, windowInsetsControllerCompat, h0Var);
        }
    }

    @Deprecated
    private WindowInsetsControllerCompat(WindowInsetsController windowInsetsController) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f6559a = new f(windowInsetsController, this, new h0(windowInsetsController));
        } else {
            this.f6559a = new d(windowInsetsController, this, new h0(windowInsetsController));
        }
    }

    @Deprecated
    public static WindowInsetsControllerCompat f(WindowInsetsController windowInsetsController) {
        return new WindowInsetsControllerCompat(windowInsetsController);
    }

    public void a(int i11) {
        this.f6559a.a(i11);
    }

    public boolean b() {
        return this.f6559a.b();
    }

    public void c(boolean z11) {
        this.f6559a.c(z11);
    }

    public void d(boolean z11) {
        this.f6559a.d(z11);
    }

    public void e(int i11) {
        this.f6559a.e(i11);
    }

    private static class d extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final WindowInsetsControllerCompat f6562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final WindowInsetsController f6563b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final h0 f6564c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final l1<Object, WindowInsetsController.OnControllableInsetsChangedListener> f6565d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected Window f6566e;

        d(Window window, WindowInsetsControllerCompat windowInsetsControllerCompat, h0 h0Var) {
            this(window.getInsetsController(), windowInsetsControllerCompat, h0Var);
            this.f6566e = window;
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.g
        void a(int i11) {
            if ((i11 & 8) != 0) {
                this.f6564c.a();
            }
            this.f6563b.hide(i11 & (-9));
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.g
        public boolean b() {
            this.f6563b.setSystemBarsAppearance(0, 0);
            return (this.f6563b.getSystemBarsAppearance() & 8) != 0;
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.g
        public void c(boolean z11) {
            if (z11) {
                if (this.f6566e != null) {
                    f(16);
                }
                this.f6563b.setSystemBarsAppearance(16, 16);
            } else {
                if (this.f6566e != null) {
                    g(16);
                }
                this.f6563b.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.g
        public void d(boolean z11) {
            if (z11) {
                if (this.f6566e != null) {
                    f(8192);
                }
                this.f6563b.setSystemBarsAppearance(8, 8);
            } else {
                if (this.f6566e != null) {
                    g(8192);
                }
                this.f6563b.setSystemBarsAppearance(0, 8);
            }
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.g
        void e(int i11) {
            if ((i11 & 8) != 0) {
                this.f6564c.b();
            }
            this.f6563b.show(i11 & (-9));
        }

        protected void f(int i11) {
            View decorView = this.f6566e.getDecorView();
            decorView.setSystemUiVisibility(i11 | decorView.getSystemUiVisibility());
        }

        protected void g(int i11) {
            View decorView = this.f6566e.getDecorView();
            decorView.setSystemUiVisibility((~i11) & decorView.getSystemUiVisibility());
        }

        d(WindowInsetsController windowInsetsController, WindowInsetsControllerCompat windowInsetsControllerCompat, h0 h0Var) {
            this.f6565d = new l1<>();
            this.f6563b = windowInsetsController;
            this.f6562a = windowInsetsControllerCompat;
            this.f6564c = h0Var;
        }
    }

    public WindowInsetsControllerCompat(Window window, View view) {
        h0 h0Var = new h0(view);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 35) {
            this.f6559a = new f(window, this, h0Var);
            return;
        }
        if (i11 >= 30) {
            this.f6559a = new d(window, this, h0Var);
        } else if (i11 >= 26) {
            this.f6559a = new c(window, h0Var);
        } else {
            this.f6559a = new b(window, h0Var);
        }
    }

    private static class g {
        g() {
        }

        void a(int i11) {
            throw null;
        }

        public boolean b() {
            throw null;
        }

        public void d(boolean z11) {
            throw null;
        }

        void e(int i11) {
            throw null;
        }

        public void c(boolean z11) {
        }
    }
}
