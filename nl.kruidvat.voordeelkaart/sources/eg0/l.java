package eg0;

import cg0.p;

/* JADX INFO: loaded from: classes6.dex */
public class l extends b implements p {
    public l(int i11) {
        super(q(i11), cg0.e.ANY);
    }

    private static int q(int i11) {
        if (i11 == 128 || i11 == 256) {
            return i11;
        }
        throw new IllegalArgumentException("'bitStrength' " + i11 + " not supported for SHAKE");
    }

    @Override // eg0.b, cg0.j
    public int a(byte[] bArr, int i11) {
        return e(bArr, i11, d());
    }

    @Override // cg0.j
    public String c() {
        return "SHAKE" + this.f26482f;
    }

    @Override // eg0.b, cg0.j
    public int d() {
        return this.f26482f / 4;
    }

    @Override // cg0.p
    public int e(byte[] bArr, int i11, int i12) {
        int iR = r(bArr, i11, i12);
        reset();
        return iR;
    }

    @Override // eg0.b
    protected cg0.d l() {
        return m.b(this, this.f26477a);
    }

    public int r(byte[] bArr, int i11, int i12) {
        if (!this.f26483g) {
            k(15, 4);
        }
        p(bArr, i11, ((long) i12) * 8);
        return i12;
    }
}
