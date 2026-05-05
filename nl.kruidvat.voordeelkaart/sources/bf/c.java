package bf;

import android.content.Context;
import com.adyen.checkout.components.core.Configuration;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.StoredPaymentMethod;
import com.adyen.checkout.core.Environment;
import com.adyen.checkout.core.exception.ComponentException;
import com.adyen.threeds2.R;
import df.i;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import of.CommonComponentParams;
import of.CommonComponentParamsMapperData;
import of.DropInOverrideParams;
import of.SessionParams;
import of.h;

/* JADX INFO: compiled from: CashAppPayComponentParamsMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JY\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ5\u0010\u001f\u001a\u0004\u0018\u00010\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001f\u0010 J#\u0010!\u001a\u00020\u001d2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b!\u0010\"JA\u0010(\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010$\u001a\u00020#2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010%\u001a\u0004\u0018\u00010\b2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b(\u0010)JA\u0010,\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010$\u001a\u00020#2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010%\u001a\u0004\u0018\u00010\b2\u0006\u0010+\u001a\u00020*2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010.¨\u0006/"}, d2 = {"Lbf/c;", "", "Lof/h;", "commonComponentParamsMapper", "<init>", "(Lof/h;)V", "Lof/g;", "commonComponentParams", "Lof/r;", "sessionParams", "Lof/k;", "dropInOverrideParams", "Lxe/c;", "cashAppPayConfiguration", "", "clientId", "scopeId", "Landroid/content/Context;", "context", "Ldf/i;", "checkoutConfiguration", "Lbf/b;", "f", "(Lof/g;Lof/r;Lof/k;Lxe/c;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Ldf/i;)Lbf/b;", "Lcom/adyen/checkout/core/Environment;", "environment", "Lxe/e;", "a", "(Lcom/adyen/checkout/core/Environment;Lxe/c;)Lxe/e;", "", "isCreatedByDropIn", "b", "(Lof/r;ZLxe/c;Landroid/content/Context;)Ljava/lang/String;", "c", "(Lof/r;Lxe/c;)Z", "Ljava/util/Locale;", "deviceLocale", "componentSessionParams", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "d", "(Ldf/i;Ljava/util/Locale;Lof/k;Lof/r;Lcom/adyen/checkout/components/core/PaymentMethod;Landroid/content/Context;)Lbf/b;", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "storedPaymentMethod", "e", "(Ldf/i;Ljava/util/Locale;Lof/k;Lof/r;Lcom/adyen/checkout/components/core/StoredPaymentMethod;Landroid/content/Context;)Lbf/b;", "Lof/h;", "cashapppay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final h commonComponentParamsMapper;

    public c(h commonComponentParamsMapper) {
        s.i(commonComponentParamsMapper, "commonComponentParamsMapper");
        this.commonComponentParamsMapper = commonComponentParamsMapper;
    }

    private final xe.e a(Environment environment, xe.c cashAppPayConfiguration) {
        return (cashAppPayConfiguration != null ? cashAppPayConfiguration.getCashAppPayEnvironment() : null) != null ? cashAppPayConfiguration.getCashAppPayEnvironment() : s.e(environment, Environment.f13461d) ? xe.e.SANDBOX : xe.e.PRODUCTION;
    }

    private final String b(SessionParams sessionParams, boolean isCreatedByDropIn, xe.c cashAppPayConfiguration, Context context) {
        String returnUrl;
        if (sessionParams != null && (returnUrl = sessionParams.getReturnUrl()) != null) {
            return returnUrl;
        }
        String returnUrl2 = cashAppPayConfiguration != null ? cashAppPayConfiguration.getReturnUrl() : null;
        if (returnUrl2 != null) {
            return returnUrl2;
        }
        String strA = xe.a.INSTANCE.a(context);
        if (isCreatedByDropIn) {
            return strA;
        }
        return null;
    }

    private final boolean c(SessionParams sessionParams, xe.c cashAppPayConfiguration) {
        Boolean enableStoreDetails;
        if (sessionParams != null && (enableStoreDetails = sessionParams.getEnableStoreDetails()) != null) {
            return enableStoreDetails.booleanValue();
        }
        Boolean showStorePaymentField = cashAppPayConfiguration != null ? cashAppPayConfiguration.getShowStorePaymentField() : null;
        if (showStorePaymentField != null) {
            return showStorePaymentField.booleanValue();
        }
        return true;
    }

    private final CashAppPayComponentParams f(CommonComponentParams commonComponentParams, SessionParams sessionParams, DropInOverrideParams dropInOverrideParams, xe.c cashAppPayConfiguration, String clientId, String scopeId, Context context, i checkoutConfiguration) {
        boolean zBooleanValue;
        Boolean storePaymentMethod;
        if (dropInOverrideParams != null) {
            zBooleanValue = dropInOverrideParams.getIsSubmitButtonVisible();
        } else {
            Boolean isSubmitButtonVisible = cashAppPayConfiguration != null ? cashAppPayConfiguration.getIsSubmitButtonVisible() : null;
            zBooleanValue = (isSubmitButtonVisible == null && (isSubmitButtonVisible = checkoutConfiguration.getIsSubmitButtonVisible()) == null) ? true : isSubmitButtonVisible.booleanValue();
        }
        return new CashAppPayComponentParams(commonComponentParams, zBooleanValue, a(commonComponentParams.getEnvironment(), cashAppPayConfiguration), b(sessionParams, commonComponentParams.getIsCreatedByDropIn(), cashAppPayConfiguration, context), c(sessionParams, cashAppPayConfiguration), (cashAppPayConfiguration == null || (storePaymentMethod = cashAppPayConfiguration.getStorePaymentMethod()) == null) ? false : storePaymentMethod.booleanValue(), clientId, scopeId);
    }

    public final CashAppPayComponentParams d(i checkoutConfiguration, Locale deviceLocale, DropInOverrideParams dropInOverrideParams, SessionParams componentSessionParams, PaymentMethod paymentMethod, Context context) {
        String clientId;
        String scopeId;
        s.i(checkoutConfiguration, "checkoutConfiguration");
        s.i(deviceLocale, "deviceLocale");
        s.i(paymentMethod, "paymentMethod");
        s.i(context, "context");
        Configuration configuration = paymentMethod.getConfiguration();
        if (configuration == null || (clientId = configuration.getClientId()) == null) {
            throw new ComponentException("Cannot launch Cash App Pay, clientId is missing in the payment method object.", null, 2, null);
        }
        Configuration configuration2 = paymentMethod.getConfiguration();
        if (configuration2 == null || (scopeId = configuration2.getScopeId()) == null) {
            throw new ComponentException("Cannot launch Cash App Pay, scopeId is missing in the payment method object.", null, 2, null);
        }
        CommonComponentParamsMapperData commonComponentParamsMapperDataA = this.commonComponentParamsMapper.a(checkoutConfiguration, deviceLocale, dropInOverrideParams, componentSessionParams);
        CashAppPayComponentParams cashAppPayComponentParamsF = f(commonComponentParamsMapperDataA.getCommonComponentParams(), commonComponentParamsMapperDataA.getSessionParams(), dropInOverrideParams, xe.d.a(checkoutConfiguration), clientId, scopeId, context, checkoutConfiguration);
        if (cashAppPayComponentParamsF.getReturnUrl() != null) {
            return cashAppPayComponentParamsF;
        }
        throw new ComponentException("Cannot launch Cash App Pay, set the returnUrl in your CashAppPayConfiguration.Builder", null, 2, null);
    }

    public final CashAppPayComponentParams e(i checkoutConfiguration, Locale deviceLocale, DropInOverrideParams dropInOverrideParams, SessionParams componentSessionParams, StoredPaymentMethod storedPaymentMethod, Context context) {
        s.i(checkoutConfiguration, "checkoutConfiguration");
        s.i(deviceLocale, "deviceLocale");
        s.i(storedPaymentMethod, "storedPaymentMethod");
        s.i(context, "context");
        CommonComponentParamsMapperData commonComponentParamsMapperDataA = this.commonComponentParamsMapper.a(checkoutConfiguration, deviceLocale, dropInOverrideParams, componentSessionParams);
        return f(commonComponentParamsMapperDataA.getCommonComponentParams(), commonComponentParamsMapperDataA.getSessionParams(), dropInOverrideParams, xe.d.a(checkoutConfiguration), null, null, context, checkoutConfiguration);
    }
}
