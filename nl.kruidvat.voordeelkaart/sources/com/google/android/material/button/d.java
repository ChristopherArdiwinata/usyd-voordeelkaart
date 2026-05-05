package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.w;
import com.google.android.material.internal.z;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.TreeMap;
import qs.l;
import qs.p;
import qs.q;
import qs.r;
import xr.k;

/* JADX INFO: compiled from: MaterialButtonGroup.java */
/* JADX INFO: loaded from: classes4.dex */
public class d extends LinearLayout {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f17332k = k.f88035i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<l> f17333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<q> f17334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f17335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Comparator<MaterialButton> f17336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Integer[] f17337e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    p f17338f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private q f17339g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f17340h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private r f17341i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f17342j;

    /* JADX INFO: compiled from: MaterialButtonGroup.java */
    private class b implements MaterialButton.c {
        private b() {
        }

        @Override // com.google.android.material.button.MaterialButton.c
        public void a(@NonNull MaterialButton materialButton, boolean z11) {
            d.this.invalidate();
        }
    }

    public d(@NonNull Context context) {
        this(context, null);
    }

    public static /* synthetic */ int a(d dVar, MaterialButton materialButton, MaterialButton materialButton2) {
        dVar.getClass();
        int iCompareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
        return iCompareTo2 != 0 ? iCompareTo2 : Integer.compare(dVar.indexOfChild(materialButton), dVar.indexOfChild(materialButton2));
    }

