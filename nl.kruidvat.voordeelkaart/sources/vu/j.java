package vu;

import androidx.annotation.NonNull;
import vu.f0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Application_Organization.java */
/* JADX INFO: loaded from: classes4.dex */
final class j extends f0.e.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f81817a;

    @Override // vu.f0.e.a.b
    @NonNull
    public String a() {
        return this.f81817a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0.e.a.b) {
            return this.f81817a.equals(((f0.e.a.b) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return this.f81817a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Organization{clsId=" + this.f81817a + "}";
    }
}
