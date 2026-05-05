package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Iterator;
import ti0.a;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a0 extends ASN1Primitive implements Iterable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final k0 f58518c = new a(a0.class, 17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final f[] f58519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected f[] f58520b;

    static class a extends k0 {
        a(Class cls, int i11) {
            super(cls, i11);
        }

        @Override // org.bouncycastle.asn1.k0
        ASN1Primitive c(z zVar) {
            return zVar.F();
        }
    }

    protected a0() {
        f[] fVarArr = g.f58549d;
        this.f58519a = fVarArr;
        this.f58520b = fVarArr;
    }

    private static void A(f[] fVarArr) {
        int i11;
        int length = fVarArr.length;
        if (length < 2) {
            return;
        }
        f fVar = fVarArr[0];
        f fVar2 = fVarArr[1];
        byte[] bArrT = t(fVar);
        byte[] bArrT2 = t(fVar2);
        if (y(bArrT2, bArrT)) {
            fVar2 = fVar;
            fVar = fVar2;
            bArrT2 = bArrT;
            bArrT = bArrT2;
        }
        for (int i12 = 2; i12 < length; i12++) {
            f fVar3 = fVarArr[i12];
            byte[] bArrT3 = t(fVar3);
            if (y(bArrT2, bArrT3)) {
                fVarArr[i12 - 2] = fVar;
                fVar = fVar2;
                bArrT = bArrT2;
                fVar2 = fVar3;
                bArrT2 = bArrT3;
            } else if (y(bArrT, bArrT3)) {
                fVarArr[i12 - 2] = fVar;
                fVar = fVar3;
                bArrT = bArrT3;
            } else {
                int i13 = i12 - 1;
                while (true) {
                    i11 = i13 - 1;
                    if (i11 <= 0) {
                        break;
                    }
                    f fVar4 = fVarArr[i13 - 2];
                    if (y(t(fVar4), bArrT3)) {
                        break;
                    }
                    fVarArr[i11] = fVar4;
                    i13 = i11;
                }
                fVarArr[i11] = fVar3;
            }
        }
        fVarArr[length - 2] = fVar;
        fVarArr[length - 1] = fVar2;
    }

    private static byte[] t(f fVar) {
        try {
            return fVar.d().g("DER");
        } catch (IOException unused) {
            throw new IllegalArgumentException("cannot encode object added to SET");
        }
    }

    public static a0 v(Object obj) {
        if (obj == null || (obj instanceof a0)) {
            return (a0) obj;
        }
        if (obj instanceof f) {
            ASN1Primitive aSN1PrimitiveD = ((f) obj).d();
            if (aSN1PrimitiveD instanceof a0) {
                return (a0) aSN1PrimitiveD;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (a0) f58518c.b((byte[]) obj);
            } catch (IOException e11) {
                throw new IllegalArgumentException("failed to construct set from byte[]: " + e11.getMessage());
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
    }

    public static a0 w(f0 f0Var, boolean z11) {
        return (a0) f58518c.e(f0Var, z11);
    }

    private static boolean y(byte[] bArr, byte[] bArr2) {
        int i11 = bArr[0] & 223;
        int i12 = bArr2[0] & 223;
        if (i11 != i12) {
            return i11 < i12;
        }
        int iMin = Math.min(bArr.length, bArr2.length) - 1;
        for (int i13 = 1; i13 < iMin; i13++) {
            byte b11 = bArr[i13];
            byte b12 = bArr2[i13];
            if (b11 != b12) {
                return (b11 & 255) < (b12 & 255);
            }
        }
        return (bArr[iMin] & 255) <= (bArr2[iMin] & 255);
    }

    public f[] B() {
        return g.b(this.f58519a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean h(ASN1Primitive aSN1Primitive) {
        if (!(aSN1Primitive instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) aSN1Primitive;
        int size = size();
        if (a0Var.size() != size) {
            return false;
        }
        q1 q1Var = (q1) q();
        q1 q1Var2 = (q1) a0Var.q();
        for (int i11 = 0; i11 < size; i11++) {
            ASN1Primitive aSN1PrimitiveD = q1Var.f58519a[i11].d();
            ASN1Primitive aSN1PrimitiveD2 = q1Var2.f58519a[i11].d();
            if (aSN1PrimitiveD != aSN1PrimitiveD2 && !aSN1PrimitiveD.h(aSN1PrimitiveD2)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.r
    public int hashCode() {
        int length = this.f58519a.length;
        int iHashCode = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return iHashCode;
            }
            iHashCode += this.f58519a[length].d().hashCode();
        }
    }

    @Override // java.lang.Iterable
    public Iterator<f> iterator() {
        return new a.C1112a(B());
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean j() {
        return true;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive q() {
        if (this.f58520b == null) {
            f[] fVarArr = (f[]) this.f58519a.clone();
            this.f58520b = fVarArr;
            A(fVarArr);
        }
        return new q1(true, this.f58520b);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive r() {
        return new e2(this.f58519a, this.f58520b);
    }

    public int size() {
        return this.f58519a.length;
    }

    public String toString() {
        int size = size();
        if (size == 0) {
            return "[]";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append('[');
        int i11 = 0;
        while (true) {
            stringBuffer.append(this.f58519a[i11]);
            i11++;
            if (i11 >= size) {
                stringBuffer.append(']');
                return stringBuffer.toString();
            }
            stringBuffer.append(", ");
        }
    }

    public f x(int i11) {
        return this.f58519a[i11];
    }

    protected a0(g gVar, boolean z11) {
        f[] fVarArrG;
        if (gVar == null) {
            throw new NullPointerException("'elementVector' cannot be null");
        }
        if (!z11 || gVar.f() < 2) {
            fVarArrG = gVar.g();
        } else {
            fVarArrG = gVar.c();
            A(fVarArrG);
        }
        this.f58519a = fVarArrG;
        if (!z11 && fVarArrG.length >= 2) {
            fVarArrG = null;
        }
        this.f58520b = fVarArrG;
    }

    a0(boolean z11, f[] fVarArr) {
        this.f58519a = fVarArr;
        if (!z11 && fVarArr.length >= 2) {
            fVarArr = null;
        }
        this.f58520b = fVarArr;
    }

    a0(f[] fVarArr, f[] fVarArr2) {
        this.f58519a = fVarArr;
        this.f58520b = fVarArr2;
    }
}
