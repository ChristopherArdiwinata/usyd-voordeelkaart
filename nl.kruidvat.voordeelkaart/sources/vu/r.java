package vu;

import androidx.annotation.NonNull;
import java.util.List;
import vu.f0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread.java */
/* JADX INFO: loaded from: classes4.dex */
final class r extends f0.e.d.a.b.AbstractC1217e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f81902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f81903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<f0.e.d.a.b.AbstractC1217e.AbstractC1219b> f81904c;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread.java */
    static final class b extends f0.e.d.a.b.AbstractC1217e.AbstractC1218a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f81905a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f81906b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<f0.e.d.a.b.AbstractC1217e.AbstractC1219b> f81907c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte f81908d;

        b() {
        }

        @Override // vu.f0.e.d.a.b.AbstractC1217e.AbstractC1218a
        public f0.e.d.a.b.AbstractC1217e a() {
            String str;
            List<f0.e.d.a.b.AbstractC1217e.AbstractC1219b> list;
            if (this.f81908d == 1 && (str = this.f81905a) != null && (list = this.f81907c) != null) {
                return new r(str, this.f81906b, list);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f81905a == null) {
                sb2.append(" name");
            }
            if ((1 & this.f81908d) == 0) {
                sb2.append(" importance");
            }
            if (this.f81907c == null) {
                sb2.append(" frames");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // vu.f0.e.d.a.b.AbstractC1217e.AbstractC1218a
        public f0.e.d.a.b.AbstractC1217e.AbstractC1218a b(List<f0.e.d.a.b.AbstractC1217e.AbstractC1219b> list) {
            if (list == null) {
                throw new NullPointerException("Null frames");
            }
            this.f81907c = list;
            return this;
        }

        @Override // vu.f0.e.d.a.b.AbstractC1217e.AbstractC1218a
        public f0.e.d.a.b.AbstractC1217e.AbstractC1218a c(int i11) {
            this.f81906b = i11;
            this.f81908d = (byte) (this.f81908d | 1);
            return this;
        }

        @Override // vu.f0.e.d.a.b.AbstractC1217e.AbstractC1218a
        public f0.e.d.a.b.AbstractC1217e.AbstractC1218a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.f81905a = str;
            return this;
        }
    }

    @Override // vu.f0.e.d.a.b.AbstractC1217e
    @NonNull
    public List<f0.e.d.a.b.AbstractC1217e.AbstractC1219b> b() {
        return this.f81904c;
    }

    @Override // vu.f0.e.d.a.b.AbstractC1217e
    public int c() {
        return this.f81903b;
    }

    @Override // vu.f0.e.d.a.b.AbstractC1217e
    @NonNull
    public String d() {
        return this.f81902a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0.e.d.a.b.AbstractC1217e) {
            f0.e.d.a.b.AbstractC1217e abstractC1217e = (f0.e.d.a.b.AbstractC1217e) obj;
            if (this.f81902a.equals(abstractC1217e.d()) && this.f81903b == abstractC1217e.c() && this.f81904c.equals(abstractC1217e.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f81902a.hashCode() ^ 1000003) * 1000003) ^ this.f81903b) * 1000003) ^ this.f81904c.hashCode();
    }

    public String toString() {
        return "Thread{name=" + this.f81902a + ", importance=" + this.f81903b + ", frames=" + this.f81904c + "}";
    }

    private r(String str, int i11, List<f0.e.d.a.b.AbstractC1217e.AbstractC1219b> list) {
        this.f81902a = str;
        this.f81903b = i11;
        this.f81904c = list;
    }
}
