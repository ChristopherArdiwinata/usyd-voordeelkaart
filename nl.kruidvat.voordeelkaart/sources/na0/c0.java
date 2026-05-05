package na0;

import android.app.Application;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.ovolab.asw.consumer2.network.model.catalog.Category;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.network.ApiManager;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.controller.CatalogController;
import com.ovolab.asw.consumer2.network.network.controller.CategoriesController;
import com.ovolab.asw.consumer2.network.network.controller.ComponentController;
import com.ovolab.asw.consumer2.network.network.controller.ConfigurationsController;
import com.ovolab.asw.consumer2.network.network.controller.ProductController;
import com.ovolab.asw.consumer2.network.network.controller.PurchasedProductsController;
import com.ovolab.asw.consumer2.network.services.FieldsRequested;
import com.ovolab.criteo.ASWCriteo;
import f70.e1;
import f70.o0;
import f70.w2;
import i70.p0;
import i70.r0;
import id0.PlpProductUiModel;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l9.PagingState;
import l9.x0;
import nl.kruidvat.customer.model.PLPType;

/* JADX INFO: compiled from: ProductsRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0084\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001JB7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\"\u001a\u00020!2\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001e¢\u0006\u0004\b\"\u0010#JI\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020+0*2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u001f2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020!0\u001e¢\u0006\u0004\b,\u0010-J.\u00102\u001a\u00020!2\u0006\u0010.\u001a\u00020'2\u0006\u0010/\u001a\u00020'2\f\u00101\u001a\b\u0012\u0004\u0012\u00020'00H\u0086@¢\u0006\u0004\b2\u00103J\u0018\u00105\u001a\u00020!2\u0006\u00104\u001a\u00020'H\u0086@¢\u0006\u0004\b5\u00106J4\u0010=\u001a\u0014\u0012\u0004\u0012\u00020;\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0<0:2\u0006\u00107\u001a\u00020'2\b\b\u0002\u00109\u001a\u000208H\u0086@¢\u0006\u0004\b=\u0010>J4\u0010A\u001a\u0010\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020;\u0018\u00010@2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020'002\u0006\u00109\u001a\u00020'H\u0086@¢\u0006\u0004\bA\u0010BJ.\u0010D\u001a\n\u0012\u0004\u0012\u00020;\u0018\u0001002\f\u0010?\u001a\b\u0012\u0004\u0012\u00020'0C2\u0006\u00109\u001a\u000208H\u0086@¢\u0006\u0004\bD\u0010EJ(\u0010G\u001a\n\u0012\u0004\u0012\u00020;\u0018\u0001002\u0006\u0010F\u001a\u00020'2\u0006\u00109\u001a\u000208H\u0086@¢\u0006\u0004\bG\u0010>R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010W\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u001b\u0010\\\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u001c\u0010`\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u001c\u0010b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010a0]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010_R\u001c\u0010d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010c0]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010_R$\u0010g\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020+\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u001f\u0010j\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0]8\u0006¢\u0006\f\n\u0004\b2\u0010_\u001a\u0004\bh\u0010iR\u001f\u0010p\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130k8\u0006¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR\u001f\u0010s\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010a0k8\u0006¢\u0006\f\n\u0004\bq\u0010m\u001a\u0004\br\u0010oR\u001f\u0010u\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010c0k8\u0006¢\u0006\f\n\u0004\b5\u0010m\u001a\u0004\bt\u0010oR\u0014\u0010y\u001a\u00020v8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bw\u0010xR\u0014\u0010}\u001a\u00020z8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b{\u0010|R\u0016\u0010\u0081\u0001\u001a\u00020~8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u007f\u0010\u0080\u0001R\u0018\u0010\u0085\u0001\u001a\u00030\u0082\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0017\u0010\u0088\u0001\u001a\u00030\u0086\u00018BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bl\u0010\u0087\u0001R\u0017\u0010\u008b\u0001\u001a\u00030\u0089\u00018BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bq\u0010\u008a\u0001¨\u0006\u008c\u0001"}, d2 = {"Lna0/c0;", "", "Landroid/app/Application;", "app", "Lcom/ovolab/asw/consumer2/network/network/ApiManager;", "apiManager", "Lcom/ovolab/criteo/ASWCriteo;", "aswCriteo", "Lna0/i;", "categoriesRepository", "Lle0/e;", "criteoUseCase", "Lnl/kruidvat/customer/utils/n;", "connectivityHandler", "<init>", "(Landroid/app/Application;Lcom/ovolab/asw/consumer2/network/network/ApiManager;Lcom/ovolab/criteo/ASWCriteo;Lna0/i;Lle0/e;Lnl/kruidvat/customer/utils/n;)V", "", "pageIndex", "pageSize", "Lna0/a0;", "E", "(Ljava/lang/Integer;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;", "productSearch", "", "pharmacy", "isCriteoFilerEnabled", "Lu00/c;", "j", "(Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;Ljava/lang/Boolean;Z)Lu00/c;", "Lkotlin/Function1;", "Lna0/d0;", "update", "Ll30/j0;", "F", "(Lz30/l;)V", "searchParams", "Lnl/kruidvat/customer/model/PLPType;", "plpType", "", "currentCategoryCode", "onKeywordRedirectUrl", "Ll9/x0;", "Lid0/p;", "k", "(Lna0/d0;Lnl/kruidvat/customer/model/PLPType;Ljava/lang/String;Lz30/l;)Ll9/x0;", "catalogId", "catalogVersion", "", "brandCodes", "m", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "categoryCode", "p", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "productCode", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fields", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "Lgk0/y;", "x", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "productCodes", "", "z", "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "A", "(Ljava/util/Collection;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "promoCode", "t", "a", "Landroid/app/Application;", "b", "Lcom/ovolab/asw/consumer2/network/network/ApiManager;", "c", "Lcom/ovolab/criteo/ASWCriteo;", "d", "Lna0/i;", "e", "Lle0/e;", "f", "Lnl/kruidvat/customer/utils/n;", "Lf70/o0;", "g", "Lf70/o0;", "coroutineScope", "h", "Ll30/m;", "C", "()Z", "isOffline", "Li70/b0;", "i", "Li70/b0;", "_latestProductSearch", "Lna0/b;", "_latestCatalogBrands", "Lcom/ovolab/asw/consumer2/network/model/catalog/Category;", "_latestCategoryDetails", "l", "Ll9/x0;", "latestPagingSource", "s", "()Li70/b0;", "currentSearchParams", "Li70/p0;", "n", "Li70/p0;", "w", "()Li70/p0;", "latestProductSearch", "o", "u", "latestCatalogBrands", "v", "latestCategoryDetails", "Lcom/ovolab/asw/consumer2/network/network/controller/ComponentController;", "q", "()Lcom/ovolab/asw/consumer2/network/network/controller/ComponentController;", "componentController", "Lcom/ovolab/asw/consumer2/network/network/controller/ConfigurationsController;", "r", "()Lcom/ovolab/asw/consumer2/network/network/controller/ConfigurationsController;", "configurationsController", "Lcom/ovolab/asw/consumer2/network/network/controller/ProductController;", "y", "()Lcom/ovolab/asw/consumer2/network/network/controller/ProductController;", "productController", "Lcom/ovolab/asw/consumer2/network/network/controller/PurchasedProductsController;", "B", "()Lcom/ovolab/asw/consumer2/network/network/controller/PurchasedProductsController;", "purchasedProductsController", "Lcom/ovolab/asw/consumer2/network/network/controller/CatalogController;", "()Lcom/ovolab/asw/consumer2/network/network/controller/CatalogController;", "catalogController", "Lcom/ovolab/asw/consumer2/network/network/controller/CategoriesController;", "()Lcom/ovolab/asw/consumer2/network/network/controller/CategoriesController;", "categoryController", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Application app;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ApiManager apiManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ASWCriteo aswCriteo;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final na0.i categoriesRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final le0.e criteoUseCase;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final nl.kruidvat.customer.utils.n connectivityHandler;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final o0 coroutineScope;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final l30.m isOffline;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<ProductSearchResult> _latestProductSearch;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<BrandCatalogResult> _latestCatalogBrands;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<Category> _latestCategoryDetails;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private x0<Integer, PlpProductUiModel> latestPagingSource;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<SearchParams> currentSearchParams;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final p0<ProductSearchResult> latestProductSearch;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final p0<BrandCatalogResult> latestCatalogBrands;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final p0<Category> latestCategoryDetails;

    /* JADX INFO: compiled from: ProductsRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.ProductsRepository$1", f = "ProductsRepository.kt", l = {R.styleable.AppCompatTheme_ratingBarStyleSmall}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f51589a;

        /* JADX INFO: renamed from: na0.c0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProductsRepository.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.ProductsRepository$1$1", f = "ProductsRepository.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lna0/d0;", "it", "Ll30/j0;", "<anonymous>", "(Lna0/d0;)V"}, k = 3, mv = {2, 2, 0})
        static final class C0786a extends kotlin.coroutines.jvm.internal.m implements z30.p<SearchParams, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f51591a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c0 f51592b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0786a(c0 c0Var, Continuation<? super C0786a> continuation) {
                super(2, continuation);
                this.f51592b = c0Var;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(SearchParams searchParams, Continuation<? super l30.j0> continuation) {
                return ((C0786a) create(searchParams, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new C0786a(this.f51592b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f51591a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                x0 x0Var = this.f51592b.latestPagingSource;
                if (x0Var != null) {
                    x0Var.f();
                }
                return l30.j0.f45804a;
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return c0.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f51589a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.g gVarA = i70.i.A(c0.this.s());
                C0786a c0786a = new C0786a(c0.this, null);
                this.f51589a = 1;
                if (i70.i.j(gVarA, c0786a, this) == objF) {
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

    /* JADX INFO: compiled from: ProductsRepository.kt */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B3\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ<\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00152\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J,\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u00192\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fH\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001e\u001a\u00020\u00022\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ*\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030 2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fH\u0096@¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"Lna0/c0$b;", "Ll9/x0;", "", "Lid0/p;", "Lnl/kruidvat/customer/model/PLPType;", "plpType", "Lcom/ovolab/criteo/ASWCriteo;", "aswCriteo", "", "currentCategoryCode", "Lkotlin/Function1;", "Ll30/j0;", "onKeywordRedirectUrl", "<init>", "(Lna0/c0;Lnl/kruidvat/customer/model/PLPType;Lcom/ovolab/criteo/ASWCriteo;Ljava/lang/String;Lz30/l;)V", "Ll9/x0$a;", "params", "Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;", "productSearch", "", "shouldFetchCriteo", "Ll9/x0$b$b;", "m", "(Ll9/x0$a;Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pageParams", "", "o", "(Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;Ll9/x0$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll9/y0;", "state", "n", "(Ll9/y0;)Ljava/lang/Integer;", "Ll9/x0$b;", "h", "(Ll9/x0$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Lnl/kruidvat/customer/model/PLPType;", "c", "Lcom/ovolab/criteo/ASWCriteo;", "d", "Ljava/lang/String;", "e", "Lz30/l;", "f", "Ljava/lang/Boolean;", "isCriteoFilerEnabled", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public final class b extends x0<Integer, PlpProductUiModel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final PLPType plpType;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final ASWCriteo aswCriteo;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final String currentCategoryCode;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final z30.l<String, l30.j0> onKeywordRedirectUrl;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private Boolean isCriteoFilerEnabled;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ c0 f51598g;

        /* JADX INFO: compiled from: ProductsRepository.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f51599a;

            static {
                int[] iArr = new int[PLPType.values().length];
                try {
                    iArr[PLPType.BRAND.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PLPType.CATEGORY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PLPType.PROMOTION.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[PLPType.SEARCH.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[PLPType.PURCHASED_PRODUCTS.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[PLPType.PURCHASED_PRODUCTS_IN_OFFER.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f51599a = iArr;
            }
        }

        /* JADX INFO: renamed from: na0.c0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProductsRepository.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.ProductsRepository$ProductSearchPagingSource", f = "ProductsRepository.kt", l = {285}, m = "createLoadResultPage", v = 1)
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C0787b extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f51600a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f51601b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f51602c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f51603d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            boolean f51604e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            int f51605f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            /* synthetic */ Object f51606g;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            int f51608i;

            C0787b(Continuation<? super C0787b> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f51606g = obj;
                this.f51608i |= Integer.MIN_VALUE;
                return b.this.m(null, null, false, this);
            }
        }

        /* JADX INFO: compiled from: ProductsRepository.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.ProductsRepository$ProductSearchPagingSource", f = "ProductsRepository.kt", l = {240, 244}, m = "load", v = 1)
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class c extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f51609a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f51610b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f51611c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f51613e;

            c(Continuation<? super c> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f51611c = obj;
                this.f51613e |= Integer.MIN_VALUE;
                return b.this.h(null, this);
            }
        }

        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class d<T> implements Comparator {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Set f51614a;

            public d(Set set) {
                this.f51614a = set;
            }

            @Override // java.util.Comparator
            public final int compare(T t11, T t12) {
                return o30.a.e(Boolean.valueOf(this.f51614a.contains(kotlin.collections.u.r0(((Map) t11).keySet()))), Boolean.valueOf(this.f51614a.contains(kotlin.collections.u.r0(((Map) t12).keySet()))));
            }
        }

        /* JADX INFO: compiled from: ProductsRepository.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.ProductsRepository$ProductSearchPagingSource", f = "ProductsRepository.kt", l = {318, 336, 354, 370, 379, 407, 430, 487, 492, 515, 535, 577, 582, 645, 650}, m = "loadProductsWithCriteo", v = 1)
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class e extends kotlin.coroutines.jvm.internal.d {
            Object A;
            Object B;
            Object C;
            Object D;
            Object E;
            Object F;
            Object H;
            Object L;
            Object M;
            Object N;
            Object Q;
            int W1;
            Object X;
            int X1;
            Object Y;
            int Y1;
            Object Z;
            int Z1;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f51615a;

            /* JADX INFO: renamed from: a2, reason: collision with root package name */
            int f51616a2;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f51617b;

            /* JADX INFO: renamed from: b2, reason: collision with root package name */
            /* synthetic */ Object f51618b2;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f51619c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f51621d;

            /* JADX INFO: renamed from: d1, reason: collision with root package name */
            int f51622d1;

            /* JADX INFO: renamed from: d2, reason: collision with root package name */
            int f51623d2;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f51624e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            Object f51625f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            Object f51626g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            Object f51627h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            Object f51628i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f51629j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            Object f51630k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            Object f51631l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            Object f51632m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            Object f51633n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            Object f51634o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            Object f51635p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            Object f51636q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            Object f51637r;

            /* JADX INFO: renamed from: s1, reason: collision with root package name */
            int f51638s1;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            Object f51639x;

            /* JADX INFO: renamed from: x1, reason: collision with root package name */
            int f51640x1;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            Object f51641y;

            /* JADX INFO: renamed from: y1, reason: collision with root package name */
            int f51642y1;

            e(Continuation<? super e> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f51618b2 = obj;
                this.f51623d2 |= Integer.MIN_VALUE;
                return b.this.o(null, null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(c0 c0Var, PLPType plpType, ASWCriteo aswCriteo, String currentCategoryCode, z30.l<? super String, l30.j0> onKeywordRedirectUrl) {
            kotlin.jvm.internal.s.i(plpType, "plpType");
            kotlin.jvm.internal.s.i(aswCriteo, "aswCriteo");
            kotlin.jvm.internal.s.i(currentCategoryCode, "currentCategoryCode");
            kotlin.jvm.internal.s.i(onKeywordRedirectUrl, "onKeywordRedirectUrl");
            this.f51598g = c0Var;
            this.plpType = plpType;
            this.aswCriteo = aswCriteo;
            this.currentCategoryCode = currentCategoryCode;
            this.onKeywordRedirectUrl = onKeywordRedirectUrl;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0064 A[PHI: r6
          0x0064: PHI (r6v9 java.lang.Integer) = (r6v2 java.lang.Integer), (r6v4 java.lang.Integer) binds: [B:21:0x0062, B:28:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object m(l9.x0.a<java.lang.Integer> r20, com.ovolab.asw.consumer2.network.model.product.ProductSearch r21, boolean r22, kotlin.coroutines.Continuation<? super l9.x0.b.C0692b<java.lang.Integer, id0.PlpProductUiModel>> r23) {
            /*
                Method dump skipped, instruction units count: 332
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: na0.c0.b.m(l9.x0$a, com.ovolab.asw.consumer2.network.model.product.ProductSearch, boolean, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Path cross not found for [B:185:0x0d06, B:198:0x0d46], limit reached: 549 */
        /* JADX WARN: Path cross not found for [B:198:0x0d46, B:185:0x0d06], limit reached: 549 */
        /* JADX WARN: Path cross not found for [B:458:0x1d80, B:452:0x1d68], limit reached: 549 */
        /* JADX WARN: Path cross not found for [B:473:0x1dc7, B:467:0x1daf], limit reached: 549 */
        /* JADX WARN: Removed duplicated region for block: B:115:0x0aeb  */
        /* JADX WARN: Removed duplicated region for block: B:123:0x0b1e  */
        /* JADX WARN: Removed duplicated region for block: B:127:0x0b37 A[LOOP:10: B:125:0x0b31->B:127:0x0b37, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:129:0x0b50  */
        /* JADX WARN: Removed duplicated region for block: B:146:0x0bd3  */
        /* JADX WARN: Removed duplicated region for block: B:163:0x0c77  */
        /* JADX WARN: Removed duplicated region for block: B:178:0x0cd6  */
        /* JADX WARN: Removed duplicated region for block: B:181:0x0cec  */
        /* JADX WARN: Removed duplicated region for block: B:182:0x0cfd  */
        /* JADX WARN: Removed duplicated region for block: B:185:0x0d06  */
        /* JADX WARN: Removed duplicated region for block: B:202:0x0d9b  */
        /* JADX WARN: Removed duplicated region for block: B:206:0x0de8  */
        /* JADX WARN: Removed duplicated region for block: B:209:0x0e23  */
        /* JADX WARN: Removed duplicated region for block: B:224:0x0ece  */
        /* JADX WARN: Removed duplicated region for block: B:288:0x11ba  */
        /* JADX WARN: Removed duplicated region for block: B:294:0x128e  */
        /* JADX WARN: Removed duplicated region for block: B:334:0x188d  */
        /* JADX WARN: Removed duplicated region for block: B:393:0x1b04  */
        /* JADX WARN: Removed duplicated region for block: B:398:0x1b45  */
        /* JADX WARN: Removed duplicated region for block: B:404:0x1c26  */
        /* JADX WARN: Removed duplicated region for block: B:413:0x1c79  */
        /* JADX WARN: Removed duplicated region for block: B:460:0x1d83  */
        /* JADX WARN: Removed duplicated region for block: B:464:0x1da1  */
        /* JADX WARN: Removed duplicated region for block: B:482:0x1df7  */
        /* JADX WARN: Removed duplicated region for block: B:487:0x1f2d  */
        /* JADX WARN: Removed duplicated region for block: B:497:0x1fdc  */
        /* JADX WARN: Removed duplicated region for block: B:503:0x20b6  */
        /* JADX WARN: Removed duplicated region for block: B:508:0x2103  */
        /* JADX WARN: Removed duplicated region for block: B:509:0x213c A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:518:0x2180 A[LOOP:9: B:516:0x217a->B:518:0x2180, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:52:0x08ae  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x08b5  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x08c8  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x08ce  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x0905  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x090b  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x0915  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x0982  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
        /* JADX WARN: Removed duplicated region for block: B:93:0x0a2c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:206:0x0de8 -> B:207:0x0e1d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:295:0x1299 -> B:506:0x20e7). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:310:0x1545 -> B:506:0x20e7). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:326:0x1836 -> B:507:0x20ec). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:392:0x1af2 -> B:332:0x1887). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:405:0x1c37 -> B:506:0x20e7). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:500:0x2085 -> B:501:0x2098). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:503:0x20b6 -> B:502:0x20ae). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:505:0x20cc -> B:506:0x20e7). Please report as a decompilation issue!!! */
        /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
            java.lang.UnsupportedOperationException
            	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1093)
            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
            	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
            	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
            */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object o(com.ovolab.asw.consumer2.network.model.product.ProductSearch r221, l9.x0.a<java.lang.Integer> r222, kotlin.coroutines.Continuation<? super java.util.List<id0.PlpProductUiModel>> r223) {
            /*
                Method dump skipped, instruction units count: 8704
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: na0.c0.b.o(com.ovolab.asw.consumer2.network.model.product.ProductSearch, l9.x0$a, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // l9.x0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object h(l9.x0.a<java.lang.Integer> r7, kotlin.coroutines.Continuation<? super l9.x0.b<java.lang.Integer, id0.PlpProductUiModel>> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof na0.c0.b.c
                if (r0 == 0) goto L13
                r0 = r8
                na0.c0$b$c r0 = (na0.c0.b.c) r0
                int r1 = r0.f51613e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f51613e = r1
                goto L18
            L13:
                na0.c0$b$c r0 = new na0.c0$b$c
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.f51611c
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f51613e
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L44
                if (r2 == r4) goto L3c
                if (r2 != r3) goto L34
                java.lang.Object r7 = r0.f51610b
                na0.a0 r7 = (na0.ProductSearchResult) r7
                java.lang.Object r7 = r0.f51609a
                l9.x0$a r7 = (l9.x0.a) r7
                l30.v.b(r8)
                return r8
            L34:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L3c:
                java.lang.Object r7 = r0.f51609a
                l9.x0$a r7 = (l9.x0.a) r7
                l30.v.b(r8)
                goto L5e
            L44:
                l30.v.b(r8)
                na0.c0 r8 = r6.f51598g
                java.lang.Object r2 = r7.a()
                java.lang.Integer r2 = (java.lang.Integer) r2
                int r5 = r7.getLoadSize()
                r0.f51609a = r7
                r0.f51613e = r4
                java.lang.Object r8 = na0.c0.i(r8, r2, r5, r0)
                if (r8 != r1) goto L5e
                goto L83
            L5e:
                na0.a0 r8 = (na0.ProductSearchResult) r8
                if (r8 == 0) goto L67
                com.ovolab.asw.consumer2.network.model.product.ProductSearch r2 = r8.getProductSearch()
                goto L68
            L67:
                r2 = 0
            L68:
                nl.kruidvat.customer.model.PLPType r5 = r6.plpType
                boolean r5 = r5.isPurchasedProduct()
                r4 = r4 ^ r5
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.l.a(r7)
                r0.f51609a = r5
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.l.a(r8)
                r0.f51610b = r8
                r0.f51613e = r3
                java.lang.Object r7 = r6.m(r7, r2, r4, r0)
                if (r7 != r1) goto L84
            L83:
                return r1
            L84:
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: na0.c0.b.h(l9.x0$a, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // l9.x0
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public Integer e(PagingState<Integer, PlpProductUiModel> state) {
            kotlin.jvm.internal.s.i(state, "state");
            return 0;
        }
    }

    /* JADX INFO: compiled from: ProductsRepository.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51643a;

        static {
            int[] iArr = new int[PLPType.values().length];
            try {
                iArr[PLPType.PURCHASED_PRODUCTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PLPType.PURCHASED_PRODUCTS_IN_OFFER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f51643a = iArr;
        }
    }

    /* JADX INFO: compiled from: ProductsRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.ProductsRepository", f = "ProductsRepository.kt", l = {166}, m = "getBrandFromCatalog", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f51644a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f51645b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f51646c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f51647d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f51648e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f51650g;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f51648e = obj;
            this.f51650g |= Integer.MIN_VALUE;
            return c0.this.m(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: ProductsRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.ProductsRepository", f = "ProductsRepository.kt", l = {175}, m = "getCategoryDetails", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f51651a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f51652b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f51653c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f51655e;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f51653c = obj;
            this.f51655e |= Integer.MIN_VALUE;
            return c0.this.p(null, this);
        }
    }

    /* JADX INFO: compiled from: ProductsRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.ProductsRepository", f = "ProductsRepository.kt", l = {217}, m = "getHighlightedProducts", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f51656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f51657b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f51658c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f51660e;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f51658c = obj;
            this.f51660e |= Integer.MIN_VALUE;
            return c0.this.t(null, null, this);
        }
    }

    /* JADX INFO: compiled from: ProductsRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.ProductsRepository", f = "ProductsRepository.kt", l = {196}, m = "getProducts", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f51661a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f51662b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f51663c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f51665e;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f51663c = obj;
            this.f51665e |= Integer.MIN_VALUE;
            return c0.this.z(null, null, this);
        }
    }

    /* JADX INFO: compiled from: ProductsRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.ProductsRepository", f = "ProductsRepository.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT_EXPIRED}, m = "getProductsFromSearch", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f51666a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f51667b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f51668c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f51670e;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f51668c = obj;
            this.f51670e |= Integer.MIN_VALUE;
            return c0.this.A(null, null, this);
        }
    }

    /* JADX INFO: compiled from: ProductsRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.ProductsRepository", f = "ProductsRepository.kt", l = {133, 145}, m = "loadProductSearch", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class i extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f51671a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f51672b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f51673c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f51674d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f51675e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f51677g;

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f51675e = obj;
            this.f51677g |= Integer.MIN_VALUE;
            return c0.this.E(null, 0, this);
        }
    }

    public c0(Application app2, ApiManager apiManager, ASWCriteo aswCriteo, na0.i categoriesRepository, le0.e criteoUseCase, nl.kruidvat.customer.utils.n connectivityHandler) {
        kotlin.jvm.internal.s.i(app2, "app");
        kotlin.jvm.internal.s.i(apiManager, "apiManager");
        kotlin.jvm.internal.s.i(aswCriteo, "aswCriteo");
        kotlin.jvm.internal.s.i(categoriesRepository, "categoriesRepository");
        kotlin.jvm.internal.s.i(criteoUseCase, "criteoUseCase");
        kotlin.jvm.internal.s.i(connectivityHandler, "connectivityHandler");
        this.app = app2;
        this.apiManager = apiManager;
        this.aswCriteo = aswCriteo;
        this.categoriesRepository = categoriesRepository;
        this.criteoUseCase = criteoUseCase;
        this.connectivityHandler = connectivityHandler;
        o0 o0VarA = f70.p0.a(e1.b().plus(w2.b(null, 1, null)));
        this.coroutineScope = o0VarA;
        this.isOffline = l30.n.b(new z30.a() { // from class: na0.b0
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(c0.D(this.f51572a));
            }
        });
        i70.b0<ProductSearchResult> b0VarA = r0.a(null);
        this._latestProductSearch = b0VarA;
        i70.b0<BrandCatalogResult> b0VarA2 = r0.a(null);
        this._latestCatalogBrands = b0VarA2;
        i70.b0<Category> b0VarA3 = r0.a(null);
        this._latestCategoryDetails = b0VarA3;
        this.currentSearchParams = r0.a(null);
        this.latestProductSearch = i70.i.b(b0VarA);
        this.latestCatalogBrands = i70.i.b(b0VarA2);
        this.latestCategoryDetails = i70.i.b(b0VarA3);
        f70.k.d(o0VarA, null, null, new a(null), 3, null);
    }

    private final PurchasedProductsController B() {
        return this.apiManager.getPurchasedProductsController();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean C() {
        return ((Boolean) this.isOffline.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean D(c0 c0Var) {
        return kotlin.jvm.internal.s.e(c0Var.connectivityHandler.d().getValue().getConnectionState(), "DISCONNECTED");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00bb, code lost:
    
        if (r2 == r3) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f7, code lost:
    
        if (r2 == r3) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object E(java.lang.Integer r17, int r18, kotlin.coroutines.Continuation<? super na0.ProductSearchResult> r19) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: na0.c0.E(java.lang.Integer, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final u00.c j(com.ovolab.asw.consumer2.network.model.product.ProductSearch r18, java.lang.Boolean r19, boolean r20) {
        /*
            Method dump skipped, instruction units count: 733
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: na0.c0.j(com.ovolab.asw.consumer2.network.model.product.ProductSearch, java.lang.Boolean, boolean):u00.c");
    }

    public static /* synthetic */ x0 l(c0 c0Var, SearchParams searchParams, PLPType pLPType, String str, z30.l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            searchParams = null;
        }
        return c0Var.k(searchParams, pLPType, str, lVar);
    }

    private final CatalogController n() {
        return this.apiManager.getCatalogController();
    }

    private final CategoriesController o() {
        return this.apiManager.getCategoriesController();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ComponentController q() {
        return this.apiManager.getComponentController();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ConfigurationsController r() {
        return this.apiManager.getConfigurationsController();
    }

    private final ProductController y() {
        return this.apiManager.getProductController();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object A(java.util.Collection<java.lang.String> r22, com.ovolab.asw.consumer2.network.services.FieldsRequested r23, kotlin.coroutines.Continuation<? super java.util.List<com.ovolab.asw.consumer2.network.model.product.Product>> r24) {
        /*
            r21 = this;
            r0 = r24
            boolean r1 = r0 instanceof na0.c0.h
            if (r1 == 0) goto L18
            r1 = r0
            na0.c0$h r1 = (na0.c0.h) r1
            int r2 = r1.f51670e
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L18
            int r2 = r2 - r3
            r1.f51670e = r2
            r2 = r21
        L16:
            r11 = r1
            goto L20
        L18:
            na0.c0$h r1 = new na0.c0$h
            r2 = r21
            r1.<init>(r0)
            goto L16
        L20:
            java.lang.Object r0 = r11.f51668c
            java.lang.Object r1 = q30.b.f()
            int r3 = r11.f51670e
            r4 = 1
            if (r3 == 0) goto L41
            if (r3 != r4) goto L39
            java.lang.Object r1 = r11.f51667b
            com.ovolab.asw.consumer2.network.services.FieldsRequested r1 = (com.ovolab.asw.consumer2.network.services.FieldsRequested) r1
            java.lang.Object r1 = r11.f51666a
            java.util.Collection r1 = (java.util.Collection) r1
            l30.v.b(r0)
            goto L9a
        L39:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L41:
            l30.v.b(r0)
            com.ovolab.asw.consumer2.network.network.controller.ProductController r3 = r2.y()
            r12 = r22
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            r19 = 60
            r20 = 0
            java.lang.String r13 = ":pid:"
            java.lang.String r14 = ":pid:"
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            java.lang.String r0 = kotlin.collections.u.C0(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = ":"
            r5.append(r6)
            r5.append(r0)
            java.lang.String r6 = r5.toString()
            int r0 = r22.size()
            r5 = 0
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.b.d(r5)
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.b.d(r0)
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.l.a(r22)
            r11.f51666a = r0
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.l.a(r23)
            r11.f51667b = r0
            r11.f51670e = r4
            r4 = 0
            r9 = 0
            r10 = 0
            r12 = 64
            r13 = 0
            r5 = r23
            java.lang.Object r0 = com.ovolab.asw.consumer2.network.network.controller.ProductController.search$default(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            if (r0 != r1) goto L9a
            return r1
        L9a:
            com.ovolab.asw.consumer2.network.network.ResponseApi r0 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r0
            java.lang.Object r0 = r0.getBody()
            com.ovolab.asw.consumer2.network.model.product.ProductSearch r0 = (com.ovolab.asw.consumer2.network.model.product.ProductSearch) r0
            if (r0 == 0) goto La9
            java.util.List r0 = r0.getProducts()
            return r0
        La9:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: na0.c0.A(java.util.Collection, com.ovolab.asw.consumer2.network.services.FieldsRequested, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void F(z30.l<? super SearchParams, SearchParams> update) {
        SearchParams value;
        SearchParams searchParams;
        kotlin.jvm.internal.s.i(update, "update");
        i70.b0<SearchParams> b0Var = this.currentSearchParams;
        do {
            value = b0Var.getValue();
            searchParams = value;
            if (searchParams == null) {
                searchParams = new SearchParams(null, null, null, null, 15, null);
            }
        } while (!b0Var.d(value, update.invoke(searchParams)));
    }

    public final x0<Integer, PlpProductUiModel> k(SearchParams searchParams, PLPType plpType, String currentCategoryCode, z30.l<? super String, l30.j0> onKeywordRedirectUrl) {
        kotlin.jvm.internal.s.i(plpType, "plpType");
        kotlin.jvm.internal.s.i(currentCategoryCode, "currentCategoryCode");
        kotlin.jvm.internal.s.i(onKeywordRedirectUrl, "onKeywordRedirectUrl");
        if (searchParams != null) {
            this.currentSearchParams.setValue(searchParams);
        }
        b bVar = new b(this, plpType, this.aswCriteo, currentCategoryCode, onKeywordRedirectUrl);
        this.latestPagingSource = bVar;
        return bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(java.lang.String r11, java.lang.String r12, java.util.List<java.lang.String> r13, kotlin.coroutines.Continuation<? super l30.j0> r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof na0.c0.d
            if (r0 == 0) goto L14
            r0 = r14
            na0.c0$d r0 = (na0.c0.d) r0
            int r1 = r0.f51650g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f51650g = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            na0.c0$d r0 = new na0.c0$d
            r0.<init>(r14)
            goto L12
        L1a:
            java.lang.Object r14 = r6.f51648e
            java.lang.Object r0 = q30.b.f()
            int r1 = r6.f51650g
            r2 = 1
            if (r1 == 0) goto L43
            if (r1 != r2) goto L3b
            java.lang.Object r11 = r6.f51647d
            i70.b0 r11 = (i70.b0) r11
            java.lang.Object r12 = r6.f51646c
            java.util.List r12 = (java.util.List) r12
            java.lang.Object r12 = r6.f51645b
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r12 = r6.f51644a
            java.lang.String r12 = (java.lang.String) r12
            l30.v.b(r14)
            goto L72
        L3b:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L43:
            l30.v.b(r14)
            i70.b0<na0.b> r14 = r10._latestCatalogBrands
            com.ovolab.asw.consumer2.network.network.controller.CatalogController r1 = r10.n()
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.l.a(r11)
            r6.f51644a = r3
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.l.a(r12)
            r6.f51645b = r3
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.l.a(r13)
            r6.f51646c = r3
            r6.f51647d = r14
            r6.f51650g = r2
            r4 = 0
            r7 = 4
            r8 = 0
            r2 = r11
            r3 = r12
            r5 = r13
            java.lang.Object r11 = com.ovolab.asw.consumer2.network.network.controller.CatalogController.getBrands$default(r1, r2, r3, r4, r5, r6, r7, r8)
            if (r11 != r0) goto L6f
            return r0
        L6f:
            r9 = r14
            r14 = r11
            r11 = r9
        L72:
            com.ovolab.asw.consumer2.network.network.ResponseApi r14 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r14
            java.lang.Object r12 = r14.getBody()
            com.ovolab.asw.consumer2.network.model.catalog.Brands r12 = (com.ovolab.asw.consumer2.network.model.catalog.Brands) r12
            if (r12 == 0) goto L82
            na0.b r13 = new na0.b
            r13.<init>(r12)
            goto L83
        L82:
            r13 = 0
        L83:
            r11.setValue(r13)
            l30.j0 r11 = l30.j0.f45804a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: na0.c0.m(java.lang.String, java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object p(java.lang.String r9, kotlin.coroutines.Continuation<? super l30.j0> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof na0.c0.e
            if (r0 == 0) goto L14
            r0 = r10
            na0.c0$e r0 = (na0.c0.e) r0
            int r1 = r0.f51655e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f51655e = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            na0.c0$e r0 = new na0.c0$e
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r10 = r4.f51653c
            java.lang.Object r0 = q30.b.f()
            int r1 = r4.f51655e
            r2 = 1
            if (r1 == 0) goto L3b
            if (r1 != r2) goto L33
            java.lang.Object r9 = r4.f51652b
            i70.b0 r9 = (i70.b0) r9
            java.lang.Object r0 = r4.f51651a
            java.lang.String r0 = (java.lang.String) r0
            l30.v.b(r10)
            goto L5c
        L33:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3b:
            l30.v.b(r10)
            i70.b0<com.ovolab.asw.consumer2.network.model.catalog.Category> r10 = r8._latestCategoryDetails
            com.ovolab.asw.consumer2.network.network.controller.CategoriesController r1 = r8.o()
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.l.a(r9)
            r4.f51651a = r3
            r4.f51652b = r10
            r4.f51655e = r2
            r3 = 0
            r5 = 2
            r6 = 0
            r2 = r9
            java.lang.Object r9 = com.ovolab.asw.consumer2.network.network.controller.CategoriesController.getCategoryDetails$default(r1, r2, r3, r4, r5, r6)
            if (r9 != r0) goto L59
            return r0
        L59:
            r7 = r10
            r10 = r9
            r9 = r7
        L5c:
            com.ovolab.asw.consumer2.network.network.ResponseApi r10 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r10
            java.lang.Object r10 = r10.getBody()
            r9.setValue(r10)
            l30.j0 r9 = l30.j0.f45804a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: na0.c0.p(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final i70.b0<SearchParams> s() {
        return this.currentSearchParams;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.String r13, com.ovolab.asw.consumer2.network.services.FieldsRequested r14, kotlin.coroutines.Continuation<? super java.util.List<com.ovolab.asw.consumer2.network.model.product.Product>> r15) {
        /*
            r12 = this;
            boolean r0 = r15 instanceof na0.c0.f
            if (r0 == 0) goto L14
            r0 = r15
            na0.c0$f r0 = (na0.c0.f) r0
            int r1 = r0.f51660e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f51660e = r1
        L12:
            r9 = r0
            goto L1a
        L14:
            na0.c0$f r0 = new na0.c0$f
            r0.<init>(r15)
            goto L12
        L1a:
            java.lang.Object r15 = r9.f51658c
            java.lang.Object r0 = q30.b.f()
            int r1 = r9.f51660e
            r2 = 1
            if (r1 == 0) goto L3b
            if (r1 != r2) goto L33
            java.lang.Object r13 = r9.f51657b
            com.ovolab.asw.consumer2.network.services.FieldsRequested r13 = (com.ovolab.asw.consumer2.network.services.FieldsRequested) r13
            java.lang.Object r13 = r9.f51656a
            java.lang.String r13 = (java.lang.String) r13
            l30.v.b(r15)
            goto L7a
        L33:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L3b:
            l30.v.b(r15)
            com.ovolab.asw.consumer2.network.network.controller.ProductController r1 = r12.y()
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            java.lang.String r3 = "::highlightedProducts:"
            r15.append(r3)
            r15.append(r13)
            java.lang.String r4 = r15.toString()
            r15 = 0
            java.lang.Integer r5 = kotlin.coroutines.jvm.internal.b.d(r15)
            r15 = 1000(0x3e8, float:1.401E-42)
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.b.d(r15)
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.l.a(r13)
            r9.f51656a = r13
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.l.a(r14)
            r9.f51657b = r13
            r9.f51660e = r2
            r2 = 0
            r7 = 0
            r8 = 0
            r10 = 64
            r11 = 0
            r3 = r14
            java.lang.Object r15 = com.ovolab.asw.consumer2.network.network.controller.ProductController.search$default(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            if (r15 != r0) goto L7a
            return r0
        L7a:
            com.ovolab.asw.consumer2.network.network.ResponseApi r15 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r15
            java.lang.Object r13 = r15.getBody()
            com.ovolab.asw.consumer2.network.model.product.ProductSearch r13 = (com.ovolab.asw.consumer2.network.model.product.ProductSearch) r13
            if (r13 == 0) goto L89
            java.util.List r13 = r13.getHighlightedProducts()
            return r13
        L89:
            r13 = 0
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: na0.c0.t(java.lang.String, com.ovolab.asw.consumer2.network.services.FieldsRequested, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final p0<BrandCatalogResult> u() {
        return this.latestCatalogBrands;
    }

    public final p0<Category> v() {
        return this.latestCategoryDetails;
    }

    public final p0<ProductSearchResult> w() {
        return this.latestProductSearch;
    }

    public final Object x(String str, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<Product, gk0.y<Product>>> continuation) {
        return y().getProductDetail(str, fieldsRequested, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object z(java.util.List<java.lang.String> r5, java.lang.String r6, kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, com.ovolab.asw.consumer2.network.model.product.Product>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof na0.c0.g
            if (r0 == 0) goto L13
            r0 = r7
            na0.c0$g r0 = (na0.c0.g) r0
            int r1 = r0.f51665e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51665e = r1
            goto L18
        L13:
            na0.c0$g r0 = new na0.c0$g
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f51663c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f51665e
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.f51662b
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = r0.f51661a
            java.util.List r5 = (java.util.List) r5
            l30.v.b(r7)
            goto L55
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            l30.v.b(r7)
            com.ovolab.asw.consumer2.network.network.controller.ProductController r7 = r4.y()
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r5)
            r0.f51661a = r2
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r6)
            r0.f51662b = r2
            r0.f51665e = r3
            java.lang.Object r7 = r7.getProductsDetail(r5, r6, r0)
            if (r7 != r1) goto L55
            return r1
        L55:
            com.ovolab.asw.consumer2.network.network.ResponseApi r7 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r7
            java.lang.Object r5 = r7.getBody()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: na0.c0.z(java.util.List, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
