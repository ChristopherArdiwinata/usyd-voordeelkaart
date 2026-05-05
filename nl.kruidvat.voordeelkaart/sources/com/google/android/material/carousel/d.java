package com.google.android.material.carousel;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.material.carousel.e;

/* JADX INFO: compiled from: CarouselStrategyHelper.java */
/* JADX INFO: loaded from: classes4.dex */
final class d {
    static float a(float f11, float f12, int i11) {
        return f11 + (Math.max(0, i11 - 1) * f12);
    }

    static float b(float f11, float f12, int i11) {
        return i11 > 0 ? f11 + (f12 / 2.0f) : f11;
    }

    static e c(@NonNull Context context, float f11, int i11, @NonNull a aVar) {
        float f12;
        float f13;
        float fMin = Math.min(f(context) + f11, aVar.f17419f);
        float f14 = fMin / 2.0f;
        float f15 = 0.0f - f14;
        float fB = b(0.0f, aVar.f17415b, aVar.f17416c);
        float fJ = j(0.0f, a(fB, aVar.f17415b, (int) Math.floor(aVar.f17416c / 2.0f)), aVar.f17415b, aVar.f17416c);
        float fB2 = b(fJ, aVar.f17418e, aVar.f17417d);
        float fJ2 = j(fJ, a(fB2, aVar.f17418e, (int) Math.floor(aVar.f17417d / 2.0f)), aVar.f17418e, aVar.f17417d);
        float fB3 = b(fJ2, aVar.f17419f, aVar.f17420g);
        float fJ3 = j(fJ2, a(fB3, aVar.f17419f, aVar.f17420g), aVar.f17419f, aVar.f17420g);
        float fB4 = b(fJ3, aVar.f17418e, aVar.f17417d);
        float fB5 = b(j(fJ3, a(fB4, aVar.f17418e, (int) Math.ceil(aVar.f17417d / 2.0f)), aVar.f17418e, aVar.f17417d), aVar.f17415b, aVar.f17416c);
        float f16 = i11 + f14;
        float fB6 = c.b(fMin, aVar.f17419f, f11);
        float fB7 = c.b(aVar.f17415b, aVar.f17419f, f11);
        float fB8 = c.b(aVar.f17418e, aVar.f17419f, f11);
        e.b bVarA = new e.b(aVar.f17419f, i11).a(f15, fB6, fMin);
        if (aVar.f17416c > 0) {
            f12 = 2.0f;
            f13 = fB6;
            bVarA.g(fB, fB7, aVar.f17415b, (int) Math.floor(r7 / 2.0f));
        } else {
            f12 = 2.0f;
            f13 = fB6;
        }
        if (aVar.f17417d > 0) {
            bVarA.g(fB2, fB8, aVar.f17418e, (int) Math.floor(r4 / f12));
        }
        bVarA.h(fB3, 0.0f, aVar.f17419f, aVar.f17420g, true);
        if (aVar.f17417d > 0) {
            bVarA.g(fB4, fB8, aVar.f17418e, (int) Math.ceil(r4 / f12));
        }
        if (aVar.f17416c > 0) {
            bVarA.g(fB5, fB7, aVar.f17415b, (int) Math.ceil(r0 / f12));
        }
        bVarA.a(f16, f13, fMin);
        return bVarA.i();
    }

    static e d(@NonNull Context context, float f11, int i11, @NonNull a aVar, int i12) {
        return i12 == 1 ? c(context, f11, i11, aVar) : e(context, f11, i11, aVar);
    }

    static e e(@NonNull Context context, float f11, int i11, @NonNull a aVar) {
        float fMin = Math.min(f(context) + f11, aVar.f17419f);
        float f12 = fMin / 2.0f;
        float f13 = 0.0f - f12;
        float fB = b(0.0f, aVar.f17419f, aVar.f17420g);
        float fJ = j(0.0f, a(fB, aVar.f17419f, aVar.f17420g), aVar.f17419f, aVar.f17420g);
        float fB2 = b(fJ, aVar.f17418e, aVar.f17417d);
        float fB3 = b(j(fJ, fB2, aVar.f17418e, aVar.f17417d), aVar.f17415b, aVar.f17416c);
        float f14 = i11 + f12;
        float fB4 = c.b(fMin, aVar.f17419f, f11);
        float fB5 = c.b(aVar.f17415b, aVar.f17419f, f11);
        float fB6 = c.b(aVar.f17418e, aVar.f17419f, f11);
        e.b bVarH = new e.b(aVar.f17419f, i11).a(f13, fB4, fMin).h(fB, 0.0f, aVar.f17419f, aVar.f17420g, true);
        if (aVar.f17417d > 0) {
            bVarH.b(fB2, fB6, aVar.f17418e);
        }
        int i12 = aVar.f17416c;
        if (i12 > 0) {
            bVarH.g(fB3, fB5, aVar.f17415b, i12);
        }
        bVarH.a(f14, fB4, fMin);
        return bVarH.i();
    }

    static float f(@NonNull Context context) {
        return context.getResources().getDimension(xr.e.f87910r);
    }

    static float g(@NonNull Context context) {
        return context.getResources().getDimension(xr.e.f87912s);
    }

    static float h(@NonNull Context context) {
        return context.getResources().getDimension(xr.e.f87914t);
    }

    static int i(int[] iArr) {
        int i11 = Integer.MIN_VALUE;
        for (int i12 : iArr) {
            if (i12 > i11) {
                i11 = i12;
            }
        }
        return i11;
    }

    static float j(float f11, float f12, float f13, int i11) {
        return i11 > 0 ? f12 + (f13 / 2.0f) : f11;
    }
}
