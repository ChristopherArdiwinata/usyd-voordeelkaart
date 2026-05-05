package cw;

import cw.d;

/* JADX INFO: compiled from: AutoValue_InstallationResponse.java */
/* JADX INFO: loaded from: classes4.dex */
final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f22815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f22816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f22817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d.b f22818e;

    /* JADX INFO: compiled from: AutoValue_InstallationResponse.java */
    static final class b extends d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f22819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f22820b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f22821c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private f f22822d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d.b f22823e;

        b() {
        }

        @Override // cw.d.a
        public d a() {
            return new a(this.f22819a, this.f22820b, this.f22821c, this.f22822d, this.f22823e);
        }

        @Override // cw.d.a
        public d.a b(f fVar) {
            this.f22822d = fVar;
            return this;
        }

        @Override // cw.d.a
        public d.a c(String str) {
            this.f22820b = str;
            return this;
        }

        @Override // cw.d.a
        public d.a d(String str) {
            this.f22821c = str;
            return this;
        }

        @Override // cw.d.a
        public d.a e(d.b bVar) {
            this.f22823e = bVar;
            return this;
        }

        @Override // cw.d.a
        public d.a f(String str) {
            this.f22819a = str;
            return this;
        }
    }

    @Override // cw.d
    public f b() {
        return this.f22817d;
    }

    @Override // cw.d
    public String c() {
        return this.f22815b;
    }

    @Override // cw.d
    public String d() {
        return this.f22816c;
    }

    @Override // cw.d
    public d.b e() {
        return this.f22818e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            String str = this.f22814a;
            if (str != null ? str.equals(dVar.f()) : dVar.f() == null) {
                String str2 = this.f22815b;
                if (str2 != null ? str2.equals(dVar.c()) : dVar.c() == null) {
                    String str3 = this.f22816c;
                    if (str3 != null ? str3.equals(dVar.d()) : dVar.d() == null) {
                        f fVar = this.f22817d;
                        if (fVar != null ? fVar.equals(dVar.b()) : dVar.b() == null) {
                            d.b bVar = this.f22818e;
                            if (bVar != null ? bVar.equals(dVar.e()) : dVar.e() == null) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // cw.d
    public String f() {
        return this.f22814a;
    }

    public int hashCode() {
        String str = this.f22814a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f22815b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f22816c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        f fVar = this.f22817d;
        int iHashCode4 = (iHashCode3 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        d.b bVar = this.f22818e;
        return iHashCode4 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "InstallationResponse{uri=" + this.f22814a + ", fid=" + this.f22815b + ", refreshToken=" + this.f22816c + ", authToken=" + this.f22817d + ", responseCode=" + this.f22818e + "}";
    }

    private a(String str, String str2, String str3, f fVar, d.b bVar) {
        this.f22814a = str;
        this.f22815b = str2;
        this.f22816c = str3;
        this.f22817d = fVar;
        this.f22818e = bVar;
    }
}
