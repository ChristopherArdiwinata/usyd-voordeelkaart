package vu;

import androidx.annotation.NonNull;
import vu.f0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_CustomAttribute.java */
/* JADX INFO: loaded from: classes4.dex */
final class e extends f0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f81762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f81763b;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_CustomAttribute.java */
    static final class b extends f0.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f81764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f81765b;

        b() {
        }

        @Override // vu.f0.c.a
        public f0.c a() {
            String str;
            String str2 = this.f81764a;
            if (str2 != null && (str = this.f81765b) != null) {
                return new e(str2, str);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f81764a == null) {
                sb2.append(" key");
            }
            if (this.f81765b == null) {
                sb2.append(" value");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // vu.f0.c.a
        public f0.c.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null key");
            }
            this.f81764a = str;
            return this;
        }

        @Override // vu.f0.c.a
        public f0.c.a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null value");
            }
            this.f81765b = str;
            return this;
        }
    }

    @Override // vu.f0.c
    @NonNull
    public String b() {
        return this.f81762a;
    }

    @Override // vu.f0.c
    @NonNull
    public String c() {
        return this.f81763b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0.c) {
            f0.c cVar = (f0.c) obj;
            if (this.f81762a.equals(cVar.b()) && this.f81763b.equals(cVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f81762a.hashCode() ^ 1000003) * 1000003) ^ this.f81763b.hashCode();
    }

    public String toString() {
        return "CustomAttribute{key=" + this.f81762a + ", value=" + this.f81763b + "}";
    }

    private e(String str, String str2) {
        this.f81762a = str;
        this.f81763b = str2;
    }
}
