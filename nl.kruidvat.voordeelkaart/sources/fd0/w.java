package fd0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.order.GiftCard;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import i6.v;
import kotlin.C1435p;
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
import kotlin.oa;
import n5.g;
import o4.e;
import o4.m;
import t2.a4;
import t2.e3;
import t2.j;
import t2.q3;
import t2.t3;
import t2.u3;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: GiftCardDetailsComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a=\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a!\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lo4/m;", "modifier", "Lcom/ovolab/asw/consumer2/network/model/order/GiftCard;", "giftCardDetails", "Lkotlin/Function0;", "Ll30/j0;", "onAddToCart", "onAbort", "i", "(Lo4/m;Lcom/ovolab/asw/consumer2/network/model/order/GiftCard;Lz30/a;Lz30/a;Lz3/q;II)V", "e", "(Lo4/m;Lcom/ovolab/asw/consumer2/network/model/order/GiftCard;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w {
    public static final void e(o4.m mVar, final GiftCard giftCardDetails, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        kotlin.jvm.internal.s.i(giftCardDetails, "giftCardDetails");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1741554246);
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
            i13 |= interfaceC3901qJ.G(giftCardDetails) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            final o4.m mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1741554246, i13, -1, "nl.kruidvat.customer.app.ui.payment.GiftCardDetail (GiftCardDetailsComposable.kt:126)");
            }
            Price balance = giftCardDetails.getBalance();
            if (balance == null) {
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
                if (interfaceC3878m4M != null) {
                    interfaceC3878m4M.a(new z30.p() { // from class: fd0.t
                        @Override // z30.p
                        public final Object invoke(Object obj, Object obj2) {
                            return w.f(mVar3, giftCardDetails, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            String cardNumber = giftCardDetails.getCardNumber();
            if (cardNumber == null) {
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                InterfaceC3878m4 interfaceC3878m4M2 = interfaceC3901qJ.m();
                if (interfaceC3878m4M2 != null) {
                    interfaceC3878m4M2.a(new z30.p() { // from class: fd0.u
                        @Override // z30.p
                        public final Object invoke(Object obj, Object obj2) {
                            return w.g(mVar3, giftCardDetails, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            o4.m mVarH = x3.h(n2.j.c(mVar3, ce0.a.Q(), b3.g.c(l6.i.j(8))), 0.0f, 1, null);
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarH);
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
            o4.m mVarN = e3.n(companion3, l6.i.j(16));
            e.c cVarI = companion.i();
            t2.j jVar = t2.j.f70622a;
            InterfaceC2455v0 interfaceC2455v0B = q3.b(jVar.j(), cVarI, interfaceC3901qJ, 48);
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
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion2.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion2.c());
            C3970z5.g(interfaceC3901qC2, companion2.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
            u3 u3Var = u3.f70811a;
            o4.m mVarE3 = t3.e(u3Var, companion3, 1.0f, false, 2, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(jVar.h(), companion.k(), interfaceC3901qJ, 6);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
            o4.m mVarE4 = o4.k.e(interfaceC3901qJ, mVarE3);
            z30.a<n5.g> aVarB3 = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB3);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion2.f());
            C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion2.c());
            C3970z5.g(interfaceC3901qC3, companion2.a());
            C3970z5.i(interfaceC3901qC3, mVarE4, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            o4.m mVarH2 = x3.h(companion3, 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0A2 = t2.f0.a(jVar.k(), companion.k(), interfaceC3901qJ, 0);
            int iHashCode4 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T4 = interfaceC3901qJ.t();
            o4.m mVarE5 = o4.k.e(interfaceC3901qJ, mVarH2);
            z30.a<n5.g> aVarB4 = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB4);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC4 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC4, interfaceC2455v0A2, companion2.d());
            C3970z5.i(interfaceC3901qC4, interfaceC3888o0T4, companion2.f());
            C3970z5.d(interfaceC3901qC4, Integer.valueOf(iHashCode4), companion2.c());
            C3970z5.g(interfaceC3901qC4, companion2.a());
            C3970z5.i(interfaceC3901qC4, mVarE5, companion2.e());
            o4.m mVarH3 = x3.h(companion3, 0.0f, 1, null);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.gift_card_detail_banner_title, interfaceC3901qJ, 6);
            v.Companion companion4 = i6.v.INSTANCE;
            interfaceC3901q2 = interfaceC3901qJ;
            o4.m mVar4 = mVar3;
            C3423nc.o(strB, mVarH3, 0L, null, 0L, null, null, null, 0L, null, null, 0L, companion4.b(), false, 1, 0, null, new TextStyle(ce0.a.t0(), l6.x.g(16), FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q2, 48, 24960, 110588);
            oa.A(x3.h(companion3, 0.0f, 1, null), C1435p.f(balance), null, null, null, l6.x.g(58), null, ce0.a.t0(), false, false, false, false, null, false, null, interfaceC3901q2, 12779526, 0, 32604);
            interfaceC3901q2.y();
            C3423nc.o(cardNumber, e3.r(companion3, 0.0f, l6.i.j(55), 0.0f, 0.0f, 13, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, companion4.b(), false, 1, 0, null, new TextStyle(ce0.a.t0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q2, 48, 24960, 110588);
            interfaceC3901q2.y();
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_brand_logo, interfaceC3901q2, 6), "logo", u3Var.c(x3.r(companion3, l6.i.j(100)), companion.a()), v4.r1.INSTANCE.h(), interfaceC3901q2, z4.c.f91912g | 3120, 0);
            interfaceC3901q2.y();
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar4;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M3 = interfaceC3901q2.m();
        if (interfaceC3878m4M3 != null) {
            interfaceC3878m4M3.a(new z30.p() { // from class: fd0.v
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return w.h(mVar2, giftCardDetails, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(o4.m mVar, GiftCard giftCard, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        e(mVar, giftCard, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(o4.m mVar, GiftCard giftCard, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        e(mVar, giftCard, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h(o4.m mVar, GiftCard giftCard, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        e(mVar, giftCard, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void i(o4.m mVar, final GiftCard giftCardDetails, final z30.a<l30.j0> onAddToCart, final z30.a<l30.j0> onAbort, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        kotlin.jvm.internal.s.i(giftCardDetails, "giftCardDetails");
        kotlin.jvm.internal.s.i(onAddToCart, "onAddToCart");
        kotlin.jvm.internal.s.i(onAbort, "onAbort");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1710759444);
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
            i13 |= interfaceC3901qJ.G(giftCardDetails) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onAddToCart) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onAbort) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i13 & 1171) != 1170, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1710759444, i13, -1, "nl.kruidvat.customer.app.ui.payment.GiftCardDetailsComposable (GiftCardDetailsComposable.kt:51)");
            }
            o4.m mVarI = n2.v2.i(mVar4, n2.v2.d(0, interfaceC3901qJ, 0, 1), false, null, false, 14, null);
            o4.m mVar5 = mVar4;
            j.m mVarK = t2.j.f70622a.k();
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(mVarK, companion.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarI);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            int i15 = i13;
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.giftcard_detail_title, interfaceC3901qJ, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(24), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(30), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131070);
            m.Companion companion3 = o4.m.INSTANCE;
            o4.m mVarR = e3.r(companion3, 0.0f, l6.i.j(8), 0.0f, 0.0f, 13, null);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.giftcard_detail_subtitle, interfaceC3901qJ, 6);
            long jG = l6.x.g(16);
            long jG2 = l6.x.g(20);
            b6.m mVarA = ce0.c.a();
            FontWeight.Companion companion4 = FontWeight.INSTANCE;
            C3423nc.o(strB, mVarR, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG, companion4.h(), null, null, mVarA, null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 48, 0, 131068);
            e(e3.r(companion3, 0.0f, l6.i.j(32), 0.0f, 0.0f, 13, null), giftCardDetails, interfaceC3901qJ, (i15 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 6, 0);
            float f11 = 16;
            o4.m mVarR2 = e3.r(companion3, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.gift_card_detail_banner_subtitle, interfaceC3901qJ, 6), mVarR2, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(13), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(16), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 48, 0, 131068);
            o4.m mVarH = x3.h(e3.r(companion3, 0.0f, l6.i.j(24), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
            C3007e2.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.enrollment_card_manually_action, interfaceC3901qJ, 6), new TextStyle(ce0.a.r(), l6.x.g(21), companion4.b(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), mVarH, ce0.a.U(), 0L, 0L, 0.0f, null, true, null, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, onAddToCart, interfaceC3901qJ, 100666752, 0, (i15 << 3) & 7168, 8388336);
            o4.m mVarC = j0Var.c(e3.r(companion3, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), companion.g());
            String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.checkout_abort, interfaceC3901qJ, 6);
            long jG3 = v4.r1.INSTANCE.g();
            long jG4 = l6.x.g(21);
            long jG5 = l6.x.g(24);
            C3007e2.h(strB2, new TextStyle(ce0.a.u0(), jG4, companion4.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, jG5, null, null, null, 0, 0, null, 16613336, null), mVarC, jG3, 0L, 0L, 0.0f, null, false, null, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, onAbort, interfaceC3901qJ, 3072, 0, i15 & 7168, 8388592);
            interfaceC3901qJ = interfaceC3901qJ;
            a4.a(x3.i(companion3, l6.i.j(f11)), interfaceC3901qJ, 6);
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: fd0.s
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return w.j(mVar3, giftCardDetails, onAddToCart, onAbort, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(o4.m mVar, GiftCard giftCard, z30.a aVar, z30.a aVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        i(mVar, giftCard, aVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
