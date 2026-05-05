package kotlin;

import android.app.Application;
import android.net.Uri;
import androidx.view.C1408o;
import androidx.view.d1;
import androidx.view.e1;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.extension.product.ProductExtKt;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.cart.Cart;
import com.ovolab.asw.consumer2.network.model.cart.RemovedProducts;
import com.ovolab.asw.consumer2.network.model.order.OrderEntries;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.product.MissedPromotion;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.store.MarketShopDetail;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.controller.MarketplaceController;
import com.ovolab.criteo.ASWCriteo;
import f70.b2;
import f70.e2;
import f70.o0;
import f70.y0;
import fa0.UIError;
import g80.c;
import i70.p0;
import i70.r0;
import ib0.IncentiveMessageUiModel;
import ib0.KVCartUiModel;
import ib0.KVOfflineOrderEntryUiModel;
import ib0.KVOnlineOrderEntryUiModel;
import ie0.ProductUiState;
import ie0.i0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.C2009e6;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.t0;
import l30.j0;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: renamed from: fb0.e6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CartViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\"\u001a\u00020\u001b2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010'\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u001eH\u0002¢\u0006\u0004\b'\u0010(J\u0019\u0010+\u001a\u00020\u001b2\b\b\u0002\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J)\u00102\u001a\u0002012\u0006\u0010-\u001a\u00020 2\b\u0010.\u001a\u0004\u0018\u00010)2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u001bH\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u001bH\u0002¢\u0006\u0004\b6\u00105J\u000f\u00107\u001a\u00020\u001bH\u0002¢\u0006\u0004\b7\u00105J\u0017\u00109\u001a\u00020\u001b2\u0006\u00100\u001a\u000208H\u0002¢\u0006\u0004\b9\u0010:J\u0010\u0010;\u001a\u00020\u001bH\u0082@¢\u0006\u0004\b;\u0010<J\u0015\u0010>\u001a\u00020\u001b2\u0006\u0010=\u001a\u00020)¢\u0006\u0004\b>\u0010,J!\u0010@\u001a\u00020\u001b2\u0006\u0010?\u001a\u00020\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b@\u0010#J\u0015\u0010B\u001a\u00020\u001b2\u0006\u0010A\u001a\u000201¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020\u001b¢\u0006\u0004\bD\u00105J\r\u0010E\u001a\u00020\u001b¢\u0006\u0004\bE\u00105J%\u0010I\u001a\u00020\u001b2\u0006\u0010F\u001a\u00020\u001e2\u0006\u0010G\u001a\u00020\u00192\u0006\u0010H\u001a\u00020\u001e¢\u0006\u0004\bI\u0010JJ'\u0010L\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00192\u0006\u0010H\u001a\u00020\u001e2\b\b\u0002\u0010K\u001a\u000201¢\u0006\u0004\bL\u0010MJ\r\u0010N\u001a\u00020\u001b¢\u0006\u0004\bN\u00105J\u0015\u0010P\u001a\u00020\u001b2\u0006\u0010O\u001a\u00020$¢\u0006\u0004\bP\u0010QJ\r\u0010R\u001a\u00020\u001b¢\u0006\u0004\bR\u00105J\u0015\u0010U\u001a\u00020\u001b2\u0006\u0010T\u001a\u00020S¢\u0006\u0004\bU\u0010VJ\r\u0010W\u001a\u00020\u001b¢\u0006\u0004\bW\u00105J\r\u0010X\u001a\u00020\u001b¢\u0006\u0004\bX\u00105J\r\u0010Y\u001a\u00020\u001b¢\u0006\u0004\bY\u00105J\r\u0010Z\u001a\u00020\u001b¢\u0006\u0004\bZ\u00105J\u001f\u0010]\u001a\u00020\u001b2\b\b\u0002\u0010[\u001a\u0002012\u0006\u0010%\u001a\u00020\\¢\u0006\u0004\b]\u0010^J\r\u0010_\u001a\u00020\u001b¢\u0006\u0004\b_\u00105J\u0015\u0010`\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u0019¢\u0006\u0004\b`\u0010aJ\u001d\u0010c\u001a\u00020\u001b2\u0006\u0010b\u001a\u00020)2\u0006\u0010.\u001a\u00020)¢\u0006\u0004\bc\u0010dJ\r\u0010e\u001a\u00020\u001b¢\u0006\u0004\be\u00105J\r\u0010f\u001a\u00020\u001b¢\u0006\u0004\bf\u00105J\r\u0010g\u001a\u00020\u001b¢\u0006\u0004\bg\u00105J\r\u0010h\u001a\u00020\u001b¢\u0006\u0004\bh\u00105J!\u0010k\u001a\u00020\u001b2\b\b\u0002\u0010i\u001a\u0002012\b\b\u0002\u0010j\u001a\u000201¢\u0006\u0004\bk\u0010lJ\r\u0010m\u001a\u00020\u001b¢\u0006\u0004\bm\u00105J\r\u0010n\u001a\u00020\u001b¢\u0006\u0004\bn\u00105J\u0015\u0010p\u001a\u00020\u001b2\u0006\u0010o\u001a\u000201¢\u0006\u0004\bp\u0010CJ\r\u0010q\u001a\u00020\u001b¢\u0006\u0004\bq\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010}R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0016\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0016\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0016\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001f\u0010\u008a\u0001\u001a\n\u0012\u0005\u0012\u00030\u0087\u00010\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R$\u0010\u0090\u0001\u001a\n\u0012\u0005\u0012\u00030\u0087\u00010\u008b\u00018\u0006¢\u0006\u0010\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001e\u0010\u0094\u0001\u001a\t\u0012\u0004\u0012\u00020$0\u0091\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001a\u0010\u0098\u0001\u001a\u00030\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001a\u0010\u009a\u0001\u001a\u00030\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u0097\u0001R&\u0010\u009c\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u00020 \u0018\u00010\u00180\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0089\u0001R1\u0010¤\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u009e\u00010\u00180\u009d\u00018\u0006¢\u0006\u0017\n\u0006\b\u009f\u0001\u0010 \u0001\u0012\u0005\b£\u0001\u00105\u001a\u0006\b¡\u0001\u0010¢\u0001R,\u0010¨\u0001\u001a\u0017\u0012\u0012\u0012\u0010\u0012\u0005\u0012\u00030¦\u0001\u0012\u0004\u0012\u00020 0¥\u00010\u0091\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0001\u0010\u0093\u0001¨\u0006©\u0001"}, d2 = {"Lfb0/e6;", "Landroidx/lifecycle/d1;", "Landroid/app/Application;", "app", "Lna0/f;", "cartRepository", "Lqb0/b;", "cartSharedPreferences", "Lna0/j;", "componentsRepository", "Lfb0/c6;", "cartUseCase", "Lcom/ovolab/criteo/ASWCriteo;", "aswCriteo", "Lnl/kruidvat/customer/utils/n;", "connectivityHandler", "Lna0/y;", "previousPurchaseRepository", "Lie0/i0;", "productUseCase", "Lie0/z;", "loyaltyUseCase", "<init>", "(Landroid/app/Application;Lna0/f;Lqb0/b;Lna0/j;Lfb0/c6;Lcom/ovolab/criteo/ASWCriteo;Lnl/kruidvat/customer/utils/n;Lna0/y;Lie0/i0;Lie0/z;)V", "", "Lib0/j;", "entries", "Ll30/j0;", "m0", "(Ljava/util/List;)V", "", "remainingValueToTrigger", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "selectedProduct", "R", "(ILcom/ovolab/asw/consumer2/network/model/product/Product;)V", "Lib0/i;", "entry", "currentIndex", "D0", "(Lib0/i;I)V", "", "componentId", "i0", "(Ljava/lang/String;)V", "product", "quantity", "Lib0/f;", "cart", "", "n0", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/lang/String;Lib0/f;)Z", "k0", "()V", "e0", "p0", "Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "T", "(Lcom/ovolab/asw/consumer2/network/model/cart/Cart;)V", "g0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "url", "Q", "currentPromoIndex", "G0", "show", "z0", "(Z)V", "u0", "q0", "newQuantity", "entryUiModel", "index", "F0", "(ILib0/j;I)V", "isTalkbackEnabled", "a0", "(Lib0/j;IZ)V", "v0", "offlineEntry", "s0", "(Lib0/i;)V", "r0", "Lfb0/g5;", "type", "E0", "(Lfb0/g5;)V", "t0", "c0", "Z", "b0", "isChecked", "Lib0/h;", "o0", "(ZLib0/h;)V", "y0", "f0", "(Lib0/j;)V", "productCode", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Ljava/lang/String;Ljava/lang/String;)V", "X", "d0", "V", "C0", "isMergingCart", "isRefresh", "A0", "(ZZ)V", "w0", "Y", "isSigningIn", "x0", "U", "b", "Landroid/app/Application;", "c", "Lna0/f;", "d", "Lqb0/b;", "e", "Lna0/j;", "f", "Lfb0/c6;", "g", "Lcom/ovolab/criteo/ASWCriteo;", "h", "Lnl/kruidvat/customer/utils/n;", "i", "Lna0/y;", "j", "Lie0/i0;", "k", "Lie0/z;", "Li70/b0;", "Lfb0/y5;", "l", "Li70/b0;", "_uiState", "Li70/p0;", "m", "Li70/p0;", "l0", "()Li70/p0;", "uiState", "", "n", "Ljava/util/List;", "offlineRestorableEntries", "Lf70/a0;", "o", "Lf70/a0;", "popupJob", "p", "cartJob", "q", "_purchasedProductsCarousel", "Li70/g;", "Lie0/e0;", "r", "Li70/g;", "h0", "()Li70/g;", "getPurchasedProductsUiState$annotations", "purchasedProductsUiState", "Ll30/s;", "Lcom/ovolab/asw/consumer2/network/model/product/MissedPromotion;", "x", "upsellFreeProducts", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2009e6 extends d1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Application app;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final na0.f cartRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final qb0.b cartSharedPreferences;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final na0.j componentsRepository;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final C1993c6 cartUseCase;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ASWCriteo aswCriteo;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final nl.kruidvat.customer.utils.n connectivityHandler;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final na0.y previousPurchaseRepository;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final i0 productUseCase;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final ie0.z loyaltyUseCase;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<CartUiState> _uiState;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final p0<CartUiState> uiState;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final List<KVOfflineOrderEntryUiModel> offlineRestorableEntries;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private f70.a0 popupJob;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private f70.a0 cartJob;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<List<Product>> _purchasedProductsCarousel;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final i70.g<List<ProductUiState>> purchasedProductsUiState;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final List<l30.s<MissedPromotion, Product>> upsellFreeProducts;

    /* JADX INFO: renamed from: fb0.e6$a */
    /* JADX INFO: compiled from: CartViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$1", f = "CartViewModel.kt", l = {R.styleable.AppCompatTheme_selectableItemBackgroundBorderless}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28834a;

        /* JADX INFO: renamed from: fb0.e6$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CartViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C0409a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C2009e6 f28836a;

            C0409a(C2009e6 c2009e6) {
                this.f28836a = c2009e6;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(User user, Continuation<? super j0> continuation) {
                Object value;
                Object objG0;
                i70.b0 b0Var = this.f28836a._uiState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, CartUiState.b((CartUiState) value, false, null, null, false, null, user, false, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 4194271, null)));
                return (user == null || (objG0 = this.f28836a.g0(continuation)) != q30.b.f()) ? j0.f45804a : objG0;
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C2009e6.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f28834a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.g gVarA = C1408o.a(KVApp.INSTANCE.get().getUser());
                C0409a c0409a = new C0409a(C2009e6.this);
                this.f28834a = 1;
                if (gVarA.collect(c0409a, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.e6$a0 */
    /* JADX INFO: compiled from: CartViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$storeOfflineEntryForRestore$1", f = "CartViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a0 extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28837a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ KVOfflineOrderEntryUiModel f28839c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f28840d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a0(KVOfflineOrderEntryUiModel kVOfflineOrderEntryUiModel, int i11, Continuation<? super a0> continuation) {
            super(2, continuation);
            this.f28839c = kVOfflineOrderEntryUiModel;
            this.f28840d = i11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C2009e6.this.new a0(this.f28839c, this.f28840d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a0) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f28837a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            C2009e6.this.offlineRestorableEntries.add(KVOfflineOrderEntryUiModel.b(this.f28839c, null, null, false, kotlin.coroutines.jvm.internal.b.d(this.f28840d), 7, null));
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.e6$b */
    /* JADX INFO: compiled from: CartViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$2", f = "CartViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28841a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C2009e6.this.new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            q30.b.f();
            if (this.f28841a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            i70.b0 b0Var = C2009e6.this._uiState;
            C2009e6 c2009e6 = C2009e6.this;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, CartUiState.b((CartUiState) value, false, null, null, false, c2009e6.cartRepository.getCartType(), null, false, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 4194287, null)));
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.e6$b0 */
    /* JADX INFO: compiled from: CartViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$switchCartType$1", f = "CartViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b0 extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28843a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ EnumC2024g5 f28845c;

        /* JADX INFO: renamed from: fb0.e6$b0$a */
        /* JADX INFO: compiled from: CartViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f28846a;

            static {
                int[] iArr = new int[EnumC2024g5.values().length];
                try {
                    iArr[EnumC2024g5.ONLINE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC2024g5.OFFLINE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC2024g5.OFFLINE_MIXED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f28846a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b0(EnumC2024g5 enumC2024g5, Continuation<? super b0> continuation) {
            super(2, continuation);
            this.f28845c = enumC2024g5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C2009e6.this.new b0(this.f28845c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b0) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            CartUiState cartUiStateB;
            q30.b.f();
            if (this.f28843a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            i70.b0 b0Var = C2009e6.this._uiState;
            EnumC2024g5 enumC2024g5 = this.f28845c;
            C2009e6 c2009e6 = C2009e6.this;
            do {
                value = b0Var.getValue();
                CartUiState cartUiState = (CartUiState) value;
                if (cartUiState.getCartType() == enumC2024g5) {
                    return j0.f45804a;
                }
                c2009e6.cartRepository.a0(enumC2024g5);
                int i11 = a.f28846a[enumC2024g5.ordinal()];
                if (i11 == 1) {
                    cartUiStateB = CartUiState.b(cartUiState, false, null, null, false, c2009e6.cartRepository.getCartType(), null, false, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 4194287, null);
                } else if (i11 == 2) {
                    na0.f fVar = c2009e6.cartRepository;
                    KVCartUiModel cartState = cartUiState.getCartState();
                    fVar.a0((cartState == null || !cartState.b()) ? c2009e6.cartRepository.getCartType() : EnumC2024g5.OFFLINE_MIXED);
                    cartUiStateB = CartUiState.b(cartUiState, false, null, null, false, c2009e6.cartRepository.getCartType(), null, false, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 4194287, null);
                } else {
                    if (i11 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    cartUiStateB = CartUiState.b(cartUiState, false, null, null, false, c2009e6.cartRepository.getCartType(), null, false, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 4194287, null);
                }
            } while (!b0Var.d(value, cartUiStateB));
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.e6$c */
    /* JADX INFO: compiled from: CartViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$3", f = "CartViewModel.kt", l = {111}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28847a;

        /* JADX INFO: renamed from: fb0.e6$c$a */
        /* JADX INFO: compiled from: CartViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$3$1", f = "CartViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lib0/i;", "notes", "Ll30/j0;", "<anonymous>", "(Ljava/util/List;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<List<KVOfflineOrderEntryUiModel>, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f28849a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f28850b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ C2009e6 f28851c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C2009e6 c2009e6, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f28851c = c2009e6;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(List<KVOfflineOrderEntryUiModel> list, Continuation<? super j0> continuation) {
                return ((a) create(list, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f28851c, continuation);
                aVar.f28850b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object value;
                CartUiState cartUiState;
                KVCartUiModel cartState;
                List list = (List) this.f28850b;
                q30.b.f();
                if (this.f28849a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                i70.b0 b0Var = this.f28851c._uiState;
                do {
                    value = b0Var.getValue();
                    cartUiState = (CartUiState) value;
                    cartState = cartUiState.getCartState();
                } while (!b0Var.d(value, CartUiState.b(cartUiState, false, null, cartState != null ? KVCartUiModel.f(cartState, null, null, list, 3, null) : null, false, null, null, false, false, System.currentTimeMillis(), null, null, null, null, null, null, false, null, null, false, false, false, false, 4194043, null)));
                return j0.f45804a;
            }
        }

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C2009e6.this.new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f28847a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.g<List<KVOfflineOrderEntryUiModel>> gVarG = C2009e6.this.cartSharedPreferences.g();
                a aVar = new a(C2009e6.this, null);
                this.f28847a = 1;
                if (i70.i.j(gVarG, aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.e6$c0 */
    /* JADX INFO: compiled from: CartViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$updateEntry$1", f = "CartViewModel.kt", l = {268}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c0 extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28852a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f28854c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ KVOnlineOrderEntryUiModel f28855d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f28856e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c0(int i11, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, int i12, Continuation<? super c0> continuation) {
            super(2, continuation);
            this.f28854c = i11;
            this.f28855d = kVOnlineOrderEntryUiModel;
            this.f28856e = i12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 n(C2009e6 c2009e6) {
            Object value;
            i70.b0 b0Var = c2009e6._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, CartUiState.b((CartUiState) value, true, null, null, false, null, null, false, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 4194302, null)));
            return j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 o() {
            return j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 p(UIError uIError) {
            return j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C2009e6.this.new c0(this.f28854c, this.f28855d, this.f28856e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c0) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f28852a;
            if (i11 == 0) {
                l30.v.b(obj);
                C1993c6 c1993c6 = C2009e6.this.cartUseCase;
                c.b bVar = c.b.f31496b;
                int i12 = this.f28854c;
                KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel = this.f28855d;
                int i13 = this.f28856e;
                final C2009e6 c2009e6 = C2009e6.this;
                z30.a<j0> aVar = new z30.a() { // from class: fb0.o6
                    @Override // z30.a
                    public final Object invoke() {
                        return C2009e6.c0.n(c2009e6);
                    }
                };
                z30.a<j0> aVar2 = new z30.a() { // from class: fb0.p6
                    @Override // z30.a
                    public final Object invoke() {
                        return C2009e6.c0.o();
                    }
                };
                z30.l<? super UIError, j0> lVar = new z30.l() { // from class: fb0.q6
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return C2009e6.c0.p((UIError) obj2);
                    }
                };
                this.f28852a = 1;
                if (c1993c6.A(i12, kVOnlineOrderEntryUiModel, i13, bVar, aVar, aVar2, lVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.e6$d */
    /* JADX INFO: compiled from: CartViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$addSuperDealProductToCart$1", f = "CartViewModel.kt", l = {774}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28857a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f28859c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f28860d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, String str2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f28859c = str;
            this.f28860d = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 l(C2009e6 c2009e6, UIError uIError) {
            Object value;
            i70.b0 b0Var = c2009e6._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, CartUiState.b((CartUiState) value, false, uIError, null, false, null, null, false, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 4194301, null)));
            return j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C2009e6.this.new d(this.f28859c, this.f28860d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            d dVar = this;
            Object objF = q30.b.f();
            int i11 = dVar.f28857a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.b0 b0Var = C2009e6.this._uiState;
                while (true) {
                    Object value = b0Var.getValue();
                    if (b0Var.d(value, CartUiState.b((CartUiState) value, true, null, null, false, null, null, false, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 4194302, null))) {
                        break;
                    }
                    dVar = this;
                }
                C1993c6 c1993c6 = C2009e6.this.cartUseCase;
                String str = dVar.f28859c;
                String str2 = dVar.f28860d;
                final C2009e6 c2009e6 = C2009e6.this;
                z30.l<? super UIError, j0> lVar = new z30.l() { // from class: fb0.f6
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return C2009e6.d.l(c2009e6, (UIError) obj2);
                    }
                };
                dVar.f28857a = 1;
                if (c1993c6.m(str, str2, true, lVar, dVar) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.e6$e */
    /* JADX INFO: compiled from: CartViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$addToCartFromShoppingList$1", f = "CartViewModel.kt", l = {135}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f28861a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f28862b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f28863c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f28864d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f28865e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f28866f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ C2009e6 f28867g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, C2009e6 c2009e6, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f28866f = str;
            this.f28867g = c2009e6;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new e(this.f28866f, this.f28867g, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f28865e;
            if (i11 == 0) {
                l30.v.b(obj);
                Uri uri = Uri.parse(this.f28866f);
                List<String> queryParameters = uri.getQueryParameters("productId");
                List<String> queryParameters2 = uri.getQueryParameters("quantity");
                if (queryParameters.size() != queryParameters2.size()) {
                    return j0.f45804a;
                }
                kotlin.jvm.internal.s.f(queryParameters);
                ArrayList arrayList = new ArrayList(kotlin.collections.u.y(queryParameters, 10));
                int i12 = 0;
                for (Object obj2 : queryParameters) {
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        kotlin.collections.u.x();
                    }
                    String str = queryParameters2.get(i12);
                    kotlin.jvm.internal.s.h(str, "get(...)");
                    arrayList.add(new OrderEntry(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new Product(null, null, null, null, null, null, null, null, null, null, null, null, (String) obj2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -4097, -1, -1, -1, -1, 15, null), null, kotlin.coroutines.jvm.internal.b.d(Integer.parseInt(str)), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -5242881, 4095, null));
                    i12 = i13;
                }
                na0.f fVar = this.f28867g.cartRepository;
                OrderEntries orderEntries = new OrderEntries(arrayList);
                this.f28861a = kotlin.coroutines.jvm.internal.l.a(uri);
                this.f28862b = kotlin.coroutines.jvm.internal.l.a(queryParameters);
                this.f28863c = kotlin.coroutines.jvm.internal.l.a(queryParameters2);
                this.f28864d = kotlin.coroutines.jvm.internal.l.a(arrayList);
                this.f28865e = 1;
                if (fVar.s(orderEntries, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            na0.f.X(this.f28867g.cartRepository, false, 1, null);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.e6$f */
    /* JADX INFO: compiled from: CartViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$addUpsellProductsToCart$1", f = "CartViewModel.kt", l = {235, 251}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28868a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Product f28869b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2009e6 f28870c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f28871d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Product product, C2009e6 c2009e6, int i11, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f28869b = product;
            this.f28870c = c2009e6;
            this.f28871d = i11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new f(this.f28869b, this.f28870c, this.f28871d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0123, code lost:
        
            if (r0.s(r1, r58) == r9) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x01c4, code lost:
        
            if (na0.f.v(r0, r2, r2, null, false, true, r58, 12, null) == r9) goto L37;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r59) {
            /*
                Method dump skipped, instruction units count: 522
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C2009e6.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: fb0.e6$g */
    /* JADX INFO: compiled from: CartViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$checkForOutOfStockProducts$1", f = "CartViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28872a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Cart f28873b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2009e6 f28874c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Cart cart, C2009e6 c2009e6, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f28873b = cart;
            this.f28874c = c2009e6;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new g(this.f28873b, this.f28874c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            q30.b.f();
            if (this.f28872a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            List<RemovedProducts> removedProducts = this.f28873b.getRemovedProducts();
            i70.b0 b0Var = this.f28874c._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, CartUiState.b((CartUiState) value, false, null, null, false, null, null, false, false, 0L, null, null, null, null, null, null, !(removedProducts == null || removedProducts.isEmpty()), null, null, false, false, false, false, 4161535, null)));
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.e6$h */
    /* JADX INFO: compiled from: CartViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$checkLoyaltyPoints$1", f = "CartViewModel.kt", l = {1025}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class h extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28875a;

        h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C2009e6.this.new h(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((h) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f28875a;
            if (i11 == 0) {
                l30.v.b(obj);
                ie0.z zVar = C2009e6.this.loyaltyUseCase;
                this.f28875a = 1;
                if (ie0.z.b(zVar, false, this, 1, null) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.e6$i */
    /* JADX INFO: compiled from: CartViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$closeOutOfStockPopup$1", f = "CartViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class i extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28877a;

        i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C2009e6.this.new i(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((i) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            q30.b.f();
            if (this.f28877a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            i70.b0 b0Var = C2009e6.this._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, CartUiState.b((CartUiState) value, false, null, null, false, null, null, false, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 4161535, null)));
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.e6$j */
    /* JADX INFO: compiled from: CartViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$deleteAllItems$1", f = "CartViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class j extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28879a;

        /* JADX INFO: renamed from: fb0.e6$j$a */
        /* JADX INFO: compiled from: CartViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$deleteAllItems$1$2", f = "CartViewModel.kt", l = {498, 504}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f28881a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f28882b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f28883c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f28884d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f28885e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            Object f28886f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            Object f28887g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            int f28888h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            int f28889i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f28890j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            int f28891k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ C2009e6 f28892l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C2009e6 c2009e6, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f28892l = c2009e6;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f28892l, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x007c  */
            /* JADX WARN: Removed duplicated region for block: B:18:0x00a4  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x0119  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x0127  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x0184  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x0187  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00ff -> B:30:0x0102). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r37) {
                /*
                    Method dump skipped, instruction units count: 398
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.C2009e6.j.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C2009e6.this.new j(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((j) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            q30.b.f();
            if (this.f28879a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            i70.b0 b0Var = C2009e6.this._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, CartUiState.b((CartUiState) value, true, null, null, false, null, null, false, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 4194302, null)));
            f70.k.d(e1.a(C2009e6.this), f70.e1.a(), null, new a(C2009e6.this, null), 2, null);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.e6$k */
    /* JADX INFO: compiled from: CartViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$deleteEntry$1", f = "CartViewModel.kt", l = {290}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class k extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28893a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ KVOnlineOrderEntryUiModel f28895c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f28896d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f28897e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, boolean z11, int i11, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f28895c = kVOnlineOrderEntryUiModel;
            this.f28896d = z11;
            this.f28897e = i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 o(C2009e6 c2009e6) {
            Object value;
            i70.b0 b0Var = c2009e6._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, CartUiState.b((CartUiState) value, true, null, null, false, null, null, false, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 4194302, null)));
            return j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 p(C2009e6 c2009e6) {
            Object value;
            i70.b0 b0Var = c2009e6._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, CartUiState.b((CartUiState) value, false, null, null, false, null, null, false, true, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 4194175, null)));
            return j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 q(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, C2009e6 c2009e6, int i11) {
            Object value;
            Product product;
            OrderEntry entry = kVOnlineOrderEntryUiModel.getEntry();
            if (entry != null && (product = entry.getProduct()) != null) {
                e90.a aVar = e90.a.f25306a;
                Integer quantity = kVOnlineOrderEntryUiModel.getEntry().getQuantity();
                aVar.a(new v80.e(product, quantity != null ? quantity.intValue() : 0, Integer.valueOf(i11), c.b.f31496b, null, null, 48, null));
            }
            i70.b0 b0Var = c2009e6._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, CartUiState.b((CartUiState) value, false, null, null, false, null, null, false, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 4194175, null)));
            return j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 r(C2009e6 c2009e6, UIError uIError) {
            Object value;
            i70.b0 b0Var = c2009e6._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, CartUiState.b((CartUiState) value, false, uIError, null, false, null, null, false, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 4194300, null)));
            return j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C2009e6.this.new k(this.f28895c, this.f28896d, this.f28897e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((k) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f28893a;
            if (i11 == 0) {
                l30.v.b(obj);
                C1993c6 c1993c6 = C2009e6.this.cartUseCase;
                KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel = this.f28895c;
                final C2009e6 c2009e6 = C2009e6.this;
                z30.a<j0> aVar = new z30.a() { // from class: fb0.g6
                    @Override // z30.a
                    public final Object invoke() {
                        return C2009e6.k.o(c2009e6);
                    }
                };
                final C2009e6 c2009e62 = C2009e6.this;
                z30.a<j0> aVar2 = new z30.a() { // from class: fb0.h6
                    @Override // z30.a
                    public final Object invoke() {
                        return C2009e6.k.p(c2009e62);
                    }
                };
                final KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel2 = this.f28895c;
                final C2009e6 c2009e63 = C2009e6.this;
                final int i12 = this.f28897e;
                z30.a<j0> aVar3 = new z30.a() { // from class: fb0.i6
                    @Override // z30.a
                    public final Object invoke() {
                        return C2009e6.k.q(kVOnlineOrderEntryUiModel2, c2009e63, i12);
                    }
                };
                final C2009e6 c2009e64 = C2009e6.this;
                z30.l<? super UIError, j0> lVar = new z30.l() { // from class: fb0.j6
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return C2009e6.k.r(c2009e64, (UIError) obj2);
                    }
                };
                boolean z11 = this.f28896d;
                this.f28893a = 1;
                if (c1993c6.q(kVOnlineOrderEntryUiModel, aVar, aVar2, aVar3, lVar, z11, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.e6$l */
    /* JADX INFO: compiled from: CartViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$deleteForbiddenItems$1", f = "CartViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class l extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28898a;

        /* JADX INFO: renamed from: fb0.e6$l$a */
        /* JADX INFO: compiled from: CartViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$deleteForbiddenItems$1$2", f = "CartViewModel.kt", l = {533, 535}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f28900a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f28901b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f28902c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f28903d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f28904e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            Object f28905f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            int f28906g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            int f28907h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            int f28908i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ C2009e6 f28909j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C2009e6 c2009e6, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f28909j = c2009e6;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f28909j, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            /* JADX WARN: Removed duplicated region for block: B:32:0x0126  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x0190  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x0193  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0126 -> B:33:0x012d). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r43) {
                /*
                    Method dump skipped, instruction units count: 412
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.C2009e6.l.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        l(Continuation<? super l> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C2009e6.this.new l(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((l) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            q30.b.f();
            if (this.f28898a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            i70.b0 b0Var = C2009e6.this._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, CartUiState.b((CartUiState) value, true, null, null, false, null, null, false, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 4194302, null)));
            f70.k.d(e1.a(C2009e6.this), f70.e1.a(), null, new a(C2009e6.this, null), 2, null);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.e6$m */
    /* JADX INFO: compiled from: CartViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$deleteSelectedItems$1", f = "CartViewModel.kt", l = {471}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class m extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f28910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f28911b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f28912c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f28913d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f28914e;

        m(Continuation<? super m> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C2009e6.this.new m(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((m) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00ec  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x0136  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x013f  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r34) {
            /*
                Method dump skipped, instruction units count: 338
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C2009e6.m.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: fb0.e6$n */
    /* JADX INFO: compiled from: CartViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$getIncentiveMessages$1", f = "CartViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class n extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28916a;

        /* JADX INFO: renamed from: fb0.e6$n$a */
        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t11, T t12) {
                return o30.a.e(((MissedPromotion) t12).getPriority(), ((MissedPromotion) t11).getPriority());
            }
        }

        n(Continuation<? super n> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C2009e6.this.new n(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((n) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            CartUiState cartUiState;
            ArrayList arrayList;
            Cart cart;
            List<MissedPromotion> incentiveMessages;
            q30.b.f();
            if (this.f28916a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            i70.b0 b0Var = C2009e6.this._uiState;
            do {
                value = b0Var.getValue();
                cartUiState = (CartUiState) value;
                KVCartUiModel cartState = cartUiState.getCartState();
                arrayList = null;
                if (cartState != null && (cart = cartState.getCart()) != null && (incentiveMessages = cart.getIncentiveMessages()) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : incentiveMessages) {
                        if (kotlin.jvm.internal.s.e(((MissedPromotion) obj2).getFreeShippingMessage(), kotlin.coroutines.jvm.internal.b.a(true))) {
                            arrayList2.add(obj2);
                        }
                    }
                    List<MissedPromotion> listY0 = kotlin.collections.u.Y0(arrayList2, new a());
                    if (listY0 != null) {
                        ArrayList arrayList3 = new ArrayList(kotlin.collections.u.y(listY0, 10));
                        for (MissedPromotion missedPromotion : listY0) {
                            List<String> messages = missedPromotion.getMessages();
                            arrayList3.add(new IncentiveMessageUiModel(missedPromotion.getTitle(), messages != null ? kotlin.collections.u.C0(messages, "\n", null, null, 0, null, null, 62, null) : null));
                        }
                        arrayList = new ArrayList();
                        for (Object obj3 : arrayList3) {
                            IncentiveMessageUiModel incentiveMessageUiModel = (IncentiveMessageUiModel) obj3;
                            if (incentiveMessageUiModel.getTitle() != null || incentiveMessageUiModel.getMessage() != null) {
                                arrayList.add(obj3);
                            }
                        }
                    }
                }
            } while (!b0Var.d(value, CartUiState.b(cartUiState, false, null, null, false, null, null, false, false, System.currentTimeMillis(), null, null, null, null, null, arrayList, false, null, null, false, false, false, false, 4177663, null)));
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.e6$o */
    /* JADX INFO: compiled from: CartViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$getMarketplaceSellerInfo$1", f = "CartViewModel.kt", l = {654}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class o extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28918a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ KVOnlineOrderEntryUiModel f28919b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2009e6 f28920c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, C2009e6 c2009e6, Continuation<? super o> continuation) {
            super(2, continuation);
            this.f28919b = kVOnlineOrderEntryUiModel;
            this.f28920c = c2009e6;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new o(this.f28919b, this.f28920c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((o) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            String shopId;
            Object shopDetail$default;
            Object value;
            CartUiState cartUiState;
            Exception exception;
            Object value2;
            CartUiState cartUiState2;
            MarketShopDetail marketShopDetail;
            Object objF = q30.b.f();
            int i11 = this.f28918a;
            if (i11 == 0) {
                l30.v.b(obj);
                MarketplaceController marketplaceController = KVApp.INSTANCE.getApis().getMarketplaceController();
                OrderEntry entry = this.f28919b.getEntry();
                if (entry == null || (shopId = entry.getShopId()) == null) {
                    return j0.f45804a;
                }
                this.f28918a = 1;
                shopDetail$default = MarketplaceController.getShopDetail$default(marketplaceController, shopId, null, this, 2, null);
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
                i70.b0 b0Var = this.f28920c._uiState;
                do {
                    value2 = b0Var.getValue();
                    cartUiState2 = (CartUiState) value2;
                    marketShopDetail = (MarketShopDetail) responseApi.getBody();
                } while (!b0Var.d(value2, CartUiState.b(cartUiState2, false, null, null, false, null, null, false, false, 0L, null, marketShopDetail != null ? ib0.m.a(marketShopDetail) : null, null, null, null, null, false, null, null, false, false, false, false, 4193279, null)));
            } else {
                i70.b0 b0Var2 = this.f28920c._uiState;
                do {
                    value = b0Var2.getValue();
                    cartUiState = (CartUiState) value;
                    exception = responseApi.getException();
                } while (!b0Var2.d(value, CartUiState.b(cartUiState, false, exception != null ? fa0.e.g(exception, null, null, 3, null) : null, null, false, null, null, false, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 4194301, null)));
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.e6$p */
    /* JADX INFO: compiled from: CartViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel", f = "CartViewModel.kt", l = {995}, m = "getPreviousPurchases", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class p extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f28921a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f28923c;

        p(Continuation<? super p> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f28921a = obj;
            this.f28923c |= Integer.MIN_VALUE;
            return C2009e6.this.g0(this);
        }
    }

    /* JADX INFO: renamed from: fb0.e6$q */
    /* JADX INFO: compiled from: CartViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$getSuperDealsItem$1", f = "CartViewModel.kt", l = {677, 687, 708}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class q extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f28924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f28925b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f28926c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f28927d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f28928e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f28929f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f28930g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f28931h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private /* synthetic */ Object f28932i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f28934k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(String str, Continuation<? super q> continuation) {
            super(2, continuation);
            this.f28934k = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            q qVar = C2009e6.this.new q(this.f28934k, continuation);
            qVar.f28932i = obj;
            return qVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((q) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:74:0x024a, code lost:
        
            if (r1 == r8) goto L75;
         */
        /* JADX WARN: Removed duplicated region for block: B:38:0x011c  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0130  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x0178  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r39) {
            /*
                Method dump skipped, instruction units count: 1033
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C2009e6.q.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: fb0.e6$r */
    /* JADX INFO: compiled from: CartViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$getUSPItems$1", f = "CartViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class r extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28935a;

        r(Continuation<? super r> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C2009e6.this.new r(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((r) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:101:0x0093 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:105:? A[LOOP:3: B:21:0x005e->B:105:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0090  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r30) {
            /*
                Method dump skipped, instruction units count: 456
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C2009e6.r.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: fb0.e6$s */
    /* JADX INFO: compiled from: CartViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$onCheckEntry$1", f = "CartViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class s extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28937a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ib0.h f28938b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2009e6 f28939c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f28940d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(ib0.h hVar, C2009e6 c2009e6, boolean z11, Continuation<? super s> continuation) {
            super(2, continuation);
            this.f28938b = hVar;
            this.f28939c = c2009e6;
            this.f28940d = z11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new s(this.f28938b, this.f28939c, this.f28940d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((s) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            int i11;
            Object value;
            CartUiState cartUiState;
            KVCartUiModel cartState;
            List<KVOfflineOrderEntryUiModel> listP;
            Object value2;
            CartUiState cartUiState2;
            Object value3;
            CartUiState cartUiState3;
            int i12;
            List list;
            List<KVOnlineOrderEntryUiModel> listQ;
            q30.b.f();
            if (this.f28937a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            ib0.h hVar = this.f28938b;
            if (hVar instanceof KVOnlineOrderEntryUiModel) {
                i70.b0 b0Var = this.f28939c._uiState;
                ib0.h hVar2 = this.f28938b;
                boolean z11 = this.f28940d;
                C2009e6 c2009e6 = this.f28939c;
                do {
                    value3 = b0Var.getValue();
                    cartUiState3 = (CartUiState) value3;
                    KVCartUiModel cartState2 = cartUiState3.getCartState();
                    List listN1 = (cartState2 == null || (listQ = cartState2.q()) == null) ? null : kotlin.collections.u.n1(listQ);
                    if (listN1 == null) {
                        return j0.f45804a;
                    }
                    Iterator it = listN1.iterator();
                    int i13 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i12 = -1;
                            break;
                        }
                        if (kotlin.jvm.internal.s.e(((KVOnlineOrderEntryUiModel) it.next()).getEntry(), ((KVOnlineOrderEntryUiModel) hVar2).getEntry())) {
                            i12 = i13;
                            break;
                        }
                        i13++;
                    }
                    listN1.remove(i12);
                    KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel = (KVOnlineOrderEntryUiModel) hVar2;
                    list = listN1;
                    list.add(i12, KVOnlineOrderEntryUiModel.d(kVOnlineOrderEntryUiModel, null, z11, null, false, false, false, 61, null));
                    c2009e6.cartSharedPreferences.m(kVOnlineOrderEntryUiModel.getProductCode(), z11);
                } while (!b0Var.d(value3, CartUiState.b(cartUiState3, false, null, KVCartUiModel.f(cartUiState3.getCartState(), null, list, null, 5, null), false, null, null, false, false, System.currentTimeMillis(), null, null, null, null, null, null, false, null, null, false, false, false, false, 4194043, null)));
            } else if (hVar instanceof KVOfflineOrderEntryUiModel) {
                KVCartUiModel cartState3 = ((CartUiState) this.f28939c._uiState.getValue()).getCartState();
                List<KVOfflineOrderEntryUiModel> listN12 = (cartState3 == null || (listP = cartState3.p()) == null) ? null : kotlin.collections.u.n1(listP);
                if (listN12 == null) {
                    return j0.f45804a;
                }
                ib0.h hVar3 = this.f28938b;
                Iterator<KVOfflineOrderEntryUiModel> it2 = listN12.iterator();
                int i14 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i11 = -1;
                        break;
                    }
                    if (kotlin.jvm.internal.s.e(it2.next().getId(), ((KVOfflineOrderEntryUiModel) hVar3).getId())) {
                        i11 = i14;
                        break;
                    }
                    i14++;
                }
                listN12.remove(i11);
                listN12.add(i11, KVOfflineOrderEntryUiModel.b((KVOfflineOrderEntryUiModel) this.f28938b, null, null, this.f28940d, null, 11, null));
                this.f28939c.cartSharedPreferences.l(listN12);
                i70.b0 b0Var2 = this.f28939c._uiState;
                do {
                    value = b0Var2.getValue();
                    cartUiState = (CartUiState) value;
                    cartState = cartUiState.getCartState();
                } while (!b0Var2.d(value, CartUiState.b(cartUiState, false, null, cartState != null ? KVCartUiModel.f(cartState, null, null, listN12, 3, null) : null, false, null, null, false, false, System.currentTimeMillis(), null, null, null, null, null, null, false, null, null, false, false, false, false, 4194043, null)));
            }
            i70.b0 b0Var3 = this.f28939c._uiState;
            C2009e6 c2009e62 = this.f28939c;
            do {
                value2 = b0Var3.getValue();
                cartUiState2 = (CartUiState) value2;
                na0.f fVar = c2009e62.cartRepository;
                KVCartUiModel cartState4 = cartUiState2.getCartState();
                fVar.a0((cartState4 == null || !cartState4.b()) ? EnumC2024g5.OFFLINE : EnumC2024g5.OFFLINE_MIXED);
            } while (!b0Var3.d(value2, CartUiState.b(cartUiState2, false, null, null, false, c2009e62.cartRepository.getCartType(), null, false, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 4194287, null)));
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.e6$t */
    /* JADX INFO: compiled from: CartViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$removeAllOfflineItems$1", f = "CartViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class t extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28941a;

        t(Continuation<? super t> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C2009e6.this.new t(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((t) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f28941a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            C2009e6.this.cartSharedPreferences.l(kotlin.collections.u.n());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.e6$u */
    /* JADX INFO: compiled from: CartViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$removeOfflineEntry$1", f = "CartViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class u extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28943a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f28944b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ KVOfflineOrderEntryUiModel f28946d;

        /* JADX INFO: renamed from: fb0.e6$u$a */
        /* JADX INFO: compiled from: CartViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$removeOfflineEntry$1$2", f = "CartViewModel.kt", l = {406}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f28947a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2009e6 f28948b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C2009e6 c2009e6, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f28948b = c2009e6;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f28948b, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object value;
                Object value2;
                Object objF = q30.b.f();
                int i11 = this.f28947a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    i70.b0 b0Var = this.f28948b._uiState;
                    do {
                        value = b0Var.getValue();
                    } while (!b0Var.d(value, CartUiState.b((CartUiState) value, false, null, null, false, null, null, false, true, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 4194175, null)));
                    this.f28947a = 1;
                    if (y0.b(3000L, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                i70.b0 b0Var2 = this.f28948b._uiState;
                do {
                    value2 = b0Var2.getValue();
                } while (!b0Var2.d(value2, CartUiState.b((CartUiState) value2, false, null, null, false, null, null, false, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 4194175, null)));
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(KVOfflineOrderEntryUiModel kVOfflineOrderEntryUiModel, Continuation<? super u> continuation) {
            super(2, continuation);
            this.f28946d = kVOfflineOrderEntryUiModel;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            u uVar = C2009e6.this.new u(this.f28946d, continuation);
            uVar.f28944b = obj;
            return uVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((u) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            List<KVOfflineOrderEntryUiModel> listP;
            List<KVOfflineOrderEntryUiModel> listP2;
            o0 o0Var = (o0) this.f28944b;
            q30.b.f();
            if (this.f28943a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            C2009e6.this.offlineRestorableEntries.clear();
            i70.b0 b0Var = C2009e6.this._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, CartUiState.b((CartUiState) value, true, null, null, false, null, null, false, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 4194302, null)));
            C2009e6 c2009e6 = C2009e6.this;
            KVOfflineOrderEntryUiModel kVOfflineOrderEntryUiModel = this.f28946d;
            KVCartUiModel cartState = ((CartUiState) c2009e6._uiState.getValue()).getCartState();
            c2009e6.D0(kVOfflineOrderEntryUiModel, (cartState == null || (listP2 = cartState.p()) == null) ? 0 : listP2.indexOf(this.f28946d));
            if (!kotlin.jvm.internal.s.e(C2009e6.this.connectivityHandler.d().getValue().getConnectionState(), "DISCONNECTED")) {
                na0.f.X(C2009e6.this.cartRepository, false, 1, null);
            }
            KVCartUiModel cartState2 = ((CartUiState) C2009e6.this._uiState.getValue()).getCartState();
            List<KVOfflineOrderEntryUiModel> listM0 = (cartState2 == null || (listP = cartState2.p()) == null) ? null : kotlin.collections.u.M0(listP, this.f28946d);
            if (listM0 == null) {
                listM0 = kotlin.collections.u.n();
            }
            C2009e6.this.cartSharedPreferences.l(listM0);
            f70.k.d(o0Var, C2009e6.this.popupJob, null, new a(C2009e6.this, null), 2, null);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.e6$v */
    /* JADX INFO: compiled from: CartViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$resetSelectedItems$1", f = "CartViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class v extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28949a;

        v(Continuation<? super v> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C2009e6.this.new v(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((v) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            CartUiState cartUiState;
            KVCartUiModel kVCartUiModelF;
            ArrayList arrayList;
            List<KVOnlineOrderEntryUiModel> listQ;
            q30.b.f();
            if (this.f28949a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            i70.b0 b0Var = C2009e6.this._uiState;
            do {
                value = b0Var.getValue();
                cartUiState = (CartUiState) value;
                KVCartUiModel cartState = cartUiState.getCartState();
                kVCartUiModelF = null;
                ArrayList arrayList2 = null;
                if (cartState != null) {
                    KVCartUiModel cartState2 = cartUiState.getCartState();
                    if (cartState2 == null || (listQ = cartState2.q()) == null) {
                        arrayList = null;
                    } else {
                        ArrayList arrayList3 = new ArrayList(kotlin.collections.u.y(listQ, 10));
                        Iterator<T> it = listQ.iterator();
                        while (it.hasNext()) {
                            arrayList3.add(KVOnlineOrderEntryUiModel.d((KVOnlineOrderEntryUiModel) it.next(), null, false, null, false, false, false, 63, null));
                        }
                        arrayList = arrayList3;
                    }
                    List<KVOfflineOrderEntryUiModel> listP = cartUiState.getCartState().p();
                    if (listP != null) {
                        arrayList2 = new ArrayList(kotlin.collections.u.y(listP, 10));
                        Iterator<T> it2 = listP.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(KVOfflineOrderEntryUiModel.b((KVOfflineOrderEntryUiModel) it2.next(), null, null, false, null, 11, null));
                        }
                    }
                    kVCartUiModelF = KVCartUiModel.f(cartState, null, arrayList, arrayList2, 1, null);
                }
            } while (!b0Var.d(value, CartUiState.b(cartUiState, false, null, kVCartUiModelF, false, null, null, false, false, System.currentTimeMillis(), null, null, null, null, null, null, false, null, null, false, false, false, false, 4194043, null)));
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.e6$w */
    /* JADX INFO: compiled from: CartViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$restore$1", f = "CartViewModel.kt", l = {329}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class w extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28951a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f28952b;

        /* JADX INFO: renamed from: fb0.e6$w$a */
        /* JADX INFO: compiled from: CartViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$restore$1$2$1", f = "CartViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f28954a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2009e6 f28955b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ List<KVOfflineOrderEntryUiModel> f28956c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C2009e6 c2009e6, List<KVOfflineOrderEntryUiModel> list, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f28955b = c2009e6;
                this.f28956c = list;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f28955b, this.f28956c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f28954a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                this.f28955b.cartSharedPreferences.l(this.f28956c);
                return j0.f45804a;
            }
        }

        w(Continuation<? super w> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 m(C2009e6 c2009e6) {
            Object value;
            i70.b0 b0Var = c2009e6._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, CartUiState.b((CartUiState) value, true, null, null, false, null, null, false, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 4194174, null)));
            return j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static final l30.j0 n(kotlin.C2009e6 r9, f70.o0 r10) {
            /*
                java.util.List r10 = kotlin.C2009e6.F(r9)
                java.lang.Object r10 = kotlin.collections.u.u0(r10)
                ib0.i r10 = (ib0.KVOfflineOrderEntryUiModel) r10
                if (r10 != 0) goto Lf
                l30.j0 r9 = l30.j0.f45804a
                return r9
            Lf:
                i70.b0 r0 = kotlin.C2009e6.M(r9)
                java.lang.Object r0 = r0.getValue()
                fb0.y5 r0 = (kotlin.CartUiState) r0
                java.lang.Integer r1 = r10.getListPosition()
                r2 = 0
                if (r1 == 0) goto L43
                int r1 = r1.intValue()
                ib0.f r3 = r0.getCartState()
                if (r3 == 0) goto L2f
                java.util.List r3 = r3.p()
                goto L30
            L2f:
                r3 = r2
            L30:
                if (r3 != 0) goto L36
                java.util.List r3 = kotlin.collections.u.n()
            L36:
                java.util.List r3 = kotlin.collections.u.n1(r3)
                r3.add(r1, r10)
                java.util.List r1 = kotlin.collections.u.k1(r3)
                if (r1 != 0) goto L59
            L43:
                ib0.f r0 = r0.getCartState()
                if (r0 == 0) goto L4e
                java.util.List r0 = r0.p()
                goto L4f
            L4e:
                r0 = r2
            L4f:
                if (r0 != 0) goto L55
                java.util.List r0 = kotlin.collections.u.n()
            L55:
                java.util.List r1 = kotlin.collections.u.Q0(r0, r10)
            L59:
                f70.o0 r3 = androidx.view.e1.a(r9)
                fb0.e6$w$a r6 = new fb0.e6$w$a
                r6.<init>(r9, r1, r2)
                r7 = 3
                r8 = 0
                r4 = 0
                r5 = 0
                f70.i.d(r3, r4, r5, r6, r7, r8)
                l30.j0 r9 = l30.j0.f45804a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C2009e6.w.n(fb0.e6, f70.o0):l30.j0");
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            w wVar = C2009e6.this.new w(continuation);
            wVar.f28952b = obj;
            return wVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((w) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            final o0 o0Var = (o0) this.f28952b;
            Object objF = q30.b.f();
            int i11 = this.f28951a;
            if (i11 == 0) {
                l30.v.b(obj);
                C1993c6 c1993c6 = C2009e6.this.cartUseCase;
                final C2009e6 c2009e6 = C2009e6.this;
                z30.a<j0> aVar = new z30.a() { // from class: fb0.k6
                    @Override // z30.a
                    public final Object invoke() {
                        return C2009e6.w.m(c2009e6);
                    }
                };
                final C2009e6 c2009e62 = C2009e6.this;
                z30.a<j0> aVar2 = new z30.a() { // from class: fb0.l6
                    @Override // z30.a
                    public final Object invoke() {
                        return C2009e6.w.n(c2009e62, o0Var);
                    }
                };
                this.f28952b = kotlin.coroutines.jvm.internal.l.a(o0Var);
                this.f28951a = 1;
                if (c1993c6.v(aVar, aVar2, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.e6$x */
    /* JADX INFO: compiled from: CartViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$shareShoppingList$1", f = "CartViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class x extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28957a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List<KVOnlineOrderEntryUiModel> f28959c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        x(List<KVOnlineOrderEntryUiModel> list, Continuation<? super x> continuation) {
            super(2, continuation);
            this.f28959c = list;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C2009e6.this.new x(this.f28959c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((x) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            Product product;
            Product product2;
            Product product3;
            q30.b.f();
            if (this.f28957a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            String str = C2009e6.this.app.getString(nl.kruidvat.voordeelkaart.R.string.share_shopping_list_title) + "\n";
            String str2 = (String) KVApp.INSTANCE.a(C2009e6.this.app, aa0.a.BaseUrl);
            if (str2 == null) {
                str2 = "";
            }
            String str3 = str2 + "/addtocart?";
            List<KVOnlineOrderEntryUiModel> list = this.f28959c;
            C2009e6 c2009e6 = C2009e6.this;
            int i11 = 0;
            for (Object obj2 : list) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    kotlin.collections.u.x();
                }
                KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel = (KVOnlineOrderEntryUiModel) obj2;
                t0 t0Var = t0.f45130a;
                String string = c2009e6.app.getString(nl.kruidvat.voordeelkaart.R.string.share_shopping_list_entry);
                kotlin.jvm.internal.s.h(string, "getString(...)");
                Integer numD = kotlin.coroutines.jvm.internal.b.d(kVOnlineOrderEntryUiModel.getQuantity());
                OrderEntry entry = kVOnlineOrderEntryUiModel.getEntry();
                String shortDescription = null;
                String name = (entry == null || (product3 = entry.getProduct()) == null) ? null : product3.getName();
                if (name == null) {
                    name = "";
                }
                OrderEntry entry2 = kVOnlineOrderEntryUiModel.getEntry();
                if (entry2 != null && (product2 = entry2.getProduct()) != null) {
                    shortDescription = product2.getShortDescription();
                }
                if (shortDescription == null) {
                    shortDescription = "";
                }
                String str4 = String.format(string, Arrays.copyOf(new Object[]{numD, name, shortDescription}, 3));
                kotlin.jvm.internal.s.h(str4, "format(...)");
                str = ((Object) str) + "<br><br>- " + str4;
                OrderEntry entry3 = kVOnlineOrderEntryUiModel.getEntry();
                if ((entry3 == null || (product = entry3.getProduct()) == null) ? false : kotlin.jvm.internal.s.e(product.getMarketplaceProduct(), kotlin.coroutines.jvm.internal.b.a(true))) {
                    str3 = ((Object) str3) + "productId=offer_" + kVOnlineOrderEntryUiModel.getOfferId() + "&quantity=" + kVOnlineOrderEntryUiModel.getQuantity();
                    if (i11 == 0 && list.size() > 1) {
                        str3 = ((Object) str3) + "&";
                    }
                } else {
                    str3 = ((Object) str3) + "productId=" + kVOnlineOrderEntryUiModel.getProductCode() + "&quantity=" + kVOnlineOrderEntryUiModel.getQuantity();
                    if (i11 == 0 && list.size() > 1) {
                        str3 = ((Object) str3) + "&";
                    }
                }
                i11 = i12;
            }
            String str5 = ((Object) str) + "<br><br><a href=\"" + ((Object) str3) + "/\">" + ((Object) str3) + "</a>";
            i70.b0 b0Var = C2009e6.this._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, CartUiState.b((CartUiState) value, false, null, null, false, null, null, false, false, 0L, str5, null, null, null, null, null, false, null, null, false, false, false, false, 4193791, null)));
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.e6$y */
    /* JADX INFO: compiled from: Merge.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$special$$inlined$flatMapLatest$1", f = "CartViewModel.kt", l = {189}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Li70/h;", "it", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    public static final class y extends kotlin.coroutines.jvm.internal.m implements z30.q<i70.h<? super List<? extends ProductUiState>>, List<? extends Product>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f28961b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f28962c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C2009e6 f28963d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(Continuation continuation, C2009e6 c2009e6) {
            super(3, continuation);
            this.f28963d = c2009e6;
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(i70.h<? super List<? extends ProductUiState>> hVar, List<? extends Product> list, Continuation<? super j0> continuation) {
            y yVar = new y(continuation, this.f28963d);
            yVar.f28961b = hVar;
            yVar.f28962c = list;
            return yVar.invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f28960a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.h hVar = (i70.h) this.f28961b;
                Object obj2 = this.f28962c;
                i70.g gVarF = i0.f(this.f28963d.productUseCase, (List) obj2, true, false, 4, null);
                this.f28961b = kotlin.coroutines.jvm.internal.l.a(hVar);
                this.f28962c = kotlin.coroutines.jvm.internal.l.a(obj2);
                this.f28960a = 1;
                if (i70.i.w(hVar, gVarF, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.e6$z */
    /* JADX INFO: compiled from: CartViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$startCollect$1", f = "CartViewModel.kt", l = {906}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class z extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28964a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f28966c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f28967d;

        /* JADX INFO: renamed from: fb0.e6$z$a */
        /* JADX INFO: compiled from: CartViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$startCollect$1$3", f = "CartViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lib0/f;", "cartState", "Lfa0/d;", "error", "Ll30/j0;", "<anonymous>", "(Lib0/f;Lfa0/d;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.q<KVCartUiModel, UIError, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f28968a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f28969b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f28970c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ C2009e6 f28971d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ boolean f28972e;

            /* JADX INFO: renamed from: fb0.e6$z$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CartViewModel.kt */
            @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartViewModel$startCollect$1$3$1", f = "CartViewModel.kt", l = {947}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
            static final class C0410a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f28973a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Object f28974b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f28975c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                Object f28976d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                Object f28977e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                Object f28978f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                Object f28979g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                int f28980h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                int f28981i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                boolean f28982j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                int f28983k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                private /* synthetic */ Object f28984l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                final /* synthetic */ UIError f28985m;

                /* JADX INFO: renamed from: n, reason: collision with root package name */
                final /* synthetic */ boolean f28986n;

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                final /* synthetic */ KVCartUiModel f28987o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ C2009e6 f28988p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0410a(UIError uIError, boolean z11, KVCartUiModel kVCartUiModel, C2009e6 c2009e6, Continuation<? super C0410a> continuation) {
                    super(2, continuation);
                    this.f28985m = uIError;
                    this.f28986n = z11;
                    this.f28987o = kVCartUiModel;
                    this.f28988p = c2009e6;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    C0410a c0410a = new C0410a(this.f28985m, this.f28986n, this.f28987o, this.f28988p, continuation);
                    c0410a.f28984l = obj;
                    return c0410a;
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((C0410a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    List listN;
                    List listN2;
                    List<OrderEntry> entries;
                    List<OrderEntry> entries2;
                    Double value;
                    List<OrderEntry> entries3;
                    o0 o0Var = (o0) this.f28984l;
                    Object objF = q30.b.f();
                    int i11 = this.f28983k;
                    if (i11 == 0) {
                        l30.v.b(obj);
                        if (this.f28985m == null && !this.f28986n) {
                            KVCartUiModel kVCartUiModel = this.f28987o;
                            Integer[] numArr = null;
                            Cart cart = kVCartUiModel != null ? kVCartUiModel.getCart() : null;
                            if (cart != null) {
                                this.f28988p.T(cart);
                            }
                            if (cart == null || (entries3 = cart.getEntries()) == null) {
                                listN = null;
                            } else {
                                listN = new ArrayList(kotlin.collections.u.y(entries3, 10));
                                Iterator<T> it = entries3.iterator();
                                while (it.hasNext()) {
                                    listN.add(ib0.k.h((OrderEntry) it.next(), null, 1, null));
                                }
                            }
                            if (listN == null) {
                                listN = kotlin.collections.u.n();
                            }
                            this.f28988p.m0(listN);
                            ArrayList arrayList = new ArrayList();
                            Iterator it2 = listN.iterator();
                            while (it2.hasNext()) {
                                OrderEntry entry = ((KVOnlineOrderEntryUiModel) it2.next()).getEntry();
                                Product product = entry != null ? entry.getProduct() : null;
                                if (product != null) {
                                    arrayList.add(product);
                                }
                            }
                            if (cart == null || (entries2 = cart.getEntries()) == null) {
                                listN2 = null;
                            } else {
                                listN2 = new ArrayList();
                                for (OrderEntry orderEntry : entries2) {
                                    Price basePriceWithFullDiscount = orderEntry.getBasePriceWithFullDiscount();
                                    if (basePriceWithFullDiscount == null || (value = basePriceWithFullDiscount.getValue()) == null) {
                                        Price displayPrice = orderEntry.getDisplayPrice();
                                        value = displayPrice != null ? displayPrice.getValue() : null;
                                    }
                                    if (value != null) {
                                        listN2.add(value);
                                    }
                                }
                            }
                            if (listN2 == null) {
                                listN2 = kotlin.collections.u.n();
                            }
                            Double[] dArr = (Double[]) listN2.toArray(new Double[0]);
                            if (cart != null && (entries = cart.getEntries()) != null) {
                                ArrayList arrayList2 = new ArrayList();
                                Iterator<T> it3 = entries.iterator();
                                while (it3.hasNext()) {
                                    Integer quantity = ((OrderEntry) it3.next()).getQuantity();
                                    if (quantity != null) {
                                        arrayList2.add(quantity);
                                    }
                                }
                                numArr = (Integer[]) arrayList2.toArray(new Integer[0]);
                            }
                            C2009e6 c2009e6 = this.f28988p;
                            if (!arrayList.isEmpty() && numArr != null) {
                                ArrayList arrayList3 = new ArrayList();
                                Iterator it4 = arrayList.iterator();
                                while (it4.hasNext()) {
                                    String code = ((Product) it4.next()).getCode();
                                    if (code != null) {
                                        arrayList3.add(code);
                                    }
                                }
                                String[] strArr = (String[]) arrayList3.toArray(new String[0]);
                                boolean zIsInitialized = c2009e6.aswCriteo.isInitialized();
                                if (zIsInitialized) {
                                    ASWCriteo aSWCriteo = c2009e6.aswCriteo;
                                    this.f28984l = kotlin.coroutines.jvm.internal.l.a(o0Var);
                                    this.f28973a = kotlin.coroutines.jvm.internal.l.a(cart);
                                    this.f28974b = kotlin.coroutines.jvm.internal.l.a(listN);
                                    this.f28975c = kotlin.coroutines.jvm.internal.l.a(arrayList);
                                    this.f28976d = kotlin.coroutines.jvm.internal.l.a(dArr);
                                    this.f28977e = kotlin.coroutines.jvm.internal.l.a(numArr);
                                    this.f28978f = kotlin.coroutines.jvm.internal.l.a(o0Var);
                                    this.f28979g = kotlin.coroutines.jvm.internal.l.a(strArr);
                                    this.f28980h = 0;
                                    this.f28982j = zIsInitialized;
                                    this.f28981i = 0;
                                    this.f28983k = 1;
                                    if (ASWCriteo.fetchBasketPlacements$default(aSWCriteo, strArr, null, null, dArr, numArr, this, 6, null) == objF) {
                                        return objF;
                                    }
                                }
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        l30.v.b(obj);
                    }
                    return j0.f45804a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C2009e6 c2009e6, boolean z11, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f28971d = c2009e6;
                this.f28972e = z11;
            }

            @Override // z30.q
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(KVCartUiModel kVCartUiModel, UIError uIError, Continuation<? super j0> continuation) {
                a aVar = new a(this.f28971d, this.f28972e, continuation);
                aVar.f28969b = kVCartUiModel;
                aVar.f28970c = uIError;
                return aVar.invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                KVCartUiModel kVCartUiModel = (KVCartUiModel) this.f28969b;
                UIError uIError = (UIError) this.f28970c;
                q30.b.f();
                if (this.f28968a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                boolean zE = kotlin.jvm.internal.s.e(this.f28971d.connectivityHandler.d().getValue().getConnectionState(), "DISCONNECTED");
                f70.k.d(e1.a(this.f28971d), null, null, new C0410a(uIError, zE, kVCartUiModel, this.f28971d, null), 3, null);
                i70.b0 b0Var = this.f28971d._uiState;
                boolean z11 = this.f28972e;
                while (true) {
                    Object value = b0Var.getValue();
                    boolean z12 = z11;
                    if (b0Var.d(value, CartUiState.b((CartUiState) value, false, !zE ? uIError : null, kVCartUiModel, false, null, null, false, false, System.currentTimeMillis(), null, null, null, null, null, null, false, null, null, false, false, z12, false, 1048312, null))) {
                        return j0.f45804a;
                    }
                    z11 = z12;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        z(boolean z11, boolean z12, Continuation<? super z> continuation) {
            super(2, continuation);
            this.f28966c = z11;
            this.f28967d = z12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 m(C2009e6 c2009e6, boolean z11, boolean z12) {
            Object value;
            i70.b0 b0Var = c2009e6._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, CartUiState.b((CartUiState) value, z12, null, null, false, null, null, false, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, z11, 2097150, null)));
            return j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 n(C2009e6 c2009e6) {
            c2009e6.k0();
            C2009e6.j0(c2009e6, null, 1, null);
            c2009e6.e0();
            return j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C2009e6.this.new z(this.f28966c, this.f28967d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((z) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            z zVar = this;
            Object objF = q30.b.f();
            int i11 = zVar.f28964a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.b0 b0Var = C2009e6.this._uiState;
                while (true) {
                    Object value = b0Var.getValue();
                    if (b0Var.d(value, CartUiState.b((CartUiState) value, true, null, null, false, null, null, false, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 4194302, null))) {
                        break;
                    }
                    zVar = this;
                }
                C1993c6 c1993c6 = C2009e6.this.cartUseCase;
                boolean zE = kotlin.jvm.internal.s.e(C2009e6.this.connectivityHandler.d().getValue().getConnectionState(), "DISCONNECTED");
                boolean z11 = zVar.f28966c;
                final C2009e6 c2009e6 = C2009e6.this;
                final boolean z12 = zVar.f28967d;
                z30.l lVar = new z30.l() { // from class: fb0.m6
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return C2009e6.z.m(c2009e6, z12, ((Boolean) obj2).booleanValue());
                    }
                };
                a aVar = new a(C2009e6.this, zVar.f28966c, null);
                final C2009e6 c2009e62 = C2009e6.this;
                z30.a aVar2 = new z30.a() { // from class: fb0.n6
                    @Override // z30.a
                    public final Object invoke() {
                        return C2009e6.z.n(c2009e62);
                    }
                };
                zVar.f28964a = 1;
                if (C1993c6.x(c1993c6, false, zE, false, z11, lVar, aVar, aVar2, null, null, zVar, 388, null) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    public C2009e6(Application app2, na0.f cartRepository, qb0.b cartSharedPreferences, na0.j componentsRepository, C1993c6 cartUseCase, ASWCriteo aswCriteo, nl.kruidvat.customer.utils.n connectivityHandler, na0.y previousPurchaseRepository, i0 productUseCase, ie0.z loyaltyUseCase) {
        kotlin.jvm.internal.s.i(app2, "app");
        kotlin.jvm.internal.s.i(cartRepository, "cartRepository");
        kotlin.jvm.internal.s.i(cartSharedPreferences, "cartSharedPreferences");
        kotlin.jvm.internal.s.i(componentsRepository, "componentsRepository");
        kotlin.jvm.internal.s.i(cartUseCase, "cartUseCase");
        kotlin.jvm.internal.s.i(aswCriteo, "aswCriteo");
        kotlin.jvm.internal.s.i(connectivityHandler, "connectivityHandler");
        kotlin.jvm.internal.s.i(previousPurchaseRepository, "previousPurchaseRepository");
        kotlin.jvm.internal.s.i(productUseCase, "productUseCase");
        kotlin.jvm.internal.s.i(loyaltyUseCase, "loyaltyUseCase");
        this.app = app2;
        this.cartRepository = cartRepository;
        this.cartSharedPreferences = cartSharedPreferences;
        this.componentsRepository = componentsRepository;
        this.cartUseCase = cartUseCase;
        this.aswCriteo = aswCriteo;
        this.connectivityHandler = connectivityHandler;
        this.previousPurchaseRepository = previousPurchaseRepository;
        this.productUseCase = productUseCase;
        this.loyaltyUseCase = loyaltyUseCase;
        i70.b0<CartUiState> b0VarA = r0.a(new CartUiState(false, null, null, false, null, null, false, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 4194303, null));
        this._uiState = b0VarA;
        this.uiState = i70.i.b(b0VarA);
        this.offlineRestorableEntries = new ArrayList();
        this.popupJob = e2.b(null, 1, null);
        this.cartJob = e2.b(null, 1, null);
        i70.b0<List<Product>> b0VarA2 = r0.a(null);
        this._purchasedProductsCarousel = b0VarA2;
        this.purchasedProductsUiState = i70.i.Y(i70.i.A(b0VarA2), new y(null, this));
        this.upsellFreeProducts = new ArrayList();
        f70.k.d(e1.a(this), null, null, new a(null), 3, null);
        f70.k.d(e1.a(this), null, null, new b(null), 3, null);
        f70.k.d(e1.a(this), null, null, new c(null), 3, null);
    }

    public static /* synthetic */ void B0(C2009e6 c2009e6, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        if ((i11 & 2) != 0) {
            z12 = false;
        }
        c2009e6.A0(z11, z12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D0(KVOfflineOrderEntryUiModel entry, int currentIndex) {
        f70.k.d(e1.a(this), f70.e1.a(), null, new a0(entry, currentIndex, null), 2, null);
    }

    private final void R(int remainingValueToTrigger, Product selectedProduct) {
        f70.k.d(e1.a(this), f70.e1.b(), null, new f(selectedProduct, this, remainingValueToTrigger, null), 2, null);
    }

    static /* synthetic */ void S(C2009e6 c2009e6, int i11, Product product, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 1;
        }
        if ((i12 & 2) != 0) {
            product = null;
        }
        c2009e6.R(i11, product);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T(Cart cart) {
        f70.k.d(e1.a(this), f70.e1.b(), null, new g(cart, this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 W(C2009e6 c2009e6) {
        CartUiState value;
        i70.b0<CartUiState> b0Var = c2009e6._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, CartUiState.b(value, false, null, null, false, null, null, false, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 4194297, null)));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e0() {
        f70.k.d(e1.a(this), f70.e1.a(), null, new n(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g0(kotlin.coroutines.Continuation<? super l30.j0> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof kotlin.C2009e6.p
            if (r0 == 0) goto L14
            r0 = r10
            fb0.e6$p r0 = (kotlin.C2009e6.p) r0
            int r1 = r0.f28923c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f28923c = r1
        L12:
            r7 = r0
            goto L1a
        L14:
            fb0.e6$p r0 = new fb0.e6$p
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r10 = r7.f28921a
            java.lang.Object r0 = q30.b.f()
            int r1 = r7.f28923c
            r8 = 1
            if (r1 == 0) goto L33
            if (r1 != r8) goto L2b
            l30.v.b(r10)
            goto L69
        L2b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L33:
            l30.v.b(r10)
            na0.y r1 = r9.previousPurchaseRepository
            com.ovolab.asw.consumer2.network.services.FieldsRequested r2 = com.ovolab.asw.consumer2.network.services.FieldsRequested.FULL
            r10 = 0
            java.lang.Integer r5 = kotlin.coroutines.jvm.internal.b.d(r10)
            nl.kruidvat.customer.app.core.KVApp$a r10 = nl.kruidvat.customer.app.core.KVApp.INSTANCE
            com.ovolab.asw.consumer2.app.ConsumerApp r10 = r10.get()
            nl.kruidvat.customer.app.core.KVApp r10 = (nl.kruidvat.customer.app.core.KVApp) r10
            aa0.a r3 = aa0.a.MaxPurchasedProductsCarousel
            java.lang.Object r10 = r10.E(r3)
            java.lang.Double r10 = (java.lang.Double) r10
            if (r10 == 0) goto L57
            double r3 = r10.doubleValue()
            int r10 = (int) r3
            goto L59
        L57:
            r10 = 20
        L59:
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.b.d(r10)
            r7.f28923c = r8
            java.lang.String r3 = "::isPromoItem:true"
            r4 = 0
            java.lang.Object r10 = r1.b(r2, r3, r4, r5, r6, r7)
            if (r10 != r0) goto L69
            return r0
        L69:
            com.ovolab.asw.consumer2.network.network.ResponseApi r10 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r10
            i70.b0<java.util.List<com.ovolab.asw.consumer2.network.model.product.Product>> r0 = r9._purchasedProductsCarousel
            r1 = 0
            if (r10 == 0) goto L7d
            java.lang.Object r2 = r10.getBody()
            com.ovolab.asw.consumer2.network.model.product.ProductSearch r2 = (com.ovolab.asw.consumer2.network.model.product.ProductSearch) r2
            if (r2 == 0) goto L7d
            java.util.List r2 = r2.getProducts()
            goto L7e
        L7d:
            r2 = r1
        L7e:
            if (r10 == 0) goto L87
            boolean r10 = r10.isSuccessful()
            if (r10 != r8) goto L87
            r1 = r2
        L87:
            if (r1 != 0) goto L8d
            java.util.List r1 = kotlin.collections.u.n()
        L8d:
            r0.setValue(r1)
            l30.j0 r10 = l30.j0.f45804a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2009e6.g0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void i0(String componentId) {
        f70.k.d(e1.a(this), f70.e1.a(), null, new q(componentId, null), 2, null);
    }

    static /* synthetic */ void j0(C2009e6 c2009e6, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "superdealComponentContainer";
        }
        c2009e6.i0(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k0() {
        f70.k.d(e1.a(this), f70.e1.a(), null, new r(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m0(List<KVOnlineOrderEntryUiModel> entries) {
        CartUiState value;
        CartUiState value2;
        CartUiState cartUiState;
        List listC;
        i70.b0<CartUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, CartUiState.b(value, false, null, null, false, null, null, false, false, 0L, null, null, null, null, null, null, false, kotlin.collections.u.n(), null, false, false, false, false, 3997695, null)));
        Iterator<T> it = entries.iterator();
        while (it.hasNext()) {
            List<MissedPromotion> listG = ((KVOnlineOrderEntryUiModel) it.next()).G();
            i70.b0<CartUiState> b0Var2 = this._uiState;
            do {
                value2 = b0Var2.getValue();
                cartUiState = value2;
                listC = kotlin.collections.u.c();
                List<MissedPromotion> listQ = cartUiState.q();
                if (listQ == null) {
                    listQ = kotlin.collections.u.n();
                }
                listC.addAll(listQ);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listG) {
                    if (!listQ.contains((MissedPromotion) obj)) {
                        arrayList.add(obj);
                    }
                }
                listC.addAll(arrayList);
            } while (!b0Var2.d(value2, CartUiState.b(cartUiState, false, null, null, false, null, null, false, false, System.currentTimeMillis(), null, null, null, null, null, null, false, kotlin.collections.u.a(listC), null, false, false, false, false, 4128511, null)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean n0(com.ovolab.asw.consumer2.network.model.product.Product r6, java.lang.String r7, ib0.KVCartUiModel r8) {
        /*
            r5 = this;
            java.lang.Boolean r0 = r6.getPurchasable()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.s.e(r0, r1)
            r1 = 0
            if (r0 == 0) goto L9f
            com.ovolab.asw.consumer2.network.model.product.Stock r0 = r6.getStock()
            r2 = 0
            if (r0 == 0) goto L19
            com.ovolab.asw.consumer2.network.model.product.StockLevelStatus r0 = r0.getStockLevelStatus()
            goto L1a
        L19:
            r0 = r2
        L1a:
            com.ovolab.asw.consumer2.network.model.product.StockLevelStatus r3 = com.ovolab.asw.consumer2.network.model.product.StockLevelStatus.IN_STOCK
            if (r0 != r3) goto L9f
            com.ovolab.asw.consumer2.network.model.cart.Cart r8 = r8.getCart()
            if (r8 == 0) goto L61
            java.util.List r8 = r8.getEntries()
            if (r8 == 0) goto L61
            java.util.Iterator r8 = r8.iterator()
        L2e:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L52
            java.lang.Object r0 = r8.next()
            r3 = r0
            com.ovolab.asw.consumer2.network.model.order.OrderEntry r3 = (com.ovolab.asw.consumer2.network.model.order.OrderEntry) r3
            com.ovolab.asw.consumer2.network.model.product.Product r3 = r3.getProduct()
            if (r3 == 0) goto L46
            java.lang.String r3 = r3.getCode()
            goto L47
        L46:
            r3 = r2
        L47:
            java.lang.String r4 = r6.getCode()
            boolean r3 = kotlin.jvm.internal.s.e(r3, r4)
            if (r3 == 0) goto L2e
            r2 = r0
        L52:
            com.ovolab.asw.consumer2.network.model.order.OrderEntry r2 = (com.ovolab.asw.consumer2.network.model.order.OrderEntry) r2
            if (r2 == 0) goto L61
            java.lang.Integer r8 = r2.getQuantity()
            if (r8 == 0) goto L61
            int r8 = r8.intValue()
            goto L62
        L61:
            r8 = r1
        L62:
            if (r7 == 0) goto L69
            int r7 = java.lang.Integer.parseInt(r7)
            goto L6a
        L69:
            r7 = r1
        L6a:
            int r8 = r8 + r7
            java.lang.Integer r7 = r6.getMinOrderQuantity()
            r0 = 1
            if (r7 == 0) goto L77
            int r7 = r7.intValue()
            goto L78
        L77:
            r7 = r0
        L78:
            if (r8 < r7) goto L9f
            java.lang.Integer r7 = r6.getMaxOrderQuantity()
            if (r7 == 0) goto L85
            int r7 = r7.intValue()
            goto L87
        L85:
            r7 = 15
        L87:
            if (r8 > r7) goto L9f
            com.ovolab.asw.consumer2.network.model.product.Stock r6 = r6.getStock()
            if (r6 == 0) goto L9b
            java.lang.Long r6 = r6.getStockLevel()
            if (r6 == 0) goto L9b
            long r6 = r6.longValue()
            int r6 = (int) r6
            goto L9c
        L9b:
            r6 = r1
        L9c:
            if (r8 > r6) goto L9f
            return r0
        L9f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2009e6.n0(com.ovolab.asw.consumer2.network.model.product.Product, java.lang.String, ib0.f):boolean");
    }

    private final void p0() {
        b2.a.a(this.popupJob, null, 1, null);
        this.popupJob = e2.b(null, 1, null);
    }

    public final void A0(boolean isMergingCart, boolean isRefresh) {
        b2.a.a(this.cartJob, null, 1, null);
        this.cartJob = e2.b(null, 1, null);
        f70.k.d(e1.a(this), this.cartJob, null, new z(isMergingCart, isRefresh, null), 2, null);
    }

    public final void C0() {
        CartUiState value;
        b2.a.a(this.cartJob, null, 1, null);
        i70.b0<CartUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, CartUiState.b(value, false, null, null, false, null, null, false, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 4194291, null)));
    }

    public final void E0(EnumC2024g5 type) {
        kotlin.jvm.internal.s.i(type, "type");
        f70.k.d(e1.a(this), f70.e1.a(), null, new b0(type, null), 2, null);
    }

    public final void F0(int newQuantity, KVOnlineOrderEntryUiModel entryUiModel, int index) {
        kotlin.jvm.internal.s.i(entryUiModel, "entryUiModel");
        f70.k.d(e1.a(this), f70.e1.a(), null, new c0(newQuantity, entryUiModel, index, null), 2, null);
    }

    public final void G0(int currentPromoIndex, Product selectedProduct) {
        CartUiState value;
        Double value2;
        List<MissedPromotion> listQ = this._uiState.getValue().q();
        if (listQ == null) {
            listQ = kotlin.collections.u.n();
        }
        MissedPromotion missedPromotion = listQ.get(currentPromoIndex);
        List<Product> rewardProducts = missedPromotion.getRewardProducts();
        if (rewardProducts == null) {
            rewardProducts = kotlin.collections.u.n();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : rewardProducts) {
            if (ProductExtKt.isInStock((Product) obj)) {
                arrayList.add(obj);
            }
        }
        int iDoubleValue = 1;
        if (arrayList.size() == 1) {
            if (!listQ.isEmpty()) {
                Iterator<T> it = listQ.iterator();
                while (it.hasNext()) {
                    if (!kotlin.jvm.internal.s.e(((MissedPromotion) it.next()).getPromoUrl(), missedPromotion.getPromoUrl())) {
                    }
                }
            }
            z0(false);
            Price remainingValueToTrigger = missedPromotion.getRemainingValueToTrigger();
            if (remainingValueToTrigger != null && (value2 = remainingValueToTrigger.getValue()) != null) {
                iDoubleValue = (int) value2.doubleValue();
            }
            R(iDoubleValue, (Product) kotlin.collections.u.u0(arrayList));
            return;
        }
        if (currentPromoIndex >= listQ.size() - 1) {
            if (selectedProduct != null) {
                this.upsellFreeProducts.add(new l30.s<>(missedPromotion, selectedProduct));
            }
            z0(false);
            S(this, 0, null, 3, null);
            return;
        }
        if (selectedProduct != null) {
            this.upsellFreeProducts.add(new l30.s<>(missedPromotion, selectedProduct));
        }
        int i11 = currentPromoIndex + 1;
        MissedPromotion missedPromotion2 = listQ.get(i11);
        i70.b0<CartUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, CartUiState.b(value, false, null, null, false, null, null, false, false, 0L, null, null, null, null, null, null, false, null, pb0.a.INSTANCE.a(i11, missedPromotion2), false, false, false, false, 4063231, null)));
    }

    public final void P(String productCode, String quantity) {
        kotlin.jvm.internal.s.i(productCode, "productCode");
        kotlin.jvm.internal.s.i(quantity, "quantity");
        f70.k.d(e1.a(this), f70.e1.a(), null, new d(productCode, quantity, null), 2, null);
    }

    public final void Q(String url) {
        kotlin.jvm.internal.s.i(url, "url");
        f70.k.d(e1.a(this), f70.e1.a(), null, new e(url, this, null), 2, null);
    }

    public final void U() {
        f70.k.d(e1.a(this), f70.e1.b(), null, new h(null), 2, null);
    }

    public final void V() {
        this.cartUseCase.o(new z30.a() { // from class: fb0.d6
            @Override // z30.a
            public final Object invoke() {
                return C2009e6.W(this.f28802a);
            }
        });
    }

    public final void X() {
        CartUiState value;
        i70.b0<CartUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, CartUiState.b(value, false, null, null, false, null, null, false, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 4193279, null)));
    }

    public final void Y() {
        f70.k.d(e1.a(this), f70.e1.b(), null, new i(null), 2, null);
    }

    public final void Z() {
        f70.k.d(e1.a(this), f70.e1.a(), null, new j(null), 2, null);
    }

    public final void a0(KVOnlineOrderEntryUiModel entry, int index, boolean isTalkbackEnabled) {
        kotlin.jvm.internal.s.i(entry, "entry");
        f70.k.d(e1.a(this), f70.e1.a(), null, new k(entry, isTalkbackEnabled, index, null), 2, null);
    }

    public final void b0() {
        f70.k.d(e1.a(this), f70.e1.a(), null, new l(null), 2, null);
    }

    public final void c0() {
        f70.k.d(e1.a(this), f70.e1.a(), null, new m(null), 2, null);
    }

    public final void d0() {
        CartUiState value;
        i70.b0<CartUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, CartUiState.b(value, false, null, null, false, null, null, false, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 4193791, null)));
    }

    public final void f0(KVOnlineOrderEntryUiModel entry) {
        kotlin.jvm.internal.s.i(entry, "entry");
        f70.k.d(e1.a(this), f70.e1.a(), null, new o(entry, this, null), 2, null);
    }

    public final i70.g<List<ProductUiState>> h0() {
        return this.purchasedProductsUiState;
    }

    public final p0<CartUiState> l0() {
        return this.uiState;
    }

    public final void o0(boolean isChecked, ib0.h entry) {
        kotlin.jvm.internal.s.i(entry, "entry");
        f70.k.d(e1.a(this), f70.e1.a(), null, new s(entry, this, isChecked, null), 2, null);
    }

    public final void q0() {
        CartUiState value;
        i70.b0<CartUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, CartUiState.b(value, false, null, null, false, null, null, false, false, 0L, null, null, null, null, null, null, false, null, null, false, true, false, false, 3276798, null)));
    }

    public final void r0() {
        f70.k.d(e1.a(this), f70.e1.a(), null, new t(null), 2, null);
    }

    public final void s0(KVOfflineOrderEntryUiModel offlineEntry) {
        kotlin.jvm.internal.s.i(offlineEntry, "offlineEntry");
        p0();
        f70.k.d(e1.a(this), f70.e1.a(), null, new u(offlineEntry, null), 2, null);
    }

    public final void t0() {
        f70.k.d(e1.a(this), f70.e1.a(), null, new v(null), 2, null);
    }

    public final void u0() {
        CartUiState value;
        this.upsellFreeProducts.clear();
        i70.b0<CartUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, CartUiState.b(value, false, null, null, false, null, null, false, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 3276799, null)));
    }

    public final void v0() {
        f70.k.d(e1.a(this), f70.e1.a(), null, new w(null), 2, null);
    }

    public final void w0() {
        CartUiState value;
        i70.b0<CartUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, CartUiState.b(value, false, null, null, false, null, null, false, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 3145727, null)));
    }

    public final void x0(boolean isSigningIn) {
        CartUiState value;
        i70.b0<CartUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, CartUiState.b(value, false, null, null, false, null, null, isSigningIn, false, 0L, null, null, null, null, null, null, false, null, null, false, false, false, false, 4194239, null)));
    }

    public final void y0() {
        List<KVOnlineOrderEntryUiModel> listQ;
        KVCartUiModel cartState = this._uiState.getValue().getCartState();
        if (cartState == null || (listQ = cartState.q()) == null) {
            return;
        }
        f70.k.d(e1.a(this), f70.e1.a(), null, new x(listQ, null), 2, null);
    }

    public final void z0(boolean show) {
        CartUiState value;
        i70.b0<CartUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, CartUiState.b(value, false, null, null, false, null, null, false, false, 0L, null, null, null, null, null, null, false, null, null, show, false, false, false, 3932159, null)));
    }
}
