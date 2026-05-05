package androidx.recyclerview.widget;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: SnapHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class v extends RecyclerView.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    RecyclerView f8423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Scroller f8424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RecyclerView.v f8425c = new a();

    /* JADX INFO: compiled from: SnapHelper.java */
    class a extends RecyclerView.v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f8426a = false;

        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.v
        public void a(RecyclerView recyclerView, int i11) {
            super.a(recyclerView, i11);
            if (i11 == 0 && this.f8426a) {
                this.f8426a = false;
                v.this.j();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.v
        public void b(RecyclerView recyclerView, int i11, int i12) {
            if (i11 == 0 && i12 == 0) {
                return;
            }
            this.f8426a = true;
        }
    }

    private void e() {
        this.f8423a.j1(this.f8425c);
        this.f8423a.setOnFlingListener(null);
    }

    private void h() throws IllegalStateException {
        if (this.f8423a.getOnFlingListener() != null) {
            throw new IllegalStateException("An instance of OnFlingListener already set.");
        }
        this.f8423a.m(this.f8425c);
        this.f8423a.setOnFlingListener(this);
    }

    private boolean i(@NonNull RecyclerView.q qVar, int i11, int i12) {
        RecyclerView.b0 b0VarD;
        int iG;
        if (!(qVar instanceof RecyclerView.b0.b) || (b0VarD = d(qVar)) == null || (iG = g(qVar, i11, i12)) == -1) {
            return false;
        }
        b0VarD.p(iG);
        qVar.W1(b0VarD);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public boolean a(int i11, int i12) {
        RecyclerView.q layoutManager = this.f8423a.getLayoutManager();
        if (layoutManager == null || this.f8423a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f8423a.getMinFlingVelocity();
        return (Math.abs(i12) > minFlingVelocity || Math.abs(i11) > minFlingVelocity) && i(layoutManager, i11, i12);
    }

    public void b(RecyclerView recyclerView) throws IllegalStateException {
        RecyclerView recyclerView2 = this.f8423a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            e();
        }
        this.f8423a = recyclerView;
        if (recyclerView != null) {
            h();
            this.f8424b = new Scroller(this.f8423a.getContext(), new DecelerateInterpolator());
            j();
        }
    }

    public abstract int[] c(@NonNull RecyclerView.q qVar, @NonNull View view);

    protected abstract RecyclerView.b0 d(@NonNull RecyclerView.q qVar);

    public abstract View f(RecyclerView.q qVar);

    public abstract int g(RecyclerView.q qVar, int i11, int i12);

    void j() {
        RecyclerView.q layoutManager;
        View viewF;
        RecyclerView recyclerView = this.f8423a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewF = f(layoutManager)) == null) {
            return;
        }
        int[] iArrC = c(layoutManager, viewF);
        int i11 = iArrC[0];
        if (i11 == 0 && iArrC[1] == 0) {
            return;
        }
        this.f8423a.x1(i11, iArrC[1]);
    }
}
