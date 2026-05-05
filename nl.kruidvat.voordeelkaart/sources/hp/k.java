package hp;

import java.util.Objects;

/* JADX INFO: compiled from: ReferenceType.java */
/* JADX INFO: loaded from: classes4.dex */
public class k extends m {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final ro.k f35581l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final ro.k f35582m;

    protected k(Class<?> cls, o oVar, ro.k kVar, ro.k[] kVarArr, ro.k kVar2, ro.k kVar3, Object obj, Object obj2, boolean z11) {
        super(cls, oVar, kVar, kVarArr, Objects.hashCode(kVar2), obj, obj2, z11);
        this.f35581l = kVar2;
        this.f35582m = kVar3 == null ? this : kVar3;
    }

    public static k h0(Class<?> cls, o oVar, ro.k kVar, ro.k[] kVarArr, ro.k kVar2) {
        return new k(cls, oVar, kVar, kVarArr, kVar2, null, null, null, false);
    }

    @Override // hp.m, ro.k
    public ro.k Q(Class<?> cls, o oVar, ro.k kVar, ro.k[] kVarArr) {
        return new k(cls, this.f35588h, kVar, kVarArr, this.f35581l, this.f35582m, this.f66132c, this.f66133d, this.f66134e);
    }

    @Override // hp.m, ro.k
    public ro.k S(ro.k kVar) {
        return this.f35581l == kVar ? this : new k(this.f66130a, this.f35588h, this.f35586f, this.f35587g, kVar, this.f35582m, this.f66132c, this.f66133d, this.f66134e);
    }

    @Override // hp.m, hp.n
    protected String b0() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f66130a.getName());
        if (this.f35581l != null && a0(1)) {
            sb2.append('<');
            sb2.append(this.f35581l.e());
            sb2.append('>');
        }
        return sb2.toString();
    }

    @Override // po.a
    public boolean d() {
        return true;
    }

    @Override // hp.m, ro.k
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        k kVar = (k) obj;
        if (kVar.f66130a != this.f66130a) {
            return false;
        }
        return this.f35581l.equals(kVar.f35581l);
    }

    @Override // hp.m, ro.k
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public k T(Object obj) {
        return obj == this.f35581l.t() ? this : new k(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f35581l.X(obj), this.f35582m, this.f66132c, this.f66133d, this.f66134e);
    }

    @Override // hp.m
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public k U(Object obj) {
        if (obj == this.f35581l.u()) {
            return this;
        }
        return new k(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f35581l.Y(obj), this.f35582m, this.f66132c, this.f66133d, this.f66134e);
    }

    @Override // ro.k
    public ro.k k() {
        return this.f35581l;
    }

    @Override // hp.m
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public k W() {
        return this.f66134e ? this : new k(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f35581l.W(), this.f35582m, this.f66132c, this.f66133d, true);
    }

    @Override // hp.m, ro.k
    public StringBuilder l(StringBuilder sb2) {
        return n.Z(this.f66130a, sb2, true);
    }

    @Override // hp.m
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public k X(Object obj) {
        return obj == this.f66133d ? this : new k(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f35581l, this.f35582m, this.f66132c, obj, this.f66134e);
    }

    @Override // hp.m
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public k Y(Object obj) {
        return obj == this.f66132c ? this : new k(this.f66130a, this.f35588h, this.f35586f, this.f35587g, this.f35581l, this.f35582m, obj, this.f66133d, this.f66134e);
    }

    @Override // hp.m, ro.k
    public StringBuilder n(StringBuilder sb2) {
        n.Z(this.f66130a, sb2, false);
        sb2.append('<');
        StringBuilder sbN = this.f35581l.n(sb2);
        sbN.append(">;");
        return sbN;
    }

    @Override // ro.k, po.a
    /* JADX INFO: renamed from: r */
    public ro.k c() {
        return this.f35581l;
    }

    @Override // hp.m, ro.k
    public String toString() {
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("[reference type, class ");
        sb2.append(b0());
        sb2.append('<');
        sb2.append(this.f35581l);
        sb2.append('>');
        sb2.append(']');
        return sb2.toString();
    }

    @Override // hp.m, ro.k
    public boolean v() {
        return true;
    }
}
