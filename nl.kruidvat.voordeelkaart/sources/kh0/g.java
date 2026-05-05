package kh0;

/* JADX INFO: loaded from: classes6.dex */
class g {
    static byte[] a(i iVar, a aVar) {
        byte[] bArr = new byte[aVar.d() - 32];
        for (int i11 = 0; i11 < aVar.f(); i11++) {
            System.arraycopy(iVar.c(i11).n(), 0, bArr, i11 * 320, 320);
        }
        return bArr;
    }

    static byte[][] b(byte[] bArr, byte[] bArr2, byte[] bArr3, i iVar, j jVar, i iVar2, a aVar) {
        byte[][] bArr4 = new byte[6][];
        bArr4[0] = bArr;
        bArr4[1] = bArr3;
        bArr4[2] = bArr2;
        bArr4[3] = new byte[aVar.g() * aVar.h()];
        for (int i11 = 0; i11 < aVar.g(); i11++) {
            jVar.b(i11).i(bArr4[3], aVar.h() * i11);
        }
        bArr4[4] = new byte[aVar.f() * aVar.h()];
        for (int i12 = 0; i12 < aVar.f(); i12++) {
            iVar2.c(i12).i(bArr4[4], aVar.h() * i12);
        }
        bArr4[5] = new byte[aVar.f() * 416];
        for (int i13 = 0; i13 < aVar.f(); i13++) {
            iVar.c(i13).l(bArr4[5], i13 * 416);
        }
        return bArr4;
    }

    static void c(i iVar, j jVar, i iVar2, byte[] bArr, byte[] bArr2, byte[] bArr3, a aVar) {
        for (int i11 = 0; i11 < aVar.g(); i11++) {
            jVar.b(i11).j(bArr2, aVar.h() * i11);
        }
        for (int i12 = 0; i12 < aVar.f(); i12++) {
            iVar2.c(i12).j(bArr3, aVar.h() * i12);
        }
        for (int i13 = 0; i13 < aVar.f(); i13++) {
            iVar.c(i13).m(bArr, i13 * 416);
        }
    }
}
