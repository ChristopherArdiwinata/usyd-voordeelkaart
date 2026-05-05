package ed0;

import b6.FontWeight;
import com.adyen.threeds2.R;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import x5.TextStyle;

/* JADX INFO: compiled from: OrderDetailsContactSellerComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f25530a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.p<InterfaceC3901q, Integer, l30.j0> f25531b = h4.m.c(-1111004844, false, new z30.p() { // from class: ed0.a
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return c.f((InterfaceC3901q) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static z30.p<InterfaceC3901q, Integer, l30.j0> f25532c = h4.m.c(788887433, false, new z30.p() { // from class: ed0.b
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return c.e((InterfaceC3901q) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(788887433, i11, -1, "nl.kruidvat.customer.app.ui.orders.ComposableSingletons$OrderDetailsContactSellerComposableKt.lambda$788887433.<anonymous> (OrderDetailsContactSellerComposable.kt:295)");
            }
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.contact_seller_placeholder, interfaceC3901q, 6);
            long jG = l6.x.g(16);
            long jG2 = l6.x.g(20);
            C3423nc.o(strB, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.v0(), jG, FontWeight.INSTANCE.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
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
                C3804c0.q(-1111004844, i11, -1, "nl.kruidvat.customer.app.ui.orders.ComposableSingletons$OrderDetailsContactSellerComposableKt.lambda$-1111004844.<anonymous> (OrderDetailsContactSellerComposable.kt:252)");
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    public final z30.p<InterfaceC3901q, Integer, l30.j0> c() {
        return f25531b;
    }

    public final z30.p<InterfaceC3901q, Integer, l30.j0> d() {
        return f25532c;
    }
}
