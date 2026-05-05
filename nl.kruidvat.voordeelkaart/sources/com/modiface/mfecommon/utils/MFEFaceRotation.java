package com.modiface.mfecommon.utils;

/* JADX INFO: loaded from: classes4.dex */
public class MFEFaceRotation {
    public float pitch;
    public float roll;
    public float yaw;

    public MFEFaceRotation(float f11, float f12, float f13) {
        this.pitch = f11;
        this.yaw = f12;
        this.roll = f13;
    }

    public MFEFaceRotation() {
        this(0.0f, 0.0f, 0.0f);
    }
}
