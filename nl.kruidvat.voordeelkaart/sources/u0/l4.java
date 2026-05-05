package u0;

import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.e0;
import androidx.camera.core.impl.w;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: MeteringRepeatingSession.java */
/* JADX INFO: loaded from: classes.dex */
class l4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DeferrableSurface f74532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.camera.core.impl.w f74533b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Size f74535d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f74537f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y0.x f74536e = new y0.x();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private w.c f74538g = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f74534c = new b();

    /* JADX INFO: compiled from: MeteringRepeatingSession.java */
    class a implements l1.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Surface f74539a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SurfaceTexture f74540b;

        a(Surface surface, SurfaceTexture surfaceTexture) {
            this.f74539a = surface;
            this.f74540b = surfaceTexture;
        }

        @Override // l1.c
        public void b(Throwable th2) {
            throw new IllegalStateException("Future should never fail. Did it get completed by GC?", th2);
        }

        @Override // l1.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(Void r12) {
            this.f74539a.release();
            this.f74540b.release();
        }
    }

    /* JADX INFO: compiled from: MeteringRepeatingSession.java */
    private static class b implements androidx.camera.core.impl.d0<b1.a2> {
        private final androidx.camera.core.impl.k P;

        b() {
            androidx.camera.core.impl.s sVarK0 = androidx.camera.core.impl.s.k0();
            sVarK0.t(androidx.camera.core.impl.d0.f3929y, new r2());
            sVarK0.t(androidx.camera.core.impl.p.f3990j, 34);
            h0(sVarK0);
            this.P = sVarK0;
        }

        private void h0(androidx.camera.core.impl.s sVar) {
            sVar.t(m1.n.N, l4.class);
            sVar.t(m1.n.M, l4.class.getCanonicalName() + "-" + UUID.randomUUID());
        }

        @Override // androidx.camera.core.impl.d0
        public e0.b W() {
            return e0.b.METERING_REPEATING;
        }

        @Override // androidx.camera.core.impl.v
        public androidx.camera.core.impl.k m() {
            return this.P;
        }
    }

    /* JADX INFO: compiled from: MeteringRepeatingSession.java */
    interface c {
        void a();
    }

    l4(v0.b0 b0Var, p3 p3Var, c cVar) {
        this.f74537f = cVar;
        Size sizeG = g(b0Var, p3Var);
        this.f74535d = sizeG;
        b1.y0.a("MeteringRepeating", "MeteringSession SurfaceTexture size: " + sizeG);
        this.f74533b = d();
    }

    public static /* synthetic */ void a(l4 l4Var, androidx.camera.core.impl.w wVar, w.g gVar) {
        l4Var.f74533b = l4Var.d();
        c cVar = l4Var.f74537f;
        if (cVar != null) {
            cVar.a();
        }
    }

    private Size g(v0.b0 b0Var, p3 p3Var) {
        Size[] sizeArrF = b0Var.e().f(34);
        if (sizeArrF == null) {
            b1.y0.c("MeteringRepeating", "Can not get output size list.");
            return new Size(0, 0);
        }
        Size[] sizeArrA = this.f74536e.a(sizeArrF);
        List listAsList = Arrays.asList(sizeArrA);
        Collections.sort(listAsList, new Comparator() { // from class: u0.k4
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                Size size = (Size) obj;
                Size size2 = (Size) obj2;
                return Long.signum((((long) size.getWidth()) * ((long) size.getHeight())) - (((long) size2.getWidth()) * ((long) size2.getHeight())));
            }
        });
        Size sizeF = p3Var.f();
        long jMin = Math.min(((long) sizeF.getWidth()) * ((long) sizeF.getHeight()), 307200L);
        int length = sizeArrA.length;
        Size size = null;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                break;
            }
            Size size2 = sizeArrA[i11];
            long width = ((long) size2.getWidth()) * ((long) size2.getHeight());
            if (width == jMin) {
                return size2;
            }
            if (width <= jMin) {
                i11++;
                size = size2;
            } else if (size != null) {
                return size;
            }
        }
        return (Size) listAsList.get(0);
    }

    void c() {
        b1.y0.a("MeteringRepeating", "MeteringRepeating clear!");
        DeferrableSurface deferrableSurface = this.f74532a;
        if (deferrableSurface != null) {
            deferrableSurface.d();
        }
        this.f74532a = null;
    }

    androidx.camera.core.impl.w d() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(this.f74535d.getWidth(), this.f74535d.getHeight());
        Surface surface = new Surface(surfaceTexture);
        w.b bVarQ = w.b.q(this.f74534c, this.f74535d);
        bVarQ.y(1);
        i1.h1 h1Var = new i1.h1(surface);
        this.f74532a = h1Var;
        l1.n.j(h1Var.k(), new a(surface, surfaceTexture), k1.a.a());
        bVarQ.l(this.f74532a);
        w.c cVar = this.f74538g;
        if (cVar != null) {
            cVar.b();
        }
        w.c cVar2 = new w.c(new w.d() { // from class: u0.j4
            @Override // androidx.camera.core.impl.w.d
            public final void a(androidx.camera.core.impl.w wVar, w.g gVar) {
                l4.a(this.f74490a, wVar, gVar);
            }
        });
        this.f74538g = cVar2;
        bVarQ.r(cVar2);
        return bVarQ.p();
    }

    Size e() {
        return this.f74535d;
    }

    String f() {
        return "MeteringRepeating";
    }

    androidx.camera.core.impl.w h() {
        return this.f74533b;
    }

    androidx.camera.core.impl.d0<?> i() {
        return this.f74534c;
    }
}
