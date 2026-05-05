package com.adyen.checkout.components.core.paymentmethod;

import com.adyen.checkout.components.core.action.Action;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.core.internal.data.model.b;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.e;
import org.json.JSONObject;

/* JADX INFO: compiled from: PaymentMethodDetails.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\b&\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\n\u001a\u0004\u0018\u00010\u00048&@&X§\u000e¢\u0006\u0012\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\r\u001a\u0004\u0018\u00010\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u0006\"\u0004\b\u000f\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/adyen/checkout/components/core/paymentmethod/PaymentMethodDetails;", "Lcom/adyen/checkout/core/internal/data/model/b;", "<init>", "()V", "", "getCheckoutAttemptId", "()Ljava/lang/String;", "setCheckoutAttemptId", "(Ljava/lang/String;)V", "getCheckoutAttemptId$annotations", PaymentMethodDetails.CHECKOUT_ATTEMPT_ID, "getType", "setType", "type", "getSdkData", "setSdkData", PaymentMethodDetails.SDK_DATA, "Companion", "b", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class PaymentMethodDetails extends b {
    public static final String CHECKOUT_ATTEMPT_ID = "checkoutAttemptId";
    public static final String SDK_DATA = "sdkData";
    public static final String TYPE = "type";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final b.a<PaymentMethodDetails> SERIALIZER = new a();

    /* JADX INFO: compiled from: PaymentMethodDetails.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/adyen/checkout/components/core/paymentmethod/PaymentMethodDetails$a", "Lcom/adyen/checkout/core/internal/data/model/b$a;", "Lcom/adyen/checkout/components/core/paymentmethod/PaymentMethodDetails;", "modelObject", "Lorg/json/JSONObject;", "d", "(Lcom/adyen/checkout/components/core/paymentmethod/PaymentMethodDetails;)Lorg/json/JSONObject;", "jsonObject", "c", "(Lorg/json/JSONObject;)Lcom/adyen/checkout/components/core/paymentmethod/PaymentMethodDetails;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements b.a<PaymentMethodDetails> {
        a() {
        }

        @Override // com.adyen.checkout.core.internal.data.model.b.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public PaymentMethodDetails b(JSONObject jsonObject) {
            s.i(jsonObject, "jsonObject");
            String strE = com.adyen.checkout.core.internal.data.model.a.e(jsonObject, "type");
            if (strE == null || strE.length() == 0) {
                throw new CheckoutException("PaymentMethod type not found", null, 2, null);
            }
            return (PaymentMethodDetails) PaymentMethodDetails.INSTANCE.a(strE).b(jsonObject);
        }

        @Override // com.adyen.checkout.core.internal.data.model.b.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public JSONObject a(PaymentMethodDetails modelObject) {
            s.i(modelObject, "modelObject");
            String type = modelObject.getType();
            if (type == null || type.length() == 0) {
                throw new CheckoutException("PaymentMethod type not found", null, 2, null);
            }
            return PaymentMethodDetails.INSTANCE.a(type).a(modelObject);
        }
    }

    /* JADX INFO: renamed from: com.adyen.checkout.components.core.paymentmethod.PaymentMethodDetails$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PaymentMethodDetails.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/adyen/checkout/components/core/paymentmethod/PaymentMethodDetails$b;", "", "<init>", "()V", "", Action.PAYMENT_METHOD_TYPE, "Lcom/adyen/checkout/core/internal/data/model/b$a;", "Lcom/adyen/checkout/components/core/paymentmethod/PaymentMethodDetails;", "a", "(Ljava/lang/String;)Lcom/adyen/checkout/core/internal/data/model/b$a;", "CHECKOUT_ATTEMPT_ID", "Ljava/lang/String;", "SDK_DATA", "SERIALIZER", "Lcom/adyen/checkout/core/internal/data/model/b$a;", "TYPE", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:138:0x01d2  */
        /* JADX WARN: Removed duplicated region for block: B:141:0x01dd  */
        /* JADX WARN: Removed duplicated region for block: B:142:0x01e0  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0078  */
        /* JADX WARN: Removed duplicated region for block: B:96:0x014c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.adyen.checkout.core.internal.data.model.b.a<com.adyen.checkout.components.core.paymentmethod.PaymentMethodDetails> a(java.lang.String r2) {
            /*
                Method dump skipped, instruction units count: 638
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.adyen.checkout.components.core.paymentmethod.PaymentMethodDetails.Companion.a(java.lang.String):com.adyen.checkout.core.internal.data.model.b$a");
        }

        private Companion() {
        }
    }

    public abstract String getCheckoutAttemptId();

    public abstract String getSdkData();

    public abstract String getType();

    public abstract void setCheckoutAttemptId(String str);

    public abstract void setSdkData(String str);

    public abstract void setType(String str);

    @e
    public static /* synthetic */ void getCheckoutAttemptId$annotations() {
    }
}
