package androidx.camera.view;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.camera.view.m;
import androidx.camera.view.n;
import androidx.concurrent.futures.c;
import androidx.core.util.Consumer;
import b1.y0;
import b1.z1;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: TextureViewImplementation.java */
/* JADX INFO: loaded from: classes.dex */
final class d0 extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    TextureView f4179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    SurfaceTexture f4180f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    com.google.common.util.concurrent.f<z1.g> f4181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    z1 f4182h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f4183i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    SurfaceTexture f4184j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    AtomicReference<c.a<Void>> f4185k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    n.a f4186l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    Executor f4187m;

    /* JADX INFO: compiled from: TextureViewImplementation.java */
    class a implements TextureView.SurfaceTextureListener {

        /* JADX INFO: renamed from: androidx.camera.view.d0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TextureViewImplementation.java */
        class C0035a implements l1.c<z1.g> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ SurfaceTexture f4189a;

            C0035a(SurfaceTexture surfaceTexture) {
                this.f4189a = surfaceTexture;
            }

            @Override // l1.c
            public void b(Throwable th2) {
                throw new IllegalStateException("SurfaceReleaseFuture did not complete nicely.", th2);
            }

            @Override // l1.c
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void a(z1.g gVar) {
                n7.g.j(gVar.a() != 3, "Unexpected result from SurfaceRequest. Surface was provided twice.");
                y0.a("TextureViewImpl", "SurfaceTexture about to manually be destroyed");
                this.f4189a.release();
                d0 d0Var = d0.this;
                if (d0Var.f4184j != null) {
                    d0Var.f4184j = null;
                }
            }
        }

        a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i11, int i12) {
            y0.a("TextureViewImpl", "SurfaceTexture available. Size: " + i11 + "x" + i12);
            d0 d0Var = d0.this;
            d0Var.f4180f = surfaceTexture;
            if (d0Var.f4181g == null) {
                d0Var.r();
                return;
            }
            n7.g.g(d0Var.f4182h);
            y0.a("TextureViewImpl", "Surface invalidated " + d0.this.f4182h);
            d0.this.f4182h.n().d();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            d0 d0Var = d0.this;
            d0Var.f4180f = null;
            com.google.common.util.concurrent.f<z1.g> fVar = d0Var.f4181g;
            if (fVar == null) {
                y0.a("TextureViewImpl", "SurfaceTexture about to be destroyed");
                return true;
            }
            l1.n.j(fVar, new C0035a(surfaceTexture), b7.a.i(d0.this.f4179e.getContext()));
            d0.this.f4184j = surfaceTexture;
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i11, int i12) {
            y0.a("TextureViewImpl", "SurfaceTexture size changed: " + i11 + "x" + i12);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            c.a<Void> andSet = d0.this.f4185k.getAndSet(null);
            if (andSet != null) {
                andSet.c(null);
            }
            d0.this.getClass();
            Executor executor = d0.this.f4187m;
        }
    }

    d0(FrameLayout frameLayout, f fVar) {
        super(frameLayout, fVar);
        this.f4183i = false;
        this.f4185k = new AtomicReference<>();
    }

    public static /* synthetic */ Object k(d0 d0Var, Surface surface, final c.a aVar) {
        d0Var.getClass();
        y0.a("TextureViewImpl", "Surface set on Preview.");
        z1 z1Var = d0Var.f4182h;
        Executor executorA = k1.a.a();
        Objects.requireNonNull(aVar);
        z1Var.t(surface, executorA, new Consumer() { // from class: androidx.camera.view.c0
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                aVar.c((z1.g) obj);
            }
        });
        return "provideSurface[request=" + d0Var.f4182h + " surface=" + surface + "]";
    }

    public static /* synthetic */ void l(d0 d0Var, Surface surface, com.google.common.util.concurrent.f fVar, z1 z1Var) {
        d0Var.getClass();
        y0.a("TextureViewImpl", "Safe to release surface.");
        d0Var.p();
        surface.release();
        if (d0Var.f4181g == fVar) {
            d0Var.f4181g = null;
        }
        if (d0Var.f4182h == z1Var) {
            d0Var.f4182h = null;
        }
    }

    public static /* synthetic */ void m(d0 d0Var, z1 z1Var) {
        z1 z1Var2 = d0Var.f4182h;
        if (z1Var2 != null && z1Var2 == z1Var) {
            d0Var.f4182h = null;
            d0Var.f4181g = null;
        }
        d0Var.p();
    }

    public static /* synthetic */ Object n(d0 d0Var, c.a aVar) {
        d0Var.f4185k.set(aVar);
        return "textureViewImpl_waitForNextFrame";
    }

    private void p() {
        n.a aVar = this.f4186l;
        if (aVar != null) {
            aVar.a();
            this.f4186l = null;
        }
    }

    private void q() {
        if (!this.f4183i || this.f4184j == null) {
            return;
        }
        SurfaceTexture surfaceTexture = this.f4179e.getSurfaceTexture();
        SurfaceTexture surfaceTexture2 = this.f4184j;
        if (surfaceTexture != surfaceTexture2) {
            this.f4179e.setSurfaceTexture(surfaceTexture2);
            this.f4184j = null;
            this.f4183i = false;
        }
    }

    @Override // androidx.camera.view.n
    View b() {
        return this.f4179e;
    }

    @Override // androidx.camera.view.n
    Bitmap c() {
        TextureView textureView = this.f4179e;
        if (textureView == null || !textureView.isAvailable()) {
            return null;
        }
        return this.f4179e.getBitmap();
    }

    @Override // androidx.camera.view.n
    void d() {
        q();
    }

    @Override // androidx.camera.view.n
    void e() {
        this.f4183i = true;
    }

    @Override // androidx.camera.view.n
    void g(final z1 z1Var, n.a aVar) {
        this.f4242a = z1Var.p();
        o();
        z1 z1Var2 = this.f4182h;
        if (z1Var2 != null && z1Var2.w()) {
            p();
        }
        this.f4182h = z1Var;
        this.f4186l = aVar;
        z1Var.k(b7.a.i(this.f4179e.getContext()), new Runnable() { // from class: androidx.camera.view.y
            @Override // java.lang.Runnable
            public final void run() {
                d0.m(this.f4278a, z1Var);
            }
        });
        r();
    }

    @Override // androidx.camera.view.n
    void i(Executor executor, m.d dVar) {
        this.f4187m = executor;
    }

    @Override // androidx.camera.view.n
    com.google.common.util.concurrent.f<Void> j() {
        return androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: androidx.camera.view.z
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return d0.n(this.f4280a, aVar);
            }
        });
    }

    public void o() {
        n7.g.g(this.f4243b);
        n7.g.g(this.f4242a);
        TextureView textureView = new TextureView(this.f4243b.getContext());
        this.f4179e = textureView;
        textureView.setLayoutParams(new FrameLayout.LayoutParams(this.f4242a.getWidth(), this.f4242a.getHeight()));
        this.f4179e.setSurfaceTextureListener(new a());
        this.f4243b.removeAllViews();
        this.f4243b.addView(this.f4179e);
    }

    void r() {
        SurfaceTexture surfaceTexture;
        Size size = this.f4242a;
        if (size == null || (surfaceTexture = this.f4180f) == null || this.f4182h == null) {
            return;
        }
        surfaceTexture.setDefaultBufferSize(size.getWidth(), this.f4242a.getHeight());
        final Surface surface = new Surface(this.f4180f);
        final z1 z1Var = this.f4182h;
        final com.google.common.util.concurrent.f<z1.g> fVarA = androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: androidx.camera.view.a0
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return d0.k(this.f4167a, surface, aVar);
            }
        });
        this.f4181g = fVarA;
        fVarA.h(new Runnable() { // from class: androidx.camera.view.b0
            @Override // java.lang.Runnable
            public final void run() {
                d0.l(this.f4170a, surface, fVarA, z1Var);
            }
        }, b7.a.i(this.f4179e.getContext()));
        f();
    }
}
