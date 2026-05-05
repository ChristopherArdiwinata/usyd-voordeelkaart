package ip;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.e;
import com.fasterxml.jackson.core.g;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.TreeMap;

/* JADX INFO: compiled from: TokenBuffer.java */
/* JADX INFO: loaded from: classes4.dex */
public class b0 extends com.fasterxml.jackson.core.e {
    protected static final int A = e.b.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected com.fasterxml.jackson.core.j f39864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected com.fasterxml.jackson.core.h f39865f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected com.fasterxml.jackson.core.n f39867h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected boolean f39868i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected boolean f39869j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected boolean f39870k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected boolean f39871l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected boolean f39872m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected c f39873n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected c f39874o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected int f39875p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected Object f39876q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected Object f39877r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected boolean f39878x = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f39866g = A;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected no.e f39879y = no.e.r(null);

    /* JADX INFO: compiled from: TokenBuffer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f39880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f39881b;

        static {
            int[] iArr = new int[g.b.values().length];
            f39881b = iArr;
            try {
                iArr[g.b.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39881b[g.b.BIG_INTEGER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[com.fasterxml.jackson.core.i.values().length];
            f39880a = iArr2;
            try {
                iArr2[com.fasterxml.jackson.core.i.START_OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f39880a[com.fasterxml.jackson.core.i.END_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f39880a[com.fasterxml.jackson.core.i.START_ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f39880a[com.fasterxml.jackson.core.i.END_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f39880a[com.fasterxml.jackson.core.i.FIELD_NAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f39880a[com.fasterxml.jackson.core.i.VALUE_STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f39880a[com.fasterxml.jackson.core.i.VALUE_NUMBER_INT.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f39880a[com.fasterxml.jackson.core.i.VALUE_NUMBER_FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f39880a[com.fasterxml.jackson.core.i.VALUE_TRUE.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f39880a[com.fasterxml.jackson.core.i.VALUE_FALSE.ordinal()] = 10;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f39880a[com.fasterxml.jackson.core.i.VALUE_NULL.ordinal()] = 11;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f39880a[com.fasterxml.jackson.core.i.VALUE_EMBEDDED_OBJECT.ordinal()] = 12;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    /* JADX INFO: compiled from: TokenBuffer.java */
    protected static final class b extends jo.c {
        protected c0 B;
        protected boolean C;
        protected transient qo.c D;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        protected com.fasterxml.jackson.core.j f39882o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        protected com.fasterxml.jackson.core.n f39883p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        protected final boolean f39884q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        protected final boolean f39885r;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        protected final boolean f39886x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        protected c f39887y;
        protected com.fasterxml.jackson.core.f E = null;
        protected int A = -1;

        public b(c cVar, com.fasterxml.jackson.core.j jVar, boolean z11, boolean z12, com.fasterxml.jackson.core.h hVar, com.fasterxml.jackson.core.n nVar) {
            this.f39887y = cVar;
            this.f39882o = jVar;
            this.f39883p = nVar;
            this.B = c0.n(hVar);
            this.f39884q = z11;
            this.f39885r = z12;
            this.f39886x = z11 || z12;
        }

        private final boolean d3(Number number) {
            return (number instanceof Short) || (number instanceof Byte);
        }

