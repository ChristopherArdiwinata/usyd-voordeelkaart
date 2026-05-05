package d90;

import com.adyen.threeds2.R;
import d90.b;
import java.util.Map;
import jd0.g;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.r0;
import kotlin.jvm.internal.s;
import l30.z;

/* JADX INFO: compiled from: ScreenMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a3\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\t*\u00020\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000f\u001a\u00020\u0001*\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Ld90/b;", "", "b", "(Ld90/b;)Ljava/lang/String;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "language", "", "a", "(Ld90/a;Ld90/c;Ljava/lang/String;)Ljava/util/Map;", "c", "(Ld90/b;)Ljava/util/Map;", "Ljd0/g;", "d", "(Ljd0/g;)Ljava/lang/String;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: compiled from: ScreenMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23663a;

        static {
            int[] iArr = new int[g.values().length];
            try {
                iArr[g.SINGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g.DOUBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f23663a = iArr;
        }
    }

    private static final Map<String, String> a(d90.a aVar, c cVar, String str) {
        return r0.l(z.a("content_group", aVar.getCode()), z.a("page_section", cVar.getCode()), z.a("page_language", str));
    }

    public static final String b(b bVar) {
        s.i(bVar, "<this>");
        if (bVar instanceof b.WelcomePage) {
            return "Welcome Page";
        }
        if (bVar instanceof b.NotMemberLoginPage) {
            return "Non Member Club Push page - Login Version";
        }
        if (bVar instanceof b.OptInPage) {
            return "Opt-in permissions overlay";
        }
        if (bVar instanceof b.AddCardByCameraPage) {
            return "Add KV card camera overlay";
        }
        if (bVar instanceof b.AddCardManuallyPage) {
            return "Add KV card camera overlay - Manually";
        }
        if (bVar instanceof b.NotMemberRegistrationPage) {
            return "Non Member Club Push page - Registration version";
        }
        if (bVar instanceof b.EmailAutodetectPage) {
            return "Enter Email Page (Login/Register)";
        }
        if (bVar instanceof b.LoginPage) {
            return "Login";
        }
        if (bVar instanceof b.LoginErrorPage) {
            return "Loggin in error";
        }
        if (bVar instanceof b.ForgotPasswordPage) {
            return "Forgot password page";
        }
        if (bVar instanceof b.ChangePasswordPage) {
            return "Change password Page";
        }
        if (bVar instanceof b.InvalidLinkPage) {
            return "Link is no longer valid Error Page";
        }
        if (bVar instanceof b.CreatePasswordPage) {
            return "Create password page";
        }
        if (bVar instanceof b.ClubMemberRegistrationPage) {
            return "Club member Registration form";
        }
        if (bVar instanceof b.h0) {
            return "Club non-member Registration form";
        }
        if (bVar instanceof b.MemberCreateAccountPage) {
            return "Account created page for Club Member user";
        }
        if (bVar instanceof b.NotMemberCreateAccountPage) {
            return "Account created page for Club NON-Member user";
        }
        if (bVar instanceof b.AccountCreationErrorPage) {
            return "Create password page";
        }
        if (bVar instanceof b.HomePage) {
            return ((b.HomePage) bVar).getPageName();
        }
        if (bVar instanceof b.FoldersPage) {
            return "Promotions page";
        }
        if (bVar instanceof b.PTLPPage) {
            return "Promotion Lister Page";
        }
        if (bVar instanceof b.MyKruidvatPage) {
            return "My KV page";
        }
        if ((bVar instanceof b.CartPage) || (bVar instanceof b.OfflineShoppingList)) {
            return "Winkelmandje";
        }
        if (bVar instanceof b.ProductDetailPage) {
            return "PDP - " + ((b.ProductDetailPage) bVar).getProductName();
        }
        if (bVar instanceof b.CheckoutEnterEmailPage) {
            return "Account - Enter email page";
        }
        if (bVar instanceof b.CheckoutGuestRegistrationPage) {
            return "Member login page";
        }
        if (bVar instanceof b.CheckoutIncompleteProfilePage) {
            return "Guest flow - Registration";
        }
        if (bVar instanceof b.CheckoutLoggedInSixteenPage) {
            return "Logged in flow - Under 16 years old";
        }
        if (bVar instanceof b.CheckoutMemberLoginPage) {
            return "Logged in flow - Incomplete profile";
        }
        if (bVar instanceof b.CheckoutDeliveryMethodPage) {
            return "Checkout Delivery Method";
        }
        if (bVar instanceof b.CheckoutPaymentPage) {
            return "Payment page";
        }
        if (bVar instanceof b.OrderConfirmationPage) {
            return "Confirmation page";
        }
        if (bVar instanceof b.StoreFinderScreen) {
            return "Storelocator";
        }
        if (bVar instanceof b.AppSettingsScreen) {
            return "App and Privacy Settings";
        }
        if (bVar instanceof b.TermsAndConditionsPage) {
            return "Terms and Conditions";
        }
        if (bVar instanceof b.KVClubBenefits) {
            return "KV Club benefits";
        }
        if (bVar instanceof b.KVCardPage) {
            return "KV Card page";
        }
        if (bVar instanceof b.OrderHistoryPage) {
            return "Order history page";
        }
        if (bVar instanceof b.OrderDetailsPage) {
            return "Order Details page";
        }
        if (bVar instanceof b.CommunicationPreferencesPage) {
            return "Communication Preferences Page";
        }
        if (bVar instanceof b.PersonalDetailsPage) {
            return "Personal Details page";
        }
        if (bVar instanceof b.AccountAddPointsPage) {
            return ((b.AccountAddPointsPage) bVar).getPageName();
        }
        if (bVar instanceof b.AccountProfilePage) {
            return "My profile";
        }
        if (bVar instanceof b.BabyClubPage) {
            return ((b.BabyClubPage) bVar).getPageName();
        }
        if (bVar instanceof b.SearchPage) {
            return ((b.SearchPage) bVar).getPageName();
        }
        if (bVar instanceof b.ProductListPage) {
            return ((b.ProductListPage) bVar).getPageName();
        }
        if (!(bVar instanceof b.DigitalSavingsCampaignPage)) {
            if (bVar instanceof b.WishListPage) {
                return ((b.WishListPage) bVar).getPageName();
            }
            if (bVar instanceof b.ErrorPage) {
                return "Error Page";
            }
            throw new NoWhenBranchMatchedException();
        }
        b.DigitalSavingsCampaignPage digitalSavingsCampaignPage = (b.DigitalSavingsCampaignPage) bVar;
        return digitalSavingsCampaignPage.getCampaignName() + " - " + digitalSavingsCampaignPage.getPromotionNumber();
    }

    public static final Map<String, String> c(b bVar) {
        s.i(bVar, "<this>");
        if (bVar instanceof b.WelcomePage) {
            b.WelcomePage welcomePage = (b.WelcomePage) bVar;
            return a(welcomePage.getContentGroup(), welcomePage.getPageSection(), welcomePage.getLanguage());
        }
        if (bVar instanceof b.NotMemberLoginPage) {
            b.NotMemberLoginPage notMemberLoginPage = (b.NotMemberLoginPage) bVar;
            return a(notMemberLoginPage.getContentGroup(), notMemberLoginPage.getPageSection(), notMemberLoginPage.getLanguage());
        }
        if (bVar instanceof b.OptInPage) {
            b.OptInPage optInPage = (b.OptInPage) bVar;
            return a(optInPage.getContentGroup(), optInPage.getPageSection(), optInPage.getLanguage());
        }
        if (bVar instanceof b.AddCardManuallyPage) {
            b.AddCardManuallyPage addCardManuallyPage = (b.AddCardManuallyPage) bVar;
            return a(addCardManuallyPage.getContentGroup(), addCardManuallyPage.getPageSection(), addCardManuallyPage.getLanguage());
        }
        if (bVar instanceof b.AddCardByCameraPage) {
            b.AddCardByCameraPage addCardByCameraPage = (b.AddCardByCameraPage) bVar;
            return a(addCardByCameraPage.getContentGroup(), addCardByCameraPage.getPageSection(), addCardByCameraPage.getLanguage());
        }
        if (bVar instanceof b.NotMemberRegistrationPage) {
            b.NotMemberRegistrationPage notMemberRegistrationPage = (b.NotMemberRegistrationPage) bVar;
            return a(notMemberRegistrationPage.getContentGroup(), notMemberRegistrationPage.getPageSection(), notMemberRegistrationPage.getLanguage());
        }
        if (bVar instanceof b.EmailAutodetectPage) {
            b.EmailAutodetectPage emailAutodetectPage = (b.EmailAutodetectPage) bVar;
            return a(emailAutodetectPage.getContentGroup(), emailAutodetectPage.getPageSection(), emailAutodetectPage.getLanguage());
        }
        if (bVar instanceof b.LoginPage) {
            b.LoginPage loginPage = (b.LoginPage) bVar;
            return a(loginPage.getContentGroup(), loginPage.getPageSection(), loginPage.getLanguage());
        }
        if (bVar instanceof b.LoginErrorPage) {
            b.LoginErrorPage loginErrorPage = (b.LoginErrorPage) bVar;
            return a(loginErrorPage.getContentGroup(), loginErrorPage.getPageSection(), loginErrorPage.getLanguage());
        }
        if (bVar instanceof b.ForgotPasswordPage) {
            b.ForgotPasswordPage forgotPasswordPage = (b.ForgotPasswordPage) bVar;
            return a(forgotPasswordPage.getContentGroup(), forgotPasswordPage.getPageSection(), forgotPasswordPage.getLanguage());
        }
        if (bVar instanceof b.ChangePasswordPage) {
            b.ChangePasswordPage changePasswordPage = (b.ChangePasswordPage) bVar;
            return a(changePasswordPage.getContentGroup(), changePasswordPage.getPageSection(), changePasswordPage.getLanguage());
        }
        if (bVar instanceof b.InvalidLinkPage) {
            b.InvalidLinkPage invalidLinkPage = (b.InvalidLinkPage) bVar;
            return a(invalidLinkPage.getContentGroup(), invalidLinkPage.getPageSection(), invalidLinkPage.getLanguage());
        }
        if (bVar instanceof b.AccountCreationErrorPage) {
            b.AccountCreationErrorPage accountCreationErrorPage = (b.AccountCreationErrorPage) bVar;
            return a(accountCreationErrorPage.getContentGroup(), accountCreationErrorPage.getPageSection(), accountCreationErrorPage.getLanguage());
        }
        if (bVar instanceof b.ClubMemberRegistrationPage) {
            b.ClubMemberRegistrationPage clubMemberRegistrationPage = (b.ClubMemberRegistrationPage) bVar;
            return a(clubMemberRegistrationPage.getContentGroup(), clubMemberRegistrationPage.getPageSection(), clubMemberRegistrationPage.getLanguage());
        }
        if (bVar instanceof b.CreatePasswordPage) {
            b.CreatePasswordPage createPasswordPage = (b.CreatePasswordPage) bVar;
            return a(createPasswordPage.getContentGroup(), createPasswordPage.getPageSection(), createPasswordPage.getLanguage());
        }
        if (bVar instanceof b.MemberCreateAccountPage) {
            b.MemberCreateAccountPage memberCreateAccountPage = (b.MemberCreateAccountPage) bVar;
            return a(memberCreateAccountPage.getContentGroup(), memberCreateAccountPage.getPageSection(), memberCreateAccountPage.getLanguage());
        }
        if (bVar instanceof b.h0) {
            b.h0 h0Var = (b.h0) bVar;
            return a(h0Var.a(), h0Var.c(), h0Var.b());
        }
        if (bVar instanceof b.NotMemberCreateAccountPage) {
            b.NotMemberCreateAccountPage notMemberCreateAccountPage = (b.NotMemberCreateAccountPage) bVar;
            return a(notMemberCreateAccountPage.getContentGroup(), notMemberCreateAccountPage.getPageSection(), notMemberCreateAccountPage.getLanguage());
        }
        if (bVar instanceof b.CartPage) {
            b.CartPage cartPage = (b.CartPage) bVar;
            return a(cartPage.getContentGroup(), cartPage.getPageSection(), cartPage.getLanguage());
        }
        if (bVar instanceof b.ProductDetailPage) {
            b.ProductDetailPage productDetailPage = (b.ProductDetailPage) bVar;
            return a(productDetailPage.getContentGroup(), productDetailPage.getPageSection(), productDetailPage.getLanguage());
        }
        if (bVar instanceof b.CheckoutEnterEmailPage) {
            b.CheckoutEnterEmailPage checkoutEnterEmailPage = (b.CheckoutEnterEmailPage) bVar;
            return a(checkoutEnterEmailPage.getContentGroup(), checkoutEnterEmailPage.getPageSection(), checkoutEnterEmailPage.getLanguage());
        }
        if (bVar instanceof b.CheckoutGuestRegistrationPage) {
            b.CheckoutGuestRegistrationPage checkoutGuestRegistrationPage = (b.CheckoutGuestRegistrationPage) bVar;
            return a(checkoutGuestRegistrationPage.getContentGroup(), checkoutGuestRegistrationPage.getPageSection(), checkoutGuestRegistrationPage.getLanguage());
        }
        if (bVar instanceof b.CheckoutIncompleteProfilePage) {
            b.CheckoutIncompleteProfilePage checkoutIncompleteProfilePage = (b.CheckoutIncompleteProfilePage) bVar;
            return a(checkoutIncompleteProfilePage.getContentGroup(), checkoutIncompleteProfilePage.getPageSection(), checkoutIncompleteProfilePage.getLanguage());
        }
        if (bVar instanceof b.CheckoutLoggedInSixteenPage) {
            b.CheckoutLoggedInSixteenPage checkoutLoggedInSixteenPage = (b.CheckoutLoggedInSixteenPage) bVar;
            return a(checkoutLoggedInSixteenPage.getContentGroup(), checkoutLoggedInSixteenPage.getPageSection(), checkoutLoggedInSixteenPage.getLanguage());
        }
        if (bVar instanceof b.CheckoutMemberLoginPage) {
            b.CheckoutMemberLoginPage checkoutMemberLoginPage = (b.CheckoutMemberLoginPage) bVar;
            return a(checkoutMemberLoginPage.getContentGroup(), checkoutMemberLoginPage.getPageSection(), checkoutMemberLoginPage.getLanguage());
        }
        if (bVar instanceof b.OfflineShoppingList) {
            b.OfflineShoppingList offlineShoppingList = (b.OfflineShoppingList) bVar;
            return a(offlineShoppingList.getContentGroup(), offlineShoppingList.getPageSection(), offlineShoppingList.getLanguage());
        }
        if (bVar instanceof b.CheckoutDeliveryMethodPage) {
            b.CheckoutDeliveryMethodPage checkoutDeliveryMethodPage = (b.CheckoutDeliveryMethodPage) bVar;
            return a(checkoutDeliveryMethodPage.getContentGroup(), checkoutDeliveryMethodPage.getPageSection(), checkoutDeliveryMethodPage.getLanguage());
        }
        if (bVar instanceof b.CheckoutPaymentPage) {
            b.CheckoutPaymentPage checkoutPaymentPage = (b.CheckoutPaymentPage) bVar;
            return a(checkoutPaymentPage.getContentGroup(), checkoutPaymentPage.getPageSection(), checkoutPaymentPage.getLanguage());
        }
        if (bVar instanceof b.OrderConfirmationPage) {
            b.OrderConfirmationPage orderConfirmationPage = (b.OrderConfirmationPage) bVar;
            return a(orderConfirmationPage.getContentGroup(), orderConfirmationPage.getPageSection(), orderConfirmationPage.getLanguage());
        }
        if (bVar instanceof b.StoreFinderScreen) {
            b.StoreFinderScreen storeFinderScreen = (b.StoreFinderScreen) bVar;
            return a(storeFinderScreen.getContentGroup(), storeFinderScreen.getPageSection(), storeFinderScreen.getLanguage());
        }
        if (bVar instanceof b.AppSettingsScreen) {
            b.AppSettingsScreen appSettingsScreen = (b.AppSettingsScreen) bVar;
            return a(appSettingsScreen.getContentGroup(), appSettingsScreen.getPageSection(), appSettingsScreen.getLanguage());
        }
        if (bVar instanceof b.TermsAndConditionsPage) {
            b.TermsAndConditionsPage termsAndConditionsPage = (b.TermsAndConditionsPage) bVar;
            return a(termsAndConditionsPage.getContentGroup(), termsAndConditionsPage.getPageSection(), termsAndConditionsPage.getLanguage());
        }
        if (bVar instanceof b.KVClubBenefits) {
            b.KVClubBenefits kVClubBenefits = (b.KVClubBenefits) bVar;
            return a(kVClubBenefits.getContentGroup(), kVClubBenefits.getPageSection(), kVClubBenefits.getLanguage());
        }
        if (bVar instanceof b.KVCardPage) {
            b.KVCardPage kVCardPage = (b.KVCardPage) bVar;
            return a(kVCardPage.getContentGroup(), kVCardPage.getPageSection(), kVCardPage.getLanguage());
        }
        if (bVar instanceof b.OrderDetailsPage) {
            b.OrderDetailsPage orderDetailsPage = (b.OrderDetailsPage) bVar;
            return a(orderDetailsPage.getContentGroup(), orderDetailsPage.getPageSection(), orderDetailsPage.getLanguage());
        }
        if (bVar instanceof b.OrderHistoryPage) {
            b.OrderHistoryPage orderHistoryPage = (b.OrderHistoryPage) bVar;
            return a(orderHistoryPage.getContentGroup(), orderHistoryPage.getPageSection(), orderHistoryPage.getLanguage());
        }
        if (bVar instanceof b.CommunicationPreferencesPage) {
            b.CommunicationPreferencesPage communicationPreferencesPage = (b.CommunicationPreferencesPage) bVar;
            return a(communicationPreferencesPage.getContentGroup(), communicationPreferencesPage.getPageSection(), communicationPreferencesPage.getLanguage());
        }
        if (bVar instanceof b.PersonalDetailsPage) {
            b.PersonalDetailsPage personalDetailsPage = (b.PersonalDetailsPage) bVar;
            return a(personalDetailsPage.getContentGroup(), personalDetailsPage.getPageSection(), personalDetailsPage.getLanguage());
        }
        if (bVar instanceof b.AccountAddPointsPage) {
            b.AccountAddPointsPage accountAddPointsPage = (b.AccountAddPointsPage) bVar;
            return a(accountAddPointsPage.getContentGroup(), accountAddPointsPage.getPageSection(), accountAddPointsPage.getLanguage());
        }
        if (bVar instanceof b.AccountProfilePage) {
            b.AccountProfilePage accountProfilePage = (b.AccountProfilePage) bVar;
            return a(accountProfilePage.getContentGroup(), accountProfilePage.getPageSection(), accountProfilePage.getLanguage());
        }
        if (bVar instanceof b.HomePage) {
            b.HomePage homePage = (b.HomePage) bVar;
            return a(homePage.getContentGroup(), homePage.getPageSection(), homePage.getLanguage());
        }
        if (bVar instanceof b.BabyClubPage) {
            b.BabyClubPage babyClubPage = (b.BabyClubPage) bVar;
            return a(babyClubPage.getContentGroup(), babyClubPage.getPageSection(), babyClubPage.getLanguage());
        }
        if (bVar instanceof b.SearchPage) {
            b.SearchPage searchPage = (b.SearchPage) bVar;
            return a(searchPage.getContentGroup(), searchPage.getPageSection(), searchPage.getLanguage());
        }
        if (bVar instanceof b.ProductListPage) {
            b.ProductListPage productListPage = (b.ProductListPage) bVar;
            Map<String, String> mapW = r0.w(a(productListPage.getContentGroup(), productListPage.getPageSection(), productListPage.getLanguage()));
            mapW.put("event_label", d(productListPage.getViewType()));
            String pageCategoryId = productListPage.getPageCategoryId();
            if (pageCategoryId != null) {
                mapW.put("page_category_id", pageCategoryId);
            }
            return mapW;
        }
        if (bVar instanceof b.WishListPage) {
            b.WishListPage wishListPage = (b.WishListPage) bVar;
            return a(wishListPage.getContentGroup(), wishListPage.getPageSection(), wishListPage.getLanguage());
        }
        if (bVar instanceof b.FoldersPage) {
            b.FoldersPage foldersPage = (b.FoldersPage) bVar;
            return a(foldersPage.getContentGroup(), foldersPage.getPageSection(), foldersPage.getLanguage());
        }
        if (bVar instanceof b.PTLPPage) {
            b.PTLPPage pTLPPage = (b.PTLPPage) bVar;
            return a(pTLPPage.getContentGroup(), pTLPPage.getPageSection(), pTLPPage.getLanguage());
        }
        if (bVar instanceof b.MyKruidvatPage) {
            b.MyKruidvatPage myKruidvatPage = (b.MyKruidvatPage) bVar;
            return a(myKruidvatPage.getContentGroup(), myKruidvatPage.getPageSection(), myKruidvatPage.getLanguage());
        }
        if (bVar instanceof b.DigitalSavingsCampaignPage) {
            b.DigitalSavingsCampaignPage digitalSavingsCampaignPage = (b.DigitalSavingsCampaignPage) bVar;
            return a(digitalSavingsCampaignPage.getContentGroup(), digitalSavingsCampaignPage.getPageSection(), digitalSavingsCampaignPage.getLanguage());
        }
        if (!(bVar instanceof b.ErrorPage)) {
            throw new NoWhenBranchMatchedException();
        }
        b.ErrorPage errorPage = (b.ErrorPage) bVar;
        return a(errorPage.getContentGroup(), errorPage.getPageSection(), errorPage.getLanguage());
    }

    public static final String d(g gVar) {
        s.i(gVar, "<this>");
        int i11 = a.f23663a[gVar.ordinal()];
        if (i11 == 1) {
            return "list";
        }
        if (i11 == 2) {
            return "grid";
        }
        throw new NoWhenBranchMatchedException();
    }
}
