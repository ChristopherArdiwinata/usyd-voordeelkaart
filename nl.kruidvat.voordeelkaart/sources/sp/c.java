package sp;

/* JADX INFO: compiled from: LogEventDropped.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f69280c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f69281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f69282b;

    /* JADX INFO: compiled from: LogEventDropped.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f69283a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b f69284b = b.REASON_UNKNOWN;

        a() {
        }

        public c a() {
            return new c(this.f69283a, this.f69284b);
        }

        public a b(long j11) {
            this.f69283a = j11;
            return this;
        }

        public a c(b bVar) {
            this.f69284b = bVar;
            return this;
        }
    }

    /* JADX INFO: compiled from: LogEventDropped.java */
    public enum b implements jv.c {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);

        private final int number_;

        b(int i11) {
            this.number_ = i11;
        }

        @Override // jv.c
        public int getNumber() {
            return this.number_;
        }
    }

    c(long j11, b bVar) {
        this.f69281a = j11;
        this.f69282b = bVar;
    }

    public static a c() {
        return new a();
    }

    @jv.d(tag = 1)
    public long a() {
        return this.f69281a;
    }

    @jv.d(tag = 3)
    public b b() {
        return this.f69282b;
    }
}
