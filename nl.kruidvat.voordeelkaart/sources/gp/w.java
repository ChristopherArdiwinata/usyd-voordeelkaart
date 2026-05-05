package gp;

import com.fasterxml.jackson.core.e;
import com.fasterxml.jackson.databind.JsonMappingException;
import io.k;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: compiled from: NumberSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public class w extends i0<Number> implements ep.i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final w f32906d = new w(Number.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final boolean f32907c;

    /* JADX INFO: compiled from: NumberSerializer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f32908a;

        static {
            int[] iArr = new int[k.c.values().length];
            f32908a = iArr;
            try {
                iArr[k.c.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: compiled from: NumberSerializer.java */
    static final class b extends o0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final b f32909c = new b();

        public b() {
            super(BigDecimal.class);
        }

        @Override // gp.o0, ro.o
        public boolean d(ro.a0 a0Var, Object obj) {
            return false;
        }

        @Override // gp.o0, gp.j0, ro.o
        public void f(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
            String string;
            if (eVar.b0(e.b.WRITE_BIGDECIMAL_AS_PLAIN)) {
                BigDecimal bigDecimal = (BigDecimal) obj;
                if (!x(eVar, bigDecimal)) {
                    a0Var.t0(String.format("Attempt to write plain `java.math.BigDecimal` (see JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN) with illegal scale (%d): needs to be between [-%d, %d]", Integer.valueOf(bigDecimal.scale()), 9999, 9999), new Object[0]);
                }
                string = bigDecimal.toPlainString();
            } else {
                string = obj.toString();
            }
            eVar.v2(string);
        }

        @Override // gp.o0
        public String v(Object obj) {
            throw new IllegalStateException();
        }

        protected boolean x(com.fasterxml.jackson.core.e eVar, BigDecimal bigDecimal) throws IOException {
            int iScale = bigDecimal.scale();
            return iScale >= -9999 && iScale <= 9999;
        }
    }

    public w(Class<? extends Number> cls) {
        super(cls, false);
        this.f32907c = cls == BigInteger.class;
    }

    public static ro.o<?> v() {
        return b.f32909c;
    }

    @Override // ep.i
    public ro.o<?> a(ro.a0 a0Var, ro.d dVar) throws JsonMappingException {
        k.d dVarP = p(a0Var, dVar, c());
        return (dVarP == null || a.f32908a[dVarP.i().ordinal()] != 1) ? this : c() == BigDecimal.class ? v() : n0.f32867c;
    }

    @Override // gp.j0, ro.o
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void f(Number number, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        if (number instanceof BigDecimal) {
            eVar.b2((BigDecimal) number);
            return;
        }
        if (number instanceof BigInteger) {
            eVar.c2((BigInteger) number);
            return;
        }
        if (number instanceof Long) {
            eVar.Z1(number.longValue());
            return;
        }
        if (number instanceof Double) {
            eVar.W1(number.doubleValue());
            return;
        }
        if (number instanceof Float) {
            eVar.X1(number.floatValue());
        } else if ((number instanceof Integer) || (number instanceof Byte) || (number instanceof Short)) {
            eVar.Y1(number.intValue());
        } else {
            eVar.a2(number.toString());
        }
    }
}
