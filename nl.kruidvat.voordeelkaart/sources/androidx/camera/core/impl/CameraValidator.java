package androidx.camera.core.impl;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import b1.s;
import b1.y0;
import i1.q0;

/* JADX INFO: loaded from: classes.dex */
public final class CameraValidator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b1.s f3878a = new s.a().b(2).a();

    public static class CameraIdListIncorrectException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f3879a;

        public CameraIdListIncorrectException(String str, int i11, Throwable th2) {
            super(str, th2);
            this.f3879a = i11;
        }

        public int a() {
            return this.f3879a;
        }
    }

    private static class a {
        static int a(Context context) {
            return context.getDeviceId();
        }
    }

    public static void a(Context context, q0 q0Var, b1.s sVar) throws CameraIdListIncorrectException {
        Integer numD;
        if (Build.VERSION.SDK_INT >= 34 && a.a(context) != 0) {
            y0.a("CameraValidator", "Virtual device with ID: " + a.a(context) + " has " + q0Var.m().size() + " cameras. Skipping validation.");
            return;
        }
        IllegalArgumentException e11 = null;
        if (sVar != null) {
            try {
                numD = sVar.d();
                if (numD == null) {
                    y0.l("CameraValidator", "No lens facing info in the availableCamerasSelector, don't verify the camera lens facing.");
                    return;
                }
            } catch (IllegalStateException e12) {
                y0.d("CameraValidator", "Cannot get lens facing from the availableCamerasSelector don't verify the camera lens facing.", e12);
                return;
            }
        } else {
            numD = null;
        }
        y0.a("CameraValidator", "Verifying camera lens facing on " + Build.DEVICE + ", lensFacingInteger: " + numD);
        PackageManager packageManager = context.getPackageManager();
        int i11 = 0;
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera") && (sVar == null || numD.intValue() == 1)) {
                b1.s.f9510d.g(q0Var.m());
                i11 = 1;
            }
        } catch (IllegalArgumentException e13) {
            e11 = e13;
            y0.m("CameraValidator", "Camera LENS_FACING_BACK verification failed", e11);
        }
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera.front") && (sVar == null || numD.intValue() == 0)) {
                b1.s.f9509c.g(q0Var.m());
                i11++;
            }
        } catch (IllegalArgumentException e14) {
            e11 = e14;
            y0.m("CameraValidator", "Camera LENS_FACING_FRONT verification failed", e11);
        }
        try {
            f3878a.g(q0Var.m());
            y0.a("CameraValidator", "Found a LENS_FACING_EXTERNAL camera");
            i11++;
        } catch (IllegalArgumentException unused) {
        }
        if (e11 == null) {
            return;
        }
        y0.c("CameraValidator", "Camera LensFacing verification failed, existing cameras: " + q0Var.m());
        throw new CameraIdListIncorrectException("Expected camera missing from device.", i11, e11);
    }
}
