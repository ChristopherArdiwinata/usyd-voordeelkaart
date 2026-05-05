package hp;

/* JADX INFO: compiled from: SimpleType.java */
/* JADX INFO: loaded from: classes4.dex */
public class m extends n {
    protected m(Class<?> cls) {
        this(cls, o.i(), null, null);
    }

    public static m c0(Class<?> cls) {
        return new m(cls, null, null, null, null, null, false);
    }

    @Override // ro.k
    public boolean E() {
        return false;
    }

    @Override // ro.k
    public ro.k Q(Class<?> cls, o oVar, ro.k kVar, ro.k[] kVarArr) {
        return null;
    }

    @Override // ro.k
    public ro.k S(ro.k kVar) {
        throw new IllegalArgumentException("Simple types have no content types; cannot call withContentType()");
    }

    @Override // ro.k
    public ro.k T(Object obj) {
        throw new IllegalArgumentException("Simple types have no content types; cannot call withContenTypeHandler()");
    }

    @Override // hp.n
    protected String b0() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f66130a.getName());
        int iP = this.f35588h.p();
        if (iP > 0 && a0(iP)) {
            sb2.append('<');
            for (int i11 = 0; i11 < iP; i11++) {
                ro.k kVarF = f(i11);
                if (i11 > 0) {
                    sb2.append(',');
                }
                sb2.append(kVarF.e());
            }
            sb2.append('>');
        }
        return sb2.toString();
    }

    @Override // ro.k
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public m U(Object obj) {
        throw new IllegalArgumentException("Simple types have no content types; cannot call withContenValueHandler()");
    }

    @Override // ro.k
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public m W() {
        return this.f66134e ? this : new m(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f66132c, this.f66133d, true);
    }

    @Override // ro.k
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        m mVar = (m) obj;
        if (mVar.f66130a != this.f66130a) {
            return false;
        }
        return this.f35588h.equals(mVar.f35588h);
    }

    @Override // ro.k
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public m X(Object obj) {
        return this.f66133d == obj ? this : new m(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f66132c, obj, this.f66134e);
    }

    @Override // ro.k
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public m Y(Object obj) {
        return obj == this.f66132c ? this : new m(this.f66130a, this.f35588h, this.f35586f, this.f35587g, obj, this.f66133d, this.f66134e);
    }

    @Override // ro.k
    public StringBuilder l(StringBuilder sb2) {
        return n.Z(this.f66130a, sb2, true);
    }

    @Override // ro.k
    public StringBuilder n(StringBuilder sb2) {
        n.Z(this.f66130a, sb2, false);
        int iP = this.f35588h.p();
        if (iP > 0) {
            sb2.append('<');
            for (int i11 = 0; i11 < iP; i11++) {
                sb2 = f(i11).n(sb2);
            }
            sb2.append('>');
        }
        sb2.append(';');
        return sb2;
    }

    @Override // ro.k
    public String toString() {
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("[simple type, class ");
        sb2.append(b0());
        sb2.append(']');
        return sb2.toString();
    }

    @Override // ro.k
    public boolean v() {
        return false;
    }

    protected m(Class<?> cls, o oVar, ro.k kVar, ro.k[] kVarArr) {
        this(cls, oVar, kVar, kVarArr, null, null, false);
    }

    protected m(Class<?> cls, o oVar, ro.k kVar, ro.k[] kVarArr, Object obj, Object obj2, boolean z11) {
        super(cls, oVar, kVar, kVarArr, (oVar == null ? o.i() : oVar).hashCode(), obj, obj2, z11);
    }

    protected m(Class<?> cls, o oVar, ro.k kVar, ro.k[] kVarArr, int i11, Object obj, Object obj2, boolean z11) {
        super(cls, oVar, kVar, kVarArr, i11, obj, obj2, z11);
    }
}
