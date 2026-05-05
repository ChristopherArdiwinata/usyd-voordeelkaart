package vh0;

/* JADX INFO: loaded from: classes6.dex */
public class g extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f81095c;

    public g(e eVar, byte[] bArr) {
        super(false, eVar);
        int iB = eVar.b();
        int i11 = iB * 2;
        if (bArr.length != i11) {
            throw new IllegalArgumentException("public key encoding does not match parameters");
        }
        this.f81095c = new a(ti0.a.m(bArr, 0, iB), ti0.a.m(bArr, iB, i11));
    }

    public byte[] getEncoded() {
        a aVar = this.f81095c;
        return ti0.a.h(aVar.f81041a, aVar.f81042b);
    }
}
