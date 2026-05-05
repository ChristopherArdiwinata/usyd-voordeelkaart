package fy;

/* JADX INFO: compiled from: SimpleToken.java */
/* JADX INFO: loaded from: classes4.dex */
final class e extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final short f30788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final short f30789d;

    e(g gVar, int i11, int i12) {
        super(gVar);
        this.f30788c = (short) i11;
        this.f30789d = (short) i12;
    }

    @Override // fy.g
    void c(gy.a aVar, byte[] bArr) {
        aVar.c(this.f30788c, this.f30789d);
    }

    public String toString() {
        short s11 = this.f30788c;
        short s12 = this.f30789d;
        return "<" + Integer.toBinaryString((s11 & ((1 << s12) - 1)) | (1 << s12) | (1 << this.f30789d)).substring(1) + '>';
    }
}
