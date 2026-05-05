package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: PagerSnapHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class r extends v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private q f8415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private q f8416e;

    /* JADX INFO: compiled from: PagerSnapHelper.java */
    class a extends m {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.m, androidx.recyclerview.widget.RecyclerView.b0
        protected void o(@NonNull View view, @NonNull RecyclerView.c0 c0Var, @NonNull RecyclerView.b0.a aVar) {
            r rVar = r.this;
            int[] iArrC = rVar.c(rVar.f8423a.getLayoutManager(), view);
            int i11 = iArrC[0];
            int i12 = iArrC[1];
            int iW = w(Math.max(Math.abs(i11), Math.abs(i12)));
            if (iW > 0) {
                aVar.d(i11, i12, iW, this.f8401j);
            }
        }

        @Override // androidx.recyclerview.widget.m
        protected float v(@NonNull DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.m
        protected int x(int i11) {
            return Math.min(100, super.x(i11));
        }
    }

    private int k(@NonNull View view, q qVar) {
        return (qVar.g(view) + (qVar.e(view) / 2)) - (qVar.m() + (qVar.n() / 2));
    }

    private View l(RecyclerView.q qVar, q qVar2) {
        int iY = qVar.Y();
        View view = null;
        if (iY == 0) {
            return null;
        }
        int iM = qVar2.m() + (qVar2.n() / 2);
        int i11 = Integer.MAX_VALUE;
        for (int i12 = 0; i12 < iY; i12++) {
            View viewX = qVar.X(i12);
            int iAbs = Math.abs((qVar2.g(viewX) + (qVar2.e(viewX) / 2)) - iM);
            if (iAbs < i11) {
                view = viewX;
                i11 = iAbs;
            }
        }
        return view;
    }

    @NonNull
    private q m(@NonNull RecyclerView.q qVar) {
        q qVar2 = this.f8416e;
        if (qVar2 == null || qVar2.f8412a != qVar) {
            this.f8416e = q.a(qVar);
        }
        return this.f8416e;
    }

    private q n(RecyclerView.q qVar) {
        if (qVar.A()) {
            return o(qVar);
        }
        if (qVar.z()) {
            return m(qVar);
        }
        return null;
    }

    @NonNull
    private q o(@NonNull RecyclerView.q qVar) {
        q qVar2 = this.f8415d;
        if (qVar2 == null || qVar2.f8412a != qVar) {
            this.f8415d = q.c(qVar);
        }
        return this.f8415d;
    }

    private boolean p(RecyclerView.q qVar, int i11, int i12) {
        return qVar.z() ? i11 > 0 : i12 > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean q(RecyclerView.q qVar) {
        PointF pointFB;
        int iA = qVar.a();
        if (!(qVar instanceof RecyclerView.b0.b) || (pointFB = ((RecyclerView.b0.b) qVar).b(iA - 1)) == null) {
            return false;
        }
        return pointFB.x < 0.0f || pointFB.y < 0.0f;
    }

    @Override // androidx.recyclerview.widget.v
    public int[] c(@NonNull RecyclerView.q qVar, @NonNull View view) {
        int[] iArr = new int[2];
        if (qVar.z()) {
            iArr[0] = k(view, m(qVar));
        } else {
            iArr[0] = 0;
        }
        if (qVar.A()) {
            iArr[1] = k(view, o(qVar));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.v
    protected RecyclerView.b0 d(@NonNull RecyclerView.q qVar) {
        if (qVar instanceof RecyclerView.b0.b) {
            return new a(this.f8423a.getContext());
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.v
    public View f(RecyclerView.q qVar) {
        if (qVar.A()) {
            return l(qVar, o(qVar));
        }
        if (qVar.z()) {
            return l(qVar, m(qVar));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.v
    public int g(RecyclerView.q qVar, int i11, int i12) {
        q qVarN;
        int iA = qVar.a();
        if (iA == 0 || (qVarN = n(qVar)) == null) {
            return -1;
        }
        int iY = qVar.Y();
        View view = null;
        int i13 = Integer.MAX_VALUE;
        int i14 = Integer.MIN_VALUE;
        View view2 = null;
        for (int i15 = 0; i15 < iY; i15++) {
            View viewX = qVar.X(i15);
            if (viewX != null) {
                int iK = k(viewX, qVarN);
                if (iK <= 0 && iK > i14) {
                    view2 = viewX;
                    i14 = iK;
                }
                if (iK >= 0 && iK < i13) {
                    view = viewX;
                    i13 = iK;
                }
            }
        }
        boolean zP = p(qVar, i11, i12);
        if (zP && view != null) {
            return qVar.r0(view);
        }
        if (!zP && view2 != null) {
            return qVar.r0(view2);
        }
        if (zP) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int iR0 = qVar.r0(view) + (q(qVar) == zP ? -1 : 1);
        if (iR0 < 0 || iR0 >= iA) {
            return -1;
        }
        return iR0;
    }
}
