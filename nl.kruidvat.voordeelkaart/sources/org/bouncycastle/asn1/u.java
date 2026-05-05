package org.bouncycastle.asn1;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public abstract class u extends ASN1Primitive implements v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final k0 f58630b = new a(u.class, 4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final byte[] f58631c = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    byte[] f58632a;

    public u(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        this.f58632a = bArr;
    }

    static u t(byte[] bArr) {
        return new l1(bArr);
    }

    public static u v(Object obj) {
        if (obj == null || (obj instanceof u)) {
            return (u) obj;
        }
        if (obj instanceof f) {
            ASN1Primitive aSN1PrimitiveD = ((f) obj).d();
            if (aSN1PrimitiveD instanceof u) {
                return (u) aSN1PrimitiveD;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (u) f58630b.b((byte[]) obj);
            } catch (IOException e11) {
                throw new IllegalArgumentException("failed to construct OCTET STRING from byte[]: " + e11.getMessage());
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static u w(f0 f0Var, boolean z11) {
        return (u) f58630b.e(f0Var, z11);
    }

    @Override // org.bouncycastle.asn1.v
    public InputStream a() {
        return new ByteArrayInputStream(this.f58632a);
    }

    @Override // org.bouncycastle.asn1.j2
    public ASN1Primitive c() {
        return d();
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean h(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive instanceof u) {
            return ti0.a.c(this.f58632a, ((u) aSN1Primitive).f58632a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.r
    public int hashCode() {
        return ti0.a.r(x());
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive q() {
        return new l1(this.f58632a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive r() {
        return new l1(this.f58632a);
    }

    public String toString() {
        return "#" + ti0.j.b(org.bouncycastle.util.encoders.a.c(this.f58632a));
    }

    public byte[] x() {
        return this.f58632a;
    }

    static class a extends k0 {
        a(Class cls, int i11) {
            super(cls, i11);
        }

        @Override // org.bouncycastle.asn1.k0
        ASN1Primitive c(z zVar) {
            return zVar.D();
        }

        @Override // org.bouncycastle.asn1.k0
        ASN1Primitive d(l1 l1Var) {
            return l1Var;
        }
    }
}
