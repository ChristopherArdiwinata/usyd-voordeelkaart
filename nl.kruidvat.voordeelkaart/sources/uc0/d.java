package uc0;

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
import t2.e3;
import t2.x3;
import x5.SpanStyle;
import x5.TextStyle;
import x5.e;

/* JADX INFO: compiled from: MyKruidvatScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f75684a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.q<t2.i0, InterfaceC3901q, Integer, l30.j0> f75685b = h4.m.c(1021192224, false, new z30.q() { // from class: uc0.c
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return d.c((t2.i0) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c(t2.i0 Card, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(Card, "$this$Card");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1021192224, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.ComposableSingletons$MyKruidvatScreenKt.lambda$1021192224.<anonymous> (MyKruidvatScreen.kt:372)");
            }
            o4.m mVarD = x3.d(e3.n(o4.m.INSTANCE, l6.i.j(20)), 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.e(), o4.e.INSTANCE.k(), interfaceC3901q, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarD);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.card_scan_title, interfaceC3901q, 6);
            long jG = l6.x.g(21);
            long jG2 = l6.x.g(24);
            b6.m mVarA = ce0.c.a();
            FontWeight.Companion companion2 = FontWeight.INSTANCE;
            C3423nc.o(strB, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG, companion2.k(), null, null, mVarA, null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
            interfaceC3901q.Y(1930232830);
            e.b bVar = new e.b(0, 1, null);
            bVar.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.card_scan_hint_normal, interfaceC3901q, 6));
            bVar.h(" ");
            interfaceC3901q.Y(1930237985);
            int iQ = bVar.q(new SpanStyle(ce0.a.U(), 0L, companion2.k(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65530, null));
            try {
                bVar.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.card_scan_hint_spanned, interfaceC3901q, 6));
                l30.j0 j0Var2 = l30.j0.f45804a;
                bVar.n(iQ);
                interfaceC3901q.R();
                x5.e eVarR = bVar.r();
                interfaceC3901q.R();
                C3423nc.p(eVarR, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, new TextStyle(ce0.a.u0(), l6.x.g(16), companion2.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 262142);
                interfaceC3901q.y();
                if (C3804c0.m()) {
                    C3804c0.p();
                }
            } catch (Throwable th2) {
                bVar.n(iQ);
                throw th2;
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    public final z30.q<t2.i0, InterfaceC3901q, Integer, l30.j0> b() {
        return f75685b;
    }
}
