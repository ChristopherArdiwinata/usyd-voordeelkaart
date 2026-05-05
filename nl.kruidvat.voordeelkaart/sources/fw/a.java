package fw;

/* JADX INFO: compiled from: MessagingClientEvent.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final a f30718p = new C0426a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f30719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f30720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f30721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f30722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f30723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f30724f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f30725g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f30726h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f30727i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f30728j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f30729k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b f30730l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f30731m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f30732n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f30733o;

    /* JADX INFO: renamed from: fw.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MessagingClientEvent.java */
    public static final class C0426a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f30734a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f30735b = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f30736c = "";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f30737d = c.UNKNOWN;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d f30738e = d.UNKNOWN_OS;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f30739f = "";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f30740g = "";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f30741h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f30742i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f30743j = "";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f30744k = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private b f30745l = b.UNKNOWN_EVENT;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private String f30746m = "";

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private long f30747n = 0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private String f30748o = "";

        C0426a() {
        }

        public a a() {
            return new a(this.f30734a, this.f30735b, this.f30736c, this.f30737d, this.f30738e, this.f30739f, this.f30740g, this.f30741h, this.f30742i, this.f30743j, this.f30744k, this.f30745l, this.f30746m, this.f30747n, this.f30748o);
        }

        public C0426a b(String str) {
            this.f30746m = str;
            return this;
        }

        public C0426a c(String str) {
            this.f30740g = str;
            return this;
        }

        public C0426a d(String str) {
            this.f30748o = str;
            return this;
        }

        public C0426a e(b bVar) {
            this.f30745l = bVar;
            return this;
        }

        public C0426a f(String str) {
            this.f30736c = str;
            return this;
        }

        public C0426a g(String str) {
            this.f30735b = str;
            return this;
        }

        public C0426a h(c cVar) {
            this.f30737d = cVar;
            return this;
        }

        public C0426a i(String str) {
            this.f30739f = str;
            return this;
        }

        public C0426a j(int i11) {
            this.f30741h = i11;
            return this;
        }

        public C0426a k(long j11) {
            this.f30734a = j11;
            return this;
        }

        public C0426a l(d dVar) {
            this.f30738e = dVar;
            return this;
        }

        public C0426a m(String str) {
            this.f30743j = str;
            return this;
        }

        public C0426a n(int i11) {
            this.f30742i = i11;
            return this;
        }
    }

    /* JADX INFO: compiled from: MessagingClientEvent.java */
    public enum b implements jv.c {
        UNKNOWN_EVENT(0),
        MESSAGE_DELIVERED(1),
        MESSAGE_OPEN(2);

        private final int number_;

        b(int i11) {
            this.number_ = i11;
        }

        @Override // jv.c
        public int getNumber() {
            return this.number_;
        }
    }

    /* JADX INFO: compiled from: MessagingClientEvent.java */
    public enum c implements jv.c {
        UNKNOWN(0),
        DATA_MESSAGE(1),
        TOPIC(2),
        DISPLAY_NOTIFICATION(3);

        private final int number_;

        c(int i11) {
            this.number_ = i11;
        }

        @Override // jv.c
        public int getNumber() {
            return this.number_;
        }
    }

    /* JADX INFO: compiled from: MessagingClientEvent.java */
    public enum d implements jv.c {
        UNKNOWN_OS(0),
        ANDROID(1),
        IOS(2),
        WEB(3);

        private final int number_;

        d(int i11) {
            this.number_ = i11;
        }

        @Override // jv.c
        public int getNumber() {
            return this.number_;
        }
    }

    a(long j11, String str, String str2, c cVar, d dVar, String str3, String str4, int i11, int i12, String str5, long j12, b bVar, String str6, long j13, String str7) {
        this.f30719a = j11;
        this.f30720b = str;
        this.f30721c = str2;
        this.f30722d = cVar;
        this.f30723e = dVar;
        this.f30724f = str3;
        this.f30725g = str4;
        this.f30726h = i11;
        this.f30727i = i12;
        this.f30728j = str5;
        this.f30729k = j12;
        this.f30730l = bVar;
        this.f30731m = str6;
        this.f30732n = j13;
        this.f30733o = str7;
    }

    public static C0426a p() {
        return new C0426a();
    }

    @jv.d(tag = 13)
    public String a() {
        return this.f30731m;
    }

    @jv.d(tag = 11)
    public long b() {
        return this.f30729k;
    }

    @jv.d(tag = 14)
    public long c() {
        return this.f30732n;
    }

    @jv.d(tag = 7)
    public String d() {
        return this.f30725g;
    }

    @jv.d(tag = 15)
    public String e() {
        return this.f30733o;
    }

    @jv.d(tag = 12)
    public b f() {
        return this.f30730l;
    }

    @jv.d(tag = 3)
    public String g() {
        return this.f30721c;
    }

    @jv.d(tag = 2)
    public String h() {
        return this.f30720b;
    }

    @jv.d(tag = 4)
    public c i() {
        return this.f30722d;
    }

    @jv.d(tag = 6)
    public String j() {
        return this.f30724f;
    }

    @jv.d(tag = 8)
    public int k() {
        return this.f30726h;
    }

    @jv.d(tag = 1)
    public long l() {
        return this.f30719a;
    }

    @jv.d(tag = 5)
    public d m() {
        return this.f30723e;
    }

    @jv.d(tag = 10)
    public String n() {
        return this.f30728j;
    }

    @jv.d(tag = 9)
    public int o() {
        return this.f30727i;
    }
}
