package uf0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.e;
import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class c extends r implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static d f76149f = vf0.b.T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f76150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f76151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f76152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b[] f76153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p1 f76154e;

    private c(z zVar) {
        this(f76149f, zVar);
    }

    public static c h(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(z.w(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        return this.f76154e;
    }

    @Override // org.bouncycastle.asn1.r
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c) && !(obj instanceof z)) {
            return false;
        }
        if (d().o(((f) obj).d())) {
            return true;
        }
        try {
            return this.f76152c.b(this, h(obj));
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // org.bouncycastle.asn1.r
    public int hashCode() {
        if (this.f76150a) {
            return this.f76151b;
        }
        this.f76150a = true;
        int iC = this.f76152c.c(this);
        this.f76151b = iC;
        return iC;
    }

    public b[] i() {
        return (b[]) this.f76153d.clone();
    }

    public int size() {
        return this.f76153d.length;
    }

    public String toString() {
        return this.f76152c.a(this);
    }

    private c(d dVar, z zVar) {
        int size = zVar.size();
        this.f76152c = dVar;
        this.f76153d = new b[size];
        boolean z11 = true;
        for (int i11 = 0; i11 < size; i11++) {
            f fVarY = zVar.y(i11);
            b bVarI = b.i(fVarY);
            z11 &= bVarI == fVarY;
            this.f76153d[i11] = bVarI;
        }
        this.f76154e = z11 ? p1.H(zVar) : new p1(this.f76153d);
    }
}
