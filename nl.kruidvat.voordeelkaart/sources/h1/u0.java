package h1;

import android.graphics.Bitmap;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.core.util.Consumer;
import b1.p0;
import h1.b0;
import h1.f0;
import h1.j;
import h1.u0;
import h1.y;
import i1.d2;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ProcessingNode.java */
/* JADX INFO: loaded from: classes.dex */
public class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Executor f33517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final r1.y f33518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CameraCharacteristics f33519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    y f33520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f33521e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private r1.a0<b, r1.b0<androidx.camera.core.o>> f33522f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private r1.a0<b0.a, r1.b0<byte[]>> f33523g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private r1.a0<j.b, r1.b0<byte[]>> f33524h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private r1.a0<f0.a, p0.i> f33525i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private r1.a0<r1.b0<byte[]>, r1.b0<Bitmap>> f33526j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private r1.a0<r1.b0<androidx.camera.core.o>, androidx.camera.core.o> f33527k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private r1.a0<r1.b0<byte[]>, r1.b0<androidx.camera.core.o>> f33528l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private r1.a0<r1.b0<androidx.camera.core.o>, Bitmap> f33529m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private r1.a0<r1.b0<Bitmap>, r1.b0<Bitmap>> f33530n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final d2 f33531o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f33532p;

    /* JADX INFO: compiled from: ProcessingNode.java */
    static abstract class a {
        a() {
        }

        static a e(int i11, List<Integer> list) {
            return new g(new r1.u(), new r1.u(), i11, list);
        }

        abstract r1.u<b> a();

        abstract int b();

        abstract List<Integer> c();

        abstract r1.u<b> d();
    }

    /* JADX INFO: compiled from: ProcessingNode.java */
    static abstract class b {
        b() {
        }

        static b c(v0 v0Var, androidx.camera.core.o oVar) {
            return new h(v0Var, oVar);
        }

        abstract androidx.camera.core.o a();

        abstract v0 b();
    }

    u0(Executor executor, CameraCharacteristics cameraCharacteristics, r1.y yVar) {
        this(executor, cameraCharacteristics, yVar, androidx.camera.core.internal.compat.quirk.a.c());
    }

    public static /* synthetic */ void b(final u0 u0Var, final b bVar) {
        u0Var.getClass();
        if (bVar.b().l()) {
            bVar.a().close();
        } else {
            u0Var.f33517a.execute(new Runnable() { // from class: h1.p0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f33502a.k(bVar);
                }
            });
        }
    }

    public static /* synthetic */ void d(final u0 u0Var, final b bVar) {
        u0Var.getClass();
        if (!bVar.b().l()) {
            u0Var.f33517a.execute(new Runnable() { // from class: h1.o0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f33499a.m(bVar);
                }
            });
        } else {
            b1.y0.l("ProcessingNode", "The postview image is closed due to request aborted");
            bVar.a().close();
        }
    }

    private r1.b0<byte[]> i(r1.b0<byte[]> b0Var, int i11) throws ImageCaptureException {
        n7.g.i(ImageUtil.h(b0Var.e()));
        r1.b0<Bitmap> b0VarApply = this.f33526j.apply(b0Var);
        r1.a0<r1.b0<Bitmap>, r1.b0<Bitmap>> a0Var = this.f33530n;
        if (a0Var != null) {
            b0VarApply = a0Var.apply(b0VarApply);
        }
        return this.f33524h.apply(j.b.c(b0VarApply, i11));
    }

    private p0.i o(r1.b0<androidx.camera.core.o> b0Var, p0.h hVar, int i11) throws ImageCaptureException {
        r1.b0<byte[]> b0VarApply = this.f33523g.apply(b0.a.c(b0Var, i11));
        if (b0VarApply.i() || this.f33530n != null) {
            b0VarApply = i(b0VarApply, i11);
        }
        r1.a0<f0.a, p0.i> a0Var = this.f33525i;
        Objects.requireNonNull(hVar);
        return a0Var.apply(f0.a.c(b0VarApply, hVar));
    }

    private p0.i p(r1.b0<androidx.camera.core.o> b0Var, p0.h hVar) throws ImageCaptureException {
        if (this.f33520d == null) {
            if (this.f33519c == null) {
                throw new ImageCaptureException(0, "CameraCharacteristics is null, DngCreator cannot be created", null);
            }
            if (b0Var.a().f() == null) {
                throw new ImageCaptureException(0, "CameraCaptureResult is null, DngCreator cannot be created", null);
            }
            CameraCharacteristics cameraCharacteristics = this.f33519c;
            Objects.requireNonNull(cameraCharacteristics);
            CaptureResult captureResultF = b0Var.a().f();
            Objects.requireNonNull(captureResultF);
            this.f33520d = new y(cameraCharacteristics, captureResultF);
        }
        y yVar = this.f33520d;
        androidx.camera.core.o oVarC = b0Var.c();
        int iF = b0Var.f();
        Objects.requireNonNull(hVar);
        return yVar.apply(y.a.d(oVarC, iF, hVar));
    }

    private void q(final v0 v0Var, final ImageCaptureException imageCaptureException) {
        k1.a.d().execute(new Runnable() { // from class: h1.t0
            @Override // java.lang.Runnable
            public final void run() {
                v0Var.u(imageCaptureException);
            }
        });
    }

    androidx.camera.core.o j(b bVar) throws ImageCaptureException {
        v0 v0VarB = bVar.b();
        r1.b0<androidx.camera.core.o> b0VarApply = this.f33522f.apply(bVar);
        List<Integer> listC = this.f33521e.c();
        n7.g.a(!listC.isEmpty());
        int iIntValue = listC.get(0).intValue();
        if ((b0VarApply.e() == 35 || this.f33530n != null || this.f33532p) && iIntValue == 256) {
            r1.b0<byte[]> b0VarApply2 = this.f33523g.apply(b0.a.c(b0VarApply, v0VarB.c()));
            if (this.f33530n != null) {
                b0VarApply2 = i(b0VarApply2, v0VarB.c());
            }
            b0VarApply = this.f33528l.apply(b0VarApply2);
        }
        androidx.camera.core.o oVarApply = this.f33527k.apply(b0VarApply);
        if (listC.size() > 1) {
            v0VarB.k().t(oVarApply.getFormat(), true);
        }
        return oVarApply;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(b bVar) {
        final v0 v0VarB = bVar.b();
        try {
            boolean z11 = true;
            if (this.f33521e.c().size() <= 1) {
                z11 = false;
            }
            if (bVar.b().m()) {
                final androidx.camera.core.o oVarJ = j(bVar);
                k1.a.d().execute(new Runnable() { // from class: h1.q0
                    @Override // java.lang.Runnable
                    public final void run() {
                        v0VarB.q(oVarJ);
                    }
                });
                return;
            }
            final p0.i iVarL = l(bVar);
            if (z11 && !v0VarB.k().r()) {
                return;
            }
            k1.a.d().execute(new Runnable() { // from class: h1.r0
                @Override // java.lang.Runnable
                public final void run() {
                    v0VarB.r(iVarL);
                }
            });
        } catch (ImageCaptureException e11) {
            q(v0VarB, e11);
        } catch (OutOfMemoryError e12) {
            q(v0VarB, new ImageCaptureException(0, "Processing failed due to low memory.", e12));
        } catch (RuntimeException e13) {
            q(v0VarB, new ImageCaptureException(0, "Processing failed.", e13));
        }
    }

    p0.i l(b bVar) throws ImageCaptureException {
        List<Integer> listC = this.f33521e.c();
        n7.g.a(!listC.isEmpty());
        Integer num = listC.get(0);
        int iIntValue = num.intValue();
        n7.g.b(ImageUtil.h(iIntValue) || ImageUtil.i(iIntValue), String.format("On-disk capture only support JPEG and JPEG/R and RAW output formats. Output format: %s", num));
        v0 v0VarB = bVar.b();
        v0VarB.d();
        n7.g.b(false, "OutputFileOptions cannot be empty");
        r1.b0<androidx.camera.core.o> b0VarApply = this.f33522f.apply(bVar);
        if (listC.size() <= 1) {
            if (iIntValue != 32) {
                p0.h hVarD = v0VarB.d();
                Objects.requireNonNull(hVarD);
                return o(b0VarApply, hVarD, v0VarB.c());
            }
            p0.h hVarD2 = v0VarB.d();
            Objects.requireNonNull(hVarD2);
            return p(b0VarApply, hVarD2);
        }
        v0VarB.d();
        n7.g.b(false, "The number of OutputFileOptions for simultaneous capture should be at least two");
        if (b0VarApply.e() != 32) {
            p0.h hVarG = v0VarB.g();
            Objects.requireNonNull(hVarG);
            p0.i iVarO = o(b0VarApply, hVarG, v0VarB.c());
            v0VarB.k().t(256, true);
            return iVarO;
        }
        p0.h hVarD3 = v0VarB.d();
        Objects.requireNonNull(hVarD3);
        p0.i iVarP = p(b0VarApply, hVarD3);
        v0VarB.k().t(32, true);
        return iVarP;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(b bVar) {
        final v0 v0VarB = bVar.b();
        try {
            r1.b0<androidx.camera.core.o> b0VarApply = this.f33522f.apply(bVar);
            int iE = b0VarApply.e();
            n7.g.b(iE == 35 || iE == 256 || iE == 4101, String.format("Postview only supports to convert YUV, JPEG and JPEG_R format image to the postview output bitmap. Image format: %s", Integer.valueOf(iE)));
            final Bitmap bitmapApply = this.f33529m.apply(b0VarApply);
            k1.a.d().execute(new Runnable() { // from class: h1.s0
                @Override // java.lang.Runnable
                public final void run() {
                    v0VarB.t(bitmapApply);
                }
            });
        } catch (Exception e11) {
            bVar.a().close();
            b1.y0.d("ProcessingNode", "process postview input packet failed.", e11);
        }
    }

    public Void r(a aVar) {
        this.f33521e = aVar;
        aVar.a().a(new Consumer() { // from class: h1.m0
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                u0.b(this.f33495a, (u0.b) obj);
            }
        });
        aVar.d().a(new Consumer() { // from class: h1.n0
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                u0.d(this.f33497a, (u0.b) obj);
            }
        });
        this.f33522f = new l0();
        this.f33523g = new b0(this.f33531o);
        this.f33526j = new e0();
        this.f33524h = new j();
        this.f33525i = new f0();
        this.f33527k = new h0();
        this.f33529m = new a0();
        if (aVar.b() == 35 || this.f33518b != null || this.f33532p) {
            this.f33528l = new g0();
        }
        r1.y yVar = this.f33518b;
        if (yVar == null) {
            return null;
        }
        this.f33530n = new k(yVar);
        return null;
    }

    u0(Executor executor, CameraCharacteristics cameraCharacteristics, r1.y yVar, d2 d2Var) {
        if (androidx.camera.core.internal.compat.quirk.a.b(LowMemoryQuirk.class) != null) {
            this.f33517a = k1.a.f(executor);
        } else {
            this.f33517a = executor;
        }
        this.f33518b = yVar;
        this.f33519c = cameraCharacteristics;
        this.f33531o = d2Var;
        this.f33532p = d2Var.a(IncorrectJpegMetadataQuirk.class);
    }

    public void n() {
    }
}
