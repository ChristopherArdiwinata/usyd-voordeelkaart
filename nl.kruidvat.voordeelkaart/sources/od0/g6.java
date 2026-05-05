package od0;

import android.app.Application;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.extension.product.ProductExtKt;
import com.ovolab.asw.consumer2.network.model.product.OffersSummary;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.product.TopPromotion;
import com.ovolab.asw.consumer2.network.model.store.MarketShopDetail;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.controller.ConfigurationsController;
import com.ovolab.asw.consumer2.network.network.controller.MarketplaceController;
import com.ovolab.criteo.ASWCriteo;
import da0.CartUpdate;
import da0.OrderWarning;
import id0.PlpProductUiModel;
import ie0.ProductUiState;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.C3837g5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import nl.kruidvat.customer.app.core.KVApp;
import pa0.c;

/* JADX INFO: compiled from: ProductDetailViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\"2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b$\u0010%J)\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0&0\"2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020 0&H\u0002¢\u0006\u0004\b(\u0010)J)\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0&0\"2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0&H\u0002¢\u0006\u0004\b,\u0010)J,\u00100\u001a\b\u0012\u0004\u0012\u00020*0&2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020 0&2\u0006\u0010/\u001a\u00020.H\u0082@¢\u0006\u0004\b0\u00101J\u001f\u00103\u001a\b\u0012\u0004\u0012\u00020*0&2\b\u00102\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u0002062\u0006\u00105\u001a\u00020 H\u0002¢\u0006\u0004\b7\u00108J\u0019\u00109\u001a\u0002062\b\u00102\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b9\u0010:J\u0015\u0010;\u001a\u0002062\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b;\u00108J+\u0010@\u001a\u0002062\b\u00102\u001a\u0004\u0018\u00010*2\b\u0010=\u001a\u0004\u0018\u00010<2\b\u0010?\u001a\u0004\u0018\u00010>¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u0002062\b\u00105\u001a\u0004\u0018\u00010 ¢\u0006\u0004\bB\u00108J\u0015\u0010E\u001a\u0002062\u0006\u0010D\u001a\u00020C¢\u0006\u0004\bE\u0010FJ9\u0010I\u001a\u0002062\u0006\u00102\u001a\u00020*2\u0006\u0010G\u001a\u00020<2\u0006\u0010H\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010<2\b\u0010?\u001a\u0004\u0018\u00010>¢\u0006\u0004\bI\u0010JJ\u0015\u0010K\u001a\u0002062\u0006\u00102\u001a\u00020*¢\u0006\u0004\bK\u0010:J\u0017\u0010L\u001a\u0002062\b\u00102\u001a\u0004\u0018\u00010*¢\u0006\u0004\bL\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR \u0010j\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020*0g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010n\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u001a\u0010s\u001a\b\u0012\u0004\u0012\u00020p0o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u001d\u0010y\u001a\b\u0012\u0004\u0012\u00020p0t8\u0006¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010xR\u001c\u0010{\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010rR\u001e\u0010~\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R&\u0010\u0082\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0&0\"8\u0006¢\u0006\u000e\n\u0004\b\u007f\u0010}\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001f\u0010\u0085\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0083\u00010o8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010rR#\u0010\u0088\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0083\u00010t8\u0006¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010v\u001a\u0005\b\u0087\u0001\u0010xR\u001d\u0010\u008b\u0001\u001a\t\u0012\u0005\u0012\u00030\u0089\u00010o8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008a\u0001\u0010rR!\u0010\u008e\u0001\u001a\t\u0012\u0005\u0012\u00030\u0089\u00010t8\u0006¢\u0006\u000e\n\u0005\b\u008c\u0001\u0010v\u001a\u0005\b\u008d\u0001\u0010xR'\u0010\u0091\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0&0\"8\u0006¢\u0006\u000f\n\u0005\b\u008f\u0001\u0010}\u001a\u0006\b\u0090\u0001\u0010\u0081\u0001R!\u0010\u0097\u0001\u001a\u00030\u0092\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R!\u0010\u009c\u0001\u001a\u00030\u0098\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0099\u0001\u0010\u0094\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001b\u0010\u009f\u0001\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R#\u0010¢\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030 \u00010&0o8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¡\u0001\u0010rR'\u0010¥\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0&0\"8\u0006¢\u0006\u000f\n\u0005\b£\u0001\u0010}\u001a\u0006\b¤\u0001\u0010\u0081\u0001¨\u0006¦\u0001"}, d2 = {"Lod0/g6;", "Lpa0/c;", "Landroid/app/Application;", "application", "Lna0/f;", "cartRepository", "Lna0/c0;", "productsRepository", "Lna0/l0;", "wishlistRepository", "Lna0/u;", "notifyProductsRepository", "Lna0/r;", "marketplaceRepository", "Lqb0/c;", "lastViewedProductsPreferences", "Lqb0/b;", "cartPrefs", "Ltc0/c;", "modifaceUseCase", "Lle0/e;", "criteoUseCase", "Lcom/ovolab/criteo/ASWCriteo;", "aswCriteo", "Lle0/b;", "criteoProductsUseCase", "Lna0/k;", "configurationsRepository", "Lnl/kruidvat/customer/app/core/c;", "urlManager", "<init>", "(Landroid/app/Application;Lna0/f;Lna0/c0;Lna0/l0;Lna0/u;Lna0/r;Lqb0/c;Lqb0/b;Ltc0/c;Lle0/e;Lcom/ovolab/criteo/ASWCriteo;Lle0/b;Lna0/k;Lnl/kruidvat/customer/app/core/c;)V", "", "code", "Li70/g;", "Lie0/e0;", "i0", "(Ljava/lang/String;)Li70/g;", "", "codes", "h0", "(Ljava/util/List;)Li70/g;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "promotedProducts", "j0", "listProductsCodes", "Lca0/s;", "variantType", "m0", "(Ljava/util/List;Lca0/s;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "product", "n0", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;)Ljava/util/List;", "productCode", "Ll30/j0;", "k0", "(Ljava/lang/String;)V", "l0", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;)V", "z0", "", "index", "Lg80/c;", "listId", "C0", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/lang/Integer;Lg80/c;)V", "A0", "Lda0/f;", "cartUpdate", "E0", "(Lda0/f;)V", "quantity", "oldQuantity", "D0", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;IILjava/lang/Integer;Lg80/c;)V", "r0", "f0", "g", "Lna0/f;", "h", "Lna0/c0;", "i", "Lna0/r;", "j", "Lqb0/c;", "k", "Lqb0/b;", "l", "Ltc0/c;", "s0", "()Ltc0/c;", "m", "Lle0/e;", "n", "Lcom/ovolab/criteo/ASWCriteo;", "o", "Lle0/b;", "p0", "()Lle0/b;", "p", "Lna0/k;", "q", "Lnl/kruidvat/customer/app/core/c;", "", "r", "Ljava/util/Map;", "productVariantCache", "Lie0/i0;", "x", "Lie0/i0;", "productUseCase", "Li70/b0;", "Lod0/b6;", "y", "Li70/b0;", "_uiState", "Li70/p0;", "A", "Li70/p0;", "y0", "()Li70/p0;", "uiState", "B", "_productCode", "C", "Li70/g;", "productUiStateFlow", m20.a.f49006c, "v0", "()Li70/g;", "promotedProductsUiState", "Lod0/i6;", "E", "_reviewsUiState", "F", "w0", "reviewsUiState", "Lod0/h6;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "_productVariantsUiState", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "u0", "productVariantsUiState", "M", "q0", "lastViewedProductsUiState", "Lcom/ovolab/asw/consumer2/network/network/controller/ConfigurationsController;", "N", "Ll30/m;", "o0", "()Lcom/ovolab/asw/consumer2/network/network/controller/ConfigurationsController;", "configurationsController", "Lnl/kruidvat/customer/app/network/powerreviews/b;", "Q", "t0", "()Lnl/kruidvat/customer/app/network/powerreviews/b;", "powerReviewsDisplayController", "X", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "baseProduct", "Lid0/p;", "Y", "_sponsoredProducts", "Z", "x0", "sponsoredProductsUiState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g6 extends pa0.c {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final i70.p0<ProductDetailUIState> uiState;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final i70.b0<String> _productCode;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private i70.g<ProductUiState> productUiStateFlow;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final i70.g<List<ProductUiState>> promotedProductsUiState;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final i70.b0<ReviewsUIState> _reviewsUiState;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final i70.p0<ReviewsUIState> reviewsUiState;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final i70.b0<ProductVariantsUIState> _productVariantsUiState;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final i70.p0<ProductVariantsUIState> productVariantsUiState;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final i70.g<List<ProductUiState>> lastViewedProductsUiState;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final l30.m configurationsController;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final l30.m powerReviewsDisplayController;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private Product baseProduct;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final i70.b0<List<PlpProductUiModel>> _sponsoredProducts;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final i70.g<List<ProductUiState>> sponsoredProductsUiState;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final na0.f cartRepository;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final na0.c0 productsRepository;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final na0.r marketplaceRepository;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final qb0.c lastViewedProductsPreferences;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final qb0.b cartPrefs;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final tc0.c modifaceUseCase;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final le0.e criteoUseCase;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final ASWCriteo aswCriteo;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final le0.b criteoProductsUseCase;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final na0.k configurationsRepository;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final nl.kruidvat.customer.app.core.c urlManager;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final Map<String, Product> productVariantCache;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final ie0.i0 productUseCase;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<ProductDetailUIState> _uiState;

    /* JADX INFO: compiled from: ProductDetailViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ProductDetailViewModel$1", f = "ProductDetailViewModel.kt", l = {157}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f57326a;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return g6.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objA;
            Object value;
            Object objF = q30.b.f();
            int i11 = this.f57326a;
            if (i11 == 0) {
                l30.v.b(obj);
                ConfigurationsController configurationsControllerO0 = g6.this.o0();
                this.f57326a = 1;
                objA = la0.a.a(configurationsControllerO0, this);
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
            Boolean bool = (Boolean) objA;
            i70.b0 b0Var = g6.this._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, ProductDetailUIState.b((ProductDetailUIState) value, null, false, false, bool != null ? bool.booleanValue() : false, null, null, null, null, false, null, false, 2039, null)));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductDetailViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ProductDetailViewModel$2", f = "ProductDetailViewModel.kt", l = {167}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f57328a;

        /* JADX INFO: compiled from: ProductDetailViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ProductDetailViewModel$2$1", f = "ProductDetailViewModel.kt", l = {182}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lie0/e0;", "productUiState", "Ll30/j0;", "<anonymous>", "(Lie0/e0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<ProductUiState, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f57330a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f57331b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ g6 f57332c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(g6 g6Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f57332c = g6Var;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ProductUiState productUiState, Continuation<? super l30.j0> continuation) {
                return ((a) create(productUiState, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f57332c, continuation);
                aVar.f57331b = obj;
                return aVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:119:0x01e5  */
            /* JADX WARN: Removed duplicated region for block: B:134:0x021d  */
            /* JADX WARN: Removed duplicated region for block: B:139:0x0244  */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r23) {
                /*
                    Method dump skipped, instruction units count: 607
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: od0.g6.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return g6.this.new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f57328a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.g gVar = g6.this.productUiStateFlow;
                a aVar = new a(g6.this, null);
                this.f57328a = 1;
                if (i70.i.j(gVar, aVar, this) == objF) {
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

    /* JADX INFO: compiled from: ProductDetailViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ProductDetailViewModel$createLastViewedProductsUiStateFlow$1", f = "ProductDetailViewModel.kt", l = {352, 355, 366}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Li70/h;", "", "Lie0/e0;", "Ll30/j0;", "<anonymous>", "(Li70/h;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<i70.h<? super List<? extends ProductUiState>>, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f57333a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f57334b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f57335c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ List<String> f57337e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(List<String> list, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f57337e = list;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            c cVar = g6.this.new c(this.f57337e, continuation);
            cVar.f57335c = obj;
            return cVar;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(i70.h<? super List<ProductUiState>> hVar, Continuation<? super l30.j0> continuation) {
            return ((c) create(hVar, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x00b1, code lost:
        
            if (i70.i.w(r0, r2, r11) == r1) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00ca, code lost:
        
            if (i70.i.w(r0, r2, r11) == r1) goto L40;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 208
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: od0.g6.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(i70.h<? super List<? extends ProductUiState>> hVar, Continuation<? super l30.j0> continuation) {
            return invoke2((i70.h<? super List<ProductUiState>>) hVar, continuation);
        }
    }

    /* JADX INFO: compiled from: ProductDetailViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ProductDetailViewModel$createProductUiStateFlow$1", f = "ProductDetailViewModel.kt", l = {212, 222, 251, 295, 321, 346}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Li70/h;", "Lie0/e0;", "Ll30/j0;", "<anonymous>", "(Li70/h;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<i70.h<? super ProductUiState>, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f57338a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f57339b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f57340c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f57341d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f57342e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f57343f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f57344g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f57345h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f57346i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private /* synthetic */ Object f57347j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f57348k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ g6 f57349l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, g6 g6Var, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f57348k = str;
            this.f57349l = g6Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f57348k, this.f57349l, continuation);
            dVar.f57347j = obj;
            return dVar;
        }

        @Override // z30.p
        public final Object invoke(i70.h<? super ProductUiState> hVar, Continuation<? super l30.j0> continuation) {
            return ((d) create(hVar, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:170:0x0501, code lost:
        
            if (i70.i.w(r1, r3, r32) == r2) goto L171;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x00d6, code lost:
        
            if (r1.emit(null, r32) == r2) goto L171;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0136, code lost:
        
            if (r9 == r2) goto L171;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x01eb, code lost:
        
            if (r12 == r2) goto L171;
         */
        /* JADX WARN: Removed duplicated region for block: B:114:0x0330 A[LOOP:3: B:111:0x02fd->B:114:0x0330, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:118:0x033e  */
        /* JADX WARN: Removed duplicated region for block: B:119:0x0340  */
        /* JADX WARN: Removed duplicated region for block: B:121:0x0343  */
        /* JADX WARN: Removed duplicated region for block: B:122:0x0348  */
        /* JADX WARN: Removed duplicated region for block: B:125:0x034f  */
        /* JADX WARN: Removed duplicated region for block: B:128:0x0359  */
        /* JADX WARN: Removed duplicated region for block: B:131:0x036a  */
        /* JADX WARN: Removed duplicated region for block: B:139:0x03c9 A[LOOP:1: B:136:0x039c->B:139:0x03c9, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:140:0x03cc  */
        /* JADX WARN: Removed duplicated region for block: B:146:0x03fb  */
        /* JADX WARN: Removed duplicated region for block: B:147:0x03fd  */
        /* JADX WARN: Removed duplicated region for block: B:149:0x0400  */
        /* JADX WARN: Removed duplicated region for block: B:150:0x0406  */
        /* JADX WARN: Removed duplicated region for block: B:153:0x041b  */
        /* JADX WARN: Removed duplicated region for block: B:161:0x0488  */
        /* JADX WARN: Removed duplicated region for block: B:166:0x04bc  */
        /* JADX WARN: Removed duplicated region for block: B:178:0x03c6 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:180:0x0329 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0190  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r33) {
            /*
                Method dump skipped, instruction units count: 1314
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: od0.g6.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: ProductDetailViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ProductDetailViewModel$createPromotedProductsUiStateFlow$1", f = "ProductDetailViewModel.kt", l = {373, 380}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Li70/h;", "", "Lie0/e0;", "Ll30/j0;", "<anonymous>", "(Li70/h;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<i70.h<? super List<? extends ProductUiState>>, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f57350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f57351b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List<Product> f57352c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ g6 f57353d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(List<Product> list, g6 g6Var, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f57352c = list;
            this.f57353d = g6Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f57352c, this.f57353d, continuation);
            eVar.f57351b = obj;
            return eVar;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(i70.h<? super List<ProductUiState>> hVar, Continuation<? super l30.j0> continuation) {
            return ((e) create(hVar, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0046, code lost:
        
            if (i70.i.w(r0, r12, r11) == r1) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
        
            if (i70.i.w(r0, r12, r11) == r1) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
        
            return r1;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = r11.f57351b
                i70.h r0 = (i70.h) r0
                java.lang.Object r1 = q30.b.f()
                int r2 = r11.f57350a
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L1f
                if (r2 == r4) goto L1b
                if (r2 != r3) goto L13
                goto L1b
            L13:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L1b:
                l30.v.b(r12)
                goto L5c
            L1f:
                l30.v.b(r12)
                java.util.List<com.ovolab.asw.consumer2.network.model.product.Product> r12 = r11.f57352c
                boolean r12 = r12.isEmpty()
                if (r12 != 0) goto L49
                od0.g6 r12 = r11.f57353d
                ie0.i0 r5 = od0.g6.W(r12)
                java.util.List<com.ovolab.asw.consumer2.network.model.product.Product> r6 = r11.f57352c
                r9 = 4
                r10 = 0
                r7 = 1
                r8 = 0
                i70.g r12 = ie0.i0.f(r5, r6, r7, r8, r9, r10)
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r0)
                r11.f57351b = r2
                r11.f57350a = r4
                java.lang.Object r12 = i70.i.w(r0, r12, r11)
                if (r12 != r1) goto L5c
                goto L5b
            L49:
                i70.g r12 = i70.i.x()
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r0)
                r11.f57351b = r2
                r11.f57350a = r3
                java.lang.Object r12 = i70.i.w(r0, r12, r11)
                if (r12 != r1) goto L5c
            L5b:
                return r1
            L5c:
                l30.j0 r12 = l30.j0.f45804a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: od0.g6.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(i70.h<? super List<? extends ProductUiState>> hVar, Continuation<? super l30.j0> continuation) {
            return invoke2((i70.h<? super List<ProductUiState>>) hVar, continuation);
        }
    }

    /* JADX INFO: compiled from: ProductDetailViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ProductDetailViewModel$fetchMedicalCertitfications$1", f = "ProductDetailViewModel.kt", l = {526, 533}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f57354a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f57355b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f57356c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f57357d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f57359f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f57359f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return g6.this.new f(this.f57359f, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:38:0x00d6, code lost:
        
            if (r0 == r13) goto L39;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r30) {
            /*
                Method dump skipped, instruction units count: 339
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: od0.g6.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: ProductDetailViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ProductDetailViewModel$fetchSponsoredProducts$1", f = "ProductDetailViewModel.kt", l = {554, 563}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f57360a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f57361b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f57362c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f57363d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f57364e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Product f57366g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Product product, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f57366g = product;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return g6.this.new g(this.f57366g, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:42:0x00ce, code lost:
        
            if (r3 == r13) goto L43;
         */
        /* JADX WARN: Removed duplicated region for block: B:17:0x005d A[PHI: r4
          0x005d: PHI (r4v11 java.lang.Double) = (r4v5 java.lang.Double), (r4v12 java.lang.Double) binds: [B:22:0x0070, B:16:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:71:0x017e  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r28) {
            /*
                Method dump skipped, instruction units count: 404
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: od0.g6.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: ProductDetailViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ProductDetailViewModel", f = "ProductDetailViewModel.kt", l = {494}, m = "fetchVariants", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f57367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f57368b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f57369c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f57370d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f57371e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f57373g;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f57371e = obj;
            this.f57373g |= Integer.MIN_VALUE;
            return g6.this.m0(null, null, this);
        }
    }

    /* JADX INFO: compiled from: ProductDetailViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ProductDetailViewModel$getMarketplaceSellerInfo$2", f = "ProductDetailViewModel.kt", l = {469}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class i extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f57374a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f57375b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g6 f57376c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(String str, g6 g6Var, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f57375b = str;
            this.f57376c = g6Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new i(this.f57375b, this.f57376c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((i) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object shopDetail$default;
            Object value;
            ProductDetailUIState productDetailUIState;
            MarketShopDetail marketShopDetail;
            Object objF = q30.b.f();
            int i11 = this.f57374a;
            if (i11 == 0) {
                l30.v.b(obj);
                MarketplaceController marketplaceController = KVApp.INSTANCE.getApis().getMarketplaceController();
                String str = this.f57375b;
                this.f57374a = 1;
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
                i70.b0 b0Var = this.f57376c._uiState;
                do {
                    value = b0Var.getValue();
                    productDetailUIState = (ProductDetailUIState) value;
                    marketShopDetail = (MarketShopDetail) responseApi.getBody();
                } while (!b0Var.d(value, ProductDetailUIState.b(productDetailUIState, null, false, false, false, null, marketShopDetail != null ? ib0.m.a(marketShopDetail) : null, null, null, false, null, false, 2011, null)));
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Merge.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ProductDetailViewModel$lastViewedProductsUiState$lambda$0$$inlined$flatMapLatest$1", f = "ProductDetailViewModel.kt", l = {189}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Li70/h;", "it", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    public static final class j extends kotlin.coroutines.jvm.internal.m implements z30.q<i70.h<? super List<? extends ProductUiState>>, List<? extends String>, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f57377a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f57378b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f57379c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ g6 f57380d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f57381e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Continuation continuation, g6 g6Var, String str) {
            super(3, continuation);
            this.f57380d = g6Var;
            this.f57381e = str;
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(i70.h<? super List<? extends ProductUiState>> hVar, List<? extends String> list, Continuation<? super l30.j0> continuation) {
            j jVar = new j(continuation, this.f57380d, this.f57381e);
            jVar.f57378b = hVar;
            jVar.f57379c = list;
            return jVar.invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            List listM0;
            Object objF = q30.b.f();
            int i11 = this.f57377a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.h hVar = (i70.h) this.f57378b;
                Object obj2 = this.f57379c;
                List list = (List) obj2;
                g6 g6Var = this.f57380d;
                String str = this.f57381e;
                if (str != null && (listM0 = kotlin.collections.u.M0(list, str)) != null) {
                    list = listM0;
                }
                i70.g gVarH0 = g6Var.h0(list);
                this.f57378b = kotlin.coroutines.jvm.internal.l.a(hVar);
                this.f57379c = kotlin.coroutines.jvm.internal.l.a(obj2);
                this.f57377a = 1;
                if (i70.i.w(hVar, gVarH0, this) == objF) {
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

    /* JADX INFO: compiled from: ProductDetailViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ProductDetailViewModel$onNotify$1", f = "ProductDetailViewModel.kt", l = {Constants.MINIMAL_ERROR_STATUS_CODE}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class k extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f57382a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f57383b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f57384c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f57385d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f57386e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ g6 f57387f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(String str, g6 g6Var, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f57386e = str;
            this.f57387f = g6Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new k(this.f57386e, this.f57387f, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((k) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            g6 g6Var;
            Object value;
            c.EventUiState eventUiState;
            Object objF = q30.b.f();
            int i11 = this.f57385d;
            if (i11 == 0) {
                l30.v.b(obj);
                String str = this.f57386e;
                if (str != null) {
                    g6 g6Var2 = this.f57387f;
                    ie0.i0 i0Var = g6Var2.productUseCase;
                    this.f57382a = g6Var2;
                    this.f57383b = kotlin.coroutines.jvm.internal.l.a(str);
                    this.f57384c = 0;
                    this.f57385d = 1;
                    obj = i0Var.n(str, this);
                    if (obj == objF) {
                        return objF;
                    }
                    g6Var = g6Var2;
                }
                return l30.j0.f45804a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g6Var = (g6) this.f57382a;
            l30.v.b(obj);
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            g6Var.y().l(kotlin.coroutines.jvm.internal.b.a(false));
            if (zBooleanValue) {
                i70.b0 b0VarZ = g6Var.z();
                do {
                    value = b0VarZ.getValue();
                    eventUiState = (c.EventUiState) value;
                } while (!b0VarZ.d(value, eventUiState.a(C3837g5.s(kotlin.collections.u.Q0(eventUiState.b(), c.a.b.f61160b)))));
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Merge.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ProductDetailViewModel$special$$inlined$flatMapLatest$1", f = "ProductDetailViewModel.kt", l = {190, 189}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Li70/h;", "it", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    public static final class l extends kotlin.coroutines.jvm.internal.m implements z30.q<i70.h<? super ProductUiState>, String, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f57388a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f57389b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f57390c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ g6 f57391d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f57392e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f57393f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f57394g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f57395h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Continuation continuation, g6 g6Var) {
            super(3, continuation);
            this.f57391d = g6Var;
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(i70.h<? super ProductUiState> hVar, String str, Continuation<? super l30.j0> continuation) {
            l lVar = new l(continuation, this.f57391d);
            lVar.f57389b = hVar;
            lVar.f57390c = str;
            return lVar.invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x008a, code lost:
        
            if (i70.i.w(r3, r8, r7) == r0) goto L16;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r7.f57388a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L35
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r0 = r7.f57389b
                i70.h r0 = (i70.h) r0
                l30.v.b(r8)
                goto L8d
            L17:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1f:
                java.lang.Object r1 = r7.f57394g
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object r3 = r7.f57393f
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                java.lang.Object r3 = r7.f57392e
                i70.h r3 = (i70.h) r3
                java.lang.Object r4 = r7.f57390c
                java.lang.Object r5 = r7.f57389b
                i70.h r5 = (i70.h) r5
                l30.v.b(r8)
                goto L6b
            L35:
                l30.v.b(r8)
                java.lang.Object r8 = r7.f57389b
                i70.h r8 = (i70.h) r8
                java.lang.Object r4 = r7.f57390c
                r1 = r4
                java.lang.String r1 = (java.lang.String) r1
                od0.g6 r5 = r7.f57391d
                qb0.c r5 = od0.g6.S(r5)
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.l.a(r8)
                r7.f57389b = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.l.a(r4)
                r7.f57390c = r6
                r7.f57392e = r8
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.l.a(r7)
                r7.f57393f = r6
                r7.f57394g = r1
                r6 = 0
                r7.f57395h = r6
                r7.f57388a = r3
                java.lang.Object r3 = r5.d(r1, r7)
                if (r3 != r0) goto L69
                goto L8c
            L69:
                r3 = r8
                r5 = r3
            L6b:
                od0.g6 r8 = r7.f57391d
                i70.g r8 = od0.g6.I(r8, r1)
                java.lang.Object r1 = kotlin.coroutines.jvm.internal.l.a(r5)
                r7.f57389b = r1
                java.lang.Object r1 = kotlin.coroutines.jvm.internal.l.a(r4)
                r7.f57390c = r1
                r1 = 0
                r7.f57392e = r1
                r7.f57393f = r1
                r7.f57394g = r1
                r7.f57388a = r2
                java.lang.Object r8 = i70.i.w(r3, r8, r7)
                if (r8 != r0) goto L8d
            L8c:
                return r0
            L8d:
                l30.j0 r8 = l30.j0.f45804a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: od0.g6.l.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Merge.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ProductDetailViewModel$special$$inlined$flatMapLatest$2", f = "ProductDetailViewModel.kt", l = {189}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Li70/h;", "it", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    public static final class m extends kotlin.coroutines.jvm.internal.m implements z30.q<i70.h<? super List<? extends ProductUiState>>, ProductUiState, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f57396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f57397b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f57398c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ g6 f57399d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(Continuation continuation, g6 g6Var) {
            super(3, continuation);
            this.f57399d = g6Var;
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(i70.h<? super List<? extends ProductUiState>> hVar, ProductUiState productUiState, Continuation<? super l30.j0> continuation) {
            m mVar = new m(continuation, this.f57399d);
            mVar.f57397b = hVar;
            mVar.f57398c = productUiState;
            return mVar.invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f57396a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.h hVar = (i70.h) this.f57397b;
                Object obj2 = this.f57398c;
                g6 g6Var = this.f57399d;
                i70.g gVarJ0 = g6Var.j0(g6Var.n0(((ProductUiState) obj2).getProduct()));
                this.f57397b = kotlin.coroutines.jvm.internal.l.a(hVar);
                this.f57398c = kotlin.coroutines.jvm.internal.l.a(obj2);
                this.f57396a = 1;
                if (i70.i.w(hVar, gVarJ0, this) == objF) {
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

    /* JADX INFO: compiled from: Merge.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ProductDetailViewModel$special$$inlined$flatMapLatest$3", f = "ProductDetailViewModel.kt", l = {189}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Li70/h;", "it", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    public static final class n extends kotlin.coroutines.jvm.internal.m implements z30.q<i70.h<? super List<? extends ProductUiState>>, String, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f57400a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f57401b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f57402c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ g6 f57403d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(Continuation continuation, g6 g6Var) {
            super(3, continuation);
            this.f57403d = g6Var;
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(i70.h<? super List<? extends ProductUiState>> hVar, String str, Continuation<? super l30.j0> continuation) {
            n nVar = new n(continuation, this.f57403d);
            nVar.f57401b = hVar;
            nVar.f57402c = str;
            return nVar.invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f57400a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.h hVar = (i70.h) this.f57401b;
                Object obj2 = this.f57402c;
                i70.g gVarY = i70.i.Y(i70.i.q(i70.i.A(this.f57403d.lastViewedProductsPreferences.c())), new j(null, this.f57403d, (String) obj2));
                this.f57401b = kotlin.coroutines.jvm.internal.l.a(hVar);
                this.f57402c = kotlin.coroutines.jvm.internal.l.a(obj2);
                this.f57400a = 1;
                if (i70.i.w(hVar, gVarY, this) == objF) {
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

    /* JADX INFO: compiled from: Merge.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ProductDetailViewModel$special$$inlined$flatMapLatest$4", f = "ProductDetailViewModel.kt", l = {189}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Li70/h;", "it", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    public static final class o extends kotlin.coroutines.jvm.internal.m implements z30.q<i70.h<? super List<? extends ProductUiState>>, List<? extends PlpProductUiModel>, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f57404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f57405b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f57406c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ g6 f57407d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Continuation continuation, g6 g6Var) {
            super(3, continuation);
            this.f57407d = g6Var;
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(i70.h<? super List<? extends ProductUiState>> hVar, List<? extends PlpProductUiModel> list, Continuation<? super l30.j0> continuation) {
            o oVar = new o(continuation, this.f57407d);
            oVar.f57405b = hVar;
            oVar.f57406c = list;
            return oVar.invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f57404a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.h hVar = (i70.h) this.f57405b;
                Object obj2 = this.f57406c;
                i70.g gVarI = ie0.i0.i(this.f57407d.productUseCase, (List) obj2, false, false, 4, null);
                this.f57405b = kotlin.coroutines.jvm.internal.l.a(hVar);
                this.f57406c = kotlin.coroutines.jvm.internal.l.a(obj2);
                this.f57404a = 1;
                if (i70.i.w(hVar, gVarI, this) == objF) {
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

    /* JADX INFO: compiled from: ProductDetailViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ProductDetailViewModel$toggleWishlist$1", f = "ProductDetailViewModel.kt", l = {391}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class p extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f57408a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f57409b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f57410c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Product f57411d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ g6 f57412e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Integer f57413f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ g80.c f57414g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(Product product, g6 g6Var, Integer num, g80.c cVar, Continuation<? super p> continuation) {
            super(2, continuation);
            this.f57411d = product;
            this.f57412e = g6Var;
            this.f57413f = num;
            this.f57414g = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new p(this.f57411d, this.f57412e, this.f57413f, this.f57414g, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((p) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f57410c;
            if (i11 == 0) {
                l30.v.b(obj);
                Product product = this.f57411d;
                if (product != null) {
                    g6 g6Var = this.f57412e;
                    Integer num = this.f57413f;
                    g80.c cVar = this.f57414g;
                    ie0.i0 i0Var = g6Var.productUseCase;
                    this.f57408a = kotlin.coroutines.jvm.internal.l.a(product);
                    this.f57409b = 0;
                    this.f57410c = 1;
                    if (i0Var.o(product, num, cVar, false, null, this) == objF) {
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
    public g6(Application application, na0.f cartRepository, na0.c0 productsRepository, na0.l0 wishlistRepository, na0.u notifyProductsRepository, na0.r marketplaceRepository, qb0.c lastViewedProductsPreferences, qb0.b cartPrefs, tc0.c modifaceUseCase, le0.e criteoUseCase, ASWCriteo aswCriteo, le0.b criteoProductsUseCase, na0.k configurationsRepository, nl.kruidvat.customer.app.core.c urlManager) {
        super(application);
        kotlin.jvm.internal.s.i(application, "application");
        kotlin.jvm.internal.s.i(cartRepository, "cartRepository");
        kotlin.jvm.internal.s.i(productsRepository, "productsRepository");
        kotlin.jvm.internal.s.i(wishlistRepository, "wishlistRepository");
        kotlin.jvm.internal.s.i(notifyProductsRepository, "notifyProductsRepository");
        kotlin.jvm.internal.s.i(marketplaceRepository, "marketplaceRepository");
        kotlin.jvm.internal.s.i(lastViewedProductsPreferences, "lastViewedProductsPreferences");
        kotlin.jvm.internal.s.i(cartPrefs, "cartPrefs");
        kotlin.jvm.internal.s.i(modifaceUseCase, "modifaceUseCase");
        kotlin.jvm.internal.s.i(criteoUseCase, "criteoUseCase");
        kotlin.jvm.internal.s.i(aswCriteo, "aswCriteo");
        kotlin.jvm.internal.s.i(criteoProductsUseCase, "criteoProductsUseCase");
        kotlin.jvm.internal.s.i(configurationsRepository, "configurationsRepository");
        kotlin.jvm.internal.s.i(urlManager, "urlManager");
        this.cartRepository = cartRepository;
        this.productsRepository = productsRepository;
        this.marketplaceRepository = marketplaceRepository;
        this.lastViewedProductsPreferences = lastViewedProductsPreferences;
        this.cartPrefs = cartPrefs;
        this.modifaceUseCase = modifaceUseCase;
        this.criteoUseCase = criteoUseCase;
        this.aswCriteo = aswCriteo;
        this.criteoProductsUseCase = criteoProductsUseCase;
        this.configurationsRepository = configurationsRepository;
        this.urlManager = urlManager;
        this.productVariantCache = new LinkedHashMap();
        this.productUseCase = new ie0.i0(t(), androidx.view.e1.a(this), cartRepository, wishlistRepository, marketplaceRepository, notifyProductsRepository, configurationsRepository, urlManager, null, 256, null);
        i70.b0<ProductDetailUIState> b0VarA = i70.r0.a(new ProductDetailUIState(null, false, false, false, null, null, null, null, false, null, false, 2047, null));
        this._uiState = b0VarA;
        this.uiState = i70.i.b(b0VarA);
        i70.b0<String> b0VarA2 = i70.r0.a(null);
        this._productCode = b0VarA2;
        i70.g<ProductUiState> gVarY = i70.i.Y(b0VarA2, new l(null, this));
        this.productUiStateFlow = gVarY;
        this.promotedProductsUiState = i70.i.Y(i70.i.A(gVarY), new m(null, this));
        i70.b0<ReviewsUIState> b0VarA3 = i70.r0.a(null);
        this._reviewsUiState = b0VarA3;
        this.reviewsUiState = i70.i.b(b0VarA3);
        i70.b0<ProductVariantsUIState> b0VarA4 = i70.r0.a(new ProductVariantsUIState(null, null, null, 0L, 15, null));
        this._productVariantsUiState = b0VarA4;
        this.productVariantsUiState = i70.i.b(b0VarA4);
        this.lastViewedProductsUiState = i70.i.Y(b0VarA2, new n(null, this));
        this.configurationsController = l30.n.b(new z30.a() { // from class: od0.e6
            @Override // z30.a
            public final Object invoke() {
                return g6.g0();
            }
        });
        this.powerReviewsDisplayController = l30.n.b(new z30.a() { // from class: od0.f6
            @Override // z30.a
            public final Object invoke() {
                return g6.B0();
            }
        });
        i70.b0<List<PlpProductUiModel>> b0VarA5 = i70.r0.a(kotlin.collections.u.n());
        this._sponsoredProducts = b0VarA5;
        this.sponsoredProductsUiState = i70.i.Y(b0VarA5, new o(null, this));
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new a(null), 2, null);
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new b(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final nl.kruidvat.customer.app.network.powerreviews.b B0() {
        return nl.kruidvat.customer.app.network.powerreviews.b.INSTANCE.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F0(g6 g6Var, int i11) {
        c.EventUiState value;
        c.EventUiState eventUiState;
        i70.b0<c.EventUiState> b0VarZ = g6Var.z();
        do {
            value = b0VarZ.getValue();
            eventUiState = value;
        } while (!b0VarZ.d(value, eventUiState.a(C3837g5.s(kotlin.collections.u.Q0(eventUiState.b(), new c.a.CartWarnings(new OrderWarning(i11, OrderWarning.a.MAXIMALE)))))));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G0(Product product, int i11, int i12, Integer num, g80.c cVar) {
        d80.a.f23479a.h(product, i11, i12, num, cVar);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigurationsController g0() {
        return KVApp.INSTANCE.getApis().getConfigurationsController();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final i70.g<List<ProductUiState>> h0(List<String> codes) {
        return i70.i.F(new c(codes, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final i70.g<ProductUiState> i0(String code) {
        return i70.i.F(new d(code, this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final i70.g<List<ProductUiState>> j0(List<Product> promotedProducts) {
        return i70.i.F(new e(promotedProducts, this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k0(String productCode) {
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new f(productCode, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l0(Product product) {
        Boolean bool = (Boolean) KVApp.INSTANCE.get().E(aa0.a.ShouldEnabledPDPSponsoredProducts);
        Boolean bool2 = Boolean.TRUE;
        if (kotlin.jvm.internal.s.e(bool, bool2)) {
            if (product == null || kotlin.jvm.internal.s.e(product.getPharmacy(), bool2) || !this.criteoUseCase.l()) {
                this._sponsoredProducts.setValue(kotlin.collections.u.n());
            } else {
                f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new g(product, null), 2, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m0(java.util.List<java.lang.String> r7, kotlin.EnumC1438s r8, kotlin.coroutines.Continuation<? super java.util.List<com.ovolab.asw.consumer2.network.model.product.Product>> r9) {
        /*
            Method dump skipped, instruction units count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: od0.g6.m0(java.util.List, ca0.s, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Product> n0(Product product) {
        List<Product> listB1;
        TopPromotion topPromotion;
        List<Product> promotedProducts;
        Double d11 = (Double) KVApp.INSTANCE.a(t(), aa0.a.PDPPromotedProductsMaxNumber);
        int iDoubleValue = d11 != null ? (int) d11.doubleValue() : 10;
        if (product == null || (topPromotion = product.getTopPromotion()) == null || (promotedProducts = topPromotion.getPromotedProducts()) == null) {
            listB1 = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : promotedProducts) {
                Product product2 = (Product) obj;
                if (product2.getPrice() != null && !ProductExtKt.isOutOfStock(product2) && !kotlin.jvm.internal.s.e(product2.getCode(), product.getCode())) {
                    arrayList.add(obj);
                }
            }
            listB1 = kotlin.collections.u.b1(arrayList, iDoubleValue);
        }
        return listB1 == null ? kotlin.collections.u.n() : listB1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ConfigurationsController o0() {
        return (ConfigurationsController) this.configurationsController.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final nl.kruidvat.customer.app.network.powerreviews.b t0() {
        return (nl.kruidvat.customer.app.network.powerreviews.b) this.powerReviewsDisplayController.getValue();
    }

    public final void A0(String productCode) {
        y().l(Boolean.TRUE);
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new k(productCode, this, null), 2, null);
    }

    public final void C0(Product product, Integer index, g80.c listId) {
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new p(product, this, index, listId, null), 2, null);
    }

    public final void D0(final Product product, final int quantity, final int oldQuantity, final Integer index, final g80.c listId) {
        kotlin.jvm.internal.s.i(product, "product");
        ie0.i0.q(this.productUseCase, product, quantity, new z30.l() { // from class: od0.c6
            @Override // z30.l
            public final Object invoke(Object obj) {
                return g6.F0(this.f57260a, ((Integer) obj).intValue());
            }
        }, new z30.a() { // from class: od0.d6
            @Override // z30.a
            public final Object invoke() {
                return g6.G0(product, oldQuantity, quantity, index, listId);
            }
        }, null, 16, null);
    }

    public final void E0(CartUpdate cartUpdate) {
        kotlin.jvm.internal.s.i(cartUpdate, "cartUpdate");
        D0(cartUpdate.getProduct(), cartUpdate.getQuantityUpdate().getNewQuantity(), cartUpdate.getQuantityUpdate().getInitialQuantity(), cartUpdate.getIndex(), cartUpdate.getListId());
    }

    public final void f0(Product product) {
        this.cartPrefs.e(product);
    }

    /* JADX INFO: renamed from: p0, reason: from getter */
    public final le0.b getCriteoProductsUseCase() {
        return this.criteoProductsUseCase;
    }

    public final i70.g<List<ProductUiState>> q0() {
        return this.lastViewedProductsUiState;
    }

    public final void r0(Product product) {
        OffersSummary.BestOffer bestOffer;
        String shopId;
        ProductDetailUIState value;
        kotlin.jvm.internal.s.i(product, "product");
        OffersSummary offersSummary = product.getOffersSummary();
        if (offersSummary == null || (bestOffer = offersSummary.getBestOffer()) == null || (shopId = bestOffer.getShopId()) == null) {
            return;
        }
        i70.b0<ProductDetailUIState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, ProductDetailUIState.b(value, null, false, true, false, null, null, null, null, false, null, false, 2043, null)));
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new i(shopId, this, null), 2, null);
    }

    /* JADX INFO: renamed from: s0, reason: from getter */
    public final tc0.c getModifaceUseCase() {
        return this.modifaceUseCase;
    }

    public final i70.p0<ProductVariantsUIState> u0() {
        return this.productVariantsUiState;
    }

    public final i70.g<List<ProductUiState>> v0() {
        return this.promotedProductsUiState;
    }

    public final i70.p0<ReviewsUIState> w0() {
        return this.reviewsUiState;
    }

    public final i70.g<List<ProductUiState>> x0() {
        return this.sponsoredProductsUiState;
    }

    public final i70.p0<ProductDetailUIState> y0() {
        return this.uiState;
    }

    public final void z0(String code) {
        kotlin.jvm.internal.s.i(code, "code");
        this._productCode.setValue(code);
    }
}
