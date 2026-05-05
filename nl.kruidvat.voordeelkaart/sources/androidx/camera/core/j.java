package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ImageWriter;
import androidx.camera.core.g;
import androidx.concurrent.futures.c;
import androidx.core.os.OperationCanceledException;
import b1.w0;
import b1.y0;
import i1.g1;
import j1.w;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ImageAnalysisAbstractAnalyzer.java */
/* JADX INFO: loaded from: classes.dex */
abstract class j implements g1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g.a f4076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile int f4077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f4078c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f4080e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f4081f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Executor f4082g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private r f4083h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImageWriter f4084i;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    ByteBuffer f4089n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ByteBuffer f4090o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ByteBuffer f4091p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ByteBuffer f4092q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    ByteBuffer f4093r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    ByteBuffer f4094s;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile int f4079d = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Rect f4085j = new Rect();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Rect f4086k = new Rect();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Matrix f4087l = new Matrix();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Matrix f4088m = new Matrix();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Object f4095t = new Object();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected boolean f4096u = true;

    j() {
    }

    public static /* synthetic */ void b(j jVar, o oVar, Matrix matrix, o oVar2, Rect rect, g.a aVar, c.a aVar2) {
        if (!jVar.f4096u) {
            aVar2.f(new OperationCanceledException("ImageAnalysis is detached"));
            return;
        }
        s sVar = new s(oVar2, w0.f(oVar.v1().c(), oVar.v1().d(), jVar.f4080e ? 0 : jVar.f4077b, matrix, oVar.v1().a()));
        if (!rect.isEmpty()) {
            sVar.m0(rect);
        }
        aVar.b(sVar);
        aVar2.c(null);
    }

    public static /* synthetic */ Object c(final j jVar, Executor executor, final o oVar, final Matrix matrix, final o oVar2, final Rect rect, final g.a aVar, final c.a aVar2) {
        jVar.getClass();
        executor.execute(new Runnable() { // from class: androidx.camera.core.i
            @Override // java.lang.Runnable
            public final void run() {
                j.b(this.f3868a, oVar, matrix, oVar2, rect, aVar, aVar2);
            }
        });
        return "analyzeImage";
    }

    private void g(o oVar) {
        if (this.f4079d != 1 && this.f4079d != 3) {
            if (this.f4079d == 2 && this.f4089n == null) {
                this.f4089n = ByteBuffer.allocateDirect(oVar.c() * oVar.b() * 4);
                return;
            }
            return;
        }
        if (this.f4090o == null) {
            this.f4090o = ByteBuffer.allocateDirect(oVar.c() * oVar.b());
        }
        this.f4090o.position(0);
        if (this.f4091p == null) {
            this.f4091p = ByteBuffer.allocateDirect((oVar.c() * oVar.b()) / 4);
        }
        this.f4091p.position(0);
        if (this.f4092q == null) {
            this.f4092q = ByteBuffer.allocateDirect((oVar.c() * oVar.b()) / 4);
        }
        this.f4092q.position(0);
        if (this.f4079d == 3) {
            if (this.f4093r == null) {
                this.f4093r = ByteBuffer.allocateDirect(oVar.c() * oVar.b());
            }
            this.f4093r.position(0);
            if (this.f4094s == null) {
                this.f4094s = ByteBuffer.allocateDirect((oVar.c() * oVar.b()) / 2);
            }
            this.f4094s.position(0);
        }
    }

    private static r h(int i11, int i12, int i13, int i14, int i15) {
        boolean z11 = i13 == 90 || i13 == 270;
        int i16 = z11 ? i12 : i11;
        if (!z11) {
            i11 = i12;
        }
        return new r(p.a(i16, i11, i14, i15));
    }

    static Matrix j(int i11, int i12, int i13, int i14, int i15) {
        Matrix matrix = new Matrix();
        if (i15 > 0) {
            matrix.setRectToRect(new RectF(0.0f, 0.0f, i11, i12), w.f40941a, Matrix.ScaleToFit.FILL);
            matrix.postRotate(i15);
            matrix.postConcat(w.c(new RectF(0.0f, 0.0f, i13, i14)));
        }
        return matrix;
    }

    static Rect k(Rect rect, Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    private void m(int i11, int i12, int i13, int i14) {
        Matrix matrixJ = j(i11, i12, i13, i14, this.f4077b);
        this.f4086k = k(this.f4085j, matrixJ);
        this.f4088m.setConcat(this.f4087l, matrixJ);
    }

    private void n(o oVar, int i11) {
        r rVar = this.f4083h;
        if (rVar == null) {
            return;
        }
        rVar.l();
        this.f4083h = h(oVar.c(), oVar.b(), i11, this.f4083h.e(), this.f4083h.g());
        if (this.f4079d == 1) {
            ImageWriter imageWriter = this.f4084i;
            if (imageWriter != null) {
                n1.a.a(imageWriter);
            }
            this.f4084i = n1.a.c(this.f4083h.getSurface(), this.f4083h.g());
        }
    }

    @Override // i1.g1.a
    public void a(g1 g1Var) {
        try {
            o oVarD = d(g1Var);
            if (oVarD != null) {
                l(oVarD);
            }
        } catch (IllegalStateException e11) {
            y0.d("ImageAnalysisAnalyzer", "Failed to acquire image.", e11);
        }
    }

    abstract o d(g1 g1Var);

    com.google.common.util.concurrent.f<Void> e(final o oVar) throws Throwable {
        Object obj;
        final Executor executor;
        final g.a aVar;
        boolean z11;
        r rVar;
        ImageWriter imageWriter;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        ByteBuffer byteBuffer3;
        ByteBuffer byteBuffer4;
        ByteBuffer byteBuffer5;
        ByteBuffer byteBuffer6;
        o oVarO;
        o oVar2;
        int i11 = this.f4080e ? this.f4077b : 0;
        Object obj2 = this.f4095t;
        synchronized (obj2) {
            try {
                try {
                    executor = this.f4082g;
                    aVar = this.f4076a;
                    z11 = this.f4080e && i11 != this.f4078c;
                    if (z11) {
                        n(oVar, i11);
                    }
                    if (this.f4080e || this.f4079d == 3) {
                        g(oVar);
                    }
                    try {
                        rVar = this.f4083h;
                        try {
                            imageWriter = this.f4084i;
                            byteBuffer = this.f4089n;
                            byteBuffer2 = this.f4090o;
                            byteBuffer3 = this.f4091p;
                            byteBuffer4 = this.f4092q;
                            byteBuffer5 = this.f4093r;
                            byteBuffer6 = this.f4094s;
                        } catch (Throwable th2) {
                            th = th2;
                            obj = obj2;
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        obj = obj2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                obj = obj2;
            }
        }
        if (aVar == null || executor == null || !this.f4096u) {
            return l1.n.n(new OperationCanceledException("No analyzer or executor currently set."));
        }
        if (rVar != null) {
            if (this.f4079d == 2) {
                oVarO = ImageProcessingUtil.g(oVar, rVar, byteBuffer, i11, this.f4081f);
            } else {
                if (this.f4079d == 1) {
                    if (this.f4081f) {
                        ImageProcessingUtil.c(oVar);
                    }
                    if (imageWriter != null && byteBuffer2 != null && byteBuffer3 != null && byteBuffer4 != null) {
                        oVarO = ImageProcessingUtil.n(oVar, rVar, imageWriter, byteBuffer2, byteBuffer3, byteBuffer4, i11);
                    }
                }
                oVar2 = null;
            }
            oVar2 = oVarO;
        } else {
            if (this.f4079d == 3) {
                if (this.f4081f) {
                    ImageProcessingUtil.c(oVar);
                }
                if (byteBuffer2 != null && byteBuffer3 != null && byteBuffer4 != null && byteBuffer5 != null && byteBuffer6 != null) {
                    oVarO = ImageProcessingUtil.o(oVar, byteBuffer2, byteBuffer3, byteBuffer4, byteBuffer5, byteBuffer6, i11);
                    oVar2 = oVarO;
                }
            }
            oVar2 = null;
        }
        boolean z12 = oVar2 == null;
        final o oVar3 = z12 ? oVar : oVar2;
        final Rect rect = new Rect();
        final Matrix matrix = new Matrix();
        synchronized (this.f4095t) {
            if (z11 && !z12) {
                try {
                    m(oVar.c(), oVar.b(), oVar3.c(), oVar3.b());
                } finally {
                }
            }
            this.f4078c = i11;
            rect.set(this.f4086k);
            matrix.set(this.f4088m);
        }
        return androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: androidx.camera.core.h
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar2) {
                return j.c(this.f3861a, executor, oVar, matrix, oVar3, rect, aVar, aVar2);
            }
        });
    }

    abstract void f();

    void i() {
        this.f4096u = false;
        f();
    }

    abstract void l(o oVar);

    void o(Executor executor, g.a aVar) {
        if (aVar == null) {
            f();
        }
        synchronized (this.f4095t) {
            this.f4076a = aVar;
            this.f4082g = executor;
        }
    }

    void p(boolean z11) {
        this.f4081f = z11;
    }

    void q(int i11) {
        this.f4079d = i11;
    }

    void r(boolean z11) {
        this.f4080e = z11;
    }

    void s(r rVar) {
        synchronized (this.f4095t) {
            this.f4083h = rVar;
        }
    }

    void t(int i11) {
        this.f4077b = i11;
    }

    void u(Matrix matrix) {
        synchronized (this.f4095t) {
            this.f4087l = matrix;
            this.f4088m = new Matrix(this.f4087l);
        }
    }

    void v(Rect rect) {
        synchronized (this.f4095t) {
            this.f4085j = rect;
            this.f4086k = new Rect(this.f4085j);
        }
    }
}
