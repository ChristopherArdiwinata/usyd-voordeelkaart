package ag0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes6.dex */
public class r extends z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zf0.b f2295b;

    public r(uf0.c cVar, BigInteger bigInteger) {
        this(cVar, bigInteger, null);
    }

    @Override // ti0.i
    public boolean W0(Object obj) {
        return obj instanceof s ? ((s) obj).c().equals(this) : this.f2295b.W0(obj);
    }

    public uf0.c a() {
        return this.f2295b.b();
    }

    public BigInteger b() {
        return this.f2295b.c();
    }

    public Object clone() {
        return new r(this.f2295b);
    }

    public boolean equals(Object obj) {
        if (obj instanceof r) {
            return this.f2295b.equals(((r) obj).f2295b);
        }
        return false;
    }

    public int hashCode() {
        return this.f2295b.hashCode();
    }

    public r(uf0.c cVar, BigInteger bigInteger, byte[] bArr) {
        this(new zf0.b(cVar, bigInteger, bArr));
    }

    private r(zf0.b bVar) {
        super(0);
        this.f2295b = bVar;
    }

    public r(byte[] bArr) {
        this(null, null, bArr);
    }
}
