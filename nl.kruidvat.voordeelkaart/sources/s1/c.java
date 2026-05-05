package s1;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLExt;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import b1.e0;
import b1.f0;
import b1.n1;
import b1.y0;
import java.util.Map;
import r1.c0;
import r1.z;
import t1.d;

/* JADX INFO: compiled from: DualOpenGlRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends z {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f66909n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f66910o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final e0 f66911p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final e0 f66912q;

    public c(e0 e0Var, e0 e0Var2) {
        this.f66911p = e0Var;
        this.f66912q = e0Var2;
    }

    private static float[] u(Size size, Size size2, e0 e0Var) {
        float[] fArrL = t1.d.l();
        float[] fArrL2 = t1.d.l();
        float[] fArrL3 = t1.d.l();
        Matrix.scaleM(fArrL, 0, size.getWidth() / size2.getWidth(), size.getHeight() / size2.getHeight(), 1.0f);
        if (e0Var.c().f51498a.floatValue() != 0.0f || e0Var.c().f51499b.floatValue() != 0.0f) {
            Matrix.translateM(fArrL2, 0, e0Var.b().f51498a.floatValue() / e0Var.c().f51498a.floatValue(), e0Var.b().f51499b.floatValue() / e0Var.c().f51499b.floatValue(), 0.0f);
        }
        Matrix.multiplyMM(fArrL3, 0, fArrL, 0, fArrL2, 0);
        return fArrL3;
    }

    private void w(t1.g gVar, n1 n1Var, SurfaceTexture surfaceTexture, e0 e0Var, int i11, boolean z11) {
        s(i11);
        GLES20.glViewport(0, 0, gVar.c(), gVar.b());
        GLES20.glScissor(0, 0, gVar.c(), gVar.b());
        float[] fArr = new float[16];
        surfaceTexture.getTransformMatrix(fArr);
        float[] fArr2 = new float[16];
        n1Var.K(fArr2, fArr, z11);
        d.f fVar = (d.f) n7.g.g(this.f64424k);
        if (fVar instanceof d.g) {
            ((d.g) fVar).h(fArr2);
        }
        fVar.e(u(new Size((int) (gVar.c() * e0Var.c().f51498a.floatValue()), (int) (gVar.b() * e0Var.c().f51499b.floatValue())), new Size(gVar.c(), gVar.b()), e0Var));
        fVar.d(e0Var.a());
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        GLES20.glDrawArrays(5, 0, 4);
        t1.d.g("glDrawArrays");
        GLES20.glDisable(3042);
    }

    @Override // r1.z
    public t1.e h(f0 f0Var, Map<d.e, c0> map) throws Throwable {
        t1.e eVarH = super.h(f0Var, map);
        this.f66909n = t1.d.p();
        this.f66910o = t1.d.p();
        return eVarH;
    }

    @Override // r1.z
    public void k() {
        super.k();
        this.f66909n = -1;
        this.f66910o = -1;
    }

    public int t(boolean z11) {
        t1.d.i(this.f64414a, true);
        t1.d.h(this.f64416c);
        return z11 ? this.f66909n : this.f66910o;
    }

    public void v(long j11, Surface surface, n1 n1Var, SurfaceTexture surfaceTexture, SurfaceTexture surfaceTexture2) {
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
        t1.g gVar = gVarF;
        if (surface != this.f64422i) {
            i(gVar.a());
            this.f64422i = surface;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        w(gVar, n1Var, surfaceTexture, this.f66911p, this.f66909n, true);
        w(gVar, n1Var, surfaceTexture2, this.f66912q, this.f66910o, false);
        EGLExt.eglPresentationTimeANDROID(this.f64417d, gVar.a(), j11);
        if (EGL14.eglSwapBuffers(this.f64417d, gVar.a())) {
            return;
        }
        y0.l("DualOpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        m(surface, false);
    }
}
