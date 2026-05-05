package ag0;

/* JADX INFO: loaded from: classes6.dex */
public class l extends z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f2290b;

    public l(byte[] bArr) {
        super(1);
        this.f2290b = bArr;
    }

    @Override // ti0.i
    public boolean W0(Object obj) {
        if (obj instanceof byte[]) {
            return ti0.a.c(this.f2290b, (byte[]) obj);
        }
        if (obj instanceof m) {
            return ((m) obj).c().equals(this);
        }
        return false;
    }

    public Object clone() {
        return new l(this.f2290b);
    }

    public boolean equals(Object obj) {
        if (obj instanceof l) {
            return ti0.a.c(this.f2290b, ((l) obj).f2290b);
        }
        return false;
    }

    public int hashCode() {
        return ti0.a.r(this.f2290b);
    }
}
