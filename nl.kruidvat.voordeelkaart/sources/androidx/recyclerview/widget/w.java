package androidx.recyclerview.widget;

import android.view.View;
import com.adyen.threeds2.R;

/* JADX INFO: compiled from: ViewBoundsCheck.java */
/* JADX INFO: loaded from: classes3.dex */
class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f8428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f8429b = new a();

    /* JADX INFO: compiled from: ViewBoundsCheck.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8430a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f8431b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8432c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f8433d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f8434e;

        a() {
        }

        void a(int i11) {
            this.f8430a = i11 | this.f8430a;
        }

        boolean b() {
            int i11 = this.f8430a;
            if ((i11 & 7) != 0 && (i11 & c(this.f8433d, this.f8431b)) == 0) {
                return false;
            }
            int i12 = this.f8430a;
            if ((i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) != 0 && (i12 & (c(this.f8433d, this.f8432c) << 4)) == 0) {
                return false;
            }
            int i13 = this.f8430a;
            if ((i13 & 1792) != 0 && (i13 & (c(this.f8434e, this.f8431b) << 8)) == 0) {
                return false;
            }
            int i14 = this.f8430a;
            return (i14 & 28672) == 0 || (i14 & (c(this.f8434e, this.f8432c) << 12)) != 0;
        }

        int c(int i11, int i12) {
            if (i11 > i12) {
                return 1;
            }
            return i11 == i12 ? 2 : 4;
        }

        void d() {
            this.f8430a = 0;
        }

        void e(int i11, int i12, int i13, int i14) {
            this.f8431b = i11;
            this.f8432c = i12;
            this.f8433d = i13;
            this.f8434e = i14;
        }
    }

    /* JADX INFO: compiled from: ViewBoundsCheck.java */
    interface b {
        View a(int i11);

        int b(View view);

        int c();

        int d();

        int e(View view);
    }

    w(b bVar) {
        this.f8428a = bVar;
    }

    View a(int i11, int i12, int i13, int i14) {
        int iC = this.f8428a.c();
        int iD = this.f8428a.d();
        int i15 = i12 > i11 ? 1 : -1;
        View view = null;
        while (i11 != i12) {
            View viewA = this.f8428a.a(i11);
            this.f8429b.e(iC, iD, this.f8428a.b(viewA), this.f8428a.e(viewA));
            if (i13 != 0) {
                this.f8429b.d();
                this.f8429b.a(i13);
                if (this.f8429b.b()) {
                    return viewA;
                }
            }
            if (i14 != 0) {
                this.f8429b.d();
                this.f8429b.a(i14);
                if (this.f8429b.b()) {
                    view = viewA;
                }
            }
            i11 += i15;
        }
        return view;
    }

    boolean b(View view, int i11) {
        this.f8429b.e(this.f8428a.c(), this.f8428a.d(), this.f8428a.b(view), this.f8428a.e(view));
        if (i11 == 0) {
            return false;
        }
        this.f8429b.d();
        this.f8429b.a(i11);
        return this.f8429b.b();
    }
}
