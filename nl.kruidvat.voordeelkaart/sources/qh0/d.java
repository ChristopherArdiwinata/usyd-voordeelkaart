package qh0;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes6.dex */
class d {
    private short[][][] A;
    private short[][][] B;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j f63220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f f63221c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f63223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f63224f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f63225g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte[] f63226h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte[] f63227i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private short[][] f63228j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private short[][] f63229k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private short[][] f63230l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private short[][] f63231m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private short[][] f63232n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private short[][][] f63233o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private short[][][] f63234p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private short[][][] f63235q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private short[][][] f63236r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private short[][][] f63237s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private short[][][] f63238t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private short[][][] f63239u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private short[][][] f63240v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private short[][][] f63241w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private short[][][] f63242x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private short[][][] f63243y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private short[][][] f63244z;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    a f63222d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SecureRandom f63219a = null;

    public d(f fVar, byte[] bArr, byte[] bArr2) {
        this.f63221c = fVar;
        this.f63220b = fVar.i();
        this.f63227i = bArr;
        this.f63226h = bArr2;
        this.f63223e = this.f63221c.h();
        this.f63224f = this.f63221c.f();
        this.f63225g = this.f63221c.g();
    }

    private void a() {
        this.f63233o = i.b(this.f63240v);
        this.f63234p = new short[this.f63224f][][];
        for (int i11 = 0; i11 < this.f63224f; i11++) {
            this.f63234p[i11] = this.f63222d.b(this.f63240v[i11]);
            short[][][] sArr = this.f63234p;
            sArr[i11] = this.f63222d.c(sArr[i11], this.f63229k);
            short[][][] sArr2 = this.f63234p;
            sArr2[i11] = this.f63222d.a(sArr2[i11], this.f63241w[i11]);
        }
        int i12 = this.f63225g;
        this.f63236r = new short[i12][][];
        this.f63237s = new short[i12][][];
        this.f63238t = new short[i12][][];
        this.f63239u = new short[i12][][];
        this.f63235q = i.b(this.f63242x);
        for (int i13 = 0; i13 < this.f63225g; i13++) {
            short[][] sArrB = this.f63222d.b(this.f63242x[i13]);
            this.f63236r[i13] = this.f63222d.c(sArrB, this.f63229k);
            short[][][] sArr3 = this.f63236r;
            sArr3[i13] = this.f63222d.a(sArr3[i13], this.f63243y[i13]);
            this.f63237s[i13] = this.f63222d.c(sArrB, this.f63232n);
            short[][] sArrC = this.f63222d.c(this.f63243y[i13], this.f63231m);
            short[][][] sArr4 = this.f63237s;
            sArr4[i13] = this.f63222d.a(sArr4[i13], sArrC);
            short[][][] sArr5 = this.f63237s;
            sArr5[i13] = this.f63222d.a(sArr5[i13], this.f63244z[i13]);
            short[][] sArrA = this.f63222d.a(this.f63222d.c(this.f63242x[i13], this.f63229k), this.f63243y[i13]);
            short[][] sArrF = this.f63222d.f(this.f63229k);
            this.f63238t[i13] = this.f63222d.c(sArrF, sArrA);
            short[][][] sArr6 = this.f63238t;
            sArr6[i13] = this.f63222d.a(sArr6[i13], this.A[i13]);
            short[][][] sArr7 = this.f63238t;
            sArr7[i13] = this.f63222d.e(sArr7[i13]);
            this.f63239u[i13] = this.f63222d.c(sArrF, this.f63237s[i13]);
            a aVar = this.f63222d;
            short[][] sArrC2 = aVar.c(aVar.f(this.f63243y[i13]), this.f63232n);
            short[][][] sArr8 = this.f63239u;
            sArr8[i13] = this.f63222d.a(sArr8[i13], sArrC2);
            short[][] sArrC3 = this.f63222d.c(this.f63222d.b(this.A[i13]), this.f63231m);
            short[][][] sArr9 = this.f63239u;
            sArr9[i13] = this.f63222d.a(sArr9[i13], sArrC3);
            short[][][] sArr10 = this.f63239u;
            sArr10[i13] = this.f63222d.a(sArr10[i13], this.B[i13]);
        }
    }

    private void b() {
        this.f63232n = this.f63222d.a(this.f63222d.c(this.f63229k, this.f63231m), this.f63230l);
    }

    private void c() {
        c cVar = new c(this.f63226h, this.f63221c.a());
        c cVar2 = new c(this.f63227i, this.f63221c.a());
        f(cVar);
        b();
        e(cVar2);
        this.f63240v = this.f63222d.d(this.f63228j, this.f63242x, this.f63240v);
        this.f63241w = this.f63222d.d(this.f63228j, this.f63243y, this.f63241w);
        a();
    }

    private void e(SecureRandom secureRandom) {
        int i11 = this.f63224f;
        int i12 = this.f63223e;
        this.f63240v = i.c(secureRandom, i11, i12, i12, true);
        int i13 = this.f63224f;
        this.f63241w = i.c(secureRandom, i13, this.f63223e, i13, false);
        int i14 = this.f63225g;
        int i15 = this.f63223e;
        this.f63242x = i.c(secureRandom, i14, i15, i15, true);
        this.f63243y = i.c(secureRandom, this.f63225g, this.f63223e, this.f63224f, false);
        int i16 = this.f63225g;
        this.f63244z = i.c(secureRandom, i16, this.f63223e, i16, false);
        int i17 = this.f63225g;
        int i18 = this.f63224f;
        this.A = i.c(secureRandom, i17, i18, i18, true);
        int i19 = this.f63225g;
        this.B = i.c(secureRandom, i19, this.f63224f, i19, false);
    }

    private void f(SecureRandom secureRandom) {
        this.f63228j = i.d(secureRandom, this.f63224f, this.f63225g);
        this.f63229k = i.d(secureRandom, this.f63223e, this.f63224f);
        this.f63230l = i.d(secureRandom, this.f63223e, this.f63225g);
        this.f63231m = i.d(secureRandom, this.f63224f, this.f63225g);
    }

    g d() {
        this.f63226h = ti0.a.f(this.f63226h);
        this.f63227i = ti0.a.f(this.f63227i);
        c();
        return new g(this.f63221c, this.f63226h, this.f63228j, this.f63229k, this.f63231m, this.f63232n, this.f63233o, this.f63234p, this.f63235q, this.f63236r, this.f63237s, this.f63238t, this.f63239u, null);
    }
}
