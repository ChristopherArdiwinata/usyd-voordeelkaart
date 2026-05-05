package fd0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.order.GiftCard;
import com.ovolab.asw.consumer2.network.model.order.GiftCardTransaction;
import kotlin.C1428i;
import kotlin.C1435p;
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
import t2.e3;
import t2.q3;
import t2.u3;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: AppliedGiftCardComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lo4/m;", "modifier", "Lcom/ovolab/asw/consumer2/network/model/order/GiftCardTransaction;", "giftCardTransaction", "Lkotlin/Function0;", "Ll30/j0;", "onDelete", "e", "(Lo4/m;Lcom/ovolab/asw/consumer2/network/model/order/GiftCardTransaction;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {
    public static final void e(o4.m mVar, final GiftCardTransaction giftCardTransaction, final z30.a<l30.j0> onDelete, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        InterfaceC3878m4 interfaceC3878m4M;
        z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar;
        String cardNumber;
        m.Companion companion;
        InterfaceC3901q interfaceC3901q3;
        kotlin.jvm.internal.s.i(giftCardTransaction, "giftCardTransaction");
        kotlin.jvm.internal.s.i(onDelete, "onDelete");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1572741878);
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
            i13 |= interfaceC3901qJ.G(giftCardTransaction) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onDelete) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            final o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1572741878, i13, -1, "nl.kruidvat.customer.app.ui.payment.AppliedGiftCardComposable (AppliedGiftCardComposable.kt:45)");
            }
            GiftCard giftCard = giftCardTransaction.getGiftCard();
            if (giftCard == null || (cardNumber = giftCard.getCardNumber()) == null) {
                final o4.m mVar5 = mVar4;
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                interfaceC3878m4M = interfaceC3901qJ.m();
                if (interfaceC3878m4M == null) {
                    return;
                } else {
                    pVar = new z30.p() { // from class: fd0.f
                        @Override // z30.p
                        public final Object invoke(Object obj, Object obj2) {
                            return j.f(mVar5, giftCardTransaction, onDelete, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                        }
                    };
                }
            } else {
                Price appliedAmount = giftCardTransaction.getAppliedAmount();
                if (appliedAmount == null) {
                    if (C3804c0.m()) {
                        C3804c0.p();
                    }
                    interfaceC3878m4M = interfaceC3901qJ.m();
                    if (interfaceC3878m4M == null) {
                        return;
                    } else {
                        pVar = new z30.p() { // from class: fd0.g
                            @Override // z30.p
                            public final Object invoke(Object obj, Object obj2) {
                                return j.g(mVar4, giftCardTransaction, onDelete, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                            }
                        };
                    }
                } else {
                    Price remainingAmount = giftCardTransaction.getRemainingAmount();
                    o4.m mVarH = n2.p.h(x3.h(mVar4, 0.0f, 1, null), l6.i.j(1), ce0.a.j(), b3.g.c(l6.i.j(8)));
                    e.Companion companion2 = o4.e.INSTANCE;
                    InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion2.e(), false);
                    int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
                    InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
                    o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarH);
                    g.Companion companion3 = n5.g.INSTANCE;
                    z30.a<n5.g> aVarB = companion3.b();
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
                    C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion3.d());
                    C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
                    C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
                    C3970z5.g(interfaceC3901qC, companion3.a());
                    C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
                    t2.y yVar = t2.y.f70889a;
                    m.Companion companion4 = o4.m.INSTANCE;
                    o4.m mVarH2 = x3.h(e3.n(companion4, l6.i.j(16)), 0.0f, 1, null);
                    e.c cVarI = companion2.i();
                    t2.j jVar = t2.j.f70622a;
                    InterfaceC2455v0 interfaceC2455v0B = q3.b(jVar.h(), cVarI, interfaceC3901qJ, 54);
                    int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
                    InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
                    o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarH2);
                    z30.a<n5.g> aVarB2 = companion3.b();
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
                    C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion3.d());
                    C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
                    C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
                    C3970z5.g(interfaceC3901qC2, companion3.a());
                    C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
                    o4.m mVarA = u3.f70811a.a(companion4, 1.0f, false);
                    InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(jVar.k(), companion2.k(), interfaceC3901qJ, 0);
                    int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
                    InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
                    o4.m mVarE3 = o4.k.e(interfaceC3901qJ, mVarA);
                    z30.a<n5.g> aVarB3 = companion3.b();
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
                    C3970z5.i(interfaceC3901qC3, interfaceC2455v0A, companion3.d());
                    C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion3.f());
                    C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion3.c());
                    C3970z5.g(interfaceC3901qC3, companion3.a());
                    C3970z5.i(interfaceC3901qC3, mVarE3, companion3.e());
                    t2.j0 j0Var = t2.j0.f70646a;
                    int i15 = i13;
                    o4.m mVar6 = mVar4;
                    C3423nc.o(cardNumber, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131070);
                    if (remainingAmount == null) {
                        interfaceC3901qJ.Y(-95037431);
                        interfaceC3901qJ.R();
                        interfaceC3901q3 = interfaceC3901qJ;
                        companion = companion4;
                    } else {
                        interfaceC3901qJ.Y(-95037430);
                        companion = companion4;
                        interfaceC3901q3 = interfaceC3901qJ;
                        C3423nc.o(s5.f.c(nl.kruidvat.voordeelkaart.R.string.giftcards_list_subtitle, new Object[]{C1428i.a().getSymbol() + " " + C1435p.f(remainingAmount)}, interfaceC3901qJ, 6), e3.r(companion4, 0.0f, l6.i.j(4), 0.0f, 0.0f, 13, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.v0(), l6.x.g(13), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(16), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q3, 48, 0, 131068);
                        l30.j0 j0Var2 = l30.j0.f45804a;
                        interfaceC3901q3.R();
                    }
                    interfaceC3901q3.y();
                    InterfaceC3901q interfaceC3901q4 = interfaceC3901q3;
                    oa.A(null, C1435p.f(appliedAmount), null, null, null, 0L, null, 0L, false, false, false, false, null, false, null, interfaceC3901q4, 0, 0, 32765);
                    o4.m mVarA2 = s4.f.a(companion, b3.g.f());
                    boolean z11 = (i15 & 896) == 256;
                    Object objE = interfaceC3901q4.E();
                    if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                        objE = new z30.a() { // from class: fd0.h
                            @Override // z30.a
                            public final Object invoke() {
                                return j.h(onDelete);
                            }
                        };
                        interfaceC3901q4.w(objE);
                    }
                    C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_delete, interfaceC3901q4, 6), "delete icon", ee0.l0.l(mVarA2, (z30.a) objE), ce0.a.B(), interfaceC3901q4, z4.c.f91912g | 3120, 0);
                    interfaceC3901q2 = interfaceC3901q4;
                    interfaceC3901q2.y();
                    interfaceC3901q2.y();
                    if (C3804c0.m()) {
                        C3804c0.p();
                    }
                    mVar3 = mVar6;
                }
            }
            interfaceC3878m4M.a(pVar);
        }
        interfaceC3901q2 = interfaceC3901qJ;
        interfaceC3901q2.N();
        mVar3 = mVar2;
        interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            pVar = new z30.p() { // from class: fd0.i
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return j.i(mVar3, giftCardTransaction, onDelete, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            };
            interfaceC3878m4M.a(pVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(o4.m mVar, GiftCardTransaction giftCardTransaction, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        e(mVar, giftCardTransaction, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(o4.m mVar, GiftCardTransaction giftCardTransaction, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        e(mVar, giftCardTransaction, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(o4.m mVar, GiftCardTransaction giftCardTransaction, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        e(mVar, giftCardTransaction, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
