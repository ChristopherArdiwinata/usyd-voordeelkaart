package com.adyen.checkout.googlepay;

import com.adyen.checkout.core.exception.CancellationException;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GooglePayCancellationException.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/adyen/checkout/googlepay/GooglePayCancellationException;", "Lcom/adyen/checkout/core/exception/CancellationException;", "errorMessage", "", "(Ljava/lang/String;)V", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class GooglePayCancellationException extends CancellationException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GooglePayCancellationException(String errorMessage) {
        super(errorMessage);
        s.i(errorMessage, "errorMessage");
    }
}
