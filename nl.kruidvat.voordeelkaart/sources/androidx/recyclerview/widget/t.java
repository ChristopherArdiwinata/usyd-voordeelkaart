package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: ScrollbarHelper.java */
/* JADX INFO: loaded from: classes3.dex */
class t {
    static int a(RecyclerView.c0 c0Var, q qVar, View view, View view2, RecyclerView.q qVar2, boolean z11) {
        if (qVar2.Y() == 0 || c0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z11) {
            return Math.abs(qVar2.r0(view) - qVar2.r0(view2)) + 1;
        }
        return Math.min(qVar.n(), qVar.d(view2) - qVar.g(view));
    }

    static int b(RecyclerView.c0 c0Var, q qVar, View view, View view2, RecyclerView.q qVar2, boolean z11, boolean z12) {
        if (qVar2.Y() == 0 || c0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z12 ? Math.max(0, (c0Var.b() - Math.max(qVar2.r0(view), qVar2.r0(view2))) - 1) : Math.max(0, Math.min(qVar2.r0(view), qVar2.r0(view2)));
        if (z11) {
            return Math.round((iMax * (Math.abs(qVar.d(view2) - qVar.g(view)) / (Math.abs(qVar2.r0(view) - qVar2.r0(view2)) + 1))) + (qVar.m() - qVar.g(view)));
        }
        return iMax;
    }

    static int c(RecyclerView.c0 c0Var, q qVar, View view, View view2, RecyclerView.q qVar2, boolean z11) {
        if (qVar2.Y() == 0 || c0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z11) {
            return c0Var.b();
        }
        return (int) (((qVar.d(view2) - qVar.g(view)) / (Math.abs(qVar2.r0(view) - qVar2.r0(view2)) + 1)) * c0Var.b());
    }
}
