package v1;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Log;
import android.util.Size;
import androidx.camera.core.impl.d0;
import androidx.camera.core.impl.e0;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.w;
import androidx.camera.core.impl.x;
import b1.a2;
import b1.e0;
import b1.f0;
import b1.i0;
import b1.y0;
import i1.k2;
import j1.v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import r1.n0;
import r1.t;
import r1.v0;
import s1.o;
import s1.r;

/* JADX INFO: compiled from: StreamSharing.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends a2 {
    private n0 A;
    private n0 B;
    private n0 C;
    private n0 D;
    private n0 E;
    private n0 F;
    w.b G;
    w.b H;
    private w.c I;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final i f77105s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final k f77106t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final e0 f77107u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final e0 f77108v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private v0 f77109w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private v0 f77110x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private r f77111y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private v0 f77112z;

    /* JADX INFO: compiled from: StreamSharing.java */
    interface a {
        com.google.common.util.concurrent.f<Void> a(int i11, int i12);
    }

    public g(i1.e0 e0Var, i1.e0 e0Var2, e0 e0Var3, e0 e0Var4, Set<a2> set, androidx.camera.core.impl.e0 e0Var5) {
        super(s0(set));
        this.f77105s = s0(set);
        this.f77107u = e0Var3;
        this.f77108v = e0Var4;
        this.f77106t = new k(e0Var, e0Var2, set, e0Var5, new a() { // from class: v1.e
            @Override // v1.g.a
            public final com.google.common.util.concurrent.f a(int i11, int i12) {
                return g.e0(this.f77098a, i11, i12);
            }
        });
        C0(set);
    }

    private void A0(n0 n0Var, v0 v0Var, boolean z11) {
        boolean z12 = E() != null;
        Map<a2, t1.f> mapD = this.f77106t.D(n0Var, C(), z12, z11);
        v0.c cVarJ = v0Var.j(v0.b.c(n0Var, new ArrayList(mapD.values())));
        HashMap map = new HashMap();
        for (Map.Entry<a2, t1.f> entry : mapD.entrySet()) {
            map.put(entry.getKey(), cVarJ.get(entry.getValue()));
        }
        this.f77106t.S(map, this.f77106t.I(n0Var, z12));
    }

    private void B0(n0 n0Var, n0 n0Var2, r rVar, x xVar) {
        if (n() == null) {
            boolean z11 = E() != null;
            Map<a2, s1.d> mapE = this.f77106t.E(n0Var, n0Var2, C(), z11);
            r.c cVarG = this.f77111y.g(r.b.d(n0Var, n0Var2, new ArrayList(mapE.values())));
            HashMap map = new HashMap();
            for (Map.Entry<a2, s1.d> entry : mapE.entrySet()) {
                map.put(entry.getKey(), cVarG.get(entry.getValue()));
            }
            this.f77106t.S(map, this.f77106t.I(n0Var, z11));
            return;
        }
        this.E = rVar.g(r.b.d(n0Var, n0Var2, Arrays.asList(this.f77106t.x(n0Var, n0Var2, C(), E() != null)))).values().iterator().next();
        if (n().e() == 1) {
            this.F = this.E;
        } else {
            n0 n0Var3 = this.E;
            Objects.requireNonNull(n0Var3);
            i1.e0 e0VarI = i();
            Objects.requireNonNull(e0VarI);
            this.F = t0(n0Var3, e0VarI);
        }
        i1.e0 e0VarI2 = i();
        Objects.requireNonNull(e0VarI2);
        v0 v0VarI0 = i0(e0VarI2, xVar);
        this.f77112z = v0VarI0;
        A0(this.F, v0VarI0, true);
    }

    public static /* synthetic */ void d0(g gVar, String str, String str2, d0 d0Var, x xVar, x xVar2, w wVar, w.g gVar2) {
        if (gVar.i() == null) {
            return;
        }
        gVar.g0();
        gVar.a0(gVar.j0(str, str2, d0Var, xVar, xVar2));
        gVar.K();
        gVar.f77106t.P();
    }

    public static /* synthetic */ com.google.common.util.concurrent.f e0(g gVar, int i11, int i12) {
        v0 v0Var = gVar.f77110x;
        return v0Var != null ? v0Var.e().b(i11, i12) : l1.n.n(new Exception("Failed to take picture: pipeline is not ready."));
    }

    private void f0(w.b bVar, final String str, final String str2, final d0<?> d0Var, final x xVar, final x xVar2) {
        w.c cVar = this.I;
        if (cVar != null) {
            cVar.b();
        }
        w.c cVar2 = new w.c(new w.d() { // from class: v1.f
            @Override // androidx.camera.core.impl.w.d
            public final void a(w wVar, w.g gVar) {
                g.d0(this.f77099a, str, str2, d0Var, xVar, xVar2, wVar, gVar);
            }
        });
        this.I = cVar2;
        bVar.r(cVar2);
    }

    private void g0() {
        w.c cVar = this.I;
        if (cVar != null) {
            cVar.b();
            this.I = null;
        }
        n0 n0Var = this.A;
        if (n0Var != null) {
            n0Var.i();
            this.A = null;
        }
        n0 n0Var2 = this.B;
        if (n0Var2 != null) {
            n0Var2.i();
            this.B = null;
        }
        n0 n0Var3 = this.C;
        if (n0Var3 != null) {
            n0Var3.i();
            this.C = null;
        }
        n0 n0Var4 = this.D;
        if (n0Var4 != null) {
            n0Var4.i();
            this.D = null;
        }
        n0 n0Var5 = this.E;
        if (n0Var5 != null) {
            n0Var5.i();
            this.E = null;
        }
        n0 n0Var6 = this.F;
        if (n0Var6 != null) {
            n0Var6.i();
            this.F = null;
        }
        v0 v0Var = this.f77110x;
        if (v0Var != null) {
            v0Var.f();
            this.f77110x = null;
        }
        r rVar = this.f77111y;
        if (rVar != null) {
            rVar.d();
            this.f77111y = null;
        }
        v0 v0Var2 = this.f77109w;
        if (v0Var2 != null) {
            v0Var2.f();
            this.f77109w = null;
        }
        v0 v0Var3 = this.f77112z;
        if (v0Var3 != null) {
            v0Var3.f();
            this.f77112z = null;
        }
    }

    private r h0(i1.e0 e0Var, i1.e0 e0Var2, x xVar, e0 e0Var3, e0 e0Var4) {
        return new r(e0Var, e0Var2, o.a.a(xVar.b(), e0Var3, e0Var4));
    }

    private v0 i0(i1.e0 e0Var, x xVar) {
        if (n() == null || n().e() != 1) {
            return new v0(e0Var, t.a.a(xVar.b()));
        }
        v0 v0Var = new v0(e0Var, n().a());
        this.f77109w = v0Var;
        return v0Var;
    }

    private List<w> j0(String str, String str2, d0<?> d0Var, x xVar, x xVar2) {
        v.b();
        if (xVar2 != null) {
            n0 n0VarK0 = k0(str, str2, d0Var, xVar, xVar2);
            n0 n0VarL0 = l0(str, str2, d0Var, xVar, xVar2);
            r rVarH0 = h0(i(), v(), xVar, this.f77107u, this.f77108v);
            this.f77111y = rVarH0;
            B0(n0VarK0, n0VarL0, rVarH0, xVar);
            return i0.a(new Object[]{this.G.p(), this.H.p()});
        }
        n0 n0VarK02 = k0(str, str2, d0Var, xVar, null);
        i1.e0 e0VarI = i();
        Objects.requireNonNull(e0VarI);
        v0 v0VarI0 = i0(e0VarI, xVar);
        this.f77110x = v0VarI0;
        A0(n0VarK02, v0VarI0, false);
        return i0.a(new Object[]{this.G.p()});
    }

    private n0 k0(String str, String str2, d0<?> d0Var, x xVar, x xVar2) {
        Matrix matrixY = y();
        i1.e0 e0VarI = i();
        Objects.requireNonNull(e0VarI);
        boolean zQ = e0VarI.q();
        Rect rectQ0 = q0(xVar.f());
        Objects.requireNonNull(rectQ0);
        i1.e0 e0VarI2 = i();
        Objects.requireNonNull(e0VarI2);
        int iT = t(e0VarI2);
        i1.e0 e0VarI3 = i();
        Objects.requireNonNull(e0VarI3);
        n0 n0Var = new n0(3, 34, xVar, matrixY, zQ, rectQ0, iT, -1, G(e0VarI3));
        this.A = n0Var;
        boolean z11 = str2 != null;
        i1.e0 e0VarI4 = i();
        Objects.requireNonNull(e0VarI4);
        this.C = w0(n0Var, e0VarI4, z11);
        w.b bVarM0 = m0(this.A, d0Var, xVar);
        this.G = bVarM0;
        f0(bVarM0, str, str2, d0Var, xVar, xVar2);
        return this.C;
    }

    private n0 l0(String str, String str2, d0<?> d0Var, x xVar, x xVar2) {
        Matrix matrixY = y();
        i1.e0 e0VarV = v();
        Objects.requireNonNull(e0VarV);
        boolean zQ = e0VarV.q();
        Rect rectQ0 = q0(xVar2.f());
        Objects.requireNonNull(rectQ0);
        i1.e0 e0VarV2 = v();
        Objects.requireNonNull(e0VarV2);
        int iT = t(e0VarV2);
        i1.e0 e0VarV3 = v();
        Objects.requireNonNull(e0VarV3);
        n0 n0Var = new n0(3, 34, xVar2, matrixY, zQ, rectQ0, iT, -1, G(e0VarV3));
        this.B = n0Var;
        i1.e0 e0VarV4 = v();
        Objects.requireNonNull(e0VarV4);
        this.D = w0(n0Var, e0VarV4, true);
        w.b bVarM0 = m0(this.B, d0Var, xVar2);
        this.H = bVarM0;
        f0(bVarM0, str, str2, d0Var, xVar, xVar2);
        return this.D;
    }

    private w.b m0(n0 n0Var, d0<?> d0Var, x xVar) {
        w.b bVarQ = w.b.q(d0Var, xVar.f());
        z0(bVarQ);
        y0(xVar.f(), bVarQ);
        bVarQ.n(n0Var.o(), xVar.b(), null, -1);
        bVarQ.j(this.f77106t.G());
        if (xVar.d() != null) {
            bVarQ.g(xVar.d());
        }
        bVarQ.x(xVar.g());
        b(bVarQ, xVar);
        return bVarQ;
    }

    public static List<e0.b> n0(a2 a2Var) {
        ArrayList arrayList = new ArrayList();
        if (!x0(a2Var)) {
            arrayList.add(a2Var.l().W());
            return arrayList;
        }
        Iterator<a2> it = ((g) a2Var).p0().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().l().W());
        }
        return arrayList;
    }

    private static int o0(a2 a2Var) {
        return a2Var.l().R().q();
    }

    private Rect q0(Size size) {
        return E() != null ? E() : new Rect(0, 0, size.getWidth(), size.getHeight());
    }

    private Rect r0(n0 n0Var) {
        return ((b1.j) n7.g.g(n())).h() == 1 ? j1.w.p(n0Var.s().f()) : n0Var.n();
    }

    private static i s0(Set<a2> set) {
        androidx.camera.core.impl.r rVarA = new h().a();
        rVarA.t(androidx.camera.core.impl.p.f3990j, 34);
        ArrayList arrayList = new ArrayList();
        for (a2 a2Var : set) {
            if (a2Var.l().b(d0.G)) {
                arrayList.add(a2Var.l().W());
            } else {
                Log.e("StreamSharing", "A child does not have capture type.");
            }
        }
        rVarA.t(i.Q, arrayList);
        rVarA.t(androidx.camera.core.impl.q.f3996p, 2);
        rVarA.t(d0.K, k2.PREVIEW_VIDEO_STILL);
        return new i(androidx.camera.core.impl.t.j0(rVarA));
    }

    private n0 t0(n0 n0Var, i1.e0 e0Var) {
        this.f77109w = new v0(e0Var, n().a());
        int iV0 = v0();
        Rect rectR0 = r0(n0Var);
        t1.f fVarI = t1.f.i(n0Var.t(), n0Var.p(), rectR0, j1.w.f(rectR0, iV0), iV0, u0(), true);
        n0 n0Var2 = this.f77109w.j(v0.b.c(n0Var, Collections.singletonList(fVarI))).get(fVarI);
        Objects.requireNonNull(n0Var2);
        return n0Var2;
    }

    private boolean u0() {
        if (((b1.j) n7.g.g(n())).h() == 1) {
            i1.e0 e0Var = (i1.e0) n7.g.g(i());
            if (e0Var.o() && e0Var.q()) {
                return true;
            }
        }
        return false;
    }

    private int v0() {
        if (((b1.j) n7.g.g(n())).h() == 1) {
            return t((i1.e0) n7.g.g(i()));
        }
        return 0;
    }

    private n0 w0(n0 n0Var, i1.e0 e0Var, boolean z11) {
        return (n() == null || n().h() == 2 || z11 || n().e() == 1) ? n0Var : t0(n0Var, e0Var);
    }

    public static boolean x0(a2 a2Var) {
        return a2Var instanceof g;
    }

    private void y0(Size size, w.b bVar) {
        Iterator<a2> it = p0().iterator();
        while (it.hasNext()) {
            w wVarP = w.b.q(it.next().l(), size).p();
            bVar.c(wVarP.k());
            bVar.a(wVarP.o());
            bVar.d(wVarP.m());
            bVar.b(wVarP.c());
            bVar.g(wVarP.g());
        }
    }

    private void z0(w.b bVar) {
        Iterator<a2> it = p0().iterator();
        int iF = -1;
        while (it.hasNext()) {
            iF = w.f(iF, o0(it.next()));
        }
        if (iF != -1) {
            bVar.y(iF);
        }
    }

    @Override // b1.a2
    public Set<f0> A(i1.d0 d0Var) {
        Set<a2> setP0 = p0();
        HashSet hashSet = null;
        if (setP0.isEmpty()) {
            return null;
        }
        Iterator<a2> it = setP0.iterator();
        while (it.hasNext()) {
            Set<f0> setA = it.next().A(d0Var);
            if (setA != null) {
                if (hashSet == null) {
                    hashSet = new HashSet(setA);
                } else {
                    hashSet.retainAll(setA);
                }
            }
        }
        return hashSet;
    }

    @Override // b1.a2
    public Set<Integer> B() {
        HashSet hashSet = new HashSet();
        hashSet.add(3);
        return hashSet;
    }

    public void C0(Set<a2> set) {
        W(set.iterator().next().o());
    }

    @Override // b1.a2
    public d0.b<?, ?, ?> D(androidx.camera.core.impl.k kVar) {
        return new h(s.l0(kVar));
    }

    @Override // b1.a2
    public void M() {
        super.M();
        this.f77106t.s();
    }

    @Override // b1.a2
    public void N() {
        super.N();
        this.f77106t.M();
    }

    @Override // b1.a2
    protected d0<?> O(i1.d0 d0Var, d0.b<?, ?, ?> bVar) {
        this.f77106t.L(bVar.a());
        return bVar.b();
    }

    @Override // b1.a2
    public void P() {
        super.P();
        this.f77106t.N();
    }

    @Override // b1.a2
    public void Q() {
        super.Q();
        this.f77106t.O();
    }

    @Override // b1.a2
    protected x R(androidx.camera.core.impl.k kVar) {
        this.G.g(kVar);
        a0(i0.a(new Object[]{this.G.p()}));
        return g().i().d(kVar).a();
    }

    @Override // b1.a2
    protected x S(x xVar, x xVar2) {
        y0.a("StreamSharing", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + xVar + ", secondaryStreamSpec " + xVar2);
        a0(j0(k(), w(), l(), xVar, xVar2));
        I();
        return xVar;
    }

    @Override // b1.a2
    public void T() {
        super.T();
        g0();
        this.f77106t.U();
    }

    @Override // b1.a2
    public d0<?> m(boolean z11, androidx.camera.core.impl.e0 e0Var) {
        androidx.camera.core.impl.k kVarA = e0Var.a(this.f77105s.W(), 1);
        if (z11) {
            kVarA = androidx.camera.core.impl.k.X(kVarA, this.f77105s.m());
        }
        if (kVarA == null) {
            return null;
        }
        return D(kVarA).b();
    }

    public Set<a2> p0() {
        return this.f77106t.C();
    }
}
