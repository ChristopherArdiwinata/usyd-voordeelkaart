package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import androidx.annotation.NonNull;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    private static final Set<Integer> f7961e2 = Collections.unmodifiableSet(new HashSet(Arrays.asList(17, 66, 33, 130)));
    final SparseIntArray W1;
    final SparseIntArray X1;
    d Y1;
    final Rect Z1;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    private boolean f7962a2;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private int f7963b2;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    int f7964c2;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    boolean f7965d1;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    int f7966d2;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    int f7967s1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    int[] f7968x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    View[] f7969y1;

    private static class a {
        static boolean a(@NonNull View view) {
            return view.isAccessibilityFocused();
        }
    }

    public static final class b extends d {
        @Override // androidx.recyclerview.widget.GridLayoutManager.d
        public int e(int i11, int i12) {
            return i11 % i12;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.d
        public int f(int i11) {
            return 1;
        }
    }

    public static abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final SparseIntArray f7972a = new SparseIntArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final SparseIntArray f7973b = new SparseIntArray();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f7974c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f7975d = false;

        static int a(SparseIntArray sparseIntArray, int i11) {
            int size = sparseIntArray.size() - 1;
            int i12 = 0;
            while (i12 <= size) {
                int i13 = (i12 + size) >>> 1;
                if (sparseIntArray.keyAt(i13) < i11) {
                    i12 = i13 + 1;
                } else {
                    size = i13 - 1;
                }
            }
            int i14 = i12 - 1;
            if (i14 < 0 || i14 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i14);
        }

        int b(int i11, int i12) {
            if (!this.f7975d) {
                return d(i11, i12);
            }
            int i13 = this.f7973b.get(i11, -1);
            if (i13 != -1) {
                return i13;
            }
            int iD = d(i11, i12);
            this.f7973b.put(i11, iD);
            return iD;
        }

        int c(int i11, int i12) {
            if (!this.f7974c) {
                return e(i11, i12);
            }
            int i13 = this.f7972a.get(i11, -1);
            if (i13 != -1) {
                return i13;
            }
            int iE = e(i11, i12);
            this.f7972a.put(i11, iE);
            return iE;
        }

        public int d(int i11, int i12) {
            int i13;
            int i14;
            int iC;
            int iA;
            if (!this.f7975d || (iA = a(this.f7973b, i11)) == -1) {
                i13 = 0;
                i14 = 0;
                iC = 0;
            } else {
                i13 = this.f7973b.get(iA);
                i14 = iA + 1;
                iC = c(iA, i12) + f(iA);
                if (iC == i12) {
                    i13++;
                    iC = 0;
                }
            }
            int iF = f(i11);
            while (i14 < i11) {
                int iF2 = f(i14);
                iC += iF2;
                if (iC == i12) {
                    i13++;
                    iC = 0;
                } else if (iC > i12) {
                    i13++;
                    iC = iF2;
                }
                i14++;
            }
            return iC + iF > i12 ? i13 + 1 : i13;
        }

        public abstract int e(int i11, int i12);

        public abstract int f(int i11);

        public void g() {
            this.f7973b.clear();
        }

        public void h() {
            this.f7972a.clear();
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f7965d1 = false;
        this.f7967s1 = -1;
        this.W1 = new SparseIntArray();
        this.X1 = new SparseIntArray();
        this.Y1 = new b();
        this.Z1 = new Rect();
        this.f7963b2 = -1;
        this.f7964c2 = -1;
        this.f7966d2 = -1;
        D3(RecyclerView.q.s0(context, attributeSet, i11, i12).f8154b);
    }

    private boolean A3(int i11) {
        return (s3(i11).contains(Integer.valueOf(this.f7964c2)) && q3(i11).contains(Integer.valueOf(this.f7966d2))) ? false : true;
    }

    private void B3(View view, int i11, boolean z11) {
        int iZ;
        int iZ2;
        c cVar = (c) view.getLayoutParams();
        Rect rect = cVar.f8158b;
        int i12 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) cVar).topMargin + ((ViewGroup.MarginLayoutParams) cVar).bottomMargin;
        int i13 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) cVar).leftMargin + ((ViewGroup.MarginLayoutParams) cVar).rightMargin;
        int iU3 = u3(cVar.f7970e, cVar.f7971f);
        if (this.f7976x == 1) {
            iZ2 = RecyclerView.q.Z(iU3, i11, i13, ((ViewGroup.MarginLayoutParams) cVar).width, false);
            iZ = RecyclerView.q.Z(this.A.n(), m0(), i12, ((ViewGroup.MarginLayoutParams) cVar).height, true);
        } else {
            int iZ3 = RecyclerView.q.Z(iU3, i11, i12, ((ViewGroup.MarginLayoutParams) cVar).height, false);
            int iZ4 = RecyclerView.q.Z(this.A.n(), z0(), i13, ((ViewGroup.MarginLayoutParams) cVar).width, true);
            iZ = iZ3;
            iZ2 = iZ4;
        }
        C3(view, iZ2, iZ, z11);
    }

    private void C3(View view, int i11, int i12, boolean z11) {
        RecyclerView.r rVar = (RecyclerView.r) view.getLayoutParams();
        if (z11 ? U1(view, i11, i12, rVar) : S1(view, i11, i12, rVar)) {
            view.measure(i11, i12);
        }
    }

    private void E3() {
        int iL0;
        int paddingTop;
        if (z2() == 1) {
            iL0 = y0() - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            iL0 = l0() - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        b3(iL0 - paddingTop);
    }

    private void Z2(RecyclerView.x xVar, RecyclerView.c0 c0Var, int i11, boolean z11) {
        int i12;
        int i13;
        int i14;
        int i15 = 0;
        if (z11) {
            i14 = 1;
            i13 = i11;
            i12 = 0;
        } else {
            i12 = i11 - 1;
            i13 = -1;
            i14 = -1;
        }
        while (i12 != i13) {
            View view = this.f7969y1[i12];
            c cVar = (c) view.getLayoutParams();
            int iY3 = y3(xVar, c0Var, r0(view));
            cVar.f7971f = iY3;
            cVar.f7970e = i15;
            i15 += iY3;
            i12 += i14;
        }
    }

    private void a3() {
        int iY = Y();
        for (int i11 = 0; i11 < iY; i11++) {
            c cVar = (c) X(i11).getLayoutParams();
            int iA = cVar.a();
            this.W1.put(iA, cVar.k());
            this.X1.put(iA, cVar.i());
        }
    }

    private void b3(int i11) {
        this.f7968x1 = c3(this.f7968x1, this.f7967s1, i11);
    }

    static int[] c3(int[] iArr, int i11, int i12) {
        int i13;
        if (iArr == null || iArr.length != i11 + 1 || iArr[iArr.length - 1] != i12) {
            iArr = new int[i11 + 1];
        }
        int i14 = 0;
        iArr[0] = 0;
        int i15 = i12 / i11;
        int i16 = i12 % i11;
        int i17 = 0;
        for (int i18 = 1; i18 <= i11; i18++) {
            i14 += i16;
            if (i14 <= 0 || i11 - i14 >= i16) {
                i13 = i15;
            } else {
                i13 = i15 + 1;
                i14 -= i11;
            }
            i17 += i13;
            iArr[i18] = i17;
        }
        return iArr;
    }

    private void d3() {
        this.W1.clear();
        this.X1.clear();
    }

    private int e3(RecyclerView.c0 c0Var) {
        if (Y() != 0 && c0Var.b() != 0) {
            g2();
            boolean zB2 = B2();
            View viewL2 = l2(!zB2, true);
            View viewK2 = k2(!zB2, true);
            if (viewL2 != null && viewK2 != null) {
                int iB = this.Y1.b(r0(viewL2), this.f7967s1);
                int iB2 = this.Y1.b(r0(viewK2), this.f7967s1);
                int iMax = this.D ? Math.max(0, ((this.Y1.b(c0Var.b() - 1, this.f7967s1) + 1) - Math.max(iB, iB2)) - 1) : Math.max(0, Math.min(iB, iB2));
                if (zB2) {
                    return Math.round((iMax * (Math.abs(this.A.d(viewK2) - this.A.g(viewL2)) / ((this.Y1.b(r0(viewK2), this.f7967s1) - this.Y1.b(r0(viewL2), this.f7967s1)) + 1))) + (this.A.m() - this.A.g(viewL2)));
                }
                return iMax;
            }
        }
        return 0;
    }

    private int f3(RecyclerView.c0 c0Var) {
        if (Y() != 0 && c0Var.b() != 0) {
            g2();
            View viewL2 = l2(!B2(), true);
            View viewK2 = k2(!B2(), true);
            if (viewL2 != null && viewK2 != null) {
                if (!B2()) {
                    return this.Y1.b(c0Var.b() - 1, this.f7967s1) + 1;
                }
                int iD = this.A.d(viewK2) - this.A.g(viewL2);
                int iB = this.Y1.b(r0(viewL2), this.f7967s1);
                return (int) ((iD / ((this.Y1.b(r0(viewK2), this.f7967s1) - iB) + 1)) * (this.Y1.b(c0Var.b() - 1, this.f7967s1) + 1));
            }
        }
        return 0;
    }

    private void g3(RecyclerView.x xVar, RecyclerView.c0 c0Var, LinearLayoutManager.a aVar, int i11) {
        boolean z11 = i11 == 1;
        int iX3 = x3(xVar, c0Var, aVar.f7979b);
        if (z11) {
            while (iX3 > 0) {
                int i12 = aVar.f7979b;
                if (i12 <= 0) {
                    return;
                }
                int i13 = i12 - 1;
                aVar.f7979b = i13;
                iX3 = x3(xVar, c0Var, i13);
            }
            return;
        }
        int iB = c0Var.b() - 1;
        int i14 = aVar.f7979b;
        while (i14 < iB) {
            int i15 = i14 + 1;
            int iX32 = x3(xVar, c0Var, i15);
            if (iX32 <= iX3) {
                break;
            }
            i14 = i15;
            iX3 = iX32;
        }
        aVar.f7979b = i14;
    }

    private void h3() {
        View[] viewArr = this.f7969y1;
        if (viewArr == null || viewArr.length != this.f7967s1) {
            this.f7969y1 = new View[this.f7967s1];
        }
    }

    private View i3() {
        for (int i11 = 0; i11 < Y(); i11++) {
            View viewX = X(i11);
            Objects.requireNonNull(viewX);
            if (a.a(viewX)) {
                return X(i11);
            }
        }
        return null;
    }

    private int l3(int i11, int i12, int i13) {
        for (int i14 = i13 - 1; i14 >= 0; i14--) {
            int iR3 = r3(i14);
            int iP3 = p3(i14);
            if (iR3 < 0 || iP3 < 0) {
                break;
            }
            if (this.f7976x == 1) {
                if (iR3 < i11 && q3(i14).contains(Integer.valueOf(i12))) {
                    this.f7964c2 = iR3;
                    return i14;
                }
            } else if (iR3 < i11 && iP3 == i12) {
                this.f7964c2 = ((Integer) Collections.max(s3(i14))).intValue();
                return i14;
            }
        }
        return -1;
    }

    private int m3(int i11, int i12, int i13) {
        for (int i14 = i13 + 1; i14 < a(); i14++) {
            int iR3 = r3(i14);
            int iP3 = p3(i14);
            if (iR3 < 0 || iP3 < 0) {
                break;
            }
            if (this.f7976x == 1) {
                if (iR3 > i11 && (iP3 == i12 || q3(i14).contains(Integer.valueOf(i12)))) {
                    this.f7964c2 = iR3;
                    return i14;
                }
            } else if (iR3 > i11 && iP3 == i12) {
                this.f7964c2 = r3(i14);
                return i14;
            }
        }
        return -1;
    }

    private int n3(int i11, int i12, int i13) {
        for (int i14 = i13 - 1; i14 >= 0; i14--) {
            int iR3 = r3(i14);
            int iP3 = p3(i14);
            if (iR3 < 0 || iP3 < 0) {
                break;
            }
            if (this.f7976x == 1) {
                if ((iR3 == i11 && iP3 < i12) || iR3 < i11) {
                    this.f7964c2 = iR3;
                    this.f7966d2 = iP3;
                    return i14;
                }
            } else if (s3(i14).contains(Integer.valueOf(i11)) && iP3 < i12) {
                this.f7966d2 = iP3;
                return i14;
            }
        }
        return -1;
    }

    private int o3(int i11, int i12, int i13) {
        for (int i14 = i13 + 1; i14 < a(); i14++) {
            int iR3 = r3(i14);
            int iP3 = p3(i14);
            if (iR3 < 0 || iP3 < 0) {
                break;
            }
            if (this.f7976x == 1) {
                if ((iR3 == i11 && iP3 > i12) || iR3 > i11) {
                    this.f7964c2 = iR3;
                    this.f7966d2 = iP3;
                    return i14;
                }
            } else if (iP3 > i12 && s3(i14).contains(Integer.valueOf(i11))) {
                this.f7966d2 = iP3;
                return i14;
            }
        }
        return -1;
    }

    private int p3(int i11) {
        if (this.f7976x == 0) {
            RecyclerView recyclerView = this.f8134b;
            return w3(recyclerView.f8007c, recyclerView.f8042t2, i11);
        }
        RecyclerView recyclerView2 = this.f8134b;
        return x3(recyclerView2.f8007c, recyclerView2.f8042t2, i11);
    }

    private Set<Integer> q3(int i11) {
        return t3(p3(i11), i11);
    }

    private int r3(int i11) {
        if (this.f7976x == 1) {
            RecyclerView recyclerView = this.f8134b;
            return w3(recyclerView.f8007c, recyclerView.f8042t2, i11);
        }
        RecyclerView recyclerView2 = this.f8134b;
        return x3(recyclerView2.f8007c, recyclerView2.f8042t2, i11);
    }

    private Set<Integer> s3(int i11) {
        return t3(r3(i11), i11);
    }

    private Set<Integer> t3(int i11, int i12) {
        HashSet hashSet = new HashSet();
        RecyclerView recyclerView = this.f8134b;
        int iY3 = y3(recyclerView.f8007c, recyclerView.f8042t2, i12);
        for (int i13 = i11; i13 < i11 + iY3; i13++) {
            hashSet.add(Integer.valueOf(i13));
        }
        return hashSet;
    }

    private int w3(RecyclerView.x xVar, RecyclerView.c0 c0Var, int i11) {
        if (!c0Var.e()) {
            return this.Y1.b(i11, this.f7967s1);
        }
        int iF = xVar.f(i11);
        if (iF != -1) {
            return this.Y1.b(iF, this.f7967s1);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i11);
        return 0;
    }

    private int x3(RecyclerView.x xVar, RecyclerView.c0 c0Var, int i11) {
        if (!c0Var.e()) {
            return this.Y1.c(i11, this.f7967s1);
        }
        int i12 = this.X1.get(i11, -1);
        if (i12 != -1) {
            return i12;
        }
        int iF = xVar.f(i11);
        if (iF != -1) {
            return this.Y1.c(iF, this.f7967s1);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i11);
        return 0;
    }

    private int y3(RecyclerView.x xVar, RecyclerView.c0 c0Var, int i11) {
        if (!c0Var.e()) {
            return this.Y1.f(i11);
        }
        int i12 = this.W1.get(i11, -1);
        if (i12 != -1) {
            return i12;
        }
        int iF = xVar.f(i11);
        if (iF != -1) {
            return this.Y1.f(iF);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i11);
        return 1;
    }

    private void z3(float f11, int i11) {
        b3(Math.max(Math.round(f11 * this.f7967s1), i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean B(RecyclerView.r rVar) {
        return rVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void C2(RecyclerView.x xVar, RecyclerView.c0 c0Var, LinearLayoutManager.c cVar, LinearLayoutManager.b bVar) {
        int i11;
        int i12;
        int paddingLeft;
        int paddingTop;
        int iF;
        int iF2;
        int i13;
        int iZ;
        int iZ2;
        View viewD;
        int iL = this.A.l();
        boolean z11 = iL != 1073741824;
        int i14 = Y() > 0 ? this.f7968x1[this.f7967s1] : 0;
        if (z11) {
            E3();
        }
        boolean z12 = cVar.f7991e == 1;
        int iX3 = this.f7967s1;
        if (!z12) {
            iX3 = x3(xVar, c0Var, cVar.f7990d) + y3(xVar, c0Var, cVar.f7990d);
        }
        int i15 = 0;
        while (i15 < this.f7967s1 && cVar.c(c0Var) && iX3 > 0) {
            int i16 = cVar.f7990d;
            int iY3 = y3(xVar, c0Var, i16);
            if (iY3 > this.f7967s1) {
                throw new IllegalArgumentException("Item at position " + i16 + " requires " + iY3 + " spans but GridLayoutManager has only " + this.f7967s1 + " spans.");
            }
            iX3 -= iY3;
            if (iX3 < 0 || (viewD = cVar.d(xVar)) == null) {
                break;
            }
            this.f7969y1[i15] = viewD;
            i15++;
        }
        if (i15 == 0) {
            bVar.f7984b = true;
            return;
        }
        Z2(xVar, c0Var, i15, z12);
        float f11 = 0.0f;
        int i17 = 0;
        for (int i18 = 0; i18 < i15; i18++) {
            View view = this.f7969y1[i18];
            if (cVar.f7998l == null) {
                if (z12) {
                    s(view);
                } else {
                    t(view, 0);
                }
            } else if (z12) {
                q(view);
            } else {
                r(view, 0);
            }
            y(view, this.Z1);
            B3(view, iL, false);
            int iE = this.A.e(view);
            if (iE > i17) {
                i17 = iE;
            }
            float f12 = (this.A.f(view) * 1.0f) / ((c) view.getLayoutParams()).f7971f;
            if (f12 > f11) {
                f11 = f12;
            }
        }
        if (z11) {
            z3(f11, i14);
            i17 = 0;
            for (int i19 = 0; i19 < i15; i19++) {
                View view2 = this.f7969y1[i19];
                B3(view2, WXVideoFileObject.FILE_SIZE_LIMIT, true);
                int iE2 = this.A.e(view2);
                if (iE2 > i17) {
                    i17 = iE2;
                }
            }
        }
        for (int i21 = 0; i21 < i15; i21++) {
            View view3 = this.f7969y1[i21];
            if (this.A.e(view3) != i17) {
                c cVar2 = (c) view3.getLayoutParams();
                Rect rect = cVar2.f8158b;
                int i22 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) cVar2).topMargin + ((ViewGroup.MarginLayoutParams) cVar2).bottomMargin;
                int i23 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) cVar2).leftMargin + ((ViewGroup.MarginLayoutParams) cVar2).rightMargin;
                int iU3 = u3(cVar2.f7970e, cVar2.f7971f);
                if (this.f7976x == 1) {
                    iZ2 = RecyclerView.q.Z(iU3, WXVideoFileObject.FILE_SIZE_LIMIT, i23, ((ViewGroup.MarginLayoutParams) cVar2).width, false);
                    iZ = View.MeasureSpec.makeMeasureSpec(i17 - i22, WXVideoFileObject.FILE_SIZE_LIMIT);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i17 - i23, WXVideoFileObject.FILE_SIZE_LIMIT);
                    iZ = RecyclerView.q.Z(iU3, WXVideoFileObject.FILE_SIZE_LIMIT, i22, ((ViewGroup.MarginLayoutParams) cVar2).height, false);
                    iZ2 = iMakeMeasureSpec;
                }
                C3(view3, iZ2, iZ, true);
            }
        }
        bVar.f7983a = i17;
        if (this.f7976x == 1) {
            if (cVar.f7992f == -1) {
                iF2 = cVar.f7988b;
                i13 = iF2 - i17;
            } else {
                i13 = cVar.f7988b;
                iF2 = i13 + i17;
            }
            paddingTop = i13;
            iF = 0;
            paddingLeft = 0;
        } else {
            if (cVar.f7992f == -1) {
                i12 = cVar.f7988b;
                i11 = i12 - i17;
            } else {
                i11 = cVar.f7988b;
                i12 = i11 + i17;
            }
            paddingLeft = i11;
            paddingTop = 0;
            iF = i12;
            iF2 = 0;
        }
        for (int i24 = 0; i24 < i15; i24++) {
            View view4 = this.f7969y1[i24];
            c cVar3 = (c) view4.getLayoutParams();
            if (this.f7976x != 1) {
                paddingTop = this.f7968x1[cVar3.f7970e] + getPaddingTop();
                iF2 = this.A.f(view4) + paddingTop;
            } else if (A2()) {
                iF = getPaddingLeft() + this.f7968x1[this.f7967s1 - cVar3.f7970e];
                paddingLeft = iF - this.A.f(view4);
            } else {
                paddingLeft = this.f7968x1[cVar3.f7970e] + getPaddingLeft();
                iF = this.A.f(view4) + paddingLeft;
            }
            int i25 = iF2;
            int i26 = paddingTop;
            int i27 = iF;
            int i28 = paddingLeft;
            L0(view4, i28, i26, i27, i25);
            iF2 = i25;
            paddingLeft = i28;
            iF = i27;
            paddingTop = i26;
            if (cVar3.f() || cVar3.e()) {
                bVar.f7985c = true;
            }
            bVar.f7986d = view4.hasFocusable() | bVar.f7986d;
        }
        Arrays.fill(this.f7969y1, (Object) null);
    }

    public void D3(int i11) {
        if (i11 == this.f7967s1) {
            return;
        }
        this.f7965d1 = true;
        if (i11 >= 1) {
            this.f7967s1 = i11;
            this.Y1.h();
            G1();
        } else {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i11);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void E2(RecyclerView.x xVar, RecyclerView.c0 c0Var, LinearLayoutManager.a aVar, int i11) {
        super.E2(xVar, c0Var, aVar, i11);
        E3();
        if (c0Var.b() > 0 && !c0Var.e()) {
            g3(xVar, c0Var, aVar, i11);
        }
        h3();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.q
    public int G(RecyclerView.c0 c0Var) {
        return this.f7962a2 ? e3(c0Var) : super.G(c0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.q
    public int H(RecyclerView.c0 c0Var) {
        return this.f7962a2 ? f3(c0Var) : super.H(c0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.q
    public int J(RecyclerView.c0 c0Var) {
        return this.f7962a2 ? e3(c0Var) : super.J(c0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.q
    public int J1(int i11, RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        E3();
        h3();
        return super.J1(i11, xVar, c0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.q
    public int K(RecyclerView.c0 c0Var) {
        return this.f7962a2 ? f3(c0Var) : super.K(c0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.q
    public int L1(int i11, RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        E3();
        h3();
        return super.L1(i11, xVar, c0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void P1(Rect rect, int i11, int i12) {
        int iC;
        int iC2;
        if (this.f7968x1 == null) {
            super.P1(rect, i11, i12);
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.f7976x == 1) {
            iC2 = RecyclerView.q.C(i12, rect.height() + paddingTop, p0());
            int[] iArr = this.f7968x1;
            iC = RecyclerView.q.C(i11, iArr[iArr.length - 1] + paddingLeft, q0());
        } else {
            iC = RecyclerView.q.C(i11, rect.width() + paddingLeft, q0());
            int[] iArr2 = this.f7968x1;
            iC2 = RecyclerView.q.C(i12, iArr2[iArr2.length - 1] + paddingTop, p0());
        }
        O1(iC, iC2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void Q2(boolean z11) {
        if (z11) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.Q2(false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.q
    public RecyclerView.r S() {
        return this.f7976x == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public RecyclerView.r T(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public RecyclerView.r U(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d3, code lost:
    
        if (r13 == (r2 > r15)) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0111  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View V0(android.view.View r24, int r25, androidx.recyclerview.widget.RecyclerView.x r26, androidx.recyclerview.widget.RecyclerView.c0 r27) {
        /*
            Method dump skipped, instruction units count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.V0(android.view.View, int, androidx.recyclerview.widget.RecyclerView$x, androidx.recyclerview.widget.RecyclerView$c0):android.view.View");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.q
    public boolean Y1() {
        return this.N == null && !this.f7965d1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.q
    public void Z0(@NonNull RecyclerView.x xVar, @NonNull RecyclerView.c0 c0Var, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.Z0(xVar, c0Var, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.t0(GridView.class.getName());
        RecyclerView.h hVar = this.f8134b.f8028m;
        if (hVar == null || hVar.e() <= 1) {
            return;
        }
        accessibilityNodeInfoCompat.b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.V);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void a2(RecyclerView.c0 c0Var, LinearLayoutManager.c cVar, RecyclerView.q.c cVar2) {
        int iF = this.f7967s1;
        for (int i11 = 0; i11 < this.f7967s1 && cVar.c(c0Var) && iF > 0; i11++) {
            int i12 = cVar.f7990d;
            cVar2.a(i12, Math.max(0, cVar.f7993g));
            iF -= this.Y1.f(i12);
            cVar.f7990d += cVar.f7991e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void b1(RecyclerView.x xVar, RecyclerView.c0 c0Var, View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof c)) {
            super.a1(view, accessibilityNodeInfoCompat);
            return;
        }
        c cVar = (c) layoutParams;
        int iW3 = w3(xVar, c0Var, cVar.a());
        if (this.f7976x == 0) {
            accessibilityNodeInfoCompat.w0(AccessibilityNodeInfoCompat.f.a(cVar.i(), cVar.k(), iW3, 1, false, false));
        } else {
            accessibilityNodeInfoCompat.w0(AccessibilityNodeInfoCompat.f.a(iW3, 1, cVar.i(), cVar.k(), false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int c0(RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        if (this.f7976x == 1) {
            return Math.min(this.f7967s1, a());
        }
        if (c0Var.b() < 1) {
            return 0;
        }
        return w3(xVar, c0Var, c0Var.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void d1(RecyclerView recyclerView, int i11, int i12) {
        this.Y1.h();
        this.Y1.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void e1(RecyclerView recyclerView) {
        this.Y1.h();
        this.Y1.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void f1(RecyclerView recyclerView, int i11, int i12, int i13) {
        this.Y1.h();
        this.Y1.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void g1(RecyclerView recyclerView, int i11, int i12) {
        this.Y1.h();
        this.Y1.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void i1(RecyclerView recyclerView, int i11, int i12, Object obj) {
        this.Y1.h();
        this.Y1.g();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.q
    public void j1(RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        if (c0Var.e()) {
            a3();
        }
        super.j1(xVar, c0Var);
        d3();
    }

    int j3(int i11) {
        if (i11 < 0 || this.f7976x == 1) {
            return -1;
        }
        TreeMap treeMap = new TreeMap();
        for (int i12 = 0; i12 < a(); i12++) {
            for (Integer num : s3(i12)) {
                if (num.intValue() < 0) {
                    return -1;
                }
                if (!treeMap.containsKey(num)) {
                    treeMap.put(num, Integer.valueOf(i12));
                }
            }
        }
        for (Integer num2 : treeMap.keySet()) {
            int iIntValue = num2.intValue();
            if (iIntValue > i11) {
                int iIntValue2 = ((Integer) treeMap.get(num2)).intValue();
                this.f7964c2 = iIntValue;
                this.f7966d2 = 0;
                return iIntValue2;
            }
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.q
    public void k1(RecyclerView.c0 c0Var) {
        View viewR;
        super.k1(c0Var);
        this.f7965d1 = false;
        int i11 = this.f7963b2;
        if (i11 == -1 || (viewR = R(i11)) == null) {
            return;
        }
        viewR.sendAccessibilityEvent(67108864);
        this.f7963b2 = -1;
    }

    int k3(int i11) {
        if (i11 < 0 || this.f7976x == 1) {
            return -1;
        }
        TreeMap treeMap = new TreeMap(Collections.reverseOrder());
        for (int i12 = 0; i12 < a(); i12++) {
            for (Integer num : s3(i12)) {
                if (num.intValue() < 0) {
                    return -1;
                }
                treeMap.put(num, Integer.valueOf(i12));
            }
        }
        for (Integer num2 : treeMap.keySet()) {
            int iIntValue = num2.intValue();
            if (iIntValue < i11) {
                int iIntValue2 = ((Integer) treeMap.get(num2)).intValue();
                this.f7964c2 = iIntValue;
                this.f7966d2 = p3(iIntValue2);
                return iIntValue2;
            }
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.q
    boolean s1(int i11, Bundle bundle) {
        RecyclerView.g0 g0VarL0;
        int iN3;
        if (i11 != AccessibilityNodeInfoCompat.AccessibilityActionCompat.V.b() || i11 == -1) {
            if (i11 != 16908343 || bundle == null) {
                return super.s1(i11, bundle);
            }
            int i12 = bundle.getInt("android.view.accessibility.action.ARGUMENT_ROW_INT", -1);
            int i13 = bundle.getInt("android.view.accessibility.action.ARGUMENT_COLUMN_INT", -1);
            if (i12 != -1 && i13 != -1) {
                int iE = this.f8134b.f8028m.e();
                int i14 = 0;
                while (true) {
                    if (i14 >= iE) {
                        i14 = -1;
                        break;
                    }
                    RecyclerView recyclerView = this.f8134b;
                    int iX3 = x3(recyclerView.f8007c, recyclerView.f8042t2, i14);
                    RecyclerView recyclerView2 = this.f8134b;
                    int iW3 = w3(recyclerView2.f8007c, recyclerView2.f8042t2, i14);
                    if (this.f7976x != 1) {
                        if (iX3 == i12 && iW3 == i13) {
                            break;
                        }
                        i14++;
                    } else {
                        if (iX3 == i13 && iW3 == i12) {
                            break;
                        }
                        i14++;
                    }
                }
                if (i14 > -1) {
                    M2(i14, 0);
                    return true;
                }
            }
            return false;
        }
        View viewI3 = i3();
        if (viewI3 == null || bundle == null) {
            return false;
        }
        int i15 = bundle.getInt("android.view.accessibility.action.ARGUMENT_DIRECTION_INT", -1);
        if (!f7961e2.contains(Integer.valueOf(i15)) || (g0VarL0 = this.f8134b.l0(viewI3)) == null) {
            return false;
        }
        int iJ = g0VarL0.j();
        int iR3 = r3(iJ);
        int iP3 = p3(iJ);
        if (iR3 >= 0 && iP3 >= 0) {
            if (A3(iJ)) {
                this.f7964c2 = iR3;
                this.f7966d2 = iP3;
            }
            int i16 = this.f7964c2;
            if (i16 == -1) {
                i16 = iR3;
            }
            int i17 = this.f7966d2;
            if (i17 != -1) {
                iP3 = i17;
            }
            if (i15 == 17) {
                iN3 = n3(i16, iP3, iJ);
            } else if (i15 == 33) {
                iN3 = l3(i16, iP3, iJ);
            } else if (i15 == 66) {
                iN3 = o3(i16, iP3, iJ);
            } else {
                if (i15 != 130) {
                    return false;
                }
                iN3 = m3(i16, iP3, iJ);
            }
            if (iN3 == -1 && this.f7976x == 0) {
                if (i15 == 17) {
                    iN3 = k3(iR3);
                } else if (i15 == 66) {
                    iN3 = j3(iR3);
                }
            }
            if (iN3 != -1) {
                K1(iN3);
                this.f7963b2 = iN3;
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    View t2(RecyclerView.x xVar, RecyclerView.c0 c0Var, boolean z11, boolean z12) {
        int i11;
        int iY;
        int iY2 = Y();
        int i12 = 1;
        if (z12) {
            iY = Y() - 1;
            i11 = -1;
            i12 = -1;
        } else {
            i11 = iY2;
            iY = 0;
        }
        int iB = c0Var.b();
        g2();
        int iM = this.A.m();
        int i13 = this.A.i();
        View view = null;
        View view2 = null;
        while (iY != i11) {
            View viewX = X(iY);
            int iR0 = r0(viewX);
            if (iR0 >= 0 && iR0 < iB && x3(xVar, c0Var, iR0) == 0) {
                if (((RecyclerView.r) viewX.getLayoutParams()).f()) {
                    if (view2 == null) {
                        view2 = viewX;
                    }
                } else {
                    if (this.A.g(viewX) < i13 && this.A.d(viewX) >= iM) {
                        return viewX;
                    }
                    if (view == null) {
                        view = viewX;
                    }
                }
            }
            iY += i12;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int u0(RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        if (this.f7976x == 0) {
            return Math.min(this.f7967s1, a());
        }
        if (c0Var.b() < 1) {
            return 0;
        }
        return w3(xVar, c0Var, c0Var.b() - 1) + 1;
    }

    int u3(int i11, int i12) {
        if (this.f7976x != 1 || !A2()) {
            int[] iArr = this.f7968x1;
            return iArr[i12 + i11] - iArr[i11];
        }
        int[] iArr2 = this.f7968x1;
        int i13 = this.f7967s1;
        return iArr2[i13 - i11] - iArr2[(i13 - i11) - i12];
    }

    public int v3() {
        return this.f7967s1;
    }

    public static class c extends RecyclerView.r {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f7970e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f7971f;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f7970e = -1;
            this.f7971f = 0;
        }

        public int i() {
            return this.f7970e;
        }

        public int k() {
            return this.f7971f;
        }

        public c(int i11, int i12) {
            super(i11, i12);
            this.f7970e = -1;
            this.f7971f = 0;
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f7970e = -1;
            this.f7971f = 0;
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f7970e = -1;
            this.f7971f = 0;
        }
    }

    public GridLayoutManager(Context context, int i11, int i12, boolean z11) {
        super(context, i12, z11);
        this.f7965d1 = false;
        this.f7967s1 = -1;
        this.W1 = new SparseIntArray();
        this.X1 = new SparseIntArray();
        this.Y1 = new b();
        this.Z1 = new Rect();
        this.f7963b2 = -1;
        this.f7964c2 = -1;
        this.f7966d2 = -1;
        D3(i11);
    }
}
