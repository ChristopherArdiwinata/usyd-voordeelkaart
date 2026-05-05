package lh0;

/* JADX INFO: loaded from: classes6.dex */
class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f48445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f48446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f48447d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private l f48449f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private short[] f48444a = new short[256];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f48448e = b.c();

    public i(b bVar) {
        this.f48445b = bVar;
        this.f48446c = bVar.h();
        this.f48447d = bVar.b();
        this.f48449f = bVar.l();
    }

    public static void b(i iVar, i iVar2, i iVar3) {
        for (int i11 = 0; i11 < 64; i11++) {
            int i12 = i11 * 4;
            short sE = iVar2.e(i12);
            int i13 = i12 + 1;
            short sE2 = iVar2.e(i13);
            short sE3 = iVar3.e(i12);
            short sE4 = iVar3.e(i13);
            short[] sArr = h.f48442a;
            int i14 = i11 + 64;
            h.a(iVar, i12, sE, sE2, sE3, sE4, sArr[i14]);
            int i15 = i12 + 2;
            int i16 = i12 + 3;
            h.a(iVar, i15, iVar2.e(i15), iVar2.e(i16), iVar3.e(i15), iVar3.e(i16), (short) (sArr[i14] * (-1)));
        }
    }

    public void a(i iVar) {
        for (int i11 = 0; i11 < 256; i11++) {
            j(i11, (short) (e(i11) + iVar.e(i11)));
        }
    }

    public void c() {
        for (int i11 = 0; i11 < 256; i11++) {
            j(i11, k.b(e(i11)));
        }
    }

    public void d() {
        for (int i11 = 0; i11 < 256; i11++) {
            j(i11, k.c(e(i11) * 1353));
        }
    }

    public short e(int i11) {
        return this.f48444a[i11];
    }

    public short[] f() {
        return this.f48444a;
    }

    public void g(byte[] bArr, byte b11) {
        byte[] bArr2 = new byte[(this.f48447d * 256) / 4];
        this.f48449f.c(bArr2, bArr, b11);
        a.c(this, bArr2, this.f48447d);
    }

    public void h() {
        k(h.c(f()));
        i();
    }

    public void i() {
        for (int i11 = 0; i11 < 256; i11++) {
            j(i11, k.a(e(i11)));
        }
    }

    public void j(int i11, short s11) {
        this.f48444a[i11] = s11;
    }

    public void k(short[] sArr) {
        this.f48444a = sArr;
    }

    public byte[] l() {
        byte[] bArr = new byte[384];
        c();
        for (int i11 = 0; i11 < 128; i11++) {
            int i12 = i11 * 2;
            short sE = e(i12);
            short sE2 = e(i12 + 1);
            int i13 = i11 * 3;
            bArr[i13] = (byte) sE;
            bArr[i13 + 1] = (byte) ((sE >> 8) | (sE2 << 4));
            bArr[i13 + 2] = (byte) (sE2 >> 4);
        }
        return bArr;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[");
        int i11 = 0;
        while (true) {
            short[] sArr = this.f48444a;
            if (i11 >= sArr.length) {
                stringBuffer.append("]");
                return stringBuffer.toString();
            }
            stringBuffer.append((int) sArr[i11]);
            if (i11 != this.f48444a.length - 1) {
                stringBuffer.append(", ");
            }
            i11++;
        }
    }
}
