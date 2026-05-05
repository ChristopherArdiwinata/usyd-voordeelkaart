package com.ovolab.asw.consumer2.network.services;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryDateEstimation;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliverySlot;
import gk0.y;
import java.util.List;
import jk0.f;
import jk0.s;
import jk0.t;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: DeliveryService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J4\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0005H§@¢\u0006\u0004\b\t\u0010\nJL\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\b\u0001\u0010\u0006\u001a\u00020\u0005H§@¢\u0006\u0004\b\u000e\u0010\u000fJ\u008a\u0001\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00072\b\b\u0001\u0010\u0010\u001a\u00020\u00022\b\b\u0001\u0010\u0011\u001a\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0012\u001a\u00020\u00022\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0005H§@¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/DeliveryService;", "", "", "deliveryModeCode", "productCode", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fields", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryDateEstimation;", "getEstimatedDelivery", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "latitude", "longitude", "getStoreEstimatedDelivery", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userId", "cartId", "postalCode", "address", "storeId", "currency", "houseNumber", "lang", "", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliverySlot;", "getDeliverySlots", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface DeliveryService {

    /* JADX INFO: compiled from: DeliveryService.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class DefaultImpls {
        public static /* synthetic */ Object getDeliverySlots$default(DeliveryService deliveryService, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDeliverySlots");
            }
            if ((i11 & 16) != 0) {
                str5 = null;
            }
            if ((i11 & 32) != 0) {
                str6 = null;
            }
            if ((i11 & 64) != 0) {
                str7 = null;
            }
            if ((i11 & 128) != 0) {
                str8 = null;
            }
            if ((i11 & 256) != 0) {
                str9 = null;
            }
            return deliveryService.getDeliverySlots(str, str2, str3, str4, str5, str6, str7, str8, str9, fieldsRequested, continuation);
        }
    }

    @f("users/{userId}/carts/{cartId}/deliverymodes/{deliveryMode}/deliveryslots/{postalCode}")
    Object getDeliverySlots(@s("userId") String str, @s("cartId") String str2, @s("deliveryMode") String str3, @s("postalCode") String str4, @t("address") String str5, @t("storeId") String str6, @t("curr") String str7, @t("houseNumber") String str8, @t("lang") String str9, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<List<DeliverySlot>>> continuation);

    @f("deliverymodes/{deliveryMode}/estimation")
    Object getEstimatedDelivery(@s("deliveryMode") String str, @t("productCode") String str2, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<DeliveryDateEstimation>> continuation);

    @f("deliverymodes/{deliveryMode}/estimation/store")
    Object getStoreEstimatedDelivery(@s("deliveryMode") String str, @t("productCode") String str2, @t("latitude") Double d11, @t("longitude") Double d12, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<DeliveryDateEstimation>> continuation);
}
