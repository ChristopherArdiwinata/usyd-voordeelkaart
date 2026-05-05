package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class StaggeredGridLayoutManager extends RecyclerView.q implements RecyclerView.b0.b {

    @NonNull
    q A;

    @NonNull
    q B;
    private int C;
    private int D;

    @NonNull
    private final l E;
    private BitSet L;
    private boolean Y;
    private int[] Y1;
    private boolean Z;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private e f8177d1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private int f8178s1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    f[] f8181y;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f8179x = -1;
    boolean F = false;
    boolean H = false;
    int M = -1;
    int N = Integer.MIN_VALUE;
    d Q = new d();
    private int X = 2;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private final Rect f8180x1 = new Rect();

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private final b f8182y1 = new b();
    private boolean W1 = false;
    private boolean X1 = true;
    private final Runnable Z1 = new a();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.f2();
        }
    }

    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8184a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f8185b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f8186c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f8187d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f8188e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int[] f8189f;

        b() {
            c();
        }

        void a() {
            this.f8185b = this.f8186c ? StaggeredGridLayoutManager.this.A.i() : StaggeredGridLayoutManager.this.A.m();
        }

        void b(int i11) {
            if (this.f8186c) {
                this.f8185b = StaggeredGridLayoutManager.this.A.i() - i11;
            } else {
                this.f8185b = StaggeredGridLayoutManager.this.A.m() + i11;
            }
        }

        void c() {
            this.f8184a = -1;
            this.f8185b = Integer.MIN_VALUE;
            this.f8186c = false;
            this.f8187d = false;
            this.f8188e = false;
            int[] iArr = this.f8189f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        void d(f[] fVarArr) {
            int length = fVarArr.length;
            int[] iArr = this.f8189f;
            if (iArr == null || iArr.length < length) {
                this.f8189f = new int[StaggeredGridLayoutManager.this.f8181y.length];
            }
            for (int i11 = 0; i11 < length; i11++) {
                this.f8189f[i11] = fVarArr[i11].p(Integer.MIN_VALUE);
            }
        }
    }

    public static class c extends RecyclerView.r {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        f f8191e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f8192f;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public final int i() {
            f fVar = this.f8191e;
            if (fVar == null) {
                return -1;
            }
            return fVar.f8213e;
        }

        public boolean k() {
            return this.f8192f;
        }

        public c(int i11, int i12) {
            super(i11, i12);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8199a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f8200b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8201c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int[] f8202d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f8203e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int[] f8204f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        List<d.a> f8205g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f8206h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f8207i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f8208j;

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

        public e() {
        }

        void a() {
            this.f8202d = null;
            this.f8201c = 0;
            this.f8199a = -1;
            this.f8200b = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        void e() {
            this.f8202d = null;
            this.f8201c = 0;
            this.f8203e = 0;
            this.f8204f = null;
            this.f8205g = null;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeInt(this.f8199a);
            parcel.writeInt(this.f8200b);
            parcel.writeInt(this.f8201c);
            if (this.f8201c > 0) {
                parcel.writeIntArray(this.f8202d);
            }
            parcel.writeInt(this.f8203e);
            if (this.f8203e > 0) {
                parcel.writeIntArray(this.f8204f);
            }
            parcel.writeInt(this.f8206h ? 1 : 0);
            parcel.writeInt(this.f8207i ? 1 : 0);
            parcel.writeInt(this.f8208j ? 1 : 0);
            parcel.writeList(this.f8205g);
        }

        e(Parcel parcel) {
            this.f8199a = parcel.readInt();
            this.f8200b = parcel.readInt();
            int i11 = parcel.readInt();
            this.f8201c = i11;
            if (i11 > 0) {
                int[] iArr = new int[i11];
                this.f8202d = iArr;
                parcel.readIntArray(iArr);
            }
            int i12 = parcel.readInt();
            this.f8203e = i12;
            if (i12 > 0) {
                int[] iArr2 = new int[i12];
                this.f8204f = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f8206h = parcel.readInt() == 1;
            this.f8207i = parcel.readInt() == 1;
            this.f8208j = parcel.readInt() == 1;
            this.f8205g = parcel.readArrayList(d.a.class.getClassLoader());
        }

        public e(e eVar) {
            this.f8201c = eVar.f8201c;
            this.f8199a = eVar.f8199a;
            this.f8200b = eVar.f8200b;
            this.f8202d = eVar.f8202d;
            this.f8203e = eVar.f8203e;
            this.f8204f = eVar.f8204f;
            this.f8206h = eVar.f8206h;
            this.f8207i = eVar.f8207i;
            this.f8208j = eVar.f8208j;
            this.f8205g = eVar.f8205g;
        }
    }

    class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ArrayList<View> f8209a = new ArrayList<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f8210b = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8211c = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f8212d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f8213e;

        f(int i11) {
            this.f8213e = i11;
        }

        void a(View view) {
            c cVarN = n(view);
            cVarN.f8191e = this;
            this.f8209a.add(view);
            this.f8211c = Integer.MIN_VALUE;
            if (this.f8209a.size() == 1) {
                this.f8210b = Integer.MIN_VALUE;
            }
            if (cVarN.f() || cVarN.e()) {
                this.f8212d += StaggeredGridLayoutManager.this.A.e(view);
            }
        }

        void b(boolean z11, int i11) {
            int iL = z11 ? l(Integer.MIN_VALUE) : p(Integer.MIN_VALUE);
            e();
            if (iL == Integer.MIN_VALUE) {
                return;
            }
            if (!z11 || iL >= StaggeredGridLayoutManager.this.A.i()) {
                if (z11 || iL <= StaggeredGridLayoutManager.this.A.m()) {
                    if (i11 != Integer.MIN_VALUE) {
                        iL += i11;
                    }
                    this.f8211c = iL;
                    this.f8210b = iL;
                }
            }
        }

        void c() {
            d.a aVarF;
            ArrayList<View> arrayList = this.f8209a;
            View view = arrayList.get(arrayList.size() - 1);
            c cVarN = n(view);
            this.f8211c = StaggeredGridLayoutManager.this.A.d(view);
            if (cVarN.f8192f && (aVarF = StaggeredGridLayoutManager.this.Q.f(cVarN.a())) != null && aVarF.f8196b == 1) {
                this.f8211c += aVarF.a(this.f8213e);
            }
        }

        void d() {
            d.a aVarF;
            View view = this.f8209a.get(0);
            c cVarN = n(view);
            this.f8210b = StaggeredGridLayoutManager.this.A.g(view);
            if (cVarN.f8192f && (aVarF = StaggeredGridLayoutManager.this.Q.f(cVarN.a())) != null && aVarF.f8196b == -1) {
                this.f8210b -= aVarF.a(this.f8213e);
            }
        }

        void e() {
            this.f8209a.clear();
            q();
            this.f8212d = 0;
        }

        public int f() {
            return StaggeredGridLayoutManager.this.F ? i(this.f8209a.size() - 1, -1, true) : i(0, this.f8209a.size(), true);
        }

        public int g() {
            return StaggeredGridLayoutManager.this.F ? i(0, this.f8209a.size(), true) : i(this.f8209a.size() - 1, -1, true);
        }

        int h(int i11, int i12, boolean z11, boolean z12, boolean z13) {
            int iM = StaggeredGridLayoutManager.this.A.m();
            int i13 = StaggeredGridLayoutManager.this.A.i();
            int i14 = i12 > i11 ? 1 : -1;
            while (i11 != i12) {
                View view = this.f8209a.get(i11);
                int iG = StaggeredGridLayoutManager.this.A.g(view);
                int iD = StaggeredGridLayoutManager.this.A.d(view);
                boolean z14 = false;
                boolean z15 = !z13 ? iG >= i13 : iG > i13;
                if (!z13 ? iD > iM : iD >= iM) {
                    z14 = true;
                }
                if (z15 && z14) {
                    if (z11 && z12) {
                        if (iG >= iM && iD <= i13) {
                            return StaggeredGridLayoutManager.this.r0(view);
                        }
                    } else {
                        if (z12) {
                            return StaggeredGridLayoutManager.this.r0(view);
                        }
                        if (iG < iM || iD > i13) {
                            return StaggeredGridLayoutManager.this.r0(view);
                        }
                    }
                }
                i11 += i14;
            }
            return -1;
        }

        int i(int i11, int i12, boolean z11) {
            return h(i11, i12, false, false, z11);
        }

        public int j() {
            return this.f8212d;
        }

        int k() {
            int i11 = this.f8211c;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            c();
            return this.f8211c;
        }

        int l(int i11) {
            int i12 = this.f8211c;
            if (i12 != Integer.MIN_VALUE) {
                return i12;
            }
            if (this.f8209a.size() == 0) {
                return i11;
            }
            c();
            return this.f8211c;
        }

        public View m(int i11, int i12) {
            View view = null;
            if (i12 != -1) {
                int size = this.f8209a.size() - 1;
                while (size >= 0) {
                    View view2 = this.f8209a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.F && staggeredGridLayoutManager.r0(view2) >= i11) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.F && staggeredGridLayoutManager2.r0(view2) <= i11) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
                return view;
            }
            int size2 = this.f8209a.size();
            int i13 = 0;
            while (i13 < size2) {
                View view3 = this.f8209a.get(i13);
                StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                if (staggeredGridLayoutManager3.F && staggeredGridLayoutManager3.r0(view3) <= i11) {
                    break;
                }
                StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                if ((!staggeredGridLayoutManager4.F && staggeredGridLayoutManager4.r0(view3) >= i11) || !view3.hasFocusable()) {
                    break;
                }
                i13++;
                view = view3;
            }
            return view;
        }

        c n(View view) {
            return (c) view.getLayoutParams();
        }

        int o() {
            int i11 = this.f8210b;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            d();
            return this.f8210b;
        }

        int p(int i11) {
            int i12 = this.f8210b;
            if (i12 != Integer.MIN_VALUE) {
                return i12;
            }
            if (this.f8209a.size() == 0) {
                return i11;
            }
            d();
            return this.f8210b;
        }

        void q() {
            this.f8210b = Integer.MIN_VALUE;
            this.f8211c = Integer.MIN_VALUE;
        }

        void r(int i11) {
            int i12 = this.f8210b;
            if (i12 != Integer.MIN_VALUE) {
                this.f8210b = i12 + i11;
            }
            int i13 = this.f8211c;
            if (i13 != Integer.MIN_VALUE) {
                this.f8211c = i13 + i11;
            }
        }

        void s() {
            int size = this.f8209a.size();
            View viewRemove = this.f8209a.remove(size - 1);
            c cVarN = n(viewRemove);
            cVarN.f8191e = null;
            if (cVarN.f() || cVarN.e()) {
                this.f8212d -= StaggeredGridLayoutManager.this.A.e(viewRemove);
            }
            if (size == 1) {
                this.f8210b = Integer.MIN_VALUE;
            }
            this.f8211c = Integer.MIN_VALUE;
        }

        void t() {
            View viewRemove = this.f8209a.remove(0);
            c cVarN = n(viewRemove);
            cVarN.f8191e = null;
            if (this.f8209a.size() == 0) {
                this.f8211c = Integer.MIN_VALUE;
            }
            if (cVarN.f() || cVarN.e()) {
                this.f8212d -= StaggeredGridLayoutManager.this.A.e(viewRemove);
            }
            this.f8210b = Integer.MIN_VALUE;
        }

        void u(View view) {
            c cVarN = n(view);
            cVarN.f8191e = this;
            this.f8209a.add(0, view);
            this.f8210b = Integer.MIN_VALUE;
            if (this.f8209a.size() == 1) {
                this.f8211c = Integer.MIN_VALUE;
            }
            if (cVarN.f() || cVarN.e()) {
                this.f8212d += StaggeredGridLayoutManager.this.A.e(view);
            }
        }

        void v(int i11) {
            this.f8210b = i11;
            this.f8211c = i11;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i11, int i12) {
        RecyclerView.q.d dVarS0 = RecyclerView.q.s0(context, attributeSet, i11, i12);
        U2(dVarS0.f8153a);
        W2(dVarS0.f8154b);
        V2(dVarS0.f8155c);
        this.E = new l();
        n2();
    }

    private int A2(int i11) {
        int iL = this.f8181y[0].l(i11);
        for (int i12 = 1; i12 < this.f8179x; i12++) {
            int iL2 = this.f8181y[i12].l(i11);
            if (iL2 < iL) {
                iL = iL2;
            }
        }
        return iL;
    }

    private int B2(int i11) {
        int iP = this.f8181y[0].p(i11);
        for (int i12 = 1; i12 < this.f8179x; i12++) {
            int iP2 = this.f8181y[i12].p(i11);
            if (iP2 < iP) {
                iP = iP2;
            }
        }
        return iP;
    }

    private f C2(l lVar) {
        int i11;
        int i12;
        int i13;
        if (K2(lVar.f8395e)) {
            i12 = this.f8179x - 1;
            i11 = -1;
            i13 = -1;
        } else {
            i11 = this.f8179x;
            i12 = 0;
            i13 = 1;
        }
        f fVar = null;
        if (lVar.f8395e == 1) {
            int iM = this.A.m();
            int i14 = Integer.MAX_VALUE;
            while (i12 != i11) {
                f fVar2 = this.f8181y[i12];
                int iL = fVar2.l(iM);
                if (iL < i14) {
                    fVar = fVar2;
                    i14 = iL;
                }
                i12 += i13;
            }
            return fVar;
        }
        int i15 = this.A.i();
        int i16 = Integer.MIN_VALUE;
        while (i12 != i11) {
            f fVar3 = this.f8181y[i12];
            int iP = fVar3.p(i15);
            if (iP > i16) {
                fVar = fVar3;
                i16 = iP;
            }
            i12 += i13;
        }
        return fVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void D2(int r7, int r8, int r9) {
        /*
            r6 = this;
            boolean r0 = r6.H
            if (r0 == 0) goto L9
            int r0 = r6.x2()
            goto Ld
        L9:
            int r0 = r6.w2()
        Ld:
            r1 = 8
            if (r9 != r1) goto L1b
            if (r7 >= r8) goto L17
            int r2 = r8 + 1
        L15:
            r3 = r7
            goto L1e
        L17:
            int r2 = r7 + 1
            r3 = r8
            goto L1e
        L1b:
            int r2 = r7 + r8
            goto L15
        L1e:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r4 = r6.Q
            r4.h(r3)
            r4 = 1
            if (r9 == r4) goto L3d
            r5 = 2
            if (r9 == r5) goto L37
            if (r9 == r1) goto L2c
            goto L42
        L2c:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r6.Q
            r9.k(r7, r4)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r7 = r6.Q
            r7.j(r8, r4)
            goto L42
        L37:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r6.Q
            r9.k(r7, r8)
            goto L42
        L3d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r6.Q
            r9.j(r7, r8)
        L42:
            if (r2 > r0) goto L45
            goto L57
        L45:
            boolean r7 = r6.H
            if (r7 == 0) goto L4e
            int r7 = r6.w2()
            goto L52
        L4e:
            int r7 = r6.x2()
        L52:
            if (r3 > r7) goto L57
            r6.G1()
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.D2(int, int, int):void");
    }

    private void H2(View view, int i11, int i12, boolean z11) {
        y(view, this.f8180x1);
        c cVar = (c) view.getLayoutParams();
        int i13 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
        Rect rect = this.f8180x1;
        int iE3 = e3(i11, i13 + rect.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect.right);
        int i14 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        Rect rect2 = this.f8180x1;
        int iE32 = e3(i12, i14 + rect2.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect2.bottom);
        if (z11 ? U1(view, iE3, iE32, cVar) : S1(view, iE3, iE32, cVar)) {
            view.measure(iE3, iE32);
        }
    }

    private void I2(View view, c cVar, boolean z11) {
        if (cVar.f8192f) {
            if (this.C == 1) {
                H2(view, this.f8178s1, RecyclerView.q.Z(l0(), m0(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z11);
                return;
            } else {
                H2(view, RecyclerView.q.Z(y0(), z0(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) cVar).width, true), this.f8178s1, z11);
                return;
            }
        }
        if (this.C == 1) {
            H2(view, RecyclerView.q.Z(this.D, z0(), 0, ((ViewGroup.MarginLayoutParams) cVar).width, false), RecyclerView.q.Z(l0(), m0(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z11);
        } else {
            H2(view, RecyclerView.q.Z(y0(), z0(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) cVar).width, true), RecyclerView.q.Z(this.D, m0(), 0, ((ViewGroup.MarginLayoutParams) cVar).height, false), z11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void J2(androidx.recyclerview.widget.RecyclerView.x r9, androidx.recyclerview.widget.RecyclerView.c0 r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.J2(androidx.recyclerview.widget.RecyclerView$x, androidx.recyclerview.widget.RecyclerView$c0, boolean):void");
    }

    private boolean K2(int i11) {
        if (this.C == 0) {
            return (i11 == -1) != this.H;
        }
        return ((i11 == -1) == this.H) == G2();
    }

    private void M2(View view) {
        for (int i11 = this.f8179x - 1; i11 >= 0; i11--) {
            this.f8181y[i11].u(view);
        }
    }

    private void N2(RecyclerView.x xVar, l lVar) {
        if (!lVar.f8391a || lVar.f8399i) {
            return;
        }
        if (lVar.f8392b == 0) {
            if (lVar.f8395e == -1) {
                O2(xVar, lVar.f8397g);
                return;
            } else {
                P2(xVar, lVar.f8396f);
                return;
            }
        }
        if (lVar.f8395e != -1) {
            int iA2 = A2(lVar.f8397g) - lVar.f8397g;
            P2(xVar, iA2 < 0 ? lVar.f8396f : Math.min(iA2, lVar.f8392b) + lVar.f8396f);
        } else {
            int i11 = lVar.f8396f;
            int iZ2 = i11 - z2(i11);
            O2(xVar, iZ2 < 0 ? lVar.f8397g : lVar.f8397g - Math.min(iZ2, lVar.f8392b));
        }
    }

    private void O2(RecyclerView.x xVar, int i11) {
        for (int iY = Y() - 1; iY >= 0; iY--) {
            View viewX = X(iY);
            if (this.A.g(viewX) < i11 || this.A.q(viewX) < i11) {
                return;
            }
            c cVar = (c) viewX.getLayoutParams();
            if (cVar.f8192f) {
                for (int i12 = 0; i12 < this.f8179x; i12++) {
                    if (this.f8181y[i12].f8209a.size() == 1) {
                        return;
                    }
                }
                for (int i13 = 0; i13 < this.f8179x; i13++) {
                    this.f8181y[i13].s();
                }
            } else if (cVar.f8191e.f8209a.size() == 1) {
                return;
            } else {
                cVar.f8191e.s();
            }
            z1(viewX, xVar);
        }
    }

    private void P2(RecyclerView.x xVar, int i11) {
        while (Y() > 0) {
            View viewX = X(0);
            if (this.A.d(viewX) > i11 || this.A.p(viewX) > i11) {
                return;
            }
            c cVar = (c) viewX.getLayoutParams();
            if (cVar.f8192f) {
                for (int i12 = 0; i12 < this.f8179x; i12++) {
                    if (this.f8181y[i12].f8209a.size() == 1) {
                        return;
                    }
                }
                for (int i13 = 0; i13 < this.f8179x; i13++) {
                    this.f8181y[i13].t();
                }
            } else if (cVar.f8191e.f8209a.size() == 1) {
                return;
            } else {
                cVar.f8191e.t();
            }
            z1(viewX, xVar);
        }
    }

    private void Q2() {
        if (this.B.k() == 1073741824) {
            return;
        }
        int iY = Y();
        float fMax = 0.0f;
        for (int i11 = 0; i11 < iY; i11++) {
            View viewX = X(i11);
            float fE = this.B.e(viewX);
            if (fE >= fMax) {
                if (((c) viewX.getLayoutParams()).k()) {
                    fE = (fE * 1.0f) / this.f8179x;
                }
                fMax = Math.max(fMax, fE);
            }
        }
        int i12 = this.D;
        int iRound = Math.round(fMax * this.f8179x);
        if (this.B.k() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.B.n());
        }
        c3(iRound);
        if (this.D == i12) {
            return;
        }
        for (int i13 = 0; i13 < iY; i13++) {
            View viewX2 = X(i13);
            c cVar = (c) viewX2.getLayoutParams();
            if (!cVar.f8192f) {
                if (G2() && this.C == 1) {
                    int i14 = this.f8179x;
                    int i15 = cVar.f8191e.f8213e;
                    viewX2.offsetLeftAndRight(((-((i14 - 1) - i15)) * this.D) - ((-((i14 - 1) - i15)) * i12));
                } else {
                    int i16 = cVar.f8191e.f8213e;
                    int i17 = this.D * i16;
                    int i18 = i16 * i12;
                    if (this.C == 1) {
                        viewX2.offsetLeftAndRight(i17 - i18);
                    } else {
                        viewX2.offsetTopAndBottom(i17 - i18);
                    }
                }
            }
        }
    }

    private void R2() {
        if (this.C == 1 || !G2()) {
            this.H = this.F;
        } else {
            this.H = !this.F;
        }
    }

    private void T2(int i11) {
        l lVar = this.E;
        lVar.f8395e = i11;
        lVar.f8394d = this.H != (i11 == -1) ? -1 : 1;
    }

    private void X2(int i11, int i12) {
        for (int i13 = 0; i13 < this.f8179x; i13++) {
            if (!this.f8181y[i13].f8209a.isEmpty()) {
                d3(this.f8181y[i13], i11, i12);
            }
        }
    }

    private boolean Y2(RecyclerView.c0 c0Var, b bVar) {
        bVar.f8184a = this.Y ? t2(c0Var.b()) : p2(c0Var.b());
        bVar.f8185b = Integer.MIN_VALUE;
        return true;
    }

    private void Z1(View view) {
        for (int i11 = this.f8179x - 1; i11 >= 0; i11--) {
            this.f8181y[i11].a(view);
        }
    }

    private void a2(b bVar) {
        e eVar = this.f8177d1;
        int i11 = eVar.f8201c;
        if (i11 > 0) {
            if (i11 == this.f8179x) {
                for (int i12 = 0; i12 < this.f8179x; i12++) {
                    this.f8181y[i12].e();
                    e eVar2 = this.f8177d1;
                    int i13 = eVar2.f8202d[i12];
                    if (i13 != Integer.MIN_VALUE) {
                        i13 += eVar2.f8207i ? this.A.i() : this.A.m();
                    }
                    this.f8181y[i12].v(i13);
                }
            } else {
                eVar.e();
                e eVar3 = this.f8177d1;
                eVar3.f8199a = eVar3.f8200b;
            }
        }
        e eVar4 = this.f8177d1;
        this.Z = eVar4.f8208j;
        V2(eVar4.f8206h);
        R2();
        e eVar5 = this.f8177d1;
        int i14 = eVar5.f8199a;
        if (i14 != -1) {
            this.M = i14;
            bVar.f8186c = eVar5.f8207i;
        } else {
            bVar.f8186c = this.H;
        }
        if (eVar5.f8203e > 1) {
            d dVar = this.Q;
            dVar.f8193a = eVar5.f8204f;
            dVar.f8194b = eVar5.f8205g;
        }
    }

    private void b3(int i11, RecyclerView.c0 c0Var) {
        int iN;
        int iN2;
        int iC;
        l lVar = this.E;
        boolean z11 = false;
        lVar.f8392b = 0;
        lVar.f8393c = i11;
        if (!J0() || (iC = c0Var.c()) == -1) {
            iN = 0;
            iN2 = 0;
        } else {
            if (this.H == (iC < i11)) {
                iN = this.A.n();
                iN2 = 0;
            } else {
                iN2 = this.A.n();
                iN = 0;
            }
        }
        if (b0()) {
            this.E.f8396f = this.A.m() - iN2;
            this.E.f8397g = this.A.i() + iN;
        } else {
            this.E.f8397g = this.A.h() + iN;
            this.E.f8396f = -iN2;
        }
        l lVar2 = this.E;
        lVar2.f8398h = false;
        lVar2.f8391a = true;
        if (this.A.k() == 0 && this.A.h() == 0) {
            z11 = true;
        }
        lVar2.f8399i = z11;
    }

    private void d2(View view, c cVar, l lVar) {
        if (lVar.f8395e == 1) {
            if (cVar.f8192f) {
                Z1(view);
                return;
            } else {
                cVar.f8191e.a(view);
                return;
            }
        }
        if (cVar.f8192f) {
            M2(view);
        } else {
            cVar.f8191e.u(view);
        }
    }

    private void d3(f fVar, int i11, int i12) {
        int iJ = fVar.j();
        if (i11 == -1) {
            if (fVar.o() + iJ <= i12) {
                this.L.set(fVar.f8213e, false);
            }
        } else if (fVar.k() - iJ >= i12) {
            this.L.set(fVar.f8213e, false);
        }
    }

    private int e2(int i11) {
        if (Y() == 0) {
            return this.H ? 1 : -1;
        }
        return (i11 < w2()) != this.H ? -1 : 1;
    }

    private int e3(int i11, int i12, int i13) {
        int mode;
        return (!(i12 == 0 && i13 == 0) && ((mode = View.MeasureSpec.getMode(i11)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i11) - i12) - i13), mode) : i11;
    }

    private boolean g2(f fVar) {
        boolean z11;
        if (!this.H) {
            if (fVar.o() > this.A.m()) {
                z11 = fVar.n(fVar.f8209a.get(0)).f8192f;
                return !z11;
            }
            return false;
        }
        if (fVar.k() < this.A.i()) {
            z11 = fVar.n(fVar.f8209a.get(r0.size() - 1)).f8192f;
            return !z11;
        }
        return false;
    }

    private int h2(RecyclerView.c0 c0Var) {
        if (Y() == 0) {
            return 0;
        }
        return t.a(c0Var, this.A, r2(!this.X1), q2(!this.X1), this, this.X1);
    }

    private int i2(RecyclerView.c0 c0Var) {
        if (Y() == 0) {
            return 0;
        }
        return t.b(c0Var, this.A, r2(!this.X1), q2(!this.X1), this, this.X1, this.H);
    }

    private int j2(RecyclerView.c0 c0Var) {
        if (Y() == 0) {
            return 0;
        }
        return t.c(c0Var, this.A, r2(!this.X1), q2(!this.X1), this, this.X1);
    }

    private int k2(int i11) {
        return i11 != 1 ? i11 != 2 ? i11 != 17 ? i11 != 33 ? i11 != 66 ? (i11 == 130 && this.C == 1) ? 1 : Integer.MIN_VALUE : this.C == 0 ? 1 : Integer.MIN_VALUE : this.C == 1 ? -1 : Integer.MIN_VALUE : this.C == 0 ? -1 : Integer.MIN_VALUE : (this.C != 1 && G2()) ? -1 : 1 : (this.C != 1 && G2()) ? 1 : -1;
    }

    private d.a l2(int i11) {
        d.a aVar = new d.a();
        aVar.f8197c = new int[this.f8179x];
        for (int i12 = 0; i12 < this.f8179x; i12++) {
            aVar.f8197c[i12] = i11 - this.f8181y[i12].l(i11);
        }
        return aVar;
    }

    private d.a m2(int i11) {
        d.a aVar = new d.a();
        aVar.f8197c = new int[this.f8179x];
        for (int i12 = 0; i12 < this.f8179x; i12++) {
            aVar.f8197c[i12] = this.f8181y[i12].p(i11) - i11;
        }
        return aVar;
    }

    private void n2() {
        this.A = q.b(this, this.C);
        this.B = q.b(this, 1 - this.C);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.recyclerview.widget.RecyclerView$q, androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    private int o2(RecyclerView.x xVar, l lVar, RecyclerView.c0 c0Var) {
        f fVarC2;
        int iB2;
        int iE;
        int iM;
        int iE2;
        ?? r02;
        StaggeredGridLayoutManager staggeredGridLayoutManager = this;
        ?? r82 = 0;
        staggeredGridLayoutManager.L.set(0, staggeredGridLayoutManager.f8179x, true);
        int i11 = staggeredGridLayoutManager.E.f8399i ? lVar.f8395e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE : lVar.f8395e == 1 ? lVar.f8397g + lVar.f8392b : lVar.f8396f - lVar.f8392b;
        staggeredGridLayoutManager.X2(lVar.f8395e, i11);
        int i12 = staggeredGridLayoutManager.H ? staggeredGridLayoutManager.A.i() : staggeredGridLayoutManager.A.m();
        boolean z11 = false;
        ?? r03 = staggeredGridLayoutManager;
        while (lVar.a(c0Var) && (r03.E.f8399i || !r03.L.isEmpty())) {
            View viewB = lVar.b(xVar);
            c cVar = (c) viewB.getLayoutParams();
            int iA = cVar.a();
            int iG = r03.Q.g(iA);
            ?? r52 = iG == -1 ? 1 : r82;
            if (r52 != 0) {
                fVarC2 = cVar.f8192f ? r03.f8181y[r82] : r03.C2(lVar);
                r03.Q.n(iA, fVarC2);
            } else {
                fVarC2 = r03.f8181y[iG];
            }
            f fVar = fVarC2;
            cVar.f8191e = fVar;
            if (lVar.f8395e == 1) {
                r03.s(viewB);
            } else {
                r03.t(viewB, r82);
            }
            r03.I2(viewB, cVar, r82);
            if (lVar.f8395e == 1) {
                iE = cVar.f8192f ? r03.y2(i12) : fVar.l(i12);
                iB2 = r03.A.e(viewB) + iE;
                if (r52 != 0 && cVar.f8192f) {
                    d.a aVarL2 = r03.l2(iE);
                    aVarL2.f8196b = -1;
                    aVarL2.f8195a = iA;
                    r03.Q.a(aVarL2);
                }
            } else {
                iB2 = cVar.f8192f ? r03.B2(i12) : fVar.p(i12);
                iE = iB2 - r03.A.e(viewB);
                if (r52 != 0 && cVar.f8192f) {
                    d.a aVarM2 = r03.m2(iB2);
                    aVarM2.f8196b = 1;
                    aVarM2.f8195a = iA;
                    r03.Q.a(aVarM2);
                }
            }
            if (cVar.f8192f && lVar.f8394d == -1) {
                if (r52 != 0) {
                    r03.W1 = true;
                } else {
                    if (!(lVar.f8395e == 1 ? r03.b2() : r03.c2())) {
                        d.a aVarF = r03.Q.f(iA);
                        if (aVarF != null) {
                            aVarF.f8198d = true;
                        }
                        r03.W1 = true;
                    }
                }
            }
            r03.d2(viewB, cVar, lVar);
            if (r03.G2() && r03.C == 1) {
                iE2 = cVar.f8192f ? r03.B.i() : r03.B.i() - (((r03.f8179x - 1) - fVar.f8213e) * r03.D);
                iM = iE2 - r03.B.e(viewB);
            } else {
                iM = cVar.f8192f ? r03.B.m() : (fVar.f8213e * r03.D) + r03.B.m();
                iE2 = r03.B.e(viewB) + iM;
            }
            int i13 = iE2;
            int i14 = iM;
            if (r03.C == 1) {
                r03.L0(viewB, i14, iE, i13, iB2);
                r02 = this;
            } else {
                r03.L0(viewB, iE, i14, iB2, i13);
                r02 = r03;
            }
            if (cVar.f8192f) {
                r02.X2(r02.E.f8395e, i11);
            } else {
                r02.d3(fVar, r02.E.f8395e, i11);
            }
            r02.N2(xVar, r02.E);
            if (r02.E.f8398h && viewB.hasFocusable()) {
                if (cVar.f8192f) {
                    r02.L.clear();
                } else {
                    r02.L.set(fVar.f8213e, false);
                }
            }
            z11 = true;
            r82 = 0;
            r03 = r02;
        }
        if (!z11) {
            r03.N2(xVar, r03.E);
        }
        int iM2 = r03.E.f8395e == -1 ? r03.A.m() - r03.B2(r03.A.m()) : r03.y2(r03.A.i()) - r03.A.i();
        if (iM2 > 0) {
            return Math.min(lVar.f8392b, iM2);
        }
        return 0;
    }

    private int p2(int i11) {
        int iY = Y();
        for (int i12 = 0; i12 < iY; i12++) {
            int iR0 = r0(X(i12));
            if (iR0 >= 0 && iR0 < i11) {
                return iR0;
            }
        }
        return 0;
    }

    private int t2(int i11) {
        for (int iY = Y() - 1; iY >= 0; iY--) {
            int iR0 = r0(X(iY));
            if (iR0 >= 0 && iR0 < i11) {
                return iR0;
            }
        }
        return 0;
    }

    private void u2(RecyclerView.x xVar, RecyclerView.c0 c0Var, boolean z11) {
        int i11;
        int iY2 = y2(Integer.MIN_VALUE);
        if (iY2 != Integer.MIN_VALUE && (i11 = this.A.i() - iY2) > 0) {
            int i12 = i11 - (-S2(-i11, xVar, c0Var));
            if (!z11 || i12 <= 0) {
                return;
            }
            this.A.r(i12);
        }
    }

    private void v2(RecyclerView.x xVar, RecyclerView.c0 c0Var, boolean z11) {
        int iM;
        int iB2 = B2(Integer.MAX_VALUE);
        if (iB2 != Integer.MAX_VALUE && (iM = iB2 - this.A.m()) > 0) {
            int iS2 = iM - S2(iM, xVar, c0Var);
            if (!z11 || iS2 <= 0) {
                return;
            }
            this.A.r(-iS2);
        }
    }

    private int y2(int i11) {
        int iL = this.f8181y[0].l(i11);
        for (int i12 = 1; i12 < this.f8179x; i12++) {
            int iL2 = this.f8181y[i12].l(i11);
            if (iL2 > iL) {
                iL = iL2;
            }
        }
        return iL;
    }

    private int z2(int i11) {
        int iP = this.f8181y[0].p(i11);
        for (int i12 = 1; i12 < this.f8179x; i12++) {
            int iP2 = this.f8181y[i12].p(i11);
            if (iP2 > iP) {
                iP = iP2;
            }
        }
        return iP;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean A() {
        return this.C == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean B(RecyclerView.r rVar) {
        return rVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean C0() {
        return this.X != 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void D(int i11, int i12, RecyclerView.c0 c0Var, RecyclerView.q.c cVar) {
        int iL;
        int iP;
        if (this.C != 0) {
            i11 = i12;
        }
        if (Y() == 0 || i11 == 0) {
            return;
        }
        L2(i11, c0Var);
        int[] iArr = this.Y1;
        if (iArr == null || iArr.length < this.f8179x) {
            this.Y1 = new int[this.f8179x];
        }
        int i13 = 0;
        for (int i14 = 0; i14 < this.f8179x; i14++) {
            l lVar = this.E;
            if (lVar.f8394d == -1) {
                iL = lVar.f8396f;
                iP = this.f8181y[i14].p(iL);
            } else {
                iL = this.f8181y[i14].l(lVar.f8397g);
                iP = this.E.f8397g;
            }
            int i15 = iL - iP;
            if (i15 >= 0) {
                this.Y1[i13] = i15;
                i13++;
            }
        }
        Arrays.sort(this.Y1, 0, i13);
        for (int i16 = 0; i16 < i13 && this.E.a(c0Var); i16++) {
            cVar.a(this.E.f8393c, this.Y1[i16]);
            l lVar2 = this.E;
            lVar2.f8393c += lVar2.f8394d;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    android.view.View E2() {
        /*
            r12 = this;
            int r0 = r12.Y()
            int r1 = r0 + (-1)
            java.util.BitSet r2 = new java.util.BitSet
            int r3 = r12.f8179x
            r2.<init>(r3)
            int r3 = r12.f8179x
            r4 = 0
            r5 = 1
            r2.set(r4, r3, r5)
            int r3 = r12.C
            r6 = -1
            if (r3 != r5) goto L21
            boolean r3 = r12.G2()
            if (r3 == 0) goto L21
            r3 = r5
            goto L22
        L21:
            r3 = r6
        L22:
            boolean r7 = r12.H
            if (r7 == 0) goto L28
            r0 = r6
            goto L29
        L28:
            r1 = r4
        L29:
            if (r1 >= r0) goto L2c
            r6 = r5
        L2c:
            if (r1 == r0) goto La4
            android.view.View r7 = r12.X(r1)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r8 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.c) r8
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f r9 = r8.f8191e
            int r9 = r9.f8213e
            boolean r9 = r2.get(r9)
            if (r9 == 0) goto L52
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f r9 = r8.f8191e
            boolean r9 = r12.g2(r9)
            if (r9 == 0) goto L4b
            goto La1
        L4b:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f r9 = r8.f8191e
            int r9 = r9.f8213e
            r2.clear(r9)
        L52:
            boolean r9 = r8.f8192f
            if (r9 == 0) goto L57
            goto La2
        L57:
            int r9 = r1 + r6
            if (r9 == r0) goto La2
            android.view.View r9 = r12.X(r9)
            boolean r10 = r12.H
            if (r10 == 0) goto L75
            androidx.recyclerview.widget.q r10 = r12.A
            int r10 = r10.d(r7)
            androidx.recyclerview.widget.q r11 = r12.A
            int r11 = r11.d(r9)
            if (r10 >= r11) goto L72
            goto La1
        L72:
            if (r10 != r11) goto La2
            goto L86
        L75:
            androidx.recyclerview.widget.q r10 = r12.A
            int r10 = r10.g(r7)
            androidx.recyclerview.widget.q r11 = r12.A
            int r11 = r11.g(r9)
            if (r10 <= r11) goto L84
            goto La1
        L84:
            if (r10 != r11) goto La2
        L86:
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r9 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.c) r9
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f r8 = r8.f8191e
            int r8 = r8.f8213e
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f r9 = r9.f8191e
            int r9 = r9.f8213e
            int r8 = r8 - r9
            if (r8 >= 0) goto L99
            r8 = r5
            goto L9a
        L99:
            r8 = r4
        L9a:
            if (r3 >= 0) goto L9e
            r9 = r5
            goto L9f
        L9e:
            r9 = r4
        L9f:
            if (r8 == r9) goto La2
        La1:
            return r7
        La2:
            int r1 = r1 + r6
            goto L2c
        La4:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.E2():android.view.View");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int F(RecyclerView.c0 c0Var) {
        return h2(c0Var);
    }

    public void F2() {
        this.Q.b();
        G1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int G(RecyclerView.c0 c0Var) {
        return i2(c0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean G0() {
        return this.F;
    }

    boolean G2() {
        return n0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int H(RecyclerView.c0 c0Var) {
        return j2(c0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int I(RecyclerView.c0 c0Var) {
        return h2(c0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int J(RecyclerView.c0 c0Var) {
        return i2(c0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int J1(int i11, RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        return S2(i11, xVar, c0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int K(RecyclerView.c0 c0Var) {
        return j2(c0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void K1(int i11) {
        e eVar = this.f8177d1;
        if (eVar != null && eVar.f8199a != i11) {
            eVar.a();
        }
        this.M = i11;
        this.N = Integer.MIN_VALUE;
        G1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int L1(int i11, RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        return S2(i11, xVar, c0Var);
    }

    void L2(int i11, RecyclerView.c0 c0Var) {
        int iW2;
        int i12;
        if (i11 > 0) {
            iW2 = x2();
            i12 = 1;
        } else {
            iW2 = w2();
            i12 = -1;
        }
        this.E.f8391a = true;
        b3(iW2, c0Var);
        T2(i12);
        l lVar = this.E;
        lVar.f8393c = iW2 + lVar.f8394d;
        lVar.f8392b = Math.abs(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void O0(int i11) {
        super.O0(i11);
        for (int i12 = 0; i12 < this.f8179x; i12++) {
            this.f8181y[i12].r(i11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void P0(int i11) {
        super.P0(i11);
        for (int i12 = 0; i12 < this.f8179x; i12++) {
            this.f8181y[i12].r(i11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void P1(Rect rect, int i11, int i12) {
        int iC;
        int iC2;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.C == 1) {
            iC2 = RecyclerView.q.C(i12, rect.height() + paddingTop, p0());
            iC = RecyclerView.q.C(i11, (this.D * this.f8179x) + paddingLeft, q0());
        } else {
            iC = RecyclerView.q.C(i11, rect.width() + paddingLeft, q0());
            iC2 = RecyclerView.q.C(i12, (this.D * this.f8179x) + paddingTop, p0());
        }
        O1(iC, iC2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void Q0(RecyclerView.h hVar, RecyclerView.h hVar2) {
        this.Q.b();
        for (int i11 = 0; i11 < this.f8179x; i11++) {
            this.f8181y[i11].e();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public RecyclerView.r S() {
        return this.C == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    int S2(int i11, RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        if (Y() == 0 || i11 == 0) {
            return 0;
        }
        L2(i11, c0Var);
        int iO2 = o2(xVar, this.E, c0Var);
        if (this.E.f8392b >= iO2) {
            i11 = i11 < 0 ? -iO2 : iO2;
        }
        this.A.r(-i11);
        this.Y = this.H;
        l lVar = this.E;
        lVar.f8392b = 0;
        N2(xVar, lVar);
        return i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public RecyclerView.r T(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public RecyclerView.r U(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void U0(RecyclerView recyclerView, RecyclerView.x xVar) {
        super.U0(recyclerView, xVar);
        B1(this.Z1);
        for (int i11 = 0; i11 < this.f8179x; i11++) {
            this.f8181y[i11].e();
        }
        recyclerView.requestLayout();
    }

    public void U2(int i11) {
        if (i11 != 0 && i11 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        v(null);
        if (i11 == this.C) {
            return;
        }
        this.C = i11;
        q qVar = this.A;
        this.A = this.B;
        this.B = qVar;
        G1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public View V0(View view, int i11, RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        View viewQ;
        View viewM;
        if (Y() == 0 || (viewQ = Q(view)) == null) {
            return null;
        }
        R2();
        int iK2 = k2(i11);
        if (iK2 == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) viewQ.getLayoutParams();
        boolean z11 = cVar.f8192f;
        f fVar = cVar.f8191e;
        int iX2 = iK2 == 1 ? x2() : w2();
        b3(iX2, c0Var);
        T2(iK2);
        l lVar = this.E;
        lVar.f8393c = lVar.f8394d + iX2;
        lVar.f8392b = (int) (this.A.n() * 0.33333334f);
        l lVar2 = this.E;
        lVar2.f8398h = true;
        lVar2.f8391a = false;
        o2(xVar, lVar2, c0Var);
        this.Y = this.H;
        if (!z11 && (viewM = fVar.m(iX2, iK2)) != null && viewM != viewQ) {
            return viewM;
        }
        if (K2(iK2)) {
            for (int i12 = this.f8179x - 1; i12 >= 0; i12--) {
                View viewM2 = this.f8181y[i12].m(iX2, iK2);
                if (viewM2 != null && viewM2 != viewQ) {
                    return viewM2;
                }
            }
        } else {
            for (int i13 = 0; i13 < this.f8179x; i13++) {
                View viewM3 = this.f8181y[i13].m(iX2, iK2);
                if (viewM3 != null && viewM3 != viewQ) {
                    return viewM3;
                }
            }
        }
        boolean z12 = (this.F ^ true) == (iK2 == -1);
        if (!z11) {
            View viewR = R(z12 ? fVar.f() : fVar.g());
            if (viewR != null && viewR != viewQ) {
                return viewR;
            }
        }
        if (K2(iK2)) {
            for (int i14 = this.f8179x - 1; i14 >= 0; i14--) {
                if (i14 != fVar.f8213e) {
                    View viewR2 = R(z12 ? this.f8181y[i14].f() : this.f8181y[i14].g());
                    if (viewR2 != null && viewR2 != viewQ) {
                        return viewR2;
                    }
                }
            }
        } else {
            for (int i15 = 0; i15 < this.f8179x; i15++) {
                View viewR3 = R(z12 ? this.f8181y[i15].f() : this.f8181y[i15].g());
                if (viewR3 != null && viewR3 != viewQ) {
                    return viewR3;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void V1(RecyclerView recyclerView, RecyclerView.c0 c0Var, int i11) {
        m mVar = new m(recyclerView.getContext());
        mVar.p(i11);
        W1(mVar);
    }

    public void V2(boolean z11) {
        v(null);
        e eVar = this.f8177d1;
        if (eVar != null && eVar.f8206h != z11) {
            eVar.f8206h = z11;
        }
        this.F = z11;
        G1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void W0(AccessibilityEvent accessibilityEvent) {
        super.W0(accessibilityEvent);
        if (Y() > 0) {
            View viewR2 = r2(false);
            View viewQ2 = q2(false);
            if (viewR2 == null || viewQ2 == null) {
                return;
            }
            int iR0 = r0(viewR2);
            int iR02 = r0(viewQ2);
            if (iR0 < iR02) {
                accessibilityEvent.setFromIndex(iR0);
                accessibilityEvent.setToIndex(iR02);
            } else {
                accessibilityEvent.setFromIndex(iR02);
                accessibilityEvent.setToIndex(iR0);
            }
        }
    }

    public void W2(int i11) {
        v(null);
        if (i11 != this.f8179x) {
            F2();
            this.f8179x = i11;
            this.L = new BitSet(this.f8179x);
            this.f8181y = new f[this.f8179x];
            for (int i12 = 0; i12 < this.f8179x; i12++) {
                this.f8181y[i12] = new f(i12);
            }
            G1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean Y1() {
        return this.f8177d1 == null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void Z0(@NonNull RecyclerView.x xVar, @NonNull RecyclerView.c0 c0Var, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.Z0(xVar, c0Var, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.t0("androidx.recyclerview.widget.StaggeredGridLayoutManager");
    }

    boolean Z2(RecyclerView.c0 c0Var, b bVar) {
        int i11;
        if (!c0Var.e() && (i11 = this.M) != -1) {
            if (i11 >= 0 && i11 < c0Var.b()) {
                e eVar = this.f8177d1;
                if (eVar == null || eVar.f8199a == -1 || eVar.f8201c < 1) {
                    View viewR = R(this.M);
                    if (viewR != null) {
                        bVar.f8184a = this.H ? x2() : w2();
                        if (this.N != Integer.MIN_VALUE) {
                            if (bVar.f8186c) {
                                bVar.f8185b = (this.A.i() - this.N) - this.A.d(viewR);
                            } else {
                                bVar.f8185b = (this.A.m() + this.N) - this.A.g(viewR);
                            }
                            return true;
                        }
                        if (this.A.e(viewR) > this.A.n()) {
                            bVar.f8185b = bVar.f8186c ? this.A.i() : this.A.m();
                            return true;
                        }
                        int iG = this.A.g(viewR) - this.A.m();
                        if (iG < 0) {
                            bVar.f8185b = -iG;
                            return true;
                        }
                        int i12 = this.A.i() - this.A.d(viewR);
                        if (i12 < 0) {
                            bVar.f8185b = i12;
                            return true;
                        }
                        bVar.f8185b = Integer.MIN_VALUE;
                    } else {
                        int i13 = this.M;
                        bVar.f8184a = i13;
                        int i14 = this.N;
                        if (i14 == Integer.MIN_VALUE) {
                            bVar.f8186c = e2(i13) == 1;
                            bVar.a();
                        } else {
                            bVar.b(i14);
                        }
                        bVar.f8187d = true;
                    }
                } else {
                    bVar.f8185b = Integer.MIN_VALUE;
                    bVar.f8184a = this.M;
                }
                return true;
            }
            this.M = -1;
            this.N = Integer.MIN_VALUE;
        }
        return false;
    }

    void a3(RecyclerView.c0 c0Var, b bVar) {
        if (Z2(c0Var, bVar) || Y2(c0Var, bVar)) {
            return;
        }
        bVar.a();
        bVar.f8184a = 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.b0.b
    public PointF b(int i11) {
        int iE2 = e2(i11);
        PointF pointF = new PointF();
        if (iE2 == 0) {
            return null;
        }
        if (this.C == 0) {
            pointF.x = iE2;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = iE2;
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void b1(@NonNull RecyclerView.x xVar, @NonNull RecyclerView.c0 c0Var, @NonNull View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof c)) {
            super.a1(view, accessibilityNodeInfoCompat);
            return;
        }
        c cVar = (c) layoutParams;
        if (this.C == 0) {
            accessibilityNodeInfoCompat.w0(AccessibilityNodeInfoCompat.f.a(cVar.i(), cVar.f8192f ? this.f8179x : 1, -1, -1, false, false));
        } else {
            accessibilityNodeInfoCompat.w0(AccessibilityNodeInfoCompat.f.a(-1, -1, cVar.i(), cVar.f8192f ? this.f8179x : 1, false, false));
        }
    }

    boolean b2() {
        int iL = this.f8181y[0].l(Integer.MIN_VALUE);
        for (int i11 = 1; i11 < this.f8179x; i11++) {
            if (this.f8181y[i11].l(Integer.MIN_VALUE) != iL) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int c0(@NonNull RecyclerView.x xVar, @NonNull RecyclerView.c0 c0Var) {
        if (this.C == 1) {
            return Math.min(this.f8179x, c0Var.b());
        }
        return -1;
    }

    boolean c2() {
        int iP = this.f8181y[0].p(Integer.MIN_VALUE);
        for (int i11 = 1; i11 < this.f8179x; i11++) {
            if (this.f8181y[i11].p(Integer.MIN_VALUE) != iP) {
                return false;
            }
        }
        return true;
    }

    void c3(int i11) {
        this.D = i11 / this.f8179x;
        this.f8178s1 = View.MeasureSpec.makeMeasureSpec(i11, this.B.k());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void d1(RecyclerView recyclerView, int i11, int i12) {
        D2(i11, i12, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void e1(RecyclerView recyclerView) {
        this.Q.b();
        G1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void f1(RecyclerView recyclerView, int i11, int i12, int i13) {
        D2(i11, i12, 8);
    }

    boolean f2() {
        int iW2;
        int iX2;
        if (Y() == 0 || this.X == 0 || !B0()) {
            return false;
        }
        if (this.H) {
            iW2 = x2();
            iX2 = w2();
        } else {
            iW2 = w2();
            iX2 = x2();
        }
        if (iW2 == 0 && E2() != null) {
            this.Q.b();
            H1();
            G1();
            return true;
        }
        if (!this.W1) {
            return false;
        }
        int i11 = this.H ? -1 : 1;
        int i12 = iX2 + 1;
        d.a aVarE = this.Q.e(iW2, i12, i11, true);
        if (aVarE == null) {
            this.W1 = false;
            this.Q.d(i12);
            return false;
        }
        d.a aVarE2 = this.Q.e(iW2, aVarE.f8195a, i11 * (-1), true);
        if (aVarE2 == null) {
            this.Q.d(aVarE.f8195a);
        } else {
            this.Q.d(aVarE2.f8195a + 1);
        }
        H1();
        G1();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void g1(RecyclerView recyclerView, int i11, int i12) {
        D2(i11, i12, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void i1(RecyclerView recyclerView, int i11, int i12, Object obj) {
        D2(i11, i12, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void j1(RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        J2(xVar, c0Var, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void k1(RecyclerView.c0 c0Var) {
        super.k1(c0Var);
        this.M = -1;
        this.N = Integer.MIN_VALUE;
        this.f8177d1 = null;
        this.f8182y1.c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void o1(Parcelable parcelable) {
        if (parcelable instanceof e) {
            e eVar = (e) parcelable;
            this.f8177d1 = eVar;
            if (this.M != -1) {
                eVar.a();
                this.f8177d1.e();
            }
            G1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public Parcelable p1() {
        int iP;
        int iM;
        int[] iArr;
        if (this.f8177d1 != null) {
            return new e(this.f8177d1);
        }
        e eVar = new e();
        eVar.f8206h = this.F;
        eVar.f8207i = this.Y;
        eVar.f8208j = this.Z;
        d dVar = this.Q;
        if (dVar == null || (iArr = dVar.f8193a) == null) {
            eVar.f8203e = 0;
        } else {
            eVar.f8204f = iArr;
            eVar.f8203e = iArr.length;
            eVar.f8205g = dVar.f8194b;
        }
        if (Y() <= 0) {
            eVar.f8199a = -1;
            eVar.f8200b = -1;
            eVar.f8201c = 0;
            return eVar;
        }
        eVar.f8199a = this.Y ? x2() : w2();
        eVar.f8200b = s2();
        int i11 = this.f8179x;
        eVar.f8201c = i11;
        eVar.f8202d = new int[i11];
        for (int i12 = 0; i12 < this.f8179x; i12++) {
            if (this.Y) {
                iP = this.f8181y[i12].l(Integer.MIN_VALUE);
                if (iP != Integer.MIN_VALUE) {
                    iM = this.A.i();
                    iP -= iM;
                }
            } else {
                iP = this.f8181y[i12].p(Integer.MIN_VALUE);
                if (iP != Integer.MIN_VALUE) {
                    iM = this.A.m();
                    iP -= iM;
                }
            }
            eVar.f8202d[i12] = iP;
        }
        return eVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void q1(int i11) {
        if (i11 == 0) {
            f2();
        }
    }

    View q2(boolean z11) {
        int iM = this.A.m();
        int i11 = this.A.i();
        View view = null;
        for (int iY = Y() - 1; iY >= 0; iY--) {
            View viewX = X(iY);
            int iG = this.A.g(viewX);
            int iD = this.A.d(viewX);
            if (iD > iM && iG < i11) {
                if (iD <= i11 || !z11) {
                    return viewX;
                }
                if (view == null) {
                    view = viewX;
                }
            }
        }
        return view;
    }

    View r2(boolean z11) {
        int iM = this.A.m();
        int i11 = this.A.i();
        int iY = Y();
        View view = null;
        for (int i12 = 0; i12 < iY; i12++) {
            View viewX = X(i12);
            int iG = this.A.g(viewX);
            if (this.A.d(viewX) > iM && iG < i11) {
                if (iG >= iM || !z11) {
                    return viewX;
                }
                if (view == null) {
                    view = viewX;
                }
            }
        }
        return view;
    }

    int s2() {
        View viewQ2 = this.H ? q2(true) : r2(true);
        if (viewQ2 == null) {
            return -1;
        }
        return r0(viewQ2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int u0(@NonNull RecyclerView.x xVar, @NonNull RecyclerView.c0 c0Var) {
        if (this.C == 0) {
            return Math.min(this.f8179x, c0Var.b());
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void v(String str) {
        if (this.f8177d1 == null) {
            super.v(str);
        }
    }

    int w2() {
        if (Y() == 0) {
            return 0;
        }
        return r0(X(0));
    }

    int x2() {
        int iY = Y();
        if (iY == 0) {
            return 0;
        }
        return r0(X(iY - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean z() {
        return this.C == 0;
    }

    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int[] f8193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        List<a> f8194b;

        d() {
        }

        private int i(int i11) {
            if (this.f8194b == null) {
                return -1;
            }
            a aVarF = f(i11);
            if (aVarF != null) {
                this.f8194b.remove(aVarF);
            }
            int size = this.f8194b.size();
            int i12 = 0;
            while (true) {
                if (i12 >= size) {
                    i12 = -1;
                    break;
                }
                if (this.f8194b.get(i12).f8195a >= i11) {
                    break;
                }
                i12++;
            }
            if (i12 == -1) {
                return -1;
            }
            a aVar = this.f8194b.get(i12);
            this.f8194b.remove(i12);
            return aVar.f8195a;
        }

        private void l(int i11, int i12) {
            List<a> list = this.f8194b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f8194b.get(size);
                int i13 = aVar.f8195a;
                if (i13 >= i11) {
                    aVar.f8195a = i13 + i12;
                }
            }
        }

        private void m(int i11, int i12) {
            List<a> list = this.f8194b;
            if (list == null) {
                return;
            }
            int i13 = i11 + i12;
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f8194b.get(size);
                int i14 = aVar.f8195a;
                if (i14 >= i11) {
                    if (i14 < i13) {
                        this.f8194b.remove(size);
                    } else {
                        aVar.f8195a = i14 - i12;
                    }
                }
            }
        }

        public void a(a aVar) {
            if (this.f8194b == null) {
                this.f8194b = new ArrayList();
            }
            int size = this.f8194b.size();
            for (int i11 = 0; i11 < size; i11++) {
                a aVar2 = this.f8194b.get(i11);
                if (aVar2.f8195a == aVar.f8195a) {
                    this.f8194b.remove(i11);
                }
                if (aVar2.f8195a >= aVar.f8195a) {
                    this.f8194b.add(i11, aVar);
                    return;
                }
            }
            this.f8194b.add(aVar);
        }

        void b() {
            int[] iArr = this.f8193a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f8194b = null;
        }

        void c(int i11) {
            int[] iArr = this.f8193a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i11, 10) + 1];
                this.f8193a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i11 >= iArr.length) {
                int[] iArr3 = new int[o(i11)];
                this.f8193a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f8193a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        int d(int i11) {
            List<a> list = this.f8194b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.f8194b.get(size).f8195a >= i11) {
                        this.f8194b.remove(size);
                    }
                }
            }
            return h(i11);
        }

        public a e(int i11, int i12, int i13, boolean z11) {
            List<a> list = this.f8194b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                a aVar = this.f8194b.get(i14);
                int i15 = aVar.f8195a;
                if (i15 >= i12) {
                    return null;
                }
                if (i15 >= i11 && (i13 == 0 || aVar.f8196b == i13 || (z11 && aVar.f8198d))) {
                    return aVar;
                }
            }
            return null;
        }

        public a f(int i11) {
            List<a> list = this.f8194b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f8194b.get(size);
                if (aVar.f8195a == i11) {
                    return aVar;
                }
            }
            return null;
        }

        int g(int i11) {
            int[] iArr = this.f8193a;
            if (iArr == null || i11 >= iArr.length) {
                return -1;
            }
            return iArr[i11];
        }

        int h(int i11) {
            int[] iArr = this.f8193a;
            if (iArr == null || i11 >= iArr.length) {
                return -1;
            }
            int i12 = i(i11);
            if (i12 == -1) {
                int[] iArr2 = this.f8193a;
                Arrays.fill(iArr2, i11, iArr2.length, -1);
                return this.f8193a.length;
            }
            int iMin = Math.min(i12 + 1, this.f8193a.length);
            Arrays.fill(this.f8193a, i11, iMin, -1);
            return iMin;
        }

        void j(int i11, int i12) {
            int[] iArr = this.f8193a;
            if (iArr == null || i11 >= iArr.length) {
                return;
            }
            int i13 = i11 + i12;
            c(i13);
            int[] iArr2 = this.f8193a;
            System.arraycopy(iArr2, i11, iArr2, i13, (iArr2.length - i11) - i12);
            Arrays.fill(this.f8193a, i11, i13, -1);
            l(i11, i12);
        }

        void k(int i11, int i12) {
            int[] iArr = this.f8193a;
            if (iArr == null || i11 >= iArr.length) {
                return;
            }
            int i13 = i11 + i12;
            c(i13);
            int[] iArr2 = this.f8193a;
            System.arraycopy(iArr2, i13, iArr2, i11, (iArr2.length - i11) - i12);
            int[] iArr3 = this.f8193a;
            Arrays.fill(iArr3, iArr3.length - i12, iArr3.length, -1);
            m(i11, i12);
        }

        void n(int i11, f fVar) {
            c(i11);
            this.f8193a[i11] = fVar.f8213e;
        }

        int o(int i11) {
            int length = this.f8193a.length;
            while (length <= i11) {
                length *= 2;
            }
            return length;
        }

        static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C0108a();

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f8195a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f8196b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int[] f8197c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            boolean f8198d;

            /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a, reason: collision with other inner class name */
            class C0108a implements Parcelable.Creator<a> {
                C0108a() {
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public a[] newArray(int i11) {
                    return new a[i11];
                }
            }

            a(Parcel parcel) {
                this.f8195a = parcel.readInt();
                this.f8196b = parcel.readInt();
                this.f8198d = parcel.readInt() == 1;
                int i11 = parcel.readInt();
                if (i11 > 0) {
                    int[] iArr = new int[i11];
                    this.f8197c = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            int a(int i11) {
                int[] iArr = this.f8197c;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i11];
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f8195a + ", mGapDir=" + this.f8196b + ", mHasUnwantedGapAfter=" + this.f8198d + ", mGapPerSpan=" + Arrays.toString(this.f8197c) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i11) {
                parcel.writeInt(this.f8195a);
                parcel.writeInt(this.f8196b);
                parcel.writeInt(this.f8198d ? 1 : 0);
                int[] iArr = this.f8197c;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f8197c);
                }
            }

            a() {
            }
        }
    }
}
