package lh0;

import lh0.l;

/* JADX INFO: loaded from: classes6.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f48399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f48400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f48401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f48402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f48403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f48404f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f48405g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f48406h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f48407i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f48408j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f48409k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f48410l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f48411m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f48412n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f48413o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f48414p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f48415q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final l f48416r;

    public b(int i11) {
        int i12;
        this.f48400b = i11;
        if (i11 == 2) {
            this.f48404f = 3;
        } else {
            if (i11 != 3) {
                if (i11 != 4) {
                    throw new IllegalArgumentException("K: " + i11 + " is not supported for Crystals Kyber");
                }
                this.f48404f = 2;
                this.f48402d = 160;
                i12 = i11 * 352;
                this.f48403e = i12;
                this.f48415q = 32;
                int i13 = i11 * 384;
                this.f48401c = i13;
                int i14 = i13 + 32;
                this.f48405g = i14;
                this.f48406h = i13;
                int i15 = this.f48403e + this.f48402d;
                this.f48407i = i15;
                this.f48408j = i14;
                int i16 = i13 + i14 + 64;
                this.f48409k = i16;
                this.f48410l = i15;
                this.f48411m = 32;
                this.f48412n = i16;
                this.f48413o = i14;
                this.f48414p = i15;
                this.f48416r = new l.a();
                this.f48399a = new c(this);
            }
            this.f48404f = 2;
        }
        this.f48402d = 128;
        i12 = i11 * 320;
        this.f48403e = i12;
        this.f48415q = 32;
        int i132 = i11 * 384;
        this.f48401c = i132;
        int i142 = i132 + 32;
        this.f48405g = i142;
        this.f48406h = i132;
        int i152 = this.f48403e + this.f48402d;
        this.f48407i = i152;
        this.f48408j = i142;
        int i162 = i132 + i142 + 64;
        this.f48409k = i162;
        this.f48410l = i152;
        this.f48411m = 32;
        this.f48412n = i162;
        this.f48413o = i142;
        this.f48414p = i152;
        this.f48416r = new l.a();
        this.f48399a = new c(this);
    }

    public static int c() {
        return 2;
    }

    public byte[][] a(byte[] bArr, byte[] bArr2) {
        byte[][] bArrA = this.f48399a.a(bArr);
        int i11 = this.f48406h;
        byte[] bArr3 = new byte[i11];
        System.arraycopy(bArrA[1], 0, bArr3, 0, i11);
        byte[] bArr4 = new byte[32];
        this.f48416r.b(bArr4, bArrA[0], 0);
        int i12 = this.f48405g;
        byte[] bArr5 = new byte[i12];
        System.arraycopy(bArrA[0], 0, bArr5, 0, i12);
        int i13 = i12 - 32;
        return new byte[][]{ti0.a.m(bArr5, 0, i13), ti0.a.m(bArr5, i13, i12), bArr3, bArr4, bArr2, ti0.a.h(bArr, bArr2)};
    }

    public int b() {
        return this.f48404f;
    }

    public int d() {
        return this.f48407i;
    }

    public int e() {
        return this.f48405g;
    }

    public int f() {
        return this.f48406h;
    }

    public int g() {
        return this.f48400b;
    }

    public int h() {
        return this.f48402d;
    }

    public int i() {
        return this.f48401c;
    }

    public int j() {
        return this.f48403e;
    }

    public int k() {
        return this.f48408j;
    }

    public l l() {
        return this.f48416r;
    }
}
