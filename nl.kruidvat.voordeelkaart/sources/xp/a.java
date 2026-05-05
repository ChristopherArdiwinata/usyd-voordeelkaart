package xp;

import xp.e;

/* JADX INFO: compiled from: AutoValue_EventStoreConfig.java */
/* JADX INFO: loaded from: classes4.dex */
final class a extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f87713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f87714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f87715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f87716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f87717f;

    /* JADX INFO: compiled from: AutoValue_EventStoreConfig.java */
    static final class b extends e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f87718a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f87719b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f87720c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f87721d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f87722e;

        b() {
        }

        @Override // xp.e.a
        e a() {
            String str = "";
            if (this.f87718a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.f87719b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f87720c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f87721d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f87722e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new a(this.f87718a.longValue(), this.f87719b.intValue(), this.f87720c.intValue(), this.f87721d.longValue(), this.f87722e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // xp.e.a
        e.a b(int i11) {
            this.f87720c = Integer.valueOf(i11);
            return this;
        }

        @Override // xp.e.a
        e.a c(long j11) {
            this.f87721d = Long.valueOf(j11);
            return this;
        }

        @Override // xp.e.a
        e.a d(int i11) {
            this.f87719b = Integer.valueOf(i11);
            return this;
        }

        @Override // xp.e.a
        e.a e(int i11) {
            this.f87722e = Integer.valueOf(i11);
            return this;
        }

        @Override // xp.e.a
        e.a f(long j11) {
            this.f87718a = Long.valueOf(j11);
            return this;
        }
    }

    @Override // xp.e
    int b() {
        return this.f87715d;
    }

    @Override // xp.e
    long c() {
        return this.f87716e;
    }

    @Override // xp.e
    int d() {
        return this.f87714c;
    }

    @Override // xp.e
    int e() {
        return this.f87717f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f87713b == eVar.f() && this.f87714c == eVar.d() && this.f87715d == eVar.b() && this.f87716e == eVar.c() && this.f87717f == eVar.e()) {
                return true;
            }
        }
        return false;
    }

    @Override // xp.e
    long f() {
        return this.f87713b;
    }

    public int hashCode() {
        long j11 = this.f87713b;
        int i11 = (((((((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003) ^ this.f87714c) * 1000003) ^ this.f87715d) * 1000003;
        long j12 = this.f87716e;
        return ((i11 ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003) ^ this.f87717f;
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f87713b + ", loadBatchSize=" + this.f87714c + ", criticalSectionEnterTimeoutMs=" + this.f87715d + ", eventCleanUpAge=" + this.f87716e + ", maxBlobByteSizePerRow=" + this.f87717f + "}";
    }

    private a(long j11, int i11, int i12, long j12, int i13) {
        this.f87713b = j11;
        this.f87714c = i11;
        this.f87715d = i12;
        this.f87716e = j12;
        this.f87717f = i13;
    }
}
