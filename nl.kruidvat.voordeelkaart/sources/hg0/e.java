package hg0;

/* JADX INFO: loaded from: classes6.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f35215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f35216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f35217c;

    public e(byte[] bArr, int i11) {
        this(bArr, i11, -1);
    }

    public int a() {
        return this.f35217c;
    }

    public byte[] b() {
        return ti0.a.f(this.f35216b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (eVar.f35217c != this.f35217c) {
            return false;
        }
        return ti0.a.c(this.f35216b, eVar.f35216b);
    }

    public int hashCode() {
        return this.f35217c ^ ti0.a.r(this.f35216b);
    }

    public e(byte[] bArr, int i11, int i12) {
        this.f35216b = ti0.a.f(bArr);
        this.f35217c = i11;
        this.f35215a = i12;
    }
}
