package com.google.firebase.installations;

import androidx.annotation.NonNull;
import com.google.firebase.installations.f;

/* JADX INFO: compiled from: AutoValue_InstallationTokenResult.java */
/* JADX INFO: loaded from: classes4.dex */
final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f19607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f19608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f19609c;

    /* JADX INFO: compiled from: AutoValue_InstallationTokenResult.java */
    static final class b extends f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f19610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f19611b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f19612c;

        b() {
        }

        @Override // com.google.firebase.installations.f.a
        public f a() {
            String str = "";
            if (this.f19610a == null) {
                str = " token";
            }
            if (this.f19611b == null) {
                str = str + " tokenExpirationTimestamp";
            }
            if (this.f19612c == null) {
                str = str + " tokenCreationTimestamp";
            }
            if (str.isEmpty()) {
                return new a(this.f19610a, this.f19611b.longValue(), this.f19612c.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.installations.f.a
        public f.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null token");
            }
            this.f19610a = str;
            return this;
        }

        @Override // com.google.firebase.installations.f.a
        public f.a c(long j11) {
            this.f19612c = Long.valueOf(j11);
            return this;
        }

        @Override // com.google.firebase.installations.f.a
        public f.a d(long j11) {
            this.f19611b = Long.valueOf(j11);
            return this;
        }
    }

    @Override // com.google.firebase.installations.f
    @NonNull
    public String b() {
        return this.f19607a;
    }

    @Override // com.google.firebase.installations.f
    @NonNull
    public long c() {
        return this.f19609c;
    }

    @Override // com.google.firebase.installations.f
    @NonNull
    public long d() {
        return this.f19608b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f19607a.equals(fVar.b()) && this.f19608b == fVar.d() && this.f19609c == fVar.c()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f19607a.hashCode() ^ 1000003) * 1000003;
        long j11 = this.f19608b;
        long j12 = this.f19609c;
        return ((iHashCode ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ ((int) (j12 ^ (j12 >>> 32)));
    }

    public String toString() {
        return "InstallationTokenResult{token=" + this.f19607a + ", tokenExpirationTimestamp=" + this.f19608b + ", tokenCreationTimestamp=" + this.f19609c + "}";
    }

    private a(String str, long j11, long j12) {
        this.f19607a = str;
        this.f19608b = j11;
        this.f19609c = j12;
    }
}
