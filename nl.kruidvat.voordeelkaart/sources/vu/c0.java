package vu;

import vu.g0;

/* JADX INFO: compiled from: AutoValue_StaticSessionData_AppData.java */
/* JADX INFO: loaded from: classes4.dex */
final class c0 extends g0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f81741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f81742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f81743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f81744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f81745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final pu.f f81746f;

    c0(String str, String str2, String str3, String str4, int i11, pu.f fVar) {
        if (str == null) {
            throw new NullPointerException("Null appIdentifier");
        }
        this.f81741a = str;
        if (str2 == null) {
            throw new NullPointerException("Null versionCode");
        }
        this.f81742b = str2;
        if (str3 == null) {
            throw new NullPointerException("Null versionName");
        }
        this.f81743c = str3;
        if (str4 == null) {
            throw new NullPointerException("Null installUuid");
        }
        this.f81744d = str4;
        this.f81745e = i11;
        if (fVar == null) {
            throw new NullPointerException("Null developmentPlatformProvider");
        }
        this.f81746f = fVar;
    }

    @Override // vu.g0.a
    public String a() {
        return this.f81741a;
    }

    @Override // vu.g0.a
    public int c() {
        return this.f81745e;
    }

    @Override // vu.g0.a
    public pu.f d() {
        return this.f81746f;
    }

    @Override // vu.g0.a
    public String e() {
        return this.f81744d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g0.a) {
            g0.a aVar = (g0.a) obj;
            if (this.f81741a.equals(aVar.a()) && this.f81742b.equals(aVar.f()) && this.f81743c.equals(aVar.g()) && this.f81744d.equals(aVar.e()) && this.f81745e == aVar.c() && this.f81746f.equals(aVar.d())) {
                return true;
            }
        }
        return false;
    }

    @Override // vu.g0.a
    public String f() {
        return this.f81742b;
    }

    @Override // vu.g0.a
    public String g() {
        return this.f81743c;
    }

    public int hashCode() {
        return ((((((((((this.f81741a.hashCode() ^ 1000003) * 1000003) ^ this.f81742b.hashCode()) * 1000003) ^ this.f81743c.hashCode()) * 1000003) ^ this.f81744d.hashCode()) * 1000003) ^ this.f81745e) * 1000003) ^ this.f81746f.hashCode();
    }

    public String toString() {
        return "AppData{appIdentifier=" + this.f81741a + ", versionCode=" + this.f81742b + ", versionName=" + this.f81743c + ", installUuid=" + this.f81744d + ", deliveryMechanism=" + this.f81745e + ", developmentPlatformProvider=" + this.f81746f + "}";
    }
}
