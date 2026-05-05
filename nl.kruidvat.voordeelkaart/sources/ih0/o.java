package ih0;

/* JADX INFO: loaded from: classes6.dex */
class o {
    public static int a(byte[] bArr, int i11, e eVar) {
        int iH = (1 << eVar.h()) - 1;
        int iB = 0;
        for (int i12 = 0; i12 < (i11 * 8) / eVar.h(); i12++) {
            iB = (iB + iH) - b(bArr, i12, eVar.h());
        }
        return iB << eVar.c();
    }

    public static int b(byte[] bArr, int i11, int i12) {
        int i13 = (i11 * i12) / 8;
        return (bArr[i13] >>> (((~i11) & ((8 / i12) - 1)) * i12)) & ((1 << i12) - 1);
    }

    public static g c(f fVar, byte[] bArr, byte[] bArr2) {
        e eVarC = fVar.c();
        int iD = eVarC.d();
        int iE = eVarC.e();
        int iH = eVarC.h();
        byte[] bArr3 = new byte[iE * iD];
        cg0.j jVarC = b.c(eVarC);
        q qVarA = fVar.a();
        int iA = a(bArr, iD, eVarC);
        bArr[iD] = (byte) ((iA >>> 8) & 255);
        bArr[iD + 1] = (byte) iA;
        int i11 = iD + 23;
        byte[] bArrB = a.f().d(fVar.b()).i(fVar.d()).g(0, i11).b();
        qVarA.d(0);
        int i12 = 0;
        while (i12 < iE) {
            ti0.g.k((short) i12, bArrB, 20);
            qVarA.b(bArrB, i12 < iE + (-1), 23);
            int iB = b(bArr, i12, iH);
            for (int i13 = 0; i13 < iB; i13++) {
                bArrB[22] = (byte) i13;
                jVarC.update(bArrB, 0, i11);
                jVarC.a(bArrB, 23);
            }
            System.arraycopy(bArrB, 23, bArr3, iD * i12, iD);
            i12++;
        }
        return new g(eVarC, bArr2, bArr3);
    }

    static byte[] d(e eVar, byte[] bArr, int i11, byte[] bArr2) {
        cg0.j jVarC = b.c(eVar);
        byte[] bArrB = a.f().d(bArr).i(i11).h(-32640).g(0, 22).b();
        jVarC.update(bArrB, 0, bArrB.length);
        cg0.j jVarC2 = b.c(eVar);
        byte[] bArrB2 = a.f().d(bArr).i(i11).g(0, jVarC2.d() + 23).b();
        q qVar = new q(bArr, bArr2, b.c(eVar));
        qVar.e(i11);
        qVar.d(0);
        int iE = eVar.e();
        int iD = eVar.d();
        int iH = (1 << eVar.h()) - 1;
        int i12 = 0;
        while (i12 < iE) {
            qVar.b(bArrB2, i12 < iE + (-1), 23);
            ti0.g.k((short) i12, bArrB2, 20);
            for (int i13 = 0; i13 < iH; i13++) {
                bArrB2[22] = (byte) i13;
                jVarC2.update(bArrB2, 0, bArrB2.length);
                jVarC2.a(bArrB2, 23);
            }
            jVarC.update(bArrB2, 23, iD);
            i12++;
        }
        byte[] bArr3 = new byte[jVarC.d()];
        jVarC.a(bArr3, 0);
        return bArr3;
    }
}
