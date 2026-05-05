package s1;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import androidx.camera.core.ProcessingException;
import androidx.concurrent.futures.c;
import androidx.core.util.Consumer;
import b1.e0;
import b1.f0;
import b1.n1;
import b1.y0;
import b1.z1;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import r1.c0;
import r1.r0;
import t1.d;

/* JADX INFO: compiled from: DualSurfaceProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public class o implements r0, SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f66933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final HandlerThread f66934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f66935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Handler f66936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f66937e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f66938f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f66939g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Map<n1, Surface> f66940h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private SurfaceTexture f66941i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private SurfaceTexture f66942j;

    /* JADX INFO: compiled from: DualSurfaceProcessor.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static z30.q<f0, e0, e0, r0> f66943a = new z30.q() { // from class: s1.n
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return new o((f0) obj, (e0) obj2, (e0) obj3);
            }
        };

        public static r0 a(f0 f0Var, e0 e0Var, e0 e0Var2) {
            return f66943a.invoke(f0Var, e0Var, e0Var2);
        }
    }

    o(f0 f0Var, e0 e0Var, e0 e0Var2) {
        this(f0Var, Collections.EMPTY_MAP, e0Var, e0Var2);
    }

    public static /* synthetic */ void e(o oVar, Runnable runnable, Runnable runnable2) {
        if (oVar.f66938f) {
            runnable.run();
        } else {
            runnable2.run();
        }
    }

    public static /* synthetic */ void g(o oVar, SurfaceTexture surfaceTexture, Surface surface, z1.g gVar) {
        oVar.getClass();
        surfaceTexture.setOnFrameAvailableListener(null);
        surfaceTexture.release();
        surface.release();
        oVar.f66937e--;
        oVar.n();
    }

    public static /* synthetic */ void h(o oVar) {
        oVar.f66938f = true;
        oVar.n();
    }

    public static /* synthetic */ void i(o oVar, n1 n1Var, n1.b bVar) {
        oVar.getClass();
        n1Var.close();
        Surface surfaceRemove = oVar.f66940h.remove(n1Var);
        if (surfaceRemove != null) {
            oVar.f66933a.r(surfaceRemove);
        }
    }

    public static /* synthetic */ void j(final o oVar, final n1 n1Var) {
        Surface surfaceU0 = n1Var.U0(oVar.f66935c, new Consumer() { // from class: s1.j
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                o.i(this.f66925a, n1Var, (n1.b) obj);
            }
        });
        oVar.f66933a.j(surfaceU0);
        oVar.f66940h.put(n1Var, surfaceU0);
    }

    public static /* synthetic */ void k(final o oVar, z1 z1Var) {
        oVar.f66937e++;
        final SurfaceTexture surfaceTexture = new SurfaceTexture(oVar.f66933a.t(z1Var.s()));
        surfaceTexture.setDefaultBufferSize(z1Var.p().getWidth(), z1Var.p().getHeight());
        final Surface surface = new Surface(surfaceTexture);
        z1Var.t(surface, oVar.f66935c, new Consumer() { // from class: s1.m
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                o.g(this.f66930a, surfaceTexture, surface, (z1.g) obj);
            }
        });
        if (z1Var.s()) {
            oVar.f66941i = surfaceTexture;
        } else {
            oVar.f66942j = surfaceTexture;
            surfaceTexture.setOnFrameAvailableListener(oVar, oVar.f66936d);
        }
    }

    public static /* synthetic */ void l(o oVar, f0 f0Var, Map map, c.a aVar) throws Throwable {
        oVar.getClass();
        try {
            oVar.f66933a.h(f0Var, map);
            aVar.c(null);
        } catch (RuntimeException e11) {
            aVar.f(e11);
        }
    }

    public static /* synthetic */ Object m(final o oVar, final f0 f0Var, final Map map, final c.a aVar) {
        oVar.getClass();
        oVar.o(new Runnable() { // from class: s1.i
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                o.l(this.f66921a, f0Var, map, aVar);
            }
        });
        return "Init GlRenderer";
    }

    private void n() {
        if (this.f66938f && this.f66937e == 0) {
            Iterator<n1> it = this.f66940h.keySet().iterator();
            while (it.hasNext()) {
                it.next().close();
            }
            this.f66940h.clear();
            this.f66933a.k();
            this.f66934b.quit();
        }
    }

    private void o(Runnable runnable) {
        p(runnable, new Runnable() { // from class: s1.l
            @Override // java.lang.Runnable
            public final void run() {
                o.f();
            }
        });
    }

    private void p(final Runnable runnable, final Runnable runnable2) {
        try {
            this.f66935c.execute(new Runnable() { // from class: s1.k
                @Override // java.lang.Runnable
                public final void run() {
                    o.e(this.f66927a, runnable2, runnable);
                }
            });
        } catch (RejectedExecutionException e11) {
            y0.m("DualSurfaceProcessor", "Unable to executor runnable", e11);
            runnable2.run();
        }
    }

    private void q(final f0 f0Var, final Map<d.e, c0> map) {
        try {
            androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: s1.g
                @Override // androidx.concurrent.futures.c.InterfaceC0062c
                public final Object a(c.a aVar) {
                    return o.m(this.f66916a, f0Var, map, aVar);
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

    @Override // r1.r0
    public void a() {
        if (this.f66939g.getAndSet(true)) {
            return;
        }
        o(new Runnable() { // from class: s1.e
            @Override // java.lang.Runnable
            public final void run() {
                o.h(this.f66913a);
            }
        });
    }

    @Override // b1.o1
    public void c(final n1 n1Var) throws ProcessingException {
        if (this.f66939g.get()) {
            n1Var.close();
            return;
        }
        Runnable runnable = new Runnable() { // from class: s1.h
            @Override // java.lang.Runnable
            public final void run() {
                o.j(this.f66919a, n1Var);
            }
        };
        Objects.requireNonNull(n1Var);
        p(runnable, new r1.k(n1Var));
    }

    @Override // b1.o1
    public void d(final z1 z1Var) throws ProcessingException {
        if (this.f66939g.get()) {
            z1Var.w();
            return;
        }
        Runnable runnable = new Runnable() { // from class: s1.f
            @Override // java.lang.Runnable
            public final void run() {
                o.k(this.f66914a, z1Var);
            }
        };
        Objects.requireNonNull(z1Var);
        p(runnable, new r1.m(z1Var));
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2;
        if (this.f66939g.get() || (surfaceTexture2 = this.f66941i) == null || this.f66942j == null) {
            return;
        }
        surfaceTexture2.updateTexImage();
        this.f66942j.updateTexImage();
        for (Map.Entry<n1, Surface> entry : this.f66940h.entrySet()) {
            Surface value = entry.getValue();
            n1 key = entry.getKey();
            if (key.getFormat() == 34) {
                try {
                    this.f66933a.v(surfaceTexture.getTimestamp(), value, key, this.f66941i, this.f66942j);
                } catch (RuntimeException e11) {
                    y0.d("DualSurfaceProcessor", "Failed to render with OpenGL.", e11);
                }
            }
        }
    }

    o(f0 f0Var, Map<d.e, c0> map, e0 e0Var, e0 e0Var2) {
        this.f66937e = 0;
        this.f66938f = false;
        this.f66939g = new AtomicBoolean(false);
        this.f66940h = new LinkedHashMap();
        HandlerThread handlerThread = new HandlerThread("CameraX-GL Thread");
        this.f66934b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f66936d = handler;
        this.f66935c = k1.a.e(handler);
        this.f66933a = new c(e0Var, e0Var2);
        try {
            q(f0Var, map);
        } catch (RuntimeException e11) {
            a();
            throw e11;
        }
    }

    public static /* synthetic */ void f() {
    }
}
