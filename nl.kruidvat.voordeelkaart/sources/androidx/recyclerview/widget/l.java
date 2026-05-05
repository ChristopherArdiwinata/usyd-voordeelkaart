package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: LayoutState.java */
/* JADX INFO: loaded from: classes3.dex */
class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f8392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f8393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f8394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f8395e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f8398h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f8399i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f8391a = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f8396f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f8397g = 0;

    l() {
    }

    boolean a(RecyclerView.c0 c0Var) {
        int i11 = this.f8393c;
        return i11 >= 0 && i11 < c0Var.b();
    }

    View b(RecyclerView.x xVar) {
        View viewO = xVar.o(this.f8393c);
        this.f8393c += this.f8394d;
        return viewO;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f8392b + ", mCurrentPosition=" + this.f8393c + ", mItemDirection=" + this.f8394d + ", mLayoutDirection=" + this.f8395e + ", mStartLine=" + this.f8396f + ", mEndLine=" + this.f8397g + '}';
    }
}
