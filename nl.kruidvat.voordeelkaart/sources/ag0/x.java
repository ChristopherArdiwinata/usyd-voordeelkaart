package ag0;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.cms.CMSException;

/* JADX INFO: loaded from: classes6.dex */
public class x extends a0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static Map f2308g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static Map f2309h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private nf0.p f2310f;

    static {
        HashMap map = new HashMap();
        f2309h = map;
        org.bouncycastle.asn1.t tVar = b.f2214b;
        map.put(tVar, ti0.e.c(8));
        Map map2 = f2309h;
        org.bouncycastle.asn1.t tVar2 = b.f2222f;
        map2.put(tVar2, ti0.e.c(16));
        Map map3 = f2309h;
        org.bouncycastle.asn1.t tVar3 = b.f2224g;
        map3.put(tVar3, ti0.e.c(16));
        Map map4 = f2309h;
        org.bouncycastle.asn1.t tVar4 = b.f2226h;
        map4.put(tVar4, ti0.e.c(16));
        f2308g.put(tVar, ti0.e.c(192));
        f2308g.put(tVar2, ti0.e.c(128));
        f2308g.put(tVar3, ti0.e.c(192));
        f2308g.put(tVar4, ti0.e.c(256));
    }

    x(nf0.p pVar, wf0.a aVar, h hVar, a aVar2) {
        super(pVar.m(), aVar, hVar, aVar2);
        this.f2310f = pVar;
        this.f2207a = new w();
    }

    @Override // ag0.a0
    protected c0 d(y yVar) throws CMSException, IOException {
        v vVar = (v) yVar;
        wf0.a aVarI = wf0.a.i(wf0.a.i(this.f2310f.m()).l());
        return vVar.f(aVarI, this.f2209c, vVar.b(vVar.d(), e(), ((Integer) f2308g.get(aVarI.h())).intValue()), this.f2310f.h().x());
    }

    public wf0.a e() {
        return this.f2310f.l();
    }
}
