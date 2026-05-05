package sh0;

/* JADX INFO: loaded from: classes6.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f69173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f69174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f69175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f69150d = new e("sha2-128f", new a(16, 16, 22, 6, 33, 66), 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f69151e = new e("sha2-128s", new a(16, 16, 7, 12, 14, 63), 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f69152f = new e("sha2-192f", new a(24, 16, 22, 8, 33, 66), 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e f69153g = new e("sha2-192s", new a(24, 16, 7, 14, 17, 63), 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e f69154h = new e("sha2-256f", new a(32, 16, 17, 9, 35, 68), 0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e f69155i = new e("sha2-256s", new a(32, 16, 8, 14, 22, 64), 0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e f69156j = new e("shake-128f", new b(16, 16, 22, 6, 33, 66), 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final e f69157k = new e("shake-128s", new b(16, 16, 7, 12, 14, 63), 0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final e f69158l = new e("shake-192f", new b(24, 16, 22, 8, 33, 66), 0);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final e f69159m = new e("shake-192s", new b(24, 16, 7, 14, 17, 63), 0);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final e f69160n = new e("shake-256f", new b(32, 16, 17, 9, 35, 68), 0);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final e f69161o = new e("shake-256s", new b(32, 16, 8, 14, 22, 64), 0);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final e f69162p = new e("sha2-128f-with-sha256", new a(16, 16, 22, 6, 33, 66), 1);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final e f69163q = new e("sha2-128s-with-sha256", new a(16, 16, 7, 12, 14, 63), 1);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final e f69164r = new e("sha2-192f-with-sha512", new a(24, 16, 22, 8, 33, 66), 2);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final e f69165s = new e("sha2-192s-with-sha512", new a(24, 16, 7, 14, 17, 63), 2);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final e f69166t = new e("sha2-256f-with-sha512", new a(32, 16, 17, 9, 35, 68), 2);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final e f69167u = new e("sha2-256s-with-sha512", new a(32, 16, 8, 14, 22, 64), 2);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final e f69168v = new e("shake-128f-with-shake128", new b(16, 16, 22, 6, 33, 66), 3);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final e f69169w = new e("shake-128s-with-shake128", new b(16, 16, 7, 12, 14, 63), 3);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final e f69170x = new e("shake-192f-with-shake256", new b(24, 16, 22, 8, 33, 66), 4);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final e f69171y = new e("shake-192s-with-shake256", new b(24, 16, 7, 14, 17, 63), 4);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final e f69172z = new e("shake-256f-with-shake256", new b(32, 16, 17, 9, 35, 68), 4);
    public static final e A = new e("shake-256s-with-shake256", new b(32, 16, 8, 14, 22, 64), 4);

    private static class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f69176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f69177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f69178c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f69179d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f69180e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f69181f;

        public a(int i11, int i12, int i13, int i14, int i15, int i16) {
            this.f69176a = i11;
            this.f69177b = i12;
            this.f69178c = i13;
            this.f69179d = i14;
            this.f69180e = i15;
            this.f69181f = i16;
        }

        @Override // sh0.c
        public int a() {
            return this.f69176a;
        }
    }

    private static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f69182a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f69183b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f69184c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f69185d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f69186e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f69187f;

        public b(int i11, int i12, int i13, int i14, int i15, int i16) {
            this.f69182a = i11;
            this.f69183b = i12;
            this.f69184c = i13;
            this.f69185d = i14;
            this.f69186e = i15;
            this.f69187f = i16;
        }

        @Override // sh0.c
        public int a() {
            return this.f69182a;
        }
    }

    private e(String str, c cVar, int i11) {
        this.f69173a = str;
        this.f69174b = cVar;
        this.f69175c = i11;
    }

    public int a() {
        return this.f69174b.a();
    }
}
