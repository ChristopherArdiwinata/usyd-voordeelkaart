package eg0;

/* JADX INFO: loaded from: classes6.dex */
public class e extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f26506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f26507f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f26508g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f26509h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f26510i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f26511j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f26512k;

    public e() {
        this(cg0.e.ANY);
    }

    private int k(int i11, int i12, int i13) {
        return ((~i11) & i13) | (i12 & i11);
    }

    private int l(int i11, int i12, int i13) {
        return (i11 & (i12 | i13)) | (i12 & i13);
    }

    private int m(int i11, int i12, int i13) {
        return (i11 ^ i12) ^ i13;
    }

    @Override // cg0.j
    public int a(byte[] bArr, int i11) {
        f();
        ti0.g.c(this.f26506e, bArr, i11);
        ti0.g.c(this.f26507f, bArr, i11 + 4);
        ti0.g.c(this.f26508g, bArr, i11 + 8);
        ti0.g.c(this.f26509h, bArr, i11 + 12);
        ti0.g.c(this.f26510i, bArr, i11 + 16);
        reset();
        return 20;
    }

    @Override // cg0.j
    public String c() {
        return "SHA-1";
    }

    @Override // cg0.j
    public int d() {
        return 20;
    }

    @Override // eg0.a
    protected void g() {
        for (int i11 = 16; i11 < 80; i11++) {
            int[] iArr = this.f26511j;
            int i12 = ((iArr[i11 - 3] ^ iArr[i11 - 8]) ^ iArr[i11 - 14]) ^ iArr[i11 - 16];
            iArr[i11] = (i12 >>> 31) | (i12 << 1);
        }
        int iM = this.f26506e;
        int iM2 = this.f26507f;
        int i13 = this.f26508g;
        int i14 = this.f26509h;
        int i15 = this.f26510i;
        int i16 = 0;
        for (int i17 = 0; i17 < 4; i17++) {
            int iK = i15 + ((iM << 5) | (iM >>> 27)) + k(iM2, i13, i14) + this.f26511j[i16] + 1518500249;
            int i18 = (iM2 >>> 2) | (iM2 << 30);
            int iK2 = i14 + ((iK << 5) | (iK >>> 27)) + k(iM, i18, i13) + this.f26511j[i16 + 1] + 1518500249;
            int i19 = (iM >>> 2) | (iM << 30);
            int iK3 = i13 + ((iK2 << 5) | (iK2 >>> 27)) + k(iK, i19, i18) + this.f26511j[i16 + 2] + 1518500249;
            i15 = (iK >>> 2) | (iK << 30);
            int i21 = i16 + 4;
            iM2 = i18 + ((iK3 << 5) | (iK3 >>> 27)) + k(iK2, i15, i19) + this.f26511j[i16 + 3] + 1518500249;
            i14 = (iK2 >>> 2) | (iK2 << 30);
            i16 += 5;
            iM = i19 + ((iM2 << 5) | (iM2 >>> 27)) + k(iK3, i14, i15) + this.f26511j[i21] + 1518500249;
            i13 = (iK3 >>> 2) | (iK3 << 30);
        }
        for (int i22 = 0; i22 < 4; i22++) {
            int iM3 = i15 + ((iM << 5) | (iM >>> 27)) + m(iM2, i13, i14) + this.f26511j[i16] + 1859775393;
            int i23 = (iM2 >>> 2) | (iM2 << 30);
            int iM4 = i14 + ((iM3 << 5) | (iM3 >>> 27)) + m(iM, i23, i13) + this.f26511j[i16 + 1] + 1859775393;
            int i24 = (iM >>> 2) | (iM << 30);
            int iM5 = i13 + ((iM4 << 5) | (iM4 >>> 27)) + m(iM3, i24, i23) + this.f26511j[i16 + 2] + 1859775393;
            i15 = (iM3 >>> 2) | (iM3 << 30);
            int i25 = i16 + 4;
            iM2 = i23 + ((iM5 << 5) | (iM5 >>> 27)) + m(iM4, i15, i24) + this.f26511j[i16 + 3] + 1859775393;
            i14 = (iM4 >>> 2) | (iM4 << 30);
            i16 += 5;
            iM = i24 + ((iM2 << 5) | (iM2 >>> 27)) + m(iM5, i14, i15) + this.f26511j[i25] + 1859775393;
            i13 = (iM5 >>> 2) | (iM5 << 30);
        }
        for (int i26 = 0; i26 < 4; i26++) {
            int iL = i15 + (((((iM << 5) | (iM >>> 27)) + l(iM2, i13, i14)) + this.f26511j[i16]) - 1894007588);
            int iL2 = i14 + (((((iL << 5) | (iL >>> 27)) + l(iM, r2, i13)) + this.f26511j[i16 + 1]) - 1894007588);
            int iL3 = i13 + (((((iL2 << 5) | (iL2 >>> 27)) + l(iL, r1, r2)) + this.f26511j[i16 + 2]) - 1894007588);
            i15 = (iL >>> 2) | (iL << 30);
            int i27 = i16 + 4;
            iM2 = ((iM2 >>> 2) | (iM2 << 30)) + (((((iL3 << 5) | (iL3 >>> 27)) + l(iL2, i15, r1)) + this.f26511j[i16 + 3]) - 1894007588);
            i14 = (iL2 >>> 2) | (iL2 << 30);
            i16 += 5;
            iM = ((iM >>> 2) | (iM << 30)) + (((((iM2 << 5) | (iM2 >>> 27)) + l(iL3, i14, i15)) + this.f26511j[i27]) - 1894007588);
            i13 = (iL3 >>> 2) | (iL3 << 30);
        }
        for (int i28 = 0; i28 <= 3; i28++) {
            int iM6 = i15 + (((((iM << 5) | (iM >>> 27)) + m(iM2, i13, i14)) + this.f26511j[i16]) - 899497514);
            int iM7 = i14 + (((((iM6 << 5) | (iM6 >>> 27)) + m(iM, r2, i13)) + this.f26511j[i16 + 1]) - 899497514);
            int iM8 = i13 + (((((iM7 << 5) | (iM7 >>> 27)) + m(iM6, r1, r2)) + this.f26511j[i16 + 2]) - 899497514);
            i15 = (iM6 >>> 2) | (iM6 << 30);
            int i29 = i16 + 4;
            iM2 = ((iM2 >>> 2) | (iM2 << 30)) + (((((iM8 << 5) | (iM8 >>> 27)) + m(iM7, i15, r1)) + this.f26511j[i16 + 3]) - 899497514);
            i14 = (iM7 >>> 2) | (iM7 << 30);
            i16 += 5;
            iM = ((iM >>> 2) | (iM << 30)) + (((((iM2 << 5) | (iM2 >>> 27)) + m(iM8, i14, i15)) + this.f26511j[i29]) - 899497514);
            i13 = (iM8 >>> 2) | (iM8 << 30);
        }
        this.f26506e += iM;
        this.f26507f += iM2;
        this.f26508g += i13;
        this.f26509h += i14;
        this.f26510i += i15;
        this.f26512k = 0;
        for (int i31 = 0; i31 < 16; i31++) {
            this.f26511j[i31] = 0;
        }
    }

    @Override // eg0.a
    protected void h(long j11) {
        if (this.f26512k > 14) {
            g();
        }
        int[] iArr = this.f26511j;
        iArr[14] = (int) (j11 >>> 32);
        iArr[15] = (int) j11;
    }

    @Override // eg0.a
    protected void i(byte[] bArr, int i11) {
        this.f26511j[this.f26512k] = ti0.g.a(bArr, i11);
        int i12 = this.f26512k + 1;
        this.f26512k = i12;
        if (i12 == 16) {
            g();
        }
    }

    protected cg0.d j() {
        return m.a(this, 128, this.f26472a);
    }

    @Override // eg0.a, cg0.j
    public void reset() {
        super.reset();
        this.f26506e = 1732584193;
        this.f26507f = -271733879;
        this.f26508g = -1732584194;
        this.f26509h = 271733878;
        this.f26510i = -1009589776;
        this.f26512k = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f26511j;
            if (i11 == iArr.length) {
                return;
            }
            iArr[i11] = 0;
            i11++;
        }
    }

    public e(cg0.e eVar) {
        super(eVar);
        this.f26511j = new int[80];
        cg0.h.a(j());
        reset();
    }
}
