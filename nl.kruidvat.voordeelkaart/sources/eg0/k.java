package eg0;

/* JADX INFO: loaded from: classes6.dex */
public class k extends c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f26535q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f26536r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f26537s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f26538t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f26539u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f26540v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f26541w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f26542x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f26543y;

    public k(int i11) {
        this(i11, cg0.e.ANY);
    }

    private static void r(int i11, byte[] bArr, int i12, int i13) {
        int iMin = Math.min(4, i13);
        while (true) {
            iMin--;
            if (iMin < 0) {
                return;
            } else {
                bArr[i12 + iMin] = (byte) (i11 >>> ((3 - iMin) * 8));
            }
        }
    }

    private static void s(long j11, byte[] bArr, int i11, int i12) {
        if (i12 > 0) {
            r((int) (j11 >>> 32), bArr, i11, i12);
            if (i12 > 4) {
                r((int) (j11 & 4294967295L), bArr, i11 + 4, i12 - 4);
            }
        }
    }

    private void t(int i11) {
        this.f26490f = -3482333909917012819L;
        this.f26491g = 2216346199247487646L;
        this.f26492h = -7364697282686394994L;
        this.f26493i = 65953792586715988L;
        this.f26494j = -816286391624063116L;
        this.f26495k = 4512832404995164602L;
        this.f26496l = -5033199132376557362L;
        this.f26497m = -124578254951840548L;
        b((byte) 83);
        b((byte) 72);
        b((byte) 65);
        b((byte) 45);
        b((byte) 53);
        b((byte) 49);
        b((byte) 50);
        b((byte) 47);
        if (i11 <= 100) {
            if (i11 > 10) {
            }
            b((byte) (i11 + 48));
            m();
            this.f26536r = this.f26490f;
            this.f26537s = this.f26491g;
            this.f26538t = this.f26492h;
            this.f26539u = this.f26493i;
            this.f26540v = this.f26494j;
            this.f26541w = this.f26495k;
            this.f26542x = this.f26496l;
            this.f26543y = this.f26497m;
        }
        b((byte) ((i11 / 100) + 48));
        i11 %= 100;
        b((byte) ((i11 / 10) + 48));
        i11 %= 10;
        b((byte) (i11 + 48));
        m();
        this.f26536r = this.f26490f;
        this.f26537s = this.f26491g;
        this.f26538t = this.f26492h;
        this.f26539u = this.f26493i;
        this.f26540v = this.f26494j;
        this.f26541w = this.f26495k;
        this.f26542x = this.f26496l;
        this.f26543y = this.f26497m;
    }

    @Override // cg0.j
    public int a(byte[] bArr, int i11) {
        m();
        s(this.f26490f, bArr, i11, this.f26535q);
        s(this.f26491g, bArr, i11 + 8, this.f26535q - 8);
        s(this.f26492h, bArr, i11 + 16, this.f26535q - 16);
        s(this.f26493i, bArr, i11 + 24, this.f26535q - 24);
        s(this.f26494j, bArr, i11 + 32, this.f26535q - 32);
        s(this.f26495k, bArr, i11 + 40, this.f26535q - 40);
        s(this.f26496l, bArr, i11 + 48, this.f26535q - 48);
        s(this.f26497m, bArr, i11 + 56, this.f26535q - 56);
        reset();
        return this.f26535q;
    }

    @Override // cg0.j
    public String c() {
        return "SHA-512/" + Integer.toString(this.f26535q * 8);
    }

    @Override // cg0.j
    public int d() {
        return this.f26535q;
    }

    protected cg0.d q() {
        return m.a(this, d() * 8, this.f26485a);
    }

    @Override // eg0.c, cg0.j
    public void reset() {
        super.reset();
        this.f26490f = this.f26536r;
        this.f26491g = this.f26537s;
        this.f26492h = this.f26538t;
        this.f26493i = this.f26539u;
        this.f26494j = this.f26540v;
        this.f26495k = this.f26541w;
        this.f26496l = this.f26542x;
        this.f26497m = this.f26543y;
    }

    public k(int i11, cg0.e eVar) {
        if (i11 >= 512) {
            throw new IllegalArgumentException("bitLength cannot be >= 512");
        }
        if (i11 % 8 != 0) {
            throw new IllegalArgumentException("bitLength needs to be a multiple of 8");
        }
        if (i11 == 384) {
            throw new IllegalArgumentException("bitLength cannot be 384 use SHA384 instead");
        }
        this.f26535q = i11 / 8;
        cg0.h.a(q());
        t(this.f26535q * 8);
        reset();
    }
}
