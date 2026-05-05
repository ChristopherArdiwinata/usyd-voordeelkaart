package u0;

import a1.l;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionShouldUseMrirQuirk;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.w;
import i1.h2;
import i1.n;
import i1.v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import t0.a;
import u0.z4;

/* JADX INFO: compiled from: ProcessingCaptureSession.java */
/* JADX INFO: loaded from: classes.dex */
final class r4 implements k3 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static List<DeferrableSurface> f74653p = new ArrayList();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static int f74654q = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i1.h2 f74655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y0 f74656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Executor f74657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ScheduledExecutorService f74658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j3 f74659e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private androidx.camera.core.impl.w f74661g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private q2 f74662h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private androidx.camera.core.impl.w f74663i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c f74664j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final d f74666l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f74669o;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<DeferrableSurface> f74660f = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile List<androidx.camera.core.impl.i> f74665k = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private a1.l f74667m = new l.a().d();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private a1.l f74668n = new l.a().d();

    /* JADX INFO: compiled from: ProcessingCaptureSession.java */
    private static class b implements h2.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<i1.l> f74671a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f74672b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private i1.v f74673c;

        /* synthetic */ b(int i11, List list, a aVar) {
            this(i11, list);
        }

        @Override // i1.h2.a
        public void a(int i11) {
            i1.v aVar = this.f74673c;
            if (aVar == null) {
                aVar = new v.a();
            }
            Iterator<i1.l> it = this.f74671a.iterator();
            while (it.hasNext()) {
                it.next().b(this.f74672b, aVar);
            }
        }

        @Override // i1.h2.a
        public void b(int i11) {
            Iterator<i1.l> it = this.f74671a.iterator();
            while (it.hasNext()) {
                it.next().c(this.f74672b, new i1.n(n.a.ERROR));
            }
        }

        @Override // i1.h2.a
        public void c(int i11, long j11) {
            Iterator<i1.l> it = this.f74671a.iterator();
            while (it.hasNext()) {
                it.next().e(this.f74672b);
            }
        }

        @Override // i1.h2.a
        public void d(long j11, int i11, i1.v vVar) {
            this.f74673c = vVar;
        }

        @Override // i1.h2.a
        public void onCaptureProcessProgressed(int i11) {
            Iterator<i1.l> it = this.f74671a.iterator();
            while (it.hasNext()) {
                it.next().d(this.f74672b, i11);
            }
        }

        private b(int i11, List<i1.l> list) {
            this.f74673c = null;
            this.f74672b = i11;
            this.f74671a = list;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ProcessingCaptureSession.java */
    enum c {
        UNINITIALIZED,
        SESSION_INITIALIZED,
        ON_CAPTURE_SESSION_STARTED,
        ON_CAPTURE_SESSION_ENDED,
        DE_INITIALIZED
    }

    r4(i1.h2 h2Var, y0 y0Var, w0.e eVar, Executor executor, ScheduledExecutorService scheduledExecutorService, a1.i iVar) {
        this.f74669o = 0;
        this.f74659e = new j3(eVar, androidx.camera.camera2.internal.compat.quirk.b.b(CaptureSessionShouldUseMrirQuirk.class) != null, iVar);
        this.f74655a = h2Var;
        this.f74656b = y0Var;
        this.f74657c = executor;
        this.f74658d = scheduledExecutorService;
        this.f74664j = c.UNINITIALIZED;
        this.f74666l = new d();
        int i11 = f74654q;
        f74654q = i11 + 1;
        this.f74669o = i11;
        b1.y0.a("ProcessingCaptureSession", "New ProcessingCaptureSession (id=" + this.f74669o + ")");
    }

    public static /* synthetic */ Void j(r4 r4Var, Void r12) {
        r4Var.y(r4Var.f74659e);
        return null;
    }

    public static /* synthetic */ void l(r4 r4Var, DeferrableSurface deferrableSurface) {
        androidx.camera.core.impl.l.c(r4Var.f74660f);
        if (deferrableSurface != null) {
            deferrableSurface.e();
        }
    }

    public static /* synthetic */ com.google.common.util.concurrent.f m(final r4 r4Var, androidx.camera.core.impl.w wVar, CameraDevice cameraDevice, z4.a aVar, List list) {
        i1.x1 x1VarA;
        r4Var.getClass();
        b1.y0.a("ProcessingCaptureSession", "-- getSurfaces done, start init (id=" + r4Var.f74669o + ")");
        if (r4Var.f74664j == c.DE_INITIALIZED) {
            return l1.n.n(new IllegalStateException("SessionProcessorCaptureSession is closed."));
        }
        final DeferrableSurface deferrableSurfaceF = null;
        if (list.contains(null)) {
            return l1.n.n(new DeferrableSurface.SurfaceClosedException("Surface closed", wVar.p().get(list.indexOf(null))));
        }
        i1.x1 x1VarA2 = null;
        i1.x1 x1VarA3 = null;
        i1.x1 x1VarA4 = null;
        for (int i11 = 0; i11 < wVar.p().size(); i11++) {
            DeferrableSurface deferrableSurface = wVar.p().get(i11);
            if (t(deferrableSurface) || u(deferrableSurface)) {
                x1VarA2 = i1.x1.a(deferrableSurface.j().get(), deferrableSurface.h(), deferrableSurface.i());
            } else if (s(deferrableSurface)) {
                x1VarA3 = i1.x1.a(deferrableSurface.j().get(), deferrableSurface.h(), deferrableSurface.i());
            } else if (r(deferrableSurface)) {
                x1VarA4 = i1.x1.a(deferrableSurface.j().get(), deferrableSurface.h(), deferrableSurface.i());
            }
        }
        if (wVar.j() != null) {
            deferrableSurfaceF = wVar.j().f();
            x1VarA = i1.x1.a(deferrableSurfaceF.j().get(), deferrableSurfaceF.h(), deferrableSurfaceF.i());
        } else {
            x1VarA = null;
        }
        r4Var.f74664j = c.SESSION_INITIALIZED;
        try {
            ArrayList arrayList = new ArrayList(r4Var.f74660f);
            if (deferrableSurfaceF != null) {
                arrayList.add(deferrableSurfaceF);
            }
            androidx.camera.core.impl.l.d(arrayList);
            b1.y0.l("ProcessingCaptureSession", "== initSession (id=" + r4Var.f74669o + ")");
            try {
                androidx.camera.core.impl.w wVarK = r4Var.f74655a.k(r4Var.f74656b, i1.y1.a(x1VarA2, x1VarA3, x1VarA4, x1VarA));
                r4Var.f74663i = wVarK;
                wVarK.p().get(0).k().h(new Runnable() { // from class: u0.p4
                    @Override // java.lang.Runnable
                    public final void run() {
                        r4.l(this.f74608a, deferrableSurfaceF);
                    }
                }, k1.a.a());
                for (final DeferrableSurface deferrableSurface2 : r4Var.f74663i.p()) {
                    f74653p.add(deferrableSurface2);
                    deferrableSurface2.k().h(new Runnable() { // from class: u0.q4
                        @Override // java.lang.Runnable
                        public final void run() {
                            r4.f74653p.remove(deferrableSurface2);
                        }
                    }, r4Var.f74657c);
                }
                w.h hVar = new w.h();
                hVar.b(wVar);
                hVar.d();
                hVar.b(r4Var.f74663i);
                n7.g.b(hVar.g(), "Cannot transform the SessionConfig");
                com.google.common.util.concurrent.f<Void> fVarC = r4Var.f74659e.c(hVar.c(), (CameraDevice) n7.g.g(cameraDevice), aVar);
                l1.n.j(fVarC, r4Var.new a(), r4Var.f74657c);
                return fVarC;
            } catch (Throwable th2) {
                b1.y0.d("ProcessingCaptureSession", "initSession failed", th2);
                androidx.camera.core.impl.l.c(r4Var.f74660f);
                if (deferrableSurfaceF != null) {
                    deferrableSurfaceF.e();
                }
                throw th2;
            }
        } catch (DeferrableSurface.SurfaceClosedException e11) {
            return l1.n.n(e11);
        }
    }

    public static /* synthetic */ void n(r4 r4Var) {
        r4Var.getClass();
        b1.y0.a("ProcessingCaptureSession", "== deInitSession (id=" + r4Var.f74669o + ")");
        r4Var.f74655a.e();
    }

    private static void o(List<androidx.camera.core.impl.i> list) {
        for (androidx.camera.core.impl.i iVar : list) {
            Iterator<i1.l> it = iVar.c().iterator();
            while (it.hasNext()) {
                it.next().a(iVar.f());
            }
        }
    }

    private static List<i1.i2> p(List<DeferrableSurface> list) {
        ArrayList arrayList = new ArrayList();
        for (DeferrableSurface deferrableSurface : list) {
            n7.g.b(deferrableSurface instanceof i1.i2, "Surface must be SessionProcessorSurface");
            arrayList.add((i1.i2) deferrableSurface);
        }
        return arrayList;
    }

    private static boolean q(androidx.camera.core.impl.i iVar) {
        for (DeferrableSurface deferrableSurface : iVar.i()) {
            if (t(deferrableSurface) || u(deferrableSurface)) {
                return true;
            }
        }
        return false;
    }

    private static boolean r(DeferrableSurface deferrableSurface) {
        return Objects.equals(deferrableSurface.g(), androidx.camera.core.g.class);
    }

    private static boolean s(DeferrableSurface deferrableSurface) {
        return Objects.equals(deferrableSurface.g(), b1.p0.class);
    }

    private static boolean t(DeferrableSurface deferrableSurface) {
        return Objects.equals(deferrableSurface.g(), b1.g1.class);
    }

    private static boolean u(DeferrableSurface deferrableSurface) {
        return Objects.equals(deferrableSurface.g(), v1.g.class);
    }

    private boolean v(int i11) {
        return i11 == 2 || i11 == 4;
    }

    private void z(a1.l lVar, a1.l lVar2) {
        a.C1072a c1072a = new a.C1072a();
        c1072a.d(lVar);
        c1072a.d(lVar2);
        this.f74655a.j(c1072a.c());
    }

    @Override // u0.k3
    public void a(List<androidx.camera.core.impl.i> list) {
        if (list.isEmpty()) {
            return;
        }
        b1.y0.a("ProcessingCaptureSession", "issueCaptureRequests (id=" + this.f74669o + ") + state =" + this.f74664j);
        int iOrdinal = this.f74664j.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            if (this.f74665k == null) {
                this.f74665k = list;
                return;
            } else {
                o(list);
                b1.y0.a("ProcessingCaptureSession", "cancel the request because are pending un-submitted request");
                return;
            }
        }
        if (iOrdinal == 2) {
            for (androidx.camera.core.impl.i iVar : list) {
                if (v(iVar.k())) {
                    w(iVar);
                } else {
                    x(iVar);
                }
            }
            return;
        }
        if (iOrdinal == 3 || iOrdinal == 4) {
            b1.y0.a("ProcessingCaptureSession", "Run issueCaptureRequests in wrong state, state = " + this.f74664j);
            o(list);
        }
    }

    @Override // u0.k3
    public boolean b() {
        return this.f74659e.b();
    }

    @Override // u0.k3
    public com.google.common.util.concurrent.f<Void> c(final androidx.camera.core.impl.w wVar, final CameraDevice cameraDevice, final z4.a aVar) {
        n7.g.b(this.f74664j == c.UNINITIALIZED, "Invalid state state:" + this.f74664j);
        n7.g.b(wVar.p().isEmpty() ^ true, "SessionConfig contains no surfaces");
        b1.y0.a("ProcessingCaptureSession", "open (id=" + this.f74669o + ")");
        List<DeferrableSurface> listP = wVar.p();
        this.f74660f = listP;
        return l1.d.a(androidx.camera.core.impl.l.e(listP, false, 5000L, this.f74657c, this.f74658d)).e(new l1.a() { // from class: u0.n4
            @Override // l1.a
            public final com.google.common.util.concurrent.f apply(Object obj) {
                return r4.m(this.f74564a, wVar, cameraDevice, aVar, (List) obj);
            }
        }, this.f74657c).d(new p0.a() { // from class: u0.o4
            @Override // p0.a
            public final Object apply(Object obj) {
                return r4.j(this.f74589a, (Void) obj);
            }
        }, this.f74657c);
    }

    @Override // u0.k3
    public void close() {
        b1.y0.a("ProcessingCaptureSession", "close (id=" + this.f74669o + ") state=" + this.f74664j);
        if (this.f74664j == c.ON_CAPTURE_SESSION_STARTED) {
            b1.y0.a("ProcessingCaptureSession", "== onCaptureSessionEnd (id = " + this.f74669o + ")");
            this.f74655a.d();
            q2 q2Var = this.f74662h;
            if (q2Var != null) {
                q2Var.g();
            }
            this.f74664j = c.ON_CAPTURE_SESSION_ENDED;
        }
        this.f74659e.close();
    }

    @Override // u0.k3
    public void d() {
        b1.y0.a("ProcessingCaptureSession", "cancelIssuedCaptureRequests (id=" + this.f74669o + ")");
        if (this.f74665k != null) {
            for (androidx.camera.core.impl.i iVar : this.f74665k) {
                Iterator<i1.l> it = iVar.c().iterator();
                while (it.hasNext()) {
                    it.next().a(iVar.f());
                }
            }
            this.f74665k = null;
        }
    }

    @Override // u0.k3
    public com.google.common.util.concurrent.f<Void> e(boolean z11) {
        b1.y0.a("ProcessingCaptureSession", "release (id=" + this.f74669o + ") mProcessorState=" + this.f74664j);
        com.google.common.util.concurrent.f<Void> fVarE = this.f74659e.e(z11);
        int iOrdinal = this.f74664j.ordinal();
        if (iOrdinal == 1 || iOrdinal == 3) {
            fVarE.h(new Runnable() { // from class: u0.m4
                @Override // java.lang.Runnable
                public final void run() {
                    r4.n(this.f74548a);
                }
            }, k1.a.a());
        }
        this.f74664j = c.DE_INITIALIZED;
        return fVarE;
    }

    @Override // u0.k3
    public List<androidx.camera.core.impl.i> f() {
        return this.f74665k != null ? this.f74665k : Collections.EMPTY_LIST;
    }

    @Override // u0.k3
    public androidx.camera.core.impl.w g() {
        return this.f74661g;
    }

    @Override // u0.k3
    public void h(androidx.camera.core.impl.w wVar) {
        b1.y0.a("ProcessingCaptureSession", "setSessionConfig (id=" + this.f74669o + ")");
        this.f74661g = wVar;
        if (wVar == null) {
            return;
        }
        q2 q2Var = this.f74662h;
        if (q2Var != null) {
            q2Var.k(wVar);
        }
        if (this.f74664j == c.ON_CAPTURE_SESSION_STARTED) {
            l.a aVarE = l.a.e(wVar.g());
            Integer numH = j2.h(wVar.l());
            if (numH != null) {
                aVarE.f(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, numH);
            }
            a1.l lVarD = aVarE.d();
            this.f74667m = lVarD;
            z(lVarD, this.f74668n);
            if (q(wVar.l())) {
                this.f74655a.b(wVar.l().j(), this.f74666l);
            } else {
                this.f74655a.a();
            }
        }
    }

    void w(androidx.camera.core.impl.i iVar) {
        l.a aVarE = l.a.e(iVar.g());
        androidx.camera.core.impl.k kVarG = iVar.g();
        k.a<Integer> aVar = androidx.camera.core.impl.i.f3964i;
        if (kVarG.b(aVar)) {
            aVarE.f(CaptureRequest.JPEG_ORIENTATION, (Integer) iVar.g().a(aVar));
        }
        androidx.camera.core.impl.k kVarG2 = iVar.g();
        k.a<Integer> aVar2 = androidx.camera.core.impl.i.f3965j;
        if (kVarG2.b(aVar2)) {
            aVarE.f(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) iVar.g().a(aVar2)).byteValue()));
        }
        a1.l lVarD = aVarE.d();
        this.f74668n = lVarD;
        z(this.f74667m, lVarD);
        this.f74655a.g(iVar.m(), iVar.j(), new b(iVar.f(), iVar.c(), null));
    }

    void x(androidx.camera.core.impl.i iVar) {
        b1.y0.a("ProcessingCaptureSession", "issueTriggerRequest");
        a1.l lVarD = l.a.e(iVar.g()).d();
        Iterator<k.a<?>> it = lVarD.e().iterator();
        while (it.hasNext()) {
            CaptureRequest.Key key = (CaptureRequest.Key) it.next().d();
            if (key.equals(CaptureRequest.CONTROL_AF_TRIGGER) || key.equals(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER)) {
                this.f74655a.c(lVarD, iVar.j(), new b(iVar.f(), iVar.c(), null));
                return;
            }
        }
        o(Arrays.asList(iVar));
    }

    void y(j3 j3Var) {
        if (this.f74664j != c.SESSION_INITIALIZED) {
            return;
        }
        this.f74662h = new q2(j3Var, p(this.f74663i.p()));
        b1.y0.a("ProcessingCaptureSession", "== onCaptureSessinStarted (id = " + this.f74669o + ")");
        this.f74655a.i(this.f74662h);
        this.f74664j = c.ON_CAPTURE_SESSION_STARTED;
        androidx.camera.core.impl.w wVar = this.f74661g;
        if (wVar != null) {
            h(wVar);
        }
        if (this.f74665k != null) {
            a(this.f74665k);
            this.f74665k = null;
        }
    }

    /* JADX INFO: compiled from: ProcessingCaptureSession.java */
    class a implements l1.c<Void> {
        a() {
        }

        @Override // l1.c
        public void b(Throwable th2) {
            b1.y0.d("ProcessingCaptureSession", "open session failed ", th2);
            r4.this.close();
            r4.this.e(false);
        }

        @Override // l1.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(Void r12) {
        }
    }

    /* JADX INFO: compiled from: ProcessingCaptureSession.java */
    private static class d implements h2.a {
        d() {
        }

        @Override // i1.h2.a
        public void a(int i11) {
        }

        @Override // i1.h2.a
        public void b(int i11) {
        }

        @Override // i1.h2.a
        public void e(int i11) {
        }

        @Override // i1.h2.a
        public void onCaptureSequenceAborted(int i11) {
        }

        @Override // i1.h2.a
        public void c(int i11, long j11) {
        }

        @Override // i1.h2.a
        public void d(long j11, int i11, i1.v vVar) {
        }
    }

    @Override // u0.k3
    public void i(Map<DeferrableSurface, Long> map) {
    }
}
