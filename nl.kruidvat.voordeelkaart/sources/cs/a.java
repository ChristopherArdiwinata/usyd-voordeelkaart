package cs;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.s0;
import com.google.android.material.internal.w;
import com.google.android.material.internal.z;
import java.util.Iterator;
import java.util.LinkedHashSet;
import xr.f;
import xr.g;
import xr.j;
import xr.k;
import xr.l;

/* JADX INFO: compiled from: MaterialCheckBox.java */
/* JADX INFO: loaded from: classes4.dex */
public class a extends AppCompatCheckBox {
    private static final int E = k.f88045s;
    private static final int[] F = {xr.c.f87841g0};
    private static final int[] H;
    private static final int[][] L;
    private static final int M;
    private CharSequence A;
    private CompoundButton.OnCheckedChangeListener B;
    private final androidx.vectordrawable.graphics.drawable.c C;
    private final androidx.vectordrawable.graphics.drawable.b D;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final LinkedHashSet<c> f22695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final LinkedHashSet<b> f22696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ColorStateList f22697g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f22698h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f22699i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f22700j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CharSequence f22701k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Drawable f22702l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Drawable f22703m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f22704n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ColorStateList f22705o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ColorStateList f22706p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private PorterDuff.Mode f22707q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f22708r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int[] f22709x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f22710y;

    /* JADX INFO: renamed from: cs.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MaterialCheckBox.java */
    class C0299a extends androidx.vectordrawable.graphics.drawable.b {
        C0299a() {
        }

