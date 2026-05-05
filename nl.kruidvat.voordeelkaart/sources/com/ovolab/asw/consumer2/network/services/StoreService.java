package com.ovolab.asw.consumer2.network.services;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.store.StoreStock;
import com.ovolab.asw.consumer2.network.model.store.StoreStockFinder;
import com.ovolab.asw.consumer2.network.model.store.StoreStockList;
import gk0.y;
import java.util.List;
import jk0.f;
import jk0.s;
import jk0.t;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: StoreService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J¢\u0001\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00062\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u000eH§@¢\u0006\u0004\b\u0015\u0010\u0016J¸\u0001\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u00042\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u0018\u001a\u00020\u00042\b\b\u0001\u0010\u0019\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00062\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u000eH§@¢\u0006\u0004\b\u0015\u0010\u001aJ*\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00132\b\b\u0001\u0010\u001b\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\u001d\u0010\u001eJ&\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u001f0\u00132\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b \u0010!J*\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u00132\b\b\u0001\u0010\"\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b$\u0010\u001eJ*\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00132\b\b\u0001\u0010%\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b&\u0010\u001eJ0\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u001f0\u00132\b\b\u0001\u0010'\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b(\u0010\u001e¨\u0006)"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/StoreService;", "", "", "query", "", "radius", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fields", "", "currentPage", "pageSize", "sort", "features", "country", "", "pickupAvailable", "pickup24Available", "posType", "onlyOpen", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStockFinder;", "getStores", "(Ljava/lang/String;Ljava/lang/Double;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "accuracy", "latitude", "longitude", "(Ljava/lang/Double;Ljava/lang/Double;DDLcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "countryIso", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStockList;", "getStoresByCountry", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getProvinces", "(Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "storeId", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "getStoreDetail", "townName", "getStoresByTown", "provinceName", "getTownsByProvince", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface StoreService {
    @f("stores/provinces")
    Object getProvinces(@t("fields") FieldsRequested fieldsRequested, Continuation<? super y<List<String>>> continuation);

    @f("stores/{storeId}")
    Object getStoreDetail(@s("storeId") String str, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<StoreStock>> continuation);

    @f("stores")
    Object getStores(@t("accuracy") Double d11, @t("radius") Double d12, @t("latitude") double d13, @t("longitude") double d14, @t("fields") FieldsRequested fieldsRequested, @t("currentPage") Integer num, @t("pageSize") Integer num2, @t("sort") String str, @t("features") String str2, @t("country") String str3, @t("pickupAvailable") Boolean bool, @t("pickup24Available") Boolean bool2, @t("posType") String str4, @t("onlyOpen") Boolean bool3, Continuation<? super y<StoreStockFinder>> continuation);

    @f("stores")
    Object getStores(@t("query") String str, @t("radius") Double d11, @t("fields") FieldsRequested fieldsRequested, @t("currentPage") Integer num, @t("pageSize") Integer num2, @t("sort") String str2, @t("features") String str3, @t("country") String str4, @t("pickupAvailable") Boolean bool, @t("pickup24Available") Boolean bool2, @t("posType") String str5, @t("onlyOpen") Boolean bool3, Continuation<? super y<StoreStockFinder>> continuation);

    @f("stores/country/{countryIso}")
    Object getStoresByCountry(@s("countryIso") String str, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<StoreStockList>> continuation);

    @f("stores/town/{townName}")
    Object getStoresByTown(@s("townName") String str, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<StoreStockList>> continuation);

    @f("stores/province/{provinceName}/towns")
    Object getTownsByProvince(@s("provinceName") String str, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<List<String>>> continuation);
}
