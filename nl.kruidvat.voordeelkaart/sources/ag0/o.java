package ag0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes6.dex */
public class o extends z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zf0.b f2292b;

    public o(uf0.c cVar, BigInteger bigInteger) {
        this(cVar, bigInteger, null);
    }

    @Override // ti0.i
    public boolean W0(Object obj) {
        return obj instanceof p ? ((p) obj).c().equals(this) : this.f2292b.W0(obj);
    }

    public Object clone() {
        return new o(this.f2292b);
    }

    public boolean equals(Object obj) {
        if (obj instanceof o) {
            return this.f2292b.equals(((o) obj).f2292b);
        }
        return false;
    }

    public int hashCode() {
        return this.f2292b.hashCode();
    }

    public o(uf0.c cVar, BigInteger bigInteger, byte[] bArr) {
        this(new zf0.b(cVar, bigInteger, bArr));
    }

    private o(zf0.b bVar) {
        super(2);
        this.f2292b = bVar;
    }

    public o(byte[] bArr) {
        this(null, null, bArr);
    }
}
