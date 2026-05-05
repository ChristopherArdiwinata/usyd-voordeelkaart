package com.google.android.material.bottomsheet;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.app.n;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.b0;
import androidx.core.view.z0;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.z;
import qs.h;
import xr.g;
import xr.i;
import xr.k;

/* JADX INFO: compiled from: BottomSheetDialog.java */
/* JADX INFO: loaded from: classes4.dex */
public class a extends n {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BottomSheetBehavior<FrameLayout> f17272f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private FrameLayout f17273g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private CoordinatorLayout f17274h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private FrameLayout f17275i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f17276j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f17277k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f17278l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f17279m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private f f17280n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f17281o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ls.c f17282p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private BottomSheetBehavior.g f17283q;

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BottomSheetDialog.java */
    class C0248a implements b0 {
        C0248a() {
        }

        @Override // androidx.core.view.b0
        public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
            if (a.this.f17280n != null) {
                a.this.f17272f.G0(a.this.f17280n);
            }
            if (windowInsetsCompat != null) {
                a aVar = a.this;
                aVar.f17280n = new f(aVar.f17275i, windowInsetsCompat, null);
                a.this.f17280n.e(a.this.getWindow());
                a.this.f17272f.c0(a.this.f17280n);
            }
            return windowInsetsCompat;
        }
    }

    /* JADX INFO: compiled from: BottomSheetDialog.java */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a aVar = a.this;
            if (aVar.f17277k && aVar.isShowing() && a.this.r()) {
                a.this.cancel();
            }
        }
    }

    /* JADX INFO: compiled from: BottomSheetDialog.java */
    class c extends androidx.core.view.a {
        c() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            if (!a.this.f17277k) {
                accessibilityNodeInfoCompat.z0(false);
            } else {
                accessibilityNodeInfoCompat.a(1048576);
                accessibilityNodeInfoCompat.z0(true);
            }
        }

        @Override // androidx.core.view.a
        public boolean performAccessibilityAction(View view, int i11, Bundle bundle) {
            if (i11 == 1048576) {
                a aVar = a.this;
                if (aVar.f17277k) {
                    aVar.cancel();
                    return true;
                }
            }
            return super.performAccessibilityAction(view, i11, bundle);
        }
    }

    /* JADX INFO: compiled from: BottomSheetDialog.java */
    class d implements View.OnTouchListener {
        d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* JADX INFO: compiled from: BottomSheetDialog.java */
    private static class f extends BottomSheetBehavior.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Boolean f17289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        private final WindowInsetsCompat f17290b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Window f17291c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f17292d;

        /* synthetic */ f(View view, WindowInsetsCompat windowInsetsCompat, C0248a c0248a) {
            this(view, windowInsetsCompat);
        }

        private void d(View view) {
            if (view.getTop() < this.f17290b.l()) {
                Window window = this.f17291c;
                if (window != null) {
                    Boolean bool = this.f17289a;
                    com.google.android.material.internal.e.f(window, bool == null ? this.f17292d : bool.booleanValue());
                }
                view.setPadding(view.getPaddingLeft(), this.f17290b.l() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
                return;
            }
            if (view.getTop() != 0) {
                Window window2 = this.f17291c;
                if (window2 != null) {
                    com.google.android.material.internal.e.f(window2, this.f17292d);
                }
                view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        void a(@NonNull View view) {
            d(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void b(@NonNull View view, float f11) {
            d(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void c(@NonNull View view, int i11) {
            d(view);
        }

        void e(Window window) {
            if (this.f17291c == window) {
                return;
            }
            this.f17291c = window;
            if (window != null) {
                this.f17292d = z0.a(window, window.getDecorView()).b();
            }
        }

        private f(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
            this.f17290b = windowInsetsCompat;
            h hVarT0 = BottomSheetBehavior.q0(view).t0();
            ColorStateList colorStateListD = hVarT0 != null ? hVarT0.D() : view.getBackgroundTintList();
            if (colorStateListD != null) {
                this.f17289a = Boolean.valueOf(gs.a.h(colorStateListD.getDefaultColor()));
                return;
            }
            Integer numH = z.h(view);
            if (numH != null) {
                this.f17289a = Boolean.valueOf(gs.a.h(numH.intValue()));
            } else {
                this.f17289a = null;
            }
        }
    }

    public a(@NonNull Context context) {
        this(context, 0);
        p();
    }

    private static int f(@NonNull Context context, int i11) {
        if (i11 != 0) {
            return i11;
        }
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(xr.c.f87832c, typedValue, true) ? typedValue.resourceId : k.f88029c;
    }

    private FrameLayout m() {
        if (this.f17273g == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), i.f87977a, null);
            this.f17273g = frameLayout;
            this.f17274h = (CoordinatorLayout) frameLayout.findViewById(g.f87942e);
            FrameLayout frameLayout2 = (FrameLayout) this.f17273g.findViewById(g.f87944f);
            this.f17275i = frameLayout2;
            BottomSheetBehavior<FrameLayout> bottomSheetBehaviorQ0 = BottomSheetBehavior.q0(frameLayout2);
            this.f17272f = bottomSheetBehaviorQ0;
            bottomSheetBehaviorQ0.c0(this.f17283q);
            this.f17272f.R0(this.f17277k);
            this.f17282p = new ls.c(this.f17272f, this.f17275i);
        }
        return this.f17273g;
    }

    private void p() {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(new int[]{xr.c.f87855p});
        this.f17281o = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void s() {
        ls.c cVar = this.f17282p;
        if (cVar == null) {
            return;
        }
        if (this.f17277k) {
            cVar.b();
        } else {
            cVar.d();
        }
    }

    private View t(int i11, View view, ViewGroup.LayoutParams layoutParams) {
        m();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f17273g.findViewById(g.f87942e);
        if (i11 != 0 && view == null) {
            view = getLayoutInflater().inflate(i11, (ViewGroup) coordinatorLayout, false);
        }
        if (this.f17281o) {
            ViewCompat.u0(this.f17273g, new C0248a());
        }
        this.f17275i.removeAllViews();
        if (layoutParams == null) {
            this.f17275i.addView(view);
        } else {
            this.f17275i.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(g.f87959m0).setOnClickListener(new b());
        ViewCompat.j0(this.f17275i, new c());
        this.f17275i.setOnTouchListener(new d());
        return this.f17273g;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehaviorN = n();
        if (!this.f17276j || bottomSheetBehaviorN.u0() == 5) {
            super.cancel();
        } else {
            bottomSheetBehaviorN.Z0(5);
        }
    }

    @NonNull
    public BottomSheetBehavior<FrameLayout> n() {
        if (this.f17272f == null) {
            m();
        }
        return this.f17272f;
    }

    public boolean o() {
        return this.f17276j;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z11 = this.f17281o && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.f17273g;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z11);
            }
            CoordinatorLayout coordinatorLayout = this.f17274h;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z11);
            }
            z0.b(window, !z11);
            f fVar = this.f17280n;
            if (fVar != null) {
                fVar.e(window);
            }
        }
        s();
    }

    @Override // androidx.appcompat.app.n, androidx.view.p, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        f fVar = this.f17280n;
        if (fVar != null) {
            fVar.e(null);
        }
        ls.c cVar = this.f17282p;
        if (cVar != null) {
            cVar.d();
        }
    }

    @Override // androidx.view.p, android.app.Dialog
    protected void onStart() {
        super.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f17272f;
        if (bottomSheetBehavior == null || bottomSheetBehavior.u0() != 5) {
            return;
        }
        this.f17272f.Z0(4);
    }

    void q() {
        this.f17272f.G0(this.f17283q);
    }

    boolean r() {
        if (!this.f17279m) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
            this.f17278l = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
            this.f17279m = true;
        }
        return this.f17278l;
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z11) {
        super.setCancelable(z11);
        if (this.f17277k != z11) {
            this.f17277k = z11;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f17272f;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.R0(z11);
            }
            if (getWindow() != null) {
                s();
            }
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z11) {
        super.setCanceledOnTouchOutside(z11);
        if (z11 && !this.f17277k) {
            this.f17277k = true;
        }
        this.f17278l = z11;
        this.f17279m = true;
    }

    @Override // androidx.appcompat.app.n, androidx.view.p, android.app.Dialog
    public void setContentView(int i11) {
        super.setContentView(t(i11, null, null));
    }

    @Override // androidx.appcompat.app.n, androidx.view.p, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(t(0, view, null));
    }

    public a(@NonNull Context context, int i11) {
        super(context, f(context, i11));
        this.f17277k = true;
        this.f17278l = true;
        this.f17283q = new e();
        h(1);
        p();
    }

    @Override // androidx.appcompat.app.n, androidx.view.p, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(t(0, view, layoutParams));
    }

    /* JADX INFO: compiled from: BottomSheetDialog.java */
    class e extends BottomSheetBehavior.g {
        e() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void c(@NonNull View view, int i11) {
            if (i11 == 5) {
                a.this.cancel();
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void b(@NonNull View view, float f11) {
        }
    }
}
