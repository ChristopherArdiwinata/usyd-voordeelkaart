package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.w0;
import androidx.core.view.x0;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: ViewPropertyAnimatorCompatSet.java */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Interpolator f2964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    w0 f2965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2966e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f2963b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final x0 f2967f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ArrayList<ViewPropertyAnimatorCompat> f2962a = new ArrayList<>();

    /* JADX INFO: compiled from: ViewPropertyAnimatorCompatSet.java */
    class a extends x0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f2968a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f2969b = 0;

        a() {
        }

        @Override // androidx.core.view.w0
        public void b(View view) {
            int i11 = this.f2969b + 1;
            this.f2969b = i11;
            if (i11 == g.this.f2962a.size()) {
                w0 w0Var = g.this.f2965d;
                if (w0Var != null) {
                    w0Var.b(null);
                }
                d();
            }
        }

        @Override // androidx.core.view.x0, androidx.core.view.w0
        public void c(View view) {
            if (this.f2968a) {
                return;
            }
            this.f2968a = true;
            w0 w0Var = g.this.f2965d;
            if (w0Var != null) {
                w0Var.c(null);
            }
        }

        void d() {
            this.f2969b = 0;
            this.f2968a = false;
            g.this.b();
        }
    }

    public void a() {
        if (this.f2966e) {
            Iterator<ViewPropertyAnimatorCompat> it = this.f2962a.iterator();
            while (it.hasNext()) {
                it.next().c();
            }
            this.f2966e = false;
        }
    }

    void b() {
        this.f2966e = false;
    }

    public g c(ViewPropertyAnimatorCompat viewPropertyAnimatorCompat) {
        if (!this.f2966e) {
            this.f2962a.add(viewPropertyAnimatorCompat);
        }
        return this;
    }

    public g d(ViewPropertyAnimatorCompat viewPropertyAnimatorCompat, ViewPropertyAnimatorCompat viewPropertyAnimatorCompat2) {
        this.f2962a.add(viewPropertyAnimatorCompat);
        viewPropertyAnimatorCompat2.i(viewPropertyAnimatorCompat.d());
        this.f2962a.add(viewPropertyAnimatorCompat2);
        return this;
    }

    public g e(long j11) {
        if (!this.f2966e) {
            this.f2963b = j11;
        }
        return this;
    }

    public g f(Interpolator interpolator) {
        if (!this.f2966e) {
            this.f2964c = interpolator;
        }
        return this;
    }

    public g g(w0 w0Var) {
        if (!this.f2966e) {
            this.f2965d = w0Var;
        }
        return this;
    }

    public void h() {
        if (this.f2966e) {
            return;
        }
        for (ViewPropertyAnimatorCompat viewPropertyAnimatorCompat : this.f2962a) {
            long j11 = this.f2963b;
            if (j11 >= 0) {
                viewPropertyAnimatorCompat.e(j11);
            }
            Interpolator interpolator = this.f2964c;
            if (interpolator != null) {
                viewPropertyAnimatorCompat.f(interpolator);
            }
            if (this.f2965d != null) {
                viewPropertyAnimatorCompat.g(this.f2967f);
            }
            viewPropertyAnimatorCompat.k();
        }
        this.f2966e = true;
    }
}