        private final boolean e3(Number number) {
            return (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
        }

        private Number f3(boolean z11) throws IOException {
            Z2();
            Object objC3 = c3();
            if (objC3 instanceof Number) {
                return (Number) objC3;
            }
            if (!(objC3 instanceof String)) {
                throw new IllegalStateException("Internal error: entry should be a Number, but is of type " + h.h(objC3));
            }
            String str = (String) objC3;
            int length = str.length();
            if (this.f42449c == com.fasterxml.jackson.core.i.VALUE_NUMBER_INT) {
                return (z11 || length >= 19) ? ko.h.g(str, i2(com.fasterxml.jackson.core.o.USE_FAST_BIG_NUMBER_PARSER)) : length >= 10 ? Long.valueOf(ko.h.m(str)) : Integer.valueOf(ko.h.k(str));
            }
            if (!z11) {
                return Double.valueOf(ko.h.i(str, i2(com.fasterxml.jackson.core.o.USE_FAST_DOUBLE_PARSER)));
            }
            BigDecimal bigDecimalE = ko.h.e(str, i2(com.fasterxml.jackson.core.o.USE_FAST_BIG_NUMBER_PARSER));
            if (bigDecimalE != null) {
                return bigDecimalE;
            }
            throw new IllegalStateException("Internal error: failed to parse number '" + str + "'");
        }

        @Override // com.fasterxml.jackson.core.g
        public float A0() throws IOException {
            return T0().floatValue();
        }

        @Override // jo.c
        protected void B2() {
            P2();
        }

        @Override // com.fasterxml.jackson.core.g
        public int C0() throws IOException {
            Number numberT0 = this.f42449c == com.fasterxml.jackson.core.i.VALUE_NUMBER_INT ? (Number) c3() : T0();
            return ((numberT0 instanceof Integer) || d3(numberT0)) ? numberT0.intValue() : a3(numberT0);
        }

        @Override // com.fasterxml.jackson.core.g
        public long D0() throws IOException {
            Number numberT0 = this.f42449c == com.fasterxml.jackson.core.i.VALUE_NUMBER_INT ? (Number) c3() : T0();
            return ((numberT0 instanceof Long) || e3(numberT0)) ? numberT0.longValue() : b3(numberT0);
        }

        @Override // com.fasterxml.jackson.core.g
        public BigInteger E() throws IOException {
            Number numberF3 = f3(true);
            if (numberF3 instanceof BigInteger) {
                return (BigInteger) numberF3;
            }
            if (!(numberF3 instanceof BigDecimal)) {
                return BigInteger.valueOf(numberF3.longValue());
            }
            BigDecimal bigDecimal = (BigDecimal) numberF3;
            x2().b(bigDecimal.scale());
            return bigDecimal.toBigInteger();
        }

        @Override // com.fasterxml.jackson.core.g
        public g.b P0() throws IOException {
            Object objW0 = W0();
            if (objW0 instanceof Integer) {
                return g.b.INT;
            }
            if (objW0 instanceof Long) {
                return g.b.LONG;
            }
            if (objW0 instanceof Double) {
                return g.b.DOUBLE;
            }
            if (objW0 instanceof BigDecimal) {
                return g.b.BIG_DECIMAL;
            }
            if (objW0 instanceof BigInteger) {
                return g.b.BIG_INTEGER;
            }
            if (objW0 instanceof Float) {
                return g.b.FLOAT;
            }
            if (objW0 instanceof Short) {
                return g.b.INT;
            }
            if (objW0 instanceof String) {
                return this.f42449c == com.fasterxml.jackson.core.i.VALUE_NUMBER_FLOAT ? g.b.BIG_DECIMAL : g.b.BIG_INTEGER;
            }
            return null;
        }

        @Override // jo.c, com.fasterxml.jackson.core.g
        public String R1() {
            com.fasterxml.jackson.core.i iVar = this.f42449c;
            if (iVar == com.fasterxml.jackson.core.i.VALUE_STRING || iVar == com.fasterxml.jackson.core.i.FIELD_NAME) {
                Object objC3 = c3();
                return objC3 instanceof String ? (String) objC3 : h.b0(objC3);
            }
            if (iVar == null) {
                return null;
            }
            int i11 = a.f39880a[iVar.ordinal()];
            return (i11 == 7 || i11 == 8) ? h.b0(c3()) : this.f42449c.b();
        }

        @Override // com.fasterxml.jackson.core.g
        public byte[] S(com.fasterxml.jackson.core.a aVar) throws IOException {
            if (this.f42449c == com.fasterxml.jackson.core.i.VALUE_EMBEDDED_OBJECT) {
                Object objC3 = c3();
                if (objC3 instanceof byte[]) {
                    return (byte[]) objC3;
                }
            }
            if (this.f42449c != com.fasterxml.jackson.core.i.VALUE_STRING) {
                throw e("Current token (" + this.f42449c + ") not VALUE_STRING (or VALUE_EMBEDDED_OBJECT with byte[]), cannot access as binary");
            }
            String strR1 = R1();
            if (strR1 == null) {
                return null;
            }
            qo.c cVar = this.D;
            if (cVar == null) {
                cVar = new qo.c(100);
                this.D = cVar;
            } else {
                cVar.reset();
            }
            z2(strR1, cVar, aVar);
            return cVar.s();
        }

        @Override // com.fasterxml.jackson.core.g
        public char[] S1() {
            String strR1 = R1();
            if (strR1 == null) {
                return null;
            }
            return strR1.toCharArray();
        }

        @Override // com.fasterxml.jackson.core.g
        public final Number T0() throws IOException {
            return f3(false);
        }

        @Override // com.fasterxml.jackson.core.g
        public int T1() {
            String strR1 = R1();
            if (strR1 == null) {
                return 0;
            }
            return strR1.length();
        }

        @Override // com.fasterxml.jackson.core.g
        public int U1() {
            return 0;
        }

        @Override // com.fasterxml.jackson.core.g
        public com.fasterxml.jackson.core.f V1() {
            return h0();
        }

        @Override // com.fasterxml.jackson.core.g
        public Object W0() throws IOException {
            Z2();
            return c3();
        }

        @Override // com.fasterxml.jackson.core.g
        public Object W1() {
            return this.f39887y.i(this.A);
        }

        @Override // com.fasterxml.jackson.core.g
        public Object X0() {
            return this.f39887y.h(this.A);
        }

        protected final void Z2() throws JacksonException {
            com.fasterxml.jackson.core.i iVar = this.f42449c;
            if (iVar == null || !iVar.d()) {
                throw e("Current token (" + this.f42449c + ") not numeric, cannot use numeric value accessors");
            }
        }

        protected int a3(Number number) throws IOException {
            if (number instanceof Long) {
                long jLongValue = number.longValue();
                int i11 = (int) jLongValue;
                if (i11 != jLongValue) {
                    T2();
                }
                return i11;
            }
            if (number instanceof BigInteger) {
                BigInteger bigInteger = (BigInteger) number;
                if (jo.c.f42441g.compareTo(bigInteger) > 0 || jo.c.f42442h.compareTo(bigInteger) < 0) {
                    T2();
                }
            } else {
                if ((number instanceof Double) || (number instanceof Float)) {
                    double dDoubleValue = number.doubleValue();
                    if (dDoubleValue < -2.147483648E9d || dDoubleValue > 2.147483647E9d) {
                        T2();
                    }
                    return (int) dDoubleValue;
                }
                if (number instanceof BigDecimal) {
                    BigDecimal bigDecimal = (BigDecimal) number;
                    if (jo.c.f42447m.compareTo(bigDecimal) > 0 || jo.c.f42448n.compareTo(bigDecimal) < 0) {
                        T2();
                    }
                } else {
                    P2();
                }
            }
            return number.intValue();
        }

        @Override // com.fasterxml.jackson.core.g
        public com.fasterxml.jackson.core.h b1() {
            return this.B;
        }

        protected long b3(Number number) throws IOException {
            if (number instanceof BigInteger) {
                BigInteger bigInteger = (BigInteger) number;
                if (jo.c.f42443i.compareTo(bigInteger) > 0 || jo.c.f42444j.compareTo(bigInteger) < 0) {
                    W2();
                }
            } else {
                if ((number instanceof Double) || (number instanceof Float)) {
                    double dDoubleValue = number.doubleValue();
                    if (dDoubleValue < -9.223372036854776E18d || dDoubleValue > 9.223372036854776E18d) {
                        W2();
                    }
                    return (long) dDoubleValue;
                }
                if (number instanceof BigDecimal) {
                    BigDecimal bigDecimal = (BigDecimal) number;
                    if (jo.c.f42445k.compareTo(bigDecimal) > 0 || jo.c.f42446l.compareTo(bigDecimal) < 0) {
                        W2();
                    }
                } else {
                    P2();
                }
            }
            return number.longValue();
        }

        @Override // com.fasterxml.jackson.core.g
        public qo.i<com.fasterxml.jackson.core.m> c1() {
            return com.fasterxml.jackson.core.g.f14824b;
        }

        protected final Object c3() {
            return this.f39887y.j(this.A);
        }

        @Override // com.fasterxml.jackson.core.g, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.C) {
                return;
            }
            this.C = true;
        }

