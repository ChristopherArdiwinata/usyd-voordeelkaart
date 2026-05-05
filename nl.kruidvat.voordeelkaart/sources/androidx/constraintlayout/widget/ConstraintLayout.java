package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import w6.d;
import w6.e;
import x6.b;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    private static final boolean DEBUG = false;
    private static final boolean DEBUG_DRAW_CONSTRAINTS = false;
    public static final int DESIGN_INFO_ID = 0;
    private static final boolean OPTIMIZE_HEIGHT_CHANGE = false;
    private static final String TAG = "ConstraintLayout";
    private static final boolean USE_CONSTRAINTS_HELPER = true;
    public static final String VERSION = "ConstraintLayout-2.2.0-alpha04";
    private static k sSharedValues;
    SparseArray<View> mChildrenByIds;
    private ArrayList<androidx.constraintlayout.widget.b> mConstraintHelpers;
    protected androidx.constraintlayout.widget.c mConstraintLayoutSpec;
    private androidx.constraintlayout.widget.d mConstraintSet;
    private int mConstraintSetId;
    private HashMap<String, Integer> mDesignIds;
    protected boolean mDirtyHierarchy;
    private int mLastMeasureHeight;
    int mLastMeasureHeightMode;
    int mLastMeasureHeightSize;
    private int mLastMeasureWidth;
    int mLastMeasureWidthMode;
    int mLastMeasureWidthSize;
    protected w6.f mLayoutWidget;
    private int mMaxHeight;
    private int mMaxWidth;
    c mMeasurer;
    private p6.e mMetrics;
    private int mMinHeight;
    private int mMinWidth;
    private ArrayList<d> mModifiers;
    private int mOnMeasureHeightMeasureSpec;
    private int mOnMeasureWidthMeasureSpec;
    private int mOptimizationLevel;
    private SparseArray<w6.e> mTempMapIdToWidget;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5722a;

        static {
            int[] iArr = new int[e.b.values().length];
            f5722a = iArr;
            try {
                iArr[e.b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5722a[e.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5722a[e.b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5722a[e.b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    class c implements b.InterfaceC1273b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ConstraintLayout f5773a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5774b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f5775c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f5776d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f5777e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f5778f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f5779g;

        c(ConstraintLayout constraintLayout) {
            this.f5773a = constraintLayout;
        }

        private boolean d(int i11, int i12, int i13) {
            if (i11 == i12) {
                return ConstraintLayout.USE_CONSTRAINTS_HELPER;
            }
            int mode = View.MeasureSpec.getMode(i11);
            int mode2 = View.MeasureSpec.getMode(i12);
            int size = View.MeasureSpec.getSize(i12);
            if (mode2 != 1073741824) {
                return false;
            }
            if ((mode == Integer.MIN_VALUE || mode == 0) && i13 == size) {
                return ConstraintLayout.USE_CONSTRAINTS_HELPER;
            }
            return false;
        }

        @Override // x6.b.InterfaceC1273b
        public final void a() {
            int childCount = this.f5773a.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = this.f5773a.getChildAt(i11);
                if (childAt instanceof h) {
                    ((h) childAt).b(this.f5773a);
                }
            }
            int size = this.f5773a.mConstraintHelpers.size();
            if (size > 0) {
                for (int i12 = 0; i12 < size; i12++) {
                    ((androidx.constraintlayout.widget.b) this.f5773a.mConstraintHelpers.get(i12)).s(this.f5773a);
                }
            }
        }

        @Override // x6.b.InterfaceC1273b
        public final void b(w6.e eVar, b.a aVar) {
            int iMakeMeasureSpec;
            int iMakeMeasureSpec2;
            int baseline;
            int iMax;
            int iMax2;
            int i11;
            if (eVar == null) {
                return;
            }
            if (eVar.Z() == 8 && !eVar.n0()) {
                aVar.f86041e = 0;
                aVar.f86042f = 0;
                aVar.f86043g = 0;
                return;
            }
            if (eVar.N() == null) {
                return;
            }
            ConstraintLayout.access$000(ConstraintLayout.this);
            e.b bVar = aVar.f86037a;
            e.b bVar2 = aVar.f86038b;
            int i12 = aVar.f86039c;
            int i13 = aVar.f86040d;
            int i14 = this.f5774b + this.f5775c;
            int i15 = this.f5776d;
            View view = (View) eVar.u();
            int[] iArr = a.f5722a;
            int i16 = iArr[bVar.ordinal()];
            if (i16 == 1) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12, WXVideoFileObject.FILE_SIZE_LIMIT);
            } else if (i16 == 2) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f5778f, i15, -2);
            } else if (i16 == 3) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f5778f, i15 + eVar.D(), -1);
            } else if (i16 != 4) {
                iMakeMeasureSpec = 0;
            } else {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f5778f, i15, -2);
                boolean z11 = eVar.f83119w == 1;
                int i17 = aVar.f86046j;
                if (i17 == b.a.f86035l || i17 == b.a.f86036m) {
                    boolean z12 = view.getMeasuredHeight() == eVar.z();
                    if (aVar.f86046j == b.a.f86036m || !z11 || ((z11 && z12) || (view instanceof h) || eVar.r0())) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(eVar.a0(), WXVideoFileObject.FILE_SIZE_LIMIT);
                    }
                }
            }
            int i18 = iArr[bVar2.ordinal()];
            if (i18 == 1) {
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i13, WXVideoFileObject.FILE_SIZE_LIMIT);
            } else if (i18 == 2) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f5779g, i14, -2);
            } else if (i18 == 3) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f5779g, i14 + eVar.Y(), -1);
            } else if (i18 != 4) {
                iMakeMeasureSpec2 = 0;
            } else {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f5779g, i14, -2);
                boolean z13 = eVar.f83121x == 1;
                int i19 = aVar.f86046j;
                if (i19 == b.a.f86035l || i19 == b.a.f86036m) {
                    boolean z14 = view.getMeasuredWidth() == eVar.a0();
                    if (aVar.f86046j == b.a.f86036m || !z13 || ((z13 && z14) || (view instanceof h) || eVar.s0())) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(eVar.z(), WXVideoFileObject.FILE_SIZE_LIMIT);
                    }
                }
            }
            w6.f fVar = (w6.f) eVar.N();
            if (fVar != null && w6.k.b(ConstraintLayout.this.mOptimizationLevel, 256) && view.getMeasuredWidth() == eVar.a0() && view.getMeasuredWidth() < fVar.a0() && view.getMeasuredHeight() == eVar.z() && view.getMeasuredHeight() < fVar.z() && view.getBaseline() == eVar.r() && !eVar.q0() && d(eVar.E(), iMakeMeasureSpec, eVar.a0()) && d(eVar.F(), iMakeMeasureSpec2, eVar.z())) {
                aVar.f86041e = eVar.a0();
                aVar.f86042f = eVar.z();
                aVar.f86043g = eVar.r();
                return;
            }
            e.b bVar3 = e.b.MATCH_CONSTRAINT;
            boolean z15 = bVar == bVar3;
            boolean z16 = bVar2 == bVar3;
            e.b bVar4 = e.b.MATCH_PARENT;
            boolean z17 = bVar2 == bVar4 || bVar2 == e.b.FIXED;
            boolean z18 = bVar == bVar4 || bVar == e.b.FIXED;
            boolean z19 = z15 && eVar.f83086f0 > 0.0f;
            boolean z21 = z16 && eVar.f83086f0 > 0.0f;
            if (view == null) {
                return;
            }
            b bVar5 = (b) view.getLayoutParams();
            int i21 = aVar.f86046j;
            if (i21 != b.a.f86035l && i21 != b.a.f86036m && z15 && eVar.f83119w == 0 && z16 && eVar.f83121x == 0) {
                i11 = -1;
                iMax2 = 0;
                baseline = 0;
                iMax = 0;
            } else {
                if ((view instanceof m) && (eVar instanceof w6.m)) {
                    ((m) view).x((w6.m) eVar, iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                eVar.c1(iMakeMeasureSpec, iMakeMeasureSpec2);
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                int i22 = eVar.f83125z;
                iMax = i22 > 0 ? Math.max(i22, measuredWidth) : measuredWidth;
                int i23 = eVar.A;
                if (i23 > 0) {
                    iMax = Math.min(i23, iMax);
                }
                int i24 = eVar.C;
                iMax2 = i24 > 0 ? Math.max(i24, measuredHeight) : measuredHeight;
                boolean z22 = z18;
                int i25 = eVar.D;
                if (i25 > 0) {
                    iMax2 = Math.min(i25, iMax2);
                }
                boolean z23 = z17;
                if (!w6.k.b(ConstraintLayout.this.mOptimizationLevel, 1)) {
                    if (z19 && z23) {
                        iMax = (int) ((iMax2 * eVar.f83086f0) + 0.5f);
                    } else if (z21 && z22) {
                        iMax2 = (int) ((iMax / eVar.f83086f0) + 0.5f);
                    }
                }
                if (measuredWidth != iMax || measuredHeight != iMax2) {
                    if (measuredWidth != iMax) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, WXVideoFileObject.FILE_SIZE_LIMIT);
                    }
                    if (measuredHeight != iMax2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, WXVideoFileObject.FILE_SIZE_LIMIT);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    eVar.c1(iMakeMeasureSpec, iMakeMeasureSpec2);
                    iMax = view.getMeasuredWidth();
                    iMax2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
                i11 = -1;
            }
            boolean z24 = baseline != i11 ? ConstraintLayout.USE_CONSTRAINTS_HELPER : false;
            aVar.f86045i = (iMax == aVar.f86039c && iMax2 == aVar.f86040d) ? false : ConstraintLayout.USE_CONSTRAINTS_HELPER;
            if (bVar5.f5736g0) {
                z24 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            }
            if (z24 && baseline != -1 && eVar.r() != baseline) {
                aVar.f86045i = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            }
            aVar.f86041e = iMax;
            aVar.f86042f = iMax2;
            aVar.f86044h = z24;
            aVar.f86043g = baseline;
            ConstraintLayout.access$000(ConstraintLayout.this);
        }

        public void c(int i11, int i12, int i13, int i14, int i15, int i16) {
            this.f5774b = i13;
            this.f5775c = i14;
            this.f5776d = i15;
            this.f5777e = i16;
            this.f5778f = i11;
            this.f5779g = i12;
        }
    }

    public interface d {
        boolean a(int i11, int i12, int i13, View view, b bVar);
    }

    public ConstraintLayout(@NonNull Context context) {
        super(context);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new w6.f();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new c(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(null, 0, 0);
    }

    static /* synthetic */ p6.e access$000(ConstraintLayout constraintLayout) {
        constraintLayout.getClass();
        return null;
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int iMax2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static k getSharedValues() {
        if (sSharedValues == null) {
            sSharedValues = new k();
        }
        return sSharedValues;
    }

    private w6.e getTargetWidget(int i11) {
        if (i11 == 0) {
            return this.mLayoutWidget;
        }
        View viewFindViewById = this.mChildrenByIds.get(i11);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i11)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.mLayoutWidget;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((b) viewFindViewById.getLayoutParams()).f5766v0;
    }

    private void init(AttributeSet attributeSet, int i11, int i12) {
        this.mLayoutWidget.I0(this);
        this.mLayoutWidget.e2(this.mMeasurer);
        this.mChildrenByIds.put(getId(), this);
        this.mConstraintSet = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, j.V0, i11, i12);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i13 = 0; i13 < indexCount; i13++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i13);
                if (index == j.f5993f1) {
                    this.mMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinWidth);
                } else if (index == j.f6004g1) {
                    this.mMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinHeight);
                } else if (index == j.f5971d1) {
                    this.mMaxWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxWidth);
                } else if (index == j.f5982e1) {
                    this.mMaxHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxHeight);
                } else if (index == j.O2) {
                    this.mOptimizationLevel = typedArrayObtainStyledAttributes.getInt(index, this.mOptimizationLevel);
                } else if (index == j.J1) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            parseLayoutDescription(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.mConstraintLayoutSpec = null;
                        }
                    }
                } else if (index == j.f6081n1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
                        this.mConstraintSet = dVar;
                        dVar.C(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.mConstraintSet = null;
                    }
                    this.mConstraintSetId = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.mLayoutWidget.f2(this.mOptimizationLevel);
    }

    private void markHierarchyDirty() {
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
    }

    private void setChildrenConstraints() {
        boolean zIsInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            w6.e viewWidget = getViewWidget(getChildAt(i11));
            if (viewWidget != null) {
                viewWidget.x0();
            }
        }
        if (zIsInEditMode) {
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    setDesignInformation(0, resourceName, Integer.valueOf(childAt.getId()));
                    int iIndexOf = resourceName.indexOf(47);
                    if (iIndexOf != -1) {
                        resourceName = resourceName.substring(iIndexOf + 1);
                    }
                    getTargetWidget(childAt.getId()).J0(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.mConstraintSetId != -1) {
            for (int i13 = 0; i13 < childCount; i13++) {
                View childAt2 = getChildAt(i13);
                if (childAt2.getId() == this.mConstraintSetId && (childAt2 instanceof e)) {
                    this.mConstraintSet = ((e) childAt2).getConstraintSet();
                }
            }
        }
        androidx.constraintlayout.widget.d dVar = this.mConstraintSet;
        if (dVar != null) {
            dVar.k(this, USE_CONSTRAINTS_HELPER);
        }
        this.mLayoutWidget.C1();
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i14 = 0; i14 < size; i14++) {
                this.mConstraintHelpers.get(i14).u(this);
            }
        }
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt3 = getChildAt(i15);
            if (childAt3 instanceof h) {
                ((h) childAt3).c(this);
            }
        }
        this.mTempMapIdToWidget.clear();
        this.mTempMapIdToWidget.put(0, this.mLayoutWidget);
        this.mTempMapIdToWidget.put(getId(), this.mLayoutWidget);
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt4 = getChildAt(i16);
            this.mTempMapIdToWidget.put(childAt4.getId(), getViewWidget(childAt4));
        }
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt5 = getChildAt(i17);
            w6.e viewWidget2 = getViewWidget(childAt5);
            if (viewWidget2 != null) {
                b bVar = (b) childAt5.getLayoutParams();
                this.mLayoutWidget.c(viewWidget2);
                applyConstraintsFromLayoutParams(zIsInEditMode, childAt5, viewWidget2, bVar, this.mTempMapIdToWidget);
            }
        }
    }

    private void setWidgetBaseline(w6.e eVar, b bVar, SparseArray<w6.e> sparseArray, int i11, d.a aVar) {
        View view = this.mChildrenByIds.get(i11);
        w6.e eVar2 = sparseArray.get(i11);
        if (eVar2 == null || view == null || !(view.getLayoutParams() instanceof b)) {
            return;
        }
        bVar.f5736g0 = USE_CONSTRAINTS_HELPER;
        d.a aVar2 = d.a.BASELINE;
        if (aVar == aVar2) {
            b bVar2 = (b) view.getLayoutParams();
            bVar2.f5736g0 = USE_CONSTRAINTS_HELPER;
            bVar2.f5766v0.R0(USE_CONSTRAINTS_HELPER);
        }
        eVar.q(aVar2).b(eVar2.q(aVar), bVar.D, bVar.C, USE_CONSTRAINTS_HELPER);
        eVar.R0(USE_CONSTRAINTS_HELPER);
        eVar.q(d.a.TOP).q();
        eVar.q(d.a.BOTTOM).q();
    }

    private boolean updateHierarchy() {
        int childCount = getChildCount();
        boolean z11 = false;
        int i11 = 0;
        while (true) {
            if (i11 >= childCount) {
                break;
            }
            if (getChildAt(i11).isLayoutRequested()) {
                z11 = USE_CONSTRAINTS_HELPER;
                break;
            }
            i11++;
        }
        if (z11) {
            setChildrenConstraints();
        }
        return z11;
    }

    public void addValueModifier(d dVar) {
        if (this.mModifiers == null) {
            this.mModifiers = new ArrayList<>();
        }
        this.mModifiers.add(dVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void applyConstraintsFromLayoutParams(boolean r15, android.view.View r16, w6.e r17, androidx.constraintlayout.widget.ConstraintLayout.b r18, android.util.SparseArray<w6.e> r19) {
        /*
            Method dump skipped, instruction units count: 597
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.applyConstraintsFromLayoutParams(boolean, android.view.View, w6.e, androidx.constraintlayout.widget.ConstraintLayout$b, android.util.SparseArray):void");
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<androidx.constraintlayout.widget.b> arrayList = this.mConstraintHelpers;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i11 = 0; i11 < size; i11++) {
                this.mConstraintHelpers.get(i11).t(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i13 = Integer.parseInt(strArrSplit[0]);
                        int i14 = Integer.parseInt(strArrSplit[1]);
                        int i15 = Integer.parseInt(strArrSplit[2]);
                        int i16 = (int) ((i13 / 1080.0f) * width);
                        int i17 = (int) ((i14 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f11 = i16;
                        float f12 = i17;
                        float f13 = i16 + ((int) ((i15 / 1080.0f) * width));
                        canvas.drawLine(f11, f12, f13, f12, paint);
                        float f14 = i17 + ((int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height));
                        canvas.drawLine(f13, f12, f13, f14, paint);
                        canvas.drawLine(f13, f14, f11, f14, paint);
                        canvas.drawLine(f11, f14, f11, f12, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f11, f12, f13, f14, paint);
                        canvas.drawLine(f11, f14, f13, f12, paint);
                    }
                }
            }
        }
    }

    protected boolean dynamicUpdateConstraints(int i11, int i12) {
        boolean zA = false;
        if (this.mModifiers == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        for (d dVar : this.mModifiers) {
            Iterator<w6.e> it = this.mLayoutWidget.z1().iterator();
            while (it.hasNext()) {
                View view = (View) it.next().u();
                zA |= dVar.a(size, size2, view.getId(), view, (b) view.getLayoutParams());
            }
        }
        return zA;
    }

    public void fillMetrics(p6.e eVar) {
        this.mLayoutWidget.Q1(eVar);
    }

    @Override // android.view.View
    public void forceLayout() {
        markHierarchyDirty();
        super.forceLayout();
    }

    public Object getDesignInformation(int i11, Object obj) {
        if (i11 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> map = this.mDesignIds;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.mDesignIds.get(str);
    }

    public int getMaxHeight() {
        return this.mMaxHeight;
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public int getOptimizationLevel() {
        return this.mLayoutWidget.S1();
    }

    public String getSceneString() {
        int id2;
        StringBuilder sb2 = new StringBuilder();
        if (this.mLayoutWidget.f83103o == null) {
            int id3 = getId();
            if (id3 != -1) {
                this.mLayoutWidget.f83103o = getContext().getResources().getResourceEntryName(id3);
            } else {
                this.mLayoutWidget.f83103o = "parent";
            }
        }
        if (this.mLayoutWidget.v() == null) {
            w6.f fVar = this.mLayoutWidget;
            fVar.J0(fVar.f83103o);
            Log.v(TAG, " setDebugName " + this.mLayoutWidget.v());
        }
        for (w6.e eVar : this.mLayoutWidget.z1()) {
            View view = (View) eVar.u();
            if (view != null) {
                if (eVar.f83103o == null && (id2 = view.getId()) != -1) {
                    eVar.f83103o = getContext().getResources().getResourceEntryName(id2);
                }
                if (eVar.v() == null) {
                    eVar.J0(eVar.f83103o);
                    Log.v(TAG, " setDebugName " + eVar.v());
                }
            }
        }
        this.mLayoutWidget.R(sb2);
        return sb2.toString();
    }

    public View getViewById(int i11) {
        return this.mChildrenByIds.get(i11);
    }

    public final w6.e getViewWidget(View view) {
        if (view == this) {
            return this.mLayoutWidget;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof b) {
            return ((b) view.getLayoutParams()).f5766v0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof b) {
            return ((b) view.getLayoutParams()).f5766v0;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isRtl() {
        if ((getContext().getApplicationInfo().flags & 4194304) == 0 || 1 != getLayoutDirection()) {
            return false;
        }
        return USE_CONSTRAINTS_HELPER;
    }

    public void loadLayoutDescription(int i11) {
        if (i11 == 0) {
            this.mConstraintLayoutSpec = null;
            return;
        }
        try {
            this.mConstraintLayoutSpec = new androidx.constraintlayout.widget.c(getContext(), this, i11);
        } catch (Resources.NotFoundException unused) {
            this.mConstraintLayoutSpec = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            b bVar = (b) childAt.getLayoutParams();
            w6.e eVar = bVar.f5766v0;
            if ((childAt.getVisibility() != 8 || bVar.f5738h0 || bVar.f5740i0 || bVar.f5744k0 || zIsInEditMode) && !bVar.f5742j0) {
                int iB0 = eVar.b0();
                int iC0 = eVar.c0();
                int iA0 = eVar.a0() + iB0;
                int iZ = eVar.z() + iC0;
                childAt.layout(iB0, iC0, iA0, iZ);
                if ((childAt instanceof h) && (content = ((h) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iB0, iC0, iA0, iZ);
                }
            }
        }
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i16 = 0; i16 < size; i16++) {
                this.mConstraintHelpers.get(i16).r(this);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        boolean zDynamicUpdateConstraints = this.mDirtyHierarchy | dynamicUpdateConstraints(i11, i12);
        this.mDirtyHierarchy = zDynamicUpdateConstraints;
        if (!zDynamicUpdateConstraints) {
            int childCount = getChildCount();
            int i13 = 0;
            while (true) {
                if (i13 >= childCount) {
                    break;
                }
                if (getChildAt(i13).isLayoutRequested()) {
                    this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
                    break;
                }
                i13++;
            }
        }
        this.mOnMeasureWidthMeasureSpec = i11;
        this.mOnMeasureHeightMeasureSpec = i12;
        this.mLayoutWidget.h2(isRtl());
        if (this.mDirtyHierarchy) {
            this.mDirtyHierarchy = false;
            if (updateHierarchy()) {
                this.mLayoutWidget.j2();
            }
        }
        this.mLayoutWidget.Q1(null);
        resolveSystem(this.mLayoutWidget, this.mOptimizationLevel, i11, i12);
        resolveMeasuredDimension(i11, i12, this.mLayoutWidget.a0(), this.mLayoutWidget.z(), this.mLayoutWidget.Z1(), this.mLayoutWidget.X1());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        w6.e viewWidget = getViewWidget(view);
        if ((view instanceof g) && !(viewWidget instanceof w6.h)) {
            b bVar = (b) view.getLayoutParams();
            w6.h hVar = new w6.h();
            bVar.f5766v0 = hVar;
            bVar.f5738h0 = USE_CONSTRAINTS_HELPER;
            hVar.H1(bVar.Z);
        }
        if (view instanceof androidx.constraintlayout.widget.b) {
            androidx.constraintlayout.widget.b bVar2 = (androidx.constraintlayout.widget.b) view;
            bVar2.w();
            ((b) view.getLayoutParams()).f5740i0 = USE_CONSTRAINTS_HELPER;
            if (!this.mConstraintHelpers.contains(bVar2)) {
                this.mConstraintHelpers.add(bVar2);
            }
        }
        this.mChildrenByIds.put(view.getId(), view);
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.mChildrenByIds.remove(view.getId());
        this.mLayoutWidget.B1(getViewWidget(view));
        this.mConstraintHelpers.remove(view);
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
    }

    protected void parseLayoutDescription(int i11) {
        this.mConstraintLayoutSpec = new androidx.constraintlayout.widget.c(getContext(), this, i11);
    }

    void removeValueModifier(d dVar) {
        if (dVar == null) {
            return;
        }
        this.mModifiers.remove(dVar);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        markHierarchyDirty();
        super.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void resolveMeasuredDimension(int i11, int i12, int i13, int i14, boolean z11, boolean z12) {
        c cVar = this.mMeasurer;
        int i15 = cVar.f5777e;
        int iResolveSizeAndState = View.resolveSizeAndState(i13 + cVar.f5776d, i11, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i14 + i15, i12, 0) & 16777215;
        int iMin = Math.min(this.mMaxWidth, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.mMaxHeight, iResolveSizeAndState2);
        if (z11) {
            iMin |= 16777216;
        }
        if (z12) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
        this.mLastMeasureWidth = iMin;
        this.mLastMeasureHeight = iMin2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void resolveSystem(w6.f fVar, int i11, int i12, int i13) {
        int i14;
        int mode = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i12);
        int mode2 = View.MeasureSpec.getMode(i13);
        int size2 = View.MeasureSpec.getSize(i13);
        int iMax = Math.max(0, getPaddingTop());
        int iMax2 = Math.max(0, getPaddingBottom());
        int i15 = iMax + iMax2;
        int paddingWidth = getPaddingWidth();
        this.mMeasurer.c(i12, i13, iMax, iMax2, paddingWidth, i15);
        int iMax3 = Math.max(0, getPaddingStart());
        int iMax4 = Math.max(0, getPaddingEnd());
        if (iMax3 > 0 || iMax4 > 0) {
            if (isRtl()) {
                i14 = iMax4;
            }
            int i16 = size - paddingWidth;
            int i17 = size2 - i15;
            setSelfDimensionBehaviour(fVar, mode, i16, mode2, i17);
            fVar.a2(i11, mode, i16, mode2, i17, this.mLastMeasureWidth, this.mLastMeasureHeight, i14, iMax);
        }
        iMax3 = Math.max(0, getPaddingLeft());
        i14 = iMax3;
        int i162 = size - paddingWidth;
        int i172 = size2 - i15;
        setSelfDimensionBehaviour(fVar, mode, i162, mode2, i172);
        fVar.a2(i11, mode, i162, mode2, i172, this.mLastMeasureWidth, this.mLastMeasureHeight, i14, iMax);
    }

    public void setConstraintSet(androidx.constraintlayout.widget.d dVar) {
        this.mConstraintSet = dVar;
    }

    public void setDesignInformation(int i11, Object obj, Object obj2) {
        if (i11 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.mDesignIds == null) {
                this.mDesignIds = new HashMap<>();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            this.mDesignIds.put(strSubstring, (Integer) obj2);
        }
    }

    @Override // android.view.View
    public void setId(int i11) {
        this.mChildrenByIds.remove(getId());
        super.setId(i11);
        this.mChildrenByIds.put(getId(), this);
    }

    public void setMaxHeight(int i11) {
        if (i11 == this.mMaxHeight) {
            return;
        }
        this.mMaxHeight = i11;
        requestLayout();
    }

    public void setMaxWidth(int i11) {
        if (i11 == this.mMaxWidth) {
            return;
        }
        this.mMaxWidth = i11;
        requestLayout();
    }

    public void setMinHeight(int i11) {
        if (i11 == this.mMinHeight) {
            return;
        }
        this.mMinHeight = i11;
        requestLayout();
    }

    public void setMinWidth(int i11) {
        if (i11 == this.mMinWidth) {
            return;
        }
        this.mMinWidth = i11;
        requestLayout();
    }

    public void setOnConstraintsChanged(f fVar) {
        androidx.constraintlayout.widget.c cVar = this.mConstraintLayoutSpec;
        if (cVar != null) {
            cVar.c(fVar);
        }
    }

    public void setOptimizationLevel(int i11) {
        this.mOptimizationLevel = i11;
        this.mLayoutWidget.f2(i11);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003e A[PHI: r2
      0x003e: PHI (r2v4 w6.e$b) = (r2v3 w6.e$b), (r2v0 w6.e$b) binds: [B:21:0x004a, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void setSelfDimensionBehaviour(w6.f r8, int r9, int r10, int r11, int r12) {
        /*
            r7 = this;
            androidx.constraintlayout.widget.ConstraintLayout$c r0 = r7.mMeasurer
            int r1 = r0.f5777e
            int r0 = r0.f5776d
            w6.e$b r2 = w6.e.b.FIXED
            int r3 = r7.getChildCount()
            r4 = 1073741824(0x40000000, float:2.0)
            r5 = 0
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r9 == r6) goto L2e
            if (r9 == 0) goto L23
            if (r9 == r4) goto L1a
            r9 = r2
        L18:
            r10 = r5
            goto L38
        L1a:
            int r9 = r7.mMaxWidth
            int r9 = r9 - r0
            int r10 = java.lang.Math.min(r9, r10)
            r9 = r2
            goto L38
        L23:
            w6.e$b r9 = w6.e.b.WRAP_CONTENT
            if (r3 != 0) goto L18
            int r10 = r7.mMinWidth
            int r10 = java.lang.Math.max(r5, r10)
            goto L38
        L2e:
            w6.e$b r9 = w6.e.b.WRAP_CONTENT
            if (r3 != 0) goto L38
            int r10 = r7.mMinWidth
            int r10 = java.lang.Math.max(r5, r10)
        L38:
            if (r11 == r6) goto L53
            if (r11 == 0) goto L48
            if (r11 == r4) goto L40
        L3e:
            r12 = r5
            goto L5d
        L40:
            int r11 = r7.mMaxHeight
            int r11 = r11 - r1
            int r12 = java.lang.Math.min(r11, r12)
            goto L5d
        L48:
            w6.e$b r2 = w6.e.b.WRAP_CONTENT
            if (r3 != 0) goto L3e
            int r11 = r7.mMinHeight
            int r12 = java.lang.Math.max(r5, r11)
            goto L5d
        L53:
            w6.e$b r2 = w6.e.b.WRAP_CONTENT
            if (r3 != 0) goto L5d
            int r11 = r7.mMinHeight
            int r12 = java.lang.Math.max(r5, r11)
        L5d:
            int r11 = r8.a0()
            if (r10 != r11) goto L69
            int r11 = r8.z()
            if (r12 == r11) goto L6c
        L69:
            r8.W1()
        L6c:
            r8.t1(r5)
            r8.u1(r5)
            int r11 = r7.mMaxWidth
            int r11 = r11 - r0
            r8.e1(r11)
            int r11 = r7.mMaxHeight
            int r11 = r11 - r1
            r8.d1(r11)
            r8.h1(r5)
            r8.g1(r5)
            r8.W0(r9)
            r8.r1(r10)
            r8.n1(r2)
            r8.S0(r12)
            int r9 = r7.mMinWidth
            int r9 = r9 - r0
            r8.h1(r9)
            int r9 = r7.mMinHeight
            int r9 = r9 - r1
            r8.g1(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.setSelfDimensionBehaviour(w6.f, int, int, int, int):void");
    }

    public void setState(int i11, int i12, int i13) {
        androidx.constraintlayout.widget.c cVar = this.mConstraintLayoutSpec;
        if (cVar != null) {
            cVar.d(i11, i12, i13);
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public b generateDefaultLayoutParams() {
        return new b(-2, -2);
    }

    @Override // android.view.ViewGroup
    public b generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
    }

    public ConstraintLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new w6.f();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new c(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(attributeSet, 0, 0);
    }

    public ConstraintLayout(@NonNull Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new w6.f();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new c(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(attributeSet, i11, 0);
    }

    public ConstraintLayout(@NonNull Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new w6.f();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new c(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(attributeSet, i11, i12);
    }

    public static class b extends ViewGroup.MarginLayoutParams {
        public int A;
        public int B;
        public int C;
        public int D;
        boolean E;
        boolean F;
        public float G;
        public float H;
        public String I;
        float J;
        int K;
        public float L;
        public float M;
        public int N;
        public int O;
        public int P;
        public int Q;
        public int R;
        public int S;
        public int T;
        public int U;
        public float V;
        public float W;
        public int X;
        public int Y;
        public int Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5723a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public boolean f5724a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5725b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public boolean f5726b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f5727c;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public String f5728c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f5729d;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f5730d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f5731e;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        boolean f5732e0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f5733f;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        boolean f5734f0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f5735g;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        boolean f5736g0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f5737h;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        boolean f5738h0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f5739i;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        boolean f5740i0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f5741j;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        boolean f5742j0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f5743k;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        boolean f5744k0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f5745l;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        int f5746l0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f5747m;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        int f5748m0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f5749n;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        int f5750n0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f5751o;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        int f5752o0;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f5753p;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        int f5754p0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f5755q;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        int f5756q0;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public float f5757r;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        float f5758r0;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f5759s;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        int f5760s0;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f5761t;

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        int f5762t0;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f5763u;

        /* JADX INFO: renamed from: u0, reason: collision with root package name */
        float f5764u0;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f5765v;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        w6.e f5766v0;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f5767w;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        public boolean f5768w0;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f5769x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f5770y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f5771z;

        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final SparseIntArray f5772a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f5772a = sparseIntArray;
                sparseIntArray.append(j.f6214z2, 64);
                sparseIntArray.append(j.f5961c2, 65);
                sparseIntArray.append(j.f6060l2, 8);
                sparseIntArray.append(j.f6071m2, 9);
                sparseIntArray.append(j.f6093o2, 10);
                sparseIntArray.append(j.f6104p2, 11);
                sparseIntArray.append(j.f6170v2, 12);
                sparseIntArray.append(j.f6159u2, 13);
                sparseIntArray.append(j.S1, 14);
                sparseIntArray.append(j.R1, 15);
                sparseIntArray.append(j.N1, 16);
                sparseIntArray.append(j.P1, 52);
                sparseIntArray.append(j.O1, 53);
                sparseIntArray.append(j.T1, 2);
                sparseIntArray.append(j.V1, 3);
                sparseIntArray.append(j.U1, 4);
                sparseIntArray.append(j.E2, 49);
                sparseIntArray.append(j.F2, 50);
                sparseIntArray.append(j.Z1, 5);
                sparseIntArray.append(j.f5937a2, 6);
                sparseIntArray.append(j.f5949b2, 7);
                sparseIntArray.append(j.I1, 67);
                sparseIntArray.append(j.W0, 1);
                sparseIntArray.append(j.f6115q2, 17);
                sparseIntArray.append(j.f6126r2, 18);
                sparseIntArray.append(j.Y1, 19);
                sparseIntArray.append(j.X1, 20);
                sparseIntArray.append(j.J2, 21);
                sparseIntArray.append(j.M2, 22);
                sparseIntArray.append(j.K2, 23);
                sparseIntArray.append(j.H2, 24);
                sparseIntArray.append(j.L2, 25);
                sparseIntArray.append(j.I2, 26);
                sparseIntArray.append(j.G2, 55);
                sparseIntArray.append(j.N2, 54);
                sparseIntArray.append(j.f6016h2, 29);
                sparseIntArray.append(j.f6181w2, 30);
                sparseIntArray.append(j.W1, 44);
                sparseIntArray.append(j.f6038j2, 45);
                sparseIntArray.append(j.f6203y2, 46);
                sparseIntArray.append(j.f6027i2, 47);
                sparseIntArray.append(j.f6192x2, 48);
                sparseIntArray.append(j.L1, 27);
                sparseIntArray.append(j.K1, 28);
                sparseIntArray.append(j.A2, 31);
                sparseIntArray.append(j.f5972d2, 32);
                sparseIntArray.append(j.C2, 33);
                sparseIntArray.append(j.B2, 34);
                sparseIntArray.append(j.D2, 35);
                sparseIntArray.append(j.f5994f2, 36);
                sparseIntArray.append(j.f5983e2, 37);
                sparseIntArray.append(j.f6005g2, 38);
                sparseIntArray.append(j.f6049k2, 39);
                sparseIntArray.append(j.f6148t2, 40);
                sparseIntArray.append(j.f6082n2, 41);
                sparseIntArray.append(j.Q1, 42);
                sparseIntArray.append(j.M1, 43);
                sparseIntArray.append(j.f6137s2, 51);
                sparseIntArray.append(j.P2, 66);
            }
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f5723a = -1;
            this.f5725b = -1;
            this.f5727c = -1.0f;
            this.f5729d = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f5731e = -1;
            this.f5733f = -1;
            this.f5735g = -1;
            this.f5737h = -1;
            this.f5739i = -1;
            this.f5741j = -1;
            this.f5743k = -1;
            this.f5745l = -1;
            this.f5747m = -1;
            this.f5749n = -1;
            this.f5751o = -1;
            this.f5753p = -1;
            this.f5755q = 0;
            this.f5757r = 0.0f;
            this.f5759s = -1;
            this.f5761t = -1;
            this.f5763u = -1;
            this.f5765v = -1;
            this.f5767w = Integer.MIN_VALUE;
            this.f5769x = Integer.MIN_VALUE;
            this.f5770y = Integer.MIN_VALUE;
            this.f5771z = Integer.MIN_VALUE;
            this.A = Integer.MIN_VALUE;
            this.B = Integer.MIN_VALUE;
            this.C = Integer.MIN_VALUE;
            this.D = 0;
            this.E = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.F = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.f5724a0 = false;
            this.f5726b0 = false;
            this.f5728c0 = null;
            this.f5730d0 = 0;
            this.f5732e0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f5734f0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f5736g0 = false;
            this.f5738h0 = false;
            this.f5740i0 = false;
            this.f5742j0 = false;
            this.f5744k0 = false;
            this.f5746l0 = -1;
            this.f5748m0 = -1;
            this.f5750n0 = -1;
            this.f5752o0 = -1;
            this.f5754p0 = Integer.MIN_VALUE;
            this.f5756q0 = Integer.MIN_VALUE;
            this.f5758r0 = 0.5f;
            this.f5766v0 = new w6.e();
            this.f5768w0 = false;
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
                ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
                ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
                ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
                setMarginStart(marginLayoutParams.getMarginStart());
                setMarginEnd(marginLayoutParams.getMarginEnd());
            }
            if (layoutParams instanceof b) {
                b bVar = (b) layoutParams;
                this.f5723a = bVar.f5723a;
                this.f5725b = bVar.f5725b;
                this.f5727c = bVar.f5727c;
                this.f5729d = bVar.f5729d;
                this.f5731e = bVar.f5731e;
                this.f5733f = bVar.f5733f;
                this.f5735g = bVar.f5735g;
                this.f5737h = bVar.f5737h;
                this.f5739i = bVar.f5739i;
                this.f5741j = bVar.f5741j;
                this.f5743k = bVar.f5743k;
                this.f5745l = bVar.f5745l;
                this.f5747m = bVar.f5747m;
                this.f5749n = bVar.f5749n;
                this.f5751o = bVar.f5751o;
                this.f5753p = bVar.f5753p;
                this.f5755q = bVar.f5755q;
                this.f5757r = bVar.f5757r;
                this.f5759s = bVar.f5759s;
                this.f5761t = bVar.f5761t;
                this.f5763u = bVar.f5763u;
                this.f5765v = bVar.f5765v;
                this.f5767w = bVar.f5767w;
                this.f5769x = bVar.f5769x;
                this.f5770y = bVar.f5770y;
                this.f5771z = bVar.f5771z;
                this.A = bVar.A;
                this.B = bVar.B;
                this.C = bVar.C;
                this.D = bVar.D;
                this.G = bVar.G;
                this.H = bVar.H;
                this.I = bVar.I;
                this.J = bVar.J;
                this.K = bVar.K;
                this.L = bVar.L;
                this.M = bVar.M;
                this.N = bVar.N;
                this.O = bVar.O;
                this.f5724a0 = bVar.f5724a0;
                this.f5726b0 = bVar.f5726b0;
                this.P = bVar.P;
                this.Q = bVar.Q;
                this.R = bVar.R;
                this.T = bVar.T;
                this.S = bVar.S;
                this.U = bVar.U;
                this.V = bVar.V;
                this.W = bVar.W;
                this.X = bVar.X;
                this.Y = bVar.Y;
                this.Z = bVar.Z;
                this.f5732e0 = bVar.f5732e0;
                this.f5734f0 = bVar.f5734f0;
                this.f5736g0 = bVar.f5736g0;
                this.f5738h0 = bVar.f5738h0;
                this.f5746l0 = bVar.f5746l0;
                this.f5748m0 = bVar.f5748m0;
                this.f5750n0 = bVar.f5750n0;
                this.f5752o0 = bVar.f5752o0;
                this.f5754p0 = bVar.f5754p0;
                this.f5756q0 = bVar.f5756q0;
                this.f5758r0 = bVar.f5758r0;
                this.f5728c0 = bVar.f5728c0;
                this.f5730d0 = bVar.f5730d0;
                this.f5766v0 = bVar.f5766v0;
                this.E = bVar.E;
                this.F = bVar.F;
            }
        }

        public String a() {
            return this.f5728c0;
        }

        public void b() {
            this.f5738h0 = false;
            this.f5732e0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f5734f0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            int i11 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i11 == -2 && this.f5724a0) {
                this.f5732e0 = false;
                if (this.P == 0) {
                    this.P = 1;
                }
            }
            int i12 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i12 == -2 && this.f5726b0) {
                this.f5734f0 = false;
                if (this.Q == 0) {
                    this.Q = 1;
                }
            }
            if (i11 == 0 || i11 == -1) {
                this.f5732e0 = false;
                if (i11 == 0 && this.P == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f5724a0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
                }
            }
            if (i12 == 0 || i12 == -1) {
                this.f5734f0 = false;
                if (i12 == 0 && this.Q == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f5726b0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
                }
            }
            if (this.f5727c == -1.0f && this.f5723a == -1 && this.f5725b == -1) {
                return;
            }
            this.f5738h0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f5732e0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f5734f0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            if (!(this.f5766v0 instanceof w6.h)) {
                this.f5766v0 = new w6.h();
            }
            ((w6.h) this.f5766v0).H1(this.Z);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x005e  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0064  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x007a  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0082  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void resolveLayoutDirection(int r11) {
            /*
                Method dump skipped, instruction units count: 259
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.b.resolveLayoutDirection(int):void");
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f5723a = -1;
            this.f5725b = -1;
            this.f5727c = -1.0f;
            this.f5729d = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f5731e = -1;
            this.f5733f = -1;
            this.f5735g = -1;
            this.f5737h = -1;
            this.f5739i = -1;
            this.f5741j = -1;
            this.f5743k = -1;
            this.f5745l = -1;
            this.f5747m = -1;
            this.f5749n = -1;
            this.f5751o = -1;
            this.f5753p = -1;
            this.f5755q = 0;
            this.f5757r = 0.0f;
            this.f5759s = -1;
            this.f5761t = -1;
            this.f5763u = -1;
            this.f5765v = -1;
            this.f5767w = Integer.MIN_VALUE;
            this.f5769x = Integer.MIN_VALUE;
            this.f5770y = Integer.MIN_VALUE;
            this.f5771z = Integer.MIN_VALUE;
            this.A = Integer.MIN_VALUE;
            this.B = Integer.MIN_VALUE;
            this.C = Integer.MIN_VALUE;
            this.D = 0;
            this.E = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.F = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.f5724a0 = false;
            this.f5726b0 = false;
            this.f5728c0 = null;
            this.f5730d0 = 0;
            this.f5732e0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f5734f0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f5736g0 = false;
            this.f5738h0 = false;
            this.f5740i0 = false;
            this.f5742j0 = false;
            this.f5744k0 = false;
            this.f5746l0 = -1;
            this.f5748m0 = -1;
            this.f5750n0 = -1;
            this.f5752o0 = -1;
            this.f5754p0 = Integer.MIN_VALUE;
            this.f5756q0 = Integer.MIN_VALUE;
            this.f5758r0 = 0.5f;
            this.f5766v0 = new w6.e();
            this.f5768w0 = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.V0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                int i12 = a.f5772a.get(index);
                switch (i12) {
                    case 1:
                        this.Z = typedArrayObtainStyledAttributes.getInt(index, this.Z);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f5753p);
                        this.f5753p = resourceId;
                        if (resourceId == -1) {
                            this.f5753p = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.f5755q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5755q);
                        break;
                    case 4:
                        float f11 = typedArrayObtainStyledAttributes.getFloat(index, this.f5757r) % 360.0f;
                        this.f5757r = f11;
                        if (f11 < 0.0f) {
                            this.f5757r = (360.0f - f11) % 360.0f;
                        }
                        break;
                    case 5:
                        this.f5723a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f5723a);
                        break;
                    case 6:
                        this.f5725b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f5725b);
                        break;
                    case 7:
                        this.f5727c = typedArrayObtainStyledAttributes.getFloat(index, this.f5727c);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f5731e);
                        this.f5731e = resourceId2;
                        if (resourceId2 == -1) {
                            this.f5731e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f5733f);
                        this.f5733f = resourceId3;
                        if (resourceId3 == -1) {
                            this.f5733f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f5735g);
                        this.f5735g = resourceId4;
                        if (resourceId4 == -1) {
                            this.f5735g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f5737h);
                        this.f5737h = resourceId5;
                        if (resourceId5 == -1) {
                            this.f5737h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f5739i);
                        this.f5739i = resourceId6;
                        if (resourceId6 == -1) {
                            this.f5739i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f5741j);
                        this.f5741j = resourceId7;
                        if (resourceId7 == -1) {
                            this.f5741j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f5743k);
                        this.f5743k = resourceId8;
                        if (resourceId8 == -1) {
                            this.f5743k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f5745l);
                        this.f5745l = resourceId9;
                        if (resourceId9 == -1) {
                            this.f5745l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f5747m);
                        this.f5747m = resourceId10;
                        if (resourceId10 == -1) {
                            this.f5747m = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f5759s);
                        this.f5759s = resourceId11;
                        if (resourceId11 == -1) {
                            this.f5759s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f5761t);
                        this.f5761t = resourceId12;
                        if (resourceId12 == -1) {
                            this.f5761t = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f5763u);
                        this.f5763u = resourceId13;
                        if (resourceId13 == -1) {
                            this.f5763u = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f5765v);
                        this.f5765v = resourceId14;
                        if (resourceId14 == -1) {
                            this.f5765v = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 21:
                        this.f5767w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5767w);
                        break;
                    case 22:
                        this.f5769x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5769x);
                        break;
                    case 23:
                        this.f5770y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5770y);
                        break;
                    case 24:
                        this.f5771z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5771z);
                        break;
                    case 25:
                        this.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.A);
                        break;
                    case 26:
                        this.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.B);
                        break;
                    case 27:
                        this.f5724a0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f5724a0);
                        break;
                    case 28:
                        this.f5726b0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f5726b0);
                        break;
                    case 29:
                        this.G = typedArrayObtainStyledAttributes.getFloat(index, this.G);
                        break;
                    case 30:
                        this.H = typedArrayObtainStyledAttributes.getFloat(index, this.H);
                        break;
                    case 31:
                        int i13 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.P = i13;
                        if (i13 == 1) {
                            Log.e(ConstraintLayout.TAG, "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        }
                        break;
                    case 32:
                        int i14 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.Q = i14;
                        if (i14 == 1) {
                            Log.e(ConstraintLayout.TAG, "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        }
                        break;
                    case 33:
                        try {
                            this.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.R);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.R) == -2) {
                                this.R = -2;
                            }
                        }
                        break;
                    case 34:
                        try {
                            this.T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.T);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.T) == -2) {
                                this.T = -2;
                            }
                        }
                        break;
                    case 35:
                        this.V = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.V));
                        this.P = 2;
                        break;
                    case 36:
                        try {
                            this.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.S);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.S) == -2) {
                                this.S = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.U);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.U) == -2) {
                                this.U = -2;
                            }
                        }
                        break;
                    case 38:
                        this.W = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.W));
                        this.Q = 2;
                        break;
                    default:
                        switch (i12) {
                            case 44:
                                androidx.constraintlayout.widget.d.H(this, typedArrayObtainStyledAttributes.getString(index));
                                break;
                            case 45:
                                this.L = typedArrayObtainStyledAttributes.getFloat(index, this.L);
                                break;
                            case 46:
                                this.M = typedArrayObtainStyledAttributes.getFloat(index, this.M);
                                break;
                            case R.styleable.AppCompatTheme_buttonStyleSmall /* 47 */:
                                this.N = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case R.styleable.AppCompatTheme_checkboxStyle /* 48 */:
                                this.O = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.X = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.X);
                                break;
                            case 50:
                                this.Y = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.Y);
                                break;
                            case R.styleable.AppCompatTheme_colorBackgroundFloating /* 51 */:
                                this.f5728c0 = typedArrayObtainStyledAttributes.getString(index);
                                break;
                            case R.styleable.AppCompatTheme_colorButtonNormal /* 52 */:
                                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, this.f5749n);
                                this.f5749n = resourceId15;
                                if (resourceId15 == -1) {
                                    this.f5749n = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case R.styleable.AppCompatTheme_colorControlActivated /* 53 */:
                                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, this.f5751o);
                                this.f5751o = resourceId16;
                                if (resourceId16 == -1) {
                                    this.f5751o = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case R.styleable.AppCompatTheme_colorControlHighlight /* 54 */:
                                this.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.D);
                                break;
                            case R.styleable.AppCompatTheme_colorControlNormal /* 55 */:
                                this.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.C);
                                break;
                            default:
                                switch (i12) {
                                    case 64:
                                        androidx.constraintlayout.widget.d.F(this, typedArrayObtainStyledAttributes, index, 0);
                                        this.E = ConstraintLayout.USE_CONSTRAINTS_HELPER;
                                        break;
                                    case R.styleable.AppCompatTheme_dividerVertical /* 65 */:
                                        androidx.constraintlayout.widget.d.F(this, typedArrayObtainStyledAttributes, index, 1);
                                        this.F = ConstraintLayout.USE_CONSTRAINTS_HELPER;
                                        break;
                                    case R.styleable.AppCompatTheme_dropDownListViewStyle /* 66 */:
                                        this.f5730d0 = typedArrayObtainStyledAttributes.getInt(index, this.f5730d0);
                                        break;
                                    case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 67 */:
                                        this.f5729d = typedArrayObtainStyledAttributes.getBoolean(index, this.f5729d);
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            b();
        }

        public b(int i11, int i12) {
            super(i11, i12);
            this.f5723a = -1;
            this.f5725b = -1;
            this.f5727c = -1.0f;
            this.f5729d = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f5731e = -1;
            this.f5733f = -1;
            this.f5735g = -1;
            this.f5737h = -1;
            this.f5739i = -1;
            this.f5741j = -1;
            this.f5743k = -1;
            this.f5745l = -1;
            this.f5747m = -1;
            this.f5749n = -1;
            this.f5751o = -1;
            this.f5753p = -1;
            this.f5755q = 0;
            this.f5757r = 0.0f;
            this.f5759s = -1;
            this.f5761t = -1;
            this.f5763u = -1;
            this.f5765v = -1;
            this.f5767w = Integer.MIN_VALUE;
            this.f5769x = Integer.MIN_VALUE;
            this.f5770y = Integer.MIN_VALUE;
            this.f5771z = Integer.MIN_VALUE;
            this.A = Integer.MIN_VALUE;
            this.B = Integer.MIN_VALUE;
            this.C = Integer.MIN_VALUE;
            this.D = 0;
            this.E = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.F = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.f5724a0 = false;
            this.f5726b0 = false;
            this.f5728c0 = null;
            this.f5730d0 = 0;
            this.f5732e0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f5734f0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f5736g0 = false;
            this.f5738h0 = false;
            this.f5740i0 = false;
            this.f5742j0 = false;
            this.f5744k0 = false;
            this.f5746l0 = -1;
            this.f5748m0 = -1;
            this.f5750n0 = -1;
            this.f5752o0 = -1;
            this.f5754p0 = Integer.MIN_VALUE;
            this.f5756q0 = Integer.MIN_VALUE;
            this.f5758r0 = 0.5f;
            this.f5766v0 = new w6.e();
            this.f5768w0 = false;
        }
    }
}
