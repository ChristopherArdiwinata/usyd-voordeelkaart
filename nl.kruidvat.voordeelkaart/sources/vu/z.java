package vu;

import androidx.annotation.NonNull;
import vu.f0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_OperatingSystem.java */
/* JADX INFO: loaded from: classes4.dex */
final class z extends f0.e.AbstractC1224e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f81959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f81960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f81961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f81962d;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_OperatingSystem.java */
    static final class b extends f0.e.AbstractC1224e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f81963a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f81964b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f81965c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f81966d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte f81967e;

        b() {
        }

        @Override // vu.f0.e.AbstractC1224e.a
        public f0.e.AbstractC1224e a() {
            String str;
            String str2;
            if (this.f81967e == 3 && (str = this.f81964b) != null && (str2 = this.f81965c) != null) {
                return new z(this.f81963a, str, str2, this.f81966d);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f81967e & 1) == 0) {
                sb2.append(" platform");
            }
            if (this.f81964b == null) {
                sb2.append(" version");
            }
            if (this.f81965c == null) {
                sb2.append(" buildVersion");
            }
            if ((this.f81967e & 2) == 0) {
                sb2.append(" jailbroken");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // vu.f0.e.AbstractC1224e.a
        public f0.e.AbstractC1224e.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildVersion");
            }
            this.f81965c = str;
            return this;
        }

        @Override // vu.f0.e.AbstractC1224e.a
        public f0.e.AbstractC1224e.a c(boolean z11) {
            this.f81966d = z11;
            this.f81967e = (byte) (this.f81967e | 2);
            return this;
        }

        @Override // vu.f0.e.AbstractC1224e.a
        public f0.e.AbstractC1224e.a d(int i11) {
            this.f81963a = i11;
            this.f81967e = (byte) (this.f81967e | 1);
            return this;
        }

        @Override // vu.f0.e.AbstractC1224e.a
        public f0.e.AbstractC1224e.a e(String str) {
            if (str == null) {
                throw new NullPointerException("Null version");
            }
            this.f81964b = str;
            return this;
        }
    }

    @Override // vu.f0.e.AbstractC1224e
    @NonNull
    public String b() {
        return this.f81961c;
    }

    @Override // vu.f0.e.AbstractC1224e
    public int c() {
        return this.f81959a;
    }

    @Override // vu.f0.e.AbstractC1224e
    @NonNull
    public String d() {
        return this.f81960b;
    }

    @Override // vu.f0.e.AbstractC1224e
    public boolean e() {
        return this.f81962d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0.e.AbstractC1224e) {
            f0.e.AbstractC1224e abstractC1224e = (f0.e.AbstractC1224e) obj;
            if (this.f81959a == abstractC1224e.c() && this.f81960b.equals(abstractC1224e.d()) && this.f81961c.equals(abstractC1224e.b()) && this.f81962d == abstractC1224e.e()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f81959a ^ 1000003) * 1000003) ^ this.f81960b.hashCode()) * 1000003) ^ this.f81961c.hashCode()) * 1000003) ^ (this.f81962d ? 1231 : 1237);
    }

    public String toString() {
        return "OperatingSystem{platform=" + this.f81959a + ", version=" + this.f81960b + ", buildVersion=" + this.f81961c + ", jailbroken=" + this.f81962d + "}";
    }

    private z(int i11, String str, String str2, boolean z11) {
        this.f81959a = i11;
        this.f81960b = str;
        this.f81961c = str2;
        this.f81962d = z11;
    }
}
