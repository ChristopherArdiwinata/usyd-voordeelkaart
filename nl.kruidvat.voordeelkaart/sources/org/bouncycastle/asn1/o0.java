package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class o0 extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f58606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b[] f58607e;

    public o0(byte[] bArr, int i11) {
        this(bArr, i11, 1000);
    }

    static byte[] A(b[] bVarArr) {
        int length = bVarArr.length;
        if (length == 0) {
            return new byte[]{0};
        }
        if (length == 1) {
            return bVarArr[0].f58528a;
        }
        int i11 = length - 1;
        int length2 = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            byte[] bArr = bVarArr[i12].f58528a;
            if (bArr[0] != 0) {
                throw new IllegalArgumentException("only the last nested bitstring can have padding");
            }
            length2 += bArr.length - 1;
        }
        byte[] bArr2 = bVarArr[i11].f58528a;
        byte b11 = bArr2[0];
        byte[] bArr3 = new byte[length2 + bArr2.length];
        bArr3[0] = b11;
        int i13 = 1;
        for (b bVar : bVarArr) {
            byte[] bArr4 = bVar.f58528a;
            int length3 = bArr4.length - 1;
            System.arraycopy(bArr4, 1, bArr3, i13, length3);
            i13 += length3;
        }
        return bArr3;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void i(w wVar, boolean z11) throws IOException {
        w wVar2;
        if (!j()) {
            byte[] bArr = this.f58528a;
            x1.B(wVar, z11, bArr, 0, bArr.length);
            return;
        }
        wVar.s(z11, 35);
        wVar.i(128);
        b[] bVarArr = this.f58607e;
        if (bVarArr == null) {
            byte[] bArr2 = this.f58528a;
            if (bArr2.length >= 2) {
                byte b11 = bArr2[0];
                int length = bArr2.length;
                int i11 = length - 1;
                int i12 = this.f58606d - 1;
                while (i11 > i12) {
                    w wVar3 = wVar;
                    x1.A(wVar3, true, (byte) 0, this.f58528a, length - i11, i12);
                    i11 -= i12;
                    wVar = wVar3;
                }
                wVar2 = wVar;
                x1.A(wVar2, true, b11, this.f58528a, length - i11, i11);
            }
            wVar2.i(0);
            wVar2.i(0);
        }
        wVar.w(bVarArr);
        wVar2 = wVar;
        wVar2.i(0);
        wVar2.i(0);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean j() {
        return this.f58607e != null || this.f58528a.length > this.f58606d;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int n(boolean z11) throws IOException {
        if (!j()) {
            return x1.C(z11, this.f58528a.length);
        }
        int iN = z11 ? 4 : 3;
        if (this.f58607e == null) {
            byte[] bArr = this.f58528a;
            if (bArr.length < 2) {
                return iN;
            }
            int length = bArr.length - 2;
            int i11 = this.f58606d;
            int i12 = length / (i11 - 1);
            return iN + (x1.C(true, i11) * i12) + x1.C(true, this.f58528a.length - (i12 * (this.f58606d - 1)));
        }
        int i13 = 0;
        while (true) {
            b[] bVarArr = this.f58607e;
            if (i13 >= bVarArr.length) {
                return iN;
            }
            iN += bVarArr[i13].n(true);
            i13++;
        }
    }

    public o0(byte[] bArr, int i11, int i12) {
        super(bArr, i11);
        this.f58607e = null;
        this.f58606d = i12;
    }

    public o0(b[] bVarArr) {
        this(bVarArr, 1000);
    }

    public o0(b[] bVarArr, int i11) {
        super(A(bVarArr), false);
        this.f58607e = bVarArr;
        this.f58606d = i11;
    }
}
