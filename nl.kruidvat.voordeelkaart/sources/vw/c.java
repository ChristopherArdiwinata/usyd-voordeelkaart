package vw;

import androidx.annotation.NonNull;
import java.util.Set;

/* JADX INFO: compiled from: AutoValue_RolloutsState.java */
/* JADX INFO: loaded from: classes4.dex */
final class c extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<d> f82057a;

    c(Set<d> set) {
        if (set == null) {
            throw new NullPointerException("Null rolloutAssignments");
        }
        this.f82057a = set;
    }

    @Override // vw.e
    @NonNull
    public Set<d> b() {
        return this.f82057a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            return this.f82057a.equals(((e) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f82057a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "RolloutsState{rolloutAssignments=" + this.f82057a + "}";
    }
}
