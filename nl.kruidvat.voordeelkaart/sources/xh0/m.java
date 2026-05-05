package xh0;

/* JADX INFO: loaded from: classes6.dex */
final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f87505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f87506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f87507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f87508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f87509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f87510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final org.bouncycastle.asn1.t f87511g;

    protected m(org.bouncycastle.asn1.t tVar) {
        if (tVar == null) {
            throw new NullPointerException("treeDigest == null");
        }
        this.f87511g = tVar;
        cg0.j jVarA = f.a(tVar);
        int iH = a0.h(jVarA);
        this.f87506b = iH;
        this.f87507c = 16;
        int iCeil = (int) Math.ceil(((double) (iH * 8)) / ((double) a0.o(16)));
        this.f87509e = iCeil;
        int iFloor = ((int) Math.floor(a0.o((16 - 1) * iCeil) / a0.o(16))) + 1;
        this.f87510f = iFloor;
        int i11 = iCeil + iFloor;
        this.f87508d = i11;
        l lVarC = l.c(jVarA.c(), iH, 16, i11);
        this.f87505a = lVarC;
        if (lVarC != null) {
            return;
        }
        throw new IllegalArgumentException("cannot find OID for digest algorithm: " + jVarA.c());
    }

    protected int a() {
        return this.f87508d;
    }

    public org.bouncycastle.asn1.t b() {
        return this.f87511g;
    }

    protected int c() {
        return this.f87506b;
    }

    protected int d() {
        return this.f87507c;
    }
}