        @Override // androidx.vectordrawable.graphics.drawable.b
        public void b(Drawable drawable) {
            super.b(drawable);
            ColorStateList colorStateList = a.this.f22705o;
            if (colorStateList != null) {
                drawable.setTintList(colorStateList);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.b
        public void c(Drawable drawable) {
            super.c(drawable);
            a aVar = a.this;
            ColorStateList colorStateList = aVar.f22705o;
            if (colorStateList != null) {
                drawable.setTint(colorStateList.getColorForState(aVar.f22709x, a.this.f22705o.getDefaultColor()));
            }
        }
    }

    /* JADX INFO: compiled from: MaterialCheckBox.java */
    public interface b {
        void a(@NonNull a aVar, int i11);
    }

    /* JADX INFO: compiled from: MaterialCheckBox.java */
    public interface c {
        void a(@NonNull a aVar, boolean z11);
    }

    /* JADX INFO: compiled from: MaterialCheckBox.java */
    static class d extends View.BaseSavedState {

        @NonNull
        public static final Parcelable.Creator<d> CREATOR = new C0300a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f22712a;

        /* JADX INFO: renamed from: cs.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MaterialCheckBox.java */
        class C0300a implements Parcelable.Creator<d> {
            C0300a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d createFromParcel(Parcel parcel) {
                return new d(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public d[] newArray(int i11) {
                return new d[i11];
            }
        }

        /* synthetic */ d(Parcel parcel, C0299a c0299a) {
            this(parcel);
        }

        @NonNull
        private String a() {
            int i11 = this.f22712a;
            return i11 != 1 ? i11 != 2 ? "unchecked" : "indeterminate" : "checked";
        }

        @NonNull
        public String toString() {
            return "MaterialCheckBox.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " CheckedState=" + a() + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeValue(Integer.valueOf(this.f22712a));
        }

        d(Parcelable parcelable) {
            super(parcelable);
        }

        private d(Parcel parcel) {
            super(parcel);
            this.f22712a = ((Integer) parcel.readValue(getClass().getClassLoader())).intValue();
        }
    }

    static {
        int i11 = xr.c.f87839f0;
        H = new int[]{i11};
        L = new int[][]{new int[]{R.attr.state_enabled, i11}, new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
        M = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    }

    public a(Context context) {
        this(context, null);
    }

    private boolean c(s0 s0Var) {
        return s0Var.n(l.f88198o4, 0) == M && s0Var.n(l.f88208p4, 0) == 0;
    }

    private void e() {
        this.f22702l = com.google.android.material.drawable.c.c(this.f22702l, this.f22705o, androidx.core.widget.c.c(this));
        this.f22703m = com.google.android.material.drawable.c.c(this.f22703m, this.f22706p, this.f22707q);
        g();
        h();
        super.setButtonDrawable(com.google.android.material.drawable.c.a(this.f22702l, this.f22703m));
        refreshDrawableState();
    }

    private void f() {
        if (Build.VERSION.SDK_INT < 30 || this.A != null) {
            return;
        }
        super.setStateDescription(getButtonStateDescription());
    }

    private void g() {
        androidx.vectordrawable.graphics.drawable.c cVar;
        if (this.f22704n) {
            androidx.vectordrawable.graphics.drawable.c cVar2 = this.C;
            if (cVar2 != null) {
                cVar2.f(this.D);
                this.C.b(this.D);
            }
            Drawable drawable = this.f22702l;
            if (!(drawable instanceof AnimatedStateListDrawable) || (cVar = this.C) == null) {
                return;
            }
            int i11 = g.f87936b;
            int i12 = g.f87961n0;
            ((AnimatedStateListDrawable) drawable).addTransition(i11, i12, cVar, false);
            ((AnimatedStateListDrawable) this.f22702l).addTransition(g.f87952j, i12, this.C, false);
        }
    }

    @NonNull
    private String getButtonStateDescription() {
        int i11 = this.f22708r;
        return i11 == 1 ? getResources().getString(j.f88009h) : i11 == 0 ? getResources().getString(j.f88011j) : getResources().getString(j.f88010i);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f22697g == null) {
            int[][] iArr = L;
            int[] iArr2 = new int[iArr.length];
            int iD = gs.a.d(this, h0.a.f33126w);
            int iD2 = gs.a.d(this, h0.a.f33129z);
            int iD3 = gs.a.d(this, xr.c.f87848k);
            int iD4 = gs.a.d(this, xr.c.f87842h);
            iArr2[0] = gs.a.j(iD3, iD2, 1.0f);
            iArr2[1] = gs.a.j(iD3, iD, 1.0f);
            iArr2[2] = gs.a.j(iD3, iD4, 0.54f);
            iArr2[3] = gs.a.j(iD3, iD4, 0.38f);
            iArr2[4] = gs.a.j(iD3, iD4, 0.38f);
            this.f22697g = new ColorStateList(iArr, iArr2);
        }
        return this.f22697g;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f22705o;
        return colorStateList != null ? colorStateList : super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    private void h() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable = this.f22702l;
        if (drawable != null && (colorStateList2 = this.f22705o) != null) {
            drawable.setTintList(colorStateList2);
        }
        Drawable drawable2 = this.f22703m;
        if (drawable2 == null || (colorStateList = this.f22706p) == null) {
            return;
        }
        drawable2.setTintList(colorStateList);
    }

    public boolean d() {
        return this.f22700j;
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f22702l;
    }

    public Drawable getButtonIconDrawable() {
        return this.f22703m;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f22706p;
    }

    @NonNull
    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f22707q;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f22705o;
    }

    public int getCheckedState() {
        return this.f22708r;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f22701k;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public boolean isChecked() {
        return this.f22708r == 1;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f22698h && this.f22705o == null && this.f22706p == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i11) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, F);
        }
        if (d()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, H);
        }
        this.f22709x = com.google.android.material.drawable.c.e(iArrOnCreateDrawableState);
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        Drawable drawableA;
        if (!this.f22699i || !TextUtils.isEmpty(getText()) || (drawableA = androidx.core.widget.c.a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - drawableA.getIntrinsicWidth()) / 2) * (z.l(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = drawableA.getBounds();
            getBackground().setHotspotBounds(bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && d()) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f22701k));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        d dVar = (d) parcelable;
        super.onRestoreInstanceState(dVar.getSuperState());
        setCheckedState(dVar.f22712a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        d dVar = new d(super.onSaveInstanceState());
        dVar.f22712a = getCheckedState();
        return dVar;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(int i11) {
        setButtonDrawable(i0.a.b(getContext(), i11));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.f22703m = drawable;
        e();
    }

    public void setButtonIconDrawableResource(int i11) {
        setButtonIconDrawable(i0.a.b(getContext(), i11));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f22706p == colorStateList) {
            return;
        }
        this.f22706p = colorStateList;
        e();
    }

