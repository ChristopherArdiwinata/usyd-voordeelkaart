package ed0;

import b6.FontWeight;
import com.adyen.threeds2.R;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import n5.g;
import o4.m;
import x5.TextStyle;

/* JADX INFO: compiled from: OrderDetailsScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f25608a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.p<InterfaceC3901q, Integer, l30.j0> f25609b = h4.m.c(1790645166, false, new z30.p() { // from class: ed0.d
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return e.c((InterfaceC3901q) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c(InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1790645166, i11, -1, "nl.kruidvat.customer.app.ui.orders.ComposableSingletons$OrderDetailsScreenKt.lambda$1790645166.<anonymous> (OrderDetailsScreen.kt:1030)");
            }
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarD = n2.j.d(t2.x3.h(companion, 0.0f, 1, null), ce0.a.c(), null, 2, null);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.h(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarD);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.y yVar = t2.y.f70889a;
            o4.m mVarN = t2.e3.n(companion, l6.i.j(16));
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_customer_service, interfaceC3901q, 6), mVarN, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(24), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(30), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 48, 0, 131068);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    public final z30.p<InterfaceC3901q, Integer, l30.j0> b() {
        return f25609b;
    }
}
