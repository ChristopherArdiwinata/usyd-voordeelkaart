package op;

import op.o;

/* JADX INFO: compiled from: AutoValue_ClientInfo.java */
/* JADX INFO: loaded from: classes4.dex */
final class e extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o.b f58426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final op.a f58427b;

    /* JADX INFO: compiled from: AutoValue_ClientInfo.java */
    static final class b extends o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private o.b f58428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private op.a f58429b;

        b() {
        }

        @Override // op.o.a
        public o a() {
            return new e(this.f58428a, this.f58429b);
        }

        @Override // op.o.a
        public o.a b(op.a aVar) {
            this.f58429b = aVar;
            return this;
        }

        @Override // op.o.a
        public o.a c(o.b bVar) {
            this.f58428a = bVar;
            return this;
        }
    }

    @Override // op.o
    public op.a b() {
        return this.f58427b;
    }

    @Override // op.o
    public o.b c() {
        return this.f58426a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            o.b bVar = this.f58426a;
            if (bVar != null ? bVar.equals(oVar.c()) : oVar.c() == null) {
                op.a aVar = this.f58427b;
                if (aVar != null ? aVar.equals(oVar.b()) : oVar.b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        o.b bVar = this.f58426a;
        int iHashCode = ((bVar == null ? 0 : bVar.hashCode()) ^ 1000003) * 1000003;
        op.a aVar = this.f58427b;
        return iHashCode ^ (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.f58426a + ", androidClientInfo=" + this.f58427b + "}";
    }

    private e(o.b bVar, op.a aVar) {
        this.f58426a = bVar;
        this.f58427b = aVar;
    }
}
