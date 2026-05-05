package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class r0 extends u {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f58619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final u[] f58620e;

    public r0(byte[] bArr) {
        this(bArr, 1000);
    }

    static byte[] y(u[] uVarArr) {
        int length = uVarArr.length;
        if (length == 0) {
            return u.f58631c;
        }
        if (length == 1) {
            return uVarArr[0].f58632a;
        }
        int length2 = 0;
        for (u uVar : uVarArr) {
            length2 += uVar.f58632a.length;
        }
        byte[] bArr = new byte[length2];
        int length3 = 0;
        for (u uVar2 : uVarArr) {
            byte[] bArr2 = uVar2.f58632a;
            System.arraycopy(bArr2, 0, bArr, length3, bArr2.length);
            length3 += bArr2.length;
        }
        return bArr;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void i(w wVar, boolean z11) throws IOException {
        wVar.s(z11, 36);
        wVar.i(128);
        u[] uVarArr = this.f58620e;
        if (uVarArr == null) {
            int i11 = 0;
            while (true) {
                byte[] bArr = this.f58632a;
                if (i11 >= bArr.length) {
                    break;
                }
                int iMin = Math.min(bArr.length - i11, this.f58619d);
                l1.y(wVar, true, this.f58632a, i11, iMin);
                i11 += iMin;
            }
        } else {
            wVar.w(uVarArr);
        }
        wVar.i(0);
        wVar.i(0);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean j() {
        return true;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int n(boolean z11) throws IOException {
        int iN = z11 ? 4 : 3;
        if (this.f58620e == null) {
            int length = this.f58632a.length;
            int i11 = this.f58619d;
            int i12 = length / i11;
            int iA = iN + (l1.A(true, i11) * i12);
            int length2 = this.f58632a.length - (i12 * this.f58619d);
            return length2 > 0 ? iA + l1.A(true, length2) : iA;
        }
        int i13 = 0;
        while (true) {
            u[] uVarArr = this.f58620e;
            if (i13 >= uVarArr.length) {
                return iN;
            }
            iN += uVarArr[i13].n(true);
            i13++;
        }
    }

    public r0(byte[] bArr, int i11) {
        this(bArr, null, i11);
    }

    private r0(byte[] bArr, u[] uVarArr, int i11) {
        super(bArr);
        this.f58620e = uVarArr;
        this.f58619d = i11;
    }

    public r0(u[] uVarArr) {
        this(uVarArr, 1000);
    }

    public r0(u[] uVarArr, int i11) {
        this(y(uVarArr), uVarArr, i11);
    }
}
