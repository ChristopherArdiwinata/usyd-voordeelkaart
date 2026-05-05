package uf0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.a0;
import org.bouncycastle.asn1.r;

/* JADX INFO: loaded from: classes6.dex */
public class b extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a0 f76148a;

    private b(a0 a0Var) {
        this.f76148a = a0Var;
    }

    public static b i(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(a0.v(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        return this.f76148a;
    }

    public a h() {
        if (this.f76148a.size() == 0) {
            return null;
        }
        return a.h(this.f76148a.x(0));
    }

    public a[] j() {
        int size = this.f76148a.size();
        a[] aVarArr = new a[size];
        for (int i11 = 0; i11 != size; i11++) {
            aVarArr[i11] = a.h(this.f76148a.x(i11));
        }
        return aVarArr;
    }

    public boolean l() {
        return this.f76148a.size() > 1;
    }

    public int size() {
        return this.f76148a.size();
    }
}
