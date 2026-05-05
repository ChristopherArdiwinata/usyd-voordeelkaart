package ep;

import com.fasterxml.jackson.databind.JsonMappingException;
import gp.m0;
import io.e0;
import io.k0;
import io.n0;
import io.p;
import io.s;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import ro.a0;
import ro.b;
import ro.d;
import ro.v;
import ro.w;
import ro.y;
import to.t;
import yo.e0;
import yo.u;

/* JADX INFO: compiled from: BeanSerializerFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public class f extends b implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f26683d = new f(null);

    protected f(t tVar) {
        super(tVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected c H(a0 a0Var, u uVar, l lVar, boolean z11, yo.k kVar) throws JsonMappingException {
        w fullName = uVar.getFullName();
        ro.k kVarF = kVar.f();
        d.b bVar = new d.b(fullName, kVarF, uVar.z(), kVar, uVar.i());
        ro.o<Object> oVarE = E(a0Var, kVar);
        if (oVarE instanceof o) {
            ((o) oVarE).b(a0Var);
        }
        return lVar.c(a0Var, uVar, kVarF, a0Var.i0(oVarE, bVar), V(kVarF, a0Var.k(), kVar), (kVarF.E() || kVarF.d()) ? U(kVarF, a0Var.k(), kVar) : null, kVar, z11);
    }

    protected ro.o<?> I(a0 a0Var, ro.k kVar, ro.c cVar, boolean z11) throws JsonMappingException {
        ro.o<?> oVarB;
        y yVarK = a0Var.k();
        ro.o<?> oVarG = null;
        if (kVar.E()) {
            if (!z11) {
                z11 = G(yVarK, cVar, null);
            }
            oVarB = l(a0Var, kVar, cVar, z11);
            if (oVarB != null) {
                return oVarB;
            }
        } else {
            if (kVar.d()) {
                oVarB = z(a0Var, (hp.k) kVar, cVar, z11);
            } else {
                Iterator<r> it = t().iterator();
                while (it.hasNext() && (oVarG = it.next().g(yVarK, kVar, cVar)) == null) {
                }
                oVarB = oVarG;
            }
            if (oVarB == null) {
                oVarB = B(a0Var, kVar, cVar);
            }
        }
        if (oVarB == null && (oVarB = C(kVar, yVarK, cVar, z11)) == null && (oVarB = D(a0Var, kVar, cVar, z11)) == null && (oVarB = S(a0Var, kVar, cVar, z11)) == null) {
            oVarB = a0Var.h0(cVar.q());
        }
        if (oVarB != null && this.f26653a.b()) {
            Iterator<g> it2 = this.f26653a.d().iterator();
            while (it2.hasNext()) {
                oVarB = it2.next().i(yVarK, cVar, oVarB);
            }
        }
        return oVarB;
    }

    protected ro.o<?> J(a0 a0Var, ro.k kVar, ro.c cVar) throws JsonMappingException {
        String strA = ip.e.a(kVar);
        if (strA == null || a0Var.k().a(kVar.q()) != null) {
            return null;
        }
        return new fp.r(kVar, strA);
    }

    protected boolean K(a0 a0Var, ro.k kVar) {
        Class<?> clsQ = kVar.q();
        return ro.s.class.isAssignableFrom(clsQ) || ro.t.class.isAssignableFrom(clsQ) || ro.u.class.isAssignableFrom(clsQ) || ro.e.class.isAssignableFrom(clsQ) || com.fasterxml.jackson.core.q.class.isAssignableFrom(clsQ) || com.fasterxml.jackson.core.g.class.isAssignableFrom(clsQ) || com.fasterxml.jackson.core.e.class.isAssignableFrom(clsQ);
    }

    protected ro.o<Object> L(a0 a0Var, ro.k kVar, ro.c cVar, boolean z11) throws JsonMappingException {
        if (cVar.q() == Object.class) {
            return a0Var.h0(Object.class);
        }
        ro.o<?> oVarJ = J(a0Var, kVar, cVar);
        if (oVarJ != null) {
            return oVarJ;
        }
        if (K(a0Var, kVar)) {
            return new m0(kVar);
        }
        y yVarK = a0Var.k();
        e eVarM = M(cVar);
        eVarM.j(yVarK);
        List<c> listT = T(a0Var, cVar, eVarM);
        List<c> arrayList = listT == null ? new ArrayList<>() : Z(a0Var, cVar, eVarM, listT);
        a0Var.X().d(yVarK, cVar.s(), arrayList);
        if (this.f26653a.b()) {
            Iterator<g> it = this.f26653a.d().iterator();
            while (it.hasNext()) {
                arrayList = it.next().a(yVarK, cVar, arrayList);
            }
        }
        List<c> listQ = Q(yVarK, cVar, R(yVarK, cVar, arrayList));
        if (this.f26653a.b()) {
            Iterator<g> it2 = this.f26653a.d().iterator();
            while (it2.hasNext()) {
                listQ = it2.next().j(yVarK, cVar, listQ);
            }
        }
        eVarM.m(O(a0Var, cVar, listQ));
        eVarM.n(listQ);
        eVarM.k(x(yVarK, cVar));
        yo.k kVarA = cVar.a();
        if (kVarA != null) {
            ro.k kVarF = kVarA.f();
            ro.k kVarK = kVarF.k();
            bp.h hVarC = c(yVarK, kVarK);
            ro.o<Object> oVarE = E(a0Var, kVarA);
            if (oVarE == null) {
                oVarE = gp.u.H(null, kVarF, yVarK.E(ro.q.USE_STATIC_TYPING), hVarC, null, null, null);
            }
            eVarM.i(new a(new d.b(w.a(kVarA.d()), kVarK, null, kVarA, v.f66172i), kVarA, oVarE));
        }
        X(yVarK, eVarM);
        if (this.f26653a.b()) {
            Iterator<g> it3 = this.f26653a.d().iterator();
            while (it3.hasNext()) {
                eVarM = it3.next().k(yVarK, cVar, eVarM);
            }
        }
        try {
            ro.o<?> oVarA = eVarM.a();
            if (oVarA != null) {
                return oVarA;
            }
            if (kVar.M() && !ip.u.c(kVar.q())) {
                return eVarM.b();
            }
            ro.o<?> oVarA2 = A(yVarK, kVar, cVar, z11);
            return (oVarA2 == null && cVar.A()) ? eVarM.b() : oVarA2;
        } catch (RuntimeException e11) {
            return (ro.o) a0Var.s0(cVar, "Failed to construct BeanSerializer for %s: (%s) %s", cVar.z(), e11.getClass().getName(), e11.getMessage());
        }
    }

    protected e M(ro.c cVar) {
        return new e(cVar);
    }

    protected c N(c cVar, Class<?>[] clsArr) {
        return fp.d.a(cVar, clsArr);
    }

    protected fp.i O(a0 a0Var, ro.c cVar, List<c> list) throws JsonMappingException {
        e0 e0VarY = cVar.y();
        if (e0VarY == null) {
            return null;
        }
        Class<? extends k0<?>> clsC = e0VarY.c();
        if (clsC != n0.class) {
            return fp.i.a(a0Var.l().L(a0Var.i(clsC), k0.class)[0], e0VarY.d(), a0Var.n(cVar.s(), e0VarY), e0VarY.b());
        }
        String strC = e0VarY.d().c();
        int size = list.size();
        for (int i11 = 0; i11 != size; i11++) {
            c cVar2 = list.get(i11);
            if (strC.equals(cVar2.getName())) {
                if (i11 > 0) {
                    list.remove(i11);
                    list.add(0, cVar2);
                }
                return fp.i.a(cVar2.getType(), null, new fp.j(e0VarY, cVar2), e0VarY.b());
            }
        }
        throw new IllegalArgumentException(String.format("Invalid Object Id definition for %s: cannot find property with name %s", ip.h.G(cVar.z()), ip.h.V(strC)));
    }

    protected l P(y yVar, ro.c cVar) {
        return new l(yVar, cVar);
    }

    protected List<c> Q(y yVar, ro.c cVar, List<c> list) {
        p.a aVarR = yVar.R(cVar.q(), cVar.s());
        Set<String> setH = aVarR != null ? aVarR.h() : null;
        s.a aVarT = yVar.T(cVar.q(), cVar.s());
        Set<String> setE = aVarT != null ? aVarT.e() : null;
        if (setE != null || (setH != null && !setH.isEmpty())) {
            Iterator<c> it = list.iterator();
            while (it.hasNext()) {
                if (ip.o.c(it.next().getName(), setH, setE)) {
                    it.remove();
                }
            }
        }
        return list;
    }

    protected List<c> R(y yVar, ro.c cVar, List<c> list) {
        if (cVar.z().O(CharSequence.class) && list.size() == 1) {
            yo.k kVarA = list.get(0).a();
            if ((kVarA instanceof yo.l) && "isEmpty".equals(kVarA.d()) && kVarA.k() == CharSequence.class) {
                list.remove(0);
            }
        }
        return list;
    }

    public ro.o<Object> S(a0 a0Var, ro.k kVar, ro.c cVar, boolean z11) throws JsonMappingException {
        if (W(kVar.q()) || ip.h.M(kVar.q())) {
            return L(a0Var, kVar, cVar, z11);
        }
        return null;
    }

    protected List<c> T(a0 a0Var, ro.c cVar, e eVar) throws JsonMappingException {
        a0 a0Var2;
        List<u> listN = cVar.n();
        y yVarK = a0Var.k();
        Y(yVarK, cVar, listN);
        if (yVarK.E(ro.q.REQUIRE_SETTERS_FOR_GETTERS)) {
            a0(yVarK, cVar, listN);
        }
        if (listN.isEmpty()) {
            return null;
        }
        boolean zG = G(yVarK, cVar, null);
        l lVarP = P(yVarK, cVar);
        ArrayList arrayList = new ArrayList(listN.size());
        for (u uVar : listN) {
            yo.k kVarO = uVar.o();
            if (!uVar.H()) {
                b.a aVarM = uVar.m();
                if (aVarM == null || !aVarM.c()) {
                    if (kVarO instanceof yo.l) {
                        a0Var2 = a0Var;
                        arrayList.add(H(a0Var2, uVar, lVarP, zG, (yo.l) kVarO));
                    } else {
                        a0Var2 = a0Var;
                        arrayList.add(H(a0Var2, uVar, lVarP, zG, (yo.i) kVarO));
                    }
                    a0Var = a0Var2;
                }
            } else if (kVarO != null) {
                eVar.o(kVarO);
            }
        }
        return arrayList;
    }

    public bp.h U(ro.k kVar, y yVar, yo.k kVar2) throws JsonMappingException {
        ro.k kVarK = kVar.k();
        bp.g<?> gVarJ = yVar.g().J(yVar, kVar2, kVar);
        return gVarJ == null ? c(yVar, kVarK) : gVarJ.f(yVar, kVarK, yVar.W().b(yVar, kVar2, kVarK));
    }

    public bp.h V(ro.k kVar, y yVar, yo.k kVar2) throws JsonMappingException {
        bp.g<?> gVarR = yVar.g().R(yVar, kVar2, kVar);
        return gVarR == null ? c(yVar, kVar) : gVarR.f(yVar, kVar, yVar.W().b(yVar, kVar2, kVar));
    }

    protected boolean W(Class<?> cls) {
        return ip.h.f(cls) == null && !ip.h.T(cls);
    }

    protected void X(y yVar, e eVar) {
        List<c> listG = eVar.g();
        boolean zE = yVar.E(ro.q.DEFAULT_VIEW_INCLUSION);
        int size = listG.size();
        c[] cVarArr = new c[size];
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            c cVar = listG.get(i12);
            Class<?>[] clsArrQ = cVar.q();
            if (clsArrQ != null && clsArrQ.length != 0) {
                i11++;
                cVarArr[i12] = N(cVar, clsArrQ);
            } else if (zE) {
                cVarArr[i12] = cVar;
            }
        }
        if (zE && i11 == 0) {
            return;
        }
        eVar.l(cVarArr);
    }

    protected void Y(y yVar, ro.c cVar, List<u> list) {
        ro.b bVarG = yVar.g();
        HashMap map = new HashMap();
        Iterator<u> it = list.iterator();
        while (it.hasNext()) {
            u next = it.next();
            if (next.o() == null) {
                it.remove();
            } else {
                Class<?> clsX = next.x();
                Boolean boolF = (Boolean) map.get(clsX);
                if (boolF == null) {
                    boolF = yVar.j(clsX).f();
                    if (boolF == null && (boolF = bVarG.t0(yVar.B(clsX).s())) == null) {
                        boolF = Boolean.FALSE;
                    }
                    map.put(clsX, boolF);
                }
                if (boolF.booleanValue()) {
                    it.remove();
                }
            }
        }
    }

    protected List<c> Z(a0 a0Var, ro.c cVar, e eVar, List<c> list) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            c cVar2 = list.get(i11);
            bp.h hVarP = cVar2.p();
            if (hVarP != null && hVarP.c() == e0.a.EXTERNAL_PROPERTY) {
                w wVarA = w.a(hVarP.b());
                Iterator<c> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    c next = it.next();
                    if (next != cVar2 && next.C(wVarA)) {
                        cVar2.l(null);
                        break;
                    }
                }
            }
        }
        return list;
    }

    protected void a0(y yVar, ro.c cVar, List<u> list) {
        Iterator<u> it = list.iterator();
        while (it.hasNext()) {
            u next = it.next();
            if (!next.d() && !next.F()) {
                it.remove();
            }
        }
    }

    @Override // ep.q
    public ro.o<Object> b(a0 a0Var, ro.k kVar) throws JsonMappingException {
        ro.k kVarX0;
        y yVarK = a0Var.k();
        ro.c cVarE0 = yVarK.e0(kVar);
        ro.o<?> oVarE = E(a0Var, cVarE0.s());
        if (oVarE != null) {
            return oVarE;
        }
        ro.b bVarG = yVarK.g();
        boolean z11 = false;
        if (bVarG == null) {
            kVarX0 = kVar;
        } else {
            try {
                kVarX0 = bVarG.x0(yVarK, cVarE0.s(), kVar);
            } catch (JsonMappingException e11) {
                return (ro.o) a0Var.s0(cVarE0, e11.getMessage(), new Object[0]);
            }
        }
        if (kVarX0 != kVar) {
            if (!kVarX0.z(kVar.q())) {
                cVarE0 = yVarK.e0(kVarX0);
            }
            z11 = true;
        }
        ip.j<Object, Object> jVarP = cVarE0.p();
        if (jVarP == null) {
            return I(a0Var, kVarX0, cVarE0, z11);
        }
        ro.k kVarA = jVarP.a(a0Var.l());
        if (!kVarA.z(kVarX0.q())) {
            cVarE0 = yVarK.e0(kVarA);
            oVarE = E(a0Var, cVarE0.s());
        }
        if (oVarE == null && !kVarA.J()) {
            oVarE = I(a0Var, kVarA, cVarE0, true);
        }
        return new gp.e0(jVarP, kVarA, oVarE);
    }

    @Override // ep.b
    protected Iterable<r> t() {
        return this.f26653a.e();
    }
}
