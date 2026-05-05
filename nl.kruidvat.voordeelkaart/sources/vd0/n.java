package vd0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyInformation;
import com.ovolab.asw.consumer2.network.model.user.User;
import i6.j;
import kotlin.C3007e2;
import kotlin.C3013e8;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.eg;
import kotlin.jvm.internal.s;
import l30.j0;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.f0;
import t2.x;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: LoyaltyQueueWallScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a3\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\r²\u0006\u000e\u0010\n\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\f\u001a\u0004\u0018\u00010\u000b8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "Lkotlin/Function0;", "Ll30/j0;", "onProceed", "i", "(Lo4/m;Lcom/ovolab/asw/consumer2/network/model/user/User;Lz30/a;Lz3/q;II)V", "", "showCopyConfirmationToast", "", "showLoyaltyCardSheet", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void i(o4.m r34, com.ovolab.asw.consumer2.network.model.user.User r35, final z30.a<l30.j0> r36, kotlin.InterfaceC3901q r37, final int r38, final int r39) {
        /*
            Method dump skipped, instruction units count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vd0.n.i(o4.m, com.ovolab.asw.consumer2.network.model.user.User, z30.a, z3.q, int, int):void");
    }

    private static final boolean j(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void k(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final String l(InterfaceC3848i2<String> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void m(InterfaceC3848i2<String> interfaceC3848i2, String str) {
        interfaceC3848i2.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(final InterfaceC3848i2 interfaceC3848i2, x KVScaffold, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        s.i(KVScaffold, "$this$KVScaffold");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(KVScaffold) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(693047006, i12, -1, "nl.kruidvat.customer.app.ui.queue.LoyaltyQueueWallScreen.<anonymous> (LoyaltyQueueWallScreen.kt:47)");
            }
            boolean zJ = j(interfaceC3848i2);
            o4.m mVarH = x3.h(KVScaffold.j(o4.m.INSTANCE, o4.e.INSTANCE.m()), 0.0f, 1, null);
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: vd0.f
                    @Override // z30.a
                    public final Object invoke() {
                        return n.o(interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            eg.o(mVarH, zJ, 0L, nl.kruidvat.voordeelkaart.R.string.clipboard_card_number_copied, null, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, (z30.a) objE, interfaceC3901q, 3072, 48, 2036);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(InterfaceC3848i2 interfaceC3848i2) {
        k(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(o4.m mVar, User user, z30.a aVar, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, x KVScaffold, z30.l innerPadding, InterfaceC3901q interfaceC3901q, int i11) {
        LoyaltyInformation loyaltyInformation;
        LoyaltyInformation loyaltyInformation2;
        String pointsBalance;
        s.i(KVScaffold, "$this$KVScaffold");
        s.i(innerPadding, "innerPadding");
        if (interfaceC3901q.q((i11 & 129) != 128, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(727669036, i11, -1, "nl.kruidvat.customer.app.ui.queue.LoyaltyQueueWallScreen.<anonymous> (LoyaltyQueueWallScreen.kt:61)");
            }
            o4.m mVarF = x3.f(mVar, 0.0f, 1, null);
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(t2.j.f70622a.k(), companion.g(), interfaceC3901q, 48);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarF);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            String firstName = user != null ? user.getFirstName() : null;
            long j11 = (user == null || (loyaltyInformation2 = user.getLoyaltyInformation()) == null || (pointsBalance = loyaltyInformation2.getPointsBalance()) == null) ? 0L : Long.parseLong(pointsBalance);
            String cardNumber = (user == null || (loyaltyInformation = user.getLoyaltyInformation()) == null) ? null : loyaltyInformation.getCardNumber();
            if (cardNumber == null) {
                cardNumber = "";
            }
            float f11 = 16;
            float fJ = l6.i.j(f11);
            boolean z11 = !(user != null ? s.e(user.getLoyalty(), Boolean.TRUE) : false);
            m.Companion companion3 = o4.m.INSTANCE;
            o4.m mVarR = e3.r(companion3, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null);
            Long lValueOf = Long.valueOf(j11);
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion4 = InterfaceC3901q.INSTANCE;
            if (objE == companion4.a()) {
                objE = new z30.l() { // from class: vd0.g
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return n.q(interfaceC3848i2, (String) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            z30.l lVar = (z30.l) objE;
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion4.a()) {
                objE2 = new z30.a() { // from class: vd0.h
                    @Override // z30.a
                    public final Object invoke() {
                        return n.r(interfaceC3848i22);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            C3013e8.E(lValueOf, cardNumber, mVarR, firstName, false, true, false, z11, false, 0.0f, fJ, true, null, lVar, (z30.a) objE2, null, interfaceC3901q, 196608, 28086, 33616);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.offline_loyalty_card_label, interfaceC3901q, 6);
            long jG = l6.x.g(16);
            long jG2 = l6.x.g(20);
            b6.m mVarB = ce0.c.b();
            FontWeight fontWeight = new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE);
            long jU0 = ce0.a.u0();
            j.Companion companion5 = i6.j.INSTANCE;
            C3423nc.o(strB, j0Var.c(e3.r(companion3, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null), companion.g()), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(jU0, jG, fontWeight, null, null, mVarB, null, 0L, null, null, null, 0L, null, null, null, companion5.a(), 0, jG2, null, null, null, 0, 0, null, 16613336, null), interfaceC3901q, 0, 0, 131068);
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_queue_waiting, interfaceC3901q, 6), "Queue waiting icon", e3.r(companion3, 0.0f, l6.i.j(32), 0.0f, 0.0f, 13, null), ce0.a.B(), interfaceC3901q, z4.c.f91912g | 3504, 0);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.loyalty_queue_title, interfaceC3901q, 6), e3.r(companion3, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(21), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, companion5.a(), 0, l6.x.g(26), null, null, null, 0, 0, null, 16613336, null), interfaceC3901q, 48, 0, 131068);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.loyalty_queue_subtitle, interfaceC3901q, 6), e3.r(companion3, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, companion5.a(), 0, l6.x.g(20), null, null, null, 0, 0, null, 16613336, null), interfaceC3901q, 48, 0, 131068);
            C3007e2.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.loyalty_queue_cta, interfaceC3901q, 6), new TextStyle(ce0.a.s(), l6.x.g(21), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), e3.p(x3.h(companion3, 0.0f, 1, null), 0.0f, l6.i.j(f11), 1, null), ce0.a.Y(), 0L, ce0.a.i(), 0.0f, null, false, null, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, aVar, interfaceC3901q, 200064, 0, 0, 8388560);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(InterfaceC3848i2 interfaceC3848i2, String it) {
        s.i(it, "it");
        m(interfaceC3848i2, it);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(InterfaceC3848i2 interfaceC3848i2) {
        k(interfaceC3848i2, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(InterfaceC3848i2 interfaceC3848i2) {
        m(interfaceC3848i2, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(InterfaceC3848i2 interfaceC3848i2) {
        k(interfaceC3848i2, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(o4.m mVar, User user, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        i(mVar, user, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
