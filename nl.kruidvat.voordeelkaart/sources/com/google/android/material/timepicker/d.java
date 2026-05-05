package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import qs.h;
import qs.j;
import xr.g;
import xr.i;
import xr.l;

/* JADX INFO: compiled from: RadialViewGroup.java */
/* JADX INFO: loaded from: classes4.dex */
class d extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f18578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f18579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h f18580c;

    public d(@NonNull Context context) {
        this(context, null);
    }

    private void b(List<View> list, androidx.constraintlayout.widget.d dVar, int i11) {
        Iterator<View> it = list.iterator();
        float size = 0.0f;
        while (it.hasNext()) {
            dVar.r(it.next().getId(), g.f87938c, i11, size);
            size += 360.0f / list.size();
        }
    }

    private Drawable c() {
        h hVar = new h();
        this.f18580c = hVar;
        hVar.f0(new j(0.5f));
        this.f18580c.i0(ColorStateList.valueOf(-1));
        return this.f18580c;
    }

    private static boolean f(View view) {
        return "skip".equals(view.getTag());
    }

    private void l() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.f18578a);
            handler.post(this.f18578a);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i11, layoutParams);
        if (view.getId() == -1) {
            view.setId(View.generateViewId());
        }
        l();
    }

    int d(int i11) {
        return i11 == 2 ? Math.round(this.f18579b * 0.66f) : this.f18579b;
    }

    public int e() {
        return this.f18579b;
    }

    protected void g() {
        androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
        dVar.o(this);
        HashMap map = new HashMap();
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getId() != g.f87938c && !f(childAt)) {
                int i12 = (Integer) childAt.getTag(g.f87958m);
                if (i12 == null) {
                    i12 = 1;
                }
                if (!map.containsKey(i12)) {
                    map.put(i12, new ArrayList());
                }
                ((List) map.get(i12)).add(childAt);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            b((List) entry.getValue(), dVar, d(((Integer) entry.getKey()).intValue()));
        }
        dVar.i(this);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        g();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        l();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i11) {
        this.f18580c.i0(ColorStateList.valueOf(i11));
    }

    public void setRadius(int i11) {
        this.f18579b = i11;
        g();
    }

    public d(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public d(@NonNull Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(i.f87985i, this);
        setBackground(c());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.f88149j5, i11, 0);
        this.f18579b = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.f88159k5, 0);
        this.f18578a = new Runnable() { // from class: com.google.android.material.timepicker.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f18577a.g();
            }
        };
        typedArrayObtainStyledAttributes.recycle();
    }
}
