package sb0;

import android.app.Application;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import androidx.view.C1387b;
import com.adjust.sdk.network.ErrorCodes;
import com.adyen.checkout.components.core.paymentmethod.EContextPaymentMethod;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.UserRepository;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.network.model.address.Address;
import com.ovolab.asw.consumer2.network.model.cart.Cart;
import com.ovolab.asw.consumer2.network.model.error.ApiError;
import com.ovolab.asw.consumer2.network.model.error.Errors;
import com.ovolab.asw.consumer2.network.model.order.Order;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryOrderEntryGroup;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.store.MarketShopDetail;
import com.ovolab.asw.consumer2.network.model.store.StoreMasterData;
import com.ovolab.asw.consumer2.network.model.store.StoreStock;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.controller.AddressController;
import com.ovolab.asw.consumer2.network.network.controller.CartController;
import com.ovolab.asw.consumer2.network.network.controller.DeliveryController;
import com.ovolab.asw.consumer2.network.network.controller.MarketplaceController;
import com.ovolab.asw.consumer2.network.network.controller.StoreController;
import com.ovolab.asw.consumer2.network.network.controller.UserController;
import ib0.KVOnlineOrderEntryUiModel;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kc0.FormStepUIState;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l4.SnapshotStateMap;
import l80.CheckoutAddedShippingInfoEvent;
import nl.kruidvat.customer.app.core.KVApp;
import sb0.b7;
import sb0.v5;
import sb0.w7;
import yd0.DeliveryPromiseUiModel;
import yd0.PickupStoreResponseUiModel;

