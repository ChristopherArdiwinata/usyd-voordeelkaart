package vu;

import androidx.annotation.NonNull;
import vu.f0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_ProcessDetails.java */
/* JADX INFO: loaded from: classes4.dex */
final class t extends f0.e.d.a.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f81920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f81921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f81922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f81923d;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_ProcessDetails.java */
    static final class b extends f0.e.d.a.c.AbstractC1221a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f81924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f81925b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f81926c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f81927d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte f81928e;

        b() {
        }

        @Override // vu.f0.e.d.a.c.AbstractC1221a
        public f0.e.d.a.c a() {
            String str;
            if (this.f81928e == 7 && (str = this.f81924a) != null) {
                return new t(str, this.f81925b, this.f81926c, this.f81927d);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f81924a == null) {
                sb2.append(" processName");
            }
            if ((this.f81928e & 1) == 0) {
                sb2.append(" pid");
            }
            if ((this.f81928e & 2) == 0) {
                sb2.append(" importance");
            }
            if ((this.f81928e & 4) == 0) {
                sb2.append(" defaultProcess");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // vu.f0.e.d.a.c.AbstractC1221a
        public f0.e.d.a.c.AbstractC1221a b(boolean z11) {
            this.f81927d = z11;
            this.f81928e = (byte) (this.f81928e | 4);
            return this;
        }

        @Override // vu.f0.e.d.a.c.AbstractC1221a
        public f0.e.d.a.c.AbstractC1221a c(int i11) {
            this.f81926c = i11;
            this.f81928e = (byte) (this.f81928e | 2);
            return this;
        }

        @Override // vu.f0.e.d.a.c.AbstractC1221a
        public f0.e.d.a.c.AbstractC1221a d(int i11) {
            this.f81925b = i11;
            this.f81928e = (byte) (this.f81928e | 1);
            return this;
        }

        @Override // vu.f0.e.d.a.c.AbstractC1221a
        public f0.e.d.a.c.AbstractC1221a e(String str) {
            if (str == null) {
                throw new NullPointerException("Null processName");
            }
            this.f81924a = str;
            return this;
        }
    }

    @Override // vu.f0.e.d.a.c
    public int b() {
        return this.f81922c;
    }

    @Override // vu.f0.e.d.a.c
    public int c() {
        return this.f81921b;
    }

    @Override // vu.f0.e.d.a.c
    @NonNull
    public String d() {
        return this.f81920a;
    }

    @Override // vu.f0.e.d.a.c
    public boolean e() {
        return this.f81923d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0.e.d.a.c) {
            f0.e.d.a.c cVar = (f0.e.d.a.c) obj;
            if (this.f81920a.equals(cVar.d()) && this.f81921b == cVar.c() && this.f81922c == cVar.b() && this.f81923d == cVar.e()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f81920a.hashCode() ^ 1000003) * 1000003) ^ this.f81921b) * 1000003) ^ this.f81922c) * 1000003) ^ (this.f81923d ? 1231 : 1237);
    }

    public String toString() {
        return "ProcessDetails{processName=" + this.f81920a + ", pid=" + this.f81921b + ", importance=" + this.f81922c + ", defaultProcess=" + this.f81923d + "}";
    }

    private t(String str, int i11, int i12, boolean z11) {
        this.f81920a = str;
        this.f81921b = i11;
        this.f81922c = i12;
        this.f81923d = z11;
    }
}
