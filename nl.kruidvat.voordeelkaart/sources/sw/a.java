package sw;

import androidx.annotation.NonNull;
import java.util.Set;

/* JADX INFO: compiled from: AutoValue_ConfigUpdate.java */
/* JADX INFO: loaded from: classes4.dex */
final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<String> f69952a;

    a(Set<String> set) {
        if (set == null) {
            throw new NullPointerException("Null updatedKeys");
        }
        this.f69952a = set;
    }

    @Override // sw.b
    @NonNull
    public Set<String> b() {
        return this.f69952a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            return this.f69952a.equals(((b) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f69952a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "ConfigUpdate{updatedKeys=" + this.f69952a + "}";
    }
}
