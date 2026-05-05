package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends LinearLayoutCompat implements e.b, androidx.appcompat.view.menu.k {
    private j.a A;
    e.a B;
    private boolean C;
    private int D;
    private int E;
    private int F;
    e H;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private androidx.appcompat.view.menu.e f3203p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Context f3204q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f3205r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f3206x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private androidx.appcompat.widget.c f3207y;

    public interface a {
        boolean a();

        boolean b();
    }

    public static class c extends LinearLayoutCompat.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f3208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public int f3209b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public int f3210c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f3211d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f3212e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f3213f;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(c cVar) {
            super((ViewGroup.LayoutParams) cVar);
            this.f3208a = cVar.f3208a;
        }

        public c(int i11, int i12) {
            super(i11, i12);
            this.f3208a = false;
        }
    }

    private class d implements e.a {
        d() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(@NonNull androidx.appcompat.view.menu.e eVar, @NonNull MenuItem menuItem) {
            e eVar2 = ActionMenuView.this.H;
            return eVar2 != null && eVar2.onMenuItemClick(menuItem);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(@NonNull androidx.appcompat.view.menu.e eVar) {
            e.a aVar = ActionMenuView.this.B;
            if (aVar != null) {
                aVar.b(eVar);
            }
        }
    }

    public interface e {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public ActionMenuView(@NonNull Context context) {
        this(context, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static int J(android.view.View r5, int r6, int r7, int r8, int r9) {
        /*
            android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
            androidx.appcompat.widget.ActionMenuView$c r0 = (androidx.appcompat.widget.ActionMenuView.c) r0
            int r1 = android.view.View.MeasureSpec.getSize(r8)
            int r1 = r1 - r9
            int r8 = android.view.View.MeasureSpec.getMode(r8)
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r8)
            boolean r9 = r5 instanceof androidx.appcompat.view.menu.ActionMenuItemView
            if (r9 == 0) goto L1b
            r9 = r5
            androidx.appcompat.view.menu.ActionMenuItemView r9 = (androidx.appcompat.view.menu.ActionMenuItemView) r9
            goto L1c
        L1b:
            r9 = 0
        L1c:
            r1 = 0
            r2 = 1
            if (r9 == 0) goto L28
            boolean r9 = r9.s()
            if (r9 == 0) goto L28
            r9 = r2
            goto L29
        L28:
            r9 = r1
        L29:
            if (r7 <= 0) goto L4c
            r3 = 2
            if (r9 == 0) goto L30
            if (r7 < r3) goto L4c
        L30:
            int r7 = r7 * r6
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r4)
            r5.measure(r7, r8)
            int r7 = r5.getMeasuredWidth()
            int r4 = r7 / r6
            int r7 = r7 % r6
            if (r7 == 0) goto L45
            int r4 = r4 + 1
        L45:
            if (r9 == 0) goto L4a
            if (r4 >= r3) goto L4a
            goto L4d
        L4a:
            r3 = r4
            goto L4d
        L4c:
            r3 = r1
        L4d:
            boolean r7 = r0.f3208a
            if (r7 != 0) goto L54
            if (r9 == 0) goto L54
            r1 = r2
        L54:
            r0.f3211d = r1
            r0.f3209b = r3
            int r6 = r6 * r3
            r7 = 1073741824(0x40000000, float:2.0)
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r7)
            r5.measure(r6, r8)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionMenuView.J(android.view.View, int, int, int, int):int");
    }

    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v48 */
    private void K(int i11, int i12) {
        long j11;
        int i13;
        int i14;
        boolean z11;
        boolean z12;
        ?? r32;
        int i15;
        int mode = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i12, paddingTop, -2);
        int i16 = size - paddingLeft;
        int i17 = this.E;
        int i18 = i16 / i17;
        int i19 = i16 % i17;
        if (i18 == 0) {
            setMeasuredDimension(i16, 0);
            return;
        }
        int i21 = i17 + (i19 / i18);
        int childCount = getChildCount();
        int iMax = 0;
        int i22 = 0;
        boolean z13 = false;
        int i23 = 0;
        int iMax2 = 0;
        int i24 = 0;
        long j12 = 0;
        while (i22 < childCount) {
            View childAt = getChildAt(i22);
            int i25 = size2;
            if (childAt.getVisibility() == 8) {
                i15 = i21;
            } else {
                boolean z14 = childAt instanceof ActionMenuItemView;
                i23++;
                if (z14) {
                    int i26 = this.F;
                    z12 = z14;
                    r32 = 0;
                    childAt.setPadding(i26, 0, i26, 0);
                } else {
                    z12 = z14;
                    r32 = 0;
                }
                c cVar = (c) childAt.getLayoutParams();
                cVar.f3213f = r32;
                cVar.f3210c = r32;
                cVar.f3209b = r32;
                cVar.f3211d = r32;
                ((LinearLayout.LayoutParams) cVar).leftMargin = r32;
                ((LinearLayout.LayoutParams) cVar).rightMargin = r32;
                cVar.f3212e = z12 && ((ActionMenuItemView) childAt).s();
                int iJ = J(childAt, i21, cVar.f3208a ? 1 : i18, childMeasureSpec, paddingTop);
                iMax2 = Math.max(iMax2, iJ);
                i15 = i21;
                if (cVar.f3211d) {
                    i24++;
                }
                if (cVar.f3208a) {
                    z13 = true;
                }
                i18 -= iJ;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (iJ == 1) {
                    j12 |= (long) (1 << i22);
                }
            }
            i22++;
            size2 = i25;
            i21 = i15;
        }
        int i27 = size2;
        int i28 = i21;
        char c11 = 2;
        boolean z15 = z13 && i23 == 2;
        boolean z16 = false;
        while (i24 > 0 && i18 > 0) {
            int i29 = Integer.MAX_VALUE;
            long j13 = 0;
            char c12 = c11;
            int i31 = 0;
            int i32 = 0;
            j11 = 1;
            while (i32 < childCount) {
                c cVar2 = (c) getChildAt(i32).getLayoutParams();
                boolean z17 = z15;
                if (cVar2.f3211d) {
                    int i33 = cVar2.f3209b;
                    if (i33 < i29) {
                        j13 = 1 << i32;
                        i29 = i33;
                        i31 = 1;
                    } else if (i33 == i29) {
                        j13 |= 1 << i32;
                        i31++;
                    }
                }
                i32++;
                z15 = z17;
            }
            boolean z18 = z15;
            j12 |= j13;
            if (i31 > i18) {
                break;
            }
            int i34 = i29 + 1;
            int i35 = 0;
            while (i35 < childCount) {
                View childAt2 = getChildAt(i35);
                c cVar3 = (c) childAt2.getLayoutParams();
                long j14 = 1 << i35;
                if ((j13 & j14) == 0) {
                    if (cVar3.f3209b == i34) {
                        j12 |= j14;
                    }
                    i14 = i35;
                } else {
                    if (!z18 || !cVar3.f3212e) {
                        i14 = i35;
                        z11 = true;
                    } else if (i18 == 1) {
                        int i36 = this.F;
                        z11 = true;
                        i14 = i35;
                        childAt2.setPadding(i36 + i28, 0, i36, 0);
                    } else {
                        i14 = i35;
                        z11 = true;
                    }
                    cVar3.f3209b++;
                    cVar3.f3213f = z11;
                    i18--;
                }
                i35 = i14 + 1;
            }
            c11 = c12;
            z15 = z18;
            z16 = true;
        }
        j11 = 1;
        boolean z19 = !z13 && i23 == 1;
        if (i18 <= 0 || j12 == 0 || (i18 >= i23 - 1 && !z19 && iMax2 <= 1)) {
            i13 = 0;
        } else {
            float fBitCount = Long.bitCount(j12);
            if (z19) {
                i13 = 0;
            } else {
                if ((j12 & j11) != 0) {
                    i13 = 0;
                    if (!((c) getChildAt(0).getLayoutParams()).f3212e) {
                        fBitCount -= 0.5f;
                    }
                } else {
                    i13 = 0;
                }
                int i37 = childCount - 1;
                if ((j12 & ((long) (1 << i37))) != 0 && !((c) getChildAt(i37).getLayoutParams()).f3212e) {
                    fBitCount -= 0.5f;
                }
            }
            int i38 = fBitCount > 0.0f ? (int) ((i18 * i28) / fBitCount) : i13;
            boolean z21 = z16;
            for (int i39 = i13; i39 < childCount; i39++) {
                if ((j12 & ((long) (1 << i39))) != 0) {
                    View childAt3 = getChildAt(i39);
                    c cVar4 = (c) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        cVar4.f3210c = i38;
                        cVar4.f3213f = true;
                        if (i39 == 0 && !cVar4.f3212e) {
                            ((LinearLayout.LayoutParams) cVar4).leftMargin = (-i38) / 2;
                        }
                        z21 = true;
                    } else if (cVar4.f3208a) {
                        cVar4.f3210c = i38;
                        cVar4.f3213f = true;
                        ((LinearLayout.LayoutParams) cVar4).rightMargin = (-i38) / 2;
                        z21 = true;
                    } else {
                        if (i39 != 0) {
                            ((LinearLayout.LayoutParams) cVar4).leftMargin = i38 / 2;
                        }
                        if (i39 != childCount - 1) {
                            ((LinearLayout.LayoutParams) cVar4).rightMargin = i38 / 2;
                        }
                    }
                }
            }
            z16 = z21;
        }
        if (z16) {
            for (int i41 = i13; i41 < childCount; i41++) {
                View childAt4 = getChildAt(i41);
                c cVar5 = (c) childAt4.getLayoutParams();
                if (cVar5.f3213f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((cVar5.f3209b * i28) + cVar5.f3210c, WXVideoFileObject.FILE_SIZE_LIMIT), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i16, mode != 1073741824 ? iMax : i27);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public c generateDefaultLayoutParams() {
        c cVar = new c(-2, -2);
        ((LinearLayout.LayoutParams) cVar).gravity = 16;
        return cVar;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public c generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public c generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return generateDefaultLayoutParams();
        }
        c cVar = layoutParams instanceof c ? new c((c) layoutParams) : new c(layoutParams);
        if (((LinearLayout.LayoutParams) cVar).gravity <= 0) {
            ((LinearLayout.LayoutParams) cVar).gravity = 16;
        }
        return cVar;
    }

    public c D() {
        c cVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        cVarGenerateDefaultLayoutParams.f3208a = true;
        return cVarGenerateDefaultLayoutParams;
    }

    protected boolean E(int i11) {
        boolean zA = false;
        if (i11 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i11 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i11);
        if (i11 < getChildCount() && (childAt instanceof a)) {
            zA = ((a) childAt).a();
        }
        return (i11 <= 0 || !(childAt2 instanceof a)) ? zA : ((a) childAt2).b() | zA;
    }

    public boolean F() {
        androidx.appcompat.widget.c cVar = this.f3207y;
        return cVar != null && cVar.B();
    }

    public boolean G() {
        androidx.appcompat.widget.c cVar = this.f3207y;
        return cVar != null && cVar.D();
    }

    public boolean H() {
        androidx.appcompat.widget.c cVar = this.f3207y;
        return cVar != null && cVar.E();
    }

    public boolean I() {
        return this.f3206x;
    }

    public androidx.appcompat.view.menu.e L() {
        return this.f3203p;
    }

    public boolean M() {
        androidx.appcompat.widget.c cVar = this.f3207y;
        return cVar != null && cVar.K();
    }

    @Override // androidx.appcompat.view.menu.k
    public void a(androidx.appcompat.view.menu.e eVar) {
        this.f3203p = eVar;
    }

    @Override // androidx.appcompat.view.menu.e.b
    public boolean b(androidx.appcompat.view.menu.g gVar) {
        return this.f3203p.M(gVar, 0);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public Menu getMenu() {
        if (this.f3203p == null) {
            Context context = getContext();
            androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
            this.f3203p = eVar;
            eVar.S(new d());
            androidx.appcompat.widget.c cVar = new androidx.appcompat.widget.c(context);
            this.f3207y = cVar;
            cVar.J(true);
            androidx.appcompat.widget.c cVar2 = this.f3207y;
            j.a bVar = this.A;
            if (bVar == null) {
                bVar = new b();
            }
            cVar2.d(bVar);
            this.f3203p.c(this.f3207y, this.f3204q);
            this.f3207y.H(this);
        }
        return this.f3203p;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        return this.f3207y.A();
    }

    public int getPopupTheme() {
        return this.f3205r;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        androidx.appcompat.widget.c cVar = this.f3207y;
        if (cVar != null) {
            cVar.f(false);
            if (this.f3207y.E()) {
                this.f3207y.B();
                this.f3207y.K();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int width;
        int paddingLeft;
        if (!this.C) {
            super.onLayout(z11, i11, i12, i13, i14);
            return;
        }
        int childCount = getChildCount();
        int i15 = (i14 - i12) / 2;
        int dividerWidth = getDividerWidth();
        int i16 = i13 - i11;
        int paddingRight = (i16 - getPaddingRight()) - getPaddingLeft();
        boolean zB = d1.b(this);
        int i17 = 0;
        int i18 = 0;
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt = getChildAt(i19);
            if (childAt.getVisibility() != 8) {
                c cVar = (c) childAt.getLayoutParams();
                if (cVar.f3208a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (E(i19)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zB) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) cVar).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) cVar).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i21 = i15 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i21, width, measuredHeight + i21);
                    paddingRight -= measuredWidth;
                    i17 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) cVar).leftMargin) + ((LinearLayout.LayoutParams) cVar).rightMargin;
                    E(i19);
                    i18++;
                }
            }
        }
        if (childCount == 1 && i17 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i22 = (i16 / 2) - (measuredWidth2 / 2);
            int i23 = i15 - (measuredHeight2 / 2);
            childAt2.layout(i22, i23, measuredWidth2 + i22, measuredHeight2 + i23);
            return;
        }
        int i24 = i18 - (i17 ^ 1);
        int iMax = Math.max(0, i24 > 0 ? paddingRight / i24 : 0);
        if (zB) {
            int width2 = getWidth() - getPaddingRight();
            for (int i25 = 0; i25 < childCount; i25++) {
                View childAt3 = getChildAt(i25);
                c cVar2 = (c) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !cVar2.f3208a) {
                    int i26 = width2 - ((LinearLayout.LayoutParams) cVar2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i27 = i15 - (measuredHeight3 / 2);
                    childAt3.layout(i26 - measuredWidth3, i27, i26, measuredHeight3 + i27);
                    width2 = i26 - ((measuredWidth3 + ((LinearLayout.LayoutParams) cVar2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i28 = 0; i28 < childCount; i28++) {
            View childAt4 = getChildAt(i28);
            c cVar3 = (c) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !cVar3.f3208a) {
                int i29 = paddingLeft2 + ((LinearLayout.LayoutParams) cVar3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i31 = i15 - (measuredHeight4 / 2);
                childAt4.layout(i29, i31, i29 + measuredWidth4, measuredHeight4 + i31);
                paddingLeft2 = i29 + measuredWidth4 + ((LinearLayout.LayoutParams) cVar3).rightMargin + iMax;
            }
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    protected void onMeasure(int i11, int i12) {
        androidx.appcompat.view.menu.e eVar;
        boolean z11 = this.C;
        boolean z12 = View.MeasureSpec.getMode(i11) == 1073741824;
        this.C = z12;
        if (z11 != z12) {
            this.D = 0;
        }
        int size = View.MeasureSpec.getSize(i11);
        if (this.C && (eVar = this.f3203p) != null && size != this.D) {
            this.D = size;
            eVar.L(true);
        }
        int childCount = getChildCount();
        if (this.C && childCount > 0) {
            K(i11, i12);
            return;
        }
        for (int i13 = 0; i13 < childCount; i13++) {
            c cVar = (c) getChildAt(i13).getLayoutParams();
            ((LinearLayout.LayoutParams) cVar).rightMargin = 0;
            ((LinearLayout.LayoutParams) cVar).leftMargin = 0;
        }
        super.onMeasure(i11, i12);
    }

    public void setExpandedActionViewsExclusive(boolean z11) {
        this.f3207y.G(z11);
    }

    public void setMenuCallbacks(j.a aVar, e.a aVar2) {
        this.A = aVar;
        this.B = aVar2;
    }

    public void setOnMenuItemClickListener(e eVar) {
        this.H = eVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        this.f3207y.I(drawable);
    }

    public void setOverflowReserved(boolean z11) {
        this.f3206x = z11;
    }

    public void setPopupTheme(int i11) {
        if (this.f3205r != i11) {
            this.f3205r = i11;
            if (i11 == 0) {
                this.f3204q = getContext();
            } else {
                this.f3204q = new ContextThemeWrapper(getContext(), i11);
            }
        }
    }

    public void setPresenter(androidx.appcompat.widget.c cVar) {
        this.f3207y = cVar;
        cVar.H(this);
    }

    public void z() {
        androidx.appcompat.widget.c cVar = this.f3207y;
        if (cVar != null) {
            cVar.y();
        }
    }

    public ActionMenuView(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f11 = context.getResources().getDisplayMetrics().density;
        this.E = (int) (56.0f * f11);
        this.F = (int) (f11 * 4.0f);
        this.f3204q = context;
        this.f3205r = 0;
    }

    private static class b implements j.a {
        b() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean c(@NonNull androidx.appcompat.view.menu.e eVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void b(@NonNull androidx.appcompat.view.menu.e eVar, boolean z11) {
        }
    }
}
