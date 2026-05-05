package vu;

import androidx.annotation.NonNull;
import vu.f0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Device.java */
/* JADX INFO: loaded from: classes4.dex */
final class k extends f0.e.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f81818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f81819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f81820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f81821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f81822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f81823f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f81824g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f81825h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f81826i;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Device.java */
    static final class b extends f0.e.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f81827a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f81828b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f81829c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f81830d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f81831e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f81832f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f81833g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f81834h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f81835i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private byte f81836j;

        b() {
        }

        @Override // vu.f0.e.c.a
        public f0.e.c a() {
            String str;
            String str2;
            String str3;
            if (this.f81836j == 63 && (str = this.f81828b) != null && (str2 = this.f81834h) != null && (str3 = this.f81835i) != null) {
                return new k(this.f81827a, str, this.f81829c, this.f81830d, this.f81831e, this.f81832f, this.f81833g, str2, str3);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f81836j & 1) == 0) {
                sb2.append(" arch");
            }
            if (this.f81828b == null) {
                sb2.append(" model");
            }
            if ((this.f81836j & 2) == 0) {
                sb2.append(" cores");
            }
            if ((this.f81836j & 4) == 0) {
                sb2.append(" ram");
            }
            if ((this.f81836j & 8) == 0) {
                sb2.append(" diskSpace");
            }
            if ((this.f81836j & 16) == 0) {
                sb2.append(" simulator");
            }
            if ((this.f81836j & 32) == 0) {
                sb2.append(" state");
            }
            if (this.f81834h == null) {
                sb2.append(" manufacturer");
            }
            if (this.f81835i == null) {
                sb2.append(" modelClass");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // vu.f0.e.c.a
        public f0.e.c.a b(int i11) {
            this.f81827a = i11;
            this.f81836j = (byte) (this.f81836j | 1);
            return this;
        }

        @Override // vu.f0.e.c.a
        public f0.e.c.a c(int i11) {
            this.f81829c = i11;
            this.f81836j = (byte) (this.f81836j | 2);
            return this;
        }

        @Override // vu.f0.e.c.a
        public f0.e.c.a d(long j11) {
            this.f81831e = j11;
            this.f81836j = (byte) (this.f81836j | 8);
            return this;
        }

        @Override // vu.f0.e.c.a
        public f0.e.c.a e(String str) {
            if (str == null) {
                throw new NullPointerException("Null manufacturer");
            }
            this.f81834h = str;
            return this;
        }

        @Override // vu.f0.e.c.a
        public f0.e.c.a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null model");
            }
            this.f81828b = str;
            return this;
        }

        @Override // vu.f0.e.c.a
        public f0.e.c.a g(String str) {
            if (str == null) {
                throw new NullPointerException("Null modelClass");
            }
            this.f81835i = str;
            return this;
        }

        @Override // vu.f0.e.c.a
        public f0.e.c.a h(long j11) {
            this.f81830d = j11;
            this.f81836j = (byte) (this.f81836j | 4);
            return this;
        }

        @Override // vu.f0.e.c.a
        public f0.e.c.a i(boolean z11) {
            this.f81832f = z11;
            this.f81836j = (byte) (this.f81836j | 16);
            return this;
        }

        @Override // vu.f0.e.c.a
        public f0.e.c.a j(int i11) {
            this.f81833g = i11;
            this.f81836j = (byte) (this.f81836j | 32);
            return this;
        }
    }

    @Override // vu.f0.e.c
    @NonNull
    public int b() {
        return this.f81818a;
    }

    @Override // vu.f0.e.c
    public int c() {
        return this.f81820c;
    }

    @Override // vu.f0.e.c
    public long d() {
        return this.f81822e;
    }

    @Override // vu.f0.e.c
    @NonNull
    public String e() {
        return this.f81825h;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0.e.c) {
            f0.e.c cVar = (f0.e.c) obj;
            if (this.f81818a == cVar.b() && this.f81819b.equals(cVar.f()) && this.f81820c == cVar.c() && this.f81821d == cVar.h() && this.f81822e == cVar.d() && this.f81823f == cVar.j() && this.f81824g == cVar.i() && this.f81825h.equals(cVar.e()) && this.f81826i.equals(cVar.g())) {
                return true;
            }
        }
        return false;
    }

    @Override // vu.f0.e.c
    @NonNull
    public String f() {
        return this.f81819b;
    }

    @Override // vu.f0.e.c
    @NonNull
    public String g() {
        return this.f81826i;
    }

    @Override // vu.f0.e.c
    public long h() {
        return this.f81821d;
    }

    public int hashCode() {
        int iHashCode = (((((this.f81818a ^ 1000003) * 1000003) ^ this.f81819b.hashCode()) * 1000003) ^ this.f81820c) * 1000003;
        long j11 = this.f81821d;
        int i11 = (iHashCode ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f81822e;
        return ((((((((i11 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003) ^ (this.f81823f ? 1231 : 1237)) * 1000003) ^ this.f81824g) * 1000003) ^ this.f81825h.hashCode()) * 1000003) ^ this.f81826i.hashCode();
    }

    @Override // vu.f0.e.c
    public int i() {
        return this.f81824g;
    }

    @Override // vu.f0.e.c
    public boolean j() {
        return this.f81823f;
    }

    public String toString() {
        return "Device{arch=" + this.f81818a + ", model=" + this.f81819b + ", cores=" + this.f81820c + ", ram=" + this.f81821d + ", diskSpace=" + this.f81822e + ", simulator=" + this.f81823f + ", state=" + this.f81824g + ", manufacturer=" + this.f81825h + ", modelClass=" + this.f81826i + "}";
    }

    private k(int i11, String str, int i12, long j11, long j12, boolean z11, int i13, String str2, String str3) {
        this.f81818a = i11;
        this.f81819b = str;
        this.f81820c = i12;
        this.f81821d = j11;
        this.f81822e = j12;
        this.f81823f = z11;
        this.f81824g = i13;
        this.f81825h = str2;
        this.f81826i = str3;
    }
}
