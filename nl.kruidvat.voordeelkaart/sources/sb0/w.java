package sb0;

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
import o4.m;
import x5.TextStyle;

/* JADX INFO: compiled from: CheckoutDeliveryBannerComposable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lo4/m;", "modifier", "", "text", "Ll30/j0;", "b", "(Lo4/m;Ljava/lang/String;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w {
    public static final void b(o4.m mVar, final String text, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        kotlin.jvm.internal.s.i(text, "text");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-539593089);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = i11 | (interfaceC3901qJ.X(mVar2) ? 4 : 2);
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.X(text) ? 32 : 16;
        }
        int i15 = i13;
        if (interfaceC3901qJ.q((i15 & 19) != 18, i15 & 1)) {
            o4.m mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-539593089, i15, -1, "nl.kruidvat.customer.app.ui.checkout.CheckoutDeliveryBannerComposable (CheckoutDeliveryBannerComposable.kt:33)");
            }
            float f11 = 8;
            o4.m mVarN = t2.e3.n(t2.x3.h(n2.j.c(mVar3, ce0.a.D0(), b3.g.c(l6.i.j(f11))), 0.0f, 1, null), l6.i.j(16));
            InterfaceC2455v0 interfaceC2455v0B = t2.q3.b(t2.j.f70622a.r(l6.i.j(f11)), o4.e.INSTANCE.i(), interfaceC3901qJ, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarN);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.u3 u3Var = t2.u3.f70811a;
            m.Companion companion2 = o4.m.INSTANCE;
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_delivery, interfaceC3901qJ, 6), "delivery icon", t2.x3.r(companion2, l6.i.j(32)), ce0.a.B(), interfaceC3901qJ, z4.c.f91912g | 3504, 0);
            interfaceC3901q2 = interfaceC3901qJ;
            o4.m mVar4 = mVar3;
            C3423nc.o(text, t2.x3.h(companion2, 0.0f, 1, null), 0L, null, 0L, null, null, null, 0L, null, i6.j.h(i6.j.INSTANCE.f()), 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q2, ((i15 >> 3) & 14) | 48, 0, 130044);
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar4;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: sb0.v
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return w.c(mVar2, text, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c(o4.m mVar, String str, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        b(mVar, str, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
