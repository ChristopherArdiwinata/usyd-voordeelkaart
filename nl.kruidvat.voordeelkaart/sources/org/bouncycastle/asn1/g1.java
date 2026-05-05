package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class g1 extends k {
    public g1(byte[] bArr) {
        super(bArr);
    }

    private byte[] H() {
        byte[] bArr = this.f58580a;
        if (bArr[bArr.length - 1] != 90) {
            return bArr;
        }
        if (!C()) {
            byte[] bArr2 = this.f58580a;
            byte[] bArr3 = new byte[bArr2.length + 4];
            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length - 1);
            System.arraycopy(ti0.j.e("0000Z"), 0, bArr3, this.f58580a.length - 1, 5);
            return bArr3;
        }
        if (!D()) {
            byte[] bArr4 = this.f58580a;
            byte[] bArr5 = new byte[bArr4.length + 2];
            System.arraycopy(bArr4, 0, bArr5, 0, bArr4.length - 1);
            System.arraycopy(ti0.j.e("00Z"), 0, bArr5, this.f58580a.length - 1, 3);
            return bArr5;
        }
        if (!B()) {
            return this.f58580a;
        }
        int length = this.f58580a.length - 2;
        while (length > 0 && this.f58580a[length] == 48) {
            length--;
        }
        byte[] bArr6 = this.f58580a;
        if (bArr6[length] == 46) {
            byte[] bArr7 = new byte[length + 1];
            System.arraycopy(bArr6, 0, bArr7, 0, length);
            bArr7[length] = 90;
            return bArr7;
        }
        byte[] bArr8 = new byte[length + 2];
        int i11 = length + 1;
        System.arraycopy(bArr6, 0, bArr8, 0, i11);
        bArr8[i11] = 90;
        return bArr8;
    }

    @Override // org.bouncycastle.asn1.k, org.bouncycastle.asn1.ASN1Primitive
    void i(w wVar, boolean z11) throws IOException {
        wVar.o(z11, 24, H());
    }

    @Override // org.bouncycastle.asn1.k, org.bouncycastle.asn1.ASN1Primitive
    int n(boolean z11) {
        return w.g(z11, H().length);
    }

    @Override // org.bouncycastle.asn1.k, org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive q() {
        return this;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive r() {
        return this;
    }
}
