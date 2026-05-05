package gh0;

import cg0.p;

/* JADX INFO: loaded from: classes6.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f32437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f32438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f32439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f32440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f32441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f32442f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f32443g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final short[] f32444h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f32445i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f32446j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f32447k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f32448l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f32449m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f32450n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f32451o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f32452p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f32453q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f32454r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f32455s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f32456t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p f32457u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final c f32458v;

    public a(int i11, int i12, int i13, short[] sArr, p pVar, c cVar) {
        this.f32439c = i11;
        this.f32437a = i12;
        this.f32438b = 1 << i12;
        this.f32440d = i13;
        int i14 = i13 * 64;
        this.f32445i = i14;
        this.f32446j = i14;
        this.f32447k = i14;
        this.f32448l = i14;
        this.f32449m = i14;
        this.f32450n = i14;
        this.f32451o = i14 / 8;
        this.f32452p = i14 / 8;
        int i15 = i14 / 8;
        this.f32453q = i15;
        this.f32454r = i14 / 8;
        int i16 = i14 / 8;
        this.f32455s = i16;
        this.f32456t = i14 / 8;
        int i17 = ((i12 * i11) * 8) / 8;
        this.f32443g = ((i12 * 64) / 8) + i17;
        int i18 = i17 + 16;
        this.f32442f = i18;
        this.f32441e = i15 + i18 + (i11 * 16) + i16;
        this.f32444h = sArr;
        this.f32457u = pVar;
        this.f32458v = cVar;
    }
}
