package com.ovolab.asw.consumer2.network.services;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.ProductSearch;
import gk0.y;
import jk0.f;
import jk0.s;
import jk0.t;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PurchasedProductsService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JZ\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0007H§@¢\u0006\u0004\b\f\u0010\rJZ\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u000e2\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0007H§@¢\u0006\u0004\b\f\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/PurchasedProductsService;", "", "", "userId", "fields", "query", "sort", "", "currentPage", "pageSize", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;", "search", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface PurchasedProductsService {
    @f("users/{userId}/purchasedproducts")
    Object search(@s("userId") String str, @t("fields") FieldsRequested fieldsRequested, @t(encoded = true, value = "query") String str2, @t("sort") String str3, @t("currentPage") Integer num, @t("pageSize") Integer num2, Continuation<? super y<ProductSearch>> continuation);

    @f("users/{userId}/purchasedproducts")
    Object search(@s("userId") String str, @t("fields") String str2, @t(encoded = true, value = "query") String str3, @t("sort") String str4, @t("currentPage") Integer num, @t("pageSize") Integer num2, Continuation<? super y<ProductSearch>> continuation);

    /* JADX INFO: compiled from: PurchasedProductsService.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class DefaultImpls {
        public static /* synthetic */ Object search$default(PurchasedProductsService purchasedProductsService, String str, String str2, String str3, String str4, Integer num, Integer num2, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: search");
            }
            if ((i11 & 1) != 0) {
                str = "current";
            }
            return purchasedProductsService.search(str, str2, str3, str4, num, num2, (Continuation<? super y<ProductSearch>>) continuation);
        }

        public static /* synthetic */ Object search$default(PurchasedProductsService purchasedProductsService, String str, FieldsRequested fieldsRequested, String str2, String str3, Integer num, Integer num2, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: search");
            }
            if ((i11 & 1) != 0) {
                str = "current";
            }
            return purchasedProductsService.search(str, fieldsRequested, str2, str3, num, num2, (Continuation<? super y<ProductSearch>>) continuation);
        }
    }
}
