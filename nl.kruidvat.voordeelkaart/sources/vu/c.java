package vu;

import androidx.annotation.NonNull;
import java.util.List;
import vu.f0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_ApplicationExitInfo.java */
/* JADX INFO: loaded from: classes4.dex */
final class c extends f0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f81722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f81723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f81724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f81725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f81726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f81727f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f81728g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f81729h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<f0.a.AbstractC1207a> f81730i;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_ApplicationExitInfo.java */
    static final class b extends f0.a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f81731a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f81732b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f81733c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f81734d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f81735e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f81736f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f81737g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f81738h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private List<f0.a.AbstractC1207a> f81739i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private byte f81740j;

        b() {
        }

        @Override // vu.f0.a.b
        public f0.a a() {
            String str;
            if (this.f81740j == 63 && (str = this.f81732b) != null) {
                return new c(this.f81731a, str, this.f81733c, this.f81734d, this.f81735e, this.f81736f, this.f81737g, this.f81738h, this.f81739i);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f81740j & 1) == 0) {
                sb2.append(" pid");
            }
            if (this.f81732b == null) {
                sb2.append(" processName");
            }
            if ((this.f81740j & 2) == 0) {
                sb2.append(" reasonCode");
            }
            if ((this.f81740j & 4) == 0) {
                sb2.append(" importance");
            }
            if ((this.f81740j & 8) == 0) {
                sb2.append(" pss");
            }
            if ((this.f81740j & 16) == 0) {
                sb2.append(" rss");
            }
            if ((this.f81740j & 32) == 0) {
                sb2.append(" timestamp");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // vu.f0.a.b
        public f0.a.b b(List<f0.a.AbstractC1207a> list) {
            this.f81739i = list;
            return this;
        }

        @Override // vu.f0.a.b
        public f0.a.b c(int i11) {
            this.f81734d = i11;
            this.f81740j = (byte) (this.f81740j | 4);
            return this;
        }

        @Override // vu.f0.a.b
        public f0.a.b d(int i11) {
            this.f81731a = i11;
            this.f81740j = (byte) (this.f81740j | 1);
            return this;
        }

        @Override // vu.f0.a.b
        public f0.a.b e(String str) {
            if (str == null) {
                throw new NullPointerException("Null processName");
            }
            this.f81732b = str;
            return this;
        }

        @Override // vu.f0.a.b
        public f0.a.b f(long j11) {
            this.f81735e = j11;
            this.f81740j = (byte) (this.f81740j | 8);
            return this;
        }

        @Override // vu.f0.a.b
        public f0.a.b g(int i11) {
            this.f81733c = i11;
            this.f81740j = (byte) (this.f81740j | 2);
            return this;
        }

        @Override // vu.f0.a.b
        public f0.a.b h(long j11) {
            this.f81736f = j11;
            this.f81740j = (byte) (this.f81740j | 16);
            return this;
        }

        @Override // vu.f0.a.b
        public f0.a.b i(long j11) {
            this.f81737g = j11;
            this.f81740j = (byte) (this.f81740j | 32);
            return this;
        }

        @Override // vu.f0.a.b
        public f0.a.b j(String str) {
            this.f81738h = str;
            return this;
        }
    }

    @Override // vu.f0.a
    public List<f0.a.AbstractC1207a> b() {
        return this.f81730i;
    }

    @Override // vu.f0.a
    @NonNull
    public int c() {
        return this.f81725d;
    }

    @Override // vu.f0.a
    @NonNull
    public int d() {
        return this.f81722a;
    }

    @Override // vu.f0.a
    @NonNull
    public String e() {
        return this.f81723b;
    }

    public boolean equals(Object obj) {
        String str;
        List<f0.a.AbstractC1207a> list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0.a) {
            f0.a aVar = (f0.a) obj;
            if (this.f81722a == aVar.d() && this.f81723b.equals(aVar.e()) && this.f81724c == aVar.g() && this.f81725d == aVar.c() && this.f81726e == aVar.f() && this.f81727f == aVar.h() && this.f81728g == aVar.i() && ((str = this.f81729h) != null ? str.equals(aVar.j()) : aVar.j() == null) && ((list = this.f81730i) != null ? list.equals(aVar.b()) : aVar.b() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // vu.f0.a
    @NonNull
    public long f() {
        return this.f81726e;
    }

    @Override // vu.f0.a
    @NonNull
    public int g() {
        return this.f81724c;
    }

    @Override // vu.f0.a
    @NonNull
    public long h() {
        return this.f81727f;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f81722a ^ 1000003) * 1000003) ^ this.f81723b.hashCode()) * 1000003) ^ this.f81724c) * 1000003) ^ this.f81725d) * 1000003;
        long j11 = this.f81726e;
        int i11 = (iHashCode ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f81727f;
        int i12 = (i11 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003;
        long j13 = this.f81728g;
        int i13 = (i12 ^ ((int) (j13 ^ (j13 >>> 32)))) * 1000003;
        String str = this.f81729h;
        int iHashCode2 = (i13 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List<f0.a.AbstractC1207a> list = this.f81730i;
        return iHashCode2 ^ (list != null ? list.hashCode() : 0);
    }

    @Override // vu.f0.a
    @NonNull
    public long i() {
        return this.f81728g;
    }

    @Override // vu.f0.a
    public String j() {
        return this.f81729h;
    }

    public String toString() {
        return "ApplicationExitInfo{pid=" + this.f81722a + ", processName=" + this.f81723b + ", reasonCode=" + this.f81724c + ", importance=" + this.f81725d + ", pss=" + this.f81726e + ", rss=" + this.f81727f + ", timestamp=" + this.f81728g + ", traceFile=" + this.f81729h + ", buildIdMappingForArch=" + this.f81730i + "}";
    }

    private c(int i11, String str, int i12, int i13, long j11, long j12, long j13, String str2, List<f0.a.AbstractC1207a> list) {
        this.f81722a = i11;
        this.f81723b = str;
        this.f81724c = i12;
        this.f81725d = i13;
        this.f81726e = j11;
        this.f81727f = j12;
        this.f81728g = j13;
        this.f81729h = str2;
        this.f81730i = list;
    }
}
