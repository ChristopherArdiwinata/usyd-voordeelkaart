package com.modiface.mfecommon.utils;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.util.Log;
import java.util.HashSet;

/* JADX INFO: loaded from: classes4.dex */
class m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f20793e = "MFESharedEGLContext";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private EGLDisplay f20794a = EGL14.EGL_NO_DISPLAY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EGLContext f20795b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f20796c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HashSet<g> f20797d = new HashSet<>();

    m() {
    }

    EGLContext a(g gVar) {
        EGLContext eGLContext;
        if (gVar == null) {
            throw new IllegalArgumentException("cannot have null calling thread in getContext() of SharedEGLContext");
        }
        synchronized (this.f20796c) {
            try {
                EGLContext eGLContext2 = this.f20795b;
                if (eGLContext2 == null || eGLContext2 == EGL14.EGL_NO_CONTEXT) {
                    this.f20797d.clear();
                    a();
                }
                this.f20797d.add(gVar);
                eGLContext = this.f20795b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return eGLContext;
    }

    void b(g gVar) {
        if (gVar == null) {
            throw new IllegalArgumentException("cannot have null calling thread in onThreadContextReleased() of SharedEGLContext");
        }
        synchronized (this.f20796c) {
            try {
                this.f20797d.remove(gVar);
                if (this.f20797d.isEmpty()) {
                    b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void finalize() throws Throwable {
        synchronized (this.f20796c) {
            this.f20797d.clear();
            b();
        }
        super.finalize();
    }

    private void b() {
        EGLDisplay eGLDisplay = this.f20794a;
        EGLContext eGLContext = this.f20795b;
        EGLDisplay eGLDisplay2 = EGL14.EGL_NO_DISPLAY;
        this.f20794a = eGLDisplay2;
        this.f20795b = null;
        if (eGLDisplay == null || eGLDisplay == eGLDisplay2) {
            return;
        }
        if (eGLContext != null && eGLContext != EGL14.EGL_NO_CONTEXT && !EGL14.eglDestroyContext(eGLDisplay, eGLContext)) {
            Log.e(f20793e, "eglDestroyContext failed with error: " + EGL14.eglGetError() + ", display:" + eGLDisplay + ", context: " + eGLContext);
        }
        EGL14.eglTerminate(eGLDisplay);
    }

    private void a() {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.f20794a = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            Log.e(f20793e, "failed to initialize gl context: eglGetDisplay failed");
            return;
        }
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, new int[1], 0, new int[1], 0)) {
            Log.e(f20793e, "failed to initialize gl context: eglInitialize failed");
            return;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.f20794a, new int[]{12352, 4, 12339, 1, 12322, 8, 12323, 8, 12324, 8, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            Log.e(f20793e, "failed to initialize shared gl context: eglChooseConfig failed");
            return;
        }
        this.f20795b = EGL14.eglCreateContext(this.f20794a, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
    }
}
