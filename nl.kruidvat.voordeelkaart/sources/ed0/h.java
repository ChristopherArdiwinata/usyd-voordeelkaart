package ed0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import kotlin.C3353j2;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import x5.TextStyle;

/* JADX INFO: compiled from: OrdersHistoryScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f25669a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.p<InterfaceC3901q, Integer, l30.j0> f25670b = h4.m.c(-1693523044, false, new z30.p() { // from class: ed0.f
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return h.f((InterfaceC3901q) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static z30.q<v2.f, InterfaceC3901q, Integer, l30.j0> f25671c = h4.m.c(654007970, false, new z30.q() { // from class: ed0.g
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return h.e((v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(654007970, i11, -1, "nl.kruidvat.customer.app.ui.orders.ComposableSingletons$OrdersHistoryScreenKt.lambda$654007970.<anonymous> (OrdersHistoryScreen.kt:201)");
            }
            o4.m mVarN = t2.e3.n(o4.m.INSTANCE, l6.i.j(16));
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.store_orders_title, interfaceC3901q, 6), mVarN, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 48, 0, 131068);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1693523044, i11, -1, "nl.kruidvat.customer.app.ui.orders.ComposableSingletons$OrdersHistoryScreenKt.lambda$-1693523044.<anonymous> (OrdersHistoryScreen.kt:90)");
            }
            C3353j2.h(null, l6.i.j(1), ce0.a.j(), interfaceC3901q, 432, 1);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    public final z30.p<InterfaceC3901q, Integer, l30.j0> c() {
        return f25670b;
    }

    public final z30.q<v2.f, InterfaceC3901q, Integer, l30.j0> d() {
        return f25671c;
    }
}
