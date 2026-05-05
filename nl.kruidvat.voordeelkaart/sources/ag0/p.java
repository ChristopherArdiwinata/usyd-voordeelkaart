package ag0;

import java.io.IOException;
import java.util.List;
import org.bouncycastle.cms.CMSException;

/* JADX INFO: loaded from: classes6.dex */
public class p extends a0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private nf0.i f2293f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private org.bouncycastle.asn1.u f2294g;

    p(nf0.i iVar, z zVar, org.bouncycastle.asn1.u uVar, wf0.a aVar, h hVar, a aVar2) {
        super(iVar.j(), aVar, hVar, aVar2);
        this.f2293f = iVar;
        this.f2207a = zVar;
        this.f2294g = uVar;
    }

    private wf0.f e(t tVar) throws CMSException {
        throw new CMSException("No support for 'originator' as IssuerAndSerialNumber or SubjectKeyIdentifier");
    }

    private wf0.f f(wf0.a aVar, nf0.m mVar) {
        return new wf0.f(aVar, mVar.j().v());
    }

    private wf0.f g(wf0.a aVar, nf0.k kVar) throws CMSException, IOException {
        nf0.m mVarL = kVar.l();
        if (mVarL != null) {
            return f(aVar, mVarL);
        }
        nf0.e eVarJ = kVar.j();
        return e(eVarJ != null ? new t(eVarJ.i(), eVarJ.j().x()) : new t(kVar.m().j()));
    }

    static void h(List list, nf0.i iVar, wf0.a aVar, h hVar, a aVar2) {
        org.bouncycastle.asn1.z zVarM = iVar.m();
        for (int i11 = 0; i11 < zVarM.size(); i11++) {
            nf0.q qVarJ = nf0.q.j(zVarM.y(i11));
            nf0.h hVarI = qVarJ.i();
            nf0.e eVarI = hVarI.i();
            list.add(new p(iVar, eVarI != null ? new o(eVarI.i(), eVarI.j().x()) : new o(hVarI.j().j().x()), qVarJ.h(), aVar, hVar, aVar2));
        }
    }

    @Override // ag0.a0
    protected c0 d(y yVar) throws CMSException, IOException {
        n nVar = (n) yVar;
        return nVar.c(this.f2208b, this.f2209c, g(nVar.e(), this.f2293f.l()), this.f2293f.n(), this.f2294g.x());
    }
}
