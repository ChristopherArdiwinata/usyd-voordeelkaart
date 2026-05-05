package op;

import op.s;

/* JADX INFO: compiled from: AutoValue_ExternalPrivacyContext.java */
/* JADX INFO: loaded from: classes4.dex */
final class i extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f58440a;

    /* JADX INFO: compiled from: AutoValue_ExternalPrivacyContext.java */
    static final class b extends s.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private r f58441a;

        b() {
        }

        @Override // op.s.a
        public s a() {
            return new i(this.f58441a);
        }

        @Override // op.s.a
        public s.a b(r rVar) {
            this.f58441a = rVar;
            return this;
        }
    }

    @Override // op.s
    public r b() {
        return this.f58440a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        r rVar = this.f58440a;
        r rVarB = ((s) obj).b();
        return rVar == null ? rVarB == null : rVar.equals(rVarB);
    }

    public int hashCode() {
        r rVar = this.f58440a;
        return (rVar == null ? 0 : rVar.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ExternalPrivacyContext{prequest=" + this.f58440a + "}";
    }

    private i(r rVar) {
        this.f58440a = rVar;
    }
}
