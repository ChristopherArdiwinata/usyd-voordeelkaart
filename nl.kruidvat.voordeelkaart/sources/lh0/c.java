package lh0;

/* JADX INFO: loaded from: classes6.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f48417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f48418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f48419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f48420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f48421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f48422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f48423g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private l f48424h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f48425i;

    public c(b bVar) {
        this.f48417a = bVar;
        this.f48418b = bVar.g();
        this.f48419c = bVar.k();
        this.f48420d = bVar.i();
        this.f48421e = bVar.d();
        this.f48422f = bVar.j();
        this.f48423g = bVar.h();
        l lVarL = bVar.l();
        this.f48424h = lVarL;
        int i11 = lVarL.f48454a;
        this.f48425i = (i11 + 472) / i11;
    }

    private static int e(i iVar, int i11, int i12, byte[] bArr, int i13) {
        int i14 = 0;
        int i15 = 0;
        while (i14 < i12) {
            int i16 = i15 + 3;
            if (i16 > i13) {
                break;
            }
            short s11 = (short) (bArr[i15] & 255);
            byte b11 = bArr[i15 + 1];
            short s12 = (short) ((s11 | (((short) (b11 & 255)) << 8)) & 4095);
            short s13 = (short) (((((short) (bArr[i15 + 2] & 255)) << 4) | (((short) (b11 & 255)) >> 4)) & 4095);
            if (s12 < 3329) {
                iVar.j(i11 + i14, s12);
                i14++;
            }
            if (i14 < i12 && s13 < 3329) {
                iVar.j(i11 + i14, s13);
                i14++;
            }
            i15 = i16;
        }
        return i14;
    }

    byte[][] a(byte[] bArr) {
        j jVar = new j(this.f48417a);
        j jVar2 = new j(this.f48417a);
        j jVar3 = new j(this.f48417a);
        byte[] bArr2 = new byte[64];
        this.f48424h.a(bArr2, ti0.a.a(bArr, (byte) this.f48418b));
        byte[] bArr3 = new byte[32];
        byte[] bArr4 = new byte[32];
        System.arraycopy(bArr2, 0, bArr3, 0, 32);
        System.arraycopy(bArr2, 32, bArr4, 0, 32);
        j[] jVarArr = new j[this.f48418b];
        for (int i11 = 0; i11 < this.f48418b; i11++) {
            jVarArr[i11] = new j(this.f48417a);
        }
        b(jVarArr, bArr3, false);
        byte b11 = 0;
        for (int i12 = 0; i12 < this.f48418b; i12++) {
            jVar.b(i12).g(bArr4, b11);
            b11 = (byte) (b11 + 1);
        }
        for (int i13 = 0; i13 < this.f48418b; i13++) {
            jVar3.b(i13).g(bArr4, b11);
            b11 = (byte) (b11 + 1);
        }
        jVar.d();
        jVar3.d();
        for (int i14 = 0; i14 < this.f48418b; i14++) {
            j.c(jVar2.b(i14), jVarArr[i14], jVar, this.f48417a);
            jVar2.b(i14).d();
        }
        jVar2.a(jVar3);
        jVar2.e();
        return new byte[][]{c(jVar2, bArr3), d(jVar)};
    }

    public void b(j[] jVarArr, byte[] bArr, boolean z11) {
        byte b11;
        byte b12;
        byte[] bArr2 = new byte[(this.f48425i * this.f48424h.f48454a) + 2];
        for (int i11 = 0; i11 < this.f48418b; i11++) {
            for (int i12 = 0; i12 < this.f48418b; i12++) {
                l lVar = this.f48424h;
                if (z11) {
                    b11 = (byte) i11;
                    b12 = (byte) i12;
                } else {
                    b11 = (byte) i12;
                    b12 = (byte) i11;
                }
                lVar.d(bArr, b11, b12);
                l lVar2 = this.f48424h;
                lVar2.e(bArr2, 0, lVar2.f48454a * this.f48425i);
                int i13 = this.f48425i * this.f48424h.f48454a;
                int iE = e(jVarArr[i11].b(i12), 0, 256, bArr2, i13);
                while (iE < 256) {
                    int i14 = i13 % 3;
                    for (int i15 = 0; i15 < i14; i15++) {
                        bArr2[i15] = bArr2[(i13 - i14) + i15];
                    }
                    l lVar3 = this.f48424h;
                    lVar3.e(bArr2, i14, lVar3.f48454a * 2);
                    i13 = this.f48424h.f48454a + i14;
                    iE += e(jVarArr[i11].b(i12), iE, 256 - iE, bArr2, i13);
                }
            }
        }
    }

    public byte[] c(j jVar, byte[] bArr) {
        byte[] bArr2 = new byte[this.f48419c];
        System.arraycopy(jVar.f(), 0, bArr2, 0, this.f48420d);
        System.arraycopy(bArr, 0, bArr2, this.f48420d, 32);
        return bArr2;
    }

    public byte[] d(j jVar) {
        return jVar.f();
    }
}
