package gh0;

/* JADX INFO: loaded from: classes6.dex */
public class f extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f32478c;

    public f(d dVar, byte[] bArr) {
        super(false, dVar);
        this.f32478c = ti0.a.f(bArr);
    }

    public byte[] c() {
        return ti0.a.f(this.f32478c);
    }

    public byte[] getEncoded() {
        return c();
    }
}
