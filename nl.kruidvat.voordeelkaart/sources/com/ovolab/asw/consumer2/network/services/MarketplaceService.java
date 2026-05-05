package com.ovolab.asw.consumer2.network.services;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.store.MarketShopDetail;
import com.ovolab.asw.consumer2.network.model.store.MarketShopEvaluations;
import gk0.y;
import jk0.f;
import jk0.s;
import jk0.t;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MarketplaceService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J*\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\b\u0010\tJ>\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u000b\u001a\u00020\n2\b\b\u0003\u0010\f\u001a\u00020\n2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/MarketplaceService;", "", "", "shopCode", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fields", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/store/MarketShopDetail;", "getShopDetail", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "pageSize", "currentPage", "Lcom/ovolab/asw/consumer2/network/model/store/MarketShopEvaluations;", "getShopEvaluations", "(Ljava/lang/String;IILcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface MarketplaceService {

    /* JADX INFO: compiled from: MarketplaceService.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class DefaultImpls {
        public static /* synthetic */ Object getShopEvaluations$default(MarketplaceService marketplaceService, String str, int i11, int i12, FieldsRequested fieldsRequested, Continuation continuation, int i13, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getShopEvaluations");
            }
            if ((i13 & 2) != 0) {
                i11 = 20;
            }
            int i14 = i11;
            if ((i13 & 4) != 0) {
                i12 = 1;
            }
            return marketplaceService.getShopEvaluations(str, i14, i12, fieldsRequested, continuation);
        }
    }

    @f("shops/{shopCode}")
    Object getShopDetail(@s("shopCode") String str, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<MarketShopDetail>> continuation);

    @f("shops/{shopCode}/evaluations")
    Object getShopEvaluations(@s("shopCode") String str, @t("pageSize") int i11, @t("currentPage") int i12, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<MarketShopEvaluations>> continuation);
}
