package kotlin;

import com.adyen.threeds2.R;
import h4.m;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import t2.i0;
import z30.q;

/* JADX INFO: renamed from: tb0.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KVLoyaltyCard.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3055j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3055j0 f72077a = new C3055j0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static q<i0, InterfaceC3901q, Integer, j0> f72078b = m.c(-368994209, false, new q() { // from class: tb0.i0
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return C3055j0.c((i0) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c(i0 Card, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(Card, "$this$Card");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-368994209, i11, -1, "nl.kruidvat.customer.app.ui.common.ComposableSingletons$KVLoyaltyCardKt.lambda$-368994209.<anonymous> (KVLoyaltyCard.kt:116)");
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    public final q<i0, InterfaceC3901q, Integer, j0> b() {
        return f72078b;
    }
}
