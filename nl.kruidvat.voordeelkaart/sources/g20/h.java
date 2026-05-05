package g20;

/* JADX INFO: compiled from: COSInteger.java */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final h[] f30874f = new h[357];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final h f30875g = X0(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final h f30876h = X0(1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final h f30877i = X0(2);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final h f30878j = X0(3);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected static final h f30879k = b1(true);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected static final h f30880l = b1(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f30881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f30882e;

    private h(long j11, boolean z11) {
        this.f30881d = j11;
        this.f30882e = z11;
    }

    public static h X0(long j11) {
        if (-100 > j11 || j11 > 256) {
            return new h(j11, true);
        }
        int i11 = ((int) j11) + 100;
        h[] hVarArr = f30874f;
        if (hVarArr[i11] == null) {
            hVarArr[i11] = new h(j11, true);
        }
        return hVarArr[i11];
    }

    private static h b1(boolean z11) {
        return z11 ? new h(Long.MAX_VALUE, false) : new h(Long.MIN_VALUE, false);
    }

    @Override // g20.k
    public int D0() {
        return (int) this.f30881d;
    }

    @Override // g20.k
    public long W0() {
        return this.f30881d;
    }

    public boolean c1() {
        return this.f30882e;
    }

    public boolean equals(Object obj) {
        return (obj instanceof h) && ((h) obj).D0() == D0();
    }

    public int hashCode() {
        long j11 = this.f30881d;
        return (int) (j11 ^ (j11 >> 32));
    }

    @Override // g20.k
    public float r0() {
        return this.f30881d;
    }

    public String toString() {
        return "COSInt{" + this.f30881d + "}";
    }
}
