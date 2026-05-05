package hp;

/* JADX INFO: compiled from: MapLikeType.java */
/* JADX INFO: loaded from: classes4.dex */
public class h extends n {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final ro.k f35577l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final ro.k f35578m;

    protected h(Class<?> cls, o oVar, ro.k kVar, ro.k[] kVarArr, ro.k kVar2, ro.k kVar3, Object obj, Object obj2, boolean z11) {
        super(cls, oVar, kVar, kVarArr, (kVar2.hashCode() * 31) + kVar3.hashCode(), obj, obj2, z11);
        this.f35577l = kVar2;
        this.f35578m = kVar3;
    }

    @Override // ro.k
    public boolean E() {
        return true;
    }

    @Override // ro.k
    public boolean K() {
        return true;
    }

    @Override // ro.k
    public ro.k Q(Class<?> cls, o oVar, ro.k kVar, ro.k[] kVarArr) {
        return new h(cls, oVar, kVar, kVarArr, this.f35577l, this.f35578m, this.f66132c, this.f66133d, this.f66134e);
    }

    @Override // ro.k
    public ro.k S(ro.k kVar) {
        return this.f35578m == kVar ? this : new h(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f35577l, kVar, this.f66132c, this.f66133d, this.f66134e);
    }

    @Override // ro.k
    public ro.k V(ro.k kVar) {
        ro.k kVarV;
        ro.k kVarV2;
        ro.k kVarV3 = super.V(kVar);
        ro.k kVarP = kVar.p();
        if ((kVarV3 instanceof h) && kVarP != null && (kVarV2 = this.f35577l.V(kVarP)) != this.f35577l) {
            kVarV3 = ((h) kVarV3).e0(kVarV2);
        }
        ro.k kVarK = kVar.k();
        return (kVarK == null || (kVarV = this.f35578m.V(kVarK)) == this.f35578m) ? kVarV3 : kVarV3.S(kVarV);
    }

    @Override // hp.n
    protected String b0() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f66130a.getName());
        if (this.f35577l != null && a0(2)) {
            sb2.append('<');
            sb2.append(this.f35577l.e());
            sb2.append(',');
            sb2.append(this.f35578m.e());
            sb2.append('>');
        }
        return sb2.toString();
    }

    @Override // ro.k
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public h T(Object obj) {
        return new h(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f35577l, this.f35578m.X(obj), this.f66132c, this.f66133d, this.f66134e);
    }

    @Override // ro.k
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public h U(Object obj) {
        return new h(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f35577l, this.f35578m.Y(obj), this.f66132c, this.f66133d, this.f66134e);
    }

    public h e0(ro.k kVar) {
        return kVar == this.f35577l ? this : new h(this.f66130a, this.f35588h, this.f35586f, this.f35587g, kVar, this.f35578m, this.f66132c, this.f66133d, this.f66134e);
    }

    @Override // ro.k
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        h hVar = (h) obj;
        return this.f66130a == hVar.f66130a && this.f35577l.equals(hVar.f35577l) && this.f35578m.equals(hVar.f35578m);
    }

    public h f0(Object obj) {
        return new h(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f35577l.Y(obj), this.f35578m, this.f66132c, this.f66133d, this.f66134e);
    }

    @Override // ro.k
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public h W() {
        return this.f66134e ? this : new h(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f35577l, this.f35578m.W(), this.f66132c, this.f66133d, true);
    }

    @Override // ro.k
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public h X(Object obj) {
        return new h(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f35577l, this.f35578m, this.f66132c, obj, this.f66134e);
    }

    @Override // ro.k
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public h Y(Object obj) {
        return new h(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f35577l, this.f35578m, obj, this.f66133d, this.f66134e);
    }

    @Override // ro.k
    public ro.k k() {
        return this.f35578m;
    }

    @Override // ro.k
    public StringBuilder l(StringBuilder sb2) {
        return n.Z(this.f66130a, sb2, true);
    }

    @Override // ro.k
    public StringBuilder n(StringBuilder sb2) {
        n.Z(this.f66130a, sb2, false);
        sb2.append('<');
        this.f35577l.n(sb2);
        this.f35578m.n(sb2);
        sb2.append(">;");
        return sb2;
    }

    @Override // ro.k
    public ro.k p() {
        return this.f35577l;
    }

    @Override // ro.k
    public String toString() {
        return String.format("[map-like type; class %s, %s -> %s]", this.f66130a.getName(), this.f35577l, this.f35578m);
    }

    @Override // ro.k
    public boolean y() {
        return super.y() || this.f35578m.y() || this.f35577l.y();
    }
}
