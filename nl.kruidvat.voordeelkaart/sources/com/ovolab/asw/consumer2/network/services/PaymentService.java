package com.ovolab.asw.consumer2.network.services;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.payment.KlarnaPaymentSession;
import gk0.y;
import jk0.o;
import jk0.s;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PaymentService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J4\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0002H§@¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/PaymentService;", "", "", "cartId", "paymentMode", "userId", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/payment/KlarnaPaymentSession;", "setPaymentSession", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface PaymentService {
    @o("users/{userId}/carts/{cartId}/payment/{paymentMode}/session")
    Object setPaymentSession(@s("cartId") String str, @s("paymentMode") String str2, @s("userId") String str3, Continuation<? super y<KlarnaPaymentSession>> continuation);
}
