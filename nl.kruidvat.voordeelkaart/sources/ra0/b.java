package ra0;

import com.adyen.threeds2.R;
import da0.j;
import kotlin.C1434o;
import kotlin.C1851m0;
import kotlin.C1876s1;
import kotlin.C1886v1;
import kotlin.Metadata;
import nl.kruidvat.customer.app.core.KVApp;
import nl.kruidvat.customer.app.ui.credentials.registration.RegistrationFragment;
import nl.kruidvat.customer.app.ui.enrollment.BecomeMemberFragment;
import nl.kruidvat.customer.app.ui.gandalf.GandalfPageFragment;
import ra0.a;

/* JADX INFO: compiled from: AccountActionInteractor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a»\u0001\u0010\u0013\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u0010¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lra0/a;", "Lra0/e1;", "uiState", "Le9/m0;", "navController", "Le9/s1;", "composeNavController", "Lkotlin/Function0;", "Ll30/j0;", "onShowLogoutDialog", "onOpenLocationSettings", "onOpenOneTrust", "onOpenLanguageSettings", "onOpenNotificationsSettings", "onOpenStores", "onOpenCustomerService", "Lkotlin/Function1;", "", "onOpenExternalBrowser", "a", "(Lra0/a;Lra0/e1;Le9/m0;Le9/s1;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/l;)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    public static final void a(a aVar, AccountUiState uiState, C1851m0 navController, C1876s1 composeNavController, z30.a<l30.j0> aVar2, z30.a<l30.j0> aVar3, z30.a<l30.j0> aVar4, z30.a<l30.j0> aVar5, z30.a<l30.j0> aVar6, z30.a<l30.j0> aVar7, z30.a<l30.j0> aVar8, z30.l<? super String, l30.j0> onOpenExternalBrowser) {
        String strD;
        kotlin.jvm.internal.s.i(aVar, "<this>");
        kotlin.jvm.internal.s.i(uiState, "uiState");
        kotlin.jvm.internal.s.i(navController, "navController");
        kotlin.jvm.internal.s.i(composeNavController, "composeNavController");
        kotlin.jvm.internal.s.i(onOpenExternalBrowser, "onOpenExternalBrowser");
        if (kotlin.jvm.internal.s.e(aVar, a.l.f64969a)) {
            C1434o.c(navController, nl.kruidvat.voordeelkaart.R.id.registrationFragment, RegistrationFragment.Companion.b(RegistrationFragment.INSTANCE, j.a.f23713a, null, 2, null), null, false, 12, null);
            return;
        }
        if (kotlin.jvm.internal.s.e(aVar, a.o.f64972a)) {
            C1851m0.T(composeNavController, "ORDERS", null, null, 6, null);
            return;
        }
        if (kotlin.jvm.internal.s.e(aVar, a.i.f64966a)) {
            C1434o.c(navController, nl.kruidvat.voordeelkaart.R.id.wishlistFragment, null, null, false, 14, null);
            return;
        }
        if (kotlin.jvm.internal.s.e(aVar, a.n.f64971a)) {
            C1434o.c(navController, nl.kruidvat.voordeelkaart.R.id.myCardFragment, null, null, false, 14, null);
            return;
        }
        if (kotlin.jvm.internal.s.e(aVar, a.c.f64960a)) {
            C1851m0.T(composeNavController, "ADD_POINTS", null, null, 6, null);
            return;
        }
        if (kotlin.jvm.internal.s.e(aVar, a.d.f64961a)) {
            Boolean isMemberUser = uiState.getIsMemberUser();
            Boolean bool = Boolean.TRUE;
            if (kotlin.jvm.internal.s.e(isMemberUser, bool)) {
                C1434o.c(navController, nl.kruidvat.voordeelkaart.R.id.babyClubFragment, null, C1886v1.a.k(new C1886v1.a(), nl.kruidvat.voordeelkaart.R.id.accountFragment, false, false, 4, null), false, 10, null);
                return;
            } else {
                if (kotlin.jvm.internal.s.e(uiState.getIsLoggedUser(), bool)) {
                    C1434o.c(navController, nl.kruidvat.voordeelkaart.R.id.becomeMemberFragment, BecomeMemberFragment.Companion.b(BecomeMemberFragment.INSTANCE, null, j.b.f23715a, 1, null), C1886v1.a.k(new C1886v1.a(), nl.kruidvat.voordeelkaart.R.id.accountFragment, false, false, 4, null), false, 8, null);
                    return;
                }
                return;
            }
        }
        if (kotlin.jvm.internal.s.e(aVar, a.f.f64963a)) {
            if (aVar8 != null) {
                aVar8.invoke();
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.s.e(aVar, a.t.f64977a)) {
            if (aVar7 != null) {
                aVar7.invoke();
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.s.e(aVar, a.p.f64973a)) {
            C1851m0.T(composeNavController, "PERSONAL_DETAILS", null, null, 6, null);
            return;
        }
        if (kotlin.jvm.internal.s.e(aVar, a.w.f64980a)) {
            C1851m0.T(composeNavController, "USER_PREFERENCES", null, null, 6, null);
            return;
        }
        if (kotlin.jvm.internal.s.e(aVar, a.r.f64975a)) {
            C1851m0.T(composeNavController, "ACCOUNT_PRIVACY", null, null, 6, null);
            return;
        }
        if (kotlin.jvm.internal.s.e(aVar, a.b.f64959a)) {
            C1851m0.T(composeNavController, "ACCOUNT_TERMS_CONDITIONS", null, null, 6, null);
            return;
        }
        if (kotlin.jvm.internal.s.e(aVar, a.m.f64970a)) {
            if (aVar2 != null) {
                aVar2.invoke();
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.s.e(aVar, a.s.f64976a)) {
            if (aVar6 != null) {
                aVar6.invoke();
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.s.e(aVar, a.k.f64968a)) {
            if (aVar3 != null) {
                aVar3.invoke();
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.s.e(aVar, a.e.f64962a)) {
            if (aVar4 != null) {
                aVar4.invoke();
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.s.e(aVar, a.j.f64967a)) {
            if (aVar5 != null) {
                aVar5.invoke();
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.s.e(aVar, a.q.f64974a)) {
            KVApp.Companion companion = KVApp.INSTANCE;
            Object objE = companion.get().E(aa0.a.WebViewBaseURL);
            Object objE2 = companion.get().E(aa0.a.PrivacyPolicyURLPath);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(objE);
            sb2.append(objE2);
            onOpenExternalBrowser.invoke(sb2.toString());
            return;
        }
        if (kotlin.jvm.internal.s.e(aVar, a.u.f64978a)) {
            KVApp.Companion companion2 = KVApp.INSTANCE;
            Object objE3 = companion2.get().E(aa0.a.WebViewBaseURL);
            Object objE4 = companion2.get().E(aa0.a.TermsAndConditionsURLPath);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(objE3);
            sb3.append(objE4);
            onOpenExternalBrowser.invoke(sb3.toString());
            return;
        }
        if (kotlin.jvm.internal.s.e(aVar, a.g.f64964a)) {
            KVApp.Companion companion3 = KVApp.INSTANCE;
            Object objE5 = companion3.get().E(aa0.a.WebViewBaseURL);
            Object objE6 = companion3.get().E(aa0.a.LegalInfoURLPath);
            StringBuilder sb4 = new StringBuilder();
            sb4.append(objE5);
            sb4.append(objE6);
            onOpenExternalBrowser.invoke(sb4.toString());
            return;
        }
        if (kotlin.jvm.internal.s.e(aVar, a.C1020a.f64958a)) {
            String strD2 = KVApp.INSTANCE.get().D(nl.kruidvat.customer.app.core.b.c(), aa0.a.AccessibilityURL);
            if (strD2 != null) {
                onOpenExternalBrowser.invoke(strD2);
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.s.e(aVar, a.h.f64965a)) {
            C1434o.c(navController, nl.kruidvat.voordeelkaart.R.id.becomeMemberFragment, BecomeMemberFragment.Companion.b(BecomeMemberFragment.INSTANCE, j.a.f23713a, null, 2, null), null, false, 12, null);
            return;
        }
        if (aVar instanceof a.v) {
            String password = ((a.v) aVar).getPassword();
            KVApp.Companion companion4 = KVApp.INSTANCE;
            if (!kotlin.jvm.internal.s.e(password, companion4.get().E(aa0.a.TestsGandalfPageSecret)) || (strD = companion4.get().D(nl.kruidvat.customer.app.core.b.c(), aa0.a.TestGandalfPageURL)) == null) {
                return;
            }
            C1434o.c(navController, nl.kruidvat.voordeelkaart.R.id.gandalfPageFragment, GandalfPageFragment.INSTANCE.a(strD), null, false, 12, null);
        }
    }

    public static /* synthetic */ void b(a aVar, AccountUiState accountUiState, C1851m0 c1851m0, C1876s1 c1876s1, z30.a aVar2, z30.a aVar3, z30.a aVar4, z30.a aVar5, z30.a aVar6, z30.a aVar7, z30.a aVar8, z30.l lVar, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            aVar2 = null;
        }
        if ((i11 & 16) != 0) {
            aVar3 = null;
        }
        if ((i11 & 32) != 0) {
            aVar4 = null;
        }
        if ((i11 & 64) != 0) {
            aVar5 = null;
        }
        if ((i11 & 128) != 0) {
            aVar6 = null;
        }
        if ((i11 & 256) != 0) {
            aVar7 = null;
        }
        if ((i11 & 512) != 0) {
            aVar8 = null;
        }
        a(aVar, accountUiState, c1851m0, c1876s1, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, lVar);
    }
}
