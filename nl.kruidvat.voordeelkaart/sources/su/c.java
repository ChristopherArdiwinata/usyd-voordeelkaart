package su;

import androidx.annotation.NonNull;
import su.j0;

/* JADX INFO: compiled from: AutoValue_InstallIdProvider_InstallIds.java */
/* JADX INFO: loaded from: classes4.dex */
final class c extends j0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f69466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f69467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f69468c;

    c(String str, String str2, String str3) {
        if (str == null) {
            throw new NullPointerException("Null crashlyticsInstallId");
        }
        this.f69466a = str;
        this.f69467b = str2;
        this.f69468c = str3;
    }

    @Override // su.j0.a
    @NonNull
    public String c() {
        return this.f69466a;
    }

    @Override // su.j0.a
    public String d() {
        return this.f69468c;
    }

    @Override // su.j0.a
    public String e() {
        return this.f69467b;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof j0.a) {
            j0.a aVar = (j0.a) obj;
            if (this.f69466a.equals(aVar.c()) && ((str = this.f69467b) != null ? str.equals(aVar.e()) : aVar.e() == null) && ((str2 = this.f69468c) != null ? str2.equals(aVar.d()) : aVar.d() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f69466a.hashCode() ^ 1000003) * 1000003;
        String str = this.f69467b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f69468c;
        return iHashCode2 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "InstallIds{crashlyticsInstallId=" + this.f69466a + ", firebaseInstallationId=" + this.f69467b + ", firebaseAuthenticationToken=" + this.f69468c + "}";
    }
}
