package hp;

/* JADX INFO: compiled from: CollectionLikeType.java */
/* JADX INFO: loaded from: classes4.dex */
public class d extends n {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final ro.k f35576l;

    protected d(Class<?> cls, o oVar, ro.k kVar, ro.k[] kVarArr, ro.k kVar2, Object obj, Object obj2, boolean z11) {
        super(cls, oVar, kVar, kVarArr, kVar2.hashCode(), obj, obj2, z11);
        this.f35576l = kVar2;
    }

    @Override // ro.k
    public boolean C() {
        return true;
    }

    @Override // ro.k
    public boolean E() {
        return true;
    }

    @Override // ro.k
    public ro.k Q(Class<?> cls, o oVar, ro.k kVar, ro.k[] kVarArr) {
        return new d(cls, oVar, kVar, kVarArr, this.f35576l, this.f66132c, this.f66133d, this.f66134e);
    }

    @Override // ro.k
    public ro.k S(ro.k kVar) {
        return this.f35576l == kVar ? this : new d(this.f66130a, this.f35588h, this.f35586f, this.f35587g, kVar, this.f66132c, this.f66133d, this.f66134e);
    }

    @Override // ro.k
    public ro.k V(ro.k kVar) {
        ro.k kVarV;
        ro.k kVarV2 = super.V(kVar);
        ro.k kVarK = kVar.k();
        return (kVarK == null || (kVarV = this.f35576l.V(kVarK)) == this.f35576l) ? kVarV2 : kVarV2.S(kVarV);
    }

    @Override // hp.n
    protected String b0() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f66130a.getName());
        if (this.f35576l != null && a0(1)) {
            sb2.append('<');
            sb2.append(this.f35576l.e());
            sb2.append('>');
        }
        return sb2.toString();
    }

    @Override // ro.k
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public d T(Object obj) {
        return new d(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f35576l.X(obj), this.f66132c, this.f66133d, this.f66134e);
    }

    @Override // ro.k
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public d U(Object obj) {
        return new d(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f35576l.Y(obj), this.f66132c, this.f66133d, this.f66134e);
    }

    @Override // ro.k
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public d W() {
        return this.f66134e ? this : new d(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f35576l.W(), this.f66132c, this.f66133d, true);
    }

    @Override // ro.k
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.f66130a == dVar.f66130a && this.f35576l.equals(dVar.f35576l);
    }

    @Override // ro.k
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public d X(Object obj) {
        return new d(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f35576l, this.f66132c, obj, this.f66134e);
    }

    @Override // ro.k
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public d Y(Object obj) {
        return new d(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f35576l, obj, this.f66133d, this.f66134e);
    }

    @Override // ro.k
    public ro.k k() {
        return this.f35576l;
    }

    @Override // ro.k
    public StringBuilder l(StringBuilder sb2) {
        return n.Z(this.f66130a, sb2, true);
    }

    @Override // ro.k
    public StringBuilder n(StringBuilder sb2) {
        n.Z(this.f66130a, sb2, false);
        sb2.append('<');
        this.f35576l.n(sb2);
        sb2.append(">;");
        return sb2;
    }

    @Override // ro.k
    public String toString() {
        return "[collection-like type; class " + this.f66130a.getName() + ", contains " + this.f35576l + "]";
    }

    @Override // ro.k
    public boolean y() {
        return super.y() || this.f35576l.y();
    }
}
