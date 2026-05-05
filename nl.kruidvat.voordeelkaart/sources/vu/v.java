package vu;

import androidx.annotation.NonNull;
import vu.f0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Log.java */
/* JADX INFO: loaded from: classes4.dex */
final class v extends f0.e.d.AbstractC1222d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f81942a;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Log.java */
    static final class b extends f0.e.d.AbstractC1222d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f81943a;

        b() {
        }

        @Override // vu.f0.e.d.AbstractC1222d.a
        public f0.e.d.AbstractC1222d a() {
            String str = this.f81943a;
            if (str != null) {
                return new v(str);
            }
            throw new IllegalStateException("Missing required properties: content");
        }

        @Override // vu.f0.e.d.AbstractC1222d.a
        public f0.e.d.AbstractC1222d.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null content");
            }
            this.f81943a = str;
            return this;
        }
    }

    @Override // vu.f0.e.d.AbstractC1222d
    @NonNull
    public String b() {
        return this.f81942a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0.e.d.AbstractC1222d) {
            return this.f81942a.equals(((f0.e.d.AbstractC1222d) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f81942a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Log{content=" + this.f81942a + "}";
    }

    private v(String str) {
        this.f81942a = str;
    }
}
