package wf0;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class d extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Hashtable f84149a = new Hashtable();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Vector f84150b = new Vector();

    private d(z zVar) {
        Enumeration enumerationA = zVar.A();
        while (enumerationA.hasMoreElements()) {
            c cVarL = c.l(enumerationA.nextElement());
            if (this.f84149a.containsKey(cVarL.i()) && !ti0.h.c("org.bouncycastle.x509.ignore_repeated_extensions")) {
                throw new IllegalArgumentException("repeated extension found: " + cVarL.i());
            }
            this.f84149a.put(cVarL.i(), cVarL);
            this.f84150b.addElement(cVarL.i());
        }
    }

    public static d i(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(z.w(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g(this.f84150b.size());
        Enumeration enumerationElements = this.f84150b.elements();
        while (enumerationElements.hasMoreElements()) {
            gVar.a((c) this.f84149a.get((t) enumerationElements.nextElement()));
        }
        return new p1(gVar);
    }

    public c h(t tVar) {
        return (c) this.f84149a.get(tVar);
    }
}
