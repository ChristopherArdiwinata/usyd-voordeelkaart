package vu;

import androidx.annotation.NonNull;
import vu.f0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Application.java */
/* JADX INFO: loaded from: classes4.dex */
final class i extends f0.e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f81803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f81804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f81805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f0.e.a.b f81806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f81807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f81808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f81809g;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Application.java */
    static final class b extends f0.e.a.AbstractC1209a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f81810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f81811b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f81812c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private f0.e.a.b f81813d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f81814e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f81815f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f81816g;

        b() {
        }

        @Override // vu.f0.e.a.AbstractC1209a
        public f0.e.a a() {
            String str;
            String str2 = this.f81810a;
            if (str2 != null && (str = this.f81811b) != null) {
                return new i(str2, str, this.f81812c, this.f81813d, this.f81814e, this.f81815f, this.f81816g);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f81810a == null) {
                sb2.append(" identifier");
            }
            if (this.f81811b == null) {
                sb2.append(" version");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // vu.f0.e.a.AbstractC1209a
        public f0.e.a.AbstractC1209a b(String str) {
            this.f81815f = str;
            return this;
        }

        @Override // vu.f0.e.a.AbstractC1209a
        public f0.e.a.AbstractC1209a c(String str) {
            this.f81816g = str;
            return this;
        }

        @Override // vu.f0.e.a.AbstractC1209a
        public f0.e.a.AbstractC1209a d(String str) {
            this.f81812c = str;
            return this;
        }

        @Override // vu.f0.e.a.AbstractC1209a
        public f0.e.a.AbstractC1209a e(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.f81810a = str;
            return this;
        }

        @Override // vu.f0.e.a.AbstractC1209a
        public f0.e.a.AbstractC1209a f(String str) {
            this.f81814e = str;
            return this;
        }

        @Override // vu.f0.e.a.AbstractC1209a
        public f0.e.a.AbstractC1209a g(String str) {
            if (str == null) {
                throw new NullPointerException("Null version");
            }
            this.f81811b = str;
            return this;
        }
    }

    @Override // vu.f0.e.a
    public String b() {
        return this.f81808f;
    }

    @Override // vu.f0.e.a
    public String c() {
        return this.f81809g;
    }

    @Override // vu.f0.e.a
    public String d() {
        return this.f81805c;
    }

    @Override // vu.f0.e.a
    @NonNull
    public String e() {
        return this.f81803a;
    }

    public boolean equals(Object obj) {
        String str;
        f0.e.a.b bVar;
        String str2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0.e.a) {
            f0.e.a aVar = (f0.e.a) obj;
            if (this.f81803a.equals(aVar.e()) && this.f81804b.equals(aVar.h()) && ((str = this.f81805c) != null ? str.equals(aVar.d()) : aVar.d() == null) && ((bVar = this.f81806d) != null ? bVar.equals(aVar.g()) : aVar.g() == null) && ((str2 = this.f81807e) != null ? str2.equals(aVar.f()) : aVar.f() == null) && ((str3 = this.f81808f) != null ? str3.equals(aVar.b()) : aVar.b() == null) && ((str4 = this.f81809g) != null ? str4.equals(aVar.c()) : aVar.c() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // vu.f0.e.a
    public String f() {
        return this.f81807e;
    }

    @Override // vu.f0.e.a
    public f0.e.a.b g() {
        return this.f81806d;
    }

    @Override // vu.f0.e.a
    @NonNull
    public String h() {
        return this.f81804b;
    }

    public int hashCode() {
        int iHashCode = (((this.f81803a.hashCode() ^ 1000003) * 1000003) ^ this.f81804b.hashCode()) * 1000003;
        String str = this.f81805c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        f0.e.a.b bVar = this.f81806d;
        int iHashCode3 = (iHashCode2 ^ (bVar == null ? 0 : bVar.hashCode())) * 1000003;
        String str2 = this.f81807e;
        int iHashCode4 = (iHashCode3 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f81808f;
        int iHashCode5 = (iHashCode4 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f81809g;
        return iHashCode5 ^ (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "Application{identifier=" + this.f81803a + ", version=" + this.f81804b + ", displayVersion=" + this.f81805c + ", organization=" + this.f81806d + ", installationUuid=" + this.f81807e + ", developmentPlatform=" + this.f81808f + ", developmentPlatformVersion=" + this.f81809g + "}";
    }

    private i(String str, String str2, String str3, f0.e.a.b bVar, String str4, String str5, String str6) {
        this.f81803a = str;
        this.f81804b = str2;
        this.f81805c = str3;
        this.f81806d = bVar;
        this.f81807e = str4;
        this.f81808f = str5;
        this.f81809g = str6;
    }
}
