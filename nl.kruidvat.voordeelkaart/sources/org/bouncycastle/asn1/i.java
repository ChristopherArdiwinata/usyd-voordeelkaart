package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class i extends ASN1Primitive {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final k0 f58561f = new a(i.class, 8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    t f58562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    o f58563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ASN1Primitive f58564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f58565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ASN1Primitive f58566e;

    static class a extends k0 {
        a(Class cls, int i11) {
            super(cls, i11);
        }

        @Override // org.bouncycastle.asn1.k0
        ASN1Primitive c(z zVar) {
            return zVar.C();
        }
    }

    i(t tVar, o oVar, ASN1Primitive aSN1Primitive, int i11, ASN1Primitive aSN1Primitive2) {
        this.f58562a = tVar;
        this.f58563b = oVar;
        this.f58564c = aSN1Primitive;
        this.f58565d = v(i11);
        this.f58566e = w(i11, aSN1Primitive2);
    }

    private static int v(int i11) {
        if (i11 >= 0 && i11 <= 2) {
            return i11;
        }
        throw new IllegalArgumentException("invalid encoding value: " + i11);
    }

    private static ASN1Primitive w(int i11, ASN1Primitive aSN1Primitive) {
        k0 k0Var;
        if (i11 == 1) {
            k0Var = u.f58630b;
        } else {
            if (i11 != 2) {
                return aSN1Primitive;
            }
            k0Var = b.f58526b;
        }
        return k0Var.a(aSN1Primitive);
    }

    private static ASN1Primitive x(f0 f0Var) {
        l0.a(f0Var);
        int iD = f0Var.D();
        if (iD == 0) {
            return f0Var.A().d();
        }
        if (iD == 1) {
            return u.w(f0Var, false);
        }
        if (iD == 2) {
            return b.x(f0Var, false);
        }
        throw new IllegalArgumentException("invalid tag: " + l0.f(f0Var));
    }

    private static ASN1Primitive y(z zVar, int i11) {
        if (zVar.size() > i11) {
            return zVar.y(i11).d();
        }
        throw new IllegalArgumentException("too few objects in input sequence");
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean h(ASN1Primitive aSN1Primitive) {
        if (this == aSN1Primitive) {
            return true;
        }
        if (!(aSN1Primitive instanceof i)) {
            return false;
        }
        i iVar = (i) aSN1Primitive;
        return ti0.f.a(this.f58562a, iVar.f58562a) && ti0.f.a(this.f58563b, iVar.f58563b) && ti0.f.a(this.f58564c, iVar.f58564c) && this.f58565d == iVar.f58565d && this.f58566e.o(iVar.f58566e);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.r
    public int hashCode() {
        return (((ti0.f.b(this.f58562a) ^ ti0.f.b(this.f58563b)) ^ ti0.f.b(this.f58564c)) ^ this.f58565d) ^ this.f58566e.hashCode();
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void i(w wVar, boolean z11) throws IOException {
        wVar.s(z11, 40);
        t().i(wVar, false);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean j() {
        return true;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int n(boolean z11) throws IOException {
        return t().n(z11);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive q() {
        return new d1(this.f58562a, this.f58563b, this.f58564c, this.f58565d, this.f58566e);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive r() {
        return new z1(this.f58562a, this.f58563b, this.f58564c, this.f58565d, this.f58566e);
    }

    abstract z t();

    i(z zVar) {
        int i11 = 0;
        ASN1Primitive aSN1PrimitiveY = y(zVar, 0);
        if (aSN1PrimitiveY instanceof t) {
            this.f58562a = (t) aSN1PrimitiveY;
            aSN1PrimitiveY = y(zVar, 1);
            i11 = 1;
        }
        if (aSN1PrimitiveY instanceof o) {
            this.f58563b = (o) aSN1PrimitiveY;
            i11++;
            aSN1PrimitiveY = y(zVar, i11);
        }
        if (!(aSN1PrimitiveY instanceof f0)) {
            this.f58564c = aSN1PrimitiveY;
            i11++;
            aSN1PrimitiveY = y(zVar, i11);
        }
        if (zVar.size() != i11 + 1) {
            throw new IllegalArgumentException("input sequence too large");
        }
        if (!(aSN1PrimitiveY instanceof f0)) {
            throw new IllegalArgumentException("No tagged object found in sequence. Structure doesn't seem to be of type External");
        }
        f0 f0Var = (f0) aSN1PrimitiveY;
        this.f58565d = v(f0Var.D());
        this.f58566e = x(f0Var);
    }
}
