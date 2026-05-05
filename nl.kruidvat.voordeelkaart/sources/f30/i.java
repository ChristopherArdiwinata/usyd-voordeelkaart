package f30;

/* JADX INFO: compiled from: Settings.java */
/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f27186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f27187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f27189d = new int[10];

    public int a(int i11) {
        return this.f27189d[i11];
    }

    int b() {
        if ((this.f27186a & 2) != 0) {
            return this.f27189d[1];
        }
        return -1;
    }

    int c(int i11) {
        return (this.f27186a & 32) != 0 ? this.f27189d[5] : i11;
    }

    public boolean d(int i11) {
        return ((1 << i11) & this.f27186a) != 0;
    }

    public i e(int i11, int i12, int i13) {
        int[] iArr = this.f27189d;
        if (i11 >= iArr.length) {
            return this;
        }
        int i14 = 1 << i11;
        this.f27186a |= i14;
        if ((i12 & 1) != 0) {
            this.f27187b |= i14;
        } else {
            this.f27187b &= ~i14;
        }
        if ((i12 & 2) != 0) {
            this.f27188c |= i14;
        } else {
            this.f27188c &= ~i14;
        }
        iArr[i11] = i13;
        return this;
    }

    int f() {
        return Integer.bitCount(this.f27186a);
    }
}
