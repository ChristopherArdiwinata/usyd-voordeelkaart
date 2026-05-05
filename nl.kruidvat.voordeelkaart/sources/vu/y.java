package vu;

import androidx.annotation.NonNull;
import java.util.List;
import vu.f0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_RolloutsState.java */
/* JADX INFO: loaded from: classes4.dex */
final class y extends f0.e.d.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<f0.e.d.AbstractC1223e> f81957a;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_RolloutsState.java */
    static final class b extends f0.e.d.f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<f0.e.d.AbstractC1223e> f81958a;

        b() {
        }

        @Override // vu.f0.e.d.f.a
        public f0.e.d.f a() {
            List<f0.e.d.AbstractC1223e> list = this.f81958a;
            if (list != null) {
                return new y(list);
            }
            throw new IllegalStateException("Missing required properties: rolloutAssignments");
        }

        @Override // vu.f0.e.d.f.a
        public f0.e.d.f.a b(List<f0.e.d.AbstractC1223e> list) {
            if (list == null) {
                throw new NullPointerException("Null rolloutAssignments");
            }
            this.f81958a = list;
            return this;
        }
    }

    @Override // vu.f0.e.d.f
    @NonNull
    public List<f0.e.d.AbstractC1223e> b() {
        return this.f81957a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0.e.d.f) {
            return this.f81957a.equals(((f0.e.d.f) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f81957a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "RolloutsState{rolloutAssignments=" + this.f81957a + "}";
    }

    private y(List<f0.e.d.AbstractC1223e> list) {
        this.f81957a = list;
    }
}
