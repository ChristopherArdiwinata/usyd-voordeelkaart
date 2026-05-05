package wo;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.HashSet;

/* JADX INFO: compiled from: NumberDeserializers.java */
/* JADX INFO: loaded from: classes4.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashSet<String> f84516a = new HashSet<>();

    /* JADX INFO: compiled from: NumberDeserializers.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f84517a;

        static {
            int[] iArr = new int[to.b.values().length];
            f84517a = iArr;
            try {
                iArr[to.b.Fail.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f84517a[to.b.AsNull.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f84517a[to.b.AsEmpty.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: NumberDeserializers.java */
    @so.b
    public static class b extends g0<BigDecimal> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final b f84518e = new b();

        public b() {
            super((Class<?>) BigDecimal.class);
        }

        @Override // ro.l
        /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
        public BigDecimal e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            String strE;
            int iA = gVar.A();
            if (iA == 1) {
                strE = gVar2.E(gVar, this, this.f84370a);
            } else {
                if (iA == 3) {
                    return L(gVar, gVar2);
                }
                if (iA != 6) {
                    if (iA == 7) {
                        to.b bVarD = D(gVar, gVar2, this.f84370a);
                        if (bVarD == to.b.AsNull) {
                            return d(gVar2);
                        }
                        if (bVarD == to.b.AsEmpty) {
                            return (BigDecimal) k(gVar2);
                        }
                    } else if (iA != 8) {
                        return (BigDecimal) gVar2.i0(N0(gVar2), gVar);
                    }
                    return gVar.p0();
                }
                strE = gVar.R1();
            }
            to.b bVarB = B(gVar2, strE);
            if (bVarB == to.b.AsNull) {
                return d(gVar2);
            }
            if (bVarB == to.b.AsEmpty) {
                return (BigDecimal) k(gVar2);
            }
            String strTrim = strE.trim();
            if (T(strTrim)) {
                return d(gVar2);
            }
            gVar.x2().c(strTrim.length());
            try {
                return ko.h.e(strTrim, gVar.i2(com.fasterxml.jackson.core.o.USE_FAST_BIG_NUMBER_PARSER));
            } catch (IllegalArgumentException unused) {
                return (BigDecimal) gVar2.p0(this.f84370a, strTrim, "not a valid representation", new Object[0]);
            }
        }

        @Override // ro.l
        public Object k(ro.g gVar) {
            return BigDecimal.ZERO;
        }

        @Override // wo.g0, ro.l
        public final hp.g q() {
            return hp.g.Float;
        }
    }

    /* JADX INFO: compiled from: NumberDeserializers.java */
    @so.b
    public static class c extends g0<BigInteger> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f84519e = new c();

        public c() {
            super((Class<?>) BigInteger.class);
        }

        @Override // ro.l
        /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
        public BigInteger e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            String strE;
            if (gVar.j2()) {
                return gVar.E();
            }
            int iA = gVar.A();
            if (iA == 1) {
                strE = gVar2.E(gVar, this, this.f84370a);
            } else {
                if (iA == 3) {
                    return L(gVar, gVar2);
                }
                if (iA != 6) {
                    if (iA != 8) {
                        return (BigInteger) gVar2.i0(N0(gVar2), gVar);
                    }
                    to.b bVarZ = z(gVar, gVar2, this.f84370a);
                    if (bVarZ == to.b.AsNull) {
                        return d(gVar2);
                    }
                    if (bVarZ == to.b.AsEmpty) {
                        return (BigInteger) k(gVar2);
                    }
                    BigDecimal bigDecimalP0 = gVar.p0();
                    gVar.x2().b(bigDecimalP0.scale());
                    return bigDecimalP0.toBigInteger();
                }
                strE = gVar.R1();
            }
            to.b bVarB = B(gVar2, strE);
            if (bVarB == to.b.AsNull) {
                return d(gVar2);
            }
            if (bVarB == to.b.AsEmpty) {
                return (BigInteger) k(gVar2);
            }
            String strTrim = strE.trim();
            if (T(strTrim)) {
                return d(gVar2);
            }
            gVar.x2().d(strTrim.length());
            try {
                return ko.h.g(strTrim, gVar.i2(com.fasterxml.jackson.core.o.USE_FAST_BIG_NUMBER_PARSER));
            } catch (IllegalArgumentException unused) {
                return (BigInteger) gVar2.p0(this.f84370a, strTrim, "not a valid representation", new Object[0]);
            }
        }

        @Override // ro.l
        public Object k(ro.g gVar) {
            return BigInteger.ZERO;
        }

        @Override // wo.g0, ro.l
        public final hp.g q() {
            return hp.g.Integer;
        }
    }

    /* JADX INFO: compiled from: NumberDeserializers.java */
    @so.b
    public static final class d extends l<Boolean> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final d f84520i = new d(Boolean.TYPE, Boolean.FALSE);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final d f84521j = new d(Boolean.class, null);

        public d(Class<Boolean> cls, Boolean bool) {
            super(cls, hp.g.Boolean, bool, Boolean.FALSE);
        }

        @Override // ro.l
        /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
        public Boolean e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            com.fasterxml.jackson.core.i iVarZ = gVar.z();
            return iVarZ == com.fasterxml.jackson.core.i.VALUE_TRUE ? Boolean.TRUE : iVarZ == com.fasterxml.jackson.core.i.VALUE_FALSE ? Boolean.FALSE : this.f84538h ? Boolean.valueOf(f0(gVar, gVar2)) : e0(gVar, gVar2, this.f84370a);
        }

        @Override // wo.g0, wo.c0, ro.l
        /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
        public Boolean g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, bp.e eVar) throws IOException {
            com.fasterxml.jackson.core.i iVarZ = gVar.z();
            return iVarZ == com.fasterxml.jackson.core.i.VALUE_TRUE ? Boolean.TRUE : iVarZ == com.fasterxml.jackson.core.i.VALUE_FALSE ? Boolean.FALSE : this.f84538h ? Boolean.valueOf(f0(gVar, gVar2)) : e0(gVar, gVar2, this.f84370a);
        }

        @Override // wo.w.l, ro.l
        public /* bridge */ /* synthetic */ Object k(ro.g gVar) throws JsonMappingException {
            return super.k(gVar);
        }
    }

    /* JADX INFO: compiled from: NumberDeserializers.java */
    @so.b
    public static class e extends l<Byte> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final e f84522i = new e(Byte.TYPE, (byte) 0);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final e f84523j = new e(Byte.class, null);

        public e(Class<Byte> cls, Byte b11) {
            super(cls, hp.g.Integer, b11, (byte) 0);
        }

        protected Byte T0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            String strE;
            int iA = gVar.A();
            if (iA == 1) {
                strE = gVar2.E(gVar, this, this.f84370a);
            } else {
                if (iA == 3) {
                    return L(gVar, gVar2);
                }
                if (iA == 11) {
                    return d(gVar2);
                }
                if (iA != 6) {
                    if (iA == 7) {
                        return Byte.valueOf(gVar.b0());
                    }
                    if (iA != 8) {
                        return (Byte) gVar2.i0(N0(gVar2), gVar);
                    }
                    to.b bVarZ = z(gVar, gVar2, this.f84370a);
                    return bVarZ == to.b.AsNull ? d(gVar2) : bVarZ == to.b.AsEmpty ? (Byte) k(gVar2) : Byte.valueOf(gVar.b0());
                }
                strE = gVar.R1();
            }
            to.b bVarB = B(gVar2, strE);
            if (bVarB == to.b.AsNull) {
                return d(gVar2);
            }
            if (bVarB == to.b.AsEmpty) {
                return (Byte) k(gVar2);
            }
            String strTrim = strE.trim();
            if (F(gVar2, strTrim)) {
                return d(gVar2);
            }
            try {
                int iK = ko.h.k(strTrim);
                return t(iK) ? (Byte) gVar2.p0(this.f84370a, strTrim, "overflow, value cannot be represented as 8-bit value", new Object[0]) : Byte.valueOf((byte) iK);
            } catch (IllegalArgumentException unused) {
                return (Byte) gVar2.p0(this.f84370a, strTrim, "not a valid Byte value", new Object[0]);
            }
        }

        @Override // ro.l
        /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
        public Byte e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            return gVar.j2() ? Byte.valueOf(gVar.b0()) : this.f84538h ? Byte.valueOf(g0(gVar, gVar2)) : T0(gVar, gVar2);
        }

        @Override // wo.w.l, ro.l
        public /* bridge */ /* synthetic */ Object k(ro.g gVar) throws JsonMappingException {
            return super.k(gVar);
        }
    }

    /* JADX INFO: compiled from: NumberDeserializers.java */
    @so.b
    public static class f extends l<Character> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final f f84524i = new f(Character.TYPE, 0);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final f f84525j = new f(Character.class, null);

        public f(Class<Character> cls, Character ch2) {
            super(cls, hp.g.Integer, ch2, (char) 0);
        }

        @Override // ro.l
        /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
        public Character e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            ro.g gVar3;
            String strE;
            ro.g gVar4;
            int iA = gVar.A();
            if (iA == 1) {
                gVar3 = gVar2;
                strE = gVar3.E(gVar, this, this.f84370a);
            } else {
                if (iA == 3) {
                    return L(gVar, gVar2);
                }
                if (iA == 11) {
                    if (this.f84538h) {
                        C0(gVar2);
                    }
                    return d(gVar2);
                }
                if (iA != 6) {
                    if (iA != 7) {
                        return (Character) gVar2.i0(N0(gVar2), gVar);
                    }
                    to.b bVarG = gVar2.G(q(), this.f84370a, to.e.Integer);
                    int i11 = a.f84517a[bVarG.ordinal()];
                    if (i11 == 1) {
                        gVar4 = gVar2;
                        v(gVar4, bVarG, this.f84370a, gVar.T0(), "Integer value (" + gVar.R1() + ")");
                    } else {
                        if (i11 != 2) {
                            if (i11 == 3) {
                                return (Character) k(gVar2);
                            }
                            int iC0 = gVar.C0();
                            return (iC0 < 0 || iC0 > 65535) ? (Character) gVar2.o0(o(), Integer.valueOf(iC0), "value outside valid Character range (0x0000 - 0xFFFF)", new Object[0]) : Character.valueOf((char) iC0);
                        }
                        gVar4 = gVar2;
                    }
                    return d(gVar4);
                }
                gVar3 = gVar2;
                strE = gVar.R1();
            }
            if (strE.length() == 1) {
                return Character.valueOf(strE.charAt(0));
            }
            to.b bVarB = B(gVar3, strE);
            if (bVarB == to.b.AsNull) {
                return d(gVar3);
            }
            if (bVarB == to.b.AsEmpty) {
                return (Character) k(gVar3);
            }
            String strTrim = strE.trim();
            return F(gVar3, strTrim) ? d(gVar3) : (Character) gVar3.p0(o(), strTrim, "Expected either Integer value code or 1-character String", new Object[0]);
        }

        @Override // wo.w.l, ro.l
        public /* bridge */ /* synthetic */ Object k(ro.g gVar) throws JsonMappingException {
            return super.k(gVar);
        }
    }

    /* JADX INFO: compiled from: NumberDeserializers.java */
    @so.b
    public static class g extends l<Double> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final g f84526i = new g(Double.TYPE, Double.valueOf(0.0d));

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final g f84527j = new g(Double.class, null);

        public g(Class<Double> cls, Double d11) {
            super(cls, hp.g.Float, d11, Double.valueOf(0.0d));
        }

        protected final Double T0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            String strE;
            int iA = gVar.A();
            if (iA == 1) {
                strE = gVar2.E(gVar, this, this.f84370a);
            } else {
                if (iA == 3) {
                    return L(gVar, gVar2);
                }
                if (iA == 11) {
                    return d(gVar2);
                }
                if (iA != 6) {
                    if (iA == 7) {
                        to.b bVarD = D(gVar, gVar2, this.f84370a);
                        if (bVarD == to.b.AsNull) {
                            return d(gVar2);
                        }
                        if (bVarD == to.b.AsEmpty) {
                            return (Double) k(gVar2);
                        }
                    } else if (iA != 8) {
                        return (Double) gVar2.i0(N0(gVar2), gVar);
                    }
                    return Double.valueOf(gVar.r0());
                }
                strE = gVar.R1();
            }
            Double dX = x(strE);
            if (dX != null) {
                return dX;
            }
            to.b bVarB = B(gVar2, strE);
            if (bVarB == to.b.AsNull) {
                return d(gVar2);
            }
            if (bVarB == to.b.AsEmpty) {
                return (Double) k(gVar2);
            }
            String strTrim = strE.trim();
            if (F(gVar2, strTrim)) {
                return d(gVar2);
            }
            gVar.x2().c(strTrim.length());
            try {
                return Double.valueOf(c0.k0(strTrim, gVar.i2(com.fasterxml.jackson.core.o.USE_FAST_DOUBLE_PARSER)));
            } catch (IllegalArgumentException unused) {
                return (Double) gVar2.p0(this.f84370a, strTrim, "not a valid `Double` value", new Object[0]);
            }
        }

        @Override // ro.l
        /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
        public Double e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            return gVar.f2(com.fasterxml.jackson.core.i.VALUE_NUMBER_FLOAT) ? Double.valueOf(gVar.r0()) : this.f84538h ? Double.valueOf(l0(gVar, gVar2)) : T0(gVar, gVar2);
        }

        @Override // wo.g0, wo.c0, ro.l
        /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
        public Double g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, bp.e eVar) throws IOException {
            return gVar.f2(com.fasterxml.jackson.core.i.VALUE_NUMBER_FLOAT) ? Double.valueOf(gVar.r0()) : this.f84538h ? Double.valueOf(l0(gVar, gVar2)) : T0(gVar, gVar2);
        }

        @Override // wo.w.l, ro.l
        public /* bridge */ /* synthetic */ Object k(ro.g gVar) throws JsonMappingException {
            return super.k(gVar);
        }
    }

    /* JADX INFO: compiled from: NumberDeserializers.java */
    @so.b
    public static class h extends l<Float> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final h f84528i = new h(Float.TYPE, Float.valueOf(0.0f));

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final h f84529j = new h(Float.class, null);

        public h(Class<Float> cls, Float f11) {
            super(cls, hp.g.Float, f11, Float.valueOf(0.0f));
        }

        protected final Float T0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            String strE;
            int iA = gVar.A();
            if (iA == 1) {
                strE = gVar2.E(gVar, this, this.f84370a);
            } else {
                if (iA == 3) {
                    return L(gVar, gVar2);
                }
                if (iA == 11) {
                    return d(gVar2);
                }
                if (iA != 6) {
                    if (iA == 7) {
                        to.b bVarD = D(gVar, gVar2, this.f84370a);
                        if (bVarD == to.b.AsNull) {
                            return d(gVar2);
                        }
                        if (bVarD == to.b.AsEmpty) {
                            return (Float) k(gVar2);
                        }
                    } else if (iA != 8) {
                        return (Float) gVar2.i0(N0(gVar2), gVar);
                    }
                    return Float.valueOf(gVar.A0());
                }
                strE = gVar.R1();
            }
            Float fY = y(strE);
            if (fY != null) {
                return fY;
            }
            to.b bVarB = B(gVar2, strE);
            if (bVarB == to.b.AsNull) {
                return d(gVar2);
            }
            if (bVarB == to.b.AsEmpty) {
                return (Float) k(gVar2);
            }
            String strTrim = strE.trim();
            if (F(gVar2, strTrim)) {
                return d(gVar2);
            }
            try {
                return Float.valueOf(ko.h.j(strTrim, gVar.i2(com.fasterxml.jackson.core.o.USE_FAST_DOUBLE_PARSER)));
            } catch (IllegalArgumentException unused) {
                return (Float) gVar2.p0(this.f84370a, strTrim, "not a valid `Float` value", new Object[0]);
            }
        }

        @Override // ro.l
        /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
        public Float e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            return gVar.f2(com.fasterxml.jackson.core.i.VALUE_NUMBER_FLOAT) ? Float.valueOf(gVar.A0()) : this.f84538h ? Float.valueOf(n0(gVar, gVar2)) : T0(gVar, gVar2);
        }

        @Override // wo.w.l, ro.l
        public /* bridge */ /* synthetic */ Object k(ro.g gVar) throws JsonMappingException {
            return super.k(gVar);
        }
    }

    /* JADX INFO: compiled from: NumberDeserializers.java */
    @so.b
    public static final class i extends l<Integer> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final i f84530i = new i(Integer.TYPE, 0);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final i f84531j = new i(Integer.class, null);

        public i(Class<Integer> cls, Integer num) {
            super(cls, hp.g.Integer, num, 0);
        }

        @Override // ro.l
        /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
        public Integer e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            return gVar.j2() ? Integer.valueOf(gVar.C0()) : this.f84538h ? Integer.valueOf(p0(gVar, gVar2)) : r0(gVar, gVar2, Integer.class);
        }

        @Override // wo.g0, wo.c0, ro.l
        /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
        public Integer g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, bp.e eVar) throws IOException {
            return gVar.j2() ? Integer.valueOf(gVar.C0()) : this.f84538h ? Integer.valueOf(p0(gVar, gVar2)) : r0(gVar, gVar2, Integer.class);
        }

        @Override // wo.w.l, ro.l
        public /* bridge */ /* synthetic */ Object k(ro.g gVar) throws JsonMappingException {
            return super.k(gVar);
        }

        @Override // ro.l
        public boolean p() {
            return true;
        }
    }

    /* JADX INFO: compiled from: NumberDeserializers.java */
    @so.b
    public static final class j extends l<Long> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final j f84532i = new j(Long.TYPE, 0L);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final j f84533j = new j(Long.class, null);

        public j(Class<Long> cls, Long l11) {
            super(cls, hp.g.Integer, l11, 0L);
        }

        @Override // ro.l
        /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
        public Long e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            return gVar.j2() ? Long.valueOf(gVar.D0()) : this.f84538h ? Long.valueOf(v0(gVar, gVar2)) : t0(gVar, gVar2, Long.class);
        }

        @Override // wo.w.l, ro.l
        public /* bridge */ /* synthetic */ Object k(ro.g gVar) throws JsonMappingException {
            return super.k(gVar);
        }

        @Override // ro.l
        public boolean p() {
            return true;
        }
    }

    /* JADX INFO: compiled from: NumberDeserializers.java */
    @so.b
    public static class k extends g0<Object> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final k f84534e = new k();

        public k() {
            super((Class<?>) Number.class);
        }

        @Override // ro.l
        public Object e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            String strE;
            int iA = gVar.A();
            if (iA == 1) {
                strE = gVar2.E(gVar, this, this.f84370a);
            } else {
                if (iA == 3) {
                    return L(gVar, gVar2);
                }
                if (iA != 6) {
                    return iA != 7 ? iA != 8 ? gVar2.i0(N0(gVar2), gVar) : (!gVar2.t0(ro.h.USE_BIG_DECIMAL_FOR_FLOATS) || gVar.m2()) ? gVar.T0() : gVar.p0() : gVar2.q0(c0.f84368c) ? I(gVar, gVar2) : gVar.T0();
                }
                strE = gVar.R1();
            }
            to.b bVarB = B(gVar2, strE);
            if (bVarB == to.b.AsNull) {
                return d(gVar2);
            }
            if (bVarB == to.b.AsEmpty) {
                return k(gVar2);
            }
            String strTrim = strE.trim();
            if (T(strTrim)) {
                return d(gVar2);
            }
            if (a0(strTrim)) {
                return Double.valueOf(Double.POSITIVE_INFINITY);
            }
            if (Z(strTrim)) {
                return Double.valueOf(Double.NEGATIVE_INFINITY);
            }
            if (Y(strTrim)) {
                return Double.valueOf(Double.NaN);
            }
            try {
                if (!X(strTrim)) {
                    gVar.x2().c(strTrim.length());
                    return gVar2.t0(ro.h.USE_BIG_DECIMAL_FOR_FLOATS) ? ko.h.e(strTrim, gVar.i2(com.fasterxml.jackson.core.o.USE_FAST_BIG_NUMBER_PARSER)) : Double.valueOf(ko.h.i(strTrim, gVar.i2(com.fasterxml.jackson.core.o.USE_FAST_DOUBLE_PARSER)));
                }
                gVar.x2().d(strTrim.length());
                if (gVar2.t0(ro.h.USE_BIG_INTEGER_FOR_INTS)) {
                    return ko.h.g(strTrim, gVar.i2(com.fasterxml.jackson.core.o.USE_FAST_BIG_NUMBER_PARSER));
                }
                long jM = ko.h.m(strTrim);
                return (gVar2.t0(ro.h.USE_LONG_FOR_INTS) || jM > 2147483647L || jM < -2147483648L) ? Long.valueOf(jM) : Integer.valueOf((int) jM);
            } catch (IllegalArgumentException unused) {
                return gVar2.p0(this.f84370a, strTrim, "not a valid number", new Object[0]);
            }
        }

        @Override // wo.g0, wo.c0, ro.l
        public Object g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, bp.e eVar) throws IOException {
            int iA = gVar.A();
            return (iA == 6 || iA == 7 || iA == 8) ? e(gVar, gVar2) : eVar.f(gVar, gVar2);
        }

        @Override // wo.g0, ro.l
        public final hp.g q() {
            return hp.g.Integer;
        }
    }

    /* JADX INFO: compiled from: NumberDeserializers.java */
    protected static abstract class l<T> extends g0<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected final hp.g f84535e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected final T f84536f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected final T f84537g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        protected final boolean f84538h;

        protected l(Class<T> cls, hp.g gVar, T t11, T t12) {
            super((Class<?>) cls);
            this.f84535e = gVar;
            this.f84536f = t11;
            this.f84537g = t12;
            this.f84538h = cls.isPrimitive();
        }

        @Override // ro.l, uo.r
        public final T d(ro.g gVar) throws JsonMappingException {
            if (this.f84538h && gVar.t0(ro.h.FAIL_ON_NULL_FOR_PRIMITIVES)) {
                gVar.I0(this, "Cannot map `null` into type %s (set DeserializationConfig.DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES to 'false' to allow)", ip.h.h(o()));
            }
            return this.f84536f;
        }

        @Override // ro.l
        public Object k(ro.g gVar) throws JsonMappingException {
            return this.f84537g;
        }

        @Override // wo.g0, ro.l
        public final hp.g q() {
            return this.f84535e;
        }
    }

    /* JADX INFO: compiled from: NumberDeserializers.java */
    @so.b
    public static class m extends l<Short> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final m f84539i = new m(Short.TYPE, 0);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final m f84540j = new m(Short.class, null);

        public m(Class<Short> cls, Short sh2) {
            super(cls, hp.g.Integer, sh2, (short) 0);
        }

        protected Short T0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            String strE;
            int iA = gVar.A();
            if (iA == 1) {
                strE = gVar2.E(gVar, this, this.f84370a);
            } else {
                if (iA == 3) {
                    return L(gVar, gVar2);
                }
                if (iA == 11) {
                    return d(gVar2);
                }
                if (iA != 6) {
                    if (iA == 7) {
                        return Short.valueOf(gVar.d1());
                    }
                    if (iA != 8) {
                        return (Short) gVar2.i0(N0(gVar2), gVar);
                    }
                    to.b bVarZ = z(gVar, gVar2, this.f84370a);
                    return bVarZ == to.b.AsNull ? d(gVar2) : bVarZ == to.b.AsEmpty ? (Short) k(gVar2) : Short.valueOf(gVar.d1());
                }
                strE = gVar.R1();
            }
            to.b bVarB = B(gVar2, strE);
            if (bVarB == to.b.AsNull) {
                return d(gVar2);
            }
            if (bVarB == to.b.AsEmpty) {
                return (Short) k(gVar2);
            }
            String strTrim = strE.trim();
            if (F(gVar2, strTrim)) {
                return d(gVar2);
            }
            try {
                int iK = ko.h.k(strTrim);
                return A0(iK) ? (Short) gVar2.p0(this.f84370a, strTrim, "overflow, value cannot be represented as 16-bit value", new Object[0]) : Short.valueOf((short) iK);
            } catch (IllegalArgumentException unused) {
                return (Short) gVar2.p0(this.f84370a, strTrim, "not a valid Short value", new Object[0]);
            }
        }

        @Override // ro.l
        /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
        public Short e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            return gVar.j2() ? Short.valueOf(gVar.d1()) : this.f84538h ? Short.valueOf(x0(gVar, gVar2)) : T0(gVar, gVar2);
        }

        @Override // wo.w.l, ro.l
        public /* bridge */ /* synthetic */ Object k(ro.g gVar) throws JsonMappingException {
            return super.k(gVar);
        }
    }

    static {
        Class[] clsArr = {Boolean.class, Byte.class, Short.class, Character.class, Integer.class, Long.class, Float.class, Double.class, Number.class, BigDecimal.class, BigInteger.class};
        for (int i11 = 0; i11 < 11; i11++) {
            f84516a.add(clsArr[i11].getName());
        }
    }

    public static ro.l<?> a(Class<?> cls, String str) {
        if (cls.isPrimitive()) {
            if (cls == Integer.TYPE) {
                return i.f84530i;
            }
            if (cls == Boolean.TYPE) {
                return d.f84520i;
            }
            if (cls == Long.TYPE) {
                return j.f84532i;
            }
            if (cls == Double.TYPE) {
                return g.f84526i;
            }
            if (cls == Character.TYPE) {
                return f.f84524i;
            }
            if (cls == Byte.TYPE) {
                return e.f84522i;
            }
            if (cls == Short.TYPE) {
                return m.f84539i;
            }
            if (cls == Float.TYPE) {
                return h.f84528i;
            }
            if (cls == Void.TYPE) {
                return v.f84515e;
            }
        } else {
            if (!f84516a.contains(str)) {
                return null;
            }
            if (cls == Integer.class) {
                return i.f84531j;
            }
            if (cls == Boolean.class) {
                return d.f84521j;
            }
            if (cls == Long.class) {
                return j.f84533j;
            }
            if (cls == Double.class) {
                return g.f84527j;
            }
            if (cls == Character.class) {
                return f.f84525j;
            }
            if (cls == Byte.class) {
                return e.f84523j;
            }
            if (cls == Short.class) {
                return m.f84540j;
            }
            if (cls == Float.class) {
                return h.f84529j;
            }
            if (cls == Number.class) {
                return k.f84534e;
            }
            if (cls == BigDecimal.class) {
                return b.f84518e;
            }
            if (cls == BigInteger.class) {
                return c.f84519e;
            }
        }
        throw new IllegalArgumentException("Internal error: can't find deserializer for " + cls.getName());
    }
}
