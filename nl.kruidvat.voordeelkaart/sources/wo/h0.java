package wo;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: compiled from: StdValueInstantiator.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public class h0 extends uo.w implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final String f84394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Class<?> f84395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected yo.p f84396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected yo.p f84397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected uo.u[] f84398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected ro.k f84399f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected yo.p f84400g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected uo.u[] f84401h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected ro.k f84402i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected yo.p f84403j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected uo.u[] f84404k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected yo.p f84405l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected yo.p f84406m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected yo.p f84407n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected yo.p f84408o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected yo.p f84409p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected yo.p f84410q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected yo.p f84411r;

    public h0(ro.f fVar, ro.k kVar) {
        this.f84394a = kVar == null ? "UNKNOWN TYPE" : kVar.toString();
        this.f84395b = kVar == null ? Object.class : kVar.q();
    }

    private Object I(yo.p pVar, uo.u[] uVarArr, ro.g gVar, Object obj) throws IOException {
        if (pVar == null) {
            throw new IllegalStateException("No delegate constructor for " + S());
        }
        try {
            if (uVarArr == null) {
                return pVar.s(obj);
            }
            int length = uVarArr.length;
            Object[] objArr = new Object[length];
            for (int i11 = 0; i11 < length; i11++) {
                uo.u uVar = uVarArr[i11];
                if (uVar == null) {
                    objArr[i11] = obj;
                } else {
                    objArr[i11] = gVar.J(uVar.r(), uVar, null);
                }
            }
            return pVar.r(objArr);
        } catch (Exception e11) {
            throw T(gVar, e11);
        }
    }

    static Double U(BigDecimal bigDecimal) {
        double dDoubleValue = bigDecimal.doubleValue();
        if (Double.isInfinite(dDoubleValue)) {
            return null;
        }
        return Double.valueOf(dDoubleValue);
    }

    @Override // uo.w
    public Object A(ro.g gVar, Object obj) throws IOException {
        yo.p pVar;
        yo.p pVar2 = this.f84400g;
        return (pVar2 != null || (pVar = this.f84403j) == null) ? I(pVar2, this.f84401h, gVar, obj) : I(pVar, this.f84404k, gVar, obj);
    }

    @Override // uo.w
    public yo.p B() {
        return this.f84403j;
    }

    @Override // uo.w
    public ro.k C(ro.f fVar) {
        return this.f84402i;
    }

    @Override // uo.w
    public yo.p D() {
        return this.f84396c;
    }

    @Override // uo.w
    public yo.p E() {
        return this.f84400g;
    }

    @Override // uo.w
    public ro.k F(ro.f fVar) {
        return this.f84399f;
    }

    @Override // uo.w
    public uo.u[] G(ro.f fVar) {
        return this.f84398e;
    }

    @Override // uo.w
    public Class<?> H() {
        return this.f84395b;
    }

    public void J(yo.p pVar, ro.k kVar, uo.u[] uVarArr) {
        this.f84403j = pVar;
        this.f84402i = kVar;
        this.f84404k = uVarArr;
    }

    public void K(yo.p pVar) {
        this.f84410q = pVar;
    }

    public void L(yo.p pVar) {
        this.f84408o = pVar;
    }

    public void M(yo.p pVar) {
        this.f84411r = pVar;
    }

    public void N(yo.p pVar) {
        this.f84409p = pVar;
    }

    public void O(yo.p pVar) {
        this.f84406m = pVar;
    }

    public void P(yo.p pVar) {
        this.f84407n = pVar;
    }

    public void Q(yo.p pVar, yo.p pVar2, ro.k kVar, uo.u[] uVarArr, yo.p pVar3, uo.u[] uVarArr2) {
        this.f84396c = pVar;
        this.f84400g = pVar2;
        this.f84399f = kVar;
        this.f84401h = uVarArr;
        this.f84397d = pVar3;
        this.f84398e = uVarArr2;
    }

    public void R(yo.p pVar) {
        this.f84405l = pVar;
    }

    public String S() {
        return this.f84394a;
    }

    protected JsonMappingException T(ro.g gVar, Throwable th2) {
        Throwable cause;
        if (((th2 instanceof ExceptionInInitializerError) || (th2 instanceof InvocationTargetException)) && (cause = th2.getCause()) != null) {
            th2 = cause;
        }
        return V(gVar, th2);
    }

    protected JsonMappingException V(ro.g gVar, Throwable th2) {
        return th2 instanceof JsonMappingException ? (JsonMappingException) th2 : gVar.r0(H(), th2);
    }

    @Override // uo.w
    public boolean a() {
        return this.f84410q != null;
    }

    @Override // uo.w
    public boolean b() {
        return this.f84408o != null;
    }

    @Override // uo.w
    public boolean c() {
        return this.f84411r != null;
    }

    @Override // uo.w
    public boolean d() {
        return this.f84409p != null;
    }

    @Override // uo.w
    public boolean e() {
        return this.f84406m != null;
    }

    @Override // uo.w
    public boolean f() {
        return this.f84407n != null;
    }

    @Override // uo.w
    public boolean g() {
        return this.f84397d != null;
    }

    @Override // uo.w
    public boolean h() {
        return this.f84405l != null;
    }

    @Override // uo.w
    public boolean i() {
        return this.f84402i != null;
    }

    @Override // uo.w
    public boolean j() {
        return this.f84396c != null;
    }

    @Override // uo.w
    public boolean k() {
        return this.f84399f != null;
    }

    @Override // uo.w
    public boolean l() {
        return j() || k() || i() || g() || h() || e() || f() || d() || c();
    }

    @Override // uo.w
    public Object n(ro.g gVar, BigDecimal bigDecimal) throws IOException {
        Double dU;
        yo.p pVar = this.f84410q;
        if (pVar != null) {
            try {
                return pVar.s(bigDecimal);
            } catch (Exception e11) {
                return gVar.b0(this.f84410q.k(), bigDecimal, T(gVar, e11));
            }
        }
        if (this.f84409p == null || (dU = U(bigDecimal)) == null) {
            return super.n(gVar, bigDecimal);
        }
        try {
            return this.f84409p.s(dU);
        } catch (Exception e12) {
            return gVar.b0(this.f84409p.k(), dU, T(gVar, e12));
        }
    }

    @Override // uo.w
    public Object o(ro.g gVar, BigInteger bigInteger) throws IOException {
        yo.p pVar = this.f84408o;
        if (pVar == null) {
            return super.o(gVar, bigInteger);
        }
        try {
            return pVar.s(bigInteger);
        } catch (Exception e11) {
            return gVar.b0(this.f84408o.k(), bigInteger, T(gVar, e11));
        }
    }

    @Override // uo.w
    public Object p(ro.g gVar, boolean z11) throws IOException {
        if (this.f84411r == null) {
            return super.p(gVar, z11);
        }
        Boolean boolValueOf = Boolean.valueOf(z11);
        try {
            return this.f84411r.s(boolValueOf);
        } catch (Exception e11) {
            return gVar.b0(this.f84411r.k(), boolValueOf, T(gVar, e11));
        }
    }

    @Override // uo.w
    public Object q(ro.g gVar, double d11) throws IOException {
        if (this.f84409p != null) {
            Double dValueOf = Double.valueOf(d11);
            try {
                return this.f84409p.s(dValueOf);
            } catch (Exception e11) {
                return gVar.b0(this.f84409p.k(), dValueOf, T(gVar, e11));
            }
        }
        if (this.f84410q == null) {
            return super.q(gVar, d11);
        }
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(d11);
        try {
            return this.f84410q.s(bigDecimalValueOf);
        } catch (Exception e12) {
            return gVar.b0(this.f84410q.k(), bigDecimalValueOf, T(gVar, e12));
        }
    }

    @Override // uo.w
    public Object r(ro.g gVar, int i11) throws IOException {
        if (this.f84406m != null) {
            Integer numValueOf = Integer.valueOf(i11);
            try {
                return this.f84406m.s(numValueOf);
            } catch (Exception e11) {
                return gVar.b0(this.f84406m.k(), numValueOf, T(gVar, e11));
            }
        }
        if (this.f84407n != null) {
            Long lValueOf = Long.valueOf(i11);
            try {
                return this.f84407n.s(lValueOf);
            } catch (Exception e12) {
                return gVar.b0(this.f84407n.k(), lValueOf, T(gVar, e12));
            }
        }
        if (this.f84408o == null) {
            return super.r(gVar, i11);
        }
        BigInteger bigIntegerValueOf = BigInteger.valueOf(i11);
        try {
            return this.f84408o.s(bigIntegerValueOf);
        } catch (Exception e13) {
            return gVar.b0(this.f84408o.k(), bigIntegerValueOf, T(gVar, e13));
        }
    }

    @Override // uo.w
    public Object s(ro.g gVar, long j11) throws IOException {
        if (this.f84407n != null) {
            Long lValueOf = Long.valueOf(j11);
            try {
                return this.f84407n.s(lValueOf);
            } catch (Exception e11) {
                return gVar.b0(this.f84407n.k(), lValueOf, T(gVar, e11));
            }
        }
        if (this.f84408o == null) {
            return super.s(gVar, j11);
        }
        BigInteger bigIntegerValueOf = BigInteger.valueOf(j11);
        try {
            return this.f84408o.s(bigIntegerValueOf);
        } catch (Exception e12) {
            return gVar.b0(this.f84408o.k(), bigIntegerValueOf, T(gVar, e12));
        }
    }

    @Override // uo.w
    public Object t(ro.g gVar, Object[] objArr) throws IOException {
        yo.p pVar = this.f84397d;
        if (pVar == null) {
            return super.t(gVar, objArr);
        }
        try {
            return pVar.r(objArr);
        } catch (Exception e11) {
            return gVar.b0(this.f84395b, objArr, T(gVar, e11));
        }
    }

    @Override // uo.w
    public Object v(ro.g gVar, String str) throws IOException {
        yo.p pVar = this.f84405l;
        if (pVar == null) {
            return super.v(gVar, str);
        }
        try {
            return pVar.s(str);
        } catch (Exception e11) {
            return gVar.b0(this.f84405l.k(), str, T(gVar, e11));
        }
    }

    @Override // uo.w
    public Object x(ro.g gVar, Object obj) throws IOException {
        yo.p pVar = this.f84403j;
        return (pVar != null || this.f84400g == null) ? I(pVar, this.f84404k, gVar, obj) : A(gVar, obj);
    }

    @Override // uo.w
    public Object y(ro.g gVar) throws IOException {
        yo.p pVar = this.f84396c;
        if (pVar == null) {
            return super.y(gVar);
        }
        try {
            return pVar.q();
        } catch (Exception e11) {
            return gVar.b0(this.f84395b, null, T(gVar, e11));
        }
    }

    @Override // uo.w
    public Object z(ro.g gVar) throws IOException {
        return this.f84396c != null ? y(gVar) : this.f84397d != null ? t(gVar, new Object[this.f84398e.length]) : super.z(gVar);
    }
}
