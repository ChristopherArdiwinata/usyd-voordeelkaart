package com.modiface.mfecommon.utils;

/* JADX INFO: loaded from: classes4.dex */
public class MFEPoint {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f20717x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f20718y;

    public MFEPoint(float f11, float f12) {
        this.f20717x = f11;
        this.f20718y = f12;
    }

    public String toString() {
        return this.f20717x + ", " + this.f20718y;
    }

    public MFEPoint() {
        this(0.0f, 0.0f);
    }
}
