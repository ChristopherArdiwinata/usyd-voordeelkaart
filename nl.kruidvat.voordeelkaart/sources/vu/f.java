package vu;

import androidx.annotation.NonNull;
import java.util.List;
import vu.f0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_FilesPayload.java */
/* JADX INFO: loaded from: classes4.dex */
final class f extends f0.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<f0.d.b> f81769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f81770b;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_FilesPayload.java */
    static final class b extends f0.d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<f0.d.b> f81771a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f81772b;

        b() {
        }

        @Override // vu.f0.d.a
        public f0.d a() {
            List<f0.d.b> list = this.f81771a;
            if (list != null) {
                return new f(list, this.f81772b);
            }
            throw new IllegalStateException("Missing required properties: files");
        }

        @Override // vu.f0.d.a
        public f0.d.a b(List<f0.d.b> list) {
            if (list == null) {
                throw new NullPointerException("Null files");
            }
            this.f81771a = list;
            return this;
        }

        @Override // vu.f0.d.a
        public f0.d.a c(String str) {
            this.f81772b = str;
            return this;
        }
    }

    @Override // vu.f0.d
    @NonNull
    public List<f0.d.b> b() {
        return this.f81769a;
    }

    @Override // vu.f0.d
    public String c() {
        return this.f81770b;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0.d) {
            f0.d dVar = (f0.d) obj;
            if (this.f81769a.equals(dVar.b()) && ((str = this.f81770b) != null ? str.equals(dVar.c()) : dVar.c() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f81769a.hashCode() ^ 1000003) * 1000003;
        String str = this.f81770b;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "FilesPayload{files=" + this.f81769a + ", orgId=" + this.f81770b + "}";
    }

    private f(List<f0.d.b> list, String str) {
        this.f81769a = list;
        this.f81770b = str;
    }
}
