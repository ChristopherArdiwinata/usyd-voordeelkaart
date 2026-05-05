package eg0;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a implements cg0.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final cg0.e f26472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f26473b = new byte[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f26474c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f26475d;

    protected a(cg0.e eVar) {
        this.f26472a = eVar;
    }

    @Override // cg0.j
    public void b(byte b11) {
        byte[] bArr = this.f26473b;
        int i11 = this.f26474c;
        int i12 = i11 + 1;
        this.f26474c = i12;
        bArr[i11] = b11;
        if (i12 == bArr.length) {
            i(bArr, 0);
            this.f26474c = 0;
        }
        this.f26475d++;
    }

    public void f() {
        long j11 = this.f26475d << 3;
        byte b11 = -128;
        while (true) {
            b(b11);
            if (this.f26474c == 0) {
                h(j11);
                g();
                return;
            }
            b11 = 0;
        }
    }

    protected abstract void g();

    protected abstract void h(long j11);

    protected abstract void i(byte[] bArr, int i11);

    @Override // cg0.j
    public void reset() {
        this.f26475d = 0L;
        this.f26474c = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f26473b;
            if (i11 >= bArr.length) {
                return;
            }
            bArr[i11] = 0;
            i11++;
        }
    }

    @Override // cg0.j
    public void update(byte[] bArr, int i11, int i12) {
        int i13 = 0;
        int iMax = Math.max(0, i12);
        if (this.f26474c != 0) {
            int i14 = 0;
            while (true) {
                if (i14 >= iMax) {
                    i13 = i14;
                    break;
                }
                byte[] bArr2 = this.f26473b;
                int i15 = this.f26474c;
                int i16 = i15 + 1;
                this.f26474c = i16;
                int i17 = i14 + 1;
                bArr2[i15] = bArr[i14 + i11];
                if (i16 == 4) {
                    i(bArr2, 0);
                    this.f26474c = 0;
                    i13 = i17;
                    break;
                }
                i14 = i17;
            }
        }
        int i18 = iMax - 3;
        while (i13 < i18) {
            i(bArr, i11 + i13);
            i13 += 4;
        }
        while (i13 < iMax) {
            byte[] bArr3 = this.f26473b;
            int i19 = this.f26474c;
            this.f26474c = i19 + 1;
            bArr3[i19] = bArr[i13 + i11];
            i13++;
        }
        this.f26475d += (long) iMax;
    }
}
