package op;

import op.r;

/* JADX INFO: compiled from: AutoValue_ExternalPRequestContext.java */
/* JADX INFO: loaded from: classes4.dex */
final class h extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f58438a;

    /* JADX INFO: compiled from: AutoValue_ExternalPRequestContext.java */
    static final class b extends r.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f58439a;

        b() {
        }

        @Override // op.r.a
        public r a() {
            return new h(this.f58439a);
        }

        @Override // op.r.a
        public r.a b(Integer num) {
            this.f58439a = num;
            return this;
        }
    }

    @Override // op.r
    public Integer b() {
        return this.f58438a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        Integer num = this.f58438a;
        Integer numB = ((r) obj).b();
        return num == null ? numB == null : num.equals(numB);
    }

    public int hashCode() {
        Integer num = this.f58438a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.f58438a + "}";
    }

    private h(Integer num) {
        this.f58438a = num;
    }
}
