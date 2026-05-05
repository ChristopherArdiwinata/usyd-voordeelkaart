package hp;

/* JADX INFO: compiled from: ResolvedRecursiveType.java */
/* JADX INFO: loaded from: classes4.dex */
public class l extends f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected ro.k f35583l;

    public l(Class<?> cls, o oVar) {
        super(cls, oVar, null, null, 0, null, null, false);
    }

    @Override // ro.k
    public boolean E() {
        return false;
    }

    @Override // ro.k
    public ro.k Q(Class<?> cls, o oVar, ro.k kVar, ro.k[] kVarArr) {
        return null;
    }

    public ro.k c0() {
        return this.f35583l;
    }

    public void d0(ro.k kVar) {
        if (this.f35583l == null) {
            this.f35583l = kVar;
            return;
        }
        throw new IllegalStateException("Trying to re-set self reference; old value = " + this.f35583l + ", new = " + kVar);
    }

    @Override // hp.n, ro.k
    public o j() {
        ro.k kVar = this.f35583l;
        return kVar != null ? kVar.j() : super.j();
    }

    @Override // ro.k
    public StringBuilder l(StringBuilder sb2) {
        ro.k kVar = this.f35583l;
        return kVar != null ? kVar.l(sb2) : sb2;
    }

    @Override // ro.k
    public StringBuilder n(StringBuilder sb2) {
        ro.k kVar = this.f35583l;
        if (kVar != null) {
            return kVar.l(sb2);
        }
        sb2.append("?");
        return sb2;
    }

    @Override // hp.n, ro.k
    public ro.k s() {
        ro.k kVar = this.f35583l;
        return kVar != null ? kVar.s() : super.s();
    }

    @Override // ro.k
    public String toString() {
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("[recursive type; ");
        ro.k kVar = this.f35583l;
        if (kVar == null) {
            sb2.append("UNRESOLVED");
        } else {
            sb2.append(kVar.q().getName());
        }
        return sb2.toString();
    }

    @Override // ro.k
    public ro.k W() {
        return this;
    }

    @Override // ro.k
    public ro.k S(ro.k kVar) {
        return this;
    }

    @Override // ro.k
    public ro.k T(Object obj) {
        return this;
    }

    @Override // ro.k
    public ro.k U(Object obj) {
        return this;
    }

    @Override // ro.k
    public ro.k X(Object obj) {
        return this;
    }

    @Override // ro.k
    public ro.k Y(Object obj) {
        return this;
    }
}
