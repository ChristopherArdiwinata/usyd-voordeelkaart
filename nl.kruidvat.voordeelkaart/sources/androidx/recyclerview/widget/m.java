package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: LinearSmoothScroller.java */
/* JADX INFO: loaded from: classes3.dex */
public class m extends RecyclerView.b0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected PointF f8402k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final DisplayMetrics f8403l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f8405n;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final LinearInterpolator f8400i = new LinearInterpolator();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final DecelerateInterpolator f8401j = new DecelerateInterpolator();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f8404m = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected int f8406o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected int f8407p = 0;

    public m(Context context) {
        this.f8403l = context.getResources().getDisplayMetrics();
    }

    private float A() {
        if (!this.f8404m) {
            this.f8405n = v(this.f8403l);
            this.f8404m = true;
        }
        return this.f8405n;
    }

    private int y(int i11, int i12) {
        int i13 = i11 - i12;
        if (i11 * i13 <= 0) {
            return 0;
        }
        return i13;
    }

    protected int B() {
        PointF pointF = this.f8402k;
        if (pointF == null) {
            return 0;
        }
        float f11 = pointF.y;
        if (f11 == 0.0f) {
            return 0;
        }
        return f11 > 0.0f ? 1 : -1;
    }

    protected void C(RecyclerView.b0.a aVar) {
        PointF pointFA = a(f());
        if (pointFA == null || (pointFA.x == 0.0f && pointFA.y == 0.0f)) {
            aVar.b(f());
            r();
            return;
        }
        i(pointFA);
        this.f8402k = pointFA;
        this.f8406o = (int) (pointFA.x * 10000.0f);
        this.f8407p = (int) (pointFA.y * 10000.0f);
        aVar.d((int) (this.f8406o * 1.2f), (int) (this.f8407p * 1.2f), (int) (x(10000) * 1.2f), this.f8400i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.b0
    protected void l(int i11, int i12, RecyclerView.c0 c0Var, RecyclerView.b0.a aVar) {
        if (c() == 0) {
            r();
            return;
        }
        this.f8406o = y(this.f8406o, i11);
        int iY = y(this.f8407p, i12);
        this.f8407p = iY;
        if (this.f8406o == 0 && iY == 0) {
            C(aVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.b0
    protected void n() {
        this.f8407p = 0;
        this.f8406o = 0;
        this.f8402k = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.b0
    protected void o(View view, RecyclerView.c0 c0Var, RecyclerView.b0.a aVar) {
        int iT = t(view, z());
        int iU = u(view, B());
        int iW = w((int) Math.sqrt((iT * iT) + (iU * iU)));
        if (iW > 0) {
            aVar.d(-iT, -iU, iW, this.f8401j);
        }
    }

    public int s(int i11, int i12, int i13, int i14, int i15) {
        if (i15 == -1) {
            return i13 - i11;
        }
        if (i15 != 0) {
            if (i15 == 1) {
                return i14 - i12;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i16 = i13 - i11;
        if (i16 > 0) {
            return i16;
        }
        int i17 = i14 - i12;
        if (i17 < 0) {
            return i17;
        }
        return 0;
    }

    public int t(View view, int i11) {
        RecyclerView.q qVarE = e();
        if (qVarE == null || !qVarE.z()) {
            return 0;
        }
        RecyclerView.r rVar = (RecyclerView.r) view.getLayoutParams();
        return s(qVarE.f0(view) - ((ViewGroup.MarginLayoutParams) rVar).leftMargin, qVarE.i0(view) + ((ViewGroup.MarginLayoutParams) rVar).rightMargin, qVarE.getPaddingLeft(), qVarE.y0() - qVarE.getPaddingRight(), i11);
    }

    public int u(View view, int i11) {
        RecyclerView.q qVarE = e();
        if (qVarE == null || !qVarE.A()) {
            return 0;
        }
        RecyclerView.r rVar = (RecyclerView.r) view.getLayoutParams();
        return s(qVarE.j0(view) - ((ViewGroup.MarginLayoutParams) rVar).topMargin, qVarE.d0(view) + ((ViewGroup.MarginLayoutParams) rVar).bottomMargin, qVarE.getPaddingTop(), qVarE.l0() - qVarE.getPaddingBottom(), i11);
    }

    protected float v(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    protected int w(int i11) {
        return (int) Math.ceil(((double) x(i11)) / 0.3356d);
    }

    protected int x(int i11) {
        return (int) Math.ceil(Math.abs(i11) * A());
    }

    protected int z() {
        PointF pointF = this.f8402k;
        if (pointF == null) {
            return 0;
        }
        float f11 = pointF.x;
        if (f11 == 0.0f) {
            return 0;
        }
        return f11 > 0.0f ? 1 : -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.b0
    protected void m() {
    }
}
