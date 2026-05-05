package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: FastScroller.java */
/* JADX INFO: loaded from: classes3.dex */
class j extends RecyclerView.p implements RecyclerView.u {
    private static final int[] D = {R.attr.state_pressed};
    private static final int[] E = new int[0];
    int A;
    private final Runnable B;
    private final RecyclerView.v C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f8345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f8346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final StateListDrawable f8347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Drawable f8348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f8349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f8350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final StateListDrawable f8351g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Drawable f8352h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f8353i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f8354j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f8355k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f8356l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f8357m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f8358n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f8359o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f8360p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private RecyclerView f8363s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final ValueAnimator f8370z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f8361q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f8362r = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f8364t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f8365u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f8366v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f8367w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int[] f8368x = new int[2];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int[] f8369y = new int[2];

    /* JADX INFO: compiled from: FastScroller.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j.this.q(500);
        }
    }

    /* JADX INFO: compiled from: FastScroller.java */
    class b extends RecyclerView.v {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.v
        public void b(RecyclerView recyclerView, int i11, int i12) {
            j.this.B(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    /* JADX INFO: compiled from: FastScroller.java */
    private class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f8373a = false;

        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f8373a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f8373a) {
                this.f8373a = false;
                return;
            }
            if (((Float) j.this.f8370z.getAnimatedValue()).floatValue() == 0.0f) {
                j jVar = j.this;
                jVar.A = 0;
                jVar.y(0);
            } else {
                j jVar2 = j.this;
                jVar2.A = 2;
                jVar2.v();
            }
        }
    }

