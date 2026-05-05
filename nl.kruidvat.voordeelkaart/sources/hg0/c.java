package hg0;

/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f35209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f35210b;

    public c(byte[] bArr, int i11) {
        this.f35209a = ti0.a.f(bArr);
        this.f35210b = i11;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (cVar.f35210b != this.f35210b) {
            return false;
        }
        return ti0.a.c(this.f35209a, cVar.f35209a);
    }

    public int hashCode() {
        return this.f35210b ^ ti0.a.r(this.f35209a);
    }
}
