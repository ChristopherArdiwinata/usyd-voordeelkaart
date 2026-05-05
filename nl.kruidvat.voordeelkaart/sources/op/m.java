package op;

import op.w;

/* JADX INFO: compiled from: AutoValue_NetworkConnectionInfo.java */
/* JADX INFO: loaded from: classes4.dex */
final class m extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w.c f58475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w.b f58476b;

    /* JADX INFO: compiled from: AutoValue_NetworkConnectionInfo.java */
    static final class b extends w.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private w.c f58477a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private w.b f58478b;

        b() {
        }

        @Override // op.w.a
        public w a() {
            return new m(this.f58477a, this.f58478b);
        }

        @Override // op.w.a
        public w.a b(w.b bVar) {
            this.f58478b = bVar;
            return this;
        }

        @Override // op.w.a
        public w.a c(w.c cVar) {
            this.f58477a = cVar;
            return this;
        }
    }

    @Override // op.w
    public w.b b() {
        return this.f58476b;
    }

    @Override // op.w
    public w.c c() {
        return this.f58475a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w) {
            w wVar = (w) obj;
            w.c cVar = this.f58475a;
            if (cVar != null ? cVar.equals(wVar.c()) : wVar.c() == null) {
                w.b bVar = this.f58476b;
                if (bVar != null ? bVar.equals(wVar.b()) : wVar.b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        w.c cVar = this.f58475a;
        int iHashCode = ((cVar == null ? 0 : cVar.hashCode()) ^ 1000003) * 1000003;
        w.b bVar = this.f58476b;
        return iHashCode ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f58475a + ", mobileSubtype=" + this.f58476b + "}";
    }

    private m(w.c cVar, w.b bVar) {
        this.f58475a = cVar;
        this.f58476b = bVar;
    }
}
