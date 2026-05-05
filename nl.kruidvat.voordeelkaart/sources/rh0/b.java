package rh0;

import rh0.g;

/* JADX INFO: loaded from: classes6.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f65847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f65848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f65849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f65850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f65851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f65852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f65853g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f65854h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f65855i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f65856j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f65857k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f65858l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f65859m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f65860n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f65861o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f65862p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f65863q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f65864r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final h f65865s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final a f65866t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f65867u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected final boolean f65868v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected final g f65869w;

    public b(int i11, int i12, boolean z11, boolean z12) {
        int i13;
        this.f65862p = i12;
        this.f65867u = z11;
        this.f65868v = z12;
        this.f65847a = i11;
        if (i11 == 2) {
            this.f65848b = 10;
            this.f65849c = 3;
        } else {
            if (i11 == 3) {
                this.f65848b = 8;
                i13 = 4;
            } else {
                i13 = 6;
                this.f65848b = 6;
            }
            this.f65849c = i13;
        }
        this.f65869w = z11 ? new g.a() : new g.b();
        if (z12) {
            this.f65851e = 12;
            this.f65850d = 64;
        } else {
            this.f65851e = 13;
            this.f65850d = (this.f65848b * 256) / 8;
        }
        int i14 = this.f65851e;
        int i15 = (i14 * 256) / 8;
        this.f65852f = i15;
        int i16 = i15 * i11;
        this.f65853g = i16;
        this.f65854h = 320;
        int i17 = i11 * 320;
        this.f65855i = i17;
        int i18 = this.f65849c;
        int i19 = (i18 * 256) / 8;
        this.f65856j = i19;
        int i21 = i17 + 32;
        this.f65857k = i21;
        this.f65858l = i16;
        this.f65859m = i21;
        this.f65860n = i16 + i21 + 64;
        this.f65861o = i17 + i19;
        this.f65863q = 1 << (i14 - 11);
        this.f65864r = (256 - (1 << (9 - i18))) + (1 << (i14 - 11));
        this.f65865s = new h(this);
        this.f65866t = new a(this);
    }

    public int a() {
        return 10;
    }

    public int b() {
        return this.f65849c;
    }

    public int c() {
        return 32;
    }

    public int d() {
        return this.f65847a;
    }

    public int e() {
        return 256;
    }

    public int f() {
        return this.f65852f;
    }

    public h g() {
        return this.f65865s;
    }
}
