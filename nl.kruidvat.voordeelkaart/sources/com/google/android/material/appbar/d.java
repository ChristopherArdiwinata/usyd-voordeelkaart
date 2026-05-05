package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.WindowInsetsCompat;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import java.util.List;

/* JADX INFO: compiled from: HeaderScrollingViewBehavior.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class d extends e<View> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Rect f17085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Rect f17086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17087f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f17088g;

    public d() {
        this.f17085d = new Rect();
        this.f17086e = new Rect();
        this.f17087f = 0;
    }

    private static int R(int i11) {
        if (i11 == 0) {
            return 8388659;
        }
        return i11;
    }

    @Override // com.google.android.material.appbar.e
    protected void J(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i11) {
        View viewL = L(coordinatorLayout.r(view));
        if (viewL == null) {
            super.J(coordinatorLayout, view, i11);
            this.f17087f = 0;
            return;
        }
        CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
        Rect rect = this.f17085d;
        rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, viewL.getBottom() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin, ((coordinatorLayout.getHeight() + viewL.getBottom()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
        WindowInsetsCompat lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null && coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            rect.left += lastWindowInsets.j();
            rect.right -= lastWindowInsets.k();
        }
        Rect rect2 = this.f17086e;
        Gravity.apply(R(fVar.f6264c), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i11);
        int iM = M(viewL);
        view.layout(rect2.left, rect2.top - iM, rect2.right, rect2.bottom - iM);
        this.f17087f = rect2.top - viewL.getBottom();
    }

    abstract View L(List<View> list);

    final int M(View view) {
        if (this.f17088g == 0) {
            return 0;
        }
        float fN = N(view);
        int i11 = this.f17088g;
        return h7.a.b((int) (fN * i11), 0, i11);
    }

    float N(View view) {
        return 1.0f;
    }

    public final int O() {
        return this.f17088g;
    }

    int P(@NonNull View view) {
        return view.getMeasuredHeight();
    }

    final int Q() {
        return this.f17087f;
    }

    public final void S(int i11) {
        this.f17088g = i11;
    }

    protected boolean T() {
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean q(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i11, int i12, int i13, int i14) {
        View viewL;
        WindowInsetsCompat lastWindowInsets;
        int i15 = view.getLayoutParams().height;
        if ((i15 != -1 && i15 != -2) || (viewL = L(coordinatorLayout.r(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i13);
        if (size <= 0) {
            size = coordinatorLayout.getHeight();
        } else if (viewL.getFitsSystemWindows() && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
            size += lastWindowInsets.l() + lastWindowInsets.i();
        }
        int iP = size + P(viewL);
        int measuredHeight = viewL.getMeasuredHeight();
        if (T()) {
            view.setTranslationY(-measuredHeight);
        } else {
            view.setTranslationY(0.0f);
            iP -= measuredHeight;
        }
        coordinatorLayout.J(view, i11, i12, View.MeasureSpec.makeMeasureSpec(iP, i15 == -1 ? WXVideoFileObject.FILE_SIZE_LIMIT : Integer.MIN_VALUE), i14);
        return true;
    }

    public d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17085d = new Rect();
        this.f17086e = new Rect();
        this.f17087f = 0;
    }
}
