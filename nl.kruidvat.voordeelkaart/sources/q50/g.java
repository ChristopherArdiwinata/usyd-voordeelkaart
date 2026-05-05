package q50;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import o50.o;
import o50.r;
import o50.t;
import o50.v;

/* JADX INFO: compiled from: protoTypeTableUtil.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class g {
    public static final r a(r rVar, h typeTable) {
        s.i(rVar, "<this>");
        s.i(typeTable, "typeTable");
        if (rVar.f0()) {
            return rVar.N();
        }
        if (rVar.g0()) {
            return typeTable.a(rVar.O());
        }
        return null;
    }

    public static final List<r> b(o50.c cVar, h typeTable) {
        s.i(cVar, "<this>");
        s.i(typeTable, "typeTable");
        List<r> listW0 = cVar.w0();
        if (listW0.isEmpty()) {
            listW0 = null;
        }
        if (listW0 == null) {
            List<Integer> listV0 = cVar.v0();
            s.h(listV0, "getContextReceiverTypeIdList(...)");
            listW0 = new ArrayList<>(u.y(listV0, 10));
            for (Integer num : listV0) {
                s.f(num);
                listW0.add(typeTable.a(num.intValue()));
            }
        }
        return listW0;
    }

    public static final List<r> c(o50.j jVar, h typeTable) {
        s.i(jVar, "<this>");
        s.i(typeTable, "typeTable");
        List<r> listK0 = jVar.k0();
        if (listK0.isEmpty()) {
            listK0 = null;
        }
        if (listK0 == null) {
            List<Integer> listJ0 = jVar.j0();
            s.h(listJ0, "getContextReceiverTypeIdList(...)");
            listK0 = new ArrayList<>(u.y(listJ0, 10));
            for (Integer num : listJ0) {
                s.f(num);
                listK0.add(typeTable.a(num.intValue()));
            }
        }
        return listK0;
    }

    public static final List<r> d(o oVar, h typeTable) {
        s.i(oVar, "<this>");
        s.i(typeTable, "typeTable");
        List<r> listU0 = oVar.u0();
        if (listU0.isEmpty()) {
            listU0 = null;
        }
        if (listU0 == null) {
            List<Integer> listT0 = oVar.t0();
            s.h(listT0, "getContextReceiverTypeIdList(...)");
            listU0 = new ArrayList<>(u.y(listT0, 10));
            for (Integer num : listT0) {
                s.f(num);
                listU0.add(typeTable.a(num.intValue()));
            }
        }
        return listU0;
    }

    public static final r e(o50.s sVar, h typeTable) {
        s.i(sVar, "<this>");
        s.i(typeTable, "typeTable");
        if (sVar.d0()) {
            r rVarT = sVar.T();
            s.h(rVarT, "getExpandedType(...)");
            return rVarT;
        }
        if (sVar.e0()) {
            return typeTable.a(sVar.U());
        }
        throw new IllegalStateException("No expandedType in ProtoBuf.TypeAlias");
    }

    public static final r f(r rVar, h typeTable) {
        s.i(rVar, "<this>");
        s.i(typeTable, "typeTable");
        if (rVar.k0()) {
            return rVar.X();
        }
        if (rVar.l0()) {
            return typeTable.a(rVar.Y());
        }
        return null;
    }

    public static final boolean g(o50.j jVar) {
        s.i(jVar, "<this>");
        return jVar.K0() || jVar.L0();
    }

    public static final boolean h(o oVar) {
        s.i(oVar, "<this>");
        return oVar.b1() || oVar.c1();
    }

    public static final r i(o50.c cVar, h typeTable) {
        s.i(cVar, "<this>");
        s.i(typeTable, "typeTable");
        if (cVar.g1()) {
            return cVar.I0();
        }
        if (cVar.h1()) {
            return typeTable.a(cVar.J0());
        }
        return null;
    }

    public static final r j(o50.i iVar, h typeTable) {
        s.i(iVar, "<this>");
        s.i(typeTable, "typeTable");
        if (iVar.M()) {
            return iVar.E();
        }
        if (iVar.N()) {
            return typeTable.a(iVar.F());
        }
        return null;
    }

    public static final r k(r rVar, h typeTable) {
        s.i(rVar, "<this>");
        s.i(typeTable, "typeTable");
        if (rVar.n0()) {
            return rVar.a0();
        }
        if (rVar.o0()) {
            return typeTable.a(rVar.b0());
        }
        return null;
    }

    public static final r l(o50.j jVar, h typeTable) {
        s.i(jVar, "<this>");
        s.i(typeTable, "typeTable");
        if (jVar.K0()) {
            return jVar.u0();
        }
        if (jVar.L0()) {
            return typeTable.a(jVar.v0());
        }
        return null;
    }

    public static final r m(o oVar, h typeTable) {
        s.i(oVar, "<this>");
        s.i(typeTable, "typeTable");
        if (oVar.b1()) {
            return oVar.K0();
        }
        if (oVar.c1()) {
            return typeTable.a(oVar.L0());
        }
        return null;
    }

    public static final r n(o50.j jVar, h typeTable) {
        s.i(jVar, "<this>");
        s.i(typeTable, "typeTable");
        if (jVar.M0()) {
            r rVarW0 = jVar.w0();
            s.h(rVarW0, "getReturnType(...)");
            return rVarW0;
        }
        if (jVar.N0()) {
            return typeTable.a(jVar.x0());
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Function");
    }

    public static final r o(o oVar, h typeTable) {
        s.i(oVar, "<this>");
        s.i(typeTable, "typeTable");
        if (oVar.d1()) {
            r rVarM0 = oVar.M0();
            s.h(rVarM0, "getReturnType(...)");
            return rVarM0;
        }
        if (oVar.e1()) {
            return typeTable.a(oVar.N0());
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Property");
    }

    public static final List<r> p(o50.c cVar, h typeTable) {
        s.i(cVar, "<this>");
        s.i(typeTable, "typeTable");
        List<r> listS0 = cVar.S0();
        if (listS0.isEmpty()) {
            listS0 = null;
        }
        if (listS0 == null) {
            List<Integer> listR0 = cVar.R0();
            s.h(listR0, "getSupertypeIdList(...)");
            listS0 = new ArrayList<>(u.y(listR0, 10));
            for (Integer num : listR0) {
                s.f(num);
                listS0.add(typeTable.a(num.intValue()));
            }
        }
        return listS0;
    }

    public static final r q(r.b bVar, h typeTable) {
        s.i(bVar, "<this>");
        s.i(typeTable, "typeTable");
        if (bVar.v()) {
            return bVar.s();
        }
        if (bVar.x()) {
            return typeTable.a(bVar.t());
        }
        return null;
    }

    public static final r r(v vVar, h typeTable) {
        s.i(vVar, "<this>");
        s.i(typeTable, "typeTable");
        if (vVar.W()) {
            r rVarP = vVar.P();
            s.h(rVarP, "getType(...)");
            return rVarP;
        }
        if (vVar.X()) {
            return typeTable.a(vVar.Q());
        }
        throw new IllegalStateException("No type in ProtoBuf.ValueParameter");
    }

    public static final r s(o50.s sVar, h typeTable) {
        s.i(sVar, "<this>");
        s.i(typeTable, "typeTable");
        if (sVar.h0()) {
            r rVarA0 = sVar.a0();
            s.h(rVarA0, "getUnderlyingType(...)");
            return rVarA0;
        }
        if (sVar.i0()) {
            return typeTable.a(sVar.b0());
        }
        throw new IllegalStateException("No underlyingType in ProtoBuf.TypeAlias");
    }

    public static final List<r> t(t tVar, h typeTable) {
        s.i(tVar, "<this>");
        s.i(typeTable, "typeTable");
        List<r> listO = tVar.O();
        if (listO.isEmpty()) {
            listO = null;
        }
        if (listO == null) {
            List<Integer> listN = tVar.N();
            s.h(listN, "getUpperBoundIdList(...)");
            listO = new ArrayList<>(u.y(listN, 10));
            for (Integer num : listN) {
                s.f(num);
                listO.add(typeTable.a(num.intValue()));
            }
        }
        return listO;
    }

    public static final r u(v vVar, h typeTable) {
        s.i(vVar, "<this>");
        s.i(typeTable, "typeTable");
        if (vVar.Y()) {
            return vVar.R();
        }
        if (vVar.Z()) {
            return typeTable.a(vVar.S());
        }
        return null;
    }
}
