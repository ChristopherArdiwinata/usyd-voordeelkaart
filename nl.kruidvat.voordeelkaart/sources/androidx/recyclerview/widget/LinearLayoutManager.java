package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class LinearLayoutManager extends RecyclerView.q implements RecyclerView.b0.b {
    q A;
    private boolean B;
    private boolean C;
    boolean D;
    private boolean E;
    private boolean F;
    int H;
    int L;
    private boolean M;
    d N;
    final a Q;
    private final b X;
    private int Y;
    private int[] Z;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f7976x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private c f7977y;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        q f7978a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f7979b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f7980c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f7981d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f7982e;

        a() {
            e();
        }

        void a() {
            this.f7980c = this.f7981d ? this.f7978a.i() : this.f7978a.m();
        }

        public void b(View view, int i11) {
            if (this.f7981d) {
                this.f7980c = this.f7978a.d(view) + this.f7978a.o();
            } else {
                this.f7980c = this.f7978a.g(view);
            }
            this.f7979b = i11;
        }

        public void c(View view, int i11) {
            int iO = this.f7978a.o();
            if (iO >= 0) {
                b(view, i11);
                return;
            }
            this.f7979b = i11;
            if (this.f7981d) {
                int i12 = (this.f7978a.i() - iO) - this.f7978a.d(view);
                this.f7980c = this.f7978a.i() - i12;
                if (i12 > 0) {
                    int iE = this.f7980c - this.f7978a.e(view);
                    int iM = this.f7978a.m();
                    int iMin = iE - (iM + Math.min(this.f7978a.g(view) - iM, 0));
                    if (iMin < 0) {
                        this.f7980c += Math.min(i12, -iMin);
                        return;
                    }
                    return;
                }
                return;
            }
            int iG = this.f7978a.g(view);
            int iM2 = iG - this.f7978a.m();
            this.f7980c = iG;
            if (iM2 > 0) {
                int i13 = (this.f7978a.i() - Math.min(0, (this.f7978a.i() - iO) - this.f7978a.d(view))) - (iG + this.f7978a.e(view));
                if (i13 < 0) {
                    this.f7980c -= Math.min(iM2, -i13);
                }
            }
        }

        boolean d(View view, RecyclerView.c0 c0Var) {
            RecyclerView.r rVar = (RecyclerView.r) view.getLayoutParams();
            return !rVar.f() && rVar.a() >= 0 && rVar.a() < c0Var.b();
        }

        void e() {
            this.f7979b = -1;
            this.f7980c = Integer.MIN_VALUE;
            this.f7981d = false;
            this.f7982e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f7979b + ", mCoordinate=" + this.f7980c + ", mLayoutFromEnd=" + this.f7981d + ", mValid=" + this.f7982e + '}';
        }
    }

    protected static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f7983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f7984b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f7985c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f7986d;

        protected b() {
        }

        void a() {
            this.f7983a = 0;
            this.f7984b = false;
            this.f7985c = false;
            this.f7986d = false;
        }
    }

    static class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f7988b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f7989c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f7990d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f7991e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f7992f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f7993g;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f7997k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f7999m;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f7987a = true;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f7994h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f7995i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f7996j = false;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        List<RecyclerView.g0> f7998l = null;

        c() {
        }

        private View e() {
            int size = this.f7998l.size();
            for (int i11 = 0; i11 < size; i11++) {
                View view = this.f7998l.get(i11).f8100a;
                RecyclerView.r rVar = (RecyclerView.r) view.getLayoutParams();
                if (!rVar.f() && this.f7990d == rVar.a()) {
                    b(view);
                    return view;
                }
            }
            return null;
        }

        public void a() {
            b(null);
        }

        public void b(View view) {
            View viewF = f(view);
            if (viewF == null) {
                this.f7990d = -1;
            } else {
                this.f7990d = ((RecyclerView.r) viewF.getLayoutParams()).a();
            }
        }

        boolean c(RecyclerView.c0 c0Var) {
            int i11 = this.f7990d;
            return i11 >= 0 && i11 < c0Var.b();
        }

        View d(RecyclerView.x xVar) {
            if (this.f7998l != null) {
                return e();
            }
            View viewO = xVar.o(this.f7990d);
            this.f7990d += this.f7991e;
            return viewO;
        }

        public View f(View view) {
            int iA;
            int size = this.f7998l.size();
            View view2 = null;
            int i11 = Integer.MAX_VALUE;
            for (int i12 = 0; i12 < size; i12++) {
                View view3 = this.f7998l.get(i12).f8100a;
                RecyclerView.r rVar = (RecyclerView.r) view3.getLayoutParams();
                if (view3 != view && !rVar.f() && (iA = (rVar.a() - this.f7990d) * this.f7991e) >= 0 && iA < i11) {
                    if (iA == 0) {
                        return view3;
                    }
                    view2 = view3;
                    i11 = iA;
                }
            }
            return view2;
        }
    }

    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f8001b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f8002c;

        class a implements Parcelable.Creator<d> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public d[] newArray(int i11) {
                return new d[i11];
            }
        }

        public d() {
        }

        boolean a() {
            return this.f8000a >= 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        void e() {
            this.f8000a = -1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeInt(this.f8000a);
            parcel.writeInt(this.f8001b);
            parcel.writeInt(this.f8002c ? 1 : 0);
        }

        d(Parcel parcel) {
            this.f8000a = parcel.readInt();
            this.f8001b = parcel.readInt();
            this.f8002c = parcel.readInt() == 1;
        }

        public d(d dVar) {
            this.f8000a = dVar.f8000a;
            this.f8001b = dVar.f8001b;
            this.f8002c = dVar.f8002c;
        }
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    private void D2(RecyclerView.x xVar, RecyclerView.c0 c0Var, int i11, int i12) {
        if (!c0Var.g() || Y() == 0 || c0Var.e() || !Y1()) {
            return;
        }
        List<RecyclerView.g0> listK = xVar.k();
        int size = listK.size();
        int iR0 = r0(X(0));
        int iE = 0;
        int iE2 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView.g0 g0Var = listK.get(i13);
            if (!g0Var.x()) {
                if ((g0Var.o() < iR0) != this.D) {
                    iE += this.A.e(g0Var.f8100a);
                } else {
                    iE2 += this.A.e(g0Var.f8100a);
                }
            }
        }
        this.f7977y.f7998l = listK;
        if (iE > 0) {
            X2(r0(x2()), i11);
            c cVar = this.f7977y;
            cVar.f7994h = iE;
            cVar.f7989c = 0;
            cVar.a();
            h2(xVar, this.f7977y, c0Var, false);
        }
        if (iE2 > 0) {
            V2(r0(w2()), i12);
            c cVar2 = this.f7977y;
            cVar2.f7994h = iE2;
            cVar2.f7989c = 0;
            cVar2.a();
            h2(xVar, this.f7977y, c0Var, false);
        }
        this.f7977y.f7998l = null;
    }

    private void F2(RecyclerView.x xVar, c cVar) {
        if (!cVar.f7987a || cVar.f7999m) {
            return;
        }
        int i11 = cVar.f7993g;
        int i12 = cVar.f7995i;
        if (cVar.f7992f == -1) {
            H2(xVar, i11, i12);
        } else {
            I2(xVar, i11, i12);
        }
    }

    private void G2(RecyclerView.x xVar, int i11, int i12) {
        if (i11 == i12) {
            return;
        }
        if (i12 <= i11) {
            while (i11 > i12) {
                A1(i11, xVar);
                i11--;
            }
        } else {
            for (int i13 = i12 - 1; i13 >= i11; i13--) {
                A1(i13, xVar);
            }
        }
    }

    private void H2(RecyclerView.x xVar, int i11, int i12) {
        int iY = Y();
        if (i11 < 0) {
            return;
        }
        int iH = (this.A.h() - i11) + i12;
        if (this.D) {
            for (int i13 = 0; i13 < iY; i13++) {
                View viewX = X(i13);
                if (this.A.g(viewX) < iH || this.A.q(viewX) < iH) {
                    G2(xVar, 0, i13);
                    return;
                }
            }
            return;
        }
        int i14 = iY - 1;
        for (int i15 = i14; i15 >= 0; i15--) {
            View viewX2 = X(i15);
            if (this.A.g(viewX2) < iH || this.A.q(viewX2) < iH) {
                G2(xVar, i14, i15);
                return;
            }
        }
    }

    private void I2(RecyclerView.x xVar, int i11, int i12) {
        if (i11 < 0) {
            return;
        }
        int i13 = i11 - i12;
        int iY = Y();
        if (!this.D) {
            for (int i14 = 0; i14 < iY; i14++) {
                View viewX = X(i14);
                if (this.A.d(viewX) > i13 || this.A.p(viewX) > i13) {
                    G2(xVar, 0, i14);
                    return;
                }
            }
            return;
        }
        int i15 = iY - 1;
        for (int i16 = i15; i16 >= 0; i16--) {
            View viewX2 = X(i16);
            if (this.A.d(viewX2) > i13 || this.A.p(viewX2) > i13) {
                G2(xVar, i15, i16);
                return;
            }
        }
    }

    private void K2() {
        if (this.f7976x == 1 || !A2()) {
            this.D = this.C;
        } else {
            this.D = !this.C;
        }
    }

    private boolean R2(RecyclerView.x xVar, RecyclerView.c0 c0Var, a aVar) {
        View viewT2;
        boolean z11 = false;
        if (Y() == 0) {
            return false;
        }
        View viewK0 = k0();
        if (viewK0 != null && aVar.d(viewK0, c0Var)) {
            aVar.c(viewK0, r0(viewK0));
            return true;
        }
        boolean z12 = this.B;
        boolean z13 = this.E;
        if (z12 != z13 || (viewT2 = t2(xVar, c0Var, aVar.f7981d, z13)) == null) {
            return false;
        }
        aVar.b(viewT2, r0(viewT2));
        if (!c0Var.e() && Y1()) {
            int iG = this.A.g(viewT2);
            int iD = this.A.d(viewT2);
            int iM = this.A.m();
            int i11 = this.A.i();
            boolean z14 = iD <= iM && iG < iM;
            if (iG >= i11 && iD > i11) {
                z11 = true;
            }
            if (z14 || z11) {
                if (aVar.f7981d) {
                    iM = i11;
                }
                aVar.f7980c = iM;
            }
        }
        return true;
    }

    private boolean S2(RecyclerView.c0 c0Var, a aVar) {
        int i11;
        if (!c0Var.e() && (i11 = this.H) != -1) {
            if (i11 >= 0 && i11 < c0Var.b()) {
                aVar.f7979b = this.H;
                d dVar = this.N;
                if (dVar != null && dVar.a()) {
                    boolean z11 = this.N.f8002c;
                    aVar.f7981d = z11;
                    if (z11) {
                        aVar.f7980c = this.A.i() - this.N.f8001b;
                    } else {
                        aVar.f7980c = this.A.m() + this.N.f8001b;
                    }
                    return true;
                }
                if (this.L != Integer.MIN_VALUE) {
                    boolean z12 = this.D;
                    aVar.f7981d = z12;
                    if (z12) {
                        aVar.f7980c = this.A.i() - this.L;
                    } else {
                        aVar.f7980c = this.A.m() + this.L;
                    }
                    return true;
                }
                View viewR = R(this.H);
                if (viewR == null) {
                    if (Y() > 0) {
                        aVar.f7981d = (this.H < r0(X(0))) == this.D;
                    }
                    aVar.a();
                } else {
                    if (this.A.e(viewR) > this.A.n()) {
                        aVar.a();
                        return true;
                    }
                    if (this.A.g(viewR) - this.A.m() < 0) {
                        aVar.f7980c = this.A.m();
                        aVar.f7981d = false;
                        return true;
                    }
                    if (this.A.i() - this.A.d(viewR) < 0) {
                        aVar.f7980c = this.A.i();
                        aVar.f7981d = true;
                        return true;
                    }
                    aVar.f7980c = aVar.f7981d ? this.A.d(viewR) + this.A.o() : this.A.g(viewR);
                }
                return true;
            }
            this.H = -1;
            this.L = Integer.MIN_VALUE;
        }
        return false;
    }

    private void T2(RecyclerView.x xVar, RecyclerView.c0 c0Var, a aVar) {
        if (S2(c0Var, aVar) || R2(xVar, c0Var, aVar)) {
            return;
        }
        aVar.a();
        aVar.f7979b = this.E ? c0Var.b() - 1 : 0;
    }

    private void U2(int i11, int i12, boolean z11, RecyclerView.c0 c0Var) {
        int iM;
        this.f7977y.f7999m = J2();
        this.f7977y.f7992f = i11;
        int[] iArr = this.Z;
        iArr[0] = 0;
        iArr[1] = 0;
        Z1(c0Var, iArr);
        int iMax = Math.max(0, this.Z[0]);
        int iMax2 = Math.max(0, this.Z[1]);
        boolean z12 = i11 == 1;
        c cVar = this.f7977y;
        int i13 = z12 ? iMax2 : iMax;
        cVar.f7994h = i13;
        if (!z12) {
            iMax = iMax2;
        }
        cVar.f7995i = iMax;
        if (z12) {
            cVar.f7994h = i13 + this.A.j();
            View viewW2 = w2();
            c cVar2 = this.f7977y;
            cVar2.f7991e = this.D ? -1 : 1;
            int iR0 = r0(viewW2);
            c cVar3 = this.f7977y;
            cVar2.f7990d = iR0 + cVar3.f7991e;
            cVar3.f7988b = this.A.d(viewW2);
            iM = this.A.d(viewW2) - this.A.i();
        } else {
            View viewX2 = x2();
            this.f7977y.f7994h += this.A.m();
            c cVar4 = this.f7977y;
            cVar4.f7991e = this.D ? 1 : -1;
            int iR02 = r0(viewX2);
            c cVar5 = this.f7977y;
            cVar4.f7990d = iR02 + cVar5.f7991e;
            cVar5.f7988b = this.A.g(viewX2);
            iM = (-this.A.g(viewX2)) + this.A.m();
        }
        c cVar6 = this.f7977y;
        cVar6.f7989c = i12;
        if (z11) {
            cVar6.f7989c = i12 - iM;
        }
        cVar6.f7993g = iM;
    }

    private void V2(int i11, int i12) {
        this.f7977y.f7989c = this.A.i() - i12;
        c cVar = this.f7977y;
        cVar.f7991e = this.D ? -1 : 1;
        cVar.f7990d = i11;
        cVar.f7992f = 1;
        cVar.f7988b = i12;
        cVar.f7993g = Integer.MIN_VALUE;
    }

    private void W2(a aVar) {
        V2(aVar.f7979b, aVar.f7980c);
    }

    private void X2(int i11, int i12) {
        this.f7977y.f7989c = i12 - this.A.m();
        c cVar = this.f7977y;
        cVar.f7990d = i11;
        cVar.f7991e = this.D ? 1 : -1;
        cVar.f7992f = -1;
        cVar.f7988b = i12;
        cVar.f7993g = Integer.MIN_VALUE;
    }

    private void Y2(a aVar) {
        X2(aVar.f7979b, aVar.f7980c);
    }

    private int b2(RecyclerView.c0 c0Var) {
        if (Y() == 0) {
            return 0;
        }
        g2();
        return t.a(c0Var, this.A, l2(!this.F, true), k2(!this.F, true), this, this.F);
    }

    private int c2(RecyclerView.c0 c0Var) {
        if (Y() == 0) {
            return 0;
        }
        g2();
        return t.b(c0Var, this.A, l2(!this.F, true), k2(!this.F, true), this, this.F, this.D);
    }

    private int d2(RecyclerView.c0 c0Var) {
        if (Y() == 0) {
            return 0;
        }
        g2();
        return t.c(c0Var, this.A, l2(!this.F, true), k2(!this.F, true), this, this.F);
    }

    private View j2() {
        return p2(0, Y());
    }

    private View n2() {
        return p2(Y() - 1, -1);
    }

    private View r2() {
        return this.D ? j2() : n2();
    }

    private View s2() {
        return this.D ? n2() : j2();
    }

    private int u2(int i11, RecyclerView.x xVar, RecyclerView.c0 c0Var, boolean z11) {
        int i12;
        int i13 = this.A.i() - i11;
        if (i13 <= 0) {
            return 0;
        }
        int i14 = -L2(-i13, xVar, c0Var);
        int i15 = i11 + i14;
        if (!z11 || (i12 = this.A.i() - i15) <= 0) {
            return i14;
        }
        this.A.r(i12);
        return i12 + i14;
    }

    private int v2(int i11, RecyclerView.x xVar, RecyclerView.c0 c0Var, boolean z11) {
        int iM;
        int iM2 = i11 - this.A.m();
        if (iM2 <= 0) {
            return 0;
        }
        int i12 = -L2(iM2, xVar, c0Var);
        int i13 = i11 + i12;
        if (!z11 || (iM = i13 - this.A.m()) <= 0) {
            return i12;
        }
        this.A.r(-iM);
        return i12 - iM;
    }

    private View w2() {
        return X(this.D ? 0 : Y() - 1);
    }

    private View x2() {
        return X(this.D ? Y() - 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean A() {
        return this.f7976x == 1;
    }

    protected boolean A2() {
        return n0() == 1;
    }

    public boolean B2() {
        return this.F;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean C0() {
        return true;
    }

    void C2(RecyclerView.x xVar, RecyclerView.c0 c0Var, c cVar, b bVar) {
        int i11;
        int i12;
        int i13;
        int i14;
        int paddingLeft;
        int iF;
        int i15;
        int i16;
        View viewD = cVar.d(xVar);
        if (viewD == null) {
            bVar.f7984b = true;
            return;
        }
        RecyclerView.r rVar = (RecyclerView.r) viewD.getLayoutParams();
        if (cVar.f7998l == null) {
            if (this.D == (cVar.f7992f == -1)) {
                s(viewD);
            } else {
                t(viewD, 0);
            }
        } else {
            if (this.D == (cVar.f7992f == -1)) {
                q(viewD);
            } else {
                r(viewD, 0);
            }
        }
        M0(viewD, 0, 0);
        bVar.f7983a = this.A.e(viewD);
        if (this.f7976x == 1) {
            if (A2()) {
                iF = y0() - getPaddingRight();
                paddingLeft = iF - this.A.f(viewD);
            } else {
                paddingLeft = getPaddingLeft();
                iF = this.A.f(viewD) + paddingLeft;
            }
            if (cVar.f7992f == -1) {
                i16 = cVar.f7988b;
                i15 = i16 - bVar.f7983a;
            } else {
                i15 = cVar.f7988b;
                i16 = bVar.f7983a + i15;
            }
            int i17 = paddingLeft;
            i14 = i15;
            i13 = i17;
            i12 = i16;
            i11 = iF;
        } else {
            int paddingTop = getPaddingTop();
            int iF2 = this.A.f(viewD) + paddingTop;
            if (cVar.f7992f == -1) {
                int i18 = cVar.f7988b;
                i13 = i18 - bVar.f7983a;
                i11 = i18;
                i12 = iF2;
            } else {
                int i19 = cVar.f7988b;
                i11 = bVar.f7983a + i19;
                i12 = iF2;
                i13 = i19;
            }
            i14 = paddingTop;
        }
        L0(viewD, i13, i14, i11, i12);
        if (rVar.f() || rVar.e()) {
            bVar.f7985c = true;
        }
        bVar.f7986d = viewD.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void D(int i11, int i12, RecyclerView.c0 c0Var, RecyclerView.q.c cVar) {
        if (this.f7976x != 0) {
            i11 = i12;
        }
        if (Y() == 0 || i11 == 0) {
            return;
        }
        g2();
        U2(i11 > 0 ? 1 : -1, Math.abs(i11), true, c0Var);
        a2(c0Var, this.f7977y, cVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void E(int i11, RecyclerView.q.c cVar) {
        boolean z11;
        int i12;
        d dVar = this.N;
        if (dVar == null || !dVar.a()) {
            K2();
            z11 = this.D;
            i12 = this.H;
            if (i12 == -1) {
                i12 = z11 ? i11 - 1 : 0;
            }
        } else {
            d dVar2 = this.N;
            z11 = dVar2.f8002c;
            i12 = dVar2.f8000a;
        }
        int i13 = z11 ? -1 : 1;
        for (int i14 = 0; i14 < this.Y && i12 >= 0 && i12 < i11; i14++) {
            cVar.a(i12, 0);
            i12 += i13;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int F(RecyclerView.c0 c0Var) {
        return b2(c0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int G(RecyclerView.c0 c0Var) {
        return c2(c0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean G0() {
        return this.C;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int H(RecyclerView.c0 c0Var) {
        return d2(c0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int I(RecyclerView.c0 c0Var) {
        return b2(c0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int J(RecyclerView.c0 c0Var) {
        return c2(c0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int J1(int i11, RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        if (this.f7976x == 1) {
            return 0;
        }
        return L2(i11, xVar, c0Var);
    }

    boolean J2() {
        return this.A.k() == 0 && this.A.h() == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int K(RecyclerView.c0 c0Var) {
        return d2(c0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void K1(int i11) {
        this.H = i11;
        this.L = Integer.MIN_VALUE;
        d dVar = this.N;
        if (dVar != null) {
            dVar.e();
        }
        G1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int L1(int i11, RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        if (this.f7976x == 0) {
            return 0;
        }
        return L2(i11, xVar, c0Var);
    }

    int L2(int i11, RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        if (Y() == 0 || i11 == 0) {
            return 0;
        }
        g2();
        this.f7977y.f7987a = true;
        int i12 = i11 > 0 ? 1 : -1;
        int iAbs = Math.abs(i11);
        U2(i12, iAbs, true, c0Var);
        c cVar = this.f7977y;
        int iH2 = cVar.f7993g + h2(xVar, cVar, c0Var, false);
        if (iH2 < 0) {
            return 0;
        }
        if (iAbs > iH2) {
            i11 = i12 * iH2;
        }
        this.A.r(-i11);
        this.f7977y.f7997k = i11;
        return i11;
    }

    public void M2(int i11, int i12) {
        this.H = i11;
        this.L = i12;
        d dVar = this.N;
        if (dVar != null) {
            dVar.e();
        }
        G1();
    }

    public void N2(int i11) {
        this.Y = i11;
    }

    public void O2(int i11) {
        if (i11 != 0 && i11 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i11);
        }
        v(null);
        if (i11 != this.f7976x || this.A == null) {
            q qVarB = q.b(this, i11);
            this.A = qVarB;
            this.Q.f7978a = qVarB;
            this.f7976x = i11;
            G1();
        }
    }

    public void P2(boolean z11) {
        v(null);
        if (z11 == this.C) {
            return;
        }
        this.C = z11;
        G1();
    }

    public void Q2(boolean z11) {
        v(null);
        if (this.E == z11) {
            return;
        }
        this.E = z11;
        G1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public View R(int i11) {
        int iY = Y();
        if (iY == 0) {
            return null;
        }
        int iR0 = i11 - r0(X(0));
        if (iR0 >= 0 && iR0 < iY) {
            View viewX = X(iR0);
            if (r0(viewX) == i11) {
                return viewX;
            }
        }
        return super.R(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public RecyclerView.r S() {
        return new RecyclerView.r(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    boolean T1() {
        return (m0() == 1073741824 || z0() == 1073741824 || !A0()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void U0(RecyclerView recyclerView, RecyclerView.x xVar) {
        super.U0(recyclerView, xVar);
        if (this.M) {
            x1(xVar);
            xVar.c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public View V0(View view, int i11, RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        int iE2;
        K2();
        if (Y() == 0 || (iE2 = e2(i11)) == Integer.MIN_VALUE) {
            return null;
        }
        g2();
        U2(iE2, (int) (this.A.n() * 0.33333334f), false, c0Var);
        c cVar = this.f7977y;
        cVar.f7993g = Integer.MIN_VALUE;
        cVar.f7987a = false;
        h2(xVar, cVar, c0Var, true);
        View viewS2 = iE2 == -1 ? s2() : r2();
        View viewX2 = iE2 == -1 ? x2() : w2();
        if (!viewX2.hasFocusable()) {
            return viewS2;
        }
        if (viewS2 == null) {
            return null;
        }
        return viewX2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void V1(RecyclerView recyclerView, RecyclerView.c0 c0Var, int i11) {
        m mVar = new m(recyclerView.getContext());
        mVar.p(i11);
        W1(mVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void W0(AccessibilityEvent accessibilityEvent) {
        super.W0(accessibilityEvent);
        if (Y() > 0) {
            accessibilityEvent.setFromIndex(m2());
            accessibilityEvent.setToIndex(o2());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean Y1() {
        return this.N == null && this.B == this.E;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void Z0(@NonNull RecyclerView.x xVar, @NonNull RecyclerView.c0 c0Var, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.Z0(xVar, c0Var, accessibilityNodeInfoCompat);
        RecyclerView.h hVar = this.f8134b.f8028m;
        if (hVar == null || hVar.e() <= 0) {
            return;
        }
        accessibilityNodeInfoCompat.b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.B);
    }

    protected void Z1(@NonNull RecyclerView.c0 c0Var, @NonNull int[] iArr) {
        int i11;
        int iY2 = y2(c0Var);
        if (this.f7977y.f7992f == -1) {
            i11 = 0;
        } else {
            i11 = iY2;
            iY2 = 0;
        }
        iArr[0] = iY2;
        iArr[1] = i11;
    }

    void a2(RecyclerView.c0 c0Var, c cVar, RecyclerView.q.c cVar2) {
        int i11 = cVar.f7990d;
        if (i11 < 0 || i11 >= c0Var.b()) {
            return;
        }
        cVar2.a(i11, Math.max(0, cVar.f7993g));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.b0.b
    public PointF b(int i11) {
        if (Y() == 0) {
            return null;
        }
        int i12 = (i11 < r0(X(0))) != this.D ? -1 : 1;
        return this.f7976x == 0 ? new PointF(i12, 0.0f) : new PointF(0.0f, i12);
    }

    int e2(int i11) {
        return i11 != 1 ? i11 != 2 ? i11 != 17 ? i11 != 33 ? i11 != 66 ? (i11 == 130 && this.f7976x == 1) ? 1 : Integer.MIN_VALUE : this.f7976x == 0 ? 1 : Integer.MIN_VALUE : this.f7976x == 1 ? -1 : Integer.MIN_VALUE : this.f7976x == 0 ? -1 : Integer.MIN_VALUE : (this.f7976x != 1 && A2()) ? -1 : 1 : (this.f7976x != 1 && A2()) ? 1 : -1;
    }

    c f2() {
        return new c();
    }

    void g2() {
        if (this.f7977y == null) {
            this.f7977y = f2();
        }
    }

    int h2(RecyclerView.x xVar, c cVar, RecyclerView.c0 c0Var, boolean z11) {
        int i11 = cVar.f7989c;
        int i12 = cVar.f7993g;
        if (i12 != Integer.MIN_VALUE) {
            if (i11 < 0) {
                cVar.f7993g = i12 + i11;
            }
            F2(xVar, cVar);
        }
        int i13 = cVar.f7989c + cVar.f7994h;
        b bVar = this.X;
        while (true) {
            if ((!cVar.f7999m && i13 <= 0) || !cVar.c(c0Var)) {
                break;
            }
            bVar.a();
            C2(xVar, c0Var, cVar, bVar);
            if (!bVar.f7984b) {
                cVar.f7988b += bVar.f7983a * cVar.f7992f;
                if (!bVar.f7985c || cVar.f7998l != null || !c0Var.e()) {
                    int i14 = cVar.f7989c;
                    int i15 = bVar.f7983a;
                    cVar.f7989c = i14 - i15;
                    i13 -= i15;
                }
                int i16 = cVar.f7993g;
                if (i16 != Integer.MIN_VALUE) {
                    int i17 = i16 + bVar.f7983a;
                    cVar.f7993g = i17;
                    int i18 = cVar.f7989c;
                    if (i18 < 0) {
                        cVar.f7993g = i17 + i18;
                    }
                    F2(xVar, cVar);
                }
                if (z11 && bVar.f7986d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i11 - cVar.f7989c;
    }

    public int i2() {
        View viewQ2 = q2(0, Y(), true, false);
        if (viewQ2 == null) {
            return -1;
        }
        return r0(viewQ2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void j1(RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        int i11;
        int i12;
        int i13;
        int i14;
        int iU2;
        int i15;
        View viewR;
        int iG;
        int i16;
        int i17 = -1;
        if (!(this.N == null && this.H == -1) && c0Var.b() == 0) {
            x1(xVar);
            return;
        }
        d dVar = this.N;
        if (dVar != null && dVar.a()) {
            this.H = this.N.f8000a;
        }
        g2();
        this.f7977y.f7987a = false;
        K2();
        View viewK0 = k0();
        a aVar = this.Q;
        if (!aVar.f7982e || this.H != -1 || this.N != null) {
            aVar.e();
            a aVar2 = this.Q;
            aVar2.f7981d = this.D ^ this.E;
            T2(xVar, c0Var, aVar2);
            this.Q.f7982e = true;
        } else if (viewK0 != null && (this.A.g(viewK0) >= this.A.i() || this.A.d(viewK0) <= this.A.m())) {
            this.Q.c(viewK0, r0(viewK0));
        }
        c cVar = this.f7977y;
        cVar.f7992f = cVar.f7997k >= 0 ? 1 : -1;
        int[] iArr = this.Z;
        iArr[0] = 0;
        iArr[1] = 0;
        Z1(c0Var, iArr);
        int iMax = Math.max(0, this.Z[0]) + this.A.m();
        int iMax2 = Math.max(0, this.Z[1]) + this.A.j();
        if (c0Var.e() && (i15 = this.H) != -1 && this.L != Integer.MIN_VALUE && (viewR = R(i15)) != null) {
            if (this.D) {
                i16 = this.A.i() - this.A.d(viewR);
                iG = this.L;
            } else {
                iG = this.A.g(viewR) - this.A.m();
                i16 = this.L;
            }
            int i18 = i16 - iG;
            if (i18 > 0) {
                iMax += i18;
            } else {
                iMax2 -= i18;
            }
        }
        a aVar3 = this.Q;
        if (!aVar3.f7981d ? !this.D : this.D) {
            i17 = 1;
        }
        E2(xVar, c0Var, aVar3, i17);
        L(xVar);
        this.f7977y.f7999m = J2();
        this.f7977y.f7996j = c0Var.e();
        this.f7977y.f7995i = 0;
        a aVar4 = this.Q;
        if (aVar4.f7981d) {
            Y2(aVar4);
            c cVar2 = this.f7977y;
            cVar2.f7994h = iMax;
            h2(xVar, cVar2, c0Var, false);
            c cVar3 = this.f7977y;
            i12 = cVar3.f7988b;
            int i19 = cVar3.f7990d;
            int i21 = cVar3.f7989c;
            if (i21 > 0) {
                iMax2 += i21;
            }
            W2(this.Q);
            c cVar4 = this.f7977y;
            cVar4.f7994h = iMax2;
            cVar4.f7990d += cVar4.f7991e;
            h2(xVar, cVar4, c0Var, false);
            c cVar5 = this.f7977y;
            i11 = cVar5.f7988b;
            int i22 = cVar5.f7989c;
            if (i22 > 0) {
                X2(i19, i12);
                c cVar6 = this.f7977y;
                cVar6.f7994h = i22;
                h2(xVar, cVar6, c0Var, false);
                i12 = this.f7977y.f7988b;
            }
        } else {
            W2(aVar4);
            c cVar7 = this.f7977y;
            cVar7.f7994h = iMax2;
            h2(xVar, cVar7, c0Var, false);
            c cVar8 = this.f7977y;
            i11 = cVar8.f7988b;
            int i23 = cVar8.f7990d;
            int i24 = cVar8.f7989c;
            if (i24 > 0) {
                iMax += i24;
            }
            Y2(this.Q);
            c cVar9 = this.f7977y;
            cVar9.f7994h = iMax;
            cVar9.f7990d += cVar9.f7991e;
            h2(xVar, cVar9, c0Var, false);
            c cVar10 = this.f7977y;
            i12 = cVar10.f7988b;
            int i25 = cVar10.f7989c;
            if (i25 > 0) {
                V2(i23, i11);
                c cVar11 = this.f7977y;
                cVar11.f7994h = i25;
                h2(xVar, cVar11, c0Var, false);
                i11 = this.f7977y.f7988b;
            }
        }
        if (Y() > 0) {
            if (this.D ^ this.E) {
                int iU22 = u2(i11, xVar, c0Var, true);
                i13 = i12 + iU22;
                i14 = i11 + iU22;
                iU2 = v2(i13, xVar, c0Var, false);
            } else {
                int iV2 = v2(i12, xVar, c0Var, true);
                i13 = i12 + iV2;
                i14 = i11 + iV2;
                iU2 = u2(i14, xVar, c0Var, false);
            }
            i12 = i13 + iU2;
            i11 = i14 + iU2;
        }
        D2(xVar, c0Var, i12, i11);
        if (c0Var.e()) {
            this.Q.e();
        } else {
            this.A.s();
        }
        this.B = this.E;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void k1(RecyclerView.c0 c0Var) {
        super.k1(c0Var);
        this.N = null;
        this.H = -1;
        this.L = Integer.MIN_VALUE;
        this.Q.e();
    }

    View k2(boolean z11, boolean z12) {
        return this.D ? q2(0, Y(), z11, z12) : q2(Y() - 1, -1, z11, z12);
    }

    View l2(boolean z11, boolean z12) {
        return this.D ? q2(Y() - 1, -1, z11, z12) : q2(0, Y(), z11, z12);
    }

    public int m2() {
        View viewQ2 = q2(0, Y(), false, true);
        if (viewQ2 == null) {
            return -1;
        }
        return r0(viewQ2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void o1(Parcelable parcelable) {
        if (parcelable instanceof d) {
            d dVar = (d) parcelable;
            this.N = dVar;
            if (this.H != -1) {
                dVar.e();
            }
            G1();
        }
    }

    public int o2() {
        View viewQ2 = q2(Y() - 1, -1, false, true);
        if (viewQ2 == null) {
            return -1;
        }
        return r0(viewQ2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public Parcelable p1() {
        if (this.N != null) {
            return new d(this.N);
        }
        d dVar = new d();
        if (Y() <= 0) {
            dVar.e();
            return dVar;
        }
        g2();
        boolean z11 = this.B ^ this.D;
        dVar.f8002c = z11;
        if (z11) {
            View viewW2 = w2();
            dVar.f8001b = this.A.i() - this.A.d(viewW2);
            dVar.f8000a = r0(viewW2);
            return dVar;
        }
        View viewX2 = x2();
        dVar.f8000a = r0(viewX2);
        dVar.f8001b = this.A.g(viewX2) - this.A.m();
        return dVar;
    }

    View p2(int i11, int i12) {
        int i13;
        int i14;
        g2();
        if (i12 <= i11 && i12 >= i11) {
            return X(i11);
        }
        if (this.A.g(X(i11)) < this.A.m()) {
            i13 = 16644;
            i14 = 16388;
        } else {
            i13 = 4161;
            i14 = 4097;
        }
        return this.f7976x == 0 ? this.f8137e.a(i11, i12, i13, i14) : this.f8138f.a(i11, i12, i13, i14);
    }

    View q2(int i11, int i12, boolean z11, boolean z12) {
        g2();
        int i13 = z11 ? 24579 : 320;
        int i14 = z12 ? 320 : 0;
        return this.f7976x == 0 ? this.f8137e.a(i11, i12, i13, i14) : this.f8138f.a(i11, i12, i13, i14);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    boolean s1(int i11, Bundle bundle) {
        int iMin;
        if (super.s1(i11, bundle)) {
            return true;
        }
        if (i11 == 16908343 && bundle != null) {
            if (this.f7976x == 1) {
                int i12 = bundle.getInt("android.view.accessibility.action.ARGUMENT_ROW_INT", -1);
                if (i12 < 0) {
                    return false;
                }
                RecyclerView recyclerView = this.f8134b;
                iMin = Math.min(i12, u0(recyclerView.f8007c, recyclerView.f8042t2) - 1);
            } else {
                int i13 = bundle.getInt("android.view.accessibility.action.ARGUMENT_COLUMN_INT", -1);
                if (i13 < 0) {
                    return false;
                }
                RecyclerView recyclerView2 = this.f8134b;
                iMin = Math.min(i13, c0(recyclerView2.f8007c, recyclerView2.f8042t2) - 1);
            }
            if (iMin >= 0) {
                M2(iMin, 0);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    android.view.View t2(androidx.recyclerview.widget.RecyclerView.x r17, androidx.recyclerview.widget.RecyclerView.c0 r18, boolean r19, boolean r20) {
        /*
            r16 = this;
            r0 = r16
            r0.g2()
            int r1 = r0.Y()
            r2 = 0
            r3 = 1
            if (r20 == 0) goto L15
            int r1 = r0.Y()
            int r1 = r1 - r3
            r4 = -1
            r5 = r4
            goto L18
        L15:
            r4 = r1
            r1 = r2
            r5 = r3
        L18:
            int r6 = r18.b()
            androidx.recyclerview.widget.q r7 = r0.A
            int r7 = r7.m()
            androidx.recyclerview.widget.q r8 = r0.A
            int r8 = r8.i()
            r9 = 0
            r10 = r9
            r11 = r10
        L2b:
            if (r1 == r4) goto L7a
            android.view.View r12 = r0.X(r1)
            int r13 = r0.r0(r12)
            androidx.recyclerview.widget.q r14 = r0.A
            int r14 = r14.g(r12)
            androidx.recyclerview.widget.q r15 = r0.A
            int r15 = r15.d(r12)
            if (r13 < 0) goto L78
            if (r13 >= r6) goto L78
            android.view.ViewGroup$LayoutParams r13 = r12.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$r r13 = (androidx.recyclerview.widget.RecyclerView.r) r13
            boolean r13 = r13.f()
            if (r13 == 0) goto L55
            if (r11 != 0) goto L78
            r11 = r12
            goto L78
        L55:
            if (r15 > r7) goto L5b
            if (r14 >= r7) goto L5b
            r13 = r3
            goto L5c
        L5b:
            r13 = r2
        L5c:
            if (r14 < r8) goto L62
            if (r15 <= r8) goto L62
            r14 = r3
            goto L63
        L62:
            r14 = r2
        L63:
            if (r13 != 0) goto L69
            if (r14 == 0) goto L68
            goto L69
        L68:
            return r12
        L69:
            if (r19 == 0) goto L71
            if (r14 == 0) goto L6e
            goto L73
        L6e:
            if (r9 != 0) goto L78
            goto L77
        L71:
            if (r13 == 0) goto L75
        L73:
            r10 = r12
            goto L78
        L75:
            if (r9 != 0) goto L78
        L77:
            r9 = r12
        L78:
            int r1 = r1 + r5
            goto L2b
        L7a:
            if (r9 == 0) goto L7d
            return r9
        L7d:
            if (r10 == 0) goto L80
            return r10
        L80:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.LinearLayoutManager.t2(androidx.recyclerview.widget.RecyclerView$x, androidx.recyclerview.widget.RecyclerView$c0, boolean, boolean):android.view.View");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void v(String str) {
        if (this.N == null) {
            super.v(str);
        }
    }

    @Deprecated
    protected int y2(RecyclerView.c0 c0Var) {
        if (c0Var.d()) {
            return this.A.n();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean z() {
        return this.f7976x == 0;
    }

    public int z2() {
        return this.f7976x;
    }

    public LinearLayoutManager(Context context, int i11, boolean z11) {
        this.f7976x = 1;
        this.C = false;
        this.D = false;
        this.E = false;
        this.F = true;
        this.H = -1;
        this.L = Integer.MIN_VALUE;
        this.N = null;
        this.Q = new a();
        this.X = new b();
        this.Y = 2;
        this.Z = new int[2];
        O2(i11);
        P2(z11);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i11, int i12) {
        this.f7976x = 1;
        this.C = false;
        this.D = false;
        this.E = false;
        this.F = true;
        this.H = -1;
        this.L = Integer.MIN_VALUE;
        this.N = null;
        this.Q = new a();
        this.X = new b();
        this.Y = 2;
        this.Z = new int[2];
        RecyclerView.q.d dVarS0 = RecyclerView.q.s0(context, attributeSet, i11, i12);
        O2(dVarS0.f8153a);
        P2(dVarS0.f8155c);
        Q2(dVarS0.f8156d);
    }

    void E2(RecyclerView.x xVar, RecyclerView.c0 c0Var, a aVar, int i11) {
    }
}
