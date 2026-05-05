package com.modiface.mfecommon.camera;

import android.graphics.Matrix;
import android.hardware.Camera;
import com.modiface.mfecommon.camera.MFEAndroidCameraParameters;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20635a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f20636b;

        static {
            int[] iArr = new int[b.values().length];
            f20636b = iArr;
            try {
                iArr[b.ROTATE0_FLIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20636b[b.ROTATE90_NOFLIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20636b[b.ROTATE90_FLIP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20636b[b.ROTATE180_NOFLIP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20636b[b.ROTATE180_FLIP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20636b[b.ROTATE270_NOFLIP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f20636b[b.ROTATE270_FLIP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr2 = new int[MFEAndroidCameraParameters.CameraRotation.values().length];
            f20635a = iArr2;
            try {
                iArr2[MFEAndroidCameraParameters.CameraRotation.ROTATE_90.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f20635a[MFEAndroidCameraParameters.CameraRotation.ROTATE_180.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f20635a[MFEAndroidCameraParameters.CameraRotation.ROTATE_270.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f20635a[MFEAndroidCameraParameters.CameraRotation.ROTATE_0.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public static Integer a(boolean z11) {
        int numberOfCameras = Camera.getNumberOfCameras();
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        for (int i11 = 0; i11 < numberOfCameras; i11++) {
            Camera.getCameraInfo(i11, cameraInfo);
            if (cameraInfo.facing == z11) {
                return Integer.valueOf(i11);
            }
        }
        return null;
    }

    public static b a(boolean z11, int i11, MFEAndroidCameraParameters.CameraRotation cameraRotation) {
        int i12;
        b bVar = z11 ? b.ROTATE270_FLIP : b.ROTATE0_NOFLIP;
        if (cameraRotation == null) {
            cameraRotation = MFEAndroidCameraParameters.CameraRotation.ROTATE_0;
        }
        try {
            Integer numA = a(z11);
            if (numA == null) {
                return bVar;
            }
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            Camera.getCameraInfo(numA.intValue(), cameraInfo);
            if (cameraInfo.facing == 1) {
                i12 = (cameraInfo.orientation + i11) % 360;
            } else {
                i12 = ((360 - cameraInfo.orientation) + i11) % 360;
            }
            int i13 = a.f20635a[cameraRotation.ordinal()];
            if (i13 == 1) {
                i12 = (i12 + 90) % 360;
            } else if (i13 == 2) {
                i12 = (i12 + 180) % 360;
            } else if (i13 == 3) {
                i12 = (i12 + 270) % 360;
            }
            if (cameraInfo.facing == 1) {
                if (i12 == 0) {
                    return b.ROTATE0_FLIP;
                }
                if (i12 == 90) {
                    return b.ROTATE90_FLIP;
                }
                if (i12 == 180) {
                    return b.ROTATE180_FLIP;
                }
                if (i12 != 270) {
                    return b.ROTATE270_FLIP;
                }
                return b.ROTATE270_FLIP;
            }
            if (i12 == 0) {
                return b.ROTATE0_NOFLIP;
            }
            if (i12 == 90) {
                return b.ROTATE90_NOFLIP;
            }
            if (i12 == 180) {
                return b.ROTATE180_NOFLIP;
            }
            if (i12 != 270) {
                return b.ROTATE0_NOFLIP;
            }
            return b.ROTATE270_NOFLIP;
        } catch (Exception unused) {
            if (z11) {
                return b.ROTATE270_FLIP;
            }
            return b.ROTATE0_NOFLIP;
        }
    }

    public static Camera.Size a(int i11, int i12, int i13, Camera.Parameters parameters) {
        List<Camera.Size> supportedPreviewSizes;
        double d11;
        int i14;
        int i15;
        int i16 = i11;
        int i17 = i12;
        boolean z11 = i16 <= 0 || i17 <= 0;
        if (i13 > 0 && !z11) {
            if (i16 > i17) {
                if (i16 > i13) {
                    i17 = (int) ((i17 / i16) * i13);
                    i16 = i13;
                }
            } else if (i17 > i13) {
                i16 = (int) ((i16 / i17) * i13);
                i17 = i13;
            }
        }
        double d12 = i16;
        double dMax = d12 / ((double) Math.max(1, i17));
        Camera.Size size = null;
        if (parameters != null && (supportedPreviewSizes = parameters.getSupportedPreviewSizes()) != null) {
            double d13 = Double.MAX_VALUE;
            for (Camera.Size size2 : supportedPreviewSizes) {
                if (size2 == null || (i14 = size2.width) <= 0 || (i15 = size2.height) <= 0) {
                    d11 = dMax;
                    dMax = d11;
                } else {
                    d11 = dMax;
                    double dAbs = z11 ? 1.0d / ((double) (i14 * i15)) : (Math.abs((((double) i14) / ((double) i15)) - d11) / d11) + Math.abs(((double) (size2.width - i16)) / d12) + Math.abs(((double) (size2.height - i17)) / ((double) i17));
                    if (size2.width % 4 == 0 && size2.height % 4 == 0 && dAbs < d13) {
                        dMax = d11;
                        size = size2;
                        d13 = dAbs;
                    } else {
                        dMax = d11;
                    }
                }
            }
        }
        return size;
    }

    public static Matrix a(b bVar) {
        if (bVar == null) {
            bVar = b.ROTATE0_NOFLIP;
        }
        Matrix matrix = new Matrix();
        switch (a.f20636b[bVar.ordinal()]) {
            case 1:
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 2:
                matrix.postRotate(-90.0f);
                break;
            case 3:
                matrix.postScale(-1.0f, 1.0f);
                matrix.postRotate(-90.0f);
                break;
            case 4:
                matrix.postRotate(-180.0f);
                break;
            case 5:
                matrix.postScale(-1.0f, 1.0f);
                matrix.postRotate(-180.0f);
                break;
            case 6:
                matrix.postRotate(-270.0f);
                break;
            case 7:
                matrix.postScale(-1.0f, 1.0f);
                matrix.postRotate(-270.0f);
                break;
        }
        return matrix;
    }
}
