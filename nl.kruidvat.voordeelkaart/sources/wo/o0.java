package wo;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: UntypedObjectDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public class o0 extends c0<Object> implements uo.s, uo.i {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected static final Object[] f84471l = new Object[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected ro.l<Object> f84472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected ro.l<Object> f84473f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected ro.l<Object> f84474g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected ro.l<Object> f84475h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected ro.k f84476i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected ro.k f84477j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final boolean f84478k;

    @Deprecated
    public o0() {
        this((ro.k) null, (ro.k) null);
    }

    private void W0(Map<String, Object> map, String str, Object obj, Object obj2) {
        if (obj instanceof List) {
            ((List) obj).add(obj2);
            map.put(str, obj);
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(obj);
            arrayList.add(obj2);
            map.put(str, arrayList);
        }
    }

    protected ro.l<Object> T0(ro.l<Object> lVar) {
        if (ip.h.P(lVar)) {
            return null;
        }
        return lVar;
    }

    protected ro.l<Object> U0(ro.g gVar, ro.k kVar) throws JsonMappingException {
        return gVar.L(kVar);
    }

    protected Object V0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Map<String, Object> map, String str, Object obj, Object obj2, String str2) throws IOException {
        boolean zS0 = gVar2.s0(com.fasterxml.jackson.core.m.DUPLICATE_PROPERTIES);
        if (zS0) {
            W0(map, str, obj, obj2);
        }
        while (str2 != null) {
            gVar.p2();
            Object objE = e(gVar, gVar2);
            Object objPut = map.put(str2, objE);
            if (objPut != null && zS0) {
                W0(map, str, objPut, objE);
            }
            str2 = gVar.n2();
        }
        return map;
    }

    protected Object X0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
        com.fasterxml.jackson.core.i iVar = com.fasterxml.jackson.core.i.END_ARRAY;
        int i11 = 2;
        if (iVarP2 == iVar) {
            return new ArrayList(2);
        }
        Object objE = e(gVar, gVar2);
        if (gVar.p2() == iVar) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(objE);
            return arrayList;
        }
        Object objE2 = e(gVar, gVar2);
        if (gVar.p2() == iVar) {
            ArrayList arrayList2 = new ArrayList(2);
            arrayList2.add(objE);
            arrayList2.add(objE2);
            return arrayList2;
        }
        ip.v vVarX0 = gVar2.x0();
        Object[] objArrI = vVarX0.i();
        objArrI[0] = objE;
        objArrI[1] = objE2;
        int i12 = 2;
        while (true) {
            Object objE3 = e(gVar, gVar2);
            i11++;
            if (i12 >= objArrI.length) {
                objArrI = vVarX0.c(objArrI);
                i12 = 0;
            }
            int i13 = i12 + 1;
            objArrI[i12] = objE3;
            if (gVar.p2() == com.fasterxml.jackson.core.i.END_ARRAY) {
                ArrayList arrayList3 = new ArrayList(i11);
                vVarX0.e(objArrI, i13, arrayList3);
                gVar2.Q0(vVarX0);
                return arrayList3;
            }
            i12 = i13;
        }
    }

    protected Object Y0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Collection<Object> collection) throws IOException {
        while (gVar.p2() != com.fasterxml.jackson.core.i.END_ARRAY) {
            collection.add(e(gVar, gVar2));
        }
        return collection;
    }

    protected Object[] Z0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        if (gVar.p2() == com.fasterxml.jackson.core.i.END_ARRAY) {
            return f84471l;
        }
        ip.v vVarX0 = gVar2.x0();
        Object[] objArrI = vVarX0.i();
        int i11 = 0;
        while (true) {
            Object objE = e(gVar, gVar2);
            if (i11 >= objArrI.length) {
                objArrI = vVarX0.c(objArrI);
                i11 = 0;
            }
            int i12 = i11 + 1;
            objArrI[i11] = objE;
            if (gVar.p2() == com.fasterxml.jackson.core.i.END_ARRAY) {
                Object[] objArrF = vVarX0.f(objArrI, i12);
                gVar2.Q0(vVarX0);
                return objArrF;
            }
            i11 = i12;
        }
    }

    @Override // uo.i
    public ro.l<?> a(ro.g gVar, ro.d dVar) throws JsonMappingException {
        boolean z11 = dVar == null && Boolean.FALSE.equals(gVar.k().P(Object.class));
        return (this.f84474g == null && this.f84475h == null && this.f84472e == null && this.f84473f == null && getClass() == o0.class) ? p0.W0(z11) : z11 != this.f84478k ? new o0(this, z11) : this;
    }

    protected Object a1(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        String strU;
        com.fasterxml.jackson.core.i iVarZ = gVar.z();
        if (iVarZ == com.fasterxml.jackson.core.i.START_OBJECT) {
            strU = gVar.n2();
        } else if (iVarZ == com.fasterxml.jackson.core.i.FIELD_NAME) {
            strU = gVar.u();
        } else {
            if (iVarZ != com.fasterxml.jackson.core.i.END_OBJECT) {
                return gVar2.g0(o(), gVar);
            }
            strU = null;
        }
        String str = strU;
        if (str == null) {
            return new LinkedHashMap(2);
        }
        gVar.p2();
        Object objE = e(gVar, gVar2);
        String strN2 = gVar.n2();
        if (strN2 == null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(2);
            linkedHashMap.put(str, objE);
            return linkedHashMap;
        }
        gVar.p2();
        Object objE2 = e(gVar, gVar2);
        String strN22 = gVar.n2();
        if (strN22 == null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(4);
            linkedHashMap2.put(str, objE);
            return linkedHashMap2.put(strN2, objE2) != null ? V0(gVar, gVar2, linkedHashMap2, str, objE, objE2, strN22) : linkedHashMap2;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put(str, objE);
        if (linkedHashMap3.put(strN2, objE2) != null) {
            return V0(gVar, gVar2, linkedHashMap3, str, objE, objE2, strN22);
        }
        do {
            gVar.p2();
            Object objE3 = e(gVar, gVar2);
            Object objPut = linkedHashMap3.put(strN22, objE3);
            if (objPut != null) {
                return V0(gVar, gVar2, linkedHashMap3, strN22, objPut, objE3, gVar.n2());
            }
            strN22 = gVar.n2();
        } while (strN22 != null);
        return linkedHashMap3;
    }

    protected Object b1(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Map<Object, Object> map) throws IOException {
        com.fasterxml.jackson.core.i iVarZ = gVar.z();
        if (iVarZ == com.fasterxml.jackson.core.i.START_OBJECT) {
            iVarZ = gVar.p2();
        }
        if (iVarZ == com.fasterxml.jackson.core.i.END_OBJECT) {
            return map;
        }
        String strU = gVar.u();
        do {
            gVar.p2();
            Object obj = map.get(strU);
            Object objF = obj != null ? f(gVar, gVar2, obj) : e(gVar, gVar2);
            if (objF != obj) {
                map.put(strU, objF);
            }
            strU = gVar.n2();
        } while (strU != null);
        return map;
    }

    @Override // uo.s
    public void c(ro.g gVar) throws JsonMappingException {
        ro.k kVarC = gVar.C(Object.class);
        ro.k kVarC2 = gVar.C(String.class);
        hp.p pVarL = gVar.l();
        ro.k kVar = this.f84476i;
        if (kVar == null) {
            this.f84473f = T0(U0(gVar, pVarL.A(List.class, kVarC)));
        } else {
            this.f84473f = U0(gVar, kVar);
        }
        ro.k kVar2 = this.f84477j;
        if (kVar2 == null) {
            this.f84472e = T0(U0(gVar, pVarL.E(Map.class, kVarC2, kVarC)));
        } else {
            this.f84472e = U0(gVar, kVar2);
        }
        this.f84474g = T0(U0(gVar, kVarC2));
        this.f84475h = T0(U0(gVar, pVarL.I(Number.class)));
        ro.k kVarP = hp.p.P();
        this.f84472e = gVar.f0(this.f84472e, null, kVarP);
        this.f84473f = gVar.f0(this.f84473f, null, kVarP);
        this.f84474g = gVar.f0(this.f84474g, null, kVarP);
        this.f84475h = gVar.f0(this.f84475h, null, kVarP);
    }

    @Override // ro.l
    public Object e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        switch (gVar.A()) {
            case 1:
            case 2:
            case 5:
                ro.l<Object> lVar = this.f84472e;
                return lVar != null ? lVar.e(gVar, gVar2) : a1(gVar, gVar2);
            case 3:
                if (gVar2.t0(ro.h.USE_JAVA_ARRAY_FOR_JSON_ARRAY)) {
                    return Z0(gVar, gVar2);
                }
                ro.l<Object> lVar2 = this.f84473f;
                return lVar2 != null ? lVar2.e(gVar, gVar2) : X0(gVar, gVar2);
            case 4:
            default:
                return gVar2.g0(Object.class, gVar);
            case 6:
                ro.l<Object> lVar3 = this.f84474g;
                return lVar3 != null ? lVar3.e(gVar, gVar2) : gVar.R1();
            case 7:
                ro.l<Object> lVar4 = this.f84475h;
                return lVar4 != null ? lVar4.e(gVar, gVar2) : gVar2.q0(c0.f84368c) ? I(gVar, gVar2) : gVar.T0();
            case 8:
                ro.l<Object> lVar5 = this.f84475h;
                return lVar5 != null ? lVar5.e(gVar, gVar2) : gVar2.t0(ro.h.USE_BIG_DECIMAL_FOR_FLOATS) ? gVar.p0() : gVar.T0();
            case 9:
                return Boolean.TRUE;
            case 10:
                return Boolean.FALSE;
            case 11:
                return null;
            case 12:
                return gVar.v0();
        }
    }

    @Override // ro.l
    public Object f(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException {
        if (this.f84478k) {
            return e(gVar, gVar2);
        }
        switch (gVar.A()) {
            case 1:
            case 2:
            case 5:
                ro.l<Object> lVar = this.f84472e;
                if (lVar == null) {
                    if (!(obj instanceof Map)) {
                    }
                }
                break;
            case 3:
                ro.l<Object> lVar2 = this.f84473f;
                if (lVar2 == null) {
                    if (!(obj instanceof Collection)) {
                        if (!gVar2.t0(ro.h.USE_JAVA_ARRAY_FOR_JSON_ARRAY)) {
                        }
                    }
                }
                break;
            case 6:
                ro.l<Object> lVar3 = this.f84474g;
                if (lVar3 == null) {
                }
                break;
            case 7:
                ro.l<Object> lVar4 = this.f84475h;
                if (lVar4 == null) {
                    if (!gVar2.q0(c0.f84368c)) {
                    }
                }
                break;
            case 8:
                ro.l<Object> lVar5 = this.f84475h;
                if (lVar5 == null) {
                    if (!gVar2.t0(ro.h.USE_BIG_DECIMAL_FOR_FLOATS)) {
                    }
                }
                break;
        }
        return e(gVar, gVar2);
    }

    @Override // wo.c0, ro.l
    public Object g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, bp.e eVar) throws IOException {
        int iA = gVar.A();
        if (iA != 1 && iA != 3) {
            switch (iA) {
                case 5:
                    break;
                case 6:
                    ro.l<Object> lVar = this.f84474g;
                    return lVar != null ? lVar.e(gVar, gVar2) : gVar.R1();
                case 7:
                    ro.l<Object> lVar2 = this.f84475h;
                    return lVar2 != null ? lVar2.e(gVar, gVar2) : gVar2.q0(c0.f84368c) ? I(gVar, gVar2) : gVar.T0();
                case 8:
                    ro.l<Object> lVar3 = this.f84475h;
                    return lVar3 != null ? lVar3.e(gVar, gVar2) : gVar2.t0(ro.h.USE_BIG_DECIMAL_FOR_FLOATS) ? gVar.p0() : gVar.T0();
                case 9:
                    return Boolean.TRUE;
                case 10:
                    return Boolean.FALSE;
                case 11:
                    return null;
                case 12:
                    return gVar.v0();
                default:
                    return gVar2.g0(Object.class, gVar);
            }
        }
        return eVar.c(gVar, gVar2);
    }

    @Override // ro.l
    public boolean p() {
        return true;
    }

    @Override // ro.l
    public hp.g q() {
        return hp.g.Untyped;
    }

    @Override // ro.l
    public Boolean r(ro.f fVar) {
        return null;
    }

    public o0(ro.k kVar, ro.k kVar2) {
        super((Class<?>) Object.class);
        this.f84476i = kVar;
        this.f84477j = kVar2;
        this.f84478k = false;
    }

    protected o0(o0 o0Var, boolean z11) {
        super((Class<?>) Object.class);
        this.f84472e = o0Var.f84472e;
        this.f84473f = o0Var.f84473f;
        this.f84474g = o0Var.f84474g;
        this.f84475h = o0Var.f84475h;
        this.f84476i = o0Var.f84476i;
        this.f84477j = o0Var.f84477j;
        this.f84478k = z11;
    }
}
