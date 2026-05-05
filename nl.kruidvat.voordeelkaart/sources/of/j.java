package of;

import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: compiled from: ComponentParams.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lof/j;", "", "Ljava/util/Locale;", "a", "()Ljava/util/Locale;", "shopperLocale", "Lcom/adyen/checkout/core/Environment;", "d", "()Lcom/adyen/checkout/core/Environment;", "environment", "", "h", "()Ljava/lang/String;", "clientKey", "Lof/b;", "b", "()Lof/b;", "analyticsParams", "", "c", "()Z", "isCreatedByDropIn", "Lcom/adyen/checkout/components/core/Amount;", "e", "()Lcom/adyen/checkout/components/core/Amount;", "amount", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface j {
    /* JADX INFO: renamed from: a */
    Locale getShopperLocale();

    /* JADX INFO: renamed from: b */
    AnalyticsParams getAnalyticsParams();

    /* JADX INFO: renamed from: c */
    boolean getIsCreatedByDropIn();

    /* JADX INFO: renamed from: d */
    Environment getEnvironment();

    /* JADX INFO: renamed from: e */
    Amount getAmount();

    /* JADX INFO: renamed from: h */
    String getClientKey();
}
