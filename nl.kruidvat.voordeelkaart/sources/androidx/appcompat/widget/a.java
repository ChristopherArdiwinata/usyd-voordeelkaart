package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;

/* JADX INFO: compiled from: AbsActionBarView.java */
/* JADX INFO: loaded from: classes.dex */
abstract class a extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final C0031a f3436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f3437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected ActionMenuView f3438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected c f3439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f3440e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected ViewPropertyAnimatorCompat f3441f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3442g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3443h;

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbsActionBarView.java */
    protected class C0031a implements androidx.core.view.w0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f3444a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f3445b;

        protected C0031a() {
        }

        @Override // androidx.core.view.w0
        public void a(View view) {
            this.f3444a = true;
        }

        @Override // androidx.core.view.w0
        public void b(View view) {
            if (this.f3444a) {
                return;
            }
            a aVar = a.this;
            aVar.f3441f = null;
            a.super.setVisibility(this.f3445b);
        }

        @Override // androidx.core.view.w0
        public void c(View view) {
            a.super.setVisibility(0);
            this.f3444a = false;
        }

        public C0031a d(ViewPropertyAnimatorCompat viewPropertyAnimatorCompat, int i11) {
            a.this.f3441f = viewPropertyAnimatorCompat;
            this.f3445b = i11;
            return this;
        }
    }

    a(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    protected static int d(int i11, int i12, boolean z11) {
        return z11 ? i11 - i12 : i11 + i12;
    }

    protected int c(View view, int i11, int i12, int i13) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i11, Integer.MIN_VALUE), i12);
        return Math.max(0, (i11 - view.getMeasuredWidth()) - i13);
    }

    protected int e(View view, int i11, int i12, int i13, boolean z11) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i14 = i12 + ((i13 - measuredHeight) / 2);
        if (z11) {
            view.layout(i11 - measuredWidth, i14, i11, measuredHeight + i14);
        } else {
            view.layout(i11, i14, i11 + measuredWidth, measuredHeight + i14);
        }
        return z11 ? -measuredWidth : measuredWidth;
    }

    public ViewPropertyAnimatorCompat f(int i11, long j11) {
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = this.f3441f;
        if (viewPropertyAnimatorCompat != null) {
            viewPropertyAnimatorCompat.c();
        }
        if (i11 != 0) {
            ViewPropertyAnimatorCompat viewPropertyAnimatorCompatB = ViewCompat.f(this).b(0.0f);
            viewPropertyAnimatorCompatB.e(j11);
            viewPropertyAnimatorCompatB.g(this.f3436a.d(viewPropertyAnimatorCompatB, i11));
            return viewPropertyAnimatorCompatB;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatB2 = ViewCompat.f(this).b(1.0f);
        viewPropertyAnimatorCompatB2.e(j11);
        viewPropertyAnimatorCompatB2.g(this.f3436a.d(viewPropertyAnimatorCompatB2, i11));
        return viewPropertyAnimatorCompatB2;
    }

    public int getAnimatedVisibility() {
        return this.f3441f != null ? this.f3436a.f3445b : getVisibility();
    }

    public int getContentHeight() {
        return this.f3440e;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, h0.j.f33247a, h0.a.f33106c, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(h0.j.f33298j, 0));
        typedArrayObtainStyledAttributes.recycle();
        c cVar = this.f3439d;
        if (cVar != null) {
            cVar.F(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f3443h = false;
        }
        if (!this.f3443h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f3443h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f3443h = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f3442g = false;
        }
        if (!this.f3442g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f3442g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f3442g = false;
        }
        return true;
    }

    public void setContentHeight(int i11) {
        this.f3440e = i11;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i11) {
        if (i11 != getVisibility()) {
            ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = this.f3441f;
            if (viewPropertyAnimatorCompat != null) {
                viewPropertyAnimatorCompat.c();
            }
            super.setVisibility(i11);
        }
    }

    a(@NonNull Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f3436a = new C0031a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(h0.a.f33104a, typedValue, true) || typedValue.resourceId == 0) {
            this.f3437b = context;
        } else {
            this.f3437b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }
}
