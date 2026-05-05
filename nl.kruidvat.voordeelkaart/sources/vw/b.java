package vw;

import androidx.annotation.NonNull;
import vw.d;

/* JADX INFO: compiled from: AutoValue_RolloutAssignment.java */
/* JADX INFO: loaded from: classes4.dex */
final class b extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f82046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f82047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f82048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f82049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f82050f;

    /* JADX INFO: renamed from: vw.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoValue_RolloutAssignment.java */
    static final class C1227b extends d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f82051a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f82052b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f82053c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f82054d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f82055e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte f82056f;

        C1227b() {
        }

        @Override // vw.d.a
        public d a() {
            if (this.f82056f == 1 && this.f82051a != null && this.f82052b != null && this.f82053c != null && this.f82054d != null) {
                return new b(this.f82051a, this.f82052b, this.f82053c, this.f82054d, this.f82055e);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f82051a == null) {
                sb2.append(" rolloutId");
            }
            if (this.f82052b == null) {
                sb2.append(" variantId");
            }
            if (this.f82053c == null) {
                sb2.append(" parameterKey");
            }
            if (this.f82054d == null) {
                sb2.append(" parameterValue");
            }
            if ((1 & this.f82056f) == 0) {
                sb2.append(" templateVersion");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // vw.d.a
        public d.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterKey");
            }
            this.f82053c = str;
            return this;
        }

        @Override // vw.d.a
        public d.a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterValue");
            }
            this.f82054d = str;
            return this;
        }

        @Override // vw.d.a
        public d.a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null rolloutId");
            }
            this.f82051a = str;
            return this;
        }

        @Override // vw.d.a
        public d.a e(long j11) {
            this.f82055e = j11;
            this.f82056f = (byte) (this.f82056f | 1);
            return this;
        }

        @Override // vw.d.a
        public d.a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null variantId");
            }
            this.f82052b = str;
            return this;
        }
    }

    @Override // vw.d
    @NonNull
    public String b() {
        return this.f82048d;
    }

    @Override // vw.d
    @NonNull
    public String c() {
        return this.f82049e;
    }

    @Override // vw.d
    @NonNull
    public String d() {
        return this.f82046b;
    }

    @Override // vw.d
    public long e() {
        return this.f82050f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f82046b.equals(dVar.d()) && this.f82047c.equals(dVar.f()) && this.f82048d.equals(dVar.b()) && this.f82049e.equals(dVar.c()) && this.f82050f == dVar.e()) {
                return true;
            }
        }
        return false;
    }

    @Override // vw.d
    @NonNull
    public String f() {
        return this.f82047c;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f82046b.hashCode() ^ 1000003) * 1000003) ^ this.f82047c.hashCode()) * 1000003) ^ this.f82048d.hashCode()) * 1000003) ^ this.f82049e.hashCode()) * 1000003;
        long j11 = this.f82050f;
        return iHashCode ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    public String toString() {
        return "RolloutAssignment{rolloutId=" + this.f82046b + ", variantId=" + this.f82047c + ", parameterKey=" + this.f82048d + ", parameterValue=" + this.f82049e + ", templateVersion=" + this.f82050f + "}";
    }

    private b(String str, String str2, String str3, String str4, long j11) {
        this.f82046b = str;
        this.f82047c = str2;
        this.f82048d = str3;
        this.f82049e = str4;
        this.f82050f = j11;
    }
}
