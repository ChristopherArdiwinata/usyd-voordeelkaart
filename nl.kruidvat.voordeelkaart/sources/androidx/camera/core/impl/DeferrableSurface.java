package androidx.camera.core.impl;

import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.concurrent.futures.c;
import b1.y0;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class DeferrableSurface {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Size f3880k = new Size(0, 0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final boolean f3881l = y0.f("DeferrableSurface");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final AtomicInteger f3882m = new AtomicInteger(0);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final AtomicInteger f3883n = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f3884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c.a<Void> f3887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.common.util.concurrent.f<Void> f3888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c.a<Void> f3889f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.common.util.concurrent.f<Void> f3890g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Size f3891h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f3892i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    Class<?> f3893j;

    public static final class SurfaceClosedException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        DeferrableSurface f3894a;

        public SurfaceClosedException(String str, DeferrableSurface deferrableSurface) {
            super(str);
            this.f3894a = deferrableSurface;
        }

        public DeferrableSurface a() {
            return this.f3894a;
        }
    }

    public static final class SurfaceUnavailableException extends Exception {
        public SurfaceUnavailableException(String str) {
            super(str);
        }
    }

    public DeferrableSurface() {
        this(f3880k, 0);
    }

    public static /* synthetic */ Object a(DeferrableSurface deferrableSurface, c.a aVar) {
        synchronized (deferrableSurface.f3884a) {
            deferrableSurface.f3887d = aVar;
        }
        return "DeferrableSurface-termination(" + deferrableSurface + ")";
    }

    public static /* synthetic */ Object b(DeferrableSurface deferrableSurface, c.a aVar) {
        synchronized (deferrableSurface.f3884a) {
            deferrableSurface.f3889f = aVar;
        }
        return "DeferrableSurface-close(" + deferrableSurface + ")";
    }

    public static /* synthetic */ void c(DeferrableSurface deferrableSurface, String str) {
        deferrableSurface.getClass();
        try {
            deferrableSurface.f3888e.get();
            deferrableSurface.n("Surface terminated", f3883n.decrementAndGet(), f3882m.get());
        } catch (Exception e11) {
            y0.c("DeferrableSurface", "Unexpected surface termination for " + deferrableSurface + "\nStack Trace:\n" + str);
            synchronized (deferrableSurface.f3884a) {
                throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", deferrableSurface, Boolean.valueOf(deferrableSurface.f3886c), Integer.valueOf(deferrableSurface.f3885b)), e11);
            }
        }
    }

    private void n(String str, int i11, int i12) {
        if (!f3881l && y0.f("DeferrableSurface")) {
            y0.a("DeferrableSurface", "DeferrableSurface usage statistics may be inaccurate since debug logging was not enabled at static initialization time. App restart may be required to enable accurate usage statistics.");
        }
        y0.a("DeferrableSurface", str + "[total_surfaces=" + i11 + ", used_surfaces=" + i12 + "](" + this + "}");
    }

    public void d() {
        c.a<Void> aVar;
        synchronized (this.f3884a) {
            try {
                if (this.f3886c) {
                    aVar = null;
                } else {
                    this.f3886c = true;
                    this.f3889f.c(null);
                    if (this.f3885b == 0) {
                        aVar = this.f3887d;
                        this.f3887d = null;
                    } else {
                        aVar = null;
                    }
                    if (y0.f("DeferrableSurface")) {
                        y0.a("DeferrableSurface", "surface closed,  useCount=" + this.f3885b + " closed=true " + this);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (aVar != null) {
            aVar.c(null);
        }
    }

    public void e() {
        c.a<Void> aVar;
        synchronized (this.f3884a) {
            try {
                int i11 = this.f3885b;
                if (i11 == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                int i12 = i11 - 1;
                this.f3885b = i12;
                if (i12 == 0 && this.f3886c) {
                    aVar = this.f3887d;
                    this.f3887d = null;
                } else {
                    aVar = null;
                }
                if (y0.f("DeferrableSurface")) {
                    y0.a("DeferrableSurface", "use count-1,  useCount=" + this.f3885b + " closed=" + this.f3886c + " " + this);
                    if (this.f3885b == 0) {
                        n("Surface no longer in use", f3883n.get(), f3882m.decrementAndGet());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (aVar != null) {
            aVar.c(null);
        }
    }

    public com.google.common.util.concurrent.f<Void> f() {
        return l1.n.s(this.f3890g);
    }

    public Class<?> g() {
        return this.f3893j;
    }

    public Size h() {
        return this.f3891h;
    }

    public int i() {
        return this.f3892i;
    }

    public final com.google.common.util.concurrent.f<Surface> j() {
        synchronized (this.f3884a) {
            try {
                if (this.f3886c) {
                    return l1.n.n(new SurfaceClosedException("DeferrableSurface already closed.", this));
                }
                return o();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public com.google.common.util.concurrent.f<Void> k() {
        return l1.n.s(this.f3888e);
    }

    public void l() throws SurfaceClosedException {
        synchronized (this.f3884a) {
            try {
                int i11 = this.f3885b;
                if (i11 == 0 && this.f3886c) {
                    throw new SurfaceClosedException("Cannot begin use on a closed surface.", this);
                }
                this.f3885b = i11 + 1;
                if (y0.f("DeferrableSurface")) {
                    if (this.f3885b == 1) {
                        n("New surface in use", f3883n.get(), f3882m.incrementAndGet());
                    }
                    y0.a("DeferrableSurface", "use count+1, useCount=" + this.f3885b + " " + this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean m() {
        boolean z11;
        synchronized (this.f3884a) {
            z11 = this.f3886c;
        }
        return z11;
    }

    protected abstract com.google.common.util.concurrent.f<Surface> o();

    public void p(Class<?> cls) {
        this.f3893j = cls;
    }

    public DeferrableSurface(Size size, int i11) {
        this.f3884a = new Object();
        this.f3885b = 0;
        this.f3886c = false;
        this.f3891h = size;
        this.f3892i = i11;
        com.google.common.util.concurrent.f<Void> fVarA = androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: i1.x0
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return DeferrableSurface.a(this.f35995a, aVar);
            }
        });
        this.f3888e = fVarA;
        this.f3890g = androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: i1.y0
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return DeferrableSurface.b(this.f35996a, aVar);
            }
        });
        if (y0.f("DeferrableSurface")) {
            n("Surface created", f3883n.incrementAndGet(), f3882m.get());
            final String stackTraceString = Log.getStackTraceString(new Exception());
            fVarA.h(new Runnable() { // from class: i1.z0
                @Override // java.lang.Runnable
                public final void run() {
                    DeferrableSurface.c(this.f35998a, stackTraceString);
                }
            }, k1.a.a());
        }
    }
}
