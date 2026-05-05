package id0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import i6.j;
import id0.e4;
import ie0.ProductUiState;
import ie0.a0;
import java.util.ArrayList;
import kotlin.C3353j2;
import kotlin.C3375k9;
import kotlin.C3423nc;
import kotlin.C3503t2;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3970z5;
import kotlin.EnumC3197y;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3509t8;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l9.LoadStates;
import l9.n0;
import l9.w;
import ld0.ProductFiltersUiState;
import n5.g;
import nl.kruidvat.customer.model.PLPType;
import o4.m;
import pa0.c;
import x5.TextStyle;

/* JADX INFO: compiled from: ProductListScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f37683a = new l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.p<InterfaceC3901q, Integer, l30.j0> f37684b = h4.m.c(1290206683, false, new z30.p() { // from class: id0.a
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return l.s((InterfaceC3901q) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static z30.q<InterfaceC3509t8, InterfaceC3901q, Integer, l30.j0> f37685c = h4.m.c(809177641, false, new z30.q() { // from class: id0.c
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return l.u((InterfaceC3509t8) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static z30.q<v2.f, InterfaceC3901q, Integer, l30.j0> f37686d = h4.m.c(1089929612, false, new z30.q() { // from class: id0.d
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return l.q((v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static z30.q<v2.f, InterfaceC3901q, Integer, l30.j0> f37687e = h4.m.c(-1175851306, false, new z30.q() { // from class: id0.e
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return l.y((v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static z30.q<v2.f, InterfaceC3901q, Integer, l30.j0> f37688f = h4.m.c(-2139743937, false, new z30.q() { // from class: id0.f
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return l.A((v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static z30.q<v2.f, InterfaceC3901q, Integer, l30.j0> f37689g = h4.m.c(488134248, false, new z30.q() { // from class: id0.g
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return l.t((v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static z30.p<InterfaceC3901q, Integer, l30.j0> f37690h = h4.m.c(1206184023, false, new z30.p() { // from class: id0.h
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return l.r((InterfaceC3901q) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-2139743937, i11, -1, "nl.kruidvat.customer.app.ui.plp.ComposableSingletons$ProductListScreenKt.lambda$-2139743937.<anonymous> (ProductListScreen.kt:1457)");
            }
            n2.k1.c(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.img_empty_purchased_products, interfaceC3901q, 6), null, t2.e3.n(t2.x3.h(o4.m.INSTANCE, 0.0f, 1, null), l6.i.j(16)), null, null, 0.0f, null, interfaceC3901q, z4.c.f91912g | 432, R.styleable.AppCompatTheme_windowFixedHeightMajor);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1089929612, i11, -1, "nl.kruidvat.customer.app.ui.plp.ComposableSingletons$ProductListScreenKt.lambda$1089929612.<anonymous> (ProductListScreen.kt:681)");
            }
            C3353j2.h(t2.e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(16), 0.0f, 0.0f, 13, null), l6.i.j(1), ce0.a.x(), interfaceC3901q, 438, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(InterfaceC3901q interfaceC3901q, int i11) {
        if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            interfaceC3901q.N();
            return l30.j0.f45804a;
        }
        if (C3804c0.m()) {
            C3804c0.q(1206184023, i11, -1, "nl.kruidvat.customer.app.ui.plp.ComposableSingletons$ProductListScreenKt.lambda$1206184023.<anonymous> (ProductListScreen.kt:1634)");
        }
        new e4.ProductListUiState(false, null, 3, null);
        new e4.ProductListHeaderUiState(null, null, jd0.g.DOUBLE, PLPType.PROMOTION, null, false, 168, "Make-down", "down down", false, false, null, new e4.PromoDetails(x60.r.L("A very long long promotion of your dreams", 3), "2099-02-31"), null, false, null, 60979, null);
        new e4.ProductListActionsUiState(3, null, false, 6, null);
        new c.EventUiState(null, 1, null);
        n0.Companion companion = l9.n0.INSTANCE;
        ArrayList arrayList = new ArrayList(12);
        for (int i12 = 0; i12 < 12; i12++) {
            arrayList.add(new ProductUiState(new Product(null, null, null, null, null, null, null, null, null, null, null, null, String.valueOf(i12), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "Product " + i12, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -4097, -8388609, -1, -1, -1, 15, null), 0, 15, 1, a0.a.f37988a, true, false, false, false, 0, null, false, null, null, null, null, null, false, null, false, EnumC3197y.NORMAL, null, null, null, null, 32505792, null));
        }
        i70.r0.a(n0.Companion.g(companion, arrayList, new LoadStates(new w.NotLoading(false), new w.NotLoading(true), new w.NotLoading(true)), null, 0, 0, 28, null));
        kotlin.collections.a1.d();
        new e4.SearchOfflineNoteState(null, false, 3, null);
        kotlin.collections.u.n();
        new ProductFiltersUiState(false, null, null, null, false, false, null, 0, null, false, false, false, false, null, 16383, null);
        throw new l30.r(null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1290206683, i11, -1, "nl.kruidvat.customer.app.ui.plp.ComposableSingletons$ProductListScreenKt.lambda$1290206683.<anonymous> (ProductListScreen.kt:267)");
            }
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_snackbar_close_light, interfaceC3901q, 6), null, null, ce0.a.B(), interfaceC3901q, z4.c.f91912g | 3120, 4);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(488134248, i11, -1, "nl.kruidvat.customer.app.ui.plp.ComposableSingletons$ProductListScreenKt.lambda$488134248.<anonymous> (ProductListScreen.kt:1468)");
            }
            m.Companion companion = o4.m.INSTANCE;
            float f11 = 16;
            o4.m mVarH = t2.x3.h(t2.e3.p(companion, l6.i.j(f11), 0.0f, 2, null), 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarH);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.purchased_products_emptylist_title, interfaceC3901q, 6);
            long jG = l6.x.g(21);
            long jG2 = l6.x.g(24);
            b6.m mVarB = ce0.c.b();
            FontWeight fontWeight = new FontWeight(700);
            long jU0 = ce0.a.u0();
            j.Companion companion3 = i6.j.INSTANCE;
            C3423nc.o(strB, t2.e3.n(t2.x3.h(companion, 0.0f, 1, null), l6.i.j(f11)), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(jU0, jG, fontWeight, null, null, mVarB, null, 0L, null, null, null, 0L, null, null, null, companion3.a(), 0, jG2, null, null, null, 0, 0, null, 16613336, null), interfaceC3901q, 48, 0, 131068);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.purchased_products_emptylist_content, interfaceC3901q, 6), t2.x3.h(t2.e3.r(companion, 0.0f, l6.i.j(4), 0.0f, 0.0f, 13, null), 0.0f, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, companion3.a(), 0, l6.x.g(20), null, null, null, 0, 0, null, 16613336, null), interfaceC3901q, 48, 0, 131068);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(final InterfaceC3509t8 it, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(it, "it");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(it) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(809177641, i12, -1, "nl.kruidvat.customer.app.ui.plp.ComposableSingletons$ProductListScreenKt.lambda$809177641.<anonymous> (ProductListScreen.kt:247)");
            }
            float f11 = 8;
            C3375k9.i(t2.e3.r(o4.m.INSTANCE, l6.i.j(f11), 0.0f, l6.i.j(f11), l6.i.j(f11), 2, null), null, h4.m.e(-2063023043, true, new z30.p() { // from class: id0.j
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return l.v(it, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), false, null, s5.a.a(nl.kruidvat.voordeelkaart.R.color.colorProductDetailStockSuccess, interfaceC3901q, 6), 0L, 0L, 0L, h4.m.e(-1903010620, true, new z30.p() { // from class: id0.k
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return l.x(it, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 805306758, 474);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(final InterfaceC3509t8 interfaceC3509t8, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-2063023043, i11, -1, "nl.kruidvat.customer.app.ui.plp.ComposableSingletons$ProductListScreenKt.lambda$809177641.<anonymous>.<anonymous> (ProductListScreen.kt:264)");
            }
            boolean zX = interfaceC3901q.X(interfaceC3509t8);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: id0.b
                    @Override // z30.a
                    public final Object invoke() {
                        return l.w(interfaceC3509t8);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3503t2.c((z30.a) objE, null, false, null, null, null, f37684b, interfaceC3901q, 1572864, 62);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(InterfaceC3509t8 interfaceC3509t8) {
        interfaceC3509t8.dismiss();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(InterfaceC3509t8 interfaceC3509t8, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1903010620, i11, -1, "nl.kruidvat.customer.app.ui.plp.ComposableSingletons$ProductListScreenKt.lambda$809177641.<anonymous>.<anonymous> (ProductListScreen.kt:255)");
            }
            String message = interfaceC3509t8.getVisuals().getMessage();
            b6.m mVarA = ce0.c.a();
            C3423nc.o(message, null, ce0.a.t0(), null, l6.x.g(14), null, FontWeight.INSTANCE.c(), mVarA, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3901q, 14180736, 0, 261930);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1175851306, i11, -1, "nl.kruidvat.customer.app.ui.plp.ComposableSingletons$ProductListScreenKt.lambda$-1175851306.<anonymous> (ProductListScreen.kt:1426)");
            }
            o4.m mVarR = t2.e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(32), 0.0f, 0.0f, 13, null);
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: id0.i
                    @Override // z30.a
                    public final Object invoke() {
                        return l.z();
                    }
                };
                interfaceC3901q.w(objE);
            }
            cd0.k.k(mVarR, null, (z30.a) objE, null, interfaceC3901q, 390, 10);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z() {
        return l30.j0.f45804a;
    }

    public final z30.q<v2.f, InterfaceC3901q, Integer, l30.j0> l() {
        return f37687e;
    }

    public final z30.q<v2.f, InterfaceC3901q, Integer, l30.j0> m() {
        return f37688f;
    }

    public final z30.q<v2.f, InterfaceC3901q, Integer, l30.j0> n() {
        return f37686d;
    }

    public final z30.q<v2.f, InterfaceC3901q, Integer, l30.j0> o() {
        return f37689g;
    }

    public final z30.q<InterfaceC3509t8, InterfaceC3901q, Integer, l30.j0> p() {
        return f37685c;
    }
}
