package vu;

import androidx.annotation.NonNull;
import java.util.List;
import vu.f0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application.java */
/* JADX INFO: loaded from: classes4.dex */
final class m extends f0.e.d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f0.e.d.a.b f81850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<f0.c> f81851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<f0.c> f81852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Boolean f81853d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f0.e.d.a.c f81854e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<f0.e.d.a.c> f81855f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f81856g;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application.java */
    static final class b extends f0.e.d.a.AbstractC1210a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private f0.e.d.a.b f81857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<f0.c> f81858b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<f0.c> f81859c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Boolean f81860d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private f0.e.d.a.c f81861e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List<f0.e.d.a.c> f81862f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f81863g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private byte f81864h;

        @Override // vu.f0.e.d.a.AbstractC1210a
        public f0.e.d.a a() {
            f0.e.d.a.b bVar;
            if (this.f81864h == 1 && (bVar = this.f81857a) != null) {
                return new m(bVar, this.f81858b, this.f81859c, this.f81860d, this.f81861e, this.f81862f, this.f81863g);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f81857a == null) {
                sb2.append(" execution");
            }
            if ((1 & this.f81864h) == 0) {
                sb2.append(" uiOrientation");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // vu.f0.e.d.a.AbstractC1210a
        public f0.e.d.a.AbstractC1210a b(List<f0.e.d.a.c> list) {
            this.f81862f = list;
            return this;
        }

        @Override // vu.f0.e.d.a.AbstractC1210a
        public f0.e.d.a.AbstractC1210a c(Boolean bool) {
            this.f81860d = bool;
            return this;
        }

        @Override // vu.f0.e.d.a.AbstractC1210a
        public f0.e.d.a.AbstractC1210a d(f0.e.d.a.c cVar) {
            this.f81861e = cVar;
            return this;
        }

        @Override // vu.f0.e.d.a.AbstractC1210a
        public f0.e.d.a.AbstractC1210a e(List<f0.c> list) {
            this.f81858b = list;
            return this;
        }

        @Override // vu.f0.e.d.a.AbstractC1210a
        public f0.e.d.a.AbstractC1210a f(f0.e.d.a.b bVar) {
            if (bVar == null) {
                throw new NullPointerException("Null execution");
            }
            this.f81857a = bVar;
            return this;
        }

        @Override // vu.f0.e.d.a.AbstractC1210a
        public f0.e.d.a.AbstractC1210a g(List<f0.c> list) {
            this.f81859c = list;
            return this;
        }

        @Override // vu.f0.e.d.a.AbstractC1210a
        public f0.e.d.a.AbstractC1210a h(int i11) {
            this.f81863g = i11;
            this.f81864h = (byte) (this.f81864h | 1);
            return this;
        }

        b() {
        }

        private b(f0.e.d.a aVar) {
            this.f81857a = aVar.f();
            this.f81858b = aVar.e();
            this.f81859c = aVar.g();
            this.f81860d = aVar.c();
            this.f81861e = aVar.d();
            this.f81862f = aVar.b();
            this.f81863g = aVar.h();
            this.f81864h = (byte) 1;
        }
    }

    @Override // vu.f0.e.d.a
    public List<f0.e.d.a.c> b() {
        return this.f81855f;
    }

    @Override // vu.f0.e.d.a
    public Boolean c() {
        return this.f81853d;
    }

    @Override // vu.f0.e.d.a
    public f0.e.d.a.c d() {
        return this.f81854e;
    }

    @Override // vu.f0.e.d.a
    public List<f0.c> e() {
        return this.f81851b;
    }

    public boolean equals(Object obj) {
        List<f0.c> list;
        List<f0.c> list2;
        Boolean bool;
        f0.e.d.a.c cVar;
        List<f0.e.d.a.c> list3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0.e.d.a) {
            f0.e.d.a aVar = (f0.e.d.a) obj;
            if (this.f81850a.equals(aVar.f()) && ((list = this.f81851b) != null ? list.equals(aVar.e()) : aVar.e() == null) && ((list2 = this.f81852c) != null ? list2.equals(aVar.g()) : aVar.g() == null) && ((bool = this.f81853d) != null ? bool.equals(aVar.c()) : aVar.c() == null) && ((cVar = this.f81854e) != null ? cVar.equals(aVar.d()) : aVar.d() == null) && ((list3 = this.f81855f) != null ? list3.equals(aVar.b()) : aVar.b() == null) && this.f81856g == aVar.h()) {
                return true;
            }
        }
        return false;
    }

    @Override // vu.f0.e.d.a
    @NonNull
    public f0.e.d.a.b f() {
        return this.f81850a;
    }

    @Override // vu.f0.e.d.a
    public List<f0.c> g() {
        return this.f81852c;
    }

    @Override // vu.f0.e.d.a
    public int h() {
        return this.f81856g;
    }

    public int hashCode() {
        int iHashCode = (this.f81850a.hashCode() ^ 1000003) * 1000003;
        List<f0.c> list = this.f81851b;
        int iHashCode2 = (iHashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List<f0.c> list2 = this.f81852c;
        int iHashCode3 = (iHashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.f81853d;
        int iHashCode4 = (iHashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        f0.e.d.a.c cVar = this.f81854e;
        int iHashCode5 = (iHashCode4 ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        List<f0.e.d.a.c> list3 = this.f81855f;
        return ((iHashCode5 ^ (list3 != null ? list3.hashCode() : 0)) * 1000003) ^ this.f81856g;
    }

    @Override // vu.f0.e.d.a
    public f0.e.d.a.AbstractC1210a i() {
        return new b(this);
    }

    public String toString() {
        return "Application{execution=" + this.f81850a + ", customAttributes=" + this.f81851b + ", internalKeys=" + this.f81852c + ", background=" + this.f81853d + ", currentProcessDetails=" + this.f81854e + ", appProcessDetails=" + this.f81855f + ", uiOrientation=" + this.f81856g + "}";
    }

    private m(f0.e.d.a.b bVar, List<f0.c> list, List<f0.c> list2, Boolean bool, f0.e.d.a.c cVar, List<f0.e.d.a.c> list3, int i11) {
        this.f81850a = bVar;
        this.f81851b = list;
        this.f81852c = list2;
        this.f81853d = bool;
        this.f81854e = cVar;
        this.f81855f = list3;
        this.f81856g = i11;
    }
}
