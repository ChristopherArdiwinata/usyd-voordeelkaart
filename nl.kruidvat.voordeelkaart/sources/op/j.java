package op;

import java.util.Arrays;
import op.t;

/* JADX INFO: compiled from: AutoValue_LogEvent.java */
/* JADX INFO: loaded from: classes4.dex */
final class j extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f58442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f58443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p f58444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f58445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f58446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f58447f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f58448g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final w f58449h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final q f58450i;

    /* JADX INFO: compiled from: AutoValue_LogEvent.java */
    static final class b extends t.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f58451a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f58452b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private p f58453c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f58454d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte[] f58455e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f58456f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Long f58457g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private w f58458h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private q f58459i;

        b() {
        }

        @Override // op.t.a
        public t a() {
            String str = "";
            if (this.f58451a == null) {
                str = " eventTimeMs";
            }
            if (this.f58454d == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f58457g == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new j(this.f58451a.longValue(), this.f58452b, this.f58453c, this.f58454d.longValue(), this.f58455e, this.f58456f, this.f58457g.longValue(), this.f58458h, this.f58459i);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // op.t.a
        public t.a b(p pVar) {
            this.f58453c = pVar;
            return this;
        }

        @Override // op.t.a
        public t.a c(Integer num) {
            this.f58452b = num;
            return this;
        }

        @Override // op.t.a
        public t.a d(long j11) {
            this.f58451a = Long.valueOf(j11);
            return this;
        }

        @Override // op.t.a
        public t.a e(long j11) {
            this.f58454d = Long.valueOf(j11);
            return this;
        }

        @Override // op.t.a
        public t.a f(q qVar) {
            this.f58459i = qVar;
            return this;
        }

        @Override // op.t.a
        public t.a g(w wVar) {
            this.f58458h = wVar;
            return this;
        }

        @Override // op.t.a
        t.a h(byte[] bArr) {
            this.f58455e = bArr;
            return this;
        }

        @Override // op.t.a
        t.a i(String str) {
            this.f58456f = str;
            return this;
        }

        @Override // op.t.a
        public t.a j(long j11) {
            this.f58457g = Long.valueOf(j11);
            return this;
        }
    }

    @Override // op.t
    public p b() {
        return this.f58444c;
    }

    @Override // op.t
    public Integer c() {
        return this.f58443b;
    }

    @Override // op.t
    public long d() {
        return this.f58442a;
    }

    @Override // op.t
    public long e() {
        return this.f58445d;
    }

    public boolean equals(Object obj) {
        Integer num;
        p pVar;
        String str;
        w wVar;
        q qVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (this.f58442a == tVar.d() && ((num = this.f58443b) != null ? num.equals(tVar.c()) : tVar.c() == null) && ((pVar = this.f58444c) != null ? pVar.equals(tVar.b()) : tVar.b() == null) && this.f58445d == tVar.e()) {
                if (Arrays.equals(this.f58446e, tVar instanceof j ? ((j) tVar).f58446e : tVar.h()) && ((str = this.f58447f) != null ? str.equals(tVar.i()) : tVar.i() == null) && this.f58448g == tVar.j() && ((wVar = this.f58449h) != null ? wVar.equals(tVar.g()) : tVar.g() == null) && ((qVar = this.f58450i) != null ? qVar.equals(tVar.f()) : tVar.f() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // op.t
    public q f() {
        return this.f58450i;
    }

    @Override // op.t
    public w g() {
        return this.f58449h;
    }

    @Override // op.t
    public byte[] h() {
        return this.f58446e;
    }

    public int hashCode() {
        long j11 = this.f58442a;
        int i11 = (((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f58443b;
        int iHashCode = (i11 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        p pVar = this.f58444c;
        int iHashCode2 = pVar == null ? 0 : pVar.hashCode();
        long j12 = this.f58445d;
        int iHashCode3 = (((((iHashCode ^ iHashCode2) * 1000003) ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f58446e)) * 1000003;
        String str = this.f58447f;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        long j13 = this.f58448g;
        int i12 = (((iHashCode3 ^ iHashCode4) * 1000003) ^ ((int) ((j13 >>> 32) ^ j13))) * 1000003;
        w wVar = this.f58449h;
        int iHashCode5 = (i12 ^ (wVar == null ? 0 : wVar.hashCode())) * 1000003;
        q qVar = this.f58450i;
        return iHashCode5 ^ (qVar != null ? qVar.hashCode() : 0);
    }

    @Override // op.t
    public String i() {
        return this.f58447f;
    }

    @Override // op.t
    public long j() {
        return this.f58448g;
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f58442a + ", eventCode=" + this.f58443b + ", complianceData=" + this.f58444c + ", eventUptimeMs=" + this.f58445d + ", sourceExtension=" + Arrays.toString(this.f58446e) + ", sourceExtensionJsonProto3=" + this.f58447f + ", timezoneOffsetSeconds=" + this.f58448g + ", networkConnectionInfo=" + this.f58449h + ", experimentIds=" + this.f58450i + "}";
    }

    private j(long j11, Integer num, p pVar, long j12, byte[] bArr, String str, long j13, w wVar, q qVar) {
        this.f58442a = j11;
        this.f58443b = num;
        this.f58444c = pVar;
        this.f58445d = j12;
        this.f58446e = bArr;
        this.f58447f = str;
        this.f58448g = j13;
        this.f58449h = wVar;
        this.f58450i = qVar;
    }
}
