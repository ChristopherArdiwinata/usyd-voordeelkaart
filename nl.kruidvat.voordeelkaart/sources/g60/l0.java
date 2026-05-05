package g60;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import g60.o0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p40.a;
import p40.b;
import p40.b1;
import p40.f1;
import p40.g1;
import p40.k1;
import p40.l1;
import p40.s1;
import q40.h;
import q50.b;

/* JADX INFO: compiled from: MemberDeserializer.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f31368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f31369b;

    public l0(p c11) {
        kotlin.jvm.internal.s.i(c11, "c");
        this.f31368a = c11;
        this.f31369b = new g(c11.c().q(), c11.c().r());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y50.g A(l0 l0Var, o50.o oVar, i60.n0 n0Var) {
        o0 o0VarJ = l0Var.j(l0Var.f31368a.e());
        kotlin.jvm.internal.s.f(o0VarJ);
        e<q40.c, y50.g<?>> eVarD = l0Var.f31368a.c().d();
        k60.t0 returnType = n0Var.getReturnType();
        kotlin.jvm.internal.s.h(returnType, "getReturnType(...)");
        return eVarD.c(o0VarJ, oVar, returnType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j60.j B(l0 l0Var, o50.o oVar, i60.n0 n0Var) {
        return l0Var.f31368a.h().h(new k0(l0Var, oVar, n0Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y50.g C(l0 l0Var, o50.o oVar, i60.n0 n0Var) {
        o0 o0VarJ = l0Var.j(l0Var.f31368a.e());
        kotlin.jvm.internal.s.f(o0VarJ);
        e<q40.c, y50.g<?>> eVarD = l0Var.f31368a.c().d();
        k60.t0 returnType = n0Var.getReturnType();
        kotlin.jvm.internal.s.h(returnType, "getReturnType(...)");
        return eVarD.m(o0VarJ, oVar, returnType);
    }

    private final List<s1> E(List<o50.v> list, kotlin.reflect.jvm.internal.impl.protobuf.o oVar, d dVar) {
        p40.m mVarE = this.f31368a.e();
        kotlin.jvm.internal.s.g(mVarE, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        p40.a aVar = (p40.a) mVarE;
        p40.m mVarB = aVar.b();
        kotlin.jvm.internal.s.h(mVarB, "getContainingDeclaration(...)");
        o0 o0VarJ = j(mVarB);
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(list, 10));
        int i11 = 0;
        for (Object obj : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.u.x();
            }
            o50.v vVar = (o50.v) obj;
            int iN = vVar.U() ? vVar.N() : 0;
            q40.h hVarB = (o0VarJ == null || !q50.b.f62474c.d(iN).booleanValue()) ? q40.h.f62446x0.b() : new i60.s0(this.f31368a.h(), new h0(this, o0VarJ, oVar, dVar, i11, vVar));
            t50.f fVarB = m0.b(this.f31368a.g(), vVar.O());
            k60.t0 t0VarU = this.f31368a.i().u(q50.g.r(vVar, this.f31368a.j()));
            Boolean boolD = q50.b.K.d(iN);
            kotlin.jvm.internal.s.h(boolD, "get(...)");
            boolean zBooleanValue = boolD.booleanValue();
            Boolean boolD2 = q50.b.L.d(iN);
            kotlin.jvm.internal.s.h(boolD2, "get(...)");
            boolean zBooleanValue2 = boolD2.booleanValue();
            Boolean boolD3 = q50.b.M.d(iN);
            kotlin.jvm.internal.s.h(boolD3, "get(...)");
            boolean zBooleanValue3 = boolD3.booleanValue();
            o50.r rVarU = q50.g.u(vVar, this.f31368a.j());
            k60.t0 t0VarU2 = rVarU != null ? this.f31368a.i().u(rVarU) : null;
            g1 NO_SOURCE = g1.f60915a;
            kotlin.jvm.internal.s.h(NO_SOURCE, "NO_SOURCE");
            p40.a aVar2 = aVar;
            arrayList.add(new s40.u0(aVar2, null, i11, hVarB, fVarB, t0VarU, zBooleanValue, zBooleanValue2, zBooleanValue3, t0VarU2, NO_SOURCE));
            aVar = aVar2;
            i11 = i12;
        }
        return kotlin.collections.u.k1(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List F(l0 l0Var, o0 o0Var, kotlin.reflect.jvm.internal.impl.protobuf.o oVar, d dVar, int i11, o50.v vVar) {
        return kotlin.collections.u.k1(l0Var.f31368a.c().d().j(o0Var, oVar, dVar, i11, vVar));
    }

    private final o0 j(p40.m mVar) {
        if (mVar instanceof p40.n0) {
            return new o0.b(((p40.n0) mVar).e(), this.f31368a.g(), this.f31368a.j(), this.f31368a.d());
        }
        if (mVar instanceof i60.m) {
            return ((i60.m) mVar).h1();
        }
        return null;
    }

    private final List<b1> k(List<o50.r> list, List<o50.v> list2, kotlin.reflect.jvm.internal.impl.protobuf.o oVar, d dVar) {
        p40.m mVarE = this.f31368a.e();
        kotlin.jvm.internal.s.g(mVarE, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        p40.a aVar = (p40.a) mVarE;
        p40.m mVarB = aVar.b();
        kotlin.jvm.internal.s.h(mVarB, "getContainingDeclaration(...)");
        o0 o0VarJ = j(mVarB);
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (Object obj : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.u.x();
            }
            o50.r rVar = (o50.r) obj;
            o50.v vVar = (o50.v) kotlin.collections.u.v0(list2, i11);
            b1 b1VarB = w50.h.b(aVar, this.f31368a.i().u(rVar), null, (o0VarJ == null || !q50.b.f62474c.d((vVar == null || !vVar.U()) ? 0 : vVar.N()).booleanValue()) ? q40.h.f62446x0.b() : new i60.s0(this.f31368a.h(), new i0(this, o0VarJ, oVar, dVar, i11, vVar)), i11);
            if (b1VarB != null) {
                arrayList.add(b1VarB);
            }
            i11 = i12;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List l(l0 l0Var, o0 o0Var, kotlin.reflect.jvm.internal.impl.protobuf.o oVar, d dVar, int i11, o50.v vVar) {
        return kotlin.collections.u.k1(l0Var.f31368a.c().d().k(o0Var, oVar, dVar, i11, vVar));
    }

    private final q40.h m(kotlin.reflect.jvm.internal.impl.protobuf.o oVar, int i11, d dVar) {
        return !q50.b.f62474c.d(i11).booleanValue() ? q40.h.f62446x0.b() : new i60.s0(this.f31368a.h(), new e0(this, oVar, dVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List n(l0 l0Var, kotlin.reflect.jvm.internal.impl.protobuf.o oVar, d dVar) {
        o0 o0VarJ = l0Var.j(l0Var.f31368a.e());
        List listK1 = o0VarJ != null ? kotlin.collections.u.k1(l0Var.f31368a.c().d().f(o0VarJ, oVar, dVar)) : null;
        return listK1 == null ? kotlin.collections.u.n() : listK1;
    }

    private final b1 o() {
        p40.m mVarE = this.f31368a.e();
        p40.e eVar = mVarE instanceof p40.e ? (p40.e) mVarE : null;
        if (eVar != null) {
            return eVar.I0();
        }
        return null;
    }

    private final q40.h p(o50.o oVar, boolean z11) {
        return !q50.b.f62474c.d(oVar.D0()).booleanValue() ? q40.h.f62446x0.b() : new i60.s0(this.f31368a.h(), new f0(this, z11, oVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List q(l0 l0Var, boolean z11, o50.o oVar) {
        o0 o0VarJ = l0Var.j(l0Var.f31368a.e());
        List listK1 = o0VarJ != null ? z11 ? kotlin.collections.u.k1(l0Var.f31368a.c().d().b(o0VarJ, oVar)) : kotlin.collections.u.k1(l0Var.f31368a.c().d().a(o0VarJ, oVar)) : null;
        return listK1 == null ? kotlin.collections.u.n() : listK1;
    }

    private final q40.h r(kotlin.reflect.jvm.internal.impl.protobuf.o oVar, d dVar) {
        return new i60.a(this.f31368a.h(), new g0(this, oVar, dVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List s(l0 l0Var, kotlin.reflect.jvm.internal.impl.protobuf.o oVar, d dVar) {
        o0 o0VarJ = l0Var.j(l0Var.f31368a.e());
        List<q40.c> listG = o0VarJ != null ? l0Var.f31368a.c().d().g(o0VarJ, oVar, dVar) : null;
        return listG == null ? kotlin.collections.u.n() : listG;
    }

    private final void t(i60.o0 o0Var, b1 b1Var, b1 b1Var2, List<? extends b1> list, List<? extends l1> list2, List<? extends s1> list3, k60.t0 t0Var, p40.e0 e0Var, p40.u uVar, Map<? extends a.InterfaceC0933a<?>, ?> map) {
        o0Var.n1(b1Var, b1Var2, list, list2, list3, t0Var, e0Var, uVar, map);
    }

    private final int w(int i11) {
        return (i11 & 63) + ((i11 >> 8) << 6);
    }

    public static /* synthetic */ p40.y0 y(l0 l0Var, o50.o oVar, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return l0Var.x(oVar, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j60.j z(l0 l0Var, o50.o oVar, i60.n0 n0Var) {
        return l0Var.f31368a.h().h(new j0(l0Var, oVar, n0Var));
    }

    public final k1 D(o50.s proto) {
        kotlin.jvm.internal.s.i(proto, "proto");
        h.a aVar = q40.h.f62446x0;
        List<o50.b> listO = proto.O();
        kotlin.jvm.internal.s.h(listO, "getAnnotationList(...)");
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listO, 10));
        for (o50.b bVar : listO) {
            g gVar = this.f31369b;
            kotlin.jvm.internal.s.f(bVar);
            arrayList.add(gVar.a(bVar, this.f31368a.g()));
        }
        i60.p0 p0Var = new i60.p0(this.f31368a.h(), this.f31368a.e(), aVar.a(arrayList), m0.b(this.f31368a.g(), proto.W()), q0.a(p0.f31418a, q50.b.f62475d.d(proto.V())), proto, this.f31368a.g(), this.f31368a.j(), this.f31368a.k(), this.f31368a.d());
        p pVar = this.f31368a;
        List<o50.t> listZ = proto.Z();
        kotlin.jvm.internal.s.h(listZ, "getTypeParameterList(...)");
        p pVarB = p.b(pVar, p0Var, listZ, null, null, null, null, 60, null);
        p0Var.V0(pVarB.i().m(), pVarB.i().o(q50.g.s(proto, this.f31368a.j()), false), pVarB.i().o(q50.g.e(proto, this.f31368a.j()), false));
        return p0Var;
    }

    public final p40.d u(o50.e proto, boolean z11) {
        kotlin.jvm.internal.s.i(proto, "proto");
        p40.m mVarE = this.f31368a.e();
        kotlin.jvm.internal.s.g(mVarE, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        p40.e eVar = (p40.e) mVarE;
        int iO = proto.O();
        d dVar = d.FUNCTION;
        i60.c cVar = new i60.c(eVar, null, m(proto, iO, dVar), z11, b.a.DECLARATION, proto, this.f31368a.g(), this.f31368a.j(), this.f31368a.k(), this.f31368a.d(), null, WXMediaMessage.DESCRIPTION_LENGTH_LIMIT, null);
        l0 l0VarF = p.b(this.f31368a, cVar, kotlin.collections.u.n(), null, null, null, null, 60, null).f();
        List<o50.v> listR = proto.R();
        kotlin.jvm.internal.s.h(listR, "getValueParameterList(...)");
        cVar.p1(l0VarF.E(listR, proto, dVar), q0.a(p0.f31418a, q50.b.f62475d.d(proto.O())));
        cVar.f1(eVar.o());
        cVar.V0(eVar.g0());
        cVar.X0(!q50.b.f62486o.d(proto.O()).booleanValue());
        return cVar;
    }

    public final f1 v(o50.j proto) {
        k60.t0 t0VarU;
        kotlin.jvm.internal.s.i(proto, "proto");
        int iR0 = proto.H0() ? proto.r0() : w(proto.t0());
        d dVar = d.FUNCTION;
        q40.h hVarM = m(proto, iR0, dVar);
        q40.h hVarR = q50.g.g(proto) ? r(proto, dVar) : q40.h.f62446x0.b();
        q50.j jVarB = kotlin.jvm.internal.s.e(a60.e.o(this.f31368a.e()).b(m0.b(this.f31368a.g(), proto.s0())), r0.f31432a) ? q50.j.f62522b.b() : this.f31368a.k();
        p40.m mVarE = this.f31368a.e();
        t50.f fVarB = m0.b(this.f31368a.g(), proto.s0());
        p0 p0Var = p0.f31418a;
        q40.h hVar = hVarR;
        i60.o0 o0Var = new i60.o0(mVarE, null, hVarM, fVarB, q0.b(p0Var, q50.b.f62488q.d(iR0)), proto, this.f31368a.g(), this.f31368a.j(), jVarB, this.f31368a.d(), null, WXMediaMessage.DESCRIPTION_LENGTH_LIMIT, null);
        p pVar = this.f31368a;
        List<o50.t> listA0 = proto.A0();
        kotlin.jvm.internal.s.h(listA0, "getTypeParameterList(...)");
        p pVarB = p.b(pVar, o0Var, listA0, null, null, null, null, 60, null);
        o50.r rVarL = q50.g.l(proto, this.f31368a.j());
        b1 b1VarI = (rVarL == null || (t0VarU = pVarB.i().u(rVarL)) == null) ? null : w50.h.i(o0Var, t0VarU, hVar);
        b1 b1VarO = o();
        l0 l0VarF = pVarB.f();
        List<o50.r> listC = q50.g.c(proto, this.f31368a.j());
        List<o50.v> listG0 = proto.g0();
        kotlin.jvm.internal.s.h(listG0, "getContextParameterList(...)");
        List<b1> listK = l0VarF.k(listC, listG0, proto, dVar);
        List<l1> listM = pVarB.i().m();
        l0 l0VarF2 = pVarB.f();
        List<o50.v> listE0 = proto.E0();
        kotlin.jvm.internal.s.h(listE0, "getValueParameterList(...)");
        t(o0Var, b1VarI, b1VarO, listK, listM, l0VarF2.E(listE0, proto, dVar), pVarB.i().u(q50.g.n(proto, this.f31368a.j())), p0Var.b(q50.b.f62476e.d(iR0)), q0.a(p0Var, q50.b.f62475d.d(iR0)), kotlin.collections.r0.i());
        Boolean boolD = q50.b.f62489r.d(iR0);
        kotlin.jvm.internal.s.h(boolD, "get(...)");
        o0Var.e1(boolD.booleanValue());
        Boolean boolD2 = q50.b.f62490s.d(iR0);
        kotlin.jvm.internal.s.h(boolD2, "get(...)");
        o0Var.b1(boolD2.booleanValue());
        Boolean boolD3 = q50.b.f62493v.d(iR0);
        kotlin.jvm.internal.s.h(boolD3, "get(...)");
        o0Var.W0(boolD3.booleanValue());
        Boolean boolD4 = q50.b.f62491t.d(iR0);
        kotlin.jvm.internal.s.h(boolD4, "get(...)");
        o0Var.d1(boolD4.booleanValue());
        Boolean boolD5 = q50.b.f62492u.d(iR0);
        kotlin.jvm.internal.s.h(boolD5, "get(...)");
        o0Var.h1(boolD5.booleanValue());
        Boolean boolD6 = q50.b.f62494w.d(iR0);
        kotlin.jvm.internal.s.h(boolD6, "get(...)");
        o0Var.g1(boolD6.booleanValue());
        Boolean boolD7 = q50.b.f62495x.d(iR0);
        kotlin.jvm.internal.s.h(boolD7, "get(...)");
        o0Var.V0(boolD7.booleanValue());
        o0Var.X0(!q50.b.f62496y.d(iR0).booleanValue());
        l30.s<a.InterfaceC0933a<?>, Object> sVarA = this.f31368a.c().h().a(proto, o0Var, this.f31368a.j(), pVarB.i());
        if (sVarA != null) {
            o0Var.T0(sVarA.c(), sVarA.d());
        }
        return o0Var;
    }

    public final p40.y0 x(o50.o proto, boolean z11) {
        q40.h hVarM;
        b.d<o50.y> dVar;
        b.d<o50.l> dVar2;
        p0 p0Var;
        s40.l0 l0VarD;
        s40.l0 l0Var;
        boolean z12;
        s40.m0 m0Var;
        k60.t0 t0VarU;
        kotlin.jvm.internal.s.i(proto, "proto");
        int iD0 = proto.X0() ? proto.D0() : w(proto.J0());
        if (z11) {
            h.a aVar = q40.h.f62446x0;
            List<o50.b> listI0 = proto.i0();
            kotlin.jvm.internal.s.h(listI0, "getAnnotationList(...)");
            ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listI0, 10));
            for (o50.b bVar : listI0) {
                g gVar = this.f31369b;
                kotlin.jvm.internal.s.f(bVar);
                arrayList.add(gVar.a(bVar, this.f31368a.g()));
            }
            hVarM = aVar.a(arrayList);
        } else {
            hVarM = null;
        }
        p40.m mVarE = this.f31368a.e();
        if (hVarM == null) {
            hVarM = m(proto, iD0, d.PROPERTY);
        }
        p0 p0Var2 = p0.f31418a;
        b.d<o50.l> dVar3 = q50.b.f62476e;
        p40.e0 e0VarB = p0Var2.b(dVar3.d(iD0));
        b.d<o50.y> dVar4 = q50.b.f62475d;
        p40.u uVarA = q0.a(p0Var2, dVar4.d(iD0));
        Boolean boolD = q50.b.A.d(iD0);
        kotlin.jvm.internal.s.h(boolD, "get(...)");
        boolean zBooleanValue = boolD.booleanValue();
        t50.f fVarB = m0.b(this.f31368a.g(), proto.I0());
        b.a aVarB = q0.b(p0Var2, q50.b.f62488q.d(iD0));
        Boolean boolD2 = q50.b.E.d(iD0);
        kotlin.jvm.internal.s.h(boolD2, "get(...)");
        boolean zBooleanValue2 = boolD2.booleanValue();
        q40.h hVar = hVarM;
        Boolean boolD3 = q50.b.D.d(iD0);
        kotlin.jvm.internal.s.h(boolD3, "get(...)");
        boolean zBooleanValue3 = boolD3.booleanValue();
        Boolean boolD4 = q50.b.G.d(iD0);
        kotlin.jvm.internal.s.h(boolD4, "get(...)");
        boolean zBooleanValue4 = boolD4.booleanValue();
        Boolean boolD5 = q50.b.H.d(iD0);
        kotlin.jvm.internal.s.h(boolD5, "get(...)");
        boolean zBooleanValue5 = boolD5.booleanValue();
        Boolean boolD6 = q50.b.I.d(iD0);
        kotlin.jvm.internal.s.h(boolD6, "get(...)");
        int i11 = iD0;
        i60.n0 n0Var = new i60.n0(mVarE, null, hVar, e0VarB, uVarA, zBooleanValue, fVarB, aVarB, zBooleanValue2, zBooleanValue3, zBooleanValue4, zBooleanValue5, boolD6.booleanValue(), proto, this.f31368a.g(), this.f31368a.j(), this.f31368a.k(), this.f31368a.d());
        p pVar = this.f31368a;
        List<o50.t> listV0 = proto.V0();
        kotlin.jvm.internal.s.h(listV0, "getTypeParameterList(...)");
        p pVarB = p.b(pVar, n0Var, listV0, null, null, null, null, 60, null);
        Boolean boolD7 = q50.b.B.d(i11);
        kotlin.jvm.internal.s.h(boolD7, "get(...)");
        boolean zBooleanValue6 = boolD7.booleanValue();
        q40.h hVarR = (zBooleanValue6 && q50.g.h(proto)) ? r(proto, d.PROPERTY_GETTER) : q40.h.f62446x0.b();
        k60.t0 t0VarU2 = pVarB.i().u(q50.g.o(proto, this.f31368a.j()));
        List<l1> listM = pVarB.i().m();
        b1 b1VarO = o();
        o50.r rVarM = q50.g.m(proto, this.f31368a.j());
        b1 b1VarI = (rVarM == null || (t0VarU = pVarB.i().u(rVarM)) == null) ? null : w50.h.i(n0Var, t0VarU, hVarR);
        l0 l0VarF = pVarB.f();
        List<o50.r> listD = q50.g.d(proto, this.f31368a.j());
        List<o50.v> listQ0 = proto.q0();
        kotlin.jvm.internal.s.h(listQ0, "getContextParameterList(...)");
        d dVar5 = d.PROPERTY_GETTER;
        n0Var.a1(t0VarU2, listM, b1VarO, b1VarI, l0VarF.k(listD, listQ0, proto, dVar5));
        Boolean boolD8 = q50.b.f62474c.d(i11);
        kotlin.jvm.internal.s.h(boolD8, "get(...)");
        int iB = q50.b.b(boolD8.booleanValue(), dVar4.d(i11), dVar3.d(i11), false, false, false);
        if (zBooleanValue6) {
            int iH0 = proto.Y0() ? proto.H0() : iB;
            Boolean boolD9 = q50.b.N.d(iH0);
            kotlin.jvm.internal.s.h(boolD9, "get(...)");
            boolean zBooleanValue7 = boolD9.booleanValue();
            Boolean boolD10 = q50.b.O.d(iH0);
            kotlin.jvm.internal.s.h(boolD10, "get(...)");
            boolean zBooleanValue8 = boolD10.booleanValue();
            Boolean boolD11 = q50.b.P.d(iH0);
            kotlin.jvm.internal.s.h(boolD11, "get(...)");
            boolean zBooleanValue9 = boolD11.booleanValue();
            q40.h hVarM2 = m(proto, iH0, dVar5);
            if (zBooleanValue7) {
                p0Var = p0Var2;
                dVar = dVar4;
                dVar2 = dVar3;
                l0VarD = new s40.l0(n0Var, hVarM2, p0Var2.b(dVar3.d(iH0)), q0.a(p0Var2, dVar4.d(iH0)), !zBooleanValue7, zBooleanValue8, zBooleanValue9, n0Var.getKind(), null, g1.f60915a);
            } else {
                dVar = dVar4;
                dVar2 = dVar3;
                p0Var = p0Var2;
                l0VarD = w50.h.d(n0Var, hVarM2);
                kotlin.jvm.internal.s.f(l0VarD);
            }
            l0VarD.P0(n0Var.getReturnType());
        } else {
            dVar = dVar4;
            dVar2 = dVar3;
            p0Var = p0Var2;
            l0VarD = null;
        }
        if (q50.b.C.d(i11).booleanValue()) {
            if (proto.f1()) {
                iB = proto.R0();
            }
            int i12 = iB;
            Boolean boolD12 = q50.b.N.d(i12);
            kotlin.jvm.internal.s.h(boolD12, "get(...)");
            boolean zBooleanValue10 = boolD12.booleanValue();
            Boolean boolD13 = q50.b.O.d(i12);
            kotlin.jvm.internal.s.h(boolD13, "get(...)");
            boolean zBooleanValue11 = boolD13.booleanValue();
            Boolean boolD14 = q50.b.P.d(i12);
            kotlin.jvm.internal.s.h(boolD14, "get(...)");
            boolean zBooleanValue12 = boolD14.booleanValue();
            d dVar6 = d.PROPERTY_SETTER;
            q40.h hVarM3 = m(proto, i12, dVar6);
            if (zBooleanValue10) {
                p0 p0Var3 = p0Var;
                l0Var = l0VarD;
                z12 = true;
                s40.m0 m0Var2 = new s40.m0(n0Var, hVarM3, p0Var3.b(dVar2.d(i12)), q0.a(p0Var3, dVar.d(i12)), !zBooleanValue10, zBooleanValue11, zBooleanValue12, n0Var.getKind(), null, g1.f60915a);
                m0Var = m0Var2;
                m0Var.Q0((s1) kotlin.collections.u.T0(p.b(pVarB, m0Var2, kotlin.collections.u.n(), null, null, null, null, 60, null).f().E(kotlin.collections.u.e(proto.S0()), proto, dVar6)));
            } else {
                l0Var = l0VarD;
                z12 = true;
                s40.m0 m0VarE = w50.h.e(n0Var, hVarM3, q40.h.f62446x0.b());
                kotlin.jvm.internal.s.f(m0VarE);
                m0Var = m0VarE;
            }
        } else {
            l0Var = l0VarD;
            z12 = true;
            m0Var = null;
        }
        if (q50.b.F.d(i11).booleanValue()) {
            n0Var.K0(new c0(this, proto, n0Var));
        }
        p40.m mVarE2 = this.f31368a.e();
        p40.e eVar = mVarE2 instanceof p40.e ? (p40.e) mVarE2 : null;
        if ((eVar != null ? eVar.getKind() : null) == p40.f.ANNOTATION_CLASS) {
            n0Var.K0(new d0(this, proto, n0Var));
        }
        n0Var.U0(l0Var, m0Var, new s40.r(p(proto, false), n0Var), new s40.r(p(proto, z12), n0Var));
        return n0Var;
    }
}
