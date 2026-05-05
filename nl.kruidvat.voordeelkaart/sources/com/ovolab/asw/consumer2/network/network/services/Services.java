package com.ovolab.asw.consumer2.network.network.services;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.services.AddressService;
import com.ovolab.asw.consumer2.network.services.BeautyProfileService;
import com.ovolab.asw.consumer2.network.services.CartService;
import com.ovolab.asw.consumer2.network.services.CatalogService;
import com.ovolab.asw.consumer2.network.services.CategoriesService;
import com.ovolab.asw.consumer2.network.services.CheckoutService;
import com.ovolab.asw.consumer2.network.services.ComponentService;
import com.ovolab.asw.consumer2.network.services.ConfigurationsService;
import com.ovolab.asw.consumer2.network.services.ConsentService;
import com.ovolab.asw.consumer2.network.services.ContactService;
import com.ovolab.asw.consumer2.network.services.DeliveryService;
import com.ovolab.asw.consumer2.network.services.EngravingService;
import com.ovolab.asw.consumer2.network.services.ExperianService;
import com.ovolab.asw.consumer2.network.services.ForgottenPasswordService;
import com.ovolab.asw.consumer2.network.services.FormService;
import com.ovolab.asw.consumer2.network.services.GenAIService;
import com.ovolab.asw.consumer2.network.services.GenericAuthenticatedService;
import com.ovolab.asw.consumer2.network.services.GenericService;
import com.ovolab.asw.consumer2.network.services.GiftcardService;
import com.ovolab.asw.consumer2.network.services.LoyaltyService;
import com.ovolab.asw.consumer2.network.services.MarketplaceService;
import com.ovolab.asw.consumer2.network.services.NotificationPreferenceService;
import com.ovolab.asw.consumer2.network.services.OAuthService;
import com.ovolab.asw.consumer2.network.services.OrderService;
import com.ovolab.asw.consumer2.network.services.PageService;
import com.ovolab.asw.consumer2.network.services.PaymentDetailsService;
import com.ovolab.asw.consumer2.network.services.PhoneVerificationService;
import com.ovolab.asw.consumer2.network.services.PostOfficeService;
import com.ovolab.asw.consumer2.network.services.ProductInterestsService;
import com.ovolab.asw.consumer2.network.services.ProductService;
import com.ovolab.asw.consumer2.network.services.PromotionsService;
import com.ovolab.asw.consumer2.network.services.PurchasedProductsService;
import com.ovolab.asw.consumer2.network.services.RedirectService;
import com.ovolab.asw.consumer2.network.services.SocialService;
import com.ovolab.asw.consumer2.network.services.StoreService;
import com.ovolab.asw.consumer2.network.services.UserService;
import com.ovolab.asw.consumer2.network.services.WishlistService;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Services.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¸\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001uB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\bR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\bR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\bR\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\bR\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\bR\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\bR\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\bR\u0017\u00100\u001a\b\u0012\u0004\u0012\u0002010\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\bR\u0017\u00103\u001a\b\u0012\u0004\u0012\u0002040\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\bR\u0017\u00106\u001a\b\u0012\u0004\u0012\u0002070\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\bR\u0017\u00109\u001a\b\u0012\u0004\u0012\u00020:0\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\bR\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020=0\u0005¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\bR\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020@0\u0005¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\bR\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020C0\u0005¢\u0006\b\n\u0000\u001a\u0004\bD\u0010\bR\u0017\u0010E\u001a\b\u0012\u0004\u0012\u00020F0\u0005¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\bR\u0017\u0010H\u001a\b\u0012\u0004\u0012\u00020I0\u0005¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010\bR\u0017\u0010K\u001a\b\u0012\u0004\u0012\u00020L0\u0005¢\u0006\b\n\u0000\u001a\u0004\bM\u0010\bR\u0017\u0010N\u001a\b\u0012\u0004\u0012\u00020O0\u0005¢\u0006\b\n\u0000\u001a\u0004\bP\u0010\bR\u0017\u0010Q\u001a\b\u0012\u0004\u0012\u00020R0\u0005¢\u0006\b\n\u0000\u001a\u0004\bS\u0010\bR\u0017\u0010T\u001a\b\u0012\u0004\u0012\u00020U0\u0005¢\u0006\b\n\u0000\u001a\u0004\bV\u0010\bR\u0017\u0010W\u001a\b\u0012\u0004\u0012\u00020X0\u0005¢\u0006\b\n\u0000\u001a\u0004\bY\u0010\bR\u0017\u0010Z\u001a\b\u0012\u0004\u0012\u00020[0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010\bR\u0017\u0010]\u001a\b\u0012\u0004\u0012\u00020^0\u0005¢\u0006\b\n\u0000\u001a\u0004\b_\u0010\bR\u0017\u0010`\u001a\b\u0012\u0004\u0012\u00020a0\u0005¢\u0006\b\n\u0000\u001a\u0004\bb\u0010\bR\u0017\u0010c\u001a\b\u0012\u0004\u0012\u00020d0\u0005¢\u0006\b\n\u0000\u001a\u0004\be\u0010\bR\u0017\u0010f\u001a\b\u0012\u0004\u0012\u00020g0\u0005¢\u0006\b\n\u0000\u001a\u0004\bh\u0010\bR\u0017\u0010i\u001a\b\u0012\u0004\u0012\u00020j0\u0005¢\u0006\b\n\u0000\u001a\u0004\bk\u0010\bR\u0017\u0010l\u001a\b\u0012\u0004\u0012\u00020m0\u0005¢\u0006\b\n\u0000\u001a\u0004\bn\u0010\bR\u0017\u0010o\u001a\b\u0012\u0004\u0012\u00020p0\u0005¢\u0006\b\n\u0000\u001a\u0004\bq\u0010\bR\u0017\u0010r\u001a\b\u0012\u0004\u0012\u00020s0\u0005¢\u0006\b\n\u0000\u001a\u0004\bt\u0010\b¨\u0006v"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/services/Services;", "", "<init>", "()V", "ADDRESS_SERVICE", "Lcom/ovolab/asw/consumer2/network/network/services/Services$ServiceType;", "Lcom/ovolab/asw/consumer2/network/services/AddressService;", "getADDRESS_SERVICE", "()Lcom/ovolab/asw/consumer2/network/network/services/Services$ServiceType;", "BEAUTY_PROFILE_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/BeautyProfileService;", "getBEAUTY_PROFILE_SERVICE", "CART_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/CartService;", "getCART_SERVICE", "CATALOG_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/CatalogService;", "getCATALOG_SERVICE", "CATEGORIES_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/CategoriesService;", "getCATEGORIES_SERVICE", "CHECKOUT_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/CheckoutService;", "getCHECKOUT_SERVICE", "COMPONENT_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/ComponentService;", "getCOMPONENT_SERVICE", "CONFIGURATIONS_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/ConfigurationsService;", "getCONFIGURATIONS_SERVICE", "CONSENT_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/ConsentService;", "getCONSENT_SERVICE", "DELIVERY_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/DeliveryService;", "getDELIVERY_SERVICE", "FORGOTTEN_PASSWORD_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/ForgottenPasswordService;", "getFORGOTTEN_PASSWORD_SERVICE", "FORM_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/FormService;", "getFORM_SERVICE", "GEN_AI_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/GenAIService;", "getGEN_AI_SERVICE", "GENERIC_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/GenericService;", "getGENERIC_SERVICE", "GENERIC_AUTHENTICATED_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/GenericAuthenticatedService;", "getGENERIC_AUTHENTICATED_SERVICE", "GIFTCARD_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/GiftcardService;", "getGIFTCARD_SERVICE", "LOYALTY_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/LoyaltyService;", "getLOYALTY_SERVICE", "NOTIFICATION_PREFERENCE_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/NotificationPreferenceService;", "getNOTIFICATION_PREFERENCE_SERVICE", "OAUTH_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/OAuthService;", "getOAUTH_SERVICE", "ORDER_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/OrderService;", "getORDER_SERVICE", "PAGE_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/PageService;", "getPAGE_SERVICE", "PAYMENT_DETAILS_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/PaymentDetailsService;", "getPAYMENT_DETAILS_SERVICE", "POST_OFFICE_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/PostOfficeService;", "getPOST_OFFICE_SERVICE", "PRODUCT_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/ProductService;", "getPRODUCT_SERVICE", "PURCHASED_PRODUCTS_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/PurchasedProductsService;", "getPURCHASED_PRODUCTS_SERVICE", "STORE_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/StoreService;", "getSTORE_SERVICE", "REDIRECT_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/RedirectService;", "getREDIRECT_SERVICE", "MARKETPLACE_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/MarketplaceService;", "getMARKETPLACE_SERVICE", "PRODUCT_INTERESTS_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/ProductInterestsService;", "getPRODUCT_INTERESTS_SERVICE", "USER_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/UserService;", "getUSER_SERVICE", "WISHLIST_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/WishlistService;", "getWISHLIST_SERVICE", "PHONE_VERIFICATION_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/PhoneVerificationService;", "getPHONE_VERIFICATION_SERVICE", "ENGRAVING_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/EngravingService;", "getENGRAVING_SERVICE", "EXPERIAN_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/ExperianService;", "getEXPERIAN_SERVICE", "PROMOTIONS_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/PromotionsService;", "getPROMOTIONS_SERVICE", "CONTACT_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/ContactService;", "getCONTACT_SERVICE", "SOCIAL_SERVICE", "Lcom/ovolab/asw/consumer2/network/services/SocialService;", "getSOCIAL_SERVICE", "ServiceType", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class Services {
    public static final Services INSTANCE = new Services();
    private static final ServiceType<AddressService> ADDRESS_SERVICE = new ServiceType<>(AddressService.class);
    private static final ServiceType<BeautyProfileService> BEAUTY_PROFILE_SERVICE = new ServiceType<>(BeautyProfileService.class);
    private static final ServiceType<CartService> CART_SERVICE = new ServiceType<>(CartService.class);
    private static final ServiceType<CatalogService> CATALOG_SERVICE = new ServiceType<>(CatalogService.class);
    private static final ServiceType<CategoriesService> CATEGORIES_SERVICE = new ServiceType<>(CategoriesService.class);
    private static final ServiceType<CheckoutService> CHECKOUT_SERVICE = new ServiceType<>(CheckoutService.class);
    private static final ServiceType<ComponentService> COMPONENT_SERVICE = new ServiceType<>(ComponentService.class);
    private static final ServiceType<ConfigurationsService> CONFIGURATIONS_SERVICE = new ServiceType<>(ConfigurationsService.class);
    private static final ServiceType<ConsentService> CONSENT_SERVICE = new ServiceType<>(ConsentService.class);
    private static final ServiceType<DeliveryService> DELIVERY_SERVICE = new ServiceType<>(DeliveryService.class);
    private static final ServiceType<ForgottenPasswordService> FORGOTTEN_PASSWORD_SERVICE = new ServiceType<>(ForgottenPasswordService.class);
    private static final ServiceType<FormService> FORM_SERVICE = new ServiceType<>(FormService.class);
    private static final ServiceType<GenAIService> GEN_AI_SERVICE = new ServiceType<>(GenAIService.class);
    private static final ServiceType<GenericService> GENERIC_SERVICE = new ServiceType<>(GenericService.class);
    private static final ServiceType<GenericAuthenticatedService> GENERIC_AUTHENTICATED_SERVICE = new ServiceType<>(GenericAuthenticatedService.class);
    private static final ServiceType<GiftcardService> GIFTCARD_SERVICE = new ServiceType<>(GiftcardService.class);
    private static final ServiceType<LoyaltyService> LOYALTY_SERVICE = new ServiceType<>(LoyaltyService.class);
    private static final ServiceType<NotificationPreferenceService> NOTIFICATION_PREFERENCE_SERVICE = new ServiceType<>(NotificationPreferenceService.class);
    private static final ServiceType<OAuthService> OAUTH_SERVICE = new ServiceType<>(OAuthService.class);
    private static final ServiceType<OrderService> ORDER_SERVICE = new ServiceType<>(OrderService.class);
    private static final ServiceType<PageService> PAGE_SERVICE = new ServiceType<>(PageService.class);
    private static final ServiceType<PaymentDetailsService> PAYMENT_DETAILS_SERVICE = new ServiceType<>(PaymentDetailsService.class);
    private static final ServiceType<PostOfficeService> POST_OFFICE_SERVICE = new ServiceType<>(PostOfficeService.class);
    private static final ServiceType<ProductService> PRODUCT_SERVICE = new ServiceType<>(ProductService.class);
    private static final ServiceType<PurchasedProductsService> PURCHASED_PRODUCTS_SERVICE = new ServiceType<>(PurchasedProductsService.class);
    private static final ServiceType<StoreService> STORE_SERVICE = new ServiceType<>(StoreService.class);
    private static final ServiceType<RedirectService> REDIRECT_SERVICE = new ServiceType<>(RedirectService.class);
    private static final ServiceType<MarketplaceService> MARKETPLACE_SERVICE = new ServiceType<>(MarketplaceService.class);
    private static final ServiceType<ProductInterestsService> PRODUCT_INTERESTS_SERVICE = new ServiceType<>(ProductInterestsService.class);
    private static final ServiceType<UserService> USER_SERVICE = new ServiceType<>(UserService.class);
    private static final ServiceType<WishlistService> WISHLIST_SERVICE = new ServiceType<>(WishlistService.class);
    private static final ServiceType<PhoneVerificationService> PHONE_VERIFICATION_SERVICE = new ServiceType<>(PhoneVerificationService.class);
    private static final ServiceType<EngravingService> ENGRAVING_SERVICE = new ServiceType<>(EngravingService.class);
    private static final ServiceType<ExperianService> EXPERIAN_SERVICE = new ServiceType<>(ExperianService.class);
    private static final ServiceType<PromotionsService> PROMOTIONS_SERVICE = new ServiceType<>(PromotionsService.class);
    private static final ServiceType<ContactService> CONTACT_SERVICE = new ServiceType<>(ContactService.class);
    private static final ServiceType<SocialService> SOCIAL_SERVICE = new ServiceType<>(SocialService.class);

    /* JADX INFO: compiled from: Services.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004HÆ\u0003J\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/services/Services$ServiceType;", "T", "", "serviceClass", "Ljava/lang/Class;", "<init>", "(Ljava/lang/Class;)V", "getServiceClass", "()Ljava/lang/Class;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class ServiceType<T> {
        private final Class<T> serviceClass;

        public ServiceType(Class<T> serviceClass) {
            s.i(serviceClass, "serviceClass");
            this.serviceClass = serviceClass;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ServiceType copy$default(ServiceType serviceType, Class cls, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                cls = serviceType.serviceClass;
            }
            return serviceType.copy(cls);
        }

        public final Class<T> component1() {
            return this.serviceClass;
        }

        public final ServiceType<T> copy(Class<T> serviceClass) {
            s.i(serviceClass, "serviceClass");
            return new ServiceType<>(serviceClass);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ServiceType) && s.e(this.serviceClass, ((ServiceType) other).serviceClass);
        }

        public final Class<T> getServiceClass() {
            return this.serviceClass;
        }

        public int hashCode() {
            return this.serviceClass.hashCode();
        }

        public String toString() {
            return "ServiceType(serviceClass=" + this.serviceClass + ')';
        }
    }

    private Services() {
    }

    public final ServiceType<AddressService> getADDRESS_SERVICE() {
        return ADDRESS_SERVICE;
    }

    public final ServiceType<BeautyProfileService> getBEAUTY_PROFILE_SERVICE() {
        return BEAUTY_PROFILE_SERVICE;
    }

    public final ServiceType<CartService> getCART_SERVICE() {
        return CART_SERVICE;
    }

    public final ServiceType<CatalogService> getCATALOG_SERVICE() {
        return CATALOG_SERVICE;
    }

    public final ServiceType<CategoriesService> getCATEGORIES_SERVICE() {
        return CATEGORIES_SERVICE;
    }

    public final ServiceType<CheckoutService> getCHECKOUT_SERVICE() {
        return CHECKOUT_SERVICE;
    }

    public final ServiceType<ComponentService> getCOMPONENT_SERVICE() {
        return COMPONENT_SERVICE;
    }

    public final ServiceType<ConfigurationsService> getCONFIGURATIONS_SERVICE() {
        return CONFIGURATIONS_SERVICE;
    }

    public final ServiceType<ConsentService> getCONSENT_SERVICE() {
        return CONSENT_SERVICE;
    }

    public final ServiceType<ContactService> getCONTACT_SERVICE() {
        return CONTACT_SERVICE;
    }

    public final ServiceType<DeliveryService> getDELIVERY_SERVICE() {
        return DELIVERY_SERVICE;
    }

    public final ServiceType<EngravingService> getENGRAVING_SERVICE() {
        return ENGRAVING_SERVICE;
    }

    public final ServiceType<ExperianService> getEXPERIAN_SERVICE() {
        return EXPERIAN_SERVICE;
    }

    public final ServiceType<ForgottenPasswordService> getFORGOTTEN_PASSWORD_SERVICE() {
        return FORGOTTEN_PASSWORD_SERVICE;
    }

    public final ServiceType<FormService> getFORM_SERVICE() {
        return FORM_SERVICE;
    }

    public final ServiceType<GenericAuthenticatedService> getGENERIC_AUTHENTICATED_SERVICE() {
        return GENERIC_AUTHENTICATED_SERVICE;
    }

    public final ServiceType<GenericService> getGENERIC_SERVICE() {
        return GENERIC_SERVICE;
    }

    public final ServiceType<GenAIService> getGEN_AI_SERVICE() {
        return GEN_AI_SERVICE;
    }

    public final ServiceType<GiftcardService> getGIFTCARD_SERVICE() {
        return GIFTCARD_SERVICE;
    }

    public final ServiceType<LoyaltyService> getLOYALTY_SERVICE() {
        return LOYALTY_SERVICE;
    }

    public final ServiceType<MarketplaceService> getMARKETPLACE_SERVICE() {
        return MARKETPLACE_SERVICE;
    }

    public final ServiceType<NotificationPreferenceService> getNOTIFICATION_PREFERENCE_SERVICE() {
        return NOTIFICATION_PREFERENCE_SERVICE;
    }

    public final ServiceType<OAuthService> getOAUTH_SERVICE() {
        return OAUTH_SERVICE;
    }

    public final ServiceType<OrderService> getORDER_SERVICE() {
        return ORDER_SERVICE;
    }

    public final ServiceType<PageService> getPAGE_SERVICE() {
        return PAGE_SERVICE;
    }

    public final ServiceType<PaymentDetailsService> getPAYMENT_DETAILS_SERVICE() {
        return PAYMENT_DETAILS_SERVICE;
    }

    public final ServiceType<PhoneVerificationService> getPHONE_VERIFICATION_SERVICE() {
        return PHONE_VERIFICATION_SERVICE;
    }

    public final ServiceType<PostOfficeService> getPOST_OFFICE_SERVICE() {
        return POST_OFFICE_SERVICE;
    }

    public final ServiceType<ProductInterestsService> getPRODUCT_INTERESTS_SERVICE() {
        return PRODUCT_INTERESTS_SERVICE;
    }

    public final ServiceType<ProductService> getPRODUCT_SERVICE() {
        return PRODUCT_SERVICE;
    }

    public final ServiceType<PromotionsService> getPROMOTIONS_SERVICE() {
        return PROMOTIONS_SERVICE;
    }

    public final ServiceType<PurchasedProductsService> getPURCHASED_PRODUCTS_SERVICE() {
        return PURCHASED_PRODUCTS_SERVICE;
    }

    public final ServiceType<RedirectService> getREDIRECT_SERVICE() {
        return REDIRECT_SERVICE;
    }

    public final ServiceType<SocialService> getSOCIAL_SERVICE() {
        return SOCIAL_SERVICE;
    }

    public final ServiceType<StoreService> getSTORE_SERVICE() {
        return STORE_SERVICE;
    }

    public final ServiceType<UserService> getUSER_SERVICE() {
        return USER_SERVICE;
    }

    public final ServiceType<WishlistService> getWISHLIST_SERVICE() {
        return WISHLIST_SERVICE;
    }
}
