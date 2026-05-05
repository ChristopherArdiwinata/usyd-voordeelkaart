package vu;

import androidx.annotation.NonNull;
import vu.f0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event.java */
/* JADX INFO: loaded from: classes4.dex */
final class l extends f0.e.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f81837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f81838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f0.e.d.a f81839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f0.e.d.c f81840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f0.e.d.AbstractC1222d f81841e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f0.e.d.f f81842f;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event.java */
    static final class b extends f0.e.d.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f81843a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f81844b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f0.e.d.a f81845c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private f0.e.d.c f81846d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private f0.e.d.AbstractC1222d f81847e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private f0.e.d.f f81848f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte f81849g;

        @Override // vu.f0.e.d.b
        public f0.e.d a() {
            String str;
            f0.e.d.a aVar;
            f0.e.d.c cVar;
            if (this.f81849g == 1 && (str = this.f81844b) != null && (aVar = this.f81845c) != null && (cVar = this.f81846d) != null) {
                return new l(this.f81843a, str, aVar, cVar, this.f81847e, this.f81848f);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((1 & this.f81849g) == 0) {
                sb2.append(" timestamp");
            }
            if (this.f81844b == null) {
                sb2.append(" type");
            }
            if (this.f81845c == null) {
                sb2.append(" app");
            }
            if (this.f81846d == null) {
                sb2.append(" device");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // vu.f0.e.d.b
        public f0.e.d.b b(f0.e.d.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null app");
            }
            this.f81845c = aVar;
            return this;
        }

        @Override // vu.f0.e.d.b
        public f0.e.d.b c(f0.e.d.c cVar) {
            if (cVar == null) {
                throw new NullPointerException("Null device");
            }
            this.f81846d = cVar;
            return this;
        }

        @Override // vu.f0.e.d.b
        public f0.e.d.b d(f0.e.d.AbstractC1222d abstractC1222d) {
            this.f81847e = abstractC1222d;
            return this;
        }

        @Override // vu.f0.e.d.b
        public f0.e.d.b e(f0.e.d.f fVar) {
            this.f81848f = fVar;
            return this;
        }

        @Override // vu.f0.e.d.b
        public f0.e.d.b f(long j11) {
            this.f81843a = j11;
            this.f81849g = (byte) (this.f81849g | 1);
            return this;
        }

        @Override // vu.f0.e.d.b
        public f0.e.d.b g(String str) {
            if (str == null) {
                throw new NullPointerException("Null type");
            }
            this.f81844b = str;
            return this;
        }

        b() {
        }

        private b(f0.e.d dVar) {
            this.f81843a = dVar.f();
            this.f81844b = dVar.g();
            this.f81845c = dVar.b();
            this.f81846d = dVar.c();
            this.f81847e = dVar.d();
            this.f81848f = dVar.e();
            this.f81849g = (byte) 1;
        }
    }

    @Override // vu.f0.e.d
    @NonNull
    public f0.e.d.a b() {
        return this.f81839c;
    }

    @Override // vu.f0.e.d
    @NonNull
    public f0.e.d.c c() {
        return this.f81840d;
    }

    @Override // vu.f0.e.d
    public f0.e.d.AbstractC1222d d() {
        return this.f81841e;
    }

    @Override // vu.f0.e.d
    public f0.e.d.f e() {
        return this.f81842f;
    }

    public boolean equals(Object obj) {
        f0.e.d.AbstractC1222d abstractC1222d;
        f0.e.d.f fVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0.e.d) {
            f0.e.d dVar = (f0.e.d) obj;
            if (this.f81837a == dVar.f() && this.f81838b.equals(dVar.g()) && this.f81839c.equals(dVar.b()) && this.f81840d.equals(dVar.c()) && ((abstractC1222d = this.f81841e) != null ? abstractC1222d.equals(dVar.d()) : dVar.d() == null) && ((fVar = this.f81842f) != null ? fVar.equals(dVar.e()) : dVar.e() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // vu.f0.e.d
    public long f() {
        return this.f81837a;
    }

    @Override // vu.f0.e.d
    @NonNull
    public String g() {
        return this.f81838b;
    }

    @Override // vu.f0.e.d
    public f0.e.d.b h() {
        return new b(this);
    }

    public int hashCode() {
        long j11 = this.f81837a;
        int iHashCode = (((((((((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003) ^ this.f81838b.hashCode()) * 1000003) ^ this.f81839c.hashCode()) * 1000003) ^ this.f81840d.hashCode()) * 1000003;
        f0.e.d.AbstractC1222d abstractC1222d = this.f81841e;
        int iHashCode2 = (iHashCode ^ (abstractC1222d == null ? 0 : abstractC1222d.hashCode())) * 1000003;
        f0.e.d.f fVar = this.f81842f;
        return iHashCode2 ^ (fVar != null ? fVar.hashCode() : 0);
    }

    public String toString() {
        return "Event{timestamp=" + this.f81837a + ", type=" + this.f81838b + ", app=" + this.f81839c + ", device=" + this.f81840d + ", log=" + this.f81841e + ", rollouts=" + this.f81842f + "}";
    }

    private l(long j11, String str, f0.e.d.a aVar, f0.e.d.c cVar, f0.e.d.AbstractC1222d abstractC1222d, f0.e.d.f fVar) {
        this.f81837a = j11;
        this.f81838b = str;
        this.f81839c = aVar;
        this.f81840d = cVar;
        this.f81841e = abstractC1222d;
        this.f81842f = fVar;
    }
}
