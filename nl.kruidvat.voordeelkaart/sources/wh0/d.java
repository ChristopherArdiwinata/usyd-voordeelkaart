package wh0;

import bh0.g;
import bh0.h;
import bh0.k;
import bh0.n;
import bh0.p;
import ih0.l;
import java.io.IOException;
import org.bouncycastle.asn1.l1;
import org.bouncycastle.asn1.p1;
import wf0.f;
import xh0.t;
import xh0.z;

/* JADX INFO: loaded from: classes6.dex */
public class d {
    public static f a(hg0.a aVar) throws IOException {
        if (aVar instanceof qi0.b) {
            qi0.b bVar = (qi0.b) aVar;
            return new f(e.E(bVar.c()), bVar.b());
        }
        if (aVar instanceof uh0.c) {
            uh0.c cVar = (uh0.c) aVar;
            return new f(new wf0.a(g.f10469r, new h(e.R(cVar.b()))), cVar.c());
        }
        if (aVar instanceof mh0.b) {
            return new f(new wf0.a(g.f10473v), ((mh0.b) aVar).b());
        }
        if (aVar instanceof l) {
            return new f(new wf0.a(rf0.a.R0), ih0.a.f().i(1).c((l) aVar).b());
        }
        if (aVar instanceof ih0.d) {
            ih0.d dVar = (ih0.d) aVar;
            return new f(new wf0.a(rf0.a.R0), ih0.a.f().i(dVar.c()).c(dVar.d()).b());
        }
        if (aVar instanceof sh0.g) {
            sh0.g gVar = (sh0.g) aVar;
            return new f(new wf0.a(e.L(gVar.b())), gVar.getEncoded());
        }
        if (aVar instanceof vh0.g) {
            vh0.g gVar2 = (vh0.g) aVar;
            return new f(new wf0.a(e.T(gVar2.b())), gVar2.getEncoded());
        }
        if (aVar instanceof dh0.h) {
            dh0.h hVar = (dh0.h) aVar;
            return new f(new wf0.a(e.q(hVar.b())), hVar.getEncoded());
        }
        if (aVar instanceof z) {
            z zVar = (z) aVar;
            byte[] bArrD = zVar.d();
            byte[] bArrE = zVar.e();
            byte[] encoded = zVar.getEncoded();
            return encoded.length > bArrD.length + bArrE.length ? new f(new wf0.a(kg0.a.f44650a), new l1(encoded)) : new f(new wf0.a(g.f10474w, new k(zVar.c().b(), e.V(zVar.b()))), new p(bArrD, bArrE));
        }
        if (aVar instanceof t) {
            t tVar = (t) aVar;
            byte[] bArrD2 = tVar.d();
            byte[] bArrE2 = tVar.e();
            byte[] encoded2 = tVar.getEncoded();
            return encoded2.length > bArrD2.length + bArrE2.length ? new f(new wf0.a(kg0.a.f44651b), new l1(encoded2)) : new f(new wf0.a(g.F, new bh0.l(tVar.c().a(), tVar.c().b(), e.V(tVar.b()))), new n(tVar.d(), tVar.e()));
        }
        if (aVar instanceof pi0.c) {
            pi0.c cVar2 = (pi0.c) aVar;
            return new f(new wf0.a(g.f10465n), new bh0.f(cVar2.d(), cVar2.e(), cVar2.c(), e.i(cVar2.b())));
        }
        if (aVar instanceof gh0.f) {
            gh0.f fVar = (gh0.f) aVar;
            return new f(new wf0.a(e.g(fVar.b())), new l1(fVar.getEncoded()));
        }
        if (aVar instanceof rh0.f) {
            rh0.f fVar2 = (rh0.f) aVar;
            return new f(new wf0.a(e.J(fVar2.b())), new p1(new l1(fVar2.getEncoded())));
        }
        if (aVar instanceof ph0.d) {
            ph0.d dVar2 = (ph0.d) aVar;
            return new f(new wf0.a(e.C(dVar2.b())), new l1(dVar2.getEncoded()));
        }
        if (aVar instanceof nh0.d) {
            nh0.d dVar3 = (nh0.d) aVar;
            return new f(new wf0.a(e.w(dVar3.b())), dVar3.getEncoded());
        }
        if (aVar instanceof fh0.d) {
            fh0.d dVar4 = (fh0.d) aVar;
            byte[] bArrC = dVar4.c();
            wf0.a aVar2 = new wf0.a(e.e(dVar4.b()));
            byte[] bArr = new byte[bArrC.length + 1];
            bArr[0] = (byte) dVar4.b().a();
            System.arraycopy(bArrC, 0, bArr, 1, bArrC.length);
            return new f(aVar2, bArr);
        }
        if (aVar instanceof lh0.g) {
            lh0.g gVar3 = (lh0.g) aVar;
            return new f(new wf0.a(e.u(gVar3.b())), gVar3.getEncoded());
        }
        if (aVar instanceof oh0.d) {
            oh0.d dVar5 = (oh0.d) aVar;
            return new f(new wf0.a(e.y(dVar5.b())), new l1(dVar5.getEncoded()));
        }
        if (aVar instanceof oh0.h) {
            oh0.h hVar2 = (oh0.h) aVar;
            return new f(new wf0.a(e.P(hVar2.b())), new l1(hVar2.getEncoded()));
        }
        if (aVar instanceof eh0.e) {
            eh0.e eVar = (eh0.e) aVar;
            return new f(new wf0.a(e.c(eVar.b())), eVar.getEncoded());
        }
        if (aVar instanceof kh0.e) {
            kh0.e eVar2 = (kh0.e) aVar;
            return new f(new wf0.a(e.s(eVar2.b())), eVar2.getEncoded());
        }
        if (aVar instanceof ch0.e) {
            ch0.e eVar3 = (ch0.e) aVar;
            return new f(new wf0.a(e.a(eVar3.b())), eVar3.getEncoded());
        }
        if (aVar instanceof hh0.f) {
            hh0.f fVar3 = (hh0.f) aVar;
            return new f(new wf0.a(e.l(fVar3.b())), fVar3.getEncoded());
        }
        if (aVar instanceof qh0.h) {
            qh0.h hVar3 = (qh0.h) aVar;
            return new f(new wf0.a(e.G(hVar3.b())), new l1(hVar3.getEncoded()));
        }
        if (aVar instanceof jh0.d) {
            jh0.d dVar6 = (jh0.d) aVar;
            return new f(new wf0.a(e.o(dVar6.b())), new l1(dVar6.getEncoded()));
        }
        if (!(aVar instanceof th0.c)) {
            throw new IOException("key parameters not recognized");
        }
        th0.c cVar3 = (th0.c) aVar;
        return new f(new wf0.a(e.N(cVar3.b())), new l1(cVar3.getEncoded()));
    }
}
