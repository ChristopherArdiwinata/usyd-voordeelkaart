package vu;

import androidx.annotation.NonNull;
import vu.f0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport.java */
/* JADX INFO: loaded from: classes4.dex */
final class b extends f0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f81694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f81695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f81696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f81697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f81698f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f81699g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f81700h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f81701i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f81702j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final f0.e f81703k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final f0.d f81704l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final f0.a f81705m;

    /* JADX INFO: renamed from: vu.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport.java */
    static final class C1206b extends f0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f81706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f81707b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f81708c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f81709d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f81710e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f81711f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f81712g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f81713h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f81714i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private f0.e f81715j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private f0.d f81716k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private f0.a f81717l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private byte f81718m;

        @Override // vu.f0.b
        public f0 a() {
            if (this.f81718m == 1 && this.f81706a != null && this.f81707b != null && this.f81709d != null && this.f81713h != null && this.f81714i != null) {
                return new b(this.f81706a, this.f81707b, this.f81708c, this.f81709d, this.f81710e, this.f81711f, this.f81712g, this.f81713h, this.f81714i, this.f81715j, this.f81716k, this.f81717l);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f81706a == null) {
                sb2.append(" sdkVersion");
            }
            if (this.f81707b == null) {
                sb2.append(" gmpAppId");
            }
            if ((1 & this.f81718m) == 0) {
                sb2.append(" platform");
            }
            if (this.f81709d == null) {
                sb2.append(" installationUuid");
            }
            if (this.f81713h == null) {
                sb2.append(" buildVersion");
            }
            if (this.f81714i == null) {
                sb2.append(" displayVersion");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // vu.f0.b
        public f0.b b(f0.a aVar) {
            this.f81717l = aVar;
            return this;
        }

        @Override // vu.f0.b
        public f0.b c(String str) {
            this.f81712g = str;
            return this;
        }

        @Override // vu.f0.b
        public f0.b d(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildVersion");
            }
            this.f81713h = str;
            return this;
        }

        @Override // vu.f0.b
        public f0.b e(String str) {
            if (str == null) {
                throw new NullPointerException("Null displayVersion");
            }
            this.f81714i = str;
            return this;
        }

        @Override // vu.f0.b
        public f0.b f(String str) {
            this.f81711f = str;
            return this;
        }

        @Override // vu.f0.b
        public f0.b g(String str) {
            this.f81710e = str;
            return this;
        }

        @Override // vu.f0.b
        public f0.b h(String str) {
            if (str == null) {
                throw new NullPointerException("Null gmpAppId");
            }
            this.f81707b = str;
            return this;
        }

        @Override // vu.f0.b
        public f0.b i(String str) {
            if (str == null) {
                throw new NullPointerException("Null installationUuid");
            }
            this.f81709d = str;
            return this;
        }

        @Override // vu.f0.b
        public f0.b j(f0.d dVar) {
            this.f81716k = dVar;
            return this;
        }

        @Override // vu.f0.b
        public f0.b k(int i11) {
            this.f81708c = i11;
            this.f81718m = (byte) (this.f81718m | 1);
            return this;
        }

        @Override // vu.f0.b
        public f0.b l(String str) {
            if (str == null) {
                throw new NullPointerException("Null sdkVersion");
            }
            this.f81706a = str;
            return this;
        }

        @Override // vu.f0.b
        public f0.b m(f0.e eVar) {
            this.f81715j = eVar;
            return this;
        }

        C1206b() {
        }

        private C1206b(f0 f0Var) {
            this.f81706a = f0Var.m();
            this.f81707b = f0Var.i();
            this.f81708c = f0Var.l();
            this.f81709d = f0Var.j();
            this.f81710e = f0Var.h();
            this.f81711f = f0Var.g();
            this.f81712g = f0Var.d();
            this.f81713h = f0Var.e();
            this.f81714i = f0Var.f();
            this.f81715j = f0Var.n();
            this.f81716k = f0Var.k();
            this.f81717l = f0Var.c();
            this.f81718m = (byte) 1;
        }
    }

    @Override // vu.f0
    public f0.a c() {
        return this.f81705m;
    }

    @Override // vu.f0
    public String d() {
        return this.f81700h;
    }

    @Override // vu.f0
    @NonNull
    public String e() {
        return this.f81701i;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        f0.e eVar;
        f0.d dVar;
        f0.a aVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0) {
            f0 f0Var = (f0) obj;
            if (this.f81694b.equals(f0Var.m()) && this.f81695c.equals(f0Var.i()) && this.f81696d == f0Var.l() && this.f81697e.equals(f0Var.j()) && ((str = this.f81698f) != null ? str.equals(f0Var.h()) : f0Var.h() == null) && ((str2 = this.f81699g) != null ? str2.equals(f0Var.g()) : f0Var.g() == null) && ((str3 = this.f81700h) != null ? str3.equals(f0Var.d()) : f0Var.d() == null) && this.f81701i.equals(f0Var.e()) && this.f81702j.equals(f0Var.f()) && ((eVar = this.f81703k) != null ? eVar.equals(f0Var.n()) : f0Var.n() == null) && ((dVar = this.f81704l) != null ? dVar.equals(f0Var.k()) : f0Var.k() == null) && ((aVar = this.f81705m) != null ? aVar.equals(f0Var.c()) : f0Var.c() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // vu.f0
    @NonNull
    public String f() {
        return this.f81702j;
    }

    @Override // vu.f0
    public String g() {
        return this.f81699g;
    }

    @Override // vu.f0
    public String h() {
        return this.f81698f;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f81694b.hashCode() ^ 1000003) * 1000003) ^ this.f81695c.hashCode()) * 1000003) ^ this.f81696d) * 1000003) ^ this.f81697e.hashCode()) * 1000003;
        String str = this.f81698f;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f81699g;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f81700h;
        int iHashCode4 = (((((iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.f81701i.hashCode()) * 1000003) ^ this.f81702j.hashCode()) * 1000003;
        f0.e eVar = this.f81703k;
        int iHashCode5 = (iHashCode4 ^ (eVar == null ? 0 : eVar.hashCode())) * 1000003;
        f0.d dVar = this.f81704l;
        int iHashCode6 = (iHashCode5 ^ (dVar == null ? 0 : dVar.hashCode())) * 1000003;
        f0.a aVar = this.f81705m;
        return iHashCode6 ^ (aVar != null ? aVar.hashCode() : 0);
    }

    @Override // vu.f0
    @NonNull
    public String i() {
        return this.f81695c;
    }

    @Override // vu.f0
    @NonNull
    public String j() {
        return this.f81697e;
    }

    @Override // vu.f0
    public f0.d k() {
        return this.f81704l;
    }

    @Override // vu.f0
    public int l() {
        return this.f81696d;
    }

    @Override // vu.f0
    @NonNull
    public String m() {
        return this.f81694b;
    }

    @Override // vu.f0
    public f0.e n() {
        return this.f81703k;
    }

    @Override // vu.f0
    protected f0.b o() {
        return new C1206b(this);
    }

    public String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.f81694b + ", gmpAppId=" + this.f81695c + ", platform=" + this.f81696d + ", installationUuid=" + this.f81697e + ", firebaseInstallationId=" + this.f81698f + ", firebaseAuthenticationToken=" + this.f81699g + ", appQualitySessionId=" + this.f81700h + ", buildVersion=" + this.f81701i + ", displayVersion=" + this.f81702j + ", session=" + this.f81703k + ", ndkPayload=" + this.f81704l + ", appExitInfo=" + this.f81705m + "}";
    }

    private b(String str, String str2, int i11, String str3, String str4, String str5, String str6, String str7, String str8, f0.e eVar, f0.d dVar, f0.a aVar) {
        this.f81694b = str;
        this.f81695c = str2;
        this.f81696d = i11;
        this.f81697e = str3;
        this.f81698f = str4;
        this.f81699g = str5;
        this.f81700h = str6;
        this.f81701i = str7;
        this.f81702j = str8;
        this.f81703k = eVar;
        this.f81704l = dVar;
        this.f81705m = aVar;
    }
}
