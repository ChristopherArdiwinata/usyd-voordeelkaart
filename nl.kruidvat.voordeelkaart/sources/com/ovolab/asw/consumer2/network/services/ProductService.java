package com.ovolab.asw.consumer2.network.services;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.PopularSearchTerm;
import com.ovolab.asw.consumer2.network.model.modiface.ModiFaceResource;
import com.ovolab.asw.consumer2.network.model.product.Autocomplete;
import com.ovolab.asw.consumer2.network.model.product.GiftWrapOptions;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.product.ProductReviewsSearchResult;
import com.ovolab.asw.consumer2.network.model.product.ProductSearch;
import com.ovolab.asw.consumer2.network.model.product.ProductsPurchased;
import com.ovolab.asw.consumer2.network.model.product.ProductsReference;
import com.ovolab.asw.consumer2.network.model.product.Review;
import com.ovolab.asw.consumer2.network.model.product.ReviewTraitsResponse;
import com.ovolab.asw.consumer2.network.model.product.Suggestions;
import com.ovolab.asw.consumer2.network.model.store.StoreStockFinder;
import com.ovolab.asw.consumer2.network.model.store.StoreStockLevel;
import gk0.y;
import java.util.List;
import java.util.Map;
import jk0.a;
import jk0.f;
import jk0.g;
import jk0.o;
import jk0.s;
import jk0.t;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import ve0.c0;