/* JADX INFO: compiled from: CheckoutViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0082\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u000fJ\r\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u000fJ\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u000fJ\u0018\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u000fJ\u0015\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\r¢\u0006\u0004\b \u0010\u000fJ\u0017\u0010#\u001a\u00020\r2\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u001a\u0010&\u001a\u00020!2\b\u0010%\u001a\u0004\u0018\u00010\u001cH\u0086@¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\r¢\u0006\u0004\b(\u0010\u000fJ\r\u0010)\u001a\u00020\r¢\u0006\u0004\b)\u0010\u000fJ\u0010\u0010*\u001a\u00020\rH\u0086@¢\u0006\u0004\b*\u0010+J\u0015\u0010.\u001a\u00020\r2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u0019\u00102\u001a\u00020\r2\n\b\u0002\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\r¢\u0006\u0004\b4\u0010\u000fJ\r\u00105\u001a\u00020!¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\r¢\u0006\u0004\b7\u0010\u000fJ\u0017\u00108\u001a\u00020\r2\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\b8\u0010$J\u001f\u0010=\u001a\u00020\r2\b\u0010:\u001a\u0004\u0018\u0001092\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b=\u0010>J\u0015\u0010A\u001a\u00020\r2\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bA\u0010BJ\u0015\u0010E\u001a\u00020\r2\u0006\u0010D\u001a\u00020C¢\u0006\u0004\bE\u0010FJ)\u0010I\u001a\u00020\r2\u0006\u0010D\u001a\u00020C2\b\b\u0002\u0010G\u001a\u00020!2\b\b\u0002\u0010H\u001a\u00020!¢\u0006\u0004\bI\u0010JJ\r\u0010K\u001a\u00020\r¢\u0006\u0004\bK\u0010\u000fJ\u001b\u0010O\u001a\u00020\r2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020M0L¢\u0006\u0004\bO\u0010PJ\u0015\u0010R\u001a\u00020\r2\u0006\u0010Q\u001a\u00020\u001c¢\u0006\u0004\bR\u0010\u001fJ\r\u0010S\u001a\u00020\r¢\u0006\u0004\bS\u0010\u000fJ\u0017\u0010V\u001a\u00020\r2\u0006\u0010U\u001a\u00020TH\u0016¢\u0006\u0004\bV\u0010WJ\r\u0010X\u001a\u00020\r¢\u0006\u0004\bX\u0010\u000fJ\u000f\u0010Y\u001a\u00020\rH\u0002¢\u0006\u0004\bY\u0010\u000fJ\u000f\u0010Z\u001a\u00020\rH\u0002¢\u0006\u0004\bZ\u0010\u000fJ\u000f\u0010[\u001a\u00020\rH\u0002¢\u0006\u0004\b[\u0010\u000fJ\u000f\u0010\\\u001a\u00020\rH\u0002¢\u0006\u0004\b\\\u0010\u000fJ\u0017\u0010^\u001a\u00020\r2\u0006\u0010]\u001a\u00020\u001cH\u0002¢\u0006\u0004\b^\u0010\u001fJ\u0017\u0010a\u001a\u00020\r2\u0006\u0010`\u001a\u00020_H\u0002¢\u0006\u0004\ba\u0010bJ#\u0010f\u001a\b\u0012\u0004\u0012\u00020e0L2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020c0LH\u0002¢\u0006\u0004\bf\u0010gJ\u0010\u0010h\u001a\u00020\rH\u0082@¢\u0006\u0004\bh\u0010+J\u0012\u0010j\u001a\u0004\u0018\u00010iH\u0082@¢\u0006\u0004\bj\u0010+J\u0018\u0010l\u001a\u00020\r2\u0006\u0010k\u001a\u00020iH\u0082@¢\u0006\u0004\bl\u0010mR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bn\u0010o\u001a\u0004\bp\u0010qR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u001a\u0010|\u001a\b\u0012\u0004\u0012\u00020y0x8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R \u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020y0}8\u0006¢\u0006\u000e\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001d\u0010\u0088\u0001\u001a\u00030\u0083\u00018\u0006¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001d\u0010\u008b\u0001\u001a\u00030\u0083\u00018\u0006¢\u0006\u0010\n\u0006\b\u0089\u0001\u0010\u0085\u0001\u001a\u0006\b\u008a\u0001\u0010\u0087\u0001R\u0018\u0010\u008f\u0001\u001a\u00030\u008c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0018\u0010\u0093\u0001\u001a\u00030\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0018\u0010\u0097\u0001\u001a\u00030\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\u009b\u0001\u001a\u00030\u0098\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0018\u0010\u009f\u0001\u001a\u00030\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0018\u0010¡\u0001\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b \u0001\u0010pR,\u0010©\u0001\u001a\u0005\u0018\u00010¢\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R\u001e\u0010\u00ad\u0001\u001a\t\u0012\u0004\u0012\u00020,0ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001¨\u0006®\u0001"}, d2 = {"Lsb0/v5;", "Landroidx/lifecycle/b;", "Landroid/location/LocationListener;", "Landroid/app/Application;", "app", "Lna0/f;", "cartRepository", "Lna0/k;", "configurationsRepository", "Lie0/z;", "loyaltyUseCase", "<init>", "(Landroid/app/Application;Lna0/f;Lna0/k;Lie0/z;)V", "Ll30/j0;", "n0", "()V", "H0", "X", "T", "Lsb0/m6;", "deliveryModeUiModel", "B0", "(Lsb0/m6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a0", "Lsb0/z6;", "slot", "y0", "(Lsb0/z6;)V", "", "query", "w0", "(Ljava/lang/String;)V", "v0", "", "anyMissingPromotion", "z0", "(Z)V", "deliveryModeCode", "q0", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "R", "G0", "F0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lyd0/v;", "storeDetails", "u0", "(Lyd0/v;)V", "Lyd0/x;", "storeAvailableDeliveryOption", "Y", "(Lyd0/x;)V", "V", "E0", "()Z", "p0", "A0", "Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;", "storeData", "", "position", "D0", "(Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;I)V", "Lsb0/a;", "addressType", "I0", "(Lsb0/a;)V", "Lyd0/t;", "deliveryPromise", "x0", "(Lyd0/t;)V", "showModal", "goToMissingProductsPage", "f0", "(Lyd0/t;ZZ)V", m20.a.f49005b, "", "Lib0/j;", "entries", "K0", "(Ljava/util/List;)V", "shopId", "j0", "U", "Landroid/location/Location;", "location", "onLocationChanged", "(Landroid/location/Location;)V", "Q", "s0", "r0", "l0", "W", "address", "L0", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "store", "m0", "(Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;)V", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryOrderEntryGroup;", "deliveryOrderGroups", "Lsb0/o6;", "e0", "(Ljava/util/List;)Ljava/util/List;", "c0", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "d0", "deliveryAddress", "h0", "(Lcom/ovolab/asw/consumer2/network/model/address/Address;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "Landroid/app/Application;", "Z", "()Landroid/app/Application;", "d", "Lna0/f;", "e", "Lna0/k;", "f", "Lie0/z;", "Li70/b0;", "Lsb0/s5;", "g", "Li70/b0;", "_uiState", "Li70/p0;", "h", "Li70/p0;", "o0", "()Li70/p0;", "uiState", "Lkc0/a1;", "i", "Lkc0/a1;", "b0", "()Lkc0/a1;", "completeProfileUseCase", "j", "i0", "editAddressUseCase", "Lcom/ovolab/asw/consumer2/network/network/controller/AddressController;", "k", "Lcom/ovolab/asw/consumer2/network/network/controller/AddressController;", "addressController", "Lcom/ovolab/asw/consumer2/network/network/controller/UserController;", "l", "Lcom/ovolab/asw/consumer2/network/network/controller/UserController;", "userController", "Lcom/ovolab/asw/consumer2/network/network/controller/CartController;", "m", "Lcom/ovolab/asw/consumer2/network/network/controller/CartController;", "cartController", "Lcom/ovolab/asw/consumer2/network/network/controller/StoreController;", "n", "Lcom/ovolab/asw/consumer2/network/network/controller/StoreController;", "storeController", "Lcom/ovolab/asw/consumer2/network/network/controller/DeliveryController;", "o", "Lcom/ovolab/asw/consumer2/network/network/controller/DeliveryController;", "deliveryController", "p", "isDeliveriesInit", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "q", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "k0", "()Lcom/ovolab/asw/consumer2/network/model/order/Order;", "C0", "(Lcom/ovolab/asw/consumer2/network/model/order/Order;)V", "order", "", "r", "Ljava/util/List;", "unfilteredStoresList", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v5 extends C1387b implements LocationListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Application app;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final na0.f cartRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final na0.k configurationsRepository;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final ie0.z loyaltyUseCase;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<CheckoutUiState> _uiState;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<CheckoutUiState> uiState;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final kc0.a1 completeProfileUseCase;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final kc0.a1 editAddressUseCase;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final AddressController addressController;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final UserController userController;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final CartController cartController;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final StoreController storeController;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final DeliveryController deliveryController;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean isDeliveriesInit;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private Order order;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final List<PickupStoreResponseUiModel> unfilteredStoresList;

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$1", f = "CheckoutViewModel.kt", l = {103}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f68483a;

        /* JADX INFO: renamed from: sb0.v5$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CheckoutViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$1$1", f = "CheckoutViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "Ll30/j0;", "<anonymous>", "(Lcom/ovolab/asw/consumer2/network/model/user/User;)V"}, k = 3, mv = {2, 2, 0})
        static final class C1048a extends kotlin.coroutines.jvm.internal.m implements z30.p<User, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f68485a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f68486b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ v5 f68487c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C1048a(v5 v5Var, Continuation<? super C1048a> continuation) {
                super(2, continuation);
                this.f68487c = v5Var;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(User user, Continuation<? super l30.j0> continuation) {
                return ((C1048a) create(user, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                C1048a c1048a = new C1048a(this.f68487c, continuation);
                c1048a.f68486b = obj;
                return c1048a;
            }

            /* JADX WARN: Removed duplicated region for block: B:58:0x0105  */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r51) {
                /*
                    Method dump skipped, instruction units count: 373
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: sb0.v5.a.C1048a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return v5.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f68483a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.g<User> userFlow = UserRepository.INSTANCE.getUserFlow();
                C1048a c1048a = new C1048a(v5.this, null);
                this.f68483a = 1;
                if (i70.i.j(userFlow, c1048a, this) == objF) {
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

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$setDeliveryPromiseForPickup$1", f = "CheckoutViewModel.kt", l = {755, 763}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a0 extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f68488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f68489b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f68490c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f68491d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f68492e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f68493f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f68495h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a0(boolean z11, Continuation<? super a0> continuation) {
            super(2, continuation);
            this.f68495h = z11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return v5.this.new a0(this.f68495h, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a0) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:53:0x0197  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x019a  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r57) {
            /*
                Method dump skipped, instruction units count: 741
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: sb0.v5.a0.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$2", f = "CheckoutViewModel.kt", l = {142}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f68496a;

        /* JADX INFO: compiled from: CheckoutViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ v5 f68498a;

            /* JADX INFO: renamed from: sb0.v5$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CheckoutViewModel.kt */
            @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$2$1", f = "CheckoutViewModel.kt", l = {175}, m = "emit", v = 1)
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class C1049a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f68499a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Object f68500b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                int f68501c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                /* synthetic */ Object f68502d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ a<T> f68503e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                int f68504f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C1049a(a<? super T> aVar, Continuation<? super C1049a> continuation) {
                    super(continuation);
                    this.f68503e = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f68502d = obj;
                    this.f68504f |= Integer.MIN_VALUE;
                    return this.f68503e.emit(null, this);
                }
            }

            a(v5 v5Var) {
                this.f68498a = v5Var;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:134:0x025f  */
            /* JADX WARN: Removed duplicated region for block: B:140:0x0283 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:54:0x00f0  */
            /* JADX WARN: Removed duplicated region for block: B:57:0x00fd  */
            /* JADX WARN: Removed duplicated region for block: B:58:0x0102  */
            /* JADX WARN: Removed duplicated region for block: B:60:0x0105  */
            /* JADX WARN: Removed duplicated region for block: B:66:0x0120  */
            /* JADX WARN: Removed duplicated region for block: B:71:0x0131  */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
            /* JADX WARN: Removed duplicated region for block: B:89:0x016b  */
            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(na0.h r54, kotlin.coroutines.Continuation<? super l30.j0> r55) {
                /*
                    Method dump skipped, instruction units count: 652
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: sb0.v5.b.a.emit(na0.h, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return v5.this.new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f68496a;
            if (i11 == 0) {
                l30.v.b(obj);
                na0.f.X(v5.this.cartRepository, false, 1, null);
                i70.p0<na0.h> p0VarM = v5.this.cartRepository.M();
                a aVar = new a(v5.this);
                this.f68496a = 1;
                if (p0VarM.collect(aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$setDeliverySlotForCheckout$1", f = "CheckoutViewModel.kt", l = {962, 971, 978, ErrorCodes.UNSUPPORTED_ENCODING_EXCEPTION}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b0 extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f68505a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f68506b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f68507c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f68508d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f68509e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f68510f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f68511g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f68512h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f68514j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b0(boolean z11, Continuation<? super b0> continuation) {
            super(2, continuation);
            this.f68514j = z11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return v5.this.new b0(this.f68514j, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b0) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:39:0x01cb, code lost:
        
            if (r5 == r10) goto L63;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x02c4, code lost:
        
            if (f70.y0.b(200, r60) == r10) goto L63;
         */
        /* JADX WARN: Removed duplicated region for block: B:45:0x01f5 A[PHI: r0 r1 r2 r3 r4 r5
          0x01f5: PHI (r0v15 com.ovolab.asw.consumer2.network.network.ResponseApi) = 
          (r0v13 com.ovolab.asw.consumer2.network.network.ResponseApi)
          (r0v33 com.ovolab.asw.consumer2.network.network.ResponseApi)
         binds: [B:43:0x01f1, B:11:0x0039] A[DONT_GENERATE, DONT_INLINE]
          0x01f5: PHI (r1v10 java.lang.String) = (r1v8 java.lang.String), (r1v19 java.lang.String) binds: [B:43:0x01f1, B:11:0x0039] A[DONT_GENERATE, DONT_INLINE]
          0x01f5: PHI (r2v11 java.lang.String) = (r2v9 java.lang.String), (r2v19 java.lang.String) binds: [B:43:0x01f1, B:11:0x0039] A[DONT_GENERATE, DONT_INLINE]
          0x01f5: PHI (r3v17 sb0.z6) = (r3v15 sb0.z6), (r3v25 sb0.z6) binds: [B:43:0x01f1, B:11:0x0039] A[DONT_GENERATE, DONT_INLINE]
          0x01f5: PHI (r4v9 sb0.s5) = (r4v7 sb0.s5), (r4v15 sb0.s5) binds: [B:43:0x01f1, B:11:0x0039] A[DONT_GENERATE, DONT_INLINE]
          0x01f5: PHI (r5v14 java.lang.Object) = (r5v11 java.lang.Object), (r5v25 java.lang.Object) binds: [B:43:0x01f1, B:11:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:47:0x01fd  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x0200  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r61) {
            /*
                Method dump skipped, instruction units count: 976
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: sb0.v5.b0.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f68515a;

        static {
            int[] iArr = new int[h5.values().length];
            try {
                iArr[h5.PICKUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[h5.DELIVERY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f68515a = iArr;
        }
    }

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel", f = "CheckoutViewModel.kt", l = {387, 407, 408}, m = "setDeliveryType", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c0 extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f68516a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f68517b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f68518c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f68519d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f68520e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f68521f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f68523h;

        c0(Continuation<? super c0> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f68521f = obj;
            this.f68523h |= Integer.MIN_VALUE;
            return v5.this.B0(null, this);
        }
    }

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$checkLoyaltyPoints$1", f = "CheckoutViewModel.kt", l = {1543}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f68524a;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return v5.this.new d(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f68524a;
            if (i11 == 0) {
                l30.v.b(obj);
                ie0.z zVar = v5.this.loyaltyUseCase;
                this.f68524a = 1;
                if (ie0.z.b(zVar, false, this, 1, null) == objF) {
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

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$setStoreForPickup$2", f = "CheckoutViewModel.kt", l = {1030, 1053}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d0 extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f68526a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f68527b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f68528c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ StoreMasterData f68529d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ v5 f68530e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f68531f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d0(StoreMasterData storeMasterData, v5 v5Var, int i11, Continuation<? super d0> continuation) {
            super(2, continuation);
            this.f68529d = storeMasterData;
            this.f68530e = v5Var;
            this.f68531f = i11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new d0(this.f68529d, this.f68530e, this.f68531f, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d0) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0115, code lost:
        
            if (f70.y0.b(3000, r53) == r1) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r54) {
            /*
                Method dump skipped, instruction units count: 516
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: sb0.v5.d0.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$clearClosestStores$1", f = "CheckoutViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f68532a;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return v5.this.new e(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            q30.b.f();
            if (this.f68532a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            i70.b0 b0Var = v5.this._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, CheckoutUiState.b((CheckoutUiState) value, false, null, null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, 0L, false, false, false, false, null, null, null, false, false, false, false, false, null, -2049, 127, null)));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel", f = "CheckoutViewModel.kt", l = {842}, m = "switchMissingPromotionsState", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e0 extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f68534a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f68536c;

        e0(Continuation<? super e0> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f68534a = obj;
            this.f68536c |= Integer.MIN_VALUE;
            return v5.this.F0(this);
        }
    }

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$clearStoreDetails$1", f = "CheckoutViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f68537a;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return v5.this.new f(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            q30.b.f();
            if (this.f68537a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            i70.b0 b0Var = v5.this._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, CheckoutUiState.b((CheckoutUiState) value, false, null, null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, 0L, false, false, false, false, null, null, null, false, false, false, false, false, null, -16385, 127, null)));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$updateAddress$1$2", f = "CheckoutViewModel.kt", l = {311, 314, 317, 325}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a(\u0012\u0006\b\u0001\u0012\u00020\u0003\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0004\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkc0/y0;", "formState", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Ll30/j0;", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/network/ApiResponse;", "<anonymous>", "(Lkc0/y0;)Lcom/ovolab/asw/consumer2/network/network/ResponseApi;"}, k = 3, mv = {2, 2, 0})
    static final class f0 extends kotlin.coroutines.jvm.internal.m implements z30.p<FormStepUIState, Continuation<? super ResponseApi<? extends l30.j0, ? extends gk0.y<? extends l30.j0>>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f68539a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f68540b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f68541c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f68542d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f68543e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f68544f;

        f0(Continuation<? super f0> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(FormStepUIState formStepUIState, Continuation<? super ResponseApi<? extends l30.j0, ? extends gk0.y<? extends l30.j0>>> continuation) {
            return ((f0) create(formStepUIState, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            f0 f0Var = v5.this.new f0(continuation);
            f0Var.f68544f = obj;
            return f0Var;
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x01ca, code lost:
        
            if (f70.y0.b(3000, r3) != r8) goto L9;
         */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0141 A[PHI: r0 r1 r2 r3 r4
          0x0141: PHI (r0v13 com.ovolab.asw.consumer2.network.network.ResponseApi) = 
          (r0v12 com.ovolab.asw.consumer2.network.network.ResponseApi)
          (r0v24 com.ovolab.asw.consumer2.network.network.ResponseApi)
         binds: [B:29:0x013d, B:12:0x003a] A[DONT_GENERATE, DONT_INLINE]
          0x0141: PHI (r1v10 java.util.Map) = (r1v9 java.util.Map), (r1v20 java.util.Map) binds: [B:29:0x013d, B:12:0x003a] A[DONT_GENERATE, DONT_INLINE]
          0x0141: PHI (r2v18 java.util.Map<java.lang.String, java.lang.Object>) = (r2v17 java.util.Map<java.lang.String, java.lang.Object>), (r2v25 java.util.Map<java.lang.String, java.lang.Object>) binds: [B:29:0x013d, B:12:0x003a] A[DONT_GENERATE, DONT_INLINE]
          0x0141: PHI (r3v4 sb0.v5$f0) = (r3v3 sb0.v5$f0), (r3v0 sb0.v5$f0) binds: [B:29:0x013d, B:12:0x003a] A[DONT_GENERATE, DONT_INLINE]
          0x0141: PHI (r4v6 com.ovolab.asw.consumer2.forms.models.Step) = (r4v5 com.ovolab.asw.consumer2.forms.models.Step), (r4v11 com.ovolab.asw.consumer2.forms.models.Step) binds: [B:29:0x013d, B:12:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r62) {
            /*
                Method dump skipped, instruction units count: 706
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: sb0.v5.f0.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$clearUserAddress$1", f = "CheckoutViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f68546a;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return v5.this.new g(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            q30.b.f();
            if (this.f68546a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            i70.b0 b0Var = v5.this._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, CheckoutUiState.b((CheckoutUiState) value, false, null, null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, 0L, false, false, false, false, null, null, null, false, false, false, false, false, null, -65537, 127, null)));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$updateAddress$2", f = "CheckoutViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class g0 extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f68548a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ sb0.a f68550c;

        /* JADX INFO: compiled from: CheckoutViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$updateAddress$2$1$1", f = "CheckoutViewModel.kt", l = {1315, 1319, 1320, 1327, 1334}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a(\u0012\u0006\b\u0001\u0012\u00020\u0003\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0004\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkc0/y0;", "formState", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/network/ApiResponse;", "<anonymous>", "(Lkc0/y0;)Lcom/ovolab/asw/consumer2/network/network/ResponseApi;"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<FormStepUIState, Continuation<? super ResponseApi<? extends Object, ? extends gk0.y<? extends Object>>>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f68551a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f68552b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f68553c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f68554d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f68555e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            /* synthetic */ Object f68556f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ sb0.a f68557g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ v5 f68558h;

            /* JADX INFO: renamed from: sb0.v5$g0$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CheckoutViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final /* synthetic */ class C1050a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f68559a;

                static {
                    int[] iArr = new int[sb0.a.values().length];
                    try {
                        iArr[sb0.a.DELIVERY_ADDRESS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    f68559a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(sb0.a aVar, v5 v5Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f68557g = aVar;
                this.f68558h = v5Var;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(FormStepUIState formStepUIState, Continuation<? super ResponseApi<? extends Object, ? extends gk0.y<? extends Object>>> continuation) {
                return ((a) create(formStepUIState, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f68557g, this.f68558h, continuation);
                aVar.f68556f = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:26:0x00be, code lost:
            
                if (r0 == r7) goto L53;
             */
            /* JADX WARN: Code restructure failed: missing block: B:33:0x00fe, code lost:
            
                if (r0 != r7) goto L35;
             */
            /* JADX WARN: Removed duplicated region for block: B:38:0x010a  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x01c7  */
            /* JADX WARN: Removed duplicated region for block: B:60:0x023c  */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r60) {
                /*
                    Method dump skipped, instruction units count: 709
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: sb0.v5.g0.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g0(sb0.a aVar, Continuation<? super g0> continuation) {
            super(2, continuation);
            this.f68550c = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 l(v5 v5Var, sb0.a aVar, boolean z11) {
            if (z11) {
                v5Var.getEditAddressUseCase().x(androidx.view.e1.a(v5Var), new a(aVar, v5Var, null));
            }
            return l30.j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return v5.this.new g0(this.f68550c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((g0) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f68548a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            kc0.a1 editAddressUseCase = v5.this.getEditAddressUseCase();
            final v5 v5Var = v5.this;
            final sb0.a aVar = this.f68550c;
            editAddressUseCase.D(new z30.l() { // from class: sb0.y5
                @Override // z30.l
                public final Object invoke(Object obj2) {
                    return v5.g0.l(v5Var, aVar, ((Boolean) obj2).booleanValue());
                }
            });
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$consumeError$1", f = "CheckoutViewModel.kt", l = {362, 363}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class h extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f68560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f68561b;

        /* JADX INFO: compiled from: CheckoutViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f68563a;

            static {
                int[] iArr = new int[fa0.c.values().length];
                try {
                    iArr[fa0.c.GENERIC.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f68563a = iArr;
            }
        }

        h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return v5.this.new h(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((h) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x00d7, code lost:
        
            if (r4.c0(r52) != r1) goto L30;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r53) {
            /*
                Method dump skipped, instruction units count: 316
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: sb0.v5.h.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$updateMissingQuantityProducts$1", f = "CheckoutViewModel.kt", l = {1459}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class h0 extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f68564a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List<KVOnlineOrderEntryUiModel> f68566c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h0(List<KVOnlineOrderEntryUiModel> list, Continuation<? super h0> continuation) {
            super(2, continuation);
            this.f68566c = list;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return v5.this.new h0(this.f68566c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((h0) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Exception {
            Object value;
            Object objUpdateMultipleEntries;
            Object value2;
            Object value3;
            Object objF = q30.b.f();
            int i11 = this.f68564a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.b0 b0Var = v5.this._uiState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, CheckoutUiState.b((CheckoutUiState) value, true, null, null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, 0L, false, false, false, false, null, null, null, false, false, false, false, false, null, -2, 127, null)));
                CartController cartController = v5.this.cartController;
                List<KVOnlineOrderEntryUiModel> list = this.f68566c;
                ArrayList arrayList = new ArrayList(kotlin.collections.u.y(list, 10));
                for (KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel : list) {
                    int quantity = kVOnlineOrderEntryUiModel.getQuantity();
                    OrderEntry entry = kVOnlineOrderEntryUiModel.getEntry();
                    arrayList.add(new OrderEntry(null, null, null, null, null, null, null, null, null, entry != null ? entry.getEntryNumber() : null, null, null, null, null, null, null, null, null, null, null, new Product(null, null, null, null, null, null, null, null, null, null, null, null, kVOnlineOrderEntryUiModel.getProductCode(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -4097, -1, -1, -1, -1, 15, null), null, kotlin.coroutines.jvm.internal.b.d(quantity), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -5243393, 4095, null));
                }
                this.f68564a = 1;
                objUpdateMultipleEntries = cartController.updateMultipleEntries(arrayList, this);
                if (objUpdateMultipleEntries == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                objUpdateMultipleEntries = obj;
            }
            if (((ResponseApi) objUpdateMultipleEntries).isSuccessful()) {
                i70.b0 b0Var2 = v5.this._uiState;
                do {
                    value3 = b0Var2.getValue();
                } while (!b0Var2.d(value3, CheckoutUiState.b((CheckoutUiState) value3, false, null, null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, 0L, false, false, false, false, null, null, null, false, false, true, false, false, null, -2, R.styleable.AppCompatTheme_tooltipForegroundColor, null)));
                na0.f.X(v5.this.cartRepository, false, 1, null);
                v5.this.l0();
            } else {
                i70.b0 b0Var3 = v5.this._uiState;
                do {
                    value2 = b0Var3.getValue();
                } while (!b0Var3.d(value2, CheckoutUiState.b((CheckoutUiState) value2, false, null, null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, 0L, false, false, false, false, null, null, null, false, false, true, false, false, null, -2, R.styleable.AppCompatTheme_tooltipFrameBackground, null)));
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$filterStoresList$1", f = "CheckoutViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class i extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f68567a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ yd0.x f68568b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ v5 f68569c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(yd0.x xVar, v5 v5Var, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f68568b = xVar;
            this.f68569c = v5Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new i(this.f68568b, this.f68569c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((i) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object value2;
            CheckoutUiState checkoutUiState;
            ArrayList arrayList;
            q30.b.f();
            if (this.f68567a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (this.f68568b != null) {
                List list = this.f68569c.unfilteredStoresList;
                List<PickupStoreResponseUiModel> listF = ((CheckoutUiState) this.f68569c._uiState.getValue()).f();
                if (listF == null) {
                    listF = kotlin.collections.u.n();
                }
                list.addAll(listF);
                i70.b0 b0Var = this.f68569c._uiState;
                yd0.x xVar = this.f68568b;
                do {
                    value2 = b0Var.getValue();
                    checkoutUiState = (CheckoutUiState) value2;
                    List<PickupStoreResponseUiModel> listF2 = checkoutUiState.f();
                    if (listF2 == null) {
                        listF2 = kotlin.collections.u.n();
                    }
                    arrayList = new ArrayList();
                    for (Object obj2 : listF2) {
                        if (((PickupStoreResponseUiModel) obj2).b() == xVar) {
                            arrayList.add(obj2);
                        }
                    }
                } while (!b0Var.d(value2, CheckoutUiState.b(checkoutUiState, false, null, null, null, false, false, false, false, null, null, null, kotlin.collections.u.k1(arrayList), null, null, null, null, null, null, null, false, null, null, null, null, null, 0L, false, false, false, false, null, null, null, false, false, false, false, false, null, -2049, 127, null)));
            } else {
                i70.b0 b0Var2 = this.f68569c._uiState;
                v5 v5Var = this.f68569c;
                do {
                    value = b0Var2.getValue();
                } while (!b0Var2.d(value, CheckoutUiState.b((CheckoutUiState) value, false, null, null, null, false, false, false, false, null, null, null, kotlin.collections.u.k1(v5Var.unfilteredStoresList), null, null, null, null, null, null, null, false, null, null, null, null, null, 0L, false, false, false, false, null, null, null, false, false, false, false, false, null, -2049, 127, null)));
                this.f68569c.unfilteredStoresList.clear();
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$updateUserAddress$1", f = "CheckoutViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class i0 extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f68570a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f68572c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i0(String str, Continuation<? super i0> continuation) {
            super(2, continuation);
            this.f68572c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return v5.this.new i0(this.f68572c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((i0) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f68570a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            i70.b0 b0Var = v5.this._uiState;
            String str = this.f68572c;
            while (true) {
                Object value = b0Var.getValue();
                String str2 = str;
                if (b0Var.d(value, CheckoutUiState.b((CheckoutUiState) value, false, null, null, null, false, false, false, false, null, null, null, null, null, null, null, null, str2, null, null, false, null, null, null, null, null, 0L, false, false, false, false, null, null, null, false, false, false, false, false, null, -65537, 127, null))) {
                    return l30.j0.f45804a;
                }
                str = str2;
            }
        }
    }

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$getClosestStores$1", f = "CheckoutViewModel.kt", l = {439, 445, 447}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class j extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f68573a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f68574b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f68575c;

        j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return v5.this.new j(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((j) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x00ee  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00fe  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x012a  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0132  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x01e6  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r57) {
            /*
                Method dump skipped, instruction units count: 618
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: sb0.v5.j.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel", f = "CheckoutViewModel.kt", l = {1165, 1173, 1174, 1175, 1192}, m = "getDeliveries", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class k extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f68577a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f68578b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f68579c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f68580d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f68581e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f68582f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f68583g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        /* synthetic */ Object f68584h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f68586j;

        k(Continuation<? super k> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f68584h = obj;
            this.f68586j |= Integer.MIN_VALUE;
            return v5.this.c0(this);
        }
    }

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel", f = "CheckoutViewModel.kt", l = {1208}, m = "getDeliveryAddress", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class l extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f68587a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f68589c;

        l(Continuation<? super l> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f68587a = obj;
            this.f68589c |= Integer.MIN_VALUE;
            return v5.this.d0(this);
        }
    }

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$getDeliveryPromiseMissingProducts$1", f = "CheckoutViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class m extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f68590a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeliveryPromiseUiModel f68592c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f68593d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f68594e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(DeliveryPromiseUiModel deliveryPromiseUiModel, boolean z11, boolean z12, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f68592c = deliveryPromiseUiModel;
            this.f68593d = z11;
            this.f68594e = z12;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return v5.this.new m(this.f68592c, this.f68593d, this.f68594e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((m) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:78:0x0190  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r61) {
            /*
                Method dump skipped, instruction units count: 889
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: sb0.v5.m.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel", f = "CheckoutViewModel.kt", l = {1230, 1232, 1274, 1276}, m = "getDeliverySlots", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class n extends kotlin.coroutines.jvm.internal.d {
        int A;
        int B;
        double C;
        /* synthetic */ Object D;
        int F;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f68595a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f68596b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f68597c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f68598d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f68599e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f68600f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f68601g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f68602h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Object f68603i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f68604j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f68605k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f68606l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Object f68607m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Object f68608n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f68609o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f68610p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f68611q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f68612r;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f68613x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f68614y;

        n(Continuation<? super n> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return v5.this.h0(null, this);
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class o<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return o30.a.e(((DeliverySlotUiModel) t11).getDeliverySlot().getDate(), ((DeliverySlotUiModel) t12).getDeliverySlot().getDate());
        }
    }

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$getMarketplaceSellerInfo$1", f = "CheckoutViewModel.kt", l = {1491}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class p extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f68615a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f68616b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ v5 f68617c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(String str, v5 v5Var, Continuation<? super p> continuation) {
            super(2, continuation);
            this.f68616b = str;
            this.f68617c = v5Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new p(this.f68616b, this.f68617c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((p) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object shopDetail$default;
            Object value;
            CheckoutUiState checkoutUiState;
            fa0.c cVar;
            ApiError error;
            List<Errors> errors;
            Object value2;
            CheckoutUiState checkoutUiState2;
            MarketShopDetail marketShopDetail;
            Object objF = q30.b.f();
            int i11 = this.f68615a;
            if (i11 == 0) {
                l30.v.b(obj);
                MarketplaceController marketplaceController = KVApp.INSTANCE.getApis().getMarketplaceController();
                String str = this.f68616b;
                this.f68615a = 1;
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
                i70.b0 b0Var = this.f68617c._uiState;
                do {
                    value2 = b0Var.getValue();
                    checkoutUiState2 = (CheckoutUiState) value2;
                    marketShopDetail = (MarketShopDetail) responseApi.getBody();
                } while (!b0Var.d(value2, CheckoutUiState.b(checkoutUiState2, false, null, null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, 0L, false, false, false, false, null, null, null, false, false, false, false, false, marketShopDetail != null ? ib0.m.a(marketShopDetail) : null, -1, 63, null)));
            } else {
                i70.b0 b0Var2 = this.f68617c._uiState;
                do {
                    value = b0Var2.getValue();
                    checkoutUiState = (CheckoutUiState) value;
                    cVar = fa0.c.GENERIC;
                    error = responseApi.getError();
                } while (!b0Var2.d(value, CheckoutUiState.b(checkoutUiState, false, fa0.e.f(null, cVar, (error == null || (errors = error.getErrors()) == null) ? null : (Errors) kotlin.collections.u.u0(errors), null, 9, null), null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, 0L, false, false, false, false, null, null, null, false, false, false, false, false, null, -3, 127, null)));
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$getStandardDeliveryPromises$1", f = "CheckoutViewModel.kt", l = {579, 622, 624, 651}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class q extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f68618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f68619b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f68620c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f68621d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f68622e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f68623f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f68624g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f68625h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Object f68626i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f68627j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f68628k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f68629l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Object f68630m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Object f68631n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f68632o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f68633p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f68634q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f68635r;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f68636x;

        q(Continuation<? super q> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return v5.this.new q(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((q) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Path cross not found for [B:117:0x046b, B:120:0x0478], limit reached: 207 */
        /* JADX WARN: Path cross not found for [B:120:0x0478, B:117:0x046b], limit reached: 207 */
        /* JADX WARN: Removed duplicated region for block: B:101:0x0369  */
        /* JADX WARN: Removed duplicated region for block: B:102:0x037f  */
        /* JADX WARN: Removed duplicated region for block: B:105:0x0392  */
        /* JADX WARN: Removed duplicated region for block: B:111:0x043d  */
        /* JADX WARN: Removed duplicated region for block: B:112:0x0440  */
        /* JADX WARN: Removed duplicated region for block: B:114:0x045c  */
        /* JADX WARN: Removed duplicated region for block: B:117:0x046b  */
        /* JADX WARN: Removed duplicated region for block: B:123:0x04d5  */
        /* JADX WARN: Removed duplicated region for block: B:139:0x05c3  */
        /* JADX WARN: Removed duplicated region for block: B:143:0x063d  */
        /* JADX WARN: Removed duplicated region for block: B:163:0x06e5 A[LOOP:1: B:161:0x06df->B:163:0x06e5, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:165:0x06fb  */
        /* JADX WARN: Removed duplicated region for block: B:185:0x0289 A[EDGE_INSN: B:185:0x0289->B:58:0x0289 BREAK  A[LOOP:4: B:50:0x024d->B:57:0x0280], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:194:0x0363 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:52:0x0257  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x0296  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x0298  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x02db  */
        /* JADX WARN: Removed duplicated region for block: B:95:0x0355  */
        /* JADX WARN: Type inference failed for: r11v11 */
        /* JADX WARN: Type inference failed for: r11v12 */
        /* JADX WARN: Type inference failed for: r11v2 */
        /* JADX WARN: Type inference failed for: r11v29 */
        /* JADX WARN: Type inference failed for: r11v41 */
        /* JADX WARN: Type inference failed for: r11v42 */
        /* JADX WARN: Type inference failed for: r25v3 */
        /* JADX WARN: Type inference failed for: r25v6 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:112:0x0440 -> B:113:0x0446). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:114:0x045c -> B:115:0x0465). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r70) {
            /*
                Method dump skipped, instruction units count: 1930
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: sb0.v5.q.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$getStoreServices$1", f = "CheckoutViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class r extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f68638a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ StoreStock f68640c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(StoreStock storeStock, Continuation<? super r> continuation) {
            super(2, continuation);
            this.f68640c = storeStock;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return v5.this.new r(this.f68640c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((r) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            CheckoutUiState checkoutUiState;
            List listC;
            q30.b.f();
            if (this.f68638a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            i70.b0 b0Var = v5.this._uiState;
            StoreStock storeStock = this.f68640c;
            do {
                value = b0Var.getValue();
                checkoutUiState = (CheckoutUiState) value;
                listC = kotlin.collections.u.c();
                if (kotlin.jvm.internal.s.e(storeStock.getPickupInStoreAvailable(), kotlin.coroutines.jvm.internal.b.a(true))) {
                    listC.add(x7.DELIVERY);
                }
                r30.a<x7> aVarB = x7.b();
                ArrayList arrayList = new ArrayList();
                for (x7 x7Var : aVarB) {
                    if (x7Var != x7.DELIVERY) {
                        arrayList.add(x7Var);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    listC.add((x7) it.next());
                }
                l30.j0 j0Var = l30.j0.f45804a;
            } while (!b0Var.d(value, CheckoutUiState.b(checkoutUiState, false, null, null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, kotlin.collections.u.a(listC), false, null, null, null, null, null, System.currentTimeMillis(), false, false, false, false, null, null, null, false, false, false, false, false, null, -33816577, 127, null)));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$getSuggestedAddress$1", f = "CheckoutViewModel.kt", l = {256}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class s extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f68641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f68642b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ FormStepUIState f68644d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ kc0.a1 f68645e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ List<Field> f68646f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(FormStepUIState formStepUIState, kc0.a1 a1Var, List<Field> list, Continuation<? super s> continuation) {
            super(2, continuation);
            this.f68644d = formStepUIState;
            this.f68645e = a1Var;
            this.f68646f = list;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            s sVar = v5.this.new s(this.f68644d, this.f68645e, this.f68646f, continuation);
            sVar.f68642b = obj;
            return sVar;
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((s) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:87:0x0228  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r65) {
            /*
                Method dump skipped, instruction units count: 659
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: sb0.v5.s.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$getUserPosition$2", f = "CheckoutViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class t extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f68647a;

        t(Continuation<? super t> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return v5.this.new t(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((t) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f68647a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            Object systemService = v5.this.getApp().getSystemService("location");
            kotlin.jvm.internal.s.g(systemService, "null cannot be cast to non-null type android.location.LocationManager");
            LocationManager locationManager = (LocationManager) systemService;
            boolean z11 = b7.a.a(v5.this.getApp(), "android.permission.ACCESS_FINE_LOCATION") == 0;
            if (locationManager.isProviderEnabled("gps") && z11) {
                locationManager.requestLocationUpdates("gps", 0L, 0.0f, v5.this);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel", f = "CheckoutViewModel.kt", l = {799}, m = "isDeliveryValid", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class u extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f68649a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f68650b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f68652d;

        u(Continuation<? super u> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f68650b = obj;
            this.f68652d |= Integer.MIN_VALUE;
            return v5.this.q0(null, this);
        }
    }

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$loadCompleteProfileForm$1", f = "CheckoutViewModel.kt", l = {226}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class v extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f68653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f68654b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f68655c;

        v(Continuation<? super v> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final SnapshotStateMap l(List list, SnapshotStateMap snapshotStateMap) {
            Object next;
            String defaultValue;
            if (!snapshotStateMap.containsKey("postalCode") && !snapshotStateMap.containsKey("town") && !snapshotStateMap.containsKey("line1") && !snapshotStateMap.containsKey("line2") && !snapshotStateMap.containsKey("pobox")) {
                snapshotStateMap.remove("country");
                return snapshotStateMap;
            }
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.s.e(((Field) next).getName(), "country")) {
                    break;
                }
            }
            Field field = (Field) next;
            if (field != null && (defaultValue = field.getDefaultValue()) != null) {
                snapshotStateMap.put("country", defaultValue);
            }
            return snapshotStateMap;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return v5.this.new v(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((v) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Address defaultAddress;
            String pobox;
            Address defaultAddress2;
            String line2;
            Address defaultAddress3;
            String line1;
            Address defaultAddress4;
            String town;
            Address defaultAddress5;
            String postalCode;
            Object objF = q30.b.f();
            int i11 = this.f68655c;
            if (i11 == 0) {
                l30.v.b(obj);
                v5.this.getCompleteProfileUseCase().h();
                User userE = KVApp.INSTANCE.get().getUser().e();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (userE != null && (defaultAddress5 = userE.getDefaultAddress()) != null && (postalCode = defaultAddress5.getPostalCode()) != null) {
                    linkedHashMap.put("postalCode", postalCode);
                }
                if (userE != null && (defaultAddress4 = userE.getDefaultAddress()) != null && (town = defaultAddress4.getTown()) != null) {
                    linkedHashMap.put("town", town);
                }
                if (userE != null && (defaultAddress3 = userE.getDefaultAddress()) != null && (line1 = defaultAddress3.getLine1()) != null) {
                    linkedHashMap.put("line1", line1);
                }
                if (userE != null && (defaultAddress2 = userE.getDefaultAddress()) != null && (line2 = defaultAddress2.getLine2()) != null) {
                    linkedHashMap.put("line2", line2);
                }
                if (userE != null && (defaultAddress = userE.getDefaultAddress()) != null && (pobox = defaultAddress.getPobox()) != null) {
                    linkedHashMap.put("pobox", pobox);
                }
                kc0.a1 completeProfileUseCase = v5.this.getCompleteProfileUseCase();
                da0.g gVar = da0.g.CHECKOUT_COMPLETE_PROFILE_FORM;
                z30.p<? super List<Field>, ? super SnapshotStateMap<String, Object>, SnapshotStateMap<String, Object>> pVar = new z30.p() { // from class: sb0.w5
                    @Override // z30.p
                    public final Object invoke(Object obj2, Object obj3) {
                        return v5.v.l((List) obj2, (SnapshotStateMap) obj3);
                    }
                };
                this.f68653a = kotlin.coroutines.jvm.internal.l.a(userE);
                this.f68654b = kotlin.coroutines.jvm.internal.l.a(linkedHashMap);
                this.f68655c = 1;
                if (completeProfileUseCase.t(gVar, linkedHashMap, false, pVar, this) == objF) {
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

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$loadEditAddressForm$1", f = "CheckoutViewModel.kt", l = {193}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class w extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f68657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f68658b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f68659c;

        w(Continuation<? super w> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final SnapshotStateMap l(List list, SnapshotStateMap snapshotStateMap) {
            Object next;
            String defaultValue;
            if (!snapshotStateMap.containsKey("postalCode") && !snapshotStateMap.containsKey("town") && !snapshotStateMap.containsKey("line1") && !snapshotStateMap.containsKey("line2") && !snapshotStateMap.containsKey("pobox")) {
                snapshotStateMap.remove("country");
                return snapshotStateMap;
            }
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.s.e(((Field) next).getName(), "country")) {
                    break;
                }
            }
            Field field = (Field) next;
            if (field != null && (defaultValue = field.getDefaultValue()) != null) {
                snapshotStateMap.put("country", defaultValue);
            }
            return snapshotStateMap;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return v5.this.new w(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((w) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            String lastName;
            String middleName;
            String firstName;
            Object objF = q30.b.f();
            int i11 = this.f68659c;
            if (i11 == 0) {
                l30.v.b(obj);
                v5.this.getEditAddressUseCase().h();
                User user = KVApp.INSTANCE.getUser();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (user != null && (firstName = user.getFirstName()) != null) {
                    linkedHashMap.put(EContextPaymentMethod.FIRST_NAME, firstName);
                }
                if (user != null && (middleName = user.getMiddleName()) != null) {
                    linkedHashMap.put("middleName", middleName);
                }
                if (user != null && (lastName = user.getLastName()) != null) {
                    linkedHashMap.put(EContextPaymentMethod.LAST_NAME, lastName);
                }
                kc0.a1 editAddressUseCase = v5.this.getEditAddressUseCase();
                da0.g gVar = da0.g.CHECKOUT_EDIT_ADDRESS;
                z30.p<? super List<Field>, ? super SnapshotStateMap<String, Object>, SnapshotStateMap<String, Object>> pVar = new z30.p() { // from class: sb0.x5
                    @Override // z30.p
                    public final Object invoke(Object obj2, Object obj3) {
                        return v5.w.l((List) obj2, (SnapshotStateMap) obj3);
                    }
                };
                this.f68657a = kotlin.coroutines.jvm.internal.l.a(user);
                this.f68658b = kotlin.coroutines.jvm.internal.l.a(linkedHashMap);
                this.f68659c = 1;
                if (editAddressUseCase.t(gVar, linkedHashMap, true, pVar, this) == objF) {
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

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$openStoreDetails$1", f = "CheckoutViewModel.kt", l = {850}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class x extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f68661a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ PickupStoreResponseUiModel f68663c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        x(PickupStoreResponseUiModel pickupStoreResponseUiModel, Continuation<? super x> continuation) {
            super(2, continuation);
            this.f68663c = pickupStoreResponseUiModel;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return v5.this.new x(this.f68663c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((x) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object storeDetail$default;
            Object value;
            Object objF = q30.b.f();
            int i11 = this.f68661a;
            if (i11 == 0) {
                l30.v.b(obj);
                StoreController storeController = v5.this.storeController;
                String strP = x60.r.P(this.f68663c.getStoreNormalizedName(), " ", "-", false, 4, null);
                this.f68661a = 1;
                storeDetail$default = StoreController.getStoreDetail$default(storeController, strP, null, this, 2, null);
                if (storeDetail$default == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                storeDetail$default = obj;
            }
            StoreStock storeStock = (StoreStock) ((ResponseApi) storeDetail$default).getBody();
            i70.b0 b0Var = v5.this._uiState;
            v5 v5Var = v5.this;
            PickupStoreResponseUiModel pickupStoreResponseUiModel = this.f68663c;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, CheckoutUiState.b((CheckoutUiState) value, false, null, null, null, false, false, false, false, null, null, null, null, null, null, storeStock != null ? yd0.q2.a(storeStock, v5Var.getApp(), pickupStoreResponseUiModel) : null, null, null, null, null, false, null, null, null, null, null, 0L, false, false, false, false, null, null, null, false, false, false, false, false, null, -16385, 127, null)));
            if (storeStock != null) {
                v5.this.m0(storeStock);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$searchStores$1", f = "CheckoutViewModel.kt", l = {520, 527, 529}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class y extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f68664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f68665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f68666c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f68668e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        y(String str, Continuation<? super y> continuation) {
            super(2, continuation);
            this.f68668e = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return v5.this.new y(this.f68668e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((y) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x00ea  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00f8  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0124  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x012c  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x01df  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r55) {
            /*
                Method dump skipped, instruction units count: 614
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: sb0.v5.y.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutViewModel$selectSlot$1", f = "CheckoutViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class z extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f68669a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeliverySlotUiModel f68671c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        z(DeliverySlotUiModel deliverySlotUiModel, Continuation<? super z> continuation) {
            super(2, continuation);
            this.f68671c = deliverySlotUiModel;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return v5.this.new z(this.f68671c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((z) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            CheckoutUiState checkoutUiStateB;
            List<DeliverySlotUiModel> listA;
            List listN1;
            q30.b.f();
            if (this.f68669a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            i70.b0 b0Var = v5.this._uiState;
            DeliverySlotUiModel deliverySlotUiModel = this.f68671c;
            do {
                value = b0Var.getValue();
                checkoutUiStateB = (CheckoutUiState) value;
                b7 homeDeliverySlotsState = checkoutUiStateB.getHomeDeliverySlotsState();
                b7.Available available = homeDeliverySlotsState instanceof b7.Available ? (b7.Available) homeDeliverySlotsState : null;
                if (available != null && (listA = available.a()) != null && (listN1 = kotlin.collections.u.n1(listA)) != null) {
                    Iterator it = listN1.iterator();
                    int i11 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i11 = -1;
                            break;
                        }
                        if (kotlin.jvm.internal.s.e(((DeliverySlotUiModel) it.next()).getDeliverySlot(), deliverySlotUiModel.getDeliverySlot())) {
                            break;
                        }
                        i11++;
                    }
                    int i12 = i11;
                    ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listN1, 10));
                    Iterator it2 = listN1.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(DeliverySlotUiModel.b((DeliverySlotUiModel) it2.next(), null, false, false, 3, null));
                    }
                    List listN12 = kotlin.collections.u.n1(arrayList);
                    listN12.remove(i12);
                    DeliverySlotUiModel deliverySlotUiModelB = DeliverySlotUiModel.b(deliverySlotUiModel, null, false, true, 3, null);
                    listN12.add(i12, deliverySlotUiModelB);
                    checkoutUiStateB = CheckoutUiState.b(checkoutUiStateB, false, null, null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, deliverySlotUiModelB, new b7.Available(listN12), null, System.currentTimeMillis(), false, false, false, false, null, null, null, false, false, false, false, false, null, -46137345, 127, null);
                }
            } while (!b0Var.d(value, checkoutUiStateB));
            return l30.j0.f45804a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v5(Application app2, na0.f cartRepository, na0.k configurationsRepository, ie0.z loyaltyUseCase) {
        super(app2);
        kotlin.jvm.internal.s.i(app2, "app");
        kotlin.jvm.internal.s.i(cartRepository, "cartRepository");
        kotlin.jvm.internal.s.i(configurationsRepository, "configurationsRepository");
        kotlin.jvm.internal.s.i(loyaltyUseCase, "loyaltyUseCase");
        this.app = app2;
        this.cartRepository = cartRepository;
        this.configurationsRepository = configurationsRepository;
        this.loyaltyUseCase = loyaltyUseCase;
        i70.b0<CheckoutUiState> b0VarA = i70.r0.a(new CheckoutUiState(false, null, null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, 0L, false, false, false, false, null, null, null, false, false, false, false, false, null, -1, 127, null));
        this._uiState = b0VarA;
        this.uiState = i70.i.b(b0VarA);
        this.completeProfileUseCase = new kc0.a1(0, false, null, 7, null);
        this.editAddressUseCase = new kc0.a1(0, false, null, 7, null);
        KVApp.Companion companion = KVApp.INSTANCE;
        this.addressController = companion.getApis().getAddressController();
        this.userController = companion.getApis().getUserController();
        this.cartController = companion.getApis().getCartController();
        this.storeController = companion.getApis().getStoreController();
        this.deliveryController = companion.getApis().getDeliveryController();
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new a(null), 2, null);
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new b(null), 2, null);
        this.unfilteredStoresList = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 J0(v5 v5Var, boolean z11) {
        CheckoutUiState value;
        CheckoutUiState value2;
        i70.b0<CheckoutUiState> b0Var = v5Var._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, CheckoutUiState.b(value, true, null, null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, 0L, false, false, false, false, null, null, null, false, false, false, false, false, null, -2, 127, null)));
        if (z11) {
            v5Var.completeProfileUseCase.x(androidx.view.e1.a(v5Var), v5Var.new f0(null));
        } else {
            i70.b0<CheckoutUiState> b0Var2 = v5Var._uiState;
            do {
                value2 = b0Var2.getValue();
            } while (!b0Var2.d(value2, CheckoutUiState.b(value2, false, fa0.e.g(new Exception("Validation failed"), null, null, 3, null), null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, 0L, false, false, false, false, null, null, null, false, false, false, false, false, null, -4, 127, null)));
            v5Var.completeProfileUseCase.g();
        }
        return l30.j0.f45804a;
    }

    private final void L0(String address) {
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new i0(address, null), 2, null);
    }

    private final void W() {
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new g(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x02d7, code lost:
    
        if (B0(r14, r6) == r2) goto L99;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0080 A[PHI: r1 r3 r4 r5 r7 r8
      0x0080: PHI (r1v13 java.lang.Object) = (r1v12 java.lang.Object), (r1v1 java.lang.Object) binds: [B:57:0x01b9, B:20:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x0080: PHI (r3v13 int) = (r3v12 int), (r3v23 int) binds: [B:57:0x01b9, B:20:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x0080: PHI (r4v18 boolean) = (r4v17 boolean), (r4v32 boolean) binds: [B:57:0x01b9, B:20:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x0080: PHI (r5v12 java.lang.String) = (r5v11 java.lang.String), (r5v26 java.lang.String) binds: [B:57:0x01b9, B:20:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x0080: PHI (r7v12 com.ovolab.asw.consumer2.network.network.ResponseApi) = 
      (r7v11 com.ovolab.asw.consumer2.network.network.ResponseApi)
      (r7v18 com.ovolab.asw.consumer2.network.network.ResponseApi)
     binds: [B:57:0x01b9, B:20:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x0080: PHI (r8v9 sb0.s5) = (r8v8 sb0.s5), (r8v16 sb0.s5) binds: [B:57:0x01b9, B:20:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c0(kotlin.coroutines.Continuation<? super l30.j0> r62) {
        /*
            Method dump skipped, instruction units count: 866
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sb0.v5.c0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d0(kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.model.address.Address> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof sb0.v5.l
            if (r0 == 0) goto L14
            r0 = r10
            sb0.v5$l r0 = (sb0.v5.l) r0
            int r1 = r0.f68589c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f68589c = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            sb0.v5$l r0 = new sb0.v5$l
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r10 = r6.f68587a
            java.lang.Object r0 = q30.b.f()
            int r1 = r6.f68589c
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            l30.v.b(r10)
            goto L53
        L2b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L33:
            l30.v.b(r10)
            com.ovolab.asw.consumer2.network.network.controller.CartController r1 = r9.cartController
            nl.kruidvat.customer.app.core.KVApp$a r10 = nl.kruidvat.customer.app.core.KVApp.INSTANCE
            com.ovolab.asw.consumer2.app.ConsumerApp r10 = r10.get()
            nl.kruidvat.customer.app.core.KVApp r10 = (nl.kruidvat.customer.app.core.KVApp) r10
            boolean r3 = r10.S()
            r6.f68589c = r2
            r2 = 0
            r4 = 0
            java.lang.String r5 = "deliveryAddress(FULL)"
            r7 = 5
            r8 = 0
            java.lang.Object r10 = com.ovolab.asw.consumer2.network.network.controller.CartController.getCurrentCart$default(r1, r2, r3, r4, r5, r6, r7, r8)
            if (r10 != r0) goto L53
            return r0
        L53:
            com.ovolab.asw.consumer2.network.network.ResponseApi r10 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r10
            java.lang.Object r10 = r10.getBody()
            com.ovolab.asw.consumer2.network.model.cart.Cart r10 = (com.ovolab.asw.consumer2.network.model.cart.Cart) r10
            if (r10 == 0) goto L62
            com.ovolab.asw.consumer2.network.model.address.Address r10 = r10.getDeliveryAddress()
            return r10
        L62:
            r10 = 0
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: sb0.v5.d0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<DeliveryOrderEntryGroupUiModel> e0(List<DeliveryOrderEntryGroup> deliveryOrderGroups) {
        int i11;
        String string;
        List<OrderEntry> entries;
        ArrayList arrayList = new ArrayList();
        for (Object obj : deliveryOrderGroups) {
            DeliveryOrderEntryGroup deliveryOrderEntryGroup = (DeliveryOrderEntryGroup) obj;
            Boolean marketplace = deliveryOrderEntryGroup.getMarketplace();
            Boolean bool = Boolean.TRUE;
            if (!kotlin.jvm.internal.s.e(marketplace, bool) && !kotlin.jvm.internal.s.e(deliveryOrderEntryGroup.getDigital(), bool)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : deliveryOrderGroups) {
            DeliveryOrderEntryGroup deliveryOrderEntryGroup2 = (DeliveryOrderEntryGroup) obj2;
            Boolean marketplace2 = deliveryOrderEntryGroup2.getMarketplace();
            Boolean bool2 = Boolean.TRUE;
            if (kotlin.jvm.internal.s.e(marketplace2, bool2) && !kotlin.jvm.internal.s.e(deliveryOrderEntryGroup2.getDigital(), bool2) && (entries = deliveryOrderEntryGroup2.getEntries()) != null && !entries.isEmpty()) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : deliveryOrderGroups) {
            DeliveryOrderEntryGroup deliveryOrderEntryGroup3 = (DeliveryOrderEntryGroup) obj3;
            Boolean marketplace3 = deliveryOrderEntryGroup3.getMarketplace();
            Boolean bool3 = Boolean.TRUE;
            if (!kotlin.jvm.internal.s.e(marketplace3, bool3) && kotlin.jvm.internal.s.e(deliveryOrderEntryGroup3.getDigital(), bool3)) {
                arrayList3.add(obj3);
            }
        }
        int size = arrayList.size() + arrayList2.size() + arrayList3.size();
        List listC = kotlin.collections.u.c();
        ArrayList arrayList4 = new ArrayList(kotlin.collections.u.y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            i11 = 0;
            if (!it.hasNext()) {
                break;
            }
            DeliveryOrderEntryGroup deliveryOrderEntryGroup4 = (DeliveryOrderEntryGroup) it.next();
            n6 n6Var = n6.FP;
            String string2 = this.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_consignment_list_title, 1, Integer.valueOf(size));
            List<OrderEntry> entries2 = deliveryOrderEntryGroup4.getEntries();
            if (entries2 != null) {
                Iterator<T> it2 = entries2.iterator();
                int iIntValue = 0;
                while (it2.hasNext()) {
                    Integer quantity = ((OrderEntry) it2.next()).getQuantity();
                    iIntValue += quantity != null ? quantity.intValue() : 0;
                }
                string = this.app.getString(nl.kruidvat.voordeelkaart.R.string.item_overview_subtitle_products, Integer.valueOf(iIntValue));
            } else {
                string = null;
            }
            arrayList4.add(p6.b(deliveryOrderEntryGroup4, 1, string2, this.app.getString(nl.kruidvat.voordeelkaart.R.string.fp_checkout_seller), string, n6Var));
        }
        listC.addAll(arrayList4);
        ArrayList arrayList5 = new ArrayList(kotlin.collections.u.y(arrayList3, 10));
        int i12 = 0;
        for (Object obj4 : arrayList3) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                kotlin.collections.u.x();
            }
            arrayList5.add(p6.c((DeliveryOrderEntryGroup) obj4, arrayList.size() + i12 + 1, size > 1 ? this.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_consignment_list_title, Integer.valueOf(i12 + arrayList.size() + 1), Integer.valueOf(size)) : this.app.getString(nl.kruidvat.voordeelkaart.R.string.digital_title), (arrayList.isEmpty() && arrayList2.isEmpty()) ? null : this.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_digital_seller), null, n6.DIGITAL, 8, null));
            i12 = i13;
        }
        listC.addAll(arrayList5);
        ArrayList arrayList6 = new ArrayList(kotlin.collections.u.y(arrayList2, 10));
        for (Object obj5 : arrayList2) {
            int i14 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.u.x();
            }
            DeliveryOrderEntryGroup deliveryOrderEntryGroup5 = (DeliveryOrderEntryGroup) obj5;
            n6 n6Var2 = n6.TP;
            int size2 = arrayList.size() + i11 + 1;
            String string3 = size > 1 ? this.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_consignment_list_title, Integer.valueOf(i11 + arrayList.size() + arrayList3.size() + 1), Integer.valueOf(size)) : this.app.getString(nl.kruidvat.voordeelkaart.R.string.to_partner_title);
            Application application = this.app;
            String shopName = deliveryOrderEntryGroup5.getShopName();
            if (shopName == null) {
                shopName = "";
            }
            arrayList6.add(p6.c(deliveryOrderEntryGroup5, size2, string3, application.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_3p_seller, shopName), null, n6Var2, 8, null));
            i11 = i14;
        }
        listC.addAll(arrayList6);
        return kotlin.collections.u.a(listC);
    }

    public static /* synthetic */ void g0(v5 v5Var, DeliveryPromiseUiModel deliveryPromiseUiModel, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        if ((i11 & 4) != 0) {
            z12 = false;
        }
        v5Var.f0(deliveryPromiseUiModel, z11, z12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x03f3, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:133:0x03a8, B:138:0x03b9], limit reached: 218 */
    /* JADX WARN: Path cross not found for [B:140:0x03bd, B:143:0x03c8], limit reached: 218 */
    /* JADX WARN: Path cross not found for [B:143:0x03c8, B:142:0x03c3], limit reached: 218 */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0470 A[LOOP:2: B:178:0x046a->B:180:0x0470, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x05ba  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x063a  */
    /* JADX WARN: Removed duplicated region for block: B:224:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0304  */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r32v2 */
    /* JADX WARN: Type inference failed for: r32v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r32v4 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v50 */
    /* JADX WARN: Type inference failed for: r87v0 */
    /* JADX WARN: Type inference failed for: r87v1, types: [sb0.z6] */
    /* JADX WARN: Type inference failed for: r87v2 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:190:0x058f -> B:191:0x059f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:193:0x05ba -> B:192:0x05b5). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h0(com.ovolab.asw.consumer2.network.model.address.Address r111, kotlin.coroutines.Continuation<? super l30.j0> r112) {
        /*
            Method dump skipped, instruction units count: 1717
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sb0.v5.h0(com.ovolab.asw.consumer2.network.model.address.Address, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l0() {
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new q(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m0(StoreStock store) {
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new r(store, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r0() {
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new v(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s0() {
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new w(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t0(v5 v5Var, LocationManager locationManager, List addresses) {
        String addressLine;
        kotlin.jvm.internal.s.i(addresses, "addresses");
        android.location.Address address = (android.location.Address) kotlin.collections.u.u0(addresses);
        if (address == null || (addressLine = address.getAddressLine(0)) == null) {
            return;
        }
        v5Var.L0(addressLine);
        v5Var.w0(addressLine);
        locationManager.removeUpdates(v5Var);
    }

    public final void A0(boolean anyMissingPromotion) {
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new b0(anyMissingPromotion, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B0(sb0.DeliveryModeUiModel r60, kotlin.coroutines.Continuation<? super l30.j0> r61) {
        /*
            Method dump skipped, instruction units count: 690
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sb0.v5.B0(sb0.m6, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void C0(Order order) {
        this.order = order;
    }

    public final void D0(StoreMasterData storeData, int position) {
        CheckoutUiState value;
        if (storeData == null) {
            return;
        }
        i70.b0<CheckoutUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, CheckoutUiState.b(value, true, null, null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, 0L, false, false, false, false, null, null, null, false, false, false, false, false, null, -2, 127, null)));
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new d0(storeData, this, position, null), 2, null);
    }

    public final boolean E0() {
        w7 pickupDeliveryPromiseState = this._uiState.getValue().getPickupDeliveryPromiseState();
        Object obj = null;
        w7.Promised promised = pickupDeliveryPromiseState instanceof w7.Promised ? (w7.Promised) pickupDeliveryPromiseState : null;
        if (promised == null) {
            return false;
        }
        Iterator<T> it = promised.c().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            DeliveryPromiseUiModel deliveryPromiseUiModel = (DeliveryPromiseUiModel) next;
            if (deliveryPromiseUiModel.getIsSelected() && deliveryPromiseUiModel.getDeliveryType() == yd0.x.CCT) {
                obj = next;
                break;
            }
        }
        return obj != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object F0(kotlin.coroutines.Continuation<? super l30.j0> r51) {
        /*
            Method dump skipped, instruction units count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sb0.v5.F0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void G0() {
        CheckoutUiState value;
        i70.b0<CheckoutUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, CheckoutUiState.b(value, false, null, null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, 0L, false, false, !r3.getGoToPayment(), false, null, null, null, false, false, false, false, false, null, -268435457, 127, null)));
    }

    public final void H0() {
        this.completeProfileUseCase.D(new z30.l() { // from class: sb0.u5
            @Override // z30.l
            public final Object invoke(Object obj) {
                return v5.J0(this.f68394a, ((Boolean) obj).booleanValue());
            }
        });
    }

    public final void I0(sb0.a addressType) {
        kotlin.jvm.internal.s.i(addressType, "addressType");
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new g0(addressType, null), 2, null);
    }

    public final void K0(List<KVOnlineOrderEntryUiModel> entries) {
        kotlin.jvm.internal.s.i(entries, "entries");
        f70.k.d(androidx.view.e1.a(this), null, null, new h0(entries, null), 3, null);
    }

    public final void Q() {
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new d(null), 2, null);
    }

    public final void R() {
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new e(null), 2, null);
    }

    public final void S() {
        CheckoutUiState value;
        i70.b0<CheckoutUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, CheckoutUiState.b(value, false, null, null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, 0L, false, false, false, false, null, null, null, false, false, false, false, false, null, -1, R.styleable.AppCompatTheme_windowFixedHeightMinor, null)));
    }

    public final void T() {
        CheckoutUiState value;
        i70.b0<CheckoutUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, CheckoutUiState.b(value, false, null, null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, 0L, false, false, false, false, null, null, null, false, false, false, false, false, null, -1073741825, 127, null)));
        s0();
    }

    public final void U() {
        CheckoutUiState value;
        i70.b0<CheckoutUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, CheckoutUiState.b(value, false, null, null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, 0L, false, false, false, false, null, null, null, false, false, false, false, false, null, -1, 63, null)));
    }

    public final void V() {
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new f(null), 2, null);
    }

    public final void X() {
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new h(null), 2, null);
    }

    public final void Y(yd0.x storeAvailableDeliveryOption) {
        f70.k.d(androidx.view.e1.a(this), null, null, new i(storeAvailableDeliveryOption, this, null), 3, null);
    }

    /* JADX INFO: renamed from: Z, reason: from getter */
    public final Application getApp() {
        return this.app;
    }

    public final void a0() {
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new j(null), 2, null);
        W();
    }

    /* JADX INFO: renamed from: b0, reason: from getter */
    public final kc0.a1 getCompleteProfileUseCase() {
        return this.completeProfileUseCase;
    }

    public final void f0(DeliveryPromiseUiModel deliveryPromise, boolean showModal, boolean goToMissingProductsPage) {
        kotlin.jvm.internal.s.i(deliveryPromise, "deliveryPromise");
        f70.k.d(androidx.view.e1.a(this), null, null, new m(deliveryPromise, showModal, goToMissingProductsPage, null), 3, null);
    }

    /* JADX INFO: renamed from: i0, reason: from getter */
    public final kc0.a1 getEditAddressUseCase() {
        return this.editAddressUseCase;
    }

    public final void j0(String shopId) {
        kotlin.jvm.internal.s.i(shopId, "shopId");
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new p(shopId, this, null), 2, null);
    }

    /* JADX INFO: renamed from: k0, reason: from getter */
    public final Order getOrder() {
        return this.order;
    }

    public final void n0() {
        kc0.a1 a1Var = this._uiState.getValue().getDestination() == sb0.z.COMPLETE_PROFILE ? this.completeProfileUseCase : this.editAddressUseCase;
        FormStepUIState value = a1Var.o().getValue();
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new s(value, a1Var, value.d(), null), 2, null);
    }

    public final i70.p0<CheckoutUiState> o0() {
        return this.uiState;
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) throws IOException {
        android.location.Address address;
        String addressLine;
        kotlin.jvm.internal.s.i(location, "location");
        Object systemService = this.app.getSystemService("location");
        kotlin.jvm.internal.s.g(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        final LocationManager locationManager = (LocationManager) systemService;
        Geocoder geocoder = new Geocoder(this.app, Locale.getDefault());
        if (Build.VERSION.SDK_INT >= 33) {
            geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 1, new Geocoder.GeocodeListener() { // from class: sb0.t5
                @Override // android.location.Geocoder.GeocodeListener
                public final void onGeocode(List list) {
                    v5.t0(this.f68374a, locationManager, list);
                }
            });
            return;
        }
        List<android.location.Address> fromLocation = geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 1);
        if (fromLocation == null || (address = (android.location.Address) kotlin.collections.u.u0(fromLocation)) == null || (addressLine = address.getAddressLine(0)) == null) {
            return;
        }
        L0(addressLine);
        w0(addressLine);
        locationManager.removeUpdates(this);
    }

    public final void p0() {
        CheckoutUiState value;
        i70.b0<CheckoutUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, CheckoutUiState.b(value, true, null, null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, 0L, false, false, false, false, null, null, null, false, false, false, false, false, null, -2, 127, null)));
        f70.k.d(androidx.view.e1.a(this), f70.e1.c(), null, new t(null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q0(java.lang.String r53, kotlin.coroutines.Continuation<? super java.lang.Boolean> r54) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sb0.v5.q0(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void u0(PickupStoreResponseUiModel storeDetails) {
        kotlin.jvm.internal.s.i(storeDetails, "storeDetails");
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new x(storeDetails, null), 2, null);
    }

    public final void v0() {
        List<DeliveryPromiseUiModel> listC;
        DeliveryPromiseUiModel deliveryPromiseUiModelA;
        CheckoutUiState value;
        CheckoutUiState value2 = this._uiState.getValue();
        Cart cart = value2.getCart();
        if (cart != null) {
            e90.a.f25306a.a(new CheckoutAddedShippingInfoEvent(cart));
        }
        if (value2.getHasOnlyMarketplaceOrDigitalProducts()) {
            i70.b0<CheckoutUiState> b0Var = this._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, CheckoutUiState.b(value, false, null, null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, 0L, false, false, true, false, null, null, null, false, false, false, false, false, null, -268435457, 127, null)));
            return;
        }
        DeliveryPromiseProducts deliveryPromiseProducts = value2.getDeliveryPromiseProducts();
        List<KVOnlineOrderEntryUiModel> listC2 = deliveryPromiseProducts != null ? deliveryPromiseProducts.c() : null;
        if (listC2 == null || listC2.isEmpty()) {
            int i11 = c.f68515a[value2.getSelectedType().ordinal()];
            if (i11 == 1) {
                z0(value2.getAnyMissingPromotion());
                return;
            } else {
                if (i11 != 2) {
                    return;
                }
                A0(value2.getAnyMissingPromotion());
                return;
            }
        }
        w7 pickupDeliveryPromiseState = value2.getPickupDeliveryPromiseState();
        w7.Promised promised = pickupDeliveryPromiseState instanceof w7.Promised ? (w7.Promised) pickupDeliveryPromiseState : null;
        if (promised == null || (listC = promised.c()) == null || (deliveryPromiseUiModelA = yd0.u.a(listC)) == null) {
            return;
        }
        g0(this, deliveryPromiseUiModelA, false, true, 2, null);
    }

    public final void w0(String query) {
        kotlin.jvm.internal.s.i(query, "query");
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new y(query, null), 2, null);
    }

    public final void x0(DeliveryPromiseUiModel deliveryPromise) {
        kotlin.jvm.internal.s.i(deliveryPromise, "deliveryPromise");
        v5 v5Var = this;
        i70.b0<CheckoutUiState> b0Var = v5Var._uiState;
        DeliveryPromiseUiModel deliveryPromiseUiModel = null;
        while (true) {
            CheckoutUiState value = b0Var.getValue();
            CheckoutUiState checkoutUiStateB = value;
            w7 pickupDeliveryPromiseState = checkoutUiStateB.getPickupDeliveryPromiseState();
            w7.Promised promised = pickupDeliveryPromiseState instanceof w7.Promised ? (w7.Promised) pickupDeliveryPromiseState : null;
            if (promised != null) {
                List<DeliveryPromiseUiModel> listC = promised.c();
                ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listC, 10));
                for (DeliveryPromiseUiModel deliveryPromiseUiModel2 : listC) {
                    boolean zE = kotlin.jvm.internal.s.e(deliveryPromiseUiModel2.getDeliveryPromise().getId(), deliveryPromise.getDeliveryPromise().getId());
                    if (zE) {
                        deliveryPromiseUiModel = deliveryPromiseUiModel2;
                    }
                    arrayList.add(DeliveryPromiseUiModel.b(deliveryPromiseUiModel2, null, null, zE, false, 11, null));
                }
                w7.Promised promisedB = promised.b(kotlin.collections.u.k1(arrayList));
                checkoutUiStateB = CheckoutUiState.b(checkoutUiStateB, false, null, null, null, false, false, false, false, null, null, null, null, promisedB, null, null, null, null, null, null, false, null, null, null, null, null, 0L, false, false, false, promisedB.a(), null, null, null, false, false, false, false, false, null, -536875009, 127, null);
            }
            if (b0Var.d(value, checkoutUiStateB)) {
                break;
            } else {
                v5Var = this;
            }
        }
        if (deliveryPromiseUiModel != null) {
            g0(v5Var, deliveryPromiseUiModel, false, false, 6, null);
        }
    }

    public final void y0(DeliverySlotUiModel slot) {
        kotlin.jvm.internal.s.i(slot, "slot");
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new z(slot, null), 2, null);
    }

    public final void z0(boolean anyMissingPromotion) {
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new a0(anyMissingPromotion, null), 2, null);
    }
}
