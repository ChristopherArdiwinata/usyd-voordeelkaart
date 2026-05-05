package r1;

import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ProcessingException;
import androidx.concurrent.futures.c;
import androidx.core.util.Consumer;
import b1.u0;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: InternalImageProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f64408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b1.u0 f64409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Consumer<Throwable> f64410c;

    public y(b1.j jVar) {
        n7.g.a(jVar.g() == 4);
        this.f64408a = jVar.c();
        b1.u0 u0VarD = jVar.d();
        Objects.requireNonNull(u0VarD);
        this.f64409b = u0VarD;
        this.f64410c = jVar.b();
    }

    public static /* synthetic */ Object a(final y yVar, final u0.a aVar, final c.a aVar2) {
        yVar.f64408a.execute(new Runnable() { // from class: r1.x
            @Override // java.lang.Runnable
            public final void run() {
                y.b(this.f64403a, aVar, aVar2);
            }
        });
        return "InternalImageProcessor#process " + aVar.hashCode();
    }

    public static /* synthetic */ void b(y yVar, u0.a aVar, c.a aVar2) {
        yVar.getClass();
        try {
            aVar2.c(yVar.f64409b.a(aVar));
        } catch (ProcessingException e11) {
            yVar.f64410c.accept(e11);
            aVar2.f(e11);
        }
    }

    public u0.b c(final u0.a aVar) throws ImageCaptureException {
        try {
            return (u0.b) androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: r1.w
                @Override // androidx.concurrent.futures.c.InterfaceC0062c
                public final Object a(c.a aVar2) {
                    return y.a(this.f64399a, aVar, aVar2);
                }
            }).get();
        } catch (Exception e11) {
            e = e11;
            if (e.getCause() != null) {
                e = e.getCause();
            }
            throw new ImageCaptureException(0, "Failed to invoke ImageProcessor.", e);
        }
    }
}
