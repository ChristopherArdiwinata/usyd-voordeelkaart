package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.d;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: ConstraintHelper.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int[] f5789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f5790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Context f5791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected w6.i f5792d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected boolean f5793e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f5794f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String f5795g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View[] f5796h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected HashMap<Integer, String> f5797i;

    public b(Context context) {
        super(context);
        this.f5789a = new int[32];
        this.f5793e = false;
        this.f5796h = null;
        this.f5797i = new HashMap<>();
        this.f5791c = context;
        o(null);
    }

    private void e(String str) {
        if (str == null || str.length() == 0 || this.f5791c == null) {
            return;
        }
        String strTrim = str.trim();
        int iM = m(strTrim);
        if (iM != 0) {
            this.f5797i.put(Integer.valueOf(iM), strTrim);
            f(iM);
            return;
        }
        Log.w("ConstraintHelper", "Could not find id of \"" + strTrim + "\"");
    }

    private void f(int i11) {
        if (i11 == getId()) {
            return;
        }
        int i12 = this.f5790b + 1;
        int[] iArr = this.f5789a;
        if (i12 > iArr.length) {
            this.f5789a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f5789a;
        int i13 = this.f5790b;
        iArr2[i13] = i11;
        this.f5790b = i13 + 1;
    }

    private void g(String str) {
        if (str == null || str.length() == 0 || this.f5791c == null) {
            return;
        }
        String strTrim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = constraintLayout.getChildAt(i11);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.b) && strTrim.equals(((ConstraintLayout.b) layoutParams).f5728c0)) {
                if (childAt.getId() == -1) {
                    Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                } else {
                    f(childAt.getId());
                }
            }
        }
    }

    private int[] k(String str) {
        String[] strArrSplit = str.split(",");
        int[] iArr = new int[strArrSplit.length];
        int i11 = 0;
        for (String str2 : strArrSplit) {
            int iM = m(str2.trim());
            if (iM != 0) {
                iArr[i11] = iM;
                i11++;
            }
        }
        return i11 != strArrSplit.length ? Arrays.copyOf(iArr, i11) : iArr;
    }

    private int l(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str == null || constraintLayout == null || (resources = this.f5791c.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = constraintLayout.getChildAt(i11);
            if (childAt.getId() != -1) {
                try {
                    resourceEntryName = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    resourceEntryName = null;
                }
                if (str.equals(resourceEntryName)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    private int m(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int iL = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object designInformation = constraintLayout.getDesignInformation(0, str);
            if (designInformation instanceof Integer) {
                iL = ((Integer) designInformation).intValue();
            }
        }
        if (iL == 0 && constraintLayout != null) {
            iL = l(constraintLayout, str);
        }
        if (iL == 0) {
            try {
                iL = i.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return iL == 0 ? this.f5791c.getResources().getIdentifier(str, "id", this.f5791c.getPackageName()) : iL;
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f5789a, this.f5790b);
    }

    protected void h() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        i((ConstraintLayout) parent);
    }

    protected void i(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i11 = 0; i11 < this.f5790b; i11++) {
            View viewById = constraintLayout.getViewById(this.f5789a[i11]);
            if (viewById != null) {
                viewById.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                }
            }
        }
    }

    protected View[] n(ConstraintLayout constraintLayout) {
        View[] viewArr = this.f5796h;
        if (viewArr == null || viewArr.length != this.f5790b) {
            this.f5796h = new View[this.f5790b];
        }
        for (int i11 = 0; i11 < this.f5790b; i11++) {
            this.f5796h[i11] = constraintLayout.getViewById(this.f5789a[i11]);
        }
        return this.f5796h;
    }

    protected void o(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, j.V0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == j.f6092o1) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f5794f = string;
                    setIds(string);
                } else if (index == j.f6103p1) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.f5795g = string2;
                    setReferenceTags(string2);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f5794f;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f5795g;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        if (this.f5793e) {
            super.onMeasure(i11, i12);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void p(d.a aVar, w6.j jVar, ConstraintLayout.b bVar, SparseArray<w6.e> sparseArray) {
        d.b bVar2 = aVar.f5829e;
        int[] iArr = bVar2.f5867k0;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = bVar2.f5869l0;
            if (str != null) {
                if (str.length() > 0) {
                    d.b bVar3 = aVar.f5829e;
                    bVar3.f5867k0 = k(bVar3.f5869l0);
                } else {
                    aVar.f5829e.f5867k0 = null;
                }
            }
        }
        if (jVar == null) {
            return;
        }
        jVar.b();
        if (aVar.f5829e.f5867k0 == null) {
            return;
        }
        int i11 = 0;
        while (true) {
            int[] iArr2 = aVar.f5829e.f5867k0;
            if (i11 >= iArr2.length) {
                return;
            }
            w6.e eVar = sparseArray.get(iArr2[i11]);
            if (eVar != null) {
                jVar.c(eVar);
            }
            i11++;
        }
    }

    protected void setIds(String str) {
        this.f5794f = str;
        if (str == null) {
            return;
        }
        int i11 = 0;
        this.f5790b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i11);
            if (iIndexOf == -1) {
                e(str.substring(i11));
                return;
            } else {
                e(str.substring(i11, iIndexOf));
                i11 = iIndexOf + 1;
            }
        }
    }

    protected void setReferenceTags(String str) {
        this.f5795g = str;
        if (str == null) {
            return;
        }
        int i11 = 0;
        this.f5790b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i11);
            if (iIndexOf == -1) {
                g(str.substring(i11));
                return;
            } else {
                g(str.substring(i11, iIndexOf));
                i11 = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f5794f = null;
        this.f5790b = 0;
        for (int i11 : iArr) {
            f(i11);
        }
    }

    @Override // android.view.View
    public void setTag(int i11, Object obj) {
        super.setTag(i11, obj);
        if (obj == null && this.f5794f == null) {
            f(i11);
        }
    }

    public void u(ConstraintLayout constraintLayout) {
        String str;
        int iL;
        if (isInEditMode()) {
            setIds(this.f5794f);
        }
        w6.i iVar = this.f5792d;
        if (iVar == null) {
            return;
        }
        iVar.b();
        for (int i11 = 0; i11 < this.f5790b; i11++) {
            int i12 = this.f5789a[i11];
            View viewById = constraintLayout.getViewById(i12);
            if (viewById == null && (iL = l(constraintLayout, (str = this.f5797i.get(Integer.valueOf(i12))))) != 0) {
                this.f5789a[i11] = iL;
                this.f5797i.put(Integer.valueOf(iL), str);
                viewById = constraintLayout.getViewById(iL);
            }
            if (viewById != null) {
                this.f5792d.c(constraintLayout.getViewWidget(viewById));
            }
        }
        this.f5792d.a(constraintLayout.mLayoutWidget);
    }

    public void v(w6.f fVar, w6.i iVar, SparseArray<w6.e> sparseArray) {
        iVar.b();
        for (int i11 = 0; i11 < this.f5790b; i11++) {
            iVar.c(sparseArray.get(this.f5789a[i11]));
        }
    }

    public void w() {
        if (this.f5792d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            ((ConstraintLayout.b) layoutParams).f5766v0 = (w6.e) this.f5792d;
        }
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5789a = new int[32];
        this.f5793e = false;
        this.f5796h = null;
        this.f5797i = new HashMap<>();
        this.f5791c = context;
        o(attributeSet);
    }

    public b(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f5789a = new int[32];
        this.f5793e = false;
        this.f5796h = null;
        this.f5797i = new HashMap<>();
        this.f5791c = context;
        o(attributeSet);
    }

    protected void j(ConstraintLayout constraintLayout) {
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
    }

    public void r(ConstraintLayout constraintLayout) {
    }

    public void s(ConstraintLayout constraintLayout) {
    }

    public void t(ConstraintLayout constraintLayout) {
    }

    public void q(w6.e eVar, boolean z11) {
    }
}
