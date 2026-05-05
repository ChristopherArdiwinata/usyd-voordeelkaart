package uu;

/* JADX INFO: compiled from: AutoValue_RolloutAssignment.java */
/* JADX INFO: loaded from: classes4.dex */
final class b extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f76498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f76499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f76500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f76501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f76502f;

    b(String str, String str2, String str3, String str4, long j11) {
        if (str == null) {
            throw new NullPointerException("Null rolloutId");
        }
        this.f76498b = str;
        if (str2 == null) {
            throw new NullPointerException("Null parameterKey");
        }
        this.f76499c = str2;
        if (str3 == null) {
            throw new NullPointerException("Null parameterValue");
        }
        this.f76500d = str3;
        if (str4 == null) {
            throw new NullPointerException("Null variantId");
        }
        this.f76501e = str4;
        this.f76502f = j11;
    }

    @Override // uu.j
    public String c() {
        return this.f76499c;
    }

    @Override // uu.j
    public String d() {
        return this.f76500d;
    }

    @Override // uu.j
    public String e() {
        return this.f76498b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f76498b.equals(jVar.e()) && this.f76499c.equals(jVar.c()) && this.f76500d.equals(jVar.d()) && this.f76501e.equals(jVar.g()) && this.f76502f == jVar.f()) {
                return true;
            }
        }
        return false;
    }

    @Override // uu.j
    public long f() {
        return this.f76502f;
    }

    @Override // uu.j
    public String g() {
        return this.f76501e;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f76498b.hashCode() ^ 1000003) * 1000003) ^ this.f76499c.hashCode()) * 1000003) ^ this.f76500d.hashCode()) * 1000003) ^ this.f76501e.hashCode()) * 1000003;
        long j11 = this.f76502f;
        return iHashCode ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    public String toString() {
        return "RolloutAssignment{rolloutId=" + this.f76498b + ", parameterKey=" + this.f76499c + ", parameterValue=" + this.f76500d + ", variantId=" + this.f76501e + ", templateVersion=" + this.f76502f + "}";
    }
}
