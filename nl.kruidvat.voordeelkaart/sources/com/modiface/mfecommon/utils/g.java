package com.modiface.mfecommon.utils;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.os.Handler;
import android.util.Log;
import android.view.Surface;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class g extends p {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f20749l = "MFEGLThread";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private EGLDisplay f20750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private EGLContext f20751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private EGLConfig f20752f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private EGLSurface f20753g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private EGLSurface f20754h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f20755i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f20756j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected boolean f20757k;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ EGLContext f20758a;

        a(EGLContext eGLContext) {
            this.f20758a = eGLContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.a(this.f20758a);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.c();
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f20761a;

        c(Runnable runnable) {
            this.f20761a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = this.f20761a;
            if (runnable != null) {
                runnable.run();
            }
            g.this.c();
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ EGLContext f20763a;

        d(EGLContext eGLContext) {
            this.f20763a = eGLContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.a(this.f20763a);
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f20765a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f20766b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f20767c;

        e(ArrayList arrayList, Object obj, AtomicBoolean atomicBoolean) {
            this.f20765a = arrayList;
            this.f20766b = obj;
            this.f20767c = atomicBoolean;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable eGLError;
            if (g.this.f20750d == null || g.this.f20750d == EGL14.EGL_NO_DISPLAY) {
                return;
            }
            g gVar = g.this;
            boolean z11 = false;
            gVar.f20757k = false;
            EGLDisplay eGLDisplay = gVar.f20750d;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            Throwable eGLError2 = MFEGLUtil.getEGLError();
            if (eGLError2 != null) {
                this.f20765a.add(eGLError2);
            }
            g.this.f20754h = EGL14.EGL_NO_SURFACE;
            g.this.f20755i = true;
            if (g.this.f20753g != null && g.this.f20753g != EGL14.EGL_NO_SURFACE) {
                if (!EGL14.eglDestroySurface(g.this.f20750d, g.this.f20753g) && (eGLError = MFEGLUtil.getEGLError()) != null) {
                    this.f20765a.add(eGLError);
                }
                g.this.f20753g = EGL14.EGL_NO_SURFACE;
            }
            if (this.f20766b != null) {
                int[] iArr = {12344};
                try {
                    g gVar2 = g.this;
                    gVar2.f20753g = EGL14.eglCreateWindowSurface(gVar2.f20750d, g.this.f20752f, this.f20766b, iArr, 0);
                    if (g.this.f20753g == null || g.this.f20753g == EGL14.EGL_NO_SURFACE) {
                        Throwable eGLError3 = MFEGLUtil.getEGLError();
                        if (eGLError3 != null) {
                            this.f20765a.add(eGLError3);
                            return;
                        }
                        return;
                    }
                } catch (IllegalArgumentException unused) {
                    Throwable eGLError4 = MFEGLUtil.getEGLError();
                    if (eGLError4 != null) {
                        this.f20765a.add(eGLError4);
                        return;
                    }
                    return;
                }
            } else {
                try {
                    g gVar3 = g.this;
                    gVar3.f20753g = EGL14.eglCreatePbufferSurface(gVar3.f20750d, g.this.f20752f, new int[]{12375, 1, 12374, 1, 12344}, 0);
                    if (g.this.f20753g == null || g.this.f20753g == EGL14.EGL_NO_SURFACE) {
                        Throwable eGLError5 = MFEGLUtil.getEGLError();
                        if (eGLError5 != null) {
                            this.f20765a.add(eGLError5);
                            return;
                        }
                        return;
                    }
                    z11 = true;
                } catch (IllegalArgumentException e11) {
                    this.f20765a.add(new Throwable("eglCreatePbufferSurface failed in setSurface() in MFEGLThread", e11));
                    return;
                }
            }
            g gVar4 = g.this;
            gVar4.f20757k = EGL14.eglMakeCurrent(gVar4.f20750d, g.this.f20753g, g.this.f20753g, g.this.f20751e);
            g gVar5 = g.this;
            if (gVar5.f20757k) {
                gVar5.f20754h = gVar5.f20753g;
                g.this.f20755i = z11;
                this.f20767c.set(true);
            } else {
                this.f20765a.add(new Throwable("failed to make current with new surface in setSurface() in MFEGLThread"));
                g.this.f20754h = EGL14.EGL_NO_SURFACE;
                g.this.f20755i = true;
            }
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f20769a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f20770b;

        f(Runnable runnable, Runnable runnable2) {
            this.f20769a = runnable;
            this.f20770b = runnable2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.this.f20757k) {
                this.f20769a.run();
                return;
            }
            Runnable runnable = this.f20770b;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    /* JADX INFO: renamed from: com.modiface.mfecommon.utils.g$g, reason: collision with other inner class name */
    private final class RunnableC0281g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f20772a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Runnable f20773b;

        /* synthetic */ RunnableC0281g(g gVar, Runnable runnable, a aVar) {
            this(runnable);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.this.f20757k) {
                this.f20773b.run();
                this.f20772a = true;
            }
        }

        private RunnableC0281g(Runnable runnable) {
            this.f20772a = false;
            this.f20773b = runnable;
        }
    }

    public g(String str, EGLContext eGLContext, boolean z11) {
        super(str);
        this.f20750d = EGL14.EGL_NO_DISPLAY;
        this.f20751e = EGL14.EGL_NO_CONTEXT;
        this.f20752f = null;
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        this.f20753g = eGLSurface;
        this.f20754h = eGLSurface;
        this.f20755i = true;
        this.f20757k = false;
        this.f20756j = z11;
        this.f20803b.postAtFrontOfQueue(new a(eGLContext));
    }

    public void e() {
        EGLSurface eGLSurface;
        if (!this.f20757k || (eGLSurface = this.f20754h) == null || eGLSurface == EGL14.EGL_NO_SURFACE) {
            return;
        }
        EGL14.eglSwapBuffers(this.f20750d, eGLSurface);
    }

    public void c(Runnable runnable) {
        b((Runnable) new c(runnable), true);
    }

    public boolean d() {
        return this.f20757k;
    }

    public void b(EGLContext eGLContext) {
        Handler handler = this.f20803b;
        if (handler != null) {
            handler.postAtFrontOfQueue(new d(eGLContext));
        }
    }

    public boolean c(Runnable runnable, boolean z11) {
        return a(runnable, null, z11);
    }

    public boolean d(Runnable runnable) {
        return a(runnable, null, false);
    }

    public boolean e(Runnable runnable) {
        if (runnable != null) {
            RunnableC0281g runnableC0281g = new RunnableC0281g(this, runnable, null);
            return b(runnableC0281g) && runnableC0281g.f20772a;
        }
        throw new IllegalArgumentException("cannot run null runnable in runOnGLThreadSync in MFEGLThread");
    }

    @Override // com.modiface.mfecommon.utils.p
    public void a() {
        b(new b());
        super.a();
    }

    protected void c() {
        this.f20757k = false;
        EGLDisplay eGLDisplay = this.f20750d;
        if (eGLDisplay == null || eGLDisplay == EGL14.EGL_NO_DISPLAY) {
            return;
        }
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
        EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
        this.f20754h = eGLSurface2;
        this.f20755i = true;
        EGLSurface eGLSurface3 = this.f20753g;
        if (eGLSurface3 != null && eGLSurface3 != eGLSurface2) {
            EGL14.eglDestroySurface(this.f20750d, eGLSurface3);
            this.f20753g = EGL14.EGL_NO_SURFACE;
        }
        EGLContext eGLContext = this.f20751e;
        if (eGLContext != null && eGLContext != EGL14.EGL_NO_CONTEXT) {
            if (!EGL14.eglDestroyContext(this.f20750d, eGLContext)) {
                Log.e(f20749l, "eglDestroyContext failed with error: " + EGL14.eglGetError() + ", display:" + this.f20750d + ", context: " + this.f20751e);
            }
            this.f20751e = EGL14.EGL_NO_CONTEXT;
        }
        EGL14.eglTerminate(this.f20750d);
        this.f20750d = EGL14.EGL_NO_DISPLAY;
    }

    public boolean a(Object obj, ArrayList<Throwable> arrayList) {
        if (obj != null && !(obj instanceof Surface) && !(obj instanceof SurfaceTexture)) {
            throw new IllegalArgumentException("cannot set surface with an non-null surface that is not instance of android.view.Surface or android.graphics.SurfaceTexture in MFEGLThread");
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        b(new e(arrayList, obj, atomicBoolean));
        return atomicBoolean.get();
    }

    public boolean a(EGLSurface eGLSurface, boolean z11) {
        boolean z12;
        EGLContext eGLContext;
        if (eGLSurface == null || eGLSurface == EGL14.EGL_NO_SURFACE) {
            eGLSurface = this.f20753g;
            z11 = true;
            z12 = true;
        } else {
            z12 = false;
        }
        EGLDisplay eGLDisplay = this.f20750d;
        if (eGLDisplay == null || eGLDisplay == EGL14.EGL_NO_DISPLAY || (eGLContext = this.f20751e) == null || eGLContext == EGL14.EGL_NO_CONTEXT) {
            return false;
        }
        if (this.f20754h == eGLSurface) {
            return !z12;
        }
        boolean zEglMakeCurrent = EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLContext);
        this.f20757k = zEglMakeCurrent;
        if (!zEglMakeCurrent) {
            Log.e(f20749l, "failed to make current in makeCurrent() in MFEGLThread");
            this.f20754h = EGL14.EGL_NO_SURFACE;
            this.f20755i = true;
            return false;
        }
        this.f20754h = eGLSurface;
        this.f20755i = z11;
        return !z12;
    }

    public void a(long j11) {
        EGLSurface eGLSurface = this.f20754h;
        if (eGLSurface == EGL14.EGL_NO_SURFACE || this.f20755i) {
            return;
        }
        EGLExt.eglPresentationTimeANDROID(this.f20750d, eGLSurface, j11);
    }

    public boolean a(Runnable runnable, Runnable runnable2) {
        return a(runnable, runnable2, false);
    }

    public boolean a(Runnable runnable, Runnable runnable2, boolean z11) {
        if (runnable != null) {
            return a(new f(runnable, runnable2), z11);
        }
        throw new IllegalArgumentException("cannot run null runnable in runOnGLThreadAsync in MFEGLThread");
    }

    protected void a(EGLContext eGLContext) {
        if (this.f20757k) {
            return;
        }
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.f20750d = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            Log.e(f20749l, "failed to initialize gl thread: eglGetDisplay failed");
            return;
        }
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, new int[1], 0, new int[1], 0)) {
            Log.e(f20749l, "failed to initialize gl thread: eglInitialize failed");
            return;
        }
        int[] iArr = {12352, 4, 12339, 1, 12322, 8, 12323, 8, 12324, 8, 12344};
        if (this.f20756j) {
            iArr = new int[]{12352, 4, 12339, 1, 12322, 8, 12323, 8, 12324, 8, 12610, 1, 12344};
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.f20750d, iArr, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            Log.e(f20749l, "failed to initialize gl thread: eglChooseConfig failed");
            return;
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        this.f20752f = eGLConfig;
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.f20750d, eGLConfig, eGLContext != null ? eGLContext : EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
        this.f20751e = eGLContextEglCreateContext;
        if (eGLContextEglCreateContext != null && eGLContextEglCreateContext != EGL14.EGL_NO_CONTEXT) {
            try {
                EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(this.f20750d, this.f20752f, new int[]{12375, 1, 12374, 1, 12344}, 0);
                this.f20753g = eGLSurfaceEglCreatePbufferSurface;
                if (eGLSurfaceEglCreatePbufferSurface != null && eGLSurfaceEglCreatePbufferSurface != EGL14.EGL_NO_SURFACE) {
                    boolean zEglMakeCurrent = EGL14.eglMakeCurrent(this.f20750d, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, this.f20751e);
                    this.f20757k = zEglMakeCurrent;
                    if (!zEglMakeCurrent) {
                        Log.e(f20749l, "failed to initialize gl thread: eglMakeCurrent failed");
                        this.f20754h = EGL14.EGL_NO_SURFACE;
                        this.f20755i = true;
                        return;
                    } else {
                        this.f20754h = this.f20753g;
                        this.f20755i = true;
                        return;
                    }
                }
                Log.e(f20749l, "failed to initialize gl thread, createWindowSurface failed with error: " + EGL14.eglGetError());
                return;
            } catch (IllegalArgumentException e11) {
                Log.e(f20749l, "failed to initialize gl thread, eglCreatePbufferSurface failed with exception: ", e11);
                return;
            }
        }
        Log.e(f20749l, "failed to initialize gl thread: eglCreateContext failed");
    }
}
