package ag0;

import java.io.IOException;
import org.bouncycastle.cms.CMSException;

/* JADX INFO: loaded from: classes6.dex */
public class m extends a0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private nf0.g f2291f;

    m(nf0.g gVar, wf0.a aVar, h hVar, a aVar2) {
        super(gVar.m(), aVar, hVar, aVar2);
        this.f2291f = gVar;
        this.f2207a = new l(gVar.l().i().x());
    }

    @Override // ag0.a0
    protected c0 d(y yVar) throws CMSException, IOException {
        return ((k) yVar).a(this.f2208b, this.f2209c, this.f2291f.h().x());
    }
}
