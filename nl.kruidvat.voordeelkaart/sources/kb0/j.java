package kb0;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import t2.a4;
import t2.x3;

/* JADX INFO: compiled from: OrderItemsComposable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f43557a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.q<v2.f, InterfaceC3901q, Integer, l30.j0> f43558b = h4.m.c(1348396567, false, new z30.q() { // from class: kb0.h
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return j.e((v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static z30.q<v2.f, InterfaceC3901q, Integer, l30.j0> f43559c = h4.m.c(-358889266, false, new z30.q() { // from class: kb0.i
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return j.f((v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1348396567, i11, -1, "nl.kruidvat.customer.app.ui.cart.order.ComposableSingletons$OrderItemsComposableKt.lambda$1348396567.<anonymous> (OrderItemsComposable.kt:180)");
            }
            a4.a(x3.w(o4.m.INSTANCE, l6.i.j(16)), interfaceC3901q, 6);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-358889266, i11, -1, "nl.kruidvat.customer.app.ui.cart.order.ComposableSingletons$OrderItemsComposableKt.lambda$-358889266.<anonymous> (OrderItemsComposable.kt:187)");
            }
            a4.a(x3.w(o4.m.INSTANCE, l6.i.j(8)), interfaceC3901q, 6);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    public final z30.q<v2.f, InterfaceC3901q, Integer, l30.j0> c() {
        return f43559c;
    }

    public final z30.q<v2.f, InterfaceC3901q, Integer, l30.j0> d() {
        return f43558b;
    }
}
