package com.google.android.material.bottomappbar;

import androidx.annotation.NonNull;
import qs.g;
import qs.n;

/* JADX INFO: compiled from: BottomAppBarTopEdgeTreatment.java */
/* JADX INFO: loaded from: classes4.dex */
public class b extends g implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f17199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f17200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f17201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f17202d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f17203e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f17204f = -1.0f;

    public b(float f11, float f12, float f13) {
        this.f17200b = f11;
        this.f17199a = f12;
        l(f13);
        this.f17203e = 0.0f;
    }

    @Override // qs.g
    public void b(float f11, float f12, float f13, @NonNull n nVar) {
        float f14;
        float f15;
        float f16 = this.f17201c;
        if (f16 == 0.0f) {
            nVar.m(f11, 0.0f);
            return;
        }
        float f17 = ((this.f17200b * 2.0f) + f16) / 2.0f;
        float f18 = f13 * this.f17199a;
        float f19 = f12 + this.f17203e;
        float f21 = (this.f17202d * f13) + ((1.0f - f13) * f17);
        if (f21 / f17 >= 1.0f) {
            nVar.m(f11, 0.0f);
            return;
        }
        float f22 = this.f17204f;
        float f23 = f22 * f13;
        boolean z11 = f22 == -1.0f || Math.abs((f22 * 2.0f) - f16) < 0.1f;
        if (z11) {
            f14 = f21;
            f15 = 0.0f;
        } else {
            f15 = 1.75f;
            f14 = 0.0f;
        }
        float f24 = f17 + f18;
        float f25 = f14 + f18;
        float fSqrt = (float) Math.sqrt((f24 * f24) - (f25 * f25));
        float f26 = f19 - fSqrt;
        float f27 = f19 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan(fSqrt / f25));
        float f28 = (90.0f - degrees) + f15;
        nVar.m(f26, 0.0f);
        float f29 = f26 - f18;
        float f31 = f26 + f18;
        float f32 = f18 * 2.0f;
        nVar.a(f29, 0.0f, f31, f32, 270.0f, degrees);
        if (z11) {
            nVar.a(f19 - f17, (-f17) - f14, f19 + f17, f17 - f14, 180.0f - f28, (f28 * 2.0f) - 180.0f);
        } else {
            float f33 = this.f17200b;
            float f34 = f23 * 2.0f;
            float f35 = f33 + f34;
            float f36 = f19 - f17;
            nVar.a(f36, -(f23 + f33), f35 + f36, f33 + f23, 180.0f - f28, ((f28 * 2.0f) - 180.0f) / 2.0f);
            float f37 = f19 + f17;
            float f38 = this.f17200b;
            nVar.m(f37 - ((f38 / 2.0f) + f23), f38 + f23);
            float f39 = this.f17200b;
            nVar.a(f37 - (f34 + f39), -(f23 + f39), f37, f39 + f23, 90.0f, f28 - 90.0f);
        }
        nVar.a(f27 - f18, 0.0f, f27 + f18, f32, 270.0f - degrees, degrees);
        nVar.m(f11, 0.0f);
    }

    float c() {
        return this.f17202d;
    }

    public float d() {
        return this.f17204f;
    }

    float e() {
        return this.f17200b;
    }

    float i() {
        return this.f17199a;
    }

    public float j() {
        return this.f17201c;
    }

    public float k() {
        return this.f17203e;
    }

    void l(float f11) {
        if (f11 < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.f17202d = f11;
    }

    public void m(float f11) {
        this.f17204f = f11;
    }

    void n(float f11) {
        this.f17200b = f11;
    }

    void o(float f11) {
        this.f17199a = f11;
    }

    public void p(float f11) {
        this.f17201c = f11;
    }

    void q(float f11) {
        this.f17203e = f11;
    }
}
