package sh0;

/* JADX INFO: loaded from: classes6.dex */
public class f extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final b f69188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final a f69189d;

    public f(e eVar, byte[] bArr) {
        super(true, eVar);
        int iA = eVar.a();
        int i11 = iA * 4;
        if (bArr.length != i11) {
            throw new IllegalArgumentException("private key encoding does not match parameters");
        }
        int i12 = iA * 2;
        this.f69188c = new b(ti0.a.m(bArr, 0, iA), ti0.a.m(bArr, iA, i12));
        int i13 = iA * 3;
        this.f69189d = new a(ti0.a.m(bArr, i12, i13), ti0.a.m(bArr, i13, i11));
    }

    public byte[] getEncoded() {
        b bVar = this.f69188c;
        byte[] bArr = bVar.f69147a;
        byte[] bArr2 = bVar.f69148b;
        a aVar = this.f69189d;
        return ti0.a.j(new byte[][]{bArr, bArr2, aVar.f69145a, aVar.f69146b});
    }
}
