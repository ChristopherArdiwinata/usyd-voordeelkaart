package kg;

import android.os.Bundle;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r0;
import of.AnalyticsParams;
import of.SessionParams;

/* JADX INFO: compiled from: DropInParamsMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lkg/e;", "", "<init>", "()V", "Leg/e;", "dropInConfiguration", "Lof/r;", "sessionParams", "", "a", "(Leg/e;Lof/r;)Ljava/lang/Boolean;", "Ldf/i;", "checkoutConfiguration", "Ljava/util/Locale;", "deviceLocale", "Lkg/d;", "c", "(Ldf/i;Ljava/util/Locale;Lof/r;)Lkg/d;", "b", "(Ldf/i;Lof/r;)Ljava/util/Locale;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {
    private final Boolean a(eg.e dropInConfiguration, SessionParams sessionParams) {
        Boolean showRemovePaymentMethodButton;
        if (sessionParams != null && (showRemovePaymentMethodButton = sessionParams.getShowRemovePaymentMethodButton()) != null) {
            return showRemovePaymentMethodButton;
        }
        if (dropInConfiguration != null) {
            return dropInConfiguration.getIsRemovingStoredPaymentMethodsEnabled();
        }
        return null;
    }

    public final Locale b(df.i checkoutConfiguration, SessionParams sessionParams) {
        kotlin.jvm.internal.s.i(checkoutConfiguration, "checkoutConfiguration");
        Locale shopperLocale = checkoutConfiguration.getShopperLocale();
        if (shopperLocale != null) {
            return shopperLocale;
        }
        if (sessionParams != null) {
            return sessionParams.getShopperLocale();
        }
        return null;
    }

    public final DropInParams c(df.i checkoutConfiguration, Locale deviceLocale, SessionParams sessionParams) {
        Environment environment;
        String clientKey;
        Amount amount;
        Boolean skipListWhenSinglePaymentMethod;
        Boolean showPreselectedStoredPaymentMethod;
        kotlin.jvm.internal.s.i(checkoutConfiguration, "checkoutConfiguration");
        kotlin.jvm.internal.s.i(deviceLocale, "deviceLocale");
        eg.e eVarA = eg.f.a(checkoutConfiguration);
        Locale localeB = b(checkoutConfiguration, sessionParams);
        if (localeB == null) {
            localeB = deviceLocale;
        }
        if (sessionParams == null || (environment = sessionParams.getEnvironment()) == null) {
            environment = checkoutConfiguration.getEnvironment();
        }
        Environment environment2 = environment;
        if (sessionParams == null || (clientKey = sessionParams.getClientKey()) == null) {
            clientKey = checkoutConfiguration.getClientKey();
        }
        String str = clientKey;
        AnalyticsParams analyticsParams = new AnalyticsParams(checkoutConfiguration.getAnalyticsConfiguration(), checkoutConfiguration.getClientKey());
        if (sessionParams == null || (amount = sessionParams.getAmount()) == null) {
            amount = checkoutConfiguration.getAmount();
        }
        Amount amount2 = amount;
        boolean zBooleanValue = (eVarA == null || (showPreselectedStoredPaymentMethod = eVarA.getShowPreselectedStoredPaymentMethod()) == null) ? true : showPreselectedStoredPaymentMethod.booleanValue();
        boolean zBooleanValue2 = (eVarA == null || (skipListWhenSinglePaymentMethod = eVarA.getSkipListWhenSinglePaymentMethod()) == null) ? false : skipListWhenSinglePaymentMethod.booleanValue();
        Boolean boolA = a(eVarA, sessionParams);
        boolean zBooleanValue3 = boolA != null ? boolA.booleanValue() : false;
        Bundle additionalDataForDropInService = eVarA != null ? eVarA.getAdditionalDataForDropInService() : null;
        Map mapK = eVarA != null ? eVarA.k() : null;
        if (mapK == null) {
            mapK = r0.i();
        }
        return new DropInParams(localeB, environment2, str, analyticsParams, amount2, zBooleanValue, zBooleanValue2, zBooleanValue3, additionalDataForDropInService, mapK);
    }
}
