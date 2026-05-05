package com.modiface.mfecommon.utils;

/* JADX INFO: loaded from: classes4.dex */
public class MFEFaceBox {
    public float bottom;
    public float left;
    public float right;
    public float top;

    public MFEFaceBox(float f11, float f12, float f13, float f14) {
        this.top = f11;
        this.left = f12;
        this.bottom = f13;
        this.right = f14;
    }

    public MFEFaceBox() {
        this(0.0f, 0.0f, 0.0f, 0.0f);
    }
}
