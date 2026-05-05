package kotlin;

import ce0.a;
import com.adyen.threeds2.R;
import h4.m;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import s5.d;
import z30.q;
import z4.c;

/* JADX INFO: renamed from: tb0.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KVPriceShop4Nop.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3075l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3075l0 f72307a = new C3075l0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static q<String, InterfaceC3901q, Integer, j0> f72308b = m.c(1923320212, false, new q() { // from class: tb0.k0
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return C3075l0.c((String) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c(String it, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(it, "it");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1923320212, i11, -1, "nl.kruidvat.customer.app.ui.common.ComposableSingletons$KVPriceShop4NopKt.lambda$1923320212.<anonymous> (KVPriceShop4Nop.kt:48)");
            }
            C3559x2.e(d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_kvclub_heart, interfaceC3901q, 6), null, null, a.Q(), interfaceC3901q, c.f91912g | 3120, 4);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    public final q<String, InterfaceC3901q, Integer, j0> b() {
        return f72308b;
    }
}
