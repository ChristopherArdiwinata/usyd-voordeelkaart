package eg0;

/* JADX INFO: loaded from: classes6.dex */
public class g extends a implements cg0.l {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final int[] f26524o = {1116352408, 1899447441, -1245643825, -373957723, 961987163, 1508970993, -1841331548, -1424204075, -670586216, 310598401, 607225278, 1426881987, 1925078388, -2132889090, -1680079193, -1046744716, -459576895, -272742522, 264347078, 604807628, 770255983, 1249150122, 1555081692, 1996064986, -1740746414, -1473132947, -1341970488, -1084653625, -958395405, -710438585, 113926993, 338241895, 666307205, 773529912, 1294757372, 1396182291, 1695183700, 1986661051, -2117940946, -1838011259, -1564481375, -1474664885, -1035236496, -949202525, -778901479, -694614492, -200395387, 275423344, 430227734, 506948616, 659060556, 883997877, 958139571, 1322822218, 1537002063, 1747873779, 1955562222, 2024104815, -2067236844, -1933114872, -1866530822, -1538233109, -1090935817, -965641998};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f26525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f26526f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f26527g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f26528h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f26529i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f26530j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f26531k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f26532l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int[] f26533m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f26534n;

    public g() {
        this(cg0.e.ANY);
    }

    private static int j(int i11, int i12, int i13) {
        return ((~i11) & i13) ^ (i12 & i11);
    }

    private static int k(int i11, int i12, int i13) {
        return ((i11 ^ i12) & i13) | (i11 & i12);
    }

    private static int l(int i11) {
        return ((i11 << 10) | (i11 >>> 22)) ^ (((i11 >>> 2) | (i11 << 30)) ^ ((i11 >>> 13) | (i11 << 19)));
    }

    private static int m(int i11) {
        return ((i11 << 7) | (i11 >>> 25)) ^ (((i11 >>> 6) | (i11 << 26)) ^ ((i11 >>> 11) | (i11 << 21)));
    }

    private static int n(int i11) {
        return (i11 >>> 3) ^ (((i11 >>> 7) | (i11 << 25)) ^ ((i11 >>> 18) | (i11 << 14)));
    }

    private static int o(int i11) {
        return (i11 >>> 10) ^ (((i11 >>> 17) | (i11 << 15)) ^ ((i11 >>> 19) | (i11 << 13)));
    }

    public static cg0.l q() {
        return new g();
    }

    @Override // cg0.j
    public int a(byte[] bArr, int i11) {
        f();
        ti0.g.c(this.f26525e, bArr, i11);
        ti0.g.c(this.f26526f, bArr, i11 + 4);
        ti0.g.c(this.f26527g, bArr, i11 + 8);
        ti0.g.c(this.f26528h, bArr, i11 + 12);
        ti0.g.c(this.f26529i, bArr, i11 + 16);
        ti0.g.c(this.f26530j, bArr, i11 + 20);
        ti0.g.c(this.f26531k, bArr, i11 + 24);
        ti0.g.c(this.f26532l, bArr, i11 + 28);
        reset();
        return 32;
    }

    @Override // cg0.j
    public String c() {
        return "SHA-256";
    }

    @Override // cg0.j
    public int d() {
        return 32;
    }

