package vu;

import androidx.annotation.NonNull;
import vu.f0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal.java */
/* JADX INFO: loaded from: classes4.dex */
final class q extends f0.e.d.a.b.AbstractC1215d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f81895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f81896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f81897c;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal.java */
    static final class b extends f0.e.d.a.b.AbstractC1215d.AbstractC1216a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f81898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f81899b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f81900c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte f81901d;

        b() {
        }

        @Override // vu.f0.e.d.a.b.AbstractC1215d.AbstractC1216a
        public f0.e.d.a.b.AbstractC1215d a() {
            String str;
            String str2;
            if (this.f81901d == 1 && (str = this.f81898a) != null && (str2 = this.f81899b) != null) {
                return new q(str, str2, this.f81900c);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f81898a == null) {
                sb2.append(" name");
            }
            if (this.f81899b == null) {
                sb2.append(" code");
            }
            if ((1 & this.f81901d) == 0) {
                sb2.append(" address");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // vu.f0.e.d.a.b.AbstractC1215d.AbstractC1216a
        public f0.e.d.a.b.AbstractC1215d.AbstractC1216a b(long j11) {
            this.f81900c = j11;
            this.f81901d = (byte) (this.f81901d | 1);
            return this;
        }

        @Override // vu.f0.e.d.a.b.AbstractC1215d.AbstractC1216a
        public f0.e.d.a.b.AbstractC1215d.AbstractC1216a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null code");
            }
            this.f81899b = str;
            return this;
        }

        @Override // vu.f0.e.d.a.b.AbstractC1215d.AbstractC1216a
        public f0.e.d.a.b.AbstractC1215d.AbstractC1216a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.f81898a = str;
            return this;
        }
    }

    @Override // vu.f0.e.d.a.b.AbstractC1215d
    @NonNull
    public long b() {
        return this.f81897c;
    }

    @Override // vu.f0.e.d.a.b.AbstractC1215d
    @NonNull
    public String c() {
        return this.f81896b;
    }

    @Override // vu.f0.e.d.a.b.AbstractC1215d
    @NonNull
    public String d() {
        return this.f81895a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0.e.d.a.b.AbstractC1215d) {
            f0.e.d.a.b.AbstractC1215d abstractC1215d = (f0.e.d.a.b.AbstractC1215d) obj;
            if (this.f81895a.equals(abstractC1215d.d()) && this.f81896b.equals(abstractC1215d.c()) && this.f81897c == abstractC1215d.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f81895a.hashCode() ^ 1000003) * 1000003) ^ this.f81896b.hashCode()) * 1000003;
        long j11 = this.f81897c;
        return iHashCode ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    public String toString() {
        return "Signal{name=" + this.f81895a + ", code=" + this.f81896b + ", address=" + this.f81897c + "}";
    }

    private q(String str, String str2, long j11) {
        this.f81895a = str;
        this.f81896b = str2;
        this.f81897c = j11;
    }
}
