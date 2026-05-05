package ud0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import n5.g;
import o4.e;
import t2.e3;
import t2.f0;
import t2.j;
import x5.TextStyle;

/* JADX INFO: compiled from: PreviousPurchasedProductsScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f75925a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.q<v2.f, InterfaceC3901q, Integer, j0> f75926b = h4.m.c(-1309771947, false, new z30.q() { // from class: ud0.a
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return b.c((v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c(v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1309771947, i11, -1, "nl.kruidvat.customer.app.ui.purchased_list.ComposableSingletons$PreviousPurchasedProductsScreenKt.lambda$-1309771947.<anonymous> (PreviousPurchasedProductsScreen.kt:231)");
            }
            j.f fVarR = t2.j.f70622a.r(l6.i.j(8));
            e.b bVarK = o4.e.INSTANCE.k();
            o4.m mVarP = e3.p(o4.m.INSTANCE, l6.i.j(16), 0.0f, 2, null);
            InterfaceC2455v0 interfaceC2455v0A = f0.a(fVarR, bVarK, interfaceC3901q, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarP);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.personal_offers_purchased_products_title, interfaceC3901q, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(24), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(30), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.personal_offers_purchased_products_subtitle, interfaceC3901q, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), ce0.b.a(), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, ce0.b.f(), null, null, null, 0L, null, null, null, 0, 0, ce0.b.k(), null, null, null, 0, 0, null, 16645976, null), interfaceC3901q, 0, 0, 131070);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    public final z30.q<v2.f, InterfaceC3901q, Integer, j0> b() {
        return f75926b;
    }
}
