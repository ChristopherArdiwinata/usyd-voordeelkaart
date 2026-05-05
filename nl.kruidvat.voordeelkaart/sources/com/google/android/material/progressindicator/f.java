package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: CircularProgressIndicator.java */
/* JADX INFO: loaded from: classes4.dex */
public class f extends a<g> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f18033q = xr.k.f88044r;

    public f(@NonNull Context context) {
        this(context, null);
    }

    private void s() {
        c cVar = new c((g) this.f17958a);
        setIndeterminateDrawable(l.v(getContext(), (g) this.f17958a, cVar));
        setProgressDrawable(h.A(getContext(), (g) this.f17958a, cVar));
    }

    public int getIndeterminateAnimationType() {
        return ((g) this.f17958a).f18034o;
    }

    public int getIndicatorDirection() {
        return ((g) this.f17958a).f18037r;
    }

    public int getIndicatorInset() {
        return ((g) this.f17958a).f18036q;
    }

    public int getIndicatorSize() {
        return ((g) this.f17958a).f18035p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public g i(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        return new g(context, attributeSet);
    }

    public void setIndeterminateAnimationType(int i11) {
        if (((g) this.f17958a).f18034o == i11) {
            return;
        }
        if (q() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        S s11 = this.f17958a;
        ((g) s11).f18034o = i11;
        ((g) s11).h();
        getIndeterminateDrawable().A(i11 == 1 ? new e(getContext(), (g) this.f17958a) : new d((g) this.f17958a));
        o();
        invalidate();
    }

    public void setIndicatorDirection(int i11) {
        ((g) this.f17958a).f18037r = i11;
        invalidate();
    }

    public void setIndicatorInset(int i11) {
        S s11 = this.f17958a;
        if (((g) s11).f18036q != i11) {
            ((g) s11).f18036q = i11;
            invalidate();
        }
    }

    public void setIndicatorSize(int i11) {
        int iMax = Math.max(i11, getTrackThickness() * 2);
        S s11 = this.f17958a;
        if (((g) s11).f18035p != iMax) {
            ((g) s11).f18035p = iMax;
            ((g) s11).h();
            requestLayout();
            invalidate();
        }
    }

    @Override // com.google.android.material.progressindicator.a
    public void setTrackThickness(int i11) {
        super.setTrackThickness(i11);
        ((g) this.f17958a).h();
    }

    public f(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, xr.c.f87840g);
    }

    public f(@NonNull Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11, f18033q);
        s();
        this.f17968k = true;
    }
}
