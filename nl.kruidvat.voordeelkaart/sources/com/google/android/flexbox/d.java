package com.google.android.flexbox;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.core.view.p;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: FlexboxHelper.java */
/* JADX INFO: loaded from: classes4.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.flexbox.a f14962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean[] f14963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int[] f14964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long[] f14965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long[] f14966e;

    /* JADX INFO: compiled from: FlexboxHelper.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        List<com.google.android.flexbox.c> f14967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f14968b;

        b() {
        }

        void a() {
            this.f14967a = null;
            this.f14968b = 0;
        }
    }

    /* JADX INFO: compiled from: FlexboxHelper.java */
    private static class c implements Comparable<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f14969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f14970b;

        private c() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(@NonNull c cVar) {
            int i11 = this.f14970b;
            int i12 = cVar.f14970b;
            return i11 != i12 ? i11 - i12 : this.f14969a - cVar.f14969a;
        }

        @NonNull
        public String toString() {
            return "Order{order=" + this.f14970b + ", index=" + this.f14969a + '}';
        }
    }

    d(com.google.android.flexbox.a aVar) {
        this.f14962a = aVar;
    }

    private int A(int i11, com.google.android.flexbox.b bVar, int i12) {
        com.google.android.flexbox.a aVar = this.f14962a;
        int iD = aVar.d(i11, aVar.getPaddingLeft() + this.f14962a.getPaddingRight() + bVar.O() + bVar.V() + i12, bVar.c());
        int size = View.MeasureSpec.getSize(iD);
        return size > bVar.B() ? View.MeasureSpec.makeMeasureSpec(bVar.B(), View.MeasureSpec.getMode(iD)) : size < bVar.m() ? View.MeasureSpec.makeMeasureSpec(bVar.m(), View.MeasureSpec.getMode(iD)) : iD;
    }

    private int B(com.google.android.flexbox.b bVar, boolean z11) {
        return z11 ? bVar.N() : bVar.V();
    }

    private int C(com.google.android.flexbox.b bVar, boolean z11) {
        return z11 ? bVar.V() : bVar.N();
    }

    private int D(com.google.android.flexbox.b bVar, boolean z11) {
        return z11 ? bVar.n() : bVar.O();
    }

    private int E(com.google.android.flexbox.b bVar, boolean z11) {
        return z11 ? bVar.O() : bVar.n();
    }

    private int F(com.google.android.flexbox.b bVar, boolean z11) {
        return z11 ? bVar.b() : bVar.c();
    }

    private int G(com.google.android.flexbox.b bVar, boolean z11) {
        return z11 ? bVar.c() : bVar.b();
    }

    private int H(boolean z11) {
        return z11 ? this.f14962a.getPaddingBottom() : this.f14962a.getPaddingEnd();
    }

    private int I(boolean z11) {
        return z11 ? this.f14962a.getPaddingEnd() : this.f14962a.getPaddingBottom();
    }

    private int J(boolean z11) {
        return z11 ? this.f14962a.getPaddingTop() : this.f14962a.getPaddingStart();
    }

    private int K(boolean z11) {
        return z11 ? this.f14962a.getPaddingStart() : this.f14962a.getPaddingTop();
    }

    private int L(View view, boolean z11) {
        return z11 ? view.getMeasuredHeight() : view.getMeasuredWidth();
    }

    private int M(View view, boolean z11) {
        return z11 ? view.getMeasuredWidth() : view.getMeasuredHeight();
    }

    private boolean N(int i11, int i12, com.google.android.flexbox.c cVar) {
        return i11 == i12 - 1 && cVar.c() != 0;
    }

    private boolean P(View view, int i11, int i12, int i13, int i14, com.google.android.flexbox.b bVar, int i15, int i16, int i17) {
        if (this.f14962a.getFlexWrap() == 0) {
            return false;
        }
        if (bVar.x()) {
            return true;
        }
        if (i11 == 0) {
            return false;
        }
        int maxLine = this.f14962a.getMaxLine();
        if (maxLine != -1 && maxLine <= i17 + 1) {
            return false;
        }
        int iO = this.f14962a.o(view, i15, i16);
        if (iO > 0) {
            i14 += iO;
        }
        return i12 < i13 + i14;
    }

    private void T(int i11, int i12, com.google.android.flexbox.c cVar, int i13, int i14, boolean z11) {
        float f11;
        float f12;
        int iMax;
        int iM;
        int i15 = cVar.f14948e;
        float f13 = cVar.f14954k;
        float f14 = 0.0f;
        if (f13 <= 0.0f || i13 > i15) {
            return;
        }
        float f15 = (i15 - i13) / f13;
        cVar.f14948e = i14 + cVar.f14949f;
        if (!z11) {
            cVar.f14950g = Integer.MIN_VALUE;
        }
        int i16 = 0;
        boolean z12 = false;
        int i17 = 0;
        float f16 = 0.0f;
        while (i16 < cVar.f14951h) {
            int i18 = cVar.f14958o + i16;
            View viewM = this.f14962a.m(i18);
            if (viewM == null || viewM.getVisibility() == 8) {
                f11 = f14;
                f12 = f15;
            } else {
                com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) viewM.getLayoutParams();
                int flexDirection = this.f14962a.getFlexDirection();
                f11 = f14;
                if (flexDirection == 0 || flexDirection == 1) {
                    int measuredWidth = viewM.getMeasuredWidth();
                    long[] jArr = this.f14966e;
                    if (jArr != null) {
                        measuredWidth = y(jArr[i18]);
                    }
                    int measuredHeight = viewM.getMeasuredHeight();
                    long[] jArr2 = this.f14966e;
                    f12 = f15;
                    if (jArr2 != null) {
                        measuredHeight = x(jArr2[i18]);
                    }
                    if (!this.f14963b[i18] && bVar.l() > f11) {
                        float fL = measuredWidth - (f12 * bVar.l());
                        if (i16 == cVar.f14951h - 1) {
                            fL += f16;
                            f16 = f11;
                        }
                        int iRound = Math.round(fL);
                        if (iRound < bVar.m()) {
                            iM = bVar.m();
                            this.f14963b[i18] = true;
                            cVar.f14954k -= bVar.l();
                            z12 = true;
                        } else {
                            f16 += fL - iRound;
                            double d11 = f16;
                            if (d11 > 1.0d) {
                                iM = iRound + 1;
                                f16 -= 1.0f;
                            } else if (d11 < -1.0d) {
                                iM = iRound - 1;
                                f16 += 1.0f;
                            } else {
                                iM = iRound;
                            }
                        }
                        int iZ = z(i12, bVar, cVar.f14956m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iM, WXVideoFileObject.FILE_SIZE_LIMIT);
                        viewM.measure(iMakeMeasureSpec, iZ);
                        int measuredWidth2 = viewM.getMeasuredWidth();
                        int measuredHeight2 = viewM.getMeasuredHeight();
                        Z(i18, iMakeMeasureSpec, iZ, viewM);
                        this.f14962a.n(i18, viewM);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i17, measuredHeight + bVar.n() + bVar.N() + this.f14962a.k(viewM));
                    cVar.f14948e += measuredWidth + bVar.O() + bVar.V();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewM.getMeasuredHeight();
                    long[] jArr3 = this.f14966e;
                    if (jArr3 != null) {
                        measuredHeight3 = x(jArr3[i18]);
                    }
                    int measuredWidth3 = viewM.getMeasuredWidth();
                    long[] jArr4 = this.f14966e;
                    if (jArr4 != null) {
                        measuredWidth3 = y(jArr4[i18]);
                    }
                    if (!this.f14963b[i18] && bVar.l() > f11) {
                        float fL2 = measuredHeight3 - (bVar.l() * f15);
                        if (i16 == cVar.f14951h - 1) {
                            fL2 += f16;
                            f16 = f11;
                        }
                        int iRound2 = Math.round(fL2);
                        if (iRound2 < bVar.X()) {
                            iRound2 = bVar.X();
                            this.f14963b[i18] = true;
                            cVar.f14954k -= bVar.l();
                            z12 = true;
                        } else {
                            f16 += fL2 - iRound2;
                            double d12 = f16;
                            if (d12 > 1.0d) {
                                iRound2++;
                                f16 -= 1.0f;
                            } else if (d12 < -1.0d) {
                                iRound2--;
                                f16 += 1.0f;
                            }
                        }
                        int iA = A(i11, bVar, cVar.f14956m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, WXVideoFileObject.FILE_SIZE_LIMIT);
                        viewM.measure(iA, iMakeMeasureSpec2);
                        int measuredWidth4 = viewM.getMeasuredWidth();
                        int measuredHeight4 = viewM.getMeasuredHeight();
                        Z(i18, iA, iMakeMeasureSpec2, viewM);
                        this.f14962a.n(i18, viewM);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i17, measuredWidth3 + bVar.O() + bVar.V() + this.f14962a.k(viewM));
                    cVar.f14948e += measuredHeight3 + bVar.n() + bVar.N();
                    f12 = f15;
                }
                cVar.f14950g = Math.max(cVar.f14950g, iMax);
                i17 = iMax;
            }
            i16++;
            f15 = f12;
            f14 = f11;
        }
        if (!z12 || i15 == cVar.f14948e) {
            return;
        }
        T(i11, i12, cVar, i13, i14, true);
    }

    private int[] U(int i11, List<c> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i11];
        int i12 = 0;
        for (c cVar : list) {
            int i13 = cVar.f14969a;
            iArr[i12] = i13;
            sparseIntArray.append(i13, cVar.f14970b);
            i12++;
        }
        return iArr;
    }

    private void V(View view, int i11, int i12) {
        com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i11 - bVar.O()) - bVar.V()) - this.f14962a.k(view), bVar.m()), bVar.B());
        long[] jArr = this.f14966e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? x(jArr[i12]) : view.getMeasuredHeight(), WXVideoFileObject.FILE_SIZE_LIMIT);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, WXVideoFileObject.FILE_SIZE_LIMIT);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        Z(i12, iMakeMeasureSpec2, iMakeMeasureSpec, view);
        this.f14962a.n(i12, view);
    }

    private void W(View view, int i11, int i12) {
        com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i11 - bVar.n()) - bVar.N()) - this.f14962a.k(view), bVar.X()), bVar.Z());
        long[] jArr = this.f14966e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? y(jArr[i12]) : view.getMeasuredWidth(), WXVideoFileObject.FILE_SIZE_LIMIT);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, WXVideoFileObject.FILE_SIZE_LIMIT);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        Z(i12, iMakeMeasureSpec, iMakeMeasureSpec2, view);
        this.f14962a.n(i12, view);
    }

    private void Z(int i11, int i12, int i13, View view) {
        long[] jArr = this.f14965d;
        if (jArr != null) {
            jArr[i11] = S(i12, i13);
        }
        long[] jArr2 = this.f14966e;
        if (jArr2 != null) {
            jArr2[i11] = S(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    private void a(List<com.google.android.flexbox.c> list, com.google.android.flexbox.c cVar, int i11, int i12) {
        cVar.f14956m = i12;
        this.f14962a.l(cVar);
        cVar.f14959p = i11;
        list.add(cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void i(android.view.View r7, int r8) {
        /*
            r6 = this;
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            com.google.android.flexbox.b r0 = (com.google.android.flexbox.b) r0
            int r1 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r3 = r0.m()
            r4 = 1
            if (r1 >= r3) goto L1b
            int r1 = r0.m()
        L19:
            r3 = r4
            goto L27
        L1b:
            int r3 = r0.B()
            if (r1 <= r3) goto L26
            int r1 = r0.B()
            goto L19
        L26:
            r3 = 0
        L27:
            int r5 = r0.X()
            if (r2 >= r5) goto L32
            int r2 = r0.X()
            goto L3e
        L32:
            int r5 = r0.Z()
            if (r2 <= r5) goto L3d
            int r2 = r0.Z()
            goto L3e
        L3d:
            r4 = r3
        L3e:
            if (r4 == 0) goto L55
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
            r6.Z(r8, r1, r0, r7)
            com.google.android.flexbox.a r0 = r6.f14962a
            r0.n(r8, r7)
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.d.i(android.view.View, int):void");
    }

    private List<com.google.android.flexbox.c> k(List<com.google.android.flexbox.c> list, int i11, int i12) {
        int i13 = (i11 - i12) / 2;
        ArrayList arrayList = new ArrayList();
        com.google.android.flexbox.c cVar = new com.google.android.flexbox.c();
        cVar.f14950g = i13;
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            if (i14 == 0) {
                arrayList.add(cVar);
            }
            arrayList.add(list.get(i14));
            if (i14 == list.size() - 1) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    @NonNull
    private List<c> l(int i11) {
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) this.f14962a.h(i12).getLayoutParams();
            c cVar = new c();
            cVar.f14970b = bVar.getOrder();
            cVar.f14969a = i12;
            arrayList.add(cVar);
        }
        return arrayList;
    }

    private void r(int i11) {
        boolean[] zArr = this.f14963b;
        if (zArr == null) {
            this.f14963b = new boolean[Math.max(i11, 10)];
        } else if (zArr.length < i11) {
            this.f14963b = new boolean[Math.max(zArr.length * 2, i11)];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    private void v(CompoundButton compoundButton) {
        com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) compoundButton.getLayoutParams();
        int iM = bVar.m();
        int iX = bVar.X();
        Drawable drawableA = androidx.core.widget.c.a(compoundButton);
        int minimumWidth = drawableA == null ? 0 : drawableA.getMinimumWidth();
        int minimumHeight = drawableA != null ? drawableA.getMinimumHeight() : 0;
        if (iM == -1) {
            iM = minimumWidth;
        }
        bVar.M(iM);
        if (iX == -1) {
            iX = minimumHeight;
        }
        bVar.o(iX);
    }

    private void w(int i11, int i12, com.google.android.flexbox.c cVar, int i13, int i14, boolean z11) {
        int i15;
        float f11;
        float f12;
        int iMax;
        double d11;
        double d12;
        float f13 = cVar.f14953j;
        float f14 = 0.0f;
        if (f13 <= 0.0f || i13 < (i15 = cVar.f14948e)) {
            return;
        }
        float f15 = (i13 - i15) / f13;
        cVar.f14948e = i14 + cVar.f14949f;
        if (!z11) {
            cVar.f14950g = Integer.MIN_VALUE;
        }
        int i16 = 0;
        boolean z12 = false;
        int i17 = 0;
        float f16 = 0.0f;
        while (i16 < cVar.f14951h) {
            int i18 = cVar.f14958o + i16;
            View viewM = this.f14962a.m(i18);
            if (viewM == null || viewM.getVisibility() == 8) {
                f11 = f14;
                f12 = f15;
                z12 = z12;
            } else {
                com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) viewM.getLayoutParams();
                int flexDirection = this.f14962a.getFlexDirection();
                f11 = f14;
                if (flexDirection == 0 || flexDirection == 1) {
                    f12 = f15;
                    boolean z13 = z12;
                    int measuredWidth = viewM.getMeasuredWidth();
                    long[] jArr = this.f14966e;
                    if (jArr != null) {
                        measuredWidth = y(jArr[i18]);
                    }
                    int measuredHeight = viewM.getMeasuredHeight();
                    long[] jArr2 = this.f14966e;
                    if (jArr2 != null) {
                        measuredHeight = x(jArr2[i18]);
                    }
                    if (this.f14963b[i18] || bVar.q() <= f11) {
                        z12 = z13;
                    } else {
                        float fQ = measuredWidth + (bVar.q() * f12);
                        if (i16 == cVar.f14951h - 1) {
                            fQ += f16;
                            f16 = f11;
                        }
                        int iRound = Math.round(fQ);
                        if (iRound > bVar.B()) {
                            iRound = bVar.B();
                            this.f14963b[i18] = true;
                            cVar.f14953j -= bVar.q();
                            z12 = true;
                        } else {
                            f16 += fQ - iRound;
                            double d13 = f16;
                            if (d13 > 1.0d) {
                                iRound++;
                                d11 = d13 - 1.0d;
                            } else {
                                if (d13 < -1.0d) {
                                    iRound--;
                                    d11 = d13 + 1.0d;
                                }
                                z12 = z13;
                            }
                            f16 = (float) d11;
                            z12 = z13;
                        }
                        int iZ = z(i12, bVar, cVar.f14956m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, WXVideoFileObject.FILE_SIZE_LIMIT);
                        viewM.measure(iMakeMeasureSpec, iZ);
                        int measuredWidth2 = viewM.getMeasuredWidth();
                        int measuredHeight2 = viewM.getMeasuredHeight();
                        Z(i18, iMakeMeasureSpec, iZ, viewM);
                        this.f14962a.n(i18, viewM);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i17, measuredHeight + bVar.n() + bVar.N() + this.f14962a.k(viewM));
                    cVar.f14948e += measuredWidth + bVar.O() + bVar.V();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewM.getMeasuredHeight();
                    long[] jArr3 = this.f14966e;
                    if (jArr3 != null) {
                        measuredHeight3 = x(jArr3[i18]);
                    }
                    int measuredWidth3 = viewM.getMeasuredWidth();
                    long[] jArr4 = this.f14966e;
                    f12 = f15;
                    boolean z14 = z12;
                    if (jArr4 != null) {
                        measuredWidth3 = y(jArr4[i18]);
                    }
                    if (this.f14963b[i18] || bVar.q() <= f11) {
                        z12 = z14;
                    } else {
                        float fQ2 = measuredHeight3 + (bVar.q() * f12);
                        if (i16 == cVar.f14951h - 1) {
                            fQ2 += f16;
                            f16 = f11;
                        }
                        int iRound2 = Math.round(fQ2);
                        if (iRound2 > bVar.Z()) {
                            iRound2 = bVar.Z();
                            this.f14963b[i18] = true;
                            cVar.f14953j -= bVar.q();
                            z12 = true;
                        } else {
                            f16 += fQ2 - iRound2;
                            double d14 = f16;
                            if (d14 > 1.0d) {
                                iRound2++;
                                d12 = d14 - 1.0d;
                            } else {
                                if (d14 < -1.0d) {
                                    iRound2--;
                                    d12 = d14 + 1.0d;
                                }
                                z12 = z14;
                            }
                            f16 = (float) d12;
                            z12 = z14;
                        }
                        int iA = A(i11, bVar, cVar.f14956m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, WXVideoFileObject.FILE_SIZE_LIMIT);
                        viewM.measure(iA, iMakeMeasureSpec2);
                        int measuredWidth4 = viewM.getMeasuredWidth();
                        int measuredHeight4 = viewM.getMeasuredHeight();
                        Z(i18, iA, iMakeMeasureSpec2, viewM);
                        this.f14962a.n(i18, viewM);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i17, measuredWidth3 + bVar.O() + bVar.V() + this.f14962a.k(viewM));
                    cVar.f14948e += measuredHeight3 + bVar.n() + bVar.N();
                }
                cVar.f14950g = Math.max(cVar.f14950g, iMax);
                i17 = iMax;
            }
            i16++;
            f15 = f12;
            f14 = f11;
        }
        if (!z12 || i15 == cVar.f14948e) {
            return;
        }
        w(i11, i12, cVar, i13, i14, true);
    }

    private int z(int i11, com.google.android.flexbox.b bVar, int i12) {
        com.google.android.flexbox.a aVar = this.f14962a;
        int iJ = aVar.j(i11, aVar.getPaddingTop() + this.f14962a.getPaddingBottom() + bVar.n() + bVar.N() + i12, bVar.b());
        int size = View.MeasureSpec.getSize(iJ);
        return size > bVar.Z() ? View.MeasureSpec.makeMeasureSpec(bVar.Z(), View.MeasureSpec.getMode(iJ)) : size < bVar.X() ? View.MeasureSpec.makeMeasureSpec(bVar.X(), View.MeasureSpec.getMode(iJ)) : iJ;
    }

    boolean O(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f14962a.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i11 = 0; i11 < flexItemCount; i11++) {
            View viewH = this.f14962a.h(i11);
            if (viewH != null && ((com.google.android.flexbox.b) viewH.getLayoutParams()).getOrder() != sparseIntArray.get(i11)) {
                return true;
            }
        }
        return false;
    }

    void Q(View view, com.google.android.flexbox.c cVar, int i11, int i12, int i13, int i14) {
        com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) view.getLayoutParams();
        int alignItems = this.f14962a.getAlignItems();
        if (bVar.j() != -1) {
            alignItems = bVar.j();
        }
        int i15 = cVar.f14950g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (this.f14962a.getFlexWrap() == 2) {
                    view.layout(i11, (i12 - i15) + view.getMeasuredHeight() + bVar.n(), i13, (i14 - i15) + view.getMeasuredHeight() + bVar.n());
                    return;
                } else {
                    int i16 = i12 + i15;
                    view.layout(i11, (i16 - view.getMeasuredHeight()) - bVar.N(), i13, i16 - bVar.N());
                    return;
                }
            }
            if (alignItems == 2) {
                int measuredHeight = (((i15 - view.getMeasuredHeight()) + bVar.n()) - bVar.N()) / 2;
                if (this.f14962a.getFlexWrap() != 2) {
                    int i17 = i12 + measuredHeight;
                    view.layout(i11, i17, i13, view.getMeasuredHeight() + i17);
                    return;
                } else {
                    int i18 = i12 - measuredHeight;
                    view.layout(i11, i18, i13, view.getMeasuredHeight() + i18);
                    return;
                }
            }
            if (alignItems == 3) {
                if (this.f14962a.getFlexWrap() != 2) {
                    int iMax = Math.max(cVar.f14955l - view.getBaseline(), bVar.n());
                    view.layout(i11, i12 + iMax, i13, i14 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max((cVar.f14955l - view.getMeasuredHeight()) + view.getBaseline(), bVar.N());
                    view.layout(i11, i12 - iMax2, i13, i14 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (this.f14962a.getFlexWrap() != 2) {
            view.layout(i11, i12 + bVar.n(), i13, i14 + bVar.n());
        } else {
            view.layout(i11, i12 - bVar.N(), i13, i14 - bVar.N());
        }
    }

    void R(View view, com.google.android.flexbox.c cVar, boolean z11, int i11, int i12, int i13, int i14) {
        com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) view.getLayoutParams();
        int alignItems = this.f14962a.getAlignItems();
        if (bVar.j() != -1) {
            alignItems = bVar.j();
        }
        int i15 = cVar.f14950g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (z11) {
                    view.layout((i11 - i15) + view.getMeasuredWidth() + bVar.O(), i12, (i13 - i15) + view.getMeasuredWidth() + bVar.O(), i14);
                    return;
                } else {
                    view.layout(((i11 + i15) - view.getMeasuredWidth()) - bVar.V(), i12, ((i13 + i15) - view.getMeasuredWidth()) - bVar.V(), i14);
                    return;
                }
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int measuredWidth = (((i15 - view.getMeasuredWidth()) + p.b(marginLayoutParams)) - p.a(marginLayoutParams)) / 2;
                if (z11) {
                    view.layout(i11 - measuredWidth, i12, i13 - measuredWidth, i14);
                    return;
                } else {
                    view.layout(i11 + measuredWidth, i12, i13 + measuredWidth, i14);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (z11) {
            view.layout(i11 - bVar.V(), i12, i13 - bVar.V(), i14);
        } else {
            view.layout(i11 + bVar.O(), i12, i13 + bVar.O(), i14);
        }
    }

    long S(int i11, int i12) {
        return (((long) i11) & 4294967295L) | (((long) i12) << 32);
    }

    void X() {
        Y(0);
    }

    void Y(int i11) {
        View viewM;
        if (i11 >= this.f14962a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f14962a.getFlexDirection();
        if (this.f14962a.getAlignItems() != 4) {
            for (com.google.android.flexbox.c cVar : this.f14962a.getFlexLinesInternal()) {
                for (Integer num : cVar.f14957n) {
                    View viewM2 = this.f14962a.m(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        W(viewM2, cVar.f14950g, num.intValue());
                    } else {
                        if (flexDirection != 2 && flexDirection != 3) {
                            throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                        }
                        V(viewM2, cVar.f14950g, num.intValue());
                    }
                }
            }
            return;
        }
        int[] iArr = this.f14964c;
        List<com.google.android.flexbox.c> flexLinesInternal = this.f14962a.getFlexLinesInternal();
        int size = flexLinesInternal.size();
        for (int i12 = iArr != null ? iArr[i11] : 0; i12 < size; i12++) {
            com.google.android.flexbox.c cVar2 = flexLinesInternal.get(i12);
            int i13 = cVar2.f14951h;
            for (int i14 = 0; i14 < i13; i14++) {
                int i15 = cVar2.f14958o + i14;
                if (i14 < this.f14962a.getFlexItemCount() && (viewM = this.f14962a.m(i15)) != null && viewM.getVisibility() != 8) {
                    com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) viewM.getLayoutParams();
                    if (bVar.j() == -1 || bVar.j() == 4) {
                        if (flexDirection == 0 || flexDirection == 1) {
                            W(viewM, cVar2.f14950g, i15);
                        } else {
                            if (flexDirection != 2 && flexDirection != 3) {
                                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                            }
                            V(viewM, cVar2.f14950g, i15);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    void b(b bVar, int i11, int i12, int i13, int i14, int i15, List<com.google.android.flexbox.c> list) {
        int i16;
        b bVar2;
        int i17;
        int i18;
        int i19;
        int i21;
        int i22;
        int iD;
        int i23;
        int i24;
        int i25;
        com.google.android.flexbox.c cVar;
        int i26;
        int i27;
        boolean z11;
        int i28;
        boolean z12;
        int i29;
        int i31 = i11;
        boolean zP = this.f14962a.p();
        int mode = View.MeasureSpec.getMode(i31);
        int size = View.MeasureSpec.getSize(i31);
        List<com.google.android.flexbox.c> arrayList = list == null ? new ArrayList() : list;
        bVar.f14967a = arrayList;
        boolean z13 = i15 == -1;
        int iK = K(zP);
        int I = I(zP);
        int iJ = J(zP);
        int iH = H(zP);
        com.google.android.flexbox.c cVar2 = new com.google.android.flexbox.c();
        int i32 = i14;
        cVar2.f14958o = i32;
        int i33 = iK + I;
        cVar2.f14948e = i33;
        int flexItemCount = this.f14962a.getFlexItemCount();
        boolean z14 = z13;
        com.google.android.flexbox.c cVar3 = cVar2;
        int i34 = Integer.MIN_VALUE;
        int i35 = 0;
        int iCombineMeasuredStates = 0;
        int i36 = 0;
        while (true) {
            if (i32 >= flexItemCount) {
                i16 = iCombineMeasuredStates;
                bVar2 = bVar;
                break;
            }
            View viewM = this.f14962a.m(i32);
            if (viewM == null) {
                if (N(i32, flexItemCount, cVar3)) {
                    a(arrayList, cVar3, i32, i35);
                }
                i17 = i33;
            } else {
                i17 = i33;
                if (viewM.getVisibility() == 8) {
                    cVar3.f14952i++;
                    cVar3.f14951h++;
                    if (N(i32, flexItemCount, cVar3)) {
                        a(arrayList, cVar3, i32, i35);
                    }
                } else {
                    if (viewM instanceof CompoundButton) {
                        v((CompoundButton) viewM);
                    }
                    com.google.android.flexbox.b bVar3 = (com.google.android.flexbox.b) viewM.getLayoutParams();
                    int i37 = flexItemCount;
                    if (bVar3.j() == 4) {
                        cVar3.f14957n.add(Integer.valueOf(i32));
                    }
                    int iG = G(bVar3, zP);
                    if (bVar3.v() != -1.0f && mode == 1073741824) {
                        iG = Math.round(size * bVar3.v());
                    }
                    if (zP) {
                        i19 = mode;
                        iD = this.f14962a.d(i31, i17 + E(bVar3, true) + C(bVar3, true), iG);
                        i18 = size;
                        i21 = i35;
                        int iJ2 = this.f14962a.j(i12, iJ + iH + D(bVar3, true) + B(bVar3, true) + i35, F(bVar3, true));
                        viewM.measure(iD, iJ2);
                        Z(i32, iD, iJ2, viewM);
                        i22 = 0;
                    } else {
                        i18 = size;
                        i19 = mode;
                        i21 = i35;
                        i22 = 0;
                        int iD2 = this.f14962a.d(i12, iJ + iH + D(bVar3, false) + B(bVar3, false) + i21, F(bVar3, false));
                        int iJ3 = this.f14962a.j(i31, i17 + E(bVar3, false) + C(bVar3, false), iG);
                        viewM.measure(iD2, iJ3);
                        Z(i32, iD2, iJ3, viewM);
                        iD = iJ3;
                    }
                    this.f14962a.n(i32, viewM);
                    i(viewM, i32);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewM.getMeasuredState());
                    int i38 = i22;
                    i23 = i32;
                    int i39 = iD;
                    com.google.android.flexbox.c cVar4 = cVar3;
                    int i41 = i36;
                    i24 = i17;
                    i25 = i21;
                    boolean z15 = zP;
                    size = i18;
                    if (P(viewM, i19, size, cVar3.f14948e, M(viewM, zP) + E(bVar3, zP) + C(bVar3, zP), bVar3, i23, i41, arrayList.size())) {
                        if (cVar4.c() > 0) {
                            a(arrayList, cVar4, i23 > 0 ? i23 - 1 : i38, i25);
                            i29 = i25 + cVar4.f14950g;
                        } else {
                            i29 = i25;
                        }
                        if (z15) {
                            if (bVar3.b() == -1) {
                                com.google.android.flexbox.a aVar = this.f14962a;
                                viewM.measure(i39, aVar.j(i12, aVar.getPaddingTop() + this.f14962a.getPaddingBottom() + bVar3.n() + bVar3.N() + i29, bVar3.b()));
                                i(viewM, i23);
                            }
                        } else if (bVar3.c() == -1) {
                            com.google.android.flexbox.a aVar2 = this.f14962a;
                            viewM.measure(aVar2.d(i12, aVar2.getPaddingLeft() + this.f14962a.getPaddingRight() + bVar3.O() + bVar3.V() + i29, bVar3.c()), i39);
                            i(viewM, i23);
                        }
                        com.google.android.flexbox.c cVar5 = new com.google.android.flexbox.c();
                        cVar5.f14951h = 1;
                        cVar5.f14948e = i24;
                        cVar5.f14958o = i23;
                        i25 = i29;
                        i26 = i38;
                        cVar = cVar5;
                        i27 = Integer.MIN_VALUE;
                    } else {
                        cVar = cVar4;
                        cVar.f14951h++;
                        i26 = i41 + 1;
                        i27 = i34;
                    }
                    cVar.f14960q = (cVar.f14960q ? 1 : 0) | (bVar3.q() != 0.0f ? 1 : i38);
                    cVar.f14961r = (cVar.f14961r ? 1 : 0) | (bVar3.l() != 0.0f ? 1 : i38);
                    int[] iArr = this.f14964c;
                    if (iArr != null) {
                        iArr[i23] = arrayList.size();
                    }
                    z11 = z15;
                    cVar.f14948e += M(viewM, z11) + E(bVar3, z11) + C(bVar3, z11);
                    cVar.f14953j += bVar3.q();
                    cVar.f14954k += bVar3.l();
                    this.f14962a.c(viewM, i23, i26, cVar);
                    int iMax = Math.max(i27, L(viewM, z11) + D(bVar3, z11) + B(bVar3, z11) + this.f14962a.k(viewM));
                    cVar.f14950g = Math.max(cVar.f14950g, iMax);
                    if (z11) {
                        if (this.f14962a.getFlexWrap() != 2) {
                            cVar.f14955l = Math.max(cVar.f14955l, viewM.getBaseline() + bVar3.n());
                        } else {
                            cVar.f14955l = Math.max(cVar.f14955l, (viewM.getMeasuredHeight() - viewM.getBaseline()) + bVar3.N());
                        }
                    }
                    i28 = i37;
                    if (N(i23, i28, cVar)) {
                        a(arrayList, cVar, i23, i25);
                        i25 += cVar.f14950g;
                    }
                    if (i15 != -1 && arrayList.size() > 0) {
                        if (arrayList.get(arrayList.size() - 1).f14959p >= i15 && i23 >= i15 && !z14) {
                            i25 = -cVar.a();
                            z12 = true;
                        }
                        if (i25 <= i13 && z12) {
                            bVar2 = bVar;
                            i16 = iCombineMeasuredStates;
                            break;
                        }
                        i34 = iMax;
                        z14 = z12;
                        i36 = i26;
                        int i42 = i23 + 1;
                        zP = z11;
                        cVar3 = cVar;
                        i33 = i24;
                        i35 = i25;
                        i31 = i11;
                        flexItemCount = i28;
                        i32 = i42;
                        mode = i19;
                    }
                    z12 = z14;
                    if (i25 <= i13) {
                    }
                    i34 = iMax;
                    z14 = z12;
                    i36 = i26;
                    int i422 = i23 + 1;
                    zP = z11;
                    cVar3 = cVar;
                    i33 = i24;
                    i35 = i25;
                    i31 = i11;
                    flexItemCount = i28;
                    i32 = i422;
                    mode = i19;
                }
            }
            i23 = i32;
            i19 = mode;
            i28 = flexItemCount;
            i25 = i35;
            z11 = zP;
            i24 = i17;
            cVar = cVar3;
            int i4222 = i23 + 1;
            zP = z11;
            cVar3 = cVar;
            i33 = i24;
            i35 = i25;
            i31 = i11;
            flexItemCount = i28;
            i32 = i4222;
            mode = i19;
        }
        bVar2.f14968b = i16;
    }

    void c(b bVar, int i11, int i12) {
        b(bVar, i11, i12, Integer.MAX_VALUE, 0, -1, null);
    }

    void d(b bVar, int i11, int i12, int i13, int i14, List<com.google.android.flexbox.c> list) {
        b(bVar, i11, i12, i13, i14, -1, list);
    }

    void e(b bVar, int i11, int i12, int i13, int i14, List<com.google.android.flexbox.c> list) {
        b(bVar, i11, i12, i13, 0, i14, list);
    }

    void f(b bVar, int i11, int i12) {
        b(bVar, i12, i11, Integer.MAX_VALUE, 0, -1, null);
    }

    void g(b bVar, int i11, int i12, int i13, int i14, List<com.google.android.flexbox.c> list) {
        b(bVar, i12, i11, i13, i14, -1, list);
    }

    void h(b bVar, int i11, int i12, int i13, int i14, List<com.google.android.flexbox.c> list) {
        b(bVar, i12, i11, i13, 0, i14, list);
    }

    void j(List<com.google.android.flexbox.c> list, int i11) {
        int i12 = this.f14964c[i11];
        if (i12 == -1) {
            i12 = 0;
        }
        if (list.size() > i12) {
            list.subList(i12, list.size()).clear();
        }
        int[] iArr = this.f14964c;
        int length = iArr.length - 1;
        if (i11 > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i11, length, -1);
        }
        long[] jArr = this.f14965d;
        int length2 = jArr.length - 1;
        if (i11 > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i11, length2, 0L);
        }
    }

    int[] m(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f14962a.getFlexItemCount();
        return U(flexItemCount, l(flexItemCount), sparseIntArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    int[] n(View view, int i11, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.f14962a.getFlexItemCount();
        List<c> listL = l(flexItemCount);
        c cVar = new c();
        if (view == null || !(layoutParams instanceof com.google.android.flexbox.b)) {
            cVar.f14970b = 1;
        } else {
            cVar.f14970b = ((com.google.android.flexbox.b) layoutParams).getOrder();
        }
        if (i11 == -1 || i11 == flexItemCount || i11 >= this.f14962a.getFlexItemCount()) {
            cVar.f14969a = flexItemCount;
        } else {
            cVar.f14969a = i11;
            while (i11 < flexItemCount) {
                listL.get(i11).f14969a++;
                i11++;
            }
        }
        listL.add(cVar);
        return U(flexItemCount + 1, listL, sparseIntArray);
    }

    void o(int i11, int i12, int i13) {
        int mode;
        int size;
        int flexDirection = this.f14962a.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode2 = View.MeasureSpec.getMode(i12);
            int size2 = View.MeasureSpec.getSize(i12);
            mode = mode2;
            size = size2;
        } else {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            mode = View.MeasureSpec.getMode(i11);
            size = View.MeasureSpec.getSize(i11);
        }
        List<com.google.android.flexbox.c> flexLinesInternal = this.f14962a.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = this.f14962a.getSumOfCrossSize() + i13;
            int i14 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).f14950g = size - i13;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = this.f14962a.getAlignContent();
                if (alignContent == 1) {
                    int i15 = size - sumOfCrossSize;
                    com.google.android.flexbox.c cVar = new com.google.android.flexbox.c();
                    cVar.f14950g = i15;
                    flexLinesInternal.add(0, cVar);
                    return;
                }
                if (alignContent == 2) {
                    this.f14962a.setFlexLines(k(flexLinesInternal, size, sumOfCrossSize));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize >= size) {
                        return;
                    }
                    float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    ArrayList arrayList = new ArrayList();
                    int size4 = flexLinesInternal.size();
                    float f11 = 0.0f;
                    while (i14 < size4) {
                        arrayList.add(flexLinesInternal.get(i14));
                        if (i14 != flexLinesInternal.size() - 1) {
                            com.google.android.flexbox.c cVar2 = new com.google.android.flexbox.c();
                            if (i14 == flexLinesInternal.size() - 2) {
                                cVar2.f14950g = Math.round(f11 + size3);
                                f11 = 0.0f;
                            } else {
                                cVar2.f14950g = Math.round(size3);
                            }
                            int i16 = cVar2.f14950g;
                            f11 += size3 - i16;
                            if (f11 > 1.0f) {
                                cVar2.f14950g = i16 + 1;
                                f11 -= 1.0f;
                            } else if (f11 < -1.0f) {
                                cVar2.f14950g = i16 - 1;
                                f11 += 1.0f;
                            }
                            arrayList.add(cVar2);
                        }
                        i14++;
                    }
                    this.f14962a.setFlexLines(arrayList);
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        this.f14962a.setFlexLines(k(flexLinesInternal, size, sumOfCrossSize));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    com.google.android.flexbox.c cVar3 = new com.google.android.flexbox.c();
                    cVar3.f14950g = size5;
                    for (com.google.android.flexbox.c cVar4 : flexLinesInternal) {
                        arrayList2.add(cVar3);
                        arrayList2.add(cVar4);
                        arrayList2.add(cVar3);
                    }
                    this.f14962a.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f12 = 0.0f;
                    while (i14 < size7) {
                        com.google.android.flexbox.c cVar5 = flexLinesInternal.get(i14);
                        float f13 = cVar5.f14950g + size6;
                        if (i14 == flexLinesInternal.size() - 1) {
                            f13 += f12;
                            f12 = 0.0f;
                        }
                        int iRound = Math.round(f13);
                        f12 += f13 - iRound;
                        if (f12 > 1.0f) {
                            iRound++;
                            f12 -= 1.0f;
                        } else if (f12 < -1.0f) {
                            iRound--;
                            f12 += 1.0f;
                        }
                        cVar5.f14950g = iRound;
                        i14++;
                    }
                }
            }
        }
    }

    void p(int i11, int i12) {
        q(i11, i12, 0);
    }

    void q(int i11, int i12, int i13) {
        int size;
        int paddingLeft;
        int paddingRight;
        int i14;
        int i15;
        r(this.f14962a.getFlexItemCount());
        if (i13 >= this.f14962a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f14962a.getFlexDirection();
        int flexDirection2 = this.f14962a.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i11);
            size = View.MeasureSpec.getSize(i11);
            int largestMainSize = this.f14962a.getLargestMainSize();
            if (mode != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = this.f14962a.getPaddingLeft();
            paddingRight = this.f14962a.getPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            int mode2 = View.MeasureSpec.getMode(i12);
            size = View.MeasureSpec.getSize(i12);
            if (mode2 != 1073741824) {
                size = this.f14962a.getLargestMainSize();
            }
            paddingLeft = this.f14962a.getPaddingTop();
            paddingRight = this.f14962a.getPaddingBottom();
        }
        int i16 = paddingLeft + paddingRight;
        int i17 = size;
        int[] iArr = this.f14964c;
        int i18 = iArr != null ? iArr[i13] : 0;
        List<com.google.android.flexbox.c> flexLinesInternal = this.f14962a.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        while (i18 < size2) {
            com.google.android.flexbox.c cVar = flexLinesInternal.get(i18);
            int i19 = cVar.f14948e;
            if (i19 >= i17 || !cVar.f14960q) {
                i14 = i11;
                i15 = i12;
                if (i19 > i17 && cVar.f14961r) {
                    T(i14, i15, cVar, i17, i16, false);
                }
            } else {
                i14 = i11;
                i15 = i12;
                w(i14, i15, cVar, i17, i16, false);
            }
            i18++;
            i11 = i14;
            i12 = i15;
        }
    }

    void s(int i11) {
        int[] iArr = this.f14964c;
        if (iArr == null) {
            this.f14964c = new int[Math.max(i11, 10)];
        } else if (iArr.length < i11) {
            this.f14964c = Arrays.copyOf(this.f14964c, Math.max(iArr.length * 2, i11));
        }
    }

    void t(int i11) {
        long[] jArr = this.f14965d;
        if (jArr == null) {
            this.f14965d = new long[Math.max(i11, 10)];
        } else if (jArr.length < i11) {
            this.f14965d = Arrays.copyOf(this.f14965d, Math.max(jArr.length * 2, i11));
        }
    }

    void u(int i11) {
        long[] jArr = this.f14966e;
        if (jArr == null) {
            this.f14966e = new long[Math.max(i11, 10)];
        } else if (jArr.length < i11) {
            this.f14966e = Arrays.copyOf(this.f14966e, Math.max(jArr.length * 2, i11));
        }
    }

    int x(long j11) {
        return (int) (j11 >> 32);
    }

    int y(long j11) {
        return (int) j11;
    }
}
