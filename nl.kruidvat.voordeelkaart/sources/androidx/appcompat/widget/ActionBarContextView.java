package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.view.ActionMode;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends androidx.appcompat.widget.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CharSequence f3162i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CharSequence f3163j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f3164k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View f3165l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f3166m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private LinearLayout f3167n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f3168o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f3169p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f3170q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f3171r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f3172x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f3173y;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ActionMode f3174a;

        a(ActionMode actionMode) {
            this.f3174a = actionMode;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f3174a.c();
        }
    }

    public ActionBarContextView(@NonNull Context context) {
        this(context, null);
    }

    private void i() {
        if (this.f3167n == null) {
            LayoutInflater.from(getContext()).inflate(h0.g.f33206a, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f3167n = linearLayout;
            this.f3168o = (TextView) linearLayout.findViewById(h0.f.f33184e);
            this.f3169p = (TextView) this.f3167n.findViewById(h0.f.f33183d);
            if (this.f3170q != 0) {
                this.f3168o.setTextAppearance(getContext(), this.f3170q);
            }
            if (this.f3171r != 0) {
                this.f3169p.setTextAppearance(getContext(), this.f3171r);
            }
        }
        this.f3168o.setText(this.f3162i);
        this.f3169p.setText(this.f3163j);
        boolean zIsEmpty = TextUtils.isEmpty(this.f3162i);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f3163j);
        this.f3169p.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f3167n.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f3167n.getParent() == null) {
            addView(this.f3167n);
        }
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ ViewPropertyAnimatorCompat f(int i11, long j11) {
        return super.f(i11, j11);
    }

    public void g() {
        if (this.f3164k == null) {
            k();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f3163j;
    }

    public CharSequence getTitle() {
        return this.f3162i;
    }

    public void h(ActionMode actionMode) {
        View view = this.f3164k;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f3173y, (ViewGroup) this, false);
            this.f3164k = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f3164k);
        }
        View viewFindViewById = this.f3164k.findViewById(h0.f.f33188i);
        this.f3165l = viewFindViewById;
        viewFindViewById.setOnClickListener(new a(actionMode));
        androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) actionMode.e();
        c cVar = this.f3439d;
        if (cVar != null) {
            cVar.y();
        }
        c cVar2 = new c(getContext());
        this.f3439d = cVar2;
        cVar2.J(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        eVar.c(this.f3439d, this.f3437b);
        ActionMenuView actionMenuView = (ActionMenuView) this.f3439d.o(this);
        this.f3438c = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f3438c, layoutParams);
    }

    public boolean j() {
        return this.f3172x;
    }

    public void k() {
        removeAllViews();
        this.f3166m = null;
        this.f3438c = null;
        this.f3439d = null;
        View view = this.f3165l;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    public boolean l() {
        c cVar = this.f3439d;
        if (cVar != null) {
            return cVar.K();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c cVar = this.f3439d;
        if (cVar != null) {
            cVar.B();
            this.f3439d.C();
        }
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        boolean zB = d1.b(this);
        int paddingRight = zB ? (i13 - i11) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i14 - i12) - getPaddingTop()) - getPaddingBottom();
        View view = this.f3164k;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f3164k.getLayoutParams();
            int i15 = zB ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i16 = zB ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int iD = androidx.appcompat.widget.a.d(paddingRight, i15, zB);
            paddingRight = androidx.appcompat.widget.a.d(iD + e(this.f3164k, iD, paddingTop, paddingTop2, zB), i16, zB);
        }
        int iE = paddingRight;
        LinearLayout linearLayout = this.f3167n;
        if (linearLayout != null && this.f3166m == null && linearLayout.getVisibility() != 8) {
            iE += e(this.f3167n, iE, paddingTop, paddingTop2, zB);
        }
        View view2 = this.f3166m;
        if (view2 != null) {
            e(view2, iE, paddingTop, paddingTop2, zB);
        }
        int paddingLeft = zB ? getPaddingLeft() : (i13 - i11) - getPaddingRight();
        ActionMenuView actionMenuView = this.f3438c;
        if (actionMenuView != null) {
            e(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zB);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int i13 = WXVideoFileObject.FILE_SIZE_LIMIT;
        if (mode != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i12) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i11);
        int size2 = this.f3440e;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i12);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingTop;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f3164k;
        if (view != null) {
            int iC = c(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f3164k.getLayoutParams();
            paddingLeft = iC - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f3438c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = c(this.f3438c, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f3167n;
        if (linearLayout != null && this.f3166m == null) {
            if (this.f3172x) {
                this.f3167n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f3167n.getMeasuredWidth();
                boolean z11 = measuredWidth <= paddingLeft;
                if (z11) {
                    paddingLeft -= measuredWidth;
                }
                this.f3167n.setVisibility(z11 ? 0 : 8);
            } else {
                paddingLeft = c(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.f3166m;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i14 = layoutParams.width;
            int i15 = i14 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i14 >= 0) {
                paddingLeft = Math.min(i14, paddingLeft);
            }
            int i16 = layoutParams.height;
            if (i16 == -2) {
                i13 = Integer.MIN_VALUE;
            }
            if (i16 >= 0) {
                iMin = Math.min(i16, iMin);
            }
            this.f3166m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i15), View.MeasureSpec.makeMeasureSpec(iMin, i13));
        }
        if (this.f3440e > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i17 = 0;
        for (int i18 = 0; i18 < childCount; i18++) {
            int measuredHeight = getChildAt(i18).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i17) {
                i17 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i17);
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.a
    public void setContentHeight(int i11) {
        this.f3440e = i11;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f3166m;
        if (view2 != null) {
            removeView(view2);
        }
        this.f3166m = view;
        if (view != null && (linearLayout = this.f3167n) != null) {
            removeView(linearLayout);
            this.f3167n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f3163j = charSequence;
        i();
    }

    public void setTitle(CharSequence charSequence) {
        this.f3162i = charSequence;
        i();
        ViewCompat.l0(this, charSequence);
    }

    public void setTitleOptional(boolean z11) {
        if (z11 != this.f3172x) {
            requestLayout();
        }
        this.f3172x = z11;
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i11) {
        super.setVisibility(i11);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, h0.a.f33114k);
    }

    public ActionBarContextView(@NonNull Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        s0 s0VarV = s0.v(context, attributeSet, h0.j.f33373y, i11, 0);
        setBackground(s0VarV.g(h0.j.f33378z));
        this.f3170q = s0VarV.n(h0.j.D, 0);
        this.f3171r = s0VarV.n(h0.j.C, 0);
        this.f3440e = s0VarV.m(h0.j.B, 0);
        this.f3173y = s0VarV.n(h0.j.A, h0.g.f33209d);
        s0VarV.x();
    }
}
