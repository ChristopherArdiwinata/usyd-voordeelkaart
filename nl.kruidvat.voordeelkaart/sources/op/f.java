package op;

import op.p;

/* JADX INFO: compiled from: AutoValue_ComplianceData.java */
/* JADX INFO: loaded from: classes4.dex */
final class f extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f58430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p.b f58431b;

    /* JADX INFO: compiled from: AutoValue_ComplianceData.java */
    static final class b extends p.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private s f58432a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p.b f58433b;

        b() {
        }

        @Override // op.p.a
        public p a() {
            return new f(this.f58432a, this.f58433b);
        }

        @Override // op.p.a
        public p.a b(s sVar) {
            this.f58432a = sVar;
            return this;
        }

        @Override // op.p.a
        public p.a c(p.b bVar) {
            this.f58433b = bVar;
            return this;
        }
    }

    @Override // op.p
    public s b() {
        return this.f58430a;
    }

    @Override // op.p
    public p.b c() {
        return this.f58431b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            s sVar = this.f58430a;
            if (sVar != null ? sVar.equals(pVar.b()) : pVar.b() == null) {
                p.b bVar = this.f58431b;
                if (bVar != null ? bVar.equals(pVar.c()) : pVar.c() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        s sVar = this.f58430a;
        int iHashCode = ((sVar == null ? 0 : sVar.hashCode()) ^ 1000003) * 1000003;
        p.b bVar = this.f58431b;
        return iHashCode ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "ComplianceData{privacyContext=" + this.f58430a + ", productIdOrigin=" + this.f58431b + "}";
    }

    private f(s sVar, p.b bVar) {
        this.f58430a = sVar;
        this.f58431b = bVar;
    }
}
