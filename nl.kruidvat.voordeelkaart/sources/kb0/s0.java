package kb0;

import b6.FontWeight;
import com.adyen.threeds2.R;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: OrderConfirmationToolbarComposable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lo4/m;", "modifier", "", "name", "Lkotlin/Function0;", "Ll30/j0;", "onClose", "c", "(Lo4/m;Ljava/lang/String;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s0 {
    public static final void c(o4.m mVar, final String name, final z30.a<l30.j0> onClose, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(onClose, "onClose");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1675373099);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.X(name) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onClose) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1675373099, i13, -1, "nl.kruidvat.customer.app.ui.cart.order.OrderConfirmationToolbarComposable (OrderConfirmationToolbarComposable.kt:36)");
            }
            o4.m mVarD = n2.j.d(x3.h(mVar3, 0.0f, 1, null), ce0.a.Q(), null, 2, null);
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarD);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.y yVar = t2.y.f70889a;
            m.Companion companion3 = o4.m.INSTANCE;
            float f11 = 16;
            o4.m mVarN = e3.n(companion3, l6.i.j(f11));
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), companion.k(), interfaceC3901qJ, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarN);
            z30.a<n5.g> aVarB2 = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB2);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion2.c());
            C3970z5.g(interfaceC3901qC2, companion2.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            float f12 = 32;
            o4.m mVarA = s4.f.a(e3.r(companion3, 0.0f, l6.i.j(f12), 0.0f, 0.0f, 13, null), b3.g.f());
            boolean z11 = (i13 & 896) == 256;
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: kb0.q0
                    @Override // z30.a
                    public final Object invoke() {
                        return s0.d(onClose);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_close2, interfaceC3901qJ, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.close, interfaceC3901qJ, 6), j0Var.c(x3.r(ee0.l0.l(mVarA, (z30.a) objE), l6.i.j(18)), companion.j()), ce0.a.C(), interfaceC3901qJ, z4.c.f91912g | 3072, 0);
            o4.m mVarC = j0Var.c(e3.r(companion3, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), companion.k());
            String strC = s5.f.c(nl.kruidvat.voordeelkaart.R.string.order_confirmation_user_greetings, new Object[]{name}, interfaceC3901qJ, 6);
            long jG = l6.x.g(24);
            long jG2 = l6.x.g(30);
            b6.m mVarA2 = ce0.c.a();
            FontWeight.Companion companion4 = FontWeight.INSTANCE;
            C3423nc.o(strC, mVarC, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.t0(), jG, companion4.k(), null, null, mVarA2, null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131068);
            o4.m mVarC2 = j0Var.c(e3.r(companion3, 0.0f, l6.i.j(8), l6.i.j(f12), 0.0f, 9, null), companion.k());
            interfaceC3901q2 = interfaceC3901qJ;
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.order_confirmation_user_order_subtitle, interfaceC3901qJ, 6), mVarC2, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.t0(), l6.x.g(21), companion4.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q2, 0, 0, 131068);
            interfaceC3901q2.y();
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: kb0.r0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return s0.e(mVar3, name, onClose, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(o4.m mVar, String str, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        c(mVar, str, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
