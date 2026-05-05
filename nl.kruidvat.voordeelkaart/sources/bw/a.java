package bw;

import androidx.annotation.NonNull;
import bw.c;
import bw.d;

/* JADX INFO: compiled from: AutoValue_PersistedInstallationEntry.java */
/* JADX INFO: loaded from: classes4.dex */
final class a extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c.a f11424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f11425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f11426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f11427f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f11428g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f11429h;

    /* JADX INFO: compiled from: AutoValue_PersistedInstallationEntry.java */
    static final class b extends d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f11430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c.a f11431b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f11432c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f11433d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f11434e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f11435f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f11436g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private byte f11437h;

        @Override // bw.d.a
        public d a() {
            if (this.f11437h == 3 && this.f11431b != null) {
                return new a(this.f11430a, this.f11431b, this.f11432c, this.f11433d, this.f11434e, this.f11435f, this.f11436g);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f11431b == null) {
                sb2.append(" registrationStatus");
            }
            if ((this.f11437h & 1) == 0) {
                sb2.append(" expiresInSecs");
            }
            if ((this.f11437h & 2) == 0) {
                sb2.append(" tokenCreationEpochInSecs");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // bw.d.a
        public d.a b(String str) {
            this.f11432c = str;
            return this;
        }

        @Override // bw.d.a
        public d.a c(long j11) {
            this.f11434e = j11;
            this.f11437h = (byte) (this.f11437h | 1);
            return this;
        }

        @Override // bw.d.a
        public d.a d(String str) {
            this.f11430a = str;
            return this;
        }

        @Override // bw.d.a
        public d.a e(String str) {
            this.f11436g = str;
            return this;
        }

        @Override // bw.d.a
        public d.a f(String str) {
            this.f11433d = str;
            return this;
        }

        @Override // bw.d.a
        public d.a g(c.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null registrationStatus");
            }
            this.f11431b = aVar;
            return this;
        }

        @Override // bw.d.a
        public d.a h(long j11) {
            this.f11435f = j11;
            this.f11437h = (byte) (this.f11437h | 2);
            return this;
        }

        b() {
        }

        private b(d dVar) {
            this.f11430a = dVar.d();
            this.f11431b = dVar.g();
            this.f11432c = dVar.b();
            this.f11433d = dVar.f();
            this.f11434e = dVar.c();
            this.f11435f = dVar.h();
            this.f11436g = dVar.e();
            this.f11437h = (byte) 3;
        }
    }

    @Override // bw.d
    public String b() {
        return this.f11425d;
    }

    @Override // bw.d
    public long c() {
        return this.f11427f;
    }

    @Override // bw.d
    public String d() {
        return this.f11423b;
    }

    @Override // bw.d
    public String e() {
        return this.f11429h;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            String str4 = this.f11423b;
            if (str4 != null ? str4.equals(dVar.d()) : dVar.d() == null) {
                if (this.f11424c.equals(dVar.g()) && ((str = this.f11425d) != null ? str.equals(dVar.b()) : dVar.b() == null) && ((str2 = this.f11426e) != null ? str2.equals(dVar.f()) : dVar.f() == null) && this.f11427f == dVar.c() && this.f11428g == dVar.h() && ((str3 = this.f11429h) != null ? str3.equals(dVar.e()) : dVar.e() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // bw.d
    public String f() {
        return this.f11426e;
    }

    @Override // bw.d
    @NonNull
    public c.a g() {
        return this.f11424c;
    }

    @Override // bw.d
    public long h() {
        return this.f11428g;
    }

    public int hashCode() {
        String str = this.f11423b;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f11424c.hashCode()) * 1000003;
        String str2 = this.f11425d;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f11426e;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j11 = this.f11427f;
        int i11 = (iHashCode3 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f11428g;
        int i12 = (i11 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003;
        String str4 = this.f11429h;
        return i12 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // bw.d
    public d.a n() {
        return new b(this);
    }

    public String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.f11423b + ", registrationStatus=" + this.f11424c + ", authToken=" + this.f11425d + ", refreshToken=" + this.f11426e + ", expiresInSecs=" + this.f11427f + ", tokenCreationEpochInSecs=" + this.f11428g + ", fisError=" + this.f11429h + "}";
    }

    private a(String str, c.a aVar, String str2, String str3, long j11, long j12, String str4) {
        this.f11423b = str;
        this.f11424c = aVar;
        this.f11425d = str2;
        this.f11426e = str3;
        this.f11427f = j11;
        this.f11428g = j12;
        this.f11429h = str4;
    }
}
