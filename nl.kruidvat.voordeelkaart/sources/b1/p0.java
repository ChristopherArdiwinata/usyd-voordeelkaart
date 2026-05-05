package b1;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.net.Uri;
import android.util.Log;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.impl.d0;
import androidx.camera.core.impl.e0;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.w;
import androidx.camera.core.internal.compat.quirk.SoftwareJpegEncodingPreferredQuirk;
import f1.ImageFormatFeature;
import i1.g1;
import i1.h2;
import i1.k2;
import java.io.File;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import u1.c;

/* JADX INFO: compiled from: ImageCapture.java */
/* JADX INFO: loaded from: classes.dex */
public final class p0 extends a2 {
    public static final c E = new c();
    static final p1.b F = new p1.b();
    private h1.d0 A;
    private h1.b1 B;
    private w.c C;
    private final h1.c0 D;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final g1.a f9486s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f9487t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final AtomicReference<Integer> f9488u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f9489v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f9490w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Rational f9491x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private m1.i f9492y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    w.b f9493z;

    /* JADX INFO: compiled from: ImageCapture.java */
    class a implements h1.c0 {
        a() {
        }

        @Override // h1.c0
        public com.google.common.util.concurrent.f<Void> a(List<androidx.camera.core.impl.i> list) {
            return p0.this.I0(list);
        }

        @Override // h1.c0
        public void b() {
            p0.this.E0();
        }

        @Override // h1.c0
        public void c() {
            p0.this.K0();
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static final class b implements d0.b<p0, androidx.camera.core.impl.o, b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.camera.core.impl.s f9495a;

        public b() {
            this(androidx.camera.core.impl.s.k0());
        }

        public static b d(androidx.camera.core.impl.k kVar) {
            return new b(androidx.camera.core.impl.s.l0(kVar));
        }

        @Override // b1.g0
        public androidx.camera.core.impl.r a() {
            return this.f9495a;
        }

        public p0 c() {
            Integer num = (Integer) a().g(androidx.camera.core.impl.o.T, null);
            if (num != null) {
                a().t(androidx.camera.core.impl.p.f3990j, num);
            } else if (p0.y0(a())) {
                a().t(androidx.camera.core.impl.p.f3990j, 32);
            } else if (p0.z0(a())) {
                a().t(androidx.camera.core.impl.p.f3990j, 32);
                a().t(androidx.camera.core.impl.p.f3991k, 256);
            } else if (p0.A0(a())) {
                a().t(androidx.camera.core.impl.p.f3990j, 4101);
                a().t(androidx.camera.core.impl.p.f3992l, f0.f9408c);
            } else {
                a().t(androidx.camera.core.impl.p.f3990j, 256);
            }
            androidx.camera.core.impl.o oVarB = b();
            androidx.camera.core.impl.q.z(oVarB);
            p0 p0Var = new p0(oVarB);
            Size size = (Size) a().g(androidx.camera.core.impl.q.f3997q, null);
            if (size != null) {
                p0Var.F0(new Rational(size.getWidth(), size.getHeight()));
            }
            n7.g.h((Executor) a().g(m1.g.L, k1.a.c()), "The IO executor can't be null");
            androidx.camera.core.impl.r rVarA = a();
            k.a<Integer> aVar = androidx.camera.core.impl.o.R;
            if (rVarA.b(aVar)) {
                Integer num2 = (Integer) a().a(aVar);
                if (num2 == null || !(num2.intValue() == 0 || num2.intValue() == 1 || num2.intValue() == 3 || num2.intValue() == 2)) {
                    throw new IllegalArgumentException("The flash mode is not allowed to set: " + num2);
                }
                if (num2.intValue() == 3 && a().g(androidx.camera.core.impl.o.f3987a0, null) == null) {
                    throw new IllegalArgumentException("A ScreenFlash instance is required for FLASH_MODE_SCREEN but was not found. If value from PreviewView.getScreenFlash() is set to ImageCapture.setScreenFlash(), ensure PreviewView.setScreenFlashWindow() is invoked first.");
                }
            }
            return p0Var;
        }

        @Override // androidx.camera.core.impl.d0.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public androidx.camera.core.impl.o b() {
            return new androidx.camera.core.impl.o(androidx.camera.core.impl.t.j0(this.f9495a));
        }

