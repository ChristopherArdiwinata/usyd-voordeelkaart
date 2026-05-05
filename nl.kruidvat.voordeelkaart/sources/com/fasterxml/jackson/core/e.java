package com.fasterxml.jackson.core;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import po.b;

/* JADX INFO: compiled from: JsonGenerator.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class e implements Closeable, Flushable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final qo.i<p> f14808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final qo.i<p> f14809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final qo.i<p> f14810d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected k f14811a;

    /* JADX INFO: compiled from: JsonGenerator.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14812a;

        static {
            int[] iArr = new int[b.a.values().length];
            f14812a = iArr;
            try {
                iArr[b.a.PARENT_PROPERTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14812a[b.a.PAYLOAD_PROPERTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14812a[b.a.METADATA_PROPERTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14812a[b.a.WRAPPER_OBJECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14812a[b.a.WRAPPER_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: compiled from: JsonGenerator.java */
    public enum b {
        AUTO_CLOSE_TARGET(true),
        AUTO_CLOSE_JSON_CONTENT(true),
        FLUSH_PASSED_TO_STREAM(true),
        QUOTE_FIELD_NAMES(true),
        QUOTE_NON_NUMERIC_NUMBERS(true),
        ESCAPE_NON_ASCII(false),
        WRITE_NUMBERS_AS_STRINGS(false),
        WRITE_BIGDECIMAL_AS_PLAIN(false),
        STRICT_DUPLICATE_DETECTION(false),
        IGNORE_UNKNOWN(false),
        USE_FAST_DOUBLE_WRITER(false),
        WRITE_HEX_UPPER_CASE(true);

        private final boolean _defaultState;
        private final int _mask = 1 << ordinal();

        b(boolean z11) {
            this._defaultState = z11;
        }

        public static int a() {
            int iD = 0;
            for (b bVar : values()) {
                if (bVar.b()) {
                    iD |= bVar.d();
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

    static {
        qo.i<p> iVarA = qo.i.a(p.values());
        f14808b = iVarA;
        f14809c = iVarA.c(p.CAN_WRITE_FORMATTED_NUMBERS);
        f14810d = iVarA.c(p.CAN_WRITE_BINARY_NATIVELY);
    }

    protected e() {
    }

    public boolean A() {
        return false;
    }

    public void A0(int[] iArr, int i11, int i12) throws IOException {
        if (iArr == null) {
            throw new IllegalArgumentException("null array");
        }
        g(iArr.length, i11, i12);
        q2(iArr, i12);
        int i13 = i12 + i11;
        while (i11 < i13) {
            Y1(iArr[i11]);
            i11++;
        }
        d1();
    }

    public po.b A2(po.b bVar) throws IOException {
        i iVar = bVar.f61776f;
        if (iVar == i.START_OBJECT) {
            R1();
        } else if (iVar == i.START_ARRAY) {
            d1();
        }
        if (bVar.f61777g) {
            int i11 = a.f14812a[bVar.f61775e.ordinal()];
            if (i11 == 1) {
                Object obj = bVar.f61773c;
                x2(bVar.f61774d, obj instanceof String ? (String) obj : String.valueOf(obj));
            } else if (i11 != 2 && i11 != 3) {
                if (i11 != 5) {
                    R1();
                    return bVar;
                }
                d1();
                return bVar;
            }
        }
        return bVar;
    }

    public void C0(long[] jArr, int i11, int i12) throws IOException {
        if (jArr == null) {
            throw new IllegalArgumentException("null array");
        }
        g(jArr.length, i11, i12);
        q2(jArr, i12);
        int i13 = i12 + i11;
        while (i11 < i13) {
            Z1(jArr[i11]);
            i11++;
        }
        d1();
    }

    public abstract int D0(com.fasterxml.jackson.core.a aVar, InputStream inputStream, int i11) throws IOException;

    public abstract e E(b bVar);

    public abstract int I();

    public int P0(InputStream inputStream, int i11) throws IOException {
        return D0(com.fasterxml.jackson.core.b.a(), inputStream, i11);
    }

    public abstract void R1() throws IOException;

    public abstract h S();

    public void S1(long j11) throws IOException {
        U1(Long.toString(j11));
    }

    public abstract void T0(com.fasterxml.jackson.core.a aVar, byte[] bArr, int i11, int i12) throws IOException;

    public abstract void T1(l lVar) throws IOException;

    public abstract void U1(String str) throws IOException;

    public abstract void V1() throws IOException;

    public void W0(byte[] bArr) throws IOException {
        T0(com.fasterxml.jackson.core.b.a(), bArr, 0, bArr.length);
    }

    public abstract void W1(double d11) throws IOException;

    public void X0(byte[] bArr, int i11, int i12) throws IOException {
        T0(com.fasterxml.jackson.core.b.a(), bArr, i11, i12);
    }

    public abstract void X1(float f11) throws IOException;

    public abstract void Y1(int i11) throws IOException;

    public abstract void Z1(long j11) throws IOException;

    public k a0() {
        return this.f14811a;
    }

    public abstract void a2(String str) throws IOException;

    public abstract boolean b0(b bVar);

    public abstract void b1(boolean z11) throws IOException;

    public abstract void b2(BigDecimal bigDecimal) throws IOException;

    public void c1(Object obj) throws IOException {
        if (obj == null) {
            V1();
        } else {
            if (obj instanceof byte[]) {
                W0((byte[]) obj);
                return;
            }
            throw new JsonGenerationException("No native support for writing embedded objects of type " + obj.getClass().getName(), this);
        }
    }

    public abstract void c2(BigInteger bigInteger) throws IOException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close() throws IOException;

    public abstract void d1() throws IOException;

    public void d2(short s11) throws IOException {
        Y1(s11);
    }

    protected void e(String str) throws JsonGenerationException {
        throw new JsonGenerationException(str, this);
    }

    public void e2(Object obj) throws IOException {
        throw new JsonGenerationException("No native support for writing Object Ids", this);
    }

    protected final void f() {
        qo.r.a();
    }

    public void f2(Object obj) throws IOException {
        throw new JsonGenerationException("No native support for writing Object Ids", this);
    }

    @Override // java.io.Flushable
    public abstract void flush() throws IOException;

    protected final void g(int i11, int i12, int i13) {
        if (i12 < 0 || i12 + i13 > i11) {
            throw new IllegalArgumentException(String.format("invalid argument(s) (offset=%d, length=%d) for input array of %d element", Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i11)));
        }
    }

    public e h0(int i11, int i12) {
        return n0((i11 & i12) | (I() & (~i12)));
    }

    public abstract void h2(char c11) throws IOException;

    public void i0(Object obj) {
        h hVarS = S();
        if (hVarS != null) {
            hVarS.j(obj);
        }
    }

    public void i2(l lVar) throws IOException {
        j2(lVar.getValue());
    }

    public abstract void j2(String str) throws IOException;

    protected void k(Object obj) throws IOException {
        if (obj == null) {
            V1();
            return;
        }
        if (obj instanceof String) {
            v2((String) obj);
            return;
        }
        if (obj instanceof Number) {
            Number number = (Number) obj;
            if (number instanceof Integer) {
                Y1(number.intValue());
                return;
            }
            if (number instanceof Long) {
                Z1(number.longValue());
                return;
            }
            if (number instanceof Double) {
                W1(number.doubleValue());
                return;
            }
            if (number instanceof Float) {
                X1(number.floatValue());
                return;
            }
            if (number instanceof Short) {
                d2(number.shortValue());
                return;
            }
            if (number instanceof Byte) {
                d2(number.byteValue());
                return;
            }
            if (number instanceof BigInteger) {
                c2((BigInteger) number);
                return;
            }
            if (number instanceof BigDecimal) {
                b2((BigDecimal) number);
                return;
            } else if (number instanceof AtomicInteger) {
                Y1(((AtomicInteger) number).get());
                return;
            } else if (number instanceof AtomicLong) {
                Z1(((AtomicLong) number).get());
                return;
            }
        } else if (obj instanceof byte[]) {
            W0((byte[]) obj);
            return;
        } else if (obj instanceof Boolean) {
            b1(((Boolean) obj).booleanValue());
            return;
        } else if (obj instanceof AtomicBoolean) {
            b1(((AtomicBoolean) obj).get());
            return;
        }
        throw new IllegalStateException("No ObjectCodec defined for the generator, can only serialize simple wrapper types (type passed " + obj.getClass().getName() + ")");
    }

    public abstract void k2(char[] cArr, int i11, int i12) throws IOException;

    public void l2(l lVar) throws IOException {
        m2(lVar.getValue());
    }

    public abstract void m2(String str) throws IOException;

    @Deprecated
    public abstract e n0(int i11);

    public abstract void n2() throws IOException;

    public abstract e o0(int i11);

    @Deprecated
    public void o2(int i11) throws IOException {
        n2();
    }

    public e p0(k kVar) {
        this.f14811a = kVar;
        return this;
    }

    public void p2(Object obj) throws IOException {
        n2();
        i0(obj);
    }

    public void q2(Object obj, int i11) throws IOException {
        o2(i11);
        i0(obj);
    }

    public e r0(l lVar) {
        throw new UnsupportedOperationException();
    }

    public abstract void r2() throws IOException;

    public boolean s() {
        return true;
    }

    public void s2(Object obj) throws IOException {
        r2();
        i0(obj);
    }

    public void t2(Object obj, int i11) throws IOException {
        s2(obj);
    }

    public boolean u() {
        return false;
    }

    public abstract void u2(l lVar) throws IOException;

    public void v0(double[] dArr, int i11, int i12) throws IOException {
        if (dArr == null) {
            throw new IllegalArgumentException("null array");
        }
        g(dArr.length, i11, i12);
        q2(dArr, i12);
        int i13 = i12 + i11;
        while (i11 < i13) {
            W1(dArr[i11]);
            i11++;
        }
        d1();
    }

    public abstract void v2(String str) throws IOException;

    public abstract void w2(char[] cArr, int i11, int i12) throws IOException;

    public abstract void writeObject(Object obj) throws IOException;

    public void x2(String str, String str2) throws IOException {
        U1(str);
        v2(str2);
    }

    public void y2(Object obj) throws IOException {
        throw new JsonGenerationException("No native support for writing Type Ids", this);
    }

    public boolean z() {
        return false;
    }

    public po.b z2(po.b bVar) throws IOException {
        Object obj = bVar.f61773c;
        i iVar = bVar.f61776f;
        if (A()) {
            bVar.f61777g = false;
            y2(obj);
        } else {
            String strValueOf = obj instanceof String ? (String) obj : String.valueOf(obj);
            bVar.f61777g = true;
            b.a aVar = bVar.f61775e;
            if (iVar != i.START_OBJECT && aVar.a()) {
                aVar = b.a.WRAPPER_ARRAY;
                bVar.f61775e = aVar;
            }
            int i11 = a.f14812a[aVar.ordinal()];
            if (i11 != 1 && i11 != 2) {
                if (i11 == 3) {
                    s2(bVar.f61771a);
                    x2(bVar.f61774d, strValueOf);
                    return bVar;
                }
                if (i11 != 4) {
                    n2();
                    v2(strValueOf);
                } else {
                    r2();
                    U1(strValueOf);
                }
            }
        }
        if (iVar == i.START_OBJECT) {
            s2(bVar.f61771a);
            return bVar;
        }
        if (iVar == i.START_ARRAY) {
            n2();
        }
        return bVar;
    }

    public void g2(String str) throws IOException {
    }

    public e d0(int i11, int i12) {
        return this;
    }
}
