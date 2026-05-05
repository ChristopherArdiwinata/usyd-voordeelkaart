package wh0;

import bh0.g;
import bh0.h;
import bh0.l;
import bh0.m;
import bh0.o;
import ih0.k;
import java.io.IOException;
import org.bouncycastle.asn1.a0;
import org.bouncycastle.asn1.l1;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.s1;
import org.bouncycastle.asn1.z;
import vh0.f;
import xh0.s;
import xh0.y;

/* JADX INFO: loaded from: classes6.dex */
public class b {
    public static rf0.b a(hg0.a aVar, a0 a0Var) throws IOException {
        if (aVar instanceof qi0.a) {
            qi0.a aVar2 = (qi0.a) aVar;
            return new rf0.b(e.E(aVar2.c()), new l1(aVar2.b()), a0Var);
        }
        if (aVar instanceof uh0.b) {
            uh0.b bVar = (uh0.b) aVar;
            return new rf0.b(new wf0.a(g.f10469r, new h(e.R(bVar.b()))), new l1(bVar.c()));
        }
        if (aVar instanceof mh0.a) {
            wf0.a aVar3 = new wf0.a(g.f10473v);
            short[] sArrB = ((mh0.a) aVar).b();
            byte[] bArr = new byte[sArrB.length * 2];
            for (int i11 = 0; i11 != sArrB.length; i11++) {
                ti0.g.l(sArrB[i11], bArr, i11 * 2);
            }
            return new rf0.b(aVar3, new l1(bArr));
        }
        if (aVar instanceof k) {
            k kVar = (k) aVar;
            return new rf0.b(new wf0.a(rf0.a.R0), new l1(ih0.a.f().i(1).c(kVar).b()), a0Var, ih0.a.f().i(1).c(kVar.m()).b());
        }
        if (aVar instanceof ih0.c) {
            ih0.c cVar = (ih0.c) aVar;
            return new rf0.b(new wf0.a(rf0.a.R0), new l1(ih0.a.f().i(cVar.f()).c(cVar).b()), a0Var, ih0.a.f().i(cVar.f()).c(cVar.g().d()).b());
        }
        if (aVar instanceof f) {
            f fVar = (f) aVar;
            return new rf0.b(new wf0.a(e.T(fVar.b())), new l1(fVar.getEncoded()), a0Var, fVar.c());
        }
        if (aVar instanceof sh0.f) {
            sh0.f fVar2 = (sh0.f) aVar;
            return new rf0.b(new wf0.a(e.L(fVar2.b())), fVar2.getEncoded(), a0Var);
        }
        if (aVar instanceof ph0.c) {
            ph0.c cVar2 = (ph0.c) aVar;
            return new rf0.b(new wf0.a(e.C(cVar2.b())), new l1(cVar2.getEncoded()), a0Var);
        }
        if (aVar instanceof dh0.g) {
            dh0.g gVar = (dh0.g) aVar;
            return new rf0.b(new wf0.a(e.q(gVar.b())), new bh0.a(0, gVar.e(), gVar.d(), gVar.f(), gVar.c(), gVar.g(), new bh0.b(gVar.h())), a0Var);
        }
        if (aVar instanceof y) {
            y yVar = (y) aVar;
            return new rf0.b(new wf0.a(g.f10474w, new bh0.k(yVar.c().b(), e.V(yVar.b()))), c(yVar), a0Var);
        }
        if (aVar instanceof s) {
            s sVar = (s) aVar;
            return new rf0.b(new wf0.a(g.F, new l(sVar.c().a(), sVar.c().b(), e.V(sVar.b()))), d(sVar), a0Var);
        }
        if (aVar instanceof pi0.b) {
            pi0.b bVar2 = (pi0.b) aVar;
            return new rf0.b(new wf0.a(g.f10465n), new bh0.e(bVar2.f(), bVar2.e(), bVar2.c(), bVar2.d(), bVar2.g(), e.i(bVar2.b())));
        }
        if (aVar instanceof gh0.e) {
            gh0.e eVar = (gh0.e) aVar;
            return new rf0.b(new wf0.a(e.g(eVar.b())), new l1(eVar.getEncoded()), a0Var);
        }
        if (aVar instanceof rh0.e) {
            rh0.e eVar2 = (rh0.e) aVar;
            return new rf0.b(new wf0.a(e.J(eVar2.b())), new l1(eVar2.getEncoded()), a0Var);
        }
        if (aVar instanceof nh0.c) {
            nh0.c cVar3 = (nh0.c) aVar;
            return new rf0.b(new wf0.a(e.w(cVar3.b())), new l1(cVar3.getEncoded()), a0Var);
        }
        if (aVar instanceof fh0.c) {
            fh0.c cVar4 = (fh0.c) aVar;
            return new rf0.b(new wf0.a(e.e(cVar4.b())), new bh0.c(0, cVar4.f(), cVar4.c(), cVar4.e(), new bh0.d(cVar4.d())), a0Var);
        }
        if (aVar instanceof lh0.f) {
            lh0.f fVar3 = (lh0.f) aVar;
            wf0.a aVar4 = new wf0.a(e.u(fVar3.b()));
            return fVar3.c() == 1 ? new rf0.b(aVar4, new s1(false, 0, new l1(fVar3.f())), a0Var) : fVar3.c() == 2 ? new rf0.b(aVar4, new l1(fVar3.getEncoded()), a0Var) : new rf0.b(aVar4, b(fVar3.f(), fVar3.getEncoded()), a0Var);
        }
        if (aVar instanceof oh0.c) {
            oh0.c cVar5 = (oh0.c) aVar;
            org.bouncycastle.asn1.g gVar2 = new org.bouncycastle.asn1.g();
            gVar2.a(new l1(cVar5.c()));
            gVar2.a(new l1(cVar5.e()));
            gVar2.a(new l1(cVar5.f()));
            gVar2.a(new l1(cVar5.d()));
            return new rf0.b(new wf0.a(e.y(cVar5.b())), new p1(gVar2), a0Var);
        }
        if (aVar instanceof oh0.g) {
            oh0.g gVar3 = (oh0.g) aVar;
            org.bouncycastle.asn1.g gVar4 = new org.bouncycastle.asn1.g();
            gVar4.a(new l1(gVar3.c()));
            gVar4.a(new l1(gVar3.d()));
            gVar4.a(new l1(gVar3.f()));
            gVar4.a(new l1(gVar3.g()));
            gVar4.a(new l1(gVar3.e()));
            return new rf0.b(new wf0.a(e.P(gVar3.b())), new p1(gVar4), a0Var);
        }
        if (aVar instanceof kh0.d) {
            kh0.d dVar = (kh0.d) aVar;
            wf0.a aVar5 = new wf0.a(e.s(dVar.b()));
            return dVar.c() == 1 ? new rf0.b(aVar5, new s1(false, 0, new l1(dVar.d())), a0Var) : dVar.c() == 2 ? new rf0.b(aVar5, new l1(dVar.getEncoded()), a0Var) : new rf0.b(aVar5, b(dVar.d(), dVar.getEncoded()), a0Var);
        }
        if (aVar instanceof eh0.d) {
            eh0.d dVar2 = (eh0.d) aVar;
            return new rf0.b(new wf0.a(e.c(dVar2.b())), new l1(dVar2.getEncoded()), a0Var, dVar2.c().getEncoded());
        }
        if (aVar instanceof ch0.d) {
            ch0.d dVar3 = (ch0.d) aVar;
            return new rf0.b(new wf0.a(e.a(dVar3.b())), new l1(dVar3.getEncoded()), a0Var);
        }
        if (aVar instanceof hh0.e) {
            hh0.e eVar3 = (hh0.e) aVar;
            return new rf0.b(new wf0.a(e.l(eVar3.b())), new l1(eVar3.getEncoded()), a0Var);
        }
        if (aVar instanceof qh0.g) {
            qh0.g gVar5 = (qh0.g) aVar;
            return new rf0.b(new wf0.a(e.G(gVar5.b())), new l1(gVar5.getEncoded()), a0Var);
        }
        if (aVar instanceof jh0.c) {
            jh0.c cVar6 = (jh0.c) aVar;
            return new rf0.b(new wf0.a(e.o(cVar6.b())), new l1(cVar6.getEncoded()), a0Var);
        }
        if (!(aVar instanceof th0.b)) {
            throw new IOException("key parameters not recognized");
        }
        th0.b bVar3 = (th0.b) aVar;
        return new rf0.b(new wf0.a(e.N(bVar3.b())), new l1(bVar3.getEncoded()), a0Var);
    }

