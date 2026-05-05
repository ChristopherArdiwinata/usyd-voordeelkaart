package com.google.android.material.carousel;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: MultiBrowseCarouselStrategy.java */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f17458d = {1};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f17459e = {1, 0};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17460c = 0;

    @Override // com.google.android.material.carousel.c
    @NonNull
    public e g(@NonNull bs.a aVar, @NonNull View view) {
        boolean z11;
        int iG = aVar.g();
        if (aVar.e()) {
            iG = aVar.f();
        }
        RecyclerView.r rVar = (RecyclerView.r) view.getLayoutParams();
        float f11 = ((ViewGroup.MarginLayoutParams) rVar).topMargin + ((ViewGroup.MarginLayoutParams) rVar).bottomMargin;
        float measuredHeight = view.getMeasuredHeight();
        if (aVar.e()) {
            f11 = ((ViewGroup.MarginLayoutParams) rVar).leftMargin + ((ViewGroup.MarginLayoutParams) rVar).rightMargin;
            measuredHeight = view.getMeasuredWidth();
        }
        float fD = d() + f11;
        float fMax = Math.max(c() + f11, fD);
        float f12 = iG;
        float fMin = Math.min(measuredHeight + f11, f12);
        float fA = h7.a.a((measuredHeight / 3.0f) + f11, fD + f11, fMax + f11);
        float f13 = (fMin + fA) / 2.0f;
        int[] iArrA = f17458d;
        float f14 = 2.0f * fD;
        if (f12 <= f14) {
            iArrA = new int[]{0};
        }
        int[] iArrA2 = f17459e;
        if (aVar.i() == 1) {
            iArrA = c.a(iArrA);
            iArrA2 = c.a(iArrA2);
        }
        int[] iArr = iArrA2;
        int[] iArr2 = iArrA;
        float f15 = f11;
        int iMax = (int) Math.max(1.0d, Math.floor(((f12 - (d.i(iArr) * f13)) - (d.i(iArr2) * fMax)) / fMin));
        int iCeil = (int) Math.ceil(f12 / fMin);
        int i11 = (iCeil - iMax) + 1;
        int[] iArr3 = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            iArr3[i12] = iCeil - i12;
        }
        a aVarC = a.c(f12, fA, fD, fMax, iArr2, f13, iArr, fMin, iArr3);
        this.f17460c = aVarC.e();
        boolean zI = i(aVarC, aVar.a());
        int i13 = aVarC.f17417d;
        if (i13 == 0 && aVarC.f17416c == 0 && f12 > f14) {
            aVarC.f17416c = 1;
            z11 = true;
        } else {
            z11 = zI;
        }
        if (z11) {
            aVarC = a.c(f12, fA, fD, fMax, new int[]{aVarC.f17416c}, f13, new int[]{i13}, fMin, new int[]{aVarC.f17420g});
        }
        return d.d(view.getContext(), f15, iG, aVarC, aVar.i());
    }

    @Override // com.google.android.material.carousel.c
    public boolean h(@NonNull bs.a aVar, int i11) {
        if (i11 >= this.f17460c || aVar.a() < this.f17460c) {
            return i11 >= this.f17460c && aVar.a() < this.f17460c;
        }
        return true;
    }

    boolean i(a aVar, int i11) {
        int iE = aVar.e() - i11;
        boolean z11 = iE > 0 && (aVar.f17416c > 0 || aVar.f17417d > 1);
        while (iE > 0) {
            int i12 = aVar.f17416c;
            if (i12 > 0) {
                aVar.f17416c = i12 - 1;
            } else {
                int i13 = aVar.f17417d;
                if (i13 > 1) {
                    aVar.f17417d = i13 - 1;
                }
            }
            iE--;
        }
        return z11;
    }
}
