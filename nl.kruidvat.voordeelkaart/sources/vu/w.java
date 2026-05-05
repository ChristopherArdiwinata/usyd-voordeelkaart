package vu;

import androidx.annotation.NonNull;
import vu.f0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment.java */
/* JADX INFO: loaded from: classes4.dex */
final class w extends f0.e.d.AbstractC1223e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f0.e.d.AbstractC1223e.b f81944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f81945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f81946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f81947d;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment.java */
    static final class b extends f0.e.d.AbstractC1223e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private f0.e.d.AbstractC1223e.b f81948a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f81949b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f81950c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f81951d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte f81952e;

        b() {
        }

        @Override // vu.f0.e.d.AbstractC1223e.a
        public f0.e.d.AbstractC1223e a() {
            f0.e.d.AbstractC1223e.b bVar;
            String str;
            String str2;
            if (this.f81952e == 1 && (bVar = this.f81948a) != null && (str = this.f81949b) != null && (str2 = this.f81950c) != null) {
                return new w(bVar, str, str2, this.f81951d);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f81948a == null) {
                sb2.append(" rolloutVariant");
            }
            if (this.f81949b == null) {
                sb2.append(" parameterKey");
            }
            if (this.f81950c == null) {
                sb2.append(" parameterValue");
            }
            if ((1 & this.f81952e) == 0) {
                sb2.append(" templateVersion");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // vu.f0.e.d.AbstractC1223e.a
        public f0.e.d.AbstractC1223e.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterKey");
            }
            this.f81949b = str;
            return this;
        }

        @Override // vu.f0.e.d.AbstractC1223e.a
        public f0.e.d.AbstractC1223e.a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterValue");
            }
            this.f81950c = str;
            return this;
        }

        @Override // vu.f0.e.d.AbstractC1223e.a
        public f0.e.d.AbstractC1223e.a d(f0.e.d.AbstractC1223e.b bVar) {
            if (bVar == null) {
                throw new NullPointerException("Null rolloutVariant");
            }
            this.f81948a = bVar;
            return this;
        }

        @Override // vu.f0.e.d.AbstractC1223e.a
        public f0.e.d.AbstractC1223e.a e(long j11) {
            this.f81951d = j11;
            this.f81952e = (byte) (this.f81952e | 1);
            return this;
        }
    }

    @Override // vu.f0.e.d.AbstractC1223e
    @NonNull
    public String b() {
        return this.f81945b;
    }

    @Override // vu.f0.e.d.AbstractC1223e
    @NonNull
    public String c() {
        return this.f81946c;
    }

    @Override // vu.f0.e.d.AbstractC1223e
    @NonNull
    public f0.e.d.AbstractC1223e.b d() {
        return this.f81944a;
    }

    @Override // vu.f0.e.d.AbstractC1223e
    @NonNull
    public long e() {
        return this.f81947d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0.e.d.AbstractC1223e) {
            f0.e.d.AbstractC1223e abstractC1223e = (f0.e.d.AbstractC1223e) obj;
            if (this.f81944a.equals(abstractC1223e.d()) && this.f81945b.equals(abstractC1223e.b()) && this.f81946c.equals(abstractC1223e.c()) && this.f81947d == abstractC1223e.e()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((this.f81944a.hashCode() ^ 1000003) * 1000003) ^ this.f81945b.hashCode()) * 1000003) ^ this.f81946c.hashCode()) * 1000003;
        long j11 = this.f81947d;
        return iHashCode ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    public String toString() {
        return "RolloutAssignment{rolloutVariant=" + this.f81944a + ", parameterKey=" + this.f81945b + ", parameterValue=" + this.f81946c + ", templateVersion=" + this.f81947d + "}";
    }

    private w(f0.e.d.AbstractC1223e.b bVar, String str, String str2, long j11) {
        this.f81944a = bVar;
        this.f81945b = str;
        this.f81946c = str2;
        this.f81947d = j11;
    }
}
