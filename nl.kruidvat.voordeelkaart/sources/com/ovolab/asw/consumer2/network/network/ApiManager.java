package com.ovolab.asw.consumer2.network.network;

import android.content.Context;
import com.adyen.threeds2.R;
import com.google.gson.TypeAdapterFactory;
import com.ovolab.asw.consumer2.network.model.oauth.Token;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.network.auth.AppHeadersInterceptor;
import com.ovolab.asw.consumer2.network.network.auth.AuthenticationHandler;
import com.ovolab.asw.consumer2.network.network.auth.TokenAuthenticator;
import com.ovolab.asw.consumer2.network.network.auth.TokenExpiredNetworkInterceptor;
import com.ovolab.asw.consumer2.network.network.auth.TokenInterceptor;
import com.ovolab.asw.consumer2.network.network.calls.ApiErrorInterceptor;
import com.ovolab.asw.consumer2.network.network.calls.LanguageInterceptor;
import com.ovolab.asw.consumer2.network.network.controller.AddressController;
import com.ovolab.asw.consumer2.network.network.controller.BeautyProfileController;
import com.ovolab.asw.consumer2.network.network.controller.CartController;
import com.ovolab.asw.consumer2.network.network.controller.CatalogController;
import com.ovolab.asw.consumer2.network.network.controller.CategoriesController;
import com.ovolab.asw.consumer2.network.network.controller.CheckoutController;
import com.ovolab.asw.consumer2.network.network.controller.ComponentController;
import com.ovolab.asw.consumer2.network.network.controller.ConfigurationsController;
import com.ovolab.asw.consumer2.network.network.controller.ConsentController;
import com.ovolab.asw.consumer2.network.network.controller.ContactController;
import com.ovolab.asw.consumer2.network.network.controller.DeliveryController;
import com.ovolab.asw.consumer2.network.network.controller.EngravingController;
import com.ovolab.asw.consumer2.network.network.controller.ExperianController;
import com.ovolab.asw.consumer2.network.network.controller.ForgottenPasswordController;
import com.ovolab.asw.consumer2.network.network.controller.FormController;
import com.ovolab.asw.consumer2.network.network.controller.GenAIController;
import com.ovolab.asw.consumer2.network.network.controller.GenericAuthenticatedController;
import com.ovolab.asw.consumer2.network.network.controller.GenericController;
import com.ovolab.asw.consumer2.network.network.controller.GiftcardController;
import com.ovolab.asw.consumer2.network.network.controller.LoyaltyController;
import com.ovolab.asw.consumer2.network.network.controller.MarketplaceController;
import com.ovolab.asw.consumer2.network.network.controller.NotificationPreferenceController;
import com.ovolab.asw.consumer2.network.network.controller.OrderController;
import com.ovolab.asw.consumer2.network.network.controller.PageController;
import com.ovolab.asw.consumer2.network.network.controller.PaymentDetailsController;
import com.ovolab.asw.consumer2.network.network.controller.PhoneVerificationController;
import com.ovolab.asw.consumer2.network.network.controller.PostOfficeController;
import com.ovolab.asw.consumer2.network.network.controller.ProductController;
import com.ovolab.asw.consumer2.network.network.controller.ProductInterestsController;
import com.ovolab.asw.consumer2.network.network.controller.PromotionsController;
import com.ovolab.asw.consumer2.network.network.controller.PurchasedProductsController;
import com.ovolab.asw.consumer2.network.network.controller.RedirectController;
import com.ovolab.asw.consumer2.network.network.controller.SocialController;
import com.ovolab.asw.consumer2.network.network.controller.StoreController;
import com.ovolab.asw.consumer2.network.network.controller.SwipeToBuyController;
import com.ovolab.asw.consumer2.network.network.controller.UserController;
import com.ovolab.asw.consumer2.network.network.controller.WishlistController;
import com.ovolab.asw.consumer2.network.network.services.ApiContainer;
import com.ovolab.asw.consumer2.network.network.services.ApiFactory;
import com.ovolab.asw.consumer2.network.network.services.Services;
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
import com.ovolab.asw.consumer2.utils.Credentials;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import gk0.y;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import ve0.b0;
import ve0.d0;
import ve0.w;
import ve0.z;
import z30.p;
import z30.q;

