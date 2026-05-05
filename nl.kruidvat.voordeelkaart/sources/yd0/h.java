package yd0;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: StoreListComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f90578a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.q<v2.f, InterfaceC3901q, Integer, l30.j0> f90579b = h4.m.c(2010002543, false, new z30.q() { // from class: yd0.g
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return h.c((v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c(v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2010002543, i11, -1, "nl.kruidvat.customer.app.ui.store.ComposableSingletons$StoreListComposableKt.lambda$2010002543.<anonymous> (StoreListComposable.kt:260)");
            }
            m1.N(null, interfaceC3901q, 0, 1);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    public final z30.q<v2.f, InterfaceC3901q, Integer, l30.j0> b() {
        return f90579b;
    }
}
