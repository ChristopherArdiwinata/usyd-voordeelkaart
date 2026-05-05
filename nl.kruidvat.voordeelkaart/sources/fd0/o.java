package fd0;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC2223m;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.eg;
import t2.x3;

/* JADX INFO: compiled from: PaymentScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f29970a = new o();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.p<InterfaceC3901q, Integer, l30.j0> f29971b = h4.m.c(333610795, false, new z30.p() { // from class: fd0.m
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return o.f((InterfaceC3901q) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static z30.q<InterfaceC2223m, InterfaceC3901q, Integer, l30.j0> f29972c = h4.m.c(1009814938, false, new z30.q() { // from class: fd0.n
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return o.e((InterfaceC2223m) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(InterfaceC2223m AnimatedVisibility, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(AnimatedVisibility, "$this$AnimatedVisibility");
        if (C3804c0.m()) {
            C3804c0.q(1009814938, i11, -1, "nl.kruidvat.customer.app.ui.payment.ComposableSingletons$PaymentScreenKt.lambda$1009814938.<anonymous> (PaymentScreen.kt:871)");
        }
        eg.n(x3.h(o4.m.INSTANCE, 0.0f, 1, null), nl.kruidvat.voordeelkaart.R.string.giftcard_deleted_title, kotlin.collections.u.e(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.giftcard_deleted_subtitle)), false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, interfaceC3901q, 438, 1016);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(333610795, i11, -1, "nl.kruidvat.customer.app.ui.payment.ComposableSingletons$PaymentScreenKt.lambda$333610795.<anonymous> (PaymentScreen.kt:207)");
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    public final z30.q<InterfaceC2223m, InterfaceC3901q, Integer, l30.j0> c() {
        return f29972c;
    }

    public final z30.p<InterfaceC3901q, Integer, l30.j0> d() {
        return f29971b;
    }
}
