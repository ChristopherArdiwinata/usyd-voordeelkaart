package com.modiface.mfecommon.camera;

/* JADX INFO: loaded from: classes4.dex */
public class MFEAndroidCameraParameters {
    public static final int HINT_SIZE_MAX = -1;
    public static final int HINT_SIZE_SCREEN = 0;
    public boolean isFrontCamera = true;
    public boolean isContinuousAutoFocusOn = true;
    public CameraRotation cameraRotation = CameraRotation.ROTATE_0;
    public boolean shouldZoomIn = false;
    int hintWidth = 0;
    int hintHeight = 0;

    public enum CameraRotation {
        ROTATE_0,
        ROTATE_90,
        ROTATE_180,
        ROTATE_270
    }

    public void setHintSize(int i11, int i12) {
        if ((i11 <= 0 && i11 != 0 && i11 != -1) || (i12 <= 0 && i12 != 0 && i12 != -1)) {
            throw new IllegalArgumentException("invalid value(s) for setting hint size in MFEAndroidCameraParameters");
        }
        this.hintWidth = i11;
        this.hintHeight = i12;
    }
}
