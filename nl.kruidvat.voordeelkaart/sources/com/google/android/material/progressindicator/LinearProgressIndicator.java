package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class LinearProgressIndicator extends a<p> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f17956q = xr.k.f88048v;

    public LinearProgressIndicator(@NonNull Context context) {
        this(context, null);
    }

    private void s() {
        m mVar = new m((p) this.f17958a);
        setIndeterminateDrawable(l.w(getContext(), (p) this.f17958a, mVar));
        setProgressDrawable(h.B(getContext(), (p) this.f17958a, mVar));
    }

    public int getIndeterminateAnimationType() {
        return ((p) this.f17958a).f18114o;
    }

    public int getIndicatorDirection() {
        return ((p) this.f17958a).f18115p;
    }

    public int getTrackInnerCornerRadius() {
        return ((p) this.f17958a).f18119t;
    }

    public Integer getTrackStopIndicatorPadding() {
        return ((p) this.f17958a).f18118s;
    }

    public int getTrackStopIndicatorSize() {
        return ((p) this.f17958a).f18117r;
    }

    @Override // com.google.android.material.progressindicator.a, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        S s11 = this.f17958a;
        p pVar = (p) s11;
        boolean z12 = true;
        if (((p) s11).f18115p != 1 && ((getLayoutDirection() != 1 || ((p) this.f17958a).f18115p != 2) && (getLayoutDirection() != 0 || ((p) this.f17958a).f18115p != 3))) {
            z12 = false;
        }
        pVar.f18116q = z12;
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        int paddingLeft = i11 - (getPaddingLeft() + getPaddingRight());
        int paddingTop = i12 - (getPaddingTop() + getPaddingBottom());
        l<p> indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
        h<p> progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public p i(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        return new p(context, attributeSet);
    }

    public void setIndeterminateAnimationType(int i11) {
        if (((p) this.f17958a).f18114o == i11) {
            return;
        }
        if (q() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        S s11 = this.f17958a;
        ((p) s11).f18114o = i11;
        ((p) s11).h();
        if (i11 == 0) {
            getIndeterminateDrawable().A(new n((p) this.f17958a));
        } else {
            getIndeterminateDrawable().A(new o(getContext(), (p) this.f17958a));
        }
        o();
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.a
    public void setIndicatorColor(@NonNull int... iArr) {
        super.setIndicatorColor(iArr);
        ((p) this.f17958a).h();
    }

    public void setIndicatorDirection(int i11) {
        S s11 = this.f17958a;
        ((p) s11).f18115p = i11;
        p pVar = (p) s11;
        boolean z11 = true;
        if (i11 != 1 && ((getLayoutDirection() != 1 || ((p) this.f17958a).f18115p != 2) && (getLayoutDirection() != 0 || i11 != 3))) {
            z11 = false;
        }
        pVar.f18116q = z11;
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.a
    public void setProgressCompat(int i11, boolean z11) {
        S s11 = this.f17958a;
        if (s11 != 0 && ((p) s11).f18114o == 0 && isIndeterminate()) {
            return;
        }
        super.setProgressCompat(i11, z11);
    }

    @Override // com.google.android.material.progressindicator.a
    public void setTrackCornerRadius(int i11) {
        super.setTrackCornerRadius(i11);
        ((p) this.f17958a).h();
        invalidate();
    }

    public void setTrackInnerCornerRadius(int i11) {
        S s11 = this.f17958a;
        if (((p) s11).f18119t != i11) {
            ((p) s11).f18119t = Math.round(Math.min(i11, ((p) s11).f17977a / 2.0f));
            S s12 = this.f17958a;
            ((p) s12).f18121v = false;
            ((p) s12).f18122w = true;
            ((p) s12).h();
            invalidate();
        }
    }

    public void setTrackInnerCornerRadiusFraction(float f11) {
        S s11 = this.f17958a;
        if (((p) s11).f18120u != f11) {
            ((p) s11).f18120u = Math.min(f11, 0.5f);
            S s12 = this.f17958a;
            ((p) s12).f18121v = true;
            ((p) s12).f18122w = true;
            ((p) s12).h();
            invalidate();
        }
    }

    public void setTrackStopIndicatorPadding(Integer num) {
        if (Objects.equals(((p) this.f17958a).f18118s, num)) {
            return;
        }
        ((p) this.f17958a).f18118s = num;
        invalidate();
    }

    public void setTrackStopIndicatorSize(int i11) {
        S s11 = this.f17958a;
        if (((p) s11).f18117r != i11) {
            ((p) s11).f18117r = Math.min(i11, ((p) s11).f17977a);
            ((p) this.f17958a).h();
            invalidate();
        }
    }

    public LinearProgressIndicator(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, xr.c.f87860u);
    }

    public LinearProgressIndicator(@NonNull Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11, f17956q);
        s();
        this.f17968k = true;
    }
}
