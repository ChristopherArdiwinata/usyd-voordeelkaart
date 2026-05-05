package od0;

import com.adyen.threeds2.R;
import kotlin.C3042h7;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: ProductDetailScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f57492a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.q<v2.f, InterfaceC3901q, Integer, l30.j0> f57493b = h4.m.c(1439035498, false, new z30.q() { // from class: od0.h
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return k.g((v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static z30.p<InterfaceC3901q, Integer, l30.j0> f57494c = h4.m.c(-1973890753, false, new z30.p() { // from class: od0.i
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return k.i((InterfaceC3901q) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static z30.p<InterfaceC3901q, Integer, l30.j0> f57495d = h4.m.c(1952316481, false, new z30.p() { // from class: od0.j
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return k.h((InterfaceC3901q) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if ((i11 & 6) == 0) {
            i11 |= interfaceC3901q.X(item) ? 4 : 2;
        }
        if (interfaceC3901q.q((i11 & 19) != 18, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1439035498, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.ComposableSingletons$ProductDetailScreenKt.lambda$1439035498.<anonymous> (ProductDetailScreen.kt:714)");
            }
            C3042h7.b(t2.e3.p(v2.f.b(item, o4.m.INSTANCE, 0.0f, 1, null), l6.i.j(16), 0.0f, 2, null), 0L, l6.i.j(48), l6.i.j(2), interfaceC3901q, 3456, 2);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h(InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1952316481, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.ComposableSingletons$ProductDetailScreenKt.lambda$1952316481.<anonymous> (ProductDetailScreen.kt:1170)");
            }
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_info_icon_inverted, interfaceC3901q, 6), null, null, ce0.a.B(), interfaceC3901q, z4.c.f91912g | 3120, 4);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1973890753, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.ComposableSingletons$ProductDetailScreenKt.lambda$-1973890753.<anonymous> (ProductDetailScreen.kt:826)");
            }
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_info, interfaceC3901q, 6), null, null, ce0.a.D(), interfaceC3901q, z4.c.f91912g | 3120, 4);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    public final z30.p<InterfaceC3901q, Integer, l30.j0> d() {
        return f57494c;
    }

    public final z30.q<v2.f, InterfaceC3901q, Integer, l30.j0> e() {
        return f57493b;
    }

    public final z30.p<InterfaceC3901q, Integer, l30.j0> f() {
        return f57495d;
    }
}
