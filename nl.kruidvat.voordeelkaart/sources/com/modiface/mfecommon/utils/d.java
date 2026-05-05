package com.modiface.mfecommon.utils;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f20742c = "MFEEGLSurface";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private EGLDisplay f20743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EGLSurface f20744b;

    public d() {
        this(null);
    }

    public void a() {
        EGLDisplay eGLDisplay = this.f20743a;
        if (eGLDisplay == null || eGLDisplay == EGL14.EGL_NO_DISPLAY) {
            return;
        }
        EGLSurface eGLSurface = this.f20744b;
        if (eGLSurface != null && eGLSurface != EGL14.EGL_NO_SURFACE) {
            EGL14.eglDestroySurface(eGLDisplay, eGLSurface);
            this.f20744b = EGL14.EGL_NO_SURFACE;
        }
        EGL14.eglTerminate(this.f20743a);
        this.f20743a = EGL14.EGL_NO_DISPLAY;
    }

    public EGLSurface b() {
        return this.f20744b;
    }

    public void finalize() throws Throwable {
        a();
        super.finalize();
    }

    public d(Object obj) {
        this(obj, false);
    }

    public d(Object obj, boolean z11) {
        this.f20743a = EGL14.EGL_NO_DISPLAY;
        this.f20744b = EGL14.EGL_NO_SURFACE;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.f20743a = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay != null && eGLDisplayEglGetDisplay != EGL14.EGL_NO_DISPLAY) {
            if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, new int[1], 0, new int[1], 0)) {
                Log.e(f20742c, "failed to initialize egl surface: eglInitialize failed");
                return;
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            if (!EGL14.eglChooseConfig(this.f20743a, z11 ? new int[]{12352, 4, 12339, 1, 12322, 8, 12323, 8, 12324, 8, 12610, 1, 12344} : new int[]{12352, 4, 12339, 1, 12322, 8, 12323, 8, 12324, 8, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
                Log.e(f20742c, "failed to initialize egl surface: eglChooseConfig failed");
                return;
            }
            EGLConfig eGLConfig = eGLConfigArr[0];
            if (obj != null) {
                try {
                    EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(this.f20743a, eGLConfig, obj, new int[]{12344}, 0);
                    this.f20744b = eGLSurfaceEglCreateWindowSurface;
                    if (eGLSurfaceEglCreateWindowSurface == null || eGLSurfaceEglCreateWindowSurface == EGL14.EGL_NO_SURFACE) {
                        Log.e(f20742c, "failed to initialize egl surface: eglCreateWindowSurface failed with error: " + EGL14.eglGetError());
                        return;
                    }
                    return;
                } catch (IllegalArgumentException e11) {
                    Log.e(f20742c, "failed to initialize egl surface: eglCreateWindowSurface failed ", e11);
                    return;
                }
            }
            try {
                EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(this.f20743a, eGLConfig, new int[]{12375, 1, 12374, 1, 12344}, 0);
                this.f20744b = eGLSurfaceEglCreatePbufferSurface;
                if (eGLSurfaceEglCreatePbufferSurface == null || eGLSurfaceEglCreatePbufferSurface == EGL14.EGL_NO_SURFACE) {
                    Log.e(f20742c, "failed to initialize egl surface: eglCreatePbufferSurface failed with error: " + EGL14.eglGetError());
                    return;
                }
                return;
            } catch (IllegalArgumentException e12) {
                Log.e(f20742c, "failed to initialize egl surface: eglCreatePbufferSurface failed", e12);
                return;
            }
        }
        Log.e(f20742c, "failed to initialize egl surface: eglGetDisplay failed");
    }
}
