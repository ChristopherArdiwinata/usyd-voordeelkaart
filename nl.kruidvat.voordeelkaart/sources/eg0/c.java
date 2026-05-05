package eg0;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c implements cg0.j {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final long[] f26484p = {4794697086780616226L, 8158064640168781261L, -5349999486874862801L, -1606136188198331460L, 4131703408338449720L, 6480981068601479193L, -7908458776815382629L, -6116909921290321640L, -2880145864133508542L, 1334009975649890238L, 2608012711638119052L, 6128411473006802146L, 8268148722764581231L, -9160688886553864527L, -7215885187991268811L, -4495734319001033068L, -1973867731355612462L, -1171420211273849373L, 1135362057144423861L, 2597628984639134821L, 3308224258029322869L, 5365058923640841347L, 6679025012923562964L, 8573033837759648693L, -7476448914759557205L, -6327057829258317296L, -5763719355590565569L, -4658551843659510044L, -4116276920077217854L, -3051310485924567259L, 489312712824947311L, 1452737877330783856L, 2861767655752347644L, 3322285676063803686L, 5560940570517711597L, 5996557281743188959L, 7280758554555802590L, 8532644243296465576L, -9096487096722542874L, -7894198246740708037L, -6719396339535248540L, -6333637450476146687L, -4446306890439682159L, -4076793802049405392L, -3345356375505022440L, -2983346525034927856L, -860691631967231958L, 1182934255886127544L, 1847814050463011016L, 2177327727835720531L, 2830643537854262169L, 3796741975233480872L, 4115178125766777443L, 5681478168544905931L, 6601373596472566643L, 7507060721942968483L, 8399075790359081724L, 8693463985226723168L, -8878714635349349518L, -8302665154208450068L, -8016688836872298968L, -6606660893046293015L, -4685533653050689259L, -4147400797238176981L, -3880063495543823972L, -3348786107499101689L, -1523767162380948706L, -757361751448694408L, 500013540394364858L, 748580250866718886L, 1242879168328830382L, 1977374033974150939L, 2944078676154940804L, 3659926193048069267L, 4368137639120453308L, 4836135668995329356L, 5532061633213252278L, 6448918945643986474L, 6902733635092675308L, 7801388544844847127L};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final cg0.e f26485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f26486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f26487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f26488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f26489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected long f26490f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected long f26491g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected long f26492h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected long f26493i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected long f26494j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected long f26495k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected long f26496l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected long f26497m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long[] f26498n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f26499o;

    protected c() {
        this(cg0.e.ANY);
    }

    private long f(long j11, long j12, long j13) {
        return ((~j11) & j13) ^ (j12 & j11);
    }

    private long g(long j11, long j12, long j13) {
        return ((j11 & j13) ^ (j11 & j12)) ^ (j12 & j13);
    }

    private long h(long j11) {
        return (j11 >>> 7) ^ (((j11 << 63) | (j11 >>> 1)) ^ ((j11 << 56) | (j11 >>> 8)));
    }

    private long i(long j11) {
        return (j11 >>> 6) ^ (((j11 << 45) | (j11 >>> 19)) ^ ((j11 << 3) | (j11 >>> 61)));
    }

    private long j(long j11) {
        return ((j11 >>> 39) | (j11 << 25)) ^ (((j11 << 36) | (j11 >>> 28)) ^ ((j11 << 30) | (j11 >>> 34)));
    }

    private long k(long j11) {
        return ((j11 >>> 41) | (j11 << 23)) ^ (((j11 << 50) | (j11 >>> 14)) ^ ((j11 << 46) | (j11 >>> 18)));
    }

    private void l() {
        long j11 = this.f26488d;
        if (j11 > 2305843009213693951L) {
            this.f26489e += j11 >>> 61;
            this.f26488d = j11 & 2305843009213693951L;
        }
    }

    @Override // cg0.j
    public void b(byte b11) {
        byte[] bArr = this.f26486b;
        int i11 = this.f26487c;
        int i12 = i11 + 1;
        this.f26487c = i12;
        bArr[i11] = b11;
        if (i12 == bArr.length) {
            p(bArr, 0);
            this.f26487c = 0;
        }
        this.f26488d++;
    }

    public void m() {
        l();
        long j11 = this.f26488d << 3;
        long j12 = this.f26489e;
        byte b11 = -128;
        while (true) {
            b(b11);
            if (this.f26487c == 0) {
                o(j11, j12);
                n();
                return;
            }
            b11 = 0;
        }
    }

    protected void n() {
        l();
        for (int i11 = 16; i11 <= 79; i11++) {
            long[] jArr = this.f26498n;
            long jI = i(jArr[i11 - 2]);
            long[] jArr2 = this.f26498n;
            jArr[i11] = jI + jArr2[i11 - 7] + h(jArr2[i11 - 15]) + this.f26498n[i11 - 16];
        }
        long j11 = this.f26490f;
        long j12 = this.f26491g;
        long j13 = this.f26492h;
        long j14 = this.f26493i;
        long j15 = this.f26494j;
        long j16 = j14;
        long j17 = this.f26495k;
        int i12 = 0;
        int i13 = 0;
        long j18 = j13;
        long j19 = this.f26496l;
        long j21 = this.f26497m;
        long j22 = j11;
        long j23 = j15;
        long j24 = j12;
        while (i12 < 10) {
            long j25 = j17;
            long j26 = j23;
            long j27 = j19;
            long jK = k(j23) + f(j23, j25, j19);
            long[] jArr3 = f26484p;
            int i14 = i13 + 1;
            long j28 = j21 + jK + jArr3[i13] + this.f26498n[i13];
            long j29 = j16 + j28;
            long j31 = j22;
            long j32 = j24;
            long j33 = j18;
            long j34 = j28 + j(j22) + g(j31, j32, j33);
            int i15 = i13 + 2;
            long jK2 = j27 + k(j29) + f(j29, j26, j25) + jArr3[i14] + this.f26498n[i14];
            long j35 = j33 + jK2;
            long j36 = jK2 + j(j34) + g(j34, j31, j32);
            int i16 = i13 + 3;
            long jK3 = j25 + k(j35) + f(j35, j29, j26) + jArr3[i15] + this.f26498n[i15];
            long j37 = j32 + jK3;
            long j38 = jK3 + j(j36) + g(j36, j34, j31);
            int i17 = i13 + 4;
            long jK4 = j26 + k(j37) + f(j37, j35, j29) + jArr3[i16] + this.f26498n[i16];
            long j39 = j31 + jK4;
            long j41 = jK4 + j(j38) + g(j38, j36, j34);
            int i18 = i13 + 5;
            long jK5 = j29 + k(j39) + f(j39, j37, j35) + jArr3[i17] + this.f26498n[i17];
            long j42 = j34 + jK5;
            long j43 = jK5 + j(j41) + g(j41, j38, j36);
            int i19 = i13 + 6;
            long jK6 = j35 + k(j42) + f(j42, j39, j37) + jArr3[i18] + this.f26498n[i18];
            long j44 = j36 + jK6;
            long j45 = jK6 + j(j43) + g(j43, j41, j38);
            int i21 = i13 + 7;
            long jK7 = j37 + k(j44) + f(j44, j42, j39) + jArr3[i19] + this.f26498n[i19];
            long j46 = j38 + jK7;
            long j47 = jK7 + j(j45) + g(j45, j43, j41);
            i13 += 8;
            long jK8 = j39 + k(j46) + f(j46, j44, j42) + jArr3[i21] + this.f26498n[i21];
            long j48 = j41 + jK8;
            j22 = jK8 + j(j47) + g(j47, j45, j43);
            i12++;
            j24 = j47;
            j23 = j48;
            j18 = j45;
            j21 = j42;
            j17 = j46;
            j19 = j44;
            j16 = j43;
        }
        this.f26490f += j22;
        this.f26491g += j24;
        this.f26492h += j18;
        this.f26493i += j16;
        this.f26494j += j23;
        this.f26495k += j17;
        this.f26496l += j19;
        this.f26497m += j21;
        this.f26499o = 0;
        for (int i22 = 0; i22 < 16; i22++) {
            this.f26498n[i22] = 0;
        }
    }

    protected void o(long j11, long j12) {
        if (this.f26499o > 14) {
            n();
        }
        long[] jArr = this.f26498n;
        jArr[14] = j12;
        jArr[15] = j11;
    }

    protected void p(byte[] bArr, int i11) {
        this.f26498n[this.f26499o] = ti0.g.b(bArr, i11);
        int i12 = this.f26499o + 1;
        this.f26499o = i12;
        if (i12 == 16) {
            n();
        }
    }

    @Override // cg0.j
    public void reset() {
        this.f26488d = 0L;
        this.f26489e = 0L;
        int i11 = 0;
        this.f26487c = 0;
        int i12 = 0;
        while (true) {
            byte[] bArr = this.f26486b;
            if (i12 >= bArr.length) {
                break;
            }
            bArr[i12] = 0;
            i12++;
        }
        this.f26499o = 0;
        while (true) {
            long[] jArr = this.f26498n;
            if (i11 == jArr.length) {
                return;
            }
            jArr[i11] = 0;
            i11++;
        }
    }

    @Override // cg0.j
    public void update(byte[] bArr, int i11, int i12) {
        while (this.f26487c != 0 && i12 > 0) {
            b(bArr[i11]);
            i11++;
            i12--;
        }
        while (i12 >= this.f26486b.length) {
            p(bArr, i11);
            byte[] bArr2 = this.f26486b;
            i11 += bArr2.length;
            i12 -= bArr2.length;
            this.f26488d += (long) bArr2.length;
        }
        while (i12 > 0) {
            b(bArr[i11]);
            i11++;
            i12--;
        }
    }

    protected c(cg0.e eVar) {
        this.f26486b = new byte[8];
        this.f26498n = new long[80];
        this.f26485a = eVar;
        this.f26487c = 0;
        reset();
    }
}
