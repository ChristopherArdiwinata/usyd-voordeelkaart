package vu;

import androidx.annotation.NonNull;
import vu.f0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment_RolloutVariant.java */
/* JADX INFO: loaded from: classes4.dex */
final class x extends f0.e.d.AbstractC1223e.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f81953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f81954b;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment_RolloutVariant.java */
    static final class b extends f0.e.d.AbstractC1223e.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f81955a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f81956b;

        b() {
        }

        @Override // vu.f0.e.d.AbstractC1223e.b.a
        public f0.e.d.AbstractC1223e.b a() {
            String str;
            String str2 = this.f81955a;
            if (str2 != null && (str = this.f81956b) != null) {
                return new x(str2, str);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f81955a == null) {
                sb2.append(" rolloutId");
            }
            if (this.f81956b == null) {
                sb2.append(" variantId");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // vu.f0.e.d.AbstractC1223e.b.a
        public f0.e.d.AbstractC1223e.b.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null rolloutId");
            }
            this.f81955a = str;
            return this;
        }

        @Override // vu.f0.e.d.AbstractC1223e.b.a
        public f0.e.d.AbstractC1223e.b.a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null variantId");
            }
            this.f81956b = str;
            return this;
        }
    }

    @Override // vu.f0.e.d.AbstractC1223e.b
    @NonNull
    public String b() {
        return this.f81953a;
    }

    @Override // vu.f0.e.d.AbstractC1223e.b
    @NonNull
    public String c() {
        return this.f81954b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0.e.d.AbstractC1223e.b) {
            f0.e.d.AbstractC1223e.b bVar = (f0.e.d.AbstractC1223e.b) obj;
            if (this.f81953a.equals(bVar.b()) && this.f81954b.equals(bVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f81953a.hashCode() ^ 1000003) * 1000003) ^ this.f81954b.hashCode();
    }

    public String toString() {
        return "RolloutVariant{rolloutId=" + this.f81953a + ", variantId=" + this.f81954b + "}";
    }

    private x(String str, String str2) {
        this.f81953a = str;
        this.f81954b = str2;
    }
}
