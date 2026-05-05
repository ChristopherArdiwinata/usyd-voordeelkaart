package wp;

import java.util.Set;
import wp.f;

/* JADX INFO: compiled from: AutoValue_SchedulerConfig_ConfigValue.java */
/* JADX INFO: loaded from: classes4.dex */
final class c extends f.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f84557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f84558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<f.c> f84559c;

    /* JADX INFO: compiled from: AutoValue_SchedulerConfig_ConfigValue.java */
    static final class b extends f.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f84560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f84561b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set<f.c> f84562c;

        b() {
        }

        @Override // wp.f.b.a
        public f.b a() {
            String str = "";
            if (this.f84560a == null) {
                str = " delta";
            }
            if (this.f84561b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f84562c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new c(this.f84560a.longValue(), this.f84561b.longValue(), this.f84562c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // wp.f.b.a
        public f.b.a b(long j11) {
            this.f84560a = Long.valueOf(j11);
            return this;
        }

        @Override // wp.f.b.a
        public f.b.a c(Set<f.c> set) {
            if (set == null) {
                throw new NullPointerException("Null flags");
            }
            this.f84562c = set;
            return this;
        }

        @Override // wp.f.b.a
        public f.b.a d(long j11) {
            this.f84561b = Long.valueOf(j11);
            return this;
        }
    }

    @Override // wp.f.b
    long b() {
        return this.f84557a;
    }

    @Override // wp.f.b
    Set<f.c> c() {
        return this.f84559c;
    }

    @Override // wp.f.b
    long d() {
        return this.f84558b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f.b) {
            f.b bVar = (f.b) obj;
            if (this.f84557a == bVar.b() && this.f84558b == bVar.d() && this.f84559c.equals(bVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j11 = this.f84557a;
        int i11 = (((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003;
        long j12 = this.f84558b;
        return ((i11 ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003) ^ this.f84559c.hashCode();
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f84557a + ", maxAllowedDelay=" + this.f84558b + ", flags=" + this.f84559c + "}";
    }

    private c(long j11, long j12, Set<f.c> set) {
        this.f84557a = j11;
        this.f84558b = j12;
        this.f84559c = set;
    }
}
