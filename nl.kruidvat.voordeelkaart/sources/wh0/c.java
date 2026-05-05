package wh0;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.ASN1Primitive;
import xh0.t;
import xh0.z;

/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map f84237a;

    private static class a0 extends y {
        private a0() {
            super();
        }

        @Override // wh0.c.y
        hg0.a a(wf0.f fVar, Object obj) throws IOException {
            t.b bVarF;
            bh0.l lVarI = bh0.l.i(fVar.h().l());
            if (lVarI != null) {
                org.bouncycastle.asn1.t tVarH = lVarI.l().h();
                bh0.p pVarH = bh0.p.h(fVar.m());
                bVarF = new t.b(new xh0.r(lVarI.h(), lVarI.j(), wh0.e.j(tVarH))).g(pVarH.i()).h(pVarH.j());
            } else {
                byte[] bArrX = org.bouncycastle.asn1.u.v(fVar.m()).x();
                bVarF = new t.b(xh0.r.i(ti0.g.a(bArrX, 0))).f(bArrX);
            }
            return bVarF.e();
        }
    }

    private static class b extends y {
        private b() {
            super();
        }

        @Override // wh0.c.y
        hg0.a a(wf0.f fVar, Object obj) throws IOException {
            try {
                return new ch0.e(wh0.e.b(fVar.h().h()), org.bouncycastle.asn1.u.v(fVar.m()).x());
            } catch (Exception unused) {
                return new ch0.e(wh0.e.b(fVar.h().h()), fVar.l().y());
            }
        }
    }

    /* JADX INFO: renamed from: wh0.c$c, reason: collision with other inner class name */
    private static class C1253c extends y {
        private C1253c() {
            super();
        }

        @Override // wh0.c.y
        hg0.a a(wf0.f fVar, Object obj) throws IOException {
            try {
                return new dh0.h(wh0.e.r(fVar.h().h()), bh0.b.h(fVar.m()).i());
            } catch (Exception unused) {
                return new dh0.h(wh0.e.r(fVar.h().h()), fVar.l().y());
            }
        }
    }

    static class d extends y {
        d() {
            super();
        }

        static eh0.e b(eh0.c cVar, org.bouncycastle.asn1.b bVar) {
            try {
                ASN1Primitive aSN1PrimitiveP = ASN1Primitive.p(bVar.y());
                if (!(aSN1PrimitiveP instanceof org.bouncycastle.asn1.z)) {
                    return new eh0.e(cVar, org.bouncycastle.asn1.u.v(aSN1PrimitiveP).x());
                }
                org.bouncycastle.asn1.z zVarW = org.bouncycastle.asn1.z.w(aSN1PrimitiveP);
                return new eh0.e(cVar, org.bouncycastle.asn1.u.v(zVarW.y(0)).x(), org.bouncycastle.asn1.u.v(zVarW.y(1)).x());
            } catch (Exception unused) {
                return new eh0.e(cVar, bVar.y());
            }
        }

        @Override // wh0.c.y
        hg0.a a(wf0.f fVar, Object obj) throws IOException {
            return b(wh0.e.d(fVar.h().h()), fVar.l());
        }
    }

    private static class e extends y {
        private e() {
            super();
        }

        @Override // wh0.c.y
        hg0.a a(wf0.f fVar, Object obj) throws IOException {
            byte[] bArrY = fVar.l().y();
            return new fh0.d(wh0.e.f(fVar.h().h()), ti0.a.m(bArrY, 1, bArrY.length));
        }
    }

    private static class f extends y {
        private f() {
            super();
        }

        @Override // wh0.c.y
        hg0.a a(wf0.f fVar, Object obj) throws IOException {
            return new gh0.f(wh0.e.h(fVar.h().h()), org.bouncycastle.asn1.u.v(fVar.m()).x());
        }
    }

    private static class g extends y {
        private g() {
            super();
        }

        @Override // wh0.c.y
        hg0.a a(wf0.f fVar, Object obj) throws IOException {
            try {
                return new hh0.f(wh0.e.m(fVar.h().h()), org.bouncycastle.asn1.u.v(fVar.m()).x());
            } catch (Exception unused) {
                return new hh0.f(wh0.e.m(fVar.h().h()), fVar.l().y());
            }
        }
    }

    private static class h extends y {
        private h() {
            super();
        }

        private ih0.j b(byte[] bArr) throws IOException {
            return ih0.d.b(bArr);
        }

        @Override // wh0.c.y
        hg0.a a(wf0.f fVar, Object obj) throws IOException {
            byte[] bArrY = fVar.l().y();
            org.bouncycastle.asn1.u uVar = (org.bouncycastle.asn1.u) wh0.e.A(bArrY);
            return uVar != null ? b(uVar.x()) : b(bArrY);
        }
    }

    static class i extends y {
        i() {
            super();
        }

        static kh0.e b(kh0.c cVar, org.bouncycastle.asn1.b bVar) {
            try {
                ASN1Primitive aSN1PrimitiveP = ASN1Primitive.p(bVar.y());
                if (!(aSN1PrimitiveP instanceof org.bouncycastle.asn1.z)) {
                    return new kh0.e(cVar, org.bouncycastle.asn1.u.v(aSN1PrimitiveP).x());
                }
                org.bouncycastle.asn1.z zVarW = org.bouncycastle.asn1.z.w(aSN1PrimitiveP);
                return new kh0.e(cVar, org.bouncycastle.asn1.u.v(zVarW.y(0)).x(), org.bouncycastle.asn1.u.v(zVarW.y(1)).x());
            } catch (Exception unused) {
                return new kh0.e(cVar, bVar.y());
            }
        }

        @Override // wh0.c.y
        hg0.a a(wf0.f fVar, Object obj) throws IOException {
            return b(wh0.e.t(fVar.h().h()), fVar.l());
        }
    }

    static class j extends y {
        j() {
            super();
        }

        static lh0.g b(lh0.e eVar, org.bouncycastle.asn1.b bVar) {
            try {
                ASN1Primitive aSN1PrimitiveP = ASN1Primitive.p(bVar.y());
                if (!(aSN1PrimitiveP instanceof org.bouncycastle.asn1.z)) {
                    return new lh0.g(eVar, org.bouncycastle.asn1.u.v(aSN1PrimitiveP).x());
                }
                org.bouncycastle.asn1.z zVarW = org.bouncycastle.asn1.z.w(aSN1PrimitiveP);
                return new lh0.g(eVar, org.bouncycastle.asn1.u.v(zVarW.y(0)).x(), org.bouncycastle.asn1.u.v(zVarW.y(1)).x());
            } catch (Exception unused) {
                return new lh0.g(eVar, bVar.y());
            }
        }

        @Override // wh0.c.y
        hg0.a a(wf0.f fVar, Object obj) throws IOException {
            return new lh0.g(wh0.e.v(fVar.h().h()), fVar.l().y());
        }
    }

    private static class k extends y {
        private k() {
            super();
        }

        @Override // wh0.c.y
        hg0.a a(wf0.f fVar, Object obj) throws IOException {
            return new jh0.d(wh0.e.p(fVar.h().h()), org.bouncycastle.asn1.u.v(fVar.m()).x());
        }
    }

    private static class l extends y {
        private l() {
            super();
        }

        @Override // wh0.c.y
        hg0.a a(wf0.f fVar, Object obj) throws IOException {
            bh0.f fVarJ = bh0.f.j(fVar.m());
            return new pi0.c(fVarJ.l(), fVarJ.m(), fVarJ.i(), wh0.e.k(fVarJ.h().h()));
        }
    }

    private static class m extends y {
        private m() {
            super();
        }

        @Override // wh0.c.y
        hg0.a a(wf0.f fVar, Object obj) throws IOException {
            return new mh0.b(fVar.l().v());
        }
    }

    private static class n extends y {
        private n() {
            super();
        }

        @Override // wh0.c.y
        hg0.a a(wf0.f fVar, Object obj) throws IOException {
            return new oh0.d(wh0.e.z(fVar.h().h()), org.bouncycastle.asn1.u.v(fVar.m()).x());
        }
    }

    private static class o extends y {
        private o() {
            super();
        }

        private nh0.d b(wf0.f fVar, byte[] bArr) {
            return new nh0.d(wh0.e.x(fVar.h().h()), bArr);
        }

        @Override // wh0.c.y
        hg0.a a(wf0.f fVar, Object obj) throws IOException {
            byte[] bArrY = fVar.l().y();
            org.bouncycastle.asn1.u uVarB = wh0.e.B(bArrY);
            return uVarB != null ? b(fVar, uVarB.x()) : b(fVar, bArrY);
        }
    }

    private static class p extends y {
        private p() {
            super();
        }

        @Override // wh0.c.y
        hg0.a a(wf0.f fVar, Object obj) throws IOException {
            return new ph0.d(wh0.e.D(fVar.h().h()), org.bouncycastle.asn1.u.v(fVar.m()).x());
        }
    }

    private static class q extends y {
        private q() {
            super();
        }

        @Override // wh0.c.y
        hg0.a a(wf0.f fVar, Object obj) throws IOException {
            return new qi0.b(wh0.e.F(fVar.h()), fVar.l().y());
        }
    }

    private static class r extends y {
        private r() {
            super();
        }

        @Override // wh0.c.y
        hg0.a a(wf0.f fVar, Object obj) throws IOException {
            return new qh0.h(wh0.e.H(fVar.h().h()), org.bouncycastle.asn1.u.v(fVar.m()).x());
        }
    }

    private static class s extends y {
        private s() {
            super();
        }

        @Override // wh0.c.y
        hg0.a a(wf0.f fVar, Object obj) throws IOException {
            return new rh0.f(wh0.e.K(fVar.h().h()), org.bouncycastle.asn1.u.v(org.bouncycastle.asn1.z.w(fVar.m()).y(0)).x());
        }
    }

    private static class t extends y {
        private t() {
            super();
        }

        @Override // wh0.c.y
        hg0.a a(wf0.f fVar, Object obj) throws IOException {
            try {
                byte[] bArrX = org.bouncycastle.asn1.u.v(fVar.m()).x();
                return new sh0.g(wh0.e.M(fVar.h().h()), ti0.a.m(bArrX, 4, bArrX.length));
            } catch (Exception unused) {
                return new sh0.g(wh0.e.M(fVar.h().h()), fVar.l().y());
            }
        }
    }

    private static class u extends y {
        private u() {
            super();
        }

        @Override // wh0.c.y
        hg0.a a(wf0.f fVar, Object obj) throws IOException {
            return new oh0.h(wh0.e.Q(fVar.h().h()), org.bouncycastle.asn1.u.v(fVar.m()).x());
        }
    }

    private static class v extends y {
        private v() {
            super();
        }

        @Override // wh0.c.y
        hg0.a a(wf0.f fVar, Object obj) throws IOException {
            return new uh0.c(fVar.l().v(), wh0.e.S(bh0.h.h(fVar.h().l())));
        }
    }

    private static class w extends y {
        private w() {
            super();
        }

        @Override // wh0.c.y
        hg0.a a(wf0.f fVar, Object obj) throws IOException {
            try {
                byte[] bArrX = org.bouncycastle.asn1.u.v(fVar.m()).x();
                return new vh0.g(wh0.e.U(fVar.h().h()), ti0.a.m(bArrX, 4, bArrX.length));
            } catch (Exception unused) {
                return new vh0.g(wh0.e.U(fVar.h().h()), fVar.l().y());
            }
        }
    }

    private static class x extends y {
        private x() {
            super();
        }

        @Override // wh0.c.y
        hg0.a a(wf0.f fVar, Object obj) throws IOException {
            return new th0.c(wh0.e.O(fVar.h().h()), org.bouncycastle.asn1.u.v(fVar.m()).x());
        }
    }

    private static abstract class y {
        private y() {
        }

        abstract hg0.a a(wf0.f fVar, Object obj) throws IOException;
    }

    private static class z extends y {
        private z() {
            super();
        }

        @Override // wh0.c.y
        hg0.a a(wf0.f fVar, Object obj) throws IOException {
            z.b bVarF;
            bh0.k kVarI = bh0.k.i(fVar.h().l());
            if (kVarI != null) {
                org.bouncycastle.asn1.t tVarH = kVarI.j().h();
                bh0.p pVarH = bh0.p.h(fVar.m());
                bVarF = new z.b(new xh0.x(kVarI.h(), wh0.e.j(tVarH))).g(pVarH.i()).h(pVarH.j());
            } else {
                byte[] bArrX = org.bouncycastle.asn1.u.v(fVar.m()).x();
                bVarF = new z.b(xh0.x.k(ti0.g.a(bArrX, 0))).f(bArrX);
            }
            return bVarF.e();
        }
    }

    static {
        HashMap map = new HashMap();
        f84237a = map;
        map.put(bh0.g.X, new q());
        f84237a.put(bh0.g.Y, new q());
        f84237a.put(bh0.g.f10469r, new v());
        f84237a.put(bh0.g.f10473v, new m());
        f84237a.put(bh0.g.f10474w, new z());
        f84237a.put(bh0.g.F, new a0());
        f84237a.put(kg0.a.f44650a, new z());
        f84237a.put(kg0.a.f44651b, new a0());
        f84237a.put(rf0.a.R0, new h());
        f84237a.put(bh0.g.f10465n, new l());
        f84237a.put(lf0.a.f48168a0, new w());
        f84237a.put(lf0.a.f48175b0, new w());
        f84237a.put(lf0.a.f48182c0, new w());
        f84237a.put(lf0.a.f48189d0, new w());
        f84237a.put(lf0.a.f48196e0, new w());
        f84237a.put(lf0.a.f48203f0, new w());
        f84237a.put(lf0.a.f48210g0, new w());
        f84237a.put(lf0.a.f48217h0, new w());
        f84237a.put(lf0.a.f48224i0, new w());
        f84237a.put(lf0.a.f48231j0, new w());
        f84237a.put(lf0.a.f48238k0, new w());
        f84237a.put(lf0.a.f48245l0, new w());
        f84237a.put(lf0.a.f48252m0, new w());
        f84237a.put(lf0.a.f48259n0, new w());
        f84237a.put(lf0.a.f48265o0, new w());
        f84237a.put(lf0.a.f48271p0, new w());
        f84237a.put(lf0.a.f48277q0, new w());
        f84237a.put(lf0.a.f48283r0, new w());
        f84237a.put(lf0.a.f48289s0, new w());
        f84237a.put(lf0.a.f48319x0, new w());
        f84237a.put(lf0.a.f48325y0, new w());
        f84237a.put(lf0.a.D0, new w());
        f84237a.put(lf0.a.E0, new w());
        f84237a.put(lf0.a.J0, new w());
        f84237a.put(lf0.a.K0, new w());
        f84237a.put(lf0.a.N0, new w());
        f84237a.put(lf0.a.M0, new w());
        f84237a.put(lf0.a.T0, new w());
        f84237a.put(lf0.a.S0, new w());
        f84237a.put(lf0.a.P0, new w());
        f84237a.put(lf0.a.O0, new w());
        f84237a.put(lf0.a.V0, new w());
        f84237a.put(lf0.a.U0, new w());
        f84237a.put(lf0.a.R0, new w());
        f84237a.put(lf0.a.Q0, new w());
        f84237a.put(lf0.a.X0, new w());
        f84237a.put(lf0.a.W0, new w());
        f84237a.put(new org.bouncycastle.asn1.t("1.3.9999.6.4.10"), new w());
        f84237a.put(lf0.a.D2, new C1253c());
        f84237a.put(lf0.a.E2, new C1253c());
        f84237a.put(lf0.a.F2, new C1253c());
        f84237a.put(lf0.a.G2, new C1253c());
        f84237a.put(lf0.a.H2, new C1253c());
        f84237a.put(lf0.a.I2, new C1253c());
        f84237a.put(lf0.a.J2, new C1253c());
        f84237a.put(lf0.a.K2, new C1253c());
        f84237a.put(lf0.a.L2, new C1253c());
        f84237a.put(lf0.a.M2, new C1253c());
        f84237a.put(lf0.a.O2, new f());
        f84237a.put(lf0.a.P2, new f());
        f84237a.put(lf0.a.Q2, new f());
        f84237a.put(lf0.a.R2, new f());
        f84237a.put(lf0.a.S2, new f());
        f84237a.put(lf0.a.T2, new f());
        f84237a.put(lf0.a.V2, new s());
        f84237a.put(lf0.a.W2, new s());
        f84237a.put(lf0.a.X2, new s());
        f84237a.put(lf0.a.Y2, new s());
        f84237a.put(lf0.a.Z2, new s());
        f84237a.put(lf0.a.f48171a3, new s());
        f84237a.put(lf0.a.f48178b3, new s());
        f84237a.put(lf0.a.f48185c3, new s());
        f84237a.put(lf0.a.f48192d3, new s());
        f84237a.put(lf0.a.f48199e3, new s());
        f84237a.put(lf0.a.f48206f3, new s());
        f84237a.put(lf0.a.f48213g3, new s());
        f84237a.put(lf0.a.f48220h3, new s());
        f84237a.put(lf0.a.f48227i3, new s());
        f84237a.put(lf0.a.f48234j3, new s());
        f84237a.put(lf0.a.f48241k3, new s());
        f84237a.put(lf0.a.f48248l3, new s());
        f84237a.put(lf0.a.f48255m3, new s());
        f84237a.put(lf0.a.f48278q1, new p());
        f84237a.put(lf0.a.f48284r1, new p());
        f84237a.put(lf0.a.f48290s1, new p());
        f84237a.put(lf0.a.f48296t1, new p());
        f84237a.put(lf0.a.f48302u1, new p());
        f84237a.put(lf0.a.f48308v1, new p());
        f84237a.put(lf0.a.f48314w1, new p());
        f84237a.put(lf0.a.f48320x1, new p());
        f84237a.put(lf0.a.f48326y1, new p());
        f84237a.put(lf0.a.f48332z1, new p());
        f84237a.put(lf0.a.A1, new p());
        f84237a.put(lf0.a.B1, new p());
        f84237a.put(lf0.a.f48322x3, new o());
        f84237a.put(lf0.a.f48328y3, new o());
        f84237a.put(lf0.a.f48334z3, new o());
        f84237a.put(lf0.a.B3, new o());
        f84237a.put(lf0.a.A3, new o());
        f84237a.put(lf0.a.C3, new o());
        f84237a.put(lf0.a.H1, new e());
        f84237a.put(lf0.a.K1, new e());
        f84237a.put(qf0.a.X0, new j());
        f84237a.put(qf0.a.Y0, new j());
        f84237a.put(qf0.a.Z0, new j());
        f84237a.put(lf0.a.H3, new j());
        f84237a.put(lf0.a.I3, new j());
        f84237a.put(lf0.a.J3, new j());
        f84237a.put(lf0.a.M3, new n());
        f84237a.put(lf0.a.N3, new n());
        f84237a.put(lf0.a.O3, new n());
        f84237a.put(lf0.a.P3, new n());
        f84237a.put(lf0.a.Q3, new n());
        f84237a.put(lf0.a.R3, new n());
        f84237a.put(lf0.a.T3, new u());
        f84237a.put(lf0.a.U3, new u());
        f84237a.put(lf0.a.V3, new u());
        f84237a.put(lf0.a.W3, new u());
        f84237a.put(lf0.a.X3, new u());
        f84237a.put(lf0.a.Y3, new u());
        f84237a.put(qf0.a.f63153s0, new i());
        f84237a.put(qf0.a.f63155t0, new i());
        f84237a.put(qf0.a.f63157u0, new i());
        f84237a.put(qf0.a.f63159v0, new i());
        f84237a.put(qf0.a.f63161w0, new i());
        f84237a.put(qf0.a.f63163x0, new i());
        f84237a.put(lf0.a.S1, new d());
        f84237a.put(lf0.a.T1, new d());
        f84237a.put(lf0.a.U1, new d());
        f84237a.put(lf0.a.V1, new d());
        f84237a.put(lf0.a.W1, new d());
        f84237a.put(lf0.a.X1, new d());
        f84237a.put(lf0.a.f48172a4, new b());
        f84237a.put(lf0.a.f48179b4, new b());
        f84237a.put(lf0.a.f48186c4, new b());
        f84237a.put(lf0.a.f48200e4, new g());
        f84237a.put(lf0.a.f48207f4, new g());
        f84237a.put(lf0.a.f48214g4, new g());
        f84237a.put(lf0.a.f48279q2, new r());
        f84237a.put(lf0.a.f48285r2, new r());
        f84237a.put(lf0.a.f48291s2, new r());
        f84237a.put(lf0.a.f48297t2, new r());
        f84237a.put(lf0.a.f48303u2, new r());
        f84237a.put(lf0.a.f48309v2, new r());
        f84237a.put(qf0.a.f63165y0, new t());
        f84237a.put(qf0.a.f63167z0, new t());
        f84237a.put(qf0.a.A0, new t());
        f84237a.put(qf0.a.B0, new t());
        f84237a.put(qf0.a.C0, new t());
        f84237a.put(qf0.a.D0, new t());
        f84237a.put(qf0.a.E0, new t());
        f84237a.put(qf0.a.F0, new t());
        f84237a.put(qf0.a.G0, new t());
        f84237a.put(qf0.a.H0, new t());
        f84237a.put(qf0.a.I0, new t());
        f84237a.put(qf0.a.J0, new t());
        f84237a.put(qf0.a.K0, new t());
        f84237a.put(qf0.a.L0, new t());
        f84237a.put(qf0.a.M0, new t());
        f84237a.put(qf0.a.N0, new t());
        f84237a.put(qf0.a.O0, new t());
        f84237a.put(qf0.a.P0, new t());
        f84237a.put(qf0.a.Q0, new t());
        f84237a.put(qf0.a.R0, new t());
        f84237a.put(qf0.a.S0, new t());
        f84237a.put(qf0.a.T0, new t());
        f84237a.put(qf0.a.U0, new t());
        f84237a.put(qf0.a.V0, new t());
        f84237a.put(lf0.a.f48228i4, new k());
        f84237a.put(lf0.a.f48235j4, new k());
        f84237a.put(lf0.a.f48242k4, new k());
        f84237a.put(lf0.a.f48249l4, new k());
        f84237a.put(lf0.a.f48317w4, new x());
        f84237a.put(lf0.a.f48311v4, new x());
        f84237a.put(lf0.a.f48329y4, new x());
        f84237a.put(lf0.a.f48323x4, new x());
        f84237a.put(lf0.a.A4, new x());
        f84237a.put(lf0.a.f48335z4, new x());
        f84237a.put(lf0.a.C4, new x());
        f84237a.put(lf0.a.B4, new x());
        f84237a.put(lf0.a.E4, new x());
        f84237a.put(lf0.a.D4, new x());
        f84237a.put(lf0.a.G4, new x());
        f84237a.put(lf0.a.F4, new x());
        f84237a.put(lf0.a.I4, new x());
        f84237a.put(lf0.a.H4, new x());
        f84237a.put(lf0.a.K4, new x());
        f84237a.put(lf0.a.J4, new x());
        f84237a.put(lf0.a.M4, new x());
        f84237a.put(lf0.a.L4, new x());
        f84237a.put(lf0.a.O4, new x());
        f84237a.put(lf0.a.N4, new x());
        f84237a.put(lf0.a.Q4, new x());
        f84237a.put(lf0.a.P4, new x());
        f84237a.put(lf0.a.S4, new x());
        f84237a.put(lf0.a.R4, new x());
        f84237a.put(lf0.a.U4, new x());
        f84237a.put(lf0.a.T4, new x());
        f84237a.put(lf0.a.W4, new x());
        f84237a.put(lf0.a.V4, new x());
        f84237a.put(lf0.a.Y4, new x());
        f84237a.put(lf0.a.X4, new x());
        f84237a.put(lf0.a.f48173a5, new x());
        f84237a.put(lf0.a.Z4, new x());
        f84237a.put(lf0.a.f48187c5, new x());
        f84237a.put(lf0.a.f48180b5, new x());
        f84237a.put(lf0.a.f48201e5, new x());
        f84237a.put(lf0.a.f48194d5, new x());
        f84237a.put(lf0.a.f48215g5, new x());
        f84237a.put(lf0.a.f48208f5, new x());
        f84237a.put(lf0.a.f48229i5, new x());
        f84237a.put(lf0.a.f48222h5, new x());
        f84237a.put(lf0.a.f48243k5, new x());
        f84237a.put(lf0.a.f48236j5, new x());
        f84237a.put(lf0.a.f48257m5, new x());
        f84237a.put(lf0.a.f48250l5, new x());
    }

    public static hg0.a a(wf0.f fVar) throws IOException {
        if (fVar != null) {
            return b(fVar, null);
        }
        throw new IllegalArgumentException("keyInfo argument null");
    }

    public static hg0.a b(wf0.f fVar, Object obj) throws IOException {
        if (fVar == null) {
            throw new IllegalArgumentException("keyInfo argument null");
        }
        wf0.a aVarH = fVar.h();
        y yVar = (y) f84237a.get(aVarH.h());
        if (yVar != null) {
            return yVar.a(fVar, obj);
        }
        throw new IOException("algorithm identifier in public key not recognised: " + aVarH.h());
    }
}
