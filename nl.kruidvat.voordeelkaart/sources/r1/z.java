package r1;

import android.graphics.Bitmap;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import t1.d;
import t1.e;

/* JADX INFO: compiled from: OpenGlRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public class z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Thread f64416c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected EGLConfig f64420g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected Surface f64422i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final AtomicBoolean f64414a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Map<Surface, t1.g> f64415b = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected EGLDisplay f64417d = EGL14.EGL_NO_DISPLAY;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected EGLContext f64418e = EGL14.EGL_NO_CONTEXT;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int[] f64419f = t1.d.f70334a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected EGLSurface f64421h = EGL14.EGL_NO_SURFACE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected Map<d.e, d.f> f64423j = Collections.EMPTY_MAP;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected d.f f64424k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected d.e f64425l = d.e.UNKNOWN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f64426m = -1;

    private void a(int i11) {
        GLES20.glActiveTexture(33984);
        t1.d.g("glActiveTexture");
        GLES20.glBindTexture(36197, i11);
        t1.d.g("glBindTexture");
    }

    private void b(b1.f0 f0Var, e.a aVar) {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.f64417d = eGLDisplayEglGetDisplay;
        if (Objects.equals(eGLDisplayEglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            throw new IllegalStateException("Unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(this.f64417d, iArr, 0, iArr, 1)) {
            this.f64417d = EGL14.EGL_NO_DISPLAY;
            throw new IllegalStateException("Unable to initialize EGL14");
        }
        if (aVar != null) {
            aVar.c(iArr[0] + "." + iArr[1]);
        }
        int i11 = f0Var.d() ? 10 : 8;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.f64417d, new int[]{12324, i11, 12323, i11, 12322, i11, 12321, f0Var.d() ? 2 : 8, 12325, 0, 12326, 0, 12352, f0Var.d() ? 64 : 4, 12610, f0Var.d() ? -1 : 1, 12339, 5, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            throw new IllegalStateException("Unable to find a suitable EGLConfig");
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.f64417d, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, f0Var.d() ? 3 : 2, 12344}, 0);
        t1.d.f("eglCreateContext");
        this.f64420g = eGLConfig;
        this.f64418e = eGLContextEglCreateContext;
        int[] iArr2 = new int[1];
        EGL14.eglQueryContext(this.f64417d, eGLContextEglCreateContext, 12440, iArr2, 0);
        Log.d("OpenGlRenderer", "EGLContext created, client version " + iArr2[0]);
    }

    private void d() {
        EGLDisplay eGLDisplay = this.f64417d;
        EGLConfig eGLConfig = this.f64420g;
        Objects.requireNonNull(eGLConfig);
        this.f64421h = t1.d.n(eGLDisplay, eGLConfig, 1, 1);
    }

    private n7.c<String, String> e(b1.f0 f0Var) {
        t1.d.i(this.f64414a, false);
        try {
            b(f0Var, null);
            d();
            i(this.f64421h);
            String strGlGetString = GLES20.glGetString(7939);
            String strEglQueryString = EGL14.eglQueryString(this.f64417d, 12373);
            if (strGlGetString == null) {
                strGlGetString = "";
            }
            if (strEglQueryString == null) {
                strEglQueryString = "";
            }
            return new n7.c<>(strGlGetString, strEglQueryString);
        } catch (IllegalStateException e11) {
            b1.y0.m("OpenGlRenderer", "Failed to get GL or EGL extensions: " + e11.getMessage(), e11);
            return new n7.c<>("", "");
        } finally {
            l();
        }
    }

    private void l() {
        Iterator<d.f> it = this.f64423j.values().iterator();
        while (it.hasNext()) {
            it.next().b();
        }
        this.f64423j = Collections.EMPTY_MAP;
        this.f64424k = null;
        if (!Objects.equals(this.f64417d, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = this.f64417d;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            for (t1.g gVar : this.f64415b.values()) {
                if (!Objects.equals(gVar.a(), EGL14.EGL_NO_SURFACE) && !EGL14.eglDestroySurface(this.f64417d, gVar.a())) {
                    t1.d.e("eglDestroySurface");
                }
            }
            this.f64415b.clear();
            if (!Objects.equals(this.f64421h, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f64417d, this.f64421h);
                this.f64421h = EGL14.EGL_NO_SURFACE;
            }
            if (!Objects.equals(this.f64418e, EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext(this.f64417d, this.f64418e);
                this.f64418e = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.f64417d);
            this.f64417d = EGL14.EGL_NO_DISPLAY;
        }
        this.f64420g = null;
        this.f64426m = -1;
        this.f64425l = d.e.UNKNOWN;
        this.f64422i = null;
        this.f64416c = null;
    }

    private void q(ByteBuffer byteBuffer, Size size, float[] fArr) {
        n7.g.b(byteBuffer.capacity() == (size.getWidth() * size.getHeight()) * 4, "ByteBuffer capacity is not equal to width * height * 4.");
        n7.g.b(byteBuffer.isDirect(), "ByteBuffer is not direct.");
        int iU = t1.d.u();
        GLES20.glActiveTexture(33985);
        t1.d.g("glActiveTexture");
        GLES20.glBindTexture(3553, iU);
        t1.d.g("glBindTexture");
        GLES20.glTexImage2D(3553, 0, 6407, size.getWidth(), size.getHeight(), 0, 6407, 5121, null);
        t1.d.g("glTexImage2D");
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        int iT = t1.d.t();
        GLES20.glBindFramebuffer(36160, iT);
        t1.d.g("glBindFramebuffer");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, iU, 0);
        t1.d.g("glFramebufferTexture2D");
        GLES20.glActiveTexture(33984);
        t1.d.g("glActiveTexture");
        GLES20.glBindTexture(36197, this.f64426m);
        t1.d.g("glBindTexture");
        this.f64422i = null;
        GLES20.glViewport(0, 0, size.getWidth(), size.getHeight());
        GLES20.glScissor(0, 0, size.getWidth(), size.getHeight());
        d.f fVar = (d.f) n7.g.g(this.f64424k);
        if (fVar instanceof d.g) {
            ((d.g) fVar).h(fArr);
        }
        GLES20.glDrawArrays(5, 0, 4);
        t1.d.g("glDrawArrays");
        GLES20.glReadPixels(0, 0, size.getWidth(), size.getHeight(), 6408, 5121, byteBuffer);
        t1.d.g("glReadPixels");
        GLES20.glBindFramebuffer(36160, 0);
        t1.d.s(iU);
        t1.d.r(iT);
        a(this.f64426m);
    }

    protected t1.g c(Surface surface) {
        try {
            EGLDisplay eGLDisplay = this.f64417d;
            EGLConfig eGLConfig = this.f64420g;
            Objects.requireNonNull(eGLConfig);
            EGLSurface eGLSurfaceQ = t1.d.q(eGLDisplay, eGLConfig, surface, this.f64419f);
            Size sizeX = t1.d.x(this.f64417d, eGLSurfaceQ);
            return t1.g.d(eGLSurfaceQ, sizeX.getWidth(), sizeX.getHeight());
        } catch (IllegalArgumentException | IllegalStateException e11) {
            b1.y0.m("OpenGlRenderer", "Failed to create EGL surface: " + e11.getMessage(), e11);
            return null;
        }
    }

    protected t1.g f(Surface surface) {
        n7.g.j(this.f64415b.containsKey(surface), "The surface is not registered.");
        t1.g gVar = this.f64415b.get(surface);
        Objects.requireNonNull(gVar);
        return gVar;
    }

    public int g() {
        t1.d.i(this.f64414a, true);
        t1.d.h(this.f64416c);
        return this.f64426m;
    }

    public t1.e h(b1.f0 f0Var, Map<d.e, c0> map) throws Throwable {
        t1.d.i(this.f64414a, false);
        e.a aVarA = t1.e.a();
        try {
            if (f0Var.d()) {
                n7.c<String, String> cVarE = e(f0Var);
                String str = (String) n7.g.g(cVarE.f51498a);
                String str2 = (String) n7.g.g(cVarE.f51499b);
                if (!str.contains("GL_EXT_YUV_target")) {
                    b1.y0.l("OpenGlRenderer", "Device does not support GL_EXT_YUV_target. Fallback to SDR.");
                    f0Var = b1.f0.f9409d;
                }
                this.f64419f = t1.d.k(str2, f0Var);
                aVarA.d(str);
                aVarA.b(str2);
            }
            b(f0Var, aVarA);
            d();
            i(this.f64421h);
            aVarA.e(t1.d.w());
            this.f64423j = t1.d.o(f0Var, map);
            int iP = t1.d.p();
            this.f64426m = iP;
            s(iP);
            this.f64416c = Thread.currentThread();
            this.f64414a.set(true);
            return aVarA.a();
        } catch (IllegalArgumentException e11) {
            e = e11;
            l();
            throw e;
        } catch (IllegalStateException e12) {
            e = e12;
            l();
            throw e;
        }
    }

    protected void i(EGLSurface eGLSurface) {
        n7.g.g(this.f64417d);
        n7.g.g(this.f64418e);
        if (!EGL14.eglMakeCurrent(this.f64417d, eGLSurface, eGLSurface, this.f64418e)) {
            throw new IllegalStateException("eglMakeCurrent failed");
        }
    }

    public void j(Surface surface) {
        t1.d.i(this.f64414a, true);
        t1.d.h(this.f64416c);
        if (this.f64415b.containsKey(surface)) {
            return;
        }
        this.f64415b.put(surface, t1.d.f70345l);
    }

    public void k() {
        if (this.f64414a.getAndSet(false)) {
            t1.d.h(this.f64416c);
            l();
        }
    }

    protected void m(Surface surface, boolean z11) {
        if (this.f64422i == surface) {
            this.f64422i = null;
            i(this.f64421h);
        }
        t1.g gVarRemove = z11 ? this.f64415b.remove(surface) : this.f64415b.put(surface, t1.d.f70345l);
        if (gVarRemove == null || gVarRemove == t1.d.f70345l) {
            return;
        }
        try {
            EGL14.eglDestroySurface(this.f64417d, gVarRemove.a());
        } catch (RuntimeException e11) {
            b1.y0.m("OpenGlRenderer", "Failed to destroy EGL surface: " + e11.getMessage(), e11);
        }
    }

    public void n(long j11, float[] fArr, Surface surface) {
        t1.d.i(this.f64414a, true);
        t1.d.h(this.f64416c);
        t1.g gVarF = f(surface);
        if (gVarF == t1.d.f70345l) {
            gVarF = c(surface);
            if (gVarF == null) {
                return;
            } else {
                this.f64415b.put(surface, gVarF);
            }
        }
        if (surface != this.f64422i) {
            i(gVarF.a());
            this.f64422i = surface;
            GLES20.glViewport(0, 0, gVarF.c(), gVarF.b());
            GLES20.glScissor(0, 0, gVarF.c(), gVarF.b());
        }
        d.f fVar = (d.f) n7.g.g(this.f64424k);
        if (fVar instanceof d.g) {
            ((d.g) fVar).h(fArr);
        }
        GLES20.glDrawArrays(5, 0, 4);
        t1.d.g("glDrawArrays");
        EGLExt.eglPresentationTimeANDROID(this.f64417d, gVarF.a(), j11);
        if (EGL14.eglSwapBuffers(this.f64417d, gVarF.a())) {
            return;
        }
        b1.y0.l("OpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        m(surface, false);
    }

    public void o(d.e eVar) {
        t1.d.i(this.f64414a, true);
        t1.d.h(this.f64416c);
        if (this.f64425l != eVar) {
            this.f64425l = eVar;
            s(this.f64426m);
        }
    }

    public Bitmap p(Size size, float[] fArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(size.getWidth() * size.getHeight() * 4);
        q(byteBufferAllocateDirect, size, fArr);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), Bitmap.Config.ARGB_8888);
        byteBufferAllocateDirect.rewind();
        ImageProcessingUtil.j(bitmapCreateBitmap, byteBufferAllocateDirect, size.getWidth() * 4);
        return bitmapCreateBitmap;
    }

    public void r(Surface surface) {
        t1.d.i(this.f64414a, true);
        t1.d.h(this.f64416c);
        m(surface, true);
    }

    protected void s(int i11) {
        d.f fVar = this.f64423j.get(this.f64425l);
        if (fVar == null) {
            throw new IllegalStateException("Unable to configure program for input format: " + this.f64425l);
        }
        if (this.f64424k != fVar) {
            this.f64424k = fVar;
            fVar.f();
            Log.d("OpenGlRenderer", "Using program for input format " + this.f64425l + ": " + this.f64424k);
        }
        a(i11);
    }
}
