package com.google.android.material.textfield;

import android.R;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Filterable;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.f0;
import java.util.List;

/* JADX INFO: compiled from: MaterialAutoCompleteTextView.java */
/* JADX INFO: loaded from: classes4.dex */
public class v extends AppCompatAutoCompleteTextView {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final f0 f18495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AccessibilityManager f18496f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final Rect f18497g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f18498h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f18499i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ColorStateList f18500j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f18501k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ColorStateList f18502l;

    /* JADX INFO: compiled from: MaterialAutoCompleteTextView.java */
    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            v vVar = v.this;
            Object objU = i11 < 0 ? vVar.f18495e.u() : vVar.getAdapter().getItem(i11);
            v vVar2 = v.this;
            vVar2.setText(vVar2.convertSelectionToString(objU), false);
            AdapterView.OnItemClickListener onItemClickListener = v.this.getOnItemClickListener();
            if (onItemClickListener != null) {
                if (view == null || i11 < 0) {
                    view = v.this.f18495e.x();
                    i11 = v.this.f18495e.w();
                    j11 = v.this.f18495e.v();
                }
                onItemClickListener.onItemClick(v.this.f18495e.o(), view, i11, j11);
            }
            v.this.f18495e.dismiss();
        }
    }

    /* JADX INFO: compiled from: MaterialAutoCompleteTextView.java */
    private class b<T> extends ArrayAdapter<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ColorStateList f18504a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ColorStateList f18505b;

        b(@NonNull Context context, int i11, @NonNull String[] strArr) {
            super(context, i11, strArr);
            f();
        }

        private ColorStateList a() {
            if (!c() || !d()) {
                return null;
            }
            int[] iArr = {R.attr.state_hovered, -16842919};
            int[] iArr2 = {R.attr.state_selected, -16842919};
            int colorForState = v.this.f18502l.getColorForState(iArr2, 0);
            int colorForState2 = v.this.f18502l.getColorForState(iArr, 0);
            return new ColorStateList(new int[][]{iArr2, iArr, new int[0]}, new int[]{gs.a.i(v.this.f18501k, colorForState), gs.a.i(v.this.f18501k, colorForState2), v.this.f18501k});
        }

        private Drawable b() {
            if (!c()) {
                return null;
            }
            ColorDrawable colorDrawable = new ColorDrawable(v.this.f18501k);
            if (this.f18505b == null) {
                return colorDrawable;
            }
            colorDrawable.setTintList(this.f18504a);
            return new RippleDrawable(this.f18505b, colorDrawable, null);
        }

        private boolean c() {
            return v.this.f18501k != 0;
        }

        private boolean d() {
            return v.this.f18502l != null;
        }

        private ColorStateList e() {
            if (!d()) {
                return null;
            }
            int[] iArr = {R.attr.state_pressed};
            return new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{v.this.f18502l.getColorForState(iArr, 0), 0});
        }

        void f() {
            this.f18505b = e();
            this.f18504a = a();
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i11, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i11, view, viewGroup);
            if (view2 instanceof TextView) {
                TextView textView = (TextView) view2;
                textView.setBackground(v.this.getText().toString().contentEquals(textView.getText()) ? b() : null);
            }
            return view2;
        }
    }

    public v(@NonNull Context context) {
        this(context, null);
    }

    private TextInputLayout f() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    private boolean g() {
        return i() || h();
    }

    private boolean h() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager = this.f18496f;
        if (accessibilityManager != null && accessibilityManager.isEnabled() && (enabledAccessibilityServiceList = this.f18496f.getEnabledAccessibilityServiceList(16)) != null) {
            for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
                if (accessibilityServiceInfo.getSettingsActivityName() != null && accessibilityServiceInfo.getSettingsActivityName().contains("SwitchAccess")) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean i() {
        AccessibilityManager accessibilityManager = this.f18496f;
        return accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled();
    }

    private int j() {
        ListAdapter adapter = getAdapter();
        TextInputLayout textInputLayoutF = f();
        int i11 = 0;
        if (adapter == null || textInputLayoutF == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMin = Math.min(adapter.getCount(), Math.max(0, this.f18495e.w()) + 15);
        View view = null;
        int iMax = 0;
        for (int iMax2 = Math.max(0, iMin - 15); iMax2 < iMin; iMax2++) {
            int itemViewType = adapter.getItemViewType(iMax2);
            if (itemViewType != i11) {
                view = null;
                i11 = itemViewType;
            }
            view = adapter.getView(iMax2, view, textInputLayoutF);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax = Math.max(iMax, view.getMeasuredWidth());
        }
        Drawable drawableG = this.f18495e.g();
        if (drawableG != null) {
            drawableG.getPadding(this.f18497g);
            Rect rect = this.f18497g;
            iMax += rect.left + rect.right;
        }
        return iMax + textInputLayoutF.getEndIconView().getMeasuredWidth();
    }

    private void k() {
        TextInputLayout textInputLayoutF = f();
        if (textInputLayoutF != null) {
            textInputLayoutF.s0();
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void dismissDropDown() {
        if (g()) {
            this.f18495e.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    public ColorStateList getDropDownBackgroundTintList() {
        return this.f18500j;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout textInputLayoutF = f();
        return (textInputLayoutF == null || !textInputLayoutF.T()) ? super.getHint() : textInputLayoutF.getHint();
    }

    public float getPopupElevation() {
        return this.f18499i;
    }

    public int getSimpleItemSelectedColor() {
        return this.f18501k;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f18502l;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayoutF = f();
        if (textInputLayoutF != null && textInputLayoutF.T() && super.getHint() == null && com.google.android.material.internal.k.b()) {
            setHint("");
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f18495e.dismiss();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        if (View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), j()), View.MeasureSpec.getSize(i11)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z11) {
        if (g()) {
            return;
        }
        super.onWindowFocusChanged(z11);
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t11) {
        super.setAdapter(t11);
        this.f18495e.m(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        f0 f0Var = this.f18495e;
        if (f0Var != null) {
            f0Var.b(drawable);
        }
    }

    public void setDropDownBackgroundTint(int i11) {
        setDropDownBackgroundTintList(ColorStateList.valueOf(i11));
    }

    public void setDropDownBackgroundTintList(ColorStateList colorStateList) {
        this.f18500j = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof qs.h) {
            ((qs.h) dropDownBackground).i0(this.f18500j);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f18495e.L(getOnItemSelectedListener());
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i11) {
        super.setRawInputType(i11);
        k();
    }

    public void setSimpleItemSelectedColor(int i11) {
        this.f18501k = i11;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).f();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.f18502l = colorStateList;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).f();
        }
    }

    public void setSimpleItems(int i11) {
        setSimpleItems(getResources().getStringArray(i11));
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        if (g()) {
            this.f18495e.show();
        } else {
            super.showDropDown();
        }
    }

    public v(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, h0.a.f33120q);
    }

    public void setSimpleItems(@NonNull String[] strArr) {
        setAdapter(new b(getContext(), this.f18498h, strArr));
    }

    public v(@NonNull Context context, AttributeSet attributeSet, int i11) {
        super(ts.a.d(context, attributeSet, i11, 0), attributeSet, i11);
        this.f18497g = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayI = com.google.android.material.internal.w.i(context2, attributeSet, xr.l.P2, i11, h0.i.f33246g, new int[0]);
        int i12 = xr.l.Q2;
        if (typedArrayI.hasValue(i12) && typedArrayI.getInt(i12, 0) == 0) {
            setKeyListener(null);
        }
        this.f18498h = typedArrayI.getResourceId(xr.l.T2, xr.i.f87989m);
        this.f18499i = typedArrayI.getDimensionPixelOffset(xr.l.R2, xr.e.f87891h0);
        int i13 = xr.l.S2;
        if (typedArrayI.hasValue(i13)) {
            this.f18500j = ColorStateList.valueOf(typedArrayI.getColor(i13, 0));
        }
        this.f18501k = typedArrayI.getColor(xr.l.U2, 0);
        this.f18502l = ns.c.a(context2, typedArrayI, xr.l.V2);
        this.f18496f = (AccessibilityManager) context2.getSystemService("accessibility");
        f0 f0Var = new f0(context2);
        this.f18495e = f0Var;
        f0Var.I(true);
        f0Var.C(this);
        f0Var.H(2);
        f0Var.m(getAdapter());
        f0Var.K(new a());
        int i14 = xr.l.W2;
        if (typedArrayI.hasValue(i14)) {
            setSimpleItems(typedArrayI.getResourceId(i14, 0));
        }
        typedArrayI.recycle();
    }
}
