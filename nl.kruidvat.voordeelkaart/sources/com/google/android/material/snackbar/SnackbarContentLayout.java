package com.google.android.material.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import ls.j;
import xr.e;
import xr.g;

/* JADX INFO: loaded from: classes4.dex */
public class SnackbarContentLayout extends LinearLayout implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f18314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Button f18315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TimeInterpolator f18316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f18317d;

    public SnackbarContentLayout(@NonNull Context context) {
        this(context, null);
    }

    private static void d(@NonNull View view, int i11, int i12) {
        if (view.isPaddingRelative()) {
            view.setPaddingRelative(view.getPaddingStart(), i11, view.getPaddingEnd(), i12);
        } else {
            view.setPadding(view.getPaddingLeft(), i11, view.getPaddingRight(), i12);
        }
    }

    private boolean e(int i11, int i12, int i13) {
        boolean z11;
        if (i11 != getOrientation()) {
            setOrientation(i11);
            z11 = true;
        } else {
            z11 = false;
        }
        if (this.f18314a.getPaddingTop() == i12 && this.f18314a.getPaddingBottom() == i13) {
            return z11;
        }
        d(this.f18314a, i12, i13);
        return true;
    }

    @Override // com.google.android.material.snackbar.a
    public void a(int i11, int i12) {
        this.f18314a.setAlpha(0.0f);
        long j11 = i12;
        long j12 = i11;
        this.f18314a.animate().alpha(1.0f).setDuration(j11).setInterpolator(this.f18316c).setStartDelay(j12).start();
        if (this.f18315b.getVisibility() == 0) {
            this.f18315b.setAlpha(0.0f);
            this.f18315b.animate().alpha(1.0f).setDuration(j11).setInterpolator(this.f18316c).setStartDelay(j12).start();
        }
    }

    @Override // com.google.android.material.snackbar.a
    public void b(int i11, int i12) {
        this.f18314a.setAlpha(1.0f);
        long j11 = i12;
        long j12 = i11;
        this.f18314a.animate().alpha(0.0f).setDuration(j11).setInterpolator(this.f18316c).setStartDelay(j12).start();
        if (this.f18315b.getVisibility() == 0) {
            this.f18315b.setAlpha(1.0f);
            this.f18315b.animate().alpha(0.0f).setDuration(j11).setInterpolator(this.f18316c).setStartDelay(j12).start();
        }
    }

    void c(float f11) {
        if (f11 != 1.0f) {
            this.f18315b.setTextColor(gs.a.j(gs.a.d(this, xr.c.f87848k), this.f18315b.getCurrentTextColor(), f11));
        }
    }

    public Button getActionView() {
        return this.f18315b;
    }

    public TextView getMessageView() {
        return this.f18314a;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f18314a = (TextView) findViewById(g.f87941d0);
        this.f18315b = (Button) findViewById(g.f87939c0);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(e.f87888g);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(e.f87886f);
        Layout layout = this.f18314a.getLayout();
        boolean z11 = layout != null && layout.getLineCount() > 1;
        if (!z11 || this.f18317d <= 0 || this.f18315b.getMeasuredWidth() <= this.f18317d) {
            if (!z11) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!e(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!e(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i11, i12);
    }

    public void setMaxInlineActionWidth(int i11) {
        this.f18317d = i11;
    }

    public SnackbarContentLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18316c = j.g(context, xr.c.S, yr.b.f91154b);
    }
}