/* JADX INFO: compiled from: ApiManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000ø\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 Ñ\u00012\u00020\u0001:\u0002Ñ\u0001BË\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u001c\b\u0002\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0018\b\u0002\u0010\u000f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r\u0012\u0018\b\u0002\u0010\u0011\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r\u0012\u0018\b\u0002\u0010\u0013\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002\u0012*\b\u0002\u0010\u0017\u001a$\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0016\u0018\u00010\u0015\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r\u0012*\b\u0002\u0010\u0018\u001a$\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0016\u0018\u00010\u0015\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012&\b\u0002\u0010\u001f\u001a \u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001b\u0012\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 \u0012\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020#0 \u0012<\b\u0002\u0010'\u001a6\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030&0%\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001b\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010*\u001a\u00020\u0003\u0012\u0006\u0010,\u001a\u00020+\u0012\u0006\u0010-\u001a\u00020\u0003¢\u0006\u0004\b.\u0010/J!\u00100\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u000b2\b\u00102\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u000b¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u000b2\b\u00107\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b8\u00109J\u0015\u0010;\u001a\u00020\u000b2\u0006\u0010:\u001a\u00020+¢\u0006\u0004\b;\u0010<J\r\u0010>\u001a\u00020=¢\u0006\u0004\b>\u0010?J\r\u0010A\u001a\u00020@¢\u0006\u0004\bA\u0010BJ\r\u0010D\u001a\u00020C¢\u0006\u0004\bD\u0010EJ\r\u0010G\u001a\u00020F¢\u0006\u0004\bG\u0010HJ\r\u0010J\u001a\u00020I¢\u0006\u0004\bJ\u0010KJ\r\u0010M\u001a\u00020L¢\u0006\u0004\bM\u0010NJ\r\u0010P\u001a\u00020O¢\u0006\u0004\bP\u0010QJ\r\u0010S\u001a\u00020R¢\u0006\u0004\bS\u0010TJ\r\u0010V\u001a\u00020U¢\u0006\u0004\bV\u0010WJ\r\u0010Y\u001a\u00020X¢\u0006\u0004\bY\u0010ZJ\r\u0010\\\u001a\u00020[¢\u0006\u0004\b\\\u0010]J\r\u0010_\u001a\u00020^¢\u0006\u0004\b_\u0010`J\r\u0010b\u001a\u00020a¢\u0006\u0004\bb\u0010cJ\r\u0010e\u001a\u00020d¢\u0006\u0004\be\u0010fJ\r\u0010h\u001a\u00020g¢\u0006\u0004\bh\u0010iJ\r\u0010k\u001a\u00020j¢\u0006\u0004\bk\u0010lJ\r\u0010n\u001a\u00020m¢\u0006\u0004\bn\u0010oJ\r\u0010q\u001a\u00020p¢\u0006\u0004\bq\u0010rJ\r\u0010t\u001a\u00020s¢\u0006\u0004\bt\u0010uJ\r\u0010w\u001a\u00020v¢\u0006\u0004\bw\u0010xJ\r\u0010z\u001a\u00020y¢\u0006\u0004\bz\u0010{J\r\u0010}\u001a\u00020|¢\u0006\u0004\b}\u0010~J\u0010\u0010\u0080\u0001\u001a\u00020\u007f¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0011\u0010\u0083\u0001\u001a\u00030\u0082\u0001¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u0011\u0010\u0086\u0001\u001a\u00030\u0085\u0001¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0011\u0010\u0089\u0001\u001a\u00030\u0088\u0001¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0011\u0010\u008c\u0001\u001a\u00030\u008b\u0001¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0011\u0010\u008f\u0001\u001a\u00030\u008e\u0001¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0011\u0010\u0092\u0001\u001a\u00030\u0091\u0001¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0011\u0010\u0095\u0001\u001a\u00030\u0094\u0001¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0011\u0010\u0098\u0001\u001a\u00030\u0097\u0001¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u0011\u0010\u009b\u0001\u001a\u00030\u009a\u0001¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u0011\u0010\u009e\u0001\u001a\u00030\u009d\u0001¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u0011\u0010¡\u0001\u001a\u00030 \u0001¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u0011\u0010¤\u0001\u001a\u00030£\u0001¢\u0006\u0006\b¤\u0001\u0010¥\u0001J\u0011\u0010§\u0001\u001a\u00030¦\u0001¢\u0006\u0006\b§\u0001\u0010¨\u0001J\u0011\u0010ª\u0001\u001a\u00030©\u0001¢\u0006\u0006\bª\u0001\u0010«\u0001J\u000f\u0010¬\u0001\u001a\u00020\u000b¢\u0006\u0005\b¬\u0001\u00106R\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0004\u0010\u00ad\u0001R\u001b\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010\u00ad\u0001R\u001b\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0006\u0010\u00ad\u0001R\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u00ad\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010®\u0001R)\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\f\u0010¯\u0001R%\u0010\u000f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010°\u0001R%\u0010\u0011\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010°\u0001R%\u0010\u0013\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010°\u0001R\u001b\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0014\u0010\u00ad\u0001R\u001d\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\"\u0010±\u0001R\u001b\u0010$\u001a\b\u0012\u0004\u0012\u00020#0 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b$\u0010±\u0001R\u0015\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b)\u0010²\u0001R\u0015\u0010*\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b*\u0010³\u0001R\u0015\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b,\u0010´\u0001R\u0015\u0010-\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b-\u0010³\u0001R&\u0010¶\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0006\b\u0001\u0012\u00020\u00010µ\u00010 8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010±\u0001R\u0018\u0010¸\u0001\u001a\u00030·\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R\u0018\u0010»\u0001\u001a\u00030º\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b»\u0001\u0010¼\u0001R\u0018\u0010¾\u0001\u001a\u00030½\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u0018\u0010Á\u0001\u001a\u00030À\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R\u0018\u0010Ä\u0001\u001a\u00030Ã\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R\u0018\u0010Ç\u0001\u001a\u00030Æ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R\u0018\u0010Ê\u0001\u001a\u00030É\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001R\u001a\u0010Í\u0001\u001a\u00030Ì\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R\u001a\u0010Ï\u0001\u001a\u00030Ì\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÏ\u0001\u0010Î\u0001R\u001a\u0010Ð\u0001\u001a\u00030Ì\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÐ\u0001\u0010Î\u0001¨\u0006Ò\u0001"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/ApiManager;", "", "Lkotlin/Function0;", "", "baseUrl", "baseSiteId", "apiVersion", "language", "Lcom/ovolab/asw/consumer2/network/network/OAuthManager;", "oAuthManager", "Lkotlin/Function2;", "Ll30/j0;", "onFormFetched", "Lkotlin/Function1;", "Lcom/ovolab/asw/consumer2/utils/Credentials;", "onCredentials", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "onUserUpdated", "Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "onTokenChanged", "onInvalidateToken", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lgk0/y;", "onLoginWithCredentials", "onLoginWithSocialCredentials", "Lcom/ovolab/asw/consumer2/network/network/ApiManagerType;", "apiManagerType", "Lkotlin/Function3;", "Lve0/b0;", "Lve0/d0;", "", "onApiCallError", "", "Lcom/google/gson/TypeAdapterFactory;", "applicationTypeAdapters", "Lve0/w;", "customNetworkInterceptors", "Lkotlin/coroutines/Continuation;", "", "requestAppHeaders", "Landroid/content/Context;", "context", "encryptedKey", "", "loggingEnabled", "userAgent", "<init>", "(Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lcom/ovolab/asw/consumer2/network/network/OAuthManager;Lz30/p;Lz30/l;Lz30/l;Lz30/l;Lz30/a;Lz30/l;Lz30/l;Lcom/ovolab/asw/consumer2/network/network/ApiManagerType;Lz30/q;Ljava/util/List;Ljava/util/List;Lz30/q;Landroid/content/Context;Ljava/lang/String;ZLjava/lang/String;)V", "createServices", "(Ljava/lang/String;Ljava/lang/String;)V", "token", "setToken", "(Lcom/ovolab/asw/consumer2/network/model/oauth/Token;)V", "invalidateToken", "()V", "string", "setLanguage", "(Ljava/lang/String;)V", "ignore", "setIgnoreToken", "(Z)V", "Lcom/ovolab/asw/consumer2/network/network/controller/AddressController;", "getAddressController", "()Lcom/ovolab/asw/consumer2/network/network/controller/AddressController;", "Lcom/ovolab/asw/consumer2/network/network/controller/BeautyProfileController;", "getBeautyProfileController", "()Lcom/ovolab/asw/consumer2/network/network/controller/BeautyProfileController;", "Lcom/ovolab/asw/consumer2/network/network/controller/CartController;", "getCartController", "()Lcom/ovolab/asw/consumer2/network/network/controller/CartController;", "Lcom/ovolab/asw/consumer2/network/network/controller/ContactController;", "getContactController", "()Lcom/ovolab/asw/consumer2/network/network/controller/ContactController;", "Lcom/ovolab/asw/consumer2/network/network/controller/CatalogController;", "getCatalogController", "()Lcom/ovolab/asw/consumer2/network/network/controller/CatalogController;", "Lcom/ovolab/asw/consumer2/network/network/controller/CategoriesController;", "getCategoriesController", "()Lcom/ovolab/asw/consumer2/network/network/controller/CategoriesController;", "Lcom/ovolab/asw/consumer2/network/network/controller/CheckoutController;", "getCheckoutController", "()Lcom/ovolab/asw/consumer2/network/network/controller/CheckoutController;", "Lcom/ovolab/asw/consumer2/network/network/controller/ComponentController;", "getComponentController", "()Lcom/ovolab/asw/consumer2/network/network/controller/ComponentController;", "Lcom/ovolab/asw/consumer2/network/network/controller/ConfigurationsController;", "getConfigurationsController", "()Lcom/ovolab/asw/consumer2/network/network/controller/ConfigurationsController;", "Lcom/ovolab/asw/consumer2/network/network/controller/ConsentController;", "getConsentController", "()Lcom/ovolab/asw/consumer2/network/network/controller/ConsentController;", "Lcom/ovolab/asw/consumer2/network/network/controller/DeliveryController;", "getDeliveryController", "()Lcom/ovolab/asw/consumer2/network/network/controller/DeliveryController;", "Lcom/ovolab/asw/consumer2/network/network/controller/ForgottenPasswordController;", "getForgottenPasswordController", "()Lcom/ovolab/asw/consumer2/network/network/controller/ForgottenPasswordController;", "Lcom/ovolab/asw/consumer2/network/network/controller/FormController;", "getFormController", "()Lcom/ovolab/asw/consumer2/network/network/controller/FormController;", "Lcom/ovolab/asw/consumer2/network/network/controller/GenericController;", "getGenericController", "()Lcom/ovolab/asw/consumer2/network/network/controller/GenericController;", "Lcom/ovolab/asw/consumer2/network/network/controller/GenAIController;", "getGenAIController", "()Lcom/ovolab/asw/consumer2/network/network/controller/GenAIController;", "Lcom/ovolab/asw/consumer2/network/network/controller/GenericAuthenticatedController;", "getGenericAuthenticatedController", "()Lcom/ovolab/asw/consumer2/network/network/controller/GenericAuthenticatedController;", "Lcom/ovolab/asw/consumer2/network/network/controller/GiftcardController;", "getGiftcardController", "()Lcom/ovolab/asw/consumer2/network/network/controller/GiftcardController;", "Lcom/ovolab/asw/consumer2/network/network/controller/LoyaltyController;", "getLoyaltyController", "()Lcom/ovolab/asw/consumer2/network/network/controller/LoyaltyController;", "Lcom/ovolab/asw/consumer2/network/network/controller/NotificationPreferenceController;", "getNotificationPreferenceController", "()Lcom/ovolab/asw/consumer2/network/network/controller/NotificationPreferenceController;", "Lcom/ovolab/asw/consumer2/network/network/controller/OrderController;", "getOrderController", "()Lcom/ovolab/asw/consumer2/network/network/controller/OrderController;", "Lcom/ovolab/asw/consumer2/network/network/controller/PageController;", "getPageController", "()Lcom/ovolab/asw/consumer2/network/network/controller/PageController;", "Lcom/ovolab/asw/consumer2/network/network/controller/PaymentDetailsController;", "getPaymentDetailsController", "()Lcom/ovolab/asw/consumer2/network/network/controller/PaymentDetailsController;", "Lcom/ovolab/asw/consumer2/network/network/controller/PostOfficeController;", "getPostOfficeController", "()Lcom/ovolab/asw/consumer2/network/network/controller/PostOfficeController;", "Lcom/ovolab/asw/consumer2/network/network/controller/ProductController;", "getProductController", "()Lcom/ovolab/asw/consumer2/network/network/controller/ProductController;", "Lcom/ovolab/asw/consumer2/network/network/controller/ProductInterestsController;", "getProductInterestsController", "()Lcom/ovolab/asw/consumer2/network/network/controller/ProductInterestsController;", "Lcom/ovolab/asw/consumer2/network/network/controller/PurchasedProductsController;", "getPurchasedProductsController", "()Lcom/ovolab/asw/consumer2/network/network/controller/PurchasedProductsController;", "Lcom/ovolab/asw/consumer2/network/network/controller/RedirectController;", "getRedirectController", "()Lcom/ovolab/asw/consumer2/network/network/controller/RedirectController;", "Lcom/ovolab/asw/consumer2/network/network/controller/StoreController;", "getStoreController", "()Lcom/ovolab/asw/consumer2/network/network/controller/StoreController;", "Lcom/ovolab/asw/consumer2/network/network/controller/SwipeToBuyController;", "getSwipeToBuyController", "()Lcom/ovolab/asw/consumer2/network/network/controller/SwipeToBuyController;", "Lcom/ovolab/asw/consumer2/network/network/controller/MarketplaceController;", "getMarketplaceController", "()Lcom/ovolab/asw/consumer2/network/network/controller/MarketplaceController;", "Lcom/ovolab/asw/consumer2/network/network/controller/EngravingController;", "getEngravingController", "()Lcom/ovolab/asw/consumer2/network/network/controller/EngravingController;", "Lcom/ovolab/asw/consumer2/network/network/controller/UserController;", "getUserController", "()Lcom/ovolab/asw/consumer2/network/network/controller/UserController;", "Lcom/ovolab/asw/consumer2/network/network/controller/WishlistController;", "getWishlistController", "()Lcom/ovolab/asw/consumer2/network/network/controller/WishlistController;", "Lcom/ovolab/asw/consumer2/network/network/controller/PhoneVerificationController;", "getPhoneVerificationController", "()Lcom/ovolab/asw/consumer2/network/network/controller/PhoneVerificationController;", "Lcom/ovolab/asw/consumer2/network/network/controller/ExperianController;", "getExperianController", "()Lcom/ovolab/asw/consumer2/network/network/controller/ExperianController;", "Lcom/ovolab/asw/consumer2/network/network/controller/PromotionsController;", "getPromotionsController", "()Lcom/ovolab/asw/consumer2/network/network/controller/PromotionsController;", "Lcom/ovolab/asw/consumer2/network/network/controller/SocialController;", "getSocialController", "()Lcom/ovolab/asw/consumer2/network/network/controller/SocialController;", "updateServicesConfig", "Lz30/a;", "Lcom/ovolab/asw/consumer2/network/network/OAuthManager;", "Lz30/p;", "Lz30/l;", "Ljava/util/List;", "Landroid/content/Context;", "Ljava/lang/String;", "Z", "Lcom/ovolab/asw/consumer2/network/network/services/Services$ServiceType;", "serviceList", "Lcom/ovolab/asw/consumer2/network/network/auth/AuthenticationHandler;", "authenticationHandler", "Lcom/ovolab/asw/consumer2/network/network/auth/AuthenticationHandler;", "Lcom/ovolab/asw/consumer2/network/network/auth/TokenExpiredNetworkInterceptor;", "tokenExpiredNetworkInterceptor", "Lcom/ovolab/asw/consumer2/network/network/auth/TokenExpiredNetworkInterceptor;", "Lcom/ovolab/asw/consumer2/network/network/auth/TokenInterceptor;", "tokenInterceptor", "Lcom/ovolab/asw/consumer2/network/network/auth/TokenInterceptor;", "Lcom/ovolab/asw/consumer2/network/network/auth/TokenAuthenticator;", "tokenAuthenticator", "Lcom/ovolab/asw/consumer2/network/network/auth/TokenAuthenticator;", "Lcom/ovolab/asw/consumer2/network/network/calls/LanguageInterceptor;", "languageInterceptor", "Lcom/ovolab/asw/consumer2/network/network/calls/LanguageInterceptor;", "Lcom/ovolab/asw/consumer2/network/network/calls/ApiErrorInterceptor;", "apiErrorInterceptor", "Lcom/ovolab/asw/consumer2/network/network/calls/ApiErrorInterceptor;", "Lcom/ovolab/asw/consumer2/network/network/auth/AppHeadersInterceptor;", "appHeadersInterceptor", "Lcom/ovolab/asw/consumer2/network/network/auth/AppHeadersInterceptor;", "Lcom/ovolab/asw/consumer2/network/network/services/ApiContainer;", "apiContainer", "Lcom/ovolab/asw/consumer2/network/network/services/ApiContainer;", "genericContainer", "genericAuthenticatedContainer", "Companion", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ApiManager {
    public static final String HEADER_AUTHORIZATION = "Authorization";
    private ApiContainer apiContainer;
    private final ApiErrorInterceptor apiErrorInterceptor;
    private final z30.a<String> apiVersion;
    private final AppHeadersInterceptor appHeadersInterceptor;
    private final List<TypeAdapterFactory> applicationTypeAdapters;
    private final AuthenticationHandler authenticationHandler;
    private final z30.a<String> baseSiteId;
    private final z30.a<String> baseUrl;
    private final Context context;
    private final List<w> customNetworkInterceptors;
    private final String encryptedKey;
    private ApiContainer genericAuthenticatedContainer;
    private ApiContainer genericContainer;
    private final z30.a<String> language;
    private final LanguageInterceptor languageInterceptor;
    private final boolean loggingEnabled;
    private final OAuthManager oAuthManager;
    private final z30.l<Credentials, j0> onCredentials;
    private final p<String, String, j0> onFormFetched;
    private final z30.a<j0> onInvalidateToken;
    private final z30.l<Token, j0> onTokenChanged;
    private final z30.l<User, j0> onUserUpdated;
    private final List<Services.ServiceType<? extends Object>> serviceList;
    private final TokenAuthenticator tokenAuthenticator;
    private final TokenExpiredNetworkInterceptor tokenExpiredNetworkInterceptor;
    private final TokenInterceptor tokenInterceptor;
    private final String userAgent;

    /* JADX WARN: Multi-variable type inference failed */
    public ApiManager(z30.a<String> baseUrl, z30.a<String> baseSiteId, z30.a<String> apiVersion, z30.a<String> language, OAuthManager oAuthManager, p<? super String, ? super String, j0> pVar, z30.l<? super Credentials, j0> lVar, z30.l<? super User, j0> lVar2, z30.l<? super Token, j0> lVar3, z30.a<j0> onInvalidateToken, z30.l<? super ResponseApi<Token, y<Token>>, j0> lVar4, z30.l<? super ResponseApi<Token, y<Token>>, j0> lVar5, ApiManagerType apiManagerType, q<? super b0, ? super d0, ? super Throwable, j0> qVar, List<? extends TypeAdapterFactory> list, List<? extends w> customNetworkInterceptors, q<? super String, ? super String, ? super Continuation<? super Map<String, String>>, ? extends Object> qVar2, Context context, String encryptedKey, boolean z11, String userAgent) {
        s.i(baseUrl, "baseUrl");
        s.i(baseSiteId, "baseSiteId");
        s.i(apiVersion, "apiVersion");
        s.i(language, "language");
        s.i(oAuthManager, "oAuthManager");
        s.i(onInvalidateToken, "onInvalidateToken");
        s.i(apiManagerType, "apiManagerType");
        s.i(customNetworkInterceptors, "customNetworkInterceptors");
        s.i(context, "context");
        s.i(encryptedKey, "encryptedKey");
        s.i(userAgent, "userAgent");
        this.baseUrl = baseUrl;
        this.baseSiteId = baseSiteId;
        this.apiVersion = apiVersion;
        this.language = language;
        this.oAuthManager = oAuthManager;
        this.onFormFetched = pVar;
        this.onCredentials = lVar;
        this.onUserUpdated = lVar2;
        this.onTokenChanged = lVar3;
        this.onInvalidateToken = onInvalidateToken;
        this.applicationTypeAdapters = list;
        this.customNetworkInterceptors = customNetworkInterceptors;
        this.context = context;
        this.encryptedKey = encryptedKey;
        this.loggingEnabled = z11;
        this.userAgent = userAgent;
        Services services = Services.INSTANCE;
        this.serviceList = u.q(services.getADDRESS_SERVICE(), services.getBEAUTY_PROFILE_SERVICE(), services.getCART_SERVICE(), services.getCATALOG_SERVICE(), services.getCATEGORIES_SERVICE(), services.getCHECKOUT_SERVICE(), services.getCOMPONENT_SERVICE(), services.getCONFIGURATIONS_SERVICE(), services.getCONSENT_SERVICE(), services.getDELIVERY_SERVICE(), services.getENGRAVING_SERVICE(), services.getFORGOTTEN_PASSWORD_SERVICE(), services.getFORM_SERVICE(), services.getGEN_AI_SERVICE(), services.getGENERIC_SERVICE(), services.getGENERIC_AUTHENTICATED_SERVICE(), services.getGIFTCARD_SERVICE(), services.getLOYALTY_SERVICE(), services.getNOTIFICATION_PREFERENCE_SERVICE(), services.getORDER_SERVICE(), services.getPAGE_SERVICE(), services.getPAYMENT_DETAILS_SERVICE(), services.getPOST_OFFICE_SERVICE(), services.getPRODUCT_SERVICE(), services.getPRODUCT_INTERESTS_SERVICE(), services.getPURCHASED_PRODUCTS_SERVICE(), services.getPROMOTIONS_SERVICE(), services.getREDIRECT_SERVICE(), services.getSTORE_SERVICE(), services.getUSER_SERVICE(), services.getWISHLIST_SERVICE(), services.getPHONE_VERIFICATION_SERVICE(), services.getMARKETPLACE_SERVICE(), services.getEXPERIAN_SERVICE(), services.getCONTACT_SERVICE(), services.getSOCIAL_SERVICE());
        AuthenticationHandler authenticationHandler = new AuthenticationHandler(apiManagerType, lVar4, z11, lVar5, new z30.l() { // from class: com.ovolab.asw.consumer2.network.network.a
            @Override // z30.l
            public final Object invoke(Object obj) {
                return ApiManager.authenticationHandler$lambda$0(this.f21452a, (Token) obj);
            }
        });
        this.authenticationHandler = authenticationHandler;
        this.tokenExpiredNetworkInterceptor = new TokenExpiredNetworkInterceptor(oAuthManager, authenticationHandler);
        this.tokenInterceptor = new TokenInterceptor();
        this.tokenAuthenticator = new TokenAuthenticator(oAuthManager, authenticationHandler, qVar2, new z30.l() { // from class: com.ovolab.asw.consumer2.network.network.b
            @Override // z30.l
            public final Object invoke(Object obj) {
                return ApiManager.tokenAuthenticator$lambda$1(this.f21454a, (Token) obj);
            }
        });
        this.languageInterceptor = new LanguageInterceptor();
        this.apiErrorInterceptor = new ApiErrorInterceptor(qVar);
        this.appHeadersInterceptor = new AppHeadersInterceptor(qVar2);
        updateServicesConfig();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 authenticationHandler$lambda$0(ApiManager apiManager, Token token) {
        apiManager.setToken(token);
        return j0.f45804a;
    }

    private final void createServices(String baseUrl, String language) {
        this.languageInterceptor.setLanguage(language);
        ApiFactory apiFactory = ApiFactory.INSTANCE;
        this.apiContainer = apiFactory.createServices(baseUrl, this.serviceList, new z30.l() { // from class: com.ovolab.asw.consumer2.network.network.c
            @Override // z30.l
            public final Object invoke(Object obj) {
                return ApiManager.createServices$lambda$6(this.f21455a, (z.a) obj);
            }
        }, this.applicationTypeAdapters, this.customNetworkInterceptors, this.loggingEnabled);
        this.genericAuthenticatedContainer = apiFactory.createServices(baseUrl, this.serviceList, new z30.l() { // from class: com.ovolab.asw.consumer2.network.network.d
            @Override // z30.l
            public final Object invoke(Object obj) {
                return ApiManager.createServices$lambda$7(this.f21456a, (z.a) obj);
            }
        }, this.applicationTypeAdapters, this.customNetworkInterceptors, this.loggingEnabled);
        this.genericContainer = apiFactory.createServices(baseUrl, this.serviceList, new z30.l() { // from class: com.ovolab.asw.consumer2.network.network.e
            @Override // z30.l
            public final Object invoke(Object obj) {
                return ApiManager.createServices$lambda$8(this.f21457a, (z.a) obj);
            }
        }, this.applicationTypeAdapters, this.customNetworkInterceptors, this.loggingEnabled);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 createServices$lambda$6(ApiManager apiManager, z.a builder) {
        s.i(builder, "builder");
        builder.a(apiManager.tokenInterceptor);
        builder.a(apiManager.languageInterceptor);
        builder.a(apiManager.apiErrorInterceptor);
        builder.a(apiManager.appHeadersInterceptor);
        builder.b(apiManager.tokenAuthenticator);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 createServices$lambda$7(ApiManager apiManager, z.a builder) {
        s.i(builder, "builder");
        builder.a(apiManager.tokenInterceptor);
        builder.a(apiManager.apiErrorInterceptor);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 createServices$lambda$8(ApiManager apiManager, z.a builder) {
        s.i(builder, "builder");
        builder.a(apiManager.apiErrorInterceptor);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 tokenAuthenticator$lambda$1(ApiManager apiManager, Token token) {
        apiManager.setToken(token);
        return j0.f45804a;
    }

    public final AddressController getAddressController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getADDRESS_SERVICE());
        if (obj != null) {
            return new AddressController((AddressService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.AddressService");
    }

    public final BeautyProfileController getBeautyProfileController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getBEAUTY_PROFILE_SERVICE());
        if (obj != null) {
            return new BeautyProfileController((BeautyProfileService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.BeautyProfileService");
    }

    public final CartController getCartController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getCART_SERVICE());
        if (obj != null) {
            return new CartController((CartService) obj, this.context, this.encryptedKey);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.CartService");
    }

    public final CatalogController getCatalogController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getCATALOG_SERVICE());
        if (obj != null) {
            return new CatalogController((CatalogService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.CatalogService");
    }

    public final CategoriesController getCategoriesController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getCATEGORIES_SERVICE());
        if (obj != null) {
            return new CategoriesController((CategoriesService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.CategoriesService");
    }

    public final CheckoutController getCheckoutController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getCHECKOUT_SERVICE());
        if (obj != null) {
            return new CheckoutController((CheckoutService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.CheckoutService");
    }

    public final ComponentController getComponentController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getCOMPONENT_SERVICE());
        if (obj != null) {
            return new ComponentController((ComponentService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.ComponentService");
    }

    public final ConfigurationsController getConfigurationsController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getCONFIGURATIONS_SERVICE());
        if (obj != null) {
            return new ConfigurationsController((ConfigurationsService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.ConfigurationsService");
    }

    public final ConsentController getConsentController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getCONSENT_SERVICE());
        if (obj != null) {
            return new ConsentController((ConsentService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.ConsentService");
    }

    public final ContactController getContactController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getCONTACT_SERVICE());
        if (obj != null) {
            return new ContactController((ContactService) obj, this.context);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.ContactService");
    }

    public final DeliveryController getDeliveryController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getDELIVERY_SERVICE());
        if (obj != null) {
            return new DeliveryController((DeliveryService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.DeliveryService");
    }

    public final EngravingController getEngravingController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getENGRAVING_SERVICE());
        if (obj != null) {
            return new EngravingController((EngravingService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.EngravingService");
    }

    public final ExperianController getExperianController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getEXPERIAN_SERVICE());
        if (obj != null) {
            return new ExperianController((ExperianService) obj, this.baseUrl.invoke());
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.ExperianService");
    }

    public final ForgottenPasswordController getForgottenPasswordController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getFORGOTTEN_PASSWORD_SERVICE());
        if (obj != null) {
            return new ForgottenPasswordController((ForgottenPasswordService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.ForgottenPasswordService");
    }

    public final FormController getFormController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getFORM_SERVICE());
        if (obj != null) {
            return new FormController((FormService) obj, this.onFormFetched);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.FormService");
    }

    public final GenAIController getGenAIController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getGEN_AI_SERVICE());
        if (obj != null) {
            return new GenAIController((GenAIService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.GenAIService");
    }

    public final GenericAuthenticatedController getGenericAuthenticatedController() {
        ApiContainer apiContainer = this.genericAuthenticatedContainer;
        if (apiContainer == null) {
            s.y("genericAuthenticatedContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getGENERIC_AUTHENTICATED_SERVICE());
        if (obj != null) {
            return new GenericAuthenticatedController((GenericAuthenticatedService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.GenericAuthenticatedService");
    }

    public final GenericController getGenericController() {
        ApiContainer apiContainer = this.genericContainer;
        if (apiContainer == null) {
            s.y("genericContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getGENERIC_SERVICE());
        if (obj != null) {
            return new GenericController((GenericService) obj, this.userAgent);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.GenericService");
    }

    public final GiftcardController getGiftcardController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getGIFTCARD_SERVICE());
        if (obj != null) {
            return new GiftcardController((GiftcardService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.GiftcardService");
    }

    public final LoyaltyController getLoyaltyController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getLOYALTY_SERVICE());
        if (obj != null) {
            return new LoyaltyController((LoyaltyService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.LoyaltyService");
    }

    public final MarketplaceController getMarketplaceController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getMARKETPLACE_SERVICE());
        if (obj != null) {
            return new MarketplaceController((MarketplaceService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.MarketplaceService");
    }

    public final NotificationPreferenceController getNotificationPreferenceController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getNOTIFICATION_PREFERENCE_SERVICE());
        if (obj != null) {
            return new NotificationPreferenceController((NotificationPreferenceService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.NotificationPreferenceService");
    }

    public final OrderController getOrderController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getORDER_SERVICE());
        if (obj != null) {
            return new OrderController((OrderService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.OrderService");
    }

    public final PageController getPageController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getPAGE_SERVICE());
        if (obj != null) {
            return new PageController((PageService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.PageService");
    }

    public final PaymentDetailsController getPaymentDetailsController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getPAYMENT_DETAILS_SERVICE());
        if (obj != null) {
            return new PaymentDetailsController((PaymentDetailsService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.PaymentDetailsService");
    }

    public final PhoneVerificationController getPhoneVerificationController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getPHONE_VERIFICATION_SERVICE());
        if (obj != null) {
            return new PhoneVerificationController((PhoneVerificationService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.PhoneVerificationService");
    }

    public final PostOfficeController getPostOfficeController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getPOST_OFFICE_SERVICE());
        if (obj != null) {
            return new PostOfficeController((PostOfficeService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.PostOfficeService");
    }

    public final ProductController getProductController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getPRODUCT_SERVICE());
        if (obj != null) {
            return new ProductController((ProductService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.ProductService");
    }

    public final ProductInterestsController getProductInterestsController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getPRODUCT_INTERESTS_SERVICE());
        if (obj != null) {
            return new ProductInterestsController((ProductInterestsService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.ProductInterestsService");
    }

    public final PromotionsController getPromotionsController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getPROMOTIONS_SERVICE());
        if (obj != null) {
            return new PromotionsController((PromotionsService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.PromotionsService");
    }

    public final PurchasedProductsController getPurchasedProductsController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getPURCHASED_PRODUCTS_SERVICE());
        if (obj != null) {
            return new PurchasedProductsController((PurchasedProductsService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.PurchasedProductsService");
    }

    public final RedirectController getRedirectController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getREDIRECT_SERVICE());
        if (obj != null) {
            return new RedirectController((RedirectService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.RedirectService");
    }

    public final SocialController getSocialController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getSOCIAL_SERVICE());
        if (obj != null) {
            return new SocialController((SocialService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.SocialService");
    }

    public final StoreController getStoreController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getSTORE_SERVICE());
        if (obj != null) {
            return new StoreController((StoreService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.StoreService");
    }

    public final SwipeToBuyController getSwipeToBuyController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getCART_SERVICE());
        if (obj != null) {
            return new SwipeToBuyController((CartService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.CartService");
    }

    public final UserController getUserController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getUSER_SERVICE());
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.UserService");
        }
        return new UserController((UserService) obj, this.onCredentials, this.onUserUpdated, this.onTokenChanged, this.onInvalidateToken, this.oAuthManager);
    }

    public final WishlistController getWishlistController() {
        ApiContainer apiContainer = this.apiContainer;
        if (apiContainer == null) {
            s.y("apiContainer");
            apiContainer = null;
        }
        Object obj = apiContainer.getServices().get(Services.INSTANCE.getWISHLIST_SERVICE());
        if (obj != null) {
            return new WishlistController((WishlistService) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ovolab.asw.consumer2.network.services.WishlistService");
    }

    public final void invalidateToken() {
        TokenInterceptor tokenInterceptor = this.tokenInterceptor;
        Token token = tokenInterceptor.getToken();
        Token token2 = null;
        if (token != null) {
            token.setTokenInvalidated(true);
        } else {
            token = null;
        }
        tokenInterceptor.setToken(token);
        TokenAuthenticator tokenAuthenticator = this.tokenAuthenticator;
        Token token3 = tokenAuthenticator.getToken();
        if (token3 != null) {
            token3.setTokenInvalidated(true);
        } else {
            token3 = null;
        }
        tokenAuthenticator.setToken(token3);
        TokenExpiredNetworkInterceptor tokenExpiredNetworkInterceptor = this.tokenExpiredNetworkInterceptor;
        Token token4 = tokenExpiredNetworkInterceptor.getToken();
        if (token4 != null) {
            token4.setTokenInvalidated(true);
        } else {
            token4 = null;
        }
        tokenExpiredNetworkInterceptor.setToken(token4);
        AuthenticationHandler authenticationHandler = this.authenticationHandler;
        Token token5 = authenticationHandler.getToken();
        if (token5 != null) {
            token5.setTokenInvalidated(true);
            token2 = token5;
        }
        authenticationHandler.setToken(token2);
    }

    public final void setIgnoreToken(boolean ignore) {
        this.tokenInterceptor.setIgnoreToken(ignore);
        this.tokenAuthenticator.setIgnoreToken(ignore);
        this.tokenExpiredNetworkInterceptor.setIgnoreToken(ignore);
    }

    public final void setLanguage(String string) {
        this.languageInterceptor.setLanguage(string);
    }

    public final void setToken(Token token) {
        this.tokenInterceptor.setToken(token);
        this.tokenAuthenticator.setToken(token);
        this.tokenExpiredNetworkInterceptor.setToken(token);
        this.authenticationHandler.setToken(token);
    }

    public final void updateServicesConfig() {
        createServices(this.baseUrl.invoke() + this.apiVersion.invoke() + '/' + this.baseSiteId.invoke() + '/', this.language.invoke());
    }

    public /* synthetic */ ApiManager(z30.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4, OAuthManager oAuthManager, p pVar, z30.l lVar, z30.l lVar2, z30.l lVar3, z30.a aVar5, z30.l lVar4, z30.l lVar5, ApiManagerType apiManagerType, q qVar, List list, List list2, q qVar2, Context context, String str, boolean z11, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, aVar2, aVar3, aVar4, oAuthManager, (i11 & 32) != 0 ? null : pVar, (i11 & 64) != 0 ? null : lVar, (i11 & 128) != 0 ? null : lVar2, (i11 & 256) != 0 ? null : lVar3, aVar5, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : lVar4, (i11 & 2048) != 0 ? null : lVar5, apiManagerType, (i11 & 8192) != 0 ? null : qVar, (i11 & 16384) != 0 ? null : list, (32768 & i11) != 0 ? u.n() : list2, (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? null : qVar2, context, str, z11, str2);
    }
}
