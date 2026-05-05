package kh0;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.security.SecureRandom;
import kh0.n;

/* JADX INFO: loaded from: classes6.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SecureRandom f44681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final eg0.l f44682b = new eg0.l(256);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f44683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f44684d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f44685e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f44686f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f44687g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f44688h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f44689i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f44690j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f44691k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f44692l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f44693m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f44694n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f44695o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f44696p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f44697q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f44698r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f44699s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f44700t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final n f44701u;

    a(int i11, SecureRandom secureRandom) {
        int i12;
        int i13;
        int i14;
        this.f44687g = i11;
        if (i11 != 2) {
            if (i11 == 3) {
                this.f44688h = 6;
                this.f44689i = 5;
                this.f44690j = 4;
                this.f44691k = 49;
                this.f44692l = 196;
                this.f44693m = 524288;
                this.f44694n = 261888;
                this.f44695o = 55;
                this.f44684d = 640;
                this.f44685e = 128;
                this.f44686f = 128;
                i14 = 48;
            } else {
                if (i11 != 5) {
                    throw new IllegalArgumentException("The mode " + i11 + "is not supported by Crystals Dilithium!");
                }
                this.f44688h = 8;
                this.f44689i = 7;
                this.f44690j = 2;
                this.f44691k = 60;
                this.f44692l = R.styleable.AppCompatTheme_windowFixedHeightMajor;
                this.f44693m = 524288;
                this.f44694n = 261888;
                this.f44695o = 75;
                this.f44684d = 640;
                this.f44685e = 128;
                this.f44686f = 96;
                i14 = 64;
            }
            this.f44696p = i14;
        } else {
            this.f44688h = 4;
            this.f44689i = 4;
            this.f44690j = 2;
            this.f44691k = 39;
            this.f44692l = 78;
            this.f44693m = WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT;
            this.f44694n = 95232;
            this.f44695o = 80;
            this.f44684d = 576;
            this.f44685e = 192;
            this.f44686f = 96;
            this.f44696p = 32;
        }
        n.a aVar = new n.a();
        this.f44701u = aVar;
        this.f44681a = secureRandom;
        int i15 = this.f44695o;
        int i16 = this.f44688h;
        int i17 = i15 + i16;
        this.f44683c = i17;
        this.f44697q = (i16 * 320) + 32;
        int i18 = this.f44689i;
        int i19 = this.f44686f;
        this.f44698r = (i18 * i19) + 128 + (i19 * i16) + (i16 * 416);
        this.f44699s = this.f44696p + (i18 * this.f44684d) + i17;
        int i21 = this.f44693m;
        if (i21 == 131072) {
            i12 = aVar.f44732b;
            i13 = i12 + 575;
        } else {
            if (i21 != 524288) {
                throw new RuntimeException("Wrong Dilithium Gamma1!");
            }
            i12 = aVar.f44732b;
            i13 = i12 + 639;
        }
        this.f44700t = i13 / i12;
    }

    protected n a() {
        return this.f44701u;
    }

    byte[] b(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6) {
        k kVar = new k(this);
        j jVar = new j(this);
        i iVar = new i(this);
        i iVar2 = new i(this);
        i iVar3 = new i(this);
        g.c(iVar3, jVar, iVar, bArr6, bArr4, bArr5, this);
        kVar.a(bArr);
        j jVar2 = new j(this);
        jVar.a(jVar2);
        jVar2.c();
        kVar.b(iVar2, jVar2);
        iVar2.f();
        iVar2.d();
        iVar2.a(iVar);
        iVar2.b();
        iVar2.e(iVar3);
        return g.a(iVar2, this);
    }

    byte[][] c(byte[] bArr) {
        byte[] bArr2 = new byte[128];
        byte[] bArr3 = new byte[64];
        byte[] bArr4 = new byte[32];
        byte[] bArr5 = new byte[64];
        byte[] bArr6 = new byte[32];
        k kVar = new k(this);
        j jVar = new j(this);
        i iVar = new i(this);
        i iVar2 = new i(this);
        i iVar3 = new i(this);
        this.f44682b.update(bArr, 0, 32);
        this.f44682b.b((byte) this.f44688h);
        this.f44682b.b((byte) this.f44689i);
        this.f44682b.e(bArr2, 0, 128);
        System.arraycopy(bArr2, 0, bArr4, 0, 32);
        System.arraycopy(bArr2, 32, bArr5, 0, 64);
        System.arraycopy(bArr2, 96, bArr6, 0, 32);
        kVar.a(bArr4);
        jVar.e(bArr5, (short) 0);
        iVar.g(bArr5, (short) this.f44689i);
        j jVar2 = new j(this);
        jVar.a(jVar2);
        jVar2.c();
        kVar.b(iVar2, jVar2);
        iVar2.f();
        iVar2.d();
        iVar2.a(iVar);
        iVar2.b();
        iVar2.e(iVar3);
        byte[] bArrA = g.a(iVar2, this);
        this.f44682b.update(bArr4, 0, 32);
        this.f44682b.update(bArrA, 0, bArrA.length);
        this.f44682b.e(bArr3, 0, 64);
        byte[][] bArrB = g.b(bArr4, bArr3, bArr6, iVar3, jVar, iVar, this);
        return new byte[][]{bArrB[0], bArrB[1], bArrB[2], bArrB[3], bArrB[4], bArrB[5], bArrA, bArr};
    }

    int d() {
        return this.f44697q;
    }

    int e() {
        return this.f44690j;
    }

    int f() {
        return this.f44688h;
    }

    int g() {
        return this.f44689i;
    }

    int h() {
        return this.f44686f;
    }
}