    @Override // eg0.a
    protected void g() {
        for (int i11 = 16; i11 <= 63; i11++) {
            int[] iArr = this.f26533m;
            int iO = o(iArr[i11 - 2]);
            int[] iArr2 = this.f26533m;
            iArr[i11] = iO + iArr2[i11 - 7] + n(iArr2[i11 - 15]) + this.f26533m[i11 - 16];
        }
        int iL = this.f26525e;
        int iL2 = this.f26526f;
        int iL3 = this.f26527g;
        int iL4 = this.f26528h;
        int i12 = this.f26529i;
        int i13 = this.f26530j;
        int i14 = this.f26531k;
        int i15 = this.f26532l;
        int i16 = 0;
        for (int i17 = 0; i17 < 8; i17++) {
            int iM = m(i12) + j(i12, i13, i14);
            int[] iArr3 = f26524o;
            int i18 = i15 + iM + iArr3[i16] + this.f26533m[i16];
            int i19 = iL4 + i18;
            int iL5 = i18 + l(iL) + k(iL, iL2, iL3);
            int i21 = i16 + 1;
            int iM2 = i14 + m(i19) + j(i19, i12, i13) + iArr3[i21] + this.f26533m[i21];
            int i22 = iL3 + iM2;
            int iL6 = iM2 + l(iL5) + k(iL5, iL, iL2);
            int i23 = i16 + 2;
            int iM3 = i13 + m(i22) + j(i22, i19, i12) + iArr3[i23] + this.f26533m[i23];
            int i24 = iL2 + iM3;
            int iL7 = iM3 + l(iL6) + k(iL6, iL5, iL);
            int i25 = i16 + 3;
            int iM4 = i12 + m(i24) + j(i24, i22, i19) + iArr3[i25] + this.f26533m[i25];
            int i26 = iL + iM4;
            int iL8 = iM4 + l(iL7) + k(iL7, iL6, iL5);
            int i27 = i16 + 4;
            int iM5 = i19 + m(i26) + j(i26, i24, i22) + iArr3[i27] + this.f26533m[i27];
            i15 = iL5 + iM5;
            iL4 = iM5 + l(iL8) + k(iL8, iL7, iL6);
            int i28 = i16 + 5;
            int iM6 = i22 + m(i15) + j(i15, i26, i24) + iArr3[i28] + this.f26533m[i28];
            i14 = iL6 + iM6;
            iL3 = iM6 + l(iL4) + k(iL4, iL8, iL7);
            int i29 = i16 + 6;
            int iM7 = i24 + m(i14) + j(i14, i15, i26) + iArr3[i29] + this.f26533m[i29];
            i13 = iL7 + iM7;
            iL2 = iM7 + l(iL3) + k(iL3, iL4, iL8);
            int i31 = i16 + 7;
            int iM8 = i26 + m(i13) + j(i13, i14, i15) + iArr3[i31] + this.f26533m[i31];
            i12 = iL8 + iM8;
            iL = iM8 + l(iL2) + k(iL2, iL3, iL4);
            i16 += 8;
        }
        this.f26525e += iL;
        this.f26526f += iL2;
        this.f26527g += iL3;
        this.f26528h += iL4;
        this.f26529i += i12;
        this.f26530j += i13;
        this.f26531k += i14;
        this.f26532l += i15;
        this.f26534n = 0;
        for (int i32 = 0; i32 < 16; i32++) {
            this.f26533m[i32] = 0;
        }
    }

    @Override // eg0.a
    protected void h(long j11) {
        if (this.f26534n > 14) {
            g();
        }
        int[] iArr = this.f26533m;
        iArr[14] = (int) (j11 >>> 32);
        iArr[15] = (int) j11;
    }

    @Override // eg0.a
    protected void i(byte[] bArr, int i11) {
        this.f26533m[this.f26534n] = ti0.g.a(bArr, i11);
        int i12 = this.f26534n + 1;
        this.f26534n = i12;
        if (i12 == 16) {
            g();
        }
    }

    protected cg0.d p() {
        return m.a(this, 256, this.f26472a);
    }

    @Override // eg0.a, cg0.j
    public void reset() {
        super.reset();
        this.f26525e = 1779033703;
        this.f26526f = -1150833019;
        this.f26527g = 1013904242;
        this.f26528h = -1521486534;
        this.f26529i = 1359893119;
        this.f26530j = -1694144372;
        this.f26531k = 528734635;
        this.f26532l = 1541459225;
        this.f26534n = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f26533m;
            if (i11 == iArr.length) {
                return;
            }
            iArr[i11] = 0;
            i11++;
        }
    }

    public g(cg0.e eVar) {
        super(eVar);
        this.f26533m = new int[64];
        cg0.h.a(p());
        reset();
    }
}
