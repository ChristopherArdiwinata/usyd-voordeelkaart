package wo;

import com.adyen.checkout.components.core.Address;
import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.core.g;
import com.fasterxml.jackson.databind.JsonMappingException;
import io.k;
import java.io.IOException;
import java.io.Serializable;
import java.util.Date;

/* JADX INFO: compiled from: StdDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c0<T> extends ro.l<T> implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final int f84368c = ro.h.USE_BIG_INTEGER_FOR_INTS.b() | ro.h.USE_LONG_FOR_INTS.b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    protected static final int f84369d = ro.h.UNWRAP_SINGLE_VALUE_ARRAYS.b() | ro.h.ACCEPT_EMPTY_ARRAY_AS_NULL_OBJECT.b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Class<?> f84370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final ro.k f84371b;

    /* JADX INFO: compiled from: StdDeserializer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f84372a;

        static {
            int[] iArr = new int[to.b.values().length];
            f84372a = iArr;
            try {
                iArr[to.b.AsEmpty.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f84372a[to.b.AsNull.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f84372a[to.b.TryConvert.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f84372a[to.b.Fail.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    protected c0(Class<?> cls) {
        this.f84370a = cls;
        this.f84371b = null;
    }

    protected static final boolean V(String str) {
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (str.charAt(i11) > ' ') {
                return false;
            }
        }
        return true;
    }

    protected static final boolean c0(Object obj, Object obj2) {
        return (obj == null || obj2 == null) ? false : true;
    }

    protected static final double k0(String str, boolean z11) throws NumberFormatException {
        return ko.h.i(str, z11);
    }

    protected to.b A(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Class<?> cls) throws IOException {
        return G(gVar, gVar2, cls, gVar.T0(), to.e.Float);
    }

    protected final boolean A0(int i11) {
        return i11 < -32768 || i11 > 32767;
    }

    protected to.b B(ro.g gVar, String str) throws IOException {
        return C(gVar, str, q(), o());
    }

    protected void B0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        if (gVar.p2() != com.fasterxml.jackson.core.i.END_ARRAY) {
            O0(gVar, gVar2);
        }
    }

    protected to.b C(ro.g gVar, String str, hp.g gVar2, Class<?> cls) throws IOException {
        if (str.isEmpty()) {
            return v(gVar, gVar.G(gVar2, cls, to.e.EmptyString), cls, str, "empty String (\"\")");
        }
        if (V(str)) {
            return v(gVar, gVar.H(gVar2, cls, to.b.Fail), cls, str, "blank String (all whitespace)");
        }
        if (gVar.s0(com.fasterxml.jackson.core.m.UNTYPED_SCALARS)) {
            return to.b.TryConvert;
        }
        to.b bVarG = gVar.G(gVar2, cls, to.e.String);
        if (bVarG == to.b.Fail) {
            gVar.I0(this, "Cannot coerce String value (\"%s\") to %s (but might if coercion using `CoercionConfig` was enabled)", str, J());
        }
        return bVarG;
    }

    protected final void C0(ro.g gVar) throws JsonMappingException {
        if (gVar.t0(ro.h.FAIL_ON_NULL_FOR_PRIMITIVES)) {
            gVar.I0(this, "Cannot coerce `null` to %s (disable `DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES` to allow)", J());
        }
    }

    protected to.b D(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Class<?> cls) throws IOException {
        to.b bVarG = gVar2.G(hp.g.Float, cls, to.e.Integer);
        if (bVarG != to.b.Fail) {
            return bVarG;
        }
        return v(gVar2, bVarG, cls, gVar.T0(), "Integer value (" + gVar.R1() + ")");
    }

    protected final void D0(ro.g gVar, String str) throws JsonMappingException {
        boolean z11;
        ro.h hVar;
        ro.q qVar = ro.q.ALLOW_COERCION_OF_SCALARS;
        if (gVar.u0(qVar)) {
            ro.h hVar2 = ro.h.FAIL_ON_NULL_FOR_PRIMITIVES;
            if (!gVar.t0(hVar2)) {
                return;
            }
            z11 = false;
            hVar = hVar2;
        } else {
            z11 = true;
            hVar = qVar;
        }
        z0(gVar, z11, hVar, str.isEmpty() ? "empty String (\"\")" : String.format("String \"%s\"", str));
    }

    protected to.b E(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Class<?> cls) throws IOException {
        return G(gVar, gVar2, cls, gVar.T0(), to.e.Integer);
    }

    protected uo.r E0(ro.g gVar, ro.d dVar, ro.l<?> lVar) throws JsonMappingException {
        io.j0 j0VarF0 = F0(gVar, dVar);
        if (j0VarF0 == io.j0.SKIP) {
            return vo.q.f();
        }
        if (j0VarF0 != io.j0.FAIL) {
            uo.r rVarS = S(gVar, dVar, j0VarF0, lVar);
            return rVarS != null ? rVarS : lVar;
        }
        if (dVar != null) {
            return vo.r.c(dVar, dVar.getType().k());
        }
        ro.k kVarC = gVar.C(lVar.o());
        if (kVarC.E()) {
            kVarC = kVarC.k();
        }
        return vo.r.e(kVarC);
    }

    protected boolean F(ro.g gVar, String str) throws JsonMappingException {
        if (!T(str)) {
            return false;
        }
        ro.q qVar = ro.q.ALLOW_COERCION_OF_SCALARS;
        if (!gVar.u0(qVar)) {
            z0(gVar, true, qVar, "String \"null\"");
        }
        return true;
    }

    protected io.j0 F0(ro.g gVar, ro.d dVar) throws JsonMappingException {
        return dVar != null ? dVar.i().b() : gVar.k().r().e();
    }

    protected to.b G(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Class<?> cls, Object obj, to.e eVar) throws IOException {
        to.b bVarG = gVar2.G(hp.g.Textual, cls, eVar);
        if (bVarG != to.b.Fail) {
            return bVarG;
        }
        return v(gVar2, bVarG, cls, obj, eVar.name() + " value (" + gVar.R1() + ")");
    }

    protected ro.l<?> G0(ro.g gVar, ro.d dVar, ro.l<?> lVar) throws JsonMappingException {
        yo.k kVarA;
        Object objK;
        ro.b bVarP = gVar.P();
        if (!c0(bVarP, dVar) || (kVarA = dVar.a()) == null || (objK = bVarP.k(kVarA)) == null) {
            return lVar;
        }
        ip.j<Object, Object> jVarJ = gVar.j(dVar.a(), objK);
        ro.k kVarB = jVarJ.b(gVar.l());
        if (lVar == null) {
            lVar = gVar.I(kVarB, dVar);
        }
        return new b0(jVarJ, kVarB, lVar);
    }

    protected Boolean H(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Class<?> cls) throws IOException {
        to.b bVarG = gVar2.G(hp.g.Boolean, cls, to.e.Integer);
        int i11 = a.f84372a[bVarG.ordinal()];
        if (i11 == 1) {
            return Boolean.FALSE;
        }
        if (i11 == 2) {
            return null;
        }
        if (i11 != 4) {
            if (gVar.P0() == g.b.INT) {
                return Boolean.valueOf(gVar.C0() != 0);
            }
            return Boolean.valueOf(!com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2.equals(gVar.R1()));
        }
        v(gVar2, bVarG, cls, gVar.T0(), "Integer value (" + gVar.R1() + ")");
        return Boolean.FALSE;
    }

    protected ro.l<Object> H0(ro.g gVar, ro.k kVar, ro.d dVar) throws JsonMappingException {
        return gVar.I(kVar, dVar);
    }

    protected Object I(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        return gVar2.t0(ro.h.USE_BIG_INTEGER_FOR_INTS) ? gVar.E() : gVar2.t0(ro.h.USE_LONG_FOR_INTS) ? Long.valueOf(gVar.D0()) : gVar.T0();
    }

    protected Boolean I0(ro.g gVar, ro.d dVar, Class<?> cls, k.a aVar) {
        k.d dVarJ0 = J0(gVar, dVar, cls);
        if (dVarJ0 != null) {
            return dVarJ0.e(aVar);
        }
        return null;
    }

    protected String J() {
        boolean zK;
        String strY;
        ro.k kVarM0 = M0();
        if (kVarM0 == null || kVarM0.L()) {
            Class<?> clsO = o();
            zK = ip.h.K(clsO);
            strY = ip.h.y(clsO);
        } else {
            zK = kVarM0.E() || kVarM0.d();
            strY = ip.h.G(kVarM0);
        }
        if (zK) {
            return "element of " + strY;
        }
        return strY + " value";
    }

    protected k.d J0(ro.g gVar, ro.d dVar, Class<?> cls) {
        return dVar != null ? dVar.c(gVar.k(), cls) : gVar.U(cls);
    }

    protected String K(Class<?> cls) {
        String strY = ip.h.y(cls);
        if (ip.h.K(cls)) {
            return "element of " + strY;
        }
        return strY + " value";
    }

    protected final uo.r K0(ro.g gVar, uo.u uVar, ro.v vVar) throws JsonMappingException {
        if (uVar != null) {
            return S(gVar, uVar, vVar.e(), uVar.v());
        }
        return null;
    }

    protected T L(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        to.b bVarQ = Q(gVar2);
        boolean zT0 = gVar2.t0(ro.h.UNWRAP_SINGLE_VALUE_ARRAYS);
        if (zT0 || bVarQ != to.b.Fail) {
            com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
            com.fasterxml.jackson.core.i iVar = com.fasterxml.jackson.core.i.END_ARRAY;
            if (iVarP2 == iVar) {
                int i11 = a.f84372a[bVarQ.ordinal()];
                if (i11 == 1) {
                    return (T) k(gVar2);
                }
                if (i11 == 2 || i11 == 3) {
                    return d(gVar2);
                }
            } else if (zT0) {
                T tO = O(gVar, gVar2);
                if (gVar.p2() != iVar) {
                    O0(gVar, gVar2);
                }
                return tO;
            }
        }
        return (T) gVar2.j0(N0(gVar2), com.fasterxml.jackson.core.i.START_ARRAY, gVar, null, new Object[0]);
    }

    public uo.w L0() {
        return null;
    }

    protected Object M(com.fasterxml.jackson.core.g gVar, ro.g gVar2, to.b bVar, Class<?> cls, String str) throws IOException {
        int i11 = a.f84372a[bVar.ordinal()];
        if (i11 == 1) {
            return k(gVar2);
        }
        if (i11 != 4) {
            return null;
        }
        v(gVar2, bVar, cls, "", "empty String (\"\")");
        return null;
    }

    public ro.k M0() {
        return this.f84371b;
    }

    protected T N(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        uo.w wVarL0 = L0();
        Class<?> clsO = o();
        String strB2 = gVar.b2();
        if (wVarL0 != null && wVarL0.h()) {
            return (T) wVarL0.v(gVar2, strB2);
        }
        if (strB2.isEmpty()) {
            return (T) M(gVar, gVar2, gVar2.G(q(), clsO, to.e.EmptyString), clsO, "empty String (\"\")");
        }
        if (V(strB2)) {
            return (T) M(gVar, gVar2, gVar2.H(q(), clsO, to.b.Fail), clsO, "blank String (all whitespace)");
        }
        if (wVarL0 != null) {
            strB2 = strB2.trim();
            if (wVarL0.e() && gVar2.G(hp.g.Integer, Integer.class, to.e.String) == to.b.TryConvert) {
                return (T) wVarL0.r(gVar2, q0(gVar2, strB2));
            }
            if (wVarL0.f() && gVar2.G(hp.g.Integer, Long.class, to.e.String) == to.b.TryConvert) {
                return (T) wVarL0.s(gVar2, w0(gVar2, strB2));
            }
            if (wVarL0.c() && gVar2.G(hp.g.Boolean, Boolean.class, to.e.String) == to.b.TryConvert) {
                String strTrim = strB2.trim();
                if ("true".equals(strTrim)) {
                    return (T) wVarL0.p(gVar2, true);
                }
                if ("false".equals(strTrim)) {
                    return (T) wVarL0.p(gVar2, false);
                }
            }
        }
        return (T) gVar2.c0(clsO, wVarL0, gVar2.Y(), "no String-argument constructor/factory method to deserialize from String value ('%s')", strB2);
    }

    public ro.k N0(ro.g gVar) {
        ro.k kVar = this.f84371b;
        return kVar != null ? kVar : gVar.C(this.f84370a);
    }

    protected T O(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        return gVar.f2(com.fasterxml.jackson.core.i.START_ARRAY) ? (T) P0(gVar, gVar2) : e(gVar, gVar2);
    }

    protected void O0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        gVar2.P0(this, com.fasterxml.jackson.core.i.END_ARRAY, "Attempted to unwrap '%s' value from an array (with `DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS`) but it contains more than one value", o().getName());
    }

    protected to.b P(ro.g gVar) {
        return gVar.H(q(), o(), to.b.Fail);
    }

    protected Object P0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        return gVar2.j0(N0(gVar2), gVar.z(), gVar, String.format("Cannot deserialize instance of %s out of %s token: nested Arrays not allowed with %s", ip.h.Y(this.f84370a), com.fasterxml.jackson.core.i.START_ARRAY, "DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS"), new Object[0]);
    }

    protected to.b Q(ro.g gVar) {
        return gVar.G(q(), o(), to.e.EmptyArray);
    }

    protected void Q0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj, String str) throws IOException {
        if (obj == null) {
            obj = o();
        }
        if (gVar2.k0(gVar, this, obj, str)) {
            return;
        }
        gVar.w2();
    }

    protected to.b R(ro.g gVar) {
        return gVar.G(q(), o(), to.e.EmptyString);
    }

    protected boolean R0(ro.l<?> lVar) {
        return ip.h.P(lVar);
    }

    protected final uo.r S(ro.g gVar, ro.d dVar, io.j0 j0Var, ro.l<?> lVar) throws JsonMappingException {
        if (j0Var == io.j0.FAIL) {
            if (dVar == null) {
                return vo.r.e(gVar.C(lVar == null ? Object.class : lVar.o()));
            }
            return vo.r.a(dVar);
        }
        if (j0Var != io.j0.AS_EMPTY) {
            if (j0Var == io.j0.SKIP) {
                return vo.q.f();
            }
            return null;
        }
        if (lVar == null) {
            return null;
        }
        if (lVar instanceof uo.d) {
            uo.d dVar2 = (uo.d) lVar;
            if (!dVar2.L0().j()) {
                ro.k kVarM0 = dVar == null ? dVar2.M0() : dVar.getType();
                return (uo.r) gVar.q(kVarM0, String.format("Cannot create empty instance of %s, no default Creator", kVarM0));
            }
        }
        ip.a aVarJ = lVar.j();
        return aVarJ == ip.a.ALWAYS_NULL ? vo.q.e() : aVarJ == ip.a.CONSTANT ? vo.q.a(lVar.k(gVar)) : new vo.p(lVar);
    }

    protected boolean S0(ro.p pVar) {
        return ip.h.P(pVar);
    }

    protected boolean T(String str) {
        return Address.ADDRESS_NULL_PLACEHOLDER.equals(str);
    }

    protected final boolean U(long j11) {
        return j11 < -2147483648L || j11 > 2147483647L;
    }

    protected boolean W(String str) {
        char cCharAt = str.charAt(0);
        if (cCharAt == 'f') {
            return "false".equals(str);
        }
        if (cCharAt == 'F') {
            return "FALSE".equals(str) || "False".equals(str);
        }
        return false;
    }

    protected final boolean X(String str) {
        int i11;
        int length = str.length();
        if (length <= 0) {
            return false;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt != '-' && cCharAt != '+') {
            i11 = 0;
        } else {
            if (length == 1) {
                return false;
            }
            i11 = 1;
        }
        while (i11 < length) {
            char cCharAt2 = str.charAt(i11);
            if (cCharAt2 > '9' || cCharAt2 < '0') {
                return false;
            }
            i11++;
        }
        return true;
    }

    protected final boolean Y(String str) {
        return "NaN".equals(str);
    }

    protected final boolean Z(String str) {
        return "-Infinity".equals(str) || "-INF".equals(str);
    }

    protected final boolean a0(String str) {
        return "Infinity".equals(str) || "INF".equals(str);
    }

    protected boolean b0(String str) {
        char cCharAt = str.charAt(0);
        if (cCharAt == 't') {
            return "true".equals(str);
        }
        if (cCharAt == 'T') {
            return "TRUE".equals(str) || "True".equals(str);
        }
        return false;
    }

    protected Number d0(Number number) {
        if (number == null) {
            return 0;
        }
        return number;
    }

    protected final Boolean e0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Class<?> cls) throws IOException {
        String strE;
        int iA = gVar.A();
        if (iA == 1) {
            strE = gVar2.E(gVar, this, cls);
        } else {
            if (iA == 3) {
                return (Boolean) L(gVar, gVar2);
            }
            if (iA != 6) {
                if (iA == 7) {
                    return H(gVar, gVar2, cls);
                }
                switch (iA) {
                    case 9:
                        return Boolean.TRUE;
                    case 10:
                        return Boolean.FALSE;
                    case 11:
                        return null;
                    default:
                        return (Boolean) gVar2.g0(cls, gVar);
                }
            }
            strE = gVar.R1();
        }
        to.b bVarC = C(gVar2, strE, hp.g.Boolean, cls);
        if (bVarC == to.b.AsNull) {
            return null;
        }
        if (bVarC == to.b.AsEmpty) {
            return Boolean.FALSE;
        }
        String strTrim = strE.trim();
        int length = strTrim.length();
        if (length == 4) {
            if (b0(strTrim)) {
                return Boolean.TRUE;
            }
        } else if (length == 5 && W(strTrim)) {
            return Boolean.FALSE;
        }
        if (F(gVar2, strTrim)) {
            return null;
        }
        return (Boolean) gVar2.p0(cls, strTrim, "only \"true\" or \"false\" recognized", new Object[0]);
    }

    protected final boolean f0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        String strE;
        int iA = gVar.A();
        Class<?> cls = Boolean.TYPE;
        if (iA != 1) {
            if (iA != 3) {
                if (iA == 6) {
                    strE = gVar.R1();
                } else {
                    if (iA == 7) {
                        return Boolean.TRUE.equals(H(gVar, gVar2, cls));
                    }
                    switch (iA) {
                        case 9:
                            return true;
                        case 11:
                            C0(gVar2);
                        case 10:
                            return false;
                    }
                }
            } else if (gVar2.t0(ro.h.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                if (gVar.p2() == com.fasterxml.jackson.core.i.START_ARRAY) {
                    return ((Boolean) P0(gVar, gVar2)).booleanValue();
                }
                boolean zF0 = f0(gVar, gVar2);
                B0(gVar, gVar2);
                return zF0;
            }
            return ((Boolean) gVar2.g0(cls, gVar)).booleanValue();
        }
        strE = gVar2.E(gVar, this, cls);
        to.b bVarC = C(gVar2, strE, hp.g.Boolean, cls);
        if (bVarC == to.b.AsNull) {
            C0(gVar2);
            return false;
        }
        if (bVarC == to.b.AsEmpty) {
            return false;
        }
        String strTrim = strE.trim();
        int length = strTrim.length();
        if (length == 4) {
            if (b0(strTrim)) {
                return true;
            }
        } else if (length == 5 && W(strTrim)) {
            return false;
        }
        if (T(strTrim)) {
            D0(gVar2, strTrim);
            return false;
        }
        return Boolean.TRUE.equals((Boolean) gVar2.p0(cls, strTrim, "only \"true\"/\"True\"/\"TRUE\" or \"false\"/\"False\"/\"FALSE\" recognized", new Object[0]));
    }

    @Override // ro.l
    public Object g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, bp.e eVar) throws IOException {
        return eVar.c(gVar, gVar2);
    }

    protected final byte g0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        String strE;
        int iA = gVar.A();
        Class<?> cls = Byte.TYPE;
        if (iA != 1) {
            if (iA != 3) {
                if (iA == 11) {
                    C0(gVar2);
                    return (byte) 0;
                }
                if (iA == 6) {
                    strE = gVar.R1();
                } else {
                    if (iA == 7) {
                        return gVar.b0();
                    }
                    if (iA == 8) {
                        to.b bVarZ = z(gVar, gVar2, cls);
                        if (bVarZ == to.b.AsNull || bVarZ == to.b.AsEmpty) {
                            return (byte) 0;
                        }
                        return gVar.b0();
                    }
                }
            } else if (gVar2.t0(ro.h.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                if (gVar.p2() == com.fasterxml.jackson.core.i.START_ARRAY) {
                    return ((Byte) P0(gVar, gVar2)).byteValue();
                }
                byte bG0 = g0(gVar, gVar2);
                B0(gVar, gVar2);
                return bG0;
            }
            return ((Byte) gVar2.i0(gVar2.C(cls), gVar)).byteValue();
        }
        strE = gVar2.E(gVar, this, cls);
        to.b bVarC = C(gVar2, strE, hp.g.Integer, cls);
        if (bVarC == to.b.AsNull) {
            C0(gVar2);
            return (byte) 0;
        }
        if (bVarC == to.b.AsEmpty) {
            return (byte) 0;
        }
        String strTrim = strE.trim();
        if (T(strTrim)) {
            D0(gVar2, strTrim);
            return (byte) 0;
        }
        try {
            int iK = ko.h.k(strTrim);
            return t(iK) ? ((Byte) gVar2.p0(this.f84370a, strTrim, "overflow, value cannot be represented as 8-bit value", new Object[0])).byteValue() : (byte) iK;
        } catch (IllegalArgumentException unused) {
            return ((Byte) gVar2.p0(this.f84370a, strTrim, "not a valid `byte` value", new Object[0])).byteValue();
        }
    }

    protected Date h0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        String strE;
        long jLongValue;
        int iA = gVar.A();
        if (iA == 1) {
            strE = gVar2.E(gVar, this, this.f84370a);
        } else {
            if (iA == 3) {
                return j0(gVar, gVar2);
            }
            if (iA == 11) {
                return (Date) d(gVar2);
            }
            if (iA != 6) {
                if (iA != 7) {
                    return (Date) gVar2.g0(this.f84370a, gVar);
                }
                try {
                    jLongValue = gVar.D0();
                } catch (StreamReadException unused) {
                    jLongValue = ((Number) gVar2.o0(this.f84370a, gVar.T0(), "not a valid 64-bit `long` for creating `java.util.Date`", new Object[0])).longValue();
                }
                return new Date(jLongValue);
            }
            strE = gVar.R1();
        }
        return i0(strE.trim(), gVar2);
    }

    protected Date i0(String str, ro.g gVar) throws IOException {
        try {
            if (!str.isEmpty()) {
                if (T(str)) {
                    return null;
                }
                return gVar.z0(str);
            }
            if (a.f84372a[B(gVar, str).ordinal()] != 1) {
                return null;
            }
            return new Date(0L);
        } catch (IllegalArgumentException e11) {
            return (Date) gVar.p0(this.f84370a, str, "not a valid representation (error: %s)", ip.h.o(e11));
        }
    }

    protected Date j0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        to.b bVarQ = Q(gVar2);
        boolean zT0 = gVar2.t0(ro.h.UNWRAP_SINGLE_VALUE_ARRAYS);
        if (zT0 || bVarQ != to.b.Fail) {
            com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
            if (iVarP2 == com.fasterxml.jackson.core.i.END_ARRAY) {
                int i11 = a.f84372a[bVarQ.ordinal()];
                if (i11 == 1) {
                    return (Date) k(gVar2);
                }
                if (i11 == 2 || i11 == 3) {
                    return (Date) d(gVar2);
                }
            } else if (zT0) {
                if (iVarP2 == com.fasterxml.jackson.core.i.START_ARRAY) {
                    return (Date) P0(gVar, gVar2);
                }
                Date dateH0 = h0(gVar, gVar2);
                B0(gVar, gVar2);
                return dateH0;
            }
        }
        return (Date) gVar2.h0(this.f84370a, com.fasterxml.jackson.core.i.START_ARRAY, gVar, null, new Object[0]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001a, code lost:
    
        if (r0 != 8) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final double l0(com.fasterxml.jackson.core.g r6, ro.g r7) throws java.io.IOException {
        /*
            r5 = this;
            int r0 = r6.A()
            r1 = 1
            java.lang.Class r2 = java.lang.Double.TYPE
            r3 = 0
            if (r0 == r1) goto L67
            r1 = 3
            if (r0 == r1) goto L39
            r1 = 11
            if (r0 == r1) goto L35
            r1 = 6
            if (r0 == r1) goto L30
            r1 = 7
            if (r0 == r1) goto L1d
            r1 = 8
            if (r0 == r1) goto L2b
            goto L5c
        L1d:
            to.b r7 = r5.D(r6, r7, r2)
            to.b r0 = to.b.AsNull
            if (r7 != r0) goto L26
            return r3
        L26:
            to.b r0 = to.b.AsEmpty
            if (r7 != r0) goto L2b
            return r3
        L2b:
            double r6 = r6.r0()
            return r6
        L30:
            java.lang.String r0 = r6.R1()
            goto L6b
        L35:
            r5.C0(r7)
            return r3
        L39:
            ro.h r0 = ro.h.UNWRAP_SINGLE_VALUE_ARRAYS
            boolean r0 = r7.t0(r0)
            if (r0 == 0) goto L5c
            com.fasterxml.jackson.core.i r0 = r6.p2()
            com.fasterxml.jackson.core.i r1 = com.fasterxml.jackson.core.i.START_ARRAY
            if (r0 != r1) goto L54
            java.lang.Object r6 = r5.P0(r6, r7)
            java.lang.Double r6 = (java.lang.Double) r6
            double r6 = r6.doubleValue()
            return r6
        L54:
            double r0 = r5.l0(r6, r7)
            r5.B0(r6, r7)
            return r0
        L5c:
            java.lang.Object r6 = r7.g0(r2, r6)
            java.lang.Number r6 = (java.lang.Number) r6
            double r6 = r6.doubleValue()
            return r6
        L67:
            java.lang.String r0 = r7.E(r6, r5, r2)
        L6b:
            java.lang.Double r1 = r5.x(r0)
            if (r1 == 0) goto L76
            double r6 = r1.doubleValue()
            return r6
        L76:
            hp.g r1 = hp.g.Integer
            to.b r1 = r5.C(r7, r0, r1, r2)
            to.b r2 = to.b.AsNull
            if (r1 != r2) goto L84
            r5.C0(r7)
            return r3
        L84:
            to.b r2 = to.b.AsEmpty
            if (r1 != r2) goto L89
            return r3
        L89:
            java.lang.String r0 = r0.trim()
            boolean r1 = r5.T(r0)
            if (r1 == 0) goto L97
            r5.D0(r7, r0)
            return r3
        L97:
            double r6 = r5.m0(r6, r7, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: wo.c0.l0(com.fasterxml.jackson.core.g, ro.g):double");
    }

    protected final double m0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, String str) throws IOException {
        try {
            return k0(str, gVar.i2(com.fasterxml.jackson.core.o.USE_FAST_DOUBLE_PARSER));
        } catch (IllegalArgumentException unused) {
            return d0((Number) gVar2.p0(Double.TYPE, str, "not a valid `double` value (as String to convert)", new Object[0])).doubleValue();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0019, code lost:
    
        if (r0 != 8) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final float n0(com.fasterxml.jackson.core.g r5, ro.g r6) throws java.io.IOException {
        /*
            r4 = this;
            int r0 = r5.A()
            r1 = 1
            java.lang.Class r2 = java.lang.Float.TYPE
            r3 = 0
            if (r0 == r1) goto L66
            r1 = 3
            if (r0 == r1) goto L38
            r1 = 11
            if (r0 == r1) goto L34
            r1 = 6
            if (r0 == r1) goto L2f
            r1 = 7
            if (r0 == r1) goto L1c
            r1 = 8
            if (r0 == r1) goto L2a
            goto L5b
        L1c:
            to.b r6 = r4.D(r5, r6, r2)
            to.b r0 = to.b.AsNull
            if (r6 != r0) goto L25
            return r3
        L25:
            to.b r0 = to.b.AsEmpty
            if (r6 != r0) goto L2a
            return r3
        L2a:
            float r5 = r5.A0()
            return r5
        L2f:
            java.lang.String r0 = r5.R1()
            goto L6a
        L34:
            r4.C0(r6)
            return r3
        L38:
            ro.h r0 = ro.h.UNWRAP_SINGLE_VALUE_ARRAYS
            boolean r0 = r6.t0(r0)
            if (r0 == 0) goto L5b
            com.fasterxml.jackson.core.i r0 = r5.p2()
            com.fasterxml.jackson.core.i r1 = com.fasterxml.jackson.core.i.START_ARRAY
            if (r0 != r1) goto L53
            java.lang.Object r5 = r4.P0(r5, r6)
            java.lang.Float r5 = (java.lang.Float) r5
            float r5 = r5.floatValue()
            return r5
        L53:
            float r0 = r4.n0(r5, r6)
            r4.B0(r5, r6)
            return r0
        L5b:
            java.lang.Object r5 = r6.g0(r2, r5)
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            return r5
        L66:
            java.lang.String r0 = r6.E(r5, r4, r2)
        L6a:
            java.lang.Float r1 = r4.y(r0)
            if (r1 == 0) goto L75
            float r5 = r1.floatValue()
            return r5
        L75:
            hp.g r1 = hp.g.Integer
            to.b r1 = r4.C(r6, r0, r1, r2)
            to.b r2 = to.b.AsNull
            if (r1 != r2) goto L83
            r4.C0(r6)
            return r3
        L83:
            to.b r2 = to.b.AsEmpty
            if (r1 != r2) goto L88
            return r3
        L88:
            java.lang.String r0 = r0.trim()
            boolean r1 = r4.T(r0)
            if (r1 == 0) goto L96
            r4.D0(r6, r0)
            return r3
        L96:
            float r5 = r4.o0(r5, r6, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: wo.c0.n0(com.fasterxml.jackson.core.g, ro.g):float");
    }

    @Override // ro.l
    public Class<?> o() {
        return this.f84370a;
    }

    protected final float o0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, String str) throws IOException {
        try {
            return ko.h.j(str, gVar.i2(com.fasterxml.jackson.core.o.USE_FAST_DOUBLE_PARSER));
        } catch (IllegalArgumentException unused) {
            return d0((Number) gVar2.p0(Float.TYPE, str, "not a valid `float` value", new Object[0])).floatValue();
        }
    }

    protected final int p0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        String strE;
        int iA = gVar.A();
        Class<?> cls = Integer.TYPE;
        if (iA != 1) {
            if (iA != 3) {
                if (iA == 11) {
                    C0(gVar2);
                    return 0;
                }
                if (iA == 6) {
                    strE = gVar.R1();
                } else {
                    if (iA == 7) {
                        return gVar.C0();
                    }
                    if (iA == 8) {
                        to.b bVarZ = z(gVar, gVar2, cls);
                        if (bVarZ == to.b.AsNull || bVarZ == to.b.AsEmpty) {
                            return 0;
                        }
                        return gVar.X1();
                    }
                }
            } else if (gVar2.t0(ro.h.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                if (gVar.p2() == com.fasterxml.jackson.core.i.START_ARRAY) {
                    return ((Integer) P0(gVar, gVar2)).intValue();
                }
                int iP0 = p0(gVar, gVar2);
                B0(gVar, gVar2);
                return iP0;
            }
            return ((Number) gVar2.g0(cls, gVar)).intValue();
        }
        strE = gVar2.E(gVar, this, cls);
        to.b bVarC = C(gVar2, strE, hp.g.Integer, cls);
        if (bVarC == to.b.AsNull) {
            C0(gVar2);
            return 0;
        }
        if (bVarC == to.b.AsEmpty) {
            return 0;
        }
        String strTrim = strE.trim();
        if (!T(strTrim)) {
            return q0(gVar2, strTrim);
        }
        D0(gVar2, strTrim);
        return 0;
    }

    protected final int q0(ro.g gVar, String str) throws IOException {
        Class<?> cls = Integer.TYPE;
        try {
            if (str.length() <= 9) {
                return ko.h.k(str);
            }
            long jM = ko.h.m(str);
            return U(jM) ? d0((Number) gVar.p0(cls, str, "Overflow: numeric value (%s) out of range of int (%d -%d)", str, Integer.MIN_VALUE, Integer.MAX_VALUE)).intValue() : (int) jM;
        } catch (IllegalArgumentException unused) {
            return d0((Number) gVar.p0(cls, str, "not a valid `int` value", new Object[0])).intValue();
        }
    }

    protected final Integer r0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Class<?> cls) throws IOException {
        String strE;
        int iA = gVar.A();
        if (iA == 1) {
            strE = gVar2.E(gVar, this, cls);
        } else {
            if (iA == 3) {
                return (Integer) L(gVar, gVar2);
            }
            if (iA == 11) {
                return (Integer) d(gVar2);
            }
            if (iA != 6) {
                if (iA == 7) {
                    return Integer.valueOf(gVar.C0());
                }
                if (iA != 8) {
                    return (Integer) gVar2.i0(N0(gVar2), gVar);
                }
                to.b bVarZ = z(gVar, gVar2, cls);
                return bVarZ == to.b.AsNull ? (Integer) d(gVar2) : bVarZ == to.b.AsEmpty ? (Integer) k(gVar2) : Integer.valueOf(gVar.X1());
            }
            strE = gVar.R1();
        }
        to.b bVarB = B(gVar2, strE);
        if (bVarB == to.b.AsNull) {
            return (Integer) d(gVar2);
        }
        if (bVarB == to.b.AsEmpty) {
            return (Integer) k(gVar2);
        }
        String strTrim = strE.trim();
        return F(gVar2, strTrim) ? (Integer) d(gVar2) : s0(gVar2, strTrim);
    }

    protected final Integer s0(ro.g gVar, String str) throws IOException {
        try {
            if (str.length() <= 9) {
                return Integer.valueOf(ko.h.k(str));
            }
            long jM = ko.h.m(str);
            return U(jM) ? (Integer) gVar.p0(Integer.class, str, "Overflow: numeric value (%s) out of range of `java.lang.Integer` (%d -%d)", str, Integer.MIN_VALUE, Integer.MAX_VALUE) : Integer.valueOf((int) jM);
        } catch (IllegalArgumentException unused) {
            return (Integer) gVar.p0(Integer.class, str, "not a valid `java.lang.Integer` value", new Object[0]);
        }
    }

    protected final boolean t(int i11) {
        return i11 < -128 || i11 > 255;
    }

    protected final Long t0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Class<?> cls) throws IOException {
        String strE;
        int iA = gVar.A();
        if (iA == 1) {
            strE = gVar2.E(gVar, this, cls);
        } else {
            if (iA == 3) {
                return (Long) L(gVar, gVar2);
            }
            if (iA == 11) {
                return (Long) d(gVar2);
            }
            if (iA != 6) {
                if (iA == 7) {
                    return Long.valueOf(gVar.D0());
                }
                if (iA != 8) {
                    return (Long) gVar2.i0(N0(gVar2), gVar);
                }
                to.b bVarZ = z(gVar, gVar2, cls);
                return bVarZ == to.b.AsNull ? (Long) d(gVar2) : bVarZ == to.b.AsEmpty ? (Long) k(gVar2) : Long.valueOf(gVar.Z1());
            }
            strE = gVar.R1();
        }
        to.b bVarB = B(gVar2, strE);
        if (bVarB == to.b.AsNull) {
            return (Long) d(gVar2);
        }
        if (bVarB == to.b.AsEmpty) {
            return (Long) k(gVar2);
        }
        String strTrim = strE.trim();
        return F(gVar2, strTrim) ? (Long) d(gVar2) : u0(gVar2, strTrim);
    }

    protected to.b u(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Class<?> cls) throws IOException {
        return G(gVar, gVar2, cls, Boolean.valueOf(gVar.a0()), to.e.Boolean);
    }

    protected final Long u0(ro.g gVar, String str) throws IOException {
        try {
            return Long.valueOf(ko.h.m(str));
        } catch (IllegalArgumentException unused) {
            return (Long) gVar.p0(Long.class, str, "not a valid `java.lang.Long` value", new Object[0]);
        }
    }

    protected to.b v(ro.g gVar, to.b bVar, Class<?> cls, Object obj, String str) throws IOException {
        if (bVar == to.b.Fail) {
            gVar.C0(this, cls, obj, "Cannot coerce %s to %s (but could if coercion was enabled using `CoercionConfig`)", str, K(cls));
        }
        return bVar;
    }

    protected final long v0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        String strE;
        int iA = gVar.A();
        Class<?> cls = Long.TYPE;
        if (iA != 1) {
            if (iA != 3) {
                if (iA == 11) {
                    C0(gVar2);
                    return 0L;
                }
                if (iA == 6) {
                    strE = gVar.R1();
                } else {
                    if (iA == 7) {
                        return gVar.D0();
                    }
                    if (iA == 8) {
                        to.b bVarZ = z(gVar, gVar2, cls);
                        if (bVarZ == to.b.AsNull || bVarZ == to.b.AsEmpty) {
                            return 0L;
                        }
                        return gVar.Z1();
                    }
                }
            } else if (gVar2.t0(ro.h.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                if (gVar.p2() == com.fasterxml.jackson.core.i.START_ARRAY) {
                    return ((Long) P0(gVar, gVar2)).longValue();
                }
                long jV0 = v0(gVar, gVar2);
                B0(gVar, gVar2);
                return jV0;
            }
            return ((Number) gVar2.g0(cls, gVar)).longValue();
        }
        strE = gVar2.E(gVar, this, cls);
        to.b bVarC = C(gVar2, strE, hp.g.Integer, cls);
        if (bVarC == to.b.AsNull) {
            C0(gVar2);
            return 0L;
        }
        if (bVarC == to.b.AsEmpty) {
            return 0L;
        }
        String strTrim = strE.trim();
        if (!T(strTrim)) {
            return w0(gVar2, strTrim);
        }
        D0(gVar2, strTrim);
        return 0L;
    }

    protected final long w0(ro.g gVar, String str) throws IOException {
        try {
            return ko.h.m(str);
        } catch (IllegalArgumentException unused) {
            return d0((Number) gVar.p0(Long.TYPE, str, "not a valid `long` value", new Object[0])).longValue();
        }
    }

    protected Double x(String str) {
        if (str.isEmpty()) {
            return null;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt == '-') {
            if (Z(str)) {
                return Double.valueOf(Double.NEGATIVE_INFINITY);
            }
            return null;
        }
        if (cCharAt == 'I') {
            if (a0(str)) {
                return Double.valueOf(Double.POSITIVE_INFINITY);
            }
            return null;
        }
        if (cCharAt == 'N' && Y(str)) {
            return Double.valueOf(Double.NaN);
        }
        return null;
    }

    protected final short x0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        String strE;
        int iA = gVar.A();
        Class<?> cls = Short.TYPE;
        if (iA != 1) {
            if (iA != 3) {
                if (iA == 11) {
                    C0(gVar2);
                    return (short) 0;
                }
                if (iA == 6) {
                    strE = gVar.R1();
                } else {
                    if (iA == 7) {
                        return gVar.d1();
                    }
                    if (iA == 8) {
                        to.b bVarZ = z(gVar, gVar2, cls);
                        if (bVarZ == to.b.AsNull || bVarZ == to.b.AsEmpty) {
                            return (short) 0;
                        }
                        return gVar.d1();
                    }
                }
            } else if (gVar2.t0(ro.h.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                if (gVar.p2() == com.fasterxml.jackson.core.i.START_ARRAY) {
                    return ((Short) P0(gVar, gVar2)).shortValue();
                }
                short sX0 = x0(gVar, gVar2);
                B0(gVar, gVar2);
                return sX0;
            }
            return ((Short) gVar2.i0(gVar2.C(cls), gVar)).shortValue();
        }
        strE = gVar2.E(gVar, this, cls);
        to.b bVarC = C(gVar2, strE, hp.g.Integer, cls);
        if (bVarC == to.b.AsNull) {
            C0(gVar2);
            return (short) 0;
        }
        if (bVarC == to.b.AsEmpty) {
            return (short) 0;
        }
        String strTrim = strE.trim();
        if (T(strTrim)) {
            D0(gVar2, strTrim);
            return (short) 0;
        }
        try {
            int iK = ko.h.k(strTrim);
            return A0(iK) ? ((Short) gVar2.p0(cls, strTrim, "overflow, value cannot be represented as 16-bit value", new Object[0])).shortValue() : (short) iK;
        } catch (IllegalArgumentException unused) {
            return ((Short) gVar2.p0(cls, strTrim, "not a valid `short` value", new Object[0])).shortValue();
        }
    }

    protected Float y(String str) {
        if (str.isEmpty()) {
            return null;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt == '-') {
            if (Z(str)) {
                return Float.valueOf(Float.NEGATIVE_INFINITY);
            }
            return null;
        }
        if (cCharAt == 'I') {
            if (a0(str)) {
                return Float.valueOf(Float.POSITIVE_INFINITY);
            }
            return null;
        }
        if (cCharAt == 'N' && Y(str)) {
            return Float.valueOf(Float.NaN);
        }
        return null;
    }

    protected final String y0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, uo.r rVar) throws IOException {
        String strB2;
        to.b bVarE = to.b.TryConvert;
        int iA = gVar.A();
        if (iA == 1) {
            return gVar2.E(gVar, this, this.f84370a);
        }
        if (iA == 12) {
            Object objV0 = gVar.v0();
            if (objV0 instanceof byte[]) {
                return gVar2.R().i((byte[]) objV0, false);
            }
            if (objV0 == null) {
                return null;
            }
            return objV0.toString();
        }
        switch (iA) {
            case 6:
                return gVar.R1();
            case 7:
                bVarE = E(gVar, gVar2, String.class);
                break;
            case 8:
                bVarE = A(gVar, gVar2, String.class);
                break;
            case 9:
            case 10:
                bVarE = u(gVar, gVar2, String.class);
                break;
        }
        return bVarE == to.b.AsNull ? (String) rVar.d(gVar2) : bVarE == to.b.AsEmpty ? "" : (!gVar.z().h() || (strB2 = gVar.b2()) == null) ? (String) gVar2.i0(N0(gVar2), gVar) : strB2;
    }

    protected to.b z(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Class<?> cls) throws IOException {
        to.b bVarG = gVar2.G(hp.g.Integer, cls, to.e.Float);
        if (bVarG != to.b.Fail) {
            return bVarG;
        }
        return v(gVar2, bVarG, cls, gVar.T0(), "Floating-point value (" + gVar.R1() + ")");
    }

    protected void z0(ro.g gVar, boolean z11, Enum<?> r52, String str) throws JsonMappingException {
        gVar.I0(this, "Cannot coerce %s to Null value as %s (%s `%s.%s` to allow)", str, J(), z11 ? "enable" : "disable", r52.getDeclaringClass().getSimpleName(), r52.name());
    }

    protected c0(ro.k kVar) {
        this.f84370a = kVar == null ? Object.class : kVar.q();
        this.f84371b = kVar;
    }

    protected c0(c0<?> c0Var) {
        this.f84370a = c0Var.f84370a;
        this.f84371b = c0Var.f84371b;
    }
}
