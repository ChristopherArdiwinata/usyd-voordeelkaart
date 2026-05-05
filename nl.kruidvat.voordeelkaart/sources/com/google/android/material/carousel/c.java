package com.google.android.material.carousel;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: CarouselStrategy.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f17425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f17426b;

    /* JADX INFO: compiled from: CarouselStrategy.java */
    enum a {
        CONTAINED,
        UNCONTAINED
    }

    static int[] a(int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr2[i11] = iArr[i11] * 2;
        }
        return iArr2;
    }

    public static float b(float f11, float f12, float f13) {
        return 1.0f - ((f11 - f13) / (f12 - f13));
    }

    public float c() {
        return this.f17426b;
    }

    public float d() {
        return this.f17425a;
    }

    a e() {
        return a.CONTAINED;
    }

    void f(Context context) {
        float fH = this.f17425a;
        if (fH <= 0.0f) {
            fH = d.h(context);
        }
        this.f17425a = fH;
        float fG = this.f17426b;
        if (fG <= 0.0f) {
            fG = d.g(context);
        }
        this.f17426b = fG;
    }

    @NonNull
    public abstract e g(@NonNull bs.a aVar, @NonNull View view);

    public abstract boolean h(@NonNull bs.a aVar, int i11);
}
