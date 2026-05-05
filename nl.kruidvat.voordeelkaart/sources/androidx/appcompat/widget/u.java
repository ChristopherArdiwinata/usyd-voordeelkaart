package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.core.view.ViewCompat;

/* JADX INFO: compiled from: AppCompatSeekBarHelper.java */
/* JADX INFO: loaded from: classes.dex */
class u extends p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SeekBar f3707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f3708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ColorStateList f3709f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PorterDuff.Mode f3710g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3711h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3712i;

    u(SeekBar seekBar) {
        super(seekBar);
        this.f3709f = null;
        this.f3710g = null;
        this.f3711h = false;
        this.f3712i = false;
        this.f3707d = seekBar;
    }

    private void f() {
        Drawable drawable = this.f3708e;
        if (drawable != null) {
            if (this.f3711h || this.f3712i) {
                Drawable drawableR = f7.a.r(drawable.mutate());
                this.f3708e = drawableR;
                if (this.f3711h) {
                    f7.a.o(drawableR, this.f3709f);
                }
                if (this.f3712i) {
                    f7.a.p(this.f3708e, this.f3710g);
                }
                if (this.f3708e.isStateful()) {
                    this.f3708e.setState(this.f3707d.getDrawableState());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.p
    void c(AttributeSet attributeSet, int i11) {
        super.c(attributeSet, i11);
        Context context = this.f3707d.getContext();
        int[] iArr = h0.j.T;
        s0 s0VarV = s0.v(context, attributeSet, iArr, i11, 0);
        SeekBar seekBar = this.f3707d;
        ViewCompat.h0(seekBar, seekBar.getContext(), iArr, attributeSet, s0VarV.r(), i11, 0);
        Drawable drawableH = s0VarV.h(h0.j.U);
        if (drawableH != null) {
            this.f3707d.setThumb(drawableH);
        }
        j(s0VarV.g(h0.j.V));
        int i12 = h0.j.X;
        if (s0VarV.s(i12)) {
            this.f3710g = b0.e(s0VarV.k(i12, -1), this.f3710g);
            this.f3712i = true;
        }
        int i13 = h0.j.W;
        if (s0VarV.s(i13)) {
            this.f3709f = s0VarV.c(i13);
            this.f3711h = true;
        }
        s0VarV.x();
        f();
    }

    void g(Canvas canvas) {
        if (this.f3708e != null) {
            int max = this.f3707d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f3708e.getIntrinsicWidth();
                int intrinsicHeight = this.f3708e.getIntrinsicHeight();
                int i11 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i12 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f3708e.setBounds(-i11, -i12, i11, i12);
                float width = ((this.f3707d.getWidth() - this.f3707d.getPaddingLeft()) - this.f3707d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f3707d.getPaddingLeft(), this.f3707d.getHeight() / 2);
                for (int i13 = 0; i13 <= max; i13++) {
                    this.f3708e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    void h() {
        Drawable drawable = this.f3708e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f3707d.getDrawableState())) {
            this.f3707d.invalidateDrawable(drawable);
        }
    }

    void i() {
        Drawable drawable = this.f3708e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void j(Drawable drawable) {
        Drawable drawable2 = this.f3708e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f3708e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f3707d);
            f7.a.m(drawable, this.f3707d.getLayoutDirection());
            if (drawable.isStateful()) {
                drawable.setState(this.f3707d.getDrawableState());
            }
            f();
        }
        this.f3707d.invalidate();
    }
}
