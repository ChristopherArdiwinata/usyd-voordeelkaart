package lh0;

/* JADX INFO: loaded from: classes6.dex */
abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f48454a;

    static class a extends l {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final eg0.l f48455b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final eg0.i f48456c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final eg0.i f48457d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final eg0.l f48458e;

        a() {
            super(168);
            this.f48455b = new eg0.l(128);
            this.f48458e = new eg0.l(256);
            this.f48457d = new eg0.i(256);
            this.f48456c = new eg0.i(512);
        }

        @Override // lh0.l
        void a(byte[] bArr, byte[] bArr2) {
            this.f48456c.update(bArr2, 0, bArr2.length);
            this.f48456c.a(bArr, 0);
        }

        @Override // lh0.l
        void b(byte[] bArr, byte[] bArr2, int i11) {
            this.f48457d.update(bArr2, 0, bArr2.length);
            this.f48457d.a(bArr, i11);
        }

        @Override // lh0.l
        void c(byte[] bArr, byte[] bArr2, byte b11) {
            int length = bArr2.length + 1;
            byte[] bArr3 = new byte[length];
            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
            bArr3[bArr2.length] = b11;
            this.f48458e.update(bArr3, 0, length);
            this.f48458e.e(bArr, 0, bArr.length);
        }

        @Override // lh0.l
        void d(byte[] bArr, byte b11, byte b12) {
            this.f48455b.reset();
            byte[] bArr2 = new byte[bArr.length + 2];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            bArr2[bArr.length] = b11;
            bArr2[bArr.length + 1] = b12;
            this.f48455b.update(bArr2, 0, bArr.length + 2);
        }

        @Override // lh0.l
        void e(byte[] bArr, int i11, int i12) {
            this.f48455b.r(bArr, i11, i12);
        }
    }

    l(int i11) {
        this.f48454a = i11;
    }

    abstract void a(byte[] bArr, byte[] bArr2);

    abstract void b(byte[] bArr, byte[] bArr2, int i11);

    abstract void c(byte[] bArr, byte[] bArr2, byte b11);

    abstract void d(byte[] bArr, byte b11, byte b12);

    abstract void e(byte[] bArr, int i11, int i12);
}