    /* JADX INFO: compiled from: FastScroller.java */
    private class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            j.this.f8347c.setAlpha(iFloatValue);
            j.this.f8348d.setAlpha(iFloatValue);
            j.this.v();
        }
    }

    j(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i11, int i12, int i13) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f8370z = valueAnimatorOfFloat;
        this.A = 0;
        this.B = new a();
        this.C = new b();
        this.f8347c = stateListDrawable;
        this.f8348d = drawable;
        this.f8351g = stateListDrawable2;
        this.f8352h = drawable2;
        this.f8349e = Math.max(i11, stateListDrawable.getIntrinsicWidth());
        this.f8350f = Math.max(i11, drawable.getIntrinsicWidth());
        this.f8353i = Math.max(i11, stateListDrawable2.getIntrinsicWidth());
        this.f8354j = Math.max(i11, drawable2.getIntrinsicWidth());
        this.f8345a = i12;
        this.f8346b = i13;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new c());
        valueAnimatorOfFloat.addUpdateListener(new d());
        j(recyclerView);
    }

    private void C(float f11) {
        int[] iArrP = p();
        float fMax = Math.max(iArrP[0], Math.min(iArrP[1], f11));
        if (Math.abs(this.f8356l - fMax) < 2.0f) {
            return;
        }
        int iX = x(this.f8357m, fMax, iArrP, this.f8363s.computeVerticalScrollRange(), this.f8363s.computeVerticalScrollOffset(), this.f8362r);
        if (iX != 0) {
            this.f8363s.scrollBy(0, iX);
        }
        this.f8357m = fMax;
    }

    private void k() {
        this.f8363s.removeCallbacks(this.B);
    }

    private void l() {
        this.f8363s.h1(this);
        this.f8363s.i1(this);
        this.f8363s.j1(this.C);
        k();
    }

    private void m(Canvas canvas) {
        int i11 = this.f8362r;
        int i12 = this.f8353i;
        int i13 = this.f8359o;
        int i14 = this.f8358n;
        this.f8351g.setBounds(0, 0, i14, i12);
        this.f8352h.setBounds(0, 0, this.f8361q, this.f8354j);
        canvas.translate(0.0f, i11 - i12);
        this.f8352h.draw(canvas);
        canvas.translate(i13 - (i14 / 2), 0.0f);
        this.f8351g.draw(canvas);
        canvas.translate(-r2, -r0);
    }

    private void n(Canvas canvas) {
        int i11 = this.f8361q;
        int i12 = this.f8349e;
        int i13 = i11 - i12;
        int i14 = this.f8356l;
        int i15 = this.f8355k;
        int i16 = i14 - (i15 / 2);
        this.f8347c.setBounds(0, 0, i12, i15);
        this.f8348d.setBounds(0, 0, this.f8350f, this.f8362r);
        if (!s()) {
            canvas.translate(i13, 0.0f);
            this.f8348d.draw(canvas);
            canvas.translate(0.0f, i16);
            this.f8347c.draw(canvas);
            canvas.translate(-i13, -i16);
            return;
        }
        this.f8348d.draw(canvas);
        canvas.translate(this.f8349e, i16);
        canvas.scale(-1.0f, 1.0f);
        this.f8347c.draw(canvas);
        canvas.scale(-1.0f, 1.0f);
        canvas.translate(-this.f8349e, -i16);
    }

    private int[] o() {
        int[] iArr = this.f8369y;
        int i11 = this.f8346b;
        iArr[0] = i11;
        iArr[1] = this.f8361q - i11;
        return iArr;
    }

    private int[] p() {
        int[] iArr = this.f8368x;
        int i11 = this.f8346b;
        iArr[0] = i11;
        iArr[1] = this.f8362r - i11;
        return iArr;
    }

    private void r(float f11) {
        int[] iArrO = o();
        float fMax = Math.max(iArrO[0], Math.min(iArrO[1], f11));
        if (Math.abs(this.f8359o - fMax) < 2.0f) {
            return;
        }
        int iX = x(this.f8360p, fMax, iArrO, this.f8363s.computeHorizontalScrollRange(), this.f8363s.computeHorizontalScrollOffset(), this.f8361q);
        if (iX != 0) {
            this.f8363s.scrollBy(iX, 0);
        }
        this.f8360p = fMax;
    }

    private boolean s() {
        return this.f8363s.getLayoutDirection() == 1;
    }

    private void w(int i11) {
        k();
        this.f8363s.postDelayed(this.B, i11);
    }

    private int x(float f11, float f12, int[] iArr, int i11, int i12, int i13) {
        int i14 = iArr[1] - iArr[0];
        if (i14 == 0) {
            return 0;
        }
        int i15 = i11 - i13;
        int i16 = (int) (((f12 - f11) / i14) * i15);
        int i17 = i12 + i16;
        if (i17 >= i15 || i17 < 0) {
            return 0;
        }
        return i16;
    }

    private void z() {
        this.f8363s.j(this);
        this.f8363s.l(this);
        this.f8363s.m(this.C);
    }

    public void A() {
        int i11 = this.A;
        if (i11 != 0) {
            if (i11 != 3) {
                return;
            } else {
                this.f8370z.cancel();
            }
        }
        this.A = 1;
        ValueAnimator valueAnimator = this.f8370z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f8370z.setDuration(500L);
        this.f8370z.setStartDelay(0L);
        this.f8370z.start();
    }

    void B(int i11, int i12) {
        int iComputeVerticalScrollRange = this.f8363s.computeVerticalScrollRange();
        int i13 = this.f8362r;
        this.f8364t = iComputeVerticalScrollRange - i13 > 0 && i13 >= this.f8345a;
        int iComputeHorizontalScrollRange = this.f8363s.computeHorizontalScrollRange();
        int i14 = this.f8361q;
        boolean z11 = iComputeHorizontalScrollRange - i14 > 0 && i14 >= this.f8345a;
        this.f8365u = z11;
        boolean z12 = this.f8364t;
        if (!z12 && !z11) {
            if (this.f8366v != 0) {
                y(0);
                return;
            }
            return;
        }
        if (z12) {
            float f11 = i13;
            this.f8356l = (int) ((f11 * (i12 + (f11 / 2.0f))) / iComputeVerticalScrollRange);
            this.f8355k = Math.min(i13, (i13 * i13) / iComputeVerticalScrollRange);
        }
        if (this.f8365u) {
            float f12 = i14;
            this.f8359o = (int) ((f12 * (i11 + (f12 / 2.0f))) / iComputeHorizontalScrollRange);
            this.f8358n = Math.min(i14, (i14 * i14) / iComputeHorizontalScrollRange);
        }
        int i15 = this.f8366v;
        if (i15 == 0 || i15 == 1) {
            y(1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.u
    public void a(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        if (this.f8366v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zU = u(motionEvent.getX(), motionEvent.getY());
            boolean zT = t(motionEvent.getX(), motionEvent.getY());
            if (zU || zT) {
                if (zT) {
                    this.f8367w = 1;
                    this.f8360p = (int) motionEvent.getX();
                } else if (zU) {
                    this.f8367w = 2;
                    this.f8357m = (int) motionEvent.getY();
                }
                y(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f8366v == 2) {
            this.f8357m = 0.0f;
            this.f8360p = 0.0f;
            y(1);
            this.f8367w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f8366v == 2) {
            A();
            if (this.f8367w == 1) {
                r(motionEvent.getX());
            }
            if (this.f8367w == 2) {
                C(motionEvent.getY());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.u
    public boolean b(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        int i11 = this.f8366v;
        if (i11 != 1) {
            return i11 == 2;
        }
        boolean zU = u(motionEvent.getX(), motionEvent.getY());
        boolean zT = t(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0 || (!zU && !zT)) {
            return false;
        }
        if (zT) {
            this.f8367w = 1;
            this.f8360p = (int) motionEvent.getX();
        } else if (zU) {
            this.f8367w = 2;
            this.f8357m = (int) motionEvent.getY();
        }
        y(2);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void i(Canvas canvas, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        if (this.f8361q != this.f8363s.getWidth() || this.f8362r != this.f8363s.getHeight()) {
            this.f8361q = this.f8363s.getWidth();
            this.f8362r = this.f8363s.getHeight();
            y(0);
        } else if (this.A != 0) {
            if (this.f8364t) {
                n(canvas);
            }
            if (this.f8365u) {
                m(canvas);
            }
        }
    }

    public void j(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f8363s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            l();
        }
        this.f8363s = recyclerView;
        if (recyclerView != null) {
            z();
        }
    }

    void q(int i11) {
        int i12 = this.A;
        if (i12 == 1) {
            this.f8370z.cancel();
        } else if (i12 != 2) {
            return;
        }
        this.A = 3;
        ValueAnimator valueAnimator = this.f8370z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f8370z.setDuration(i11);
        this.f8370z.start();
    }

    boolean t(float f11, float f12) {
        if (f12 < this.f8362r - this.f8353i) {
            return false;
        }
        int i11 = this.f8359o;
        int i12 = this.f8358n;
        return f11 >= ((float) (i11 - (i12 / 2))) && f11 <= ((float) (i11 + (i12 / 2)));
    }

    boolean u(float f11, float f12) {
        if (s()) {
            if (f11 > this.f8349e) {
                return false;
            }
        } else if (f11 < this.f8361q - this.f8349e) {
            return false;
        }
        int i11 = this.f8356l;
        int i12 = this.f8355k;
        return f12 >= ((float) (i11 - (i12 / 2))) && f12 <= ((float) (i11 + (i12 / 2)));
    }

    void v() {
        this.f8363s.invalidate();
    }

    void y(int i11) {
        if (i11 == 2 && this.f8366v != 2) {
            this.f8347c.setState(D);
            k();
        }
        if (i11 == 0) {
            v();
        } else {
            A();
        }
        if (this.f8366v == 2 && i11 != 2) {
            this.f8347c.setState(E);
            w(1200);
        } else if (i11 == 1) {
            w(1500);
        }
        this.f8366v = i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.u
    public void c(boolean z11) {
    }
}
