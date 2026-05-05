package androidx.camera.core.internal;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.util.Log;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.d0;
import androidx.camera.core.impl.e0;
import androidx.camera.core.impl.f;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.w;
import androidx.camera.core.impl.x;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.core.util.Consumer;
import b1.a2;
import b1.b2;
import b1.f0;
import b1.g1;
import b1.i;
import b1.j;
import b1.o;
import b1.p0;
import b1.y0;
import b1.z1;
import e1.ResolvedFeatureGroup;
import i1.d;
import i1.e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import m1.StreamSpecQueryResult;
import m1.k;
import m1.n;
import m1.p;
import r1.z0;
import v1.g;

/* JADX INFO: loaded from: classes.dex */
public final class CameraUseCaseAdapter implements i {
    private final k A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f4033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f4034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e0 f4035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o f4036d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c1.a f4039g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b2 f4040h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final f f4044l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a2 f4048p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private g f4049q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final b1.e0 f4050r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final b1.e0 f4051x;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<a2> f4037e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<a2> f4038f = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<j> f4041i = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f4042j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Range<Integer> f4043k = x.f4032a;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Object f4045m = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f4046n = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private androidx.camera.core.impl.k f4047o = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final p1.e f4052y = new p1.e();

    public static final class CameraException extends Exception {
        public CameraException() {
        }

        public CameraException(Throwable th2) {
            super(th2);
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        d0<?> f4053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        d0<?> f4054b;

        a(d0<?> d0Var, d0<?> d0Var2) {
            this.f4053a = d0Var;
            this.f4054b = d0Var2;
        }
    }

    public CameraUseCaseAdapter(i1.e0 e0Var, i1.e0 e0Var2, d dVar, d dVar2, b1.e0 e0Var3, b1.e0 e0Var4, c1.a aVar, k kVar, e0 e0Var5) {
        this.f4044l = dVar.s();
        this.f4033a = new e(e0Var, dVar);
        if (e0Var2 == null || dVar2 == null) {
            this.f4034b = null;
        } else {
            this.f4034b = new e(e0Var2, dVar2);
        }
        this.f4050r = e0Var3;
        this.f4051x = e0Var4;
        this.f4039g = aVar;
        this.f4035c = e0Var5;
        this.f4036d = o.b(dVar, dVar2);
        this.A = kVar;
    }

