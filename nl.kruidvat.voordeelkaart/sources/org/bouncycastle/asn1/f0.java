package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f0 extends ASN1Primitive implements f, j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f58544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f58545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f58546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final f f58547d;

    f0(int i11, int i12, int i13, f fVar) {
        if (fVar == null) {
            throw new NullPointerException("'obj' cannot be null");
        }
        if (i12 == 0 || (i12 & 192) != i12) {
            throw new IllegalArgumentException("invalid tag class: " + i12);
        }
        this.f58544a = fVar instanceof e ? 1 : i11;
        this.f58545b = i12;
        this.f58546c = i13;
        this.f58547d = fVar;
    }

    public static f0 B(Object obj) {
        if (obj == null || (obj instanceof f0)) {
            return (f0) obj;
        }
        if (obj instanceof f) {
            ASN1Primitive aSN1PrimitiveD = ((f) obj).d();
            if (aSN1PrimitiveD instanceof f0) {
                return (f0) aSN1PrimitiveD;
            }
        } else if (obj instanceof byte[]) {
            try {
                return t(ASN1Primitive.p((byte[]) obj));
            } catch (IOException e11) {
                throw new IllegalArgumentException("failed to construct tagged object from byte[]: " + e11.getMessage());
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
    }

    private static f0 t(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive instanceof f0) {
            return (f0) aSN1Primitive;
        }
        throw new IllegalStateException("unexpected object: " + aSN1Primitive.getClass().getName());
    }

    static ASN1Primitive v(int i11, int i12, g gVar) {
        return gVar.f() == 1 ? new g2(3, i11, i12, gVar.d(0)) : new g2(4, i11, i12, a2.a(gVar));
    }

    static ASN1Primitive w(int i11, int i12, g gVar) {
        return gVar.f() == 1 ? new x0(3, i11, i12, gVar.d(0)) : new x0(4, i11, i12, q0.a(gVar));
    }

    static ASN1Primitive x(int i11, int i12, byte[] bArr) {
        return new g2(4, i11, i12, new l1(bArr));
    }

    public r A() {
        if (!G()) {
            throw new IllegalStateException("object implicit - explicit expected.");
        }
        f fVar = this.f58547d;
        return fVar instanceof r ? (r) fVar : fVar.d();
    }

    public int C() {
        return this.f58545b;
    }

    public int D() {
        return this.f58546c;
    }

    public boolean F(int i11) {
        return this.f58545b == i11;
    }

    public boolean G() {
        int i11 = this.f58544a;
        return i11 == 1 || i11 == 3;
    }

    abstract z H(ASN1Primitive aSN1Primitive);

    @Override // org.bouncycastle.asn1.ASN1Primitive
    final boolean h(ASN1Primitive aSN1Primitive) {
        if (!(aSN1Primitive instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) aSN1Primitive;
        if (this.f58546c != f0Var.f58546c || this.f58545b != f0Var.f58545b) {
            return false;
        }
        if (this.f58544a != f0Var.f58544a && G() != f0Var.G()) {
            return false;
        }
        ASN1Primitive aSN1PrimitiveD = this.f58547d.d();
        ASN1Primitive aSN1PrimitiveD2 = f0Var.f58547d.d();
        if (aSN1PrimitiveD == aSN1PrimitiveD2) {
            return true;
        }
        if (G()) {
            return aSN1PrimitiveD.h(aSN1PrimitiveD2);
        }
        try {
            return ti0.a.c(getEncoded(), f0Var.getEncoded());
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.r
    public int hashCode() {
        return (((this.f58545b * 7919) ^ this.f58546c) ^ (G() ? 15 : 240)) ^ this.f58547d.d().hashCode();
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive q() {
        return new s1(this.f58544a, this.f58545b, this.f58546c, this.f58547d);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive r() {
        return new g2(this.f58544a, this.f58545b, this.f58546c, this.f58547d);
    }

    public String toString() {
        return l0.e(this.f58545b, this.f58546c) + this.f58547d;
    }

    ASN1Primitive y(boolean z11, k0 k0Var) {
        if (z11) {
            if (G()) {
                return k0Var.a(this.f58547d.d());
            }
            throw new IllegalStateException("object implicit - explicit expected.");
        }
        if (1 == this.f58544a) {
            throw new IllegalStateException("object explicit - implicit expected.");
        }
        ASN1Primitive aSN1PrimitiveD = this.f58547d.d();
        int i11 = this.f58544a;
        return i11 != 3 ? i11 != 4 ? k0Var.a(aSN1PrimitiveD) : aSN1PrimitiveD instanceof z ? k0Var.c((z) aSN1PrimitiveD) : k0Var.d((l1) aSN1PrimitiveD) : k0Var.c(H(aSN1PrimitiveD));
    }

    protected f0(boolean z11, int i11, int i12, f fVar) {
        this(z11 ? 1 : 2, i11, i12, fVar);
    }

    protected f0(boolean z11, int i11, f fVar) {
        this(z11, 128, i11, fVar);
    }

    @Override // org.bouncycastle.asn1.j2
    public final ASN1Primitive c() {
        return this;
    }
}
