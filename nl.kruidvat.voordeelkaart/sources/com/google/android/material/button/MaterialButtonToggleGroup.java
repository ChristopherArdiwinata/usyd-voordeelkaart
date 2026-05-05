package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.RadioButton;
import android.widget.ToggleButton;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.internal.w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import qs.p;
import xr.k;
import xr.l;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialButtonToggleGroup extends d {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f17321r = k.f88049w;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final LinkedHashSet<b> f17322l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f17323m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f17324n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f17325o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f17326p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Set<Integer> f17327q;

    class a extends androidx.core.view.a {
        a() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.w0(AccessibilityNodeInfoCompat.f.a(0, 1, MaterialButtonToggleGroup.this.v(view), 1, false, ((MaterialButton) view).isChecked()));
        }
    }

    public interface b {
        void a(MaterialButtonToggleGroup materialButtonToggleGroup, int i11, boolean z11);
    }

    public MaterialButtonToggleGroup(@NonNull Context context) {
        this(context, null);
    }

    private void A() {
        String childrenA11yClassName = getChildrenA11yClassName();
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            f(i11).setA11yClassName(childrenA11yClassName);
        }
    }

    @NonNull
    private String getChildrenA11yClassName() {
        return (this.f17324n ? RadioButton.class : ToggleButton.class).getName();
    }

    private int getVisibleButtonCount() {
        int i11 = 0;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            if ((getChildAt(i12) instanceof MaterialButton) && j(i12)) {
                i11++;
            }
        }
        return i11;
    }

    private boolean j(int i11) {
        return getChildAt(i11).getVisibility() != 8;
    }

    private void s(int i11, boolean z11) {
        if (i11 == -1) {
            Log.e("MButtonToggleGroup", "Button ID is not valid: " + i11);
            return;
        }
        HashSet hashSet = new HashSet(this.f17327q);
        if (z11 && !hashSet.contains(Integer.valueOf(i11))) {
            if (this.f17324n && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i11));
        } else {
            if (z11 || !hashSet.contains(Integer.valueOf(i11))) {
                return;
            }
            if (!this.f17325o || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i11));
            }
        }
        z(hashSet);
    }

    private void setupButtonChild(@NonNull MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setA11yClassName(getChildrenA11yClassName());
    }

    private void u(int i11, boolean z11) {
        Iterator<b> it = this.f17322l.iterator();
        while (it.hasNext()) {
            it.next().a(this, i11, z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int v(View view) {
        if (!(view instanceof MaterialButton)) {
            return -1;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            if (getChildAt(i12) == view) {
                return i11;
            }
            if ((getChildAt(i12) instanceof MaterialButton) && j(i12)) {
                i11++;
            }
        }
        return -1;
    }

    private void y(int i11, boolean z11) {
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById instanceof MaterialButton) {
            this.f17323m = true;
            ((MaterialButton) viewFindViewById).setChecked(z11);
            this.f17323m = false;
        }
    }

    private void z(Set<Integer> set) {
        Set<Integer> set2 = this.f17327q;
        this.f17327q = new HashSet(set);
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            int id2 = f(i11).getId();
            y(id2, set.contains(Integer.valueOf(id2)));
            if (set2.contains(Integer.valueOf(id2)) != set.contains(Integer.valueOf(id2))) {
                u(id2, set.contains(Integer.valueOf(id2)));
            }
        }
        invalidate();
    }

    @Override // com.google.android.material.button.d, android.view.ViewGroup
    public void addView(@NonNull View view, int i11, @NonNull ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MButtonToggleGroup", "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i11, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setupButtonChild(materialButton);
        s(materialButton.getId(), materialButton.isChecked());
        ViewCompat.j0(materialButton, new a());
    }

    public int getCheckedButtonId() {
        if (!this.f17324n || this.f17327q.isEmpty()) {
            return -1;
        }
        return this.f17327q.iterator().next().intValue();
    }

    @NonNull
    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            int id2 = f(i11).getId();
            if (this.f17327q.contains(Integer.valueOf(id2))) {
                arrayList.add(Integer.valueOf(id2));
            }
        }
        return arrayList;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i11 = this.f17326p;
        if (i11 != -1) {
            z(Collections.singleton(Integer.valueOf(i11)));
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.l1(accessibilityNodeInfo).v0(AccessibilityNodeInfoCompat.e.a(1, getVisibleButtonCount(), false, w() ? 1 : 2));
    }

    public void q(@NonNull b bVar) {
        this.f17322l.add(bVar);
    }

    public void r(int i11) {
        s(i11, true);
    }

    public void setSelectionRequired(boolean z11) {
        this.f17325o = z11;
    }

    public void setSingleSelection(boolean z11) {
        if (this.f17324n != z11) {
            this.f17324n = z11;
            t();
        }
        A();
    }

    public void t() {
        z(new HashSet());
    }

    public boolean w() {
        return this.f17324n;
    }

    void x(@NonNull MaterialButton materialButton, boolean z11) {
        if (this.f17323m) {
            return;
        }
        s(materialButton.getId(), z11);
    }

    public MaterialButtonToggleGroup(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, xr.c.f87864y);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButtonToggleGroup(@NonNull Context context, AttributeSet attributeSet, int i11) {
        int i12 = f17321r;
        super(ts.a.d(context, attributeSet, i11, i12), attributeSet, i11);
        this.f17322l = new LinkedHashSet<>();
        this.f17323m = false;
        this.f17327q = new HashSet();
        TypedArray typedArrayI = w.i(getContext(), attributeSet, l.C3, i11, i12, new int[0]);
        setSingleSelection(typedArrayI.getBoolean(l.G3, false));
        this.f17326p = typedArrayI.getResourceId(l.E3, -1);
        this.f17325o = typedArrayI.getBoolean(l.F3, false);
        if (this.f17338f == null) {
            this.f17338f = p.c(new qs.a(0.0f));
        }
        setEnabled(typedArrayI.getBoolean(l.D3, true));
        typedArrayI.recycle();
        setImportantForAccessibility(1);
    }

    public void setSingleSelection(int i11) {
        setSingleSelection(getResources().getBoolean(i11));
    }
}
