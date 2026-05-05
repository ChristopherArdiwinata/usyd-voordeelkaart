package jo;

import com.adyen.checkout.components.core.Address;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.exc.InputCoercionException;
import com.fasterxml.jackson.core.g;
import com.fasterxml.jackson.core.i;
import com.fasterxml.jackson.core.io.JsonEOFException;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import ko.h;
import qo.r;

/* JADX INFO: compiled from: ParserMinimalBase.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final byte[] f42439e = new byte[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static final int[] f42440f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected static final BigInteger f42441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected static final BigInteger f42442h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected static final BigInteger f42443i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected static final BigInteger f42444j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected static final BigDecimal f42445k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected static final BigDecimal f42446l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected static final BigDecimal f42447m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected static final BigDecimal f42448n;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected i f42449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected i f42450d;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(-2147483648L);
        f42441g = bigIntegerValueOf;
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(2147483647L);
        f42442h = bigIntegerValueOf2;
        BigInteger bigIntegerValueOf3 = BigInteger.valueOf(Long.MIN_VALUE);
        f42443i = bigIntegerValueOf3;
        BigInteger bigIntegerValueOf4 = BigInteger.valueOf(Long.MAX_VALUE);
        f42444j = bigIntegerValueOf4;
        f42445k = new BigDecimal(bigIntegerValueOf3);
        f42446l = new BigDecimal(bigIntegerValueOf4);
        f42447m = new BigDecimal(bigIntegerValueOf);
        f42448n = new BigDecimal(bigIntegerValueOf2);
    }

    protected c() {
    }

    protected static final String A2(int i11) {
        char c11 = (char) i11;
        if (Character.isISOControl(c11)) {
            return "(CTRL-CHAR, code " + i11 + ")";
        }
        if (i11 <= 255) {
            return "'" + c11 + "' (code " + i11 + ")";
        }
        return "'" + c11 + "' (code " + i11 + " / 0x" + Integer.toHexString(i11) + ")";
    }

    @Override // com.fasterxml.jackson.core.g
    public int A() {
        i iVar = this.f42449c;
        if (iVar == null) {
            return 0;
        }
        return iVar.c();
    }

    protected abstract void B2() throws JsonParseException;

    protected boolean C2(String str) {
        return Address.ADDRESS_NULL_PLACEHOLDER.equals(str);
    }

    protected String D2(String str) {
        int length = str.length();
        if (length < 1000) {
            return str;
        }
        if (str.startsWith("-")) {
            length--;
        }
        return String.format("[Integer with %d digits]", Integer.valueOf(length));
    }

    protected String E2(String str) {
        int length = str.length();
        if (length < 1000) {
            return str;
        }
        if (str.startsWith("-")) {
            length--;
        }
        return String.format("[number with %d characters]", Integer.valueOf(length));
    }

    protected final void F2(String str) throws JsonParseException {
        throw e(str);
    }

    protected final void G2(String str, Object obj) throws JsonParseException {
        throw e(String.format(str, obj));
    }

    protected final void H2(String str, Object obj, Object obj2) throws JsonParseException {
        throw e(String.format(str, obj, obj2));
    }

    protected void I2(String str, i iVar, Class<?> cls) throws InputCoercionException {
        throw new InputCoercionException(this, str, iVar, cls);
    }

    protected void J2() throws JsonParseException {
        K2(" in " + this.f42449c, this.f42449c);
    }

    protected void K2(String str, i iVar) throws JsonParseException {
        throw new JsonEOFException(this, iVar, "Unexpected end-of-input" + str);
    }

    protected void L2(i iVar) throws JsonParseException {
        K2(iVar == i.VALUE_STRING ? " in a String value" : (iVar == i.VALUE_NUMBER_INT || iVar == i.VALUE_NUMBER_FLOAT) ? " in a Number value" : " in a value", iVar);
    }

    protected void M2(int i11) throws JsonParseException {
        N2(i11, "Expected space separating root-level values");
    }

    protected void N2(int i11, String str) throws JsonParseException {
        if (i11 < 0) {
            J2();
        }
        String str2 = String.format("Unexpected character (%s)", A2(i11));
        if (str != null) {
            str2 = str2 + ": " + str;
        }
        F2(str2);
    }

    protected <T> T O2(int i11, String str) throws JsonParseException {
        String str2 = String.format("Unexpected character (%s) in numeric value", A2(i11));
        if (str != null) {
            str2 = str2 + ": " + str;
        }
        F2(str2);
        return null;
    }

    protected final void P2() {
        r.a();
    }

    protected void Q2(int i11) throws JsonParseException {
        F2("Illegal character (" + A2((char) i11) + "): only regular white space (\\r, \\n, \\t) is allowed between tokens");
    }

    @Override // com.fasterxml.jackson.core.g
    public abstract String R1() throws IOException;

    protected final void R2(String str, Throwable th2) throws JsonParseException {
        throw y2(str, th2);
    }

    protected void S2(String str) throws JsonParseException {
        F2("Invalid numeric value: " + str);
    }

    protected void T2() throws IOException {
        U2(R1());
    }

    protected void U2(String str) throws IOException {
        V2(str, z());
    }

    protected void V2(String str, i iVar) throws IOException {
        I2(String.format("Numeric value (%s) out of range of int (%d - %s)", D2(str), Integer.MIN_VALUE, Integer.MAX_VALUE), iVar, Integer.TYPE);
    }

    protected void W2() throws IOException {
        X2(R1());
    }

    @Override // com.fasterxml.jackson.core.g
    public int X1() throws IOException {
        i iVar = this.f42449c;
        return (iVar == i.VALUE_NUMBER_INT || iVar == i.VALUE_NUMBER_FLOAT) ? C0() : Y1(0);
    }

    protected void X2(String str) throws IOException {
        Y2(str, z());
    }

    @Override // com.fasterxml.jackson.core.g
    public int Y1(int i11) throws IOException {
        i iVar = this.f42449c;
        if (iVar == i.VALUE_NUMBER_INT || iVar == i.VALUE_NUMBER_FLOAT) {
            return C0();
        }
        if (iVar == null) {
            return i11;
        }
        int iC = iVar.c();
        if (iC == 6) {
            String strR1 = R1();
            if (C2(strR1)) {
                return 0;
            }
            return h.c(strR1, i11);
        }
        switch (iC) {
            case 9:
                return 1;
            case 10:
            case 11:
                return 0;
            case 12:
                Object objV0 = v0();
                return objV0 instanceof Number ? ((Number) objV0).intValue() : i11;
            default:
                return i11;
        }
    }

    protected void Y2(String str, i iVar) throws IOException {
        I2(String.format("Numeric value (%s) out of range of long (%d - %s)", D2(str), Long.MIN_VALUE, Long.MAX_VALUE), iVar, Long.TYPE);
    }

    @Override // com.fasterxml.jackson.core.g
    public long Z1() throws IOException {
        i iVar = this.f42449c;
        return (iVar == i.VALUE_NUMBER_INT || iVar == i.VALUE_NUMBER_FLOAT) ? D0() : a2(0L);
    }

    @Override // com.fasterxml.jackson.core.g
    public long a2(long j11) throws IOException {
        i iVar = this.f42449c;
        if (iVar == i.VALUE_NUMBER_INT || iVar == i.VALUE_NUMBER_FLOAT) {
            return D0();
        }
        if (iVar == null) {
            return j11;
        }
        int iC = iVar.c();
        if (iC == 6) {
            String strR1 = R1();
            if (C2(strR1)) {
                return 0L;
            }
            return h.d(strR1, j11);
        }
        switch (iC) {
            case 9:
                return 1L;
            case 10:
            case 11:
                return 0L;
            case 12:
                Object objV0 = v0();
                return objV0 instanceof Number ? ((Number) objV0).longValue() : j11;
            default:
                return j11;
        }
    }

    @Override // com.fasterxml.jackson.core.g
    public String b2() throws IOException {
        return c2(null);
    }

    @Override // com.fasterxml.jackson.core.g
    public String c2(String str) throws IOException {
        i iVar = this.f42449c;
        return iVar == i.VALUE_STRING ? R1() : iVar == i.FIELD_NAME ? i0() : (iVar == null || iVar == i.VALUE_NULL || !iVar.h()) ? str : R1();
    }

    @Override // com.fasterxml.jackson.core.g
    public boolean d2() {
        return this.f42449c != null;
    }

    @Override // com.fasterxml.jackson.core.g
    public boolean f2(i iVar) {
        return this.f42449c == iVar;
    }

    @Override // com.fasterxml.jackson.core.g
    public boolean g2(int i11) {
        i iVar = this.f42449c;
        return iVar == null ? i11 == 0 : iVar.c() == i11;
    }

    @Override // com.fasterxml.jackson.core.g
    public abstract String i0() throws IOException;

    @Override // com.fasterxml.jackson.core.g
    public boolean j2() {
        return this.f42449c == i.VALUE_NUMBER_INT;
    }

    @Override // com.fasterxml.jackson.core.g
    public boolean k2() {
        return this.f42449c == i.START_ARRAY;
    }

    @Override // com.fasterxml.jackson.core.g
    public boolean l2() {
        return this.f42449c == i.START_OBJECT;
    }

    @Override // com.fasterxml.jackson.core.g
    public i n0() {
        return this.f42449c;
    }

    @Override // com.fasterxml.jackson.core.g
    @Deprecated
    public int o0() {
        i iVar = this.f42449c;
        if (iVar == null) {
            return 0;
        }
        return iVar.c();
    }

    @Override // com.fasterxml.jackson.core.g
    public abstract i p2() throws IOException;

    @Override // com.fasterxml.jackson.core.g
    public void s() {
        i iVar = this.f42449c;
        if (iVar != null) {
            this.f42450d = iVar;
            this.f42449c = null;
        }
    }

    @Override // com.fasterxml.jackson.core.g
    public g w2() throws IOException {
        i iVar = this.f42449c;
        if (iVar == i.START_OBJECT || iVar == i.START_ARRAY) {
            int i11 = 1;
            while (true) {
                i iVarP2 = p2();
                if (iVarP2 == null) {
                    B2();
                    return this;
                }
                if (iVarP2.j()) {
                    i11++;
                } else if (iVarP2.i()) {
                    i11--;
                    if (i11 == 0) {
                        break;
                    }
                } else if (iVarP2 == i.NOT_AVAILABLE) {
                    G2("Not enough content available for `skipChildren()`: non-blocking parser? (%s)", getClass().getName());
                }
            }
        }
        return this;
    }

    protected final JsonParseException y2(String str, Throwable th2) {
        return new JsonParseException(this, str, th2);
    }

    @Override // com.fasterxml.jackson.core.g
    public i z() {
        return this.f42449c;
    }

    protected void z2(String str, qo.c cVar, com.fasterxml.jackson.core.a aVar) throws IOException {
        try {
            aVar.e(str, cVar);
        } catch (IllegalArgumentException e11) {
            F2(e11.getMessage());
        }
    }

    protected c(int i11) {
        super(i11);
    }
}
