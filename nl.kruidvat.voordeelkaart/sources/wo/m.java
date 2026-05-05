package wo;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.IOException;
import java.util.EnumMap;

/* JADX INFO: compiled from: EnumMapDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class m extends j<EnumMap<?, ?>> implements uo.i, uo.s {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final Class<?> f84451i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected ro.p f84452j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected ro.l<Object> f84453k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final bp.e f84454l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final uo.w f84455m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected ro.l<Object> f84456n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected vo.v f84457o;

    public m(ro.k kVar, uo.w wVar, ro.p pVar, ro.l<?> lVar, bp.e eVar, uo.r rVar) {
        super(kVar, rVar, (Boolean) null);
        this.f84451i = kVar.p().q();
        this.f84452j = pVar;
        this.f84453k = lVar;
        this.f84454l = eVar;
        this.f84455m = wVar;
    }

    @Override // wo.c0
    public uo.w L0() {
        return this.f84455m;
    }

    @Override // wo.j
    public ro.l<Object> T0() {
        return this.f84453k;
    }

    public EnumMap<?, ?> V0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        Object objE;
        vo.v vVar = this.f84457o;
        vo.y yVarE = vVar.e(gVar, gVar2, null);
        String strN2 = gVar.l2() ? gVar.n2() : gVar.f2(com.fasterxml.jackson.core.i.FIELD_NAME) ? gVar.u() : null;
        while (strN2 != null) {
            com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
            uo.u uVarD = vVar.d(strN2);
            if (uVarD == null) {
                Enum r52 = (Enum) this.f84452j.a(strN2, gVar2);
                if (r52 != null) {
                    try {
                        if (iVarP2 != com.fasterxml.jackson.core.i.VALUE_NULL) {
                            bp.e eVar = this.f84454l;
                            objE = eVar == null ? this.f84453k.e(gVar, gVar2) : this.f84453k.g(gVar, gVar2, eVar);
                        } else if (!this.f84429g) {
                            objE = this.f84428f.d(gVar2);
                        }
                        yVarE.d(r52, objE);
                    } catch (Exception e11) {
                        U0(gVar2, e11, this.f84427e.q(), strN2);
                        return null;
                    }
                } else {
                    if (!gVar2.t0(ro.h.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
                        return (EnumMap) gVar2.p0(this.f84451i, strN2, "value not one of declared Enum instance names for %s", this.f84427e.p());
                    }
                    gVar.p2();
                    gVar.w2();
                }
            } else if (yVarE.b(uVarD, uVarD.k(gVar, gVar2))) {
                gVar.p2();
                try {
                    return f(gVar, gVar2, (EnumMap) vVar.a(gVar2, yVarE));
                } catch (Exception e12) {
                    return (EnumMap) U0(gVar2, e12, this.f84427e.q(), strN2);
                }
            }
            strN2 = gVar.n2();
        }
        try {
            return (EnumMap) vVar.a(gVar2, yVarE);
        } catch (Exception e13) {
            U0(gVar2, e13, this.f84427e.q(), strN2);
            return null;
        }
    }

    protected EnumMap<?, ?> W0(ro.g gVar) throws JsonMappingException {
        uo.w wVar = this.f84455m;
        if (wVar == null) {
            return new EnumMap<>(this.f84451i);
        }
        try {
            try {
                return !wVar.j() ? (EnumMap) gVar.c0(o(), L0(), null, "no default constructor found", new Object[0]) : (EnumMap) this.f84455m.y(gVar);
            } catch (IOException e11) {
                e = e11;
            }
        } catch (IOException e12) {
            e = e12;
        }
        return (EnumMap) ip.h.h0(gVar, e);
    }

    @Override // ro.l
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public EnumMap<?, ?> e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        if (this.f84457o != null) {
            return V0(gVar, gVar2);
        }
        ro.l<Object> lVar = this.f84456n;
        if (lVar != null) {
            return (EnumMap) this.f84455m.A(gVar2, lVar.e(gVar, gVar2));
        }
        int iA = gVar.A();
        if (iA != 1 && iA != 2) {
            if (iA == 3) {
                return L(gVar, gVar2);
            }
            if (iA != 5) {
                return iA != 6 ? (EnumMap) gVar2.i0(N0(gVar2), gVar) : N(gVar, gVar2);
            }
        }
        return f(gVar, gVar2, W0(gVar2));
    }

    @Override // ro.l
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public EnumMap<?, ?> f(com.fasterxml.jackson.core.g gVar, ro.g gVar2, EnumMap enumMap) throws IOException {
        String strU;
        Object objE;
        gVar.u2(enumMap);
        ro.l<Object> lVar = this.f84453k;
        bp.e eVar = this.f84454l;
        if (gVar.l2()) {
            strU = gVar.n2();
        } else {
            com.fasterxml.jackson.core.i iVarZ = gVar.z();
            com.fasterxml.jackson.core.i iVar = com.fasterxml.jackson.core.i.FIELD_NAME;
            if (iVarZ != iVar) {
                if (iVarZ != com.fasterxml.jackson.core.i.END_OBJECT) {
                    gVar2.P0(this, iVar, null, new Object[0]);
                }
                return enumMap;
            }
            strU = gVar.u();
        }
        while (strU != null) {
            Enum r32 = (Enum) this.f84452j.a(strU, gVar2);
            com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
            if (r32 != null) {
                try {
                    if (iVarP2 != com.fasterxml.jackson.core.i.VALUE_NULL) {
                        objE = eVar == null ? lVar.e(gVar, gVar2) : lVar.g(gVar, gVar2, eVar);
                    } else if (!this.f84429g) {
                        objE = this.f84428f.d(gVar2);
                    }
                    enumMap.put(r32, objE);
                } catch (Exception e11) {
                    return (EnumMap) U0(gVar2, e11, enumMap, strU);
                }
            } else {
                if (!gVar2.t0(ro.h.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
                    return (EnumMap) gVar2.p0(this.f84451i, strU, "value not one of declared Enum instance names for %s", this.f84427e.p());
                }
                gVar.w2();
            }
            strU = gVar.n2();
        }
        return enumMap;
    }

    public m Z0(ro.p pVar, ro.l<?> lVar, bp.e eVar, uo.r rVar) {
        return (pVar == this.f84452j && rVar == this.f84428f && lVar == this.f84453k && eVar == this.f84454l) ? this : new m(this, pVar, lVar, eVar, rVar);
    }

    @Override // uo.i
    public ro.l<?> a(ro.g gVar, ro.d dVar) throws JsonMappingException {
        ro.p pVarK = this.f84452j;
        if (pVarK == null) {
            pVarK = gVar.K(this.f84427e.p(), dVar);
        }
        ro.l<?> lVar = this.f84453k;
        ro.k kVarK = this.f84427e.k();
        ro.l<?> lVarI = lVar == null ? gVar.I(kVarK, dVar) : gVar.f0(lVar, dVar, kVarK);
        bp.e eVarG = this.f84454l;
        if (eVarG != null) {
            eVarG = eVarG.g(dVar);
        }
        return Z0(pVarK, lVarI, eVarG, E0(gVar, dVar, lVarI));
    }

    @Override // uo.s
    public void c(ro.g gVar) throws JsonMappingException {
        uo.w wVar = this.f84455m;
        if (wVar != null) {
            if (wVar.k()) {
                ro.k kVarF = this.f84455m.F(gVar.k());
                if (kVarF == null) {
                    ro.k kVar = this.f84427e;
                    gVar.q(kVar, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingDelegate()', but null for 'getDelegateType()'", kVar, this.f84455m.getClass().getName()));
                }
                this.f84456n = H0(gVar, kVarF, null);
                return;
            }
            if (!this.f84455m.i()) {
                if (this.f84455m.g()) {
                    this.f84457o = vo.v.c(gVar, this.f84455m, this.f84455m.G(gVar.k()), gVar.u0(ro.q.ACCEPT_CASE_INSENSITIVE_PROPERTIES));
                    return;
                }
                return;
            }
            ro.k kVarC = this.f84455m.C(gVar.k());
            if (kVarC == null) {
                ro.k kVar2 = this.f84427e;
                gVar.q(kVar2, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingArrayDelegate()', but null for 'getArrayDelegateType()'", kVar2, this.f84455m.getClass().getName()));
            }
            this.f84456n = H0(gVar, kVarC, null);
        }
    }

    @Override // wo.c0, ro.l
    public Object g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, bp.e eVar) throws IOException {
        return eVar.e(gVar, gVar2);
    }

    @Override // wo.j, ro.l
    public Object k(ro.g gVar) throws JsonMappingException {
        return W0(gVar);
    }

    @Override // ro.l
    public boolean p() {
        return this.f84453k == null && this.f84452j == null && this.f84454l == null;
    }

    @Override // ro.l
    public hp.g q() {
        return hp.g.Map;
    }

    protected m(m mVar, ro.p pVar, ro.l<?> lVar, bp.e eVar, uo.r rVar) {
        super(mVar, rVar, mVar.f84430h);
        this.f84451i = mVar.f84451i;
        this.f84452j = pVar;
        this.f84453k = lVar;
        this.f84454l = eVar;
        this.f84455m = mVar.f84455m;
        this.f84456n = mVar.f84456n;
        this.f84457o = mVar.f84457o;
    }
}