    private static Matrix A(Rect rect, Size size) {
        n7.g.b(rect.width() > 0 && rect.height() > 0, "Cannot compute viewport crop rects zero sized sensor rect.");
        RectF rectF = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), rectF, Matrix.ScaleToFit.CENTER);
        matrix.invert(matrix);
        return matrix;
    }

    private void B(Collection<a2> collection) throws IllegalArgumentException {
        if (O()) {
            if (Q(collection)) {
                throw new IllegalArgumentException("Extensions are only supported for use with standard dynamic range.");
            }
            if (R(collection)) {
                throw new IllegalArgumentException("Extensions are not supported for use with Raw image capture.");
            }
        }
        synchronized (this.f4045m) {
            try {
                if (!this.f4041i.isEmpty() && (S(collection) || R(collection))) {
                    throw new IllegalArgumentException("Ultra HDR image and Raw capture does not support for use with CameraEffect.");
                }
            } finally {
            }
        }
    }

    private static void C(Collection<a2> collection) {
        Iterator<a2> it = collection.iterator();
        while (it.hasNext()) {
            it.next().W(null);
        }
    }

    private p0 D() {
        return new p0.b().n("ImageCapture-Extra").c();
    }

    private g1 E() {
        g1 g1VarC = new g1.a().m("Preview-Extra").c();
        g1VarC.n0(new g1.c() { // from class: m1.c
            @Override // b1.g1.c
            public final void a(z1 z1Var) {
                CameraUseCaseAdapter.e(z1Var);
            }
        });
        return g1VarC;
    }

    private g F(Collection<a2> collection, boolean z11) {
        synchronized (this.f4045m) {
            try {
                Set<a2> setM = M(collection, z11);
                if (setM.size() >= 2 || (O() && T(setM))) {
                    g gVar = this.f4049q;
                    if (gVar == null || !gVar.p0().equals(setM)) {
                        if (!c0(setM)) {
                            return null;
                        }
                        return new g(this.f4033a, this.f4034b, this.f4050r, this.f4051x, setM, this.f4035c);
                    }
                    this.f4049q.C0(setM);
                    g gVar2 = this.f4049q;
                    Objects.requireNonNull(gVar2);
                    return gVar2;
                }
                return null;
            } finally {
            }
        }
    }

    private static d0<?> H(e0 e0Var, g gVar) {
        d0<?> d0VarM = new g1.a().c().m(false, e0Var);
        if (d0VarM == null) {
            return null;
        }
        s sVarL0 = s.l0(d0VarM);
        sVarL0.m0(n.N);
        return gVar.D(sVarL0).b();
    }

    private int J() {
        synchronized (this.f4045m) {
            try {
                return this.f4039g.e() == 2 ? 1 : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    static Map<a2, a> K(Collection<a2> collection, e0 e0Var, e0 e0Var2, int i11, Range<Integer> range) {
        HashMap map = new HashMap();
        for (a2 a2Var : collection) {
            map.put(a2Var, new a(g.x0(a2Var) ? H(e0Var, (g) a2Var) : a2Var.m(false, e0Var), u(a2Var, a2Var.m(true, e0Var2), i11, range)));
        }
        return map;
    }

    private int L(boolean z11) {
        int iG;
        synchronized (this.f4045m) {
            try {
                Iterator<j> it = this.f4041i.iterator();
                j jVar = null;
                while (true) {
                    iG = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    j next = it.next();
                    if (z0.b(next.g()) > 1) {
                        n7.g.j(jVar == null, "Can only have one sharing effect.");
                        jVar = next;
                    }
                }
                if (jVar != null) {
                    iG = jVar.g();
                }
                if (z11) {
                    iG |= 3;
                }
            } finally {
            }
        }
        return iG;
    }

    private Set<a2> M(Collection<a2> collection, boolean z11) {
        HashSet hashSet = new HashSet();
        int iL = L(z11);
        for (a2 a2Var : collection) {
            n7.g.b(!g.x0(a2Var), "Only support one level of sharing for now.");
            if (a2Var.F(iL)) {
                hashSet.add(a2Var);
            }
        }
        return hashSet;
    }

    private boolean O() {
        boolean z11;
        synchronized (this.f4045m) {
            z11 = this.f4044l.H(null) != null;
        }
        return z11;
    }

    private static boolean P(x xVar, w wVar) {
        androidx.camera.core.impl.k kVarD = xVar.d();
        androidx.camera.core.impl.k kVarG = wVar.g();
        Objects.requireNonNull(kVarD);
        if (kVarD.e().size() != wVar.g().e().size()) {
            return true;
        }
        for (k.a<?> aVar : kVarD.e()) {
            if (!kVarG.b(aVar) || !Objects.equals(kVarG.a(aVar), kVarD.a(aVar))) {
                return true;
            }
        }
        return false;
    }

    private static boolean Q(Collection<a2> collection) {
        Iterator<a2> it = collection.iterator();
        while (it.hasNext()) {
            if (Z(it.next().l().M())) {
                return true;
            }
        }
        return false;
    }

    private static boolean R(Collection<a2> collection) {
        for (a2 a2Var : collection) {
            if (Y(a2Var)) {
                d0<?> d0VarL = a2Var.l();
                k.a<?> aVar = androidx.camera.core.impl.o.U;
                if (d0VarL.b(aVar) && ((Integer) n7.g.g((Integer) d0VarL.a(aVar))).intValue() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean S(Collection<a2> collection) {
        for (a2 a2Var : collection) {
            if (Y(a2Var)) {
                d0<?> d0VarL = a2Var.l();
                k.a<?> aVar = androidx.camera.core.impl.o.U;
                if (d0VarL.b(aVar) && ((Integer) n7.g.g((Integer) d0VarL.a(aVar))).intValue() == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    static boolean T(Collection<a2> collection) {
        Iterator<a2> it = collection.iterator();
        while (it.hasNext()) {
            if (d0(it.next())) {
                return true;
            }
        }
        return false;
    }

    private boolean U() {
        boolean z11;
        synchronized (this.f4045m) {
            z11 = true;
            if (this.f4044l.x() != 1) {
                z11 = false;
            }
        }
        return z11;
    }

    private static boolean V(Collection<a2> collection) {
        boolean z11 = false;
        boolean z12 = false;
        for (a2 a2Var : collection) {
            if (a0(a2Var) || g.x0(a2Var)) {
                z11 = true;
            } else if (Y(a2Var)) {
                z12 = true;
            }
        }
        return z11 && !z12;
    }

    private static boolean W(Collection<a2> collection) {
        boolean z11 = false;
        boolean z12 = false;
        for (a2 a2Var : collection) {
            if (a0(a2Var) || g.x0(a2Var)) {
                z12 = true;
            } else if (Y(a2Var)) {
                z11 = true;
            }
        }
        return z11 && !z12;
    }

    @SafeVarargs
    private static boolean X(List<a2>... listArr) {
        boolean z11 = false;
        for (List<a2> list : listArr) {
            Iterator<a2> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next().o() != null) {
                    z11 = true;
                    break;
                }
            }
            if (z11) {
                return z11;
            }
        }
        return z11;
    }

    private static boolean Y(a2 a2Var) {
        return a2Var instanceof p0;
    }

    private static boolean Z(f0 f0Var) {
        return (f0Var.a() == 10) || (f0Var.b() != 1 && f0Var.b() != 0);
    }

    private static boolean a0(a2 a2Var) {
        return a2Var instanceof g1;
    }

    private boolean b0() {
        return (O() || this.f4034b != null || this.f4042j == 1) ? false : true;
    }

    static boolean c0(Collection<a2> collection) {
        int[] iArr = {1, 2, 4};
        HashSet hashSet = new HashSet();
        for (a2 a2Var : collection) {
            for (int i11 = 0; i11 < 3; i11++) {
                int i12 = iArr[i11];
                if (a2Var.F(i12)) {
                    if (hashSet.contains(Integer.valueOf(i12))) {
                        return false;
                    }
                    hashSet.add(Integer.valueOf(i12));
                }
            }
        }
        return true;
    }

    public static boolean d0(a2 a2Var) {
        if (a2Var != null) {
            if (a2Var.l().b(d0.G)) {
                return a2Var.l().W() == e0.b.VIDEO_CAPTURE;
            }
            Log.e("CameraUseCaseAdapter", a2Var + " UseCase does not have capture type.");
        }
        return false;
    }

    public static /* synthetic */ void e(z1 z1Var) {
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(z1Var.p().getWidth(), z1Var.p().getHeight());
        surfaceTexture.detachFromGLContext();
        final Surface surface = new Surface(surfaceTexture);
        z1Var.t(surface, k1.a.a(), new Consumer() { // from class: m1.d
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                CameraUseCaseAdapter.f(surface, surfaceTexture, (z1.g) obj);
            }
        });
    }

    public static /* synthetic */ void f(Surface surface, SurfaceTexture surfaceTexture, z1.g gVar) {
        surface.release();
        surfaceTexture.release();
    }

    private static void f0(Map<a2, Set<d1.b>> map) {
        for (Map.Entry<a2, Set<d1.b>> entry : map.entrySet()) {
            entry.getKey().W(entry.getValue());
        }
    }

    private void g0() {
        synchronized (this.f4045m) {
            try {
                if (this.f4047o != null) {
                    this.f4033a.h().f(this.f4047o);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static List<j> i0(List<j> list, Collection<a2> collection) {
        ArrayList arrayList = new ArrayList(list);
        for (a2 a2Var : collection) {
            a2Var.V(null);
            for (j jVar : list) {
                if (a2Var.F(jVar.g())) {
                    n7.g.j(a2Var.n() == null, a2Var + " already has effect" + a2Var.n());
                    a2Var.V(jVar);
                    arrayList.remove(jVar);
                }
            }
        }
        return arrayList;
    }

    private boolean m0(Collection<a2> collection) {
        if (O() && T(collection)) {
            return true;
        }
        return this.f4052y.a(this.f4033a.m().f(), collection);
    }

    private void n(CalculatedUseCaseInfo calculatedUseCaseInfo) {
        p0(calculatedUseCaseInfo.getPrimaryStreamSpecResult().b(), calculatedUseCaseInfo.b());
        o0(this.f4041i, calculatedUseCaseInfo.b(), calculatedUseCaseInfo.a());
        Iterator<a2> it = calculatedUseCaseInfo.d().iterator();
        while (it.hasNext()) {
            it.next().Z(this.f4033a);
        }
        this.f4033a.l(calculatedUseCaseInfo.d());
        if (this.f4034b != null) {
            for (a2 a2Var : calculatedUseCaseInfo.d()) {
                e eVar = this.f4034b;
                Objects.requireNonNull(eVar);
                a2Var.Z(eVar);
            }
            e eVar2 = this.f4034b;
            Objects.requireNonNull(eVar2);
            eVar2.l(calculatedUseCaseInfo.d());
        }
        if (calculatedUseCaseInfo.d().isEmpty()) {
            for (a2 a2Var2 : calculatedUseCaseInfo.e()) {
                Map<a2, x> mapB = calculatedUseCaseInfo.getPrimaryStreamSpecResult().b();
                if (mapB.containsKey(a2Var2)) {
                    x xVar = mapB.get(a2Var2);
                    Objects.requireNonNull(xVar);
                    androidx.camera.core.impl.k kVarD = xVar.d();
                    if (kVarD != null && P(xVar, a2Var2.z())) {
                        a2Var2.c0(kVarD);
                        if (this.f4046n) {
                            this.f4033a.f(a2Var2);
                            e eVar3 = this.f4034b;
                            if (eVar3 != null) {
                                Objects.requireNonNull(eVar3);
                                eVar3.f(a2Var2);
                            }
                        }
                    }
                }
            }
        }
        for (a2 a2Var3 : calculatedUseCaseInfo.c()) {
            a aVar = calculatedUseCaseInfo.j().get(a2Var3);
            Objects.requireNonNull(aVar);
            e eVar4 = this.f4034b;
            if (eVar4 != null) {
                e eVar5 = this.f4033a;
                Objects.requireNonNull(eVar4);
                a2Var3.d(eVar5, eVar4, aVar.f4053a, aVar.f4054b);
                a2Var3.b0((x) n7.g.g(calculatedUseCaseInfo.getPrimaryStreamSpecResult().b().get(a2Var3)), ((StreamSpecQueryResult) n7.g.g(calculatedUseCaseInfo.getSecondaryStreamSpecResult())).b().get(a2Var3));
            } else {
                a2Var3.d(this.f4033a, null, aVar.f4053a, aVar.f4054b);
                a2Var3.b0((x) n7.g.g(calculatedUseCaseInfo.getPrimaryStreamSpecResult().b().get(a2Var3)), null);
            }
        }
        if (this.f4046n) {
            this.f4033a.k(calculatedUseCaseInfo.c());
            e eVar6 = this.f4034b;
            if (eVar6 != null) {
                Objects.requireNonNull(eVar6);
                eVar6.k(calculatedUseCaseInfo.c());
            }
        }
        Iterator<a2> it2 = calculatedUseCaseInfo.c().iterator();
        while (it2.hasNext()) {
            it2.next().L();
        }
        this.f4037e.clear();
        this.f4037e.addAll(calculatedUseCaseInfo.a());
        this.f4038f.clear();
        this.f4038f.addAll(calculatedUseCaseInfo.b());
        this.f4048p = calculatedUseCaseInfo.getPlaceholderForExtensions();
        this.f4049q = calculatedUseCaseInfo.getStreamSharing();
    }

    static void o0(List<j> list, Collection<a2> collection, Collection<a2> collection2) {
        List<j> listI0 = i0(list, collection);
        ArrayList arrayList = new ArrayList(collection2);
        arrayList.removeAll(collection);
        List<j> listI02 = i0(listI0, arrayList);
        if (listI02.isEmpty()) {
            return;
        }
        y0.l("CameraUseCaseAdapter", "Unused effects: " + listI02);
    }

    private void p0(Map<a2, x> map, Collection<a2> collection) {
        Map<a2, x> map2;
        synchronized (this.f4045m) {
            try {
                if (this.f4040h == null || collection.isEmpty()) {
                    map2 = map;
                } else {
                    map2 = map;
                    Map<a2, Rect> mapA = p.a(this.f4033a.m().g(), this.f4033a.m().h() == 0, this.f4040h.a(), this.f4033a.m().r(this.f4040h.c()), this.f4040h.d(), this.f4040h.b(), map2);
                    for (a2 a2Var : collection) {
                        a2Var.Y((Rect) n7.g.g(mapA.get(a2Var)));
                    }
                }
                for (a2 a2Var2 : collection) {
                    a2Var2.X(A(this.f4033a.m().g(), ((x) n7.g.g(map2.get(a2Var2))).f()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void s() {
        this.f4033a.p(this.f4044l);
        e eVar = this.f4034b;
        if (eVar != null) {
            eVar.p(this.f4044l);
        }
    }

    private static Map<a2, Set<d1.b>> t(Collection<a2> collection, ResolvedFeatureGroup resolvedFeatureGroup) {
        HashMap map = new HashMap();
        for (a2 a2Var : collection) {
            map.put(a2Var, a2Var.o());
            a2Var.W(resolvedFeatureGroup != null ? resolvedFeatureGroup.a() : null);
        }
        return map;
    }

    private static d0<?> u(a2 a2Var, d0<?> d0Var, int i11, Range<Integer> range) {
        s sVarL0 = d0Var != null ? s.l0(d0Var) : s.k0();
        sVarL0.t(d0.B, Integer.valueOf(i11));
        if (!x.f4032a.equals(range)) {
            sVarL0.q(d0.C, k.c.HIGH_PRIORITY_REQUIRED, range);
            sVarL0.t(d0.D, Boolean.TRUE);
        }
        return a2Var.D(sVarL0).b();
    }

    private void w() {
        synchronized (this.f4045m) {
            CameraControlInternal cameraControlInternalH = this.f4033a.h();
            this.f4047o = cameraControlInternalH.e();
            cameraControlInternalH.h();
        }
    }

    private CalculatedUseCaseInfo x(Collection<a2> collection, boolean z11, boolean z12) throws IllegalArgumentException {
        StreamSpecQueryResult jVarB;
        StreamSpecQueryResult jVarB2;
        boolean z13 = z12;
        B(collection);
        if (!z11 && m0(collection)) {
            return x(collection, true, z13);
        }
        g gVarF = F(collection, z11);
        a2 a2VarZ = z(collection, gVarF);
        Collection<a2> collectionY = y(collection, a2VarZ, gVarF);
        ArrayList arrayList = new ArrayList(collectionY);
        arrayList.removeAll(this.f4038f);
        ArrayList arrayList2 = new ArrayList(collectionY);
        arrayList2.retainAll(this.f4038f);
        ArrayList arrayList3 = new ArrayList(this.f4038f);
        arrayList3.removeAll(collectionY);
        Map<a2, a> mapK = K(arrayList, this.f4044l.j(), this.f4035c, this.f4042j, this.f4043k);
        boolean zX = X(arrayList, arrayList2);
        try {
            jVarB = this.A.b(J(), this.f4033a.m(), arrayList, arrayList2, this.f4044l, this.f4042j, this.f4043k, zX, z13);
        } catch (IllegalArgumentException e11) {
            e = e11;
        }
        try {
            if (this.f4034b != null) {
                m1.k kVar = this.A;
                int iJ = J();
                e eVar = this.f4034b;
                Objects.requireNonNull(eVar);
                z13 = z12;
                jVarB2 = kVar.b(iJ, eVar.m(), arrayList, arrayList2, this.f4044l, this.f4042j, this.f4043k, zX, z13);
            } else {
                jVarB2 = null;
            }
            return new CalculatedUseCaseInfo(collection, collectionY, arrayList, arrayList2, arrayList3, gVarF, a2VarZ, mapK, jVarB, jVarB2);
        } catch (IllegalArgumentException e12) {
            e = e12;
            z13 = z12;
            if (z11 || !b0()) {
                throw e;
            }
            return x(collection, true, z13);
        }
    }

    static Collection<a2> y(Collection<a2> collection, a2 a2Var, g gVar) {
        ArrayList arrayList = new ArrayList(collection);
        if (a2Var != null) {
            arrayList.add(a2Var);
        }
        if (gVar != null) {
            arrayList.add(gVar);
            arrayList.removeAll(gVar.p0());
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private b1.a2 z(java.util.Collection<b1.a2> r3, v1.g r4) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.f4045m
            monitor-enter(r0)
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L15
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L15
            if (r4 == 0) goto L17
            r1.add(r4)     // Catch: java.lang.Throwable -> L15
            java.util.Set r3 = r4.p0()     // Catch: java.lang.Throwable -> L15
            r1.removeAll(r3)     // Catch: java.lang.Throwable -> L15
            goto L17
        L15:
            r3 = move-exception
            goto L4c
        L17:
            boolean r3 = r2.U()     // Catch: java.lang.Throwable -> L15
            if (r3 == 0) goto L49
            boolean r3 = W(r1)     // Catch: java.lang.Throwable -> L15
            if (r3 == 0) goto L33
            b1.a2 r3 = r2.f4048p     // Catch: java.lang.Throwable -> L15
            boolean r3 = a0(r3)     // Catch: java.lang.Throwable -> L15
            if (r3 == 0) goto L2e
            b1.a2 r3 = r2.f4048p     // Catch: java.lang.Throwable -> L15
            goto L4a
        L2e:
            b1.g1 r3 = r2.E()     // Catch: java.lang.Throwable -> L15
            goto L4a
        L33:
            boolean r3 = V(r1)     // Catch: java.lang.Throwable -> L15
            if (r3 == 0) goto L49
            b1.a2 r3 = r2.f4048p     // Catch: java.lang.Throwable -> L15
            boolean r3 = Y(r3)     // Catch: java.lang.Throwable -> L15
            if (r3 == 0) goto L44
            b1.a2 r3 = r2.f4048p     // Catch: java.lang.Throwable -> L15
            goto L4a
        L44:
            b1.p0 r3 = r2.D()     // Catch: java.lang.Throwable -> L15
            goto L4a
        L49:
            r3 = 0
        L4a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
            return r3
        L4c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.internal.CameraUseCaseAdapter.z(java.util.Collection, v1.g):b1.a2");
    }

    public void G() {
        synchronized (this.f4045m) {
            try {
                if (this.f4046n) {
                    this.f4033a.l(new ArrayList(this.f4038f));
                    e eVar = this.f4034b;
                    if (eVar != null) {
                        eVar.l(new ArrayList(this.f4038f));
                    }
                    w();
                    this.f4046n = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public o I() {
        return this.f4036d;
    }

    public List<a2> N() {
        ArrayList arrayList;
        synchronized (this.f4045m) {
            arrayList = new ArrayList(this.f4037e);
        }
        return arrayList;
    }

    @Override // b1.i
    public b1.p b() {
        return this.f4033a.b();
    }

    public void e0(Collection<a2> collection) {
        synchronized (this.f4045m) {
            C(collection);
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.f4037e);
            linkedHashSet.removeAll(collection);
            n(x(linkedHashSet, this.f4034b != null, false));
        }
    }

    public void g(Collection<a2> collection, ResolvedFeatureGroup resolvedFeatureGroup) throws CameraException {
        y0.a("CameraUseCaseAdapter", "addUseCases: appUseCasesToAdd = " + collection + ", featureGroup = " + resolvedFeatureGroup);
        synchronized (this.f4045m) {
            try {
                s();
                LinkedHashSet linkedHashSet = new LinkedHashSet(this.f4037e);
                linkedHashSet.addAll(collection);
                Map<a2, Set<d1.b>> mapT = t(linkedHashSet, resolvedFeatureGroup);
                try {
                    n(x(linkedHashSet, this.f4034b != null, false));
                } catch (IllegalArgumentException e11) {
                    f0(mapT);
                    throw new CameraException(e11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void h0(List<j> list) {
        synchronized (this.f4045m) {
            this.f4041i = list;
        }
    }

    public void j(boolean z11) {
        this.f4033a.j(z11);
    }

    public void j0(Range<Integer> range) {
        synchronized (this.f4045m) {
            this.f4043k = range;
        }
    }

    public void k0(int i11) {
        synchronized (this.f4045m) {
            this.f4042j = i11;
        }
    }

    public void l0(b2 b2Var) {
        synchronized (this.f4045m) {
            this.f4040h = b2Var;
        }
    }

    public CalculatedUseCaseInfo n0(Collection<a2> collection, ResolvedFeatureGroup resolvedFeatureGroup, boolean z11) throws CameraException {
        CalculatedUseCaseInfo calculatedUseCaseInfoX;
        y0.a("CameraUseCaseAdapter", "simulateAddUseCases: appUseCasesToAdd = " + collection + ", featureGroup = " + resolvedFeatureGroup);
        synchronized (this.f4045m) {
            s();
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.f4037e);
            linkedHashSet.addAll(collection);
            Map<a2, Set<d1.b>> mapT = t(linkedHashSet, resolvedFeatureGroup);
            try {
                try {
                    calculatedUseCaseInfoX = x(linkedHashSet, this.f4034b != null, z11);
                } catch (IllegalArgumentException e11) {
                    throw new CameraException(e11);
                }
            } finally {
                f0(mapT);
            }
        }
        return calculatedUseCaseInfoX;
    }

    public void v() {
        synchronized (this.f4045m) {
            try {
                if (!this.f4046n) {
                    if (!this.f4038f.isEmpty()) {
                        this.f4033a.p(this.f4044l);
                        e eVar = this.f4034b;
                        if (eVar != null) {
                            eVar.p(this.f4044l);
                        }
                    }
                    this.f4033a.k(this.f4038f);
                    e eVar2 = this.f4034b;
                    if (eVar2 != null) {
                        eVar2.k(this.f4038f);
                    }
                    g0();
                    Iterator<a2> it = this.f4038f.iterator();
                    while (it.hasNext()) {
                        it.next().L();
                    }
                    this.f4046n = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
