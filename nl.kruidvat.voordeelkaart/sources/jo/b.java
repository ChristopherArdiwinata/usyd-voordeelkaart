package jo;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.g;
import com.fasterxml.jackson.core.m;
import com.fasterxml.jackson.core.n;
import com.fasterxml.jackson.core.o;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import ko.e;
import ko.f;
import ko.h;
import qo.i;
import qo.p;

/* JADX INFO: compiled from: ParserBase.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends c {

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    protected static final i<m> f42426c2 = g.f14824b;
    protected int A;
    protected int B;
    protected long C;
    protected int D;
    protected int E;
    protected no.c F;
    protected com.fasterxml.jackson.core.i H;
    protected final p L;
    protected char[] M;
    protected boolean N;
    protected qo.c Q;
    protected BigDecimal W1;
    protected byte[] X;
    protected String X1;
    protected int Y;
    protected boolean Y1;
    protected int Z;
    protected int Z1;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    protected int f42427a2;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    protected int f42428b2;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    protected long f42429d1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected final f f42430o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected final n f42431p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected boolean f42432q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected int f42433r;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    protected float f42434s1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int f42435x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    protected double f42436x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected long f42437y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    protected BigInteger f42438y1;

    protected b(f fVar, int i11) {
        super(i11);
        this.A = 1;
        this.D = 1;
        this.Y = 0;
        this.f42430o = fVar;
        n nVarP = fVar.p();
        this.f42431p = nVarP == null ? n.a() : nVarP;
        this.L = fVar.i();
        this.F = no.c.p(g.a.STRICT_DUPLICATE_DETECTION.c(i11) ? no.a.f(this) : null);
    }

    private void p3(int i11) throws IOException {
        if (i11 == 16) {
            this.W1 = null;
            this.X1 = this.L.k();
            this.Y = 16;
        } else if (i11 == 32) {
            this.f42434s1 = 0.0f;
            this.X1 = this.L.k();
            this.Y = 32;
        } else {
            this.f42436x1 = 0.0d;
            this.X1 = this.L.k();
            this.Y = 8;
        }
    }

    private void q3(int i11) throws IOException {
        String strK = this.L.k();
        if (i11 == 1 || i11 == 2) {
            t3(i11, strK);
        }
        if (i11 == 8 || i11 == 32) {
            this.X1 = strK;
            this.Y = 8;
        } else {
            this.f42438y1 = null;
            this.X1 = strK;
            this.Y = 4;
        }
    }

    @Override // com.fasterxml.jackson.core.g
    public float A0() throws IOException {
        int i11 = this.Y;
        if ((i11 & 32) == 0) {
            if (i11 == 0) {
                o3(32);
            }
            if ((this.Y & 32) == 0) {
                A3();
            }
        }
        return k3();
    }

    protected void A3() throws IOException {
        int i11 = this.Y;
        if ((i11 & 16) != 0) {
            if (this.X1 != null) {
                this.f42434s1 = k3();
            } else {
                this.f42434s1 = g3().floatValue();
            }
        } else if ((i11 & 4) != 0) {
            if (this.X1 != null) {
                this.f42434s1 = k3();
            } else {
                this.f42434s1 = h3().floatValue();
            }
        } else if ((i11 & 2) != 0) {
            this.f42434s1 = this.f42429d1;
        } else if ((i11 & 1) != 0) {
            this.f42434s1 = this.Z;
        } else if ((i11 & 8) == 0) {
            P2();
        } else if (this.X1 != null) {
            this.f42434s1 = k3();
        } else {
            this.f42434s1 = (float) j3();
        }
        this.Y |= 32;
    }

    @Override // jo.c
    protected void B2() throws JsonParseException {
        if (this.F.i()) {
            return;
        }
        K2(String.format(": expected close marker for %s (start marker at %s)", this.F.g() ? "Array" : "Object", this.F.v(b3())), null);
    }

    protected void B3() throws IOException {
        int i11 = this.Y;
        if ((i11 & 2) != 0) {
            long j11 = this.f42429d1;
            int i12 = (int) j11;
            if (i12 != j11) {
                V2(R1(), z());
            }
            this.Z = i12;
        } else if ((i11 & 4) != 0) {
            BigInteger bigIntegerH3 = h3();
            if (c.f42441g.compareTo(bigIntegerH3) > 0 || c.f42442h.compareTo(bigIntegerH3) < 0) {
                T2();
            }
            this.Z = bigIntegerH3.intValue();
        } else if ((i11 & 8) != 0) {
            double dJ3 = j3();
            if (dJ3 < -2.147483648E9d || dJ3 > 2.147483647E9d) {
                T2();
            }
            this.Z = (int) dJ3;
        } else if ((i11 & 16) != 0) {
            BigDecimal bigDecimalG3 = g3();
            if (c.f42447m.compareTo(bigDecimalG3) > 0 || c.f42448n.compareTo(bigDecimalG3) < 0) {
                T2();
            }
            this.Z = bigDecimalG3.intValue();
        } else {
            P2();
        }
        this.Y |= 1;
    }

    @Override // com.fasterxml.jackson.core.g
    public int C0() throws IOException {
        int i11 = this.Y;
        if ((i11 & 1) == 0) {
            if (i11 == 0) {
                return n3();
            }
            if ((i11 & 1) == 0) {
                B3();
            }
        }
        return this.Z;
    }

    protected void C3() throws IOException {
        int i11 = this.Y;
        if ((i11 & 1) != 0) {
            this.f42429d1 = this.Z;
        } else if ((i11 & 4) != 0) {
            BigInteger bigIntegerH3 = h3();
            if (c.f42443i.compareTo(bigIntegerH3) > 0 || c.f42444j.compareTo(bigIntegerH3) < 0) {
                W2();
            }
            this.f42429d1 = bigIntegerH3.longValue();
        } else if ((i11 & 8) != 0) {
            double dJ3 = j3();
            if (dJ3 < -9.223372036854776E18d || dJ3 > 9.223372036854776E18d) {
                W2();
            }
            this.f42429d1 = (long) dJ3;
        } else if ((i11 & 16) != 0) {
            BigDecimal bigDecimalG3 = g3();
            if (c.f42445k.compareTo(bigDecimalG3) > 0 || c.f42446l.compareTo(bigDecimalG3) < 0) {
                W2();
            }
            this.f42429d1 = bigDecimalG3.longValue();
        } else {
            P2();
        }
        this.Y |= 2;
    }

    @Override // com.fasterxml.jackson.core.g
    public long D0() throws IOException {
        int i11 = this.Y;
        if ((i11 & 2) == 0) {
            if (i11 == 0) {
                o3(2);
            }
            if ((this.Y & 2) == 0) {
                C3();
            }
        }
        return this.f42429d1;
    }

    protected void D3(int i11, int i12) throws IOException {
        no.c cVarN = this.F.n(i11, i12);
        this.F = cVarN;
        this.f42431p.e(cVarN.e());
    }

    @Override // com.fasterxml.jackson.core.g
    public BigInteger E() throws IOException {
        int i11 = this.Y;
        if ((i11 & 4) == 0) {
            if (i11 == 0) {
                o3(4);
            }
            if ((this.Y & 4) == 0) {
                y3();
            }
        }
        return h3();
    }

    protected void E3(int i11, int i12) throws IOException {
        no.c cVarO = this.F.o(i11, i12);
        this.F = cVarO;
        this.f42431p.e(cVarO.e());
    }

    @Override // com.fasterxml.jackson.core.g
    /* JADX INFO: renamed from: F3, reason: merged with bridge method [inline-methods] */
    public no.c b1() {
        return this.F;
    }

    protected IllegalArgumentException G3(com.fasterxml.jackson.core.a aVar, int i11, int i12) throws IllegalArgumentException {
        return H3(aVar, i11, i12, null);
    }

    protected IllegalArgumentException H3(com.fasterxml.jackson.core.a aVar, int i11, int i12, String str) throws IllegalArgumentException {
        String str2;
        if (i11 <= 32) {
            str2 = String.format("Illegal white space character (code 0x%s) as character #%d of 4-char base64 unit: can only used between units", Integer.toHexString(i11), Integer.valueOf(i12 + 1));
        } else if (aVar.v(i11)) {
            str2 = "Unexpected padding character ('" + aVar.p() + "') as character #" + (i12 + 1) + " of 4-char base64 unit: padding only legal as 3rd or 4th character";
        } else if (!Character.isDefined(i11) || Character.isISOControl(i11)) {
            str2 = "Illegal character (code 0x" + Integer.toHexString(i11) + ") in base64 content";
        } else {
            str2 = "Illegal character '" + ((char) i11) + "' (code 0x" + Integer.toHexString(i11) + ") in base64 content";
        }
        if (str != null) {
            str2 = str2 + ": " + str;
        }
        return new IllegalArgumentException(str2);
    }

    protected final com.fasterxml.jackson.core.i I3(String str, double d11) throws IOException {
        this.L.w(str);
        this.f42436x1 = d11;
        this.Y = 8;
        return com.fasterxml.jackson.core.i.VALUE_NUMBER_FLOAT;
    }

    protected final com.fasterxml.jackson.core.i J3(boolean z11, int i11, int i12, int i13) throws IOException {
        this.f42431p.c(i11 + i12 + i13);
        this.Y1 = z11;
        this.Z1 = i11;
        this.f42427a2 = i12;
        this.f42428b2 = i13;
        this.Y = 0;
        return com.fasterxml.jackson.core.i.VALUE_NUMBER_FLOAT;
    }

    protected final com.fasterxml.jackson.core.i K3(boolean z11, int i11) throws IOException {
        this.f42431p.d(i11);
        this.Y1 = z11;
        this.Z1 = i11;
        this.f42427a2 = 0;
        this.f42428b2 = 0;
        this.Y = 0;
        return com.fasterxml.jackson.core.i.VALUE_NUMBER_INT;
    }

    @Override // com.fasterxml.jackson.core.g
    public g.b P0() throws IOException {
        if (this.Y == 0) {
            o3(0);
        }
        if (this.f42449c == com.fasterxml.jackson.core.i.VALUE_NUMBER_INT) {
            int i11 = this.Y;
            return (i11 & 1) != 0 ? g.b.INT : (i11 & 2) != 0 ? g.b.LONG : g.b.BIG_INTEGER;
        }
        int i12 = this.Y;
        return (i12 & 16) != 0 ? g.b.BIG_DECIMAL : (i12 & 32) != 0 ? g.b.FLOAT : g.b.DOUBLE;
    }

    @Override // com.fasterxml.jackson.core.g
    public Number T0() throws IOException {
        if (this.Y == 0) {
            o3(0);
        }
        if (this.f42449c == com.fasterxml.jackson.core.i.VALUE_NUMBER_INT) {
            int i11 = this.Y;
            if ((i11 & 1) != 0) {
                return Integer.valueOf(this.Z);
            }
            if ((i11 & 2) != 0) {
                return Long.valueOf(this.f42429d1);
            }
            if ((i11 & 4) != 0) {
                return h3();
            }
            P2();
        }
        int i12 = this.Y;
        if ((i12 & 16) != 0) {
            return g3();
        }
        if ((i12 & 32) != 0) {
            return Float.valueOf(k3());
        }
        if ((i12 & 8) == 0) {
            P2();
        }
        return Double.valueOf(j3());
    }

    @Override // com.fasterxml.jackson.core.g
    public Object W0() throws IOException {
        if (this.f42449c == com.fasterxml.jackson.core.i.VALUE_NUMBER_INT) {
            if (this.Y == 0) {
                o3(0);
            }
            int i11 = this.Y;
            if ((i11 & 1) != 0) {
                return Integer.valueOf(this.Z);
            }
            if ((i11 & 2) != 0) {
                return Long.valueOf(this.f42429d1);
            }
            if ((i11 & 4) != 0) {
                BigInteger bigInteger = this.f42438y1;
                if (bigInteger != null) {
                    return bigInteger;
                }
                String str = this.X1;
                return str != null ? str : h3();
            }
            P2();
        }
        if (this.f42449c != com.fasterxml.jackson.core.i.VALUE_NUMBER_FLOAT) {
            return T0();
        }
        int i12 = this.Y;
        return (i12 & 16) != 0 ? g3() : (i12 & 8) != 0 ? Double.valueOf(j3()) : (i12 & 32) != 0 ? Float.valueOf(k3()) : this.L.k();
    }

    protected void Z2(int i11, int i12) {
        int iD = g.a.STRICT_DUPLICATE_DETECTION.d();
        if ((i12 & iD) == 0 || (i11 & iD) == 0) {
            return;
        }
        if (this.F.r() == null) {
            this.F = this.F.w(no.a.f(this));
        } else {
            this.F = this.F.w(null);
        }
    }

    protected abstract void a3() throws IOException;

    protected e b3() {
        return g.a.INCLUDE_SOURCE_IN_LOCATION.c(this.f14825a) ? this.f42430o.j() : e.q();
    }

    protected BigInteger c3(BigDecimal bigDecimal) throws IOException {
        this.f42431p.b(bigDecimal.scale());
        return bigDecimal.toBigInteger();
    }

    @Override // com.fasterxml.jackson.core.g, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f42432q) {
            return;
        }
        this.f42433r = Math.max(this.f42433r, this.f42435x);
        this.f42432q = true;
        try {
            a3();
        } finally {
            r3();
        }
    }

    protected final int d3(com.fasterxml.jackson.core.a aVar, char c11, int i11) throws IOException {
        if (c11 != '\\') {
            throw G3(aVar, c11, i11);
        }
        char cE3 = e3();
        if (cE3 <= ' ' && i11 == 0) {
            return -1;
        }
        int iG = aVar.g(cE3);
        if (iG >= 0 || (iG == -2 && i11 >= 2)) {
            return iG;
        }
        throw G3(aVar, cE3, i11);
    }

    @Override // com.fasterxml.jackson.core.g
    public boolean e2() {
        com.fasterxml.jackson.core.i iVar = this.f42449c;
        if (iVar == com.fasterxml.jackson.core.i.VALUE_STRING) {
            return true;
        }
        if (iVar == com.fasterxml.jackson.core.i.FIELD_NAME) {
            return this.N;
        }
        return false;
    }

    protected abstract char e3() throws IOException;

    protected final int f3() throws JsonParseException {
        B2();
        return -1;
    }

    protected BigDecimal g3() throws JsonParseException {
        BigDecimal bigDecimal = this.W1;
        if (bigDecimal != null) {
            return bigDecimal;
        }
        String str = this.X1;
        if (str == null) {
            throw new IllegalStateException("cannot get BigDecimal from current parser state");
        }
        try {
            this.W1 = h.e(str, i2(o.USE_FAST_BIG_NUMBER_PARSER));
        } catch (NumberFormatException e11) {
            R2("Malformed numeric value (" + E2(this.X1) + ")", e11);
        }
        this.X1 = null;
        return this.W1;
    }

    protected BigInteger h3() throws JsonParseException {
        BigInteger bigInteger = this.f42438y1;
        if (bigInteger != null) {
            return bigInteger;
        }
        String str = this.X1;
        if (str == null) {
            throw new IllegalStateException("cannot get BigInteger from current parser state");
        }
        try {
            this.f42438y1 = h.g(str, i2(o.USE_FAST_BIG_NUMBER_PARSER));
        } catch (NumberFormatException e11) {
            R2("Malformed numeric value (" + E2(this.X1) + ")", e11);
        }
        this.X1 = null;
        return this.f42438y1;
    }

    @Override // jo.c, com.fasterxml.jackson.core.g
    public String i0() throws IOException {
        no.c cVarF;
        com.fasterxml.jackson.core.i iVar = this.f42449c;
        return ((iVar == com.fasterxml.jackson.core.i.START_OBJECT || iVar == com.fasterxml.jackson.core.i.START_ARRAY) && (cVarF = this.F.f()) != null) ? cVarF.b() : this.F.b();
    }

    public qo.c i3() {
        qo.c cVar = this.Q;
        if (cVar == null) {
            this.Q = new qo.c();
        } else {
            cVar.reset();
        }
        return this.Q;
    }

    protected double j3() throws JsonParseException {
        String str = this.X1;
        if (str != null) {
            try {
                this.f42436x1 = h.i(str, i2(o.USE_FAST_DOUBLE_PARSER));
            } catch (NumberFormatException e11) {
                R2("Malformed numeric value (" + E2(this.X1) + ")", e11);
            }
            this.X1 = null;
        }
        return this.f42436x1;
    }

    protected float k3() throws JsonParseException {
        String str = this.X1;
        if (str != null) {
            try {
                this.f42434s1 = h.j(str, i2(o.USE_FAST_DOUBLE_PARSER));
            } catch (NumberFormatException e11) {
                R2("Malformed numeric value (" + E2(this.X1) + ")", e11);
            }
            this.X1 = null;
        }
        return this.f42434s1;
    }

    protected void l3(com.fasterxml.jackson.core.a aVar) throws IOException {
        F2(aVar.q());
    }

    @Override // com.fasterxml.jackson.core.g
    public boolean m2() throws IOException {
        if (this.f42449c != com.fasterxml.jackson.core.i.VALUE_NUMBER_FLOAT || (this.Y & 8) == 0) {
            return false;
        }
        return !Double.isFinite(j3());
    }

    protected char m3(char c11) throws JsonProcessingException {
        if (h2(g.a.ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER) || (c11 == '\'' && h2(g.a.ALLOW_SINGLE_QUOTES))) {
            return c11;
        }
        F2("Unrecognized character escape " + c.A2(c11));
        return c11;
    }

    protected int n3() throws IOException {
        if (this.f42432q) {
            F2("Internal error: _parseNumericValue called when parser instance closed");
        }
        if (this.f42449c != com.fasterxml.jackson.core.i.VALUE_NUMBER_INT || this.Z1 > 9) {
            o3(1);
            if ((this.Y & 1) == 0) {
                B3();
            }
            return this.Z;
        }
        int i11 = this.L.i(this.Y1);
        this.Z = i11;
        this.Y = 1;
        return i11;
    }

    protected void o3(int i11) throws IOException {
        if (this.f42432q) {
            F2("Internal error: _parseNumericValue called when parser instance closed");
        }
        com.fasterxml.jackson.core.i iVar = this.f42449c;
        if (iVar != com.fasterxml.jackson.core.i.VALUE_NUMBER_INT) {
            if (iVar == com.fasterxml.jackson.core.i.VALUE_NUMBER_FLOAT) {
                p3(i11);
                return;
            } else {
                G2("Current token (%s) not numeric, can not use numeric value accessors", iVar);
                return;
            }
        }
        int i12 = this.Z1;
        if (i12 <= 9) {
            this.Z = this.L.i(this.Y1);
            this.Y = 1;
            return;
        }
        if (i12 > 18) {
            if (i12 == 19) {
                char[] cArrR = this.L.r();
                int iS = this.L.s();
                boolean z11 = this.Y1;
                if (z11) {
                    iS++;
                }
                if (h.b(cArrR, iS, i12, z11)) {
                    this.f42429d1 = h.o(cArrR, iS, this.Y1);
                    this.Y = 2;
                    return;
                }
            }
            q3(i11);
            return;
        }
        long j11 = this.L.j(this.Y1);
        if (i12 == 10) {
            if (this.Y1) {
                if (j11 >= -2147483648L) {
                    this.Z = (int) j11;
                    this.Y = 1;
                    return;
                }
            } else if (j11 <= 2147483647L) {
                this.Z = (int) j11;
                this.Y = 1;
                return;
            }
        }
        this.f42429d1 = j11;
        this.Y = 2;
    }

    @Override // com.fasterxml.jackson.core.g
    public BigDecimal p0() throws IOException {
        int i11 = this.Y;
        if ((i11 & 16) == 0) {
            if (i11 == 0) {
                o3(16);
            }
            if ((this.Y & 16) == 0) {
                x3();
            }
        }
        return g3();
    }

    @Override // com.fasterxml.jackson.core.g
    public double r0() throws IOException {
        int i11 = this.Y;
        if ((i11 & 8) == 0) {
            if (i11 == 0) {
                o3(8);
            }
            if ((this.Y & 8) == 0) {
                z3();
            }
        }
        return j3();
    }

    @Override // com.fasterxml.jackson.core.g
    public g r2(int i11, int i12) {
        int i13 = this.f14825a;
        int i14 = (i11 & i12) | ((~i12) & i13);
        int i15 = i13 ^ i14;
        if (i15 != 0) {
            this.f14825a = i14;
            Z2(i14, i15);
        }
        return this;
    }

    protected void r3() throws IOException {
        this.L.t();
        char[] cArr = this.M;
        if (cArr != null) {
            this.M = null;
            this.f42430o.n(cArr);
        }
    }

    protected void s3(int i11, char c11) throws JsonParseException {
        no.c cVarB1 = b1();
        F2(String.format("Unexpected close marker '%s': expected '%c' (for %s starting at %s)", Character.valueOf((char) i11), Character.valueOf(c11), cVarB1.k(), cVarB1.v(b3())));
    }

    protected void t3(int i11, String str) throws IOException {
        if (i11 == 1) {
            U2(str);
        } else {
            X2(str);
        }
    }

    @Override // com.fasterxml.jackson.core.g
    public void u2(Object obj) {
        this.F.j(obj);
    }

    protected void u3(int i11, String str) throws JsonParseException {
        if (!h2(g.a.ALLOW_UNQUOTED_CONTROL_CHARS) || i11 > 32) {
            F2("Illegal unquoted character (" + c.A2((char) i11) + "): has to be escaped using backslash to be included in " + str);
        }
    }

    @Override // com.fasterxml.jackson.core.g
    @Deprecated
    public g v2(int i11) {
        int i12 = this.f14825a ^ i11;
        if (i12 != 0) {
            this.f14825a = i11;
            Z2(i11, i12);
        }
        return this;
    }

    protected String v3() throws IOException {
        return w3();
    }

    protected String w3() throws IOException {
        return h2(g.a.ALLOW_NON_NUMERIC_NUMBERS) ? "(JSON String, Number (or 'NaN'/'INF'/'+INF'), Array, Object or token 'null', 'true' or 'false')" : "(JSON String, Number, Array, Object or token 'null', 'true' or 'false')";
    }

    @Override // com.fasterxml.jackson.core.g
    public n x2() {
        return this.f42431p;
    }

    protected void x3() throws IOException {
        int i11 = this.Y;
        if ((i11 & 8) != 0) {
            String strR1 = this.X1;
            if (strR1 == null) {
                strR1 = R1();
            }
            this.W1 = h.e(strR1, i2(o.USE_FAST_BIG_NUMBER_PARSER));
        } else if ((i11 & 4) != 0) {
            this.W1 = new BigDecimal(h3());
        } else if ((i11 & 2) != 0) {
            this.W1 = BigDecimal.valueOf(this.f42429d1);
        } else if ((i11 & 1) != 0) {
            this.W1 = BigDecimal.valueOf(this.Z);
        } else {
            P2();
        }
        this.Y |= 16;
    }

    protected void y3() throws IOException {
        int i11 = this.Y;
        if ((i11 & 16) != 0) {
            this.f42438y1 = c3(g3());
        } else if ((i11 & 2) != 0) {
            this.f42438y1 = BigInteger.valueOf(this.f42429d1);
        } else if ((i11 & 1) != 0) {
            this.f42438y1 = BigInteger.valueOf(this.Z);
        } else if ((i11 & 8) == 0) {
            P2();
        } else if (this.X1 != null) {
            this.f42438y1 = c3(g3());
        } else {
            this.f42438y1 = c3(BigDecimal.valueOf(j3()));
        }
        this.Y |= 4;
    }

    protected void z3() throws IOException {
        int i11 = this.Y;
        if ((i11 & 16) != 0) {
            if (this.X1 != null) {
                this.f42436x1 = j3();
            } else {
                this.f42436x1 = g3().doubleValue();
            }
        } else if ((i11 & 4) != 0) {
            if (this.X1 != null) {
                this.f42436x1 = j3();
            } else {
                this.f42436x1 = h3().doubleValue();
            }
        } else if ((i11 & 2) != 0) {
            this.f42436x1 = this.f42429d1;
        } else if ((i11 & 1) != 0) {
            this.f42436x1 = this.Z;
        } else if ((i11 & 32) == 0) {
            P2();
        } else if (this.X1 != null) {
            this.f42436x1 = j3();
        } else {
            this.f42436x1 = k3();
        }
        this.Y |= 8;
    }
}