/* JADX INFO: compiled from: ProductService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001Jh\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\r\u0010\u000eJh\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u000f2\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\r\u0010\u0010JN\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u000f2\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u0011\u0010\u0012JN\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u0011\u0010\u0013JZ\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u000f2\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00160\u000b2\b\b\u0001\u0010\u0005\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0011\u0010\u0017J&\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u000b2\b\b\u0001\u0010\u0018\u001a\u00020\u0006H§@¢\u0006\u0004\b\u001b\u0010\u001cJf\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u000b2\b\b\u0001\u0010\u001d\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u000f2\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b!\u0010\"J*\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u000b2\b\b\u0001\u0010\u001d\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u000fH§@¢\u0006\u0004\b$\u0010%J*\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u000b2\b\b\u0001\u0010\u001d\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0002H§@¢\u0006\u0004\b$\u0010&J4\u0010(\u001a\b\u0012\u0004\u0012\u00020#0\u000b2\b\b\u0001\u0010'\u001a\u00020\u00022\b\b\u0001\u0010\u001d\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u000fH§@¢\u0006\u0004\b(\u0010)J6\u0010,\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020#0+0\u000b2\b\b\u0001\u0010*\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u000fH§@¢\u0006\u0004\b,\u0010%J6\u0010,\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020#0+0\u000b2\b\b\u0001\u0010*\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0002H§@¢\u0006\u0004\b,\u0010&J4\u00100\u001a\b\u0012\u0004\u0012\u00020/0\u000b2\b\b\u0001\u0010-\u001a\u00020\u00022\b\b\u0003\u0010.\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u000fH§@¢\u0006\u0004\b0\u0010)J*\u00102\u001a\b\u0012\u0004\u0012\u00020#0\u000b2\b\b\u0001\u00101\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u000fH§@¢\u0006\u0004\b2\u0010%Jp\u00108\u001a\b\u0012\u0004\u0012\u0002070\u000b2\b\b\u0001\u0010\u001d\u001a\u00020\u00022\b\b\u0001\u00103\u001a\u00020\u00022\n\b\u0001\u00104\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u000f2\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u00105\u001a\u0004\u0018\u00010\u001e2\n\b\u0001\u00106\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b8\u00109Jz\u00108\u001a\b\u0012\u0004\u0012\u0002070\u000b2\b\b\u0001\u0010\u001d\u001a\u00020\u00022\b\b\u0001\u0010;\u001a\u00020:2\b\b\u0001\u0010<\u001a\u00020:2\b\b\u0001\u0010\u0004\u001a\u00020\u000f2\n\b\u0001\u00104\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u00105\u001a\u0004\u0018\u00010\u001e2\n\b\u0001\u00106\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b8\u0010=J*\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u000b2\b\b\u0001\u0010\u001d\u001a\u00020\u00022\b\b\u0001\u0010>\u001a\u00020\u0002H§@¢\u0006\u0004\b@\u0010&JN\u0010C\u001a\b\u0012\u0004\u0012\u00020B0\u000b2\b\b\u0001\u0010A\u001a\u00020\u00022\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\u0004\u001a\u00020\u000f2\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\bC\u0010DJ,\u0010H\u001a\b\u0012\u0004\u0012\u00020G0\u000b2\b\b\u0001\u0010E\u001a\u00020\u00022\n\b\u0001\u0010F\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\bH\u0010&J6\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00160\u000b2\b\b\u0001\u0010\u001d\u001a\u00020\u00022\u0014\b\u0001\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010+H§@¢\u0006\u0004\bJ\u0010KJ \u0010M\u001a\b\u0012\u0004\u0012\u00020L0\u000b2\b\b\u0001\u0010E\u001a\u00020\u0002H§@¢\u0006\u0004\bM\u0010\u0017J \u0010P\u001a\b\u0012\u0004\u0012\u00020O0\u000b2\b\b\u0001\u0010N\u001a\u00020\u0002H§@¢\u0006\u0004\bP\u0010\u0017J*\u0010T\u001a\b\u0012\u0004\u0012\u00020S0\u000b2\b\b\u0001\u0010\u001d\u001a\u00020\u00022\b\b\u0001\u0010R\u001a\u00020QH§@¢\u0006\u0004\bT\u0010UJ \u0010W\u001a\b\u0012\u0004\u0012\u00020V0\u000b2\b\b\u0001\u0010\u001d\u001a\u00020\u0002H§@¢\u0006\u0004\bW\u0010\u0017J \u0010X\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000b2\b\b\u0001\u0010\u001d\u001a\u00020\u0002H§@¢\u0006\u0004\bX\u0010\u0017J \u0010Y\u001a\b\u0012\u0004\u0012\u00020O0\u000b2\b\b\u0001\u0010N\u001a\u00020\u0002H§@¢\u0006\u0004\bY\u0010\u0017J \u0010Z\u001a\b\u0012\u0004\u0012\u00020O0\u000b2\b\b\u0001\u0010N\u001a\u00020\u0002H§@¢\u0006\u0004\bZ\u0010\u0017J \u0010[\u001a\b\u0012\u0004\u0012\u00020O0\u000b2\b\b\u0001\u0010N\u001a\u00020\u0002H§@¢\u0006\u0004\b[\u0010\u0017J \u0010\\\u001a\b\u0012\u0004\u0012\u00020O0\u000b2\b\b\u0001\u0010N\u001a\u00020\u0002H§@¢\u0006\u0004\b\\\u0010\u0017J*\u0010^\u001a\b\u0012\u0004\u0012\u00020]0\u000b2\b\b\u0001\u0010\u001d\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u000fH§@¢\u0006\u0004\b^\u0010%J \u0010`\u001a\b\u0012\u0004\u0012\u00020_0\u000b2\b\b\u0001\u0010\u001d\u001a\u00020\u0002H§@¢\u0006\u0004\b`\u0010\u0017¨\u0006a"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/ProductService;", "", "", "categoryCode", "fields", "query", "", "currentPage", "pageSize", "sort", "storeCode", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;", "search", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchProducts", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchProductsByCategory", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/lang/Void;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "maxResults", "", "Lcom/ovolab/asw/consumer2/network/model/PopularSearchTerm;", "getPopularTerms", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "productCode", "", "needsTotal", "Lcom/ovolab/asw/consumer2/network/model/product/ProductReviewsSearchResult;", "getPaginatedReviews", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "getProductDetail", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "url", "getProductDetailFake", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "productCodes", "", "getProductsDetail", "bundleCode", "referenceType", "Lcom/ovolab/asw/consumer2/network/model/product/ProductsReference;", "getProductsByReference", "eanCode", "getProductDetailForEan", "location", "filter", "isOnlyExpress", "country", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStockFinder;", "getProductStockStores", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "latitude", "longitude", "(Ljava/lang/String;DDLcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "storeName", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStockLevel;", "getProductStocksByStore", "userId", "Lcom/ovolab/asw/consumer2/network/model/product/ProductsPurchased;", "getPurchasedProducts", "(Ljava/lang/String;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "term", "config", "Lcom/ovolab/asw/consumer2/network/model/product/Autocomplete;", "searchAutocomplete", "fieldsBody", "addProductReview", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/product/Suggestions;", "getProductsSuggestions", "reviewId", "Ll30/j0;", "reportReview", "Lve0/c0;", "body", "Lcom/ovolab/asw/consumer2/network/model/product/Review;", "postNewReview", "(Ljava/lang/String;Lve0/c0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/product/ReviewTraitsResponse;", "getReviewTraits", "isVerifiedPurchase", "addDislike", "addLike", "removeDislike", "removeLike", "Lcom/ovolab/asw/consumer2/network/model/product/GiftWrapOptions;", "getGiftWrapOptions", "Lcom/ovolab/asw/consumer2/network/model/modiface/ModiFaceResource;", "getModiFace", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface ProductService {

    /* JADX INFO: compiled from: ProductService.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class DefaultImpls {
        public static /* synthetic */ Object getProductsByReference$default(ProductService productService, String str, String str2, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getProductsByReference");
            }
            if ((i11 & 2) != 0) {
                str2 = "BUNDLE";
            }
            return productService.getProductsByReference(str, str2, fieldsRequested, continuation);
        }

        public static /* synthetic */ Object search$default(ProductService productService, String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: search");
            }
            if ((i11 & 2) != 0) {
                str2 = "BASIC";
            }
            return productService.search(str, str2, str3, num, num2, str4, str5, (Continuation<? super y<ProductSearch>>) continuation);
        }
    }

    @o("enhance-reviews/addDislike/{reviewId}")
    Object addDislike(@s("reviewId") String str, Continuation<? super y<j0>> continuation);

    @o("enhance-reviews/addLike/{reviewId}")
    Object addLike(@s("reviewId") String str, Continuation<? super y<j0>> continuation);

    @o("products/{productCode}/reviews")
    Object addProductReview(@s("productCode") String str, @a Map<String, Object> map, Continuation<? super y<Void>> continuation);

    @f("products/{productCode}/giftoptions")
    Object getGiftWrapOptions(@s("productCode") String str, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<GiftWrapOptions>> continuation);

    @f("modiface/{productCode}")
    Object getModiFace(@s("productCode") String str, Continuation<? super y<ModiFaceResource>> continuation);

    @f("products/{productCode}/paginatedReviews")
    Object getPaginatedReviews(@s("productCode") String str, @t("fields") FieldsRequested fieldsRequested, @t(encoded = true, value = "query") String str2, @t("needsTotal") Boolean bool, @t("currentPage") Integer num, @t("pageSize") Integer num2, @t("sort") String str3, Continuation<? super y<ProductReviewsSearchResult>> continuation);

    @f("search/popularTerms")
    Object getPopularTerms(@t("maxResults") int i11, Continuation<? super y<List<PopularSearchTerm>>> continuation);

    @f("products/{productCode}")
    Object getProductDetail(@s("productCode") String str, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<Product>> continuation);

    @f("products/{productCode}")
    Object getProductDetail(@s("productCode") String str, @t("fields") String str2, Continuation<? super y<Product>> continuation);

    @f
    Object getProductDetailFake(@jk0.y String str, @t("productCode") String str2, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<Product>> continuation);

    @f("products/ean/{eanCode}")
    Object getProductDetailForEan(@s("eanCode") String str, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<Product>> continuation);

    @f("products/{productCode}/stock")
    Object getProductStockStores(@s("productCode") String str, @t("latitude") double d11, @t("longitude") double d12, @t("fields") FieldsRequested fieldsRequested, @t("filter") String str2, @t("currentPage") Integer num, @t("pageSize") Integer num2, @t("isOnlyExpress") Boolean bool, @t("country") String str3, Continuation<? super y<StoreStockFinder>> continuation);

    @f("products/{productCode}/stock")
    Object getProductStockStores(@s("productCode") String str, @t("location") String str2, @t("filter") String str3, @t("fields") FieldsRequested fieldsRequested, @t("currentPage") Integer num, @t("pageSize") Integer num2, @t("isOnlyExpress") Boolean bool, @t("country") String str4, Continuation<? super y<StoreStockFinder>> continuation);

    @f("products/{productCode}/stock/{storeName}")
    Object getProductStocksByStore(@s("productCode") String str, @s("storeName") String str2, Continuation<? super y<StoreStockLevel>> continuation);

    @f("products/{bundleCode}/references")
    Object getProductsByReference(@s("bundleCode") String str, @t("referenceType") String str2, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<ProductsReference>> continuation);

    @f("products")
    Object getProductsDetail(@t("codes") String str, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<Map<String, Product>>> continuation);

    @f("products")
    Object getProductsDetail(@t("codes") String str, @t("fields") String str2, Continuation<? super y<Map<String, Product>>> continuation);

    @f("products/suggestions")
    Object getProductsSuggestions(@t("term") String str, Continuation<? super y<Suggestions>> continuation);

    @f("users/{userId}/purchasedproducts")
    Object getPurchasedProducts(@s("userId") String str, @t("currentPage") Integer num, @t("fields") FieldsRequested fieldsRequested, @t("pageSize") Integer num2, @t("sort") String str2, Continuation<? super y<ProductsPurchased>> continuation);

    @f("enhance-reviews/{productCode}/traits")
    Object getReviewTraits(@s("productCode") String str, Continuation<? super y<ReviewTraitsResponse>> continuation);

    @f("enhance-reviews/{productCode}/verified-purchase")
    Object isVerifiedPurchase(@s("productCode") String str, Continuation<? super y<Boolean>> continuation);

    @o("enhance-reviews/{productCode}/review")
    Object postNewReview(@s("productCode") String str, @a c0 c0Var, Continuation<? super y<Review>> continuation);

    @o("enhance-reviews/removeDislike/{reviewId}")
    Object removeDislike(@s("reviewId") String str, Continuation<? super y<j0>> continuation);

    @o("enhance-reviews/removeLike/{reviewId}")
    Object removeLike(@s("reviewId") String str, Continuation<? super y<j0>> continuation);

    @o("enhance-reviews/{reviewId}/report")
    Object reportReview(@s("reviewId") String str, Continuation<? super y<j0>> continuation);

    @f("search")
    Object search(@t("categoryCode") String str, @t("fields") FieldsRequested fieldsRequested, @t(encoded = true, value = "query") String str2, @t("currentPage") Integer num, @t("pageSize") Integer num2, @t("sort") String str3, @t("storeCode") String str4, Continuation<? super y<ProductSearch>> continuation);

    @f("search")
    Object search(@t("categoryCode") String str, @t("fields") String str2, @t(encoded = true, value = "query") String str3, @t("currentPage") Integer num, @t("pageSize") Integer num2, @t("sort") String str4, @t("storeCode") String str5, Continuation<? super y<ProductSearch>> continuation);

    @f("search/autocomplete/{term}")
    Object searchAutocomplete(@s("term") String str, @t("config") String str2, Continuation<? super y<Autocomplete>> continuation);

    @f("products/search")
    Object searchProducts(@t(encoded = true, value = "query") String str, @t("fields") FieldsRequested fieldsRequested, @t("currentPage") Integer num, @t("pageSize") Integer num2, @t("sort") String str2, Continuation<? super y<ProductSearch>> continuation);

    @f("products/search")
    Object searchProducts(@t(encoded = true, value = "query") String str, @t("fields") String str2, @t("currentPage") Integer num, @t("pageSize") Integer num2, @t("sort") String str3, Continuation<? super y<ProductSearch>> continuation);

    @g("products/search")
    Object searchProducts(@t("query") String str, Continuation<? super y<Void>> continuation);

    @f("products/search")
    Object searchProductsByCategory(@t("categoryCode") String str, @t("fields") FieldsRequested fieldsRequested, @t(encoded = true, value = "query") String str2, @t("currentPage") Integer num, @t("pageSize") Integer num2, @t("sort") String str3, Continuation<? super y<ProductSearch>> continuation);
}
