package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.exc.InputCoercionException;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: compiled from: JsonParser.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class g implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final qo.i<m> f14824b = qo.i.a(m.values());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f14825a;

    /* JADX INFO: compiled from: JsonParser.java */
    public enum a {
        AUTO_CLOSE_SOURCE(true),
        ALLOW_COMMENTS(false),
        ALLOW_YAML_COMMENTS(false),
        ALLOW_UNQUOTED_FIELD_NAMES(false),
        ALLOW_SINGLE_QUOTES(false),
        ALLOW_UNQUOTED_CONTROL_CHARS(false),
        ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER(false),
        ALLOW_NUMERIC_LEADING_ZEROS(false),
        ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS(false),
        ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS(false),
        ALLOW_TRAILING_DECIMAL_POINT_FOR_NUMBERS(false),
        ALLOW_NON_NUMERIC_NUMBERS(false),
        ALLOW_MISSING_VALUES(false),
        ALLOW_TRAILING_COMMA(false),
        STRICT_DUPLICATE_DETECTION(false),
        IGNORE_UNDEFINED(false),
        INCLUDE_SOURCE_IN_LOCATION(true),
        USE_FAST_DOUBLE_PARSER(false),
        USE_FAST_BIG_NUMBER_PARSER(false);

        private final boolean _defaultState;
        private final int _mask = 1 << ordinal();

        a(boolean z11) {
            this._defaultState = z11;
        }

        public static int a() {
            int iD = 0;
            for (a aVar : values()) {
                if (aVar.b()) {
                    iD |= aVar.d();
                }
            }
            return iD;
        }

        public boolean b() {
            return this._defaultState;
        }

        public boolean c(int i11) {
            return (i11 & this._mask) != 0;
        }

        public int d() {
            return this._mask;
        }
    }

    /* JADX INFO: compiled from: JsonParser.java */
    public enum b {
        INT,
        LONG,
        BIG_INTEGER,
        FLOAT,
        DOUBLE,
        BIG_DECIMAL
    }

    protected g() {
        this.f14825a = d.f14795l;
    }

    public int A() {
        return o0();
    }

    public abstract float A0() throws IOException;

    public abstract int C0() throws IOException;

    public abstract long D0() throws IOException;

    public abstract BigInteger E() throws IOException;

    public byte[] I() throws IOException {
        return S(com.fasterxml.jackson.core.b.a());
    }

    public abstract b P0() throws IOException;

    public abstract String R1() throws IOException;

    public abstract byte[] S(com.fasterxml.jackson.core.a aVar) throws IOException;

    public abstract char[] S1() throws IOException;

    public abstract Number T0() throws IOException;

    public abstract int T1() throws IOException;

    public abstract int U1() throws IOException;

    public abstract f V1();

    public Object W0() throws IOException {
        return T0();
    }

    public Object W1() throws IOException {
        return null;
    }

    public Object X0() throws IOException {
        return null;
    }

    public int X1() throws IOException {
        return Y1(0);
    }

    public long Z1() throws IOException {
        return a2(0L);
    }

    public boolean a0() throws IOException {
        i iVarZ = z();
        if (iVarZ == i.VALUE_TRUE) {
            return true;
        }
        if (iVarZ == i.VALUE_FALSE) {
            return false;
        }
        throw new JsonParseException(this, String.format("Current token (%s) not of boolean type", iVarZ)).f(null);
    }

    public byte b0() throws IOException {
        int iC0 = C0();
        if (iC0 < -128 || iC0 > 255) {
            throw new InputCoercionException(this, String.format("Numeric value (%s) out of range of Java byte", R1()), i.VALUE_NUMBER_INT, Byte.TYPE);
        }
        return (byte) iC0;
    }

    public abstract h b1();

    public String b2() throws IOException {
        return c2(null);
    }

    public qo.i<m> c1() {
        return f14824b;
    }

    public abstract String c2(String str) throws IOException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close() throws IOException;

    public abstract j d0();

    public short d1() throws IOException {
        int iC0 = C0();
        if (iC0 < -32768 || iC0 > 32767) {
            throw new InputCoercionException(this, String.format("Numeric value (%s) out of range of Java short", R1()), i.VALUE_NUMBER_INT, Short.TYPE);
        }
        return (short) iC0;
    }

    public abstract boolean d2();

    protected JsonParseException e(String str) {
        return new JsonParseException(this, str).f(null);
    }

    public abstract boolean e2();

    protected void f() {
        throw new UnsupportedOperationException("Operation not supported by parser of type " + getClass().getName());
    }

    public abstract boolean f2(i iVar);

    public boolean g() {
        return false;
    }

    public abstract boolean g2(int i11);

    public abstract f h0();

    public boolean h2(a aVar) {
        return aVar.c(this.f14825a);
    }

    public abstract String i0() throws IOException;

    public boolean i2(o oVar) {
        return oVar.h().c(this.f14825a);
    }

    public boolean j2() {
        return z() == i.VALUE_NUMBER_INT;
    }

    public boolean k() {
        return false;
    }

    public boolean k2() {
        return z() == i.START_ARRAY;
    }

    public boolean l2() {
        return z() == i.START_OBJECT;
    }

    public boolean m2() throws IOException {
        return false;
    }

    public abstract i n0();

    public String n2() throws IOException {
        if (p2() == i.FIELD_NAME) {
            return i0();
        }
        return null;
    }

    @Deprecated
    public abstract int o0();

    public String o2() throws IOException {
        if (p2() == i.VALUE_STRING) {
            return R1();
        }
        return null;
    }

    public abstract BigDecimal p0() throws IOException;

    public abstract i p2() throws IOException;

    public abstract double r0() throws IOException;

    public g r2(int i11, int i12) {
        return v2((i11 & i12) | (this.f14825a & (~i12)));
    }

    public abstract void s();

    public int s2(com.fasterxml.jackson.core.a aVar, OutputStream outputStream) throws IOException {
        f();
        return 0;
    }

    public boolean t2() {
        return false;
    }

    public String u() throws IOException {
        return i0();
    }

    public void u2(Object obj) {
        h hVarB1 = b1();
        if (hVarB1 != null) {
            hVarB1.j(obj);
        }
    }

    public Object v0() throws IOException {
        return null;
    }

    @Deprecated
    public g v2(int i11) {
        this.f14825a = i11;
        return this;
    }

    public abstract g w2() throws IOException;

    public n x2() {
        return n.a();
    }

    public i z() {
        return n0();
    }

    protected g(int i11) {
        this.f14825a = i11;
    }

    public int Y1(int i11) throws IOException {
        return i11;
    }

    public long a2(long j11) throws IOException {
        return j11;
    }

    public g q2(int i11, int i12) {
        return this;
    }
}
