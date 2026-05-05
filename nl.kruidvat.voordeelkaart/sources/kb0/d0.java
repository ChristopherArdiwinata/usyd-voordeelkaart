package kb0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import i6.j;
import kotlin.C3007e2;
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
import t2.e3;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: OrderConfirmationNewsletterModalComposable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lo4/m;", "modifier", "Lkb0/l;", "newsletterType", "Lkotlin/Function0;", "Ll30/j0;", "onDismiss", "b", "(Lo4/m;Lkb0/l;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d0 {
    public static final void b(o4.m mVar, final l newsletterType, final z30.a<l30.j0> onDismiss, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        kotlin.jvm.internal.s.i(newsletterType, "newsletterType");
        kotlin.jvm.internal.s.i(onDismiss, "onDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1125641695);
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
            i13 |= interfaceC3901qJ.d(newsletterType.ordinal()) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onDismiss) ? 256 : 128;
        }
        int i15 = i13;
        if (interfaceC3901qJ.q((i15 & 147) != 146, i15 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1125641695, i15, -1, "nl.kruidvat.customer.app.ui.cart.order.OrderConfirmationNewsletterModalComposable (OrderConfirmationNewsletterModalComposable.kt:34)");
            }
            float f11 = 16;
            o4.m mVarR = e3.r(mVar4, l6.i.j(f11), 0.0f, l6.i.j(f11), 0.0f, 10, null);
            o4.m mVar5 = mVar4;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.g(), interfaceC3901qJ, 48);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarR);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            m.Companion companion2 = o4.m.INSTANCE;
            o4.m mVarR2 = x3.r(companion2, l6.i.j(180));
            l lVar = l.NEWSLETTER_SUBSCRIPTION;
            C3559x2.e(s5.d.c(newsletterType == lVar ? 2131165804 : 2131165596, interfaceC3901qJ, 0), "newsletter image", mVarR2, v4.r1.INSTANCE.h(), interfaceC3901qJ, z4.c.f91912g | 3504, 0);
            String strB = s5.f.b(newsletterType == lVar ? nl.kruidvat.voordeelkaart.R.string.order_confirmation_internal_newsletter_title : nl.kruidvat.voordeelkaart.R.string.order_confirmation_member_newsletter_title, interfaceC3901qJ, 0);
            long jG = l6.x.g(24);
            long jG2 = l6.x.g(30);
            b6.m mVarA = ce0.c.a();
            FontWeight fontWeightK = FontWeight.INSTANCE.k();
            long jU0 = ce0.a.u0();
            j.Companion companion3 = i6.j.INSTANCE;
            C3423nc.o(strB, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(jU0, jG, fontWeightK, null, null, mVarA, null, 0L, null, null, null, 0L, null, null, null, companion3.a(), 0, jG2, null, null, null, 0, 0, null, 16613336, null), interfaceC3901qJ, 0, 0, 131070);
            o4.m mVarR3 = e3.r(companion2, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null);
            C3423nc.o(s5.f.b(newsletterType == lVar ? nl.kruidvat.voordeelkaart.R.string.order_confirmation_internal_newsletter_subtitle : nl.kruidvat.voordeelkaart.R.string.order_confirmation_member_newsletter_subtitle, interfaceC3901qJ, 0), mVarR3, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, companion3.a(), 0, l6.x.g(20), null, null, null, 0, 0, null, 16613336, null), interfaceC3901qJ, 48, 0, 131068);
            C3007e2.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.order_confirmation_ok_button, interfaceC3901qJ, 6), new TextStyle(ce0.a.s(), l6.x.g(21), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), e3.p(x3.h(companion2, 0.0f, 1, null), 0.0f, l6.i.j(f11), 1, null), ce0.a.Y(), 0L, ce0.a.i(), 0.0f, null, false, null, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, onDismiss, interfaceC3901qJ, 200064, 0, (i15 << 3) & 7168, 8388560);
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: kb0.c0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return d0.c(mVar3, newsletterType, onDismiss, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c(o4.m mVar, l lVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        b(mVar, lVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
