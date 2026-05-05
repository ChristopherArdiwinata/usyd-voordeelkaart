package vu;

import androidx.annotation.NonNull;
import java.util.List;
import vu.f0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution.java */
/* JADX INFO: loaded from: classes4.dex */
final class n extends f0.e.d.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<f0.e.d.a.b.AbstractC1217e> f81865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f0.e.d.a.b.c f81866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f0.a f81867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f0.e.d.a.b.AbstractC1215d f81868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<f0.e.d.a.b.AbstractC1211a> f81869e;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution.java */
    static final class b extends f0.e.d.a.b.AbstractC1213b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<f0.e.d.a.b.AbstractC1217e> f81870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private f0.e.d.a.b.c f81871b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f0.a f81872c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private f0.e.d.a.b.AbstractC1215d f81873d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List<f0.e.d.a.b.AbstractC1211a> f81874e;

        b() {
        }

        @Override // vu.f0.e.d.a.b.AbstractC1213b
        public f0.e.d.a.b a() {
            List<f0.e.d.a.b.AbstractC1211a> list;
            f0.e.d.a.b.AbstractC1215d abstractC1215d = this.f81873d;
            if (abstractC1215d != null && (list = this.f81874e) != null) {
                return new n(this.f81870a, this.f81871b, this.f81872c, abstractC1215d, list);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f81873d == null) {
                sb2.append(" signal");
            }
            if (this.f81874e == null) {
                sb2.append(" binaries");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // vu.f0.e.d.a.b.AbstractC1213b
        public f0.e.d.a.b.AbstractC1213b b(f0.a aVar) {
            this.f81872c = aVar;
            return this;
        }

        @Override // vu.f0.e.d.a.b.AbstractC1213b
        public f0.e.d.a.b.AbstractC1213b c(List<f0.e.d.a.b.AbstractC1211a> list) {
            if (list == null) {
                throw new NullPointerException("Null binaries");
            }
            this.f81874e = list;
            return this;
        }

        @Override // vu.f0.e.d.a.b.AbstractC1213b
        public f0.e.d.a.b.AbstractC1213b d(f0.e.d.a.b.c cVar) {
            this.f81871b = cVar;
            return this;
        }

        @Override // vu.f0.e.d.a.b.AbstractC1213b
        public f0.e.d.a.b.AbstractC1213b e(f0.e.d.a.b.AbstractC1215d abstractC1215d) {
            if (abstractC1215d == null) {
                throw new NullPointerException("Null signal");
            }
            this.f81873d = abstractC1215d;
            return this;
        }

        @Override // vu.f0.e.d.a.b.AbstractC1213b
        public f0.e.d.a.b.AbstractC1213b f(List<f0.e.d.a.b.AbstractC1217e> list) {
            this.f81870a = list;
            return this;
        }
    }

    @Override // vu.f0.e.d.a.b
    public f0.a b() {
        return this.f81867c;
    }

    @Override // vu.f0.e.d.a.b
    @NonNull
    public List<f0.e.d.a.b.AbstractC1211a> c() {
        return this.f81869e;
    }

    @Override // vu.f0.e.d.a.b
    public f0.e.d.a.b.c d() {
        return this.f81866b;
    }

    @Override // vu.f0.e.d.a.b
    @NonNull
    public f0.e.d.a.b.AbstractC1215d e() {
        return this.f81868d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0.e.d.a.b) {
            f0.e.d.a.b bVar = (f0.e.d.a.b) obj;
            List<f0.e.d.a.b.AbstractC1217e> list = this.f81865a;
            if (list != null ? list.equals(bVar.f()) : bVar.f() == null) {
                f0.e.d.a.b.c cVar = this.f81866b;
                if (cVar != null ? cVar.equals(bVar.d()) : bVar.d() == null) {
                    f0.a aVar = this.f81867c;
                    if (aVar != null ? aVar.equals(bVar.b()) : bVar.b() == null) {
                        if (this.f81868d.equals(bVar.e()) && this.f81869e.equals(bVar.c())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // vu.f0.e.d.a.b
    public List<f0.e.d.a.b.AbstractC1217e> f() {
        return this.f81865a;
    }

    public int hashCode() {
        List<f0.e.d.a.b.AbstractC1217e> list = this.f81865a;
        int iHashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        f0.e.d.a.b.c cVar = this.f81866b;
        int iHashCode2 = (iHashCode ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        f0.a aVar = this.f81867c;
        return ((((iHashCode2 ^ (aVar != null ? aVar.hashCode() : 0)) * 1000003) ^ this.f81868d.hashCode()) * 1000003) ^ this.f81869e.hashCode();
    }

    public String toString() {
        return "Execution{threads=" + this.f81865a + ", exception=" + this.f81866b + ", appExitInfo=" + this.f81867c + ", signal=" + this.f81868d + ", binaries=" + this.f81869e + "}";
    }

    private n(List<f0.e.d.a.b.AbstractC1217e> list, f0.e.d.a.b.c cVar, f0.a aVar, f0.e.d.a.b.AbstractC1215d abstractC1215d, List<f0.e.d.a.b.AbstractC1211a> list2) {
        this.f81865a = list;
        this.f81866b = cVar;
        this.f81867c = aVar;
        this.f81868d = abstractC1215d;
        this.f81869e = list2;
    }
}
