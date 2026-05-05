package r1;

import androidx.camera.core.ProcessingException;
import androidx.core.util.Consumer;
import b1.n1;
import b1.o1;
import b1.z1;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: SurfaceProcessorWithExecutor.java */
/* JADX INFO: loaded from: classes.dex */
public class y0 implements r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o1 f64411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f64412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Consumer<Throwable> f64413c;

    public y0(b1.j jVar) {
        o1 o1VarF = jVar.f();
        Objects.requireNonNull(o1VarF);
        this.f64411a = o1VarF;
        this.f64412b = jVar.c();
        this.f64413c = jVar.b();
    }

    public static /* synthetic */ void e(y0 y0Var, n1 n1Var) {
        y0Var.getClass();
        try {
            y0Var.f64411a.c(n1Var);
        } catch (ProcessingException e11) {
            b1.y0.d("SurfaceProcessor", "Failed to setup SurfaceProcessor output.", e11);
            y0Var.f64413c.accept(e11);
        }
    }

    public static /* synthetic */ void f(y0 y0Var, z1 z1Var) {
        y0Var.getClass();
        try {
            y0Var.f64411a.d(z1Var);
        } catch (ProcessingException e11) {
            b1.y0.d("SurfaceProcessor", "Failed to setup SurfaceProcessor input.", e11);
            y0Var.f64413c.accept(e11);
        }
    }

    @Override // r1.r0
    public com.google.common.util.concurrent.f<Void> b(int i11, int i12) {
        return l1.n.n(new Exception("Snapshot not supported by external SurfaceProcessor"));
    }

    @Override // b1.o1
    public void c(final n1 n1Var) {
        try {
            this.f64412b.execute(new Runnable() { // from class: r1.x0
                @Override // java.lang.Runnable
                public final void run() {
                    y0.e(this.f64406a, n1Var);
                }
            });
        } catch (RejectedExecutionException unused) {
            b1.y0.c("SurfaceProcessor", "SurfaceProcessor failed due to executor shutdown");
        }
    }

    @Override // b1.o1
    public void d(final z1 z1Var) {
        try {
            this.f64412b.execute(new Runnable() { // from class: r1.w0
                @Override // java.lang.Runnable
                public final void run() {
                    y0.f(this.f64401a, z1Var);
                }
            });
        } catch (RejectedExecutionException unused) {
            b1.y0.c("SurfaceProcessor", "SurfaceProcessor failed due to executor shutdown");
        }
    }

    public String toString() {
        return "SurfaceProcessorWithExecutor(" + this.f64411a + ")";
    }

    @Override // r1.r0
    public void a() {
    }
}
