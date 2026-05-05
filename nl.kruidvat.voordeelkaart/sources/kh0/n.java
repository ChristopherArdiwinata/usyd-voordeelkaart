package kh0;

/* JADX INFO: loaded from: classes6.dex */
abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f44731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f44732b;

    static class a extends n {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final eg0.l f44733c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final eg0.l f44734d;

        a() {
            super(168, 136);
            this.f44733c = new eg0.l(128);
            this.f44734d = new eg0.l(256);
        }

        private void e(eg0.l lVar, byte[] bArr, short s11) {
            lVar.reset();
            lVar.update(bArr, 0, bArr.length);
            lVar.update(new byte[]{(byte) s11, (byte) (s11 >> 8)}, 0, 2);
        }

        @Override // kh0.n
        void a(byte[] bArr, short s11) {
            e(this.f44733c, bArr, s11);
        }

        @Override // kh0.n
        void b(byte[] bArr, int i11, int i12) {
            this.f44733c.r(bArr, i11, i12);
        }

        @Override // kh0.n
        void c(byte[] bArr, short s11) {
            e(this.f44734d, bArr, s11);
        }

        @Override // kh0.n
        void d(byte[] bArr, int i11, int i12) {
            this.f44734d.r(bArr, i11, i12);
        }
    }

    n(int i11, int i12) {
        this.f44731a = i11;
        this.f44732b = i12;
    }

    abstract void a(byte[] bArr, short s11);

    abstract void b(byte[] bArr, int i11, int i12);

    abstract void c(byte[] bArr, short s11);

    abstract void d(byte[] bArr, int i11, int i12);
}
