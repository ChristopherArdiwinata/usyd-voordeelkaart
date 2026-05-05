package h1;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.ImageCaptureException;
import b1.p0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: TakePictureRequest.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f33491a = new p1.a().a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Integer, Boolean> f33492b = new HashMap();

    /* JADX INFO: compiled from: TakePictureRequest.java */
    interface a {
        void f(l1 l1Var);
    }

    public static /* synthetic */ void a(l1 l1Var, ImageCaptureException imageCaptureException) {
        l1Var.j();
        if (!(l1Var.l() != null)) {
            throw new IllegalStateException("One and only one callback is allowed.");
        }
        p0.g gVarL = l1Var.l();
        Objects.requireNonNull(gVarL);
        gVarL.d(imageCaptureException);
    }

    public static /* synthetic */ void b(l1 l1Var, p0.i iVar) {
        p0.g gVarL = l1Var.l();
        Objects.requireNonNull(gVarL);
        Objects.requireNonNull(iVar);
        gVarL.c(iVar);
    }

    public static /* synthetic */ void c(l1 l1Var, androidx.camera.core.o oVar) {
        p0.f fVarJ = l1Var.j();
        Objects.requireNonNull(fVarJ);
        Objects.requireNonNull(oVar);
        fVarJ.c(oVar);
    }

    public static /* synthetic */ void d(l1 l1Var, Bitmap bitmap) {
        if (l1Var.l() != null) {
            l1Var.l().a(bitmap);
        } else {
            l1Var.j();
        }
    }

    public static /* synthetic */ void e(l1 l1Var, int i11) {
        if (l1Var.l() != null) {
            l1Var.l().onCaptureProcessProgressed(i11);
        } else {
            l1Var.j();
        }
    }

    boolean f() {
        j1.v.b();
        int i11 = this.f33491a;
        if (i11 <= 0) {
            return false;
        }
        this.f33491a = i11 - 1;
        return true;
    }

    abstract Executor g();

    abstract int h();

    public abstract Rect i();

    public abstract p0.f j();

    public abstract int k();

    public abstract p0.g l();

    public abstract p0.h m();

    public abstract int n();

    public abstract p0.h o();

    abstract Matrix p();

    abstract List<i1.l> q();

    boolean r() {
        Iterator<Map.Entry<Integer, Boolean>> it = this.f33492b.entrySet().iterator();
        while (it.hasNext()) {
            if (!it.next().getValue().booleanValue()) {
                return false;
            }
        }
        return true;
    }

    abstract boolean s();

    void t(int i11, boolean z11) {
        if (this.f33492b.containsKey(Integer.valueOf(i11))) {
            this.f33492b.put(Integer.valueOf(i11), Boolean.valueOf(z11));
        } else {
            b1.y0.c("TakePictureRequest", "The format is not supported in simultaneous capture");
        }
    }

    void u(final int i11) {
        g().execute(new Runnable() { // from class: h1.h1
            @Override // java.lang.Runnable
            public final void run() {
                l1.e(this.f33476a, i11);
            }
        });
    }

    void v(final ImageCaptureException imageCaptureException) {
        g().execute(new Runnable() { // from class: h1.g1
            @Override // java.lang.Runnable
            public final void run() {
                l1.a(this.f33472a, imageCaptureException);
            }
        });
    }

    void w(final Bitmap bitmap) {
        g().execute(new Runnable() { // from class: h1.j1
            @Override // java.lang.Runnable
            public final void run() {
                l1.d(this.f33486a, bitmap);
            }
        });
    }

    void x(final androidx.camera.core.o oVar) {
        g().execute(new Runnable() { // from class: h1.i1
            @Override // java.lang.Runnable
            public final void run() {
                l1.c(this.f33482a, oVar);
            }
        });
    }

    void y(final p0.i iVar) {
        g().execute(new Runnable() { // from class: h1.k1
            @Override // java.lang.Runnable
            public final void run() {
                l1.b(this.f33489a, iVar);
            }
        });
    }
}
