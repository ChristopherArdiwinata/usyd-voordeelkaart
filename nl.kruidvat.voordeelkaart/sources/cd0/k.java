package cd0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyInformation;
import com.ovolab.asw.consumer2.network.model.user.User;
import kotlin.C3013e8;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.eg;
import kotlin.jvm.internal.s;
import kotlin.l9;
import l30.j0;
import n5.g;
import o4.m;
import t2.e3;
import t2.f0;
import t2.x;
import t2.x3;
import z30.l;

/* JADX INFO: compiled from: OfflineModeScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a;\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001aG\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000f²\u0006\u000e\u0010\r\u001a\u00020\f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u000e\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lkotlin/Function0;", "Ll30/j0;", "onRetry", "onContinueOffline", "u", "(Lo4/m;Lz30/a;Lz30/a;Lz3/q;II)V", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "k", "(Lo4/m;Lcom/ovolab/asw/consumer2/network/model/user/User;Lz30/a;Lz30/a;Lz3/q;II)V", "", "showCopyConfirmationToast", "showExpandedCard", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void k(o4.m r33, com.ovolab.asw.consumer2.network.model.user.User r34, z30.a<l30.j0> r35, z30.a<l30.j0> r36, kotlin.InterfaceC3901q r37, final int r38, final int r39) {
        /*
            Method dump skipped, instruction units count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cd0.k.k(o4.m, com.ovolab.asw.consumer2.network.model.user.User, z30.a, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l() {
        return j0.f45804a;
    }

    private static final boolean m(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void n(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(final InterfaceC3848i2 interfaceC3848i2, x KVScaffold, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        s.i(KVScaffold, "$this$KVScaffold");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(KVScaffold) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(588411298, i12, -1, "nl.kruidvat.customer.app.ui.offline.OfflineModeScreen.<anonymous> (OfflineModeScreen.kt:132)");
            }
            boolean zM = m(interfaceC3848i2);
            m mVarH = x3.h(KVScaffold.j(m.INSTANCE, o4.e.INSTANCE.m()), 0.0f, 1, null);
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: cd0.j
                    @Override // z30.a
                    public final Object invoke() {
                        return k.p(interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            eg.o(mVarH, zM, 0L, nl.kruidvat.voordeelkaart.R.string.clipboard_card_number_copied, null, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, (z30.a) objE, interfaceC3901q, 3072, 48, 2036);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(InterfaceC3848i2 interfaceC3848i2) {
        n(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(User user, m mVar, z30.a aVar, z30.a aVar2, final InterfaceC3848i2 interfaceC3848i2, x KVScaffold, l it, InterfaceC3901q interfaceC3901q, int i11) {
        String pointsBalance;
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        s.i(KVScaffold, "$this$KVScaffold");
        s.i(it, "it");
        if (interfaceC3901q2.q((i11 & 129) != 128, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-499556240, i11, -1, "nl.kruidvat.customer.app.ui.offline.OfflineModeScreen.<anonymous> (OfflineModeScreen.kt:142)");
            }
            if (user == null) {
                interfaceC3901q2.Y(-218214327);
                u(mVar, aVar, aVar2, interfaceC3901q2, 0, 0);
                interfaceC3901q2.R();
            } else {
                interfaceC3901q2.Y(-217960747);
                boolean zE = s.e(user.getLoyalty(), Boolean.TRUE);
                Object objE = interfaceC3901q2.E();
                InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
                if (objE == companion.a()) {
                    objE = C3886n5.e(Boolean.FALSE, null, 2, null);
                    interfaceC3901q2.w(objE);
                }
                InterfaceC2455v0 interfaceC2455v0A = f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q2, 0);
                int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
                m mVarE = o4.k.e(interfaceC3901q2, mVar);
                g.Companion companion2 = n5.g.INSTANCE;
                z30.a<n5.g> aVarB = companion2.b();
                if (interfaceC3901q2.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q2.J();
                if (interfaceC3901q2.getInserting()) {
                    interfaceC3901q2.M(aVarB);
                } else {
                    interfaceC3901q2.u();
                }
                InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q2);
                C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
                C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
                C3970z5.g(interfaceC3901qC, companion2.a());
                C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
                t2.j0 j0Var = t2.j0.f70646a;
                m.Companion companion3 = m.INSTANCE;
                l9.e(x3.h(companion3, 0.0f, 1, null), aVar, interfaceC3901q2, 6, 0);
                if (zE) {
                    interfaceC3901q2.Y(-1722262293);
                    LoyaltyInformation loyaltyInformation = user.getLoyaltyInformation();
                    long j11 = (loyaltyInformation == null || (pointsBalance = loyaltyInformation.getPointsBalance()) == null) ? 0L : Long.parseLong(pointsBalance);
                    LoyaltyInformation loyaltyInformation2 = user.getLoyaltyInformation();
                    String cardNumber = loyaltyInformation2 != null ? loyaltyInformation2.getCardNumber() : null;
                    if (cardNumber == null) {
                        cardNumber = "";
                    }
                    float f11 = 16;
                    float fJ = l6.i.j(f11);
                    m mVarR = e3.r(companion3, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null);
                    Long lValueOf = Long.valueOf(j11);
                    Object objE2 = interfaceC3901q2.E();
                    if (objE2 == companion.a()) {
                        objE2 = new l() { // from class: cd0.e
                            @Override // z30.l
                            public final Object invoke(Object obj) {
                                return k.r((String) obj);
                            }
                        };
                        interfaceC3901q2.w(objE2);
                    }
                    l lVar = (l) objE2;
                    Object objE3 = interfaceC3901q2.E();
                    if (objE3 == companion.a()) {
                        objE3 = new z30.a() { // from class: cd0.f
                            @Override // z30.a
                            public final Object invoke() {
                                return k.s(interfaceC3848i2);
                            }
                        };
                        interfaceC3901q2.w(objE3);
                    }
                    C3013e8.E(lValueOf, cardNumber, mVarR, null, false, true, false, false, true, 0.0f, fJ, true, null, lVar, (z30.a) objE3, null, interfaceC3901q, 115018752, 28086, 33296);
                    interfaceC3901q2 = interfaceC3901q;
                } else {
                    interfaceC3901q2.Y(-1728031269);
                }
                interfaceC3901q2.R();
                interfaceC3901q2.y();
                interfaceC3901q2.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(String it) {
        s.i(it, "it");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(InterfaceC3848i2 interfaceC3848i2) {
        n(interfaceC3848i2, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(m mVar, User user, z30.a aVar, z30.a aVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        k(mVar, user, aVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void u(o4.m r98, z30.a<l30.j0> r99, z30.a<l30.j0> r100, kotlin.InterfaceC3901q r101, final int r102, final int r103) {
        /*
            Method dump skipped, instruction units count: 1015
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cd0.k.u(o4.m, z30.a, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(m mVar, z30.a aVar, z30.a aVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        u(mVar, aVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
