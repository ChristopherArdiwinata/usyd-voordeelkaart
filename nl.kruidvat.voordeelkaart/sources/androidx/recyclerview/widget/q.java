package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: OrientationHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final RecyclerView.q f8412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Rect f8414c;

    /* JADX INFO: compiled from: OrientationHelper.java */
    class a extends q {
        a(RecyclerView.q qVar) {
            super(qVar, null);
        }

        @Override // androidx.recyclerview.widget.q
        public int d(View view) {
            return this.f8412a.i0(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.r) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.q
        public int e(View view) {
            RecyclerView.r rVar = (RecyclerView.r) view.getLayoutParams();
            return this.f8412a.h0(view) + ((ViewGroup.MarginLayoutParams) rVar).leftMargin + ((ViewGroup.MarginLayoutParams) rVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.q
        public int f(View view) {
            RecyclerView.r rVar = (RecyclerView.r) view.getLayoutParams();
            return this.f8412a.g0(view) + ((ViewGroup.MarginLayoutParams) rVar).topMargin + ((ViewGroup.MarginLayoutParams) rVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.q
        public int g(View view) {
            return this.f8412a.f0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.r) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.q
        public int h() {
            return this.f8412a.y0();
        }

        @Override // androidx.recyclerview.widget.q
        public int i() {
            return this.f8412a.y0() - this.f8412a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.q
        public int j() {
            return this.f8412a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.q
        public int k() {
            return this.f8412a.z0();
        }

        @Override // androidx.recyclerview.widget.q
        public int l() {
            return this.f8412a.m0();
        }

        @Override // androidx.recyclerview.widget.q
        public int m() {
            return this.f8412a.getPaddingLeft();
        }

        @Override // androidx.recyclerview.widget.q
        public int n() {
            return (this.f8412a.y0() - this.f8412a.getPaddingLeft()) - this.f8412a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.q
        public int p(View view) {
            this.f8412a.x0(view, true, this.f8414c);
            return this.f8414c.right;
        }

        @Override // androidx.recyclerview.widget.q
        public int q(View view) {
            this.f8412a.x0(view, true, this.f8414c);
            return this.f8414c.left;
        }

        @Override // androidx.recyclerview.widget.q
        public void r(int i11) {
            this.f8412a.O0(i11);
        }
    }

    /* JADX INFO: compiled from: OrientationHelper.java */
    class b extends q {
        b(RecyclerView.q qVar) {
            super(qVar, null);
        }

        @Override // androidx.recyclerview.widget.q
        public int d(View view) {
            return this.f8412a.d0(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.r) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.q
        public int e(View view) {
            RecyclerView.r rVar = (RecyclerView.r) view.getLayoutParams();
            return this.f8412a.g0(view) + ((ViewGroup.MarginLayoutParams) rVar).topMargin + ((ViewGroup.MarginLayoutParams) rVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.q
        public int f(View view) {
            RecyclerView.r rVar = (RecyclerView.r) view.getLayoutParams();
            return this.f8412a.h0(view) + ((ViewGroup.MarginLayoutParams) rVar).leftMargin + ((ViewGroup.MarginLayoutParams) rVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.q
        public int g(View view) {
            return this.f8412a.j0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.r) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.q
        public int h() {
            return this.f8412a.l0();
        }

        @Override // androidx.recyclerview.widget.q
        public int i() {
            return this.f8412a.l0() - this.f8412a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.q
        public int j() {
            return this.f8412a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.q
        public int k() {
            return this.f8412a.m0();
        }

        @Override // androidx.recyclerview.widget.q
        public int l() {
            return this.f8412a.z0();
        }

        @Override // androidx.recyclerview.widget.q
        public int m() {
            return this.f8412a.getPaddingTop();
        }

        @Override // androidx.recyclerview.widget.q
        public int n() {
            return (this.f8412a.l0() - this.f8412a.getPaddingTop()) - this.f8412a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.q
        public int p(View view) {
            this.f8412a.x0(view, true, this.f8414c);
            return this.f8414c.bottom;
        }

        @Override // androidx.recyclerview.widget.q
        public int q(View view) {
            this.f8412a.x0(view, true, this.f8414c);
            return this.f8414c.top;
        }

        @Override // androidx.recyclerview.widget.q
        public void r(int i11) {
            this.f8412a.P0(i11);
        }
    }

    /* synthetic */ q(RecyclerView.q qVar, a aVar) {
        this(qVar);
    }

    public static q a(RecyclerView.q qVar) {
        return new a(qVar);
    }

    public static q b(RecyclerView.q qVar, int i11) {
        if (i11 == 0) {
            return a(qVar);
        }
        if (i11 == 1) {
            return c(qVar);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public static q c(RecyclerView.q qVar) {
        return new b(qVar);
    }

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f(View view);

    public abstract int g(View view);

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public int o() {
        if (Integer.MIN_VALUE == this.f8413b) {
            return 0;
        }
        return n() - this.f8413b;
    }

    public abstract int p(View view);

    public abstract int q(View view);

    public abstract void r(int i11);

    public void s() {
        this.f8413b = n();
    }

    private q(RecyclerView.q qVar) {
        this.f8413b = Integer.MIN_VALUE;
        this.f8414c = new Rect();
        this.f8412a = qVar;
    }
}
