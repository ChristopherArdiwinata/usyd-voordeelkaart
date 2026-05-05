package sp;

/* JADX INFO: compiled from: GlobalMetrics.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f69277b = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f69278a;

    /* JADX INFO: compiled from: GlobalMetrics.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f69279a = null;

        a() {
        }

        public b a() {
            return new b(this.f69279a);
        }

        public a b(e eVar) {
            this.f69279a = eVar;
            return this;
        }
    }

    b(e eVar) {
        this.f69278a = eVar;
    }

    public static a b() {
        return new a();
    }

    @jv.d(tag = 1)
    public e a() {
        return this.f69278a;
    }
}
