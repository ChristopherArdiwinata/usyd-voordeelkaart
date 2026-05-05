package vu;

import androidx.annotation.NonNull;
import vu.f0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_ApplicationExitInfo_BuildIdMappingForArch.java */
/* JADX INFO: loaded from: classes4.dex */
final class d extends f0.a.AbstractC1207a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f81747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f81748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f81749c;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_ApplicationExitInfo_BuildIdMappingForArch.java */
    static final class b extends f0.a.AbstractC1207a.AbstractC1208a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f81750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f81751b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f81752c;

        b() {
        }

        @Override // vu.f0.a.AbstractC1207a.AbstractC1208a
        public f0.a.AbstractC1207a a() {
            String str;
            String str2;
            String str3 = this.f81750a;
            if (str3 != null && (str = this.f81751b) != null && (str2 = this.f81752c) != null) {
                return new d(str3, str, str2);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f81750a == null) {
                sb2.append(" arch");
            }
            if (this.f81751b == null) {
                sb2.append(" libraryName");
            }
            if (this.f81752c == null) {
                sb2.append(" buildId");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // vu.f0.a.AbstractC1207a.AbstractC1208a
        public f0.a.AbstractC1207a.AbstractC1208a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null arch");
            }
            this.f81750a = str;
            return this;
        }

        @Override // vu.f0.a.AbstractC1207a.AbstractC1208a
        public f0.a.AbstractC1207a.AbstractC1208a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildId");
            }
            this.f81752c = str;
            return this;
        }

        @Override // vu.f0.a.AbstractC1207a.AbstractC1208a
        public f0.a.AbstractC1207a.AbstractC1208a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null libraryName");
            }
            this.f81751b = str;
            return this;
        }
    }

    @Override // vu.f0.a.AbstractC1207a
    @NonNull
    public String b() {
        return this.f81747a;
    }

    @Override // vu.f0.a.AbstractC1207a
    @NonNull
    public String c() {
        return this.f81749c;
    }

    @Override // vu.f0.a.AbstractC1207a
    @NonNull
    public String d() {
        return this.f81748b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0.a.AbstractC1207a) {
            f0.a.AbstractC1207a abstractC1207a = (f0.a.AbstractC1207a) obj;
            if (this.f81747a.equals(abstractC1207a.b()) && this.f81748b.equals(abstractC1207a.d()) && this.f81749c.equals(abstractC1207a.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f81747a.hashCode() ^ 1000003) * 1000003) ^ this.f81748b.hashCode()) * 1000003) ^ this.f81749c.hashCode();
    }

    public String toString() {
        return "BuildIdMappingForArch{arch=" + this.f81747a + ", libraryName=" + this.f81748b + ", buildId=" + this.f81749c + "}";
    }

    private d(String str, String str2, String str3) {
        this.f81747a = str;
        this.f81748b = str2;
        this.f81749c = str3;
    }
}
