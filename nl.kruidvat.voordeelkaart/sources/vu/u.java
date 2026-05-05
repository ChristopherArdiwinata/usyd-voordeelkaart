package vu;

import vu.f0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Device.java */
/* JADX INFO: loaded from: classes4.dex */
final class u extends f0.e.d.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Double f81929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f81930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f81931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f81932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f81933e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f81934f;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Device.java */
    static final class b extends f0.e.d.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Double f81935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f81936b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f81937c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f81938d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f81939e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f81940f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte f81941g;

        b() {
        }

        @Override // vu.f0.e.d.c.a
        public f0.e.d.c a() {
            if (this.f81941g == 31) {
                return new u(this.f81935a, this.f81936b, this.f81937c, this.f81938d, this.f81939e, this.f81940f);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f81941g & 1) == 0) {
                sb2.append(" batteryVelocity");
            }
            if ((this.f81941g & 2) == 0) {
                sb2.append(" proximityOn");
            }
            if ((this.f81941g & 4) == 0) {
                sb2.append(" orientation");
            }
            if ((this.f81941g & 8) == 0) {
                sb2.append(" ramUsed");
            }
            if ((this.f81941g & 16) == 0) {
                sb2.append(" diskUsed");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // vu.f0.e.d.c.a
        public f0.e.d.c.a b(Double d11) {
            this.f81935a = d11;
            return this;
        }

        @Override // vu.f0.e.d.c.a
        public f0.e.d.c.a c(int i11) {
            this.f81936b = i11;
            this.f81941g = (byte) (this.f81941g | 1);
            return this;
        }

        @Override // vu.f0.e.d.c.a
        public f0.e.d.c.a d(long j11) {
            this.f81940f = j11;
            this.f81941g = (byte) (this.f81941g | 16);
            return this;
        }

        @Override // vu.f0.e.d.c.a
        public f0.e.d.c.a e(int i11) {
            this.f81938d = i11;
            this.f81941g = (byte) (this.f81941g | 4);
            return this;
        }

        @Override // vu.f0.e.d.c.a
        public f0.e.d.c.a f(boolean z11) {
            this.f81937c = z11;
            this.f81941g = (byte) (this.f81941g | 2);
            return this;
        }

        @Override // vu.f0.e.d.c.a
        public f0.e.d.c.a g(long j11) {
            this.f81939e = j11;
            this.f81941g = (byte) (this.f81941g | 8);
            return this;
        }
    }

    @Override // vu.f0.e.d.c
    public Double b() {
        return this.f81929a;
    }

    @Override // vu.f0.e.d.c
    public int c() {
        return this.f81930b;
    }

    @Override // vu.f0.e.d.c
    public long d() {
        return this.f81934f;
    }

    @Override // vu.f0.e.d.c
    public int e() {
        return this.f81932d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0.e.d.c) {
            f0.e.d.c cVar = (f0.e.d.c) obj;
            Double d11 = this.f81929a;
            if (d11 != null ? d11.equals(cVar.b()) : cVar.b() == null) {
                if (this.f81930b == cVar.c() && this.f81931c == cVar.g() && this.f81932d == cVar.e() && this.f81933e == cVar.f() && this.f81934f == cVar.d()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // vu.f0.e.d.c
    public long f() {
        return this.f81933e;
    }

    @Override // vu.f0.e.d.c
    public boolean g() {
        return this.f81931c;
    }

    public int hashCode() {
        Double d11 = this.f81929a;
        int iHashCode = ((((((((d11 == null ? 0 : d11.hashCode()) ^ 1000003) * 1000003) ^ this.f81930b) * 1000003) ^ (this.f81931c ? 1231 : 1237)) * 1000003) ^ this.f81932d) * 1000003;
        long j11 = this.f81933e;
        long j12 = this.f81934f;
        return ((iHashCode ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ ((int) (j12 ^ (j12 >>> 32)));
    }

    public String toString() {
        return "Device{batteryLevel=" + this.f81929a + ", batteryVelocity=" + this.f81930b + ", proximityOn=" + this.f81931c + ", orientation=" + this.f81932d + ", ramUsed=" + this.f81933e + ", diskUsed=" + this.f81934f + "}";
    }

    private u(Double d11, int i11, boolean z11, int i12, long j11, long j12) {
        this.f81929a = d11;
        this.f81930b = i11;
        this.f81931c = z11;
        this.f81932d = i12;
        this.f81933e = j11;
        this.f81934f = j12;
    }
}
