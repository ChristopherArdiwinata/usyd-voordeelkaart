package uo;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.UnresolvedForwardReference;
import io.k0;
import io.n0;
import io.o0;
import java.io.IOException;
import java.io.Serializable;
import java.util.Map;
import uo.w;
import vo.z;
import yo.e0;

/* JADX INFO: compiled from: AbstractDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class a extends ro.l<Object> implements i, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final ro.k f76357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final vo.s f76358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final Map<String, u> f76359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected transient Map<String, u> f76360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final boolean f76361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final boolean f76362f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final boolean f76363g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final boolean f76364h;

    public a(e eVar, ro.c cVar, Map<String, u> map, Map<String, u> map2) {
        ro.k kVarZ = cVar.z();
        this.f76357a = kVarZ;
        this.f76358b = eVar.t();
        this.f76359c = map;
        this.f76360d = map2;
        Class<?> clsQ = kVarZ.q();
        this.f76361e = clsQ.isAssignableFrom(String.class);
        boolean z11 = true;
        this.f76362f = clsQ == Boolean.TYPE || clsQ.isAssignableFrom(Boolean.class);
        this.f76363g = clsQ == Integer.TYPE || clsQ.isAssignableFrom(Integer.class);
        if (clsQ != Double.TYPE && !clsQ.isAssignableFrom(Double.class)) {
            z11 = false;
        }
        this.f76364h = z11;
    }

    public static a v(ro.c cVar) {
        return new a(cVar);
    }

    @Override // uo.i
    public ro.l<?> a(ro.g gVar, ro.d dVar) throws JsonMappingException {
        yo.k kVarA;
        e0 e0VarD;
        k0<?> k0VarN;
        u uVar;
        ro.k kVar;
        ro.b bVarP = gVar.P();
        if (dVar == null || bVarP == null || (kVarA = dVar.a()) == null || (e0VarD = bVarP.D(kVarA)) == null) {
            return this.f76360d == null ? this : new a(this, this.f76358b, null);
        }
        o0 o0VarO = gVar.o(kVarA, e0VarD);
        e0 e0VarE = bVarP.E(kVarA, e0VarD);
        Class<? extends k0<?>> clsC = e0VarE.c();
        if (clsC == n0.class) {
            ro.w wVarD = e0VarE.d();
            Map<String, u> map = this.f76360d;
            u uVar2 = map == null ? null : map.get(wVarD.c());
            if (uVar2 == null) {
                gVar.q(this.f76357a, String.format("Invalid Object Id definition for %s: cannot find property with name %s", ip.h.Y(o()), ip.h.W(wVarD)));
            }
            ro.k type = uVar2.getType();
            k0VarN = new vo.w(e0VarE.f());
            kVar = type;
            uVar = uVar2;
        } else {
            o0VarO = gVar.o(kVarA, e0VarE);
            ro.k kVar2 = gVar.l().L(gVar.C(clsC), k0.class)[0];
            k0VarN = gVar.n(kVarA, e0VarE);
            uVar = null;
            kVar = kVar2;
        }
        return new a(this, vo.s.a(kVar, e0VarE.d(), k0VarN, gVar.N(kVar), uVar, o0VarO), null);
    }

    @Override // ro.l
    public Object e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        return gVar2.c0(this.f76357a.q(), new w.a(this.f76357a), gVar, "abstract types either need to be mapped to concrete types, have custom deserializer, or contain additional type information", new Object[0]);
    }

    @Override // ro.l
    public Object g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, bp.e eVar) throws IOException {
        com.fasterxml.jackson.core.i iVarZ;
        if (this.f76358b != null && (iVarZ = gVar.z()) != null) {
            if (iVarZ.h()) {
                return t(gVar, gVar2);
            }
            if (iVarZ == com.fasterxml.jackson.core.i.START_OBJECT) {
                iVarZ = gVar.p2();
            }
            if (iVarZ == com.fasterxml.jackson.core.i.FIELD_NAME && this.f76358b.e() && this.f76358b.d(gVar.u(), gVar)) {
                return t(gVar, gVar2);
            }
        }
        Object objU = u(gVar, gVar2);
        return objU != null ? objU : eVar.e(gVar, gVar2);
    }

    @Override // ro.l
    public u i(String str) {
        Map<String, u> map = this.f76359c;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    @Override // ro.l
    public vo.s n() {
        return this.f76358b;
    }

    @Override // ro.l
    public Class<?> o() {
        return this.f76357a.q();
    }

    @Override // ro.l
    public boolean p() {
        return true;
    }

    @Override // ro.l
    public hp.g q() {
        return hp.g.POJO;
    }

    @Override // ro.l
    public Boolean r(ro.f fVar) {
        return null;
    }

    protected Object t(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        Object objF = this.f76358b.f(gVar, gVar2);
        vo.s sVar = this.f76358b;
        z zVarM = gVar2.M(objF, sVar.f81465c, sVar.f81466d);
        Object objF2 = zVarM.f();
        if (objF2 != null) {
            return objF2;
        }
        throw new UnresolvedForwardReference(gVar, "Could not resolve Object Id [" + objF + "] -- unresolved forward-reference?", gVar.h0(), zVarM);
    }

    protected Object u(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        switch (gVar.A()) {
            case 6:
                if (this.f76361e) {
                    return gVar.R1();
                }
                return null;
            case 7:
                if (this.f76363g) {
                    return Integer.valueOf(gVar.C0());
                }
                return null;
            case 8:
                if (this.f76364h) {
                    return Double.valueOf(gVar.r0());
                }
                return null;
            case 9:
                if (this.f76362f) {
                    return Boolean.TRUE;
                }
                return null;
            case 10:
                if (this.f76362f) {
                    return Boolean.FALSE;
                }
                return null;
            default:
                return null;
        }
    }

    protected a(ro.c cVar) {
        ro.k kVarZ = cVar.z();
        this.f76357a = kVarZ;
        this.f76358b = null;
        this.f76359c = null;
        Class<?> clsQ = kVarZ.q();
        this.f76361e = clsQ.isAssignableFrom(String.class);
        boolean z11 = true;
        this.f76362f = clsQ == Boolean.TYPE || clsQ.isAssignableFrom(Boolean.class);
        this.f76363g = clsQ == Integer.TYPE || clsQ.isAssignableFrom(Integer.class);
        if (clsQ != Double.TYPE && !clsQ.isAssignableFrom(Double.class)) {
            z11 = false;
        }
        this.f76364h = z11;
    }

    protected a(a aVar, vo.s sVar, Map<String, u> map) {
        this.f76357a = aVar.f76357a;
        this.f76359c = aVar.f76359c;
        this.f76361e = aVar.f76361e;
        this.f76362f = aVar.f76362f;
        this.f76363g = aVar.f76363g;
        this.f76364h = aVar.f76364h;
        this.f76358b = sVar;
        this.f76360d = map;
    }
}
