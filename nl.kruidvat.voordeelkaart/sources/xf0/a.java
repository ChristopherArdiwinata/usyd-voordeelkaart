package xf0;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.r;

/* JADX INFO: loaded from: classes6.dex */
public class a extends r implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final BigInteger f87354c = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BigInteger f87355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BigInteger f87356b;

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        g gVar = new g(6);
        gVar.a(new o(f87354c));
        gVar.a(null);
        gVar.a(null);
        gVar.a(null);
        gVar.a(new o(this.f87355a));
        if (this.f87356b != null) {
            gVar.a(new o(this.f87356b));
        }
        return new p1(gVar);
    }
}
