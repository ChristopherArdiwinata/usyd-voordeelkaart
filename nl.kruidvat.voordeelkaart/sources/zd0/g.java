package zd0;

import b6.FontWeight;
import com.adyen.threeds2.R;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import n2.k1;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.h3;
import t2.x3;
import v4.r1;
import x5.TextStyle;

/* JADX INFO: compiled from: StoreFinderHostScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f92987a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.q<h3, InterfaceC3901q, Integer, l30.j0> f92988b = h4.m.c(344120206, false, new z30.q() { // from class: zd0.a
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return g.n((h3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static z30.q<v2.f, InterfaceC3901q, Integer, l30.j0> f92989c = h4.m.c(-1688319745, false, new z30.q() { // from class: zd0.b
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return g.o((v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static z30.q<v2.f, InterfaceC3901q, Integer, l30.j0> f92990d = h4.m.c(2013275180, false, new z30.q() { // from class: zd0.c
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return g.m((v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static z30.q<ex.a<StoreClusterItem>, InterfaceC3901q, Integer, l30.j0> f92991e = h4.m.c(1599947617, false, new z30.q() { // from class: zd0.d
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return g.k((ex.a) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(ex.a cluster, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(cluster, "cluster");
        if (C3804c0.m()) {
            C3804c0.q(1599947617, i11, -1, "nl.kruidvat.customer.app.ui.stores.ComposableSingletons$StoreFinderHostScreenKt.lambda$1599947617.<anonymous> (StoreFinderHostScreen.kt:831)");
        }
        m.Companion companion = o4.m.INSTANCE;
        Object objE = interfaceC3901q.E();
        if (objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.l() { // from class: zd0.f
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return g.l((u5.i0) obj);
                }
            };
            interfaceC3901q.w(objE);
        }
        o4.m mVarA = u5.w.a(companion, (z30.l) objE);
        e.Companion companion2 = o4.e.INSTANCE;
        InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion2.e(), false);
        int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
        InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
        o4.m mVarE = o4.k.e(interfaceC3901q, mVarA);
        g.Companion companion3 = n5.g.INSTANCE;
        z30.a<n5.g> aVarB = companion3.b();
        if (interfaceC3901q.l() == null) {
            C3873m.d();
        }
        interfaceC3901q.J();
        if (interfaceC3901q.getInserting()) {
            interfaceC3901q.M(aVarB);
        } else {
            interfaceC3901q.u();
        }
        InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
        C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion3.d());
        C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
        C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
        C3970z5.g(interfaceC3901qC, companion3.a());
        C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
        t2.y yVar = t2.y.f70889a;
        k1.c(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_map_cluster, interfaceC3901q, 6), "marker", yVar.j(companion, companion2.e()), null, null, 0.0f, null, interfaceC3901q, z4.c.f91912g | 48, R.styleable.AppCompatTheme_windowFixedHeightMajor);
        o4.m mVarJ = yVar.j(companion, companion2.e());
        String strValueOf = String.valueOf(cluster.a());
        long jG = l6.x.g(16);
        long jG2 = l6.x.g(30);
        b6.m mVarA2 = ce0.c.a();
        C3423nc.o(strValueOf, mVarJ, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(r1.INSTANCE.i(), jG, FontWeight.INSTANCE.l(), null, null, mVarA2, null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131068);
        interfaceC3901q.y();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(u5.i0 clearAndSetSemantics) {
        kotlin.jvm.internal.s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2013275180, i11, -1, "nl.kruidvat.customer.app.ui.stores.ComposableSingletons$StoreFinderHostScreenKt.lambda$2013275180.<anonymous> (StoreFinderHostScreen.kt:750)");
            }
            float f11 = 16;
            o4.m mVarR = e3.r(x3.h(o4.m.INSTANCE, 0.0f, 1, null), l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.store_finder_list_title, interfaceC3901q, 6), mVarR, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(21), FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131068);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(h3 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(it, "it");
        if ((i11 & 6) == 0) {
            i11 |= interfaceC3901q.X(it) ? 4 : 2;
        }
        if (interfaceC3901q.q((i11 & 19) != 18, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(344120206, i11, -1, "nl.kruidvat.customer.app.ui.stores.ComposableSingletons$StoreFinderHostScreenKt.lambda$344120206.<anonymous> (StoreFinderHostScreen.kt:202)");
            }
            cd0.k.k(x3.f(e3.l(o4.m.INSTANCE, it), 0.0f, 1, null), null, null, null, interfaceC3901q, 48, 12);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1688319745, i11, -1, "nl.kruidvat.customer.app.ui.stores.ComposableSingletons$StoreFinderHostScreenKt.lambda$-1688319745.<anonymous> (StoreFinderHostScreen.kt:502)");
            }
            o4.m mVarH = x3.h(o4.m.INSTANCE, 0.0f, 1, null);
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: zd0.e
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return g.p((u5.i0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            o4.m mVarD = u5.w.d(mVarH, false, (z30.l) objE, 1, null);
            float f11 = 16;
            o4.m mVarR = e3.r(mVarD, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.store_finder_list_title, interfaceC3901q, 6), mVarR, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(21), FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131068);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return l30.j0.f45804a;
    }

    public final z30.q<v2.f, InterfaceC3901q, Integer, l30.j0> g() {
        return f92989c;
    }

    public final z30.q<ex.a<StoreClusterItem>, InterfaceC3901q, Integer, l30.j0> h() {
        return f92991e;
    }

    public final z30.q<v2.f, InterfaceC3901q, Integer, l30.j0> i() {
        return f92990d;
    }

    public final z30.q<h3, InterfaceC3901q, Integer, l30.j0> j() {
        return f92988b;
    }
}