        public b f(e0.b bVar) {
            a().t(androidx.camera.core.impl.d0.G, bVar);
            return this;
        }

        public b g(f0 f0Var) {
            a().t(androidx.camera.core.impl.p.f3992l, f0Var);
            return this;
        }

        public b h(int i11) {
            a().t(androidx.camera.core.impl.o.U, Integer.valueOf(i11));
            return this;
        }

        public b i(u1.c cVar) {
            a().t(androidx.camera.core.impl.q.f4001u, cVar);
            return this;
        }

        public b j(k2 k2Var) {
            a().t(androidx.camera.core.impl.d0.K, k2Var);
            return this;
        }

        public b k(int i11) {
            a().t(androidx.camera.core.impl.d0.A, Integer.valueOf(i11));
            return this;
        }

        @Deprecated
        public b l(int i11) {
            if (i11 == -1) {
                i11 = 0;
            }
            a().t(androidx.camera.core.impl.q.f3993m, Integer.valueOf(i11));
            return this;
        }

        public b m(Class<p0> cls) {
            a().t(m1.n.N, cls);
            if (a().g(m1.n.M, null) == null) {
                n(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        public b n(String str) {
            a().t(m1.n.M, str);
            return this;
        }

        private b(androidx.camera.core.impl.s sVar) {
            this.f9495a = sVar;
            Class cls = (Class) sVar.g(m1.n.N, null);
            if (cls == null || cls.equals(p0.class)) {
                f(e0.b.IMAGE_CAPTURE);
                m(p0.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final k2 f9496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final u1.c f9497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final androidx.camera.core.impl.o f9498c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final f0 f9499d;

        static {
            k2 k2Var = k2.STILL_CAPTURE;
            f9496a = k2Var;
            u1.c cVarA = new c.a().d(u1.a.f74953c).f(u1.d.f74965c).a();
            f9497b = cVarA;
            f0 f0Var = f0.f9409d;
            f9499d = f0Var;
            f9498c = new b().k(4).j(k2Var).l(0).i(cVarA).h(0).g(f0Var).b();
        }

        public androidx.camera.core.impl.o a() {
            return f9498c;
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    private static class d implements q0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p f9500a;

        d(p pVar) {
            this.f9500a = pVar;
        }

        private Set<Integer> b() {
            p pVar = this.f9500a;
            HashSet hashSet = null;
            if (!(pVar instanceof i1.d)) {
                return null;
            }
            androidx.camera.core.impl.k kVarA = ((i1.d) pVar).s().j().a(e0.b.IMAGE_CAPTURE, 1);
            if (kVarA != null) {
                k.a<List<Pair<Integer, Size[]>>> aVar = androidx.camera.core.impl.q.f4000t;
                if (kVarA.b(aVar)) {
                    hashSet = new HashSet();
                    hashSet.add(0);
                    Iterator it = ((List) kVarA.a(aVar)).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (((Integer) ((Pair) it.next()).first).intValue() == 4101) {
                            hashSet.add(1);
                            break;
                        }
                    }
                }
            }
            return hashSet;
        }

        private boolean c() {
            p pVar = this.f9500a;
            if (!(pVar instanceof i1.d0)) {
                return false;
            }
            i1.d0 d0Var = (i1.d0) pVar;
            if (d0Var.n().contains(3)) {
                return d0Var.a().contains(32);
            }
            return false;
        }

        private boolean d() {
            p pVar = this.f9500a;
            if (pVar instanceof i1.d0) {
                return ((i1.d0) pVar).a().contains(4101);
            }
            return false;
        }

        @Override // b1.q0
        public Set<Integer> a() {
            Set<Integer> setB = b();
            if (setB != null) {
                return setB;
            }
            HashSet hashSet = new HashSet();
            hashSet.add(0);
            if (d()) {
                hashSet.add(1);
            }
            if (c()) {
                hashSet.add(2);
                hashSet.add(3);
            }
            return hashSet;
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static final class e {
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static abstract class f {
        public abstract void a(int i11);

        public abstract void b();

        public abstract void c(androidx.camera.core.o oVar);

        public abstract void d(ImageCaptureException imageCaptureException);

        public abstract void e(Bitmap bitmap);
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static final class h {
        public ContentResolver a() {
            throw null;
        }

        public ContentValues b() {
            throw null;
        }

        public File c() {
            throw null;
        }

        public e d() {
            throw null;
        }

        public OutputStream e() {
            throw null;
        }

        public Uri f() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f9501a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f9502b;

        public i(Uri uri, int i11) {
            this.f9501a = uri;
            this.f9502b = i11;
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public interface j {
        void a(long j11, k kVar);

        void clear();
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public interface k {
        void a();
    }

    p0(androidx.camera.core.impl.o oVar) {
        super(oVar);
        this.f9486s = new g1.a() { // from class: b1.m0
            @Override // i1.g1.a
            public final void a(i1.g1 g1Var) {
                p0.e0(g1Var);
            }
        };
        this.f9488u = new AtomicReference<>(null);
        this.f9490w = -1;
        this.f9491x = null;
        this.D = new a();
        androidx.camera.core.impl.o oVar2 = (androidx.camera.core.impl.o) l();
        if (oVar2.b(androidx.camera.core.impl.o.Q)) {
            this.f9487t = oVar2.i0();
        } else {
            this.f9487t = 1;
        }
        this.f9489v = oVar2.k0(0);
        this.f9492y = m1.i.g(oVar2.n0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean A0(androidx.camera.core.impl.r rVar) {
        return Objects.equals(rVar.g(androidx.camera.core.impl.o.U, null), 1);
    }

    private boolean C0(Map<Integer, List<Size>> map, int i11) {
        return map.containsKey(Integer.valueOf(i11)) && !map.get(Integer.valueOf(i11)).isEmpty();
    }

    private boolean D0() {
        return (i() == null || i().i().H(null) == null) ? false : true;
    }

    private void G0() {
        H0(this.f9492y);
    }

    private void H0(j jVar) {
        j().i(jVar);
    }

    private void J0() {
        synchronized (this.f9488u) {
            try {
                if (this.f9488u.get() != null) {
                    return;
                }
                j().d(s0());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static /* synthetic */ void d0(p0 p0Var, androidx.camera.core.impl.w wVar, w.g gVar) {
        if (p0Var.i() == null) {
            return;
        }
        p0Var.B.c();
        p0Var.n0(true);
        w.b bVarO0 = p0Var.o0(p0Var.k(), (androidx.camera.core.impl.o) p0Var.l(), (androidx.camera.core.impl.x) n7.g.g(p0Var.g()));
        p0Var.f9493z = bVarO0;
        p0Var.a0(i0.a(new Object[]{bVarO0.p()}));
        p0Var.K();
        p0Var.B.e();
    }

    public static /* synthetic */ void e0(i1.g1 g1Var) {
        try {
            androidx.camera.core.o oVarA = g1Var.a();
            try {
                Log.d("ImageCapture", "Discarding ImageProxy which was inadvertently acquired: " + oVarA);
                if (oVarA != null) {
                    oVarA.close();
                }
            } finally {
            }
        } catch (IllegalStateException e11) {
            Log.e("ImageCapture", "Failed to acquire latest image.", e11);
        }
    }

    public static /* synthetic */ Void f0(List list) {
        return null;
    }

    private void g0() {
        this.f9492y.f();
        h1.b1 b1Var = this.B;
        if (b1Var != null) {
            b1Var.b();
        }
    }

    private void k0(d0.b<?, ?, ?> bVar) {
        Set<d1.b> setO = o();
        if (setO != null) {
            int iF = 0;
            for (d1.b bVar2 : setO) {
                if (bVar2 instanceof ImageFormatFeature) {
                    iF = ((ImageFormatFeature) bVar2).getImageCaptureOutputFormat();
                }
            }
            bVar.a().t(androidx.camera.core.impl.o.U, Integer.valueOf(iF));
        }
    }

    private h1.k0 l0(int i11, Size size) {
        h2 h2VarV0 = v0();
        if (h2VarV0 == null) {
            return null;
        }
        Map<Integer, List<Size>> mapF = h2VarV0.f(size);
        ArrayList arrayList = new ArrayList();
        if (C0(mapF, 35)) {
            arrayList.add(35);
        }
        if (C0(mapF, 256)) {
            arrayList.add(256);
        }
        if (C0(mapF, 4101)) {
            arrayList.add(4101);
        }
        int iA = !arrayList.isEmpty() ? i().i().J().a(i11, arrayList) : 0;
        if (iA == 0) {
            return null;
        }
        List<Size> list = mapF.get(Integer.valueOf(iA));
        u1.c cVar = (u1.c) l().g(androidx.camera.core.impl.o.f3988b0, null);
        if (cVar == null) {
            return h1.k0.a((Size) Collections.max(list, new j1.d()), iA);
        }
        Collections.sort(list, new j1.d(true));
        i1.e0 e0VarI = i();
        Rect rectG = e0VarI.m().g();
        i1.d0 d0VarM = e0VarI.m();
        List<Size> listP = m1.l.p(cVar, list, null, w0(), new Rational(rectG.width(), rectG.height()), d0VarM.d(), d0VarM.h());
        if (listP.isEmpty()) {
            throw new IllegalArgumentException("The postview ResolutionSelector cannot select a valid size for the postview.");
        }
        return h1.k0.a(listP.get(0), iA);
    }

    private void m0() {
        n0(false);
    }

    private void n0(boolean z11) {
        h1.b1 b1Var;
        Log.d("ImageCapture", "clearPipeline");
        j1.v.b();
        w.c cVar = this.C;
        if (cVar != null) {
            cVar.b();
            this.C = null;
        }
        h1.d0 d0Var = this.A;
        if (d0Var != null) {
            d0Var.a();
            this.A = null;
        }
        if (!z11 && (b1Var = this.B) != null) {
            b1Var.b();
            this.B = null;
        }
        j().a();
    }

    private w.b o0(String str, androidx.camera.core.impl.o oVar, androidx.camera.core.impl.x xVar) {
        j1.v.b();
        Log.d("ImageCapture", String.format("createPipeline(cameraId: %s, streamSpec: %s)", str, xVar));
        Size sizeF = xVar.f();
        i1.e0 e0VarI = i();
        Objects.requireNonNull(e0VarI);
        boolean z11 = !e0VarI.q();
        if (this.A != null) {
            n7.g.i(z11);
            this.A.a();
        }
        Set<Integer> setA = t0(i().b()).a();
        n7.g.b(setA.contains(Integer.valueOf(u0())), "The specified output format (" + u0() + ") is not supported by current configuration. Supported output formats: " + setA);
        CameraCharacteristics cameraCharacteristics = null;
        h1.k0 k0VarL0 = B0() ? l0(oVar.o(), sizeF) : null;
        if (i() != null) {
            try {
                Object objJ = i().m().j();
                if (objJ instanceof CameraCharacteristics) {
                    cameraCharacteristics = (CameraCharacteristics) objJ;
                }
            } catch (Exception e11) {
                Log.e("ImageCapture", "getCameraCharacteristics failed", e11);
            }
        }
        this.A = new h1.d0(oVar, sizeF, cameraCharacteristics, n(), z11, k0VarL0);
        if (this.B == null) {
            this.B = l().r().a(this.D);
        }
        this.B.a(this.A);
        w.b bVarF = this.A.f(xVar.f());
        bVarF.x(xVar.g());
        if (r0() == 2 && !xVar.h()) {
            j().b(bVarF);
        }
        if (xVar.d() != null) {
            bVarF.g(xVar.d());
        }
        w.c cVar = this.C;
        if (cVar != null) {
            cVar.b();
        }
        w.c cVar2 = new w.c(new w.d() { // from class: b1.n0
            @Override // androidx.camera.core.impl.w.d
            public final void a(androidx.camera.core.impl.w wVar, w.g gVar) {
                p0.d0(this.f9482a, wVar, gVar);
            }
        });
        this.C = cVar2;
        bVarF.r(cVar2);
        return bVarF;
    }

    private int q0() {
        i1.e0 e0VarI = i();
        if (e0VarI != null) {
            return e0VarI.b().h();
        }
        return -1;
    }

    public static q0 t0(p pVar) {
        return new d(pVar);
    }

    private h2 v0() {
        return i().i().H(null);
    }

    private static boolean x0(List<Pair<Integer, Size[]>> list, int i11) {
        if (list == null) {
            return false;
        }
        Iterator<Pair<Integer, Size[]>> it = list.iterator();
        while (it.hasNext()) {
            if (((Integer) it.next().first).equals(Integer.valueOf(i11))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean y0(androidx.camera.core.impl.r rVar) {
        return Objects.equals(rVar.g(androidx.camera.core.impl.o.U, null), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean z0(androidx.camera.core.impl.r rVar) {
        return Objects.equals(rVar.g(androidx.camera.core.impl.o.U, null), 3);
    }

    @Override // b1.a2
    public Set<Integer> B() {
        HashSet hashSet = new HashSet();
        hashSet.add(4);
        return hashSet;
    }

    public boolean B0() {
        return ((Boolean) l().g(androidx.camera.core.impl.o.f3989c0, Boolean.FALSE)).booleanValue();
    }

    @Override // b1.a2
    public d0.b<?, ?, ?> D(androidx.camera.core.impl.k kVar) {
        return b.d(kVar);
    }

    void E0() {
        synchronized (this.f9488u) {
            try {
                if (this.f9488u.get() != null) {
                    return;
                }
                this.f9488u.set(Integer.valueOf(s0()));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void F0(Rational rational) {
        this.f9491x = rational;
    }

    com.google.common.util.concurrent.f<Void> I0(List<androidx.camera.core.impl.i> list) {
        j1.v.b();
        return l1.n.x(j().c(list, this.f9487t, this.f9489v), new p0.a() { // from class: b1.o0
            @Override // p0.a
            public final Object apply(Object obj) {
                return p0.f0((List) obj);
            }
        }, k1.a.a());
    }

    void K0() {
        synchronized (this.f9488u) {
            try {
                Integer andSet = this.f9488u.getAndSet(null);
                if (andSet == null) {
                    return;
                }
                if (andSet.intValue() != s0()) {
                    J0();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // b1.a2
    public void M() {
        n7.g.h(i(), "Attached camera cannot be null");
        if (s0() == 3 && q0() != 0) {
            throw new IllegalArgumentException("Not a front camera despite setting FLASH_MODE_SCREEN in ImageCapture");
        }
    }

    @Override // b1.a2
    public void N() {
        y0.a("ImageCapture", "onCameraControlReady");
        J0();
        G0();
    }

    @Override // b1.a2
    protected androidx.camera.core.impl.d0<?> O(i1.d0 d0Var, d0.b<?, ?, ?> bVar) {
        k0(bVar);
        if (d0Var.k().a(SoftwareJpegEncodingPreferredQuirk.class)) {
            Boolean bool = Boolean.FALSE;
            androidx.camera.core.impl.r rVarA = bVar.a();
            k.a<Boolean> aVar = androidx.camera.core.impl.o.X;
            Boolean bool2 = Boolean.TRUE;
            if (bool.equals(rVarA.g(aVar, bool2))) {
                y0.l("ImageCapture", "Device quirk suggests software JPEG encoder, but it has been explicitly disabled.");
            } else {
                y0.e("ImageCapture", "Requesting software JPEG due to device quirk.");
                bVar.a().t(aVar, bool2);
            }
        }
        boolean zP0 = p0(bVar.a());
        Integer num = (Integer) bVar.a().g(androidx.camera.core.impl.o.T, null);
        if (num != null) {
            n7.g.b(!D0() || num.intValue() == 256, "Cannot set non-JPEG buffer format with Extensions enabled.");
            bVar.a().t(androidx.camera.core.impl.p.f3990j, Integer.valueOf(zP0 ? 35 : num.intValue()));
        } else if (y0(bVar.a())) {
            bVar.a().t(androidx.camera.core.impl.p.f3990j, 32);
        } else if (z0(bVar.a())) {
            bVar.a().t(androidx.camera.core.impl.p.f3990j, 32);
            bVar.a().t(androidx.camera.core.impl.p.f3991k, 256);
        } else if (A0(bVar.a())) {
            bVar.a().t(androidx.camera.core.impl.p.f3990j, 4101);
            bVar.a().t(androidx.camera.core.impl.p.f3992l, f0.f9408c);
        } else if (zP0) {
            bVar.a().t(androidx.camera.core.impl.p.f3990j, 35);
        } else {
            List list = (List) bVar.a().g(androidx.camera.core.impl.q.f4000t, null);
            if (list == null || x0(list, 256)) {
                bVar.a().t(androidx.camera.core.impl.p.f3990j, 256);
            } else if (x0(list, 35)) {
                bVar.a().t(androidx.camera.core.impl.p.f3990j, 35);
            }
        }
        return bVar.b();
    }

    @Override // b1.a2
    public void Q() {
        g0();
    }

    @Override // b1.a2
    protected androidx.camera.core.impl.x R(androidx.camera.core.impl.k kVar) {
        this.f9493z.g(kVar);
        a0(i0.a(new Object[]{this.f9493z.p()}));
        return g().i().d(kVar).a();
    }

    @Override // b1.a2
    protected androidx.camera.core.impl.x S(androidx.camera.core.impl.x xVar, androidx.camera.core.impl.x xVar2) {
        y0.a("ImageCapture", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + xVar + ", secondaryStreamSpec " + xVar2);
        w.b bVarO0 = o0(k(), (androidx.camera.core.impl.o) l(), xVar);
        this.f9493z = bVarO0;
        a0(i0.a(new Object[]{bVarO0.p()}));
        I();
        return xVar;
    }

    @Override // b1.a2
    public void T() {
        g0();
        m0();
        H0(null);
    }

    @Override // b1.a2
    public androidx.camera.core.impl.d0<?> m(boolean z11, androidx.camera.core.impl.e0 e0Var) {
        c cVar = E;
        androidx.camera.core.impl.k kVarA = e0Var.a(cVar.a().W(), r0());
        if (z11) {
            kVarA = androidx.camera.core.impl.k.X(kVarA, cVar.a());
        }
        if (kVarA == null) {
            return null;
        }
        return D(kVarA).b();
    }

    boolean p0(androidx.camera.core.impl.r rVar) {
        boolean z11;
        Boolean bool = Boolean.TRUE;
        k.a<Boolean> aVar = androidx.camera.core.impl.o.X;
        Boolean bool2 = Boolean.FALSE;
        boolean z12 = false;
        if (bool.equals(rVar.g(aVar, bool2))) {
            if (D0()) {
                y0.l("ImageCapture", "Software JPEG cannot be used with Extensions.");
                z11 = false;
            } else {
                z11 = true;
            }
            Integer num = (Integer) rVar.g(androidx.camera.core.impl.o.T, null);
            if (num == null || num.intValue() == 256) {
                z12 = z11;
            } else {
                y0.l("ImageCapture", "Software JPEG cannot be used with non-JPEG output buffer format.");
            }
            if (!z12) {
                y0.l("ImageCapture", "Unable to support software JPEG. Disabling.");
                rVar.t(aVar, bool2);
            }
        }
        return z12;
    }

    public int r0() {
        return this.f9487t;
    }

    public int s0() {
        int iJ0;
        synchronized (this.f9488u) {
            iJ0 = this.f9490w;
            if (iJ0 == -1) {
                iJ0 = ((androidx.camera.core.impl.o) l()).j0(2);
            }
        }
        return iJ0;
    }

    public String toString() {
        return "ImageCapture:" + r();
    }

    public int u0() {
        return ((Integer) n7.g.g((Integer) l().g(androidx.camera.core.impl.o.U, 0))).intValue();
    }

    public int w0() {
        return C();
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public interface g {
        void c(i iVar);

        void d(ImageCaptureException imageCaptureException);

        default void b() {
        }

        default void a(Bitmap bitmap) {
        }

        default void onCaptureProcessProgressed(int i11) {
        }
    }
}
