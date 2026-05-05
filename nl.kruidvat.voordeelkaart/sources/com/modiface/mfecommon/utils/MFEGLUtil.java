package com.modiface.mfecommon.utils;

import android.content.Context;
import android.content.pm.FeatureInfo;
import android.content.pm.PackageManager;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.text.TextUtils;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class MFEGLUtil {
    public static boolean DoCheckGLError = false;
    public static final int EmptyGLId = 0;
    public static final float[] untransformedVertices = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
    public static final float[] untransformedTextureCoordinates = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};

    private enum a {
        SUCCESS(12288),
        NOT_INITIALIZED(12289),
        BAD_ACCESS(12290),
        BAD_ALLOC(12291),
        BAD_ATTRIBUTE(12292),
        BAD_CONTEXT(12294),
        BAD_CONFIG(12293),
        BAD_CURRENT_SURFACE(12295),
        BAD_DISPLAY(12296),
        BAD_SURFACE(12301),
        BAD_MATCH(12297),
        BAD_PARAMETERS(12300),
        BAD_NATIVE_PIXMAP(12298),
        BAD_NATIVE_WINDOW(12299),
        CONTEXT_LOST(12302);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f20708a;

        a(int i11) {
            this.f20708a = i11;
        }
    }

    private enum b {
        NO_ERROR(0),
        INVALID_ENUM(1280),
        INVALID_VALUE(1281),
        INVALID_OPERATION(1282),
        INVALID_FRAMEBUFFER_OPERATION(1286),
        OUT_OF_MEMORY(1285);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f20716a;

        b(int i11) {
            this.f20716a = i11;
        }
    }

    public static void assertOnGLError() {
        b bVar;
        if (DoCheckGLError) {
            int iGlGetError = GLES20.glGetError();
            b[] bVarArrValues = b.values();
            int length = bVarArrValues.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    bVar = null;
                    break;
                }
                bVar = bVarArrValues[i11];
                if (iGlGetError == bVar.f20716a) {
                    break;
                } else {
                    i11++;
                }
            }
            if (bVar != b.NO_ERROR) {
                throw new RuntimeException("GL error with code: " + (bVar != null ? bVar.name() : "UNKNOWN") + " (" + Integer.toHexString(iGlGetError) + ")");
            }
        }
    }

    public static Throwable getEGLError() {
        a aVar;
        int iEglGetError = EGL14.eglGetError();
        a[] aVarArrValues = a.values();
        int length = aVarArrValues.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                aVar = null;
                break;
            }
            aVar = aVarArrValues[i11];
            if (iEglGetError == aVar.f20708a) {
                break;
            }
            i11++;
        }
        if (aVar == a.SUCCESS) {
            return null;
        }
        return new Throwable("EGL error with code: " + (aVar != null ? aVar.name() : "UNKNOWN") + " (" + Integer.toHexString(iEglGetError) + ")");
    }

    public static Throwable getErrorForGLCode(int i11) {
        return getErrorForGLCode(i11, -1, null);
    }

    public static int getGLESMajorVersion(@NonNull Context context) {
        FeatureInfo[] systemAvailableFeatures;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null && (systemAvailableFeatures = packageManager.getSystemAvailableFeatures()) != null && systemAvailableFeatures.length > 0) {
            for (FeatureInfo featureInfo : systemAvailableFeatures) {
                if (featureInfo.name == null) {
                    int i11 = featureInfo.reqGlEsVersion;
                    if (i11 != 0) {
                        return (i11 & (-65536)) >> 16;
                    }
                    return 1;
                }
            }
        }
        return 1;
    }

    public static Throwable getGLError() {
        return getErrorForGLCode(GLES20.glGetError());
    }

    public static boolean isGLES3Supported(@NonNull Context context) {
        return getGLESMajorVersion(context) >= 3;
    }

    public static Throwable getErrorForGLCode(int i11, int i12, String str) {
        b bVar;
        String str2;
        b[] bVarArrValues = b.values();
        int length = bVarArrValues.length;
        int i13 = 0;
        while (true) {
            if (i13 >= length) {
                bVar = null;
                break;
            }
            bVar = bVarArrValues[i13];
            if (i11 == bVar.f20716a) {
                break;
            }
            i13++;
        }
        if (bVar == b.NO_ERROR) {
            return null;
        }
        String strName = bVar != null ? bVar.name() : "UNKNOWN";
        if (i12 >= 0) {
            str2 = " at line " + i12;
        } else {
            str2 = "";
        }
        if (TextUtils.isEmpty(str)) {
            str = "(no message)";
        }
        return new Throwable("GL error with code " + strName + " (0x" + Integer.toHexString(i11) + ")" + str2 + " with message: " + str);
    }
}
