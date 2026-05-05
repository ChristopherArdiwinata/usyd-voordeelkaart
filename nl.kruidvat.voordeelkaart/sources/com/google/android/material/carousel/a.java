package com.google.android.material.carousel;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: Arrangement.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f17414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f17415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f17416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f17417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f17418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f17419f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f17420g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final float f17421h;

    public a(int i11, float f11, float f12, float f13, int i12, float f14, int i13, float f15, int i14, float f16) {
        this.f17414a = i11;
        this.f17415b = h7.a.a(f11, f12, f13);
        this.f17416c = i12;
        this.f17418e = f14;
        this.f17417d = i13;
        this.f17419f = f15;
        this.f17420g = i14;
        d(f16, f12, f13, f15);
        this.f17421h = b(f15);
    }

    private float a(float f11, int i11, float f12, int i12, int i13) {
        if (i11 <= 0) {
            f12 = 0.0f;
        }
        float f13 = i12 / 2.0f;
        return (f11 - ((i11 + f13) * f12)) / (i13 + f13);
    }

    private float b(float f11) {
        if (g()) {
            return Math.abs(f11 - this.f17419f) * this.f17414a;
        }
        return Float.MAX_VALUE;
    }

    public static a c(float f11, float f12, float f13, float f14, @NonNull int[] iArr, float f15, @NonNull int[] iArr2, float f16, @NonNull int[] iArr3) {
        a aVar = null;
        int i11 = 1;
        for (int i12 : iArr3) {
            int length = iArr2.length;
            int i13 = 0;
            while (i13 < length) {
                int i14 = iArr2[i13];
                int length2 = iArr.length;
                int i15 = 0;
                while (i15 < length2) {
                    int i16 = length;
                    int i17 = i13;
                    int i18 = i11;
                    int i19 = length2;
                    int i21 = i15;
                    a aVar2 = new a(i18, f12, f13, f14, iArr[i15], f15, i14, f16, i12, f11);
                    if (aVar == null || aVar2.f17421h < aVar.f17421h) {
                        if (aVar2.f17421h == 0.0f) {
                            return aVar2;
                        }
                        aVar = aVar2;
                    }
                    int i22 = i18 + 1;
                    i15 = i21 + 1;
                    i13 = i17;
                    i11 = i22;
                    length = i16;
                    length2 = i19;
                }
                i13++;
                i11 = i11;
                length = length;
            }
        }
        return aVar;
    }

    private void d(float f11, float f12, float f13, float f14) {
        float f15 = f11 - f();
        int i11 = this.f17416c;
        if (i11 > 0 && f15 > 0.0f) {
            float f16 = this.f17415b;
            this.f17415b = f16 + Math.min(f15 / i11, f13 - f16);
        } else if (i11 > 0 && f15 < 0.0f) {
            float f17 = this.f17415b;
            this.f17415b = f17 + Math.max(f15 / i11, f12 - f17);
        }
        int i12 = this.f17416c;
        float f18 = i12 > 0 ? this.f17415b : 0.0f;
        this.f17415b = f18;
        float fA = a(f11, i12, f18, this.f17417d, this.f17420g);
        this.f17419f = fA;
        float f19 = (this.f17415b + fA) / 2.0f;
        this.f17418e = f19;
        int i13 = this.f17417d;
        if (i13 <= 0 || fA == f14) {
            return;
        }
        float f21 = (f14 - fA) * this.f17420g;
        float fMin = Math.min(Math.abs(f21), f19 * 0.1f * i13);
        if (f21 > 0.0f) {
            this.f17418e -= fMin / this.f17417d;
            this.f17419f += fMin / this.f17420g;
        } else {
            this.f17418e += fMin / this.f17417d;
            this.f17419f -= fMin / this.f17420g;
        }
    }

    private float f() {
        return (this.f17419f * this.f17420g) + (this.f17418e * this.f17417d) + (this.f17415b * this.f17416c);
    }

    private boolean g() {
        int i11 = this.f17420g;
        if (i11 <= 0 || this.f17416c <= 0 || this.f17417d <= 0) {
            return i11 <= 0 || this.f17416c <= 0 || this.f17419f > this.f17415b;
        }
        float f11 = this.f17419f;
        float f12 = this.f17418e;
        return f11 > f12 && f12 > this.f17415b;
    }

    int e() {
        return this.f17416c + this.f17417d + this.f17420g;
    }

    @NonNull
    public String toString() {
        return "Arrangement [priority=" + this.f17414a + ", smallCount=" + this.f17416c + ", smallSize=" + this.f17415b + ", mediumCount=" + this.f17417d + ", mediumSize=" + this.f17418e + ", largeCount=" + this.f17420g + ", largeSize=" + this.f17419f + ", cost=" + this.f17421h + "]";
    }
}
