package ro;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import com.fasterxml.jackson.databind.exc.InvalidTypeIdException;
import io.k;
import io.k0;
import io.r;
import java.io.IOException;
import java.text.DateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: SerializerProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a0 extends e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final o<Object> f66088m = new fp.c("Null key for a Map not allowed in JSON (use a converting NullKeySerializer?)");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected static final o<Object> f66089n = new fp.q();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final y f66090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Class<?> f66091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final ep.q f66092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final ep.p f66093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient to.j f66094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected o<Object> f66095f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected o<Object> f66096g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected o<Object> f66097h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected o<Object> f66098i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final fp.m f66099j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected DateFormat f66100k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final boolean f66101l;

    public a0() {
        this.f66095f = f66089n;
        this.f66097h = gp.v.f32905c;
        this.f66098i = f66088m;
        this.f66090a = null;
        this.f66092c = null;
        this.f66093d = new ep.p();
        this.f66099j = null;
        this.f66091b = null;
        this.f66094e = null;
        this.f66101l = true;
    }

    public final boolean A() {
        return this.f66090a.b();
    }

    public k B(k kVar, Class<?> cls) throws IllegalArgumentException {
        return kVar.z(cls) ? kVar : k().A().H(kVar, cls, true);
    }

    public void C(long j11, com.fasterxml.jackson.core.e eVar) throws IOException {
        if (n0(z.WRITE_DATE_KEYS_AS_TIMESTAMPS)) {
            eVar.U1(String.valueOf(j11));
        } else {
            eVar.U1(v().format(new Date(j11)));
        }
    }

    public void D(Date date, com.fasterxml.jackson.core.e eVar) throws IOException {
        if (n0(z.WRITE_DATE_KEYS_AS_TIMESTAMPS)) {
            eVar.U1(String.valueOf(date.getTime()));
        } else {
            eVar.U1(v().format(date));
        }
    }

    public final void E(Date date, com.fasterxml.jackson.core.e eVar) throws IOException {
        if (n0(z.WRITE_DATES_AS_TIMESTAMPS)) {
            eVar.Z1(date.getTime());
        } else {
            eVar.v2(v().format(date));
        }
    }

    public final void F(com.fasterxml.jackson.core.e eVar) throws IOException {
        if (this.f66101l) {
            eVar.V1();
        } else {
            this.f66097h.f(null, eVar, this);
        }
    }

    public final void G(Object obj, com.fasterxml.jackson.core.e eVar) throws IOException {
        if (obj != null) {
            Q(obj.getClass(), true, null).f(obj, eVar, this);
        } else if (this.f66101l) {
            eVar.V1();
        } else {
            this.f66097h.f(null, eVar, this);
        }
    }

    public o<Object> H(Class<?> cls, d dVar) throws JsonMappingException {
        o<Object> oVarF = this.f66099j.f(cls);
        return (oVarF == null && (oVarF = this.f66093d.i(cls)) == null && (oVarF = this.f66093d.j(this.f66090a.e(cls))) == null && (oVarF = s(cls)) == null) ? h0(cls) : j0(oVarF, dVar);
    }

    public o<Object> I(k kVar, d dVar) throws JsonMappingException {
        o<Object> oVarG = this.f66099j.g(kVar);
        return (oVarG == null && (oVarG = this.f66093d.j(kVar)) == null && (oVarG = t(kVar)) == null) ? h0(kVar.q()) : j0(oVarG, dVar);
    }

    public o<Object> J(Class<?> cls, d dVar) throws JsonMappingException {
        return K(this.f66090a.e(cls), dVar);
    }

    public o<Object> K(k kVar, d dVar) throws JsonMappingException {
        return x(this.f66092c.a(this, kVar, this.f66096g), dVar);
    }

    public o<Object> L(k kVar, d dVar) throws JsonMappingException {
        return this.f66098i;
    }

    public o<Object> M(d dVar) throws JsonMappingException {
        return this.f66097h;
    }

    public abstract fp.u N(Object obj, k0<?> k0Var);

    public o<Object> O(Class<?> cls, d dVar) throws JsonMappingException {
        o<Object> oVarF = this.f66099j.f(cls);
        return (oVarF == null && (oVarF = this.f66093d.i(cls)) == null && (oVarF = this.f66093d.j(this.f66090a.e(cls))) == null && (oVarF = s(cls)) == null) ? h0(cls) : i0(oVarF, dVar);
    }

    public o<Object> P(k kVar, d dVar) throws JsonMappingException {
        o<Object> oVarG = this.f66099j.g(kVar);
        return (oVarG == null && (oVarG = this.f66093d.j(kVar)) == null && (oVarG = t(kVar)) == null) ? h0(kVar.q()) : i0(oVarG, dVar);
    }

    public o<Object> Q(Class<?> cls, boolean z11, d dVar) throws JsonMappingException {
        o<Object> oVarD = this.f66099j.d(cls);
        if (oVarD != null) {
            return oVarD;
        }
        o<Object> oVarG = this.f66093d.g(cls);
        if (oVarG != null) {
            return oVarG;
        }
        o<Object> oVarT = T(cls, dVar);
        ep.q qVar = this.f66092c;
        y yVar = this.f66090a;
        bp.h hVarC = qVar.c(yVar, yVar.e(cls));
        if (hVarC != null) {
            oVarT = new fp.p(hVarC.a(dVar), oVarT);
        }
        if (z11) {
            this.f66093d.d(cls, oVarT);
        }
        return oVarT;
    }

    public o<Object> R(k kVar, boolean z11, d dVar) throws JsonMappingException {
        o<Object> oVarE = this.f66099j.e(kVar);
        if (oVarE != null) {
            return oVarE;
        }
        o<Object> oVarH = this.f66093d.h(kVar);
        if (oVarH != null) {
            return oVarH;
        }
        o<Object> oVarV = V(kVar, dVar);
        bp.h hVarC = this.f66092c.c(this.f66090a, kVar);
        if (hVarC != null) {
            oVarV = new fp.p(hVarC.a(dVar), oVarV);
        }
        if (z11) {
            this.f66093d.e(kVar, oVarV);
        }
        return oVarV;
    }

    public o<Object> S(Class<?> cls) throws JsonMappingException {
        o<Object> oVarF = this.f66099j.f(cls);
        return (oVarF == null && (oVarF = this.f66093d.i(cls)) == null && (oVarF = this.f66093d.j(this.f66090a.e(cls))) == null && (oVarF = s(cls)) == null) ? h0(cls) : oVarF;
    }

    public o<Object> T(Class<?> cls, d dVar) throws JsonMappingException {
        o<Object> oVarF = this.f66099j.f(cls);
        return (oVarF == null && (oVarF = this.f66093d.i(cls)) == null && (oVarF = this.f66093d.j(this.f66090a.e(cls))) == null && (oVarF = s(cls)) == null) ? h0(cls) : j0(oVarF, dVar);
    }

    public o<Object> U(k kVar) throws JsonMappingException {
        o<Object> oVarG = this.f66099j.g(kVar);
        return (oVarG == null && (oVarG = this.f66093d.j(kVar)) == null && (oVarG = t(kVar)) == null) ? h0(kVar.q()) : oVarG;
    }

    public o<Object> V(k kVar, d dVar) throws JsonMappingException {
        if (kVar == null) {
            t0("Null passed for `valueType` of `findValueSerializer()`", new Object[0]);
        }
        o<Object> oVarG = this.f66099j.g(kVar);
        return (oVarG == null && (oVarG = this.f66093d.j(kVar)) == null && (oVarG = t(kVar)) == null) ? h0(kVar.q()) : j0(oVarG, dVar);
    }

    public final Class<?> W() {
        return this.f66091b;
    }

    public final b X() {
        return this.f66090a.g();
    }

    public Object Y(Object obj) {
        return this.f66094e.a(obj);
    }

    @Override // ro.e
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public final y k() {
        return this.f66090a;
    }

    public o<Object> a0() {
        return this.f66097h;
    }

    public final k.d b0(Class<?> cls) {
        return this.f66090a.o(cls);
    }

    public final r.b c0(Class<?> cls) {
        return this.f66090a.p(cls);
    }

    public final ep.k d0() {
        this.f66090a.c0();
        return null;
    }

    public abstract com.fasterxml.jackson.core.e e0();

    public Locale f0() {
        return this.f66090a.v();
    }

    public TimeZone g0() {
        return this.f66090a.z();
    }

    public o<Object> h0(Class<?> cls) {
        return cls == Object.class ? this.f66095f : new fp.q(cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public o<?> i0(o<?> oVar, d dVar) throws JsonMappingException {
        return (oVar == 0 || !(oVar instanceof ep.i)) ? oVar : ((ep.i) oVar).a(this, dVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public o<?> j0(o<?> oVar, d dVar) throws JsonMappingException {
        return (oVar == 0 || !(oVar instanceof ep.i)) ? oVar : ((ep.i) oVar).a(this, dVar);
    }

    public abstract Object k0(yo.u uVar, Class<?> cls) throws JsonMappingException;

    @Override // ro.e
    public final hp.p l() {
        return this.f66090a.A();
    }

    public abstract boolean l0(Object obj) throws JsonMappingException;

    @Override // ro.e
    public JsonMappingException m(k kVar, String str, String str2) {
        return InvalidTypeIdException.y(null, a(String.format("Could not resolve type id '%s' as a subtype of %s", str, ip.h.G(kVar)), str2), kVar, str);
    }

    public final boolean m0(q qVar) {
        return this.f66090a.E(qVar);
    }

    public final boolean n0(z zVar) {
        return this.f66090a.f0(zVar);
    }

    public final boolean o0(to.k kVar) {
        return this.f66090a.F(kVar);
    }

    @Deprecated
    public JsonMappingException p0(String str, Object... objArr) {
        return JsonMappingException.i(e0(), b(str, objArr));
    }

    @Override // ro.e
    public <T> T q(k kVar, String str) throws JsonMappingException {
        throw InvalidDefinitionException.v(e0(), str, kVar);
    }

    public <T> T q0(Class<?> cls, String str, Throwable th2) throws JsonMappingException {
        throw InvalidDefinitionException.v(e0(), str, i(cls)).q(th2);
    }

    public <T> T r0(c cVar, yo.u uVar, String str, Object... objArr) throws JsonMappingException {
        throw InvalidDefinitionException.u(e0(), String.format("Invalid definition for property %s (of type %s): %s", uVar != null ? c(uVar.getName()) : "N/A", cVar != null ? ip.h.Y(cVar.q()) : "N/A", b(str, objArr)), cVar, uVar);
    }

    protected o<Object> s(Class<?> cls) throws JsonMappingException {
        o<Object> oVarU;
        k kVarE = this.f66090a.e(cls);
        try {
            oVarU = u(kVarE);
        } catch (IllegalArgumentException e11) {
            q(kVarE, ip.h.o(e11));
            oVarU = null;
        }
        if (oVarU != null) {
            this.f66093d.b(cls, kVarE, oVarU, this);
        }
        return oVarU;
    }

    public <T> T s0(c cVar, String str, Object... objArr) throws JsonMappingException {
        throw InvalidDefinitionException.u(e0(), String.format("Invalid type definition for type %s: %s", cVar != null ? ip.h.Y(cVar.q()) : "N/A", b(str, objArr)), cVar, null);
    }

    protected o<Object> t(k kVar) throws JsonMappingException {
        o<Object> oVarU;
        try {
            oVarU = u(kVar);
        } catch (IllegalArgumentException e11) {
            u0(e11, ip.h.o(e11), new Object[0]);
            oVarU = null;
        }
        if (oVarU != null) {
            this.f66093d.c(kVar, oVarU, this);
        }
        return oVarU;
    }

    public void t0(String str, Object... objArr) throws JsonMappingException {
        throw p0(str, objArr);
    }

    protected o<Object> u(k kVar) throws JsonMappingException {
        return this.f66092c.b(this, kVar);
    }

    public void u0(Throwable th2, String str, Object... objArr) throws JsonMappingException {
        throw JsonMappingException.j(e0(), b(str, objArr), th2);
    }

    protected final DateFormat v() {
        DateFormat dateFormat = this.f66100k;
        if (dateFormat != null) {
            return dateFormat;
        }
        DateFormat dateFormat2 = (DateFormat) this.f66090a.k().clone();
        this.f66100k = dateFormat2;
        return dateFormat2;
    }

    public abstract o<Object> v0(yo.b bVar, Object obj) throws JsonMappingException;

    public a0 w0(Object obj, Object obj2) {
        this.f66094e = this.f66094e.c(obj, obj2);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected o<Object> x(o<?> oVar, d dVar) throws JsonMappingException {
        if (oVar instanceof ep.o) {
            ((ep.o) oVar).b(this);
        }
        return j0(oVar, dVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected o<Object> y(o<?> oVar) throws JsonMappingException {
        if (oVar instanceof ep.o) {
            ((ep.o) oVar).b(this);
        }
        return oVar;
    }

    protected void z(Object obj, k kVar) throws IOException {
        if (kVar.L() && ip.h.p0(kVar.q()).isAssignableFrom(obj.getClass())) {
            return;
        }
        q(kVar, String.format("Incompatible types: declared root type (%s) vs %s", kVar, ip.h.h(obj)));
    }

    protected a0(a0 a0Var, y yVar, ep.q qVar) {
        this.f66095f = f66089n;
        this.f66097h = gp.v.f32905c;
        o<Object> oVar = f66088m;
        this.f66098i = oVar;
        this.f66092c = qVar;
        this.f66090a = yVar;
        ep.p pVar = a0Var.f66093d;
        this.f66093d = pVar;
        this.f66095f = a0Var.f66095f;
        this.f66096g = a0Var.f66096g;
        o<Object> oVar2 = a0Var.f66097h;
        this.f66097h = oVar2;
        this.f66098i = a0Var.f66098i;
        this.f66101l = oVar2 == oVar;
        this.f66091b = yVar.M();
        this.f66094e = yVar.N();
        this.f66099j = pVar.f();
    }
}
