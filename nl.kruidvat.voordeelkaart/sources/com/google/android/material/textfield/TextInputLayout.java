package com.google.android.material.textfield;

import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.s0;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.StaticLayoutBuilderCompat;
import java.util.Iterator;
import java.util.LinkedHashSet;
import qs.l;

/* JADX INFO: loaded from: classes4.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    private static final int N2 = xr.k.f88034h;
    private static final int[][] O2 = {new int[]{R.attr.state_pressed}, new int[0]};
    private TextView A;
    private int A2;
    private ColorStateList B;
    private int B2;
    private int C;
    private int C2;
    private la.c D;
    private int D2;
    private la.c E;
    int E2;
    private ColorStateList F;
    private boolean F2;
    final com.google.android.material.internal.b G2;
    private ColorStateList H;
    private boolean H2;
    private boolean I2;
    private ValueAnimator J2;
    private boolean K2;
    private ColorStateList L;
    private boolean L2;
    private ColorStateList M;
    private boolean M2;
    private boolean N;
    private CharSequence Q;
    private boolean W1;
    private qs.h X1;
    private qs.h Y1;

    @NonNull
    private qs.l Z1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final FrameLayout f18331a;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    private boolean f18332a2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final z f18333b;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private final int f18334b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final r f18335c;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    private int f18336c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f18337d;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private boolean f18338d1;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    private int f18339d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    EditText f18340e;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    private int f18341e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f18342f;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    private int f18343f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f18344g;

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    private int f18345g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f18346h;

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    private int f18347h2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f18348i;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private int f18349i2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f18350j;

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    private final Rect f18351j2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final u f18352k;

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    private final Rect f18353k2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f18354l;

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    private final RectF f18355l2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f18356m;

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    private Typeface f18357m2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f18358n;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    private Drawable f18359n2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private f f18360o;

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    private int f18361o2;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f18362p;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private final LinkedHashSet<g> f18363p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f18364q;

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    private Drawable f18365q2;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f18366r;

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    private int f18367r2;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private qs.h f18368s1;

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    private Drawable f18369s2;

    /* JADX INFO: renamed from: t2, reason: collision with root package name */
    private ColorStateList f18370t2;

    /* JADX INFO: renamed from: u2, reason: collision with root package name */
    private ColorStateList f18371u2;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private int f18372v2;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private int f18373w2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CharSequence f18374x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private qs.h f18375x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private int f18376x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f18377y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private StateListDrawable f18378y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private ColorStateList f18379y2;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private int f18380z2;

    class b extends androidx.core.view.a {
        b() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.j1(false);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f18335c.h();
        }
    }

    class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            TextInputLayout.this.G2.j0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public static class e extends androidx.core.view.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextInputLayout f18387a;

        public e(@NonNull TextInputLayout textInputLayout) {
            this.f18387a = textInputLayout;
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            EditText editText = this.f18387a.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f18387a.getHint();
            CharSequence error = this.f18387a.getError();
            CharSequence placeholderText = this.f18387a.getPlaceholderText();
            int counterMaxLength = this.f18387a.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f18387a.getCounterOverflowDescription();
            boolean zIsEmpty = TextUtils.isEmpty(text);
            boolean zIsEmpty2 = TextUtils.isEmpty(hint);
            boolean zQ = this.f18387a.Q();
            boolean zIsEmpty3 = TextUtils.isEmpty(error);
            boolean z11 = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
            String string = !zIsEmpty2 ? hint.toString() : "";
            this.f18387a.f18333b.A(accessibilityNodeInfoCompat);
            if (!zIsEmpty) {
                accessibilityNodeInfoCompat.c1(text);
            } else if (!TextUtils.isEmpty(string)) {
                accessibilityNodeInfoCompat.c1(string);
                if (!zQ && placeholderText != null) {
                    accessibilityNodeInfoCompat.c1(string + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                accessibilityNodeInfoCompat.c1(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    accessibilityNodeInfoCompat.I0(string);
                } else {
                    if (!zIsEmpty) {
                        string = ((Object) text) + ", " + string;
                    }
                    accessibilityNodeInfoCompat.c1(string);
                }
                accessibilityNodeInfoCompat.Z0(zIsEmpty);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            accessibilityNodeInfoCompat.N0(counterMaxLength);
            if (z11) {
                if (zIsEmpty3) {
                    error = counterOverflowDescription;
                }
                accessibilityNodeInfoCompat.D0(error);
            }
            View viewT = this.f18387a.f18352k.t();
            if (viewT != null) {
                accessibilityNodeInfoCompat.K0(viewT);
            }
            this.f18387a.f18335c.m().o(view, accessibilityNodeInfoCompat);
        }

        @Override // androidx.core.view.a
        public void onPopulateAccessibilityEvent(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            this.f18387a.f18335c.m().p(view, accessibilityEvent);
        }
    }

    public interface f {
        int a(Editable editable);
    }

    public interface g {
        void a(@NonNull TextInputLayout textInputLayout);
    }

    public interface h {
        void a(@NonNull TextInputLayout textInputLayout, int i11);
    }

    static class i extends u7.a {
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        CharSequence f18388c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f18389d;

        class a implements Parcelable.ClassLoaderCreator<i> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public i createFromParcel(@NonNull Parcel parcel) {
                return new i(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public i createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new i(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public i[] newArray(int i11) {
                return new i[i11];
            }
        }

        i(Parcelable parcelable) {
            super(parcelable);
        }

        @NonNull
        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f18388c) + "}";
        }

        @Override // u7.a, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            TextUtils.writeToParcel(this.f18388c, parcel, i11);
            parcel.writeInt(this.f18389d ? 1 : 0);
        }

        i(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f18388c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f18389d = parcel.readInt() == 1;
        }
    }

    public TextInputLayout(@NonNull Context context) {
        this(context, null);
    }

    private void A(boolean z11) {
        ValueAnimator valueAnimator = this.J2;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.J2.cancel();
        }
        if (z11 && this.I2) {
            m(1.0f);
        } else {
            this.G2.j0(1.0f);
        }
        this.F2 = false;
        if (C()) {
            W();
        }
        z0();
        this.f18333b.l(false);
        this.f18335c.H(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0(Editable editable) {
        if (this.f18360o.a(editable) != 0 || this.F2) {
            M();
        } else {
            g0();
        }
    }

    private la.c B() {
        la.c cVar = new la.c();
        cVar.s0(ls.j.f(getContext(), xr.c.N, 87));
        cVar.u0(ls.j.g(getContext(), xr.c.T, yr.b.f91153a));
        return cVar;
    }

    private void B0(boolean z11, boolean z12) {
        int defaultColor = this.f18379y2.getDefaultColor();
        int colorForState = this.f18379y2.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f18379y2.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z11) {
            this.f18347h2 = colorForState2;
        } else if (z12) {
            this.f18347h2 = colorForState;
        } else {
            this.f18347h2 = defaultColor;
        }
    }

    private boolean C() {
        return this.N && !TextUtils.isEmpty(this.Q) && (this.f18368s1 instanceof com.google.android.material.textfield.h);
    }

    private void D() {
        Iterator<g> it = this.f18363p2.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
    }

    private void E(Canvas canvas) {
        qs.h hVar;
        if (this.Y1 == null || (hVar = this.X1) == null) {
            return;
        }
        hVar.draw(canvas);
        if (this.f18340e.isFocused()) {
            Rect bounds = this.Y1.getBounds();
            Rect bounds2 = this.X1.getBounds();
            float fB = this.G2.B();
            int iCenterX = bounds2.centerX();
            bounds.left = yr.b.c(iCenterX, bounds2.left, fB);
            bounds.right = yr.b.c(iCenterX, bounds2.right, fB);
            this.Y1.draw(canvas);
        }
    }

    private void F(@NonNull Canvas canvas) {
        if (this.N) {
            this.G2.k(canvas);
        }
    }

    private void G(boolean z11) {
        ValueAnimator valueAnimator = this.J2;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.J2.cancel();
        }
        if (z11 && this.I2) {
            m(0.0f);
        } else {
            this.G2.j0(0.0f);
        }
        if (C() && ((com.google.android.material.textfield.h) this.f18368s1).F0()) {
            z();
        }
        this.F2 = true;
        M();
        this.f18333b.l(true);
        this.f18335c.H(true);
    }

    private qs.h H(boolean z11) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(xr.e.f87905o0);
        float f11 = z11 ? dimensionPixelOffset : 0.0f;
        EditText editText = this.f18340e;
        float popupElevation = editText instanceof v ? ((v) editText).getPopupElevation() : getResources().getDimensionPixelOffset(xr.e.f87916u);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(xr.e.f87893i0);
        qs.l lVarM = qs.l.a().D(f11).H(f11).u(dimensionPixelOffset).y(dimensionPixelOffset).m();
        EditText editText2 = this.f18340e;
        qs.h hVarR = qs.h.r(getContext(), popupElevation, editText2 instanceof v ? ((v) editText2).getDropDownBackgroundTintList() : null);
        hVarR.setShapeAppearanceModel(lVarM);
        hVarR.l0(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        return hVarR;
    }

    private static Drawable I(qs.h hVar, int i11, int i12, int[][] iArr) {
        return new RippleDrawable(new ColorStateList(iArr, new int[]{gs.a.j(i12, i11, 0.1f), i11}), hVar, hVar);
    }

    private int J(int i11, boolean z11) {
        return i11 + ((z11 || getPrefixText() == null) ? (!z11 || getSuffixText() == null) ? this.f18340e.getCompoundPaddingLeft() : this.f18335c.y() : this.f18333b.c());
    }

    private int K(int i11, boolean z11) {
        return i11 - ((z11 || getSuffixText() == null) ? (!z11 || getPrefixText() == null) ? this.f18340e.getCompoundPaddingRight() : this.f18333b.c() : this.f18335c.y());
    }

    private static Drawable L(Context context, qs.h hVar, int i11, int[][] iArr) {
        int iC = gs.a.c(context, xr.c.f87848k, "TextInputLayout");
        qs.h hVar2 = new qs.h(hVar.K());
        int iJ = gs.a.j(i11, iC, 0.1f);
        hVar2.i0(new ColorStateList(iArr, new int[]{iJ, 0}));
        hVar2.setTint(iC);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iJ, iC});
        qs.h hVar3 = new qs.h(hVar.K());
        hVar3.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, hVar2, hVar3), hVar});
    }

    private void M() {
        TextView textView = this.A;
        if (textView == null || !this.f18377y) {
            return;
        }
        textView.setText((CharSequence) null);
        la.t.a(this.f18331a, this.E);
        this.A.setVisibility(4);
    }

    private boolean R() {
        return getHintMaxLines() == 1;
    }

    private boolean S() {
        if (d0()) {
            return true;
        }
        return this.f18362p != null && this.f18358n;
    }

    private boolean U() {
        return this.f18336c2 == 1 && this.f18340e.getMinLines() <= 1;
    }

    private void V() {
        q();
        s0();
        C0();
        h0();
        l();
        if (this.f18336c2 != 0) {
            v0();
        }
        b0();
    }

    private void W() {
        if (C()) {
            RectF rectF = this.f18355l2;
            this.G2.o(rectF, this.f18340e.getWidth(), this.f18340e.getGravity());
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                return;
            }
            p(rectF);
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f18341e2);
            rectF.top = 0.0f;
            ((com.google.android.material.textfield.h) this.f18368s1).I0(rectF);
        }
    }

    private void X() {
        if (!C() || this.F2) {
            return;
        }
        z();
        W();
    }

    private static void Y(@NonNull ViewGroup viewGroup, boolean z11) {
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            childAt.setEnabled(z11);
            if (childAt instanceof ViewGroup) {
                Y((ViewGroup) childAt, z11);
            }
        }
    }

    private void a0() {
        TextView textView = this.A;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    private void b0() {
        EditText editText = this.f18340e;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i11 = this.f18336c2;
                if (i11 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i11 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    public static /* synthetic */ int c(Editable editable) {
        if (editable != null) {
            return editable.length();
        }
        return 0;
    }

    private boolean e0() {
        return (this.f18335c.G() || ((this.f18335c.A() && N()) || this.f18335c.w() != null)) && this.f18335c.getMeasuredWidth() > 0;
    }

    private boolean f0() {
        return (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) && this.f18333b.getMeasuredWidth() > 0;
    }

    private void g0() {
        if (this.A == null || !this.f18377y || TextUtils.isEmpty(this.f18374x)) {
            return;
        }
        this.A.setText(this.f18374x);
        la.t.a(this.f18331a, this.D);
        this.A.setVisibility(0);
        this.A.bringToFront();
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f18340e;
        if (!(editText instanceof AutoCompleteTextView) || q.a(editText)) {
            return this.f18368s1;
        }
        int iD = gs.a.d(this.f18340e, h0.a.f33127x);
        int i11 = this.f18336c2;
        if (i11 == 2) {
            return L(getContext(), this.f18368s1, iD, O2);
        }
        if (i11 == 1) {
            return I(this.f18368s1, this.f18349i2, iD, O2);
        }
        return null;
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.f18378y1 == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.f18378y1 = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.f18378y1.addState(new int[0], H(false));
        }
        return this.f18378y1;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.f18375x1 == null) {
            this.f18375x1 = H(true);
        }
        return this.f18375x1;
    }

    private void h0() {
        if (this.f18336c2 == 1) {
            if (ns.c.h(getContext())) {
                this.f18339d2 = getResources().getDimensionPixelSize(xr.e.J);
            } else if (ns.c.g(getContext())) {
                this.f18339d2 = getResources().getDimensionPixelSize(xr.e.I);
            }
        }
    }

    private void i0(@NonNull Rect rect) {
        qs.h hVar = this.X1;
        if (hVar != null) {
            int i11 = rect.bottom;
            hVar.setBounds(rect.left, i11 - this.f18343f2, rect.right, i11);
        }
        qs.h hVar2 = this.Y1;
        if (hVar2 != null) {
            int i12 = rect.bottom;
            hVar2.setBounds(rect.left, i12 - this.f18345g2, rect.right, i12);
        }
    }

    private void j0(int i11) {
        this.G2.s0(i11);
        Rect rect = this.f18351j2;
        com.google.android.material.internal.d.a(this, this.f18340e, rect);
        this.G2.S(s(rect));
        v0();
        l();
        t0(i11);
    }

    private void k() {
        TextView textView = this.A;
        if (textView != null) {
            this.f18331a.addView(textView);
            this.A.setVisibility(0);
        }
    }

    private void k0() {
        if (this.f18362p != null) {
            EditText editText = this.f18340e;
            l0(editText == null ? null : editText.getText());
        }
    }

    private void l() {
        if (this.f18340e == null || this.f18336c2 != 1) {
            return;
        }
        if (!R()) {
            EditText editText = this.f18340e;
            editText.setPaddingRelative(editText.getPaddingStart(), (int) (this.G2.q() + this.f18337d), this.f18340e.getPaddingEnd(), getResources().getDimensionPixelSize(xr.e.E));
        } else if (ns.c.h(getContext())) {
            EditText editText2 = this.f18340e;
            editText2.setPaddingRelative(editText2.getPaddingStart(), getResources().getDimensionPixelSize(xr.e.H), this.f18340e.getPaddingEnd(), getResources().getDimensionPixelSize(xr.e.G));
        } else if (ns.c.g(getContext())) {
            EditText editText3 = this.f18340e;
            editText3.setPaddingRelative(editText3.getPaddingStart(), getResources().getDimensionPixelSize(xr.e.F), this.f18340e.getPaddingEnd(), getResources().getDimensionPixelSize(xr.e.E));
        }
    }

    private static void m0(@NonNull Context context, @NonNull TextView textView, int i11, int i12, boolean z11) {
        textView.setContentDescription(context.getString(z11 ? xr.j.f88004c : xr.j.f88003b, Integer.valueOf(i11), Integer.valueOf(i12)));
    }

    private void n() {
        qs.h hVar = this.f18368s1;
        if (hVar == null) {
            return;
        }
        qs.l lVarK = hVar.K();
        qs.l lVar = this.Z1;
        if (lVarK != lVar) {
            this.f18368s1.setShapeAppearanceModel(lVar);
        }
        if (x()) {
            this.f18368s1.s0(this.f18341e2, this.f18347h2);
        }
        int iR = r();
        this.f18349i2 = iR;
        this.f18368s1.i0(ColorStateList.valueOf(iR));
        o();
        s0();
    }

    private void n0() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f18362p;
        if (textView != null) {
            c0(textView, this.f18358n ? this.f18364q : this.f18366r);
            if (!this.f18358n && (colorStateList2 = this.F) != null) {
                this.f18362p.setTextColor(colorStateList2);
            }
            if (!this.f18358n || (colorStateList = this.H) == null) {
                return;
            }
            this.f18362p.setTextColor(colorStateList);
        }
    }

    private void o() {
        if (this.X1 == null || this.Y1 == null) {
            return;
        }
        if (y()) {
            this.X1.i0(this.f18340e.isFocused() ? ColorStateList.valueOf(this.f18372v2) : ColorStateList.valueOf(this.f18347h2));
            this.Y1.i0(ColorStateList.valueOf(this.f18347h2));
        }
        invalidate();
    }

    private void o0() {
        ColorStateList colorStateList;
        ColorStateList colorStateListG = this.L;
        if (colorStateListG == null) {
            colorStateListG = gs.a.g(getContext(), h0.a.f33126w);
        }
        EditText editText = this.f18340e;
        if (editText == null || editText.getTextCursorDrawable() == null) {
            return;
        }
        Drawable drawableMutate = f7.a.r(this.f18340e.getTextCursorDrawable()).mutate();
        if (S() && (colorStateList = this.M) != null) {
            colorStateListG = colorStateList;
        }
        drawableMutate.setTintList(colorStateListG);
    }

    private void p(@NonNull RectF rectF) {
        float f11 = rectF.left;
        int i11 = this.f18334b2;
        rectF.left = f11 - i11;
        rectF.right += i11;
    }

    private void q() {
        int i11 = this.f18336c2;
        if (i11 == 0) {
            this.f18368s1 = null;
            this.X1 = null;
            this.Y1 = null;
            return;
        }
        if (i11 == 1) {
            this.f18368s1 = new qs.h(this.Z1);
            this.X1 = new qs.h();
            this.Y1 = new qs.h();
        } else {
            if (i11 != 2) {
                throw new IllegalArgumentException(this.f18336c2 + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.N || (this.f18368s1 instanceof com.google.android.material.textfield.h)) {
                this.f18368s1 = new qs.h(this.Z1);
            } else {
                this.f18368s1 = com.google.android.material.textfield.h.E0(this.Z1);
            }
            this.X1 = null;
            this.Y1 = null;
        }
    }

    private int r() {
        return this.f18336c2 == 1 ? gs.a.i(gs.a.e(this, xr.c.f87848k, 0), this.f18349i2) : this.f18349i2;
    }

    private void r0() {
        this.f18340e.setBackground(getEditTextBoxBackground());
    }

    @NonNull
    private Rect s(@NonNull Rect rect) {
        if (this.f18340e == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f18353k2;
        boolean zL = com.google.android.material.internal.z.l(this);
        rect2.bottom = rect.bottom;
        int i11 = this.f18336c2;
        if (i11 == 1) {
            rect2.left = J(rect.left, zL);
            rect2.top = rect.top + this.f18339d2;
            rect2.right = K(rect.right, zL);
            return rect2;
        }
        if (i11 != 2) {
            rect2.left = J(rect.left, zL);
            rect2.top = getPaddingTop();
            rect2.right = K(rect.right, zL);
            return rect2;
        }
        rect2.left = rect.left + this.f18340e.getPaddingLeft();
        rect2.top = rect.top - w();
        rect2.right = rect.right - this.f18340e.getPaddingRight();
        return rect2;
    }

    private void setEditText(EditText editText) {
        if (this.f18340e != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f18340e = editText;
        int i11 = this.f18344g;
        if (i11 != -1) {
            setMinEms(i11);
        } else {
            setMinWidth(this.f18348i);
        }
        int i12 = this.f18346h;
        if (i12 != -1) {
            setMaxEms(i12);
        } else {
            setMaxWidth(this.f18350j);
        }
        this.W1 = false;
        V();
        setTextInputAccessibilityDelegate(new e(this));
        this.G2.p0(this.f18340e.getTypeface());
        this.G2.h0(this.f18340e.getTextSize());
        this.G2.d0(this.f18340e.getLetterSpacing());
        int gravity = this.f18340e.getGravity();
        this.G2.X((gravity & (-113)) | 48);
        this.G2.g0(gravity);
        this.E2 = editText.getMinimumHeight();
        this.f18340e.addTextChangedListener(new a(editText));
        if (this.f18370t2 == null) {
            this.f18370t2 = this.f18340e.getHintTextColors();
        }
        if (this.N) {
            if (TextUtils.isEmpty(this.Q)) {
                CharSequence hint = this.f18340e.getHint();
                this.f18342f = hint;
                setHint(hint);
                this.f18340e.setHint((CharSequence) null);
            }
            this.f18338d1 = true;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            o0();
        }
        if (this.f18362p != null) {
            l0(this.f18340e.getText());
        }
        q0();
        this.f18352k.f();
        this.f18333b.bringToFront();
        this.f18335c.bringToFront();
        D();
        this.f18335c.x0();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        x0(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.Q)) {
            return;
        }
        this.Q = charSequence;
        this.G2.n0(charSequence);
        if (this.F2) {
            return;
        }
        W();
    }

    private void setPlaceholderTextEnabled(boolean z11) {
        if (this.f18377y == z11) {
            return;
        }
        if (z11) {
            k();
        } else {
            a0();
            this.A = null;
        }
        this.f18377y = z11;
    }

    private int t(@NonNull Rect rect, @NonNull Rect rect2, float f11) {
        return U() ? (int) (rect2.top + f11) : rect.bottom - this.f18340e.getCompoundPaddingBottom();
    }

    private void t0(int i11) {
        if (this.f18340e == null) {
            return;
        }
        float fZ = this.G2.z();
        float height = 0.0f;
        if (this.f18374x != null) {
            TextPaint textPaint = new TextPaint(129);
            textPaint.set(this.A.getPaint());
            textPaint.setTextSize(this.A.getTextSize());
            textPaint.setTypeface(this.A.getTypeface());
            textPaint.setLetterSpacing(this.A.getLetterSpacing());
            try {
                height = StaticLayoutBuilderCompat.b(this.f18374x, textPaint, i11).g(getLayoutDirection() == 1).f(true).h(this.A.getLineSpacingExtra(), this.A.getLineSpacingMultiplier()).j(new com.google.android.material.internal.t() { // from class: com.google.android.material.textfield.c0
                    @Override // com.google.android.material.internal.t
                    public final void a(StaticLayout.Builder builder) {
                        builder.setBreakStrategy(this.f18394a.A.getBreakStrategy());
                    }
                }).a().getHeight() + (this.f18336c2 == 1 ? this.G2.q() + this.f18339d2 + this.f18337d : 0.0f);
            } catch (StaticLayoutBuilderCompat.StaticLayoutBuilderCompatException e11) {
                Log.e("TextInputLayout", e11.getCause().getMessage(), e11);
            }
        }
        float fMax = Math.max(fZ, height);
        if (this.f18340e.getMeasuredHeight() < fMax) {
            this.f18340e.setMinimumHeight(Math.round(fMax));
        }
    }

    private int u(@NonNull Rect rect, float f11) {
        if (U()) {
            return (int) (rect.centerY() - (f11 / 2.0f));
        }
        return (rect.top + this.f18340e.getCompoundPaddingTop()) - ((this.f18336c2 != 0 || R()) ? 0 : (int) (this.G2.A() / 2.0f));
    }

    private boolean u0() {
        int iMax;
        if (this.f18340e == null || this.f18340e.getMeasuredHeight() >= (iMax = Math.max(this.f18335c.getMeasuredHeight(), this.f18333b.getMeasuredHeight()))) {
            return false;
        }
        this.f18340e.setMinimumHeight(iMax);
        return true;
    }

    @NonNull
    private Rect v(@NonNull Rect rect) {
        if (this.f18340e == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f18353k2;
        float fA = R() ? this.G2.A() : this.G2.y() * this.G2.w();
        rect2.left = rect.left + this.f18340e.getCompoundPaddingLeft();
        rect2.top = u(rect, fA);
        rect2.right = rect.right - this.f18340e.getCompoundPaddingRight();
        rect2.bottom = t(rect, rect2, fA);
        return rect2;
    }

    private void v0() {
        if (this.f18336c2 != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f18331a.getLayoutParams();
            int iW = w();
            if (iW != layoutParams.topMargin) {
                layoutParams.topMargin = iW;
                this.f18331a.requestLayout();
            }
        }
    }

    private int w() {
        if (!this.N) {
            return 0;
        }
        int i11 = this.f18336c2;
        if (i11 == 0) {
            return (int) this.G2.q();
        }
        if (i11 != 2) {
            return 0;
        }
        return R() ? (int) (this.G2.q() / 2.0f) : Math.max(0, (int) (this.G2.q() - (this.G2.n() / 2.0f)));
    }

    private boolean x() {
        return this.f18336c2 == 2 && y();
    }

    private void x0(boolean z11, boolean z12) {
        ColorStateList colorStateList;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f18340e;
        boolean z13 = false;
        boolean z14 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f18340e;
        if (editText2 != null && editText2.hasFocus()) {
            z13 = true;
        }
        ColorStateList colorStateList2 = this.f18370t2;
        if (colorStateList2 != null) {
            this.G2.Q(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f18370t2;
            this.G2.Q(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.D2) : this.D2));
        } else if (d0()) {
            this.G2.Q(this.f18352k.r());
        } else if (this.f18358n && (textView = this.f18362p) != null) {
            this.G2.Q(textView.getTextColors());
        } else if (z13 && (colorStateList = this.f18371u2) != null) {
            this.G2.W(colorStateList);
        }
        if (z14 || !this.H2 || (isEnabled() && z13)) {
            if (z12 || this.F2) {
                A(z11);
                return;
            }
            return;
        }
        if (z12 || !this.F2) {
            G(z11);
        }
    }

    private boolean y() {
        return this.f18341e2 > -1 && this.f18347h2 != 0;
    }

    private void y0() {
        EditText editText;
        if (this.A == null || (editText = this.f18340e) == null) {
            return;
        }
        this.A.setGravity(editText.getGravity());
        this.A.setPadding(this.f18340e.getCompoundPaddingLeft(), this.f18340e.getCompoundPaddingTop(), this.f18340e.getCompoundPaddingRight(), this.f18340e.getCompoundPaddingBottom());
    }

    private void z() {
        if (C()) {
            ((com.google.android.material.textfield.h) this.f18368s1).G0();
        }
    }

    private void z0() {
        EditText editText = this.f18340e;
        A0(editText == null ? null : editText.getText());
    }

    void C0() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.f18368s1 == null || this.f18336c2 == 0) {
            return;
        }
        boolean z11 = false;
        boolean z12 = isFocused() || ((editText2 = this.f18340e) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.f18340e) != null && editText.isHovered())) {
            z11 = true;
        }
        if (!isEnabled()) {
            this.f18347h2 = this.D2;
        } else if (d0()) {
            if (this.f18379y2 != null) {
                B0(z12, z11);
            } else {
                this.f18347h2 = getErrorCurrentTextColors();
            }
        } else if (!this.f18358n || (textView = this.f18362p) == null) {
            if (z12) {
                this.f18347h2 = this.f18376x2;
            } else if (z11) {
                this.f18347h2 = this.f18373w2;
            } else {
                this.f18347h2 = this.f18372v2;
            }
        } else if (this.f18379y2 != null) {
            B0(z12, z11);
        } else {
            this.f18347h2 = textView.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            o0();
        }
        this.f18335c.I();
        Z();
        if (this.f18336c2 == 2) {
            int i11 = this.f18341e2;
            if (z12 && isEnabled()) {
                this.f18341e2 = this.f18345g2;
            } else {
                this.f18341e2 = this.f18343f2;
            }
            if (this.f18341e2 != i11) {
                X();
            }
        }
        if (this.f18336c2 == 1) {
            if (!isEnabled()) {
                this.f18349i2 = this.A2;
            } else if (z11 && !z12) {
                this.f18349i2 = this.C2;
            } else if (z12) {
                this.f18349i2 = this.B2;
            } else {
                this.f18349i2 = this.f18380z2;
            }
        }
        n();
    }

    public boolean N() {
        return this.f18335c.F();
    }

    public boolean O() {
        return this.f18352k.A();
    }

    public boolean P() {
        return this.f18352k.B();
    }

    final boolean Q() {
        return this.F2;
    }

    public boolean T() {
        return this.f18338d1;
    }

    public void Z() {
        this.f18333b.m();
    }

    @Override // android.view.ViewGroup
    public void addView(@NonNull View view, int i11, @NonNull ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i11, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f18331a.addView(view, layoutParams2);
        this.f18331a.setLayoutParams(layoutParams);
        v0();
        setEditText((EditText) view);
    }

    void c0(@NonNull TextView textView, int i11) {
        try {
            androidx.core.widget.m.m(textView, i11);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        androidx.core.widget.m.m(textView, h0.i.f33242c);
        textView.setTextColor(b7.a.d(getContext(), xr.d.f87866a));
    }

    boolean d0() {
        return this.f18352k.l();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(@NonNull ViewStructure viewStructure, int i11) {
        EditText editText = this.f18340e;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i11);
            return;
        }
        if (this.f18342f != null) {
            boolean z11 = this.f18338d1;
            this.f18338d1 = false;
            CharSequence hint = editText.getHint();
            this.f18340e.setHint(this.f18342f);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i11);
                return;
            } finally {
                this.f18340e.setHint(hint);
                this.f18338d1 = z11;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i11);
        onProvideAutofillVirtualStructure(viewStructure, i11);
        viewStructure.setChildCount(this.f18331a.getChildCount());
        for (int i12 = 0; i12 < this.f18331a.getChildCount(); i12++) {
            View childAt = this.f18331a.getChildAt(i12);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i12);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i11);
            if (childAt == this.f18340e) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(@NonNull SparseArray<Parcelable> sparseArray) {
        this.L2 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.L2 = false;
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        F(canvas);
        E(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.K2) {
            return;
        }
        this.K2 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        com.google.android.material.internal.b bVar = this.G2;
        boolean zM0 = bVar != null ? bVar.m0(drawableState) : false;
        if (this.f18340e != null) {
            w0(isLaidOut() && isEnabled());
        }
        q0();
        C0();
        if (zM0) {
            invalidate();
        }
        this.K2 = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f18340e;
        return editText != null ? editText.getBaseline() + getPaddingTop() + w() : super.getBaseline();
    }

    @NonNull
    qs.h getBoxBackground() {
        int i11 = this.f18336c2;
        if (i11 == 1 || i11 == 2) {
            return this.f18368s1;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f18349i2;
    }

    public int getBoxBackgroundMode() {
        return this.f18336c2;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f18339d2;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return com.google.android.material.internal.z.l(this) ? this.Z1.j().a(this.f18355l2) : this.Z1.l().a(this.f18355l2);
    }

    public float getBoxCornerRadiusBottomStart() {
        return com.google.android.material.internal.z.l(this) ? this.Z1.l().a(this.f18355l2) : this.Z1.j().a(this.f18355l2);
    }

    public float getBoxCornerRadiusTopEnd() {
        return com.google.android.material.internal.z.l(this) ? this.Z1.r().a(this.f18355l2) : this.Z1.t().a(this.f18355l2);
    }

    public float getBoxCornerRadiusTopStart() {
        return com.google.android.material.internal.z.l(this) ? this.Z1.t().a(this.f18355l2) : this.Z1.r().a(this.f18355l2);
    }

    public int getBoxStrokeColor() {
        return this.f18376x2;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f18379y2;
    }

    public int getBoxStrokeWidth() {
        return this.f18343f2;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f18345g2;
    }

    public int getCounterMaxLength() {
        return this.f18356m;
    }

    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.f18354l && this.f18358n && (textView = this.f18362p) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.H;
    }

    public ColorStateList getCounterTextColor() {
        return this.F;
    }

    public ColorStateList getCursorColor() {
        return this.L;
    }

    public ColorStateList getCursorErrorColor() {
        return this.M;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f18370t2;
    }

    public EditText getEditText() {
        return this.f18340e;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f18335c.l();
    }

    public Drawable getEndIconDrawable() {
        return this.f18335c.n();
    }

    public int getEndIconMinSize() {
        return this.f18335c.o();
    }

    public int getEndIconMode() {
        return this.f18335c.p();
    }

    @NonNull
    public ImageView.ScaleType getEndIconScaleType() {
        return this.f18335c.q();
    }

    @NonNull
    CheckableImageButton getEndIconView() {
        return this.f18335c.r();
    }

    public CharSequence getError() {
        if (this.f18352k.A()) {
            return this.f18352k.p();
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f18352k.n();
    }

    public CharSequence getErrorContentDescription() {
        return this.f18352k.o();
    }

    public int getErrorCurrentTextColors() {
        return this.f18352k.q();
    }

    public Drawable getErrorIconDrawable() {
        return this.f18335c.s();
    }

    public CharSequence getHelperText() {
        if (this.f18352k.B()) {
            return this.f18352k.s();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.f18352k.u();
    }

    public CharSequence getHint() {
        if (this.N) {
            return this.Q;
        }
        return null;
    }

    final float getHintCollapsedTextHeight() {
        return this.G2.q();
    }

    final int getHintCurrentCollapsedTextColor() {
        return this.G2.t();
    }

    public int getHintMaxLines() {
        return this.G2.x();
    }

    public ColorStateList getHintTextColor() {
        return this.f18371u2;
    }

    @NonNull
    public f getLengthCounter() {
        return this.f18360o;
    }

    public int getMaxEms() {
        return this.f18346h;
    }

    public int getMaxWidth() {
        return this.f18350j;
    }

    public int getMinEms() {
        return this.f18344g;
    }

    public int getMinWidth() {
        return this.f18348i;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f18335c.u();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f18335c.v();
    }

    public CharSequence getPlaceholderText() {
        if (this.f18377y) {
            return this.f18374x;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.C;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.B;
    }

    public CharSequence getPrefixText() {
        return this.f18333b.a();
    }

    public ColorStateList getPrefixTextColor() {
        return this.f18333b.b();
    }

    @NonNull
    public TextView getPrefixTextView() {
        return this.f18333b.d();
    }

    @NonNull
    public qs.l getShapeAppearanceModel() {
        return this.Z1;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f18333b.e();
    }

    public Drawable getStartIconDrawable() {
        return this.f18333b.f();
    }

    public int getStartIconMinSize() {
        return this.f18333b.g();
    }

    @NonNull
    public ImageView.ScaleType getStartIconScaleType() {
        return this.f18333b.h();
    }

    public CharSequence getSuffixText() {
        return this.f18335c.w();
    }

    public ColorStateList getSuffixTextColor() {
        return this.f18335c.x();
    }

    @NonNull
    public TextView getSuffixTextView() {
        return this.f18335c.z();
    }

    public Typeface getTypeface() {
        return this.f18357m2;
    }

    public void j(@NonNull g gVar) {
        this.f18363p2.add(gVar);
        if (this.f18340e != null) {
            gVar.a(this);
        }
    }

    void l0(Editable editable) {
        int iA = this.f18360o.a(editable);
        boolean z11 = this.f18358n;
        int i11 = this.f18356m;
        if (i11 == -1) {
            this.f18362p.setText(String.valueOf(iA));
            this.f18362p.setContentDescription(null);
            this.f18358n = false;
        } else {
            this.f18358n = iA > i11;
            m0(getContext(), this.f18362p, iA, this.f18356m, this.f18358n);
            if (z11 != this.f18358n) {
                n0();
            }
            this.f18362p.setText(m7.a.c().j(getContext().getString(xr.j.f88005d, Integer.valueOf(iA), Integer.valueOf(this.f18356m))));
        }
        if (this.f18340e == null || z11 == this.f18358n) {
            return;
        }
        w0(false);
        C0();
        q0();
    }

    void m(float f11) {
        if (this.G2.B() == f11) {
            return;
        }
        if (this.J2 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.J2 = valueAnimator;
            valueAnimator.setInterpolator(ls.j.g(getContext(), xr.c.S, yr.b.f91154b));
            this.J2.setDuration(ls.j.f(getContext(), xr.c.L, 167));
            this.J2.addUpdateListener(new d());
        }
        this.J2.setFloatValues(this.G2.B(), f11);
        this.J2.start();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.G2.L(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f18335c.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.M2 = false;
        boolean zU0 = u0();
        boolean zP0 = p0();
        if (zU0 || zP0) {
            this.f18340e.post(new Runnable() { // from class: com.google.android.material.textfield.a0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18391a.f18340e.requestLayout();
                }
            });
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        EditText editText = this.f18340e;
        if (editText != null) {
            Rect rect = this.f18351j2;
            com.google.android.material.internal.d.a(this, editText, rect);
            i0(rect);
            if (this.N) {
                this.G2.h0(this.f18340e.getTextSize());
                int gravity = this.f18340e.getGravity();
                this.G2.X((gravity & (-113)) | 48);
                this.G2.g0(gravity);
                this.G2.S(s(rect));
                this.G2.c0(v(rect));
                this.G2.N();
                if (!C() || this.F2) {
                    return;
                }
                W();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        if (!this.M2) {
            this.f18335c.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.M2 = true;
        }
        y0();
        this.f18335c.x0();
        if (R()) {
            return;
        }
        j0((this.f18340e.getMeasuredWidth() - this.f18340e.getCompoundPaddingLeft()) - this.f18340e.getCompoundPaddingRight());
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof i)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        i iVar = (i) parcelable;
        super.onRestoreInstanceState(iVar.a());
        setError(iVar.f18388c);
        if (iVar.f18389d) {
            post(new c());
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i11) {
        super.onRtlPropertiesChanged(i11);
        boolean z11 = i11 == 1;
        if (z11 != this.f18332a2) {
            float fA = this.Z1.r().a(this.f18355l2);
            float fA2 = this.Z1.t().a(this.f18355l2);
            qs.l lVarM = qs.l.a().C(this.Z1.s()).G(this.Z1.q()).t(this.Z1.k()).x(this.Z1.i()).D(fA2).H(fA).u(this.Z1.l().a(this.f18355l2)).y(this.Z1.j().a(this.f18355l2)).m();
            this.f18332a2 = z11;
            setShapeAppearanceModel(lVarM);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        i iVar = new i(super.onSaveInstanceState());
        if (d0()) {
            iVar.f18388c = getError();
        }
        iVar.f18389d = this.f18335c.E();
        return iVar;
    }

    boolean p0() {
        boolean z11;
        if (this.f18340e == null) {
            return false;
        }
        boolean z12 = true;
        if (f0()) {
            int measuredWidth = this.f18333b.getMeasuredWidth() - this.f18340e.getPaddingLeft();
            if (this.f18359n2 == null || this.f18361o2 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f18359n2 = colorDrawable;
                this.f18361o2 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] compoundDrawablesRelative = this.f18340e.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative[0];
            Drawable drawable2 = this.f18359n2;
            if (drawable != drawable2) {
                this.f18340e.setCompoundDrawablesRelative(drawable2, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                z11 = true;
            }
            z11 = false;
        } else {
            if (this.f18359n2 != null) {
                Drawable[] compoundDrawablesRelative2 = this.f18340e.getCompoundDrawablesRelative();
                this.f18340e.setCompoundDrawablesRelative(null, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
                this.f18359n2 = null;
                z11 = true;
            }
            z11 = false;
        }
        if (e0()) {
            int measuredWidth2 = this.f18335c.z().getMeasuredWidth() - this.f18340e.getPaddingRight();
            CheckableImageButton checkableImageButtonK = this.f18335c.k();
            if (checkableImageButtonK != null) {
                measuredWidth2 = measuredWidth2 + checkableImageButtonK.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) checkableImageButtonK.getLayoutParams()).getMarginStart();
            }
            Drawable[] compoundDrawablesRelative3 = this.f18340e.getCompoundDrawablesRelative();
            Drawable drawable3 = this.f18365q2;
            if (drawable3 != null && this.f18367r2 != measuredWidth2) {
                this.f18367r2 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                this.f18340e.setCompoundDrawablesRelative(compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], this.f18365q2, compoundDrawablesRelative3[3]);
                return true;
            }
            if (drawable3 == null) {
                ColorDrawable colorDrawable2 = new ColorDrawable();
                this.f18365q2 = colorDrawable2;
                this.f18367r2 = measuredWidth2;
                colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable4 = compoundDrawablesRelative3[2];
            Drawable drawable5 = this.f18365q2;
            if (drawable4 != drawable5) {
                this.f18369s2 = drawable4;
                this.f18340e.setCompoundDrawablesRelative(compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], drawable5, compoundDrawablesRelative3[3]);
                return true;
            }
        } else if (this.f18365q2 != null) {
            Drawable[] compoundDrawablesRelative4 = this.f18340e.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative4[2] == this.f18365q2) {
                this.f18340e.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], this.f18369s2, compoundDrawablesRelative4[3]);
            } else {
                z12 = z11;
            }
            this.f18365q2 = null;
            return z12;
        }
        return z11;
    }

    void q0() {
        Drawable background;
        TextView textView;
        EditText editText = this.f18340e;
        if (editText == null || this.f18336c2 != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (androidx.appcompat.widget.b0.a(background)) {
            background = background.mutate();
        }
        if (d0()) {
            background.setColorFilter(androidx.appcompat.widget.h.e(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.f18358n && (textView = this.f18362p) != null) {
            background.setColorFilter(androidx.appcompat.widget.h.e(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            f7.a.c(background);
            this.f18340e.refreshDrawableState();
        }
    }

    void s0() {
        EditText editText = this.f18340e;
        if (editText == null || this.f18368s1 == null) {
            return;
        }
        if ((this.W1 || editText.getBackground() == null) && this.f18336c2 != 0) {
            r0();
            this.W1 = true;
        }
    }

    public void setBoxBackgroundColor(int i11) {
        if (this.f18349i2 != i11) {
            this.f18349i2 = i11;
            this.f18380z2 = i11;
            this.B2 = i11;
            this.C2 = i11;
            n();
        }
    }

    public void setBoxBackgroundColorResource(int i11) {
        setBoxBackgroundColor(b7.a.d(getContext(), i11));
    }

    public void setBoxBackgroundColorStateList(@NonNull ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f18380z2 = defaultColor;
        this.f18349i2 = defaultColor;
        this.A2 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.B2 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.C2 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        n();
    }

    public void setBoxBackgroundMode(int i11) {
        if (i11 == this.f18336c2) {
            return;
        }
        this.f18336c2 = i11;
        if (this.f18340e != null) {
            V();
        }
    }

    public void setBoxCollapsedPaddingTop(int i11) {
        this.f18339d2 = i11;
    }

    public void setBoxCornerFamily(int i11) {
        this.Z1 = this.Z1.w().B(i11, this.Z1.r()).F(i11, this.Z1.t()).s(i11, this.Z1.j()).w(i11, this.Z1.l()).m();
        n();
    }

    public void setBoxCornerRadii(float f11, float f12, float f13, float f14) {
        boolean zL = com.google.android.material.internal.z.l(this);
        this.f18332a2 = zL;
        float f15 = zL ? f12 : f11;
        if (!zL) {
            f11 = f12;
        }
        float f16 = zL ? f14 : f13;
        if (!zL) {
            f13 = f14;
        }
        qs.h hVar = this.f18368s1;
        if (hVar != null && hVar.P() == f15 && this.f18368s1.Q() == f11 && this.f18368s1.x() == f16 && this.f18368s1.y() == f13) {
            return;
        }
        this.Z1 = this.Z1.w().D(f15).H(f11).u(f16).y(f13).m();
        n();
    }

    public void setBoxCornerRadiiResources(int i11, int i12, int i13, int i14) {
        setBoxCornerRadii(getContext().getResources().getDimension(i11), getContext().getResources().getDimension(i12), getContext().getResources().getDimension(i14), getContext().getResources().getDimension(i13));
    }

    public void setBoxStrokeColor(int i11) {
        if (this.f18376x2 != i11) {
            this.f18376x2 = i11;
            C0();
        }
    }

    public void setBoxStrokeColorStateList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f18372v2 = colorStateList.getDefaultColor();
            this.D2 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f18373w2 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f18376x2 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f18376x2 != colorStateList.getDefaultColor()) {
            this.f18376x2 = colorStateList.getDefaultColor();
        }
        C0();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f18379y2 != colorStateList) {
            this.f18379y2 = colorStateList;
            C0();
        }
    }

    public void setBoxStrokeWidth(int i11) {
        this.f18343f2 = i11;
        C0();
    }

    public void setBoxStrokeWidthFocused(int i11) {
        this.f18345g2 = i11;
        C0();
    }

    public void setBoxStrokeWidthFocusedResource(int i11) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i11));
    }

    public void setBoxStrokeWidthResource(int i11) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i11));
    }

    public void setCounterEnabled(boolean z11) {
        if (this.f18354l != z11) {
            if (z11) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.f18362p = appCompatTextView;
                appCompatTextView.setId(xr.g.f87947g0);
                Typeface typeface = this.f18357m2;
                if (typeface != null) {
                    this.f18362p.setTypeface(typeface);
                }
                this.f18362p.setMaxLines(1);
                this.f18352k.e(this.f18362p, 2);
                ((ViewGroup.MarginLayoutParams) this.f18362p.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(xr.e.f87915t0));
                n0();
                k0();
            } else {
                this.f18352k.C(this.f18362p, 2);
                this.f18362p = null;
            }
            this.f18354l = z11;
        }
    }

    public void setCounterMaxLength(int i11) {
        if (this.f18356m != i11) {
            if (i11 > 0) {
                this.f18356m = i11;
            } else {
                this.f18356m = -1;
            }
            if (this.f18354l) {
                k0();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i11) {
        if (this.f18364q != i11) {
            this.f18364q = i11;
            n0();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.H != colorStateList) {
            this.H = colorStateList;
            n0();
        }
    }

    public void setCounterTextAppearance(int i11) {
        if (this.f18366r != i11) {
            this.f18366r = i11;
            n0();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.F != colorStateList) {
            this.F = colorStateList;
            n0();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.L != colorStateList) {
            this.L = colorStateList;
            o0();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.M != colorStateList) {
            this.M = colorStateList;
            if (S()) {
                o0();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f18370t2 = colorStateList;
        this.f18371u2 = colorStateList;
        if (this.f18340e != null) {
            w0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        Y(this, z11);
        super.setEnabled(z11);
    }

    public void setEndIconActivated(boolean z11) {
        this.f18335c.N(z11);
    }

    public void setEndIconCheckable(boolean z11) {
        this.f18335c.O(z11);
    }

    public void setEndIconContentDescription(int i11) {
        this.f18335c.P(i11);
    }

    public void setEndIconDrawable(int i11) {
        this.f18335c.R(i11);
    }

    public void setEndIconMinSize(int i11) {
        this.f18335c.T(i11);
    }

    public void setEndIconMode(int i11) {
        this.f18335c.U(i11);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        this.f18335c.V(onClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f18335c.W(onLongClickListener);
    }

    public void setEndIconScaleType(@NonNull ImageView.ScaleType scaleType) {
        this.f18335c.X(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        this.f18335c.Y(colorStateList);
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        this.f18335c.Z(mode);
    }

    public void setEndIconVisible(boolean z11) {
        this.f18335c.a0(z11);
    }

    public void setError(CharSequence charSequence) {
        if (!this.f18352k.A()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.f18352k.w();
        } else {
            this.f18352k.Q(charSequence);
        }
    }

    public void setErrorAccessibilityLiveRegion(int i11) {
        this.f18352k.E(i11);
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.f18352k.F(charSequence);
    }

    public void setErrorEnabled(boolean z11) {
        this.f18352k.G(z11);
    }

    public void setErrorIconDrawable(int i11) {
        this.f18335c.b0(i11);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        this.f18335c.d0(onClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f18335c.e0(onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.f18335c.f0(colorStateList);
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        this.f18335c.g0(mode);
    }

    public void setErrorTextAppearance(int i11) {
        this.f18352k.H(i11);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.f18352k.I(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z11) {
        if (this.H2 != z11) {
            this.H2 = z11;
            w0(false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (P()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!P()) {
                setHelperTextEnabled(true);
            }
            this.f18352k.R(charSequence);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.f18352k.L(colorStateList);
    }

    public void setHelperTextEnabled(boolean z11) {
        this.f18352k.K(z11);
    }

    public void setHelperTextTextAppearance(int i11) {
        this.f18352k.J(i11);
    }

    public void setHint(CharSequence charSequence) {
        if (this.N) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z11) {
        this.I2 = z11;
    }

    public void setHintEnabled(boolean z11) {
        if (z11 != this.N) {
            this.N = z11;
            if (z11) {
                CharSequence hint = this.f18340e.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.Q)) {
                        setHint(hint);
                    }
                    this.f18340e.setHint((CharSequence) null);
                }
                this.f18338d1 = true;
            } else {
                this.f18338d1 = false;
                if (!TextUtils.isEmpty(this.Q) && TextUtils.isEmpty(this.f18340e.getHint())) {
                    this.f18340e.setHint(this.Q);
                }
                setHintInternal(null);
            }
            if (this.f18340e != null) {
                v0();
            }
        }
    }

    public void setHintMaxLines(int i11) {
        this.G2.T(i11);
        this.G2.e0(i11);
        requestLayout();
    }

    public void setHintTextAppearance(int i11) {
        this.G2.U(i11);
        this.f18371u2 = this.G2.p();
        if (this.f18340e != null) {
            w0(false);
            v0();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f18371u2 != colorStateList) {
            if (this.f18370t2 == null) {
                this.G2.W(colorStateList);
            }
            this.f18371u2 = colorStateList;
            if (this.f18340e != null) {
                w0(false);
            }
        }
    }

    public void setLengthCounter(@NonNull f fVar) {
        this.f18360o = fVar;
    }

    public void setMaxEms(int i11) {
        this.f18346h = i11;
        EditText editText = this.f18340e;
        if (editText == null || i11 == -1) {
            return;
        }
        editText.setMaxEms(i11);
    }

    public void setMaxWidth(int i11) {
        this.f18350j = i11;
        EditText editText = this.f18340e;
        if (editText == null || i11 == -1) {
            return;
        }
        editText.setMaxWidth(i11);
    }

    public void setMaxWidthResource(int i11) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i11));
    }

    public void setMinEms(int i11) {
        this.f18344g = i11;
        EditText editText = this.f18340e;
        if (editText == null || i11 == -1) {
            return;
        }
        editText.setMinEms(i11);
    }

    public void setMinWidth(int i11) {
        this.f18348i = i11;
        EditText editText = this.f18340e;
        if (editText == null || i11 == -1) {
            return;
        }
        editText.setMinWidth(i11);
    }

    public void setMinWidthResource(int i11) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i11));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i11) {
        this.f18335c.i0(i11);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i11) {
        this.f18335c.k0(i11);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z11) {
        this.f18335c.m0(z11);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.f18335c.n0(colorStateList);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.f18335c.o0(mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.A == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.A = appCompatTextView;
            appCompatTextView.setId(xr.g.f87953j0);
            this.A.setImportantForAccessibility(1);
            this.A.setAccessibilityLiveRegion(1);
            la.c cVarB = B();
            this.D = cVarB;
            cVarB.y0(67L);
            this.E = B();
            setPlaceholderTextAppearance(this.C);
            setPlaceholderTextColor(this.B);
            ViewCompat.j0(this.A, new b());
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f18377y) {
                setPlaceholderTextEnabled(true);
            }
            this.f18374x = charSequence;
        }
        z0();
    }

    public void setPlaceholderTextAppearance(int i11) {
        this.C = i11;
        TextView textView = this.A;
        if (textView != null) {
            androidx.core.widget.m.m(textView, i11);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.B != colorStateList) {
            this.B = colorStateList;
            TextView textView = this.A;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.f18333b.n(charSequence);
    }

    public void setPrefixTextAppearance(int i11) {
        this.f18333b.o(i11);
    }

    public void setPrefixTextColor(@NonNull ColorStateList colorStateList) {
        this.f18333b.p(colorStateList);
    }

    public void setShapeAppearanceModel(@NonNull qs.l lVar) {
        qs.h hVar = this.f18368s1;
        if (hVar == null || hVar.K() == lVar) {
            return;
        }
        this.Z1 = lVar;
        n();
    }

    public void setStartIconCheckable(boolean z11) {
        this.f18333b.q(z11);
    }

    public void setStartIconContentDescription(int i11) {
        setStartIconContentDescription(i11 != 0 ? getResources().getText(i11) : null);
    }

    public void setStartIconDrawable(int i11) {
        setStartIconDrawable(i11 != 0 ? i0.a.b(getContext(), i11) : null);
    }

    public void setStartIconMinSize(int i11) {
        this.f18333b.t(i11);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        this.f18333b.u(onClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f18333b.v(onLongClickListener);
    }

    public void setStartIconScaleType(@NonNull ImageView.ScaleType scaleType) {
        this.f18333b.w(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        this.f18333b.x(colorStateList);
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        this.f18333b.y(mode);
    }

    public void setStartIconVisible(boolean z11) {
        this.f18333b.z(z11);
    }

    public void setSuffixText(CharSequence charSequence) {
        this.f18335c.p0(charSequence);
    }

    public void setSuffixTextAppearance(int i11) {
        this.f18335c.q0(i11);
    }

    public void setSuffixTextColor(@NonNull ColorStateList colorStateList) {
        this.f18335c.r0(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(e eVar) {
        EditText editText = this.f18340e;
        if (editText != null) {
            ViewCompat.j0(editText, eVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f18357m2) {
            this.f18357m2 = typeface;
            this.G2.p0(typeface);
            this.f18352k.N(typeface);
            TextView textView = this.f18362p;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    void w0(boolean z11) {
        x0(z11, false);
    }

    public TextInputLayout(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, xr.c.f87849k0);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        this.f18335c.Q(charSequence);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.f18335c.S(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f18335c.c0(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f18335c.j0(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f18335c.l0(drawable);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        this.f18333b.r(charSequence);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f18333b.s(drawable);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextInputLayout(@NonNull Context context, AttributeSet attributeSet, int i11) {
        int i12 = N2;
        super(ts.a.d(context, attributeSet, i11, i12), attributeSet, i11);
        this.f18344g = -1;
        this.f18346h = -1;
        this.f18348i = -1;
        this.f18350j = -1;
        this.f18352k = new u(this);
        this.f18360o = new f() { // from class: com.google.android.material.textfield.b0
            @Override // com.google.android.material.textfield.TextInputLayout.f
            public final int a(Editable editable) {
                return TextInputLayout.c(editable);
            }
        };
        this.f18351j2 = new Rect();
        this.f18353k2 = new Rect();
        this.f18355l2 = new RectF();
        this.f18363p2 = new LinkedHashSet<>();
        com.google.android.material.internal.b bVar = new com.google.android.material.internal.b(this);
        this.G2 = bVar;
        this.M2 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f18331a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        TimeInterpolator timeInterpolator = yr.b.f91153a;
        bVar.o0(timeInterpolator);
        bVar.l0(timeInterpolator);
        bVar.X(8388659);
        int[] iArr = xr.l.P6;
        int i13 = xr.l.f88181m7;
        int i14 = xr.l.f88161k7;
        int i15 = xr.l.E7;
        int i16 = xr.l.J7;
        int i17 = xr.l.O7;
        s0 s0VarJ = com.google.android.material.internal.w.j(context2, attributeSet, iArr, i11, i12, i13, i14, i15, i16, i17);
        z zVar = new z(this, s0VarJ);
        this.f18333b = zVar;
        this.N = s0VarJ.a(xr.l.M7, true);
        setHint(s0VarJ.p(xr.l.U6));
        this.I2 = s0VarJ.a(xr.l.L7, true);
        this.H2 = s0VarJ.a(xr.l.G7, true);
        int i18 = xr.l.W6;
        if (s0VarJ.s(i18)) {
            setMinEms(s0VarJ.k(i18, -1));
        } else {
            int i19 = xr.l.T6;
            if (s0VarJ.s(i19)) {
                setMinWidth(s0VarJ.f(i19, -1));
            }
        }
        int i21 = xr.l.V6;
        if (s0VarJ.s(i21)) {
            setMaxEms(s0VarJ.k(i21, -1));
        } else {
            int i22 = xr.l.S6;
            if (s0VarJ.s(i22)) {
                setMaxWidth(s0VarJ.f(i22, -1));
            }
        }
        this.Z1 = qs.l.e(context2, attributeSet, i11, i12).m();
        this.f18334b2 = context2.getResources().getDimensionPixelOffset(xr.e.f87909q0);
        this.f18339d2 = s0VarJ.e(xr.l.Z6, 0);
        this.f18337d = getResources().getDimensionPixelSize(xr.e.f87917v);
        this.f18343f2 = s0VarJ.f(xr.l.f88121g7, context2.getResources().getDimensionPixelSize(xr.e.f87911r0));
        this.f18345g2 = s0VarJ.f(xr.l.f88131h7, context2.getResources().getDimensionPixelSize(xr.e.f87913s0));
        this.f18341e2 = this.f18343f2;
        float fD = s0VarJ.d(xr.l.f88091d7, -1.0f);
        float fD2 = s0VarJ.d(xr.l.f88081c7, -1.0f);
        float fD3 = s0VarJ.d(xr.l.f88061a7, -1.0f);
        float fD4 = s0VarJ.d(xr.l.f88071b7, -1.0f);
        l.b bVarW = this.Z1.w();
        if (fD >= 0.0f) {
            bVarW.D(fD);
        }
        if (fD2 >= 0.0f) {
            bVarW.H(fD2);
        }
        if (fD3 >= 0.0f) {
            bVarW.y(fD3);
        }
        if (fD4 >= 0.0f) {
            bVarW.u(fD4);
        }
        this.Z1 = bVarW.m();
        ColorStateList colorStateListB = ns.c.b(context2, s0VarJ, xr.l.X6);
        if (colorStateListB != null) {
            int defaultColor = colorStateListB.getDefaultColor();
            this.f18380z2 = defaultColor;
            this.f18349i2 = defaultColor;
            if (colorStateListB.isStateful()) {
                this.A2 = colorStateListB.getColorForState(new int[]{-16842910}, -1);
                this.B2 = colorStateListB.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.C2 = colorStateListB.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.B2 = this.f18380z2;
                ColorStateList colorStateListA = i0.a.a(context2, xr.d.f87872g);
                this.A2 = colorStateListA.getColorForState(new int[]{-16842910}, -1);
                this.C2 = colorStateListA.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f18349i2 = 0;
            this.f18380z2 = 0;
            this.A2 = 0;
            this.B2 = 0;
            this.C2 = 0;
        }
        int i23 = xr.l.R6;
        if (s0VarJ.s(i23)) {
            ColorStateList colorStateListC = s0VarJ.c(i23);
            this.f18371u2 = colorStateListC;
            this.f18370t2 = colorStateListC;
        }
        int i24 = xr.l.f88101e7;
        ColorStateList colorStateListB2 = ns.c.b(context2, s0VarJ, i24);
        this.f18376x2 = s0VarJ.b(i24, 0);
        this.f18372v2 = b7.a.d(context2, xr.d.f87873h);
        this.D2 = b7.a.d(context2, xr.d.f87874i);
        this.f18373w2 = b7.a.d(context2, xr.d.f87875j);
        if (colorStateListB2 != null) {
            setBoxStrokeColorStateList(colorStateListB2);
        }
        int i25 = xr.l.f88111f7;
        if (s0VarJ.s(i25)) {
            setBoxStrokeErrorColor(ns.c.b(context2, s0VarJ, i25));
        }
        if (s0VarJ.n(i17, -1) != -1) {
            setHintTextAppearance(s0VarJ.n(i17, 0));
        }
        this.L = s0VarJ.c(xr.l.f88201o7);
        this.M = s0VarJ.c(xr.l.f88211p7);
        int iN = s0VarJ.n(i15, 0);
        CharSequence charSequenceP = s0VarJ.p(xr.l.f88302z7);
        int iK = s0VarJ.k(xr.l.f88293y7, 1);
        boolean zA = s0VarJ.a(xr.l.A7, false);
        int iN2 = s0VarJ.n(i16, 0);
        boolean zA2 = s0VarJ.a(xr.l.I7, false);
        CharSequence charSequenceP2 = s0VarJ.p(xr.l.H7);
        int iN3 = s0VarJ.n(xr.l.W7, 0);
        CharSequence charSequenceP3 = s0VarJ.p(xr.l.V7);
        boolean zA3 = s0VarJ.a(xr.l.f88141i7, false);
        setCounterMaxLength(s0VarJ.k(xr.l.f88151j7, -1));
        this.f18366r = s0VarJ.n(i13, 0);
        this.f18364q = s0VarJ.n(i14, 0);
        setBoxBackgroundMode(s0VarJ.k(xr.l.Y6, 0));
        setErrorContentDescription(charSequenceP);
        setErrorAccessibilityLiveRegion(iK);
        setCounterOverflowTextAppearance(this.f18364q);
        setHelperTextTextAppearance(iN2);
        setErrorTextAppearance(iN);
        setCounterTextAppearance(this.f18366r);
        setPlaceholderText(charSequenceP3);
        setPlaceholderTextAppearance(iN3);
        int i26 = xr.l.F7;
        if (s0VarJ.s(i26)) {
            setErrorTextColor(s0VarJ.c(i26));
        }
        int i27 = xr.l.K7;
        if (s0VarJ.s(i27)) {
            setHelperTextColor(s0VarJ.c(i27));
        }
        int i28 = xr.l.P7;
        if (s0VarJ.s(i28)) {
            setHintTextColor(s0VarJ.c(i28));
        }
        int i29 = xr.l.f88191n7;
        if (s0VarJ.s(i29)) {
            setCounterTextColor(s0VarJ.c(i29));
        }
        int i31 = xr.l.f88171l7;
        if (s0VarJ.s(i31)) {
            setCounterOverflowTextColor(s0VarJ.c(i31));
        }
        int i32 = xr.l.X7;
        if (s0VarJ.s(i32)) {
            setPlaceholderTextColor(s0VarJ.c(i32));
        }
        r rVar = new r(this, s0VarJ);
        this.f18335c = rVar;
        boolean zA4 = s0VarJ.a(xr.l.Q6, true);
        setHintMaxLines(s0VarJ.k(xr.l.N7, 1));
        s0VarJ.x();
        setImportantForAccessibility(2);
        if (Build.VERSION.SDK_INT >= 26) {
            setImportantForAutofill(1);
        }
        frameLayout.addView(zVar);
        frameLayout.addView(rVar);
        addView(frameLayout);
        setEnabled(zA4);
        setHelperTextEnabled(zA2);
        setErrorEnabled(zA);
        setCounterEnabled(zA3);
        setHelperText(charSequenceP2);
    }

    public void setHint(int i11) {
        setHint(i11 != 0 ? getResources().getText(i11) : null);
    }

    class a implements TextWatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f18381a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EditText f18382b;

        a(EditText editText) {
            this.f18382b = editText;
            this.f18381a = editText.getLineCount();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@NonNull Editable editable) {
            TextInputLayout.this.w0(!r0.L2);
            TextInputLayout textInputLayout = TextInputLayout.this;
            if (textInputLayout.f18354l) {
                textInputLayout.l0(editable);
            }
            if (TextInputLayout.this.f18377y) {
                TextInputLayout.this.A0(editable);
            }
            int lineCount = this.f18382b.getLineCount();
            int i11 = this.f18381a;
            if (lineCount != i11) {
                if (lineCount < i11) {
                    int minimumHeight = this.f18382b.getMinimumHeight();
                    int i12 = TextInputLayout.this.E2;
                    if (minimumHeight != i12) {
                        this.f18382b.setMinimumHeight(i12);
                    }
                }
                this.f18381a = lineCount;
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
