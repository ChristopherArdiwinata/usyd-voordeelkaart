package ag0;

import org.bouncycastle.cms.CMSException;

/* JADX INFO: loaded from: classes6.dex */
public class s extends a0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private nf0.j f2296f;

    s(nf0.j jVar, wf0.a aVar, h hVar, a aVar2) {
        r rVar;
        super(jVar.j(), aVar, hVar, aVar2);
        this.f2296f = jVar;
        nf0.r rVarL = jVar.l();
        boolean zJ = rVarL.j();
        org.bouncycastle.asn1.f fVarH = rVarL.h();
        if (zJ) {
            rVar = new r(org.bouncycastle.asn1.u.v(fVarH).x());
        } else {
            nf0.e eVarH = nf0.e.h(fVarH);
            rVar = new r(eVarH.i(), eVarH.j().x());
        }
        this.f2207a = rVar;
    }

    @Override // ag0.a0
    protected c0 d(y yVar) throws CMSException {
        return ((q) yVar).a(this.f2208b, this.f2209c, this.f2296f.h().x());
    }
}
