package com.google.firebase.firestore.remote;

import com.google.firebase.Timestamp;
import com.google.firebase.firestore.local.b1;
import com.google.firebase.firestore.local.u3;
import com.google.firebase.firestore.remote.c0;
import com.google.protobuf.s1;
import cx.e;
import cx.f;
import cx.i;
import cx.k;
import cx.p;
import cx.r;
import cx.s;
import cx.u;
import cx.v;
import cx.w;
import cx.x;
import cx.y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import nv.e;
import nv.h0;
import nv.i;
import nv.j0;
import nv.y;
import qv.a;
import rv.e;
import rv.m;

/* JADX INFO: compiled from: RemoteSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final pv.f f19569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f19570b;

    /* JADX INFO: compiled from: RemoteSerializer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f19572b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f19573c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final /* synthetic */ int[] f19574d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final /* synthetic */ int[] f19575e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final /* synthetic */ int[] f19576f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final /* synthetic */ int[] f19577g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        static final /* synthetic */ int[] f19578h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final /* synthetic */ int[] f19579i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final /* synthetic */ int[] f19580j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        static final /* synthetic */ int[] f19581k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        static final /* synthetic */ int[] f19582l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final /* synthetic */ int[] f19583m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final /* synthetic */ int[] f19584n;

        static {
            int[] iArr = new int[p.c.values().length];
            f19584n = iArr;
            try {
                iArr[p.c.TARGET_CHANGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19584n[p.c.DOCUMENT_CHANGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19584n[p.c.DOCUMENT_DELETE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19584n[p.c.DOCUMENT_REMOVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19584n[p.c.FILTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f19584n[p.c.RESPONSETYPE_NOT_SET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[w.c.values().length];
            f19583m = iArr2;
            try {
                iArr2[w.c.NO_CHANGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f19583m[w.c.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f19583m[w.c.REMOVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f19583m[w.c.CURRENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f19583m[w.c.RESET.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f19583m[w.c.UNRECOGNIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            int[] iArr3 = new int[u.e.values().length];
            f19582l = iArr3;
            try {
                iArr3[u.e.ASCENDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f19582l[u.e.DESCENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            int[] iArr4 = new int[u.f.b.values().length];
            f19581k = iArr4;
            try {
                iArr4[u.f.b.LESS_THAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f19581k[u.f.b.LESS_THAN_OR_EQUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f19581k[u.f.b.EQUAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f19581k[u.f.b.NOT_EQUAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f19581k[u.f.b.GREATER_THAN_OR_EQUAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f19581k[u.f.b.GREATER_THAN.ordinal()] = 6;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f19581k[u.f.b.ARRAY_CONTAINS.ordinal()] = 7;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f19581k[u.f.b.IN.ordinal()] = 8;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f19581k[u.f.b.ARRAY_CONTAINS_ANY.ordinal()] = 9;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f19581k[u.f.b.NOT_IN.ordinal()] = 10;
            } catch (NoSuchFieldError unused24) {
            }
            int[] iArr5 = new int[i.a.values().length];
            f19580j = iArr5;
            try {
                iArr5[i.a.LESS_THAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f19580j[i.a.LESS_THAN_OR_EQUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f19580j[i.a.EQUAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f19580j[i.a.NOT_EQUAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f19580j[i.a.GREATER_THAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f19580j[i.a.GREATER_THAN_OR_EQUAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f19580j[i.a.ARRAY_CONTAINS.ordinal()] = 7;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f19580j[i.a.IN.ordinal()] = 8;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f19580j[i.a.ARRAY_CONTAINS_ANY.ordinal()] = 9;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f19580j[i.a.NOT_IN.ordinal()] = 10;
            } catch (NoSuchFieldError unused34) {
            }
            int[] iArr6 = new int[u.k.b.values().length];
            f19579i = iArr6;
            try {
                iArr6[u.k.b.IS_NAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f19579i[u.k.b.IS_NULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f19579i[u.k.b.IS_NOT_NAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f19579i[u.k.b.IS_NOT_NULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused38) {
            }
            int[] iArr7 = new int[u.h.b.values().length];
            f19578h = iArr7;
            try {
                iArr7[u.h.b.COMPOSITE_FILTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f19578h[u.h.b.FIELD_FILTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f19578h[u.h.b.UNARY_FILTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused41) {
            }
            int[] iArr8 = new int[u.d.b.values().length];
            f19577g = iArr8;
            try {
                iArr8[u.d.b.AND.ordinal()] = 1;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f19577g[u.d.b.OR.ordinal()] = 2;
            } catch (NoSuchFieldError unused43) {
            }
            int[] iArr9 = new int[e.a.values().length];
            f19576f = iArr9;
            try {
                iArr9[e.a.AND.ordinal()] = 1;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                f19576f[e.a.OR.ordinal()] = 2;
            } catch (NoSuchFieldError unused45) {
            }
            int[] iArr10 = new int[x.c.values().length];
            f19575e = iArr10;
            try {
                iArr10[x.c.FIELD_REFERENCE_VALUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                f19575e[x.c.FUNCTION_VALUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused47) {
            }
            int[] iArr11 = new int[b1.values().length];
            f19574d = iArr11;
            try {
                iArr11[b1.LISTEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                f19574d[b1.EXISTENCE_FILTER_MISMATCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                f19574d[b1.EXISTENCE_FILTER_MISMATCH_BLOOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                f19574d[b1.LIMBO_RESOLUTION.ordinal()] = 4;
            } catch (NoSuchFieldError unused51) {
            }
            int[] iArr12 = new int[k.c.EnumC0311c.values().length];
            f19573c = iArr12;
            try {
                iArr12[k.c.EnumC0311c.SET_TO_SERVER_VALUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                f19573c[k.c.EnumC0311c.APPEND_MISSING_ELEMENTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                f19573c[k.c.EnumC0311c.REMOVE_ALL_FROM_ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                f19573c[k.c.EnumC0311c.INCREMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused55) {
            }
            int[] iArr13 = new int[s.c.values().length];
            f19572b = iArr13;
            try {
                iArr13[s.c.UPDATE_TIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                f19572b[s.c.EXISTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                f19572b[s.c.CONDITIONTYPE_NOT_SET.ordinal()] = 3;
            } catch (NoSuchFieldError unused58) {
            }
            int[] iArr14 = new int[y.c.values().length];
            f19571a = iArr14;
            try {
                iArr14[y.c.UPDATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                f19571a[y.c.DELETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                f19571a[y.c.VERIFY.ordinal()] = 3;
            } catch (NoSuchFieldError unused61) {
            }
        }
    }

    public x(pv.f fVar) {
        this.f19569a = fVar;
        this.f19570b = c0(fVar).c();
    }

    private nv.j A(u.k kVar) {
        pv.q qVarV = pv.q.v(kVar.d0().c0());
        int i11 = a.f19579i[kVar.e0().ordinal()];
        if (i11 == 1) {
            return nv.i.c(qVarV, i.a.EQUAL, pv.w.NAN_VALUE);
        }
        if (i11 == 2) {
            return nv.i.c(qVarV, i.a.EQUAL, pv.w.NULL_VALUE);
        }
        if (i11 == 3) {
            return nv.i.c(qVarV, i.a.NOT_EQUAL, pv.w.NAN_VALUE);
        }
        if (i11 == 4) {
            return nv.i.c(qVarV, i.a.NOT_EQUAL, pv.w.NULL_VALUE);
        }
        throw vv.b.a("Unrecognized UnaryFilter.operator %d", kVar.e0());
    }

    private cx.i H(qv.d dVar) {
        i.b bVarG0 = cx.i.g0();
        Iterator<pv.q> it = dVar.c().iterator();
        while (it.hasNext()) {
            bVarG0.B(it.next().c());
        }
        return bVarG0.build();
    }

    private u.f.b J(i.a aVar) {
        switch (a.f19580j[aVar.ordinal()]) {
            case 1:
                return u.f.b.LESS_THAN;
            case 2:
                return u.f.b.LESS_THAN_OR_EQUAL;
            case 3:
                return u.f.b.EQUAL;
            case 4:
                return u.f.b.NOT_EQUAL;
            case 5:
                return u.f.b.GREATER_THAN;
            case 6:
                return u.f.b.GREATER_THAN_OR_EQUAL;
            case 7:
                return u.f.b.ARRAY_CONTAINS;
            case 8:
                return u.f.b.IN;
            case 9:
                return u.f.b.ARRAY_CONTAINS_ANY;
            case 10:
                return u.f.b.NOT_IN;
            default:
                throw vv.b.a("Unknown operator %d", aVar);
        }
    }

    private u.g K(pv.q qVar) {
        return u.g.d0().B(qVar.c()).build();
    }

    private k.c L(qv.e eVar) {
        qv.p pVarB = eVar.b();
        if (pVarB instanceof qv.n) {
            return k.c.l0().C(eVar.a().c()).F(k.c.b.REQUEST_TIME).build();
        }
        if (pVarB instanceof a.b) {
            return k.c.l0().C(eVar.a().c()).B(cx.a.j0().B(((a.b) pVarB).f())).build();
        }
        if (pVarB instanceof a.C0989a) {
            return k.c.l0().C(eVar.a().c()).E(cx.a.j0().B(((a.C0989a) pVarB).f())).build();
        }
        if (pVarB instanceof qv.j) {
            return k.c.l0().C(eVar.a().c()).D(((qv.j) pVarB).d()).build();
        }
        throw vv.b.a("Unknown transform: %s", pVarB);
    }

    private u.h N(List<nv.j> list) {
        return M(new nv.e(list, e.a.AND));
    }

    private String P(b1 b1Var) {
        int i11 = a.f19574d[b1Var.ordinal()];
        if (i11 == 1) {
            return null;
        }
        if (i11 == 2) {
            return "existence-filter-mismatch";
        }
        if (i11 == 3) {
            return "existence-filter-mismatch-bloom";
        }
        if (i11 == 4) {
            return "limbo-document";
        }
        throw vv.b.a("Unrecognized query purpose: %s", b1Var);
    }

    private u.i S(nv.y yVar) {
        u.i.a aVarE0 = u.i.e0();
        if (yVar.b().equals(y.a.ASCENDING)) {
            aVarE0.B(u.e.ASCENDING);
        } else {
            aVarE0.B(u.e.DESCENDING);
        }
        aVarE0.C(K(yVar.c()));
        return aVarE0.build();
    }

    private cx.s T(qv.m mVar) {
        vv.b.c(!mVar.d(), "Can't serialize an empty precondition", new Object[0]);
        s.b bVarG0 = cx.s.g0();
        if (mVar.c() != null) {
            return bVarG0.C(b0(mVar.c())).build();
        }
        if (mVar.b() != null) {
            return bVarG0.B(mVar.b().booleanValue()).build();
        }
        throw vv.b.a("Unknown Precondition", new Object[0]);
    }

    private String U(pv.t tVar) {
        return W(this.f19569a, tVar);
    }

    private String W(pv.f fVar, pv.t tVar) {
        return c0(fVar).a("documents").b(tVar).c();
    }

    private u.h Z(u.g gVar, u.k.b bVar) {
        u.k.a aVarF0 = u.k.f0();
        aVarF0.B(gVar);
        aVarF0.C(bVar);
        return u.h.i0().D(aVarF0).build();
    }

    private static pv.t c0(pv.f fVar) {
        return pv.t.v(Arrays.asList("projects", fVar.d(), "databases", fVar.c()));
    }

    private static pv.t d0(pv.t tVar) {
        vv.b.c(tVar.p() > 4 && tVar.m(4).equals("documents"), "Tried to deserialize invalid key %s", tVar);
        return tVar.q(5);
    }

    private qv.d e(cx.i iVar) {
        int iF0 = iVar.f0();
        HashSet hashSet = new HashSet(iF0);
        for (int i11 = 0; i11 < iF0; i11++) {
            hashSet.add(pv.q.v(iVar.e0(i11)));
        }
        return qv.d.b(hashSet);
    }

    private io.grpc.x e0(ay.a aVar) {
        return io.grpc.x.h(aVar.Y()).q(aVar.c0());
    }

    private static boolean f0(pv.t tVar) {
        return tVar.p() >= 4 && tVar.m(0).equals("projects") && tVar.m(2).equals("databases");
    }

    private rv.e g(cx.x xVar) {
        int i11 = a.f19575e[xVar.A0().ordinal()];
        return i11 != 1 ? i11 != 2 ? new e.b(xVar) : m(xVar.t0()) : new rv.h(pv.q.v(xVar.s0()));
    }

    private i.a i(u.f.b bVar) {
        switch (a.f19581k[bVar.ordinal()]) {
            case 1:
                return i.a.LESS_THAN;
            case 2:
                return i.a.LESS_THAN_OR_EQUAL;
            case 3:
                return i.a.EQUAL;
            case 4:
                return i.a.NOT_EQUAL;
            case 5:
                return i.a.GREATER_THAN_OR_EQUAL;
            case 6:
                return i.a.GREATER_THAN;
            case 7:
                return i.a.ARRAY_CONTAINS;
            case 8:
                return i.a.IN;
            case 9:
                return i.a.ARRAY_CONTAINS_ANY;
            case 10:
                return i.a.NOT_IN;
            default:
                throw vv.b.a("Unhandled FieldFilter.operator %d", bVar);
        }
    }

    private qv.e j(k.c cVar) {
        int i11 = a.f19573c[cVar.k0().ordinal()];
        if (i11 == 1) {
            vv.b.c(cVar.j0() == k.c.b.REQUEST_TIME, "Unknown transform setToServerValue: %s", cVar.j0());
            return new qv.e(pv.q.v(cVar.g0()), qv.n.d());
        }
        if (i11 == 2) {
            return new qv.e(pv.q.v(cVar.g0()), new a.b(cVar.f0().getValuesList()));
        }
        if (i11 == 3) {
            return new qv.e(pv.q.v(cVar.g0()), new a.C0989a(cVar.i0().getValuesList()));
        }
        if (i11 == 4) {
            return new qv.e(pv.q.v(cVar.g0()), new qv.j(cVar.h0()));
        }
        throw vv.b.a("Unknown FieldTransform proto: %s", cVar);
    }

    private List<nv.j> l(u.h hVar) {
        nv.j jVarK = k(hVar);
        if (jVarK instanceof nv.e) {
            nv.e eVar = (nv.e) jVarK;
            if (eVar.g()) {
                return eVar.c();
            }
        }
        return Collections.singletonList(jVarK);
    }

    private rv.i m(cx.n nVar) {
        String strI0 = nVar.i0();
        ArrayList arrayList = new ArrayList();
        Iterator<cx.x> it = nVar.f0().iterator();
        while (it.hasNext()) {
            arrayList.add(g(it.next()));
        }
        return new rv.i(strI0, arrayList, rv.k.f66330c);
    }

    private nv.y q(u.i iVar) {
        y.a aVar;
        pv.q qVarV = pv.q.v(iVar.d0().c0());
        int i11 = a.f19582l[iVar.c0().ordinal()];
        if (i11 == 1) {
            aVar = y.a.ASCENDING;
        } else {
            if (i11 != 2) {
                throw vv.b.a("Unrecognized direction %d", iVar.c0());
            }
            aVar = y.a.DESCENDING;
        }
        return nv.y.d(aVar, qVarV);
    }

    private rv.m r(cx.x xVar) {
        vv.b.c(xVar.A0() == x.c.MAP_VALUE, "Invalid proto_value type for Ordering, expected map_value.", new Object[0]);
        rv.e eVarG = null;
        m.b bVar = null;
        for (Map.Entry<String, cx.x> entry : xVar.w0().d0().entrySet()) {
            String key = entry.getKey();
            cx.x value = entry.getValue();
            if (key.equals("expression")) {
                vv.b.c(eVarG == null, "Duplicate 'expression' field in Ordering proto.", new Object[0]);
                eVarG = g(value);
            } else if (key.equals("direction")) {
                vv.b.c(bVar == null, "Duplicate 'direction' field in Ordering proto.", new Object[0]);
                vv.b.c(value.A0() == x.c.STRING_VALUE, "Invalid type for 'direction' field in Ordering proto, expected string_value.", new Object[0]);
                String strY0 = value.y0();
                if (strY0.equals("ascending")) {
                    bVar = m.b.ASCENDING;
                } else {
                    if (!strY0.equals("descending")) {
                        throw new IllegalArgumentException("Invalid string value '" + strY0 + "' for 'direction' field in Ordering proto.");
                    }
                    bVar = m.b.DESCENDING;
                }
            } else {
                continue;
            }
        }
        vv.b.c(eVarG != null, "Missing 'expression' field in Ordering proto.", new Object[0]);
        vv.b.c(bVar != null, "Missing 'direction' field in Ordering proto.", new Object[0]);
        return new rv.m(eVarG, bVar);
    }

    private qv.m t(cx.s sVar) {
        int i11 = a.f19572b[sVar.c0().ordinal()];
        if (i11 == 1) {
            return qv.m.f(B(sVar.f0()));
        }
        if (i11 == 2) {
            return qv.m.a(sVar.e0());
        }
        if (i11 == 3) {
            return qv.m.f63811c;
        }
        throw vv.b.a("Unknown precondition", new Object[0]);
    }

    private pv.t u(String str) {
        pv.t tVarX = x(str);
        return tVarX.p() == 4 ? pv.t.f61979b : d0(tVarX);
    }

    private pv.t x(String str) {
        pv.t tVarW = pv.t.w(str);
        vv.b.c(f0(tVarW), "Tried to deserialize invalid key %s", tVarW);
        return tVarW;
    }

    private rv.r<?> y(r.c cVar) {
        String strH0;
        List<cx.x> listF0;
        strH0 = cVar.h0();
        listF0 = cVar.f0();
        strH0.getClass();
        switch (strH0) {
            case "collection":
                vv.b.c(listF0.size() >= 1 && listF0.get(0).A0() == x.c.REFERENCE_VALUE, "Invalid 'collection' stage: missing or invalid arguments", new Object[0]);
                return new rv.b(pv.t.w(listF0.get(0).x0()), this, rv.k.f66330c);
            case "collection_group":
                vv.b.c(listF0.size() >= 1 && listF0.get(0).A0() == x.c.STRING_VALUE, "Invalid 'collection_group' stage: missing or invalid arguments", new Object[0]);
                return new rv.a(listF0.get(0).y0(), rv.k.f66330c);
            case "sort":
                vv.b.c(listF0.size() > 0, "Invalid 'sort' stage: missing arguments", new Object[0]);
                ArrayList arrayList = new ArrayList();
                Iterator<cx.x> it = listF0.iterator();
                while (it.hasNext()) {
                    arrayList.add(r(it.next()));
                }
                return new rv.q((rv.m[]) arrayList.toArray(new rv.m[0]), rv.k.f66330c);
            case "limit":
                vv.b.c(listF0.size() >= 1 && listF0.get(0).A0() == x.c.INTEGER_VALUE, "Invalid 'limit' stage: missing or invalid arguments", new Object[0]);
                return new rv.l((int) listF0.get(0).v0(), rv.k.f66330c);
            case "where":
                vv.b.c(listF0.size() >= 1, "Invalid 'where' stage: missing or invalid arguments", new Object[0]);
                return new rv.u(g(listF0.get(0)), rv.k.f66330c);
            case "documents":
                ArrayList arrayList2 = new ArrayList();
                for (cx.x xVar : listF0) {
                    vv.b.c(xVar.A0() == x.c.REFERENCE_VALUE, "Invalid argument type for 'documents' stage: expected reference_value", new Object[0]);
                    arrayList2.add(pv.t.w(xVar.x0()));
                }
                return new rv.d((pv.t[]) arrayList2.toArray(new pv.t[0]), rv.k.f66330c);
            default:
                throw new IllegalArgumentException("Unsupported stage type: " + strH0);
        }
    }

    public pv.v B(s1 s1Var) {
        return (s1Var.e0() == 0 && s1Var.d0() == 0) ? pv.v.f61980b : new pv.v(z(s1Var));
    }

    public pv.v C(cx.p pVar) {
        return pVar.f0() != p.c.TARGET_CHANGE ? pv.v.f61980b : pVar.g0().f0() != 0 ? pv.v.f61980b : B(pVar.g0().c0());
    }

    public c0 D(cx.p pVar) {
        c0.e eVar;
        int i11 = a.f19584n[pVar.f0().ordinal()];
        io.grpc.x xVarE0 = null;
        if (i11 == 1) {
            cx.w wVarG0 = pVar.g0();
            int i12 = a.f19583m[wVarG0.e0().ordinal()];
            if (i12 == 1) {
                eVar = c0.e.NoChange;
            } else if (i12 == 2) {
                eVar = c0.e.Added;
            } else if (i12 == 3) {
                eVar = c0.e.Removed;
                xVarE0 = e0(wVarG0.Y());
            } else if (i12 == 4) {
                eVar = c0.e.Current;
            } else {
                if (i12 != 5) {
                    throw new IllegalArgumentException("Unknown target change type");
                }
                eVar = c0.e.Reset;
            }
            return new c0.d(eVar, wVarG0.g0(), wVarG0.d0(), xVarE0);
        }
        if (i11 == 2) {
            cx.g gVarZ = pVar.Z();
            List<Integer> listD0 = gVarZ.d0();
            List<Integer> listC0 = gVarZ.c0();
            pv.k kVarN = n(gVarZ.Z().g0());
            pv.v vVarB = B(gVarZ.Z().h0());
            vv.b.c(!vVarB.equals(pv.v.f61980b), "Got a document change without an update time", new Object[0]);
            pv.r rVarP = pv.r.p(kVarN, vVarB, pv.s.j(gVarZ.Z().e0()));
            return new c0.b(listD0, listC0, rVarP.getKey(), rVarP);
        }
        if (i11 == 3) {
            cx.h hVarC0 = pVar.c0();
            List<Integer> listD02 = hVarC0.d0();
            pv.r rVarR = pv.r.r(n(hVarC0.Z()), B(hVarC0.c0()));
            return new c0.b(Collections.EMPTY_LIST, listD02, rVarR.getKey(), rVarR);
        }
        if (i11 == 4) {
            cx.j jVarD0 = pVar.d0();
            return new c0.b(Collections.EMPTY_LIST, jVarD0.c0(), n(jVarD0.Z()), null);
        }
        if (i11 != 5) {
            throw new IllegalArgumentException("Unknown change type set");
        }
        cx.l lVarE0 = pVar.e0();
        return new c0.c(lVarE0.c0(), new uv.a(lVarE0.Y(), lVarE0.d0()));
    }

    u.h E(nv.e eVar) {
        ArrayList arrayList = new ArrayList(eVar.c().size());
        Iterator<nv.j> it = eVar.c().iterator();
        while (it.hasNext()) {
            arrayList.add(M(it.next()));
        }
        if (arrayList.size() == 1) {
            return (u.h) arrayList.get(0);
        }
        u.d.a aVarH0 = u.d.h0();
        aVarH0.C(F(eVar.d()));
        aVarH0.B(arrayList);
        return u.h.i0().B(aVarH0).build();
    }

    u.d.b F(e.a aVar) {
        int i11 = a.f19576f[aVar.ordinal()];
        if (i11 == 1) {
            return u.d.b.AND;
        }
        if (i11 == 2) {
            return u.d.b.OR;
        }
        throw vv.b.a("Unrecognized composite filter type.", new Object[0]);
    }

    public cx.f G(pv.k kVar, pv.s sVar) {
        f.b bVarK0 = cx.f.k0();
        bVarK0.C(O(kVar));
        bVarK0.B(sVar.m());
        return bVarK0.build();
    }

    public v.c I(h0 h0Var) {
        v.c.a aVarG0 = v.c.g0();
        aVarG0.B(U(h0Var.g()));
        return aVarG0.build();
    }

    u.h M(nv.j jVar) {
        if (jVar instanceof nv.i) {
            return a0((nv.i) jVar);
        }
        if (jVar instanceof nv.e) {
            return E((nv.e) jVar);
        }
        throw vv.b.a("Unrecognized filter type %s", jVar.toString());
    }

    public String O(pv.k kVar) {
        return W(this.f19569a, kVar.n());
    }

    public Map<String, String> Q(u3 u3Var) {
        String strP = P(u3Var.c());
        if (strP == null) {
            return null;
        }
        HashMap map = new HashMap(1);
        map.put("goog-listen-tags", strP);
        return map;
    }

    public cx.y R(qv.f fVar) {
        y.b bVarU0 = cx.y.u0();
        if (fVar instanceof qv.o) {
            bVarU0.E(G(fVar.g(), ((qv.o) fVar).o()));
        } else if (fVar instanceof qv.l) {
            bVarU0.E(G(fVar.g(), ((qv.l) fVar).q()));
            bVarU0.F(H(fVar.e()));
        } else if (fVar instanceof qv.c) {
            bVarU0.D(O(fVar.g()));
        } else {
            if (!(fVar instanceof qv.q)) {
                throw vv.b.a("unknown mutation type %s", fVar.getClass());
            }
            bVarU0.G(O(fVar.g()));
        }
        Iterator<qv.e> it = fVar.f().iterator();
        while (it.hasNext()) {
            bVarU0.B(L(it.next()));
        }
        if (!fVar.h().d()) {
            bVarU0.C(T(fVar.h()));
        }
        return bVarU0.build();
    }

    public v.e V(h0 h0Var) {
        v.e.a aVarF0 = v.e.f0();
        u.b bVarX0 = cx.u.x0();
        pv.t tVarG = h0Var.g();
        if (h0Var.b() != null) {
            vv.b.c(tVarG.p() % 2 == 0, "Collection Group queries should be within a document path or root.", new Object[0]);
            aVarF0.B(U(tVarG));
            u.c.a aVarE0 = u.c.e0();
            aVarE0.C(h0Var.b());
            aVarE0.B(true);
            bVarX0.B(aVarE0);
        } else {
            vv.b.c(tVarG.p() % 2 != 0, "Document queries with filters are not supported.", new Object[0]);
            aVarF0.B(U(tVarG.r()));
            u.c.a aVarE02 = u.c.e0();
            aVarE02.C(tVarG.l());
            bVarX0.B(aVarE02);
        }
        if (h0Var.d().size() > 0) {
            bVarX0.G(N(h0Var.d()));
        }
        Iterator<nv.y> it = h0Var.f().iterator();
        while (it.hasNext()) {
            bVarX0.C(S(it.next()));
        }
        if (h0Var.i()) {
            bVarX0.E(com.google.protobuf.z.d0().B((int) h0Var.e()));
        }
        if (h0Var.h() != null) {
            e.b bVarG0 = cx.e.g0();
            bVarG0.B(h0Var.h().a());
            bVarG0.C(h0Var.h().b());
            bVarX0.F(bVarG0);
        }
        if (h0Var.c() != null) {
            e.b bVarG02 = cx.e.g0();
            bVarG02.B(h0Var.c().a());
            bVarG02.C(!h0Var.c().b());
            bVarX0.D(bVarG02);
        }
        aVarF0.C(bVarX0);
        return aVarF0.build();
    }

    public cx.v X(u3 u3Var) {
        v.b bVarH0 = cx.v.h0();
        j0 j0VarG = u3Var.g();
        if (j0VarG.c()) {
            bVarH0.D(v.d.e0().B(j0VarG.e().m()));
        } else if (j0VarG.f().j()) {
            bVarH0.B(I(j0VarG.f()));
        } else {
            bVarH0.E(V(j0VarG.f()));
        }
        bVarH0.H(u3Var.h());
        if (!u3Var.d().isEmpty() || u3Var.f().compareTo(pv.v.f61980b) <= 0) {
            bVarH0.G(u3Var.d());
        } else {
            bVarH0.F(Y(u3Var.f().b()));
        }
        if (u3Var.a() != null && (!u3Var.d().isEmpty() || u3Var.f().compareTo(pv.v.f61980b) > 0)) {
            bVarH0.C(com.google.protobuf.z.d0().B(u3Var.a().intValue()));
        }
        return bVarH0.build();
    }

    public s1 Y(Timestamp timestamp) {
        s1.b bVarF0 = s1.f0();
        bVarF0.C(timestamp.getSeconds());
        bVarF0.B(timestamp.getNanoseconds());
        return bVarF0.build();
    }

    public pv.f a() {
        return this.f19569a;
    }

    u.h a0(nv.i iVar) {
        i.a aVarE = iVar.e();
        cx.x xVarF = iVar.f();
        u.g gVarK = K(iVar.d());
        if (aVarE == i.a.EQUAL) {
            if (pv.w.T(xVarF)) {
                return Z(gVarK, u.k.b.IS_NAN);
            }
            if (pv.w.U(xVarF)) {
                return Z(gVarK, u.k.b.IS_NULL);
            }
        } else if (aVarE == i.a.NOT_EQUAL) {
            if (pv.w.T(xVarF)) {
                return Z(gVarK, u.k.b.IS_NOT_NAN);
            }
            if (pv.w.U(xVarF)) {
                return Z(gVarK, u.k.b.IS_NOT_NULL);
            }
        }
        u.f.a aVarH0 = u.f.h0();
        aVarH0.B(gVarK);
        aVarH0.C(J(aVarE));
        aVarH0.D(xVarF);
        return u.h.i0().C(aVarH0).build();
    }

    public String b() {
        return this.f19570b;
    }

    public s1 b0(pv.v vVar) {
        return Y(vVar.b());
    }

    nv.e c(u.d dVar) {
        ArrayList arrayList = new ArrayList();
        Iterator<u.h> it = dVar.f0().iterator();
        while (it.hasNext()) {
            arrayList.add(k(it.next()));
        }
        return new nv.e(arrayList, d(dVar.g0()));
    }

    e.a d(u.d.b bVar) {
        int i11 = a.f19577g[bVar.ordinal()];
        if (i11 == 1) {
            return e.a.AND;
        }
        if (i11 == 2) {
            return e.a.OR;
        }
        throw vv.b.a("Only AND and OR composite filter types are supported.", new Object[0]);
    }

    public h0 f(v.c cVar) {
        int iF0 = cVar.f0();
        vv.b.c(iF0 == 1, "DocumentsTarget contained other than 1 document %d", Integer.valueOf(iF0));
        return nv.b0.a(u(cVar.e0(0))).j();
    }

    nv.i h(u.f fVar) {
        return nv.i.c(pv.q.v(fVar.e0().c0()), i(fVar.f0()), fVar.g0());
    }

    nv.j k(u.h hVar) {
        int i11 = a.f19578h[hVar.g0().ordinal()];
        if (i11 == 1) {
            return c(hVar.d0());
        }
        if (i11 == 2) {
            return h(hVar.f0());
        }
        if (i11 == 3) {
            return A(hVar.h0());
        }
        throw vv.b.a("Unrecognized Filter.filterType %d", hVar.g0());
    }

    public pv.k n(String str) {
        pv.t tVarX = x(str);
        vv.b.c(tVarX.m(1).equals(this.f19569a.d()), "Tried to deserialize key from different project.", new Object[0]);
        vv.b.c(tVarX.m(3).equals(this.f19569a.c()), "Tried to deserialize key from different database.", new Object[0]);
        return pv.k.i(d0(tVarX));
    }

    public qv.f o(cx.y yVar) {
        qv.m mVarT = yVar.q0() ? t(yVar.i0()) : qv.m.f63811c;
        ArrayList arrayList = new ArrayList();
        Iterator<k.c> it = yVar.o0().iterator();
        while (it.hasNext()) {
            arrayList.add(j(it.next()));
        }
        int i11 = a.f19571a[yVar.k0().ordinal()];
        if (i11 == 1) {
            return yVar.t0() ? new qv.l(n(yVar.m0().g0()), pv.s.j(yVar.m0().e0()), e(yVar.n0()), mVarT, arrayList) : new qv.o(n(yVar.m0().g0()), pv.s.j(yVar.m0().e0()), mVarT, arrayList);
        }
        if (i11 == 2) {
            return new qv.c(n(yVar.j0()), mVarT);
        }
        if (i11 == 3) {
            return new qv.q(n(yVar.p0()), mVarT);
        }
        throw vv.b.a("Unknown mutation operation: %d", yVar.k0());
    }

    public qv.i p(cx.b0 b0Var, pv.v vVar) {
        pv.v vVarB = B(b0Var.c0());
        if (!pv.v.f61980b.equals(vVarB)) {
            vVar = vVarB;
        }
        int iZ = b0Var.Z();
        ArrayList arrayList = new ArrayList(iZ);
        for (int i11 = 0; i11 < iZ; i11++) {
            arrayList.add(b0Var.Y(i11));
        }
        return new qv.i(vVar, arrayList);
    }

    public com.google.firebase.firestore.a0 s(v.d dVar) {
        vv.b.c(dVar.c0() == v.d.b.STRUCTURED_PIPELINE, "Unknown pipeline_type in PipelineQueryTarget: " + dVar.c0(), new Object[0]);
        cx.r rVarC0 = dVar.d0().c0();
        ArrayList arrayList = new ArrayList();
        Iterator<r.c> it = rVarC0.e0().iterator();
        while (it.hasNext()) {
            arrayList.add(y(it.next()));
        }
        return new com.google.firebase.firestore.a0(null, this, new com.google.firebase.firestore.f0(a()), arrayList, null);
    }

    public h0 v(v.e eVar) {
        return w(eVar.d0(), eVar.e0());
    }

    public h0 w(String str, cx.u uVar) {
        pv.t tVar;
        String strD0;
        List arrayList;
        pv.t tVarU = u(str);
        int iN0 = uVar.n0();
        if (iN0 <= 0) {
            tVar = tVarU;
            strD0 = null;
        } else {
            vv.b.c(iN0 == 1, "StructuredQuery.from with more than one collection is not supported.", new Object[0]);
            u.c cVarM0 = uVar.m0(0);
            if (cVarM0.c0()) {
                tVar = tVarU;
                strD0 = cVarM0.d0();
            } else {
                tVarU = tVarU.a(cVarM0.d0());
                tVar = tVarU;
                strD0 = null;
            }
        }
        List<nv.j> listL = uVar.w0() ? l(uVar.s0()) : Collections.EMPTY_LIST;
        int iQ0 = uVar.q0();
        if (iQ0 > 0) {
            arrayList = new ArrayList(iQ0);
            for (int i11 = 0; i11 < iQ0; i11++) {
                arrayList.add(q(uVar.p0(i11)));
            }
        } else {
            arrayList = Collections.EMPTY_LIST;
        }
        return new h0(tVar, strD0, listL, arrayList, uVar.u0() ? uVar.o0().c0() : -1L, uVar.v0() ? new nv.c(uVar.r0().getValuesList(), uVar.r0().e0()) : null, uVar.t0() ? new nv.c(uVar.l0().getValuesList(), !uVar.l0().e0()) : null);
    }

    public Timestamp z(s1 s1Var) {
        return new Timestamp(s1Var.e0(), s1Var.d0());
    }
}
