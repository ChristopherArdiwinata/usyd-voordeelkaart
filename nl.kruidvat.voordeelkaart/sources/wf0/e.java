package wf0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.l1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.u;

/* JADX INFO: loaded from: classes6.dex */
public class e extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f84151a;

    protected e(u uVar) {
        this(uVar.x());
    }

    public static e h(Object obj) {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj != null) {
            return new e(u.v(obj));
        }
        return null;
    }

    public static e i(f0 f0Var, boolean z11) {
        return h(u.w(f0Var, z11));
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        return new l1(j());
    }

    public byte[] j() {
        return ti0.a.f(this.f84151a);
    }

    public e(byte[] bArr) {
        this.f84151a = ti0.a.f(bArr);
    }
}
