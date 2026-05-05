package i1;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: QuirkSettings.java */
/* JADX INFO: loaded from: classes.dex */
public class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f35832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<Class<? extends z1>> f35833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<Class<? extends z1>> f35834c;

    /* JADX INFO: compiled from: QuirkSettings.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f35835a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Set<Class<? extends z1>> f35836b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set<Class<? extends z1>> f35837c;

        public a2 a() {
            return new a2(this.f35835a, this.f35836b, this.f35837c);
        }

        public b b(Set<Class<? extends z1>> set) {
            this.f35837c = new HashSet(set);
            return this;
        }

        public b c(Set<Class<? extends z1>> set) {
            this.f35836b = new HashSet(set);
            return this;
        }

        public b d(boolean z11) {
            this.f35835a = z11;
            return this;
        }
    }

    public static a2 b() {
        return new b().d(true).a();
    }

    public boolean a(Class<? extends z1> cls, boolean z11) {
        if (this.f35833b.contains(cls)) {
            return true;
        }
        return !this.f35834c.contains(cls) && this.f35832a && z11;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a2)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        a2 a2Var = (a2) obj;
        return this.f35832a == a2Var.f35832a && Objects.equals(this.f35833b, a2Var.f35833b) && Objects.equals(this.f35834c, a2Var.f35834c);
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f35832a), this.f35833b, this.f35834c);
    }

    public String toString() {
        return "QuirkSettings{enabledWhenDeviceHasQuirk=" + this.f35832a + ", forceEnabledQuirks=" + this.f35833b + ", forceDisabledQuirks=" + this.f35834c + '}';
    }

    private a2(boolean z11, Set<Class<? extends z1>> set, Set<Class<? extends z1>> set2) {
        this.f35832a = z11;
        this.f35833b = set == null ? Collections.EMPTY_SET : new HashSet<>(set);
        this.f35834c = set2 == null ? Collections.EMPTY_SET : new HashSet<>(set2);
    }
}
