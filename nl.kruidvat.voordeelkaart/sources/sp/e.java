package sp;

/* JADX INFO: compiled from: StorageMetrics.java */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final e f69290c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f69291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f69292b;

    /* JADX INFO: compiled from: StorageMetrics.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f69293a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f69294b = 0;

        a() {
        }

        public e a() {
            return new e(this.f69293a, this.f69294b);
        }

        public a b(long j11) {
            this.f69293a = j11;
            return this;
        }

        public a c(long j11) {
            this.f69294b = j11;
            return this;
        }
    }

    e(long j11, long j12) {
        this.f69291a = j11;
        this.f69292b = j12;
    }

    public static a c() {
        return new a();
    }

    @jv.d(tag = 1)
    public long a() {
        return this.f69291a;
    }

    @jv.d(tag = 2)
    public long b() {
        return this.f69292b;
    }
}
