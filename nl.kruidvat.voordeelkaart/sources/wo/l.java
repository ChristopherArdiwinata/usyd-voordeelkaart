package wo;

import com.fasterxml.jackson.databind.JsonMappingException;
import io.k;
import java.io.IOException;
import java.util.Objects;
import java.util.Optional;

/* JADX INFO: compiled from: EnumDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public class l extends g0<Object> implements uo.i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Object[] f84441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Enum<?> f84442f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final ip.i f84443g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected volatile ip.i f84444h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final Boolean f84445i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Boolean f84446j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Boolean f84447k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final boolean f84448l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final ip.i f84449m;

    /* JADX INFO: compiled from: EnumDeserializer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f84450a;

        static {
            int[] iArr = new int[to.b.values().length];
            f84450a = iArr;
            try {
                iArr[to.b.AsNull.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f84450a[to.b.AsEmpty.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f84450a[to.b.TryConvert.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(ip.k kVar, boolean z11, ip.k kVar2) {
        super(kVar.s());
        this.f84443g = kVar.l();
        this.f84441e = kVar.u();
        this.f84442f = kVar.r();
        this.f84445i = Boolean.valueOf(z11);
        this.f84448l = kVar.v();
        this.f84449m = kVar2 == null ? null : kVar2.l();
    }

    private final Object T0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, ip.i iVar, String str) throws IOException {
        char cCharAt;
        Object objD;
        ro.g gVar3;
        to.b bVarV;
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            if (c1(gVar2)) {
                return this.f84442f;
            }
            if (d1(gVar2)) {
                return null;
            }
            if (str.isEmpty()) {
                gVar3 = gVar2;
                bVarV = v(gVar3, R(gVar2), o(), str, "empty String (\"\")");
            } else {
                gVar3 = gVar2;
                bVarV = v(gVar3, P(gVar3), o(), str, "blank String (all whitespace)");
            }
            int i11 = a.f84450a[bVarV.ordinal()];
            if (i11 == 2 || i11 == 3) {
                return k(gVar3);
            }
            return null;
        }
        if (Boolean.TRUE.equals(this.f84445i) && (objD = iVar.d(strTrim)) != null) {
            return objD;
        }
        if (!gVar2.t0(ro.h.FAIL_ON_NUMBERS_FOR_ENUMS) && !this.f84448l && (cCharAt = strTrim.charAt(0)) >= '0' && cCharAt <= '9') {
            try {
                int i12 = Integer.parseInt(strTrim);
                if (!gVar2.u0(ro.q.ALLOW_COERCION_OF_SCALARS)) {
                    return gVar2.p0(V0(), strTrim, "value looks like quoted Enum index, but `MapperFeature.ALLOW_COERCION_OF_SCALARS` prevents use", new Object[0]);
                }
                if (i12 >= 0) {
                    Object[] objArr = this.f84441e;
                    if (i12 < objArr.length) {
                        return objArr[i12];
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        if (c1(gVar2)) {
            return this.f84442f;
        }
        if (d1(gVar2)) {
            return null;
        }
        return gVar2.p0(V0(), strTrim, "not one of the values accepted for Enum class: %s", iVar.f());
    }

    private ip.i Z0(ro.g gVar) {
        ip.i iVar = this.f84449m;
        return iVar != null ? iVar : gVar.t0(ro.h.READ_ENUMS_USING_TO_STRING) ? Y0(gVar) : this.f84443g;
    }

    public static ro.l<?> a1(ro.f fVar, Class<?> cls, yo.l lVar, uo.w wVar, uo.u[] uVarArr) {
        if (fVar.b()) {
            ip.h.g(lVar.m(), fVar.E(ro.q.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        return new o(cls, lVar, lVar.x(0), wVar, uVarArr);
    }

    public static ro.l<?> b1(ro.f fVar, Class<?> cls, yo.l lVar) {
        if (fVar.b()) {
            ip.h.g(lVar.m(), fVar.E(ro.q.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        return new o(cls, lVar);
    }

    protected Object U0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        return gVar.f2(com.fasterxml.jackson.core.i.START_ARRAY) ? L(gVar, gVar2) : gVar2.g0(V0(), gVar);
    }

    protected Class<?> V0() {
        return o();
    }

    protected Object W0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, int i11) throws IOException {
        l lVar;
        ro.g gVar3;
        to.b bVarG = gVar2.G(q(), o(), to.e.Integer);
        if (bVarG != to.b.Fail) {
            lVar = this;
            gVar3 = gVar2;
        } else {
            if (gVar2.t0(ro.h.FAIL_ON_NUMBERS_FOR_ENUMS)) {
                return gVar2.o0(V0(), Integer.valueOf(i11), "not allowed to deserialize Enum value out of number: disable DeserializationConfig.DeserializationFeature.FAIL_ON_NUMBERS_FOR_ENUMS to allow", new Object[0]);
            }
            lVar = this;
            gVar3 = gVar2;
            lVar.v(gVar3, bVarG, o(), Integer.valueOf(i11), "Integer value (" + i11 + ")");
        }
        int i12 = a.f84450a[bVarG.ordinal()];
        if (i12 == 1) {
            return null;
        }
        if (i12 == 2) {
            return k(gVar3);
        }
        if (i11 >= 0) {
            Object[] objArr = lVar.f84441e;
            if (i11 < objArr.length) {
                return objArr[i11];
            }
        }
        if (c1(gVar3)) {
            return lVar.f84442f;
        }
        if (d1(gVar3)) {
            return null;
        }
        return gVar3.o0(V0(), Integer.valueOf(i11), "index value outside legal index range [0..%s]", Integer.valueOf(lVar.f84441e.length - 1));
    }

    protected Object X0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, String str) throws IOException {
        Object objC;
        ip.i iVarZ0 = Z0(gVar2);
        Object objC2 = iVarZ0.c(str);
        if (objC2 != null) {
            return objC2;
        }
        String strTrim = str.trim();
        return (strTrim == str || (objC = iVarZ0.c(strTrim)) == null) ? T0(gVar, gVar2, iVarZ0, strTrim) : objC;
    }

    protected ip.i Y0(ro.g gVar) {
        ip.i iVarL;
        ip.i iVar = this.f84444h;
        if (iVar != null) {
            return iVar;
        }
        synchronized (this) {
            try {
                iVarL = this.f84444h;
                if (iVarL == null) {
                    iVarL = ip.k.p(gVar.k(), V0()).l();
                    this.f84444h = iVarL;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iVarL;
    }

    @Override // uo.i
    public ro.l<?> a(ro.g gVar, ro.d dVar) throws JsonMappingException {
        return e1((Boolean) Optional.ofNullable(I0(gVar, dVar, o(), k.a.ACCEPT_CASE_INSENSITIVE_PROPERTIES)).orElse(this.f84445i), (Boolean) Optional.ofNullable(I0(gVar, dVar, o(), k.a.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE)).orElse(this.f84446j), (Boolean) Optional.ofNullable(I0(gVar, dVar, o(), k.a.READ_UNKNOWN_ENUM_VALUES_AS_NULL)).orElse(this.f84447k));
    }

    protected boolean c1(ro.g gVar) {
        if (this.f84442f != null) {
            return Boolean.TRUE.equals(this.f84446j) || gVar.t0(ro.h.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE);
        }
        return false;
    }

    protected boolean d1(ro.g gVar) {
        return Boolean.TRUE.equals(this.f84447k) || gVar.t0(ro.h.READ_UNKNOWN_ENUM_VALUES_AS_NULL);
    }

    @Override // ro.l
    public Object e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        return gVar.f2(com.fasterxml.jackson.core.i.VALUE_STRING) ? X0(gVar, gVar2, gVar.R1()) : gVar.f2(com.fasterxml.jackson.core.i.VALUE_NUMBER_INT) ? this.f84448l ? X0(gVar, gVar2, gVar.R1()) : W0(gVar, gVar2, gVar.C0()) : gVar.l2() ? X0(gVar, gVar2, gVar2.E(gVar, this, this.f84370a)) : U0(gVar, gVar2);
    }

    public l e1(Boolean bool, Boolean bool2, Boolean bool3) {
        return (Objects.equals(this.f84445i, bool) && Objects.equals(this.f84446j, bool2) && Objects.equals(this.f84447k, bool3)) ? this : new l(this, bool, bool2, bool3);
    }

    @Override // ro.l
    public Object k(ro.g gVar) throws JsonMappingException {
        return this.f84442f;
    }

    @Override // ro.l
    public boolean p() {
        return true;
    }

    @Override // wo.g0, ro.l
    public hp.g q() {
        return hp.g.Enum;
    }

    protected l(l lVar, Boolean bool, Boolean bool2, Boolean bool3) {
        super(lVar);
        this.f84443g = lVar.f84443g;
        this.f84441e = lVar.f84441e;
        this.f84442f = lVar.f84442f;
        this.f84445i = bool;
        this.f84448l = lVar.f84448l;
        this.f84446j = bool2;
        this.f84447k = bool3;
        this.f84449m = lVar.f84449m;
    }
}
