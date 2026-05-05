package wo;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.IOException;

/* JADX INFO: compiled from: FactoryBasedEnumDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
class o extends c0<Object> implements uo.i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final ro.k f84464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final yo.l f84465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final ro.l<?> f84466g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final uo.w f84467h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final uo.u[] f84468i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final boolean f84469j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile transient vo.v f84470k;

    public o(Class<?> cls, yo.l lVar, ro.k kVar, uo.w wVar, uo.u[] uVarArr) {
        super(cls);
        this.f84465f = lVar;
        this.f84469j = true;
        this.f84464e = (kVar.z(String.class) || kVar.z(CharSequence.class)) ? null : kVar;
        this.f84466g = null;
        this.f84467h = wVar;
        this.f84468i = uVarArr;
    }

    private Throwable V0(Throwable th2, ro.g gVar) throws IOException {
        Throwable thF = ip.h.F(th2);
        ip.h.i0(thF);
        boolean z11 = gVar == null || gVar.t0(ro.h.WRAP_EXCEPTIONS);
        if (thF instanceof IOException) {
            if (!z11 || !(thF instanceof JacksonException)) {
                throw ((IOException) thF);
            }
        } else if (!z11) {
            ip.h.k0(thF);
        }
        return thF;
    }

    @Override // wo.c0
    public uo.w L0() {
        return this.f84467h;
    }

    protected final Object T0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, uo.u uVar) throws IOException {
        try {
            return uVar.k(gVar, gVar2);
        } catch (Exception e11) {
            return W0(e11, o(), uVar.getName(), gVar2);
        }
    }

    protected Object U0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, vo.v vVar) throws IOException {
        vo.y yVarE = vVar.e(gVar, gVar2, null);
        com.fasterxml.jackson.core.i iVarZ = gVar.z();
        while (iVarZ == com.fasterxml.jackson.core.i.FIELD_NAME) {
            String strU = gVar.u();
            gVar.p2();
            uo.u uVarD = vVar.d(strU);
            if (!yVarE.i(strU) || uVarD != null) {
                if (uVarD != null) {
                    yVarE.b(uVarD, T0(gVar, gVar2, uVarD));
                } else {
                    gVar.w2();
                }
            }
            iVarZ = gVar.p2();
        }
        return vVar.a(gVar2, yVarE);
    }

    protected Object W0(Throwable th2, Object obj, String str, ro.g gVar) throws IOException {
        throw JsonMappingException.t(V0(th2, gVar), obj, str);
    }

    @Override // uo.i
    public ro.l<?> a(ro.g gVar, ro.d dVar) throws JsonMappingException {
        ro.k kVar;
        return (this.f84466g == null && (kVar = this.f84464e) != null && this.f84468i == null) ? new o(this, (ro.l<?>) gVar.I(kVar, dVar)) : this;
    }

    @Override // ro.l
    public Object e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        String strB2;
        Object objE;
        ro.l<?> lVar = this.f84466g;
        if (lVar != null) {
            objE = lVar.e(gVar, gVar2);
        } else {
            if (!this.f84469j) {
                gVar.w2();
                try {
                    return this.f84465f.q();
                } catch (Exception e11) {
                    return gVar2.b0(this.f84370a, null, ip.h.l0(e11));
                }
            }
            if (this.f84468i != null) {
                if (gVar.l2()) {
                    vo.v vVarC = this.f84470k;
                    if (vVarC == null) {
                        vVarC = vo.v.c(gVar2, this.f84467h, this.f84468i, gVar2.u0(ro.q.ACCEPT_CASE_INSENSITIVE_PROPERTIES));
                        this.f84470k = vVarC;
                    }
                    gVar.p2();
                    return U0(gVar, gVar2, vVarC);
                }
                if (!this.f84467h.h()) {
                    ro.k kVarN0 = N0(gVar2);
                    gVar2.H0(kVarN0, "Input mismatch reading Enum %s: properties-based `@JsonCreator` (%s) expects JSON Object (JsonToken.START_OBJECT), got JsonToken.%s", ip.h.G(kVarN0), this.f84465f, gVar.z());
                }
            }
            com.fasterxml.jackson.core.i iVarZ = gVar.z();
            boolean z11 = iVarZ == com.fasterxml.jackson.core.i.START_ARRAY && gVar2.t0(ro.h.UNWRAP_SINGLE_VALUE_ARRAYS);
            if (z11) {
                iVarZ = gVar.p2();
            }
            if (iVarZ == null || !iVarZ.h()) {
                gVar.w2();
                strB2 = "";
            } else {
                strB2 = gVar.b2();
            }
            if (z11 && gVar.p2() != com.fasterxml.jackson.core.i.END_ARRAY) {
                O0(gVar, gVar2);
            }
            objE = strB2;
        }
        try {
            return this.f84465f.A(this.f84370a, objE);
        } catch (Exception e12) {
            Throwable thL0 = ip.h.l0(e12);
            if ((thL0 instanceof IllegalArgumentException) && gVar2.t0(ro.h.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
                return null;
            }
            return gVar2.b0(this.f84370a, objE, thL0);
        }
    }

    @Override // wo.c0, ro.l
    public Object g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, bp.e eVar) throws IOException {
        return eVar.c(gVar, gVar2);
    }

    @Override // ro.l
    public boolean p() {
        return true;
    }

    @Override // ro.l
    public hp.g q() {
        return hp.g.Enum;
    }

    @Override // ro.l
    public Boolean r(ro.f fVar) {
        return Boolean.FALSE;
    }

    public o(Class<?> cls, yo.l lVar) {
        super(cls);
        this.f84465f = lVar;
        this.f84469j = false;
        this.f84464e = null;
        this.f84466g = null;
        this.f84467h = null;
        this.f84468i = null;
    }

    protected o(o oVar, ro.l<?> lVar) {
        super(oVar.f84370a);
        this.f84464e = oVar.f84464e;
        this.f84465f = oVar.f84465f;
        this.f84469j = oVar.f84469j;
        this.f84467h = oVar.f84467h;
        this.f84468i = oVar.f84468i;
        this.f84466g = lVar;
    }
}
