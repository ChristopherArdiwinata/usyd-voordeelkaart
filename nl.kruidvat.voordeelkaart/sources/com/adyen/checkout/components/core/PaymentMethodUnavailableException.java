package com.adyen.checkout.components.core;

import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PaymentMethodUnavailableException.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/adyen/checkout/components/core/PaymentMethodUnavailableException;", "Lcom/adyen/checkout/core/exception/CheckoutException;", "message", "", "cause", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class PaymentMethodUnavailableException extends CheckoutException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentMethodUnavailableException(String message, Throwable th2) {
        super(message, th2);
        s.i(message, "message");
    }
}
