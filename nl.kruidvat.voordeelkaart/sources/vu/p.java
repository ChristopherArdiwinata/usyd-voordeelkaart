package vu;

import androidx.annotation.NonNull;
import java.util.List;
import vu.f0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception.java */
/* JADX INFO: loaded from: classes4.dex */
final class p extends f0.e.d.a.b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f81884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f81885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<f0.e.d.a.b.AbstractC1217e.AbstractC1219b> f81886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f0.e.d.a.b.c f81887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f81888e;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception.java */
    static final class b extends f0.e.d.a.b.c.AbstractC1214a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f81889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f81890b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<f0.e.d.a.b.AbstractC1217e.AbstractC1219b> f81891c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private f0.e.d.a.b.c f81892d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f81893e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte f81894f;

        b() {
        }

        @Override // vu.f0.e.d.a.b.c.AbstractC1214a
        public f0.e.d.a.b.c a() {
            String str;
            List<f0.e.d.a.b.AbstractC1217e.AbstractC1219b> list;
            if (this.f81894f == 1 && (str = this.f81889a) != null && (list = this.f81891c) != null) {
                return new p(str, this.f81890b, list, this.f81892d, this.f81893e);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f81889a == null) {
                sb2.append(" type");
            }
            if (this.f81891c == null) {
                sb2.append(" frames");
            }
            if ((1 & this.f81894f) == 0) {
                sb2.append(" overflowCount");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // vu.f0.e.d.a.b.c.AbstractC1214a
        public f0.e.d.a.b.c.AbstractC1214a b(f0.e.d.a.b.c cVar) {
            this.f81892d = cVar;
            return this;
        }

        @Override // vu.f0.e.d.a.b.c.AbstractC1214a
        public f0.e.d.a.b.c.AbstractC1214a c(List<f0.e.d.a.b.AbstractC1217e.AbstractC1219b> list) {
            if (list == null) {
                throw new NullPointerException("Null frames");
            }
            this.f81891c = list;
            return this;
        }

        @Override // vu.f0.e.d.a.b.c.AbstractC1214a
        public f0.e.d.a.b.c.AbstractC1214a d(int i11) {
            this.f81893e = i11;
            this.f81894f = (byte) (this.f81894f | 1);
            return this;
        }

        @Override // vu.f0.e.d.a.b.c.AbstractC1214a
        public f0.e.d.a.b.c.AbstractC1214a e(String str) {
            this.f81890b = str;
            return this;
        }

        @Override // vu.f0.e.d.a.b.c.AbstractC1214a
        public f0.e.d.a.b.c.AbstractC1214a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null type");
            }
            this.f81889a = str;
            return this;
        }
    }

    @Override // vu.f0.e.d.a.b.c
    public f0.e.d.a.b.c b() {
        return this.f81887d;
    }

    @Override // vu.f0.e.d.a.b.c
    @NonNull
    public List<f0.e.d.a.b.AbstractC1217e.AbstractC1219b> c() {
        return this.f81886c;
    }

    @Override // vu.f0.e.d.a.b.c
    public int d() {
        return this.f81888e;
    }

    @Override // vu.f0.e.d.a.b.c
    public String e() {
        return this.f81885b;
    }

    public boolean equals(Object obj) {
        String str;
        f0.e.d.a.b.c cVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0.e.d.a.b.c) {
            f0.e.d.a.b.c cVar2 = (f0.e.d.a.b.c) obj;
            if (this.f81884a.equals(cVar2.f()) && ((str = this.f81885b) != null ? str.equals(cVar2.e()) : cVar2.e() == null) && this.f81886c.equals(cVar2.c()) && ((cVar = this.f81887d) != null ? cVar.equals(cVar2.b()) : cVar2.b() == null) && this.f81888e == cVar2.d()) {
                return true;
            }
        }
        return false;
    }

    @Override // vu.f0.e.d.a.b.c
    @NonNull
    public String f() {
        return this.f81884a;
    }

    public int hashCode() {
        int iHashCode = (this.f81884a.hashCode() ^ 1000003) * 1000003;
        String str = this.f81885b;
        int iHashCode2 = (((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f81886c.hashCode()) * 1000003;
        f0.e.d.a.b.c cVar = this.f81887d;
        return ((iHashCode2 ^ (cVar != null ? cVar.hashCode() : 0)) * 1000003) ^ this.f81888e;
    }

    public String toString() {
        return "Exception{type=" + this.f81884a + ", reason=" + this.f81885b + ", frames=" + this.f81886c + ", causedBy=" + this.f81887d + ", overflowCount=" + this.f81888e + "}";
    }

    private p(String str, String str2, List<f0.e.d.a.b.AbstractC1217e.AbstractC1219b> list, f0.e.d.a.b.c cVar, int i11) {
        this.f81884a = str;
        this.f81885b = str2;
        this.f81886c = list;
        this.f81887d = cVar;
        this.f81888e = i11;
    }
}