        @Override // com.fasterxml.jackson.core.g
        public com.fasterxml.jackson.core.j d0() {
            return this.f39882o;
        }

        @Override // com.fasterxml.jackson.core.g
        public boolean e2() {
            return false;
        }

        @Override // com.fasterxml.jackson.core.g
        public boolean g() {
            return this.f39885r;
        }

        public void g3(com.fasterxml.jackson.core.f fVar) {
            this.E = fVar;
        }

        @Override // com.fasterxml.jackson.core.g
        public com.fasterxml.jackson.core.f h0() {
            com.fasterxml.jackson.core.f fVar = this.E;
            return fVar == null ? com.fasterxml.jackson.core.f.f14817g : fVar;
        }

        @Override // jo.c, com.fasterxml.jackson.core.g
        public String i0() {
            return u();
        }

        @Override // com.fasterxml.jackson.core.g
        public boolean k() {
            return this.f39884q;
        }

        @Override // com.fasterxml.jackson.core.g
        public boolean m2() {
            if (this.f42449c == com.fasterxml.jackson.core.i.VALUE_NUMBER_FLOAT) {
                Object objC3 = c3();
                if (objC3 instanceof Double) {
                    Double d11 = (Double) objC3;
                    return d11.isNaN() || d11.isInfinite();
                }
                if (objC3 instanceof Float) {
                    Float f11 = (Float) objC3;
                    return f11.isNaN() || f11.isInfinite();
                }
            }
            return false;
        }

        @Override // com.fasterxml.jackson.core.g
        public String n2() throws IOException {
            c cVar;
            if (!this.C && (cVar = this.f39887y) != null) {
                int i11 = this.A + 1;
                if (i11 < 16) {
                    com.fasterxml.jackson.core.i iVarQ = cVar.q(i11);
                    com.fasterxml.jackson.core.i iVar = com.fasterxml.jackson.core.i.FIELD_NAME;
                    if (iVarQ == iVar) {
                        this.A = i11;
                        this.f42449c = iVar;
                        Object objJ = this.f39887y.j(i11);
                        String string = objJ instanceof String ? (String) objJ : objJ.toString();
                        this.B.p(string);
                        return string;
                    }
                }
                if (p2() == com.fasterxml.jackson.core.i.FIELD_NAME) {
                    return u();
                }
            }
            return null;
        }

        @Override // com.fasterxml.jackson.core.g
        public BigDecimal p0() throws IOException {
            Number numberF3 = f3(true);
            return numberF3 instanceof BigDecimal ? (BigDecimal) numberF3 : numberF3 instanceof Integer ? BigDecimal.valueOf(numberF3.intValue()) : numberF3 instanceof Long ? BigDecimal.valueOf(numberF3.longValue()) : numberF3 instanceof BigInteger ? new BigDecimal((BigInteger) numberF3) : BigDecimal.valueOf(numberF3.doubleValue());
        }

        @Override // jo.c, com.fasterxml.jackson.core.g
        public com.fasterxml.jackson.core.i p2() throws IOException {
            c cVar;
            if (this.C || (cVar = this.f39887y) == null) {
                return null;
            }
            int i11 = this.A + 1;
            this.A = i11;
            if (i11 >= 16) {
                this.A = 0;
                c cVarL = cVar.l();
                this.f39887y = cVarL;
                if (cVarL == null) {
                    return null;
                }
            }
            com.fasterxml.jackson.core.i iVarQ = this.f39887y.q(this.A);
            this.f42449c = iVarQ;
            if (iVarQ == com.fasterxml.jackson.core.i.FIELD_NAME) {
                Object objC3 = c3();
                this.B.p(objC3 instanceof String ? (String) objC3 : objC3.toString());
            } else if (iVarQ == com.fasterxml.jackson.core.i.START_OBJECT) {
                this.B = this.B.m();
            } else if (iVarQ == com.fasterxml.jackson.core.i.START_ARRAY) {
                this.B = this.B.l();
            } else if (iVarQ == com.fasterxml.jackson.core.i.END_OBJECT || iVarQ == com.fasterxml.jackson.core.i.END_ARRAY) {
                this.B = this.B.o();
            } else {
                this.B.q();
            }
            return this.f42449c;
        }

        @Override // com.fasterxml.jackson.core.g
        public double r0() throws IOException {
            return T0().doubleValue();
        }

        @Override // com.fasterxml.jackson.core.g
        public int s2(com.fasterxml.jackson.core.a aVar, OutputStream outputStream) throws IOException {
            byte[] bArrS = S(aVar);
            if (bArrS == null) {
                return 0;
            }
            outputStream.write(bArrS, 0, bArrS.length);
            return bArrS.length;
        }

