package com.ovolab.asw.consumer2.network.services;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.order.PaymentsDetailsResponse;
import com.ovolab.asw.consumer2.network.model.order.PaymentsInfosIframe;
import com.ovolab.asw.consumer2.network.model.order.payment.PaymentDetails;
import gk0.y;
import jk0.a;
import jk0.b;
import jk0.f;
import jk0.n;
import jk0.p;
import jk0.s;
import jk0.t;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: compiled from: PaymentDetailsService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J,\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004H§@¢\u0006\u0004\b\b\u0010\tJ*\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\u0002H§@¢\u0006\u0004\b\f\u0010\rJ \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u000f\u0010\u0010J*\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0012\u0010\rJ*\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0013\u0010\rJ4\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\u00022\b\b\u0001\u0010\u0015\u001a\u00020\u0014H§@¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/PaymentDetailsService;", "", "", "userId", "", "saved", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/order/PaymentsDetailsResponse;", "getPaymentDetailsList", "(Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paymentDetailsId", "Lcom/ovolab/asw/consumer2/network/model/order/PaymentsDetailsResponse$Payment;", "getPaymentDetails", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/order/PaymentsInfosIframe;", "getPaymentInfosIframeUrl", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll30/j0;", "updatePaymentDetails", "deletePaymentDetails", "Lcom/ovolab/asw/consumer2/network/model/order/payment/PaymentDetails;", "paymentDetails", "patchPaymentDetails", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/payment/PaymentDetails;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface PaymentDetailsService {
    @b("users/{userId}/paymentdetails/{paymentDetailsId}")
    Object deletePaymentDetails(@s("userId") String str, @s("paymentDetailsId") String str2, Continuation<? super y<j0>> continuation);

    @f("users/{userId}/paymentdetails/{paymentDetailsId}")
    Object getPaymentDetails(@s("userId") String str, @s("paymentDetailsId") String str2, Continuation<? super y<PaymentsDetailsResponse.Payment>> continuation);

    @f("users/{userId}/paymentdetails")
    Object getPaymentDetailsList(@s("userId") String str, @t("saved") Boolean bool, Continuation<? super y<PaymentsDetailsResponse>> continuation);

    @f("users/{userId}/paymentdetails/getPaymentInfosIframeURL")
    Object getPaymentInfosIframeUrl(@s("userId") String str, Continuation<? super y<PaymentsInfosIframe>> continuation);

    @n("users/{userId}/paymentdetails/{paymentDetailsId}")
    Object patchPaymentDetails(@s("userId") String str, @s("paymentDetailsId") String str2, @a PaymentDetails paymentDetails, Continuation<? super y<j0>> continuation);

    @p("users/{userId}/paymentdetails/{paymentDetailsId}")
    Object updatePaymentDetails(@s("userId") String str, @s("paymentDetailsId") String str2, Continuation<? super y<j0>> continuation);
}
