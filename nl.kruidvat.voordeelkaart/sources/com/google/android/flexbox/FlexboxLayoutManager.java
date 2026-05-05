package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m;
import androidx.recyclerview.widget.q;
import com.google.android.flexbox.d;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class FlexboxLayoutManager extends RecyclerView.q implements com.google.android.flexbox.a, RecyclerView.b0.b {

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    private static final Rect f14906c2 = new Rect();
    private int A;
    private int B;
    private boolean D;
    private boolean E;
    private RecyclerView.x L;
    private RecyclerView.c0 M;
    private d N;
    private boolean W1;
    private q X;
    private q Y;
    private final Context Y1;
    private e Z;
    private View Z1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f14911x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f14913y;
    private int C = -1;
    private List<com.google.android.flexbox.c> F = new ArrayList();
    private final com.google.android.flexbox.d H = new com.google.android.flexbox.d(this);
    private b Q = new b();

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private int f14909d1 = -1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private int f14910s1 = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private int f14912x1 = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private int f14914y1 = Integer.MIN_VALUE;
    private SparseArray<View> X1 = new SparseArray<>();

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    private int f14907a2 = -1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private d.b f14908b2 = new d.b();

    private class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f14915a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f14916b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f14917c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f14918d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f14919e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f14920f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f14921g;

        private b() {
            this.f14918d = 0;
        }

        static /* synthetic */ int l(b bVar, int i11) {
            int i12 = bVar.f14918d + i11;
            bVar.f14918d = i12;
            return i12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void r() {
            if (FlexboxLayoutManager.this.p() || !FlexboxLayoutManager.this.D) {
                this.f14917c = this.f14919e ? FlexboxLayoutManager.this.X.i() : FlexboxLayoutManager.this.X.m();
            } else {
                this.f14917c = this.f14919e ? FlexboxLayoutManager.this.X.i() : FlexboxLayoutManager.this.y0() - FlexboxLayoutManager.this.X.m();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(View view) {
            q qVar = FlexboxLayoutManager.this.f14913y == 0 ? FlexboxLayoutManager.this.Y : FlexboxLayoutManager.this.X;
            if (FlexboxLayoutManager.this.p() || !FlexboxLayoutManager.this.D) {
                if (this.f14919e) {
                    this.f14917c = qVar.d(view) + qVar.o();
                } else {
                    this.f14917c = qVar.g(view);
                }
            } else if (this.f14919e) {
                this.f14917c = qVar.g(view) + qVar.o();
            } else {
                this.f14917c = qVar.d(view);
            }
            this.f14915a = FlexboxLayoutManager.this.r0(view);
            this.f14921g = false;
            int[] iArr = FlexboxLayoutManager.this.H.f14964c;
            int i11 = this.f14915a;
            if (i11 == -1) {
                i11 = 0;
            }
            int i12 = iArr[i11];
            this.f14916b = i12 != -1 ? i12 : 0;
            if (FlexboxLayoutManager.this.F.size() > this.f14916b) {
                this.f14915a = ((com.google.android.flexbox.c) FlexboxLayoutManager.this.F.get(this.f14916b)).f14958o;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t() {
            this.f14915a = -1;
            this.f14916b = -1;
            this.f14917c = Integer.MIN_VALUE;
            this.f14920f = false;
            this.f14921g = false;
            if (FlexboxLayoutManager.this.p()) {
                if (FlexboxLayoutManager.this.f14913y == 0) {
                    this.f14919e = FlexboxLayoutManager.this.f14911x == 1;
                    return;
                } else {
                    this.f14919e = FlexboxLayoutManager.this.f14913y == 2;
                    return;
                }
            }
            if (FlexboxLayoutManager.this.f14913y == 0) {
                this.f14919e = FlexboxLayoutManager.this.f14911x == 3;
            } else {
                this.f14919e = FlexboxLayoutManager.this.f14913y == 2;
            }
        }

        @NonNull
        public String toString() {
            return "AnchorInfo{mPosition=" + this.f14915a + ", mFlexLinePosition=" + this.f14916b + ", mCoordinate=" + this.f14917c + ", mPerpendicularCoordinate=" + this.f14918d + ", mLayoutFromEnd=" + this.f14919e + ", mValid=" + this.f14920f + ", mAssignedFromSavedState=" + this.f14921g + '}';
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f14932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f14933b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f14934c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f14935d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f14936e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f14937f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f14938g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f14939h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f14940i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f14941j;

        private d() {
            this.f14939h = 1;
            this.f14940i = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean D(RecyclerView.c0 c0Var, List<com.google.android.flexbox.c> list) {
            int i11;
            int i12 = this.f14935d;
            return i12 >= 0 && i12 < c0Var.b() && (i11 = this.f14934c) >= 0 && i11 < list.size();
        }

        static /* synthetic */ int c(d dVar, int i11) {
            int i12 = dVar.f14936e + i11;
            dVar.f14936e = i12;
            return i12;
        }

        static /* synthetic */ int d(d dVar, int i11) {
            int i12 = dVar.f14936e - i11;
            dVar.f14936e = i12;
            return i12;
        }

        static /* synthetic */ int i(d dVar, int i11) {
            int i12 = dVar.f14932a - i11;
            dVar.f14932a = i12;
            return i12;
        }

        static /* synthetic */ int l(d dVar) {
            int i11 = dVar.f14934c;
            dVar.f14934c = i11 + 1;
            return i11;
        }

        static /* synthetic */ int m(d dVar) {
            int i11 = dVar.f14934c;
            dVar.f14934c = i11 - 1;
            return i11;
        }

        static /* synthetic */ int n(d dVar, int i11) {
            int i12 = dVar.f14934c + i11;
            dVar.f14934c = i12;
            return i12;
        }

        static /* synthetic */ int q(d dVar, int i11) {
            int i12 = dVar.f14937f + i11;
            dVar.f14937f = i12;
            return i12;
        }

        static /* synthetic */ int u(d dVar, int i11) {
            int i12 = dVar.f14935d + i11;
            dVar.f14935d = i12;
            return i12;
        }

        static /* synthetic */ int v(d dVar, int i11) {
            int i12 = dVar.f14935d - i11;
            dVar.f14935d = i12;
            return i12;
        }

        @NonNull
        public String toString() {
            return "LayoutState{mAvailable=" + this.f14932a + ", mFlexLinePosition=" + this.f14934c + ", mPosition=" + this.f14935d + ", mOffset=" + this.f14936e + ", mScrollingOffset=" + this.f14937f + ", mLastScrollDelta=" + this.f14938g + ", mItemDirection=" + this.f14939h + ", mLayoutDirection=" + this.f14940i + '}';
        }
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i11, int i12) {
        RecyclerView.q.d dVarS0 = RecyclerView.q.s0(context, attributeSet, i11, i12);
        int i13 = dVarS0.f8153a;
        if (i13 != 0) {
            if (i13 == 1) {
                if (dVarS0.f8155c) {
                    R2(3);
                } else {
                    R2(2);
                }
            }
        } else if (dVarS0.f8155c) {
            R2(1);
        } else {
            R2(0);
        }
        S2(1);
        Q2(4);
        this.Y1 = context;
    }

    private View A2() {
        return X(0);
    }

    private int B2(View view) {
        return f0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.r) view.getLayoutParams())).leftMargin;
    }

    private int C2(View view) {
        return i0(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.r) view.getLayoutParams())).rightMargin;
    }

    private int D2(View view) {
        return j0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.r) view.getLayoutParams())).topMargin;
    }

    private int E2(int i11, RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        if (Y() == 0 || i11 == 0) {
            return 0;
        }
        n2();
        int i12 = 1;
        this.N.f14941j = true;
        boolean z11 = !p() && this.D;
        if (!z11 ? i11 <= 0 : i11 >= 0) {
            i12 = -1;
        }
        int iAbs = Math.abs(i11);
        Y2(i12, iAbs);
        int iO2 = this.N.f14937f + o2(xVar, c0Var, this.N);
        if (iO2 < 0) {
            return 0;
        }
        if (z11) {
            if (iAbs > iO2) {
                i11 = (-i12) * iO2;
            }
        } else if (iAbs > iO2) {
            i11 = i12 * iO2;
        }
        this.X.r(-i11);
        this.N.f14938g = i11;
        return i11;
    }

    private int F2(int i11) {
        if (Y() == 0 || i11 == 0) {
            return 0;
        }
        n2();
        boolean zP = p();
        View view = this.Z1;
        int width = zP ? view.getWidth() : view.getHeight();
        int iY0 = zP ? y0() : l0();
        if (n0() == 1) {
            int iAbs = Math.abs(i11);
            if (i11 < 0) {
                return -Math.min((iY0 + this.Q.f14918d) - width, iAbs);
            }
            if (this.Q.f14918d + i11 > 0) {
                return -this.Q.f14918d;
            }
        } else {
            if (i11 > 0) {
                return Math.min((iY0 - this.Q.f14918d) - width, i11);
            }
            if (this.Q.f14918d + i11 < 0) {
                return -this.Q.f14918d;
            }
        }
        return i11;
    }

    private boolean G2(View view, boolean z11) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int iY0 = y0() - getPaddingRight();
        int iL0 = l0() - getPaddingBottom();
        int iB2 = B2(view);
        int iD2 = D2(view);
        int iC2 = C2(view);
        int iZ2 = z2(view);
        return z11 ? (paddingLeft <= iB2 && iY0 >= iC2) && (paddingTop <= iD2 && iL0 >= iZ2) : (iB2 >= iY0 || iC2 >= paddingLeft) && (iD2 >= iL0 || iZ2 >= paddingTop);
    }

    private int H2(com.google.android.flexbox.c cVar, d dVar) {
        return p() ? I2(cVar, dVar) : J2(cVar, dVar);
    }

    private static boolean I0(int i11, int i12, int i13) {
        int mode = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i12);
        if (i13 > 0 && i11 != i13) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i11;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i11;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int I2(com.google.android.flexbox.c r18, com.google.android.flexbox.FlexboxLayoutManager.d r19) {
        /*
            Method dump skipped, instruction units count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.I2(com.google.android.flexbox.c, com.google.android.flexbox.FlexboxLayoutManager$d):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int J2(com.google.android.flexbox.c r21, com.google.android.flexbox.FlexboxLayoutManager.d r22) {
        /*
            Method dump skipped, instruction units count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.J2(com.google.android.flexbox.c, com.google.android.flexbox.FlexboxLayoutManager$d):int");
    }

    private void K2(RecyclerView.x xVar, d dVar) {
        if (dVar.f14941j) {
            if (dVar.f14940i == -1) {
                M2(xVar, dVar);
            } else {
                N2(xVar, dVar);
            }
        }
    }

    private void L2(RecyclerView.x xVar, int i11, int i12) {
        while (i12 >= i11) {
            A1(i12, xVar);
            i12--;
        }
    }

    private void M2(RecyclerView.x xVar, d dVar) {
        int iY;
        int i11;
        View viewX;
        int i12;
        if (dVar.f14937f < 0 || (iY = Y()) == 0 || (viewX = X(iY - 1)) == null || (i12 = this.H.f14964c[r0(viewX)]) == -1) {
            return;
        }
        com.google.android.flexbox.c cVar = this.F.get(i12);
        int i13 = i11;
        while (true) {
            if (i13 < 0) {
                break;
            }
            View viewX2 = X(i13);
            if (viewX2 != null) {
                if (!g2(viewX2, dVar.f14937f)) {
                    break;
                }
                if (cVar.f14958o != r0(viewX2)) {
                    continue;
                } else if (i12 <= 0) {
                    iY = i13;
                    break;
                } else {
                    i12 += dVar.f14940i;
                    cVar = this.F.get(i12);
                    iY = i13;
                }
            }
            i13--;
        }
        L2(xVar, iY, i11);
    }

    private void N2(RecyclerView.x xVar, d dVar) {
        int iY;
        View viewX;
        if (dVar.f14937f < 0 || (iY = Y()) == 0 || (viewX = X(0)) == null) {
            return;
        }
        int i11 = this.H.f14964c[r0(viewX)];
        int i12 = -1;
        if (i11 == -1) {
            return;
        }
        com.google.android.flexbox.c cVar = this.F.get(i11);
        int i13 = 0;
        while (true) {
            if (i13 >= iY) {
                break;
            }
            View viewX2 = X(i13);
            if (viewX2 != null) {
                if (!h2(viewX2, dVar.f14937f)) {
                    break;
                }
                if (cVar.f14959p != r0(viewX2)) {
                    continue;
                } else if (i11 >= this.F.size() - 1) {
                    i12 = i13;
                    break;
                } else {
                    i11 += dVar.f14940i;
                    cVar = this.F.get(i11);
                    i12 = i13;
                }
            }
            i13++;
        }
        L2(xVar, 0, i12);
    }

    private void O2() {
        int iM0 = p() ? m0() : z0();
        this.N.f14933b = iM0 == 0 || iM0 == Integer.MIN_VALUE;
    }

    private void P2() {
        int iN0 = n0();
        int i11 = this.f14911x;
        if (i11 == 0) {
            this.D = iN0 == 1;
            this.E = this.f14913y == 2;
            return;
        }
        if (i11 == 1) {
            this.D = iN0 != 1;
            this.E = this.f14913y == 2;
            return;
        }
        if (i11 == 2) {
            boolean z11 = iN0 == 1;
            this.D = z11;
            if (this.f14913y == 2) {
                this.D = !z11;
            }
            this.E = false;
            return;
        }
        if (i11 != 3) {
            this.D = false;
            this.E = false;
            return;
        }
        boolean z12 = iN0 == 1;
        this.D = z12;
        if (this.f14913y == 2) {
            this.D = !z12;
        }
        this.E = true;
    }

    private boolean S1(View view, int i11, int i12, RecyclerView.r rVar) {
        return (!view.isLayoutRequested() && H0() && I0(view.getWidth(), i11, ((ViewGroup.MarginLayoutParams) rVar).width) && I0(view.getHeight(), i12, ((ViewGroup.MarginLayoutParams) rVar).height)) ? false : true;
    }

    private boolean T2(RecyclerView.c0 c0Var, b bVar) {
        if (Y() == 0) {
            return false;
        }
        View viewS2 = bVar.f14919e ? s2(c0Var.b()) : p2(c0Var.b());
        if (viewS2 == null) {
            return false;
        }
        bVar.s(viewS2);
        if (c0Var.e() || !Y1()) {
            return true;
        }
        if (this.X.g(viewS2) < this.X.i() && this.X.d(viewS2) >= this.X.m()) {
            return true;
        }
        bVar.f14917c = bVar.f14919e ? this.X.i() : this.X.m();
        return true;
    }

    private boolean U2(RecyclerView.c0 c0Var, b bVar, e eVar) {
        int i11;
        View viewX;
        if (!c0Var.e() && (i11 = this.f14909d1) != -1) {
            if (i11 >= 0 && i11 < c0Var.b()) {
                bVar.f14915a = this.f14909d1;
                bVar.f14916b = this.H.f14964c[bVar.f14915a];
                e eVar2 = this.Z;
                if (eVar2 != null && eVar2.s(c0Var.b())) {
                    bVar.f14917c = this.X.m() + eVar.f14943b;
                    bVar.f14921g = true;
                    bVar.f14916b = -1;
                    return true;
                }
                if (this.f14910s1 != Integer.MIN_VALUE) {
                    if (p() || !this.D) {
                        bVar.f14917c = this.X.m() + this.f14910s1;
                    } else {
                        bVar.f14917c = this.f14910s1 - this.X.j();
                    }
                    return true;
                }
                View viewR = R(this.f14909d1);
                if (viewR == null) {
                    if (Y() > 0 && (viewX = X(0)) != null) {
                        bVar.f14919e = this.f14909d1 < r0(viewX);
                    }
                    bVar.r();
                } else {
                    if (this.X.e(viewR) > this.X.n()) {
                        bVar.r();
                        return true;
                    }
                    if (this.X.g(viewR) - this.X.m() < 0) {
                        bVar.f14917c = this.X.m();
                        bVar.f14919e = false;
                        return true;
                    }
                    if (this.X.i() - this.X.d(viewR) < 0) {
                        bVar.f14917c = this.X.i();
                        bVar.f14919e = true;
                        return true;
                    }
                    bVar.f14917c = bVar.f14919e ? this.X.d(viewR) + this.X.o() : this.X.g(viewR);
                }
                return true;
            }
            this.f14909d1 = -1;
            this.f14910s1 = Integer.MIN_VALUE;
        }
        return false;
    }

    private void V2(RecyclerView.c0 c0Var, b bVar) {
        if (U2(c0Var, bVar, this.Z) || T2(c0Var, bVar)) {
            return;
        }
        bVar.r();
        bVar.f14915a = 0;
        bVar.f14916b = 0;
    }

    private void W2(int i11) {
        if (i11 >= u2()) {
            return;
        }
        int iY = Y();
        this.H.t(iY);
        this.H.u(iY);
        this.H.s(iY);
        if (i11 >= this.H.f14964c.length) {
            return;
        }
        this.f14907a2 = i11;
        View viewA2 = A2();
        if (viewA2 == null) {
            return;
        }
        this.f14909d1 = r0(viewA2);
        if (p() || !this.D) {
            this.f14910s1 = this.X.g(viewA2) - this.X.m();
        } else {
            this.f14910s1 = this.X.d(viewA2) + this.X.j();
        }
    }

    private void X2(int i11) {
        int i12;
        int i13;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(y0(), z0());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(l0(), m0());
        int iY0 = y0();
        int iL0 = l0();
        boolean z11 = false;
        if (p()) {
            int i14 = this.f14912x1;
            if (i14 != Integer.MIN_VALUE && i14 != iY0) {
                z11 = true;
            }
            i12 = this.N.f14933b ? this.Y1.getResources().getDisplayMetrics().heightPixels : this.N.f14932a;
        } else {
            int i15 = this.f14914y1;
            if (i15 != Integer.MIN_VALUE && i15 != iL0) {
                z11 = true;
            }
            i12 = this.N.f14933b ? this.Y1.getResources().getDisplayMetrics().widthPixels : this.N.f14932a;
        }
        int i16 = i12;
        this.f14912x1 = iY0;
        this.f14914y1 = iL0;
        int i17 = this.f14907a2;
        if (i17 == -1 && (this.f14909d1 != -1 || z11)) {
            if (this.Q.f14919e) {
                return;
            }
            this.F.clear();
            this.f14908b2.a();
            if (p()) {
                this.H.e(this.f14908b2, iMakeMeasureSpec, iMakeMeasureSpec2, i16, this.Q.f14915a, this.F);
            } else {
                this.H.h(this.f14908b2, iMakeMeasureSpec, iMakeMeasureSpec2, i16, this.Q.f14915a, this.F);
            }
            this.F = this.f14908b2.f14967a;
            this.H.p(iMakeMeasureSpec, iMakeMeasureSpec2);
            this.H.X();
            b bVar = this.Q;
            bVar.f14916b = this.H.f14964c[bVar.f14915a];
            this.N.f14934c = this.Q.f14916b;
            return;
        }
        int iMin = i17 != -1 ? Math.min(i17, this.Q.f14915a) : this.Q.f14915a;
        this.f14908b2.a();
        if (!p()) {
            i13 = iMin;
            if (this.F.size() > 0) {
                this.H.j(this.F, i13);
                iMin = i13;
                this.H.b(this.f14908b2, iMakeMeasureSpec2, iMakeMeasureSpec, i16, iMin, this.Q.f14915a, this.F);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
                i13 = iMin;
            } else {
                this.H.s(i11);
                this.H.g(this.f14908b2, iMakeMeasureSpec, iMakeMeasureSpec2, i16, 0, this.F);
            }
        } else if (this.F.size() > 0) {
            this.H.j(this.F, iMin);
            this.H.b(this.f14908b2, iMakeMeasureSpec, iMakeMeasureSpec2, i16, iMin, this.Q.f14915a, this.F);
            i13 = iMin;
        } else {
            i13 = iMin;
            this.H.s(i11);
            this.H.d(this.f14908b2, iMakeMeasureSpec, iMakeMeasureSpec2, i16, 0, this.F);
        }
        this.F = this.f14908b2.f14967a;
        this.H.q(iMakeMeasureSpec, iMakeMeasureSpec2, i13);
        this.H.Y(i13);
    }

    private void Y2(int i11, int i12) {
        this.N.f14940i = i11;
        boolean zP = p();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(y0(), z0());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(l0(), m0());
        boolean z11 = !zP && this.D;
        if (i11 == 1) {
            View viewX = X(Y() - 1);
            if (viewX == null) {
                return;
            }
            this.N.f14936e = this.X.d(viewX);
            int iR0 = r0(viewX);
            View viewT2 = t2(viewX, this.F.get(this.H.f14964c[iR0]));
            this.N.f14939h = 1;
            d dVar = this.N;
            dVar.f14935d = iR0 + dVar.f14939h;
            if (this.H.f14964c.length <= this.N.f14935d) {
                this.N.f14934c = -1;
            } else {
                d dVar2 = this.N;
                dVar2.f14934c = this.H.f14964c[dVar2.f14935d];
            }
            if (z11) {
                this.N.f14936e = this.X.g(viewT2);
                this.N.f14937f = (-this.X.g(viewT2)) + this.X.m();
                d dVar3 = this.N;
                dVar3.f14937f = Math.max(dVar3.f14937f, 0);
            } else {
                this.N.f14936e = this.X.d(viewT2);
                this.N.f14937f = this.X.d(viewT2) - this.X.i();
            }
            if ((this.N.f14934c == -1 || this.N.f14934c > this.F.size() - 1) && this.N.f14935d <= getFlexItemCount()) {
                int i13 = i12 - this.N.f14937f;
                this.f14908b2.a();
                if (i13 > 0) {
                    if (zP) {
                        this.H.d(this.f14908b2, iMakeMeasureSpec, iMakeMeasureSpec2, i13, this.N.f14935d, this.F);
                    } else {
                        this.H.g(this.f14908b2, iMakeMeasureSpec, iMakeMeasureSpec2, i13, this.N.f14935d, this.F);
                    }
                    this.H.q(iMakeMeasureSpec, iMakeMeasureSpec2, this.N.f14935d);
                    this.H.Y(this.N.f14935d);
                }
            }
        } else {
            View viewX2 = X(0);
            if (viewX2 == null) {
                return;
            }
            this.N.f14936e = this.X.g(viewX2);
            int iR02 = r0(viewX2);
            View viewQ2 = q2(viewX2, this.F.get(this.H.f14964c[iR02]));
            this.N.f14939h = 1;
            int i14 = this.H.f14964c[iR02];
            if (i14 == -1) {
                i14 = 0;
            }
            if (i14 > 0) {
                this.N.f14935d = iR02 - this.F.get(i14 - 1).b();
            } else {
                this.N.f14935d = -1;
            }
            this.N.f14934c = i14 > 0 ? i14 - 1 : 0;
            if (z11) {
                this.N.f14936e = this.X.d(viewQ2);
                this.N.f14937f = this.X.d(viewQ2) - this.X.i();
                d dVar4 = this.N;
                dVar4.f14937f = Math.max(dVar4.f14937f, 0);
            } else {
                this.N.f14936e = this.X.g(viewQ2);
                this.N.f14937f = (-this.X.g(viewQ2)) + this.X.m();
            }
        }
        d dVar5 = this.N;
        dVar5.f14932a = i12 - dVar5.f14937f;
    }

    private void Z2(b bVar, boolean z11, boolean z12) {
        if (z12) {
            O2();
        } else {
            this.N.f14933b = false;
        }
        if (p() || !this.D) {
            this.N.f14932a = this.X.i() - bVar.f14917c;
        } else {
            this.N.f14932a = bVar.f14917c - getPaddingRight();
        }
        this.N.f14935d = bVar.f14915a;
        this.N.f14939h = 1;
        this.N.f14940i = 1;
        this.N.f14936e = bVar.f14917c;
        this.N.f14937f = Integer.MIN_VALUE;
        this.N.f14934c = bVar.f14916b;
        if (!z11 || this.F.size() <= 1 || bVar.f14916b < 0 || bVar.f14916b >= this.F.size() - 1) {
            return;
        }
        com.google.android.flexbox.c cVar = this.F.get(bVar.f14916b);
        d.l(this.N);
        d.u(this.N, cVar.b());
    }

    private void a3(b bVar, boolean z11, boolean z12) {
        if (z12) {
            O2();
        } else {
            this.N.f14933b = false;
        }
        if (p() || !this.D) {
            this.N.f14932a = bVar.f14917c - this.X.m();
        } else {
            this.N.f14932a = (this.Z1.getWidth() - bVar.f14917c) - this.X.m();
        }
        this.N.f14935d = bVar.f14915a;
        this.N.f14939h = 1;
        this.N.f14940i = -1;
        this.N.f14936e = bVar.f14917c;
        this.N.f14937f = Integer.MIN_VALUE;
        this.N.f14934c = bVar.f14916b;
        if (!z11 || bVar.f14916b <= 0 || this.F.size() <= bVar.f14916b) {
            return;
        }
        com.google.android.flexbox.c cVar = this.F.get(bVar.f14916b);
        d.m(this.N);
        d.v(this.N, cVar.b());
    }

    private boolean g2(View view, int i11) {
        return (p() || !this.D) ? this.X.g(view) >= this.X.h() - i11 : this.X.d(view) <= i11;
    }

    private boolean h2(View view, int i11) {
        return (p() || !this.D) ? this.X.d(view) <= i11 : this.X.h() - this.X.g(view) <= i11;
    }

    private void i2() {
        this.F.clear();
        this.Q.t();
        this.Q.f14918d = 0;
    }

    private int j2(RecyclerView.c0 c0Var) {
        if (Y() == 0) {
            return 0;
        }
        int iB = c0Var.b();
        n2();
        View viewP2 = p2(iB);
        View viewS2 = s2(iB);
        if (c0Var.b() == 0 || viewP2 == null || viewS2 == null) {
            return 0;
        }
        return Math.min(this.X.n(), this.X.d(viewS2) - this.X.g(viewP2));
    }

    private int k2(RecyclerView.c0 c0Var) {
        if (Y() == 0) {
            return 0;
        }
        int iB = c0Var.b();
        View viewP2 = p2(iB);
        View viewS2 = s2(iB);
        if (c0Var.b() != 0 && viewP2 != null && viewS2 != null) {
            int iR0 = r0(viewP2);
            int iR02 = r0(viewS2);
            int iAbs = Math.abs(this.X.d(viewS2) - this.X.g(viewP2));
            int i11 = this.H.f14964c[iR0];
            if (i11 != 0 && i11 != -1) {
                return Math.round((i11 * (iAbs / ((r4[iR02] - i11) + 1))) + (this.X.m() - this.X.g(viewP2)));
            }
        }
        return 0;
    }

    private int l2(RecyclerView.c0 c0Var) {
        if (Y() == 0) {
            return 0;
        }
        int iB = c0Var.b();
        View viewP2 = p2(iB);
        View viewS2 = s2(iB);
        if (c0Var.b() == 0 || viewP2 == null || viewS2 == null) {
            return 0;
        }
        int iR2 = r2();
        return (int) ((Math.abs(this.X.d(viewS2) - this.X.g(viewP2)) / ((u2() - iR2) + 1)) * c0Var.b());
    }

    private void m2() {
        if (this.N == null) {
            this.N = new d();
        }
    }

    private void n2() {
        if (this.X != null) {
            return;
        }
        if (p()) {
            if (this.f14913y == 0) {
                this.X = q.a(this);
                this.Y = q.c(this);
                return;
            } else {
                this.X = q.c(this);
                this.Y = q.a(this);
                return;
            }
        }
        if (this.f14913y == 0) {
            this.X = q.c(this);
            this.Y = q.a(this);
        } else {
            this.X = q.a(this);
            this.Y = q.c(this);
        }
    }

    private int o2(RecyclerView.x xVar, RecyclerView.c0 c0Var, d dVar) {
        if (dVar.f14937f != Integer.MIN_VALUE) {
            if (dVar.f14932a < 0) {
                d.q(dVar, dVar.f14932a);
            }
            K2(xVar, dVar);
        }
        int i11 = dVar.f14932a;
        int iA = dVar.f14932a;
        boolean zP = p();
        int iH2 = 0;
        while (true) {
            if ((iA <= 0 && !this.N.f14933b) || !dVar.D(c0Var, this.F)) {
                break;
            }
            com.google.android.flexbox.c cVar = this.F.get(dVar.f14934c);
            dVar.f14935d = cVar.f14958o;
            iH2 += H2(cVar, dVar);
            if (zP || !this.D) {
                d.c(dVar, cVar.a() * dVar.f14940i);
            } else {
                d.d(dVar, cVar.a() * dVar.f14940i);
            }
            iA -= cVar.a();
        }
        d.i(dVar, iH2);
        if (dVar.f14937f != Integer.MIN_VALUE) {
            d.q(dVar, iH2);
            if (dVar.f14932a < 0) {
                d.q(dVar, dVar.f14932a);
            }
            K2(xVar, dVar);
        }
        return i11 - dVar.f14932a;
    }

    private View p2(int i11) {
        View viewW2 = w2(0, Y(), i11);
        if (viewW2 == null) {
            return null;
        }
        int i12 = this.H.f14964c[r0(viewW2)];
        if (i12 == -1) {
            return null;
        }
        return q2(viewW2, this.F.get(i12));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.view.View q2(android.view.View r6, com.google.android.flexbox.c r7) {
        /*
            r5 = this;
            boolean r0 = r5.p()
            int r7 = r7.f14951h
            r1 = 1
        L7:
            if (r1 >= r7) goto L3f
            android.view.View r2 = r5.X(r1)
            if (r2 == 0) goto L3c
            int r3 = r2.getVisibility()
            r4 = 8
            if (r3 != r4) goto L18
            goto L3c
        L18:
            boolean r3 = r5.D
            if (r3 == 0) goto L2d
            if (r0 != 0) goto L2d
            androidx.recyclerview.widget.q r3 = r5.X
            int r3 = r3.d(r6)
            androidx.recyclerview.widget.q r4 = r5.X
            int r4 = r4.d(r2)
            if (r3 >= r4) goto L3c
            goto L3b
        L2d:
            androidx.recyclerview.widget.q r3 = r5.X
            int r3 = r3.g(r6)
            androidx.recyclerview.widget.q r4 = r5.X
            int r4 = r4.g(r2)
            if (r3 <= r4) goto L3c
        L3b:
            r6 = r2
        L3c:
            int r1 = r1 + 1
            goto L7
        L3f:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.q2(android.view.View, com.google.android.flexbox.c):android.view.View");
    }

    private View s2(int i11) {
        View viewW2 = w2(Y() - 1, -1, i11);
        if (viewW2 == null) {
            return null;
        }
        return t2(viewW2, this.F.get(this.H.f14964c[r0(viewW2)]));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.view.View t2(android.view.View r6, com.google.android.flexbox.c r7) {
        /*
            r5 = this;
            boolean r0 = r5.p()
            int r1 = r5.Y()
            int r1 = r1 + (-2)
            int r2 = r5.Y()
            int r7 = r7.f14951h
            int r2 = r2 - r7
            int r2 = r2 + (-1)
        L13:
            if (r1 <= r2) goto L4b
            android.view.View r7 = r5.X(r1)
            if (r7 == 0) goto L48
            int r3 = r7.getVisibility()
            r4 = 8
            if (r3 != r4) goto L24
            goto L48
        L24:
            boolean r3 = r5.D
            if (r3 == 0) goto L39
            if (r0 != 0) goto L39
            androidx.recyclerview.widget.q r3 = r5.X
            int r3 = r3.g(r6)
            androidx.recyclerview.widget.q r4 = r5.X
            int r4 = r4.g(r7)
            if (r3 <= r4) goto L48
            goto L47
        L39:
            androidx.recyclerview.widget.q r3 = r5.X
            int r3 = r3.d(r6)
            androidx.recyclerview.widget.q r4 = r5.X
            int r4 = r4.d(r7)
            if (r3 >= r4) goto L48
        L47:
            r6 = r7
        L48:
            int r1 = r1 + (-1)
            goto L13
        L4b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.t2(android.view.View, com.google.android.flexbox.c):android.view.View");
    }

    private View v2(int i11, int i12, boolean z11) {
        int i13 = i12 > i11 ? 1 : -1;
        while (i11 != i12) {
            View viewX = X(i11);
            if (G2(viewX, z11)) {
                return viewX;
            }
            i11 += i13;
        }
        return null;
    }

    private View w2(int i11, int i12, int i13) {
        int iR0;
        n2();
        m2();
        int iM = this.X.m();
        int i14 = this.X.i();
        int i15 = i12 > i11 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i11 != i12) {
            View viewX = X(i11);
            if (viewX != null && (iR0 = r0(viewX)) >= 0 && iR0 < i13) {
                if (((RecyclerView.r) viewX.getLayoutParams()).f()) {
                    if (view2 == null) {
                        view2 = viewX;
                    }
                } else {
                    if (this.X.g(viewX) >= iM && this.X.d(viewX) <= i14) {
                        return viewX;
                    }
                    if (view == null) {
                        view = viewX;
                    }
                }
            }
            i11 += i15;
        }
        return view != null ? view : view2;
    }

    private int x2(int i11, RecyclerView.x xVar, RecyclerView.c0 c0Var, boolean z11) {
        int iE2;
        int i12;
        if (p() || !this.D) {
            int i13 = this.X.i() - i11;
            if (i13 <= 0) {
                return 0;
            }
            iE2 = -E2(-i13, xVar, c0Var);
        } else {
            int iM = i11 - this.X.m();
            if (iM <= 0) {
                return 0;
            }
            iE2 = E2(iM, xVar, c0Var);
        }
        int i14 = i11 + iE2;
        if (!z11 || (i12 = this.X.i() - i14) <= 0) {
            return iE2;
        }
        this.X.r(i12);
        return i12 + iE2;
    }

    private int y2(int i11, RecyclerView.x xVar, RecyclerView.c0 c0Var, boolean z11) {
        int iE2;
        int iM;
        if (p() || !this.D) {
            int iM2 = i11 - this.X.m();
            if (iM2 <= 0) {
                return 0;
            }
            iE2 = -E2(iM2, xVar, c0Var);
        } else {
            int i12 = this.X.i() - i11;
            if (i12 <= 0) {
                return 0;
            }
            iE2 = E2(-i12, xVar, c0Var);
        }
        int i13 = i11 + iE2;
        if (!z11 || (iM = i13 - this.X.m()) <= 0) {
            return iE2;
        }
        this.X.r(-iM);
        return iE2 - iM;
    }

    private int z2(View view) {
        return d0(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.r) view.getLayoutParams())).bottomMargin;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean A() {
        if (this.f14913y == 0) {
            return !p();
        }
        if (!p()) {
            int iL0 = l0();
            View view = this.Z1;
            if (iL0 <= (view != null ? view.getHeight() : 0)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean B(RecyclerView.r rVar) {
        return rVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean C0() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int F(@NonNull RecyclerView.c0 c0Var) {
        return j2(c0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int G(@NonNull RecyclerView.c0 c0Var) {
        return k2(c0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int H(@NonNull RecyclerView.c0 c0Var) {
        return l2(c0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int I(@NonNull RecyclerView.c0 c0Var) {
        return j2(c0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int J(@NonNull RecyclerView.c0 c0Var) {
        return k2(c0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int J1(int i11, RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        if (!p() || this.f14913y == 0) {
            int iE2 = E2(i11, xVar, c0Var);
            this.X1.clear();
            return iE2;
        }
        int iF2 = F2(i11);
        b.l(this.Q, iF2);
        this.Y.r(-iF2);
        return iF2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int K(@NonNull RecyclerView.c0 c0Var) {
        return l2(c0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void K1(int i11) {
        this.f14909d1 = i11;
        this.f14910s1 = Integer.MIN_VALUE;
        e eVar = this.Z;
        if (eVar != null) {
            eVar.u();
        }
        G1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int L1(int i11, RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        if (p() || (this.f14913y == 0 && !p())) {
            int iE2 = E2(i11, xVar, c0Var);
            this.X1.clear();
            return iE2;
        }
        int iF2 = F2(i11);
        b.l(this.Q, iF2);
        this.Y.r(-iF2);
        return iF2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void Q0(RecyclerView.h hVar, RecyclerView.h hVar2) {
        w1();
    }

    public void Q2(int i11) {
        int i12 = this.B;
        if (i12 != i11) {
            if (i12 == 4 || i11 == 4) {
                w1();
                i2();
            }
            this.B = i11;
            G1();
        }
    }

    public void R2(int i11) {
        if (this.f14911x != i11) {
            w1();
            this.f14911x = i11;
            this.X = null;
            this.Y = null;
            i2();
            G1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public RecyclerView.r S() {
        return new c(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void S0(RecyclerView recyclerView) {
        super.S0(recyclerView);
        this.Z1 = (View) recyclerView.getParent();
    }

    public void S2(int i11) {
        if (i11 == 2) {
            throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
        }
        int i12 = this.f14913y;
        if (i12 != i11) {
            if (i12 == 0 || i11 == 0) {
                w1();
                i2();
            }
            this.f14913y = i11;
            this.X = null;
            this.Y = null;
            G1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public RecyclerView.r T(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void U0(RecyclerView recyclerView, RecyclerView.x xVar) {
        super.U0(recyclerView, xVar);
        if (this.W1) {
            x1(xVar);
            xVar.c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void V1(RecyclerView recyclerView, RecyclerView.c0 c0Var, int i11) {
        m mVar = new m(recyclerView.getContext());
        mVar.p(i11);
        W1(mVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.b0.b
    public PointF b(int i11) {
        View viewX;
        if (Y() == 0 || (viewX = X(0)) == null) {
            return null;
        }
        int i12 = i11 < r0(viewX) ? -1 : 1;
        return p() ? new PointF(0.0f, i12) : new PointF(i12, 0.0f);
    }

    @Override // com.google.android.flexbox.a
    public void c(View view, int i11, int i12, com.google.android.flexbox.c cVar) {
        y(view, f14906c2);
        if (p()) {
            int iO0 = o0(view) + t0(view);
            cVar.f14948e += iO0;
            cVar.f14949f += iO0;
        } else {
            int iW0 = w0(view) + W(view);
            cVar.f14948e += iW0;
            cVar.f14949f += iW0;
        }
    }

    @Override // com.google.android.flexbox.a
    public int d(int i11, int i12, int i13) {
        return RecyclerView.q.Z(y0(), z0(), i12, i13, z());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void d1(@NonNull RecyclerView recyclerView, int i11, int i12) {
        super.d1(recyclerView, i11, i12);
        W2(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void f1(@NonNull RecyclerView recyclerView, int i11, int i12, int i13) {
        super.f1(recyclerView, i11, i12, i13);
        W2(Math.min(i11, i12));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void g1(@NonNull RecyclerView recyclerView, int i11, int i12) {
        super.g1(recyclerView, i11, i12);
        W2(i11);
    }

    @Override // com.google.android.flexbox.a
    public int getAlignContent() {
        return 5;
    }

    @Override // com.google.android.flexbox.a
    public int getAlignItems() {
        return this.B;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexDirection() {
        return this.f14911x;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexItemCount() {
        return this.M.b();
    }

    @Override // com.google.android.flexbox.a
    public List<com.google.android.flexbox.c> getFlexLinesInternal() {
        return this.F;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexWrap() {
        return this.f14913y;
    }

    @Override // com.google.android.flexbox.a
    public int getLargestMainSize() {
        if (this.F.size() == 0) {
            return 0;
        }
        int size = this.F.size();
        int iMax = Integer.MIN_VALUE;
        for (int i11 = 0; i11 < size; i11++) {
            iMax = Math.max(iMax, this.F.get(i11).f14948e);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.a
    public int getMaxLine() {
        return this.C;
    }

    @Override // com.google.android.flexbox.a
    public int getSumOfCrossSize() {
        int size = this.F.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            i11 += this.F.get(i12).f14950g;
        }
        return i11;
    }

    @Override // com.google.android.flexbox.a
    public View h(int i11) {
        View view = this.X1.get(i11);
        return view != null ? view : this.L.o(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void h1(@NonNull RecyclerView recyclerView, int i11, int i12) {
        super.h1(recyclerView, i11, i12);
        W2(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void i1(@NonNull RecyclerView recyclerView, int i11, int i12, Object obj) {
        super.i1(recyclerView, i11, i12, obj);
        W2(i11);
    }

    @Override // com.google.android.flexbox.a
    public int j(int i11, int i12, int i13) {
        return RecyclerView.q.Z(l0(), m0(), i12, i13, A());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void j1(RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        int i11;
        int i12;
        this.L = xVar;
        this.M = c0Var;
        int iB = c0Var.b();
        if (iB == 0 && c0Var.e()) {
            return;
        }
        P2();
        n2();
        m2();
        this.H.t(iB);
        this.H.u(iB);
        this.H.s(iB);
        this.N.f14941j = false;
        e eVar = this.Z;
        if (eVar != null && eVar.s(iB)) {
            this.f14909d1 = this.Z.f14942a;
        }
        if (!this.Q.f14920f || this.f14909d1 != -1 || this.Z != null) {
            this.Q.t();
            V2(c0Var, this.Q);
            this.Q.f14920f = true;
        }
        L(xVar);
        if (this.Q.f14919e) {
            a3(this.Q, false, true);
        } else {
            Z2(this.Q, false, true);
        }
        X2(iB);
        o2(xVar, c0Var, this.N);
        if (this.Q.f14919e) {
            i12 = this.N.f14936e;
            Z2(this.Q, true, false);
            o2(xVar, c0Var, this.N);
            i11 = this.N.f14936e;
        } else {
            i11 = this.N.f14936e;
            a3(this.Q, true, false);
            o2(xVar, c0Var, this.N);
            i12 = this.N.f14936e;
        }
        if (Y() > 0) {
            if (this.Q.f14919e) {
                y2(i12 + x2(i11, xVar, c0Var, true), xVar, c0Var, false);
            } else {
                x2(i11 + y2(i12, xVar, c0Var, true), xVar, c0Var, false);
            }
        }
    }

    @Override // com.google.android.flexbox.a
    public int k(View view) {
        int iO0;
        int iT0;
        if (p()) {
            iO0 = w0(view);
            iT0 = W(view);
        } else {
            iO0 = o0(view);
            iT0 = t0(view);
        }
        return iO0 + iT0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void k1(RecyclerView.c0 c0Var) {
        super.k1(c0Var);
        this.Z = null;
        this.f14909d1 = -1;
        this.f14910s1 = Integer.MIN_VALUE;
        this.f14907a2 = -1;
        this.Q.t();
        this.X1.clear();
    }

    @Override // com.google.android.flexbox.a
    public View m(int i11) {
        return h(i11);
    }

    @Override // com.google.android.flexbox.a
    public void n(int i11, View view) {
        this.X1.put(i11, view);
    }

    @Override // com.google.android.flexbox.a
    public int o(View view, int i11, int i12) {
        int iW0;
        int iW;
        if (p()) {
            iW0 = o0(view);
            iW = t0(view);
        } else {
            iW0 = w0(view);
            iW = W(view);
        }
        return iW0 + iW;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void o1(Parcelable parcelable) {
        if (parcelable instanceof e) {
            this.Z = (e) parcelable;
            G1();
        }
    }

    @Override // com.google.android.flexbox.a
    public boolean p() {
        int i11 = this.f14911x;
        return i11 == 0 || i11 == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public Parcelable p1() {
        if (this.Z != null) {
            return new e(this.Z);
        }
        e eVar = new e();
        if (Y() <= 0) {
            eVar.u();
            return eVar;
        }
        View viewA2 = A2();
        eVar.f14942a = r0(viewA2);
        eVar.f14943b = this.X.g(viewA2) - this.X.m();
        return eVar;
    }

    public int r2() {
        View viewV2 = v2(0, Y(), false);
        if (viewV2 == null) {
            return -1;
        }
        return r0(viewV2);
    }

    @Override // com.google.android.flexbox.a
    public void setFlexLines(List<com.google.android.flexbox.c> list) {
        this.F = list;
    }

    public int u2() {
        View viewV2 = v2(Y() - 1, -1, false);
        if (viewV2 == null) {
            return -1;
        }
        return r0(viewV2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean z() {
        if (this.f14913y == 0) {
            return p();
        }
        if (!p()) {
            return true;
        }
        int iY0 = y0();
        View view = this.Z1;
        return iY0 > (view != null ? view.getWidth() : 0);
    }

    private static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f14942a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f14943b;

        class a implements Parcelable.Creator<e> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public e[] newArray(int i11) {
                return new e[i11];
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean s(int i11) {
            int i12 = this.f14942a;
            return i12 >= 0 && i12 < i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void u() {
            this.f14942a = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @NonNull
        public String toString() {
            return "SavedState{mAnchorPosition=" + this.f14942a + ", mAnchorOffset=" + this.f14943b + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeInt(this.f14942a);
            parcel.writeInt(this.f14943b);
        }

        e() {
        }

        private e(Parcel parcel) {
            this.f14942a = parcel.readInt();
            this.f14943b = parcel.readInt();
        }

        private e(e eVar) {
            this.f14942a = eVar.f14942a;
            this.f14943b = eVar.f14943b;
        }
    }

    public static class c extends RecyclerView.r implements com.google.android.flexbox.b {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f14923e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f14924f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f14925g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f14926h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f14927i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f14928j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f14929k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f14930l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f14931m;

        class a implements Parcelable.Creator<c> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public c createFromParcel(Parcel parcel) {
                return new c(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public c[] newArray(int i11) {
                return new c[i11];
            }
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f14923e = 0.0f;
            this.f14924f = 1.0f;
            this.f14925g = -1;
            this.f14926h = -1.0f;
            this.f14929k = 16777215;
            this.f14930l = 16777215;
        }

        @Override // com.google.android.flexbox.b
        public int B() {
            return this.f14929k;
        }

        @Override // com.google.android.flexbox.b
        public void M(int i11) {
            this.f14927i = i11;
        }

        @Override // com.google.android.flexbox.b
        public int N() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.b
        public int O() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.b
        public int V() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.b
        public int X() {
            return this.f14928j;
        }

        @Override // com.google.android.flexbox.b
        public int Z() {
            return this.f14930l;
        }

        @Override // com.google.android.flexbox.b
        public int b() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.b
        public int c() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.b
        public int getOrder() {
            return 1;
        }

        @Override // com.google.android.flexbox.b
        public int j() {
            return this.f14925g;
        }

        @Override // com.google.android.flexbox.b
        public float l() {
            return this.f14924f;
        }

        @Override // com.google.android.flexbox.b
        public int m() {
            return this.f14927i;
        }

        @Override // com.google.android.flexbox.b
        public int n() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.b
        public void o(int i11) {
            this.f14928j = i11;
        }

        @Override // com.google.android.flexbox.b
        public float q() {
            return this.f14923e;
        }

        @Override // com.google.android.flexbox.b
        public float v() {
            return this.f14926h;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeFloat(this.f14923e);
            parcel.writeFloat(this.f14924f);
            parcel.writeInt(this.f14925g);
            parcel.writeFloat(this.f14926h);
            parcel.writeInt(this.f14927i);
            parcel.writeInt(this.f14928j);
            parcel.writeInt(this.f14929k);
            parcel.writeInt(this.f14930l);
            parcel.writeByte(this.f14931m ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.google.android.flexbox.b
        public boolean x() {
            return this.f14931m;
        }

        public c(int i11, int i12) {
            super(i11, i12);
            this.f14923e = 0.0f;
            this.f14924f = 1.0f;
            this.f14925g = -1;
            this.f14926h = -1.0f;
            this.f14929k = 16777215;
            this.f14930l = 16777215;
        }

        protected c(Parcel parcel) {
            super(-2, -2);
            this.f14923e = 0.0f;
            this.f14924f = 1.0f;
            this.f14925g = -1;
            this.f14926h = -1.0f;
            this.f14929k = 16777215;
            this.f14930l = 16777215;
            this.f14923e = parcel.readFloat();
            this.f14924f = parcel.readFloat();
            this.f14925g = parcel.readInt();
            this.f14926h = parcel.readFloat();
            this.f14927i = parcel.readInt();
            this.f14928j = parcel.readInt();
            this.f14929k = parcel.readInt();
            this.f14930l = parcel.readInt();
            this.f14931m = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    @Override // com.google.android.flexbox.a
    public void l(com.google.android.flexbox.c cVar) {
    }
}
