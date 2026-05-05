package androidx.appcompat.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;

/* JADX INFO: compiled from: ScrollingTabContainerView.java */
/* JADX INFO: loaded from: classes.dex */
public class l0 extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Interpolator f3625l = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Runnable f3626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f3627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    LinearLayoutCompat f3628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Spinner f3629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f3631f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f3632g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f3633h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f3634i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected ViewPropertyAnimator f3635j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final e f3636k;

    /* JADX INFO: compiled from: ScrollingTabContainerView.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f3637a;

        a(View view) {
            this.f3637a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.this.smoothScrollTo(this.f3637a.getLeft() - ((l0.this.getWidth() - this.f3637a.getWidth()) / 2), 0);
            l0.this.f3626a = null;
        }
    }

    /* JADX INFO: compiled from: ScrollingTabContainerView.java */
    private class b extends BaseAdapter {
        b() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return l0.this.f3628c.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i11) {
            return ((d) l0.this.f3628c.getChildAt(i11)).b();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i11) {
            return i11;
        }

        @Override // android.widget.Adapter
        public View getView(int i11, View view, ViewGroup viewGroup) {
            if (view == null) {
                return l0.this.d((ActionBar.c) getItem(i11), true);
            }
            ((d) view).a((ActionBar.c) getItem(i11));
            return view;
        }
    }

    /* JADX INFO: compiled from: ScrollingTabContainerView.java */
    private class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((d) view).b().e();
            int childCount = l0.this.f3628c.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = l0.this.f3628c.getChildAt(i11);
                childAt.setSelected(childAt == view);
            }
        }
    }

    /* JADX INFO: compiled from: ScrollingTabContainerView.java */
    private class d extends LinearLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f3641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ActionBar.c f3642b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private TextView f3643c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ImageView f3644d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private View f3645e;

        /* JADX WARN: Illegal instructions before constructor call */
        public d(Context context, ActionBar.c cVar, boolean z11) {
            int i11 = h0.a.f33108e;
            super(context, null, i11);
            int[] iArr = {R.attr.background};
            this.f3641a = iArr;
            this.f3642b = cVar;
            s0 s0VarV = s0.v(context, null, iArr, i11, 0);
            if (s0VarV.s(0)) {
                setBackgroundDrawable(s0VarV.g(0));
            }
            s0VarV.x();
            if (z11) {
                setGravity(8388627);
            }
            c();
        }

        public void a(ActionBar.c cVar) {
            this.f3642b = cVar;
            c();
        }

        public ActionBar.c b() {
            return this.f3642b;
        }

        public void c() {
            ActionBar.c cVar = this.f3642b;
            View viewB = cVar.b();
            if (viewB != null) {
                ViewParent parent = viewB.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(viewB);
                    }
                    addView(viewB);
                }
                this.f3645e = viewB;
                TextView textView = this.f3643c;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f3644d;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f3644d.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.f3645e;
            if (view != null) {
                removeView(view);
                this.f3645e = null;
            }
            Drawable drawableC = cVar.c();
            CharSequence charSequenceD = cVar.d();
            if (drawableC != null) {
                if (this.f3644d == null) {
                    AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    appCompatImageView.setLayoutParams(layoutParams);
                    addView(appCompatImageView, 0);
                    this.f3644d = appCompatImageView;
                }
                this.f3644d.setImageDrawable(drawableC);
                this.f3644d.setVisibility(0);
            } else {
                ImageView imageView2 = this.f3644d;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f3644d.setImageDrawable(null);
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(charSequenceD);
            if (zIsEmpty) {
                TextView textView2 = this.f3643c;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.f3643c.setText((CharSequence) null);
                }
            } else {
                if (this.f3643c == null) {
                    AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null, h0.a.f33109f);
                    appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    appCompatTextView.setLayoutParams(layoutParams2);
                    addView(appCompatTextView);
                    this.f3643c = appCompatTextView;
                }
                this.f3643c.setText(charSequenceD);
                this.f3643c.setVisibility(0);
            }
            ImageView imageView3 = this.f3644d;
            if (imageView3 != null) {
                imageView3.setContentDescription(cVar.a());
            }
            x0.a(this, zIsEmpty ? cVar.a() : null);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i11, int i12) {
            super.onMeasure(i11, i12);
            if (l0.this.f3631f > 0) {
                int measuredWidth = getMeasuredWidth();
                int i13 = l0.this.f3631f;
                if (measuredWidth > i13) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i13, WXVideoFileObject.FILE_SIZE_LIMIT), i12);
                }
            }
        }

        @Override // android.view.View
        public void setSelected(boolean z11) {
            boolean z12 = isSelected() != z11;
            super.setSelected(z11);
            if (z12 && z11) {
                sendAccessibilityEvent(4);
            }
        }
    }

    /* JADX INFO: compiled from: ScrollingTabContainerView.java */
    protected class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f3647a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f3648b;

        protected e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f3647a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f3647a) {
                return;
            }
            l0 l0Var = l0.this;
            l0Var.f3635j = null;
            l0Var.setVisibility(this.f3648b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            l0.this.setVisibility(0);
            this.f3647a = false;
        }
    }

    public l0(@NonNull Context context) {
        super(context);
        this.f3636k = new e();
        setHorizontalScrollBarEnabled(false);
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(context);
        setContentHeight(aVarB.f());
        this.f3632g = aVarB.e();
        LinearLayoutCompat linearLayoutCompatC = c();
        this.f3628c = linearLayoutCompatC;
        addView(linearLayoutCompatC, new ViewGroup.LayoutParams(-2, -1));
    }

    private Spinner b() {
        AppCompatSpinner appCompatSpinner = new AppCompatSpinner(getContext(), null, h0.a.f33112i);
        appCompatSpinner.setLayoutParams(new LinearLayoutCompat.a(-2, -1));
        appCompatSpinner.setOnItemSelectedListener(this);
        return appCompatSpinner;
    }

    private LinearLayoutCompat c() {
        LinearLayoutCompat linearLayoutCompat = new LinearLayoutCompat(getContext(), null, h0.a.f33107d);
        linearLayoutCompat.setMeasureWithLargestChildEnabled(true);
        linearLayoutCompat.setGravity(17);
        linearLayoutCompat.setLayoutParams(new LinearLayoutCompat.a(-2, -1));
        return linearLayoutCompat;
    }

    private boolean e() {
        Spinner spinner = this.f3629d;
        return spinner != null && spinner.getParent() == this;
    }

    private void f() {
        if (e()) {
            return;
        }
        if (this.f3629d == null) {
            this.f3629d = b();
        }
        removeView(this.f3628c);
        addView(this.f3629d, new ViewGroup.LayoutParams(-2, -1));
        if (this.f3629d.getAdapter() == null) {
            this.f3629d.setAdapter((SpinnerAdapter) new b());
        }
        Runnable runnable = this.f3626a;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f3626a = null;
        }
        this.f3629d.setSelection(this.f3634i);
    }

    private boolean g() {
        if (!e()) {
            return false;
        }
        removeView(this.f3629d);
        addView(this.f3628c, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.f3629d.getSelectedItemPosition());
        return false;
    }

    public void a(int i11) {
        View childAt = this.f3628c.getChildAt(i11);
        Runnable runnable = this.f3626a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        a aVar = new a(childAt);
        this.f3626a = aVar;
        post(aVar);
    }

    d d(ActionBar.c cVar, boolean z11) {
        d dVar = new d(getContext(), cVar, z11);
        if (z11) {
            dVar.setBackgroundDrawable(null);
            dVar.setLayoutParams(new AbsListView.LayoutParams(-1, this.f3633h));
            return dVar;
        }
        dVar.setFocusable(true);
        if (this.f3627b == null) {
            this.f3627b = new c();
        }
        dVar.setOnClickListener(this.f3627b);
        return dVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f3626a;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(getContext());
        setContentHeight(aVarB.f());
        this.f3632g = aVarB.e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f3626a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i11, long j11) {
        ((d) view).b().e();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        boolean z11 = mode == 1073741824;
        setFillViewport(z11);
        int childCount = this.f3628c.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f3631f = -1;
        } else {
            if (childCount > 2) {
                this.f3631f = (int) (View.MeasureSpec.getSize(i11) * 0.4f);
            } else {
                this.f3631f = View.MeasureSpec.getSize(i11) / 2;
            }
            this.f3631f = Math.min(this.f3631f, this.f3632g);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f3633h, WXVideoFileObject.FILE_SIZE_LIMIT);
        if (z11 || !this.f3630e) {
            g();
        } else {
            this.f3628c.measure(0, iMakeMeasureSpec);
            if (this.f3628c.getMeasuredWidth() > View.MeasureSpec.getSize(i11)) {
                f();
            } else {
                g();
            }
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i11, iMakeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (!z11 || measuredWidth == measuredWidth2) {
            return;
        }
        setTabSelected(this.f3634i);
    }

    public void setAllowCollapse(boolean z11) {
        this.f3630e = z11;
    }

    public void setContentHeight(int i11) {
        this.f3633h = i11;
        requestLayout();
    }

    public void setTabSelected(int i11) {
        this.f3634i = i11;
        int childCount = this.f3628c.getChildCount();
        int i12 = 0;
        while (i12 < childCount) {
            View childAt = this.f3628c.getChildAt(i12);
            boolean z11 = i12 == i11;
            childAt.setSelected(z11);
            if (z11) {
                a(i11);
            }
            i12++;
        }
        Spinner spinner = this.f3629d;
        if (spinner == null || i11 < 0) {
            return;
        }
        spinner.setSelection(i11);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }
}
