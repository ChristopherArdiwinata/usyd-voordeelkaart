package r1;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.util.Size;
import android.view.Surface;
import androidx.concurrent.futures.c;
import androidx.core.util.Consumer;
import b1.n1;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SurfaceOutputImpl.java */
/* JADX INFO: loaded from: classes.dex */
final class q0 implements n1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Surface f64352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f64353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f64354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Size f64355e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final n1.a f64356f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final n1.a f64357g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f64358h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float[] f64359i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float[] f64360j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float[] f64361k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Consumer<n1.b> f64362l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Executor f64363m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final com.google.common.util.concurrent.f<Void> f64366p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private c.a<Void> f64367q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Matrix f64368r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f64351a = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f64364n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f64365o = false;

    q0(Surface surface, int i11, int i12, Size size, n1.a aVar, n1.a aVar2, Matrix matrix) {
        float[] fArr = new float[16];
        this.f64358h = fArr;
        float[] fArr2 = new float[16];
        this.f64359i = fArr2;
        float[] fArr3 = new float[16];
        this.f64360j = fArr3;
        float[] fArr4 = new float[16];
        this.f64361k = fArr4;
        this.f64352b = surface;
        this.f64353c = i11;
        this.f64354d = i12;
        this.f64355e = size;
        this.f64356f = aVar;
        this.f64357g = aVar2;
        this.f64368r = matrix;
        g(fArr, fArr3, aVar);
        g(fArr2, fArr4, aVar2);
        this.f64366p = androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: r1.o0
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar3) {
                return q0.e(this.f64342a, aVar3);
            }
        });
    }

    public static /* synthetic */ Object e(q0 q0Var, c.a aVar) {
        q0Var.f64367q = aVar;
        return "SurfaceOutputImpl close future complete";
    }

    public static /* synthetic */ void f(q0 q0Var, AtomicReference atomicReference) {
        q0Var.getClass();
        ((Consumer) atomicReference.get()).accept(n1.b.c(0, q0Var));
    }

    private static void g(float[] fArr, float[] fArr2, n1.a aVar) {
        android.opengl.Matrix.setIdentityM(fArr, 0);
        if (aVar == null) {
            return;
        }
        j1.q.d(fArr, 0.5f);
        j1.q.c(fArr, aVar.e(), 0.5f, 0.5f);
        if (aVar.d()) {
            android.opengl.Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
            android.opengl.Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        Matrix matrixE = j1.w.e(j1.w.r(aVar.c()), j1.w.r(j1.w.o(aVar.c(), aVar.e())), aVar.e(), aVar.d());
        RectF rectF = new RectF(aVar.b());
        matrixE.mapRect(rectF);
        float width = rectF.left / r1.getWidth();
        float height = ((r1.getHeight() - rectF.height()) - rectF.top) / r1.getHeight();
        float fWidth = rectF.width() / r1.getWidth();
        float fHeight = rectF.height() / r1.getHeight();
        android.opengl.Matrix.translateM(fArr, 0, width, height, 0.0f);
        android.opengl.Matrix.scaleM(fArr, 0, fWidth, fHeight, 1.0f);
        k(fArr2, aVar.a());
        android.opengl.Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr, 0);
    }

    private static void k(float[] fArr, i1.e0 e0Var) {
        android.opengl.Matrix.setIdentityM(fArr, 0);
        j1.q.d(fArr, 0.5f);
        if (e0Var != null) {
            n7.g.j(e0Var.q(), "Camera has no transform.");
            j1.q.c(fArr, e0Var.b().d(), 0.5f, 0.5f);
            if (e0Var.o()) {
                android.opengl.Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
                android.opengl.Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
            }
        }
        android.opengl.Matrix.invertM(fArr, 0, fArr, 0);
    }

    @Override // b1.n1
    public void K(float[] fArr, float[] fArr2, boolean z11) {
        android.opengl.Matrix.multiplyMM(fArr, 0, fArr2, 0, z11 ? this.f64358h : this.f64359i, 0);
    }

    @Override // b1.n1
    public void S0(float[] fArr, float[] fArr2) {
        K(fArr, fArr2, true);
    }

    @Override // b1.n1
    public Surface U0(Executor executor, Consumer<n1.b> consumer) {
        boolean z11;
        synchronized (this.f64351a) {
            this.f64363m = executor;
            this.f64362l = consumer;
            z11 = this.f64364n;
        }
        if (z11) {
            u();
        }
        return this.f64352b;
    }

    @Override // b1.n1
    public Size a() {
        return this.f64355e;
    }

    @Override // b1.n1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f64351a) {
            try {
                if (!this.f64365o) {
                    this.f64365o = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f64367q.c(null);
    }

    @Override // b1.n1
    public int getFormat() {
        return this.f64354d;
    }

    public com.google.common.util.concurrent.f<Void> s() {
        return this.f64366p;
    }

    public void u() {
        Executor executor;
        Consumer<n1.b> consumer;
        final AtomicReference atomicReference = new AtomicReference();
        synchronized (this.f64351a) {
            try {
                if (this.f64363m == null || (consumer = this.f64362l) == null) {
                    this.f64364n = true;
                } else if (!this.f64365o) {
                    atomicReference.set(consumer);
                    executor = this.f64363m;
                    this.f64364n = false;
                }
                executor = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (executor != null) {
            try {
                executor.execute(new Runnable() { // from class: r1.p0
                    @Override // java.lang.Runnable
                    public final void run() {
                        q0.f(this.f64345a, atomicReference);
                    }
                });
            } catch (RejectedExecutionException e11) {
                b1.y0.b("SurfaceOutputImpl", "Processor executor closed. Close request not posted.", e11);
            }
        }
    }
}
