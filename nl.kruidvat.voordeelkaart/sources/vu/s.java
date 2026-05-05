package vu;

import androidx.annotation.NonNull;
import vu.f0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame.java */
/* JADX INFO: loaded from: classes4.dex */
final class s extends f0.e.d.a.b.AbstractC1217e.AbstractC1219b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f81909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f81910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f81911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f81912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f81913e;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame.java */
    static final class b extends f0.e.d.a.b.AbstractC1217e.AbstractC1219b.AbstractC1220a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f81914a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f81915b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f81916c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f81917d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f81918e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte f81919f;

        b() {
        }

        @Override // vu.f0.e.d.a.b.AbstractC1217e.AbstractC1219b.AbstractC1220a
        public f0.e.d.a.b.AbstractC1217e.AbstractC1219b a() {
            String str;
            if (this.f81919f == 7 && (str = this.f81915b) != null) {
                return new s(this.f81914a, str, this.f81916c, this.f81917d, this.f81918e);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f81919f & 1) == 0) {
                sb2.append(" pc");
            }
            if (this.f81915b == null) {
                sb2.append(" symbol");
            }
            if ((this.f81919f & 2) == 0) {
                sb2.append(" offset");
            }
            if ((this.f81919f & 4) == 0) {
                sb2.append(" importance");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // vu.f0.e.d.a.b.AbstractC1217e.AbstractC1219b.AbstractC1220a
        public f0.e.d.a.b.AbstractC1217e.AbstractC1219b.AbstractC1220a b(String str) {
            this.f81916c = str;
            return this;
        }

        @Override // vu.f0.e.d.a.b.AbstractC1217e.AbstractC1219b.AbstractC1220a
        public f0.e.d.a.b.AbstractC1217e.AbstractC1219b.AbstractC1220a c(int i11) {
            this.f81918e = i11;
            this.f81919f = (byte) (this.f81919f | 4);
            return this;
        }

        @Override // vu.f0.e.d.a.b.AbstractC1217e.AbstractC1219b.AbstractC1220a
        public f0.e.d.a.b.AbstractC1217e.AbstractC1219b.AbstractC1220a d(long j11) {
            this.f81917d = j11;
            this.f81919f = (byte) (this.f81919f | 2);
            return this;
        }

        @Override // vu.f0.e.d.a.b.AbstractC1217e.AbstractC1219b.AbstractC1220a
        public f0.e.d.a.b.AbstractC1217e.AbstractC1219b.AbstractC1220a e(long j11) {
            this.f81914a = j11;
            this.f81919f = (byte) (this.f81919f | 1);
            return this;
        }

        @Override // vu.f0.e.d.a.b.AbstractC1217e.AbstractC1219b.AbstractC1220a
        public f0.e.d.a.b.AbstractC1217e.AbstractC1219b.AbstractC1220a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null symbol");
            }
            this.f81915b = str;
            return this;
        }
    }

    @Override // vu.f0.e.d.a.b.AbstractC1217e.AbstractC1219b
    public String b() {
        return this.f81911c;
    }

    @Override // vu.f0.e.d.a.b.AbstractC1217e.AbstractC1219b
    public int c() {
        return this.f81913e;
    }

    @Override // vu.f0.e.d.a.b.AbstractC1217e.AbstractC1219b
    public long d() {
        return this.f81912d;
    }

    @Override // vu.f0.e.d.a.b.AbstractC1217e.AbstractC1219b
    public long e() {
        return this.f81909a;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0.e.d.a.b.AbstractC1217e.AbstractC1219b) {
            f0.e.d.a.b.AbstractC1217e.AbstractC1219b abstractC1219b = (f0.e.d.a.b.AbstractC1217e.AbstractC1219b) obj;
            if (this.f81909a == abstractC1219b.e() && this.f81910b.equals(abstractC1219b.f()) && ((str = this.f81911c) != null ? str.equals(abstractC1219b.b()) : abstractC1219b.b() == null) && this.f81912d == abstractC1219b.d() && this.f81913e == abstractC1219b.c()) {
                return true;
            }
        }
        return false;
    }

    @Override // vu.f0.e.d.a.b.AbstractC1217e.AbstractC1219b
    @NonNull
    public String f() {
        return this.f81910b;
    }

    public int hashCode() {
        long j11 = this.f81909a;
        int iHashCode = (((((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003) ^ this.f81910b.hashCode()) * 1000003;
        String str = this.f81911c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j12 = this.f81912d;
        return ((iHashCode2 ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003) ^ this.f81913e;
    }

    public String toString() {
        return "Frame{pc=" + this.f81909a + ", symbol=" + this.f81910b + ", file=" + this.f81911c + ", offset=" + this.f81912d + ", importance=" + this.f81913e + "}";
    }

    private s(long j11, String str, String str2, long j12, int i11) {
        this.f81909a = j11;
        this.f81910b = str;
        this.f81911c = str2;
        this.f81912d = j12;
        this.f81913e = i11;
    }
}
