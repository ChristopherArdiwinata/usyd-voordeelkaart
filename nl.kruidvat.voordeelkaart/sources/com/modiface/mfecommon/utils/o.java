package com.modiface.mfecommon.utils;

/* JADX INFO: loaded from: classes4.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f20799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f20800b;

    public o(float f11, float f12) {
        this.f20799a = f11;
        this.f20800b = f12;
    }

    public boolean a(float f11, float f12) {
        return this.f20799a == f11 && this.f20800b == f12;
    }

    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return true;
        }
        if (obj == null || !(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return a(oVar.f20799a, oVar.f20800b);
    }

    public o() {
        this(0.0f, 0.0f);
    }
}
