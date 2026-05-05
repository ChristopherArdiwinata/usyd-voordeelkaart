package ro;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.fasterxml.jackson.databind.exc.InvalidTypeIdException;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException;
import com.fasterxml.jackson.databind.exc.ValueInstantiationException;
import io.k;
import io.k0;
import io.o0;
import java.io.IOException;
import java.io.Serializable;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import vo.b0;

/* JADX INFO: compiled from: DeserializationContext.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g extends e implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final uo.n f66117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final uo.o f66118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final f f66119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final int f66120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final qo.i<com.fasterxml.jackson.core.m> f66121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final Class<?> f66122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected transient com.fasterxml.jackson.core.g f66123g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected transient ip.c f66124h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected transient ip.v f66125i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected transient DateFormat f66126j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected transient to.j f66127k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected ip.q<k> f66128l;

    /* JADX INFO: compiled from: DeserializationContext.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f66129a;

        static {
            int[] iArr = new int[com.fasterxml.jackson.core.i.values().length];
            f66129a = iArr;
            try {
                iArr[com.fasterxml.jackson.core.i.START_OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f66129a[com.fasterxml.jackson.core.i.END_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f66129a[com.fasterxml.jackson.core.i.FIELD_NAME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f66129a[com.fasterxml.jackson.core.i.START_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f66129a[com.fasterxml.jackson.core.i.END_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f66129a[com.fasterxml.jackson.core.i.VALUE_FALSE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f66129a[com.fasterxml.jackson.core.i.VALUE_TRUE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f66129a[com.fasterxml.jackson.core.i.VALUE_EMBEDDED_OBJECT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f66129a[com.fasterxml.jackson.core.i.VALUE_NUMBER_FLOAT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f66129a[com.fasterxml.jackson.core.i.VALUE_NUMBER_INT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f66129a[com.fasterxml.jackson.core.i.VALUE_STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f66129a[com.fasterxml.jackson.core.i.VALUE_NULL.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f66129a[com.fasterxml.jackson.core.i.NOT_AVAILABLE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    protected g(uo.o oVar, uo.n nVar) {
        if (oVar == null) {
            throw new NullPointerException("Cannot pass null DeserializerFactory");
        }
        this.f66118b = oVar;
        this.f66117a = nVar == null ? new uo.n() : nVar;
        this.f66120d = 0;
        this.f66121e = null;
        this.f66119c = null;
        this.f66122f = null;
        this.f66127k = null;
    }

    public Calendar A(Date date) {
        Calendar calendar = Calendar.getInstance(Z());
        calendar.setTime(date);
        return calendar;
    }

    public <T> T A0(com.fasterxml.jackson.core.g gVar, Class<T> cls) throws IOException {
        return (T) B0(gVar, l().I(cls));
    }

    public k B(k kVar, Class<?> cls) throws IllegalArgumentException {
        return kVar.z(cls) ? kVar : k().A().H(kVar, cls, false);
    }

    public <T> T B0(com.fasterxml.jackson.core.g gVar, k kVar) throws IOException {
        l<Object> lVarN = N(kVar);
        if (lVarN != null) {
            return (T) lVarN.e(gVar, this);
        }
        return (T) q(kVar, "Could not find JsonDeserializer for type " + ip.h.G(kVar));
    }

    public final k C(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        return this.f66119c.e(cls);
    }

    public <T> T C0(l<?> lVar, Class<?> cls, Object obj, String str, Object... objArr) throws JsonMappingException {
        throw InvalidFormatException.y(Y(), b(str, objArr), obj, cls);
    }

    public abstract l<Object> D(yo.b bVar, Object obj) throws JsonMappingException;

    public <T> T D0(c cVar, yo.u uVar, String str, Object... objArr) throws JsonMappingException {
        throw InvalidDefinitionException.x(this.f66123g, String.format("Invalid definition for property %s (of type %s): %s", ip.h.X(uVar), ip.h.Y(cVar.q()), b(str, objArr)), cVar, uVar);
    }

    public String E(com.fasterxml.jackson.core.g gVar, l<?> lVar, Class<?> cls) throws IOException {
        return (String) g0(cls, gVar);
    }

    public <T> T E0(c cVar, String str, Object... objArr) throws JsonMappingException {
        throw InvalidDefinitionException.x(this.f66123g, String.format("Invalid type definition for type %s: %s", ip.h.Y(cVar.q()), b(str, objArr)), cVar, null);
    }

    public Class<?> F(String str) throws ClassNotFoundException {
        return l().K(str);
    }

    public <T> T F0(Class<?> cls, String str, Object... objArr) throws JsonMappingException {
        throw MismatchedInputException.u(Y(), cls, b(str, objArr));
    }

    public to.b G(hp.g gVar, Class<?> cls, to.e eVar) {
        return this.f66119c.a0(gVar, cls, eVar);
    }

    public <T> T G0(d dVar, String str, Object... objArr) throws JsonMappingException {
        yo.k kVarA;
        MismatchedInputException mismatchedInputExceptionV = MismatchedInputException.v(Y(), dVar == null ? null : dVar.getType(), b(str, objArr));
        if (dVar == null || (kVarA = dVar.a()) == null) {
            throw mismatchedInputExceptionV;
        }
        mismatchedInputExceptionV.e(kVarA.k(), dVar.getName());
        throw mismatchedInputExceptionV;
    }

    public to.b H(hp.g gVar, Class<?> cls, to.b bVar) {
        return this.f66119c.b0(gVar, cls, bVar);
    }

    public <T> T H0(k kVar, String str, Object... objArr) throws JsonMappingException {
        throw MismatchedInputException.v(Y(), kVar, b(str, objArr));
    }

    public final l<Object> I(k kVar, d dVar) throws JsonMappingException {
        l<Object> lVarN = this.f66117a.n(this, this.f66118b, kVar);
        return lVarN != null ? f0(lVarN, dVar, kVar) : lVarN;
    }

    public <T> T I0(l<?> lVar, String str, Object... objArr) throws JsonMappingException {
        throw MismatchedInputException.u(Y(), lVar.o(), b(str, objArr));
    }

    public final Object J(Object obj, d dVar, Object obj2) throws JsonMappingException {
        return p(ip.h.i(obj), String.format("No 'injectableValues' configured, cannot inject value with id [%s]", obj));
    }

    public <T> T J0(Class<?> cls, String str, String str2, Object... objArr) throws JsonMappingException {
        MismatchedInputException mismatchedInputExceptionU = MismatchedInputException.u(Y(), cls, b(str2, objArr));
        if (str == null) {
            throw mismatchedInputExceptionU;
        }
        mismatchedInputExceptionU.e(cls, str);
        throw mismatchedInputExceptionU;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final p K(k kVar, d dVar) throws JsonMappingException {
        p pVarM;
        try {
            pVarM = this.f66117a.m(this, this.f66118b, kVar);
        } catch (IllegalArgumentException e11) {
            q(kVar, ip.h.o(e11));
            pVarM = 0;
        }
        return pVarM instanceof uo.j ? ((uo.j) pVarM).a(this, dVar) : pVarM;
    }

    public <T> T K0(k kVar, String str, String str2, Object... objArr) throws JsonMappingException {
        return (T) J0(kVar.q(), str, str2, objArr);
    }

    public final l<Object> L(k kVar) throws JsonMappingException {
        return this.f66117a.n(this, this.f66118b, kVar);
    }

    public <T> T L0(Class<?> cls, com.fasterxml.jackson.core.g gVar, com.fasterxml.jackson.core.i iVar) throws JsonMappingException {
        throw MismatchedInputException.u(gVar, cls, String.format("Trailing token (of type %s) found after value (bound as %s): not allowed as per `DeserializationFeature.FAIL_ON_TRAILING_TOKENS`", iVar, ip.h.Y(cls)));
    }

    public abstract vo.z M(Object obj, k0<?> k0Var, o0 o0Var);

    public <T> T M0(vo.s sVar, Object obj) throws JsonMappingException {
        return (T) G0(sVar.f81468f, String.format("No Object Id found for an instance of %s, to assign to property '%s'", ip.h.h(obj), sVar.f81464b), new Object[0]);
    }

    public final l<Object> N(k kVar) throws JsonMappingException {
        l<Object> lVarN = this.f66117a.n(this, this.f66118b, kVar);
        if (lVarN == null) {
            return null;
        }
        l<?> lVarF0 = f0(lVarN, null, kVar);
        bp.e eVarL = this.f66118b.l(this.f66119c, kVar);
        return eVarL != null ? new b0(eVarL.g(null), lVarF0) : lVarF0;
    }

    public void N0(Class<?> cls, com.fasterxml.jackson.core.i iVar, String str, Object... objArr) throws JsonMappingException {
        throw V0(Y(), cls, iVar, b(str, objArr));
    }

    public final Class<?> O() {
        return this.f66122f;
    }

    public void O0(k kVar, com.fasterxml.jackson.core.i iVar, String str, Object... objArr) throws JsonMappingException {
        throw W0(Y(), kVar, iVar, b(str, objArr));
    }

    public final b P() {
        return this.f66119c.g();
    }

    public void P0(l<?> lVar, com.fasterxml.jackson.core.i iVar, String str, Object... objArr) throws JsonMappingException {
        throw V0(Y(), lVar.o(), iVar, b(str, objArr));
    }

    public final ip.c Q() {
        if (this.f66124h == null) {
            this.f66124h = new ip.c();
        }
        return this.f66124h;
    }

    public final void Q0(ip.v vVar) {
        if (this.f66125i == null || vVar.h() >= this.f66125i.h()) {
            this.f66125i = vVar;
        }
    }

    public final com.fasterxml.jackson.core.a R() {
        return this.f66119c.h();
    }

    public JsonMappingException R0(Class<?> cls, String str, String str2) {
        return InvalidFormatException.y(this.f66123g, String.format("Cannot deserialize Map key of type %s from String %s: %s", ip.h.Y(cls), c(str), str2), str, cls);
    }

    @Override // ro.e
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public f k() {
        return this.f66119c;
    }

    public JsonMappingException S0(Object obj, Class<?> cls) {
        return InvalidFormatException.y(this.f66123g, String.format("Cannot deserialize value of type %s from native value (`JsonToken.VALUE_EMBEDDED_OBJECT`) of type %s: incompatible types", ip.h.Y(cls), ip.h.h(obj)), obj, cls);
    }

    public final to.l T() {
        return this.f66119c.O();
    }

    public JsonMappingException T0(Number number, Class<?> cls, String str) {
        return InvalidFormatException.y(this.f66123g, String.format("Cannot deserialize value of type %s from number %s: %s", ip.h.Y(cls), String.valueOf(number), str), number, cls);
    }

    public final k.d U(Class<?> cls) {
        return this.f66119c.o(cls);
    }

    public JsonMappingException U0(String str, Class<?> cls, String str2) {
        return InvalidFormatException.y(this.f66123g, String.format("Cannot deserialize value of type %s from String %s: %s", ip.h.Y(cls), c(str), str2), str, cls);
    }

    public final int V() {
        return this.f66120d;
    }

    public JsonMappingException V0(com.fasterxml.jackson.core.g gVar, Class<?> cls, com.fasterxml.jackson.core.i iVar, String str) {
        return MismatchedInputException.u(gVar, cls, a(String.format("Unexpected token (%s), expected %s", gVar.z(), iVar), str));
    }

    public Locale W() {
        return this.f66119c.v();
    }

    public JsonMappingException W0(com.fasterxml.jackson.core.g gVar, k kVar, com.fasterxml.jackson.core.i iVar, String str) {
        return MismatchedInputException.v(gVar, kVar, a(String.format("Unexpected token (%s), expected %s", gVar.z(), iVar), str));
    }

    public final dp.l X() {
        return this.f66119c.f0();
    }

    public final com.fasterxml.jackson.core.g Y() {
        return this.f66123g;
    }

    public TimeZone Z() {
        return this.f66119c.z();
    }

    public void a0(l<?> lVar) throws JsonMappingException {
        if (u0(q.IGNORE_MERGE_FOR_UNMERGEABLE)) {
            return;
        }
        k kVarC = C(lVar.o());
        throw InvalidDefinitionException.y(Y(), String.format("Invalid configuration: values of type %s cannot be merged", ip.h.G(kVarC)), kVarC);
    }

    public Object b0(Class<?> cls, Object obj, Throwable th2) throws IOException {
        for (ip.q<uo.m> qVarG0 = this.f66119c.g0(); qVarG0 != null; qVarG0 = qVarG0.b()) {
            Object objA = qVarG0.c().a(this, cls, obj, th2);
            if (objA != uo.m.f76431a) {
                if (t(cls, objA)) {
                    return objA;
                }
                q(C(cls), String.format("DeserializationProblemHandler.handleInstantiationProblem() for type %s returned value of type %s", ip.h.y(cls), ip.h.h(objA)));
            }
        }
        ip.h.j0(th2);
        if (!t0(h.WRAP_EXCEPTIONS)) {
            ip.h.k0(th2);
        }
        throw r0(cls, th2);
    }

    public Object c0(Class<?> cls, uo.w wVar, com.fasterxml.jackson.core.g gVar, String str, Object... objArr) throws IOException {
        if (gVar == null) {
            gVar = Y();
        }
        com.fasterxml.jackson.core.g gVar2 = gVar;
        String strB = b(str, objArr);
        ip.q<uo.m> qVarG0 = this.f66119c.g0();
        while (qVarG0 != null) {
            Class<?> cls2 = cls;
            uo.w wVar2 = wVar;
            Object objC = qVarG0.c().c(this, cls2, wVar2, gVar2, strB);
            if (objC != uo.m.f76431a) {
                if (t(cls2, objC)) {
                    return objC;
                }
                q(C(cls2), String.format("DeserializationProblemHandler.handleMissingInstantiator() for type %s returned value of type %s", ip.h.y(cls2), ip.h.y(objC)));
            }
            qVarG0 = qVarG0.b();
            cls = cls2;
            wVar = wVar2;
        }
        Class<?> cls3 = cls;
        uo.w wVar3 = wVar;
        return wVar3 == null ? p(cls3, String.format("Cannot construct instance of %s: %s", ip.h.Y(cls3), strB)) : !wVar3.l() ? p(cls3, String.format("Cannot construct instance of %s (no Creators, like default constructor, exist): %s", ip.h.Y(cls3), strB)) : F0(cls3, String.format("Cannot construct instance of %s (although at least one Creator exists): %s", ip.h.Y(cls3), strB), new Object[0]);
    }

    public k d0(k kVar, bp.f fVar, String str) throws IOException {
        for (ip.q<uo.m> qVarG0 = this.f66119c.g0(); qVarG0 != null; qVarG0 = qVarG0.b()) {
            k kVarD = qVarG0.c().d(this, kVar, fVar, str);
            if (kVarD != null) {
                if (kVarD.z(Void.class)) {
                    return null;
                }
                if (kVarD.O(kVar.q())) {
                    return kVarD;
                }
                throw m(kVar, null, "problem handler tried to resolve into non-subtype: " + ip.h.G(kVarD));
            }
        }
        throw y0(kVar, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l<?> e0(l<?> lVar, d dVar, k kVar) throws JsonMappingException {
        if (!(lVar instanceof uo.i)) {
            return lVar;
        }
        this.f66128l = new ip.q<>(kVar, this.f66128l);
        try {
            return ((uo.i) lVar).a(this, dVar);
        } finally {
            this.f66128l = this.f66128l.b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l<?> f0(l<?> lVar, d dVar, k kVar) throws JsonMappingException {
        if (!(lVar instanceof uo.i)) {
            return lVar;
        }
        this.f66128l = new ip.q<>(kVar, this.f66128l);
        try {
            return ((uo.i) lVar).a(this, dVar);
        } finally {
            this.f66128l = this.f66128l.b();
        }
    }

    public Object g0(Class<?> cls, com.fasterxml.jackson.core.g gVar) throws IOException {
        return j0(C(cls), gVar.z(), gVar, null, new Object[0]);
    }

    public Object h0(Class<?> cls, com.fasterxml.jackson.core.i iVar, com.fasterxml.jackson.core.g gVar, String str, Object... objArr) throws IOException {
        return j0(C(cls), iVar, gVar, str, objArr);
    }

    public Object i0(k kVar, com.fasterxml.jackson.core.g gVar) throws IOException {
        return j0(kVar, gVar.z(), gVar, null, new Object[0]);
    }

    public Object j0(k kVar, com.fasterxml.jackson.core.i iVar, com.fasterxml.jackson.core.g gVar, String str, Object... objArr) throws IOException {
        String strB = b(str, objArr);
        ip.q<uo.m> qVarG0 = this.f66119c.g0();
        while (qVarG0 != null) {
            k kVar2 = kVar;
            com.fasterxml.jackson.core.i iVar2 = iVar;
            com.fasterxml.jackson.core.g gVar2 = gVar;
            Object objF = qVarG0.c().f(this, kVar2, iVar2, gVar2, strB);
            if (objF != uo.m.f76431a) {
                if (t(kVar2.q(), objF)) {
                    return objF;
                }
                q(kVar2, String.format("DeserializationProblemHandler.handleUnexpectedToken() for type %s returned value of type %s", ip.h.G(kVar2), ip.h.h(objF)));
            }
            qVarG0 = qVarG0.b();
            kVar = kVar2;
            iVar = iVar2;
            gVar = gVar2;
        }
        k kVar3 = kVar;
        com.fasterxml.jackson.core.i iVar3 = iVar;
        com.fasterxml.jackson.core.g gVar3 = gVar;
        if (strB == null) {
            String strG = ip.h.G(kVar3);
            strB = iVar3 == null ? String.format("Unexpected end-of-input when trying read value of type %s", strG) : String.format("Cannot deserialize value of type %s from %s (token `JsonToken.%s`)", strG, u(iVar3), iVar3);
        }
        if (iVar3 != null && iVar3.h()) {
            gVar3.R1();
        }
        H0(kVar3, strB, new Object[0]);
        return null;
    }

    public boolean k0(com.fasterxml.jackson.core.g gVar, l<?> lVar, Object obj, String str) throws IOException {
        ip.q<uo.m> qVarG0 = this.f66119c.g0();
        while (qVarG0 != null) {
            com.fasterxml.jackson.core.g gVar2 = gVar;
            l<?> lVar2 = lVar;
            Object obj2 = obj;
            String str2 = str;
            if (qVarG0.c().g(this, gVar2, lVar2, obj2, str2)) {
                return true;
            }
            qVarG0 = qVarG0.b();
            gVar = gVar2;
            lVar = lVar2;
            obj = obj2;
            str = str2;
        }
        com.fasterxml.jackson.core.g gVar3 = gVar;
        l<?> lVar3 = lVar;
        Object obj3 = obj;
        String str3 = str;
        if (t0(h.FAIL_ON_UNKNOWN_PROPERTIES)) {
            throw UnrecognizedPropertyException.y(this.f66123g, obj3, str3, lVar3 == null ? null : lVar3.l());
        }
        gVar3.w2();
        return true;
    }

    @Override // ro.e
    public final hp.p l() {
        return this.f66119c.A();
    }

    public k l0(k kVar, String str, bp.f fVar, String str2) throws IOException {
        ip.q<uo.m> qVarG0 = this.f66119c.g0();
        while (qVarG0 != null) {
            k kVar2 = kVar;
            String str3 = str;
            bp.f fVar2 = fVar;
            String str4 = str2;
            k kVarH = qVarG0.c().h(this, kVar2, str3, fVar2, str4);
            if (kVarH != null) {
                if (kVarH.z(Void.class)) {
                    return null;
                }
                if (kVarH.O(kVar2.q())) {
                    return kVarH;
                }
                throw m(kVar2, str3, "problem handler tried to resolve into non-subtype: " + ip.h.G(kVarH));
            }
            qVarG0 = qVarG0.b();
            kVar = kVar2;
            str = str3;
            fVar = fVar2;
            str2 = str4;
        }
        k kVar3 = kVar;
        String str5 = str;
        String str6 = str2;
        if (t0(h.FAIL_ON_INVALID_SUBTYPE)) {
            throw m(kVar3, str5, str6);
        }
        return null;
    }

    @Override // ro.e
    public JsonMappingException m(k kVar, String str, String str2) {
        return InvalidTypeIdException.y(this.f66123g, a(String.format("Could not resolve type id '%s' as a subtype of %s", str, ip.h.G(kVar)), str2), kVar, str);
    }

    public Object m0(Class<?> cls, String str, String str2, Object... objArr) throws IOException {
        String strB = b(str2, objArr);
        for (ip.q<uo.m> qVarG0 = this.f66119c.g0(); qVarG0 != null; qVarG0 = qVarG0.b()) {
            Object objI = qVarG0.c().i(this, cls, str, strB);
            if (objI != uo.m.f76431a) {
                if (objI == null || cls.isInstance(objI)) {
                    return objI;
                }
                throw U0(str, cls, String.format("DeserializationProblemHandler.handleWeirdStringValue() for type %s returned value of type %s", ip.h.y(cls), ip.h.y(objI)));
            }
        }
        throw R0(cls, str, strB);
    }

    public Object n0(k kVar, Object obj, com.fasterxml.jackson.core.g gVar) throws IOException {
        Class<?> clsQ = kVar.q();
        for (ip.q<uo.m> qVarG0 = this.f66119c.g0(); qVarG0 != null; qVarG0 = qVarG0.b()) {
            Object objJ = qVarG0.c().j(this, kVar, obj, gVar);
            if (objJ != uo.m.f76431a) {
                if (objJ == null || clsQ.isInstance(objJ)) {
                    return objJ;
                }
                throw JsonMappingException.k(gVar, b("DeserializationProblemHandler.handleWeirdNativeValue() for type %s returned value of type %s", ip.h.y(kVar), ip.h.y(objJ)));
            }
        }
        throw S0(obj, clsQ);
    }

    public Object o0(Class<?> cls, Number number, String str, Object... objArr) throws IOException {
        String strB = b(str, objArr);
        for (ip.q<uo.m> qVarG0 = this.f66119c.g0(); qVarG0 != null; qVarG0 = qVarG0.b()) {
            Object objK = qVarG0.c().k(this, cls, number, strB);
            if (objK != uo.m.f76431a) {
                if (t(cls, objK)) {
                    return objK;
                }
                throw T0(number, cls, b("DeserializationProblemHandler.handleWeirdNumberValue() for type %s returned value of type %s", ip.h.y(cls), ip.h.y(objK)));
            }
        }
        throw T0(number, cls, strB);
    }

    public Object p0(Class<?> cls, String str, String str2, Object... objArr) throws IOException {
        String strB = b(str2, objArr);
        for (ip.q<uo.m> qVarG0 = this.f66119c.g0(); qVarG0 != null; qVarG0 = qVarG0.b()) {
            Object objL = qVarG0.c().l(this, cls, str, strB);
            if (objL != uo.m.f76431a) {
                if (t(cls, objL)) {
                    return objL;
                }
                throw U0(str, cls, String.format("DeserializationProblemHandler.handleWeirdStringValue() for type %s returned value of type %s", ip.h.y(cls), ip.h.y(objL)));
            }
        }
        throw U0(str, cls, strB);
    }

    @Override // ro.e
    public <T> T q(k kVar, String str) throws JsonMappingException {
        throw InvalidDefinitionException.y(this.f66123g, str, kVar);
    }

    public final boolean q0(int i11) {
        return (i11 & this.f66120d) != 0;
    }

    public JsonMappingException r0(Class<?> cls, Throwable th2) {
        String strO;
        if (th2 == null) {
            strO = "N/A";
        } else {
            strO = ip.h.o(th2);
            if (strO == null) {
                strO = ip.h.Y(th2.getClass());
            }
        }
        return ValueInstantiationException.u(this.f66123g, String.format("Cannot construct instance of %s, problem: %s", ip.h.Y(cls), strO), C(cls), th2);
    }

    protected DateFormat s() {
        DateFormat dateFormat = this.f66126j;
        if (dateFormat != null) {
            return dateFormat;
        }
        DateFormat dateFormat2 = (DateFormat) this.f66119c.k().clone();
        this.f66126j = dateFormat2;
        return dateFormat2;
    }

    public final boolean s0(com.fasterxml.jackson.core.m mVar) {
        return this.f66121e.b(mVar);
    }

    protected boolean t(Class<?> cls, Object obj) {
        if (obj == null || cls.isInstance(obj)) {
            return true;
        }
        return cls.isPrimitive() && ip.h.p0(cls).isInstance(obj);
    }

    public final boolean t0(h hVar) {
        return (hVar.b() & this.f66120d) != 0;
    }

    protected String u(com.fasterxml.jackson.core.i iVar) {
        if (iVar == null) {
            return "<end of input>";
        }
        switch (a.f66129a[iVar.ordinal()]) {
            case 1:
            case 2:
            case 3:
                return "Object value";
            case 4:
            case 5:
                return "Array value";
            case 6:
            case 7:
                return "Boolean value";
            case 8:
                return "Embedded Object";
            case 9:
                return "Floating-point value";
            case 10:
                return "Integer value";
            case 11:
                return "String value";
            case 12:
                return "Null value";
            default:
                return "[Unavailable value]";
        }
    }

    public final boolean u0(q qVar) {
        return this.f66119c.E(qVar);
    }

    public ip.b0 v(com.fasterxml.jackson.core.g gVar) throws IOException {
        ip.b0 b0VarY = y(gVar);
        b0VarY.R2(gVar);
        return b0VarY;
    }

    public final boolean v0(to.k kVar) {
        return this.f66119c.F(kVar);
    }

    public abstract p w0(yo.b bVar, Object obj) throws JsonMappingException;

    public final ip.b0 x() {
        return y(Y());
    }

    public final ip.v x0() {
        ip.v vVar = this.f66125i;
        if (vVar == null) {
            return new ip.v();
        }
        this.f66125i = null;
        return vVar;
    }

    public ip.b0 y(com.fasterxml.jackson.core.g gVar) {
        return new ip.b0(gVar, this);
    }

    public JsonMappingException y0(k kVar, String str) {
        return InvalidTypeIdException.y(this.f66123g, a(String.format("Could not resolve subtype of %s", kVar), str), kVar, null);
    }

    public final boolean z() {
        return this.f66119c.b();
    }

    public Date z0(String str) throws IllegalArgumentException {
        try {
            return s().parse(str);
        } catch (ParseException e11) {
            throw new IllegalArgumentException(String.format("Failed to parse Date value '%s': %s", str, ip.h.o(e11)));
        }
    }

    protected g(g gVar, f fVar, com.fasterxml.jackson.core.g gVar2, j jVar) {
        this.f66117a = gVar.f66117a;
        this.f66118b = gVar.f66118b;
        this.f66121e = gVar2 == null ? null : gVar2.c1();
        this.f66119c = fVar;
        this.f66120d = fVar.e0();
        this.f66122f = fVar.M();
        this.f66123g = gVar2;
        this.f66127k = fVar.N();
    }

    protected g(g gVar, f fVar) {
        this.f66117a = gVar.f66117a;
        this.f66118b = gVar.f66118b;
        this.f66121e = null;
        this.f66119c = fVar;
        this.f66120d = fVar.e0();
        this.f66122f = null;
        this.f66123g = null;
        this.f66127k = null;
    }
}
