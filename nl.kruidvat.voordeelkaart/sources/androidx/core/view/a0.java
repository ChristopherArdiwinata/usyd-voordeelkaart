package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: NestedScrollingParentHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6569b;

    public a0(ViewGroup viewGroup) {
    }

    public int a() {
        return this.f6568a | this.f6569b;
    }

    public void b(View view, View view2, int i11) {
        c(view, view2, i11, 0);
    }

    public void c(View view, View view2, int i11, int i12) {
        if (i12 == 1) {
            this.f6569b = i11;
        } else {
            this.f6568a = i11;
        }
    }

    public void d(View view, int i11) {
        if (i11 == 1) {
            this.f6569b = 0;
        } else {
            this.f6568a = 0;
        }
    }
}
