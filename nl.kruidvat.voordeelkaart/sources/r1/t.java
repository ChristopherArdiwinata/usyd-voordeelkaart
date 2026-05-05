package r1;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import androidx.concurrent.futures.c;
import androidx.core.util.Consumer;
import b1.n1;
import b1.z1;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import t1.d;

/* JADX INFO: compiled from: DefaultSurfaceProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public class t implements r0, SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z f64376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final HandlerThread f64377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f64378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Handler f64379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f64380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float[] f64381f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float[] f64382g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Map<n1, Surface> f64383h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f64384i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f64385j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List<b> f64386k;

    /* JADX INFO: compiled from: DefaultSurfaceProcessor.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static p0.a<b1.f0, r0> f64387a = new p0.a() { // from class: r1.s
            @Override // p0.a
            public final Object apply(Object obj) {
                return new t((b1.f0) obj);
            }
        };

        public static r0 a(b1.f0 f0Var) {
            return f64387a.apply(f0Var);
        }
    }

    /* JADX INFO: compiled from: DefaultSurfaceProcessor.java */
    static abstract class b {
        b() {
        }

        static r1.a d(int i11, int i12, c.a<Void> aVar) {
            return new r1.a(i11, i12, aVar);
        }

        abstract c.a<Void> a();

        abstract int b();

        abstract int c();
    }

    t(b1.f0 f0Var) {
        this(f0Var, Collections.EMPTY_MAP);
    }

    public static /* synthetic */ void f(t tVar, z1 z1Var, SurfaceTexture surfaceTexture, Surface surface, z1.g gVar) {
        tVar.getClass();
        z1Var.l();
        surfaceTexture.setOnFrameAvailableListener(null);
        surfaceTexture.release();
        surface.release();
        tVar.f64384i--;
        tVar.r();
    }

    public static /* synthetic */ void g(t tVar) {
        tVar.f64385j = true;
        tVar.r();
    }

    public static /* synthetic */ void h(t tVar, b1.f0 f0Var, Map map, c.a aVar) throws Throwable {
        tVar.getClass();
        try {
            tVar.f64376a.h(f0Var, map);
            aVar.c(null);
        } catch (RuntimeException e11) {
            aVar.f(e11);
        }
    }

    public static /* synthetic */ Object i(final t tVar, int i11, int i12, final c.a aVar) {
        tVar.getClass();
        final r1.a aVarD = b.d(i11, i12, aVar);
        tVar.t(new Runnable() { // from class: r1.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f64303a.f64386k.add(aVarD);
            }
        }, new Runnable() { // from class: r1.i
            @Override // java.lang.Runnable
            public final void run() {
                aVar.f(new Exception("Failed to snapshot: OpenGLRenderer not ready."));
            }
        });
        return "DefaultSurfaceProcessor#snapshot";
    }

    public static /* synthetic */ void j(t tVar, z1 z1Var, z1.h hVar) {
        tVar.getClass();
        d.e eVar = d.e.DEFAULT;
        if (z1Var.o().d() && hVar.e()) {
            eVar = d.e.YUV;
        }
        tVar.f64376a.o(eVar);
    }

    public static /* synthetic */ void k(final t tVar, final n1 n1Var) {
        Surface surfaceU0 = n1Var.U0(tVar.f64378c, new Consumer() { // from class: r1.o
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                t.l(this.f64340a, n1Var, (n1.b) obj);
            }
        });
        tVar.f64376a.j(surfaceU0);
        tVar.f64383h.put(n1Var, surfaceU0);
    }

    public static /* synthetic */ void l(t tVar, n1 n1Var, n1.b bVar) {
        tVar.getClass();
        n1Var.close();
        Surface surfaceRemove = tVar.f64383h.remove(n1Var);
        if (surfaceRemove != null) {
            tVar.f64376a.r(surfaceRemove);
        }
    }

    public static /* synthetic */ Object m(final t tVar, final b1.f0 f0Var, final Map map, final c.a aVar) {
        tVar.getClass();
        tVar.s(new Runnable() { // from class: r1.r
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                t.h(this.f64369a, f0Var, map, aVar);
            }
        });
        return "Init GlRenderer";
    }

    public static /* synthetic */ void p(final t tVar, final z1 z1Var) {
        tVar.f64384i++;
        final SurfaceTexture surfaceTexture = new SurfaceTexture(tVar.f64376a.g());
        surfaceTexture.setDefaultBufferSize(z1Var.p().getWidth(), z1Var.p().getHeight());
        final Surface surface = new Surface(surfaceTexture);
        z1Var.u(tVar.f64378c, new z1.i() { // from class: r1.p
            @Override // b1.z1.i
            public final void a(z1.h hVar) {
                t.j(this.f64343a, z1Var, hVar);
            }
        });
        z1Var.t(surface, tVar.f64378c, new Consumer() { // from class: r1.q
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                t.f(this.f64347a, z1Var, surfaceTexture, surface, (z1.g) obj);
            }
        });
        surfaceTexture.setOnFrameAvailableListener(tVar, tVar.f64379d);
    }

    public static /* synthetic */ void q(t tVar, Runnable runnable, Runnable runnable2) {
        if (tVar.f64385j) {
            runnable.run();
        } else {
            runnable2.run();
        }
    }

    private void r() {
        if (this.f64385j && this.f64384i == 0) {
            Iterator<n1> it = this.f64383h.keySet().iterator();
            while (it.hasNext()) {
                it.next().close();
            }
            Iterator<b> it2 = this.f64386k.iterator();
            while (it2.hasNext()) {
                it2.next().a().f(new Exception("Failed to snapshot: DefaultSurfaceProcessor is released."));
            }
            this.f64383h.clear();
            this.f64376a.k();
            this.f64377b.quit();
        }
    }

    private void s(Runnable runnable) {
        t(runnable, new Runnable() { // from class: r1.e
            @Override // java.lang.Runnable
            public final void run() {
                t.n();
            }
        });
    }

    private void t(final Runnable runnable, final Runnable runnable2) {
        try {
            this.f64378c.execute(new Runnable() { // from class: r1.f
                @Override // java.lang.Runnable
                public final void run() {
                    t.q(this.f64291a, runnable2, runnable);
                }
            });
        } catch (RejectedExecutionException e11) {
            b1.y0.m("DefaultSurfaceProcessor", "Unable to executor runnable", e11);
            runnable2.run();
        }
    }

    private void u(Throwable th2) {
        Iterator<b> it = this.f64386k.iterator();
        while (it.hasNext()) {
            it.next().a().f(th2);
        }
        this.f64386k.clear();
    }

    private Bitmap v(Size size, float[] fArr, int i11) {
        float[] fArr2 = (float[]) fArr.clone();
        j1.q.c(fArr2, i11, 0.5f, 0.5f);
        j1.q.d(fArr2, 0.5f);
        return this.f64376a.p(j1.w.o(size, i11), fArr2);
    }

    private void w(final b1.f0 f0Var, final Map<d.e, c0> map) {
        try {
            androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: r1.d
                @Override // androidx.concurrent.futures.c.InterfaceC0062c
                public final Object a(c.a aVar) {
                    return t.m(this.f64286a, f0Var, map, aVar);
                }
            }).get();
        } catch (InterruptedException | ExecutionException e11) {
            e = e11;
            if (e instanceof ExecutionException) {
                e = e.getCause();
            }
            if (!(e instanceof RuntimeException)) {
                throw new IllegalStateException("Failed to create DefaultSurfaceProcessor", e);
            }
            throw ((RuntimeException) e);
        }
    }

    private void x(l30.y<Surface, Size, float[]> yVar) {
        if (this.f64386k.isEmpty()) {
            return;
        }
        if (yVar == null) {
            u(new Exception("Failed to snapshot: no JPEG Surface."));
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                Iterator<b> it = this.f64386k.iterator();
                int iC = -1;
                int iB = -1;
                Bitmap bitmapV = null;
                byte[] byteArray = null;
                while (it.hasNext()) {
                    b next = it.next();
                    if (iC != next.c() || bitmapV == null) {
                        iC = next.c();
                        if (bitmapV != null) {
                            bitmapV.recycle();
                        }
                        bitmapV = v(yVar.e(), yVar.f(), iC);
                        iB = -1;
                    }
                    if (iB != next.b()) {
                        byteArrayOutputStream.reset();
                        iB = next.b();
                        bitmapV.compress(Bitmap.CompressFormat.JPEG, iB, byteArrayOutputStream);
                        byteArray = byteArrayOutputStream.toByteArray();
                    }
                    Surface surfaceD = yVar.d();
                    Objects.requireNonNull(byteArray);
                    ImageProcessingUtil.q(surfaceD, byteArray);
                    next.a().c(null);
                    it.remove();
                }
                byteArrayOutputStream.close();
            } finally {
            }
        } catch (IOException e11) {
            u(e11);
        }
    }

    @Override // r1.r0
    public void a() {
        if (this.f64380e.getAndSet(true)) {
            return;
        }
        s(new Runnable() { // from class: r1.n
            @Override // java.lang.Runnable
            public final void run() {
                t.g(this.f64320a);
            }
        });
    }

    @Override // r1.r0
    public com.google.common.util.concurrent.f<Void> b(final int i11, final int i12) {
        return l1.n.s(androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: r1.g
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return t.i(this.f64295a, i11, i12, aVar);
            }
        }));
    }

    @Override // b1.o1
    public void c(final n1 n1Var) {
        if (this.f64380e.get()) {
            n1Var.close();
            return;
        }
        Runnable runnable = new Runnable() { // from class: r1.j
            @Override // java.lang.Runnable
            public final void run() {
                t.k(this.f64310a, n1Var);
            }
        };
        Objects.requireNonNull(n1Var);
        t(runnable, new k(n1Var));
    }

    @Override // b1.o1
    public void d(final z1 z1Var) {
        if (this.f64380e.get()) {
            z1Var.w();
            return;
        }
        Runnable runnable = new Runnable() { // from class: r1.l
            @Override // java.lang.Runnable
            public final void run() {
                t.p(this.f64315a, z1Var);
            }
        };
        Objects.requireNonNull(z1Var);
        t(runnable, new m(z1Var));
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        if (this.f64380e.get()) {
            return;
        }
        surfaceTexture.updateTexImage();
        surfaceTexture.getTransformMatrix(this.f64381f);
        l30.y<Surface, Size, float[]> yVar = null;
        for (Map.Entry<n1, Surface> entry : this.f64383h.entrySet()) {
            Surface value = entry.getValue();
            n1 key = entry.getKey();
            key.S0(this.f64382g, this.f64381f);
            if (key.getFormat() == 34) {
                try {
                    this.f64376a.n(surfaceTexture.getTimestamp(), this.f64382g, value);
                } catch (RuntimeException e11) {
                    b1.y0.d("DefaultSurfaceProcessor", "Failed to render with OpenGL.", e11);
                }
            } else {
                n7.g.j(key.getFormat() == 256, "Unsupported format: " + key.getFormat());
                n7.g.j(yVar == null, "Only one JPEG output is supported.");
                yVar = new l30.y<>(value, key.a(), (float[]) this.f64382g.clone());
            }
        }
        try {
            x(yVar);
        } catch (RuntimeException e12) {
            u(e12);
        }
    }

    t(b1.f0 f0Var, Map<d.e, c0> map) {
        this.f64380e = new AtomicBoolean(false);
        this.f64381f = new float[16];
        this.f64382g = new float[16];
        this.f64383h = new LinkedHashMap();
        this.f64384i = 0;
        this.f64385j = false;
        this.f64386k = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("CameraX-GL Thread");
        this.f64377b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f64379d = handler;
        this.f64378c = k1.a.e(handler);
        this.f64376a = new z();
        try {
            w(f0Var, map);
        } catch (RuntimeException e11) {
            a();
            throw e11;
        }
    }

    public static /* synthetic */ void n() {
    }
}
