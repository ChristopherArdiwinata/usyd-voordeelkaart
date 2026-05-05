package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.google.android.flexbox.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class FlexboxLayout extends ViewGroup implements com.google.android.flexbox.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f14879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f14880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14883e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f14884f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f14885g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Drawable f14886h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f14887i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f14888j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f14889k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f14890l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int[] f14891m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private SparseIntArray f14892n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private d f14893o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List<c> f14894p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private d.b f14895q;

    public FlexboxLayout(Context context) {
        this(context, null);
    }

    private void A() {
        if (this.f14885g == null && this.f14886h == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    private boolean a(int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (this.f14894p.get(i12).c() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean b(int i11, int i12) {
        for (int i13 = 1; i13 <= i12; i13++) {
            View viewR = r(i11 - i13);
            if (viewR != null && viewR.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    private void e(Canvas canvas, boolean z11, boolean z12) {
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.f14894p.size();
        for (int i11 = 0; i11 < size; i11++) {
            c cVar = this.f14894p.get(i11);
            for (int i12 = 0; i12 < cVar.f14951h; i12++) {
                int i13 = cVar.f14958o + i12;
                View viewR = r(i13);
                if (viewR != null && viewR.getVisibility() != 8) {
                    a aVar = (a) viewR.getLayoutParams();
                    if (s(i13, i12)) {
                        i(canvas, z11 ? viewR.getRight() + ((ViewGroup.MarginLayoutParams) aVar).rightMargin : (viewR.getLeft() - ((ViewGroup.MarginLayoutParams) aVar).leftMargin) - this.f14890l, cVar.f14945b, cVar.f14950g);
                    }
                    if (i12 == cVar.f14951h - 1 && (this.f14888j & 4) > 0) {
                        i(canvas, z11 ? (viewR.getLeft() - ((ViewGroup.MarginLayoutParams) aVar).leftMargin) - this.f14890l : viewR.getRight() + ((ViewGroup.MarginLayoutParams) aVar).rightMargin, cVar.f14945b, cVar.f14950g);
                    }
                }
            }
            if (t(i11)) {
                g(canvas, paddingLeft, z12 ? cVar.f14947d : cVar.f14945b - this.f14889k, iMax);
            }
            if (u(i11) && (this.f14887i & 4) > 0) {
                g(canvas, paddingLeft, z12 ? cVar.f14945b - this.f14889k : cVar.f14947d, iMax);
            }
        }
    }

    private void f(Canvas canvas, boolean z11, boolean z12) {
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.f14894p.size();
        for (int i11 = 0; i11 < size; i11++) {
            c cVar = this.f14894p.get(i11);
            for (int i12 = 0; i12 < cVar.f14951h; i12++) {
                int i13 = cVar.f14958o + i12;
                View viewR = r(i13);
                if (viewR != null && viewR.getVisibility() != 8) {
                    a aVar = (a) viewR.getLayoutParams();
                    if (s(i13, i12)) {
                        g(canvas, cVar.f14944a, z12 ? viewR.getBottom() + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin : (viewR.getTop() - ((ViewGroup.MarginLayoutParams) aVar).topMargin) - this.f14889k, cVar.f14950g);
                    }
                    if (i12 == cVar.f14951h - 1 && (this.f14887i & 4) > 0) {
                        g(canvas, cVar.f14944a, z12 ? (viewR.getTop() - ((ViewGroup.MarginLayoutParams) aVar).topMargin) - this.f14889k : viewR.getBottom() + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin, cVar.f14950g);
                    }
                }
            }
            if (t(i11)) {
                i(canvas, z11 ? cVar.f14946c : cVar.f14944a - this.f14890l, paddingTop, iMax);
            }
            if (u(i11) && (this.f14888j & 4) > 0) {
                i(canvas, z11 ? cVar.f14944a - this.f14890l : cVar.f14946c, paddingTop, iMax);
            }
        }
    }

    private void g(Canvas canvas, int i11, int i12, int i13) {
        Drawable drawable = this.f14885g;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i11, i12, i13 + i11, this.f14889k + i12);
        this.f14885g.draw(canvas);
    }

    private void i(Canvas canvas, int i11, int i12, int i13) {
        Drawable drawable = this.f14886h;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i11, i12, this.f14890l + i11, i13 + i12);
        this.f14886h.draw(canvas);
    }

    private boolean s(int i11, int i12) {
        return b(i11, i12) ? p() ? (this.f14888j & 1) != 0 : (this.f14887i & 1) != 0 : p() ? (this.f14888j & 2) != 0 : (this.f14887i & 2) != 0;
    }

    private boolean t(int i11) {
        if (i11 >= 0 && i11 < this.f14894p.size()) {
            if (a(i11)) {
                return p() ? (this.f14887i & 1) != 0 : (this.f14888j & 1) != 0;
            }
            if (p()) {
                return (this.f14887i & 2) != 0;
            }
            if ((this.f14888j & 2) != 0) {
                return true;
            }
        }
        return false;
    }

    private boolean u(int i11) {
        if (i11 >= 0 && i11 < this.f14894p.size()) {
            for (int i12 = i11 + 1; i12 < this.f14894p.size(); i12++) {
                if (this.f14894p.get(i12).c() > 0) {
                    return false;
                }
            }
            if (p()) {
                return (this.f14887i & 4) != 0;
            }
            if ((this.f14888j & 4) != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void v(boolean r25, int r26, int r27, int r28, int r29) {
        /*
            Method dump skipped, instruction units count: 529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.v(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void w(boolean r25, boolean r26, int r27, int r28, int r29, int r30) {
        /*
            Method dump skipped, instruction units count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.w(boolean, boolean, int, int, int, int):void");
    }

    private void x(int i11, int i12) {
        this.f14894p.clear();
        this.f14895q.a();
        this.f14893o.c(this.f14895q, i11, i12);
        this.f14894p = this.f14895q.f14967a;
        this.f14893o.p(i11, i12);
        if (this.f14882d == 3) {
            for (c cVar : this.f14894p) {
                int iMax = Integer.MIN_VALUE;
                for (int i13 = 0; i13 < cVar.f14951h; i13++) {
                    View viewR = r(cVar.f14958o + i13);
                    if (viewR != null && viewR.getVisibility() != 8) {
                        a aVar = (a) viewR.getLayoutParams();
                        iMax = this.f14880b != 2 ? Math.max(iMax, viewR.getMeasuredHeight() + Math.max(cVar.f14955l - viewR.getBaseline(), ((ViewGroup.MarginLayoutParams) aVar).topMargin) + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin) : Math.max(iMax, viewR.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) aVar).topMargin + Math.max((cVar.f14955l - viewR.getMeasuredHeight()) + viewR.getBaseline(), ((ViewGroup.MarginLayoutParams) aVar).bottomMargin));
                    }
                }
                cVar.f14950g = iMax;
            }
        }
        this.f14893o.o(i11, i12, getPaddingTop() + getPaddingBottom());
        this.f14893o.X();
        z(this.f14879a, i11, i12, this.f14895q.f14968b);
    }

    private void y(int i11, int i12) {
        this.f14894p.clear();
        this.f14895q.a();
        this.f14893o.f(this.f14895q, i11, i12);
        this.f14894p = this.f14895q.f14967a;
        this.f14893o.p(i11, i12);
        this.f14893o.o(i11, i12, getPaddingLeft() + getPaddingRight());
        this.f14893o.X();
        z(this.f14879a, i11, i12, this.f14895q.f14968b);
    }

    private void z(int i11, int i12, int i13, int i14) {
        int sumOfCrossSize;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i12);
        int mode2 = View.MeasureSpec.getMode(i13);
        int size2 = View.MeasureSpec.getSize(i13);
        if (i11 == 0 || i11 == 1) {
            sumOfCrossSize = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
            largestMainSize = getLargestMainSize();
        } else {
            if (i11 != 2 && i11 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + i11);
            }
            sumOfCrossSize = getLargestMainSize();
            largestMainSize = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i14 = View.combineMeasuredStates(i14, 16777216);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i12, i14);
        } else if (mode == 0) {
            iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i12, i14);
        } else {
            if (mode != 1073741824) {
                throw new IllegalStateException("Unknown width mode is set: " + mode);
            }
            if (size < largestMainSize) {
                i14 = View.combineMeasuredStates(i14, 16777216);
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i12, i14);
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < sumOfCrossSize) {
                i14 = View.combineMeasuredStates(i14, 256);
            } else {
                size2 = sumOfCrossSize;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i13, i14);
        } else if (mode2 == 0) {
            iResolveSizeAndState2 = View.resolveSizeAndState(sumOfCrossSize, i13, i14);
        } else {
            if (mode2 != 1073741824) {
                throw new IllegalStateException("Unknown height mode is set: " + mode2);
            }
            if (size2 < sumOfCrossSize) {
                i14 = View.combineMeasuredStates(i14, 256);
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i13, i14);
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        if (this.f14892n == null) {
            this.f14892n = new SparseIntArray(getChildCount());
        }
        this.f14891m = this.f14893o.n(view, i11, layoutParams, this.f14892n);
        super.addView(view, i11, layoutParams);
    }

    @Override // com.google.android.flexbox.a
    public void c(View view, int i11, int i12, c cVar) {
        if (s(i11, i12)) {
            if (p()) {
                int i13 = cVar.f14948e;
                int i14 = this.f14890l;
                cVar.f14948e = i13 + i14;
                cVar.f14949f += i14;
                return;
            }
            int i15 = cVar.f14948e;
            int i16 = this.f14889k;
            cVar.f14948e = i15 + i16;
            cVar.f14949f += i16;
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    @Override // com.google.android.flexbox.a
    public int d(int i11, int i12, int i13) {
        return ViewGroup.getChildMeasureSpec(i11, i12, i13);
    }

    @Override // com.google.android.flexbox.a
    public int getAlignContent() {
        return this.f14883e;
    }

    @Override // com.google.android.flexbox.a
    public int getAlignItems() {
        return this.f14882d;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.f14885g;
    }

    public Drawable getDividerDrawableVertical() {
        return this.f14886h;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexDirection() {
        return this.f14879a;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<c> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.f14894p.size());
        for (c cVar : this.f14894p) {
            if (cVar.c() != 0) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.flexbox.a
    public List<c> getFlexLinesInternal() {
        return this.f14894p;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexWrap() {
        return this.f14880b;
    }

    public int getJustifyContent() {
        return this.f14881c;
    }

    @Override // com.google.android.flexbox.a
    public int getLargestMainSize() {
        Iterator<c> it = this.f14894p.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().f14948e);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.a
    public int getMaxLine() {
        return this.f14884f;
    }

    public int getShowDividerHorizontal() {
        return this.f14887i;
    }

    public int getShowDividerVertical() {
        return this.f14888j;
    }

    @Override // com.google.android.flexbox.a
    public int getSumOfCrossSize() {
        int size = this.f14894p.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            c cVar = this.f14894p.get(i12);
            if (t(i12)) {
                i11 += p() ? this.f14889k : this.f14890l;
            }
            if (u(i12)) {
                i11 += p() ? this.f14889k : this.f14890l;
            }
            i11 += cVar.f14950g;
        }
        return i11;
    }

    @Override // com.google.android.flexbox.a
    public View h(int i11) {
        return getChildAt(i11);
    }

    @Override // com.google.android.flexbox.a
    public int j(int i11, int i12, int i13) {
        return ViewGroup.getChildMeasureSpec(i11, i12, i13);
    }

    @Override // com.google.android.flexbox.a
    public int k(View view) {
        return 0;
    }

    @Override // com.google.android.flexbox.a
    public void l(c cVar) {
        if (p()) {
            if ((this.f14888j & 4) > 0) {
                int i11 = cVar.f14948e;
                int i12 = this.f14890l;
                cVar.f14948e = i11 + i12;
                cVar.f14949f += i12;
                return;
            }
            return;
        }
        if ((this.f14887i & 4) > 0) {
            int i13 = cVar.f14948e;
            int i14 = this.f14889k;
            cVar.f14948e = i13 + i14;
            cVar.f14949f += i14;
        }
    }

    @Override // com.google.android.flexbox.a
    public View m(int i11) {
        return r(i11);
    }

    @Override // com.google.android.flexbox.a
    public int o(View view, int i11, int i12) {
        int i13;
        int i14;
        if (p()) {
            i13 = s(i11, i12) ? this.f14890l : 0;
            if ((this.f14888j & 4) <= 0) {
                return i13;
            }
            i14 = this.f14890l;
        } else {
            i13 = s(i11, i12) ? this.f14889k : 0;
            if ((this.f14887i & 4) <= 0) {
                return i13;
            }
            i14 = this.f14889k;
        }
        return i13 + i14;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f14886h == null && this.f14885g == null) {
            return;
        }
        if (this.f14887i == 0 && this.f14888j == 0) {
            return;
        }
        int iY = ViewCompat.y(this);
        int i11 = this.f14879a;
        if (i11 == 0) {
            e(canvas, iY == 1, this.f14880b == 2);
            return;
        }
        if (i11 == 1) {
            e(canvas, iY != 1, this.f14880b == 2);
            return;
        }
        if (i11 == 2) {
            boolean z11 = iY == 1;
            if (this.f14880b == 2) {
                z11 = !z11;
            }
            f(canvas, z11, false);
            return;
        }
        if (i11 != 3) {
            return;
        }
        boolean z12 = iY == 1;
        if (this.f14880b == 2) {
            z12 = !z12;
        }
        f(canvas, z12, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        boolean z12;
        FlexboxLayout flexboxLayout;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z13;
        FlexboxLayout flexboxLayout2;
        int i19;
        int i21;
        int i22;
        int i23;
        boolean z14;
        int iY = ViewCompat.y(this);
        int i24 = this.f14879a;
        if (i24 == 0) {
            if (iY == 1) {
                z12 = true;
                flexboxLayout = this;
                i15 = i11;
                i18 = i12;
                i17 = i14;
                i16 = i13;
            } else {
                z12 = false;
                flexboxLayout = this;
                i15 = i11;
                i16 = i13;
                i17 = i14;
                i18 = i12;
            }
            flexboxLayout.v(z12, i15, i18, i16, i17);
            return;
        }
        if (i24 == 1) {
            if (iY != 1) {
                z13 = true;
                flexboxLayout2 = this;
                i19 = i11;
                i23 = i12;
                i22 = i14;
                i21 = i13;
            } else {
                z13 = false;
                flexboxLayout2 = this;
                i19 = i11;
                i21 = i13;
                i22 = i14;
                i23 = i12;
            }
            flexboxLayout2.v(z13, i19, i23, i21, i22);
            return;
        }
        if (i24 == 2) {
            z14 = iY == 1;
            if (this.f14880b == 2) {
                z14 = !z14;
            }
            w(z14, false, i11, i12, i13, i14);
            return;
        }
        if (i24 != 3) {
            throw new IllegalStateException("Invalid flex direction is set: " + this.f14879a);
        }
        z14 = iY == 1;
        if (this.f14880b == 2) {
            z14 = !z14;
        }
        w(z14, true, i11, i12, i13, i14);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        if (this.f14892n == null) {
            this.f14892n = new SparseIntArray(getChildCount());
        }
        if (this.f14893o.O(this.f14892n)) {
            this.f14891m = this.f14893o.m(this.f14892n);
        }
        int i13 = this.f14879a;
        if (i13 == 0 || i13 == 1) {
            x(i11, i12);
            return;
        }
        if (i13 == 2 || i13 == 3) {
            y(i11, i12);
            return;
        }
        throw new IllegalStateException("Invalid value for the flex direction is set: " + this.f14879a);
    }

    @Override // com.google.android.flexbox.a
    public boolean p() {
        int i11 = this.f14879a;
        return i11 == 0 || i11 == 1;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    public View r(int i11) {
        if (i11 < 0) {
            return null;
        }
        int[] iArr = this.f14891m;
        if (i11 >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i11]);
    }

    public void setAlignContent(int i11) {
        if (this.f14883e != i11) {
            this.f14883e = i11;
            requestLayout();
        }
    }

    public void setAlignItems(int i11) {
        if (this.f14882d != i11) {
            this.f14882d = i11;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.f14885g) {
            return;
        }
        this.f14885g = drawable;
        if (drawable != null) {
            this.f14889k = drawable.getIntrinsicHeight();
        } else {
            this.f14889k = 0;
        }
        A();
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.f14886h) {
            return;
        }
        this.f14886h = drawable;
        if (drawable != null) {
            this.f14890l = drawable.getIntrinsicWidth();
        } else {
            this.f14890l = 0;
        }
        A();
        requestLayout();
    }

    public void setFlexDirection(int i11) {
        if (this.f14879a != i11) {
            this.f14879a = i11;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.a
    public void setFlexLines(List<c> list) {
        this.f14894p = list;
    }

    public void setFlexWrap(int i11) {
        if (this.f14880b != i11) {
            this.f14880b = i11;
            requestLayout();
        }
    }

    public void setJustifyContent(int i11) {
        if (this.f14881c != i11) {
            this.f14881c = i11;
            requestLayout();
        }
    }

    public void setMaxLine(int i11) {
        if (this.f14884f != i11) {
            this.f14884f = i11;
            requestLayout();
        }
    }

    public void setShowDivider(int i11) {
        setShowDividerVertical(i11);
        setShowDividerHorizontal(i11);
    }

    public void setShowDividerHorizontal(int i11) {
        if (i11 != this.f14887i) {
            this.f14887i = i11;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i11) {
        if (i11 != this.f14888j) {
            this.f14888j = i11;
            requestLayout();
        }
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a ? new a((a) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new a((ViewGroup.MarginLayoutParams) layoutParams) : new a(layoutParams);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14884f = -1;
        this.f14893o = new d(this);
        this.f14894p = new ArrayList();
        this.f14895q = new d.b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, cq.a.f21826b, i11, 0);
        this.f14879a = typedArrayObtainStyledAttributes.getInt(cq.a.f21832h, 0);
        this.f14880b = typedArrayObtainStyledAttributes.getInt(cq.a.f21833i, 0);
        this.f14881c = typedArrayObtainStyledAttributes.getInt(cq.a.f21834j, 0);
        this.f14882d = typedArrayObtainStyledAttributes.getInt(cq.a.f21828d, 0);
        this.f14883e = typedArrayObtainStyledAttributes.getInt(cq.a.f21827c, 0);
        this.f14884f = typedArrayObtainStyledAttributes.getInt(cq.a.f21835k, -1);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(cq.a.f21829e);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(cq.a.f21830f);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(cq.a.f21831g);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i12 = typedArrayObtainStyledAttributes.getInt(cq.a.f21836l, 0);
        if (i12 != 0) {
            this.f14888j = i12;
            this.f14887i = i12;
        }
        int i13 = typedArrayObtainStyledAttributes.getInt(cq.a.f21838n, 0);
        if (i13 != 0) {
            this.f14888j = i13;
        }
        int i14 = typedArrayObtainStyledAttributes.getInt(cq.a.f21837m, 0);
        if (i14 != 0) {
            this.f14887i = i14;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static class a extends ViewGroup.MarginLayoutParams implements b {
        public static final Parcelable.Creator<a> CREATOR = new C0242a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f14896a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f14897b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f14898c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f14899d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f14900e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f14901f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f14902g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f14903h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f14904i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f14905j;

        /* JADX INFO: renamed from: com.google.android.flexbox.FlexboxLayout$a$a, reason: collision with other inner class name */
        class C0242a implements Parcelable.Creator<a> {
            C0242a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public a[] newArray(int i11) {
                return new a[i11];
            }
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f14896a = 1;
            this.f14897b = 0.0f;
            this.f14898c = 1.0f;
            this.f14899d = -1;
            this.f14900e = -1.0f;
            this.f14901f = -1;
            this.f14902g = -1;
            this.f14903h = 16777215;
            this.f14904i = 16777215;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, cq.a.f21839o);
            this.f14896a = typedArrayObtainStyledAttributes.getInt(cq.a.f21848x, 1);
            this.f14897b = typedArrayObtainStyledAttributes.getFloat(cq.a.f21842r, 0.0f);
            this.f14898c = typedArrayObtainStyledAttributes.getFloat(cq.a.f21843s, 1.0f);
            this.f14899d = typedArrayObtainStyledAttributes.getInt(cq.a.f21840p, -1);
            this.f14900e = typedArrayObtainStyledAttributes.getFraction(cq.a.f21841q, 1, 1, -1.0f);
            this.f14901f = typedArrayObtainStyledAttributes.getDimensionPixelSize(cq.a.f21847w, -1);
            this.f14902g = typedArrayObtainStyledAttributes.getDimensionPixelSize(cq.a.f21846v, -1);
            this.f14903h = typedArrayObtainStyledAttributes.getDimensionPixelSize(cq.a.f21845u, 16777215);
            this.f14904i = typedArrayObtainStyledAttributes.getDimensionPixelSize(cq.a.f21844t, 16777215);
            this.f14905j = typedArrayObtainStyledAttributes.getBoolean(cq.a.f21849y, false);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // com.google.android.flexbox.b
        public int B() {
            return this.f14903h;
        }

        @Override // com.google.android.flexbox.b
        public void M(int i11) {
            this.f14901f = i11;
        }

        @Override // com.google.android.flexbox.b
        public int N() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.b
        public int O() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.b
        public int V() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.b
        public int X() {
            return this.f14902g;
        }

        @Override // com.google.android.flexbox.b
        public int Z() {
            return this.f14904i;
        }

        @Override // com.google.android.flexbox.b
        public int b() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.b
        public int c() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.b
        public int getOrder() {
            return this.f14896a;
        }

        @Override // com.google.android.flexbox.b
        public int j() {
            return this.f14899d;
        }

        @Override // com.google.android.flexbox.b
        public float l() {
            return this.f14898c;
        }

        @Override // com.google.android.flexbox.b
        public int m() {
            return this.f14901f;
        }

        @Override // com.google.android.flexbox.b
        public int n() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.b
        public void o(int i11) {
            this.f14902g = i11;
        }

        @Override // com.google.android.flexbox.b
        public float q() {
            return this.f14897b;
        }

        @Override // com.google.android.flexbox.b
        public float v() {
            return this.f14900e;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeInt(this.f14896a);
            parcel.writeFloat(this.f14897b);
            parcel.writeFloat(this.f14898c);
            parcel.writeInt(this.f14899d);
            parcel.writeFloat(this.f14900e);
            parcel.writeInt(this.f14901f);
            parcel.writeInt(this.f14902g);
            parcel.writeInt(this.f14903h);
            parcel.writeInt(this.f14904i);
            parcel.writeByte(this.f14905j ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.google.android.flexbox.b
        public boolean x() {
            return this.f14905j;
        }

        public a(a aVar) {
            super((ViewGroup.MarginLayoutParams) aVar);
            this.f14896a = 1;
            this.f14897b = 0.0f;
            this.f14898c = 1.0f;
            this.f14899d = -1;
            this.f14900e = -1.0f;
            this.f14901f = -1;
            this.f14902g = -1;
            this.f14903h = 16777215;
            this.f14904i = 16777215;
            this.f14896a = aVar.f14896a;
            this.f14897b = aVar.f14897b;
            this.f14898c = aVar.f14898c;
            this.f14899d = aVar.f14899d;
            this.f14900e = aVar.f14900e;
            this.f14901f = aVar.f14901f;
            this.f14902g = aVar.f14902g;
            this.f14903h = aVar.f14903h;
            this.f14904i = aVar.f14904i;
            this.f14905j = aVar.f14905j;
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f14896a = 1;
            this.f14897b = 0.0f;
            this.f14898c = 1.0f;
            this.f14899d = -1;
            this.f14900e = -1.0f;
            this.f14901f = -1;
            this.f14902g = -1;
            this.f14903h = 16777215;
            this.f14904i = 16777215;
        }

        public a(int i11, int i12) {
            super(new ViewGroup.LayoutParams(i11, i12));
            this.f14896a = 1;
            this.f14897b = 0.0f;
            this.f14898c = 1.0f;
            this.f14899d = -1;
            this.f14900e = -1.0f;
            this.f14901f = -1;
            this.f14902g = -1;
            this.f14903h = 16777215;
            this.f14904i = 16777215;
        }

        public a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f14896a = 1;
            this.f14897b = 0.0f;
            this.f14898c = 1.0f;
            this.f14899d = -1;
            this.f14900e = -1.0f;
            this.f14901f = -1;
            this.f14902g = -1;
            this.f14903h = 16777215;
            this.f14904i = 16777215;
        }

        protected a(Parcel parcel) {
            super(0, 0);
            this.f14896a = 1;
            this.f14897b = 0.0f;
            this.f14898c = 1.0f;
            this.f14899d = -1;
            this.f14900e = -1.0f;
            this.f14901f = -1;
            this.f14902g = -1;
            this.f14903h = 16777215;
            this.f14904i = 16777215;
            this.f14896a = parcel.readInt();
            this.f14897b = parcel.readFloat();
            this.f14898c = parcel.readFloat();
            this.f14899d = parcel.readInt();
            this.f14900e = parcel.readFloat();
            this.f14901f = parcel.readInt();
            this.f14902g = parcel.readInt();
            this.f14903h = parcel.readInt();
            this.f14904i = parcel.readInt();
            this.f14905j = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    @Override // com.google.android.flexbox.a
    public void n(int i11, View view) {
    }
}
