package nv;

/* JADX INFO: compiled from: OrderBy.java */
/* JADX INFO: loaded from: classes4.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f55366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final pv.q f55367b;

    /* JADX INFO: compiled from: OrderBy.java */
    public enum a {
        ASCENDING(1),
        DESCENDING(-1);

        private final int comparisonModifier;

        a(int i11) {
            this.comparisonModifier = i11;
        }

        int b() {
            return this.comparisonModifier;
        }
    }

    private y(a aVar, pv.q qVar) {
        this.f55366a = aVar;
        this.f55367b = qVar;
    }

    public static y d(a aVar, pv.q qVar) {
        return new y(aVar, qVar);
    }

    int a(pv.h hVar, pv.h hVar2) {
        int iB;
        int iJ;
        if (this.f55367b.equals(pv.q.f61964b)) {
            iB = this.f55366a.b();
            iJ = hVar.getKey().compareTo(hVar2.getKey());
        } else {
            cx.x xVarD = hVar.d(this.f55367b);
            cx.x xVarD2 = hVar2.d(this.f55367b);
            vv.b.c((xVarD == null || xVarD2 == null) ? false : true, "Trying to compare documents on fields that don't exist.", new Object[0]);
            iB = this.f55366a.b();
            iJ = pv.w.j(xVarD, xVarD2);
        }
        return iB * iJ;
    }

    public a b() {
        return this.f55366a;
    }

    public pv.q c() {
        return this.f55367b;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof y)) {
            y yVar = (y) obj;
            if (this.f55366a == yVar.f55366a && this.f55367b.equals(yVar.f55367b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((899 + this.f55366a.hashCode()) * 31) + this.f55367b.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f55366a == a.ASCENDING ? "" : "-");
        sb2.append(this.f55367b.c());
        return sb2.toString();
    }
}
