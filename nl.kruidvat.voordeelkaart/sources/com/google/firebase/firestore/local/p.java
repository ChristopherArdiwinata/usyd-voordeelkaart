package com.google.firebase.firestore.local;

import bx.a;
import com.google.firebase.Timestamp;
import cx.f;
import cx.k;
import cx.v;
import cx.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nv.j0;
import pv.p;
import tv.a;
import tv.b;
import tv.c;
import tv.d;
import tv.e;

/* JADX INFO: compiled from: LocalSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.firestore.remote.x f19274a;

    /* JADX INFO: compiled from: LocalSerializer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19275a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f19276b;

        static {
            int[] iArr = new int[c.EnumC1119c.values().length];
            f19276b = iArr;
            try {
                iArr[c.EnumC1119c.DOCUMENTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19276b[c.EnumC1119c.QUERY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19276b[c.EnumC1119c.PIPELINE_QUERY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[a.c.values().length];
            f19275a = iArr2;
            try {
                iArr2[a.c.DOCUMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19275a[a.c.NO_DOCUMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f19275a[a.c.UNKNOWN_DOCUMENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public p(com.google.firebase.firestore.remote.x xVar) {
        this.f19274a = xVar;
    }

    private pv.r a(cx.f fVar, boolean z11) {
        pv.r rVarP = pv.r.p(this.f19274a.n(fVar.g0()), this.f19274a.B(fVar.h0()), pv.s.j(fVar.e0()));
        return z11 ? rVarP.t() : rVarP;
    }

    private pv.r f(tv.b bVar, boolean z11) {
        pv.r rVarR = pv.r.r(this.f19274a.n(bVar.d0()), this.f19274a.B(bVar.e0()));
        return z11 ? rVarR.t() : rVarR;
    }

    private pv.r h(tv.d dVar) {
        return pv.r.s(this.f19274a.n(dVar.d0()), this.f19274a.B(dVar.e0()));
    }

    private cx.f i(pv.h hVar) {
        f.b bVarK0 = cx.f.k0();
        bVarK0.C(this.f19274a.O(hVar.getKey()));
        bVarK0.B(hVar.getData().m());
        bVarK0.D(this.f19274a.Y(hVar.getVersion().b()));
        return bVarK0.build();
    }

    private tv.b m(pv.h hVar) {
        b.C1118b c1118bF0 = tv.b.f0();
        c1118bF0.B(this.f19274a.O(hVar.getKey()));
        c1118bF0.C(this.f19274a.Y(hVar.getVersion().b()));
        return c1118bF0.build();
    }

    private tv.d o(pv.h hVar) {
        d.b bVarF0 = tv.d.f0();
        bVarF0.B(this.f19274a.O(hVar.getKey()));
        bVarF0.C(this.f19274a.Y(hVar.getVersion().b()));
        return bVarF0.build();
    }

    public List<p.c> b(bx.a aVar) {
        ArrayList arrayList = new ArrayList();
        for (a.c cVar : aVar.Y()) {
            arrayList.add(p.c.b(pv.q.v(cVar.Y()), cVar.c0().equals(a.c.EnumC0176c.ARRAY_CONFIG) ? p.c.a.CONTAINS : cVar.Z().equals(a.c.b.ASCENDING) ? p.c.a.ASCENDING : p.c.a.DESCENDING));
        }
        return arrayList;
    }

    pv.r c(tv.a aVar) {
        int i11 = a.f19275a[aVar.f0().ordinal()];
        if (i11 == 1) {
            return a(aVar.e0(), aVar.g0());
        }
        if (i11 == 2) {
            return f(aVar.h0(), aVar.g0());
        }
        if (i11 == 3) {
            return h(aVar.i0());
        }
        throw vv.b.a("Unknown MaybeDocument %s", aVar);
    }

    public qv.f d(cx.y yVar) {
        return this.f19274a.o(yVar);
    }

    qv.g e(tv.e eVar) {
        int iK0 = eVar.k0();
        Timestamp timestampZ = this.f19274a.z(eVar.l0());
        int iJ0 = eVar.j0();
        ArrayList arrayList = new ArrayList(iJ0);
        for (int i11 = 0; i11 < iJ0; i11++) {
            arrayList.add(this.f19274a.o(eVar.i0(i11)));
        }
        ArrayList arrayList2 = new ArrayList(eVar.n0());
        int i12 = 0;
        while (i12 < eVar.n0()) {
            cx.y yVarM0 = eVar.m0(i12);
            int i13 = i12 + 1;
            if (i13 >= eVar.n0() || !eVar.m0(i13).r0()) {
                arrayList2.add(this.f19274a.o(yVarM0));
            } else {
                vv.b.c(eVar.m0(i12).s0(), "TransformMutation should be preceded by a patch or set mutation", new Object[0]);
                y.b bVarV0 = cx.y.v0(yVarM0);
                Iterator<k.c> it = eVar.m0(i13).l0().Z().iterator();
                while (it.hasNext()) {
                    bVarV0.B(it.next());
                }
                arrayList2.add(this.f19274a.o(bVarV0.build()));
                i12 = i13;
            }
            i12++;
        }
        return new qv.g(iK0, timestampZ, arrayList, arrayList2);
    }

    u3 g(tv.c cVar) {
        nv.j0 targetWrapper;
        int iR0 = cVar.r0();
        pv.v vVarB = this.f19274a.B(cVar.q0());
        pv.v vVarB2 = this.f19274a.B(cVar.l0());
        com.google.protobuf.i iVarP0 = cVar.p0();
        long jM0 = cVar.m0();
        int i11 = a.f19276b[cVar.s0().ordinal()];
        if (i11 == 1) {
            targetWrapper = new j0.TargetWrapper(this.f19274a.f(cVar.k0()));
        } else if (i11 == 2) {
            targetWrapper = new j0.TargetWrapper(this.f19274a.v(cVar.o0()));
        } else {
            if (i11 != 3) {
                throw vv.b.a("Unknown targetType %d", cVar.s0());
            }
            targetWrapper = new j0.PipelineWrapper(this.f19274a.s(cVar.n0()));
        }
        return new u3(targetWrapper, iR0, jM0, b1.LISTEN, vVarB, vVarB2, iVarP0, null);
    }

    tv.a j(pv.h hVar) {
        a.b bVarJ0 = tv.a.j0();
        if (hVar.e()) {
            bVarJ0.D(m(hVar));
        } else if (hVar.g()) {
            bVarJ0.B(i(hVar));
        } else {
            if (!hVar.f()) {
                throw vv.b.a("Cannot encode invalid document %s", hVar);
            }
            bVarJ0.E(o(hVar));
        }
        bVarJ0.C(hVar.b());
        return bVarJ0.build();
    }

    public cx.y k(qv.f fVar) {
        return this.f19274a.R(fVar);
    }

    tv.e l(qv.g gVar) {
        e.b bVarO0 = tv.e.o0();
        bVarO0.D(gVar.e());
        bVarO0.E(this.f19274a.Y(gVar.g()));
        Iterator<qv.f> it = gVar.d().iterator();
        while (it.hasNext()) {
            bVarO0.B(this.f19274a.R(it.next()));
        }
        Iterator<qv.f> it2 = gVar.h().iterator();
        while (it2.hasNext()) {
            bVarO0.C(this.f19274a.R(it2.next()));
        }
        return bVarO0.build();
    }

    tv.c n(u3 u3Var) {
        b1 b1Var = b1.LISTEN;
        vv.b.c(b1Var.equals(u3Var.c()), "Only queries with purpose %s may be stored, got %s", b1Var, u3Var.c());
        c.b bVarT0 = tv.c.t0();
        bVarT0.K(u3Var.h()).E(u3Var.e()).D(this.f19274a.b0(u3Var.b())).J(this.f19274a.b0(u3Var.f())).H(u3Var.d());
        nv.j0 j0VarG = u3Var.g();
        if (!j0VarG.d()) {
            bVarT0.F(v.d.e0().B(j0VarG.e().m()));
        } else if (j0VarG.f().j()) {
            bVarT0.C(this.f19274a.I(j0VarG.f()));
        } else {
            bVarT0.G(this.f19274a.V(j0VarG.f()));
        }
        return bVarT0.build();
    }
}