    private static z b(byte[] bArr, byte[] bArr2) {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g(2);
        gVar.a(new l1(bArr));
        gVar.a(new l1(bArr2));
        return new p1(gVar);
    }

    private static o c(y yVar) throws IOException {
        byte[] encoded = yVar.getEncoded();
        int iH = yVar.c().h();
        int iB = yVar.c().b();
        int iA = (int) xh0.a0.a(encoded, 0, 4);
        if (!xh0.a0.l(iB, iA)) {
            throw new IllegalArgumentException("index out of bounds");
        }
        byte[] bArrG = xh0.a0.g(encoded, 4, iH);
        int i11 = 4 + iH;
        byte[] bArrG2 = xh0.a0.g(encoded, i11, iH);
        int i12 = i11 + iH;
        byte[] bArrG3 = xh0.a0.g(encoded, i12, iH);
        int i13 = i12 + iH;
        byte[] bArrG4 = xh0.a0.g(encoded, i13, iH);
        int i14 = i13 + iH;
        byte[] bArrG5 = xh0.a0.g(encoded, i14, encoded.length - i14);
        try {
            xh0.a aVar = (xh0.a) xh0.a0.f(bArrG5, xh0.a.class);
            return aVar.c() != (1 << iB) - 1 ? new o(iA, bArrG, bArrG2, bArrG3, bArrG4, bArrG5, aVar.c()) : new o(iA, bArrG, bArrG2, bArrG3, bArrG4, bArrG5);
        } catch (ClassNotFoundException e11) {
            throw new IOException("cannot parse BDS: " + e11.getMessage());
        }
    }

