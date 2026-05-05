package com.ovolab.asw.consumer2.network.services;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.CustomerInterestsSearchPage;
import com.ovolab.asw.consumer2.network.model.product.InterestType;
import com.ovolab.asw.consumer2.network.model.product.ProductInterestRelation;
import gk0.y;
import java.util.List;
import jk0.b;
import jk0.f;
import jk0.o;
import jk0.s;
import jk0.t;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: compiled from: ProductInterestsService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J:\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\n\u0010\u000bJn\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\u0014\u0010\u0015J>\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\f\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\u0017\u0010\u0018J>\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\f\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\u001a\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/ProductInterestsService;", "", "", "userId", "Lcom/ovolab/asw/consumer2/network/model/product/InterestType;", "notificationType", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fields", "Lgk0/y;", "", "getAllProductInterests", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/InterestType;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "productCode", "", "needsTotal", "", "currentPage", "pageSize", "sort", "Lcom/ovolab/asw/consumer2/network/model/product/CustomerInterestsSearchPage;", "getProductInterests", "(Ljava/lang/String;Ljava/lang/String;ZLcom/ovolab/asw/consumer2/network/model/product/InterestType;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/product/ProductInterestRelation;", "setProductInterests", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/InterestType;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll30/j0;", "deleteProductInterests", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface ProductInterestsService {
    @b("users/{userId}/productinterests")
    Object deleteProductInterests(@s("userId") String str, @t("productCode") String str2, @t("notificationType") InterestType interestType, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<j0>> continuation);

    @f("users/{userId}/productinterests/all")
    Object getAllProductInterests(@s("userId") String str, @t("notificationType") InterestType interestType, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<List<String>>> continuation);

    @f("users/{userId}/productinterests")
    Object getProductInterests(@s("userId") String str, @t("productCode") String str2, @t("needsTotal") boolean z11, @t("notificationType") InterestType interestType, @t("currentPage") Integer num, @t("pageSize") Integer num2, @t("sort") String str3, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<CustomerInterestsSearchPage>> continuation);

    @o("users/{userId}/productinterests")
    Object setProductInterests(@s("userId") String str, @t("productCode") String str2, @t("notificationType") InterestType interestType, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<ProductInterestRelation>> continuation);
}
