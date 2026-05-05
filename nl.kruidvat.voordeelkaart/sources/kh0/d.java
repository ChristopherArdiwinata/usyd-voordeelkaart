package kh0;

/* JADX INFO: loaded from: classes6.dex */
public class d extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final byte[] f44712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final byte[] f44713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final byte[] f44714e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final byte[] f44715f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final byte[] f44716g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final byte[] f44717h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final byte[] f44718i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final byte[] f44719j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f44720k;

    public d(c cVar, byte[] bArr, e eVar) {
        super(true, cVar);
        a aVarA = cVar.a(null);
        if (bArr.length == 32) {
            byte[][] bArrC = aVarA.c(bArr);
            this.f44712c = bArrC[0];
            this.f44713d = bArrC[1];
            this.f44714e = bArrC[2];
            this.f44715f = bArrC[3];
            this.f44716g = bArrC[4];
            this.f44717h = bArrC[5];
            this.f44718i = bArrC[6];
            this.f44719j = bArrC[7];
        } else {
            byte[] bArrM = ti0.a.m(bArr, 0, 32);
            this.f44712c = bArrM;
            byte[] bArrM2 = ti0.a.m(bArr, 32, 64);
            this.f44713d = bArrM2;
            byte[] bArrM3 = ti0.a.m(bArr, 64, 128);
            this.f44714e = bArrM3;
            int iG = (aVarA.g() * aVarA.h()) + 128;
            byte[] bArrM4 = ti0.a.m(bArr, 128, iG);
            this.f44715f = bArrM4;
            int iF = (aVarA.f() * aVarA.h()) + iG;
            byte[] bArrM5 = ti0.a.m(bArr, iG, iF);
            this.f44716g = bArrM5;
            byte[] bArrM6 = ti0.a.m(bArr, iF, (aVarA.f() * 416) + iF);
            this.f44717h = bArrM6;
            this.f44718i = aVarA.b(bArrM, bArrM2, bArrM3, bArrM4, bArrM5, bArrM6);
            this.f44719j = null;
        }
        if (eVar != null && !ti0.a.k(this.f44718i, eVar.d())) {
            throw new IllegalArgumentException("passed in public key does not match private values");
        }
        this.f44720k = this.f44719j != null ? 0 : 2;
    }

    public int c() {
        return this.f44720k;
    }

    public byte[] d() {
        return ti0.a.f(this.f44719j);
    }

    public byte[] getEncoded() {
        return ti0.a.j(new byte[][]{this.f44712c, this.f44713d, this.f44714e, this.f44715f, this.f44716g, this.f44717h});
    }
}
