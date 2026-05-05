package ed0;

import android.app.Application;
import androidx.view.C1408o;
import b6.FontWeight;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.ovolab.asw.consumer2.network.model.address.Address;
import com.ovolab.asw.consumer2.network.model.cart.Cart;
import com.ovolab.asw.consumer2.network.model.contact.ContactReasonsResponse;
import com.ovolab.asw.consumer2.network.model.order.Consignment;
import com.ovolab.asw.consumer2.network.model.order.Order;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.order.Package;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryMode;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryOrderEntryGroup;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryPromise;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliverySlot;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.store.MarketShopDetail;
import com.ovolab.asw.consumer2.network.model.user.Principal;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.controller.CartController;
import com.ovolab.asw.consumer2.network.network.controller.ContactController;
import com.ovolab.asw.consumer2.network.network.controller.MarketplaceController;
import com.ovolab.asw.consumer2.network.network.controller.OrderController;
import com.ovolab.asw.consumer2.network.network.controller.ProductController;
import da0.CartUpdate;
import da0.OrderWarning;
import i70.l0;
import ib0.KVOnlineOrderEntryUiModel;
import ie0.ProductUiState;
import j$.time.LocalDate;
import j$.time.format.DateTimeFormatter;
import j$.time.temporal.ChronoUnit;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.C1429j;
import kotlin.C3837g5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import lb0.KVOrderDetailUiModel;
import lb0.KVOrderEntriesUiModel;
import nl.kruidvat.customer.app.core.KVApp;
import pa0.c;
import sb0.DeliveryOrderEntryGroupUiModel;
import sb0.n6;
import sb0.p6;
import x5.SpanStyle;
import x5.e;

