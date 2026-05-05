package androidx.camera.view;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.camera.view.m;
import androidx.camera.view.n;
import androidx.camera.view.w;
import androidx.core.util.Consumer;
import b1.y0;
import b1.z1;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: SurfaceViewImplementation.java */
/* JADX INFO: loaded from: classes.dex */
final class w extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    SurfaceView f4267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final b f4268f;

    /* JADX INFO: compiled from: SurfaceViewImplementation.java */
    private static class a {
        static void a(SurfaceView surfaceView, Bitmap bitmap, PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, Handler handler) {
            PixelCopy.request(surfaceView, bitmap, onPixelCopyFinishedListener, handler);
        }
    }

    /* JADX INFO: compiled from: SurfaceViewImplementation.java */
    class b implements SurfaceHolder.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Size f4269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private z1 f4270b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private z1 f4271c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private n.a f4272d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Size f4273e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f4274f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f4275g = false;

        b() {
        }

        public static /* synthetic */ void a(n.a aVar, z1.g gVar) {
            y0.a("SurfaceViewImpl", "Safe to release surface.");
            if (aVar != null) {
                aVar.a();
            }
        }

        private boolean b() {
            return (this.f4274f || this.f4270b == null || !Objects.equals(this.f4269a, this.f4273e)) ? false : true;
        }

        private void c() {
            n.a aVar;
            if (this.f4270b != null) {
                y0.a("SurfaceViewImpl", "Request canceled: " + this.f4270b);
                if (!this.f4270b.w() || (aVar = this.f4272d) == null) {
                    return;
                }
                aVar.a();
            }
        }

        private void d() {
            if (this.f4270b != null) {
                y0.a("SurfaceViewImpl", "Surface closed " + this.f4270b);
                this.f4270b.n().d();
            }
        }

        private boolean f() {
            Surface surface = w.this.f4267e.getHolder().getSurface();
            if (!b()) {
                return false;
            }
            y0.a("SurfaceViewImpl", "Surface set on Preview.");
            final n.a aVar = this.f4272d;
            z1 z1Var = this.f4270b;
            Objects.requireNonNull(z1Var);
            z1Var.t(surface, b7.a.i(w.this.f4267e.getContext()), new Consumer() { // from class: androidx.camera.view.x
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    w.b.a(aVar, (z1.g) obj);
                }
            });
            this.f4274f = true;
            w.this.f();
            return true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void e(z1 z1Var, n.a aVar) {
            c();
            if (this.f4275g) {
                this.f4275g = false;
                z1Var.r();
                return;
            }
            this.f4270b = z1Var;
            this.f4272d = aVar;
            Size sizeP = z1Var.p();
            this.f4269a = sizeP;
            this.f4274f = false;
            if (f()) {
                return;
            }
            y0.a("SurfaceViewImpl", "Wait for new Surface creation.");
            w.this.f4267e.getHolder().setFixedSize(sizeP.getWidth(), sizeP.getHeight());
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i11, int i12, int i13) {
            y0.a("SurfaceViewImpl", "Surface changed. Size: " + i12 + "x" + i13);
            this.f4273e = new Size(i12, i13);
            f();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            z1 z1Var;
            y0.a("SurfaceViewImpl", "Surface created.");
            if (!this.f4275g || (z1Var = this.f4271c) == null) {
                return;
            }
            z1Var.r();
            this.f4271c = null;
            this.f4275g = false;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            y0.a("SurfaceViewImpl", "Surface destroyed.");
            if (this.f4274f) {
                d();
            } else {
                c();
            }
            this.f4275g = true;
            z1 z1Var = this.f4270b;
            if (z1Var != null) {
                this.f4271c = z1Var;
            }
            this.f4274f = false;
            this.f4270b = null;
            this.f4272d = null;
            this.f4273e = null;
            this.f4269a = null;
        }
    }

    w(FrameLayout frameLayout, f fVar) {
        super(frameLayout, fVar);
        this.f4268f = new b();
    }

    public static /* synthetic */ void l(Semaphore semaphore, int i11) {
        if (i11 == 0) {
            y0.a("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() succeeded");
        } else {
            y0.c("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() failed with error " + i11);
        }
        semaphore.release();
    }

    private static boolean n(SurfaceView surfaceView, Size size, z1 z1Var) {
        return surfaceView != null && Objects.equals(size, z1Var.p());
    }

    @Override // androidx.camera.view.n
    View b() {
        return this.f4267e;
    }

    @Override // androidx.camera.view.n
    Bitmap c() {
        SurfaceView surfaceView = this.f4267e;
        if (surfaceView == null || surfaceView.getHolder().getSurface() == null || !this.f4267e.getHolder().getSurface().isValid()) {
            return null;
        }
        final Semaphore semaphore = new Semaphore(0);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f4267e.getWidth(), this.f4267e.getHeight(), Bitmap.Config.ARGB_8888);
        HandlerThread handlerThread = new HandlerThread("pixelCopyRequest Thread");
        handlerThread.start();
        a.a(this.f4267e, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: androidx.camera.view.v
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i11) {
                w.l(semaphore, i11);
            }
        }, new Handler(handlerThread.getLooper()));
        try {
            if (!semaphore.tryAcquire(1, 100L, TimeUnit.MILLISECONDS)) {
                y0.c("SurfaceViewImpl", "Timed out while trying to acquire screenshot.");
            }
            return bitmapCreateBitmap;
        } catch (InterruptedException e11) {
            y0.d("SurfaceViewImpl", "Interrupted while trying to acquire screenshot.", e11);
            return bitmapCreateBitmap;
        } finally {
            handlerThread.quitSafely();
        }
    }

    @Override // androidx.camera.view.n
    void g(final z1 z1Var, final n.a aVar) {
        if (!n(this.f4267e, this.f4242a, z1Var)) {
            this.f4242a = z1Var.p();
            m();
        }
        if (aVar != null) {
            z1Var.k(b7.a.i(this.f4267e.getContext()), new Runnable() { // from class: androidx.camera.view.t
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.a();
                }
            });
        }
        this.f4267e.post(new Runnable() { // from class: androidx.camera.view.u
            @Override // java.lang.Runnable
            public final void run() {
                this.f4263a.f4268f.e(z1Var, aVar);
            }
        });
    }

    @Override // androidx.camera.view.n
    void i(Executor executor, m.d dVar) {
        throw new IllegalArgumentException("SurfaceView doesn't support frame update listener");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.view.n
    public com.google.common.util.concurrent.f<Void> j() {
        return l1.n.p(null);
    }

    void m() {
        n7.g.g(this.f4243b);
        n7.g.g(this.f4242a);
        SurfaceView surfaceView = new SurfaceView(this.f4243b.getContext());
        this.f4267e = surfaceView;
        surfaceView.setLayoutParams(new FrameLayout.LayoutParams(this.f4242a.getWidth(), this.f4242a.getHeight()));
        this.f4243b.removeAllViews();
        this.f4243b.addView(this.f4267e);
        this.f4267e.getHolder().addCallback(this.f4268f);
    }

    @Override // androidx.camera.view.n
    void d() {
    }

    @Override // androidx.camera.view.n
    void e() {
    }
}
