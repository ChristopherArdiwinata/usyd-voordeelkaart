package vu;

import androidx.annotation.NonNull;
import java.util.List;
import vu.f0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session.java */
/* JADX INFO: loaded from: classes4.dex */
final class h extends f0.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f81778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f81779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f81780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f81781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Long f81782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f81783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final f0.e.a f81784g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f0.e.f f81785h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final f0.e.AbstractC1224e f81786i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final f0.e.c f81787j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List<f0.e.d> f81788k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f81789l;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session.java */
    static final class b extends f0.e.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f81790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f81791b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f81792c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f81793d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f81794e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f81795f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private f0.e.a f81796g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private f0.e.f f81797h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private f0.e.AbstractC1224e f81798i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private f0.e.c f81799j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private List<f0.e.d> f81800k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f81801l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private byte f81802m;

        @Override // vu.f0.e.b
        public f0.e a() {
            String str;
            String str2;
            f0.e.a aVar;
            if (this.f81802m == 7 && (str = this.f81790a) != null && (str2 = this.f81791b) != null && (aVar = this.f81796g) != null) {
                return new h(str, str2, this.f81792c, this.f81793d, this.f81794e, this.f81795f, aVar, this.f81797h, this.f81798i, this.f81799j, this.f81800k, this.f81801l);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f81790a == null) {
                sb2.append(" generator");
            }
            if (this.f81791b == null) {
                sb2.append(" identifier");
            }
            if ((this.f81802m & 1) == 0) {
                sb2.append(" startedAt");
            }
            if ((this.f81802m & 2) == 0) {
                sb2.append(" crashed");
            }
            if (this.f81796g == null) {
                sb2.append(" app");
            }
            if ((this.f81802m & 4) == 0) {
                sb2.append(" generatorType");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // vu.f0.e.b
        public f0.e.b b(f0.e.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null app");
            }
            this.f81796g = aVar;
            return this;
        }

        @Override // vu.f0.e.b
        public f0.e.b c(String str) {
            this.f81792c = str;
            return this;
        }

        @Override // vu.f0.e.b
        public f0.e.b d(boolean z11) {
            this.f81795f = z11;
            this.f81802m = (byte) (this.f81802m | 2);
            return this;
        }

        @Override // vu.f0.e.b
        public f0.e.b e(f0.e.c cVar) {
            this.f81799j = cVar;
            return this;
        }

        @Override // vu.f0.e.b
        public f0.e.b f(Long l11) {
            this.f81794e = l11;
            return this;
        }

        @Override // vu.f0.e.b
        public f0.e.b g(List<f0.e.d> list) {
            this.f81800k = list;
            return this;
        }

        @Override // vu.f0.e.b
        public f0.e.b h(String str) {
            if (str == null) {
                throw new NullPointerException("Null generator");
            }
            this.f81790a = str;
            return this;
        }

        @Override // vu.f0.e.b
        public f0.e.b i(int i11) {
            this.f81801l = i11;
            this.f81802m = (byte) (this.f81802m | 4);
            return this;
        }

        @Override // vu.f0.e.b
        public f0.e.b j(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.f81791b = str;
            return this;
        }

        @Override // vu.f0.e.b
        public f0.e.b l(f0.e.AbstractC1224e abstractC1224e) {
            this.f81798i = abstractC1224e;
            return this;
        }

        @Override // vu.f0.e.b
        public f0.e.b m(long j11) {
            this.f81793d = j11;
            this.f81802m = (byte) (this.f81802m | 1);
            return this;
        }

        @Override // vu.f0.e.b
        public f0.e.b n(f0.e.f fVar) {
            this.f81797h = fVar;
            return this;
        }

        b() {
        }

        private b(f0.e eVar) {
            this.f81790a = eVar.g();
            this.f81791b = eVar.i();
            this.f81792c = eVar.c();
            this.f81793d = eVar.l();
            this.f81794e = eVar.e();
            this.f81795f = eVar.n();
            this.f81796g = eVar.b();
            this.f81797h = eVar.m();
            this.f81798i = eVar.k();
            this.f81799j = eVar.d();
            this.f81800k = eVar.f();
            this.f81801l = eVar.h();
            this.f81802m = (byte) 7;
        }
    }

    @Override // vu.f0.e
    @NonNull
    public f0.e.a b() {
        return this.f81784g;
    }

    @Override // vu.f0.e
    public String c() {
        return this.f81780c;
    }

    @Override // vu.f0.e
    public f0.e.c d() {
        return this.f81787j;
    }

    @Override // vu.f0.e
    public Long e() {
        return this.f81782e;
    }

    public boolean equals(Object obj) {
        String str;
        Long l11;
        f0.e.f fVar;
        f0.e.AbstractC1224e abstractC1224e;
        f0.e.c cVar;
        List<f0.e.d> list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0.e) {
            f0.e eVar = (f0.e) obj;
            if (this.f81778a.equals(eVar.g()) && this.f81779b.equals(eVar.i()) && ((str = this.f81780c) != null ? str.equals(eVar.c()) : eVar.c() == null) && this.f81781d == eVar.l() && ((l11 = this.f81782e) != null ? l11.equals(eVar.e()) : eVar.e() == null) && this.f81783f == eVar.n() && this.f81784g.equals(eVar.b()) && ((fVar = this.f81785h) != null ? fVar.equals(eVar.m()) : eVar.m() == null) && ((abstractC1224e = this.f81786i) != null ? abstractC1224e.equals(eVar.k()) : eVar.k() == null) && ((cVar = this.f81787j) != null ? cVar.equals(eVar.d()) : eVar.d() == null) && ((list = this.f81788k) != null ? list.equals(eVar.f()) : eVar.f() == null) && this.f81789l == eVar.h()) {
                return true;
            }
        }
        return false;
    }

    @Override // vu.f0.e
    public List<f0.e.d> f() {
        return this.f81788k;
    }

    @Override // vu.f0.e
    @NonNull
    public String g() {
        return this.f81778a;
    }

    @Override // vu.f0.e
    public int h() {
        return this.f81789l;
    }

    public int hashCode() {
        int iHashCode = (((this.f81778a.hashCode() ^ 1000003) * 1000003) ^ this.f81779b.hashCode()) * 1000003;
        String str = this.f81780c;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j11 = this.f81781d;
        int i11 = (((iHashCode ^ iHashCode2) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        Long l11 = this.f81782e;
        int iHashCode3 = (((((i11 ^ (l11 == null ? 0 : l11.hashCode())) * 1000003) ^ (this.f81783f ? 1231 : 1237)) * 1000003) ^ this.f81784g.hashCode()) * 1000003;
        f0.e.f fVar = this.f81785h;
        int iHashCode4 = (iHashCode3 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        f0.e.AbstractC1224e abstractC1224e = this.f81786i;
        int iHashCode5 = (iHashCode4 ^ (abstractC1224e == null ? 0 : abstractC1224e.hashCode())) * 1000003;
        f0.e.c cVar = this.f81787j;
        int iHashCode6 = (iHashCode5 ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        List<f0.e.d> list = this.f81788k;
        return ((iHashCode6 ^ (list != null ? list.hashCode() : 0)) * 1000003) ^ this.f81789l;
    }

    @Override // vu.f0.e
    @NonNull
    public String i() {
        return this.f81779b;
    }

    @Override // vu.f0.e
    public f0.e.AbstractC1224e k() {
        return this.f81786i;
    }

    @Override // vu.f0.e
    public long l() {
        return this.f81781d;
    }

    @Override // vu.f0.e
    public f0.e.f m() {
        return this.f81785h;
    }

    @Override // vu.f0.e
    public boolean n() {
        return this.f81783f;
    }

    @Override // vu.f0.e
    public f0.e.b o() {
        return new b(this);
    }

    public String toString() {
        return "Session{generator=" + this.f81778a + ", identifier=" + this.f81779b + ", appQualitySessionId=" + this.f81780c + ", startedAt=" + this.f81781d + ", endedAt=" + this.f81782e + ", crashed=" + this.f81783f + ", app=" + this.f81784g + ", user=" + this.f81785h + ", os=" + this.f81786i + ", device=" + this.f81787j + ", events=" + this.f81788k + ", generatorType=" + this.f81789l + "}";
    }

    private h(String str, String str2, String str3, long j11, Long l11, boolean z11, f0.e.a aVar, f0.e.f fVar, f0.e.AbstractC1224e abstractC1224e, f0.e.c cVar, List<f0.e.d> list, int i11) {
        this.f81778a = str;
        this.f81779b = str2;
        this.f81780c = str3;
        this.f81781d = j11;
        this.f81782e = l11;
        this.f81783f = z11;
        this.f81784g = aVar;
        this.f81785h = fVar;
        this.f81786i = abstractC1224e;
        this.f81787j = cVar;
        this.f81788k = list;
        this.f81789l = i11;
    }
}