        @Override // com.fasterxml.jackson.core.g
        public String u() {
            com.fasterxml.jackson.core.i iVar = this.f42449c;
            return (iVar == com.fasterxml.jackson.core.i.START_OBJECT || iVar == com.fasterxml.jackson.core.i.START_ARRAY) ? this.B.f().b() : this.B.b();
        }

        @Override // com.fasterxml.jackson.core.g
        public Object v0() {
            if (this.f42449c == com.fasterxml.jackson.core.i.VALUE_EMBEDDED_OBJECT) {
                return c3();
            }
            return null;
        }

        @Override // com.fasterxml.jackson.core.g
        public com.fasterxml.jackson.core.n x2() {
            return this.f39883p;
        }
    }

    /* JADX INFO: compiled from: TokenBuffer.java */
    protected static final class c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.fasterxml.jackson.core.i[] f39888e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected c f39889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected long f39890b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final Object[] f39891c = new Object[16];

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected TreeMap<Integer, Object> f39892d;

        static {
            com.fasterxml.jackson.core.i[] iVarArr = new com.fasterxml.jackson.core.i[16];
            f39888e = iVarArr;
            com.fasterxml.jackson.core.i[] iVarArrValues = com.fasterxml.jackson.core.i.values();
            System.arraycopy(iVarArrValues, 1, iVarArr, 1, Math.min(15, iVarArrValues.length - 1));
        }

        private final int a(int i11) {
            return i11 + i11 + 1;
        }

        private final int b(int i11) {
            return i11 + i11;
        }

        private final void g(int i11, Object obj, Object obj2) {
            if (this.f39892d == null) {
                this.f39892d = new TreeMap<>();
            }
            if (obj != null) {
                this.f39892d.put(Integer.valueOf(a(i11)), obj);
            }
            if (obj2 != null) {
                this.f39892d.put(Integer.valueOf(b(i11)), obj2);
            }
        }

        private void m(int i11, com.fasterxml.jackson.core.i iVar) {
            long jOrdinal = iVar.ordinal();
            if (i11 > 0) {
                jOrdinal <<= i11 << 2;
            }
            this.f39890b |= jOrdinal;
        }

        private void n(int i11, com.fasterxml.jackson.core.i iVar, Object obj) {
            this.f39891c[i11] = obj;
            long jOrdinal = iVar.ordinal();
            if (i11 > 0) {
                jOrdinal <<= i11 << 2;
            }
            this.f39890b |= jOrdinal;
        }

        private void o(int i11, com.fasterxml.jackson.core.i iVar, Object obj, Object obj2) {
            long jOrdinal = iVar.ordinal();
            if (i11 > 0) {
                jOrdinal <<= i11 << 2;
            }
            this.f39890b = jOrdinal | this.f39890b;
            g(i11, obj, obj2);
        }

        private void p(int i11, com.fasterxml.jackson.core.i iVar, Object obj, Object obj2, Object obj3) {
            this.f39891c[i11] = obj;
            long jOrdinal = iVar.ordinal();
            if (i11 > 0) {
                jOrdinal <<= i11 << 2;
            }
            this.f39890b = jOrdinal | this.f39890b;
            g(i11, obj2, obj3);
        }

        public c c(int i11, com.fasterxml.jackson.core.i iVar) {
            if (i11 < 16) {
                m(i11, iVar);
                return null;
            }
            c cVar = new c();
            this.f39889a = cVar;
            cVar.m(0, iVar);
            return this.f39889a;
        }

        public c d(int i11, com.fasterxml.jackson.core.i iVar, Object obj) {
            if (i11 < 16) {
                n(i11, iVar, obj);
                return null;
            }
            c cVar = new c();
            this.f39889a = cVar;
            cVar.n(0, iVar, obj);
            return this.f39889a;
        }

        public c e(int i11, com.fasterxml.jackson.core.i iVar, Object obj, Object obj2) {
            if (i11 < 16) {
                o(i11, iVar, obj, obj2);
                return null;
            }
            c cVar = new c();
            this.f39889a = cVar;
            cVar.o(0, iVar, obj, obj2);
            return this.f39889a;
        }

        public c f(int i11, com.fasterxml.jackson.core.i iVar, Object obj, Object obj2, Object obj3) {
            if (i11 < 16) {
                p(i11, iVar, obj, obj2, obj3);
                return null;
            }
            c cVar = new c();
            this.f39889a = cVar;
            cVar.p(0, iVar, obj, obj2, obj3);
            return this.f39889a;
        }

        Object h(int i11) {
            TreeMap<Integer, Object> treeMap = this.f39892d;
            if (treeMap == null) {
                return null;
            }
            return treeMap.get(Integer.valueOf(a(i11)));
        }

        Object i(int i11) {
            TreeMap<Integer, Object> treeMap = this.f39892d;
            if (treeMap == null) {
                return null;
            }
            return treeMap.get(Integer.valueOf(b(i11)));
        }

        public Object j(int i11) {
            return this.f39891c[i11];
        }

        public boolean k() {
            return this.f39892d != null;
        }

        public c l() {
            return this.f39889a;
        }

        public com.fasterxml.jackson.core.i q(int i11) {
            long j11 = this.f39890b;
            if (i11 > 0) {
                j11 >>= i11 << 2;
            }
            return f39888e[((int) j11) & 15];
        }
    }

    public b0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) {
        this.f39867h = com.fasterxml.jackson.core.n.a();
        this.f39864e = gVar.d0();
        this.f39867h = gVar.x2();
        this.f39865f = gVar.b1();
        c cVar = new c();
        this.f39874o = cVar;
        this.f39873n = cVar;
        this.f39875p = 0;
        this.f39869j = gVar.k();
        boolean zG = gVar.g();
        this.f39870k = zG;
        this.f39871l = this.f39869j || zG;
        this.f39872m = gVar2 != null ? gVar2.t0(ro.h.USE_BIG_DECIMAL_FOR_FLOATS) : false;
    }

    private final void D2(StringBuilder sb2) {
        Object objH = this.f39874o.h(this.f39875p - 1);
        if (objH != null) {
            sb2.append("[objectId=");
            sb2.append(String.valueOf(objH));
            sb2.append(']');
        }
        Object objI = this.f39874o.i(this.f39875p - 1);
        if (objI != null) {
            sb2.append("[typeId=");
            sb2.append(String.valueOf(objI));
            sb2.append(']');
        }
    }

    private final void H2(com.fasterxml.jackson.core.g gVar) throws IOException {
        Object objW1 = gVar.W1();
        this.f39876q = objW1;
        if (objW1 != null) {
            this.f39878x = true;
        }
        Object objX0 = gVar.X0();
        this.f39877r = objX0;
        if (objX0 != null) {
            this.f39878x = true;
        }
    }

    private void J2(com.fasterxml.jackson.core.g gVar, com.fasterxml.jackson.core.i iVar) throws IOException {
        if (this.f39871l) {
            H2(gVar);
        }
        switch (a.f39880a[iVar.ordinal()]) {
            case 6:
                if (gVar.e2()) {
                    w2(gVar.S1(), gVar.U1(), gVar.T1());
                    return;
                } else {
                    v2(gVar.R1());
                    return;
                }
            case 7:
                int i11 = a.f39881b[gVar.P0().ordinal()];
                if (i11 == 1) {
                    Y1(gVar.C0());
                    return;
                } else if (i11 != 2) {
                    Z1(gVar.D0());
                    return;
                } else {
                    X2(gVar.W0());
                    return;
                }
            case 8:
                W2(gVar.W0());
                return;
            case 9:
                b1(true);
                return;
            case 10:
                b1(false);
                return;
            case 11:
                V1();
                return;
            case 12:
                writeObject(gVar.v0());
                return;
            default:
                throw new RuntimeException("Internal error: unexpected token: " + iVar);
        }
    }

    private void W2(Object obj) throws IOException {
        G2(com.fasterxml.jackson.core.i.VALUE_NUMBER_FLOAT, obj);
    }

    private void X2(Object obj) throws IOException {
        G2(com.fasterxml.jackson.core.i.VALUE_NUMBER_INT, obj);
    }

    @Override // com.fasterxml.jackson.core.e
    public boolean A() {
        return this.f39869j;
    }

    protected final void B2(com.fasterxml.jackson.core.i iVar) {
        c cVarC = this.f39874o.c(this.f39875p, iVar);
        if (cVarC == null) {
            this.f39875p++;
        } else {
            this.f39874o = cVarC;
            this.f39875p = 1;
        }
    }

    protected final void C2(Object obj) {
        c cVarF = this.f39878x ? this.f39874o.f(this.f39875p, com.fasterxml.jackson.core.i.FIELD_NAME, obj, this.f39877r, this.f39876q) : this.f39874o.d(this.f39875p, com.fasterxml.jackson.core.i.FIELD_NAME, obj);
        if (cVarF == null) {
            this.f39875p++;
        } else {
            this.f39874o = cVarF;
            this.f39875p = 1;
        }
    }

    @Override // com.fasterxml.jackson.core.e
    public int D0(com.fasterxml.jackson.core.a aVar, InputStream inputStream, int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // com.fasterxml.jackson.core.e
    public com.fasterxml.jackson.core.e E(e.b bVar) {
        this.f39866g = (~bVar.d()) & this.f39866g;
        return this;
    }

    protected final void E2(com.fasterxml.jackson.core.i iVar) {
        c cVarE = this.f39878x ? this.f39874o.e(this.f39875p, iVar, this.f39877r, this.f39876q) : this.f39874o.c(this.f39875p, iVar);
        if (cVarE == null) {
            this.f39875p++;
        } else {
            this.f39874o = cVarE;
            this.f39875p = 1;
        }
    }

    protected final void F2(com.fasterxml.jackson.core.i iVar) {
        this.f39879y.y();
        c cVarE = this.f39878x ? this.f39874o.e(this.f39875p, iVar, this.f39877r, this.f39876q) : this.f39874o.c(this.f39875p, iVar);
        if (cVarE == null) {
            this.f39875p++;
        } else {
            this.f39874o = cVarE;
            this.f39875p = 1;
        }
    }

    protected final void G2(com.fasterxml.jackson.core.i iVar, Object obj) {
        this.f39879y.y();
        c cVarF = this.f39878x ? this.f39874o.f(this.f39875p, iVar, obj, this.f39877r, this.f39876q) : this.f39874o.d(this.f39875p, iVar, obj);
        if (cVarF == null) {
            this.f39875p++;
        } else {
            this.f39874o = cVarF;
            this.f39875p = 1;
        }
    }

    @Override // com.fasterxml.jackson.core.e
    public int I() {
        return this.f39866g;
    }

    protected void I2(com.fasterxml.jackson.core.g gVar) throws IOException {
        int i11 = 1;
        while (true) {
            com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
            if (iVarP2 == null) {
                return;
            }
            int i12 = a.f39880a[iVarP2.ordinal()];
            if (i12 == 1) {
                if (this.f39871l) {
                    H2(gVar);
                }
                r2();
            } else if (i12 == 2) {
                R1();
                i11--;
                if (i11 == 0) {
                    return;
                }
            } else if (i12 == 3) {
                if (this.f39871l) {
                    H2(gVar);
                }
                n2();
            } else if (i12 == 4) {
                d1();
                i11--;
                if (i11 == 0) {
                    return;
                }
            } else if (i12 != 5) {
                J2(gVar, iVarP2);
            } else {
                if (this.f39871l) {
                    H2(gVar);
                }
                U1(gVar.u());
            }
            i11++;
        }
    }

    protected void K2() {
        throw new UnsupportedOperationException("Called operation not supported for TokenBuffer");
    }

    public b0 L2(b0 b0Var) throws IOException {
        if (!this.f39869j) {
            this.f39869j = b0Var.A();
        }
        if (!this.f39870k) {
            this.f39870k = b0Var.z();
        }
        this.f39871l = this.f39869j || this.f39870k;
        com.fasterxml.jackson.core.g gVarM2 = b0Var.M2();
        while (gVarM2.p2() != null) {
            R2(gVarM2);
        }
        return this;
    }

    public com.fasterxml.jackson.core.g M2() {
        return O2(this.f39864e);
    }

    public com.fasterxml.jackson.core.g N2(com.fasterxml.jackson.core.g gVar) {
        b bVar = new b(this.f39873n, gVar.d0(), this.f39869j, this.f39870k, this.f39865f, gVar.x2());
        bVar.g3(gVar.V1());
        return bVar;
    }

    public com.fasterxml.jackson.core.g O2(com.fasterxml.jackson.core.j jVar) {
        return new b(this.f39873n, jVar, this.f39869j, this.f39870k, this.f39865f, this.f39867h);
    }

    public com.fasterxml.jackson.core.g P2(com.fasterxml.jackson.core.n nVar) {
        return new b(this.f39873n, this.f39864e, this.f39869j, this.f39870k, this.f39865f, nVar);
    }

    public com.fasterxml.jackson.core.g Q2() throws IOException {
        com.fasterxml.jackson.core.g gVarO2 = O2(this.f39864e);
        gVarO2.p2();
        return gVarO2;
    }

    @Override // com.fasterxml.jackson.core.e
    public final void R1() throws IOException {
        B2(com.fasterxml.jackson.core.i.END_OBJECT);
        no.e eVarF = this.f39879y.f();
        if (eVarF != null) {
            this.f39879y = eVarF;
        }
    }

    public void R2(com.fasterxml.jackson.core.g gVar) throws IOException {
        com.fasterxml.jackson.core.i iVarZ = gVar.z();
        if (iVarZ == com.fasterxml.jackson.core.i.FIELD_NAME) {
            if (this.f39871l) {
                H2(gVar);
            }
            U1(gVar.u());
            iVarZ = gVar.p2();
        } else if (iVarZ == null) {
            throw new IllegalStateException("No token available from argument `JsonParser`");
        }
        int i11 = a.f39880a[iVarZ.ordinal()];
        if (i11 == 1) {
            if (this.f39871l) {
                H2(gVar);
            }
            r2();
            I2(gVar);
            return;
        }
        if (i11 == 2) {
            R1();
            return;
        }
        if (i11 != 3) {
            if (i11 != 4) {
                J2(gVar, iVarZ);
                return;
            } else {
                d1();
                return;
            }
        }
        if (this.f39871l) {
            H2(gVar);
        }
        n2();
        I2(gVar);
    }

    public b0 S2(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        com.fasterxml.jackson.core.i iVarP2;
        if (!gVar.f2(com.fasterxml.jackson.core.i.FIELD_NAME)) {
            R2(gVar);
            return this;
        }
        r2();
        do {
            R2(gVar);
            iVarP2 = gVar.p2();
        } while (iVarP2 == com.fasterxml.jackson.core.i.FIELD_NAME);
        com.fasterxml.jackson.core.i iVar = com.fasterxml.jackson.core.i.END_OBJECT;
        if (iVarP2 != iVar) {
            gVar2.N0(b0.class, iVar, "Expected END_OBJECT after copying contents of a JsonParser into TokenBuffer, got " + iVarP2, new Object[0]);
        }
        R1();
        return this;
    }

    @Override // com.fasterxml.jackson.core.e
    public void T0(com.fasterxml.jackson.core.a aVar, byte[] bArr, int i11, int i12) throws IOException {
        byte[] bArr2 = new byte[i12];
        System.arraycopy(bArr, i11, bArr2, 0, i12);
        writeObject(bArr2);
    }

    @Override // com.fasterxml.jackson.core.e
    public void T1(com.fasterxml.jackson.core.l lVar) throws IOException {
        this.f39879y.x(lVar.getValue());
        C2(lVar);
    }

    public com.fasterxml.jackson.core.i T2() {
        return this.f39873n.q(0);
    }

    @Override // com.fasterxml.jackson.core.e
    public final void U1(String str) throws IOException {
        this.f39879y.x(str);
        C2(str);
    }

    @Override // com.fasterxml.jackson.core.e
    /* JADX INFO: renamed from: U2, reason: merged with bridge method [inline-methods] */
    public final no.e S() {
        return this.f39879y;
    }

    @Override // com.fasterxml.jackson.core.e
    public void V1() throws IOException {
        F2(com.fasterxml.jackson.core.i.VALUE_NULL);
    }

    public void V2(com.fasterxml.jackson.core.e eVar) throws IOException {
        c cVarL = this.f39873n;
        boolean z11 = this.f39871l;
        boolean z12 = z11 && cVarL.k();
        int i11 = -1;
        while (true) {
            i11++;
            if (i11 >= 16) {
                cVarL = cVarL.l();
                if (cVarL == null) {
                    return;
                }
                z12 = z11 && cVarL.k();
                i11 = 0;
            }
            com.fasterxml.jackson.core.i iVarQ = cVarL.q(i11);
            if (iVarQ == null) {
                return;
            }
            if (z12) {
                Object objH = cVarL.h(i11);
                if (objH != null) {
                    eVar.e2(objH);
                }
                Object objI = cVarL.i(i11);
                if (objI != null) {
                    eVar.y2(objI);
                }
            }
            switch (a.f39880a[iVarQ.ordinal()]) {
                case 1:
                    eVar.r2();
                    break;
                case 2:
                    eVar.R1();
                    break;
                case 3:
                    eVar.n2();
                    break;
                case 4:
                    eVar.d1();
                    break;
                case 5:
                    Object objJ = cVarL.j(i11);
                    if (!(objJ instanceof com.fasterxml.jackson.core.l)) {
                        eVar.U1((String) objJ);
                    } else {
                        eVar.T1((com.fasterxml.jackson.core.l) objJ);
                    }
                    break;
                case 6:
                    Object objJ2 = cVarL.j(i11);
                    if (!(objJ2 instanceof com.fasterxml.jackson.core.l)) {
                        eVar.v2((String) objJ2);
                    } else {
                        eVar.u2((com.fasterxml.jackson.core.l) objJ2);
                    }
                    break;
                case 7:
                    Object objJ3 = cVarL.j(i11);
                    if (objJ3 instanceof Integer) {
                        eVar.Y1(((Integer) objJ3).intValue());
                    } else if (objJ3 instanceof BigInteger) {
                        eVar.c2((BigInteger) objJ3);
                    } else if (objJ3 instanceof Long) {
                        eVar.Z1(((Long) objJ3).longValue());
                    } else if (!(objJ3 instanceof Short)) {
                        eVar.Y1(((Number) objJ3).intValue());
                    } else {
                        eVar.d2(((Short) objJ3).shortValue());
                    }
                    break;
                case 8:
                    Object objJ4 = cVarL.j(i11);
                    if (objJ4 instanceof Double) {
                        eVar.W1(((Double) objJ4).doubleValue());
                    } else if (objJ4 instanceof BigDecimal) {
                        eVar.b2((BigDecimal) objJ4);
                    } else if (objJ4 instanceof Float) {
                        eVar.X1(((Float) objJ4).floatValue());
                    } else if (objJ4 == null) {
                        eVar.V1();
                    } else if (!(objJ4 instanceof String)) {
                        e(String.format("Unrecognized value type for VALUE_NUMBER_FLOAT: %s, cannot serialize", objJ4.getClass().getName()));
                    } else {
                        eVar.a2((String) objJ4);
                    }
                    break;
                case 9:
                    eVar.b1(true);
                    break;
                case 10:
                    eVar.b1(false);
                    break;
                case 11:
                    eVar.V1();
                    break;
                case 12:
                    Object objJ5 = cVarL.j(i11);
                    if (objJ5 instanceof x) {
                        ((x) objJ5).d(eVar);
                    } else if (!(objJ5 instanceof ro.n)) {
                        eVar.c1(objJ5);
                    } else {
                        eVar.writeObject(objJ5);
                    }
                    break;
                default:
                    throw new RuntimeException("Internal error: should never end up through this code path");
            }
        }
    }

    @Override // com.fasterxml.jackson.core.e
    public void W1(double d11) throws IOException {
        G2(com.fasterxml.jackson.core.i.VALUE_NUMBER_FLOAT, Double.valueOf(d11));
    }

    @Override // com.fasterxml.jackson.core.e
    public void X1(float f11) throws IOException {
        G2(com.fasterxml.jackson.core.i.VALUE_NUMBER_FLOAT, Float.valueOf(f11));
    }

    @Override // com.fasterxml.jackson.core.e
    public void Y1(int i11) throws IOException {
        G2(com.fasterxml.jackson.core.i.VALUE_NUMBER_INT, Integer.valueOf(i11));
    }

    @Override // com.fasterxml.jackson.core.e
    public void Z1(long j11) throws IOException {
        G2(com.fasterxml.jackson.core.i.VALUE_NUMBER_INT, Long.valueOf(j11));
    }

    @Override // com.fasterxml.jackson.core.e
    public void a2(String str) throws IOException {
        G2(com.fasterxml.jackson.core.i.VALUE_NUMBER_FLOAT, str);
    }

    @Override // com.fasterxml.jackson.core.e
    public boolean b0(e.b bVar) {
        return (bVar.d() & this.f39866g) != 0;
    }

    @Override // com.fasterxml.jackson.core.e
    public void b1(boolean z11) throws IOException {
        F2(z11 ? com.fasterxml.jackson.core.i.VALUE_TRUE : com.fasterxml.jackson.core.i.VALUE_FALSE);
    }

    @Override // com.fasterxml.jackson.core.e
    public void b2(BigDecimal bigDecimal) throws IOException {
        if (bigDecimal == null) {
            V1();
        } else {
            G2(com.fasterxml.jackson.core.i.VALUE_NUMBER_FLOAT, bigDecimal);
        }
    }

    @Override // com.fasterxml.jackson.core.e
    public void c1(Object obj) throws IOException {
        G2(com.fasterxml.jackson.core.i.VALUE_EMBEDDED_OBJECT, obj);
    }

    @Override // com.fasterxml.jackson.core.e
    public void c2(BigInteger bigInteger) throws IOException {
        if (bigInteger == null) {
            V1();
        } else {
            G2(com.fasterxml.jackson.core.i.VALUE_NUMBER_INT, bigInteger);
        }
    }

    @Override // com.fasterxml.jackson.core.e, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f39868i = true;
    }

    @Override // com.fasterxml.jackson.core.e
    public final void d1() throws IOException {
        B2(com.fasterxml.jackson.core.i.END_ARRAY);
        no.e eVarF = this.f39879y.f();
        if (eVarF != null) {
            this.f39879y = eVarF;
        }
    }

    @Override // com.fasterxml.jackson.core.e
    public void d2(short s11) throws IOException {
        G2(com.fasterxml.jackson.core.i.VALUE_NUMBER_INT, Short.valueOf(s11));
    }

    @Override // com.fasterxml.jackson.core.e
    public void e2(Object obj) {
        this.f39877r = obj;
        this.f39878x = true;
    }

    @Override // com.fasterxml.jackson.core.e
    public com.fasterxml.jackson.core.e h0(int i11, int i12) {
        this.f39866g = (i11 & i12) | (I() & (~i12));
        return this;
    }

    @Override // com.fasterxml.jackson.core.e
    public void h2(char c11) throws IOException {
        K2();
    }

    @Override // com.fasterxml.jackson.core.e
    public void i2(com.fasterxml.jackson.core.l lVar) throws IOException {
        K2();
    }

    @Override // com.fasterxml.jackson.core.e
    public void j2(String str) throws IOException {
        K2();
    }

    @Override // com.fasterxml.jackson.core.e
    public void k2(char[] cArr, int i11, int i12) throws IOException {
        K2();
    }

    @Override // com.fasterxml.jackson.core.e
    public void m2(String str) throws IOException {
        G2(com.fasterxml.jackson.core.i.VALUE_EMBEDDED_OBJECT, new x(str));
    }

    @Override // com.fasterxml.jackson.core.e
    @Deprecated
    public com.fasterxml.jackson.core.e n0(int i11) {
        this.f39866g = i11;
        return this;
    }

    @Override // com.fasterxml.jackson.core.e
    public final void n2() throws IOException {
        this.f39879y.y();
        E2(com.fasterxml.jackson.core.i.START_ARRAY);
        this.f39879y = this.f39879y.n();
    }

    @Override // com.fasterxml.jackson.core.e
    public void p2(Object obj) throws IOException {
        this.f39879y.y();
        E2(com.fasterxml.jackson.core.i.START_ARRAY);
        this.f39879y = this.f39879y.o(obj);
    }

    @Override // com.fasterxml.jackson.core.e
    public void q2(Object obj, int i11) throws IOException {
        this.f39879y.y();
        E2(com.fasterxml.jackson.core.i.START_ARRAY);
        this.f39879y = this.f39879y.o(obj);
    }

    @Override // com.fasterxml.jackson.core.e
    public final void r2() throws IOException {
        this.f39879y.y();
        E2(com.fasterxml.jackson.core.i.START_OBJECT);
        this.f39879y = this.f39879y.p();
    }

    @Override // com.fasterxml.jackson.core.e
    public void s2(Object obj) throws IOException {
        this.f39879y.y();
        E2(com.fasterxml.jackson.core.i.START_OBJECT);
        this.f39879y = this.f39879y.q(obj);
    }

    @Override // com.fasterxml.jackson.core.e
    public void t2(Object obj, int i11) throws IOException {
        this.f39879y.y();
        E2(com.fasterxml.jackson.core.i.START_OBJECT);
        this.f39879y = this.f39879y.q(obj);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[TokenBuffer: ");
        com.fasterxml.jackson.core.g gVarM2 = M2();
        int i11 = 0;
        boolean z11 = this.f39869j || this.f39870k;
        while (true) {
            try {
                com.fasterxml.jackson.core.i iVarP2 = gVarM2.p2();
                if (iVarP2 == null) {
                    break;
                }
                if (z11) {
                    D2(sb2);
                }
                if (i11 < 100) {
                    if (i11 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(iVarP2.toString());
                    if (iVarP2 == com.fasterxml.jackson.core.i.FIELD_NAME) {
                        sb2.append('(');
                        sb2.append(gVarM2.u());
                        sb2.append(')');
                    }
                }
                i11++;
            } catch (IOException e11) {
                throw new IllegalStateException(e11);
            }
        }
        if (i11 >= 100) {
            sb2.append(" ... (truncated ");
            sb2.append(i11 - 100);
            sb2.append(" entries)");
        }
        sb2.append(']');
        return sb2.toString();
    }

    @Override // com.fasterxml.jackson.core.e
    public boolean u() {
        return true;
    }

    @Override // com.fasterxml.jackson.core.e
    public void u2(com.fasterxml.jackson.core.l lVar) throws IOException {
        if (lVar == null) {
            V1();
        } else {
            G2(com.fasterxml.jackson.core.i.VALUE_STRING, lVar);
        }
    }

    @Override // com.fasterxml.jackson.core.e
    public void v2(String str) throws IOException {
        if (str == null) {
            V1();
        } else {
            G2(com.fasterxml.jackson.core.i.VALUE_STRING, str);
        }
    }

    @Override // com.fasterxml.jackson.core.e
    public void w2(char[] cArr, int i11, int i12) throws IOException {
        v2(new String(cArr, i11, i12));
    }

    @Override // com.fasterxml.jackson.core.e
    public void writeObject(Object obj) throws IOException {
        if (obj == null) {
            V1();
            return;
        }
        if (obj.getClass() == byte[].class || (obj instanceof x)) {
            G2(com.fasterxml.jackson.core.i.VALUE_EMBEDDED_OBJECT, obj);
            return;
        }
        com.fasterxml.jackson.core.j jVar = this.f39864e;
        if (jVar == null) {
            G2(com.fasterxml.jackson.core.i.VALUE_EMBEDDED_OBJECT, obj);
        } else {
            jVar.a(this, obj);
        }
    }

    @Override // com.fasterxml.jackson.core.e
    public void y2(Object obj) {
        this.f39876q = obj;
        this.f39878x = true;
    }

    @Override // com.fasterxml.jackson.core.e
    public boolean z() {
        return this.f39870k;
    }

    @Override // com.fasterxml.jackson.core.e, java.io.Flushable
    public void flush() throws IOException {
    }
}