/* JADX INFO: compiled from: OrderDetailsViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0098\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020'2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u00020'2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020*H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020$2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020$2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b1\u00102J!\u00105\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\b\b\u0002\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106JI\u0010>\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a2\f\u00107\u001a\b\u0012\u0004\u0012\u00020-0\u001c2\f\u00109\u001a\b\u0012\u0004\u0012\u0002080\u001c2\u0006\u0010;\u001a\u00020:2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001d0<H\u0002¢\u0006\u0004\b>\u0010?JW\u0010C\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a2\f\u00107\u001a\b\u0012\u0004\u0012\u00020-0\u001c2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020-0\u001c2\f\u0010A\u001a\b\u0012\u0004\u0012\u0002080\u001c2\u0006\u0010;\u001a\u00020:2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u001d0<H\u0002¢\u0006\u0004\bC\u0010DJe\u0010H\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a2\f\u00107\u001a\b\u0012\u0004\u0012\u00020-0\u001c2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020-0\u001c2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020-0\u001c2\f\u0010F\u001a\b\u0012\u0004\u0012\u0002080\u001c2\u0006\u0010;\u001a\u00020:2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u001d0<H\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020J2\u0006\u0010!\u001a\u00020\u001aH\u0002¢\u0006\u0004\bK\u0010LJ\u001d\u0010N\u001a\b\u0012\u0004\u0012\u00020M0\u001c2\u0006\u0010!\u001a\u00020\u001aH\u0002¢\u0006\u0004\bN\u0010\u001fJ\u0017\u0010Q\u001a\u00020$2\u0006\u0010P\u001a\u00020OH\u0002¢\u0006\u0004\bQ\u0010RJ\u0017\u0010T\u001a\u00020\u00162\u0006\u0010S\u001a\u00020$H\u0002¢\u0006\u0004\bT\u0010UJ\u0015\u0010X\u001a\u00020\u00162\u0006\u0010W\u001a\u00020V¢\u0006\u0004\bX\u0010YJ9\u0010a\u001a\u00020\u00162\u0006\u0010[\u001a\u00020Z2\u0006\u0010\\\u001a\u00020:2\u0006\u0010]\u001a\u00020:2\b\u0010^\u001a\u0004\u0018\u00010:2\b\u0010`\u001a\u0004\u0018\u00010_¢\u0006\u0004\ba\u0010bJ+\u0010c\u001a\u00020\u00162\b\u0010[\u001a\u0004\u0018\u00010Z2\b\u0010^\u001a\u0004\u0018\u00010:2\b\u0010`\u001a\u0004\u0018\u00010_¢\u0006\u0004\bc\u0010dJ\u0015\u0010f\u001a\u00020\u00162\u0006\u0010e\u001a\u000203¢\u0006\u0004\bf\u0010gJ\r\u0010h\u001a\u00020\u0016¢\u0006\u0004\bh\u0010\u0018J\r\u0010i\u001a\u00020\u0016¢\u0006\u0004\bi\u0010\u0018J\u0017\u0010j\u001a\u00020\u00162\b\u0010S\u001a\u0004\u0018\u00010$¢\u0006\u0004\bj\u0010UJ\r\u0010k\u001a\u00020\u0016¢\u0006\u0004\bk\u0010\u0018J-\u0010p\u001a\u00020\u00162\u0006\u0010l\u001a\u00020$2\u0006\u0010m\u001a\u00020$2\u0006\u0010n\u001a\u00020$2\u0006\u0010o\u001a\u00020$¢\u0006\u0004\bp\u0010qJ\r\u0010r\u001a\u00020\u0016¢\u0006\u0004\br\u0010\u0018J\r\u0010s\u001a\u00020\u0016¢\u0006\u0004\bs\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010}R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0016\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0016\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R!\u0010\u008b\u0001\u001a\u00030\u0086\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001f\u0010\u0090\u0001\u001a\n\u0012\u0005\u0012\u00030\u008d\u00010\u008c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R$\u0010\u0096\u0001\u001a\n\u0012\u0005\u0012\u00030\u008d\u00010\u0091\u00018\u0006¢\u0006\u0010\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R!\u0010\u009b\u0001\u001a\u00030\u0097\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0098\u0001\u0010\u0088\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R!\u0010 \u0001\u001a\u00030\u009c\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009d\u0001\u0010\u0088\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R!\u0010¥\u0001\u001a\u00030¡\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¢\u0001\u0010\u0088\u0001\u001a\u0006\b£\u0001\u0010¤\u0001R\u001d\u0010«\u0001\u001a\u00030¦\u00018\u0006¢\u0006\u0010\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001R#\u0010®\u0001\u001a\t\u0012\u0004\u0012\u0002030\u0091\u00018\u0006¢\u0006\u0010\n\u0006\b¬\u0001\u0010\u0093\u0001\u001a\u0006\b\u00ad\u0001\u0010\u0095\u0001R*\u0010µ\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030°\u00010\u001c0¯\u00018\u0006¢\u0006\u0010\n\u0006\b±\u0001\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001¨\u0006¶\u0001"}, d2 = {"Led0/w3;", "Lpa0/c;", "Landroid/app/Application;", "app", "Led0/p1;", "params", "Lna0/k;", "configurationsRepository", "Lna0/l0;", "wishlistRepository", "Lqb0/b;", "cartSharedPreferences", "Lna0/f;", "cartRepository", "Lna0/r;", "marketplaceRepository", "Lna0/u;", "notifyProductsRepository", "Lnl/kruidvat/customer/app/core/c;", "urlManager", "<init>", "(Landroid/app/Application;Led0/p1;Lna0/k;Lna0/l0;Lqb0/b;Lna0/f;Lna0/r;Lna0/u;Lnl/kruidvat/customer/app/core/c;)V", "Ll30/j0;", "U", "()V", "o0", "Llb0/d;", "orderDetail", "", "Lsb0/o6;", "c0", "(Llb0/d;)Ljava/util/List;", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "order", "Led0/i;", "status", "", "q0", "(Lcom/ovolab/asw/consumer2/network/model/order/Order;Led0/i;)Ljava/lang/String;", "Lv4/r1;", "r0", "(Lcom/ovolab/asw/consumer2/network/model/order/Order;Led0/i;)J", "Led0/a5;", "s0", "(Lcom/ovolab/asw/consumer2/network/model/order/Order;Led0/a5;)J", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryOrderEntryGroup;", "orderGroup", "z0", "(Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryOrderEntryGroup;)Ljava/lang/String;", "k0", "(Lcom/ovolab/asw/consumer2/network/model/order/Order;)Ljava/lang/String;", "", "isOnlyTp", "d0", "(Lcom/ovolab/asw/consumer2/network/model/order/Order;Z)Ljava/lang/String;", "firstPartyDeliveryOrderGroups", "Lcom/ovolab/asw/consumer2/network/model/order/Consignment;", "fpConsignments", "", "totalStepsNumber", "", "orderDetailFirstPartyItems", "j0", "(Llb0/d;Ljava/util/List;Ljava/util/List;ILjava/util/List;)V", "thirdPartyDeliveryOrderGroups", "tpConsignments", "orderDetailThirdPartyItems", "y0", "(Llb0/d;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/util/List;)V", "digitalDeliveryOrderGroups", "digitalConsignments", "orderDetailDigitalItems", "f0", "(Llb0/d;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/util/List;)V", "Lx5/e;", "g0", "(Llb0/d;)Lx5/e;", "Llb0/f;", "p0", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "address", "i0", "(Lcom/ovolab/asw/consumer2/network/model/address/Address;)Ljava/lang/String;", "shopId", "m0", "(Ljava/lang/String;)V", "Lda0/f;", "cartUpdate", "F0", "(Lda0/f;)V", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "quantity", "oldQuantity", "index", "Lg80/c;", "listId", "E0", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;IILjava/lang/Integer;Lg80/c;)V", "D0", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/lang/Integer;Lg80/c;)V", "shouldOpenModal", "h0", "(Z)V", "X", "Y", "x0", "V", "topic", "body", "consignmentId", "orderGUID", "a0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "v0", "W", "g", "Landroid/app/Application;", "h", "Led0/p1;", "i", "Lna0/k;", "j", "Lna0/l0;", "k", "Lqb0/b;", "l", "Lna0/f;", "m", "Lna0/r;", "n", "Lna0/u;", "o", "Lnl/kruidvat/customer/app/core/c;", "Lcom/ovolab/asw/consumer2/network/network/controller/OrderController;", "p", "Ll30/m;", "n0", "()Lcom/ovolab/asw/consumer2/network/network/controller/OrderController;", "orderController", "Li70/b0;", "Led0/p3;", "q", "Li70/b0;", "_uiState", "Li70/p0;", "r", "Li70/p0;", "A0", "()Li70/p0;", "uiState", "Lcom/ovolab/asw/consumer2/network/network/controller/ProductController;", "x", "t0", "()Lcom/ovolab/asw/consumer2/network/network/controller/ProductController;", "productController", "Lcom/ovolab/asw/consumer2/network/network/controller/CartController;", "y", "getCartController", "()Lcom/ovolab/asw/consumer2/network/network/controller/CartController;", "cartController", "Lcom/ovolab/asw/consumer2/network/network/controller/ContactController;", "A", "b0", "()Lcom/ovolab/asw/consumer2/network/network/controller/ContactController;", "contactController", "Lie0/i0;", "B", "Lie0/i0;", "u0", "()Lie0/i0;", "productUseCase", "C", "l0", "hasReorderProductsInCart", "Li70/g;", "Lie0/e0;", m20.a.f49006c, "Li70/g;", "w0", "()Li70/g;", "purchasedProductsUiState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w3 extends pa0.c {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final l30.m contactController;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final ie0.i0 productUseCase;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final i70.p0<Boolean> hasReorderProductsInCart;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final i70.g<List<ProductUiState>> purchasedProductsUiState;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Application app;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final OrderDetailsParams params;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final na0.k configurationsRepository;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final na0.l0 wishlistRepository;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final qb0.b cartSharedPreferences;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final na0.f cartRepository;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final na0.r marketplaceRepository;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final na0.u notifyProductsRepository;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final nl.kruidvat.customer.app.core.c urlManager;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final l30.m orderController;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<OrderDetailsUiState> _uiState;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<OrderDetailsUiState> uiState;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final l30.m productController;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final l30.m cartController;

    /* JADX INFO: compiled from: OrderDetailsViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.orders.OrderDetailsViewModel$1", f = "OrderDetailsViewModel.kt", l = {110}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26053a;

        /* JADX INFO: renamed from: ed0.w3$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OrderDetailsViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C0373a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ w3 f26055a;

            C0373a(w3 w3Var) {
                this.f26055a = w3Var;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(User user, Continuation<? super l30.j0> continuation) {
                Object value;
                i70.b0 b0Var = this.f26055a._uiState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, OrderDetailsUiState.b((OrderDetailsUiState) value, false, null, null, null, null, null, null, null, null, null, false, false, null, null, false, null, user, false, 196607, null)));
                return l30.j0.f45804a;
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return w3.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f26053a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.g gVarA = C1408o.a(KVApp.INSTANCE.get().getUser());
                C0373a c0373a = new C0373a(w3.this);
                this.f26053a = 1;
                if (gVarA.collect(c0373a, this) == objF) {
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

    /* JADX INFO: compiled from: OrderDetailsViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f26057b;

        static {
            int[] iArr = new int[ed0.i.values().length];
            try {
                iArr[ed0.i.READY_FOR_PICKUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ed0.i.CANCELLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f26056a = iArr;
            int[] iArr2 = new int[a5.values().length];
            try {
                iArr2[a5.READY_FOR_PICKUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[a5.CANCELLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f26057b = iArr2;
        }
    }

    /* JADX INFO: compiled from: OrderDetailsViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.orders.OrderDetailsViewModel$checkPromoBoxConsignmentEnabled$1", f = "OrderDetailsViewModel.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SERVICE_SPECIFIC_OFF}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26058a;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return w3.this.new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objA;
            Object value;
            Object objF = q30.b.f();
            int i11 = this.f26058a;
            if (i11 == 0) {
                l30.v.b(obj);
                na0.k kVar = w3.this.configurationsRepository;
                aa0.a aVar = aa0.a.PromoBoxConsignmentEnabledKey;
                this.f26058a = 1;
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
            String str = (String) objA;
            i70.b0 b0Var = w3.this._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, OrderDetailsUiState.b((OrderDetailsUiState) value, false, null, null, null, null, null, null, null, null, null, false, false, null, null, false, null, null, Boolean.parseBoolean(str), 131071, null)));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: OrderDetailsViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.orders.OrderDetailsViewModel$clearOrderContactReasons$1", f = "OrderDetailsViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26060a;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return w3.this.new d(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            q30.b.f();
            if (this.f26060a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            i70.b0 b0Var = w3.this._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, OrderDetailsUiState.b((OrderDetailsUiState) value, false, null, null, kotlin.coroutines.jvm.internal.b.e(System.currentTimeMillis()), null, null, null, null, null, null, false, false, null, null, false, null, null, false, 237559, null)));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: OrderDetailsViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.orders.OrderDetailsViewModel$contactSeller$1", f = "OrderDetailsViewModel.kt", l = {1220}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26062a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f26064c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f26065d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f26066e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f26067f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, String str2, String str3, String str4, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f26064c = str;
            this.f26065d = str2;
            this.f26066e = str3;
            this.f26067f = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return w3.this.new e(this.f26064c, this.f26065d, this.f26066e, this.f26067f, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objContactSeller$default;
            Object value;
            Object value2;
            Object objF = q30.b.f();
            int i11 = this.f26062a;
            if (i11 == 0) {
                l30.v.b(obj);
                ContactController contactControllerB0 = w3.this.b0();
                String str = this.f26064c;
                String str2 = this.f26065d;
                String str3 = this.f26066e;
                String str4 = this.f26067f;
                this.f26062a = 1;
                objContactSeller$default = ContactController.contactSeller$default(contactControllerB0, str, str2, str3, str4, "SHOP", null, this, 32, null);
                if (objContactSeller$default == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                objContactSeller$default = obj;
            }
            if (((ResponseApi) objContactSeller$default).isSuccessful()) {
                i70.b0 b0Var = w3.this._uiState;
                do {
                    value2 = b0Var.getValue();
                } while (!b0Var.d(value2, OrderDetailsUiState.b((OrderDetailsUiState) value2, false, null, null, null, null, null, null, null, null, null, false, false, null, null, true, null, null, false, 245759, null)));
            } else {
                i70.b0 b0Var2 = w3.this._uiState;
                do {
                    value = b0Var2.getValue();
                } while (!b0Var2.d(value, OrderDetailsUiState.b((OrderDetailsUiState) value, false, null, null, kotlin.coroutines.jvm.internal.b.e(System.currentTimeMillis()), null, null, null, null, null, null, false, false, null, null, false, null, null, false, 253943, null)));
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: OrderDetailsViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.orders.OrderDetailsViewModel$getEntriesForReorder$1", f = "OrderDetailsViewModel.kt", l = {1069}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f26068a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f26069b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f26070c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f26071d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f26072e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f26074g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(boolean z11, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f26074g = z11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return w3.this.new f(this.f26074g, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00fd  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0100  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0106  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x0126  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x0152  */
        /* JADX WARN: Removed duplicated region for block: B:71:0x01d4 A[RETURN] */
        /* JADX WARN: Type inference failed for: r4v8, types: [T, java.lang.String] */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r64) {
            /*
                Method dump skipped, instruction units count: 859
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ed0.w3.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: OrderDetailsViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.orders.OrderDetailsViewModel$getMarketplaceSellerInfo$1", f = "OrderDetailsViewModel.kt", l = {1187}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26075a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f26076b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ w3 f26077c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str, w3 w3Var, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f26076b = str;
            this.f26077c = w3Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new g(this.f26076b, this.f26077c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object shopDetail$default;
            Object value;
            OrderDetailsUiState orderDetailsUiState;
            Exception exception;
            Object value2;
            OrderDetailsUiState orderDetailsUiState2;
            MarketShopDetail marketShopDetail;
            Object objF = q30.b.f();
            int i11 = this.f26075a;
            if (i11 == 0) {
                l30.v.b(obj);
                MarketplaceController marketplaceController = KVApp.INSTANCE.getApis().getMarketplaceController();
                String str = this.f26076b;
                if (str == null) {
                    return l30.j0.f45804a;
                }
                this.f26075a = 1;
                shopDetail$default = MarketplaceController.getShopDetail$default(marketplaceController, str, null, this, 2, null);
                if (shopDetail$default == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                shopDetail$default = obj;
            }
            ResponseApi responseApi = (ResponseApi) shopDetail$default;
            if (responseApi.isSuccessful()) {
                i70.b0 b0Var = this.f26077c._uiState;
                do {
                    value2 = b0Var.getValue();
                    orderDetailsUiState2 = (OrderDetailsUiState) value2;
                    marketShopDetail = (MarketShopDetail) responseApi.getBody();
                } while (!b0Var.d(value2, OrderDetailsUiState.b(orderDetailsUiState2, false, null, null, null, null, null, null, null, null, null, false, false, marketShopDetail != null ? ib0.m.a(marketShopDetail) : null, null, false, null, null, false, 258047, null)));
            } else {
                i70.b0 b0Var2 = this.f26077c._uiState;
                do {
                    value = b0Var2.getValue();
                    orderDetailsUiState = (OrderDetailsUiState) value;
                    exception = responseApi.getException();
                } while (!b0Var2.d(value, OrderDetailsUiState.b(orderDetailsUiState, false, exception != null ? fa0.e.g(exception, null, null, 3, null) : null, null, null, null, null, null, null, null, null, false, false, null, null, false, null, null, false, 262141, null)));
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: OrderDetailsViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.orders.OrderDetailsViewModel$getOrderDetails$1", f = "OrderDetailsViewModel.kt", l = {223, 266}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class h extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26078a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f26079b;

        h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            h hVar = w3.this.new h(continuation);
            hVar.f26079b = obj;
            return hVar;
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((h) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x009d, code lost:
        
            if (r0 == r7) goto L60;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x01e7, code lost:
        
            if (r0 == r7) goto L60;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r35) {
            /*
                Method dump skipped, instruction units count: 815
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ed0.w3.h.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: OrderDetailsViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.orders.OrderDetailsViewModel$getProductsOverview$1", f = "OrderDetailsViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class i extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26081a;

        i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return w3.this.new i(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((i) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            List<DeliveryOrderEntryGroup> listB;
            ArrayList arrayList;
            q30.b.f();
            if (this.f26081a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            KVOrderDetailUiModel order = ((OrderDetailsUiState) w3.this._uiState.getValue()).getOrder();
            if (order == null || (listB = order.b()) == null) {
                return l30.j0.f45804a;
            }
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : listB) {
                DeliveryOrderEntryGroup deliveryOrderEntryGroup = (DeliveryOrderEntryGroup) obj2;
                if (!kotlin.jvm.internal.s.e(deliveryOrderEntryGroup.getMarketplace(), kotlin.coroutines.jvm.internal.b.a(true)) && !kotlin.jvm.internal.s.e(deliveryOrderEntryGroup.getDigital(), kotlin.coroutines.jvm.internal.b.a(true))) {
                    arrayList3.add(obj2);
                }
            }
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList2.add((DeliveryOrderEntryGroup) it.next());
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj3 : listB) {
                DeliveryOrderEntryGroup deliveryOrderEntryGroup2 = (DeliveryOrderEntryGroup) obj3;
                if (kotlin.jvm.internal.s.e(deliveryOrderEntryGroup2.getMarketplace(), kotlin.coroutines.jvm.internal.b.a(true)) && !kotlin.jvm.internal.s.e(deliveryOrderEntryGroup2.getDigital(), kotlin.coroutines.jvm.internal.b.a(true))) {
                    arrayList5.add(obj3);
                }
            }
            Iterator it2 = arrayList5.iterator();
            while (it2.hasNext()) {
                arrayList4.add((DeliveryOrderEntryGroup) it2.next());
            }
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            for (Object obj4 : listB) {
                if (kotlin.jvm.internal.s.e(((DeliveryOrderEntryGroup) obj4).getDigital(), kotlin.coroutines.jvm.internal.b.a(true))) {
                    arrayList7.add(obj4);
                }
            }
            Iterator it3 = arrayList7.iterator();
            while (it3.hasNext()) {
                arrayList6.add((DeliveryOrderEntryGroup) it3.next());
            }
            i70.b0 b0Var = w3.this._uiState;
            w3 w3Var = w3.this;
            while (true) {
                Object value = b0Var.getValue();
                OrderDetailsUiState orderDetailsUiState = (OrderDetailsUiState) value;
                int size = arrayList4.size() + arrayList2.size() + arrayList6.size();
                List listC = kotlin.collections.u.c();
                if (!arrayList2.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList(kotlin.collections.u.y(arrayList2, 10));
                    int i11 = 0;
                    for (Object obj5 : arrayList2) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            kotlin.collections.u.x();
                        }
                        String string = w3Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_consignment_list_title, kotlin.coroutines.jvm.internal.b.d(i12), kotlin.coroutines.jvm.internal.b.d(size));
                        String string2 = w3Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_1p_seller);
                        List<OrderEntry> entries = ((DeliveryOrderEntryGroup) obj5).getEntries();
                        if (entries == null) {
                            entries = kotlin.collections.u.n();
                        }
                        arrayList8.add(new KVOrderEntriesUiModel(string, string2, false, null, null, null, null, null, lb0.g.e(entries), 252, null));
                        i11 = i12;
                    }
                    listC.addAll(arrayList8);
                }
                if (!arrayList4.isEmpty()) {
                    ArrayList arrayList9 = new ArrayList(kotlin.collections.u.y(arrayList4, 10));
                    int i13 = 0;
                    for (Object obj6 : arrayList4) {
                        int i14 = i13 + 1;
                        if (i13 < 0) {
                            kotlin.collections.u.x();
                        }
                        DeliveryOrderEntryGroup deliveryOrderEntryGroup3 = (DeliveryOrderEntryGroup) obj6;
                        String string3 = w3Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_consignment_list_title, kotlin.coroutines.jvm.internal.b.d(i14 + arrayList2.size()), kotlin.coroutines.jvm.internal.b.d(size));
                        Application application = w3Var.app;
                        String shopName = deliveryOrderEntryGroup3.getShopName();
                        if (shopName == null) {
                            shopName = "";
                        }
                        String string4 = application.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_3p_seller, shopName);
                        List<OrderEntry> entries2 = deliveryOrderEntryGroup3.getEntries();
                        if (entries2 == null) {
                            entries2 = kotlin.collections.u.n();
                        }
                        arrayList9.add(new KVOrderEntriesUiModel(string3, string4, false, null, null, null, null, null, lb0.g.e(entries2), 252, null));
                        i13 = i14;
                    }
                    listC.addAll(arrayList9);
                }
                if (arrayList6.isEmpty()) {
                    arrayList = arrayList2;
                } else {
                    ArrayList arrayList10 = new ArrayList(kotlin.collections.u.y(arrayList6, 10));
                    int i15 = 0;
                    for (Object obj7 : arrayList6) {
                        int i16 = i15 + 1;
                        if (i15 < 0) {
                            kotlin.collections.u.x();
                        }
                        ArrayList arrayList11 = arrayList2;
                        String string5 = w3Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_consignment_list_title, kotlin.coroutines.jvm.internal.b.d(arrayList2.size() + i16 + arrayList4.size()), kotlin.coroutines.jvm.internal.b.d(size));
                        String string6 = w3Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_digital_seller);
                        List<OrderEntry> entries3 = ((DeliveryOrderEntryGroup) obj7).getEntries();
                        if (entries3 == null) {
                            entries3 = kotlin.collections.u.n();
                        }
                        arrayList10.add(new KVOrderEntriesUiModel(string5, string6, false, null, null, null, null, null, lb0.g.e(entries3), 252, null));
                        arrayList2 = arrayList11;
                        i15 = i16;
                    }
                    arrayList = arrayList2;
                    listC.addAll(arrayList10);
                }
                l30.j0 j0Var = l30.j0.f45804a;
                if (b0Var.d(value, OrderDetailsUiState.b(orderDetailsUiState, false, null, null, null, null, null, null, null, null, null, false, false, null, null, false, kotlin.collections.u.a(listC), null, false, 229375, null))) {
                    return l30.j0.f45804a;
                }
                arrayList2 = arrayList;
            }
        }
    }

    /* JADX INFO: compiled from: OrderDetailsViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.orders.OrderDetailsViewModel$getReturnOrderReasons$1", f = "OrderDetailsViewModel.kt", l = {1156}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class j extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26083a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f26085c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(String str, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f26085c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return w3.this.new j(this.f26085c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((j) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object contactReasons;
            Object value2;
            Object value3;
            OrderDetailsUiState orderDetailsUiState;
            ContactReasonsResponse contactReasonsResponse;
            Object objF = q30.b.f();
            int i11 = this.f26083a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.b0 b0Var = w3.this._uiState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, OrderDetailsUiState.b((OrderDetailsUiState) value, true, null, null, kotlin.coroutines.jvm.internal.b.e(System.currentTimeMillis()), null, null, null, null, null, null, false, false, null, null, false, null, null, false, 262134, null)));
                ContactController contactControllerB0 = w3.this.b0();
                String strB = nl.kruidvat.customer.app.core.b.b();
                this.f26083a = 1;
                contactReasons = contactControllerB0.getContactReasons(strB, "ORDER_MESSAGING", this);
                if (contactReasons == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                contactReasons = obj;
            }
            ResponseApi responseApi = (ResponseApi) contactReasons;
            if (responseApi.isSuccessful()) {
                i70.b0 b0Var2 = w3.this._uiState;
                do {
                    value3 = b0Var2.getValue();
                    orderDetailsUiState = (OrderDetailsUiState) value3;
                    contactReasonsResponse = (ContactReasonsResponse) responseApi.getBody();
                } while (!b0Var2.d(value3, OrderDetailsUiState.b(orderDetailsUiState, false, null, null, kotlin.coroutines.jvm.internal.b.e(System.currentTimeMillis()), null, null, null, null, null, null, false, false, null, contactReasonsResponse != null ? contactReasonsResponse.getReasons() : null, false, null, null, false, 253942, null)));
            } else {
                i70.b0 b0Var3 = w3.this._uiState;
                do {
                    value2 = b0Var3.getValue();
                } while (!b0Var3.d(value2, OrderDetailsUiState.b((OrderDetailsUiState) value2, false, fa0.e.g(new Throwable("cannot retrieve contact reasons"), null, null, 3, null), null, kotlin.coroutines.jvm.internal.b.e(System.currentTimeMillis()), null, null, null, null, null, null, false, false, null, null, false, null, null, false, 262132, null)));
            }
            String str = this.f26085c;
            if (str != null) {
                w3.this.m0(str);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: OrderDetailsViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.orders.OrderDetailsViewModel$hasReorderProductsInCart$2", f = "OrderDetailsViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lna0/h;", "state", "", "Lib0/j;", "reorderEntries", "", "<anonymous>", "(Lna0/h;Ljava/util/List;)Z"}, k = 3, mv = {2, 2, 0})
    static final class k extends kotlin.coroutines.jvm.internal.m implements z30.q<na0.h, List<? extends KVOnlineOrderEntryUiModel>, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f26087b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f26088c;

        k(Continuation<? super k> continuation) {
            super(3, continuation);
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(na0.h hVar, List<KVOnlineOrderEntryUiModel> list, Continuation<? super Boolean> continuation) {
            k kVar = new k(continuation);
            kVar.f26087b = hVar;
            kVar.f26088c = list;
            return kVar.invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Set setD;
            List<OrderEntry> entries;
            Product product;
            na0.h hVar = (na0.h) this.f26087b;
            List list = (List) this.f26088c;
            q30.b.f();
            if (this.f26086a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    OrderEntry entry = ((KVOnlineOrderEntryUiModel) it.next()).getEntry();
                    String code = (entry == null || (product = entry.getProduct()) == null) ? null : product.getCode();
                    if (code != null) {
                        arrayList.add(code);
                    }
                }
                setD = kotlin.collections.u.p1(arrayList);
            } else {
                setD = null;
            }
            if (setD == null) {
                setD = kotlin.collections.a1.d();
            }
            Cart cart = hVar.getCart();
            boolean z11 = false;
            if (cart != null && (entries = cart.getEntries()) != null && !entries.isEmpty()) {
                Iterator<T> it2 = entries.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Set set = setD;
                    Product product2 = ((OrderEntry) it2.next()).getProduct();
                    if (kotlin.collections.u.h0(set, product2 != null ? product2.getCode() : null)) {
                        z11 = true;
                        break;
                    }
                }
            }
            return kotlin.coroutines.jvm.internal.b.a(z11);
        }
    }

    /* JADX INFO: compiled from: OrderDetailsViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.orders.OrderDetailsViewModel$purchasedProductsUiState$1", f = "OrderDetailsViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Led0/p3;", "state", "", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "<anonymous>", "(Led0/p3;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
    static final class l extends kotlin.coroutines.jvm.internal.m implements z30.p<OrderDetailsUiState, Continuation<? super List<? extends Product>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f26090b;

        l(Continuation<? super l> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(OrderDetailsUiState orderDetailsUiState, Continuation<? super List<Product>> continuation) {
            return ((l) create(orderDetailsUiState, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            l lVar = new l(continuation);
            lVar.f26090b = obj;
            return lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            OrderDetailsUiState orderDetailsUiState = (OrderDetailsUiState) this.f26090b;
            q30.b.f();
            if (this.f26089a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            List<KVOnlineOrderEntryUiModel> listJ = orderDetailsUiState.j();
            if (listJ == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listJ.iterator();
            while (it.hasNext()) {
                OrderEntry entry = ((KVOnlineOrderEntryUiModel) it.next()).getEntry();
                Product product = entry != null ? entry.getProduct() : null;
                if (product != null) {
                    arrayList.add(product);
                }
            }
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: Merge.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.orders.OrderDetailsViewModel$special$$inlined$flatMapLatest$1", f = "OrderDetailsViewModel.kt", l = {189}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Li70/h;", "it", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    public static final class m extends kotlin.coroutines.jvm.internal.m implements z30.q<i70.h<? super List<? extends ProductUiState>>, List<? extends Product>, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26091a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f26092b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f26093c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ w3 f26094d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(Continuation continuation, w3 w3Var) {
            super(3, continuation);
            this.f26094d = w3Var;
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(i70.h<? super List<? extends ProductUiState>> hVar, List<? extends Product> list, Continuation<? super l30.j0> continuation) {
            m mVar = new m(continuation, this.f26094d);
            mVar.f26092b = hVar;
            mVar.f26093c = list;
            return mVar.invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f26091a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.h hVar = (i70.h) this.f26092b;
                Object obj2 = this.f26093c;
                i70.g gVarF = ie0.i0.f(this.f26094d.getProductUseCase(), (List) obj2, false, false, 4, null);
                this.f26092b = kotlin.coroutines.jvm.internal.l.a(hVar);
                this.f26093c = kotlin.coroutines.jvm.internal.l.a(obj2);
                this.f26091a = 1;
                if (i70.i.w(hVar, gVarF, this) == objF) {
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
    public static final class n implements i70.g<List<? extends KVOnlineOrderEntryUiModel>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i70.g f26095a;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i70.h f26096a;

            /* JADX INFO: renamed from: ed0.w3$n$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.orders.OrderDetailsViewModel$special$$inlined$map$1$2", f = "OrderDetailsViewModel.kt", l = {50}, m = "emit", v = 1)
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C0374a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f26097a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f26098b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f26099c;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                Object f26101e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                Object f26102f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                Object f26103g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                int f26104h;

                public C0374a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f26097a = obj;
                    this.f26098b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(i70.h hVar) {
                this.f26096a = hVar;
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
                    boolean r0 = r7 instanceof ed0.w3.n.a.C0374a
                    if (r0 == 0) goto L13
                    r0 = r7
                    ed0.w3$n$a$a r0 = (ed0.w3.n.a.C0374a) r0
                    int r1 = r0.f26098b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f26098b = r1
                    goto L18
                L13:
                    ed0.w3$n$a$a r0 = new ed0.w3$n$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.f26097a
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f26098b
                    r3 = 1
                    if (r2 == 0) goto L39
                    if (r2 != r3) goto L31
                    java.lang.Object r6 = r0.f26103g
                    i70.h r6 = (i70.h) r6
                    java.lang.Object r6 = r0.f26101e
                    ed0.w3$n$a$a r6 = (ed0.w3.n.a.C0374a) r6
                    l30.v.b(r7)
                    goto L69
                L31:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L39:
                    l30.v.b(r7)
                    i70.h r7 = r5.f26096a
                    r2 = r6
                    ed0.p3 r2 = (ed0.OrderDetailsUiState) r2
                    java.util.List r2 = r2.j()
                    java.lang.Object r4 = kotlin.coroutines.jvm.internal.l.a(r6)
                    r0.f26099c = r4
                    java.lang.Object r4 = kotlin.coroutines.jvm.internal.l.a(r0)
                    r0.f26101e = r4
                    java.lang.Object r6 = kotlin.coroutines.jvm.internal.l.a(r6)
                    r0.f26102f = r6
                    java.lang.Object r6 = kotlin.coroutines.jvm.internal.l.a(r7)
                    r0.f26103g = r6
                    r6 = 0
                    r0.f26104h = r6
                    r0.f26098b = r3
                    java.lang.Object r6 = r7.emit(r2, r0)
                    if (r6 != r1) goto L69
                    return r1
                L69:
                    l30.j0 r6 = l30.j0.f45804a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: ed0.w3.n.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public n(i70.g gVar) {
            this.f26095a = gVar;
        }

        @Override // i70.g
        public Object collect(i70.h<? super List<? extends KVOnlineOrderEntryUiModel>> hVar, Continuation continuation) {
            Object objCollect = this.f26095a.collect(new a(hVar), continuation);
            return objCollect == q30.b.f() ? objCollect : l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: OrderDetailsViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.orders.OrderDetailsViewModel$toggleWishlist$1", f = "OrderDetailsViewModel.kt", l = {198}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class o extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f26105a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f26106b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f26107c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Product f26108d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ w3 f26109e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Integer f26110f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ g80.c f26111g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(Product product, w3 w3Var, Integer num, g80.c cVar, Continuation<? super o> continuation) {
            super(2, continuation);
            this.f26108d = product;
            this.f26109e = w3Var;
            this.f26110f = num;
            this.f26111g = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new o(this.f26108d, this.f26109e, this.f26110f, this.f26111g, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((o) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f26107c;
            if (i11 == 0) {
                l30.v.b(obj);
                Product product = this.f26108d;
                if (product != null) {
                    w3 w3Var = this.f26109e;
                    Integer num = this.f26110f;
                    g80.c cVar = this.f26111g;
                    ie0.i0 productUseCase = w3Var.getProductUseCase();
                    this.f26105a = kotlin.coroutines.jvm.internal.l.a(product);
                    this.f26106b = 0;
                    this.f26107c = 1;
                    if (productUseCase.o(product, num, cVar, false, null, this) == objF) {
                        return objF;
                    }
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3(Application app2, OrderDetailsParams params, na0.k configurationsRepository, na0.l0 wishlistRepository, qb0.b cartSharedPreferences, na0.f cartRepository, na0.r marketplaceRepository, na0.u notifyProductsRepository, nl.kruidvat.customer.app.core.c urlManager) {
        super(app2);
        kotlin.jvm.internal.s.i(app2, "app");
        kotlin.jvm.internal.s.i(params, "params");
        kotlin.jvm.internal.s.i(configurationsRepository, "configurationsRepository");
        kotlin.jvm.internal.s.i(wishlistRepository, "wishlistRepository");
        kotlin.jvm.internal.s.i(cartSharedPreferences, "cartSharedPreferences");
        kotlin.jvm.internal.s.i(cartRepository, "cartRepository");
        kotlin.jvm.internal.s.i(marketplaceRepository, "marketplaceRepository");
        kotlin.jvm.internal.s.i(notifyProductsRepository, "notifyProductsRepository");
        kotlin.jvm.internal.s.i(urlManager, "urlManager");
        this.app = app2;
        this.params = params;
        this.configurationsRepository = configurationsRepository;
        this.wishlistRepository = wishlistRepository;
        this.cartSharedPreferences = cartSharedPreferences;
        this.cartRepository = cartRepository;
        this.marketplaceRepository = marketplaceRepository;
        this.notifyProductsRepository = notifyProductsRepository;
        this.urlManager = urlManager;
        this.orderController = l30.n.b(new z30.a() { // from class: ed0.s3
            @Override // z30.a
            public final Object invoke() {
                return w3.B0();
            }
        });
        i70.b0<OrderDetailsUiState> b0VarA = i70.r0.a(new OrderDetailsUiState(false, null, null, null, null, null, null, null, null, null, false, false, null, null, false, null, null, false, 262143, null));
        this._uiState = b0VarA;
        this.uiState = i70.i.b(b0VarA);
        this.productController = l30.n.b(new z30.a() { // from class: ed0.t3
            @Override // z30.a
            public final Object invoke() {
                return w3.C0();
            }
        });
        this.cartController = l30.n.b(new z30.a() { // from class: ed0.u3
            @Override // z30.a
            public final Object invoke() {
                return w3.T();
            }
        });
        this.contactController = l30.n.b(new z30.a() { // from class: ed0.v3
            @Override // z30.a
            public final Object invoke() {
                return w3.Z();
            }
        });
        U();
        o0();
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new a(null), 2, null);
        this.productUseCase = new ie0.i0(app2, androidx.view.e1.a(this), cartRepository, wishlistRepository, marketplaceRepository, notifyProductsRepository, configurationsRepository, urlManager, null, 256, null);
        this.hasReorderProductsInCart = i70.i.V(i70.i.m(cartRepository.M(), i70.i.q(new n(b0VarA)), new k(null)), androidx.view.e1.a(this), l0.Companion.b(i70.l0.INSTANCE, 5000L, 0L, 2, null), Boolean.FALSE);
        this.purchasedProductsUiState = i70.i.Y(i70.i.q(i70.i.A(i70.i.L(i70.i.A(b0VarA), new l(null)))), new m(null, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrderController B0() {
        return KVApp.INSTANCE.getApis().getOrderController();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductController C0() {
        return KVApp.INSTANCE.getApis().getProductController();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G0(w3 w3Var, int i11) {
        c.EventUiState value;
        c.EventUiState eventUiState;
        i70.b0<c.EventUiState> b0VarZ = w3Var.z();
        do {
            value = b0VarZ.getValue();
            eventUiState = value;
        } while (!b0VarZ.d(value, eventUiState.a(C3837g5.s(kotlin.collections.u.Q0(eventUiState.b(), new c.a.CartWarnings(new OrderWarning(i11, OrderWarning.a.MAXIMALE)))))));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H0(Product product, int i11, int i12, Integer num, g80.c cVar) {
        d80.a.f23479a.h(product, i11, i12, num, cVar);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CartController T() {
        return KVApp.INSTANCE.getApis().getCartController();
    }

    private final void U() {
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new c(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContactController Z() {
        return KVApp.INSTANCE.getApis().getContactController();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ContactController b0() {
        return (ContactController) this.contactController.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<DeliveryOrderEntryGroupUiModel> c0(KVOrderDetailUiModel orderDetail) throws ParseException {
        ArrayList arrayList;
        ArrayList arrayList2;
        List<OrderEntry> entries;
        List<DeliveryOrderEntryGroup> listB = orderDetail.b();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : listB) {
            DeliveryOrderEntryGroup deliveryOrderEntryGroup = (DeliveryOrderEntryGroup) obj;
            Boolean marketplace = deliveryOrderEntryGroup.getMarketplace();
            Boolean bool = Boolean.TRUE;
            if (!kotlin.jvm.internal.s.e(marketplace, bool) && !kotlin.jvm.internal.s.e(deliveryOrderEntryGroup.getDigital(), bool)) {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : listB) {
            DeliveryOrderEntryGroup deliveryOrderEntryGroup2 = (DeliveryOrderEntryGroup) obj2;
            Boolean marketplace2 = deliveryOrderEntryGroup2.getMarketplace();
            Boolean bool2 = Boolean.TRUE;
            if (kotlin.jvm.internal.s.e(marketplace2, bool2) && !kotlin.jvm.internal.s.e(deliveryOrderEntryGroup2.getDigital(), bool2) && (entries = deliveryOrderEntryGroup2.getEntries()) != null && !entries.isEmpty()) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : listB) {
            DeliveryOrderEntryGroup deliveryOrderEntryGroup3 = (DeliveryOrderEntryGroup) obj3;
            Boolean marketplace3 = deliveryOrderEntryGroup3.getMarketplace();
            Boolean bool3 = Boolean.TRUE;
            if (!kotlin.jvm.internal.s.e(marketplace3, bool3) && kotlin.jvm.internal.s.e(deliveryOrderEntryGroup3.getDigital(), bool3)) {
                arrayList5.add(obj3);
            }
        }
        int size = arrayList3.size() + arrayList4.size() + arrayList5.size();
        boolean z11 = false;
        boolean z12 = (arrayList3.isEmpty() || arrayList4.isEmpty() || !arrayList5.isEmpty()) ? false : true;
        boolean z13 = (arrayList3.isEmpty() || arrayList5.isEmpty() || !arrayList4.isEmpty()) ? false : true;
        boolean z14 = (arrayList3.isEmpty() || arrayList4.isEmpty() || arrayList5.isEmpty()) ? false : true;
        boolean z15 = (arrayList4.isEmpty() || arrayList5.isEmpty() || !arrayList3.isEmpty()) ? false : true;
        boolean z16 = !arrayList3.isEmpty() && arrayList4.isEmpty() && arrayList5.isEmpty();
        boolean z17 = arrayList3.isEmpty() && !arrayList4.isEmpty() && arrayList5.isEmpty();
        if (arrayList3.isEmpty() && arrayList4.isEmpty() && !arrayList5.isEmpty()) {
            z11 = true;
        }
        List<Consignment> consignments = orderDetail.getOrder().getConsignments();
        if (consignments == null) {
            return kotlin.collections.u.n();
        }
        boolean z18 = z14;
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        if (z12) {
            ArrayList arrayList9 = new ArrayList();
            for (Object obj4 : consignments) {
                Consignment consignment = (Consignment) obj4;
                ArrayList arrayList10 = new ArrayList(kotlin.collections.u.y(arrayList3, 10));
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    arrayList10.add(((DeliveryOrderEntryGroup) it.next()).getConsignmentCode());
                }
                if (arrayList10.contains(consignment.getCode())) {
                    arrayList9.add(obj4);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList11 = new ArrayList();
            for (Object obj5 : arrayList9) {
                if (hashSet.add(((Consignment) obj5).getCode())) {
                    arrayList11.add(obj5);
                }
            }
            j0(orderDetail, arrayList3, arrayList11, size, arrayList6);
            arrayList = arrayList6;
            ArrayList arrayList12 = new ArrayList();
            for (Object obj6 : consignments) {
                Consignment consignment2 = (Consignment) obj6;
                ArrayList arrayList13 = new ArrayList(kotlin.collections.u.y(arrayList4, 10));
                Iterator it2 = arrayList4.iterator();
                while (it2.hasNext()) {
                    arrayList13.add(((DeliveryOrderEntryGroup) it2.next()).getConsignmentCode());
                }
                if (arrayList13.contains(consignment2.getCode())) {
                    arrayList12.add(obj6);
                }
            }
            HashSet hashSet2 = new HashSet();
            ArrayList arrayList14 = new ArrayList();
            for (Object obj7 : arrayList12) {
                if (hashSet2.add(((Consignment) obj7).getCode())) {
                    arrayList14.add(obj7);
                }
            }
            y0(orderDetail, arrayList3, arrayList4, arrayList14, size, arrayList7);
            arrayList2 = arrayList8;
        } else {
            arrayList = arrayList6;
            if (z13) {
                ArrayList arrayList15 = new ArrayList();
                for (Object obj8 : consignments) {
                    Consignment consignment3 = (Consignment) obj8;
                    ArrayList arrayList16 = new ArrayList(kotlin.collections.u.y(arrayList3, 10));
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        arrayList16.add(((DeliveryOrderEntryGroup) it3.next()).getConsignmentCode());
                    }
                    if (arrayList16.contains(consignment3.getCode())) {
                        arrayList15.add(obj8);
                    }
                }
                HashSet hashSet3 = new HashSet();
                ArrayList arrayList17 = new ArrayList();
                for (Object obj9 : arrayList15) {
                    if (hashSet3.add(((Consignment) obj9).getCode())) {
                        arrayList17.add(obj9);
                    }
                }
                j0(orderDetail, arrayList3, arrayList17, size, arrayList);
                ArrayList arrayList18 = new ArrayList();
                for (Object obj10 : consignments) {
                    Consignment consignment4 = (Consignment) obj10;
                    ArrayList arrayList19 = new ArrayList(kotlin.collections.u.y(arrayList5, 10));
                    Iterator it4 = arrayList5.iterator();
                    while (it4.hasNext()) {
                        arrayList19.add(((DeliveryOrderEntryGroup) it4.next()).getConsignmentCode());
                    }
                    if (arrayList19.contains(consignment4.getCode())) {
                        arrayList18.add(obj10);
                    }
                }
                HashSet hashSet4 = new HashSet();
                ArrayList arrayList20 = new ArrayList();
                for (Object obj11 : arrayList18) {
                    if (hashSet4.add(((Consignment) obj11).getCode())) {
                        arrayList20.add(obj11);
                    }
                }
                arrayList2 = arrayList8;
                f0(orderDetail, arrayList3, arrayList4, arrayList5, arrayList20, size, arrayList2);
            } else {
                arrayList2 = arrayList8;
                if (z15) {
                    ArrayList arrayList21 = new ArrayList();
                    for (Object obj12 : consignments) {
                        Consignment consignment5 = (Consignment) obj12;
                        ArrayList arrayList22 = new ArrayList(kotlin.collections.u.y(arrayList4, 10));
                        Iterator it5 = arrayList4.iterator();
                        while (it5.hasNext()) {
                            arrayList22.add(((DeliveryOrderEntryGroup) it5.next()).getConsignmentCode());
                        }
                        if (arrayList22.contains(consignment5.getCode())) {
                            arrayList21.add(obj12);
                        }
                    }
                    HashSet hashSet5 = new HashSet();
                    ArrayList arrayList23 = new ArrayList();
                    for (Object obj13 : arrayList21) {
                        if (hashSet5.add(((Consignment) obj13).getCode())) {
                            arrayList23.add(obj13);
                        }
                    }
                    y0(orderDetail, arrayList3, arrayList4, arrayList23, size, arrayList7);
                    ArrayList arrayList24 = new ArrayList();
                    for (Object obj14 : consignments) {
                        Consignment consignment6 = (Consignment) obj14;
                        ArrayList arrayList25 = new ArrayList(kotlin.collections.u.y(arrayList5, 10));
                        Iterator it6 = arrayList5.iterator();
                        while (it6.hasNext()) {
                            arrayList25.add(((DeliveryOrderEntryGroup) it6.next()).getConsignmentCode());
                        }
                        if (arrayList25.contains(consignment6.getCode())) {
                            arrayList24.add(obj14);
                        }
                    }
                    HashSet hashSet6 = new HashSet();
                    ArrayList arrayList26 = new ArrayList();
                    for (Object obj15 : arrayList24) {
                        if (hashSet6.add(((Consignment) obj15).getCode())) {
                            arrayList26.add(obj15);
                        }
                    }
                    f0(orderDetail, arrayList3, arrayList4, arrayList5, arrayList26, size, arrayList2);
                } else if (z18) {
                    ArrayList arrayList27 = new ArrayList();
                    for (Object obj16 : consignments) {
                        Consignment consignment7 = (Consignment) obj16;
                        ArrayList arrayList28 = new ArrayList(kotlin.collections.u.y(arrayList3, 10));
                        Iterator it7 = arrayList3.iterator();
                        while (it7.hasNext()) {
                            arrayList28.add(((DeliveryOrderEntryGroup) it7.next()).getConsignmentCode());
                        }
                        if (arrayList28.contains(consignment7.getCode())) {
                            arrayList27.add(obj16);
                        }
                    }
                    HashSet hashSet7 = new HashSet();
                    ArrayList arrayList29 = new ArrayList();
                    for (Object obj17 : arrayList27) {
                        if (hashSet7.add(((Consignment) obj17).getCode())) {
                            arrayList29.add(obj17);
                        }
                    }
                    j0(orderDetail, arrayList3, arrayList29, size, arrayList);
                    ArrayList arrayList30 = new ArrayList();
                    for (Object obj18 : consignments) {
                        Consignment consignment8 = (Consignment) obj18;
                        ArrayList arrayList31 = new ArrayList(kotlin.collections.u.y(arrayList4, 10));
                        Iterator it8 = arrayList4.iterator();
                        while (it8.hasNext()) {
                            arrayList31.add(((DeliveryOrderEntryGroup) it8.next()).getConsignmentCode());
                        }
                        if (arrayList31.contains(consignment8.getCode())) {
                            arrayList30.add(obj18);
                        }
                    }
                    HashSet hashSet8 = new HashSet();
                    ArrayList arrayList32 = new ArrayList();
                    for (Object obj19 : arrayList30) {
                        if (hashSet8.add(((Consignment) obj19).getCode())) {
                            arrayList32.add(obj19);
                        }
                    }
                    y0(orderDetail, arrayList3, arrayList4, arrayList32, size, arrayList7);
                    ArrayList arrayList33 = new ArrayList();
                    for (Object obj20 : consignments) {
                        Consignment consignment9 = (Consignment) obj20;
                        ArrayList arrayList34 = new ArrayList(kotlin.collections.u.y(arrayList5, 10));
                        Iterator it9 = arrayList5.iterator();
                        while (it9.hasNext()) {
                            arrayList34.add(((DeliveryOrderEntryGroup) it9.next()).getConsignmentCode());
                        }
                        if (arrayList34.contains(consignment9.getCode())) {
                            arrayList33.add(obj20);
                        }
                    }
                    HashSet hashSet9 = new HashSet();
                    ArrayList arrayList35 = new ArrayList();
                    for (Object obj21 : arrayList33) {
                        if (hashSet9.add(((Consignment) obj21).getCode())) {
                            arrayList35.add(obj21);
                        }
                    }
                    f0(orderDetail, arrayList3, arrayList4, arrayList5, arrayList35, size, arrayList2);
                } else if (z16) {
                    ArrayList arrayList36 = new ArrayList();
                    for (Object obj22 : consignments) {
                        Consignment consignment10 = (Consignment) obj22;
                        ArrayList arrayList37 = new ArrayList(kotlin.collections.u.y(arrayList3, 10));
                        Iterator it10 = arrayList3.iterator();
                        while (it10.hasNext()) {
                            arrayList37.add(((DeliveryOrderEntryGroup) it10.next()).getConsignmentCode());
                        }
                        if (arrayList37.contains(consignment10.getCode())) {
                            arrayList36.add(obj22);
                        }
                    }
                    HashSet hashSet10 = new HashSet();
                    ArrayList arrayList38 = new ArrayList();
                    for (Object obj23 : arrayList36) {
                        if (hashSet10.add(((Consignment) obj23).getCode())) {
                            arrayList38.add(obj23);
                        }
                    }
                    j0(orderDetail, arrayList3, arrayList38, size, arrayList);
                } else if (z17) {
                    ArrayList arrayList39 = new ArrayList();
                    for (Object obj24 : consignments) {
                        Consignment consignment11 = (Consignment) obj24;
                        ArrayList arrayList40 = new ArrayList(kotlin.collections.u.y(arrayList4, 10));
                        Iterator it11 = arrayList4.iterator();
                        while (it11.hasNext()) {
                            arrayList40.add(((DeliveryOrderEntryGroup) it11.next()).getConsignmentCode());
                        }
                        if (arrayList40.contains(consignment11.getCode())) {
                            arrayList39.add(obj24);
                        }
                    }
                    HashSet hashSet11 = new HashSet();
                    ArrayList arrayList41 = new ArrayList();
                    for (Object obj25 : arrayList39) {
                        if (hashSet11.add(((Consignment) obj25).getCode())) {
                            arrayList41.add(obj25);
                        }
                    }
                    y0(orderDetail, arrayList3, arrayList4, arrayList41, size, arrayList7);
                } else if (z11) {
                    ArrayList arrayList42 = new ArrayList();
                    for (Object obj26 : consignments) {
                        Consignment consignment12 = (Consignment) obj26;
                        ArrayList arrayList43 = new ArrayList(kotlin.collections.u.y(arrayList5, 10));
                        Iterator it12 = arrayList5.iterator();
                        while (it12.hasNext()) {
                            arrayList43.add(((DeliveryOrderEntryGroup) it12.next()).getConsignmentCode());
                        }
                        if (arrayList43.contains(consignment12.getCode())) {
                            arrayList42.add(obj26);
                        }
                    }
                    HashSet hashSet12 = new HashSet();
                    ArrayList arrayList44 = new ArrayList();
                    for (Object obj27 : arrayList42) {
                        if (hashSet12.add(((Consignment) obj27).getCode())) {
                            arrayList44.add(obj27);
                        }
                    }
                    f0(orderDetail, arrayList3, arrayList4, arrayList5, arrayList44, size, arrayList2);
                }
            }
        }
        List listC = kotlin.collections.u.c();
        listC.addAll(arrayList);
        listC.addAll(arrayList7);
        listC.addAll(arrayList2);
        return kotlin.collections.u.a(listC);
    }

    private final String d0(Order order, boolean isOnlyTp) {
        String lastName;
        String middleName;
        String firstName;
        StringBuilder sb2 = new StringBuilder();
        Address deliveryAddress = isOnlyTp ? order.getDeliveryAddress() : order.getMarketplaceDeliveryAddress();
        if (deliveryAddress != null && (firstName = deliveryAddress.getFirstName()) != null) {
            sb2.append(firstName);
            sb2.append(" ");
        }
        if (deliveryAddress != null && (middleName = deliveryAddress.getMiddleName()) != null) {
            sb2.append(middleName);
            sb2.append(" ");
        }
        if (deliveryAddress != null && (lastName = deliveryAddress.getLastName()) != null) {
            sb2.append(lastName);
        }
        return sb2.toString();
    }

    static /* synthetic */ String e0(w3 w3Var, Order order, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return w3Var.d0(order, z11);
    }

    private final void f0(KVOrderDetailUiModel orderDetail, List<DeliveryOrderEntryGroup> firstPartyDeliveryOrderGroups, List<DeliveryOrderEntryGroup> thirdPartyDeliveryOrderGroups, List<DeliveryOrderEntryGroup> digitalDeliveryOrderGroups, List<Consignment> digitalConsignments, int totalStepsNumber, List<DeliveryOrderEntryGroupUiModel> orderDetailDigitalItems) {
        a5 a5Var;
        Object next;
        ed0.i next2;
        int i11 = 0;
        for (Object obj : digitalConsignments) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.u.x();
            }
            Consignment consignment = (Consignment) obj;
            Iterator<T> it = digitalDeliveryOrderGroups.iterator();
            while (true) {
                a5Var = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (kotlin.jvm.internal.s.e(((DeliveryOrderEntryGroup) next).getConsignmentCode(), consignment.getCode())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            DeliveryOrderEntryGroup deliveryOrderEntryGroup = (DeliveryOrderEntryGroup) next;
            if (deliveryOrderEntryGroup != null) {
                Iterator<ed0.i> it2 = ed0.i.b().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (kotlin.jvm.internal.s.e(next2.getStatusName(), consignment.getStatus())) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                ed0.i iVar = next2;
                Iterator<a5> it3 = a5.b().iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    a5 next3 = it3.next();
                    String statusName = next3.getStatusName();
                    Locale locale = Locale.ROOT;
                    String upperCase = statusName.toUpperCase(locale);
                    kotlin.jvm.internal.s.h(upperCase, "toUpperCase(...)");
                    String upperCase2 = orderDetail.getStatusDisplay().toUpperCase(locale);
                    kotlin.jvm.internal.s.h(upperCase2, "toUpperCase(...)");
                    if (kotlin.jvm.internal.s.e(upperCase, upperCase2)) {
                        a5Var = next3;
                        break;
                    }
                }
                a5 a5Var2 = a5Var;
                if (a5Var2 == null) {
                    a5Var2 = a5.UNDETERMINED;
                }
                String string = totalStepsNumber > 1 ? this.app.getString(iVar != null ? iVar.getMultipleDescription() : a5Var2.getSingleDescription(), Integer.valueOf(firstPartyDeliveryOrderGroups.size() + i12 + thirdPartyDeliveryOrderGroups.size()), Integer.valueOf(totalStepsNumber)) : this.app.getString(iVar != null ? iVar.getSingleDescription() : a5Var2.getSingleDescription());
                kotlin.jvm.internal.s.f(string);
                orderDetailDigitalItems.add(DeliveryOrderEntryGroupUiModel.b(p6.c(deliveryOrderEntryGroup, 1, string, this.app.getString(nl.kruidvat.voordeelkaart.R.string.fp_checkout_seller), null, n6.DIGITAL, 8, null), null, 0, null, null, null, consignment.getPackages(), null, false, null, null, null, null, g0(orderDetail), null, null, iVar, null, 94175, null));
            }
            i11 = i12;
        }
    }

    private final x5.e g0(KVOrderDetailUiModel order) {
        Principal user = order.getOrder().getUser();
        String uid = user != null ? user.getUid() : null;
        if (uid == null) {
            uid = "";
        }
        e.b bVar = new e.b(0, 1, null);
        long jU0 = ce0.a.u0();
        long jG = l6.x.g(16);
        b6.m mVarA = ce0.c.a();
        FontWeight.Companion companion = FontWeight.INSTANCE;
        int iQ = bVar.q(new SpanStyle(jU0, jG, companion.h(), null, null, mVarA, null, 0L, null, null, null, 0L, null, null, null, null, 65496, null));
        try {
            String string = this.app.getString(nl.kruidvat.voordeelkaart.R.string.digital_text);
            kotlin.jvm.internal.s.h(string, "getString(...)");
            bVar.h(string);
            l30.j0 j0Var = l30.j0.f45804a;
            bVar.n(iQ);
            iQ = bVar.q(new SpanStyle(ce0.a.u0(), l6.x.g(16), companion.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, null, 65496, null));
            try {
                bVar.h(" " + uid);
                bVar.n(iQ);
                return bVar.r();
            } finally {
            }
        } finally {
        }
    }

    private final String i0(Address address) {
        String line1 = address.getLine1();
        String line2 = address.getLine2();
        if (line2 == null) {
            line2 = "";
        }
        String postalCode = address.getPostalCode();
        String town = address.getTown();
        if (town == null) {
            town = "";
        }
        String pobox = address.getPobox();
        String str = pobox != null ? pobox : "";
        StringBuilder sb2 = new StringBuilder();
        if (line1 != null) {
            sb2.append(line1);
            sb2.append(" ");
            if (line2.length() > 0) {
                sb2.append(line2);
            }
            if (str.length() > 0) {
                sb2.append(" " + str);
            }
            sb2.append("\n");
        }
        if (postalCode != null) {
            sb2.append(postalCode);
            sb2.append(", ");
            sb2.append(town);
        }
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x020a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0206  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void j0(lb0.KVOrderDetailUiModel r37, java.util.List<com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryOrderEntryGroup> r38, java.util.List<com.ovolab.asw.consumer2.network.model.order.Consignment> r39, int r40, java.util.List<sb0.DeliveryOrderEntryGroupUiModel> r41) throws java.text.ParseException {
        /*
            Method dump skipped, instruction units count: 567
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ed0.w3.j0(lb0.d, java.util.List, java.util.List, int, java.util.List):void");
    }

    private final String k0(Order order) throws ParseException {
        String date;
        DeliveryPromise deliveryPromise = order.getDeliveryPromise();
        if (deliveryPromise != null && sb0.y.d(deliveryPromise)) {
            String string = this.app.getString(nl.kruidvat.voordeelkaart.R.string.checkout_fallback_hd_slot_title, this.configurationsRepository.d(aa0.a.DeliveryHomeFallbackMinDaysHybrisKey), this.configurationsRepository.d(aa0.a.DeliveryHomeFallbackMaxDaysHybrisKey));
            kotlin.jvm.internal.s.h(string, "getString(...)");
            return string;
        }
        DeliverySlot deliverySlot = order.getDeliverySlot();
        if (deliverySlot != null && (date = deliverySlot.getDate()) != null) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("EEEE dd MMMM", Locale.getDefault());
            Date date2 = simpleDateFormat.parse(date);
            if (date2 != null) {
                String str = this.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_1p_delivery_date, simpleDateFormat2.format(date2)) + "\n" + deliverySlot.getFrom() + " - " + deliverySlot.getTo();
                if (str != null) {
                    return str;
                }
            }
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m0(String shopId) {
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new g(shopId, this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OrderController n0() {
        return (OrderController) this.orderController.getValue();
    }

    private final void o0() {
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new h(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<KVOrderEntriesUiModel> p0(KVOrderDetailUiModel order) {
        int i11;
        Object next;
        ed0.i next2;
        int i12;
        Object next3;
        List<OrderEntry> unconsignedEntries = order.getOrder().getUnconsignedEntries();
        if (unconsignedEntries == null) {
            unconsignedEntries = kotlin.collections.u.n();
        }
        if (!unconsignedEntries.isEmpty()) {
            return kotlin.collections.u.e(new KVOrderEntriesUiModel(null, null, false, null, null, null, null, null, lb0.g.e(unconsignedEntries), 255, null));
        }
        List<DeliveryOrderEntryGroup> listB = order.b();
        List<Consignment> consignments = order.getOrder().getConsignments();
        if (consignments == null) {
            return kotlin.collections.u.n();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listB) {
            DeliveryOrderEntryGroup deliveryOrderEntryGroup = (DeliveryOrderEntryGroup) obj;
            Boolean marketplace = deliveryOrderEntryGroup.getMarketplace();
            Boolean bool = Boolean.TRUE;
            if (!kotlin.jvm.internal.s.e(marketplace, bool) && !kotlin.jvm.internal.s.e(deliveryOrderEntryGroup.getDigital(), bool)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            DeliveryOrderEntryGroup deliveryOrderEntryGroup2 = (DeliveryOrderEntryGroup) obj2;
            ArrayList arrayList4 = new ArrayList(kotlin.collections.u.y(consignments, 10));
            Iterator<T> it = consignments.iterator();
            while (it.hasNext()) {
                arrayList4.add(((Consignment) it.next()).getCode());
            }
            if (arrayList4.contains(deliveryOrderEntryGroup2.getConsignmentCode())) {
                arrayList3.add(obj2);
            }
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList.add((DeliveryOrderEntryGroup) it2.next());
        }
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        for (Object obj3 : listB) {
            DeliveryOrderEntryGroup deliveryOrderEntryGroup3 = (DeliveryOrderEntryGroup) obj3;
            Boolean marketplace2 = deliveryOrderEntryGroup3.getMarketplace();
            Boolean bool2 = Boolean.TRUE;
            if (kotlin.jvm.internal.s.e(marketplace2, bool2) && !kotlin.jvm.internal.s.e(deliveryOrderEntryGroup3.getDigital(), bool2)) {
                arrayList6.add(obj3);
            }
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj4 : arrayList6) {
            DeliveryOrderEntryGroup deliveryOrderEntryGroup4 = (DeliveryOrderEntryGroup) obj4;
            ArrayList arrayList8 = new ArrayList(kotlin.collections.u.y(consignments, 10));
            Iterator<T> it3 = consignments.iterator();
            while (it3.hasNext()) {
                arrayList8.add(((Consignment) it3.next()).getCode());
            }
            if (arrayList8.contains(deliveryOrderEntryGroup4.getConsignmentCode())) {
                arrayList7.add(obj4);
            }
        }
        Iterator it4 = arrayList7.iterator();
        while (it4.hasNext()) {
            arrayList5.add((DeliveryOrderEntryGroup) it4.next());
        }
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        for (Object obj5 : listB) {
            if (kotlin.jvm.internal.s.e(((DeliveryOrderEntryGroup) obj5).getDigital(), Boolean.TRUE)) {
                arrayList10.add(obj5);
            }
        }
        ArrayList arrayList11 = new ArrayList();
        for (Object obj6 : arrayList10) {
            DeliveryOrderEntryGroup deliveryOrderEntryGroup5 = (DeliveryOrderEntryGroup) obj6;
            ArrayList arrayList12 = new ArrayList(kotlin.collections.u.y(consignments, 10));
            Iterator<T> it5 = consignments.iterator();
            while (it5.hasNext()) {
                arrayList12.add(((Consignment) it5.next()).getCode());
            }
            if (arrayList12.contains(deliveryOrderEntryGroup5.getConsignmentCode())) {
                arrayList11.add(obj6);
            }
        }
        Iterator it6 = arrayList11.iterator();
        while (it6.hasNext()) {
            arrayList9.add((DeliveryOrderEntryGroup) it6.next());
        }
        int size = arrayList5.size() + arrayList.size() + arrayList9.size();
        List listC = kotlin.collections.u.c();
        boolean zIsEmpty = arrayList.isEmpty();
        int i13 = nl.kruidvat.voordeelkaart.R.string.order_confirmation_consignment_list_title;
        if (!zIsEmpty) {
            ArrayList arrayList13 = new ArrayList(kotlin.collections.u.y(arrayList, 10));
            int i14 = 0;
            for (Object obj7 : arrayList) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    kotlin.collections.u.x();
                }
                String string = this.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_consignment_list_title, Integer.valueOf(i15), Integer.valueOf(size));
                String string2 = this.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_1p_seller);
                n6 n6Var = n6.FP;
                List<OrderEntry> entries = ((DeliveryOrderEntryGroup) obj7).getEntries();
                if (entries == null) {
                    entries = kotlin.collections.u.n();
                }
                arrayList13.add(new KVOrderEntriesUiModel(string, string2, false, null, null, n6Var, null, null, lb0.g.e(entries), 220, null));
                i14 = i15;
            }
            listC.addAll(arrayList13);
        }
        if (arrayList5.isEmpty()) {
            i11 = size;
        } else {
            Iterator<T> it7 = consignments.iterator();
            while (true) {
                if (!it7.hasNext()) {
                    next = null;
                    break;
                }
                next = it7.next();
                Consignment consignment = (Consignment) next;
                ArrayList arrayList14 = new ArrayList(kotlin.collections.u.y(arrayList5, 10));
                Iterator it8 = arrayList5.iterator();
                while (it8.hasNext()) {
                    arrayList14.add(((DeliveryOrderEntryGroup) it8.next()).getConsignmentCode());
                }
                if (arrayList14.contains(consignment.getCode())) {
                    break;
                }
            }
            Consignment consignment2 = (Consignment) next;
            String status = consignment2 != null ? consignment2.getStatus() : null;
            Iterator<ed0.i> it9 = ed0.i.b().iterator();
            while (true) {
                if (!it9.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it9.next();
                if (kotlin.jvm.internal.s.e(next2.getStatusName(), status)) {
                    break;
                }
            }
            ed0.i iVar = next2;
            if (iVar == null) {
                iVar = ed0.i.UNKNOWN;
            }
            ed0.i iVar2 = iVar;
            ArrayList arrayList15 = new ArrayList(kotlin.collections.u.y(arrayList5, 10));
            int i16 = 0;
            for (Object obj8 : arrayList5) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    kotlin.collections.u.x();
                }
                DeliveryOrderEntryGroup deliveryOrderEntryGroup6 = (DeliveryOrderEntryGroup) obj8;
                String string3 = this.app.getString(i13, Integer.valueOf(i17 + arrayList.size()), Integer.valueOf(size));
                Application application = this.app;
                String shopName = deliveryOrderEntryGroup6.getShopName();
                if (shopName == null) {
                    shopName = "";
                }
                String string4 = application.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_3p_seller, shopName);
                n6 n6Var2 = n6.TP;
                String shopId = deliveryOrderEntryGroup6.getShopId();
                Iterator<T> it10 = consignments.iterator();
                while (true) {
                    if (!it10.hasNext()) {
                        i12 = size;
                        next3 = null;
                        break;
                    }
                    next3 = it10.next();
                    Consignment consignment3 = (Consignment) next3;
                    i12 = size;
                    ArrayList arrayList16 = new ArrayList(kotlin.collections.u.y(arrayList5, 10));
                    Iterator it11 = arrayList5.iterator();
                    while (it11.hasNext()) {
                        arrayList16.add(((DeliveryOrderEntryGroup) it11.next()).getConsignmentCode());
                    }
                    if (arrayList16.contains(consignment3.getCode())) {
                        break;
                    }
                    size = i12;
                }
                Consignment consignment4 = (Consignment) next3;
                String code = consignment4 != null ? consignment4.getCode() : null;
                List<OrderEntry> entries2 = deliveryOrderEntryGroup6.getEntries();
                if (entries2 == null) {
                    entries2 = kotlin.collections.u.n();
                }
                arrayList15.add(new KVOrderEntriesUiModel(string3, string4, false, null, shopId, n6Var2, iVar2, code, lb0.g.e(entries2), 12, null));
                i16 = i17;
                size = i12;
                i13 = nl.kruidvat.voordeelkaart.R.string.order_confirmation_consignment_list_title;
            }
            i11 = size;
            listC.addAll(arrayList15);
        }
        if (!arrayList9.isEmpty()) {
            ArrayList arrayList17 = new ArrayList(kotlin.collections.u.y(arrayList9, 10));
            int i18 = 0;
            for (Object obj9 : arrayList9) {
                int i19 = i18 + 1;
                if (i18 < 0) {
                    kotlin.collections.u.x();
                }
                String string5 = this.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_consignment_list_title, Integer.valueOf(arrayList.size() + i19 + arrayList5.size()), Integer.valueOf(i11));
                String string6 = this.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_digital_seller);
                n6 n6Var3 = n6.DIGITAL;
                List<OrderEntry> entries3 = ((DeliveryOrderEntryGroup) obj9).getEntries();
                if (entries3 == null) {
                    entries3 = kotlin.collections.u.n();
                }
                arrayList17.add(new KVOrderEntriesUiModel(string5, string6, false, null, null, n6Var3, null, null, lb0.g.e(entries3), 220, null));
                i18 = i19;
            }
            listC.addAll(arrayList17);
        }
        return kotlin.collections.u.a(listC);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
    
        r8 = r8.getDeliveryPromiseStart();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String q0(com.ovolab.asw.consumer2.network.model.order.Order r8, ed0.i r9) {
        /*
            r7 = this;
            ed0.i r0 = ed0.i.PICKUP_COMPLETE
            if (r9 != r0) goto Le
            android.app.Application r8 = r7.app
            r9 = 2131953847(0x7f1308b7, float:1.9544177E38)
            java.lang.String r8 = r8.getString(r9)
            return r8
        Le:
            com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryPromise r9 = r8.getDeliveryPromise()
            if (r9 == 0) goto L39
            boolean r9 = sb0.y.d(r9)
            r0 = 1
            if (r9 != r0) goto L39
            android.app.Application r8 = r7.app
            na0.k r9 = r7.configurationsRepository
            aa0.a r0 = aa0.a.DeliveryPickupFallbackMinDaysHybrisKey
            java.lang.String r9 = r9.d(r0)
            na0.k r0 = r7.configurationsRepository
            aa0.a r1 = aa0.a.DeliveryPickupFallbackMaxDaysHybrisKey
            java.lang.String r0 = r0.d(r1)
            java.lang.Object[] r9 = new java.lang.Object[]{r9, r0}
            r0 = 2131952214(0x7f130256, float:1.9540864E38)
            java.lang.String r8 = r8.getString(r0, r9)
            return r8
        L39:
            com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryPromise r8 = r8.getDeliveryPromise()
            if (r8 == 0) goto L89
            java.lang.String r8 = r8.getDeliveryPromiseStart()
            if (r8 != 0) goto L46
            goto L89
        L46:
            j$.time.format.DateTimeFormatter r9 = j$.time.format.DateTimeFormatter.ISO_DATE_TIME     // Catch: java.lang.Exception -> L7b
            j$.time.temporal.TemporalAccessor r9 = r9.parse(r8)     // Catch: java.lang.Exception -> L7b
            j$.time.format.DateTimeFormatterBuilder r0 = new j$.time.format.DateTimeFormatterBuilder     // Catch: java.lang.Exception -> L7b
            r0.<init>()     // Catch: java.lang.Exception -> L7b
            java.lang.String r1 = "EEEE dd MMMM"
            j$.time.format.DateTimeFormatterBuilder r0 = r0.appendPattern(r1)     // Catch: java.lang.Exception -> L7b
            java.util.Locale r1 = java.util.Locale.getDefault()     // Catch: java.lang.Exception -> L7b
            j$.time.format.DateTimeFormatter r0 = r0.toFormatter(r1)     // Catch: java.lang.Exception -> L7b
            j$.time.ZoneId r1 = kotlin.C1429j.a()     // Catch: java.lang.Exception -> L7b
            j$.time.format.DateTimeFormatter r0 = r0.withZone(r1)     // Catch: java.lang.Exception -> L7b
            java.lang.String r1 = r0.format(r9)     // Catch: java.lang.Exception -> L7b
            java.lang.String r9 = "format(...)"
            kotlin.jvm.internal.s.h(r1, r9)     // Catch: java.lang.Exception -> L7b
            java.lang.String r2 = "."
            java.lang.String r3 = ""
            r5 = 4
            r6 = 0
            r4 = 0
            java.lang.String r8 = x60.r.P(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> L7b
        L7b:
            android.app.Application r9 = r7.app
            r0 = 2131953133(0x7f1305ed, float:1.9542728E38)
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            java.lang.String r8 = r9.getString(r0, r8)
            return r8
        L89:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ed0.w3.q0(com.ovolab.asw.consumer2.network.model.order.Order, ed0.i):java.lang.String");
    }

    private final long r0(Order order, ed0.i status) {
        String deliveryPromiseStart;
        int i11 = b.f26056a[status.ordinal()];
        if (i11 != 1) {
            return i11 != 2 ? ce0.a.u0() : ce0.a.p0();
        }
        DeliveryPromise deliveryPromise = order.getDeliveryPromise();
        if (deliveryPromise == null || (deliveryPromiseStart = deliveryPromise.getDeliveryPromiseStart()) == null) {
            return ce0.a.u0();
        }
        try {
            return ChronoUnit.DAYS.between(C1429j.b(), LocalDate.from(DateTimeFormatter.ISO_DATE_TIME.parse(deliveryPromiseStart))) > 10 ? ce0.a.y0() : ce0.a.z();
        } catch (Exception unused) {
            return ce0.a.u0();
        }
    }

    private final long s0(Order order, a5 status) {
        String deliveryPromiseStart;
        int i11 = b.f26057b[status.ordinal()];
        if (i11 != 1) {
            return i11 != 2 ? ce0.a.u0() : ce0.a.p0();
        }
        DeliveryPromise deliveryPromise = order.getDeliveryPromise();
        if (deliveryPromise == null || (deliveryPromiseStart = deliveryPromise.getDeliveryPromiseStart()) == null) {
            return ce0.a.u0();
        }
        try {
            return ChronoUnit.DAYS.between(C1429j.b(), LocalDate.from(DateTimeFormatter.ISO_DATE_TIME.parse(deliveryPromiseStart))) > 10 ? ce0.a.y0() : ce0.a.z();
        } catch (Exception unused) {
            return ce0.a.u0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProductController t0() {
        return (ProductController) this.productController.getValue();
    }

    private final void y0(KVOrderDetailUiModel orderDetail, List<DeliveryOrderEntryGroup> firstPartyDeliveryOrderGroups, List<DeliveryOrderEntryGroup> thirdPartyDeliveryOrderGroups, List<Consignment> tpConsignments, int totalStepsNumber, List<DeliveryOrderEntryGroupUiModel> orderDetailThirdPartyItems) {
        String strI0;
        Object next;
        ed0.i next2;
        a5 next3;
        ed0.i iVar;
        ed0.i next4;
        int i11 = 0;
        for (Object obj : thirdPartyDeliveryOrderGroups) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.u.x();
            }
            DeliveryOrderEntryGroup deliveryOrderEntryGroup = (DeliveryOrderEntryGroup) obj;
            Iterator<T> it = tpConsignments.iterator();
            while (true) {
                strI0 = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (kotlin.jvm.internal.s.e(((Consignment) next).getCode(), deliveryOrderEntryGroup.getConsignmentCode())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Consignment consignment = (Consignment) next;
            Iterator<ed0.i> it2 = ed0.i.b().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (kotlin.jvm.internal.s.e(next2.getStatusName(), consignment != null ? consignment.getStatus() : null)) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            ed0.i iVar2 = next2;
            Iterator<a5> it3 = a5.b().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it3.next();
                String statusName = next3.getStatusName();
                Locale locale = Locale.ROOT;
                String upperCase = statusName.toUpperCase(locale);
                kotlin.jvm.internal.s.h(upperCase, "toUpperCase(...)");
                String upperCase2 = orderDetail.getStatusDisplay().toUpperCase(locale);
                kotlin.jvm.internal.s.h(upperCase2, "toUpperCase(...)");
                if (kotlin.jvm.internal.s.e(upperCase, upperCase2)) {
                    break;
                }
            }
            a5 a5Var = next3;
            if (a5Var == null) {
                a5Var = a5.UNDETERMINED;
            }
            a5 a5Var2 = a5Var;
            String string = totalStepsNumber > 1 ? this.app.getString(iVar2 != null ? iVar2.getMultipleDescription() : a5Var2.getSingleDescription(), Integer.valueOf(firstPartyDeliveryOrderGroups.size() + i12), Integer.valueOf(totalStepsNumber)) : this.app.getString(iVar2 != null ? iVar2.getSingleDescription() : a5Var2.getSingleDescription());
            kotlin.jvm.internal.s.f(string);
            n6 n6Var = n6.TP;
            Application application = this.app;
            String shopName = deliveryOrderEntryGroup.getShopName();
            if (shopName == null) {
                shopName = "";
            }
            DeliveryOrderEntryGroupUiModel deliveryOrderEntryGroupUiModelC = p6.c(deliveryOrderEntryGroup, 1, string, application.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_3p_seller, shopName), null, n6Var, 8, null);
            List<Package> packages = consignment != null ? consignment.getPackages() : null;
            DeliveryMode deliveryMode = orderDetail.getOrder().getDeliveryMode();
            boolean zE = kotlin.jvm.internal.s.e(deliveryMode != null ? deliveryMode.getCode() : null, kb0.k.PICKUP.getCode());
            Order order = orderDetail.getOrder();
            if (iVar2 == null) {
                Iterator<ed0.i> it4 = ed0.i.b().iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        next4 = null;
                        break;
                    }
                    next4 = it4.next();
                    String statusName2 = next4.getStatusName();
                    String upperCase3 = a5Var2.getStatusName().toUpperCase(Locale.ROOT);
                    kotlin.jvm.internal.s.h(upperCase3, "toUpperCase(...)");
                    if (kotlin.jvm.internal.s.e(statusName2, upperCase3)) {
                        break;
                    }
                }
                iVar = next4;
                if (iVar == null) {
                    iVar = ed0.i.UNKNOWN;
                }
            } else {
                iVar = iVar2;
            }
            String strQ0 = q0(order, iVar);
            long value = iVar2 != null ? v4.r1.j(r0(orderDetail.getOrder(), iVar2)).getValue() : s0(orderDetail.getOrder(), a5Var2);
            String strD0 = d0(orderDetail.getOrder(), firstPartyDeliveryOrderGroups.isEmpty());
            String strZ0 = z0(deliveryOrderEntryGroup);
            Address deliveryAddress = orderDetail.getOrder().getDeliveryAddress();
            String strI02 = deliveryAddress != null ? i0(deliveryAddress) : null;
            Address marketplaceDeliveryAddress = orderDetail.getOrder().getMarketplaceDeliveryAddress();
            if (marketplaceDeliveryAddress != null) {
                strI0 = i0(marketplaceDeliveryAddress);
            }
            orderDetailThirdPartyItems.add(DeliveryOrderEntryGroupUiModel.b(deliveryOrderEntryGroupUiModelC, null, 0, null, null, null, packages, null, zE, strQ0, v4.r1.j(value), null, strZ0, null, strD0, strI02, iVar2, strI0, 5215, null));
            i11 = i12;
        }
    }

    private final String z0(DeliveryOrderEntryGroup orderGroup) {
        Application application = this.app;
        Integer leadTimeToShip = orderGroup.getLeadTimeToShip();
        String string = application.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_3p_time_to_ship, Integer.valueOf(leadTimeToShip != null ? leadTimeToShip.intValue() : 0));
        kotlin.jvm.internal.s.h(string, "getString(...)");
        return string;
    }

    public final i70.p0<OrderDetailsUiState> A0() {
        return this.uiState;
    }

    public final void D0(Product product, Integer index, g80.c listId) {
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new o(product, this, index, listId, null), 2, null);
    }

    public final void E0(final Product product, final int quantity, final int oldQuantity, final Integer index, final g80.c listId) {
        kotlin.jvm.internal.s.i(product, "product");
        ie0.i0.q(this.productUseCase, product, quantity, new z30.l() { // from class: ed0.q3
            @Override // z30.l
            public final Object invoke(Object obj) {
                return w3.G0(this.f25927a, ((Integer) obj).intValue());
            }
        }, new z30.a() { // from class: ed0.r3
            @Override // z30.a
            public final Object invoke() {
                return w3.H0(product, oldQuantity, quantity, index, listId);
            }
        }, null, 16, null);
    }

    public final void F0(CartUpdate cartUpdate) {
        kotlin.jvm.internal.s.i(cartUpdate, "cartUpdate");
        E0(cartUpdate.getProduct(), cartUpdate.getQuantityUpdate().getNewQuantity(), cartUpdate.getQuantityUpdate().getInitialQuantity(), cartUpdate.getIndex(), cartUpdate.getListId());
    }

    public final void V() {
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new d(null), 2, null);
    }

    public final void W() {
        OrderDetailsUiState value;
        i70.b0<OrderDetailsUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, OrderDetailsUiState.b(value, false, null, null, Long.valueOf(System.currentTimeMillis()), null, null, null, null, null, null, false, false, null, null, false, null, null, false, 229367, null)));
    }

    public final void X() {
        OrderDetailsUiState value;
        i70.b0<OrderDetailsUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, OrderDetailsUiState.b(value, false, null, null, null, null, null, null, null, null, null, false, false, null, null, false, null, null, false, 261119, null)));
    }

    public final void Y() {
        OrderDetailsUiState value;
        i70.b0<OrderDetailsUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, OrderDetailsUiState.b(value, false, null, null, null, null, null, null, null, null, null, false, false, null, null, false, null, null, false, 260095, null)));
    }

    public final void a0(String topic, String body, String consignmentId, String orderGUID) {
        kotlin.jvm.internal.s.i(topic, "topic");
        kotlin.jvm.internal.s.i(body, "body");
        kotlin.jvm.internal.s.i(consignmentId, "consignmentId");
        kotlin.jvm.internal.s.i(orderGUID, "orderGUID");
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new e(orderGUID, consignmentId, topic, body, null), 2, null);
    }

    public final void h0(boolean shouldOpenModal) {
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new f(shouldOpenModal, null), 2, null);
    }

    public final i70.p0<Boolean> l0() {
        return this.hasReorderProductsInCart;
    }

    /* JADX INFO: renamed from: u0, reason: from getter */
    public final ie0.i0 getProductUseCase() {
        return this.productUseCase;
    }

    public final void v0() {
        f70.k.d(androidx.view.e1.a(this), null, null, new i(null), 3, null);
    }

    public final i70.g<List<ProductUiState>> w0() {
        return this.purchasedProductsUiState;
    }

    public final void x0(String shopId) {
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new j(shopId, null), 2, null);
    }
}
