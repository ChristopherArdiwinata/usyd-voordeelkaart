package vd0;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.rg;
import l30.j0;
import v4.r1;
import z30.p;

/* JADX INFO: compiled from: LoyaltyQueueWallScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f80535a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static p<InterfaceC3901q, Integer, j0> f80536b = h4.m.c(-588623515, false, new p() { // from class: vd0.a
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return b.c((InterfaceC3901q) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c(InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-588623515, i11, -1, "nl.kruidvat.customer.app.ui.queue.ComposableSingletons$LoyaltyQueueWallScreenKt.lambda$-588623515.<anonymous> (LoyaltyQueueWallScreen.kt:56)");
            }
            rg.h(null, r1.INSTANCE.i(), true, null, null, null, null, 0L, null, false, null, null, interfaceC3901q, 432, 0, 4089);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    public final p<InterfaceC3901q, Integer, j0> b() {
        return f80536b;
    }
}
