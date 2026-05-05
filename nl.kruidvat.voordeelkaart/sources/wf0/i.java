package wf0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class i extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f84166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f84167b;

    private i(z zVar) {
        int size = zVar.size();
        if (size == 2) {
            this.f84166a = h.h(zVar.y(0));
            this.f84167b = h.h(zVar.y(1));
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + size);
        }
    }

    public static i h(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj != null) {
            return new i(z.w(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        return new p1(this.f84166a, this.f84167b);
    }
}
