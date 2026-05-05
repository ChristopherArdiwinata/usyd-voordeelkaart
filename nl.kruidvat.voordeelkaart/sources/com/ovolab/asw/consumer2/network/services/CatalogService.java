package com.ovolab.asw.consumer2.network.services;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.catalog.BrandData;
import com.ovolab.asw.consumer2.network.model.catalog.Brands;
import com.ovolab.asw.consumer2.network.model.catalog.CategoryHierarchy;
import com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy;
import com.ovolab.asw.consumer2.network.model.navigation.NavigationTab;
import gk0.y;
import java.util.LinkedHashMap;
import java.util.List;
import jk0.f;
import jk0.s;
import jk0.t;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: CatalogService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JH\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\f\u0010\rJ4\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\u000f\u0010\u0010J\"\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\n2\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u0013\u0010\u0014J@\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\n2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u00062\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u0013\u0010\u0015JP\u0010\u001a\u001a8\u00124\u00122\u0012\u0004\u0012\u00020\u0002\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u00170\u0016j\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u0017`\u00190\n2\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\u001a\u0010\u001bJZ\u0010\u001d\u001a8\u00124\u00122\u0012\u0004\u0012\u00020\u0002\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u00170\u0016j\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u0017`\u00190\n2\b\b\u0001\u0010\u001c\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\u001d\u0010\u001eJ&\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u00170\n2\b\b\u0001\u0010\u001f\u001a\u00020\u0002H§@¢\u0006\u0004\b!\u0010\u0014¨\u0006\""}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/CatalogService;", "", "", "catalogId", "catalogVersion", "rootCatalogCategoryId", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fields", "Lcom/ovolab/asw/consumer2/network/services/Mode;", "mode", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/catalog/CategoryHierarchy;", "getCatalogs", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lcom/ovolab/asw/consumer2/network/services/Mode;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "getCatalogCategory", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lcom/ovolab/asw/consumer2/network/services/Mode;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "brandCodes", "Lcom/ovolab/asw/consumer2/network/model/catalog/Brands;", "getBrands", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/LinkedHashMap;", "", "Lcom/ovolab/asw/consumer2/network/model/catalog/BrandData;", "Lkotlin/collections/LinkedHashMap;", "getBrandsList", "(Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "categoryId", "getBrandListFromCategoryId", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "url", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationTab;", "getCategoriesFromUrl", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface CatalogService {
    @f("categories/{categoryId}/map")
    Object getBrandListFromCategoryId(@s("categoryId") String str, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<LinkedHashMap<String, List<BrandData>>>> continuation);

    @f("catalogs/{catalogId}/{catalogVersionId}/brands")
    Object getBrands(@s("catalogId") String str, @s("catalogVersionId") String str2, @t("fields") FieldsRequested fieldsRequested, @t("codes") String str3, Continuation<? super y<Brands>> continuation);

    @f("catalogs/brands")
    Object getBrands(@t("codes") String str, Continuation<? super y<Brands>> continuation);

    @f("categories/brandRoot/map")
    Object getBrandsList(@t("fields") FieldsRequested fieldsRequested, Continuation<? super y<LinkedHashMap<String, List<BrandData>>>> continuation);

    @f("catalogs/categories/{rootCatalogCategoryId}")
    Object getCatalogCategory(@s("rootCatalogCategoryId") String str, @t("fields") FieldsRequested fieldsRequested, @t("mode") Mode mode, Continuation<? super y<NavigationCategoryHierarchy>> continuation);

    @f("catalogs/{catalogId}/{catalogVersionId}/categories/{rootCatalogCategoryId}")
    Object getCatalogs(@s("catalogId") String str, @s("catalogVersionId") String str2, @s("rootCatalogCategoryId") String str3, @t("fields") FieldsRequested fieldsRequested, @t("mode") Mode mode, Continuation<? super y<CategoryHierarchy>> continuation);

    @f
    Object getCategoriesFromUrl(@jk0.y String str, Continuation<? super y<List<NavigationTab>>> continuation);
}
