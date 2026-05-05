package u0;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureNoResponseQuirk;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.i;
import androidx.camera.core.impl.utils.SurfaceUtil;
import androidx.camera.core.impl.w;
import androidx.concurrent.futures.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import u0.k5;
import u0.t2;
import u0.z4;

/* JADX INFO: compiled from: CaptureSession.java */
/* JADX INFO: loaded from: classes.dex */
final class j3 implements k3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f74467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<androidx.camera.core.impl.i> f74468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f74469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    z4.a f74470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    z4 f74471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    androidx.camera.core.impl.w f74472f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<DeferrableSurface, Surface> f74473g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    List<DeferrableSurface> f74474h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    c f74475i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    c f74476j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    com.google.common.util.concurrent.f<Void> f74477k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    c.a<Void> f74478l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Map<DeferrableSurface, Long> f74479m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final y0.w f74480n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final y0.a0 f74481o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final y0.t f74482p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final w0.e f74483q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final y0.z f74484r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f74485s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final a1.i f74486t;

    /* JADX INFO: compiled from: CaptureSession.java */
    class b extends CameraCaptureSession.CaptureCallback {
        b() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            synchronized (j3.this.f74467a) {
                try {
                    androidx.camera.core.impl.w wVar = j3.this.f74472f;
                    if (wVar == null) {
                        return;
                    }
                    androidx.camera.core.impl.i iVarL = wVar.l();
                    b1.y0.a("CaptureSession", "Submit FLASH_MODE_OFF request");
                    j3 j3Var = j3.this;
                    j3Var.a(Collections.singletonList(j3Var.f74481o.a(iVarL)));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: CaptureSession.java */
    enum c {
        UNINITIALIZED,
        RELEASED,
        INITIALIZED,
        GET_SURFACE,
        RELEASING,
        CLOSED,
        OPENING,
        OPENED
    }

    /* JADX INFO: compiled from: CaptureSession.java */
    final class d extends z4.c {
        d() {
        }

        @Override // u0.z4.c
        public void t(z4 z4Var) {
            synchronized (j3.this.f74467a) {
                try {
                    switch (j3.this.f74476j) {
                        case UNINITIALIZED:
                        case INITIALIZED:
                        case GET_SURFACE:
                        case OPENED:
                            throw new IllegalStateException("onConfigureFailed() should not be possible in state: " + j3.this.f74476j);
                        case RELEASED:
                            b1.y0.a("CaptureSession", "ConfigureFailed callback after change to RELEASED state");
                            break;
                        case RELEASING:
                        case CLOSED:
                        case OPENING:
                            j3.this.t();
                            break;
                    }
                    b1.y0.c("CaptureSession", "CameraCaptureSession.onConfigureFailed() " + j3.this.f74476j);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // u0.z4.c
        public void u(z4 z4Var) {
            synchronized (j3.this.f74467a) {
                try {
                    switch (j3.this.f74476j) {
                        case UNINITIALIZED:
                        case RELEASED:
                        case INITIALIZED:
                        case GET_SURFACE:
                        case OPENED:
                            throw new IllegalStateException("onConfigured() should not be possible in state: " + j3.this.f74476j);
                        case RELEASING:
                            z4Var.close();
                            break;
                        case CLOSED:
                            j3.this.f74471e = z4Var;
                            break;
                        case OPENING:
                            j3.this.B(c.OPENED);
                            j3.this.f74471e = z4Var;
                            b1.y0.a("CaptureSession", "Attempting to send capture request onConfigured");
                            j3 j3Var = j3.this;
                            j3Var.z(j3Var.f74472f);
                            j3.this.y();
                            break;
                    }
                    b1.y0.a("CaptureSession", "CameraCaptureSession.onConfigured() mState=" + j3.this.f74476j);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // u0.z4.c
        public void v(z4 z4Var) {
            synchronized (j3.this.f74467a) {
                try {
                    if (j3.this.f74476j.ordinal() == 0) {
                        throw new IllegalStateException("onReady() should not be possible in state: " + j3.this.f74476j);
                    }
                    b1.y0.a("CaptureSession", "CameraCaptureSession.onReady() " + j3.this.f74476j);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // u0.z4.c
        /* JADX INFO: renamed from: w */
        public void C(z4 z4Var) {
            synchronized (j3.this.f74467a) {
                try {
                    if (j3.this.f74476j == c.UNINITIALIZED) {
                        throw new IllegalStateException("onSessionFinished() should not be possible in state: " + j3.this.f74476j);
                    }
                    b1.y0.a("CaptureSession", "onSessionFinished()");
                    j3.this.t();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    j3(w0.e eVar) {
        this(eVar, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.common.util.concurrent.f<Void> A(List<Surface> list, androidx.camera.core.impl.w wVar, CameraDevice cameraDevice) {
        synchronized (this.f74467a) {
            try {
                int iOrdinal = this.f74476j.ordinal();
                if (iOrdinal == 0 || iOrdinal == 7 || iOrdinal == 2) {
                    return l1.n.n(new IllegalStateException("openCaptureSession() should not be possible in state: " + this.f74476j));
                }
                if (iOrdinal != 3) {
                    return l1.n.n(new CancellationException("openCaptureSession() not execute in state: " + this.f74476j));
                }
                this.f74473g.clear();
                for (int i11 = 0; i11 < list.size(); i11++) {
                    this.f74473g.put(this.f74474h.get(i11), list.get(i11));
                }
                B(c.OPENING);
                b1.y0.a("CaptureSession", "Opening capture session.");
                z4.c cVarY = k5.y(this.f74469c, new k5.a(wVar.m()));
                t0.a aVar = new t0.a(wVar.g());
                i.a aVarK = i.a.k(wVar.l());
                Map map = new HashMap();
                if (this.f74485s && Build.VERSION.SDK_INT >= 35) {
                    map = s(w(wVar.i()), this.f74473g);
                }
                ArrayList arrayList = new ArrayList();
                String strL0 = aVar.l0(null);
                for (w.f fVar : wVar.i()) {
                    w0.i iVarU = (!this.f74485s || Build.VERSION.SDK_INT < 35) ? null : (w0.i) map.get(fVar);
                    if (iVarU == null) {
                        iVarU = u(fVar, this.f74473g, strL0);
                        if (this.f74479m.containsKey(fVar.f())) {
                            iVarU.h(this.f74479m.get(fVar.f()).longValue());
                        }
                    }
                    arrayList.add(iVarU);
                }
                w0.o oVarO = this.f74470d.o(wVar.n(), v(arrayList), cVarY);
                if (wVar.q() == 5 && wVar.h() != null) {
                    oVarO.f(w0.h.b(wVar.h()));
                }
                try {
                    CaptureRequest captureRequestF = j2.f(aVarK.h(), cameraDevice, this.f74484r);
                    if (captureRequestF != null) {
                        a1.i iVar = this.f74486t;
                        if (iVar != null) {
                            iVar.a(captureRequestF);
                        }
                        oVarO.g(captureRequestF);
                    }
                    return this.f74470d.k(cameraDevice, oVarO, this.f74474h);
                } catch (CameraAccessException e11) {
                    return l1.n.n(e11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(c cVar) {
        if (cVar.ordinal() > this.f74475i.ordinal()) {
            this.f74475i = cVar;
        }
        this.f74476j = cVar;
        if (!ka.a.h() || this.f74475i.ordinal() < c.GET_SURFACE.ordinal()) {
            return;
        }
        ka.a.j("CX:C2State[" + String.format("CaptureSession@%x", Integer.valueOf(hashCode())) + "]", cVar.ordinal());
    }

    public static /* synthetic */ void j(j3 j3Var) {
        synchronized (j3Var.f74467a) {
            if (j3Var.f74468b.isEmpty()) {
                return;
            }
            try {
                j3Var.x(j3Var.f74468b);
            } finally {
                j3Var.f74468b.clear();
            }
        }
    }

    public static /* synthetic */ Object k(j3 j3Var, c.a aVar) {
        String str;
        synchronized (j3Var.f74467a) {
            n7.g.j(j3Var.f74478l == null, "Release completer expected to be null");
            j3Var.f74478l = aVar;
            str = "Release[session=" + j3Var + "]";
        }
        return str;
    }

    public static /* synthetic */ void m(j3 j3Var, CameraCaptureSession cameraCaptureSession, int i11, boolean z11) {
        synchronized (j3Var.f74467a) {
            try {
                if (j3Var.f74476j == c.OPENED) {
                    j3Var.z(j3Var.f74472f);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private int q(List<CaptureRequest> list, t2 t2Var) throws CameraAccessException {
        t2 t2Var2 = new t2();
        int iM = -1;
        for (CaptureRequest captureRequest : list) {
            z4 z4Var = this.f74471e;
            Objects.requireNonNull(z4Var);
            List<CaptureRequest> listI = z4Var.i(captureRequest);
            Iterator<CaptureRequest> it = listI.iterator();
            while (it.hasNext()) {
                t2Var2.a(it.next(), Collections.singletonList(new s4(captureRequest, t2Var)));
            }
            iM = this.f74471e.m(listI, t2Var2);
        }
        return iM;
    }

    private CameraCaptureSession.CaptureCallback r(List<i1.l> list, CameraCaptureSession.CaptureCallback... captureCallbackArr) {
        ArrayList arrayList = new ArrayList(list.size() + captureCallbackArr.length);
        Iterator<i1.l> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(c3.a(it.next()));
        }
        Collections.addAll(arrayList, captureCallbackArr);
        return z0.a(arrayList);
    }

    private static Map<w.f, w0.i> s(Map<Integer, List<w.f>> map, Map<DeferrableSurface, Surface> map2) {
        HashMap map3 = new HashMap();
        for (Integer num : map.keySet()) {
            num.intValue();
            ArrayList arrayList = new ArrayList();
            int i11 = 0;
            for (w.f fVar : map.get(num)) {
                SurfaceUtil.a aVarA = SurfaceUtil.a(map2.get(fVar.f()));
                if (i11 == 0) {
                    i11 = aVarA.f4003a;
                }
                e3.a();
                int i12 = aVarA.f4004b;
                int i13 = aVarA.f4005c;
                String strD = fVar.d();
                Objects.requireNonNull(strD);
                arrayList.add(d3.a(i12, i13, strD));
            }
            if (i11 == 0 || arrayList.isEmpty()) {
                b1.y0.c("CaptureSession", "Skips to create instances for multi-resolution output. imageFormat: " + i11 + ", streamInfos size: " + arrayList.size());
            } else {
                List listCreateInstancesForMultiResolutionOutput = OutputConfiguration.createInstancesForMultiResolutionOutput(arrayList, i11);
                if (listCreateInstancesForMultiResolutionOutput != null) {
                    for (w.f fVar2 : map.get(num)) {
                        OutputConfiguration outputConfiguration = (OutputConfiguration) listCreateInstancesForMultiResolutionOutput.remove(0);
                        outputConfiguration.addSurface(map2.get(fVar2.f()));
                        map3.put(fVar2, new w0.i(outputConfiguration));
                    }
                }
            }
        }
        return map3;
    }

    private w0.i u(w.f fVar, Map<DeferrableSurface, Surface> map, String str) {
        long jLongValue;
        DynamicRangeProfiles dynamicRangeProfilesD;
        Surface surface = map.get(fVar.f());
        n7.g.h(surface, "Surface in OutputConfig not found in configuredSurfaceMap.");
        w0.i iVar = new w0.i(fVar.g(), surface);
        if (str != null) {
            iVar.g(str);
        } else {
            iVar.g(fVar.d());
        }
        if (fVar.c() == 0) {
            iVar.f(1);
        } else if (fVar.c() == 1) {
            iVar.f(2);
        }
        if (!fVar.e().isEmpty()) {
            iVar.b();
            Iterator<DeferrableSurface> it = fVar.e().iterator();
            while (it.hasNext()) {
                Surface surface2 = map.get(it.next());
                n7.g.h(surface2, "Surface in OutputConfig not found in configuredSurfaceMap.");
                iVar.a(surface2);
            }
        }
        if (Build.VERSION.SDK_INT < 33 || (dynamicRangeProfilesD = this.f74483q.d()) == null) {
            jLongValue = 1;
        } else {
            b1.f0 f0VarB = fVar.b();
            Long lA = w0.c.a(f0VarB, dynamicRangeProfilesD);
            if (lA == null) {
                b1.y0.c("CaptureSession", "Requested dynamic range is not supported. Defaulting to STANDARD dynamic range profile.\nRequested dynamic range:\n  " + f0VarB);
                jLongValue = 1;
            } else {
                jLongValue = lA.longValue();
            }
        }
        iVar.e(jLongValue);
        return iVar;
    }

    private List<w0.i> v(List<w0.i> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (w0.i iVar : list) {
            if (!arrayList.contains(iVar.d())) {
                arrayList.add(iVar.d());
                arrayList2.add(iVar);
            }
        }
        return arrayList2;
    }

    private static Map<Integer, List<w.f>> w(Collection<w.f> collection) {
        HashMap map = new HashMap();
        for (w.f fVar : collection) {
            if (fVar.g() > 0 && fVar.e().isEmpty()) {
                List arrayList = (List) map.get(Integer.valueOf(fVar.g()));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(Integer.valueOf(fVar.g()), arrayList);
                }
                arrayList.add(fVar);
            }
        }
        HashMap map2 = new HashMap();
        for (Integer num : map.keySet()) {
            num.intValue();
            if (((List) map.get(num)).size() >= 2) {
                map2.put(num, (List) map.get(num));
            }
        }
        return map2;
    }

    void C() {
        synchronized (this.f74467a) {
            if (this.f74476j == c.OPENED) {
                try {
                    this.f74471e.a();
                } catch (CameraAccessException e11) {
                    b1.y0.d("CaptureSession", "Unable to stop repeating.", e11);
                }
            } else {
                b1.y0.c("CaptureSession", "Unable to stop repeating. Incorrect state:" + this.f74476j);
            }
        }
    }

    @Override // u0.k3
    public void a(List<androidx.camera.core.impl.i> list) {
        synchronized (this.f74467a) {
            try {
                switch (this.f74476j) {
                    case UNINITIALIZED:
                        throw new IllegalStateException("issueCaptureRequests() should not be possible in state: " + this.f74476j);
                    case RELEASED:
                    case RELEASING:
                    case CLOSED:
                        throw new IllegalStateException("Cannot issue capture request on a closed/released session.");
                    case INITIALIZED:
                    case GET_SURFACE:
                    case OPENING:
                        this.f74468b.addAll(list);
                        break;
                    case OPENED:
                        this.f74468b.addAll(list);
                        y();
                        break;
                }
            } finally {
            }
        }
    }

    @Override // u0.k3
    public boolean b() {
        boolean z11;
        synchronized (this.f74467a) {
            try {
                c cVar = this.f74476j;
                z11 = cVar == c.OPENED || cVar == c.OPENING;
            } finally {
            }
        }
        return z11;
    }

    @Override // u0.k3
    public com.google.common.util.concurrent.f<Void> c(final androidx.camera.core.impl.w wVar, final CameraDevice cameraDevice, z4.a aVar) {
        synchronized (this.f74467a) {
            try {
                if (this.f74476j.ordinal() == 2) {
                    B(c.GET_SURFACE);
                    ArrayList arrayList = new ArrayList(wVar.p());
                    this.f74474h = arrayList;
                    this.f74470d = aVar;
                    l1.d dVarE = l1.d.a(aVar.j(arrayList, 5000L)).e(new l1.a() { // from class: u0.g3
                        @Override // l1.a
                        public final com.google.common.util.concurrent.f apply(Object obj) {
                            return this.f74431a.A((List) obj, wVar, cameraDevice);
                        }
                    }, this.f74470d.c());
                    l1.n.j(dVarE, new a(), this.f74470d.c());
                    return l1.n.s(dVarE);
                }
                b1.y0.c("CaptureSession", "Open not allowed in state: " + this.f74476j);
                return l1.n.n(new IllegalStateException("open() should not allow the state: " + this.f74476j));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // u0.k3
    public void close() {
        synchronized (this.f74467a) {
            try {
                int iOrdinal = this.f74476j.ordinal();
                if (iOrdinal == 0) {
                    throw new IllegalStateException("close() should not be possible in state: " + this.f74476j);
                }
                if (iOrdinal == 2) {
                    B(c.RELEASED);
                } else if (iOrdinal == 3) {
                    n7.g.h(this.f74470d, "The Opener shouldn't null in state:" + this.f74476j);
                    this.f74470d.stop();
                    B(c.RELEASED);
                } else if (iOrdinal == 6 || iOrdinal == 7) {
                    n7.g.h(this.f74470d, "The Opener shouldn't null in state:" + this.f74476j);
                    this.f74470d.stop();
                    B(c.CLOSED);
                    this.f74482p.g();
                    this.f74472f = null;
                }
            } finally {
            }
        }
    }

    @Override // u0.k3
    public void d() {
        ArrayList<androidx.camera.core.impl.i> arrayList;
        synchronized (this.f74467a) {
            try {
                if (this.f74468b.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(this.f74468b);
                    this.f74468b.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (arrayList != null) {
            for (androidx.camera.core.impl.i iVar : arrayList) {
                Iterator<i1.l> it = iVar.c().iterator();
                while (it.hasNext()) {
                    it.next().a(iVar.f());
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0054 A[Catch: all -> 0x001a, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x000b, B:29:0x008d, B:8:0x0010, B:11:0x0016, B:17:0x0025, B:16:0x001e, B:18:0x002a, B:20:0x0054, B:21:0x0058, B:23:0x005c, B:24:0x0067, B:25:0x0069, B:27:0x006b, B:28:0x0088, B:32:0x0094, B:33:0x00ac), top: B:38:0x0003, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005c A[Catch: all -> 0x001a, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x000b, B:29:0x008d, B:8:0x0010, B:11:0x0016, B:17:0x0025, B:16:0x001e, B:18:0x002a, B:20:0x0054, B:21:0x0058, B:23:0x005c, B:24:0x0067, B:25:0x0069, B:27:0x006b, B:28:0x0088, B:32:0x0094, B:33:0x00ac), top: B:38:0x0003, inners: #0 }] */
    @Override // u0.k3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.common.util.concurrent.f<java.lang.Void> e(boolean r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f74467a
            monitor-enter(r0)
            u0.j3$c r1 = r3.f74476j     // Catch: java.lang.Throwable -> L1a
            int r1 = r1.ordinal()     // Catch: java.lang.Throwable -> L1a
            if (r1 == 0) goto L94
            switch(r1) {
                case 2: goto L88;
                case 3: goto L6b;
                case 4: goto L58;
                case 5: goto L10;
                case 6: goto L2a;
                case 7: goto L10;
                default: goto Le;
            }     // Catch: java.lang.Throwable -> L1a
        Le:
            goto L8d
        L10:
            u0.z4 r1 = r3.f74471e     // Catch: java.lang.Throwable -> L1a
            if (r1 == 0) goto L2a
            if (r4 == 0) goto L25
            r1.b()     // Catch: java.lang.Throwable -> L1a android.hardware.camera2.CameraAccessException -> L1d
            goto L25
        L1a:
            r4 = move-exception
            goto Lad
        L1d:
            r4 = move-exception
            java.lang.String r1 = "CaptureSession"
            java.lang.String r2 = "Unable to abort captures."
            b1.y0.d(r1, r2, r4)     // Catch: java.lang.Throwable -> L1a
        L25:
            u0.z4 r4 = r3.f74471e     // Catch: java.lang.Throwable -> L1a
            r4.close()     // Catch: java.lang.Throwable -> L1a
        L2a:
            u0.j3$c r4 = u0.j3.c.RELEASING     // Catch: java.lang.Throwable -> L1a
            r3.B(r4)     // Catch: java.lang.Throwable -> L1a
            y0.t r4 = r3.f74482p     // Catch: java.lang.Throwable -> L1a
            r4.g()     // Catch: java.lang.Throwable -> L1a
            u0.z4$a r4 = r3.f74470d     // Catch: java.lang.Throwable -> L1a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1a
            r1.<init>()     // Catch: java.lang.Throwable -> L1a
            java.lang.String r2 = "The Opener shouldn't null in state:"
            r1.append(r2)     // Catch: java.lang.Throwable -> L1a
            u0.j3$c r2 = r3.f74476j     // Catch: java.lang.Throwable -> L1a
            r1.append(r2)     // Catch: java.lang.Throwable -> L1a
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L1a
            n7.g.h(r4, r1)     // Catch: java.lang.Throwable -> L1a
            u0.z4$a r4 = r3.f74470d     // Catch: java.lang.Throwable -> L1a
            boolean r4 = r4.stop()     // Catch: java.lang.Throwable -> L1a
            if (r4 == 0) goto L58
            r3.t()     // Catch: java.lang.Throwable -> L1a
            goto L8d
        L58:
            com.google.common.util.concurrent.f<java.lang.Void> r4 = r3.f74477k     // Catch: java.lang.Throwable -> L1a
            if (r4 != 0) goto L67
            u0.f3 r4 = new u0.f3     // Catch: java.lang.Throwable -> L1a
            r4.<init>()     // Catch: java.lang.Throwable -> L1a
            com.google.common.util.concurrent.f r4 = androidx.concurrent.futures.c.a(r4)     // Catch: java.lang.Throwable -> L1a
            r3.f74477k = r4     // Catch: java.lang.Throwable -> L1a
        L67:
            com.google.common.util.concurrent.f<java.lang.Void> r4 = r3.f74477k     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            return r4
        L6b:
            u0.z4$a r4 = r3.f74470d     // Catch: java.lang.Throwable -> L1a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1a
            r1.<init>()     // Catch: java.lang.Throwable -> L1a
            java.lang.String r2 = "The Opener shouldn't null in state:"
            r1.append(r2)     // Catch: java.lang.Throwable -> L1a
            u0.j3$c r2 = r3.f74476j     // Catch: java.lang.Throwable -> L1a
            r1.append(r2)     // Catch: java.lang.Throwable -> L1a
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L1a
            n7.g.h(r4, r1)     // Catch: java.lang.Throwable -> L1a
            u0.z4$a r4 = r3.f74470d     // Catch: java.lang.Throwable -> L1a
            r4.stop()     // Catch: java.lang.Throwable -> L1a
        L88:
            u0.j3$c r4 = u0.j3.c.RELEASED     // Catch: java.lang.Throwable -> L1a
            r3.B(r4)     // Catch: java.lang.Throwable -> L1a
        L8d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            r4 = 0
            com.google.common.util.concurrent.f r4 = l1.n.p(r4)
            return r4
        L94:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L1a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1a
            r1.<init>()     // Catch: java.lang.Throwable -> L1a
            java.lang.String r2 = "release() should not be possible in state: "
            r1.append(r2)     // Catch: java.lang.Throwable -> L1a
            u0.j3$c r2 = r3.f74476j     // Catch: java.lang.Throwable -> L1a
            r1.append(r2)     // Catch: java.lang.Throwable -> L1a
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L1a
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L1a
            throw r4     // Catch: java.lang.Throwable -> L1a
        Lad:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.j3.e(boolean):com.google.common.util.concurrent.f");
    }

    @Override // u0.k3
    public List<androidx.camera.core.impl.i> f() {
        List<androidx.camera.core.impl.i> listUnmodifiableList;
        synchronized (this.f74467a) {
            listUnmodifiableList = Collections.unmodifiableList(this.f74468b);
        }
        return listUnmodifiableList;
    }

    @Override // u0.k3
    public androidx.camera.core.impl.w g() {
        androidx.camera.core.impl.w wVar;
        synchronized (this.f74467a) {
            wVar = this.f74472f;
        }
        return wVar;
    }

    @Override // u0.k3
    public void h(androidx.camera.core.impl.w wVar) {
        synchronized (this.f74467a) {
            try {
                switch (this.f74476j) {
                    case UNINITIALIZED:
                        throw new IllegalStateException("setSessionConfig() should not be possible in state: " + this.f74476j);
                    case RELEASED:
                    case RELEASING:
                    case CLOSED:
                        throw new IllegalStateException("Session configuration cannot be set on a closed/released session.");
                    case INITIALIZED:
                    case GET_SURFACE:
                    case OPENING:
                        this.f74472f = wVar;
                        break;
                    case OPENED:
                        this.f74472f = wVar;
                        if (wVar == null) {
                            return;
                        }
                        if (!this.f74473g.keySet().containsAll(wVar.p())) {
                            b1.y0.c("CaptureSession", "Does not have the proper configured lists");
                            return;
                        } else {
                            b1.y0.a("CaptureSession", "Attempting to submit CaptureRequest after setting");
                            z(this.f74472f);
                        }
                        break;
                }
            } finally {
            }
        }
    }

    @Override // u0.k3
    public void i(Map<DeferrableSurface, Long> map) {
        synchronized (this.f74467a) {
            this.f74479m = map;
        }
    }

    void n() {
        synchronized (this.f74467a) {
            if (this.f74476j == c.OPENED) {
                try {
                    this.f74471e.b();
                } catch (CameraAccessException e11) {
                    b1.y0.d("CaptureSession", "Unable to abort captures.", e11);
                }
            } else {
                b1.y0.c("CaptureSession", "Unable to abort captures. Incorrect state:" + this.f74476j);
            }
        }
    }

    void t() {
        c cVar = this.f74476j;
        c cVar2 = c.RELEASED;
        if (cVar == cVar2) {
            b1.y0.a("CaptureSession", "Skipping finishClose due to being state RELEASED.");
            return;
        }
        B(cVar2);
        this.f74471e = null;
        c.a<Void> aVar = this.f74478l;
        if (aVar != null) {
            aVar.c(null);
            this.f74478l = null;
        }
    }

    int x(List<androidx.camera.core.impl.i> list) {
        t2 t2Var;
        ArrayList arrayList;
        boolean z11;
        synchronized (this.f74467a) {
            try {
                if (this.f74476j != c.OPENED) {
                    b1.y0.a("CaptureSession", "Skipping issueBurstCaptureRequest due to session closed");
                    return -1;
                }
                if (list.isEmpty()) {
                    return -1;
                }
                try {
                    t2Var = new t2();
                    arrayList = new ArrayList();
                    b1.y0.a("CaptureSession", "Issuing capture request.");
                    z11 = false;
                    for (androidx.camera.core.impl.i iVar : list) {
                        if (iVar.i().isEmpty()) {
                            b1.y0.a("CaptureSession", "Skipping issuing empty capture request.");
                        } else {
                            Iterator<DeferrableSurface> it = iVar.i().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    DeferrableSurface next = it.next();
                                    if (!this.f74473g.containsKey(next)) {
                                        b1.y0.a("CaptureSession", "Skipping capture request with invalid surface: " + next);
                                        break;
                                    }
                                } else {
                                    if (iVar.k() == 2) {
                                        z11 = true;
                                    }
                                    i.a aVarK = i.a.k(iVar);
                                    if (iVar.k() == 5 && iVar.d() != null) {
                                        aVarK.o(iVar.d());
                                    }
                                    androidx.camera.core.impl.w wVar = this.f74472f;
                                    if (wVar != null) {
                                        aVarK.e(wVar.l().g());
                                    }
                                    aVarK.e(iVar.g());
                                    CaptureRequest captureRequestE = j2.e(aVarK.h(), this.f74471e.g(), this.f74473g, false, this.f74484r);
                                    if (captureRequestE == null) {
                                        b1.y0.a("CaptureSession", "Skipping issuing request without surface.");
                                        return -1;
                                    }
                                    ArrayList arrayList2 = new ArrayList();
                                    Iterator<i1.l> it2 = iVar.c().iterator();
                                    while (it2.hasNext()) {
                                        c3.b(it2.next(), arrayList2);
                                    }
                                    t2Var.a(captureRequestE, arrayList2);
                                    arrayList.add(captureRequestE);
                                }
                            }
                        }
                    }
                } catch (CameraAccessException e11) {
                    b1.y0.c("CaptureSession", "Unable to access camera: " + e11.getMessage());
                    Thread.dumpStack();
                }
                if (arrayList.isEmpty()) {
                    b1.y0.a("CaptureSession", "Skipping issuing burst request due to no valid request elements");
                    return -1;
                }
                if (this.f74480n.a(arrayList, z11)) {
                    this.f74471e.a();
                    t2Var.c(new t2.a() { // from class: u0.i3
                        @Override // u0.t2.a
                        public final void a(CameraCaptureSession cameraCaptureSession, int i11, boolean z12) {
                            j3.m(this.f74448a, cameraCaptureSession, i11, z12);
                        }
                    });
                }
                if (this.f74481o.b(arrayList, z11)) {
                    t2Var.a(arrayList.get(arrayList.size() - 1), Collections.singletonList(new b()));
                }
                if (this.f74486t != null) {
                    Iterator<CaptureRequest> it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        this.f74486t.a(it3.next());
                    }
                }
                androidx.camera.core.impl.w wVar2 = this.f74472f;
                if (wVar2 == null || wVar2.n() != 1) {
                    return this.f74471e.m(arrayList, t2Var);
                }
                return q(arrayList, t2Var);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    void y() {
        this.f74482p.e().h(new Runnable() { // from class: u0.h3
            @Override // java.lang.Runnable
            public final void run() {
                j3.j(this.f74438a);
            }
        }, k1.a.a());
    }

    int z(androidx.camera.core.impl.w wVar) {
        synchronized (this.f74467a) {
            try {
            } catch (Throwable th2) {
                throw th2;
            }
            if (wVar == null) {
                b1.y0.a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no configuration case.");
                return -1;
            }
            if (this.f74476j != c.OPENED) {
                b1.y0.a("CaptureSession", "Skipping issueRepeatingCaptureRequests due to session closed");
                return -1;
            }
            androidx.camera.core.impl.i iVarL = wVar.l();
            if (iVarL.i().isEmpty()) {
                b1.y0.a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no surface.");
                try {
                    this.f74471e.a();
                } catch (CameraAccessException e11) {
                    b1.y0.c("CaptureSession", "Unable to access camera: " + e11.getMessage());
                    Thread.dumpStack();
                }
                return -1;
            }
            try {
                b1.y0.a("CaptureSession", "Issuing request for session.");
                CaptureRequest captureRequestE = j2.e(iVarL, this.f74471e.g(), this.f74473g, true, this.f74484r);
                if (captureRequestE == null) {
                    b1.y0.a("CaptureSession", "Skipping issuing empty request for session.");
                    return -1;
                }
                CameraCaptureSession.CaptureCallback captureCallbackD = this.f74482p.d(r(iVarL.c(), new CameraCaptureSession.CaptureCallback[0]));
                a1.i iVar = this.f74486t;
                if (iVar != null) {
                    iVar.a(captureRequestE);
                }
                if (wVar.n() != 1) {
                    return this.f74471e.h(captureRequestE, captureCallbackD);
                }
                return this.f74471e.l(this.f74471e.i(captureRequestE), captureCallbackD);
            } catch (CameraAccessException e12) {
                b1.y0.c("CaptureSession", "Unable to access camera: " + e12.getMessage());
                Thread.dumpStack();
                return -1;
            }
            throw th2;
        }
    }

    j3(w0.e eVar, boolean z11) {
        this(eVar, new i1.d2(Collections.EMPTY_LIST), z11, null);
    }

    j3(w0.e eVar, boolean z11, a1.i iVar) {
        this(eVar, new i1.d2(Collections.EMPTY_LIST), z11, iVar);
    }

    j3(w0.e eVar, i1.d2 d2Var, a1.i iVar) {
        this(eVar, d2Var, false, iVar);
    }

    j3(w0.e eVar, i1.d2 d2Var, boolean z11, a1.i iVar) {
        this.f74467a = new Object();
        this.f74468b = new ArrayList();
        this.f74473g = new HashMap();
        this.f74474h = Collections.EMPTY_LIST;
        c cVar = c.UNINITIALIZED;
        this.f74475i = cVar;
        this.f74476j = cVar;
        this.f74479m = new HashMap();
        this.f74480n = new y0.w();
        this.f74481o = new y0.a0();
        B(c.INITIALIZED);
        this.f74483q = eVar;
        this.f74469c = new d();
        this.f74482p = new y0.t(d2Var.a(CaptureNoResponseQuirk.class));
        this.f74484r = new y0.z(d2Var);
        this.f74485s = z11;
        this.f74486t = iVar;
    }

    /* JADX INFO: compiled from: CaptureSession.java */
    class a implements l1.c<Void> {
        a() {
        }

        @Override // l1.c
        public void b(Throwable th2) {
            synchronized (j3.this.f74467a) {
                try {
                    j3.this.f74470d.stop();
                    int iOrdinal = j3.this.f74476j.ordinal();
                    if ((iOrdinal == 4 || iOrdinal == 5 || iOrdinal == 6) && !(th2 instanceof CancellationException)) {
                        b1.y0.m("CaptureSession", "Opening session with fail " + j3.this.f74476j, th2);
                        j3.this.t();
                    }
                } finally {
                }
            }
        }

        @Override // l1.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(Void r12) {
        }
    }
}
