package com.google.android.material.timepicker;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.timepicker.ClockHandView;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import java.util.Arrays;
import xr.g;
import xr.i;
import xr.k;
import xr.l;

/* JADX INFO: loaded from: classes4.dex */
class ClockFaceView extends d implements ClockHandView.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ClockHandView f18527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Rect f18528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RectF f18529f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Rect f18530g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final SparseArray<TextView> f18531h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final androidx.core.view.a f18532i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f18533j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float[] f18534k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f18535l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f18536m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f18537n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f18538o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String[] f18539p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f18540q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ColorStateList f18541r;

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.setRadius(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.f18527d.i()) - ClockFaceView.this.f18535l);
            return true;
        }
    }

    class b extends androidx.core.view.a {
        b() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            int iIntValue = ((Integer) view.getTag(g.f87965r)).intValue();
            if (iIntValue > 0) {
                accessibilityNodeInfoCompat.e1((View) ClockFaceView.this.f18531h.get(iIntValue - 1));
            }
            accessibilityNodeInfoCompat.w0(AccessibilityNodeInfoCompat.f.a(0, 1, iIntValue, 1, false, view.isSelected()));
            accessibilityNodeInfoCompat.u0(true);
            accessibilityNodeInfoCompat.b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f6578i);
        }

        @Override // androidx.core.view.a
        public boolean performAccessibilityAction(View view, int i11, Bundle bundle) {
            if (i11 != 16) {
                return super.performAccessibilityAction(view, i11, bundle);
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            view.getHitRect(ClockFaceView.this.f18528e);
            float fCenterX = ClockFaceView.this.f18528e.centerX();
            float fCenterY = ClockFaceView.this.f18528e.centerY();
            ClockFaceView.this.f18527d.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
            ClockFaceView.this.f18527d.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
            return true;
        }
    }

    public ClockFaceView(@NonNull Context context) {
        this(context, null);
    }

    private void u() {
        RectF rectFE = this.f18527d.e();
        TextView textViewW = w(rectFE);
        for (int i11 = 0; i11 < this.f18531h.size(); i11++) {
            TextView textView = this.f18531h.get(i11);
            if (textView != null) {
                textView.setSelected(textView == textViewW);
                textView.getPaint().setShader(v(rectFE, textView));
                textView.invalidate();
            }
        }
    }

    private RadialGradient v(RectF rectF, TextView textView) {
        textView.getHitRect(this.f18528e);
        this.f18529f.set(this.f18528e);
        textView.getLineBounds(0, this.f18530g);
        RectF rectF2 = this.f18529f;
        Rect rect = this.f18530g;
        rectF2.inset(rect.left, rect.top);
        if (RectF.intersects(rectF, this.f18529f)) {
            return new RadialGradient(rectF.centerX() - this.f18529f.left, rectF.centerY() - this.f18529f.top, rectF.width() * 0.5f, this.f18533j, this.f18534k, Shader.TileMode.CLAMP);
        }
        return null;
    }

    private TextView w(RectF rectF) {
        float f11 = Float.MAX_VALUE;
        TextView textView = null;
        for (int i11 = 0; i11 < this.f18531h.size(); i11++) {
            TextView textView2 = this.f18531h.get(i11);
            if (textView2 != null) {
                textView2.getHitRect(this.f18528e);
                this.f18529f.set(this.f18528e);
                this.f18529f.union(rectF);
                float fWidth = this.f18529f.width() * this.f18529f.height();
                if (fWidth < f11) {
                    textView = textView2;
                    f11 = fWidth;
                }
            }
        }
        return textView;
    }

    private static float x(float f11, float f12, float f13) {
        return Math.max(Math.max(f11, f12), f13);
    }

    private void y(int i11) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = this.f18531h.size();
        boolean z11 = false;
        for (int i12 = 0; i12 < Math.max(this.f18539p.length, size); i12++) {
            TextView textView = this.f18531h.get(i12);
            if (i12 >= this.f18539p.length) {
                removeView(textView);
                this.f18531h.remove(i12);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(i.f87983g, (ViewGroup) this, false);
                    this.f18531h.put(i12, textView);
                    addView(textView);
                }
                textView.setText(this.f18539p[i12]);
                textView.setTag(g.f87965r, Integer.valueOf(i12));
                int i13 = (i12 / 12) + 1;
                textView.setTag(g.f87958m, Integer.valueOf(i13));
                if (i13 > 1) {
                    z11 = true;
                }
                ViewCompat.j0(textView, this.f18532i);
                textView.setTextColor(this.f18541r);
                if (i11 != 0) {
                    textView.setContentDescription(getResources().getString(i11, this.f18539p[i12]));
                }
            }
        }
        this.f18527d.n(z11);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.c
    public void a(float f11, boolean z11) {
        if (Math.abs(this.f18540q - f11) > 0.001f) {
            this.f18540q = f11;
            u();
        }
    }

    @Override // com.google.android.material.timepicker.d
    protected void g() {
        super.g();
        for (int i11 = 0; i11 < this.f18531h.size(); i11++) {
            this.f18531h.get(i11).setVisibility(0);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.l1(accessibilityNodeInfo).v0(AccessibilityNodeInfoCompat.e.a(1, this.f18539p.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        u();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iX = (int) (this.f18538o / x(this.f18536m / displayMetrics.heightPixels, this.f18537n / displayMetrics.widthPixels, 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iX, WXVideoFileObject.FILE_SIZE_LIMIT);
        setMeasuredDimension(iX, iX);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    public void setHandRotation(float f11) {
        this.f18527d.setHandRotation(f11);
        u();
    }

    @Override // com.google.android.material.timepicker.d
    public void setRadius(int i11) {
        if (i11 != e()) {
            super.setRadius(i11);
            this.f18527d.setCircleRadius(e());
        }
    }

    public void setValues(String[] strArr, int i11) {
        this.f18539p = strArr;
        y(i11);
    }

    public ClockFaceView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, xr.c.B);
    }

    public ClockFaceView(@NonNull Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f18528e = new Rect();
        this.f18529f = new RectF();
        this.f18530g = new Rect();
        this.f18531h = new SparseArray<>();
        this.f18534k = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.D1, i11, k.B);
        Resources resources = getResources();
        ColorStateList colorStateListA = ns.c.a(context, typedArrayObtainStyledAttributes, l.F1);
        this.f18541r = colorStateListA;
        LayoutInflater.from(context).inflate(i.f87984h, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(g.f87956l);
        this.f18527d = clockHandView;
        this.f18535l = resources.getDimensionPixelSize(xr.e.A);
        int colorForState = colorStateListA.getColorForState(new int[]{R.attr.state_selected}, colorStateListA.getDefaultColor());
        this.f18533j = new int[]{colorForState, colorForState, colorStateListA.getDefaultColor()};
        clockHandView.b(this);
        int defaultColor = i0.a.a(context, xr.d.f87871f).getDefaultColor();
        ColorStateList colorStateListA2 = ns.c.a(context, typedArrayObtainStyledAttributes, l.E1);
        setBackgroundColor(colorStateListA2 != null ? colorStateListA2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new a());
        setFocusable(false);
        typedArrayObtainStyledAttributes.recycle();
        this.f18532i = new b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        setValues(strArr, 0);
        this.f18536m = resources.getDimensionPixelSize(xr.e.O);
        this.f18537n = resources.getDimensionPixelSize(xr.e.P);
        this.f18538o = resources.getDimensionPixelSize(xr.e.C);
    }
}
