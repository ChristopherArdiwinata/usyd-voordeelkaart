package u0;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Log;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.impl.i;
import androidx.concurrent.futures.c;
import b1.p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import t0.a;
import u0.f1;
import u0.x;

/* JADX INFO: compiled from: Camera2CapturePipeline.java */
/* JADX INFO: loaded from: classes.dex */
class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f74361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y0.c0 f74362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f74363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i1.d2 f74364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f74365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ScheduledExecutorService f74366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f74367g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f74368h = 1;

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    static class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x f74369a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final y0.o f74370b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f74371c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f74372d = false;

        a(x xVar, int i11, y0.o oVar) {
            this.f74369a = xVar;
            this.f74371c = i11;
            this.f74370b = oVar;
        }

        public static /* synthetic */ Object e(a aVar, c.a aVar2) {
            aVar.f74369a.z().y(aVar2);
            aVar.f74370b.b();
            return "AePreCapture";
        }

        @Override // u0.f1.e
        public com.google.common.util.concurrent.f<Boolean> a(TotalCaptureResult totalCaptureResult) {
            if (this.f74369a.P() || !f1.e(this.f74371c, totalCaptureResult)) {
                return l1.n.p(Boolean.FALSE);
            }
            b1.y0.a("Camera2CapturePipeline", "Trigger AE");
            this.f74372d = true;
            return l1.d.a(androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: u0.d1
                @Override // androidx.concurrent.futures.c.InterfaceC0062c
                public final Object a(c.a aVar) {
                    return f1.a.e(this.f74329a, aVar);
                }
            })).d(new p0.a() { // from class: u0.e1
                @Override // p0.a
                public final Object apply(Object obj) {
                    return Boolean.TRUE;
                }
            }, k1.a.a());
        }

        @Override // u0.f1.e
        public boolean b() {
            return this.f74371c == 0;
        }

        @Override // u0.f1.e
        public void c() {
            if (this.f74372d) {
                b1.y0.a("Camera2CapturePipeline", "cancel TriggerAePreCapture");
                this.f74369a.z().h(false, true);
                this.f74370b.a();
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    static class b implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x f74373a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f74374b = false;

        b(x xVar) {
            this.f74373a = xVar;
        }

        @Override // u0.f1.e
        public com.google.common.util.concurrent.f<Boolean> a(TotalCaptureResult totalCaptureResult) {
            Integer num;
            int iIntValue;
            com.google.common.util.concurrent.f<Boolean> fVarP = l1.n.p(Boolean.TRUE);
            if (totalCaptureResult != null && (num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)) != null && ((iIntValue = num.intValue()) == 1 || iIntValue == 2)) {
                b1.y0.a("Camera2CapturePipeline", "TriggerAf? AF mode auto");
                Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
                if (num2 != null && num2.intValue() == 0) {
                    b1.y0.a("Camera2CapturePipeline", "Trigger AF");
                    this.f74374b = true;
                    this.f74373a.z().z(null, false);
                }
            }
            return fVarP;
        }

        @Override // u0.f1.e
        public boolean b() {
            return true;
        }

        @Override // u0.f1.e
        public void c() {
            if (this.f74374b) {
                b1.y0.a("Camera2CapturePipeline", "cancel TriggerAF");
                this.f74373a.z().h(true, false);
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    static class c implements h1.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f74375a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f74376b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f74377c;

        c(d dVar, Executor executor, int i11) {
            this.f74376b = dVar;
            this.f74375a = executor;
            this.f74377c = i11;
        }

        public static /* synthetic */ Object c(c cVar, c.a aVar) {
            cVar.f74376b.j();
            aVar.c(null);
            return "invokePostCaptureFuture";
        }

        public static /* synthetic */ Void d(TotalCaptureResult totalCaptureResult) {
            return null;
        }

        @Override // h1.l
        public com.google.common.util.concurrent.f<Void> a() {
            b1.y0.a("Camera2CapturePipeline", "invokePreCapture");
            return l1.d.a(this.f74376b.k(this.f74377c)).d(new p0.a() { // from class: u0.h1
                @Override // p0.a
                public final Object apply(Object obj) {
                    return f1.c.d((TotalCaptureResult) obj);
                }
            }, this.f74375a);
        }

        @Override // h1.l
        public com.google.common.util.concurrent.f<Void> b() {
            return androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: u0.g1
                @Override // androidx.concurrent.futures.c.InterfaceC0062c
                public final Object a(c.a aVar) {
                    return f1.c.c(this.f74429a, aVar);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    static class d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final long f74378j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final long f74379k;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f74380a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f74381b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ScheduledExecutorService f74382c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final x f74383d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final y0.o f74384e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f74385f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f74386g = f74378j;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final List<e> f74387h = new ArrayList();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final e f74388i = new a();

        /* JADX INFO: compiled from: Camera2CapturePipeline.java */
        class a implements e {
            a() {
            }

            @Override // u0.f1.e
            public com.google.common.util.concurrent.f<Boolean> a(TotalCaptureResult totalCaptureResult) {
                ArrayList arrayList = new ArrayList();
                Iterator<e> it = d.this.f74387h.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().a(totalCaptureResult));
                }
                return l1.n.x(l1.n.k(arrayList), new p0.a() { // from class: u0.o1
                    @Override // p0.a
                    public final Object apply(Object obj) {
                        return Boolean.valueOf(((List) obj).contains(Boolean.TRUE));
                    }
                }, k1.a.a());
            }

            @Override // u0.f1.e
            public boolean b() {
                Iterator<e> it = d.this.f74387h.iterator();
                while (it.hasNext()) {
                    if (it.next().b()) {
                        return true;
                    }
                }
                return false;
            }

            @Override // u0.f1.e
            public void c() {
                Iterator<e> it = d.this.f74387h.iterator();
                while (it.hasNext()) {
                    it.next().c();
                }
            }
        }

        /* JADX INFO: compiled from: Camera2CapturePipeline.java */
        class b extends i1.l {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c.a f74390a;

            b(c.a aVar) {
                this.f74390a = aVar;
            }

            @Override // i1.l
            public void a(int i11) {
                this.f74390a.f(new ImageCaptureException(3, "Capture request is cancelled because camera is closed", null));
            }

            @Override // i1.l
            public void b(int i11, i1.v vVar) {
                this.f74390a.c(null);
            }

            @Override // i1.l
            public void c(int i11, i1.n nVar) {
                this.f74390a.f(new ImageCaptureException(2, "Capture request failed with reason " + nVar.b(), null));
            }
        }

        static {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            f74378j = timeUnit.toNanos(1L);
            f74379k = timeUnit.toNanos(5L);
        }

        d(int i11, Executor executor, ScheduledExecutorService scheduledExecutorService, x xVar, boolean z11, y0.o oVar) {
            this.f74380a = i11;
            this.f74381b = executor;
            this.f74382c = scheduledExecutorService;
            this.f74383d = xVar;
            this.f74385f = z11;
            this.f74384e = oVar;
        }

        public static /* synthetic */ com.google.common.util.concurrent.f a(d dVar, int i11, TotalCaptureResult totalCaptureResult) {
            if (!dVar.f74383d.P() && f1.e(i11, totalCaptureResult)) {
                dVar.l(f74379k);
            }
            return dVar.f74388i.a(totalCaptureResult);
        }

        public static /* synthetic */ com.google.common.util.concurrent.f d(d dVar, Boolean bool) {
            dVar.getClass();
            return Boolean.TRUE.equals(bool) ? f1.i(dVar.f74386g, dVar.f74382c, dVar.f74383d, new f.a() { // from class: u0.n1
                @Override // u0.f1.f.a
                public final boolean a(TotalCaptureResult totalCaptureResult) {
                    return f1.d(totalCaptureResult, false);
                }
            }) : l1.n.p(null);
        }

        public static /* synthetic */ Object e(d dVar, i.a aVar, c.a aVar2) {
            dVar.getClass();
            aVar.c(dVar.new b(aVar2));
            return "submitStillCapture";
        }

        private void g(i.a aVar) {
            a.C1072a c1072a = new a.C1072a();
            c1072a.f(CaptureRequest.CONTROL_AE_MODE, 3);
            aVar.e(c1072a.c());
        }

        private void h(i.a aVar, androidx.camera.core.impl.i iVar) {
            int i11 = (this.f74380a != 3 || this.f74385f) ? (iVar.k() == -1 || iVar.k() == 5) ? 2 : -1 : 4;
            if (i11 != -1) {
                aVar.u(i11);
            }
            b1.y0.a("Camera2CapturePipeline", "applyStillCaptureTemplate: templateToModify = " + i11);
        }

        private void l(long j11) {
            this.f74386g = j11;
        }

        void f(e eVar) {
            this.f74387h.add(eVar);
        }

        com.google.common.util.concurrent.f<List<Void>> i(final List<androidx.camera.core.impl.i> list, final int i11) {
            l1.d dVarE = l1.d.a(k(i11)).e(new l1.a() { // from class: u0.i1
                @Override // l1.a
                public final com.google.common.util.concurrent.f apply(Object obj) {
                    return this.f74445a.m(list, i11);
                }
            }, this.f74381b);
            dVarE.h(new Runnable() { // from class: u0.j1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f74466a.j();
                }
            }, this.f74381b);
            return dVarE;
        }

        public void j() {
            this.f74388i.c();
        }

        public com.google.common.util.concurrent.f<TotalCaptureResult> k(final int i11) {
            com.google.common.util.concurrent.f<TotalCaptureResult> fVarP = l1.n.p(null);
            if (this.f74387h.isEmpty()) {
                return fVarP;
            }
            return l1.d.a(this.f74388i.b() ? f1.j(this.f74383d, null) : l1.n.p(null)).e(new l1.a() { // from class: u0.l1
                @Override // l1.a
                public final com.google.common.util.concurrent.f apply(Object obj) {
                    return f1.d.a(this.f74524a, i11, (TotalCaptureResult) obj);
                }
            }, this.f74381b).e(new l1.a() { // from class: u0.m1
                @Override // l1.a
                public final com.google.common.util.concurrent.f apply(Object obj) {
                    return f1.d.d(this.f74545a, (Boolean) obj);
                }
            }, this.f74381b);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public com.google.common.util.concurrent.f<List<Void>> m(List<androidx.camera.core.impl.i> list, int i11) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (androidx.camera.core.impl.i iVar : list) {
                final i.a aVarK = i.a.k(iVar);
                i1.v vVarA = null;
                if (iVar.k() == 5 && !this.f74383d.L().h() && !this.f74383d.L().c()) {
                    androidx.camera.core.o oVarF = this.f74383d.L().f();
                    if (oVarF != null) {
                        if (this.f74383d.L().g(oVarF)) {
                            vVarA = i1.w.a(oVarF.v1());
                        } else {
                            b1.y0.c("Camera2CapturePipeline", "Failed to enqueue image to image writer");
                        }
                        if (vVarA == null) {
                            oVarF.close();
                        }
                    } else {
                        b1.y0.a("Camera2CapturePipeline", "ZSL capture skipped due to no valid buffer image");
                    }
                }
                if (vVarA != null) {
                    aVarK.o(vVarA);
                } else {
                    h(aVarK, iVar);
                }
                if (this.f74384e.c(i11)) {
                    g(aVarK);
                }
                arrayList.add(androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: u0.k1
                    @Override // androidx.concurrent.futures.c.InterfaceC0062c
                    public final Object a(c.a aVar) {
                        return f1.d.e(this.f74506a, aVarK, aVar);
                    }
                }));
                arrayList2.add(aVarK.h());
            }
            this.f74383d.d0(arrayList2);
            return l1.n.k(arrayList);
        }
    }

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    interface e {
        com.google.common.util.concurrent.f<Boolean> a(TotalCaptureResult totalCaptureResult);

        boolean b();

        void c();
    }

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    static class f implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c.a<TotalCaptureResult> f74392a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.common.util.concurrent.f<TotalCaptureResult> f74393b = androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: u0.p1
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return f1.f.b(this.f74593a, aVar);
            }
        });

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final a f74394c;

        /* JADX INFO: compiled from: Camera2CapturePipeline.java */
        interface a {
            boolean a(TotalCaptureResult totalCaptureResult);
        }

        f(a aVar) {
            this.f74394c = aVar;
        }

        public static /* synthetic */ Object b(f fVar, c.a aVar) {
            fVar.f74392a = aVar;
            return "waitFor3AResult";
        }

        @Override // u0.x.c
        public boolean a(TotalCaptureResult totalCaptureResult) {
            a aVar = this.f74394c;
            if (aVar != null && !aVar.a(totalCaptureResult)) {
                return false;
            }
            this.f74392a.c(totalCaptureResult);
            return true;
        }

        public com.google.common.util.concurrent.f<TotalCaptureResult> c() {
            return this.f74393b;
        }
    }

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    static class g implements e {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f74395f = TimeUnit.SECONDS.toNanos(2);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x f74396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f74397b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ScheduledExecutorService f74398c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final p0.j f74399d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final y0.b0 f74400e;

        g(x xVar, Executor executor, ScheduledExecutorService scheduledExecutorService, y0.b0 b0Var) {
            this.f74396a = xVar;
            this.f74397b = executor;
            this.f74398c = scheduledExecutorService;
            this.f74400e = b0Var;
            p0.j jVarB = xVar.B();
            Objects.requireNonNull(jVarB);
            this.f74399d = jVarB;
        }

        public static /* synthetic */ void d(g gVar, AtomicReference atomicReference, c.a aVar) {
            gVar.getClass();
            b1.y0.a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: invoking applyScreenFlashUi");
            gVar.f74399d.a(System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(3L), (p0.k) atomicReference.get());
            aVar.c(null);
        }

        public static /* synthetic */ com.google.common.util.concurrent.f h(final g gVar, Void r12) {
            gVar.getClass();
            return androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: u0.r1
                @Override // androidx.concurrent.futures.c.InterfaceC0062c
                public final Object a(c.a aVar) {
                    return f1.g.l(this.f74645a, aVar);
                }
            });
        }

        public static /* synthetic */ Object j(final g gVar, final AtomicReference atomicReference, final c.a aVar) {
            gVar.getClass();
            k1.a.d().execute(new Runnable() { // from class: u0.s1
                @Override // java.lang.Runnable
                public final void run() {
                    f1.g.d(this.f74682a, atomicReference, aVar);
                }
            });
            return "OnScreenFlashStart";
        }

        public static /* synthetic */ void k(c.a aVar) {
            b1.y0.a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: UI change applied");
            aVar.c(null);
        }

        public static /* synthetic */ Object l(g gVar, c.a aVar) {
            if (!gVar.f74400e.a()) {
                aVar.c(null);
                return "EnableTorchInternal";
            }
            b1.y0.a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: enable torch");
            gVar.f74396a.x(2);
            aVar.c(null);
            return "EnableTorchInternal";
        }

        public static /* synthetic */ Object n(AtomicReference atomicReference, final c.a aVar) {
            atomicReference.set(new p0.k() { // from class: u0.u1
                @Override // b1.p0.k
                public final void a() {
                    f1.g.k(aVar);
                }
            });
            return "OnScreenFlashUiApplied";
        }

        public static /* synthetic */ com.google.common.util.concurrent.f p(g gVar, com.google.common.util.concurrent.f fVar, Object obj) {
            gVar.getClass();
            return l1.n.r(TimeUnit.SECONDS.toMillis(3L), gVar.f74398c, null, true, fVar);
        }

        @Override // u0.f1.e
        public com.google.common.util.concurrent.f<Boolean> a(TotalCaptureResult totalCaptureResult) {
            b1.y0.a("Camera2CapturePipeline", "ScreenFlashTask#preCapture");
            final AtomicReference atomicReference = new AtomicReference();
            final com.google.common.util.concurrent.f fVarA = androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: u0.w1
                @Override // androidx.concurrent.futures.c.InterfaceC0062c
                public final Object a(c.a aVar) {
                    return f1.g.n(atomicReference, aVar);
                }
            });
            return l1.d.a(androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: u0.x1
                @Override // androidx.concurrent.futures.c.InterfaceC0062c
                public final Object a(c.a aVar) {
                    return f1.g.j(this.f74830a, atomicReference, aVar);
                }
            })).e(new l1.a() { // from class: u0.y1
                @Override // l1.a
                public final com.google.common.util.concurrent.f apply(Object obj) {
                    return this.f74858a.f74396a.z().n(true);
                }
            }, this.f74397b).e(new l1.a() { // from class: u0.z1
                @Override // l1.a
                public final com.google.common.util.concurrent.f apply(Object obj) {
                    return f1.g.h(this.f74906a, (Void) obj);
                }
            }, this.f74397b).e(new l1.a() { // from class: u0.a2
                @Override // l1.a
                public final com.google.common.util.concurrent.f apply(Object obj) {
                    return f1.g.p(this.f74296a, fVarA, obj);
                }
            }, this.f74397b).e(new l1.a() { // from class: u0.b2
                @Override // l1.a
                public final com.google.common.util.concurrent.f apply(Object obj) {
                    return this.f74303a.f74396a.z().x();
                }
            }, this.f74397b).e(new l1.a() { // from class: u0.c2
                @Override // l1.a
                public final com.google.common.util.concurrent.f apply(Object obj) {
                    f1.g gVar = this.f74317a;
                    return f1.i(f1.g.f74395f, gVar.f74398c, gVar.f74396a, new f1.f.a() { // from class: u0.t1
                        @Override // u0.f1.f.a
                        public final boolean a(TotalCaptureResult totalCaptureResult2) {
                            return f1.d(totalCaptureResult2, false);
                        }
                    });
                }
            }, this.f74397b).d(new p0.a() { // from class: u0.d2
                @Override // p0.a
                public final Object apply(Object obj) {
                    return Boolean.FALSE;
                }
            }, k1.a.a());
        }

        @Override // u0.f1.e
        public boolean b() {
            return false;
        }

        @Override // u0.f1.e
        public void c() {
            b1.y0.a("Camera2CapturePipeline", "ScreenFlashTask#postCapture");
            if (this.f74400e.a()) {
                this.f74396a.x(0);
            }
            this.f74396a.z().n(false).h(new Runnable() { // from class: u0.q1
                @Override // java.lang.Runnable
                public final void run() {
                    Log.d("Camera2CapturePipeline", "enableExternalFlashAeMode disabled");
                }
            }, this.f74397b);
            this.f74396a.z().h(false, true);
            ScheduledExecutorService scheduledExecutorServiceD = k1.a.d();
            final p0.j jVar = this.f74399d;
            Objects.requireNonNull(jVar);
            scheduledExecutorServiceD.execute(new Runnable() { // from class: u0.v1
                @Override // java.lang.Runnable
                public final void run() {
                    jVar.clear();
                }
            });
        }
    }

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    static class h implements e {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f74401g = TimeUnit.SECONDS.toNanos(2);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x f74402a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f74403b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f74404c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Executor f74405d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ScheduledExecutorService f74406e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f74407f;

        h(x xVar, int i11, Executor executor, ScheduledExecutorService scheduledExecutorService, boolean z11) {
            this.f74402a = xVar;
            this.f74403b = i11;
            this.f74405d = executor;
            this.f74406e = scheduledExecutorService;
            this.f74407f = z11;
        }

        public static /* synthetic */ com.google.common.util.concurrent.f d(h hVar, Void r12) {
            return hVar.f74407f ? hVar.f74402a.z().x() : l1.n.p(null);
        }

        public static /* synthetic */ Object e(h hVar, c.a aVar) {
            hVar.f74402a.I().b(aVar, 2);
            return "TorchOn";
        }

        @Override // u0.f1.e
        public com.google.common.util.concurrent.f<Boolean> a(TotalCaptureResult totalCaptureResult) {
            b1.y0.a("Camera2CapturePipeline", "TorchTask#preCapture: isFlashRequired = " + f1.e(this.f74403b, totalCaptureResult));
            if (f1.e(this.f74403b, totalCaptureResult)) {
                if (this.f74402a.P()) {
                    b1.y0.a("Camera2CapturePipeline", "Low-light boost already on, not turn on");
                } else {
                    if (!this.f74402a.S()) {
                        b1.y0.a("Camera2CapturePipeline", "Turn on torch");
                        this.f74404c = true;
                        return l1.d.a(androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: u0.e2
                            @Override // androidx.concurrent.futures.c.InterfaceC0062c
                            public final Object a(c.a aVar) {
                                return f1.h.e(this.f74339a, aVar);
                            }
                        })).e(new l1.a() { // from class: u0.f2
                            @Override // l1.a
                            public final com.google.common.util.concurrent.f apply(Object obj) {
                                return f1.h.d(this.f74408a, (Void) obj);
                            }
                        }, this.f74405d).e(new l1.a() { // from class: u0.g2
                            @Override // l1.a
                            public final com.google.common.util.concurrent.f apply(Object obj) {
                                f1.h hVar = this.f74430a;
                                return f1.i(f1.h.f74401g, hVar.f74406e, hVar.f74402a, new f1.f.a() { // from class: u0.i2
                                    @Override // u0.f1.f.a
                                    public final boolean a(TotalCaptureResult totalCaptureResult2) {
                                        return f1.d(totalCaptureResult2, true);
                                    }
                                });
                            }
                        }, this.f74405d).d(new p0.a() { // from class: u0.h2
                            @Override // p0.a
                            public final Object apply(Object obj) {
                                return Boolean.FALSE;
                            }
                        }, k1.a.a());
                    }
                    b1.y0.a("Camera2CapturePipeline", "Torch already on, not turn on");
                }
            }
            return l1.n.p(Boolean.FALSE);
        }

        @Override // u0.f1.e
        public boolean b() {
            return this.f74403b == 0;
        }

        @Override // u0.f1.e
        public void c() {
            if (this.f74404c) {
                this.f74402a.I().b(null, 0);
                b1.y0.a("Camera2CapturePipeline", "Turning off torch");
                if (this.f74407f) {
                    this.f74402a.z().h(false, true);
                }
            }
        }
    }

    f1(x xVar, v0.b0 b0Var, i1.d2 d2Var, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.f74361a = xVar;
        Integer num = (Integer) b0Var.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        this.f74367g = num != null && num.intValue() == 2;
        this.f74365e = executor;
        this.f74366f = scheduledExecutorService;
        this.f74364d = d2Var;
        this.f74362b = new y0.c0(d2Var);
        this.f74363c = y0.g.a(new b1(b0Var));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean d(TotalCaptureResult totalCaptureResult, boolean z11) {
        if (totalCaptureResult == null) {
            return false;
        }
        return i1.w0.a(new i(totalCaptureResult), z11);
    }

    static boolean e(int i11, TotalCaptureResult totalCaptureResult) {
        b1.y0.a("Camera2CapturePipeline", "isFlashRequired: flashMode = " + i11);
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 == 2) {
                    return false;
                }
                if (i11 != 3) {
                    throw new AssertionError(i11);
                }
            }
            return true;
        }
        Integer num = totalCaptureResult != null ? (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE) : null;
        b1.y0.a("Camera2CapturePipeline", "isFlashRequired: aeState = " + num);
        return num != null && num.intValue() == 4;
    }

    private boolean f(int i11) {
        return this.f74362b.a() || this.f74368h == 3 || i11 == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.google.common.util.concurrent.f<TotalCaptureResult> i(long j11, ScheduledExecutorService scheduledExecutorService, x xVar, f.a aVar) {
        return l1.n.r(TimeUnit.NANOSECONDS.toMillis(j11), scheduledExecutorService, null, true, j(xVar, aVar));
    }

    static com.google.common.util.concurrent.f<TotalCaptureResult> j(final x xVar, f.a aVar) {
        final f fVar = new f(aVar);
        xVar.t(fVar);
        com.google.common.util.concurrent.f<TotalCaptureResult> fVarC = fVar.c();
        fVarC.h(new Runnable() { // from class: u0.c1
            @Override // java.lang.Runnable
            public final void run() {
                xVar.T(fVar);
            }
        }, xVar.f74801c);
        return fVarC;
    }

    d b(int i11, int i12, int i13) {
        int i14;
        y0.o oVar = new y0.o(this.f74364d);
        d dVar = new d(this.f74368h, this.f74365e, this.f74366f, this.f74361a, this.f74367g, oVar);
        if (i11 == 0) {
            dVar.f(new b(this.f74361a));
        }
        if (i12 != 3) {
            if (this.f74363c) {
                if (f(i13)) {
                    i14 = i12;
                    dVar.f(new h(this.f74361a, i14, this.f74365e, this.f74366f, (this.f74362b.a() || this.f74361a.O()) ? false : true));
                } else {
                    i14 = i12;
                    dVar.f(new a(this.f74361a, i14, oVar));
                }
            }
            b1.y0.a("Camera2CapturePipeline", "createPipeline: captureMode = " + i11 + ", flashMode = " + i14 + ", flashType = " + i13 + ", pipeline tasks = " + dVar.f74387h);
            return dVar;
        }
        dVar.f(new g(this.f74361a, this.f74365e, this.f74366f, new y0.b0(this.f74364d)));
        i14 = i12;
        b1.y0.a("Camera2CapturePipeline", "createPipeline: captureMode = " + i11 + ", flashMode = " + i14 + ", flashType = " + i13 + ", pipeline tasks = " + dVar.f74387h);
        return dVar;
    }

    h1.l c(int i11, int i12, int i13) {
        return new c(b(i11, i12, i13), this.f74365e, i12);
    }

    public void g(int i11) {
        this.f74368h = i11;
    }

    public com.google.common.util.concurrent.f<List<Void>> h(List<androidx.camera.core.impl.i> list, int i11, int i12, int i13) {
        return l1.n.s(b(i11, i12, i13).i(list, i12));
    }
}
