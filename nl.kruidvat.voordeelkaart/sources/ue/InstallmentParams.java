package ue;

import com.adyen.checkout.components.core.Amount;
import com.adyen.threeds2.R;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import ue.l;

/* JADX INFO: renamed from: ue.m, reason: from toString */
/* JADX INFO: compiled from: InstallmentParams.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b\u0018\u0010 R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&¨\u0006'"}, d2 = {"Lue/m;", "", "Lue/l$b;", "defaultOptions", "", "Lue/l$a;", "cardBasedOptions", "Lcom/adyen/checkout/components/core/Amount;", "amount", "Ljava/util/Locale;", "shopperLocale", "", "showInstallmentAmount", "<init>", "(Lue/l$b;Ljava/util/List;Lcom/adyen/checkout/components/core/Amount;Ljava/util/Locale;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lue/l$b;", "c", "()Lue/l$b;", "b", "Ljava/util/List;", "()Ljava/util/List;", "Lcom/adyen/checkout/components/core/Amount;", "()Lcom/adyen/checkout/components/core/Amount;", "d", "Ljava/util/Locale;", "()Ljava/util/Locale;", "e", "Z", "()Z", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class InstallmentParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final l.DefaultInstallmentOptions defaultOptions;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<l.CardBasedInstallmentOptions> cardBasedOptions;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Amount amount;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final Locale shopperLocale;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showInstallmentAmount;

    public InstallmentParams(l.DefaultInstallmentOptions defaultInstallmentOptions, List<l.CardBasedInstallmentOptions> cardBasedOptions, Amount amount, Locale shopperLocale, boolean z11) {
        s.i(cardBasedOptions, "cardBasedOptions");
        s.i(shopperLocale, "shopperLocale");
        this.defaultOptions = defaultInstallmentOptions;
        this.cardBasedOptions = cardBasedOptions;
        this.amount = amount;
        this.shopperLocale = shopperLocale;
        this.showInstallmentAmount = z11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Amount getAmount() {
        return this.amount;
    }

    public final List<l.CardBasedInstallmentOptions> b() {
        return this.cardBasedOptions;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final l.DefaultInstallmentOptions getDefaultOptions() {
        return this.defaultOptions;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Locale getShopperLocale() {
        return this.shopperLocale;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getShowInstallmentAmount() {
        return this.showInstallmentAmount;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstallmentParams)) {
            return false;
        }
        InstallmentParams installmentParams = (InstallmentParams) other;
        return s.e(this.defaultOptions, installmentParams.defaultOptions) && s.e(this.cardBasedOptions, installmentParams.cardBasedOptions) && s.e(this.amount, installmentParams.amount) && s.e(this.shopperLocale, installmentParams.shopperLocale) && this.showInstallmentAmount == installmentParams.showInstallmentAmount;
    }

    public int hashCode() {
        l.DefaultInstallmentOptions defaultInstallmentOptions = this.defaultOptions;
        int iHashCode = (((defaultInstallmentOptions == null ? 0 : defaultInstallmentOptions.hashCode()) * 31) + this.cardBasedOptions.hashCode()) * 31;
        Amount amount = this.amount;
        return ((((iHashCode + (amount != null ? amount.hashCode() : 0)) * 31) + this.shopperLocale.hashCode()) * 31) + Boolean.hashCode(this.showInstallmentAmount);
    }

    public String toString() {
        return "InstallmentParams(defaultOptions=" + this.defaultOptions + ", cardBasedOptions=" + this.cardBasedOptions + ", amount=" + this.amount + ", shopperLocale=" + this.shopperLocale + ", showInstallmentAmount=" + this.showInstallmentAmount + ")";
    }
}
