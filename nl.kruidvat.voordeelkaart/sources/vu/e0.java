package vu;

import vu.g0;

/* JADX INFO: compiled from: AutoValue_StaticSessionData_OsData.java */
/* JADX INFO: loaded from: classes4.dex */
final class e0 extends g0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f81766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f81767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f81768c;

    e0(String str, String str2, boolean z11) {
        if (str == null) {
            throw new NullPointerException("Null osRelease");
        }
        this.f81766a = str;
        if (str2 == null) {
            throw new NullPointerException("Null osCodeName");
        }
        this.f81767b = str2;
        this.f81768c = z11;
    }

    @Override // vu.g0.c
    public boolean b() {
        return this.f81768c;
    }

    @Override // vu.g0.c
    public String c() {
        return this.f81767b;
    }

    @Override // vu.g0.c
    public String d() {
        return this.f81766a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g0.c) {
            g0.c cVar = (g0.c) obj;
            if (this.f81766a.equals(cVar.d()) && this.f81767b.equals(cVar.c()) && this.f81768c == cVar.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f81766a.hashCode() ^ 1000003) * 1000003) ^ this.f81767b.hashCode()) * 1000003) ^ (this.f81768c ? 1231 : 1237);
    }

    public String toString() {
        return "OsData{osRelease=" + this.f81766a + ", osCodeName=" + this.f81767b + ", isRooted=" + this.f81768c + "}";
    }
}
