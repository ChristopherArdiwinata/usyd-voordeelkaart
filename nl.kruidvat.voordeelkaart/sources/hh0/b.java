package hh0;

/* JADX INFO: loaded from: classes6.dex */
class b {
    private int[] C;
    private long E;
    private a F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f35240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f35241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f35242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f35243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f35244e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f35245f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f35246g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f35247h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f35248i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f35249j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f35250k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f35251l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f35255p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f35256q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f35257r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f35258s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f35259t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f35260u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f35261v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f35262w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f35263x;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f35252m = 40;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte f35253n = 3;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private byte f35254o = 4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f35264y = 5;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f35265z = 4;
    private int A = 16;
    private int B = 2;
    private int D = 64;

    public b(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i21, int i22, int[] iArr) {
        this.f35240a = i11;
        this.f35243d = i14;
        this.f35244e = i16;
        this.f35245f = i17;
        this.f35246g = i18;
        this.f35247h = i19;
        this.f35241b = i12;
        this.f35242c = i13;
        int i23 = i12 * i13;
        this.f35256q = i23;
        this.C = iArr;
        this.f35248i = i15;
        this.f35249j = i21;
        this.f35250k = i22;
        this.f35251l = (int) Math.ceil(i13 / 128);
        this.f35255p = g.b(i11);
        this.f35258s = i14;
        this.f35257r = g.a(i11);
        this.f35259t = g.b(i14);
        this.f35260u = g.b(i12);
        this.f35261v = g.a(i23);
        this.f35262w = g.b(i23);
        this.f35263x = g.b(i12);
        long j11 = (1 << ((int) (((long) i11) % 64))) - 1;
        this.E = j11;
        this.F = new a(this.f35257r, i11, j11);
    }
}
