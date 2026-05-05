package hp;

import java.lang.reflect.Array;

/* JADX INFO: compiled from: ArrayType.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends n {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final ro.k f35568l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final Object f35569m;

    protected a(ro.k kVar, o oVar, Object obj, Object obj2, Object obj3, boolean z11) {
        super(obj.getClass(), oVar, null, null, kVar.hashCode(), obj2, obj3, z11);
        this.f35568l = kVar;
        this.f35569m = obj;
    }

    public static a c0(ro.k kVar, o oVar) {
        return d0(kVar, oVar, null, null);
    }

    public static a d0(ro.k kVar, o oVar, Object obj, Object obj2) {
        return new a(kVar, oVar, Array.newInstance(kVar.q(), 0), obj, obj2, false);
    }

    @Override // ro.k
    public boolean A() {
        return false;
    }

    @Override // ro.k
    public boolean B() {
        return true;
    }

    @Override // ro.k
    public boolean D() {
        return true;
    }

    @Override // ro.k
    public boolean E() {
        return true;
    }

    @Override // ro.k
    public ro.k Q(Class<?> cls, o oVar, ro.k kVar, ro.k[] kVarArr) {
        return null;
    }

    @Override // ro.k
    public ro.k S(ro.k kVar) {
        return new a(kVar, this.f35588h, Array.newInstance(kVar.q(), 0), this.f66132c, this.f66133d, this.f66134e);
    }

    public Object[] e0() {
        return (Object[]) this.f35569m;
    }

    @Override // ro.k
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == a.class) {
            return this.f35568l.equals(((a) obj).f35568l);
        }
        return false;
    }

    @Override // ro.k
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public a T(Object obj) {
        return obj == this.f35568l.t() ? this : new a(this.f35568l.X(obj), this.f35588h, this.f35569m, this.f66132c, this.f66133d, this.f66134e);
    }

    @Override // ro.k
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public a U(Object obj) {
        return obj == this.f35568l.u() ? this : new a(this.f35568l.Y(obj), this.f35588h, this.f35569m, this.f66132c, this.f66133d, this.f66134e);
    }

    @Override // ro.k
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public a W() {
        return this.f66134e ? this : new a(this.f35568l.W(), this.f35588h, this.f35569m, this.f66132c, this.f66133d, true);
    }

    @Override // ro.k
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public a X(Object obj) {
        return obj == this.f66133d ? this : new a(this.f35568l, this.f35588h, this.f35569m, this.f66132c, obj, this.f66134e);
    }

    @Override // ro.k
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public a Y(Object obj) {
        return obj == this.f66132c ? this : new a(this.f35568l, this.f35588h, this.f35569m, obj, this.f66133d, this.f66134e);
    }

    @Override // ro.k
    public ro.k k() {
        return this.f35568l;
    }

    @Override // ro.k
    public StringBuilder l(StringBuilder sb2) {
        sb2.append('[');
        return this.f35568l.l(sb2);
    }

    @Override // ro.k
    public StringBuilder n(StringBuilder sb2) {
        sb2.append('[');
        return this.f35568l.n(sb2);
    }

    @Override // ro.k
    public String toString() {
        return "[array type, component type: " + this.f35568l + "]";
    }

    @Override // ro.k
    public boolean x() {
        return this.f35568l.x();
    }

    @Override // ro.k
    public boolean y() {
        return super.y() || this.f35568l.y();
    }
}
