package he0;

import com.adyen.threeds2.R;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import t2.x3;

/* JADX INFO: compiled from: WishlistScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f34942a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.q<String, InterfaceC3901q, Integer, l30.j0> f34943b = h4.m.c(-1572576529, false, new z30.q() { // from class: he0.a
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return b.c((String) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c(String it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(it, "it");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1572576529, i11, -1, "nl.kruidvat.customer.app.ui.wishlist.ComposableSingletons$WishlistScreenKt.lambda$-1572576529.<anonymous> (WishlistScreen.kt:371)");
            }
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_heart_empty, interfaceC3901q, 6), null, x3.f(o4.m.INSTANCE, 0.0f, 1, null), ce0.a.B(), interfaceC3901q, z4.c.f91912g | 3504, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    public final z30.q<String, InterfaceC3901q, Integer, l30.j0> b() {
        return f34943b;
    }
}
