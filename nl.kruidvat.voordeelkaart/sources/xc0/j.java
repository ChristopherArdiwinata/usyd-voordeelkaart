package xc0;

import b6.FontWeight;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.y2;
import kotlin.z2;
import t2.e3;
import x5.Placeholder;
import x5.TextStyle;
import x5.e;

/* JADX INFO: compiled from: FreeProductsBannerComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f86927a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.q<String, InterfaceC3901q, Integer, l30.j0> f86928b = h4.m.c(-1699149765, false, new z30.q() { // from class: xc0.h
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return j.d((String) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static z30.q<t2.i0, InterfaceC3901q, Integer, l30.j0> f86929c = h4.m.c(-52971498, false, new z30.q() { // from class: xc0.i
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return j.e((t2.i0) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d(String it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(it, "it");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1699149765, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.components.ComposableSingletons$FreeProductsBannerComposableKt.lambda$-1699149765.<anonymous> (FreeProductsBannerComposable.kt:91)");
            }
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_kvclub_heart, interfaceC3901q, 6), "heart", null, v4.r1.INSTANCE.h(), interfaceC3901q, z4.c.f91912g | 3120, 4);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(t2.i0 Card, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(Card, "$this$Card");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-52971498, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.components.ComposableSingletons$FreeProductsBannerComposableKt.lambda$-52971498.<anonymous> (FreeProductsBannerComposable.kt:59)");
            }
            o4.m mVarN = e3.n(o4.m.INSTANCE, l6.i.j(20));
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.free_product_title, interfaceC3901q, 6);
            e.b bVar = new e.b(0, 1, null);
            try {
                List listP0 = x60.r.P0(strB, new String[]{"[ICON]"}, false, 0, 6, null);
                String str = (String) listP0.get(0);
                String str2 = (String) listP0.get(1);
                bVar.h(str);
                z2.a(bVar, "inlineContent", "[icon]");
                bVar.h(str2);
            } catch (Exception unused) {
                bVar.h(strB);
            }
            C3423nc.p(bVar.r(), mVarN, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, kotlin.collections.r0.f(new l30.s("inlineContent", new y2(new Placeholder(l6.x.d(2), l6.x.g(16), x5.g0.INSTANCE.c(), null), f86928b))), null, new TextStyle(ce0.a.u0(), l6.x.g(16), FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 48, 0, 196604);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    public final z30.q<t2.i0, InterfaceC3901q, Integer, l30.j0> c() {
        return f86929c;
    }
}
