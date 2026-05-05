package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f3152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f3153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f3154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f3155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Drawable f3156e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Drawable f3157f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Drawable f3158g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f3159h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f3160i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f3161j;

    private static class a {
        public static void a(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(Context context) {
        this(context, null);
    }

    private int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    private boolean b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f3156e;
        if (drawable != null && drawable.isStateful()) {
            this.f3156e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f3157f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f3157f.setState(getDrawableState());
        }
        Drawable drawable3 = this.f3158g;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f3158g.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f3153b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f3156e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f3157f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f3158g;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f3154c = findViewById(h0.f.f33180a);
        this.f3155d = findViewById(h0.f.f33185f);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f3152a || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0049 A[PHI: r1
      0x0049: PHI (r1v8 boolean) = (r1v1 boolean), (r1v1 boolean), (r1v0 boolean) binds: [B:31:0x00a6, B:33:0x00aa, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLayout(boolean r6, int r7, int r8, int r9, int r10) {
        /*
            r5 = this;
            super.onLayout(r6, r7, r8, r9, r10)
            r6 = r5
            android.view.View r8 = r6.f3153b
            r10 = 8
            r0 = 1
            r1 = 0
            if (r8 == 0) goto L14
            int r2 = r8.getVisibility()
            if (r2 == r10) goto L14
            r2 = r0
            goto L15
        L14:
            r2 = r1
        L15:
            if (r8 == 0) goto L34
            int r3 = r8.getVisibility()
            if (r3 == r10) goto L34
            int r10 = r5.getMeasuredHeight()
            android.view.ViewGroup$LayoutParams r3 = r8.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r3 = (android.widget.FrameLayout.LayoutParams) r3
            int r4 = r8.getMeasuredHeight()
            int r4 = r10 - r4
            int r3 = r3.bottomMargin
            int r4 = r4 - r3
            int r10 = r10 - r3
            r8.layout(r7, r4, r9, r10)
        L34:
            boolean r7 = r6.f3159h
            if (r7 == 0) goto L4c
            android.graphics.drawable.Drawable r7 = r6.f3158g
            if (r7 == 0) goto L49
            int r8 = r5.getMeasuredWidth()
            int r9 = r5.getMeasuredHeight()
            r7.setBounds(r1, r1, r8, r9)
            goto Lbf
        L49:
            r0 = r1
            goto Lbf
        L4c:
            android.graphics.drawable.Drawable r7 = r6.f3156e
            if (r7 == 0) goto La4
            android.view.View r7 = r6.f3154c
            int r7 = r7.getVisibility()
            if (r7 != 0) goto L76
            android.graphics.drawable.Drawable r7 = r6.f3156e
            android.view.View r9 = r6.f3154c
            int r9 = r9.getLeft()
            android.view.View r10 = r6.f3154c
            int r10 = r10.getTop()
            android.view.View r1 = r6.f3154c
            int r1 = r1.getRight()
            android.view.View r3 = r6.f3154c
            int r3 = r3.getBottom()
            r7.setBounds(r9, r10, r1, r3)
            goto La3
        L76:
            android.view.View r7 = r6.f3155d
            if (r7 == 0) goto L9e
            int r7 = r7.getVisibility()
            if (r7 != 0) goto L9e
            android.graphics.drawable.Drawable r7 = r6.f3156e
            android.view.View r9 = r6.f3155d
            int r9 = r9.getLeft()
            android.view.View r10 = r6.f3155d
            int r10 = r10.getTop()
            android.view.View r1 = r6.f3155d
            int r1 = r1.getRight()
            android.view.View r3 = r6.f3155d
            int r3 = r3.getBottom()
            r7.setBounds(r9, r10, r1, r3)
            goto La3
        L9e:
            android.graphics.drawable.Drawable r7 = r6.f3156e
            r7.setBounds(r1, r1, r1, r1)
        La3:
            r1 = r0
        La4:
            r6.f3160i = r2
            if (r2 == 0) goto L49
            android.graphics.drawable.Drawable r7 = r6.f3157f
            if (r7 == 0) goto L49
            int r9 = r8.getLeft()
            int r10 = r8.getTop()
            int r1 = r8.getRight()
            int r8 = r8.getBottom()
            r7.setBounds(r9, r10, r1, r8)
        Lbf:
            if (r0 == 0) goto Lc4
            r5.invalidate()
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        int i13;
        if (this.f3154c == null && View.MeasureSpec.getMode(i12) == Integer.MIN_VALUE && (i13 = this.f3161j) >= 0) {
            i12 = View.MeasureSpec.makeMeasureSpec(Math.min(i13, View.MeasureSpec.getSize(i12)), Integer.MIN_VALUE);
        }
        super.onMeasure(i11, i12);
        if (this.f3154c == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i12);
        View view = this.f3153b;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min((!b(this.f3154c) ? a(this.f3154c) : !b(this.f3155d) ? a(this.f3155d) : 0) + a(this.f3153b), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i12) : Integer.MAX_VALUE));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f3156e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f3156e);
        }
        this.f3156e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f3154c;
            if (view != null) {
                this.f3156e.setBounds(view.getLeft(), this.f3154c.getTop(), this.f3154c.getRight(), this.f3154c.getBottom());
            }
        }
        boolean z11 = false;
        if (!this.f3159h ? !(this.f3156e != null || this.f3157f != null) : this.f3158g == null) {
            z11 = true;
        }
        setWillNotDraw(z11);
        invalidate();
        a.a(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f3158g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f3158g);
        }
        this.f3158g = drawable;
        boolean z11 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f3159h && (drawable2 = this.f3158g) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f3159h ? !(this.f3156e != null || this.f3157f != null) : this.f3158g == null) {
            z11 = true;
        }
        setWillNotDraw(z11);
        invalidate();
        a.a(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f3157f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f3157f);
        }
        this.f3157f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f3160i && (drawable2 = this.f3157f) != null) {
                drawable2.setBounds(this.f3153b.getLeft(), this.f3153b.getTop(), this.f3153b.getRight(), this.f3153b.getBottom());
            }
        }
        boolean z11 = false;
        if (!this.f3159h ? !(this.f3156e != null || this.f3157f != null) : this.f3158g == null) {
            z11 = true;
        }
        setWillNotDraw(z11);
        invalidate();
        a.a(this);
    }

    public void setTabContainer(l0 l0Var) {
        View view = this.f3153b;
        if (view != null) {
            removeView(view);
        }
        this.f3153b = l0Var;
        if (l0Var != null) {
            addView(l0Var);
            ViewGroup.LayoutParams layoutParams = l0Var.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            l0Var.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z11) {
        this.f3152a = z11;
        setDescendantFocusability(z11 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i11) {
        super.setVisibility(i11);
        boolean z11 = i11 == 0;
        Drawable drawable = this.f3156e;
        if (drawable != null) {
            drawable.setVisible(z11, false);
        }
        Drawable drawable2 = this.f3157f;
        if (drawable2 != null) {
            drawable2.setVisible(z11, false);
        }
        Drawable drawable3 = this.f3158g;
        if (drawable3 != null) {
            drawable3.setVisible(z11, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(@NonNull Drawable drawable) {
        if (drawable == this.f3156e && !this.f3159h) {
            return true;
        }
        if (drawable == this.f3157f && this.f3160i) {
            return true;
        }
        return (drawable == this.f3158g && this.f3159h) || super.verifyDrawable(drawable);
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new b(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h0.j.f33247a);
        this.f3156e = typedArrayObtainStyledAttributes.getDrawable(h0.j.f33253b);
        this.f3157f = typedArrayObtainStyledAttributes.getDrawable(h0.j.f33265d);
        this.f3161j = typedArrayObtainStyledAttributes.getDimensionPixelSize(h0.j.f33298j, -1);
        boolean z11 = true;
        if (getId() == h0.f.H) {
            this.f3159h = true;
            this.f3158g = typedArrayObtainStyledAttributes.getDrawable(h0.j.f33259c);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f3159h ? this.f3156e != null || this.f3157f != null : this.f3158g != null) {
            z11 = false;
        }
        setWillNotDraw(z11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i11) {
        if (i11 != 0) {
            return super.startActionModeForChild(view, callback, i11);
        }
        return null;
    }
}
