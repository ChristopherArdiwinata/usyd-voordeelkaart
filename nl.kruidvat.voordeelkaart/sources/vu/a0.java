package vu;

import androidx.annotation.NonNull;
import vu.f0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_User.java */
/* JADX INFO: loaded from: classes4.dex */
final class a0 extends f0.e.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f81692a;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_User.java */
    static final class b extends f0.e.f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f81693a;

        b() {
        }

        @Override // vu.f0.e.f.a
        public f0.e.f a() {
            String str = this.f81693a;
            if (str != null) {
                return new a0(str);
            }
            throw new IllegalStateException("Missing required properties: identifier");
        }

        @Override // vu.f0.e.f.a
        public f0.e.f.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.f81693a = str;
            return this;
        }
    }

    @Override // vu.f0.e.f
    @NonNull
    public String b() {
        return this.f81692a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0.e.f) {
            return this.f81692a.equals(((f0.e.f) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f81692a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "User{identifier=" + this.f81692a + "}";
    }

    private a0(String str) {
        this.f81692a = str;
    }
}
