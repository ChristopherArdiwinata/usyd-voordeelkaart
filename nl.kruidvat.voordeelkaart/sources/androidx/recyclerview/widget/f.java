package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ChildHelper.java */
/* JADX INFO: loaded from: classes3.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f8258a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f8262e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f8261d = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a f8259b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final List<View> f8260c = new ArrayList();

    /* JADX INFO: compiled from: ChildHelper.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f8263a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        a f8264b;

        a() {
        }

        private void c() {
            if (this.f8264b == null) {
                this.f8264b = new a();
            }
        }

        void a(int i11) {
            if (i11 < 64) {
                this.f8263a &= ~(1 << i11);
                return;
            }
            a aVar = this.f8264b;
            if (aVar != null) {
                aVar.a(i11 - 64);
            }
        }

        int b(int i11) {
            a aVar = this.f8264b;
            return aVar == null ? i11 >= 64 ? Long.bitCount(this.f8263a) : Long.bitCount(this.f8263a & ((1 << i11) - 1)) : i11 < 64 ? Long.bitCount(this.f8263a & ((1 << i11) - 1)) : aVar.b(i11 - 64) + Long.bitCount(this.f8263a);
        }

        boolean d(int i11) {
            if (i11 < 64) {
                return (this.f8263a & (1 << i11)) != 0;
            }
            c();
            return this.f8264b.d(i11 - 64);
        }

        void e(int i11, boolean z11) {
            if (i11 >= 64) {
                c();
                this.f8264b.e(i11 - 64, z11);
                return;
            }
            long j11 = this.f8263a;
            boolean z12 = (Long.MIN_VALUE & j11) != 0;
            long j12 = (1 << i11) - 1;
            this.f8263a = ((j11 & (~j12)) << 1) | (j11 & j12);
            if (z11) {
                h(i11);
            } else {
                a(i11);
            }
            if (z12 || this.f8264b != null) {
                c();
                this.f8264b.e(0, z12);
            }
        }

        boolean f(int i11) {
            if (i11 >= 64) {
                c();
                return this.f8264b.f(i11 - 64);
            }
            long j11 = 1 << i11;
            long j12 = this.f8263a;
            boolean z11 = (j12 & j11) != 0;
            long j13 = j12 & (~j11);
            this.f8263a = j13;
            long j14 = j11 - 1;
            this.f8263a = (j13 & j14) | Long.rotateRight((~j14) & j13, 1);
            a aVar = this.f8264b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f8264b.f(0);
            }
            return z11;
        }

        void g() {
            this.f8263a = 0L;
            a aVar = this.f8264b;
            if (aVar != null) {
                aVar.g();
            }
        }

        void h(int i11) {
            if (i11 < 64) {
                this.f8263a |= 1 << i11;
            } else {
                c();
                this.f8264b.h(i11 - 64);
            }
        }

        public String toString() {
            if (this.f8264b == null) {
                return Long.toBinaryString(this.f8263a);
            }
            return this.f8264b.toString() + "xx" + Long.toBinaryString(this.f8263a);
        }
    }

    /* JADX INFO: compiled from: ChildHelper.java */
    interface b {
        View a(int i11);

        void b(View view);

        int c();

        RecyclerView.g0 d(View view);

        void e(int i11);

        void f(View view, int i11);

        void g();

        int h(View view);

        void i(View view);

        void j(int i11);

        void k(View view, int i11, ViewGroup.LayoutParams layoutParams);
    }

    f(b bVar) {
        this.f8258a = bVar;
    }

    private int h(int i11) {
        if (i11 < 0) {
            return -1;
        }
        int iC = this.f8258a.c();
        int i12 = i11;
        while (i12 < iC) {
            int iB = i11 - (i12 - this.f8259b.b(i12));
            if (iB == 0) {
                while (this.f8259b.d(i12)) {
                    i12++;
                }
                return i12;
            }
            i12 += iB;
        }
        return -1;
    }

    private void l(View view) {
        this.f8260c.add(view);
        this.f8258a.b(view);
    }

    private boolean t(View view) {
        if (!this.f8260c.remove(view)) {
            return false;
        }
        this.f8258a.i(view);
        return true;
    }

    void a(View view, int i11, boolean z11) {
        int iC = i11 < 0 ? this.f8258a.c() : h(i11);
        this.f8259b.e(iC, z11);
        if (z11) {
            l(view);
        }
        this.f8258a.f(view, iC);
    }

    void b(View view, boolean z11) {
        a(view, -1, z11);
    }

    void c(View view, int i11, ViewGroup.LayoutParams layoutParams, boolean z11) {
        int iC = i11 < 0 ? this.f8258a.c() : h(i11);
        this.f8259b.e(iC, z11);
        if (z11) {
            l(view);
        }
        this.f8258a.k(view, iC, layoutParams);
    }

    void d(int i11) {
        int iH = h(i11);
        this.f8259b.f(iH);
        this.f8258a.e(iH);
    }

    View e(int i11) {
        int size = this.f8260c.size();
        for (int i12 = 0; i12 < size; i12++) {
            View view = this.f8260c.get(i12);
            RecyclerView.g0 g0VarD = this.f8258a.d(view);
            if (g0VarD.o() == i11 && !g0VarD.v() && !g0VarD.x()) {
                return view;
            }
        }
        return null;
    }

    View f(int i11) {
        return this.f8258a.a(h(i11));
    }

    int g() {
        return this.f8258a.c() - this.f8260c.size();
    }

    View i(int i11) {
        return this.f8258a.a(i11);
    }

    int j() {
        return this.f8258a.c();
    }

    void k(View view) {
        int iH = this.f8258a.h(view);
        if (iH >= 0) {
            this.f8259b.h(iH);
            l(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    int m(View view) {
        int iH = this.f8258a.h(view);
        if (iH == -1 || this.f8259b.d(iH)) {
            return -1;
        }
        return iH - this.f8259b.b(iH);
    }

    boolean n(View view) {
        return this.f8260c.contains(view);
    }

    void o() {
        this.f8259b.g();
        for (int size = this.f8260c.size() - 1; size >= 0; size--) {
            this.f8258a.i(this.f8260c.get(size));
            this.f8260c.remove(size);
        }
        this.f8258a.g();
    }

    void p(View view) {
        int i11 = this.f8261d;
        if (i11 == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        }
        if (i11 == 2) {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
        try {
            this.f8261d = 1;
            this.f8262e = view;
            int iH = this.f8258a.h(view);
            if (iH >= 0) {
                if (this.f8259b.f(iH)) {
                    t(view);
                }
                this.f8258a.j(iH);
            }
            this.f8261d = 0;
            this.f8262e = null;
        } catch (Throwable th2) {
            this.f8261d = 0;
            this.f8262e = null;
            throw th2;
        }
    }

    void q(int i11) {
        int i12 = this.f8261d;
        if (i12 == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        }
        if (i12 == 2) {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
        try {
            int iH = h(i11);
            View viewA = this.f8258a.a(iH);
            if (viewA != null) {
                this.f8261d = 1;
                this.f8262e = viewA;
                if (this.f8259b.f(iH)) {
                    t(viewA);
                }
                this.f8258a.j(iH);
            }
            this.f8261d = 0;
            this.f8262e = null;
        } catch (Throwable th2) {
            this.f8261d = 0;
            this.f8262e = null;
            throw th2;
        }
    }

    boolean r(View view) {
        int i11 = this.f8261d;
        if (i11 == 1) {
            if (this.f8262e == view) {
                return false;
            }
            throw new IllegalStateException("Cannot call removeViewIfHidden within removeView(At) for a different view");
        }
        if (i11 == 2) {
            throw new IllegalStateException("Cannot call removeViewIfHidden within removeViewIfHidden");
        }
        try {
            this.f8261d = 2;
            int iH = this.f8258a.h(view);
            if (iH == -1) {
                t(view);
                return true;
            }
            if (!this.f8259b.d(iH)) {
                return false;
            }
            this.f8259b.f(iH);
            t(view);
            this.f8258a.j(iH);
            return true;
        } finally {
            this.f8261d = 0;
        }
    }

    void s(View view) {
        int iH = this.f8258a.h(view);
        if (iH < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.f8259b.d(iH)) {
            this.f8259b.a(iH);
            t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f8259b.toString() + ", hidden list:" + this.f8260c.size();
    }
}