    private static m d(s sVar) throws IOException {
        byte[] encoded = sVar.getEncoded();
        int iF = sVar.c().f();
        int iA = sVar.c().a();
        int i11 = (iA + 7) / 8;
        long jA = (int) xh0.a0.a(encoded, 0, i11);
        if (!xh0.a0.l(iA, jA)) {
            throw new IllegalArgumentException("index out of bounds");
        }
        byte[] bArrG = xh0.a0.g(encoded, i11, iF);
        int i12 = i11 + iF;
        byte[] bArrG2 = xh0.a0.g(encoded, i12, iF);
        int i13 = i12 + iF;
        byte[] bArrG3 = xh0.a0.g(encoded, i13, iF);
        int i14 = i13 + iF;
        byte[] bArrG4 = xh0.a0.g(encoded, i14, iF);
        int i15 = i14 + iF;
        byte[] bArrG5 = xh0.a0.g(encoded, i15, encoded.length - i15);
        try {
            xh0.b bVar = (xh0.b) xh0.a0.f(bArrG5, xh0.b.class);
            return bVar.b() != (1 << iA) - 1 ? new m(jA, bArrG, bArrG2, bArrG3, bArrG4, bArrG5, bVar.b()) : new m(jA, bArrG, bArrG2, bArrG3, bArrG4, bArrG5);
        } catch (ClassNotFoundException e11) {
            throw new IOException("cannot parse BDSStateMap: " + e11.getMessage());
        }
    }
}
