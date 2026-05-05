package xh0;

import xh0.j;

/* JADX INFO: loaded from: classes6.dex */
final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f87498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f87499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f87500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f87501d;

    k(m mVar) {
        if (mVar == null) {
            throw new NullPointerException("params == null");
        }
        this.f87498a = mVar;
        int iC = mVar.c();
        this.f87499b = new h(mVar.b(), iC);
        this.f87500c = new byte[iC];
        this.f87501d = new byte[iC];
    }

    private byte[] a(byte[] bArr, int i11, int i12, j jVar) {
        int iC = this.f87498a.c();
        if (bArr == null) {
            throw new NullPointerException("startHash == null");
        }
        if (bArr.length != iC) {
            throw new IllegalArgumentException("startHash needs to be " + iC + "bytes");
        }
        if (jVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        if (jVar.d() == null) {
            throw new NullPointerException("otsHashAddress byte array == null");
        }
        int i13 = i11 + i12;
        if (i13 > this.f87498a.d() - 1) {
            throw new IllegalArgumentException("max chain length must not be greater than w");
        }
        if (i12 == 0) {
            return bArr;
        }
        byte[] bArrA = a(bArr, i11, i12 - 1, jVar);
        j jVar2 = (j) new j.b().g(jVar.b()).h(jVar.c()).p(jVar.g()).n(jVar.e()).o(i13 - 1).f(0).l();
        byte[] bArrC = this.f87499b.c(this.f87501d, jVar2.d());
        byte[] bArrC2 = this.f87499b.c(this.f87501d, ((j) new j.b().g(jVar2.b()).h(jVar2.c()).p(jVar2.g()).n(jVar2.e()).o(jVar2.f()).f(1).l()).d());
        byte[] bArr2 = new byte[iC];
        for (int i14 = 0; i14 < iC; i14++) {
            bArr2[i14] = (byte) (bArrA[i14] ^ bArrC2[i14]);
        }
        return this.f87499b.a(bArrC, bArr2);
    }

    private byte[] b(int i11) {
        if (i11 < 0 || i11 >= this.f87498a.a()) {
            throw new IllegalArgumentException("index out of bounds");
        }
        return this.f87499b.c(this.f87500c, a0.q(i11, 32));
    }

    protected h c() {
        return this.f87499b;
    }

    protected m d() {
        return this.f87498a;
    }

    n e(j jVar) {
        if (jVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        byte[][] bArr = new byte[this.f87498a.a()][];
        for (int i11 = 0; i11 < this.f87498a.a(); i11++) {
            jVar = (j) new j.b().g(jVar.b()).h(jVar.c()).p(jVar.g()).n(i11).o(jVar.f()).f(jVar.a()).l();
            bArr[i11] = a(b(i11), 0, this.f87498a.d() - 1, jVar);
        }
        return new n(this.f87498a, bArr);
    }

    protected byte[] f() {
        return ti0.a.f(this.f87501d);
    }

    protected byte[] g(byte[] bArr, j jVar) {
        return this.f87499b.c(bArr, ((j) new j.b().g(jVar.b()).h(jVar.c()).p(jVar.g()).l()).d());
    }

    void h(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            throw new NullPointerException("secretKeySeed == null");
        }
        if (bArr.length != this.f87498a.c()) {
            throw new IllegalArgumentException("size of secretKeySeed needs to be equal to size of digest");
        }
        if (bArr2 == null) {
            throw new NullPointerException("publicSeed == null");
        }
        if (bArr2.length != this.f87498a.c()) {
            throw new IllegalArgumentException("size of publicSeed needs to be equal to size of digest");
        }
        this.f87500c = bArr;
        this.f87501d = bArr2;
    }
}
