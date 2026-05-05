package kg;

import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: renamed from: kg.j, reason: from toString */
/* JADX INFO: compiled from: GiftCardPaymentMethodModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0080\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0010J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001e\u001a\u0004\b \u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b\u001d\u0010%¨\u0006&"}, d2 = {"Lkg/j;", "Lkg/m;", "", "imageId", "lastFour", "Lcom/adyen/checkout/components/core/Amount;", "amount", "transactionLimit", "Ljava/util/Locale;", "shopperLocale", "Lcom/adyen/checkout/core/Environment;", "environment", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/adyen/checkout/components/core/Amount;Lcom/adyen/checkout/components/core/Amount;Ljava/util/Locale;Lcom/adyen/checkout/core/Environment;)V", "", "a", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "e", "c", "Lcom/adyen/checkout/components/core/Amount;", "()Lcom/adyen/checkout/components/core/Amount;", "g", "Ljava/util/Locale;", "f", "()Ljava/util/Locale;", "Lcom/adyen/checkout/core/Environment;", "()Lcom/adyen/checkout/core/Environment;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GiftCardPaymentMethodModel implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String imageId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String lastFour;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Amount amount;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final Amount transactionLimit;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final Locale shopperLocale;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final Environment environment;

    public GiftCardPaymentMethodModel(String imageId, String lastFour, Amount amount, Amount amount2, Locale locale, Environment environment) {
        kotlin.jvm.internal.s.i(imageId, "imageId");
        kotlin.jvm.internal.s.i(lastFour, "lastFour");
        kotlin.jvm.internal.s.i(environment, "environment");
        this.imageId = imageId;
        this.lastFour = lastFour;
        this.amount = amount;
        this.transactionLimit = amount2;
        this.shopperLocale = locale;
        this.environment = environment;
    }

    @Override // kg.m
    public int a() {
        return 4;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Amount getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Environment getEnvironment() {
        return this.environment;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getLastFour() {
        return this.lastFour;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GiftCardPaymentMethodModel)) {
            return false;
        }
        GiftCardPaymentMethodModel giftCardPaymentMethodModel = (GiftCardPaymentMethodModel) other;
        return kotlin.jvm.internal.s.e(this.imageId, giftCardPaymentMethodModel.imageId) && kotlin.jvm.internal.s.e(this.lastFour, giftCardPaymentMethodModel.lastFour) && kotlin.jvm.internal.s.e(this.amount, giftCardPaymentMethodModel.amount) && kotlin.jvm.internal.s.e(this.transactionLimit, giftCardPaymentMethodModel.transactionLimit) && kotlin.jvm.internal.s.e(this.shopperLocale, giftCardPaymentMethodModel.shopperLocale) && kotlin.jvm.internal.s.e(this.environment, giftCardPaymentMethodModel.environment);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Locale getShopperLocale() {
        return this.shopperLocale;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Amount getTransactionLimit() {
        return this.transactionLimit;
    }

    public int hashCode() {
        int iHashCode = ((this.imageId.hashCode() * 31) + this.lastFour.hashCode()) * 31;
        Amount amount = this.amount;
        int iHashCode2 = (iHashCode + (amount == null ? 0 : amount.hashCode())) * 31;
        Amount amount2 = this.transactionLimit;
        int iHashCode3 = (iHashCode2 + (amount2 == null ? 0 : amount2.hashCode())) * 31;
        Locale locale = this.shopperLocale;
        return ((iHashCode3 + (locale != null ? locale.hashCode() : 0)) * 31) + this.environment.hashCode();
    }

    public String toString() {
        return "GiftCardPaymentMethodModel(imageId=" + this.imageId + ", lastFour=" + this.lastFour + ", amount=" + this.amount + ", transactionLimit=" + this.transactionLimit + ", shopperLocale=" + this.shopperLocale + ", environment=" + this.environment + ")";
    }
}
