package eg0;

/* JADX INFO: loaded from: classes6.dex */
public class d extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f26500e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f26501f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f26502g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f26503h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f26504i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f26505j;

    public d() {
        this(cg0.e.ANY);
    }

    private int j(int i11, int i12, int i13) {
        return ((~i11) & i13) | (i12 & i11);
    }

    private int k(int i11, int i12, int i13) {
        return (i11 & i13) | (i12 & (~i13));
    }

    private int l(int i11, int i12, int i13) {
        return (i11 ^ i12) ^ i13;
    }

    private int m(int i11, int i12, int i13) {
        return (i11 | (~i13)) ^ i12;
    }

    private int n(int i11, int i12) {
        return (i11 >>> (32 - i12)) | (i11 << i12);
    }

    @Override // cg0.j
    public int a(byte[] bArr, int i11) {
        f();
        ti0.g.d(this.f26500e, bArr, i11);
        ti0.g.d(this.f26501f, bArr, i11 + 4);
        ti0.g.d(this.f26502g, bArr, i11 + 8);
        ti0.g.d(this.f26503h, bArr, i11 + 12);
        reset();
        return 16;
    }

    @Override // cg0.j
    public String c() {
        return "MD5";
    }

    @Override // cg0.j
    public int d() {
        return 16;
    }

    @Override // eg0.a
    protected void g() {
        int i11 = this.f26500e;
        int i12 = this.f26501f;
        int i13 = this.f26502g;
        int i14 = this.f26503h;
        int iN = n(((i11 + j(i12, i13, i14)) + this.f26504i[0]) - 680876936, 7) + i12;
        int iN2 = n(((i14 + j(iN, i12, i13)) + this.f26504i[1]) - 389564586, 12) + iN;
        int iN3 = n(i13 + j(iN2, iN, i12) + this.f26504i[2] + 606105819, 17) + iN2;
        int iN4 = n(((i12 + j(iN3, iN2, iN)) + this.f26504i[3]) - 1044525330, 22) + iN3;
        int iN5 = n(((iN + j(iN4, iN3, iN2)) + this.f26504i[4]) - 176418897, 7) + iN4;
        int iN6 = n(iN2 + j(iN5, iN4, iN3) + this.f26504i[5] + 1200080426, 12) + iN5;
        int iN7 = n(((iN3 + j(iN6, iN5, iN4)) + this.f26504i[6]) - 1473231341, 17) + iN6;
        int iN8 = n(((iN4 + j(iN7, iN6, iN5)) + this.f26504i[7]) - 45705983, 22) + iN7;
        int iN9 = n(iN5 + j(iN8, iN7, iN6) + this.f26504i[8] + 1770035416, 7) + iN8;
        int iN10 = n(((iN6 + j(iN9, iN8, iN7)) + this.f26504i[9]) - 1958414417, 12) + iN9;
        int iN11 = n(((iN7 + j(iN10, iN9, iN8)) + this.f26504i[10]) - 42063, 17) + iN10;
        int iN12 = n(((iN8 + j(iN11, iN10, iN9)) + this.f26504i[11]) - 1990404162, 22) + iN11;
        int iN13 = n(iN9 + j(iN12, iN11, iN10) + this.f26504i[12] + 1804603682, 7) + iN12;
        int iN14 = n(((iN10 + j(iN13, iN12, iN11)) + this.f26504i[13]) - 40341101, 12) + iN13;
        int iN15 = n(((iN11 + j(iN14, iN13, iN12)) + this.f26504i[14]) - 1502002290, 17) + iN14;
        int iN16 = n(iN12 + j(iN15, iN14, iN13) + this.f26504i[15] + 1236535329, 22) + iN15;
        int iN17 = n(((iN13 + k(iN16, iN15, iN14)) + this.f26504i[1]) - 165796510, 5) + iN16;
        int iN18 = n(((iN14 + k(iN17, iN16, iN15)) + this.f26504i[6]) - 1069501632, 9) + iN17;
        int iN19 = n(iN15 + k(iN18, iN17, iN16) + this.f26504i[11] + 643717713, 14) + iN18;
        int iN20 = n(((iN16 + k(iN19, iN18, iN17)) + this.f26504i[0]) - 373897302, 20) + iN19;
        int iN21 = n(((iN17 + k(iN20, iN19, iN18)) + this.f26504i[5]) - 701558691, 5) + iN20;
        int iN22 = n(iN18 + k(iN21, iN20, iN19) + this.f26504i[10] + 38016083, 9) + iN21;
        int iN23 = n(((iN19 + k(iN22, iN21, iN20)) + this.f26504i[15]) - 660478335, 14) + iN22;
        int iN24 = n(((iN20 + k(iN23, iN22, iN21)) + this.f26504i[4]) - 405537848, 20) + iN23;
        int iN25 = n(iN21 + k(iN24, iN23, iN22) + this.f26504i[9] + 568446438, 5) + iN24;
        int iN26 = n(((iN22 + k(iN25, iN24, iN23)) + this.f26504i[14]) - 1019803690, 9) + iN25;
        int iN27 = n(((iN23 + k(iN26, iN25, iN24)) + this.f26504i[3]) - 187363961, 14) + iN26;
        int iN28 = n(iN24 + k(iN27, iN26, iN25) + this.f26504i[8] + 1163531501, 20) + iN27;
        int iN29 = n(((iN25 + k(iN28, iN27, iN26)) + this.f26504i[13]) - 1444681467, 5) + iN28;
        int iN30 = n(((iN26 + k(iN29, iN28, iN27)) + this.f26504i[2]) - 51403784, 9) + iN29;
        int iN31 = n(iN27 + k(iN30, iN29, iN28) + this.f26504i[7] + 1735328473, 14) + iN30;
        int iN32 = n(((iN28 + k(iN31, iN30, iN29)) + this.f26504i[12]) - 1926607734, 20) + iN31;
        int iN33 = n(((iN29 + l(iN32, iN31, iN30)) + this.f26504i[5]) - 378558, 4) + iN32;
        int iN34 = n(((iN30 + l(iN33, iN32, iN31)) + this.f26504i[8]) - 2022574463, 11) + iN33;
        int iN35 = n(iN31 + l(iN34, iN33, iN32) + this.f26504i[11] + 1839030562, 16) + iN34;
        int iN36 = n(((iN32 + l(iN35, iN34, iN33)) + this.f26504i[14]) - 35309556, 23) + iN35;
        int iN37 = n(((iN33 + l(iN36, iN35, iN34)) + this.f26504i[1]) - 1530992060, 4) + iN36;
        int iN38 = n(iN34 + l(iN37, iN36, iN35) + this.f26504i[4] + 1272893353, 11) + iN37;
        int iN39 = n(((iN35 + l(iN38, iN37, iN36)) + this.f26504i[7]) - 155497632, 16) + iN38;
        int iN40 = n(((iN36 + l(iN39, iN38, iN37)) + this.f26504i[10]) - 1094730640, 23) + iN39;
        int iN41 = n(iN37 + l(iN40, iN39, iN38) + this.f26504i[13] + 681279174, 4) + iN40;
        int iN42 = n(((iN38 + l(iN41, iN40, iN39)) + this.f26504i[0]) - 358537222, 11) + iN41;
        int iN43 = n(((iN39 + l(iN42, iN41, iN40)) + this.f26504i[3]) - 722521979, 16) + iN42;
        int iN44 = n(iN40 + l(iN43, iN42, iN41) + this.f26504i[6] + 76029189, 23) + iN43;
        int iN45 = n(((iN41 + l(iN44, iN43, iN42)) + this.f26504i[9]) - 640364487, 4) + iN44;
        int iN46 = n(((iN42 + l(iN45, iN44, iN43)) + this.f26504i[12]) - 421815835, 11) + iN45;
        int iN47 = n(iN43 + l(iN46, iN45, iN44) + this.f26504i[15] + 530742520, 16) + iN46;
        int iN48 = n(((iN44 + l(iN47, iN46, iN45)) + this.f26504i[2]) - 995338651, 23) + iN47;
        int iN49 = n(((iN45 + m(iN48, iN47, iN46)) + this.f26504i[0]) - 198630844, 6) + iN48;
        int iN50 = n(iN46 + m(iN49, iN48, iN47) + this.f26504i[7] + 1126891415, 10) + iN49;
        int iN51 = n(((iN47 + m(iN50, iN49, iN48)) + this.f26504i[14]) - 1416354905, 15) + iN50;
        int iN52 = n(((iN48 + m(iN51, iN50, iN49)) + this.f26504i[5]) - 57434055, 21) + iN51;
        int iN53 = n(iN49 + m(iN52, iN51, iN50) + this.f26504i[12] + 1700485571, 6) + iN52;
        int iN54 = n(((iN50 + m(iN53, iN52, iN51)) + this.f26504i[3]) - 1894986606, 10) + iN53;
        int iN55 = n(((iN51 + m(iN54, iN53, iN52)) + this.f26504i[10]) - 1051523, 15) + iN54;
        int iN56 = n(((iN52 + m(iN55, iN54, iN53)) + this.f26504i[1]) - 2054922799, 21) + iN55;
        int iN57 = n(iN53 + m(iN56, iN55, iN54) + this.f26504i[8] + 1873313359, 6) + iN56;
        int iN58 = n(((iN54 + m(iN57, iN56, iN55)) + this.f26504i[15]) - 30611744, 10) + iN57;
        int iN59 = n(((iN55 + m(iN58, iN57, iN56)) + this.f26504i[6]) - 1560198380, 15) + iN58;
        int iN60 = n(iN56 + m(iN59, iN58, iN57) + this.f26504i[13] + 1309151649, 21) + iN59;
        int iN61 = n(((iN57 + m(iN60, iN59, iN58)) + this.f26504i[4]) - 145523070, 6) + iN60;
        int iN62 = n(((iN58 + m(iN61, iN60, iN59)) + this.f26504i[11]) - 1120210379, 10) + iN61;
        int iN63 = n(iN59 + m(iN62, iN61, iN60) + this.f26504i[2] + 718787259, 15) + iN62;
        int iN64 = n(((iN60 + m(iN63, iN62, iN61)) + this.f26504i[9]) - 343485551, 21) + iN63;
        this.f26500e += iN61;
        this.f26501f += iN64;
        this.f26502g += iN63;
        this.f26503h += iN62;
        this.f26505j = 0;
        int i15 = 0;
        while (true) {
            int[] iArr = this.f26504i;
            if (i15 == iArr.length) {
                return;
            }
            iArr[i15] = 0;
            i15++;
        }
    }

    @Override // eg0.a
    protected void h(long j11) {
        if (this.f26505j > 14) {
            g();
        }
        int[] iArr = this.f26504i;
        iArr[14] = (int) j11;
        iArr[15] = (int) (j11 >>> 32);
    }

    @Override // eg0.a
    protected void i(byte[] bArr, int i11) {
        int[] iArr = this.f26504i;
        int i12 = this.f26505j;
        this.f26505j = i12 + 1;
        iArr[i12] = ti0.g.e(bArr, i11);
        if (this.f26505j == 16) {
            g();
        }
    }

    @Override // eg0.a, cg0.j
    public void reset() {
        super.reset();
        this.f26500e = 1732584193;
        this.f26501f = -271733879;
        this.f26502g = -1732584194;
        this.f26503h = 271733878;
        this.f26505j = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f26504i;
            if (i11 == iArr.length) {
                return;
            }
            iArr[i11] = 0;
            i11++;
        }
    }

    public d(cg0.e eVar) {
        super(eVar);
        this.f26504i = new int[16];
        cg0.h.a(m.a(this, 64, eVar));
        reset();
    }
}
