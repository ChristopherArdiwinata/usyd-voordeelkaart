package oh0;

/* JADX INFO: loaded from: classes6.dex */
public class d extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f58080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f58081d;

    public d(b bVar, byte[] bArr) {
        super(false, bVar);
        byte[] bArrM = ti0.a.m(bArr, 0, 32);
        this.f58080c = bArrM;
        this.f58081d = ti0.a.m(bArr, bArrM.length, bArr.length);
    }

    public byte[] getEncoded() {
        byte[] bArr = new byte[b().a()];
        byte[] bArr2 = this.f58080c;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        byte[] bArr3 = this.f58081d;
        System.arraycopy(bArr3, 0, bArr, this.f58080c.length, bArr3.length);
        return bArr;
    }
}
