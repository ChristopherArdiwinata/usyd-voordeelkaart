package androidx.recyclerview.widget;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: SimpleItemAnimator.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class u extends RecyclerView.n {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f8422g = true;

    public final void A(RecyclerView.g0 g0Var) {
        I(g0Var);
        h(g0Var);
    }

    public final void B(RecyclerView.g0 g0Var) {
        J(g0Var);
    }

    public final void C(RecyclerView.g0 g0Var, boolean z11) {
        K(g0Var, z11);
        h(g0Var);
    }

    public final void D(RecyclerView.g0 g0Var, boolean z11) {
        L(g0Var, z11);
    }

    public final void E(RecyclerView.g0 g0Var) {
        M(g0Var);
        h(g0Var);
    }

    public final void F(RecyclerView.g0 g0Var) {
        N(g0Var);
    }

    public final void G(RecyclerView.g0 g0Var) {
        O(g0Var);
        h(g0Var);
    }

    public final void H(RecyclerView.g0 g0Var) {
        P(g0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public boolean a(@NonNull RecyclerView.g0 g0Var, RecyclerView.n.c cVar, @NonNull RecyclerView.n.c cVar2) {
        int i11;
        int i12;
        return (cVar == null || ((i11 = cVar.f8128a) == (i12 = cVar2.f8128a) && cVar.f8129b == cVar2.f8129b)) ? w(g0Var) : y(g0Var, i11, cVar.f8129b, i12, cVar2.f8129b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public boolean b(@NonNull RecyclerView.g0 g0Var, @NonNull RecyclerView.g0 g0Var2, @NonNull RecyclerView.n.c cVar, @NonNull RecyclerView.n.c cVar2) {
        int i11;
        int i12;
        int i13 = cVar.f8128a;
        int i14 = cVar.f8129b;
        if (g0Var2.L()) {
            int i15 = cVar.f8128a;
            i12 = cVar.f8129b;
            i11 = i15;
        } else {
            i11 = cVar2.f8128a;
            i12 = cVar2.f8129b;
        }
        return x(g0Var, g0Var2, i13, i14, i11, i12);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public boolean c(@NonNull RecyclerView.g0 g0Var, @NonNull RecyclerView.n.c cVar, RecyclerView.n.c cVar2) {
        int i11 = cVar.f8128a;
        int i12 = cVar.f8129b;
        View view = g0Var.f8100a;
        int left = cVar2 == null ? view.getLeft() : cVar2.f8128a;
        int top = cVar2 == null ? view.getTop() : cVar2.f8129b;
        if (g0Var.x() || (i11 == left && i12 == top)) {
            return z(g0Var);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return y(g0Var, i11, i12, left, top);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public boolean d(@NonNull RecyclerView.g0 g0Var, @NonNull RecyclerView.n.c cVar, @NonNull RecyclerView.n.c cVar2) {
        int i11 = cVar.f8128a;
        int i12 = cVar2.f8128a;
        if (i11 != i12 || cVar.f8129b != cVar2.f8129b) {
            return y(g0Var, i11, cVar.f8129b, i12, cVar2.f8129b);
        }
        E(g0Var);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public boolean f(@NonNull RecyclerView.g0 g0Var) {
        return !this.f8422g || g0Var.v();
    }

    public abstract boolean w(RecyclerView.g0 g0Var);

    public abstract boolean x(RecyclerView.g0 g0Var, RecyclerView.g0 g0Var2, int i11, int i12, int i13, int i14);

    public abstract boolean y(RecyclerView.g0 g0Var, int i11, int i12, int i13, int i14);

    public abstract boolean z(RecyclerView.g0 g0Var);

    public void I(RecyclerView.g0 g0Var) {
    }

    public void J(RecyclerView.g0 g0Var) {
    }

    public void M(RecyclerView.g0 g0Var) {
    }

    public void N(RecyclerView.g0 g0Var) {
    }

    public void O(RecyclerView.g0 g0Var) {
    }

    public void P(RecyclerView.g0 g0Var) {
    }

    public void K(RecyclerView.g0 g0Var, boolean z11) {
    }

    public void L(RecyclerView.g0 g0Var, boolean z11) {
    }
}