    public void setButtonIconTintMode(@NonNull PorterDuff.Mode mode) {
        if (this.f22707q == mode) {
            return;
        }
        this.f22707q = mode;
        e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f22705o == colorStateList) {
            return;
        }
        this.f22705o = colorStateList;
        e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        e();
    }

    public void setCenterIfNoTextEnabled(boolean z11) {
        this.f22699i = z11;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z11) {
        setCheckedState(z11 ? 1 : 0);
    }

    public void setCheckedState(int i11) {
        AutofillManager autofillManagerA;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f22708r != i11) {
            this.f22708r = i11;
            super.setChecked(i11 == 1);
            refreshDrawableState();
            f();
            if (this.f22710y) {
                return;
            }
            this.f22710y = true;
            LinkedHashSet<b> linkedHashSet = this.f22696f;
            if (linkedHashSet != null) {
                Iterator<b> it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    it.next().a(this, this.f22708r);
                }
            }
            if (this.f22708r != 2 && (onCheckedChangeListener = this.B) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            if (Build.VERSION.SDK_INT >= 26 && (autofillManagerA = p4.b.a(getContext().getSystemService(p4.a.a()))) != null) {
                autofillManagerA.notifyValueChanged(this);
            }
            this.f22710y = false;
        }
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f22701k = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i11) {
        setErrorAccessibilityLabel(i11 != 0 ? getResources().getText(i11) : null);
    }

    public void setErrorShown(boolean z11) {
        if (this.f22700j == z11) {
            return;
        }
        this.f22700j = z11;
        refreshDrawableState();
        Iterator<c> it = this.f22695e.iterator();
        while (it.hasNext()) {
            it.next().a(this, this.f22700j);
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.B = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.A = charSequence;
        if (charSequence == null) {
            f();
        } else {
            super.setStateDescription(charSequence);
        }
    }

    public void setUseMaterialThemeColors(boolean z11) {
        this.f22698h = z11;
        if (z11) {
            androidx.core.widget.c.d(this, getMaterialThemeColorsTintList());
        } else {
            androidx.core.widget.c.d(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, h0.a.f33122s);
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f22702l = drawable;
        this.f22704n = false;
        e();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context, AttributeSet attributeSet, int i11) {
        int i12 = E;
        super(ts.a.d(context, attributeSet, i11, i12), attributeSet, i11);
        this.f22695e = new LinkedHashSet<>();
        this.f22696f = new LinkedHashSet<>();
        this.C = androidx.vectordrawable.graphics.drawable.c.a(getContext(), f.f87929h);
        this.D = new C0299a();
        Context context2 = getContext();
        this.f22702l = androidx.core.widget.c.a(this);
        this.f22705o = getSuperButtonTintList();
        setSupportButtonTintList(null);
        s0 s0VarJ = w.j(context2, attributeSet, l.f88188n4, i11, i12, new int[0]);
        this.f22703m = s0VarJ.g(l.f88218q4);
        if (this.f22702l != null && w.g(context2) && c(s0VarJ)) {
            super.setButtonDrawable((Drawable) null);
            this.f22702l = i0.a.b(context2, f.f87928g);
            this.f22704n = true;
            if (this.f22703m == null) {
                this.f22703m = i0.a.b(context2, f.f87930i);
            }
        }
        this.f22706p = ns.c.b(context2, s0VarJ, l.f88227r4);
        this.f22707q = z.m(s0VarJ.k(l.f88236s4, -1), PorterDuff.Mode.SRC_IN);
        this.f22698h = s0VarJ.a(l.f88281x4, false);
        this.f22699i = s0VarJ.a(l.f88245t4, true);
        this.f22700j = s0VarJ.a(l.f88272w4, false);
        this.f22701k = s0VarJ.p(l.f88263v4);
        int i13 = l.f88254u4;
        if (s0VarJ.s(i13)) {
            setCheckedState(s0VarJ.k(i13, 0));
        }
        s0VarJ.x();
        e();
    }
}
