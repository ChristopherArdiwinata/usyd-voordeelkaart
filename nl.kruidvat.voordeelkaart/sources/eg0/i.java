package eg0;

/* JADX INFO: loaded from: classes6.dex */
public class i extends b {
    public i(int i11) {
        super(q(i11), cg0.e.ANY);
    }

    private static int q(int i11) {
        if (i11 == 224 || i11 == 256 || i11 == 384 || i11 == 512) {
            return i11;
        }
        throw new IllegalArgumentException("'bitLength' " + i11 + " not supported for SHA-3");
    }

    @Override // eg0.b, cg0.j
    public int a(byte[] bArr, int i11) {
        k(2, 2);
        return super.a(bArr, i11);
    }

    @Override // cg0.j
    public String c() {
        return "SHA3-" + this.f26482f;
    }
}
