package yx;

import androidx.annotation.NonNull;
import androidx.view.InterfaceC1417x;
import androidx.view.Lifecycle;
import androidx.view.m0;
import com.google.mlkit.common.MlKitException;
import cr.jb;
import java.io.Closeable;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kq.j;
import kq.q;
import sr.m;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public class e<DetectionResultT> implements Closeable, InterfaceC1417x {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final j f91236f = new j("MobileVisionBase", "");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f91237g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f91238a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final rx.f f91239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final sr.b f91240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f91241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final sr.j f91242e;

    public e(@NonNull rx.f<DetectionResultT, xx.a> fVar, @NonNull Executor executor) {
        this.f91239b = fVar;
        sr.b bVar = new sr.b();
        this.f91240c = bVar;
        this.f91241d = executor;
        fVar.c();
        this.f91242e = fVar.a(executor, new Callable() { // from class: yx.g
            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i11 = e.f91237g;
                return null;
            }
        }, bVar.b()).f(new sr.f() { // from class: yx.h
            @Override // sr.f
            public final void d(Exception exc) {
                e.f91236f.d("MobileVisionBase", "Error preloading model resource", exc);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, tx.a
    @m0(Lifecycle.a.ON_DESTROY)
    public synchronized void close() {
        if (this.f91238a.getAndSet(true)) {
            return;
        }
        this.f91240c.a();
        this.f91239b.e(this.f91241d);
    }

    @NonNull
    public synchronized sr.j<DetectionResultT> k(@NonNull final xx.a aVar) {
        q.m(aVar, "InputImage can not be null");
        if (this.f91238a.get()) {
            return m.e(new MlKitException("This detector is already closed!", 14));
        }
        if (aVar.j() < 32 || aVar.f() < 32) {
            return m.e(new MlKitException("InputImage width and height should be at least 32!", 3));
        }
        return this.f91239b.a(this.f91241d, new Callable() { // from class: yx.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f91243a.s(aVar);
            }
        }, this.f91240c.b());
    }

    final /* synthetic */ Object s(xx.a aVar) throws Exception {
        jb jbVarS = jb.s("detectorTaskWithResource#run");
        jbVarS.f();
        try {
            Object objI = this.f91239b.i(aVar);
            jbVarS.close();
            return objI;
        } catch (Throwable th2) {
            try {
                jbVarS.close();
            } catch (Throwable th3) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                } catch (Exception unused) {
                }
            }
            throw th2;
        }
    }
}
