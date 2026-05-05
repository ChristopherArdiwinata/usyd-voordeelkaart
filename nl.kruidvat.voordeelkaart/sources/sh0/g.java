package sh0;

/* JADX INFO: loaded from: classes6.dex */
public class g extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f69190c;

    public g(e eVar, byte[] bArr) {
        super(false, eVar);
        int iA = eVar.a();
        int i11 = iA * 2;
        if (bArr.length != i11) {
            throw new IllegalArgumentException("public key encoding does not match parameters");
        }
        this.f69190c = new a(ti0.a.m(bArr, 0, iA), ti0.a.m(bArr, iA, i11));
    }

    public byte[] getEncoded() {
        a aVar = this.f69190c;
        return ti0.a.h(aVar.f69145a, aVar.f69146b);
    }
}
