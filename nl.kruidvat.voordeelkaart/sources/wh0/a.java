package wh0;

import bh0.h;
import bh0.i;
import bh0.j;
import bh0.k;
import bh0.l;
import bh0.m;
import java.io.IOException;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.l1;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.z;
import ti0.g;
import wh0.c;
import xh0.a0;
import xh0.r;
import xh0.s;
import xh0.x;
import xh0.y;

/* JADX INFO: loaded from: classes6.dex */
public class a {
    private static short[] a(byte[] bArr) {
        int length = bArr.length / 2;
        short[] sArr = new short[length];
        for (int i11 = 0; i11 != length; i11++) {
            sArr[i11] = g.g(bArr, i11 * 2);
        }
        return sArr;
    }

    public static hg0.a b(rf0.b bVar) throws IOException {
        if (bVar == null) {
            throw new IllegalArgumentException("keyInfo array null");
        }
        wf0.a aVarL = bVar.l();
        t tVarH = aVarL.h();
        if (tVarH.D(bh0.g.W)) {
            return new qi0.a(e.F(aVarL), u.v(bVar.o()).x());
        }
        if (tVarH.o(bh0.g.f10469r)) {
            return new uh0.b(u.v(bVar.o()).x(), e.S(h.h(aVarL.l())));
        }
        if (tVarH.o(bh0.g.f10473v)) {
            return new mh0.a(a(u.v(bVar.o()).x()));
        }
        if (tVarH.o(rf0.a.R0)) {
            byte[] bArrX = c(bVar.j(), 64).x();
            org.bouncycastle.asn1.b bVarM = bVar.m();
            if (bVarM != null) {
                return ih0.c.d(ti0.a.m(bArrX, 4, bArrX.length), bVarM.y());
            }
            return ih0.c.c(ti0.a.m(bArrX, 4, bArrX.length));
        }
        if (tVarH.D(lf0.a.f48168a0) || tVarH.D(lf0.a.L0)) {
            vh0.e eVarU = e.U(tVarH);
            f fVarO = bVar.o();
            if (!(fVarO instanceof z)) {
                return new vh0.f(eVarU, u.v(fVarO).x());
            }
            i iVarH = i.h(fVarO);
            j jVarI = iVarH.i();
            return new vh0.f(eVarU, iVarH.l(), iVarH.j(), jVarI.j(), jVarI.i());
        }
        if (e.Q.containsKey(tVarH)) {
            sh0.e eVarM = e.M(tVarH);
            return new sh0.f(eVarM, c(bVar.j(), eVarM.a() * 4).x());
        }
        if (tVarH.D(lf0.a.f48266o1)) {
            return new ph0.c(e.D(tVarH), u.v(bVar.o()).x());
        }
        if (tVarH.D(lf0.a.C2)) {
            bh0.a aVarM = bh0.a.m(bVar.o());
            return new dh0.g(e.r(tVarH), aVarM.j(), aVarM.i(), aVarM.l(), aVarM.h(), aVarM.n());
        }
        if (tVarH.D(lf0.a.N2)) {
            return new gh0.e(e.h(tVarH), u.v(bVar.o()).x());
        }
        if (tVarH.D(lf0.a.U2)) {
            return new rh0.e(e.K(tVarH), u.v(bVar.o()).x());
        }
        if (tVarH.D(lf0.a.f48316w3)) {
            return new nh0.c(e.x(tVarH), u.v(bVar.o()).x());
        }
        if (tVarH.o(qf0.a.X0) || tVarH.o(qf0.a.Y0) || tVarH.o(qf0.a.Z0)) {
            ASN1Primitive aSN1PrimitiveD = d(bVar.j(), 64);
            lh0.e eVarV = e.v(tVarH);
            lh0.g gVarB = bVar.m() != null ? c.j.b(eVarV, bVar.m()) : null;
            if (aSN1PrimitiveD instanceof u) {
                return new lh0.f(eVarV, ((u) aSN1PrimitiveD).x(), gVarB);
            }
            if (!(aSN1PrimitiveD instanceof z)) {
                throw new IllegalArgumentException("invalid " + eVarV.b() + " private key");
            }
            z zVar = (z) aSN1PrimitiveD;
            byte[] bArrX2 = u.v(zVar.y(0)).x();
            byte[] bArrX3 = u.v(zVar.y(1)).x();
            lh0.f fVar = new lh0.f(eVarV, bArrX2, gVarB);
            if (ti0.a.k(fVar.getEncoded(), bArrX3)) {
                return fVar;
            }
            throw new IllegalArgumentException("inconsistent " + eVarV.b() + " private key");
        }
        if (tVarH.D(lf0.a.L3)) {
            z zVarW = z.w(bVar.o());
            return new oh0.c(e.z(tVarH), u.v(zVarW.y(0)).x(), u.v(zVarW.y(1)).x(), u.v(zVarW.y(2)).x(), u.v(zVarW.y(3)).x());
        }
        if (tVarH.D(lf0.a.S3)) {
            z zVarW2 = z.w(bVar.o());
            return new oh0.g(e.Q(tVarH), u.v(zVarW2.y(0)).x(), u.v(zVarW2.y(1)).x(), u.v(zVarW2.y(2)).x(), u.v(zVarW2.y(3)).x(), u.v(zVarW2.y(4)).x());
        }
        if (e.O.containsKey(tVarH)) {
            ASN1Primitive aSN1PrimitiveD2 = d(bVar.j(), 32);
            kh0.c cVarT = e.t(tVarH);
            kh0.e eVarB = bVar.m() != null ? c.i.b(cVarT, bVar.m()) : null;
            if (aSN1PrimitiveD2 instanceof u) {
                return new kh0.d(cVarT, ((u) aSN1PrimitiveD2).x(), eVarB);
            }
            if (!(aSN1PrimitiveD2 instanceof z)) {
                throw new IllegalArgumentException("invalid " + cVarT.b() + " private key");
            }
            z zVar2 = (z) aSN1PrimitiveD2;
            byte[] bArrX4 = u.v(zVar2.y(0)).x();
            byte[] bArrX5 = u.v(zVar2.y(1)).x();
            kh0.d dVar = new kh0.d(cVarT, bArrX4, eVarB);
            if (ti0.a.k(dVar.getEncoded(), bArrX5)) {
                return dVar;
            }
            throw new IllegalArgumentException("inconsistent " + cVarT.b() + " private key");
        }
        if (tVarH.o(lf0.a.S1) || tVarH.o(lf0.a.T1) || tVarH.o(lf0.a.U1)) {
            f fVarO2 = bVar.o();
            eh0.c cVarD = e.d(tVarH);
            if (!(fVarO2 instanceof z)) {
                if (!(fVarO2 instanceof l1)) {
                    throw new IOException("not supported");
                }
                byte[] bArrX6 = u.v(fVarO2).x();
                return bVar.m() != null ? new eh0.d(cVarD, bArrX6, c.d.b(cVarD, bVar.m())) : new eh0.d(cVarD, bArrX6, null);
            }
            z zVarW3 = z.w(fVarO2);
            int iC = o.v(zVarW3.y(0)).C();
            if (iC == 0) {
                if (bVar.m() != null) {
                    return new eh0.d(cVarD, org.bouncycastle.asn1.b.w(zVarW3.y(1)).y(), org.bouncycastle.asn1.b.w(zVarW3.y(2)).y(), org.bouncycastle.asn1.b.w(zVarW3.y(3)).y(), org.bouncycastle.asn1.b.w(zVarW3.y(4)).y(), org.bouncycastle.asn1.b.w(zVarW3.y(5)).y(), org.bouncycastle.asn1.b.w(zVarW3.y(6)).y(), c.d.b(cVarD, bVar.m()).d());
                }
                return new eh0.d(cVarD, org.bouncycastle.asn1.b.w(zVarW3.y(1)).y(), org.bouncycastle.asn1.b.w(zVarW3.y(2)).y(), org.bouncycastle.asn1.b.w(zVarW3.y(3)).y(), org.bouncycastle.asn1.b.w(zVarW3.y(4)).y(), org.bouncycastle.asn1.b.w(zVarW3.y(5)).y(), org.bouncycastle.asn1.b.w(zVarW3.y(6)).y(), null);
            }
            throw new IOException("unknown private key version: " + iC);
        }
        if (tVarH.o(lf0.a.H1) || tVarH.o(lf0.a.K1)) {
            bh0.c cVarJ = bh0.c.j(bVar.o());
            return new fh0.c(e.f(tVarH), cVarJ.m(), cVarJ.i(), cVarJ.h(), cVarJ.l().h());
        }
        if (tVarH.D(lf0.a.Z3)) {
            byte[] bArrX7 = u.v(bVar.o()).x();
            ch0.c cVarB = e.b(tVarH);
            return new ch0.d(cVarB, ti0.a.m(bArrX7, 0, cVarB.b()), ti0.a.m(bArrX7, cVarB.b(), cVarB.b() * 2), ti0.a.m(bArrX7, cVarB.b() * 2, bArrX7.length));
        }
        if (tVarH.D(lf0.a.f48193d4)) {
            return new hh0.e(e.m(tVarH), u.v(bVar.o()).x());
        }
        if (tVarH.D(lf0.a.f48273p2)) {
            return new qh0.g(e.H(tVarH), u.v(bVar.o()).x());
        }
        if (tVarH.o(bh0.g.f10474w)) {
            k kVarI = k.i(aVarL.l());
            t tVarH2 = kVarI.j().h();
            bh0.o oVarJ = bh0.o.j(bVar.o());
            try {
                y.b bVarO = new y.b(new x(kVarI.h(), e.j(tVarH2))).l(oVarJ.i()).q(oVarJ.p()).p(oVarJ.o()).n(oVarJ.m()).o(oVarJ.n());
                if (oVarJ.q() != 0) {
                    bVarO.m(oVarJ.l());
                }
                if (oVarJ.h() != null) {
                    bVarO.k(((xh0.a) a0.f(oVarJ.h(), xh0.a.class)).h(tVarH2));
                }
                return bVarO.j();
            } catch (ClassNotFoundException e11) {
                throw new IOException("ClassNotFoundException processing BDS state: " + e11.getMessage());
            }
        }
        if (!tVarH.o(bh0.g.F)) {
            if (tVarH.o(bh0.g.f10465n)) {
                bh0.e eVarL = bh0.e.l(bVar.o());
                return new pi0.b(eVarL.n(), eVarL.m(), eVarL.i(), eVarL.j(), eVarL.o(), e.k(eVarL.h().h()));
            }
            if (tVarH.D(lf0.a.f48221h4)) {
                return new jh0.c(e.p(tVarH), u.v(bVar.o()).x());
            }
            if (tVarH.D(lf0.a.f48305u4)) {
                return new th0.b(e.O(tVarH), u.v(bVar.o()).x());
            }
            throw new RuntimeException("algorithm identifier in private key not recognised");
        }
        l lVarI = l.i(aVarL.l());
        t tVarH3 = lVarI.l().h();
        try {
            m mVarJ = m.j(bVar.o());
            s.b bVarP = new s.b(new r(lVarI.h(), lVarI.j(), e.j(tVarH3))).m(mVarJ.i()).r(mVarJ.p()).q(mVarJ.o()).o(mVarJ.m()).p(mVarJ.n());
            if (mVarJ.q() != 0) {
                bVarP.n(mVarJ.l());
            }
            if (mVarJ.h() != null) {
                bVarP.l(((xh0.b) a0.f(mVarJ.h(), xh0.b.class)).f(tVarH3));
            }
            return bVarP.k();
        } catch (ClassNotFoundException e12) {
            throw new IOException("ClassNotFoundException processing BDS state: " + e12.getMessage());
        }
    }

    private static u c(u uVar, int i11) throws IOException {
        u uVarB;
        byte[] bArrX = uVar.x();
        return (bArrX.length == i11 || (uVarB = e.B(bArrX)) == null) ? uVar : u.v(uVarB);
    }

    private static ASN1Primitive d(u uVar, int i11) throws IOException {
        byte[] bArrX = uVar.x();
        if (bArrX.length == i11) {
            return uVar;
        }
        ASN1Primitive aSN1PrimitiveA = e.A(bArrX);
        return aSN1PrimitiveA instanceof u ? u.v(aSN1PrimitiveA) : aSN1PrimitiveA instanceof z ? z.w(aSN1PrimitiveA) : uVar;
    }
}
