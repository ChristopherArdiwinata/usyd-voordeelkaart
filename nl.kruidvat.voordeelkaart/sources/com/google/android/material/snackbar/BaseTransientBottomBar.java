package com.google.android.material.snackbar;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.internal.b0;
import com.google.android.material.internal.w;
import com.google.android.material.internal.z;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.c;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f18258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f18259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f18260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TimeInterpolator f18261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final TimeInterpolator f18262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TimeInterpolator f18263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final ViewGroup f18264g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Context f18265h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    protected final s f18266i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    private final com.google.android.material.snackbar.a f18267j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f18268k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f18269l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f18272o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f18273p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f18274q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f18275r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f18276s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f18277t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f18278u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List<q<B>> f18279v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Behavior f18280w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final AccessibilityManager f18281x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final TimeInterpolator f18257z = yr.b.f91154b;
    private static final TimeInterpolator A = yr.b.f91153a;
    private static final TimeInterpolator B = yr.b.f91156d;
    private static final int[] D = {xr.c.f87829a0};
    private static final String E = BaseTransientBottomBar.class.getSimpleName();

    @NonNull
    static final Handler C = new Handler(Looper.getMainLooper(), new h());

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f18270m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Runnable f18271n = new i();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    c.b f18282y = new l();

    public static class Behavior extends SwipeDismissBehavior<View> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @NonNull
        private final r f18283l = new r(this);

        /* JADX INFO: Access modifiers changed from: private */
        public void U(@NonNull BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f18283l.c(baseTransientBottomBar);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public boolean J(View view) {
            return this.f18283l.a(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean o(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull MotionEvent motionEvent) {
            this.f18283l.b(coordinatorLayout, view, motionEvent);
            return super.o(coordinatorLayout, view, motionEvent);
        }
    }

    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f18284a;

        a(int i11) {
            this.f18284a = i11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.O(this.f18284a);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            BaseTransientBottomBar.this.f18266i.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            BaseTransientBottomBar.this.f18266i.setScaleX(fFloatValue);
            BaseTransientBottomBar.this.f18266i.setScaleY(fFloatValue);
        }
    }

    class d extends AnimatorListenerAdapter {
        d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.P();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f18267j.a(BaseTransientBottomBar.this.f18260c - BaseTransientBottomBar.this.f18258a, BaseTransientBottomBar.this.f18258a);
        }
    }

    class e implements ValueAnimator.AnimatorUpdateListener {
        e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            BaseTransientBottomBar.this.f18266i.setTranslationY(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f18290a;

        f(int i11) {
            this.f18290a = i11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.O(this.f18290a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f18267j.b(0, BaseTransientBottomBar.this.f18259b);
        }
    }

    class g implements ValueAnimator.AnimatorUpdateListener {
        g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            BaseTransientBottomBar.this.f18266i.setTranslationY(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    class h implements Handler.Callback {
        h() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(@NonNull Message message) {
            int i11 = message.what;
            if (i11 == 0) {
                ((BaseTransientBottomBar) message.obj).W();
                return true;
            }
            if (i11 != 1) {
                return false;
            }
            ((BaseTransientBottomBar) message.obj).I(message.arg1);
            return true;
        }
    }

    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (baseTransientBottomBar.f18266i == null || baseTransientBottomBar.f18265h == null) {
                return;
            }
            int iHeight = (b0.a(BaseTransientBottomBar.this.f18265h).height() - BaseTransientBottomBar.this.G()) + ((int) BaseTransientBottomBar.this.f18266i.getTranslationY());
            if (iHeight >= BaseTransientBottomBar.this.f18276s) {
                BaseTransientBottomBar baseTransientBottomBar2 = BaseTransientBottomBar.this;
                baseTransientBottomBar2.f18277t = baseTransientBottomBar2.f18276s;
                return;
            }
            ViewGroup.LayoutParams layoutParams = BaseTransientBottomBar.this.f18266i.getLayoutParams();
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                Log.w(BaseTransientBottomBar.E, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                return;
            }
            BaseTransientBottomBar baseTransientBottomBar3 = BaseTransientBottomBar.this;
            baseTransientBottomBar3.f18277t = baseTransientBottomBar3.f18276s;
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += BaseTransientBottomBar.this.f18276s - iHeight;
            BaseTransientBottomBar.this.f18266i.requestLayout();
        }
    }

    class j implements androidx.core.view.b0 {
        j() {
        }

        @Override // androidx.core.view.b0
        @NonNull
        public WindowInsetsCompat onApplyWindowInsets(View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
            BaseTransientBottomBar.this.f18272o = windowInsetsCompat.i();
            BaseTransientBottomBar.this.f18273p = windowInsetsCompat.j();
            BaseTransientBottomBar.this.f18274q = windowInsetsCompat.k();
            BaseTransientBottomBar.this.c0();
            return windowInsetsCompat;
        }
    }

    class k extends androidx.core.view.a {
        k() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.a(1048576);
            accessibilityNodeInfoCompat.z0(true);
        }

        @Override // androidx.core.view.a
        public boolean performAccessibilityAction(View view, int i11, Bundle bundle) {
            if (i11 != 1048576) {
                return super.performAccessibilityAction(view, i11, bundle);
            }
            BaseTransientBottomBar.this.w();
            return true;
        }
    }

    class l implements c.b {
        l() {
        }

        @Override // com.google.android.material.snackbar.c.b
        public void a(int i11) {
            Handler handler = BaseTransientBottomBar.C;
            handler.sendMessage(handler.obtainMessage(1, i11, 0, BaseTransientBottomBar.this));
        }

        @Override // com.google.android.material.snackbar.c.b
        public void show() {
            Handler handler = BaseTransientBottomBar.C;
            handler.sendMessage(handler.obtainMessage(0, BaseTransientBottomBar.this));
        }
    }

    class m implements Runnable {
        m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseTransientBottomBar.this.O(3);
        }
    }

    class n implements SwipeDismissBehavior.c {
        n() {
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.c
        public void a(@NonNull View view) {
            if (view.getParent() != null) {
                view.setVisibility(8);
            }
            BaseTransientBottomBar.this.x(0);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.c
        public void b(int i11) {
            if (i11 == 0) {
                com.google.android.material.snackbar.c.c().k(BaseTransientBottomBar.this.f18282y);
            } else if (i11 == 1 || i11 == 2) {
                com.google.android.material.snackbar.c.c().j(BaseTransientBottomBar.this.f18282y);
            }
        }
    }

    class o implements Runnable {
        o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            s sVar = BaseTransientBottomBar.this.f18266i;
            if (sVar == null) {
                return;
            }
            if (sVar.getParent() != null) {
                BaseTransientBottomBar.this.f18266i.setVisibility(0);
            }
            if (BaseTransientBottomBar.this.f18266i.getAnimationMode() == 1) {
                BaseTransientBottomBar.this.Y();
            } else {
                BaseTransientBottomBar.this.a0();
            }
        }
    }

    class p extends AnimatorListenerAdapter {
        p() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.P();
        }
    }

    public static class r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c.b f18301a;

        public r(@NonNull SwipeDismissBehavior<?> swipeDismissBehavior) {
            swipeDismissBehavior.Q(0.1f);
            swipeDismissBehavior.O(0.6f);
            swipeDismissBehavior.R(0);
        }

        public boolean a(View view) {
            return view instanceof s;
        }

        public void b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (coordinatorLayout.B(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    com.google.android.material.snackbar.c.c().j(this.f18301a);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                com.google.android.material.snackbar.c.c().k(this.f18301a);
            }
        }

        public void c(@NonNull BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f18301a = baseTransientBottomBar.f18282y;
        }
    }

    protected static class s extends FrameLayout {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final View.OnTouchListener f18302l = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private BaseTransientBottomBar<?> f18303a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        qs.l f18304b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f18305c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f18306d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f18307e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f18308f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f18309g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private ColorStateList f18310h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private PorterDuff.Mode f18311i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Rect f18312j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f18313k;

        class a implements View.OnTouchListener {
            a() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        protected s(@NonNull Context context) {
            this(context, null);
        }

        @NonNull
        private Drawable d() {
            int iK = gs.a.k(this, xr.c.f87848k, xr.c.f87842h, getBackgroundOverlayColorAlpha());
            qs.l lVar = this.f18304b;
            Drawable drawableV = lVar != null ? BaseTransientBottomBar.v(iK, lVar) : BaseTransientBottomBar.u(iK, getResources());
            if (this.f18310h == null) {
                return f7.a.r(drawableV);
            }
            Drawable drawableR = f7.a.r(drawableV);
            drawableR.setTintList(this.f18310h);
            return drawableR;
        }

        private void e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.f18312j = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBaseTransientBottomBar(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f18303a = baseTransientBottomBar;
        }

        void c(ViewGroup viewGroup) {
            this.f18313k = true;
            viewGroup.addView(this);
            this.f18313k = false;
        }

        float getActionTextColorAlpha() {
            return this.f18307e;
        }

        int getAnimationMode() {
            return this.f18305c;
        }

        float getBackgroundOverlayColorAlpha() {
            return this.f18306d;
        }

        int getMaxInlineActionWidth() {
            return this.f18309g;
        }

        int getMaxWidth() {
            return this.f18308f;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f18303a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.L();
            }
            requestApplyInsets();
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f18303a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.M();
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
            super.onLayout(z11, i11, i12, i13, i14);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f18303a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.N();
            }
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected void onMeasure(int i11, int i12) {
            super.onMeasure(i11, i12);
            if (this.f18308f > 0) {
                int measuredWidth = getMeasuredWidth();
                int i13 = this.f18308f;
                if (measuredWidth > i13) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i13, WXVideoFileObject.FILE_SIZE_LIMIT), i12);
                }
            }
        }

        void setAnimationMode(int i11) {
            this.f18305c = i11;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.f18310h != null) {
                drawable = f7.a.r(drawable.mutate());
                drawable.setTintList(this.f18310h);
                drawable.setTintMode(this.f18311i);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.f18310h = colorStateList;
            if (getBackground() != null) {
                Drawable drawableR = f7.a.r(getBackground().mutate());
                drawableR.setTintList(colorStateList);
                drawableR.setTintMode(this.f18311i);
                if (drawableR != getBackground()) {
                    super.setBackgroundDrawable(drawableR);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.f18311i = mode;
            if (getBackground() != null) {
                Drawable drawableR = f7.a.r(getBackground().mutate());
                drawableR.setTintMode(mode);
                if (drawableR != getBackground()) {
                    super.setBackgroundDrawable(drawableR);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (this.f18313k || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            e((ViewGroup.MarginLayoutParams) layoutParams);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f18303a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.c0();
            }
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f18302l);
            super.setOnClickListener(onClickListener);
        }

        protected s(@NonNull Context context, AttributeSet attributeSet) {
            super(ts.a.d(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, xr.l.f88283x6);
            if (typedArrayObtainStyledAttributes.hasValue(xr.l.E6)) {
                setElevation(typedArrayObtainStyledAttributes.getDimensionPixelSize(r2, 0));
            }
            this.f18305c = typedArrayObtainStyledAttributes.getInt(xr.l.A6, 0);
            if (typedArrayObtainStyledAttributes.hasValue(xr.l.G6) || typedArrayObtainStyledAttributes.hasValue(xr.l.H6)) {
                this.f18304b = qs.l.e(context2, attributeSet, 0, 0).m();
            }
            this.f18306d = typedArrayObtainStyledAttributes.getFloat(xr.l.B6, 1.0f);
            setBackgroundTintList(ns.c.a(context2, typedArrayObtainStyledAttributes, xr.l.C6));
            setBackgroundTintMode(z.m(typedArrayObtainStyledAttributes.getInt(xr.l.D6, -1), PorterDuff.Mode.SRC_IN));
            this.f18307e = typedArrayObtainStyledAttributes.getFloat(xr.l.f88301z6, 1.0f);
            this.f18308f = typedArrayObtainStyledAttributes.getDimensionPixelSize(xr.l.f88292y6, -1);
            this.f18309g = typedArrayObtainStyledAttributes.getDimensionPixelSize(xr.l.F6, -1);
            typedArrayObtainStyledAttributes.recycle();
            setOnTouchListener(f18302l);
            setFocusable(true);
            if (getBackground() == null) {
                setBackground(d());
            }
        }
    }

    protected BaseTransientBottomBar(@NonNull Context context, @NonNull ViewGroup viewGroup, @NonNull View view, @NonNull com.google.android.material.snackbar.a aVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null parent");
        }
        if (view == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
        this.f18264g = viewGroup;
        this.f18267j = aVar;
        this.f18265h = context;
        w.a(context);
        s sVar = (s) LayoutInflater.from(context).inflate(D(), viewGroup, false);
        this.f18266i = sVar;
        sVar.setBaseTransientBottomBar(this);
        if (view instanceof SnackbarContentLayout) {
            SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) view;
            snackbarContentLayout.c(sVar.getActionTextColorAlpha());
            snackbarContentLayout.setMaxInlineActionWidth(sVar.getMaxInlineActionWidth());
        }
        sVar.addView(view);
        sVar.setAccessibilityLiveRegion(1);
        sVar.setImportantForAccessibility(1);
        sVar.setFitsSystemWindows(true);
        ViewCompat.u0(sVar, new j());
        ViewCompat.j0(sVar, new k());
        this.f18281x = (AccessibilityManager) context.getSystemService("accessibility");
        int i11 = xr.c.I;
        this.f18260c = ls.j.f(context, i11, 250);
        this.f18258a = ls.j.f(context, i11, 150);
        this.f18259b = ls.j.f(context, xr.c.J, 75);
        int i12 = xr.c.S;
        this.f18261d = ls.j.g(context, i12, A);
        this.f18263f = ls.j.g(context, i12, B);
        this.f18262e = ls.j.g(context, i12, f18257z);
    }

    private ValueAnimator C(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f18263f);
        valueAnimatorOfFloat.addUpdateListener(new c());
        return valueAnimatorOfFloat;
    }

    private int E() {
        int height = this.f18266i.getHeight();
        ViewGroup.LayoutParams layoutParams = this.f18266i.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : height;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int G() {
        int[] iArr = new int[2];
        this.f18266i.getLocationInWindow(iArr);
        return iArr[1] + this.f18266i.getHeight();
    }

    private boolean K() {
        ViewGroup.LayoutParams layoutParams = this.f18266i.getLayoutParams();
        return (layoutParams instanceof CoordinatorLayout.f) && (((CoordinatorLayout.f) layoutParams).f() instanceof SwipeDismissBehavior);
    }

    private void Q() {
        this.f18275r = t();
        c0();
    }

    private void S(CoordinatorLayout.f fVar) {
        SwipeDismissBehavior<? extends View> swipeDismissBehaviorB = this.f18280w;
        if (swipeDismissBehaviorB == null) {
            swipeDismissBehaviorB = B();
        }
        if (swipeDismissBehaviorB instanceof Behavior) {
            ((Behavior) swipeDismissBehaviorB).U(this);
        }
        swipeDismissBehaviorB.P(new n());
        fVar.o(swipeDismissBehaviorB);
        if (z() == null) {
            fVar.f6268g = 80;
        }
    }

    private boolean U() {
        return this.f18276s > 0 && !this.f18269l && K();
    }

    private void X() {
        if (T()) {
            r();
            return;
        }
        if (this.f18266i.getParent() != null) {
            this.f18266i.setVisibility(0);
        }
        P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y() {
        ValueAnimator valueAnimatorY = y(0.0f, 1.0f);
        ValueAnimator valueAnimatorC = C(0.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorY, valueAnimatorC);
        animatorSet.setDuration(this.f18258a);
        animatorSet.addListener(new p());
        animatorSet.start();
    }

    private void Z(int i11) {
        ValueAnimator valueAnimatorY = y(1.0f, 0.0f);
        valueAnimatorY.setDuration(this.f18259b);
        valueAnimatorY.addListener(new a(i11));
        valueAnimatorY.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0() {
        int iE = E();
        this.f18266i.setTranslationY(iE);
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(iE, 0);
        valueAnimator.setInterpolator(this.f18262e);
        valueAnimator.setDuration(this.f18260c);
        valueAnimator.addListener(new d());
        valueAnimator.addUpdateListener(new e());
        valueAnimator.start();
    }

    private void b0(int i11) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(0, E());
        valueAnimator.setInterpolator(this.f18262e);
        valueAnimator.setDuration(this.f18260c);
        valueAnimator.addListener(new f(i11));
        valueAnimator.addUpdateListener(new g());
        valueAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0() {
        ViewGroup.LayoutParams layoutParams = this.f18266i.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            Log.w(E, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        if (this.f18266i.f18312j == null) {
            Log.w(E, "Unable to update margins because original view margins are not set");
            return;
        }
        if (this.f18266i.getParent() == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i11 = this.f18266i.f18312j.bottom + (z() != null ? this.f18275r : this.f18272o);
        int i12 = this.f18266i.f18312j.left + this.f18273p;
        int i13 = this.f18266i.f18312j.right + this.f18274q;
        int i14 = this.f18266i.f18312j.top;
        boolean z11 = (marginLayoutParams.bottomMargin == i11 && marginLayoutParams.leftMargin == i12 && marginLayoutParams.rightMargin == i13 && marginLayoutParams.topMargin == i14) ? false : true;
        if (z11) {
            marginLayoutParams.bottomMargin = i11;
            marginLayoutParams.leftMargin = i12;
            marginLayoutParams.rightMargin = i13;
            marginLayoutParams.topMargin = i14;
            this.f18266i.requestLayout();
        }
        if ((z11 || this.f18277t != this.f18276s) && Build.VERSION.SDK_INT >= 29 && U()) {
            this.f18266i.removeCallbacks(this.f18271n);
            this.f18266i.post(this.f18271n);
        }
    }

    private void s(int i11) {
        if (this.f18266i.getAnimationMode() == 1) {
            Z(i11);
        } else {
            b0(i11);
        }
    }

    private int t() {
        if (z() == null) {
            return 0;
        }
        int[] iArr = new int[2];
        z().getLocationOnScreen(iArr);
        int i11 = iArr[1];
        int[] iArr2 = new int[2];
        this.f18264g.getLocationOnScreen(iArr2);
        return (iArr2[1] + this.f18264g.getHeight()) - i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public static GradientDrawable u(int i11, @NonNull Resources resources) {
        float dimension = resources.getDimension(xr.e.f87907p0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(i11);
        return gradientDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public static qs.h v(int i11, @NonNull qs.l lVar) {
        qs.h hVar = new qs.h(lVar);
        hVar.i0(ColorStateList.valueOf(i11));
        return hVar;
    }

    private ValueAnimator y(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f18261d);
        valueAnimatorOfFloat.addUpdateListener(new b());
        return valueAnimatorOfFloat;
    }

    public int A() {
        return this.f18268k;
    }

    @NonNull
    protected SwipeDismissBehavior<? extends View> B() {
        return new Behavior();
    }

    protected int D() {
        return H() ? xr.i.f87996t : xr.i.f87978b;
    }

    @NonNull
    public View F() {
        return this.f18266i;
    }

    protected boolean H() {
        TypedArray typedArrayObtainStyledAttributes = this.f18265h.obtainStyledAttributes(D);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != -1;
    }

    final void I(int i11) {
        if (T() && this.f18266i.getVisibility() == 0) {
            s(i11);
        } else {
            O(i11);
        }
    }

    public boolean J() {
        return com.google.android.material.snackbar.c.c().e(this.f18282y);
    }

    void L() {
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 29 || (rootWindowInsets = this.f18266i.getRootWindowInsets()) == null) {
            return;
        }
        this.f18276s = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
        c0();
    }

    void M() {
        if (J()) {
            C.post(new m());
        }
    }

    void N() {
        if (this.f18278u) {
            X();
            this.f18278u = false;
        }
    }

    void O(int i11) {
        com.google.android.material.snackbar.c.c().h(this.f18282y);
        List<q<B>> list = this.f18279v;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f18279v.get(size).a(this, i11);
            }
        }
        ViewParent parent = this.f18266i.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f18266i);
        }
    }

    void P() {
        com.google.android.material.snackbar.c.c().i(this.f18282y);
        List<q<B>> list = this.f18279v;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f18279v.get(size).b(this);
            }
        }
    }

    @NonNull
    public B R(int i11) {
        this.f18268k = i11;
        return this;
    }

    boolean T() {
        AccessibilityManager accessibilityManager = this.f18281x;
        if (accessibilityManager == null) {
            return true;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }

    public void V() {
        com.google.android.material.snackbar.c.c().m(A(), this.f18282y);
    }

    final void W() {
        if (this.f18266i.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f18266i.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.f) {
                S((CoordinatorLayout.f) layoutParams);
            }
            this.f18266i.c(this.f18264g);
            Q();
            this.f18266i.setVisibility(4);
        }
        if (this.f18266i.isLaidOut()) {
            X();
        } else {
            this.f18278u = true;
        }
    }

    void r() {
        this.f18266i.post(new o());
    }

    public void w() {
        x(3);
    }

    protected void x(int i11) {
        com.google.android.material.snackbar.c.c().b(this.f18282y, i11);
    }

    public View z() {
        return null;
    }

    public static abstract class q<B> {
        public void b(B b11) {
        }

        public void a(B b11, int i11) {
        }
    }
}
