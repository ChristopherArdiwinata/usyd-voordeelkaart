package com.adyen.checkout.card.internal.data.model;

import com.adyen.checkout.card.internal.data.model.Brand;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import sf.CardBrand;

/* JADX INFO: renamed from: com.adyen.checkout.card.internal.data.model.a, reason: from toString */
/* JADX INFO: compiled from: DetectedCardType.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b \u0010\u001fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001c\u0010#R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b!\u0010#R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b&\u0010\u001fR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b%\u0010)R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u001e\u0010*\u001a\u0004\b'\u0010\u0013R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b&\u0010*\u001a\u0004\b$\u0010\u0013¨\u0006+"}, d2 = {"Lcom/adyen/checkout/card/internal/data/model/a;", "", "Lsf/c;", "cardBrand", "", "isReliable", "enableLuhnCheck", "Lcom/adyen/checkout/card/internal/data/model/Brand$d;", "cvcPolicy", "expiryDatePolicy", "isSupported", "", "panLength", "", "paymentMethodVariant", "localizedBrand", "<init>", "(Lsf/c;ZZLcom/adyen/checkout/card/internal/data/model/Brand$d;Lcom/adyen/checkout/card/internal/data/model/Brand$d;ZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lsf/c;", "()Lsf/c;", "b", "Z", "h", "()Z", "c", "d", "Lcom/adyen/checkout/card/internal/data/model/Brand$d;", "()Lcom/adyen/checkout/card/internal/data/model/Brand$d;", "e", "f", "i", "g", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "Ljava/lang/String;", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class DetectedCardType {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final CardBrand cardBrand;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isReliable;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean enableLuhnCheck;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final Brand.d cvcPolicy;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final Brand.d expiryDatePolicy;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isSupported;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer panLength;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final String paymentMethodVariant;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final String localizedBrand;

    public DetectedCardType(CardBrand cardBrand, boolean z11, boolean z12, Brand.d cvcPolicy, Brand.d expiryDatePolicy, boolean z13, Integer num, String str, String str2) {
        s.i(cardBrand, "cardBrand");
        s.i(cvcPolicy, "cvcPolicy");
        s.i(expiryDatePolicy, "expiryDatePolicy");
        this.cardBrand = cardBrand;
        this.isReliable = z11;
        this.enableLuhnCheck = z12;
        this.cvcPolicy = cvcPolicy;
        this.expiryDatePolicy = expiryDatePolicy;
        this.isSupported = z13;
        this.panLength = num;
        this.paymentMethodVariant = str;
        this.localizedBrand = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final CardBrand getCardBrand() {
        return this.cardBrand;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Brand.d getCvcPolicy() {
        return this.cvcPolicy;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getEnableLuhnCheck() {
        return this.enableLuhnCheck;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Brand.d getExpiryDatePolicy() {
        return this.expiryDatePolicy;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getLocalizedBrand() {
        return this.localizedBrand;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetectedCardType)) {
            return false;
        }
        DetectedCardType detectedCardType = (DetectedCardType) other;
        return s.e(this.cardBrand, detectedCardType.cardBrand) && this.isReliable == detectedCardType.isReliable && this.enableLuhnCheck == detectedCardType.enableLuhnCheck && this.cvcPolicy == detectedCardType.cvcPolicy && this.expiryDatePolicy == detectedCardType.expiryDatePolicy && this.isSupported == detectedCardType.isSupported && s.e(this.panLength, detectedCardType.panLength) && s.e(this.paymentMethodVariant, detectedCardType.paymentMethodVariant) && s.e(this.localizedBrand, detectedCardType.localizedBrand);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Integer getPanLength() {
        return this.panLength;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getPaymentMethodVariant() {
        return this.paymentMethodVariant;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsReliable() {
        return this.isReliable;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.cardBrand.hashCode() * 31) + Boolean.hashCode(this.isReliable)) * 31) + Boolean.hashCode(this.enableLuhnCheck)) * 31) + this.cvcPolicy.hashCode()) * 31) + this.expiryDatePolicy.hashCode()) * 31) + Boolean.hashCode(this.isSupported)) * 31;
        Integer num = this.panLength;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.paymentMethodVariant;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.localizedBrand;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getIsSupported() {
        return this.isSupported;
    }

    public String toString() {
        return "DetectedCardType(cardBrand=" + this.cardBrand + ", isReliable=" + this.isReliable + ", enableLuhnCheck=" + this.enableLuhnCheck + ", cvcPolicy=" + this.cvcPolicy + ", expiryDatePolicy=" + this.expiryDatePolicy + ", isSupported=" + this.isSupported + ", panLength=" + this.panLength + ", paymentMethodVariant=" + this.paymentMethodVariant + ", localizedBrand=" + this.localizedBrand + ")";
    }
}
