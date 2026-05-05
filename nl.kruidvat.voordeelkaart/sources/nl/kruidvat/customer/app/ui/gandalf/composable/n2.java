package nl.kruidvat.customer.app.ui.gandalf.composable;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyInformation;
import com.ovolab.asw.consumer2.network.model.user.User;
import kotlin.C3013e8;
import kotlin.C3073k8;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC2223m;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: LoyaltyCardComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a{\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lo4/m;", "modifier", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "", "show", "Lkotlin/Function0;", "Ll30/j0;", "onOpenClub", "Lkotlin/Function1;", "", "onOpenCard", "onRemove", "trackingLocation", "onCardNumberCopied", "f", "(Lo4/m;Lcom/ovolab/asw/consumer2/network/model/user/User;ZLz30/a;Lz30/l;Lz30/a;Ljava/lang/String;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n2 {
    /* JADX WARN: Removed duplicated region for block: B:115:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(o4.m r20, final com.ovolab.asw.consumer2.network.model.user.User r21, final boolean r22, z30.a<l30.j0> r23, z30.l<? super java.lang.String, l30.j0> r24, z30.a<l30.j0> r25, java.lang.String r26, final z30.a<l30.j0> r27, kotlin.InterfaceC3901q r28, final int r29, final int r30) {
        /*
            Method dump skipped, instruction units count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.gandalf.composable.n2.f(o4.m, com.ovolab.asw.consumer2.network.model.user.User, boolean, z30.a, z30.l, z30.a, java.lang.String, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h(String it) {
        kotlin.jvm.internal.s.i(it, "it");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(User user, o4.m mVar, z30.a aVar, z30.l lVar, z30.a aVar2, String str, z30.a aVar3, InterfaceC2223m AnimatedVisibility, InterfaceC3901q interfaceC3901q, int i11) {
        String pointsBalance;
        kotlin.jvm.internal.s.i(AnimatedVisibility, "$this$AnimatedVisibility");
        if (C3804c0.m()) {
            C3804c0.q(1194030343, i11, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.LoyaltyCardComposable.<anonymous> (LoyaltyCardComposable.kt:31)");
        }
        Boolean loyalty = user != null ? user.getLoyalty() : null;
        if (kotlin.jvm.internal.s.e(loyalty, Boolean.TRUE)) {
            interfaceC3901q.Y(438872500);
            LoyaltyInformation loyaltyInformation = user.getLoyaltyInformation();
            long j11 = (loyaltyInformation == null || (pointsBalance = loyaltyInformation.getPointsBalance()) == null) ? 0L : Long.parseLong(pointsBalance);
            LoyaltyInformation loyaltyInformation2 = user.getLoyaltyInformation();
            String cardNumber = loyaltyInformation2 != null ? loyaltyInformation2.getCardNumber() : null;
            if (cardNumber == null) {
                cardNumber = "";
            }
            C3013e8.E(Long.valueOf(j11), cardNumber, t2.e3.n(mVar, l6.i.j(16)), user.getFirstName(), false, false, false, false, false, l6.i.j(92), 0.0f, false, aVar, lVar, aVar2, str, interfaceC3901q, 817889280, 0, 3440);
            interfaceC3901q.R();
        } else if (kotlin.jvm.internal.s.e(loyalty, Boolean.FALSE)) {
            interfaceC3901q.Y(439439087);
            C3013e8.E(null, null, t2.e3.n(mVar, l6.i.j(16)), user.getFirstName(), false, false, false, true, false, l6.i.j(92), 0.0f, false, aVar, lVar, aVar2, str, interfaceC3901q, 817889334, 0, 3440);
            interfaceC3901q.R();
        } else {
            interfaceC3901q.Y(439926810);
            C3073k8.f(t2.e3.p(mVar, 0.0f, l6.i.j(16), 1, null), aVar, aVar3, interfaceC3901q, 0, 0);
            interfaceC3901q.R();
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(o4.m mVar, User user, boolean z11, z30.a aVar, z30.l lVar, z30.a aVar2, String str, z30.a aVar3, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(mVar, user, z11, aVar, lVar, aVar2, str, aVar3, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
