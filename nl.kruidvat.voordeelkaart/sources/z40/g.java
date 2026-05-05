package z40;

import a50.n;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.km.InconsistentKotlinMetadataException;
import o50.b;
import o50.g;
import o50.i;
import o50.o;
import o50.r;
import o50.t;
import o50.v;
import o50.w;
import o50.x;
import q50.h;
import q50.i;
import q50.j;
import y40.a0;
import y40.b0;
import y40.c0;
import y40.d0;
import y40.g;
import y40.k;
import y40.l;
import y40.m;
import y40.p;
import y40.q;
import y40.u;
import y40.y;
import y40.z;

/* JADX INFO: compiled from: Readers.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: compiled from: Readers.kt */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f91947a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f91948b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f91949c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f91950d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final /* synthetic */ int[] f91951e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int[] f91952f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final /* synthetic */ int[] f91953g;

        static {
            int[] iArr = new int[t.c.values().length];
            try {
                iArr[t.c.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[t.c.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[t.c.INV.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f91947a = iArr;
            int[] iArr2 = new int[r.b.c.values().length];
            try {
                iArr2[r.b.c.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[r.b.c.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[r.b.c.INV.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[r.b.c.STAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            f91948b = iArr2;
            int[] iArr3 = new int[w.d.values().length];
            try {
                iArr3[w.d.LANGUAGE_VERSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[w.d.COMPILER_VERSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[w.d.API_VERSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            f91949c = iArr3;
            int[] iArr4 = new int[l30.f.values().length];
            try {
                iArr4[l30.f.WARNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr4[l30.f.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr4[l30.f.HIDDEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            f91950d = iArr4;
            int[] iArr5 = new int[g.d.values().length];
            try {
                iArr5[g.d.RETURNS_CONSTANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr5[g.d.CALLS.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr5[g.d.RETURNS_NOT_NULL.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            f91951e = iArr5;
            int[] iArr6 = new int[g.e.values().length];
            try {
                iArr6[g.e.AT_MOST_ONCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr6[g.e.EXACTLY_ONCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr6[g.e.AT_LEAST_ONCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused19) {
            }
            f91952f = iArr6;
            int[] iArr7 = new int[i.c.values().length];
            try {
                iArr7[i.c.TRUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr7[i.c.FALSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr7[i.c.NULL.ordinal()] = 3;
            } catch (NoSuchFieldError unused22) {
            }
            f91953g = iArr7;
        }
    }

    public static final int a(int i11) {
        Boolean boolD = q50.b.f62474c.d(i11);
        s.h(boolD, "get(...)");
        return q50.b.b(boolD.booleanValue(), q50.b.f62475d.d(i11), q50.b.f62476e.d(i11), false, false, false);
    }

    public static final int b(o oVar) {
        s.i(oVar, "<this>");
        return oVar.Y0() ? oVar.H0() : a(oVar.D0());
    }

    public static final int c(o oVar) {
        s.i(oVar, "<this>");
        return oVar.f1() ? oVar.R0() : a(oVar.D0());
    }

    private static final int d(r rVar) {
        boolean Z = rVar.Z();
        return (Z ? 1 : 0) + (rVar.V() << 1);
    }

    private static final int e(t tVar) {
        return tVar.K() ? 1 : 0;
    }

    private static final y f(u uVar) {
        y yVar = new y(0, "_");
        yVar.e(uVar);
        return yVar;
    }

    private static final r g(o50.c cVar, e eVar) {
        r rVarI = q50.g.i(cVar, eVar.g());
        if (rVarI != null) {
            return rVarI;
        }
        if (!cVar.f1()) {
            return null;
        }
        List<o> listN0 = cVar.N0();
        s.h(listN0, "getPropertyList(...)");
        Iterator<T> it = listN0.iterator();
        boolean z11 = false;
        Object obj = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z11) {
                    break;
                }
            } else {
                Object next = it.next();
                o oVar = (o) next;
                s.f(oVar);
                if (q50.g.m(oVar, eVar.g()) == null && s.e(eVar.b(oVar.I0()), eVar.b(cVar.H0()))) {
                    if (z11) {
                        break;
                    }
                    z11 = true;
                    obj = next;
                }
            }
        }
        obj = null;
        o oVar2 = (o) obj;
        if (oVar2 != null) {
            return q50.g.o(oVar2, eVar.g());
        }
        return null;
    }

    private static final b0 h(int i11, e eVar) {
        d0 d0Var;
        c0 c0Var;
        i.b bVarE;
        b0 b0Var = new b0();
        q50.i iVarA = q50.i.f62510f.a(i11, eVar.e(), eVar.h());
        if (iVarA == null && !eVar.d()) {
            throw new InconsistentKotlinMetadataException("No VersionRequirement with the given id in the table", null, 2, null);
        }
        w.d dVarB = iVarA != null ? iVarA.b() : null;
        int i12 = dVarB == null ? -1 : a.f91949c[dVarB.ordinal()];
        if (i12 == -1) {
            d0Var = d0.UNKNOWN;
        } else if (i12 == 1) {
            d0Var = d0.LANGUAGE_VERSION;
        } else if (i12 == 2) {
            d0Var = d0.COMPILER_VERSION;
        } else {
            if (i12 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            d0Var = d0.API_VERSION;
        }
        l30.f fVarC = iVarA != null ? iVarA.c() : null;
        int i13 = fVarC == null ? -1 : a.f91950d[fVarC.ordinal()];
        if (i13 == -1) {
            c0Var = c0.HIDDEN;
        } else if (i13 == 1) {
            c0Var = c0.WARNING;
        } else if (i13 != 2) {
            if (i13 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            c0Var = c0.HIDDEN;
        } else {
            c0Var = c0.ERROR;
        }
        b0Var.e(d0Var);
        b0Var.f(c0Var);
        b0Var.d(iVarA != null ? iVarA.a() : null);
        b0Var.g(iVarA != null ? iVarA.d() : null);
        if (iVarA == null || (bVarE = iVarA.e()) == null) {
            bVarE = i.b.f62518e;
        }
        b0Var.h(new a0(bVarE.b(), bVarE.c(), bVarE.d()));
        return b0Var;
    }

    public static final y40.f i(o50.c cVar, q50.d strings, boolean z11, List<? extends Object> contextExtensions) {
        s.i(cVar, "<this>");
        s.i(strings, "strings");
        s.i(contextExtensions, "contextExtensions");
        y40.f fVar = new y40.f();
        o50.u uVarZ0 = cVar.Z0();
        s.h(uVarZ0, "getTypeTable(...)");
        h hVar = new h(uVarZ0);
        j.a aVar = j.f62522b;
        x xVarB1 = cVar.b1();
        s.h(xVarB1, "getVersionRequirementTable(...)");
        e eVar = new e(strings, hVar, aVar.a(xVarB1), z11, null, contextExtensions, 16, null);
        List<t> listY0 = cVar.Y0();
        s.h(listY0, "getTypeParameterList(...)");
        e eVarI = eVar.i(listY0);
        fVar.s(cVar.C0());
        fVar.v(eVarI.a(cVar.D0()));
        List<t> listY02 = cVar.Y0();
        s.h(listY02, "getTypeParameterList(...)");
        List<y40.w> listP = fVar.p();
        for (t tVar : listY02) {
            s.f(tVar);
            listP.add(t(tVar, eVarI));
        }
        List<r> listP2 = q50.g.p(cVar, eVarI.g());
        List<u> listO = fVar.o();
        Iterator<T> it = listP2.iterator();
        while (it.hasNext()) {
            listO.add(r((r) it.next(), eVarI));
        }
        List<o50.e> listS0 = cVar.s0();
        s.h(listS0, "getConstructorList(...)");
        List<y40.i> listE = fVar.e();
        for (o50.e eVar2 : listS0) {
            s.f(eVar2);
            listE.add(k(eVar2, eVarI));
        }
        List<o50.j> listG0 = cVar.G0();
        s.h(listG0, "getFunctionList(...)");
        List<o> listN0 = cVar.N0();
        s.h(listN0, "getPropertyList(...)");
        List<o50.s> listV0 = cVar.V0();
        s.h(listV0, "getTypeAliasList(...)");
        v(fVar, listG0, listN0, listV0, eVarI);
        if (cVar.c1()) {
            fVar.r(eVarI.b(cVar.n0()));
        }
        List<Integer> listK0 = cVar.K0();
        s.h(listK0, "getNestedClassNameList(...)");
        List<String> listM = fVar.m();
        for (Integer num : listK0) {
            s.f(num);
            listM.add(eVarI.b(num.intValue()));
        }
        Iterator<o50.h> it2 = cVar.B0().iterator();
        while (true) {
            if (!it2.hasNext()) {
                List<Integer> listO0 = cVar.O0();
                s.h(listO0, "getSealedSubclassFqNameList(...)");
                List<String> listN = fVar.n();
                for (Integer num2 : listO0) {
                    s.f(num2);
                    listN.add(eVarI.a(num2.intValue()));
                }
                if (cVar.f1()) {
                    fVar.t(eVarI.b(cVar.H0()));
                }
                r rVarG = g(cVar, eVarI);
                fVar.u(rVarG != null ? r(rVarG, eVarI) : null);
                List<r> listB = q50.g.b(cVar, eVarI.g());
                List<u> listF = fVar.f();
                Iterator<T> it3 = listB.iterator();
                while (it3.hasNext()) {
                    listF.add(r((r) it3.next(), eVarI));
                }
                List<Integer> listA1 = cVar.a1();
                s.h(listA1, "getVersionRequirementList(...)");
                List<b0> listQ = fVar.q();
                for (Integer num3 : listA1) {
                    s.f(num3);
                    listQ.add(h(num3.intValue(), eVarI));
                }
                Iterator<T> it4 = eVarI.c().iterator();
                while (it4.hasNext()) {
                    ((n) it4.next()).f(fVar, cVar, eVarI);
                }
                return fVar;
            }
            o50.h next = it2.next();
            if (!next.H()) {
                throw new InconsistentKotlinMetadataException("No name for EnumEntry", null, 2, null);
            }
            fVar.g().add(eVarI.b(next.G()));
            List<p> listK = fVar.k();
            s.f(next);
            listK.add(o(next, eVarI));
        }
    }

    public static /* synthetic */ y40.f j(o50.c cVar, q50.d dVar, boolean z11, List list, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        if ((i11 & 4) != 0) {
            list = kotlin.collections.u.n();
        }
        return i(cVar, dVar, z11, list);
    }

    private static final y40.i k(o50.e eVar, e eVar2) {
        y40.i iVar = new y40.i(eVar.O());
        List<v> listR = eVar.R();
        s.h(listR, "getValueParameterList(...)");
        List<y> listD = iVar.d();
        for (v vVar : listR) {
            s.f(vVar);
            listD.add(u(vVar, eVar2));
        }
        List<Integer> listS = eVar.S();
        s.h(listS, "getVersionRequirementList(...)");
        List<b0> listE = iVar.e();
        for (Integer num : listS) {
            s.f(num);
            listE.add(h(num.intValue(), eVar2));
        }
        Iterator<T> it = eVar2.c().iterator();
        while (it.hasNext()) {
            ((n) it.next()).n(iVar, eVar, eVar2);
        }
        return iVar;
    }

    private static final y40.j l(o50.f fVar, e eVar) {
        y40.o oVar;
        y40.n nVar;
        y40.j jVar = new y40.j();
        for (o50.g gVar : fVar.r()) {
            if (gVar.F()) {
                g.d dVarB = gVar.B();
                if (dVarB == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                int i11 = a.f91951e[dVarB.ordinal()];
                if (i11 == 1) {
                    oVar = y40.o.RETURNS_CONSTANT;
                } else if (i11 == 2) {
                    oVar = y40.o.CALLS;
                } else {
                    if (i11 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    oVar = y40.o.RETURNS_NOT_NULL;
                }
                if (gVar.G()) {
                    g.e eVarC = gVar.C();
                    if (eVarC == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    int i12 = a.f91952f[eVarC.ordinal()];
                    if (i12 == 1) {
                        nVar = y40.n.AT_MOST_ONCE;
                    } else if (i12 == 2) {
                        nVar = y40.n.EXACTLY_ONCE;
                    } else {
                        if (i12 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        nVar = y40.n.AT_LEAST_ONCE;
                    }
                } else {
                    nVar = null;
                }
                List<l> listA = jVar.a();
                s.f(gVar);
                listA.add(m(gVar, oVar, nVar, eVar));
            }
        }
        return jVar;
    }

    private static final l m(o50.g gVar, y40.o oVar, y40.n nVar, e eVar) {
        l lVar = new l(oVar, nVar);
        List<o50.i> listZ = gVar.z();
        s.h(listZ, "getEffectConstructorArgumentList(...)");
        List<m> listA = lVar.a();
        for (o50.i iVar : listZ) {
            s.f(iVar);
            listA.add(n(iVar, eVar));
        }
        if (gVar.D()) {
            o50.i iVarT = gVar.t();
            s.h(iVarT, "getConclusionOfConditionalEffect(...)");
            lVar.b(n(iVarT, eVar));
        }
        return lVar;
    }

    private static final m n(o50.i iVar, e eVar) {
        Boolean bool;
        m mVar = new m();
        mVar.e(iVar.D());
        mVar.g(iVar.O() ? Integer.valueOf(iVar.J()) : null);
        if (iVar.K()) {
            i.c cVarB = iVar.B();
            if (cVarB == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            int i11 = a.f91953g[cVarB.ordinal()];
            if (i11 == 1) {
                bool = Boolean.TRUE;
            } else if (i11 == 2) {
                bool = Boolean.FALSE;
            } else {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                bool = null;
            }
            mVar.d(new y40.h(bool));
        }
        r rVarJ = q50.g.j(iVar, eVar.g());
        mVar.f(rVarJ != null ? r(rVarJ, eVar) : null);
        List<o50.i> listZ = iVar.z();
        s.h(listZ, "getAndArgumentList(...)");
        List<m> listA = mVar.a();
        for (o50.i iVar2 : listZ) {
            s.f(iVar2);
            listA.add(n(iVar2, eVar));
        }
        List<o50.i> listI = iVar.I();
        s.h(listI, "getOrArgumentList(...)");
        List<m> listC = mVar.c();
        for (o50.i iVar3 : listI) {
            s.f(iVar3);
            listC.add(n(iVar3, eVar));
        }
        return mVar;
    }

    private static final p o(o50.h hVar, e eVar) {
        p pVar = new p(eVar.b(hVar.G()));
        Iterator<T> it = eVar.c().iterator();
        while (it.hasNext()) {
            ((n) it.next()).c(pVar, hVar, eVar);
        }
        return pVar;
    }

    private static final y40.r p(o50.j jVar, e eVar) {
        y40.r rVar = new y40.r(jVar.r0(), eVar.b(jVar.s0()));
        List<t> listA0 = jVar.A0();
        s.h(listA0, "getTypeParameterList(...)");
        e eVarI = eVar.i(listA0);
        List<t> listA02 = jVar.A0();
        s.h(listA02, "getTypeParameterList(...)");
        List<y40.w> listF = rVar.f();
        for (t tVar : listA02) {
            s.f(tVar);
            listF.add(t(tVar, eVarI));
        }
        r rVarL = q50.g.l(jVar, eVarI.g());
        rVar.k(rVarL != null ? r(rVarL, eVarI) : null);
        List<v> listG0 = jVar.g0();
        s.h(listG0, "getContextParameterList(...)");
        List<y> listB = rVar.b();
        for (v vVar : listG0) {
            s.f(vVar);
            listB.add(u(vVar, eVarI));
        }
        if (jVar.g0().isEmpty()) {
            List<r> listK0 = jVar.k0();
            s.h(listK0, "getContextReceiverTypeList(...)");
            if (!listK0.isEmpty()) {
                List<r> listC = q50.g.c(jVar, eVarI.g());
                List<y> listB2 = rVar.b();
                Iterator<T> it = listC.iterator();
                while (it.hasNext()) {
                    listB2.add(f(r((r) it.next(), eVarI)));
                }
            }
        }
        List<v> listE0 = jVar.E0();
        s.h(listE0, "getValueParameterList(...)");
        List<y> listG = rVar.g();
        for (v vVar2 : listE0) {
            s.f(vVar2);
            listG.add(u(vVar2, eVarI));
        }
        rVar.l(r(q50.g.n(jVar, eVarI.g()), eVarI));
        if (jVar.G0()) {
            o50.f fVarL0 = jVar.l0();
            s.h(fVarL0, "getContract(...)");
            rVar.i(l(fVarL0, eVarI));
        }
        List<Integer> listF0 = jVar.F0();
        s.h(listF0, "getVersionRequirementList(...)");
        List<b0> listH = rVar.h();
        for (Integer num : listF0) {
            s.f(num);
            listH.add(h(num.intValue(), eVarI));
        }
        Iterator<T> it2 = eVarI.c().iterator();
        while (it2.hasNext()) {
            ((n) it2.next()).k(rVar, jVar, eVarI);
        }
        return rVar;
    }

    public static final y40.s q(o oVar, e outer) {
        s.i(oVar, "<this>");
        s.i(outer, "outer");
        y40.s sVar = new y40.s(oVar.D0(), outer.b(oVar.I0()), b(oVar), c(oVar));
        List<t> listV0 = oVar.V0();
        s.h(listV0, "getTypeParameterList(...)");
        e eVarI = outer.i(listV0);
        List<t> listV02 = oVar.V0();
        s.h(listV02, "getTypeParameterList(...)");
        List<y40.w> listJ = sVar.j();
        for (t tVar : listV02) {
            s.f(tVar);
            listJ.add(t(tVar, eVarI));
        }
        r rVarM = q50.g.m(oVar, eVarI.g());
        sVar.n(rVarM != null ? r(rVarM, eVarI) : null);
        List<v> listQ0 = oVar.q0();
        s.h(listQ0, "getContextParameterList(...)");
        List<y> listC = sVar.c();
        for (v vVar : listQ0) {
            s.f(vVar);
            listC.add(u(vVar, eVarI));
        }
        if (oVar.q0().isEmpty()) {
            List<r> listU0 = oVar.u0();
            s.h(listU0, "getContextReceiverTypeList(...)");
            if (!listU0.isEmpty()) {
                List<r> listD = q50.g.d(oVar, eVarI.g());
                List<y> listC2 = sVar.c();
                Iterator<T> it = listD.iterator();
                while (it.hasNext()) {
                    listC2.add(f(r((r) it.next(), eVarI)));
                }
            }
        }
        if (oVar.g1()) {
            v vVarS0 = oVar.S0();
            s.h(vVarS0, "getSetterValueParameter(...)");
            sVar.p(u(vVarS0, eVarI));
        }
        sVar.o(r(q50.g.o(oVar, eVarI.g()), eVarI));
        List<Integer> listW0 = oVar.W0();
        s.h(listW0, "getVersionRequirementList(...)");
        List<b0> listK = sVar.k();
        for (Integer num : listW0) {
            s.f(num);
            listK.add(h(num.intValue(), eVarI));
        }
        Iterator<T> it2 = eVarI.c().iterator();
        while (it2.hasNext()) {
            ((n) it2.next()).l(sVar, oVar, eVarI);
        }
        return sVar;
    }

    private static final u r(r rVar, e eVar) {
        y40.g cVar;
        u uVarR;
        z zVar;
        u uVar = new u(d(rVar));
        q qVar = null;
        qVar = null;
        if (rVar.h0()) {
            cVar = new g.a(eVar.a(rVar.S()));
        } else if (rVar.p0()) {
            cVar = new g.b(eVar.a(rVar.c0()));
        } else if (rVar.q0()) {
            cVar = new g.c(rVar.d0());
        } else {
            if (!rVar.r0()) {
                throw new InconsistentKotlinMetadataException("No classifier (class, type alias or type parameter) recorded for Type", null, 2, null);
            }
            Integer numF = eVar.f(rVar.e0());
            if (numF == null) {
                throw new InconsistentKotlinMetadataException("No type parameter id for " + eVar.b(rVar.e0()), null, 2, null);
            }
            cVar = new g.c(numF.intValue());
        }
        uVar.f(cVar);
        for (r.b bVar : rVar.R()) {
            r.b.c cVarR = bVar.r();
            if (cVarR == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            int i11 = a.f91948b[cVarR.ordinal()];
            if (i11 == 1) {
                zVar = z.IN;
            } else if (i11 == 2) {
                zVar = z.OUT;
            } else if (i11 == 3) {
                zVar = z.INVARIANT;
            } else {
                if (i11 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                zVar = null;
            }
            if (zVar != null) {
                s.f(bVar);
                r rVarQ = q50.g.q(bVar, eVar.g());
                if (rVarQ == null) {
                    throw new InconsistentKotlinMetadataException("No type argument for non-STAR projection in Type", null, 2, null);
                }
                uVar.a().add(new y40.x(zVar, r(rVarQ, eVar)));
            } else {
                uVar.a().add(y40.x.f89914d);
            }
        }
        r rVarA = q50.g.a(rVar, eVar.g());
        uVar.e(rVarA != null ? r(rVarA, eVar) : null);
        r rVarK = q50.g.k(rVar, eVar.g());
        uVar.i(rVarK != null ? r(rVarK, eVar) : null);
        r rVarF = q50.g.f(rVar, eVar.g());
        if (rVarF != null && (uVarR = r(rVarF, eVar)) != null) {
            qVar = new q(uVarR, rVar.j0() ? eVar.b(rVar.W()) : null);
        }
        uVar.h(qVar);
        Iterator<T> it = eVar.c().iterator();
        while (it.hasNext()) {
            ((n) it.next()).h(uVar, rVar, eVar);
        }
        return uVar;
    }

    private static final y40.v s(o50.s sVar, e eVar) {
        y40.v vVar = new y40.v(sVar.V(), eVar.b(sVar.W()));
        List<t> listZ = sVar.Z();
        s.h(listZ, "getTypeParameterList(...)");
        e eVarI = eVar.i(listZ);
        List<t> listZ2 = sVar.Z();
        s.h(listZ2, "getTypeParameterList(...)");
        List<y40.w> listC = vVar.c();
        for (t tVar : listZ2) {
            s.f(tVar);
            listC.add(t(tVar, eVarI));
        }
        vVar.g(r(q50.g.s(sVar, eVarI.g()), eVarI));
        vVar.e(r(q50.g.e(sVar, eVarI.g()), eVarI));
        List<o50.b> listO = sVar.O();
        s.h(listO, "getAnnotationList(...)");
        List<y40.d> listA = vVar.a();
        for (o50.b bVar : listO) {
            s.f(bVar);
            listA.add(f.b(bVar, eVarI.e()));
        }
        List<Integer> listC0 = sVar.c0();
        s.h(listC0, "getVersionRequirementList(...)");
        List<b0> listD = vVar.d();
        for (Integer num : listC0) {
            s.f(num);
            listD.add(h(num.intValue(), eVarI));
        }
        Iterator<T> it = eVarI.c().iterator();
        while (it.hasNext()) {
            ((n) it.next()).p(vVar, sVar, eVarI);
        }
        return vVar;
    }

    private static final y40.w t(t tVar, e eVar) {
        z zVar;
        t.c cVarP = tVar.P();
        if (cVarP == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        int i11 = a.f91947a[cVarP.ordinal()];
        if (i11 == 1) {
            zVar = z.IN;
        } else if (i11 == 2) {
            zVar = z.OUT;
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            zVar = z.INVARIANT;
        }
        y40.w wVar = new y40.w(e(tVar), eVar.b(tVar.J()), tVar.I(), zVar);
        List<r> listT = q50.g.t(tVar, eVar.g());
        List<u> listC = wVar.c();
        Iterator<T> it = listT.iterator();
        while (it.hasNext()) {
            listC.add(r((r) it.next(), eVar));
        }
        Iterator<T> it2 = eVar.c().iterator();
        while (it2.hasNext()) {
            ((n) it2.next()).d(wVar, tVar, eVar);
        }
        return wVar;
    }

    private static final y u(v vVar, e eVar) {
        y yVar = new y(vVar.N(), eVar.b(vVar.O()));
        yVar.e(r(q50.g.r(vVar, eVar.g()), eVar));
        r rVarU = q50.g.u(vVar, eVar.g());
        yVar.f(rVarU != null ? r(rVarU, eVar) : null);
        if (vVar.T()) {
            b.C0873b.c cVarK = vVar.K();
            s.h(cVarK, "getAnnotationParameterDefaultValue(...)");
            yVar.c(f.c(cVarK, eVar.e()));
        }
        Iterator<T> it = eVar.c().iterator();
        while (it.hasNext()) {
            ((n) it.next()).r(yVar, vVar, eVar);
        }
        return yVar;
    }

    private static final void v(k kVar, List<o50.j> list, List<o> list2, List<o50.s> list3, e eVar) {
        List<y40.r> listC = kVar.c();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            listC.add(p((o50.j) it.next(), eVar));
        }
        List<y40.s> listA = kVar.a();
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            listA.add(q((o) it2.next(), eVar));
        }
        List<y40.v> listB = kVar.b();
        Iterator<T> it3 = list3.iterator();
        while (it3.hasNext()) {
            listB.add(s((o50.s) it3.next(), eVar));
        }
    }
}
