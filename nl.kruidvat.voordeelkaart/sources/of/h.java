package of;

import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: compiled from: CommonComponentParamsMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lof/h;", "", "<init>", "()V", "Ldf/i;", "checkoutConfiguration", "Ljava/util/Locale;", "deviceLocale", "Lof/k;", "dropInOverrideParams", "Lof/r;", "componentSessionParams", "Lof/i;", "a", "(Ldf/i;Ljava/util/Locale;Lof/k;Lof/r;)Lof/i;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {
    public final CommonComponentParamsMapperData a(df.i checkoutConfiguration, Locale deviceLocale, DropInOverrideParams dropInOverrideParams, SessionParams componentSessionParams) {
        Environment environment;
        String clientKey;
        Amount amount;
        SessionParams sessionParams;
        kotlin.jvm.internal.s.i(checkoutConfiguration, "checkoutConfiguration");
        kotlin.jvm.internal.s.i(deviceLocale, "deviceLocale");
        if (dropInOverrideParams != null && (sessionParams = dropInOverrideParams.getSessionParams()) != null) {
            componentSessionParams = sessionParams;
        }
        Locale shopperLocale = checkoutConfiguration.getShopperLocale();
        if (shopperLocale == null) {
            shopperLocale = componentSessionParams != null ? componentSessionParams.getShopperLocale() : null;
            if (shopperLocale == null) {
                shopperLocale = deviceLocale;
            }
        }
        if (componentSessionParams == null || (environment = componentSessionParams.getEnvironment()) == null) {
            environment = checkoutConfiguration.getEnvironment();
        }
        if (componentSessionParams == null || (clientKey = componentSessionParams.getClientKey()) == null) {
            clientKey = checkoutConfiguration.getClientKey();
        }
        AnalyticsParams analyticsParams = new AnalyticsParams(checkoutConfiguration.getAnalyticsConfiguration(), checkoutConfiguration.getClientKey());
        boolean z11 = dropInOverrideParams != null;
        if (componentSessionParams == null || (amount = componentSessionParams.getAmount()) == null) {
            Amount amount2 = dropInOverrideParams != null ? dropInOverrideParams.getAmount() : null;
            amount = amount2 == null ? checkoutConfiguration.getAmount() : amount2;
        }
        return new CommonComponentParamsMapperData(new CommonComponentParams(shopperLocale, environment, clientKey, analyticsParams, z11, amount), componentSessionParams);
    }
}
