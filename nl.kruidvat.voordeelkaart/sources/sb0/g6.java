package sb0;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC2223m;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.eg;

/* JADX INFO: compiled from: CheckoutScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g6 f67810a = new g6();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.p<InterfaceC3901q, Integer, l30.j0> f67811b = h4.m.c(-408965926, false, new z30.p() { // from class: sb0.e6
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return g6.f((InterfaceC3901q) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static z30.q<InterfaceC2223m, InterfaceC3901q, Integer, l30.j0> f67812c = h4.m.c(891607146, false, new z30.q() { // from class: sb0.f6
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return g6.e((InterfaceC2223m) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(InterfaceC2223m AnimatedVisibility, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(AnimatedVisibility, "$this$AnimatedVisibility");
        if (C3804c0.m()) {
            C3804c0.q(891607146, i11, -1, "nl.kruidvat.customer.app.ui.checkout.ComposableSingletons$CheckoutScreenKt.lambda$891607146.<anonymous> (CheckoutScreen.kt:492)");
        }
        eg.n(t2.x3.h(o4.m.INSTANCE, 0.0f, 1, null), nl.kruidvat.voordeelkaart.R.string.checkout_profile_updated_title, kotlin.collections.u.e(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.checkout_profile_updated_subtitle)), false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, interfaceC3901q, 3510, 1008);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-408965926, i11, -1, "nl.kruidvat.customer.app.ui.checkout.ComposableSingletons$CheckoutScreenKt.lambda$-408965926.<anonymous> (CheckoutScreen.kt:167)");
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
        return f67811b;
    }

    public final z30.q<InterfaceC2223m, InterfaceC3901q, Integer, l30.j0> d() {
        return f67812c;
    }
}
