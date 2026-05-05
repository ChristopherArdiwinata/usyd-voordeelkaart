package com.ovolab.asw.consumer2.network.services;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.catalog.Category;
import com.ovolab.asw.consumer2.network.model.product.Product;
import gk0.y;
import java.util.List;
import jk0.f;
import jk0.s;
import jk0.t;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: CategoriesService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J0\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\t\u0010\nJ*\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/CategoriesService;", "", "", "categoryCode", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fields", "Lgk0/y;", "", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "getProductsForCategoryCode", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/catalog/Category;", "getCategoryDetails", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface CategoriesService {
    @f("categories/{categoryCode}")
    Object getCategoryDetails(@s("categoryCode") String str, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<Category>> continuation);

    @f("categories/{categoryCode}/products")
    Object getProductsForCategoryCode(@s("categoryCode") String str, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<List<Product>>> continuation);
}
