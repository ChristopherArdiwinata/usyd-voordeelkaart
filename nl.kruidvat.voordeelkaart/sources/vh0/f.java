package vh0;

/* JADX INFO: loaded from: classes6.dex */
public class f extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final b f81093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final a f81094d;

    public f(e eVar, byte[] bArr) {
        super(true, eVar);
        int iB = eVar.b();
        int i11 = iB * 4;
        if (bArr.length != i11) {
            throw new IllegalArgumentException("private key encoding does not match parameters");
        }
        int i12 = iB * 2;
        this.f81093c = new b(ti0.a.m(bArr, 0, iB), ti0.a.m(bArr, iB, i12));
        int i13 = iB * 3;
        this.f81094d = new a(ti0.a.m(bArr, i12, i13), ti0.a.m(bArr, i13, i11));
    }

    public byte[] c() {
        a aVar = this.f81094d;
        return ti0.a.h(aVar.f81041a, aVar.f81042b);
    }

    public byte[] getEncoded() {
        b bVar = this.f81093c;
        byte[] bArr = bVar.f81043a;
        byte[] bArr2 = bVar.f81044b;
        a aVar = this.f81094d;
        return ti0.a.j(new byte[][]{bArr, bArr2, aVar.f81041a, aVar.f81042b});
    }

    public f(e eVar, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        super(true, eVar);
        this.f81093c = new b(bArr, bArr2);
        this.f81094d = new a(bArr3, bArr4);
    }
}
