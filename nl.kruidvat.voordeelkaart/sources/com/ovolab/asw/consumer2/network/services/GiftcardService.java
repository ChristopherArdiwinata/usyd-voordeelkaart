package com.ovolab.asw.consumer2.network.services;

import com.adyen.checkout.components.core.paymentmethod.GiftCardPaymentMethod;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.order.EGiftCardConfigurationDetails;
import com.ovolab.asw.consumer2.network.model.order.GiftCard;
import gk0.y;
import java.util.List;
import jk0.a;
import jk0.f;
import jk0.o;
import jk0.t;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: GiftcardService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J*\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/GiftcardService;", "", "Lcom/ovolab/asw/consumer2/network/model/order/GiftCard;", GiftCardPaymentMethod.PAYMENT_METHOD_TYPE, "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fields", "Lgk0/y;", "checkBalance", "(Lcom/ovolab/asw/consumer2/network/model/order/GiftCard;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/ovolab/asw/consumer2/network/model/order/EGiftCardConfigurationDetails;", "getGiftCardsConfigurations", "(Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface GiftcardService {
    @o("giftcards")
    Object checkBalance(@a GiftCard giftCard, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<GiftCard>> continuation);

    @f("egifcards/configurations")
    Object getGiftCardsConfigurations(@t("fields") FieldsRequested fieldsRequested, Continuation<? super y<List<EGiftCardConfigurationDetails>>> continuation);
}
