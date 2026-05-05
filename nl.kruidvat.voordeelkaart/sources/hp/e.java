package hp;

/* JADX INFO: compiled from: CollectionType.java */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends d {
    private e(Class<?> cls, o oVar, ro.k kVar, ro.k[] kVarArr, ro.k kVar2, Object obj, Object obj2, boolean z11) {
        super(cls, oVar, kVar, kVarArr, kVar2, obj, obj2, z11);
    }

    public static e h0(Class<?> cls, o oVar, ro.k kVar, ro.k[] kVarArr, ro.k kVar2) {
        return new e(cls, oVar, kVar, kVarArr, kVar2, null, null, false);
    }

    @Override // hp.d, ro.k
    public ro.k Q(Class<?> cls, o oVar, ro.k kVar, ro.k[] kVarArr) {
        return new e(cls, oVar, kVar, kVarArr, this.f35576l, this.f66132c, this.f66133d, this.f66134e);
    }

    @Override // hp.d, ro.k
    public ro.k S(ro.k kVar) {
        return this.f35576l == kVar ? this : new e(this.f66130a, this.f35588h, this.f35586f, this.f35587g, kVar, this.f66132c, this.f66133d, this.f66134e);
    }

    @Override // hp.d
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public e T(Object obj) {
        return new e(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f35576l.X(obj), this.f66132c, this.f66133d, this.f66134e);
    }

    @Override // hp.d
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public e U(Object obj) {
        return new e(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f35576l.Y(obj), this.f66132c, this.f66133d, this.f66134e);
    }

    @Override // hp.d
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public e W() {
        return this.f66134e ? this : new e(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f35576l.W(), this.f66132c, this.f66133d, true);
    }

    @Override // hp.d
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public e X(Object obj) {
        return new e(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f35576l, this.f66132c, obj, this.f66134e);
    }

    @Override // hp.d
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public e Y(Object obj) {
        return new e(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f35576l, obj, this.f66133d, this.f66134e);
    }

    @Override // hp.d, ro.k
    public String toString() {
        return "[collection type; class " + this.f66130a.getName() + ", contains " + this.f35576l + "]";
    }
}
