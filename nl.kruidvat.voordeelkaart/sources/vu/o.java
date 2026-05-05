package vu;

import androidx.annotation.NonNull;
import vu.f0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage.java */
/* JADX INFO: loaded from: classes4.dex */
final class o extends f0.e.d.a.b.AbstractC1211a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f81875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f81876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f81877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f81878d;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage.java */
    static final class b extends f0.e.d.a.b.AbstractC1211a.AbstractC1212a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f81879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f81880b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f81881c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f81882d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte f81883e;

        b() {
        }

        @Override // vu.f0.e.d.a.b.AbstractC1211a.AbstractC1212a
        public f0.e.d.a.b.AbstractC1211a a() {
            String str;
            if (this.f81883e == 3 && (str = this.f81881c) != null) {
                return new o(this.f81879a, this.f81880b, str, this.f81882d);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f81883e & 1) == 0) {
                sb2.append(" baseAddress");
            }
            if ((this.f81883e & 2) == 0) {
                sb2.append(" size");
            }
            if (this.f81881c == null) {
                sb2.append(" name");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // vu.f0.e.d.a.b.AbstractC1211a.AbstractC1212a
        public f0.e.d.a.b.AbstractC1211a.AbstractC1212a b(long j11) {
            this.f81879a = j11;
            this.f81883e = (byte) (this.f81883e | 1);
            return this;
        }

        @Override // vu.f0.e.d.a.b.AbstractC1211a.AbstractC1212a
        public f0.e.d.a.b.AbstractC1211a.AbstractC1212a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.f81881c = str;
            return this;
        }

        @Override // vu.f0.e.d.a.b.AbstractC1211a.AbstractC1212a
        public f0.e.d.a.b.AbstractC1211a.AbstractC1212a d(long j11) {
            this.f81880b = j11;
            this.f81883e = (byte) (this.f81883e | 2);
            return this;
        }

        @Override // vu.f0.e.d.a.b.AbstractC1211a.AbstractC1212a
        public f0.e.d.a.b.AbstractC1211a.AbstractC1212a e(String str) {
            this.f81882d = str;
            return this;
        }
    }

    @Override // vu.f0.e.d.a.b.AbstractC1211a
    @NonNull
    public long b() {
        return this.f81875a;
    }

    @Override // vu.f0.e.d.a.b.AbstractC1211a
    @NonNull
    public String c() {
        return this.f81877c;
    }

    @Override // vu.f0.e.d.a.b.AbstractC1211a
    public long d() {
        return this.f81876b;
    }

    @Override // vu.f0.e.d.a.b.AbstractC1211a
    public String e() {
        return this.f81878d;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0.e.d.a.b.AbstractC1211a) {
            f0.e.d.a.b.AbstractC1211a abstractC1211a = (f0.e.d.a.b.AbstractC1211a) obj;
            if (this.f81875a == abstractC1211a.b() && this.f81876b == abstractC1211a.d() && this.f81877c.equals(abstractC1211a.c()) && ((str = this.f81878d) != null ? str.equals(abstractC1211a.e()) : abstractC1211a.e() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j11 = this.f81875a;
        long j12 = this.f81876b;
        int iHashCode = (((((((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003) ^ this.f81877c.hashCode()) * 1000003;
        String str = this.f81878d;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "BinaryImage{baseAddress=" + this.f81875a + ", size=" + this.f81876b + ", name=" + this.f81877c + ", uuid=" + this.f81878d + "}";
    }

    private o(long j11, long j12, String str, String str2) {
        this.f81875a = j11;
        this.f81876b = j12;
        this.f81877c = str;
        this.f81878d = str2;
    }
}
