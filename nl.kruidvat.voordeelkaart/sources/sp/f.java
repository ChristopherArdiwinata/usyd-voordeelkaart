package sp;

/* JADX INFO: compiled from: TimeWindow.java */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f f69295c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f69296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f69297b;

    /* JADX INFO: compiled from: TimeWindow.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f69298a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f69299b = 0;

        a() {
        }

        public f a() {
            return new f(this.f69298a, this.f69299b);
        }

        public a b(long j11) {
            this.f69299b = j11;
            return this;
        }

        public a c(long j11) {
            this.f69298a = j11;
            return this;
        }
    }

    f(long j11, long j12) {
        this.f69296a = j11;
        this.f69297b = j12;
    }

    public static a c() {
        return new a();
    }

    @jv.d(tag = 2)
    public long a() {
        return this.f69297b;
    }

    @jv.d(tag = 1)
    public long b() {
        return this.f69296a;
    }
}