    private void b() {
        int iMin;
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i11 = firstVisibleChildIndex + 1; i11 < getChildCount(); i11++) {
            MaterialButton materialButtonF = f(i11);
            MaterialButton materialButtonF2 = f(i11 - 1);
            if (this.f17340h <= 0) {
                iMin = Math.min(materialButtonF.getStrokeWidth(), materialButtonF2.getStrokeWidth());
                materialButtonF.setShouldDrawSurfaceColorStroke(true);
                materialButtonF2.setShouldDrawSurfaceColorStroke(true);
            } else {
                materialButtonF.setShouldDrawSurfaceColorStroke(false);
                materialButtonF2.setShouldDrawSurfaceColorStroke(false);
                iMin = 0;
            }
            LinearLayout.LayoutParams layoutParamsD = d(materialButtonF);
            if (getOrientation() == 0) {
                layoutParamsD.setMarginEnd(0);
                layoutParamsD.setMarginStart(this.f17340h - iMin);
                layoutParamsD.topMargin = 0;
            } else {
                layoutParamsD.bottomMargin = 0;
                layoutParamsD.topMargin = this.f17340h - iMin;
                layoutParamsD.setMarginStart(0);
            }
            materialButtonF.setLayoutParams(layoutParamsD);
        }
        m(firstVisibleChildIndex);
    }

    private void c() {
        if (this.f17341i == null || getChildCount() == 0) {
            return;
        }
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        int iMin = Integer.MAX_VALUE;
        for (int i11 = firstVisibleChildIndex; i11 <= lastVisibleChildIndex; i11++) {
            if (j(i11)) {
                int iE = e(i11);
                if (i11 != firstVisibleChildIndex && i11 != lastVisibleChildIndex) {
                    iE /= 2;
                }
                iMin = Math.min(iMin, iE);
            }
        }
        int i12 = firstVisibleChildIndex;
        while (i12 <= lastVisibleChildIndex) {
            if (j(i12)) {
                f(i12).setSizeChange(this.f17341i);
                f(i12).setWidthChangeMax((i12 == firstVisibleChildIndex || i12 == lastVisibleChildIndex) ? iMin : iMin * 2);
            }
            i12++;
        }
    }

    private int e(int i11) {
        if (!j(i11) || this.f17341i == null) {
            return 0;
        }
        int iMax = Math.max(0, this.f17341i.c(f(i11).getWidth()));
        MaterialButton materialButtonI = i(i11);
        int allowedWidthDecrease = materialButtonI == null ? 0 : materialButtonI.getAllowedWidthDecrease();
        MaterialButton materialButtonG = g(i11);
        return Math.min(iMax, allowedWidthDecrease + (materialButtonG != null ? materialButtonG.getAllowedWidthDecrease() : 0));
    }

    private MaterialButton g(int i11) {
        int childCount = getChildCount();
        do {
            i11++;
            if (i11 >= childCount) {
                return null;
            }
        } while (!j(i11));
        return f(i11);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            if (j(i11)) {
                return i11;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (j(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    @NonNull
    private q.b h(boolean z11, boolean z12, int i11) {
        q qVar = this.f17339g;
        if (qVar == null || (!z11 && !z12)) {
            qVar = this.f17334b.get(i11);
        }
        return qVar == null ? new q.b(this.f17333a.get(i11)) : qVar.i();
    }

    private MaterialButton i(int i11) {
        for (int i12 = i11 - 1; i12 >= 0; i12--) {
            if (j(i12)) {
                return f(i12);
            }
        }
        return null;
    }

    private boolean j(int i11) {
        return getChildAt(i11).getVisibility() != 8;
    }

    private void l() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            f(i11).o();
        }
    }

    private void m(int i11) {
        if (getChildCount() == 0 || i11 == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) f(i11).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
        } else {
            layoutParams.setMarginEnd(0);
            layoutParams.setMarginStart(0);
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
        }
    }

    private void n() {
        TreeMap treeMap = new TreeMap(this.f17336d);
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            treeMap.put(f(i11), Integer.valueOf(i11));
        }
        this.f17337e = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    private void setGeneratedIdIfNeeded(@NonNull MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(View.generateViewId());
        }
    }

    @Override // android.view.ViewGroup
    public void addView(@NonNull View view, int i11, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MButtonGroup", "Child views must be of type MaterialButton.");
            return;
        }
        l();
        this.f17342j = true;
        super.addView(view, i11, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        materialButton.setOnPressedChangeListenerInternal(this.f17335c);
        this.f17333a.add(materialButton.getShapeAppearanceModel());
        this.f17334b.add(materialButton.getStateListShapeAppearanceModel());
        materialButton.setEnabled(isEnabled());
    }

    @NonNull
    LinearLayout.LayoutParams d(@NonNull View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(@NonNull Canvas canvas) {
        n();
        super.dispatchDraw(canvas);
    }

    @NonNull
    MaterialButton f(int i11) {
        return (MaterialButton) getChildAt(i11);
    }

    public r getButtonSizeChange() {
        return this.f17341i;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i11, int i12) {
        Integer[] numArr = this.f17337e;
        if (numArr != null && i12 < numArr.length) {
            return numArr[i12].intValue();
        }
        Log.w("MButtonGroup", "Child order wasn't updated");
        return i12;
    }

    @NonNull
    public qs.d getInnerCornerSize() {
        return this.f17338f.e();
    }

    @NonNull
    public p getInnerCornerSizeStateList() {
        return this.f17338f;
    }

    public l getShapeAppearance() {
        q qVar = this.f17339g;
        if (qVar == null) {
            return null;
        }
        return qVar.c(true);
    }

    public int getSpacing() {
        return this.f17340h;
    }

    public q getStateListShapeAppearance() {
        return this.f17339g;
    }

    void k(@NonNull MaterialButton materialButton, int i11) {
        int iIndexOfChild = indexOfChild(materialButton);
        if (iIndexOfChild < 0) {
            return;
        }
        MaterialButton materialButtonI = i(iIndexOfChild);
        MaterialButton materialButtonG = g(iIndexOfChild);
        if (materialButtonI == null && materialButtonG == null) {
            return;
        }
        if (materialButtonI == null) {
            materialButtonG.setDisplayedWidthDecrease(i11);
        }
        if (materialButtonG == null) {
            materialButtonI.setDisplayedWidthDecrease(i11);
        }
        if (materialButtonI == null || materialButtonG == null) {
            return;
        }
        materialButtonI.setDisplayedWidthDecrease(i11 / 2);
        materialButtonG.setDisplayedWidthDecrease((i11 + 1) / 2);
    }

    void o() {
        int iH;
        if (!(this.f17338f == null && this.f17339g == null) && this.f17342j) {
            this.f17342j = false;
            int childCount = getChildCount();
            int firstVisibleChildIndex = getFirstVisibleChildIndex();
            int lastVisibleChildIndex = getLastVisibleChildIndex();
            int i11 = 0;
            while (i11 < childCount) {
                MaterialButton materialButtonF = f(i11);
                if (materialButtonF.getVisibility() != 8) {
                    boolean z11 = i11 == firstVisibleChildIndex;
                    boolean z12 = i11 == lastVisibleChildIndex;
                    q.b bVarH = h(z11, z12, i11);
                    boolean z13 = getOrientation() == 0;
                    boolean zL = z.l(this);
                    if (z13) {
                        iH = z11 ? 5 : 0;
                        if (z12) {
                            iH |= 10;
                        }
                        if (zL) {
                            iH = q.h(iH);
                        }
                    } else {
                        iH = z11 ? 3 : 0;
                        if (z12) {
                            iH |= 12;
                        }
                    }
                    q qVarJ = bVarH.n(this.f17338f, ~iH).j();
                    if (qVarJ.f()) {
                        materialButtonF.setStateListShapeAppearanceModel(qVarJ);
                    } else {
                        materialButtonF.setShapeAppearanceModel(qVarJ.c(true));
                    }
                }
                i11++;
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (z11) {
            l();
            c();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        o();
        b();
        super.onMeasure(i11, i12);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.f17333a.remove(iIndexOfChild);
            this.f17334b.remove(iIndexOfChild);
        }
        this.f17342j = true;
        o();
        l();
        b();
    }

    public void setButtonSizeChange(@NonNull r rVar) {
        if (this.f17341i != rVar) {
            this.f17341i = rVar;
            c();
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            f(i11).setEnabled(z11);
        }
    }

    public void setInnerCornerSize(@NonNull qs.d dVar) {
        this.f17338f = p.c(dVar);
        this.f17342j = true;
        o();
        invalidate();
    }

    public void setInnerCornerSizeStateList(@NonNull p pVar) {
        this.f17338f = pVar;
        this.f17342j = true;
        o();
        invalidate();
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i11) {
        if (getOrientation() != i11) {
            this.f17342j = true;
        }
        super.setOrientation(i11);
    }

    public void setShapeAppearance(l lVar) {
        this.f17339g = new q.b(lVar).j();
        this.f17342j = true;
        o();
        invalidate();
    }

    public void setSpacing(int i11) {
        this.f17340h = i11;
        invalidate();
        requestLayout();
    }

    public void setStateListShapeAppearance(q qVar) {
        this.f17339g = qVar;
        this.f17342j = true;
        o();
        invalidate();
    }

    public d(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, xr.c.f87862w);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d(@NonNull Context context, AttributeSet attributeSet, int i11) {
        int i12 = f17332k;
        super(ts.a.d(context, attributeSet, i11, i12), attributeSet, i11);
        this.f17333a = new ArrayList();
        this.f17334b = new ArrayList();
        this.f17335c = new b();
        this.f17336d = new Comparator() { // from class: com.google.android.material.button.c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return d.a(this.f17331a, (MaterialButton) obj, (MaterialButton) obj2);
            }
        };
        this.f17342j = true;
        Context context2 = getContext();
        TypedArray typedArrayI = w.i(context2, attributeSet, xr.l.f88262v3, i11, i12, new int[0]);
        int i13 = xr.l.f88289y3;
        if (typedArrayI.hasValue(i13)) {
            this.f17341i = r.b(context2, typedArrayI, i13);
        }
        int i14 = xr.l.A3;
        if (typedArrayI.hasValue(i14)) {
            q qVarB = q.b(context2, typedArrayI, i14);
            this.f17339g = qVarB;
            if (qVarB == null) {
                this.f17339g = new q.b(l.b(context2, typedArrayI.getResourceId(i14, 0), typedArrayI.getResourceId(xr.l.B3, 0)).m()).j();
            }
        }
        int i15 = xr.l.f88298z3;
        if (typedArrayI.hasValue(i15)) {
            this.f17338f = p.b(context2, typedArrayI, i15, new qs.a(0.0f));
        }
        this.f17340h = typedArrayI.getDimensionPixelSize(xr.l.f88280x3, 0);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(typedArrayI.getBoolean(xr.l.f88271w3, true));
        typedArrayI.recycle();
    }
}
