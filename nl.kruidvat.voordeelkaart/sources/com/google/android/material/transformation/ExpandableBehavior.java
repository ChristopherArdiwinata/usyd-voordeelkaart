package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class ExpandableBehavior extends CoordinatorLayout.c<View> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f18589a;

    class a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f18590a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f18591b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ js.a f18592c;

        a(View view, int i11, js.a aVar) {
            this.f18590a = view;
            this.f18591b = i11;
            this.f18592c = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f18590a.getViewTreeObserver().removeOnPreDrawListener(this);
            if (ExpandableBehavior.this.f18589a == this.f18591b) {
                ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                js.a aVar = this.f18592c;
                expandableBehavior.L((View) aVar, this.f18590a, aVar.a(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.f18589a = 0;
    }

    private boolean J(boolean z11) {
        if (!z11) {
            return this.f18589a == 1;
        }
        int i11 = this.f18589a;
        return i11 == 0 || i11 == 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected js.a K(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view) {
        List<View> listR = coordinatorLayout.r(view);
        int size = listR.size();
        for (int i11 = 0; i11 < size; i11++) {
            View view2 = listR.get(i11);
            if (i(coordinatorLayout, view, view2)) {
                return (js.a) view2;
            }
        }
        return null;
    }

    protected abstract boolean L(View view, View view2, boolean z11, boolean z12);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public abstract boolean i(CoordinatorLayout coordinatorLayout, View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, View view2) {
        js.a aVar = (js.a) view2;
        if (!J(aVar.a())) {
            return false;
        }
        this.f18589a = aVar.a() ? 1 : 2;
        return L((View) aVar, view, aVar.a(), true);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i11) {
        js.a aVarK;
        if (view.isLaidOut() || (aVarK = K(coordinatorLayout, view)) == null || !J(aVarK.a())) {
            return false;
        }
        int i12 = aVarK.a() ? 1 : 2;
        this.f18589a = i12;
        view.getViewTreeObserver().addOnPreDrawListener(new a(view, i12, aVarK));
        return false;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18589a = 0;
    }
}
