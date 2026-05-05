package hp;

/* JADX INFO: compiled from: MapType.java */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends h {
    private i(Class<?> cls, o oVar, ro.k kVar, ro.k[] kVarArr, ro.k kVar2, ro.k kVar3, Object obj, Object obj2, boolean z11) {
        super(cls, oVar, kVar, kVarArr, kVar2, kVar3, obj, obj2, z11);
    }

    public static i j0(Class<?> cls, o oVar, ro.k kVar, ro.k[] kVarArr, ro.k kVar2, ro.k kVar3) {
        return new i(cls, oVar, kVar, kVarArr, kVar2, kVar3, null, null, false);
    }

    @Override // hp.h, ro.k
    public ro.k Q(Class<?> cls, o oVar, ro.k kVar, ro.k[] kVarArr) {
        return new i(cls, oVar, kVar, kVarArr, this.f35577l, this.f35578m, this.f66132c, this.f66133d, this.f66134e);
    }

    @Override // hp.h, ro.k
    public ro.k S(ro.k kVar) {
        return this.f35578m == kVar ? this : new i(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f35577l, kVar, this.f66132c, this.f66133d, this.f66134e);
    }

    @Override // hp.h
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public i T(Object obj) {
        return new i(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f35577l, this.f35578m.X(obj), this.f66132c, this.f66133d, this.f66134e);
    }

    @Override // hp.h
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public i U(Object obj) {
        return new i(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f35577l, this.f35578m.Y(obj), this.f66132c, this.f66133d, this.f66134e);
    }

    @Override // hp.h
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public i e0(ro.k kVar) {
        return kVar == this.f35577l ? this : new i(this.f66130a, this.f35588h, this.f35586f, this.f35587g, kVar, this.f35578m, this.f66132c, this.f66133d, this.f66134e);
    }

    @Override // hp.h
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public i f0(Object obj) {
        return new i(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f35577l.Y(obj), this.f35578m, this.f66132c, this.f66133d, this.f66134e);
    }

    @Override // hp.h
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public i W() {
        return this.f66134e ? this : new i(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f35577l.W(), this.f35578m.W(), this.f66132c, this.f66133d, true);
    }

    @Override // hp.h
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public i X(Object obj) {
        return new i(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f35577l, this.f35578m, this.f66132c, obj, this.f66134e);
    }

    @Override // hp.h
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public i Y(Object obj) {
        return new i(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f35577l, this.f35578m, obj, this.f66133d, this.f66134e);
    }

    @Override // hp.h, ro.k
    public String toString() {
        return "[map type; class " + this.f66130a.getName() + ", " + this.f35577l + " -> " + this.f35578m + "]";
    }
}
