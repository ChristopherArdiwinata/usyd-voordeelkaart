package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: ViewOffsetBehavior.java */
/* JADX INFO: loaded from: classes4.dex */
class e<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f17089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f17090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17091c;

    public e() {
        this.f17090b = 0;
        this.f17091c = 0;
    }

    public int I() {
        f fVar = this.f17089a;
        if (fVar != null) {
            return fVar.b();
        }
        return 0;
    }

    protected void J(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, int i11) {
        coordinatorLayout.I(v11, i11);
    }

    public boolean K(int i11) {
        f fVar = this.f17089a;
        if (fVar != null) {
            return fVar.e(i11);
        }
        this.f17090b = i11;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, int i11) {
        J(coordinatorLayout, v11, i11);
        if (this.f17089a == null) {
            this.f17089a = new f(v11);
        }
        this.f17089a.c();
        this.f17089a.a();
        int i12 = this.f17090b;
        if (i12 != 0) {
            this.f17089a.e(i12);
            this.f17090b = 0;
        }
        int i13 = this.f17091c;
        if (i13 == 0) {
            return true;
        }
        this.f17089a.d(i13);
        this.f17091c = 0;
        return true;
    }

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17090b = 0;
        this.f17091c = 0;
    }
}
