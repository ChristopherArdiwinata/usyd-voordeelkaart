package ie0;

import android.content.Context;
import android.content.res.Resources;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.UserRepository;
import com.ovolab.asw.consumer2.network.model.product.ExtendedAttribute;
import com.ovolab.asw.consumer2.network.model.product.GSESGroup;
import com.ovolab.asw.consumer2.network.model.product.OffersSummary;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.store.MarketShopDetail;
import com.ovolab.asw.consumer2.network.model.user.User;
import da0.APDGroup;
import da0.APDSubSection;
import da0.b;
import f70.e1;
import i70.l0;
import id0.PlpProductUiModel;
import ie0.i0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.C1436q;
import kotlin.C1437r;
import kotlin.C1440u;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l9.LoadStates;
import l9.n0;
import l9.u0;
import l9.w;
import na0.MarketplaceState;
import nl.kruidvat.customer.app.model.gses.GSESGeneralGroupInfo;
import nl.kruidvat.customer.app.model.gses.ProductGSESModel;

/* JADX INFO: compiled from: ProductUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 Z2\u00020\u0001:\u0001HBS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J[\u0010%\u001a\u00020$2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\b\b\u0002\u0010!\u001a\u00020 2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"H\u0004¢\u0006\u0004\b%\u0010&J-\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0(0'2\u0012\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0(0'¢\u0006\u0004\b*\u0010+J\u001b\u0010,\u001a\b\u0012\u0004\u0012\u00020$0'2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b,\u0010-J9\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u001a0'2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a2\u0006\u0010/\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020 ¢\u0006\u0004\b0\u00101J9\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u001a0'2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\"0\u001a2\u0006\u0010/\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020 ¢\u0006\u0004\b2\u00101J>\u0010:\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u00162\b\u00104\u001a\u0004\u0018\u0001032\b\u00106\u001a\u0004\u0018\u0001052\u0006\u00107\u001a\u00020 2\b\u00109\u001a\u0004\u0018\u000108H\u0086@¢\u0006\u0004\b:\u0010;J\u0018\u0010=\u001a\u00020 2\u0006\u0010<\u001a\u00020\u001bH\u0086@¢\u0006\u0004\b=\u0010>JO\u0010F\u001a\u00020A2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010?\u001a\u0002032\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020A0@2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020A0C2\u000e\b\u0002\u0010E\u001a\b\u0012\u0004\u0012\u00020A0C¢\u0006\u0004\bF\u0010GR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010PR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010SR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010TR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR \u0010Y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010XR \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010X¨\u0006["}, d2 = {"Lie0/i0;", "", "Landroid/content/Context;", "context", "Lf70/o0;", "coroutineScope", "Lna0/f;", "cartRepository", "Lna0/l0;", "wishlistRepository", "Lna0/r;", "marketplaceRepository", "Lna0/u;", "notifyProductsRepository", "Lna0/k;", "configurationsRepository", "Lnl/kruidvat/customer/app/core/c;", "urlManager", "Lda0/e;", "approvablePromo", "<init>", "(Landroid/content/Context;Lf70/o0;Lna0/f;Lna0/l0;Lna0/r;Lna0/u;Lna0/k;Lnl/kruidvat/customer/app/core/c;Lda0/e;)V", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "Lna0/h;", "cartState", "", "", "wishlist", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "productInterestCodes", "", "alwaysEnableOfflineNotes", "Lid0/p;", "plpProduct", "Lie0/e0;", "k", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;Lna0/h;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/user/User;Ljava/util/List;ZLid0/p;)Lie0/e0;", "Li70/g;", "Ll9/n0;", "pagingDataFlow", "j", "(Li70/g;)Li70/g;", "g", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;)Li70/g;", "products", "onlyAvailableProducts", "e", "(Ljava/util/List;ZZ)Li70/g;", "h", "", "index", "Lg80/c;", "listId", "isSponsored", "Ljd0/g;", "visualization", "o", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/lang/Integer;Lg80/c;ZLjd0/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "productCode", "n", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "quantity", "Lkotlin/Function1;", "Ll30/j0;", "onQuantityExceeded", "Lkotlin/Function0;", "onQuantityUpdate", "onQuantityUpdateError", "p", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;ILz30/l;Lz30/a;Lz30/a;)V", "a", "Landroid/content/Context;", "b", "Lf70/o0;", "c", "Lna0/f;", "d", "Lna0/l0;", "Lna0/r;", "f", "Lna0/u;", "Lna0/k;", "Lnl/kruidvat/customer/app/core/c;", "i", "Lda0/e;", "Li70/f0;", "Li70/f0;", "wishlistCodes", "l", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class i0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f38130m = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f70.o0 coroutineScope;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final na0.f cartRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final na0.l0 wishlistRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final na0.r marketplaceRepository;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final na0.u notifyProductsRepository;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final na0.k configurationsRepository;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final nl.kruidvat.customer.app.core.c urlManager;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final da0.e approvablePromo;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final i70.f0<List<String>> wishlistCodes;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final i70.f0<List<String>> productInterestCodes;

    /* JADX INFO: renamed from: ie0.i0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ProductUseCase.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\fJ\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\fJ\u001f\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\f¨\u0006\u0018"}, d2 = {"Lie0/i0$a;", "", "<init>", "()V", "", "content", "Lda0/b$c;", "c", "(Ljava/lang/String;)Lda0/b$c;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "k", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;)Lda0/b$c;", "l", "Lda0/b$a;", "h", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;)Lda0/b$a;", "g", "e", "Lna0/s;", "marketplaceState", "d", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;Lna0/s;)Lda0/b$c;", "f", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 i(Product product, InterfaceC3901q interfaceC3901q, int i11) {
            if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                if (C3804c0.m()) {
                    C3804c0.q(2053499544, i11, -1, "nl.kruidvat.customer.app.usecase.ProductUseCase.Companion.getProductGsesInformationAPD.<anonymous> (ProductUseCase.kt:665)");
                }
                rd0.n0.C(product, interfaceC3901q, 0);
                if (C3804c0.m()) {
                    C3804c0.p();
                }
            } else {
                interfaceC3901q.N();
            }
            return l30.j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 j(Product product, InterfaceC3901q interfaceC3901q, int i11) {
            if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                if (C3804c0.m()) {
                    C3804c0.q(-58089381, i11, -1, "nl.kruidvat.customer.app.usecase.ProductUseCase.Companion.getProductGsesInformationAPD.<anonymous> (ProductUseCase.kt:669)");
                }
                rd0.n0.R(product, interfaceC3901q, 0);
                if (C3804c0.m()) {
                    C3804c0.p();
                }
            } else {
                interfaceC3901q.N();
            }
            return l30.j0.f45804a;
        }

        public final b.TextBottomSheetItem c(String content) {
            kotlin.jvm.internal.s.i(content, "content");
            String string = nl.kruidvat.customer.app.core.b.a().getString(nl.kruidvat.voordeelkaart.R.string.pdp_additional_product_details_product_additional_information_section_title);
            kotlin.jvm.internal.s.h(string, "getString(...)");
            return new b.TextBottomSheetItem(string, null, false, nl.kruidvat.customer.app.core.b.a().getString(nl.kruidvat.voordeelkaart.R.string.pdp_additional_product_details_product_additional_information_section_sheet_title), kotlin.collections.u.e(new APDGroup(null, kotlin.collections.u.e(new APDSubSection(null, content, null, 5, null)), 1, null)), null, 38, null);
        }

        public final b.TextBottomSheetItem d(Product product, MarketplaceState marketplaceState) {
            OffersSummary.BestOffer bestOffer;
            String shopId;
            Object next;
            String returnPolicy;
            String deliveryInformation;
            kotlin.jvm.internal.s.i(product, "product");
            kotlin.jvm.internal.s.i(marketplaceState, "marketplaceState");
            OffersSummary offersSummary = product.getOffersSummary();
            if (offersSummary != null && (bestOffer = offersSummary.getBestOffer()) != null && (shopId = bestOffer.getShopId()) != null) {
                Iterator<T> it = marketplaceState.b().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (kotlin.jvm.internal.s.e(((MarketShopDetail) next).getId(), shopId)) {
                        break;
                    }
                }
                MarketShopDetail marketShopDetail = (MarketShopDetail) next;
                if (marketShopDetail != null) {
                    Context contextA = nl.kruidvat.customer.app.core.b.a();
                    String string = contextA.getString(nl.kruidvat.voordeelkaart.R.string.pdp_additional_product_details_order_and_delivery_section_title);
                    kotlin.jvm.internal.s.h(string, "getString(...)");
                    String string2 = contextA.getString(nl.kruidvat.voordeelkaart.R.string.pdp_additional_product_details_order_and_delivery_section_title);
                    List listC = kotlin.collections.u.c();
                    String deliveryInfoLabel = marketShopDetail.getDeliveryInfoLabel();
                    if (deliveryInfoLabel != null && (deliveryInformation = marketShopDetail.getDeliveryInformation()) != null) {
                        listC.add(new APDSubSection(deliveryInfoLabel, deliveryInformation, null, 4, null));
                    }
                    String returnPolicyLabel = marketShopDetail.getReturnPolicyLabel();
                    if (returnPolicyLabel != null && (returnPolicy = marketShopDetail.getReturnPolicy()) != null) {
                        listC.add(new APDSubSection(returnPolicyLabel, returnPolicy, null, 4, null));
                    }
                    l30.j0 j0Var = l30.j0.f45804a;
                    return new b.TextBottomSheetItem(string, null, false, string2, kotlin.collections.u.e(new APDGroup(null, kotlin.collections.u.a(listC), 1, null)), null, 38, null);
                }
            }
            return null;
        }

        public final b.TextBottomSheetItem e(Product product) {
            kotlin.jvm.internal.s.i(product, "product");
            String string = nl.kruidvat.customer.app.core.b.a().getString(nl.kruidvat.voordeelkaart.R.string.pdp_additional_product_details_order_and_delivery_section_title);
            kotlin.jvm.internal.s.h(string, "getString(...)");
            String string2 = nl.kruidvat.customer.app.core.b.a().getString(nl.kruidvat.voordeelkaart.R.string.pdp_additional_product_details_order_and_delivery_section_title);
            String deliveryInfo = product.getDeliveryInfo();
            if (deliveryInfo == null) {
                deliveryInfo = "";
            }
            return new b.TextBottomSheetItem(string, null, false, string2, kotlin.collections.u.e(new APDGroup(null, kotlin.collections.u.e(new APDSubSection(null, deliveryInfo, null, 5, null)), 1, null)), null, 38, null);
        }

        public final b.TextBottomSheetItem f(Product product) {
            kotlin.jvm.internal.s.i(product, "product");
            StringBuilder sb2 = new StringBuilder();
            String digitalInfo = product.getDigitalInfo();
            sb2.append(digitalInfo != null ? x60.r.h1(digitalInfo, "<iframe ", null, 2, null) : null);
            String strC = C1437r.c(C1440u.a(product.getDigitalInfo()));
            String string = nl.kruidvat.customer.app.core.b.a().getString(nl.kruidvat.voordeelkaart.R.string.pdp_additional_product_details_ordering_a_ticket_section_title);
            kotlin.jvm.internal.s.h(string, "getString(...)");
            String digitalInfoTitle = product.getDigitalInfoTitle();
            if (digitalInfoTitle == null) {
                digitalInfoTitle = nl.kruidvat.customer.app.core.b.a().getString(nl.kruidvat.voordeelkaart.R.string.pdp_additional_product_details_ordering_a_ticket_section_title);
                kotlin.jvm.internal.s.h(digitalInfoTitle, "getString(...)");
            }
            return new b.TextBottomSheetItem(string, null, false, digitalInfoTitle, kotlin.collections.u.e(new APDGroup(null, kotlin.collections.u.e(new APDSubSection(null, sb2.toString(), null, 5, null)), 1, null)), strC, 6, null);
        }

        public final b.TextBottomSheetItem g(Product product) {
            String value;
            kotlin.jvm.internal.s.i(product, "product");
            r30.a<da0.m> aVarC = da0.m.c();
            ArrayList<ExtendedAttribute> arrayList = new ArrayList();
            Iterator<da0.m> it = aVarC.iterator();
            while (true) {
                Object obj = null;
                if (!it.hasNext()) {
                    break;
                }
                da0.m next = it.next();
                List<ExtendedAttribute> extendedAttributes = product.getExtendedAttributes();
                if (extendedAttributes != null) {
                    Iterator<T> it2 = extendedAttributes.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        ExtendedAttribute extendedAttribute = (ExtendedAttribute) next2;
                        if (kotlin.jvm.internal.s.e(extendedAttribute.getCode(), next.getCode()) && (value = extendedAttribute.getValue()) != null && !x60.r.q0(value)) {
                            obj = next2;
                            break;
                        }
                    }
                    obj = (ExtendedAttribute) obj;
                }
                if (obj != null) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            String string = nl.kruidvat.customer.app.core.b.a().getString(nl.kruidvat.voordeelkaart.R.string.pdp_additional_product_details_additional_information_section_title);
            kotlin.jvm.internal.s.h(string, "getString(...)");
            String string2 = nl.kruidvat.customer.app.core.b.a().getString(nl.kruidvat.voordeelkaart.R.string.pdp_additional_product_details_additional_information_section_title);
            ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(arrayList, 10));
            for (ExtendedAttribute extendedAttribute2 : arrayList) {
                String string3 = nl.kruidvat.customer.app.core.b.a().getString(nl.kruidvat.customer.app.core.b.a().getResources().getIdentifier("pdp_additional_product_details_additional_information_" + extendedAttribute2.getCode() + "_title", "string", nl.kruidvat.customer.app.core.b.a().getPackageName()));
                String value2 = extendedAttribute2.getValue();
                kotlin.jvm.internal.s.f(value2);
                arrayList2.add(new APDGroup(null, kotlin.collections.u.e(new APDSubSection(string3, value2, null, 4, null)), 1, null));
            }
            return new b.TextBottomSheetItem(string, null, false, string2, arrayList2, null, 38, null);
        }

        public final b.BottomSheetItem h(final Product product) {
            ProductGSESModel productGSESModelF;
            GSESGeneralGroupInfo generalGroup;
            kotlin.jvm.internal.s.i(product, "product");
            String string = nl.kruidvat.customer.app.core.b.a().getString(nl.kruidvat.voordeelkaart.R.string.pdp_additional_product_details_product_gses_information_section_title);
            kotlin.jvm.internal.s.h(string, "getString(...)");
            String string2 = nl.kruidvat.customer.app.core.b.a().getString(nl.kruidvat.voordeelkaart.R.string.pdp_additional_product_details_product_gses_information_section_title);
            List<GSESGroup> gsesGroups = product.getGsesGroups();
            return new b.BottomSheetItem(string, h4.m.c(2053499544, true, new z30.p() { // from class: ie0.g0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return i0.Companion.i(product, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }), ((gsesGroups == null || (productGSESModelF = nl.kruidvat.customer.app.model.gses.a.f(gsesGroups)) == null || (generalGroup = productGSESModelF.getGeneralGroup()) == null) ? null : generalGroup.getGsesProductImpactRating()) != null, string2, h4.m.c(-58089381, true, new z30.p() { // from class: ie0.h0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return i0.Companion.j(product, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }));
        }

        public final b.TextBottomSheetItem k(Product product) {
            kotlin.jvm.internal.s.i(product, "product");
            StringBuilder sb2 = new StringBuilder();
            String strF = C1436q.f(product);
            if (strF != null && !x60.r.q0(strF)) {
                sb2.append(C1436q.f(product));
                sb2.append("<br /><br />");
            }
            String description = product.getDescription();
            if (description != null && !x60.r.q0(description)) {
                sb2.append(product.getDescription());
                sb2.append("<br /><br />");
            }
            String ean = product.getEan();
            if (ean != null && !x60.r.q0(ean)) {
                sb2.append("<b>" + nl.kruidvat.customer.app.core.b.a().getString(nl.kruidvat.voordeelkaart.R.string.pdp_additional_product_details_ean_code_title) + "</b><br />");
                sb2.append(product.getEan());
                sb2.append("<br /><br />");
            }
            String strI = C1436q.i(product);
            if (strI != null && !x60.r.q0(strI)) {
                sb2.append("<b>" + nl.kruidvat.customer.app.core.b.a().getString(nl.kruidvat.voordeelkaart.R.string.pdp_additional_product_details_target_consumer_age_title) + "</b><br />");
                sb2.append(C1436q.i(product));
                sb2.append("<br /><br />");
            }
            List<l30.s<String, String>> listD = C1436q.d(product);
            if (listD != null) {
                int i11 = 0;
                for (Object obj : listD) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        kotlin.collections.u.x();
                    }
                    l30.s sVar = (l30.s) obj;
                    sb2.append("<b>" + sVar.c() + "</b><br />");
                    sb2.append((String) sVar.d());
                    if (kotlin.collections.u.p(listD) != i11) {
                        sb2.append("<br /><br />");
                    }
                    i11 = i12;
                }
            }
            String string = nl.kruidvat.customer.app.core.b.a().getString(nl.kruidvat.voordeelkaart.R.string.pdp_additional_product_details_product_information_section_title);
            kotlin.jvm.internal.s.h(string, "getString(...)");
            return new b.TextBottomSheetItem(string, null, false, nl.kruidvat.customer.app.core.b.a().getString(nl.kruidvat.voordeelkaart.R.string.pdp_additional_product_details_product_information_section_title), kotlin.collections.u.e(new APDGroup(null, kotlin.collections.u.e(new APDSubSection(null, sb2.toString(), null, 5, null)), 1, null)), null, 38, null);
        }

        public final b.TextBottomSheetItem l(Product product) {
            ArrayList arrayList;
            APDGroup aPDGroup;
            String string;
            String lowerCase;
            String value;
            kotlin.jvm.internal.s.i(product, "product");
            nl.kruidvat.customer.app.core.b.a().getString(nl.kruidvat.voordeelkaart.R.string.pdp_additional_product_details_product_label_information_section_description);
            r30.a<da0.o> aVarD = da0.o.d();
            ArrayList arrayList2 = new ArrayList();
            for (da0.o oVar : aVarD) {
                List<da0.n> listB = oVar.b();
                ArrayList arrayList3 = new ArrayList(kotlin.collections.u.y(listB, 10));
                Iterator<T> it = listB.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((da0.n) it.next()).getCode());
                }
                List<ExtendedAttribute> extendedAttributes = product.getExtendedAttributes();
                String string2 = "";
                if (extendedAttributes != null) {
                    ArrayList<ExtendedAttribute> arrayList4 = new ArrayList();
                    for (Object obj : extendedAttributes) {
                        ExtendedAttribute extendedAttribute = (ExtendedAttribute) obj;
                        if (kotlin.collections.u.h0(arrayList3, extendedAttribute.getCode()) && (value = extendedAttribute.getValue()) != null && !x60.r.q0(value)) {
                            arrayList4.add(obj);
                        }
                    }
                    arrayList = new ArrayList(kotlin.collections.u.y(arrayList4, 10));
                    for (ExtendedAttribute extendedAttribute2 : arrayList4) {
                        try {
                            Context contextA = nl.kruidvat.customer.app.core.b.a();
                            Resources resources = nl.kruidvat.customer.app.core.b.a().getResources();
                            String code = extendedAttribute2.getCode();
                            if (code != null) {
                                lowerCase = code.toLowerCase(Locale.ROOT);
                                kotlin.jvm.internal.s.h(lowerCase, "toLowerCase(...)");
                            } else {
                                lowerCase = null;
                            }
                            string = contextA.getString(resources.getIdentifier("pdp_additional_product_details_product_label_information_attribute_" + lowerCase + "_title", "string", nl.kruidvat.customer.app.core.b.a().getPackageName()));
                        } catch (Throwable unused) {
                            string = "";
                        }
                        String value2 = extendedAttribute2.getValue();
                        kotlin.jvm.internal.s.f(value2);
                        arrayList.add(new APDSubSection(string, value2, null, 4, null));
                    }
                } else {
                    arrayList = null;
                }
                if (arrayList == null || arrayList.isEmpty()) {
                    aPDGroup = null;
                } else {
                    try {
                        Context contextA2 = nl.kruidvat.customer.app.core.b.a();
                        Resources resources2 = nl.kruidvat.customer.app.core.b.a().getResources();
                        String lowerCase2 = oVar.getCode().toLowerCase(Locale.ROOT);
                        kotlin.jvm.internal.s.h(lowerCase2, "toLowerCase(...)");
                        string2 = contextA2.getString(resources2.getIdentifier("pdp_additional_product_details_product_label_information_group_" + lowerCase2 + "_title", "string", nl.kruidvat.customer.app.core.b.a().getPackageName()));
                    } catch (Throwable unused2) {
                    }
                    aPDGroup = new APDGroup(string2, arrayList);
                }
                if (aPDGroup != null) {
                    arrayList2.add(aPDGroup);
                }
            }
            String string3 = nl.kruidvat.customer.app.core.b.a().getString(nl.kruidvat.voordeelkaart.R.string.pdp_additional_product_details_product_label_information_section_title);
            kotlin.jvm.internal.s.h(string3, "getString(...)");
            String string4 = nl.kruidvat.customer.app.core.b.a().getString(nl.kruidvat.voordeelkaart.R.string.pdp_additional_product_details_product_label_information_section_title);
            List listT = kotlin.collections.u.t(new APDGroup(null, kotlin.collections.u.e(new APDSubSection(null, nl.kruidvat.customer.app.core.b.a().getString(nl.kruidvat.voordeelkaart.R.string.pdp_additional_product_details_product_label_information_section_description), null, 5, null)), 1, null));
            listT.addAll(arrayList2);
            l30.j0 j0Var = l30.j0.f45804a;
            return new b.TextBottomSheetItem(string3, null, false, string4, listT, null, 38, null);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ProductUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.ProductUseCase$createMultipleUiStateFlow$1", f = "ProductUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "", "", "wishlist", "productInterestCodes", "Lna0/h;", "cartState", "Lie0/e0;", "<anonymous>", "(Lcom/ovolab/asw/consumer2/network/model/user/User;Ljava/util/List;Ljava/util/List;Lna0/h;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.s<User, List<? extends String>, List<? extends String>, na0.h, Continuation<? super List<? extends ProductUiState>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f38142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f38143b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f38144c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f38145d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f38146e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ List<Product> f38147f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f38148g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ i0 f38149h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f38150i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(List<Product> list, boolean z11, i0 i0Var, boolean z12, Continuation<? super b> continuation) {
            super(5, continuation);
            this.f38147f = list;
            this.f38148g = z11;
            this.f38149h = i0Var;
            this.f38150i = z12;
        }

        @Override // z30.s
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object y(User user, List<String> list, List<String> list2, na0.h hVar, Continuation<? super List<ProductUiState>> continuation) {
            b bVar = new b(this.f38147f, this.f38148g, this.f38149h, this.f38150i, continuation);
            bVar.f38143b = user;
            bVar.f38144c = list;
            bVar.f38145d = list2;
            bVar.f38146e = hVar;
            return bVar.invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = r12.f38143b
                r5 = r0
                com.ovolab.asw.consumer2.network.model.user.User r5 = (com.ovolab.asw.consumer2.network.model.user.User) r5
                java.lang.Object r0 = r12.f38144c
                r4 = r0
                java.util.List r4 = (java.util.List) r4
                java.lang.Object r0 = r12.f38145d
                r6 = r0
                java.util.List r6 = (java.util.List) r6
                java.lang.Object r0 = r12.f38146e
                r3 = r0
                na0.h r3 = (na0.h) r3
                q30.b.f()
                int r0 = r12.f38142a
                if (r0 != 0) goto L62
                l30.v.b(r13)
                java.util.List<com.ovolab.asw.consumer2.network.model.product.Product> r13 = r12.f38147f
                boolean r0 = r12.f38148g
                ie0.i0 r1 = r12.f38149h
                boolean r7 = r12.f38150i
                java.util.ArrayList r11 = new java.util.ArrayList
                r11.<init>()
                java.util.Iterator r13 = r13.iterator()
            L2f:
                boolean r2 = r13.hasNext()
                if (r2 == 0) goto L61
                java.lang.Object r2 = r13.next()
                com.ovolab.asw.consumer2.network.model.product.Product r2 = (com.ovolab.asw.consumer2.network.model.product.Product) r2
                if (r0 == 0) goto L53
                boolean r8 = com.ovolab.asw.consumer2.network.extension.product.ProductExtKt.isOutOfStock(r2)
                r9 = 0
                if (r8 != 0) goto L5b
                com.ovolab.asw.consumer2.network.model.Price r8 = r2.getPrice()
                if (r8 == 0) goto L4f
                java.lang.Double r8 = r8.getValue()
                goto L50
            L4f:
                r8 = r9
            L50:
                if (r8 != 0) goto L53
                goto L5b
            L53:
                r9 = 64
                r10 = 0
                r8 = 0
                ie0.e0 r9 = ie0.i0.l(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            L5b:
                if (r9 == 0) goto L2f
                r11.add(r9)
                goto L2f
            L61:
                return r11
            L62:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            */
            throw new UnsupportedOperationException("Method not decompiled: ie0.i0.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: ProductUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.ProductUseCase$createSingleUiStateFlow$1", f = "ProductUseCase.kt", l = {283}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u000b\u001a\u00020\n2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\n¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"", "", "wishlist", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "productInterestCodes", "Lna0/h;", "cartState", "Lna0/s;", "marketplaceState", "Lie0/e0;", "<anonymous>", "(Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/user/User;Ljava/util/List;Lna0/h;Lna0/s;)Lie0/e0;"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.t<List<? extends String>, User, List<? extends String>, na0.h, MarketplaceState, Continuation<? super ProductUiState>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f38151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f38152b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f38153c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f38154d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f38155e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f38156f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Product f38158h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Product product, Continuation<? super c> continuation) {
            super(6, continuation);
            this.f38158h = product;
        }

        @Override // z30.t
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object j(List<String> list, User user, List<String> list2, na0.h hVar, MarketplaceState marketplaceState, Continuation<? super ProductUiState> continuation) {
            c cVar = i0.this.new c(this.f38158h, continuation);
            cVar.f38152b = list;
            cVar.f38153c = user;
            cVar.f38154d = list2;
            cVar.f38155e = hVar;
            cVar.f38156f = marketplaceState;
            return cVar.invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objA;
            List listQ;
            List listA;
            List listN;
            String uspMessage1;
            List list = (List) this.f38152b;
            User user = (User) this.f38153c;
            List list2 = (List) this.f38154d;
            na0.h hVar = (na0.h) this.f38155e;
            MarketplaceState marketplaceState = (MarketplaceState) this.f38156f;
            Object objF = q30.b.f();
            int i11 = this.f38151a;
            if (i11 == 0) {
                l30.v.b(obj);
                na0.k kVar = i0.this.configurationsRepository;
                aa0.a aVar = aa0.a.GSESEnabledHybrisKey;
                this.f38152b = list;
                this.f38153c = user;
                this.f38154d = list2;
                this.f38155e = hVar;
                this.f38156f = marketplaceState;
                this.f38151a = 1;
                objA = kVar.a(aVar, this);
                if (objA == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                objA = obj;
            }
            b.BottomSheetItem bottomSheetItemH = Boolean.parseBoolean((String) objA) ? i0.INSTANCE.h(this.f38158h) : null;
            if (kotlin.jvm.internal.s.e(this.f38158h.getHomeDeliveryOnly(), kotlin.coroutines.jvm.internal.b.a(true))) {
                listQ = kotlin.collections.u.q(da0.s.PDP_NEXT_DAY_DELIVERY, da0.s.PDP_FREE_SHIPPING_THRESHOLD, da0.s.PDP_FREE_RETURN, da0.s.PDP_GRATIS_POINTS);
            } else if (kotlin.jvm.internal.s.e(this.f38158h.getDigitalProduct(), kotlin.coroutines.jvm.internal.b.a(true))) {
                listQ = kotlin.collections.u.q(da0.s.PDP_3_HOURS_TICKET_DELIVERY, da0.s.PDP_GRATIS_POINTS);
            } else if (kotlin.jvm.internal.s.e(this.f38158h.isLoyaltyProduct(), kotlin.coroutines.jvm.internal.b.a(true))) {
                listQ = kotlin.collections.u.q(da0.s.PDP_REDEEM_LOYALTY_POINTS, da0.s.PDP_GRATIS_POINTS);
            } else if (kotlin.jvm.internal.s.e(this.f38158h.getPharmacy(), kotlin.coroutines.jvm.internal.b.a(true))) {
                listQ = kotlin.collections.u.q(da0.s.PDP_NEXT_DAY_DELIVERY, da0.s.PDP_STORE_PICKUP, da0.s.PDP_FREE_SHIPPING_THRESHOLD, da0.s.PDP_FREE_RETURN);
            } else if (kotlin.jvm.internal.s.e(this.f38158h.getMarketplaceProduct(), kotlin.coroutines.jvm.internal.b.a(true))) {
                String uspMessage12 = this.f38158h.getUspMessage1();
                listQ = (uspMessage12 == null || x60.r.q0(uspMessage12)) ? kotlin.collections.u.q(da0.s.PDP_MARKETPLACE_FREE_SHIPPING_THRESHOLD, da0.s.PDP_MARKETPLACE_FREE_RETURN, da0.s.PDP_GRATIS_POINTS) : kotlin.collections.u.q(da0.s.USP_PLACEHOLDER, da0.s.PDP_MARKETPLACE_FREE_SHIPPING_THRESHOLD, da0.s.PDP_MARKETPLACE_FREE_RETURN, da0.s.PDP_GRATIS_POINTS);
            } else {
                listQ = kotlin.collections.u.q(da0.s.PDP_NEXT_DAY_DELIVERY, da0.s.PDP_STORE_PICKUP, da0.s.PDP_FREE_SHIPPING_THRESHOLD, da0.s.PDP_FREE_RETURN, da0.s.PDP_GRATIS_POINTS);
            }
            List list3 = listQ;
            if (kotlin.jvm.internal.s.e(this.f38158h.getPharmacy(), kotlin.coroutines.jvm.internal.b.a(true))) {
                Companion companion = i0.INSTANCE;
                listA = kotlin.collections.u.q(companion.k(this.f38158h), companion.l(this.f38158h), bottomSheetItemH, companion.e(this.f38158h));
            } else if (kotlin.jvm.internal.s.e(this.f38158h.getDigitalProduct(), kotlin.coroutines.jvm.internal.b.a(true))) {
                Companion companion2 = i0.INSTANCE;
                listA = kotlin.collections.u.q(companion2.k(this.f38158h), companion2.l(this.f38158h), companion2.f(this.f38158h));
            } else if (kotlin.jvm.internal.s.e(this.f38158h.isLoyaltyProduct(), kotlin.coroutines.jvm.internal.b.a(true))) {
                Companion companion3 = i0.INSTANCE;
                listA = kotlin.collections.u.q(companion3.k(this.f38158h), companion3.e(this.f38158h));
            } else if (kotlin.jvm.internal.s.e(this.f38158h.getMarketplaceProduct(), kotlin.coroutines.jvm.internal.b.a(true))) {
                Product product = this.f38158h;
                i0 i0Var = i0.this;
                List listC = kotlin.collections.u.c();
                Companion companion4 = i0.INSTANCE;
                listC.add(companion4.k(product));
                String labelDescription = product.getLabelDescription();
                if (labelDescription != null) {
                    String str = aa0.f.f1293a.d() ? labelDescription : null;
                    if (str != null) {
                        kotlin.coroutines.jvm.internal.b.a(listC.add(companion4.c(str)));
                    }
                }
                b.TextBottomSheetItem textBottomSheetItemD = companion4.d(product, marketplaceState);
                if (textBottomSheetItemD != null) {
                    kotlin.coroutines.jvm.internal.b.a(listC.add(textBottomSheetItemD));
                } else {
                    i0Var.marketplaceRepository.e(product);
                }
                listA = kotlin.collections.u.a(listC);
            } else {
                Companion companion5 = i0.INSTANCE;
                List listT = kotlin.collections.u.t(companion5.k(this.f38158h), companion5.l(this.f38158h), new b.TextBottomSheetItem(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2, null, false, "placeholder", null, null, 54, null), bottomSheetItemH, companion5.e(this.f38158h));
                b.TextBottomSheetItem textBottomSheetItemG = companion5.g(this.f38158h);
                if (textBottomSheetItemG != null) {
                    listT.set(2, textBottomSheetItemG);
                } else {
                    listT.remove(2);
                }
                listA = listT;
            }
            List listP0 = kotlin.collections.u.p0(listA);
            ProductUiState productUiStateL = i0.l(i0.this, this.f38158h, hVar, list, user, list2, false, null, 96, null);
            if (!kotlin.jvm.internal.s.e(this.f38158h.getMarketplaceProduct(), kotlin.coroutines.jvm.internal.b.a(true)) || (uspMessage1 = this.f38158h.getUspMessage1()) == null || x60.r.q0(uspMessage1)) {
                listN = kotlin.collections.u.n();
            } else {
                String uspMessage13 = this.f38158h.getUspMessage1();
                kotlin.jvm.internal.s.f(uspMessage13);
                if (uspMessage13.length() > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    String strValueOf = String.valueOf(uspMessage13.charAt(0));
                    kotlin.jvm.internal.s.g(strValueOf, "null cannot be cast to non-null type java.lang.String");
                    String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                    kotlin.jvm.internal.s.h(upperCase, "toUpperCase(...)");
                    sb2.append((Object) upperCase);
                    String strSubstring = uspMessage13.substring(1);
                    kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
                    sb2.append(strSubstring);
                    uspMessage13 = sb2.toString();
                }
                listN = kotlin.collections.u.e(new l30.s(uspMessage13, kotlin.coroutines.jvm.internal.b.d(nl.kruidvat.voordeelkaart.R.drawable.ic_home)));
            }
            return ProductUiState.b(productUiStateL, null, 0, null, 0, null, false, false, false, false, 0, null, false, null, null, null, null, null, false, null, false, null, list3, listN, listP0, null, 18874367, null);
        }
    }

    /* JADX INFO: compiled from: ProductUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.ProductUseCase$createSponsoredUiStateFlow$1", f = "ProductUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "", "", "wishlist", "productInterestCodes", "Lna0/h;", "cartState", "Lie0/e0;", "<anonymous>", "(Lcom/ovolab/asw/consumer2/network/model/user/User;Ljava/util/List;Ljava/util/List;Lna0/h;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.s<User, List<? extends String>, List<? extends String>, na0.h, Continuation<? super List<? extends ProductUiState>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f38159a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f38160b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f38161c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f38162d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f38163e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ List<PlpProductUiModel> f38164f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f38165g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ i0 f38166h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f38167i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(List<PlpProductUiModel> list, boolean z11, i0 i0Var, boolean z12, Continuation<? super d> continuation) {
            super(5, continuation);
            this.f38164f = list;
            this.f38165g = z11;
            this.f38166h = i0Var;
            this.f38167i = z12;
        }

        @Override // z30.s
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object y(User user, List<String> list, List<String> list2, na0.h hVar, Continuation<? super List<ProductUiState>> continuation) {
            d dVar = new d(this.f38164f, this.f38165g, this.f38166h, this.f38167i, continuation);
            dVar.f38160b = user;
            dVar.f38161c = list;
            dVar.f38162d = list2;
            dVar.f38163e = hVar;
            return dVar.invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0058  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = r12.f38160b
                r5 = r0
                com.ovolab.asw.consumer2.network.model.user.User r5 = (com.ovolab.asw.consumer2.network.model.user.User) r5
                java.lang.Object r0 = r12.f38161c
                r4 = r0
                java.util.List r4 = (java.util.List) r4
                java.lang.Object r0 = r12.f38162d
                r6 = r0
                java.util.List r6 = (java.util.List) r6
                java.lang.Object r0 = r12.f38163e
                r3 = r0
                na0.h r3 = (na0.h) r3
                q30.b.f()
                int r0 = r12.f38159a
                if (r0 != 0) goto L63
                l30.v.b(r13)
                java.util.List<id0.p> r13 = r12.f38164f
                boolean r0 = r12.f38165g
                ie0.i0 r1 = r12.f38166h
                boolean r7 = r12.f38167i
                java.util.ArrayList r9 = new java.util.ArrayList
                r9.<init>()
                java.util.Iterator r13 = r13.iterator()
            L2f:
                boolean r2 = r13.hasNext()
                if (r2 == 0) goto L62
                java.lang.Object r2 = r13.next()
                r8 = r2
                id0.p r8 = (id0.PlpProductUiModel) r8
                com.ovolab.asw.consumer2.network.model.product.Product r2 = r8.getProduct()
                if (r0 == 0) goto L58
                boolean r10 = com.ovolab.asw.consumer2.network.extension.product.ProductExtKt.isOutOfStock(r2)
                r11 = 0
                if (r10 != 0) goto L5c
                com.ovolab.asw.consumer2.network.model.Price r10 = r2.getPrice()
                if (r10 == 0) goto L54
                java.lang.Double r10 = r10.getValue()
                goto L55
            L54:
                r10 = r11
            L55:
                if (r10 != 0) goto L58
                goto L5c
            L58:
                ie0.e0 r11 = r1.k(r2, r3, r4, r5, r6, r7, r8)
            L5c:
                if (r11 == 0) goto L2f
                r9.add(r11)
                goto L2f
            L62:
                return r9
            L63:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            */
            throw new UnsupportedOperationException("Method not decompiled: ie0.i0.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: ProductUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.ProductUseCase$createUiStatePagingDataFlow$1", f = "ProductUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\n\u001a\u00020\tH\n¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Ll9/n0;", "Lid0/p;", "pagingData", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "", "", "wishlist", "productInterestCodes", "Lna0/h;", "cartState", "Lie0/e0;", "<anonymous>", "(Ll9/n0;Lcom/ovolab/asw/consumer2/network/model/user/User;Ljava/util/List;Ljava/util/List;Lna0/h;)Ll9/n0;"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.t<l9.n0<PlpProductUiModel>, User, List<? extends String>, List<? extends String>, na0.h, Continuation<? super l9.n0<ProductUiState>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f38168a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f38169b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f38170c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f38171d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f38172e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f38173f;

        /* JADX INFO: compiled from: ProductUseCase.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.ProductUseCase$createUiStatePagingDataFlow$1$1", f = "ProductUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lid0/p;", "plpProduct", "Lie0/e0;", "<anonymous>", "(Lid0/p;)Lie0/e0;"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<PlpProductUiModel, Continuation<? super ProductUiState>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f38175a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f38176b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ i0 f38177c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ na0.h f38178d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ List<String> f38179e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ User f38180f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ List<String> f38181g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(i0 i0Var, na0.h hVar, List<String> list, User user, List<String> list2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f38177c = i0Var;
                this.f38178d = hVar;
                this.f38179e = list;
                this.f38180f = user;
                this.f38181g = list2;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(PlpProductUiModel plpProductUiModel, Continuation<? super ProductUiState> continuation) {
                return ((a) create(plpProductUiModel, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f38177c, this.f38178d, this.f38179e, this.f38180f, this.f38181g, continuation);
                aVar.f38176b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                PlpProductUiModel plpProductUiModel = (PlpProductUiModel) this.f38176b;
                q30.b.f();
                if (this.f38175a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                return i0.l(this.f38177c, plpProductUiModel.getProduct(), this.f38178d, this.f38179e, this.f38180f, this.f38181g, false, plpProductUiModel, 32, null);
            }
        }

        e(Continuation<? super e> continuation) {
            super(6, continuation);
        }

        @Override // z30.t
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object j(l9.n0<PlpProductUiModel> n0Var, User user, List<String> list, List<String> list2, na0.h hVar, Continuation<? super l9.n0<ProductUiState>> continuation) {
            e eVar = i0.this.new e(continuation);
            eVar.f38169b = n0Var;
            eVar.f38170c = user;
            eVar.f38171d = list;
            eVar.f38172e = list2;
            eVar.f38173f = hVar;
            return eVar.invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            l9.n0 n0Var = (l9.n0) this.f38169b;
            User user = (User) this.f38170c;
            List list = (List) this.f38171d;
            List list2 = (List) this.f38172e;
            na0.h hVar = (na0.h) this.f38173f;
            q30.b.f();
            if (this.f38168a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            return u0.a(n0Var, new a(i0.this, hVar, list, user, list2, null));
        }
    }

    /* JADX INFO: compiled from: ProductUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.ProductUseCase$createUiStatePagingDataFlow$2", f = "ProductUseCase.kt", l = {261}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Li70/h;", "Ll9/n0;", "Lie0/e0;", "Ll30/j0;", "<anonymous>", "(Li70/h;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.p<i70.h<? super l9.n0<ProductUiState>>, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f38182a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f38183b;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(continuation);
            fVar.f38183b = obj;
            return fVar;
        }

        @Override // z30.p
        public final Object invoke(i70.h<? super l9.n0<ProductUiState>> hVar, Continuation<? super l30.j0> continuation) {
            return ((f) create(hVar, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            i70.h hVar = (i70.h) this.f38183b;
            Object objF = q30.b.f();
            int i11 = this.f38182a;
            if (i11 == 0) {
                l30.v.b(obj);
                n0.Companion companion = l9.n0.INSTANCE;
                w.Loading loading = w.Loading.f46993b;
                l9.n0 n0VarD = n0.Companion.d(companion, new LoadStates(loading, loading, loading), null, 2, null);
                this.f38183b = kotlin.coroutines.jvm.internal.l.a(hVar);
                this.f38182a = 1;
                if (hVar.emit(n0VarD, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g implements i70.g<List<? extends String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i70.g f38184a;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i70.h f38185a;

            /* JADX INFO: renamed from: ie0.i0$g$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.ProductUseCase$special$$inlined$mapNotNull$1$2", f = "ProductUseCase.kt", l = {R.styleable.AppCompatTheme_dropDownListViewStyle}, m = "emit", v = 1)
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C0543a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f38186a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f38187b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f38188c;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                Object f38190e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                Object f38191f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                Object f38192g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                Object f38193h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                int f38194i;

                public C0543a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f38186a = obj;
                    this.f38187b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(i70.h hVar) {
                this.f38185a = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // i70.h
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof ie0.i0.g.a.C0543a
                    if (r0 == 0) goto L13
                    r0 = r8
                    ie0.i0$g$a$a r0 = (ie0.i0.g.a.C0543a) r0
                    int r1 = r0.f38187b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f38187b = r1
                    goto L18
                L13:
                    ie0.i0$g$a$a r0 = new ie0.i0$g$a$a
                    r0.<init>(r8)
                L18:
                    java.lang.Object r8 = r0.f38186a
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f38187b
                    r3 = 1
                    if (r2 == 0) goto L3e
                    if (r2 != r3) goto L36
                    java.lang.Object r7 = r0.f38193h
                    java.util.List r7 = (java.util.List) r7
                    java.lang.Object r7 = r0.f38192g
                    i70.h r7 = (i70.h) r7
                    java.lang.Object r7 = r0.f38190e
                    ie0.i0$g$a$a r7 = (ie0.i0.g.a.C0543a) r7
                    l30.v.b(r8)
                    goto La9
                L36:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L3e:
                    l30.v.b(r8)
                    i70.h r8 = r6.f38185a
                    r2 = r7
                    na0.n0 r2 = (na0.WishlistState) r2
                    com.ovolab.asw.consumer2.network.model.wishlist.Wishlist r2 = r2.getWishlist()
                    if (r2 == 0) goto L79
                    java.util.List r2 = r2.getEntries()
                    if (r2 == 0) goto L79
                    java.util.ArrayList r4 = new java.util.ArrayList
                    r4.<init>()
                    java.util.Iterator r2 = r2.iterator()
                L5b:
                    boolean r5 = r2.hasNext()
                    if (r5 == 0) goto L7d
                    java.lang.Object r5 = r2.next()
                    com.ovolab.asw.consumer2.network.model.wishlist.WishListEntry r5 = (com.ovolab.asw.consumer2.network.model.wishlist.WishListEntry) r5
                    com.ovolab.asw.consumer2.network.model.product.Product r5 = r5.getProduct()
                    if (r5 == 0) goto L72
                    java.lang.String r5 = r5.getCode()
                    goto L73
                L72:
                    r5 = 0
                L73:
                    if (r5 == 0) goto L5b
                    r4.add(r5)
                    goto L5b
                L79:
                    java.util.List r4 = kotlin.collections.u.n()
                L7d:
                    if (r4 == 0) goto La9
                    java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r7)
                    r0.f38188c = r2
                    java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r0)
                    r0.f38190e = r2
                    java.lang.Object r7 = kotlin.coroutines.jvm.internal.l.a(r7)
                    r0.f38191f = r7
                    java.lang.Object r7 = kotlin.coroutines.jvm.internal.l.a(r8)
                    r0.f38192g = r7
                    java.lang.Object r7 = kotlin.coroutines.jvm.internal.l.a(r4)
                    r0.f38193h = r7
                    r7 = 0
                    r0.f38194i = r7
                    r0.f38187b = r3
                    java.lang.Object r7 = r8.emit(r4, r0)
                    if (r7 != r1) goto La9
                    return r1
                La9:
                    l30.j0 r7 = l30.j0.f45804a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: ie0.i0.g.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public g(i70.g gVar) {
            this.f38184a = gVar;
        }

        @Override // i70.g
        public Object collect(i70.h<? super List<? extends String>> hVar, Continuation continuation) {
            Object objCollect = this.f38184a.collect(new a(hVar), continuation);
            return objCollect == q30.b.f() ? objCollect : l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h implements i70.g<List<? extends String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i70.g f38195a;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i70.h f38196a;

            /* JADX INFO: renamed from: ie0.i0$h$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.ProductUseCase$special$$inlined$mapNotNull$2$2", f = "ProductUseCase.kt", l = {R.styleable.AppCompatTheme_colorButtonNormal}, m = "emit", v = 1)
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C0544a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f38197a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f38198b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f38199c;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                Object f38201e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                Object f38202f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                Object f38203g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                Object f38204h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                int f38205i;

                public C0544a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f38197a = obj;
                    this.f38198b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(i70.h hVar) {
                this.f38196a = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // i70.h
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof ie0.i0.h.a.C0544a
                    if (r0 == 0) goto L13
                    r0 = r7
                    ie0.i0$h$a$a r0 = (ie0.i0.h.a.C0544a) r0
                    int r1 = r0.f38198b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f38198b = r1
                    goto L18
                L13:
                    ie0.i0$h$a$a r0 = new ie0.i0$h$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.f38197a
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f38198b
                    r3 = 1
                    if (r2 == 0) goto L3d
                    if (r2 != r3) goto L35
                    java.lang.Object r6 = r0.f38204h
                    java.util.List r6 = (java.util.List) r6
                    java.lang.Object r6 = r0.f38203g
                    i70.h r6 = (i70.h) r6
                    java.lang.Object r6 = r0.f38201e
                    ie0.i0$h$a$a r6 = (ie0.i0.h.a.C0544a) r6
                    l30.v.b(r7)
                    goto L75
                L35:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L3d:
                    l30.v.b(r7)
                    i70.h r7 = r5.f38196a
                    r2 = r6
                    na0.z r2 = (na0.ProductInterestsState) r2
                    java.util.List r2 = r2.c()
                    if (r2 == 0) goto L75
                    java.lang.Object r4 = kotlin.coroutines.jvm.internal.l.a(r6)
                    r0.f38199c = r4
                    java.lang.Object r4 = kotlin.coroutines.jvm.internal.l.a(r0)
                    r0.f38201e = r4
                    java.lang.Object r6 = kotlin.coroutines.jvm.internal.l.a(r6)
                    r0.f38202f = r6
                    java.lang.Object r6 = kotlin.coroutines.jvm.internal.l.a(r7)
                    r0.f38203g = r6
                    java.lang.Object r6 = kotlin.coroutines.jvm.internal.l.a(r2)
                    r0.f38204h = r6
                    r6 = 0
                    r0.f38205i = r6
                    r0.f38198b = r3
                    java.lang.Object r6 = r7.emit(r2, r0)
                    if (r6 != r1) goto L75
                    return r1
                L75:
                    l30.j0 r6 = l30.j0.f45804a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: ie0.i0.h.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public h(i70.g gVar) {
            this.f38195a = gVar;
        }

        @Override // i70.g
        public Object collect(i70.h<? super List<? extends String>> hVar, Continuation continuation) {
            Object objCollect = this.f38195a.collect(new a(hVar), continuation);
            return objCollect == q30.b.f() ? objCollect : l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.ProductUseCase", f = "ProductUseCase.kt", l = {499}, m = "toggleWishlist", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class i extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f38206a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f38207b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f38208c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f38209d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f38210e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f38211f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f38213h;

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f38211f = obj;
            this.f38213h |= Integer.MIN_VALUE;
            return i0.this.o(null, null, null, false, null, this);
        }
    }

    /* JADX INFO: compiled from: ProductUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.ProductUseCase$updateCartQuantity$2", f = "ProductUseCase.kt", l = {520}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class j extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f38214a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f38215b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Product f38217d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f38218e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.a<l30.j0> f38219f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z30.l<Integer, l30.j0> f38220g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ z30.a<l30.j0> f38221h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        j(Product product, int i11, z30.a<l30.j0> aVar, z30.l<? super Integer, l30.j0> lVar, z30.a<l30.j0> aVar2, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f38217d = product;
            this.f38218e = i11;
            this.f38219f = aVar;
            this.f38220g = lVar;
            this.f38221h = aVar2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            j jVar = i0.this.new j(this.f38217d, this.f38218e, this.f38219f, this.f38220g, this.f38221h, continuation);
            jVar.f38215b = obj;
            return jVar;
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((j) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = r6.f38215b
                f70.o0 r0 = (f70.o0) r0
                java.lang.Object r1 = q30.b.f()
                int r2 = r6.f38214a
                r3 = 1
                if (r2 == 0) goto L1b
                if (r2 != r3) goto L13
                l30.v.b(r7)
                goto L33
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1b:
                l30.v.b(r7)
                ie0.i0 r7 = ie0.i0.this
                na0.f r7 = ie0.i0.b(r7)
                com.ovolab.asw.consumer2.network.model.product.Product r2 = r6.f38217d
                int r4 = r6.f38218e
                r6.f38215b = r0
                r6.f38214a = r3
                java.lang.Object r7 = r7.b0(r2, r4, r6)
                if (r7 != r1) goto L33
                return r1
            L33:
                na0.f$c r7 = (na0.f.c) r7
                boolean r0 = r7 instanceof na0.f.c.b
                if (r0 == 0) goto L8f
                na0.f$c$b r7 = (na0.f.c.b) r7
                java.lang.Object r7 = r7.b()
                boolean r0 = r7 instanceof com.ovolab.asw.consumer2.network.model.cart.CartModification
                r1 = 0
                if (r0 == 0) goto L47
                com.ovolab.asw.consumer2.network.model.cart.CartModification r7 = (com.ovolab.asw.consumer2.network.model.cart.CartModification) r7
                goto L48
            L47:
                r7 = r1
            L48:
                if (r7 == 0) goto L89
                com.ovolab.asw.consumer2.network.model.product.Product r0 = r6.f38217d
                z30.l<java.lang.Integer, l30.j0> r2 = r6.f38220g
                z30.a<l30.j0> r3 = r6.f38221h
                java.lang.String r4 = r7.getStatusCode()
                java.lang.String r5 = "maxOrderQuantityExceeded"
                boolean r4 = kotlin.jvm.internal.s.e(r4, r5)
                if (r4 == 0) goto L85
                java.lang.Integer r0 = r0.getMaxOrderQuantity()
                if (r0 == 0) goto L70
                int r3 = r0.intValue()
                if (r3 == 0) goto L69
                r1 = r0
            L69:
                if (r1 == 0) goto L70
                int r7 = r1.intValue()
                goto L7d
            L70:
                java.lang.Integer r7 = r7.getQuantityAdded()
                if (r7 == 0) goto L7b
                int r7 = r7.intValue()
                goto L7d
            L7b:
                r7 = 15
            L7d:
                java.lang.Integer r7 = kotlin.coroutines.jvm.internal.b.d(r7)
                r2.invoke(r7)
                goto L94
            L85:
                r3.invoke()
                goto L94
            L89:
                z30.a<l30.j0> r7 = r6.f38221h
                r7.invoke()
                goto L94
            L8f:
                z30.a<l30.j0> r7 = r6.f38219f
                r7.invoke()
            L94:
                l30.j0 r7 = l30.j0.f45804a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: ie0.i0.j.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public i0(Context context, f70.o0 coroutineScope, na0.f cartRepository, na0.l0 wishlistRepository, na0.r marketplaceRepository, na0.u notifyProductsRepository, na0.k configurationsRepository, nl.kruidvat.customer.app.core.c urlManager, da0.e eVar) {
        kotlin.jvm.internal.s.i(context, "context");
        kotlin.jvm.internal.s.i(coroutineScope, "coroutineScope");
        kotlin.jvm.internal.s.i(cartRepository, "cartRepository");
        kotlin.jvm.internal.s.i(wishlistRepository, "wishlistRepository");
        kotlin.jvm.internal.s.i(marketplaceRepository, "marketplaceRepository");
        kotlin.jvm.internal.s.i(notifyProductsRepository, "notifyProductsRepository");
        kotlin.jvm.internal.s.i(configurationsRepository, "configurationsRepository");
        kotlin.jvm.internal.s.i(urlManager, "urlManager");
        this.context = context;
        this.coroutineScope = coroutineScope;
        this.cartRepository = cartRepository;
        this.wishlistRepository = wishlistRepository;
        this.marketplaceRepository = marketplaceRepository;
        this.notifyProductsRepository = notifyProductsRepository;
        this.configurationsRepository = configurationsRepository;
        this.urlManager = urlManager;
        this.approvablePromo = eVar;
        g gVar = new g(wishlistRepository.l());
        l0.Companion companion = i70.l0.INSTANCE;
        this.wishlistCodes = i70.i.U(gVar, coroutineScope, l0.Companion.b(companion, 0L, 0L, 3, null), 1);
        this.productInterestCodes = i70.i.U(new h(notifyProductsRepository.g()), coroutineScope, l0.Companion.b(companion, 0L, 0L, 3, null), 1);
    }

    public static /* synthetic */ i70.g f(i0 i0Var, List list, boolean z11, boolean z12, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createMultipleUiStateFlow");
        }
        if ((i11 & 4) != 0) {
            z12 = false;
        }
        return i0Var.e(list, z11, z12);
    }

    public static /* synthetic */ i70.g i(i0 i0Var, List list, boolean z11, boolean z12, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createSponsoredUiStateFlow");
        }
        if ((i11 & 4) != 0) {
            z12 = false;
        }
        return i0Var.h(list, z11, z12);
    }

    public static /* synthetic */ ProductUiState l(i0 i0Var, Product product, na0.h hVar, List list, User user, List list2, boolean z11, PlpProductUiModel plpProductUiModel, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: mapProductUiState");
        }
        if ((i11 & 32) != 0) {
            z11 = false;
        }
        return i0Var.k(product, hVar, list, user, list2, z11, (i11 & 64) != 0 ? null : plpProductUiModel);
    }

    private static final String m(String str) {
        return x60.r.P(x60.r.P(str, "</td>", "</td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;", false, 4, null), "</tr>", "</tr><br/>", false, 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void q(i0 i0Var, Product product, int i11, z30.l lVar, z30.a aVar, z30.a aVar2, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateCartQuantity");
        }
        if ((i12 & 16) != 0) {
            aVar2 = new z30.a() { // from class: ie0.f0
                @Override // z30.a
                public final Object invoke() {
                    return i0.r();
                }
            };
        }
        i0Var.p(product, i11, lVar, aVar, aVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r() {
        return l30.j0.f45804a;
    }

    public final i70.g<List<ProductUiState>> e(List<Product> products, boolean onlyAvailableProducts, boolean alwaysEnableOfflineNotes) {
        kotlin.jvm.internal.s.i(products, "products");
        return i70.i.J(i70.i.l(UserRepository.INSTANCE.getUserFlow(), this.wishlistCodes, this.productInterestCodes, this.cartRepository.M(), new b(products, onlyAvailableProducts, this, alwaysEnableOfflineNotes, null)), e1.a());
    }

    public final i70.g<ProductUiState> g(Product product) {
        kotlin.jvm.internal.s.i(product, "product");
        return i70.i.J(i70.i.k(this.wishlistCodes, UserRepository.INSTANCE.getUserFlow(), this.productInterestCodes, this.cartRepository.M(), this.marketplaceRepository.d(), new c(product, null)), e1.a());
    }

    public final i70.g<List<ProductUiState>> h(List<PlpProductUiModel> products, boolean onlyAvailableProducts, boolean alwaysEnableOfflineNotes) {
        kotlin.jvm.internal.s.i(products, "products");
        return i70.i.J(i70.i.l(UserRepository.INSTANCE.getUserFlow(), this.wishlistCodes, this.productInterestCodes, this.cartRepository.M(), new d(products, onlyAvailableProducts, this, alwaysEnableOfflineNotes, null)), e1.a());
    }

    public final i70.g<l9.n0<ProductUiState>> j(i70.g<l9.n0<PlpProductUiModel>> pagingDataFlow) {
        kotlin.jvm.internal.s.i(pagingDataFlow, "pagingDataFlow");
        return i70.i.J(i70.i.Q(i70.i.k(pagingDataFlow, UserRepository.INSTANCE.getUserFlow(), this.wishlistCodes, this.productInterestCodes, this.cartRepository.M(), new e(null)), new f(null)), e1.a());
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final ie0.ProductUiState k(com.ovolab.asw.consumer2.network.model.product.Product r40, na0.h r41, java.util.List<java.lang.String> r42, com.ovolab.asw.consumer2.network.model.user.User r43, java.util.List<java.lang.String> r44, boolean r45, id0.PlpProductUiModel r46) {
        /*
            Method dump skipped, instruction units count: 1097
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ie0.i0.k(com.ovolab.asw.consumer2.network.model.product.Product, na0.h, java.util.List, com.ovolab.asw.consumer2.network.model.user.User, java.util.List, boolean, id0.p):ie0.e0");
    }

    public final Object n(String str, Continuation<? super Boolean> continuation) {
        return this.notifyProductsRepository.j(str, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(com.ovolab.asw.consumer2.network.model.product.Product r10, java.lang.Integer r11, g80.c r12, boolean r13, jd0.g r14, kotlin.coroutines.Continuation<? super java.lang.Boolean> r15) {
        /*
            r9 = this;
            boolean r0 = r15 instanceof ie0.i0.i
            if (r0 == 0) goto L14
            r0 = r15
            ie0.i0$i r0 = (ie0.i0.i) r0
            int r1 = r0.f38213h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f38213h = r1
        L12:
            r7 = r0
            goto L1a
        L14:
            ie0.i0$i r0 = new ie0.i0$i
            r0.<init>(r15)
            goto L12
        L1a:
            java.lang.Object r15 = r7.f38211f
            java.lang.Object r0 = q30.b.f()
            int r1 = r7.f38213h
            r8 = 1
            if (r1 == 0) goto L43
            if (r1 != r8) goto L3b
            java.lang.Object r10 = r7.f38209d
            jd0.g r10 = (jd0.g) r10
            java.lang.Object r10 = r7.f38208c
            g80.c r10 = (g80.c) r10
            java.lang.Object r10 = r7.f38207b
            java.lang.Integer r10 = (java.lang.Integer) r10
            java.lang.Object r10 = r7.f38206a
            com.ovolab.asw.consumer2.network.model.product.Product r10 = (com.ovolab.asw.consumer2.network.model.product.Product) r10
            l30.v.b(r15)
            goto L70
        L3b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L43:
            l30.v.b(r15)
            na0.l0 r1 = r9.wishlistRepository
            java.lang.Object r15 = kotlin.coroutines.jvm.internal.l.a(r10)
            r7.f38206a = r15
            java.lang.Object r15 = kotlin.coroutines.jvm.internal.l.a(r11)
            r7.f38207b = r15
            java.lang.Object r15 = kotlin.coroutines.jvm.internal.l.a(r12)
            r7.f38208c = r15
            java.lang.Object r15 = kotlin.coroutines.jvm.internal.l.a(r14)
            r7.f38209d = r15
            r7.f38210e = r13
            r7.f38213h = r8
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            java.lang.Object r15 = r1.u(r2, r3, r4, r5, r6, r7)
            if (r15 != r0) goto L70
            return r0
        L70:
            java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.b.a(r8)
            boolean r10 = kotlin.jvm.internal.s.e(r15, r10)
            java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.b.a(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ie0.i0.o(com.ovolab.asw.consumer2.network.model.product.Product, java.lang.Integer, g80.c, boolean, jd0.g, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void p(Product product, int quantity, z30.l<? super Integer, l30.j0> onQuantityExceeded, z30.a<l30.j0> onQuantityUpdate, z30.a<l30.j0> onQuantityUpdateError) {
        kotlin.jvm.internal.s.i(product, "product");
        kotlin.jvm.internal.s.i(onQuantityExceeded, "onQuantityExceeded");
        kotlin.jvm.internal.s.i(onQuantityUpdate, "onQuantityUpdate");
        kotlin.jvm.internal.s.i(onQuantityUpdateError, "onQuantityUpdateError");
        f70.k.d(this.coroutineScope, null, null, new j(product, quantity, onQuantityUpdateError, onQuantityExceeded, onQuantityUpdate, null), 3, null);
    }

    public /* synthetic */ i0(Context context, f70.o0 o0Var, na0.f fVar, na0.l0 l0Var, na0.r rVar, na0.u uVar, na0.k kVar, nl.kruidvat.customer.app.core.c cVar, da0.e eVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, o0Var, fVar, l0Var, rVar, uVar, kVar, cVar, (i11 & 256) != 0 ? null : eVar);
    }
}
