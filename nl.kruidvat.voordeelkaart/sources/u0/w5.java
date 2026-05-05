package u0;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.ZslDisablerQuirk;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.w;
import i1.g1;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: ZslControlImpl.java */
/* JADX INFO: loaded from: classes.dex */
final class w5 implements s5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v0.b0 f74785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f74786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final q1.d f74787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f74788d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f74789e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f74790f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f74791g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    androidx.camera.core.r f74792h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DeferrableSurface f74793i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    b f74794j;

    /* JADX INFO: compiled from: ZslControlImpl.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ImageWriter f74797a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicBoolean f74798b = new AtomicBoolean(true);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Executor f74799c;

        b(Executor executor) {
            this.f74799c = executor;
        }

        public void b() {
            this.f74798b.set(false);
        }

        public boolean c(final androidx.camera.core.o oVar) {
            ImageWriter imageWriter;
            Image imageY = oVar.y();
            if (this.f74798b.get() && (imageWriter = this.f74797a) != null && imageY != null) {
                try {
                    n1.a.d(imageWriter, imageY);
                    n1.a.e(this.f74797a, new ImageWriter.OnImageReleasedListener() { // from class: u0.x5
                        @Override // android.media.ImageWriter.OnImageReleasedListener
                        public final void onImageReleased(ImageWriter imageWriter2) {
                            oVar.close();
                        }
                    }, this.f74799c);
                    return true;
                } catch (IllegalStateException e11) {
                    b1.y0.c("ZslControlImpl", "enqueueImageToImageWriter throws IllegalStateException = " + e11.getMessage());
                }
            }
            return false;
        }

        public void d(ImageWriter imageWriter) {
            if (this.f74798b.get()) {
                if (this.f74797a != null) {
                    b1.y0.l("ZslControlImpl", "ImageWriter already existed in the ImageWriter holder. Closing the previous one.");
                    this.f74797a.close();
                }
                this.f74797a = imageWriter;
            }
        }

        public void e() {
            b();
            ImageWriter imageWriter = this.f74797a;
            if (imageWriter != null) {
                imageWriter.close();
            }
        }
    }

    w5(v0.b0 b0Var, Executor executor) {
        this.f74790f = false;
        this.f74791g = false;
        this.f74785a = b0Var;
        this.f74786b = executor;
        this.f74790f = y5.a(b0Var, 4);
        this.f74791g = androidx.camera.camera2.internal.compat.quirk.b.b(ZslDisablerQuirk.class) != null;
        this.f74787c = new q1.d(3, new q1.b() { // from class: u0.t5
            @Override // q1.b
            public final void a(Object obj) {
                ((androidx.camera.core.o) obj).close();
            }
        });
    }

    public static /* synthetic */ void i(w5 w5Var, i1.g1 g1Var) {
        w5Var.getClass();
        try {
            androidx.camera.core.o oVarA = g1Var.a();
            if (oVarA != null) {
                w5Var.f74787c.d(oVarA);
            }
        } catch (IllegalStateException e11) {
            b1.y0.c("ZslControlImpl", "Failed to acquire latest image IllegalStateException = " + e11.getMessage());
        }
    }

    public static /* synthetic */ void j(androidx.camera.core.r rVar, b bVar) {
        rVar.l();
        bVar.e();
    }

    private void k() {
        androidx.camera.core.r rVar = this.f74792h;
        if (rVar != null) {
            rVar.f();
            this.f74792h = null;
        }
        b bVar = this.f74794j;
        if (bVar != null) {
            bVar.b();
            this.f74794j = null;
        }
        l();
        DeferrableSurface deferrableSurface = this.f74793i;
        if (deferrableSurface != null) {
            deferrableSurface.d();
            this.f74793i = null;
        }
    }

    private void l() {
        q1.d dVar = this.f74787c;
        while (!dVar.c()) {
            dVar.a().close();
        }
    }

    private Map<Integer, Size> m(v0.b0 b0Var) {
        StreamConfigurationMap streamConfigurationMap;
        try {
            streamConfigurationMap = (StreamConfigurationMap) b0Var.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        } catch (AssertionError e11) {
            b1.y0.c("ZslControlImpl", "Failed to retrieve StreamConfigurationMap, error = " + e11.getMessage());
            streamConfigurationMap = null;
        }
        if (streamConfigurationMap == null || streamConfigurationMap.getInputFormats() == null) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        for (int i11 : streamConfigurationMap.getInputFormats()) {
            Size[] inputSizes = streamConfigurationMap.getInputSizes(i11);
            if (inputSizes != null) {
                Arrays.sort(inputSizes, new j1.d(true));
                map.put(Integer.valueOf(i11), inputSizes[0]);
            }
        }
        return map;
    }

    private boolean n(v0.b0 b0Var, int i11) {
        int[] validOutputFormatsForInput;
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) b0Var.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null || (validOutputFormatsForInput = streamConfigurationMap.getValidOutputFormatsForInput(i11)) == null) {
            return false;
        }
        for (int i12 : validOutputFormatsForInput) {
            if (i12 == 256) {
                return true;
            }
        }
        return false;
    }

    @Override // u0.s5
    public void a() {
        k();
    }

    @Override // u0.s5
    public void b(w.b bVar) {
        k();
        if (this.f74788d) {
            bVar.y(1);
            return;
        }
        if (this.f74791g) {
            bVar.y(1);
            return;
        }
        Map<Integer, Size> mapM = m(this.f74785a);
        if (!this.f74790f || mapM.isEmpty() || !mapM.containsKey(34) || !n(this.f74785a, 34)) {
            bVar.y(1);
            return;
        }
        Size size = mapM.get(34);
        androidx.camera.core.q qVar = new androidx.camera.core.q(size.getWidth(), size.getHeight(), 34, 9);
        final androidx.camera.core.r rVar = new androidx.camera.core.r(qVar);
        Surface surface = rVar.getSurface();
        Objects.requireNonNull(surface);
        i1.h1 h1Var = new i1.h1(surface, new Size(rVar.c(), rVar.b()), 34);
        final b bVar2 = new b(this.f74786b);
        this.f74792h = rVar;
        this.f74793i = h1Var;
        this.f74794j = bVar2;
        rVar.h(new g1.a() { // from class: u0.u5
            @Override // i1.g1.a
            public final void a(i1.g1 g1Var) {
                w5.i(this.f74766a, g1Var);
            }
        }, k1.a.c());
        h1Var.k().h(new Runnable() { // from class: u0.v5
            @Override // java.lang.Runnable
            public final void run() {
                w5.j(rVar, bVar2);
            }
        }, this.f74786b);
        bVar.l(h1Var);
        bVar.e(qVar.o());
        bVar.k(new a(bVar2));
        bVar.u(new InputConfiguration(rVar.c(), rVar.b(), rVar.e()));
    }

    @Override // u0.s5
    public boolean c() {
        return this.f74788d;
    }

    @Override // u0.s5
    public void d(boolean z11) {
        this.f74789e = z11;
    }

    @Override // u0.s5
    public void e(boolean z11) {
        if (this.f74788d != z11 && z11) {
            l();
        }
        this.f74788d = z11;
    }

    @Override // u0.s5
    public androidx.camera.core.o f() {
        try {
            return this.f74787c.a();
        } catch (NoSuchElementException unused) {
            b1.y0.c("ZslControlImpl", "dequeueImageFromBuffer no such element");
            return null;
        }
    }

    @Override // u0.s5
    public boolean g(androidx.camera.core.o oVar) {
        b bVar = this.f74794j;
        if (bVar != null) {
            return bVar.c(oVar);
        }
        return false;
    }

    @Override // u0.s5
    public boolean h() {
        return this.f74789e;
    }

    /* JADX INFO: compiled from: ZslControlImpl.java */
    class a extends CameraCaptureSession.StateCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f74795a;

        a(b bVar) {
            this.f74795a = bVar;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            Surface inputSurface = cameraCaptureSession.getInputSurface();
            if (inputSurface != null) {
                this.f74795a.d(n1.a.c(inputSurface, 1));
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        }
    }
}
