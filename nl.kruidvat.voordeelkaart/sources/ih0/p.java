package ih0;

/* JADX INFO: loaded from: classes6.dex */
class p {
    static void a(byte[] bArr, cg0.j jVar) {
        jVar.update(bArr, 0, bArr.length);
    }

    static void b(short s11, cg0.j jVar) {
        jVar.b((byte) (s11 >>> 8));
        jVar.b((byte) s11);
    }

    static void c(int i11, cg0.j jVar) {
        jVar.b((byte) (i11 >>> 24));
        jVar.b((byte) (i11 >>> 16));
        jVar.b((byte) (i11 >>> 8));
        jVar.b((byte) i11);
    }
}
