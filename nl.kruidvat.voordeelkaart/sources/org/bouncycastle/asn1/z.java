package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.NoSuchElementException;
import ti0.a;

/* JADX INFO: loaded from: classes6.dex */
public abstract class z extends ASN1Primitive implements Iterable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final k0 f58647b = new a(z.class, 16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    f[] f58648a;

    class b implements Enumeration {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f58649a = 0;

        b() {
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.f58649a < z.this.f58648a.length;
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            int i11 = this.f58649a;
            f[] fVarArr = z.this.f58648a;
            if (i11 >= fVarArr.length) {
                throw new NoSuchElementException();
            }
            this.f58649a = i11 + 1;
            return fVarArr[i11];
        }
    }

    protected z() {
        this.f58648a = g.f58549d;
    }

    public static z w(Object obj) {
        if (obj == null || (obj instanceof z)) {
            return (z) obj;
        }
        if (obj instanceof f) {
            ASN1Primitive aSN1PrimitiveD = ((f) obj).d();
            if (aSN1PrimitiveD instanceof z) {
                return (z) aSN1PrimitiveD;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (z) f58647b.b((byte[]) obj);
            } catch (IOException e11) {
                throw new IllegalArgumentException("failed to construct sequence from byte[]: " + e11.getMessage());
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
    }

    public static z x(f0 f0Var, boolean z11) {
        return (z) f58647b.e(f0Var, z11);
    }

    public Enumeration A() {
        return new b();
    }

    abstract org.bouncycastle.asn1.b B();

    abstract i C();

    abstract u D();

    abstract a0 F();

    f[] G() {
        return this.f58648a;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean h(ASN1Primitive aSN1Primitive) {
        if (!(aSN1Primitive instanceof z)) {
            return false;
        }
        z zVar = (z) aSN1Primitive;
        int size = size();
        if (zVar.size() != size) {
            return false;
        }
        for (int i11 = 0; i11 < size; i11++) {
            ASN1Primitive aSN1PrimitiveD = this.f58648a[i11].d();
            ASN1Primitive aSN1PrimitiveD2 = zVar.f58648a[i11].d();
            if (aSN1PrimitiveD != aSN1PrimitiveD2 && !aSN1PrimitiveD.h(aSN1PrimitiveD2)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.r
    public int hashCode() {
        int length = this.f58648a.length;
        int iHashCode = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return iHashCode;
            }
            iHashCode = (iHashCode * 257) ^ this.f58648a[length].d().hashCode();
        }
    }

    public Iterator<f> iterator() {
        return new a.C1112a(this.f58648a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean j() {
        return true;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive q() {
        return new p1(this.f58648a, false);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive r() {
        return new c2(this.f58648a, false);
    }

    public int size() {
        return this.f58648a.length;
    }

    org.bouncycastle.asn1.b[] t() {
        int size = size();
        org.bouncycastle.asn1.b[] bVarArr = new org.bouncycastle.asn1.b[size];
        for (int i11 = 0; i11 < size; i11++) {
            bVarArr[i11] = org.bouncycastle.asn1.b.w(this.f58648a[i11]);
        }
        return bVarArr;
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
            stringBuffer.append(this.f58648a[i11]);
            i11++;
            if (i11 >= size) {
                stringBuffer.append(']');
                return stringBuffer.toString();
            }
            stringBuffer.append(", ");
        }
    }

    u[] v() {
        int size = size();
        u[] uVarArr = new u[size];
        for (int i11 = 0; i11 < size; i11++) {
            uVarArr[i11] = u.v(this.f58648a[i11]);
        }
        return uVarArr;
    }

    public f y(int i11) {
        return this.f58648a[i11];
    }

    protected z(f fVar) {
        if (fVar == null) {
            throw new NullPointerException("'element' cannot be null");
        }
        this.f58648a = new f[]{fVar};
    }

    protected z(f fVar, f fVar2) {
        if (fVar == null) {
            throw new NullPointerException("'element1' cannot be null");
        }
        if (fVar2 == null) {
            throw new NullPointerException("'element2' cannot be null");
        }
        this.f58648a = new f[]{fVar, fVar2};
    }

    protected z(g gVar) {
        if (gVar == null) {
            throw new NullPointerException("'elementVector' cannot be null");
        }
        this.f58648a = gVar.g();
    }

    protected z(f[] fVarArr) {
        if (ti0.a.w(fVarArr)) {
            throw new NullPointerException("'elements' cannot be null, or contain null");
        }
        this.f58648a = g.b(fVarArr);
    }

    z(f[] fVarArr, boolean z11) {
        this.f58648a = z11 ? g.b(fVarArr) : fVarArr;
    }

    static class a extends k0 {
        a(Class cls, int i11) {
            super(cls, i11);
        }

        @Override // org.bouncycastle.asn1.k0
        ASN1Primitive c(z zVar) {
            return zVar;
        }
    }
}
