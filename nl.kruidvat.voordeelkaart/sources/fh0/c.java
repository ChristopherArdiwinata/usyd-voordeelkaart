package fh0;

/* JADX INFO: loaded from: classes6.dex */
public class c extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f30461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f30462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f30463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f30464f;

    public c(b bVar, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        super(true, bVar);
        this.f30462d = ti0.a.f(bArr);
        this.f30463e = ti0.a.f(bArr2);
        this.f30464f = ti0.a.f(bArr3);
        this.f30461c = ti0.a.f(bArr4);
    }

    public byte[] c() {
        return ti0.a.f(this.f30463e);
    }

    public byte[] d() {
        return ti0.a.f(this.f30461c);
    }

    public byte[] e() {
        return ti0.a.f(this.f30464f);
    }

    public byte[] f() {
        return ti0.a.f(this.f30462d);
    }
}
