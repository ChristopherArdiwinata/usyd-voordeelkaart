package ue;

import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import of.AnalyticsParams;
import of.CommonComponentParams;
import sf.CardBrand;

/* JADX INFO: renamed from: ue.d, reason: from toString */
/* JADX INFO: compiled from: CardComponentParams.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002Bq\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010)R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u001dR\u0017\u0010\r\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b3\u0010'\u001a\u0004\b4\u0010)R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b=\u0010?R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b;\u0010@\u001a\u0004\b3\u0010AR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b2\u0010B\u001a\u0004\b5\u0010CR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b7\u0010D\u001a\u0004\bE\u0010FR\u0016\u0010I\u001a\u0004\u0018\u00010G8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b0\u0010HR\u0014\u0010L\u001a\u00020J8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b&\u0010KR\u0014\u0010M\u001a\u00020\u000b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b9\u0010\u001dR\u0014\u0010P\u001a\u00020N8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b,\u0010OR\u0014\u0010Q\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b*\u0010)R\u0014\u0010T\u001a\u00020R8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b$\u0010S¨\u0006U"}, d2 = {"Lue/d;", "Lof/j;", "", "Lof/g;", "commonComponentParams", "", "isSubmitButtonVisible", "isHolderNameRequired", "", "Lsf/c;", "supportedCardBrands", "", "shopperReference", "isStorePaymentFieldVisible", "Lne/o;", "socialSecurityNumberVisibility", "Lne/i;", "kcpAuthVisibility", "Lue/m;", "installmentParams", "Lpl/g;", "addressParams", "Lue/b;", "cvcVisibility", "Lue/p;", "storedCVCVisibility", "<init>", "(Lof/g;ZZLjava/util/List;Ljava/lang/String;ZLne/o;Lne/i;Lue/m;Lpl/g;Lue/b;Lue/p;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lof/g;", "b", "Z", "q", "()Z", "c", "o", "d", "Ljava/util/List;", "n", "()Ljava/util/List;", "e", "Ljava/lang/String;", "k", "f", "p", "g", "Lne/o;", "l", "()Lne/o;", "h", "Lne/i;", "j", "()Lne/i;", "i", "Lue/m;", "()Lue/m;", "Lpl/g;", "()Lpl/g;", "Lue/b;", "()Lue/b;", "Lue/p;", "m", "()Lue/p;", "Lcom/adyen/checkout/components/core/Amount;", "()Lcom/adyen/checkout/components/core/Amount;", "amount", "Lof/b;", "()Lof/b;", "analyticsParams", "clientKey", "Lcom/adyen/checkout/core/Environment;", "()Lcom/adyen/checkout/core/Environment;", "environment", "isCreatedByDropIn", "Ljava/util/Locale;", "()Ljava/util/Locale;", "shopperLocale", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CardComponentParams implements of.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final CommonComponentParams commonComponentParams;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isSubmitButtonVisible;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isHolderNameRequired;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<CardBrand> supportedCardBrands;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final String shopperReference;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isStorePaymentFieldVisible;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final ne.o socialSecurityNumberVisibility;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final ne.i kcpAuthVisibility;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final InstallmentParams installmentParams;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final pl.g addressParams;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final b cvcVisibility;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final p storedCVCVisibility;

    public CardComponentParams(CommonComponentParams commonComponentParams, boolean z11, boolean z12, List<CardBrand> supportedCardBrands, String str, boolean z13, ne.o socialSecurityNumberVisibility, ne.i kcpAuthVisibility, InstallmentParams installmentParams, pl.g addressParams, b cvcVisibility, p storedCVCVisibility) {
        s.i(commonComponentParams, "commonComponentParams");
        s.i(supportedCardBrands, "supportedCardBrands");
        s.i(socialSecurityNumberVisibility, "socialSecurityNumberVisibility");
        s.i(kcpAuthVisibility, "kcpAuthVisibility");
        s.i(addressParams, "addressParams");
        s.i(cvcVisibility, "cvcVisibility");
        s.i(storedCVCVisibility, "storedCVCVisibility");
        this.commonComponentParams = commonComponentParams;
        this.isSubmitButtonVisible = z11;
        this.isHolderNameRequired = z12;
        this.supportedCardBrands = supportedCardBrands;
        this.shopperReference = str;
        this.isStorePaymentFieldVisible = z13;
        this.socialSecurityNumberVisibility = socialSecurityNumberVisibility;
        this.kcpAuthVisibility = kcpAuthVisibility;
        this.installmentParams = installmentParams;
        this.addressParams = addressParams;
        this.cvcVisibility = cvcVisibility;
        this.storedCVCVisibility = storedCVCVisibility;
    }

    @Override // of.j
    /* JADX INFO: renamed from: a */
    public Locale getShopperLocale() {
        return this.commonComponentParams.getShopperLocale();
    }

    @Override // of.j
    /* JADX INFO: renamed from: b */
    public AnalyticsParams getAnalyticsParams() {
        return this.commonComponentParams.getAnalyticsParams();
    }

    @Override // of.j
    /* JADX INFO: renamed from: c */
    public boolean getIsCreatedByDropIn() {
        return this.commonComponentParams.getIsCreatedByDropIn();
    }

    @Override // of.j
    /* JADX INFO: renamed from: d */
    public Environment getEnvironment() {
        return this.commonComponentParams.getEnvironment();
    }

    @Override // of.j
    /* JADX INFO: renamed from: e */
    public Amount getAmount() {
        return this.commonComponentParams.getAmount();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardComponentParams)) {
            return false;
        }
        CardComponentParams cardComponentParams = (CardComponentParams) other;
        return s.e(this.commonComponentParams, cardComponentParams.commonComponentParams) && this.isSubmitButtonVisible == cardComponentParams.isSubmitButtonVisible && this.isHolderNameRequired == cardComponentParams.isHolderNameRequired && s.e(this.supportedCardBrands, cardComponentParams.supportedCardBrands) && s.e(this.shopperReference, cardComponentParams.shopperReference) && this.isStorePaymentFieldVisible == cardComponentParams.isStorePaymentFieldVisible && this.socialSecurityNumberVisibility == cardComponentParams.socialSecurityNumberVisibility && this.kcpAuthVisibility == cardComponentParams.kcpAuthVisibility && s.e(this.installmentParams, cardComponentParams.installmentParams) && s.e(this.addressParams, cardComponentParams.addressParams) && this.cvcVisibility == cardComponentParams.cvcVisibility && this.storedCVCVisibility == cardComponentParams.storedCVCVisibility;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final pl.g getAddressParams() {
        return this.addressParams;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final b getCvcVisibility() {
        return this.cvcVisibility;
    }

    @Override // of.j
    /* JADX INFO: renamed from: h */
    public String getClientKey() {
        return this.commonComponentParams.getClientKey();
    }

    public int hashCode() {
        int iHashCode = ((((((this.commonComponentParams.hashCode() * 31) + Boolean.hashCode(this.isSubmitButtonVisible)) * 31) + Boolean.hashCode(this.isHolderNameRequired)) * 31) + this.supportedCardBrands.hashCode()) * 31;
        String str = this.shopperReference;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isStorePaymentFieldVisible)) * 31) + this.socialSecurityNumberVisibility.hashCode()) * 31) + this.kcpAuthVisibility.hashCode()) * 31;
        InstallmentParams installmentParams = this.installmentParams;
        return ((((((iHashCode2 + (installmentParams != null ? installmentParams.hashCode() : 0)) * 31) + this.addressParams.hashCode()) * 31) + this.cvcVisibility.hashCode()) * 31) + this.storedCVCVisibility.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final InstallmentParams getInstallmentParams() {
        return this.installmentParams;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final ne.i getKcpAuthVisibility() {
        return this.kcpAuthVisibility;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getShopperReference() {
        return this.shopperReference;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final ne.o getSocialSecurityNumberVisibility() {
        return this.socialSecurityNumberVisibility;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final p getStoredCVCVisibility() {
        return this.storedCVCVisibility;
    }

    public final List<CardBrand> n() {
        return this.supportedCardBrands;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final boolean getIsHolderNameRequired() {
        return this.isHolderNameRequired;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getIsStorePaymentFieldVisible() {
        return this.isStorePaymentFieldVisible;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public boolean getIsSubmitButtonVisible() {
        return this.isSubmitButtonVisible;
    }

    public String toString() {
        return "CardComponentParams(commonComponentParams=" + this.commonComponentParams + ", isSubmitButtonVisible=" + this.isSubmitButtonVisible + ", isHolderNameRequired=" + this.isHolderNameRequired + ", supportedCardBrands=" + this.supportedCardBrands + ", shopperReference=" + this.shopperReference + ", isStorePaymentFieldVisible=" + this.isStorePaymentFieldVisible + ", socialSecurityNumberVisibility=" + this.socialSecurityNumberVisibility + ", kcpAuthVisibility=" + this.kcpAuthVisibility + ", installmentParams=" + this.installmentParams + ", addressParams=" + this.addressParams + ", cvcVisibility=" + this.cvcVisibility + ", storedCVCVisibility=" + this.storedCVCVisibility + ")";
    }
}
