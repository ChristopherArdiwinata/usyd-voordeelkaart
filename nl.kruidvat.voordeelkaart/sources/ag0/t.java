package ag0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes6.dex */
class t implements ti0.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f2297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private uf0.c f2298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BigInteger f2299c;

    public t(uf0.c cVar, BigInteger bigInteger) {
        b(cVar, bigInteger);
    }

    private boolean a(Object obj, Object obj2) {
        return obj != null ? obj.equals(obj2) : obj2 == null;
    }

    private void b(uf0.c cVar, BigInteger bigInteger) {
        this.f2298b = cVar;
        this.f2299c = bigInteger;
    }

    private void c(byte[] bArr) {
        this.f2297a = bArr;
    }

    public Object clone() {
        return new t(this.f2298b, this.f2299c, this.f2297a);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return ti0.a.c(this.f2297a, tVar.f2297a) && a(this.f2299c, tVar.f2299c) && a(this.f2298b, tVar.f2298b);
    }

    public int hashCode() {
        int iR = ti0.a.r(this.f2297a);
        BigInteger bigInteger = this.f2299c;
        if (bigInteger != null) {
            iR ^= bigInteger.hashCode();
        }
        uf0.c cVar = this.f2298b;
        return cVar != null ? iR ^ cVar.hashCode() : iR;
    }

    public t(uf0.c cVar, BigInteger bigInteger, byte[] bArr) {
        b(cVar, bigInteger);
        c(bArr);
    }

    public t(byte[] bArr) {
        c(bArr);
    }
}
