package ue;

import com.adyen.checkout.card.internal.data.model.DetectedCardType;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import of.FieldState;
import pl.AddressOutputData;
import ve.InstallmentModel;

/* JADX INFO: renamed from: ue.h, reason: from toString */
/* JADX INFO: compiled from: CardOutputData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b-\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u0006\u0010\u0015\u001a\u00020\u000f\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u000f\u0012\u0006\u0010\u001a\u001a\u00020\u000f\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u0016\u0012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0016\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u0012\n\b\u0001\u0010#\u001a\u0004\u0018\u00010\"\u0012\u0006\u0010$\u001a\u00020\u000f¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010-\u001a\u00020\u000f2\b\u0010,\u001a\u0004\u0018\u00010+HÖ\u0003¢\u0006\u0004\b-\u0010.R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b3\u00100\u001a\u0004\b4\u00102R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b6\u00102R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b1\u00100\u001a\u0004\b7\u00102R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b8\u00100\u001a\u0004\b9\u00102R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b:\u00100\u001a\u0004\b;\u00102R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b<\u00100\u001a\u0004\b=\u00102R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b4\u0010>\u001a\u0004\b/\u0010?R\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00028\u0006¢\u0006\f\n\u0004\b@\u00100\u001a\u0004\bA\u00102R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b7\u0010B\u001a\u0004\bC\u0010DR\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\b8\u0010GR\u0017\u0010\u0013\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bH\u0010F\u001a\u0004\b@\u0010GR\u0017\u0010\u0014\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bA\u0010F\u001a\u0004\bE\u0010GR\u0017\u0010\u0015\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bI\u0010B\u001a\u0004\bJ\u0010DR\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006¢\u0006\f\n\u0004\b;\u0010K\u001a\u0004\b:\u0010LR\u0017\u0010\u0019\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b=\u0010B\u001a\u0004\bM\u0010DR\u0017\u0010\u001a\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b6\u0010B\u001a\u0004\bN\u0010DR\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\bC\u0010O\u001a\u0004\b3\u0010PR\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u00168\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bH\u0010LR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00168\u0006¢\u0006\f\n\u0004\b9\u0010K\u001a\u0004\b5\u0010LR\u0019\u0010!\u001a\u0004\u0018\u00010 8\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\b<\u0010SR\u0019\u0010#\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\bN\u0010T\u001a\u0004\bI\u0010UR\u0017\u0010$\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bM\u0010B\u001a\u0004\bQ\u0010DR\u0014\u0010W\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bV\u0010D¨\u0006X"}, d2 = {"Lue/h;", "Lof/o;", "Lof/l;", "", "cardNumberState", "expiryDateState", "securityCodeState", "holderNameState", "socialSecurityNumberState", "kcpBirthDateOrTaxNumberState", "kcpCardPasswordState", "Lpl/f;", "addressState", "Lve/d0;", "installmentState", "", "shouldStorePaymentMethod", "Lue/j;", "cvcUIState", "expiryDateUIState", "holderNameUIState", "showStorePaymentField", "", "Lcom/adyen/checkout/card/internal/data/model/a;", "detectedCardTypes", "isSocialSecurityNumberRequired", "isKCPAuthRequired", "Lol/b;", "addressUIState", "installmentOptions", "Lue/g;", "cardBrands", "Lue/i;", "dualBrandData", "", "kcpBirthDateOrTaxNumberHint", "isCardListVisible", "<init>", "(Lof/l;Lof/l;Lof/l;Lof/l;Lof/l;Lof/l;Lof/l;Lpl/f;Lof/l;ZLue/j;Lue/j;Lue/j;ZLjava/util/List;ZZLol/b;Ljava/util/List;Ljava/util/List;Lue/i;Ljava/lang/Integer;Z)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lof/l;", "d", "()Lof/l;", "b", "h", "c", "q", "j", "e", "t", "f", "o", "g", "p", "Lpl/f;", "()Lpl/f;", "i", "m", "Z", "r", "()Z", "k", "Lue/j;", "()Lue/j;", "l", "n", "s", "Ljava/util/List;", "()Ljava/util/List;", "w", "v", "Lol/b;", "()Lol/b;", "u", "Lue/i;", "()Lue/i;", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "x", "isValid", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CardOutputData implements of.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final FieldState<String> cardNumberState;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final FieldState<String> expiryDateState;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final FieldState<String> securityCodeState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final FieldState<String> holderNameState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final FieldState<String> socialSecurityNumberState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final FieldState<String> kcpBirthDateOrTaxNumberState;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final FieldState<String> kcpCardPasswordState;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final AddressOutputData addressState;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final FieldState<InstallmentModel> installmentState;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean shouldStorePaymentMethod;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final j cvcUIState;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final j expiryDateUIState;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final j holderNameUIState;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showStorePaymentField;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<DetectedCardType> detectedCardTypes;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isSocialSecurityNumberRequired;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isKCPAuthRequired;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata and from toString */
    private final ol.b addressUIState;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<InstallmentModel> installmentOptions;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<CardListItem> cardBrands;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata and from toString */
    private final DualBrandData dualBrandData;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer kcpBirthDateOrTaxNumberHint;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isCardListVisible;

    public CardOutputData(FieldState<String> cardNumberState, FieldState<String> expiryDateState, FieldState<String> securityCodeState, FieldState<String> holderNameState, FieldState<String> socialSecurityNumberState, FieldState<String> kcpBirthDateOrTaxNumberState, FieldState<String> kcpCardPasswordState, AddressOutputData addressState, FieldState<InstallmentModel> installmentState, boolean z11, j cvcUIState, j expiryDateUIState, j holderNameUIState, boolean z12, List<DetectedCardType> detectedCardTypes, boolean z13, boolean z14, ol.b addressUIState, List<InstallmentModel> installmentOptions, List<CardListItem> cardBrands, DualBrandData dualBrandData, Integer num, boolean z15) {
        s.i(cardNumberState, "cardNumberState");
        s.i(expiryDateState, "expiryDateState");
        s.i(securityCodeState, "securityCodeState");
        s.i(holderNameState, "holderNameState");
        s.i(socialSecurityNumberState, "socialSecurityNumberState");
        s.i(kcpBirthDateOrTaxNumberState, "kcpBirthDateOrTaxNumberState");
        s.i(kcpCardPasswordState, "kcpCardPasswordState");
        s.i(addressState, "addressState");
        s.i(installmentState, "installmentState");
        s.i(cvcUIState, "cvcUIState");
        s.i(expiryDateUIState, "expiryDateUIState");
        s.i(holderNameUIState, "holderNameUIState");
        s.i(detectedCardTypes, "detectedCardTypes");
        s.i(addressUIState, "addressUIState");
        s.i(installmentOptions, "installmentOptions");
        s.i(cardBrands, "cardBrands");
        this.cardNumberState = cardNumberState;
        this.expiryDateState = expiryDateState;
        this.securityCodeState = securityCodeState;
        this.holderNameState = holderNameState;
        this.socialSecurityNumberState = socialSecurityNumberState;
        this.kcpBirthDateOrTaxNumberState = kcpBirthDateOrTaxNumberState;
        this.kcpCardPasswordState = kcpCardPasswordState;
        this.addressState = addressState;
        this.installmentState = installmentState;
        this.shouldStorePaymentMethod = z11;
        this.cvcUIState = cvcUIState;
        this.expiryDateUIState = expiryDateUIState;
        this.holderNameUIState = holderNameUIState;
        this.showStorePaymentField = z12;
        this.detectedCardTypes = detectedCardTypes;
        this.isSocialSecurityNumberRequired = z13;
        this.isKCPAuthRequired = z14;
        this.addressUIState = addressUIState;
        this.installmentOptions = installmentOptions;
        this.cardBrands = cardBrands;
        this.dualBrandData = dualBrandData;
        this.kcpBirthDateOrTaxNumberHint = num;
        this.isCardListVisible = z15;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AddressOutputData getAddressState() {
        return this.addressState;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ol.b getAddressUIState() {
        return this.addressUIState;
    }

    public final List<CardListItem> c() {
        return this.cardBrands;
    }

    public final FieldState<String> d() {
        return this.cardNumberState;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final j getCvcUIState() {
        return this.cvcUIState;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardOutputData)) {
            return false;
        }
        CardOutputData cardOutputData = (CardOutputData) other;
        return s.e(this.cardNumberState, cardOutputData.cardNumberState) && s.e(this.expiryDateState, cardOutputData.expiryDateState) && s.e(this.securityCodeState, cardOutputData.securityCodeState) && s.e(this.holderNameState, cardOutputData.holderNameState) && s.e(this.socialSecurityNumberState, cardOutputData.socialSecurityNumberState) && s.e(this.kcpBirthDateOrTaxNumberState, cardOutputData.kcpBirthDateOrTaxNumberState) && s.e(this.kcpCardPasswordState, cardOutputData.kcpCardPasswordState) && s.e(this.addressState, cardOutputData.addressState) && s.e(this.installmentState, cardOutputData.installmentState) && this.shouldStorePaymentMethod == cardOutputData.shouldStorePaymentMethod && this.cvcUIState == cardOutputData.cvcUIState && this.expiryDateUIState == cardOutputData.expiryDateUIState && this.holderNameUIState == cardOutputData.holderNameUIState && this.showStorePaymentField == cardOutputData.showStorePaymentField && s.e(this.detectedCardTypes, cardOutputData.detectedCardTypes) && this.isSocialSecurityNumberRequired == cardOutputData.isSocialSecurityNumberRequired && this.isKCPAuthRequired == cardOutputData.isKCPAuthRequired && this.addressUIState == cardOutputData.addressUIState && s.e(this.installmentOptions, cardOutputData.installmentOptions) && s.e(this.cardBrands, cardOutputData.cardBrands) && s.e(this.dualBrandData, cardOutputData.dualBrandData) && s.e(this.kcpBirthDateOrTaxNumberHint, cardOutputData.kcpBirthDateOrTaxNumberHint) && this.isCardListVisible == cardOutputData.isCardListVisible;
    }

    public final List<DetectedCardType> f() {
        return this.detectedCardTypes;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final DualBrandData getDualBrandData() {
        return this.dualBrandData;
    }

    public final FieldState<String> h() {
        return this.expiryDateState;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((((((((((this.cardNumberState.hashCode() * 31) + this.expiryDateState.hashCode()) * 31) + this.securityCodeState.hashCode()) * 31) + this.holderNameState.hashCode()) * 31) + this.socialSecurityNumberState.hashCode()) * 31) + this.kcpBirthDateOrTaxNumberState.hashCode()) * 31) + this.kcpCardPasswordState.hashCode()) * 31) + this.addressState.hashCode()) * 31) + this.installmentState.hashCode()) * 31) + Boolean.hashCode(this.shouldStorePaymentMethod)) * 31) + this.cvcUIState.hashCode()) * 31) + this.expiryDateUIState.hashCode()) * 31) + this.holderNameUIState.hashCode()) * 31) + Boolean.hashCode(this.showStorePaymentField)) * 31) + this.detectedCardTypes.hashCode()) * 31) + Boolean.hashCode(this.isSocialSecurityNumberRequired)) * 31) + Boolean.hashCode(this.isKCPAuthRequired)) * 31) + this.addressUIState.hashCode()) * 31) + this.installmentOptions.hashCode()) * 31) + this.cardBrands.hashCode()) * 31;
        DualBrandData dualBrandData = this.dualBrandData;
        int iHashCode2 = (iHashCode + (dualBrandData == null ? 0 : dualBrandData.hashCode())) * 31;
        Integer num = this.kcpBirthDateOrTaxNumberHint;
        return ((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + Boolean.hashCode(this.isCardListVisible);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final j getExpiryDateUIState() {
        return this.expiryDateUIState;
    }

    public final FieldState<String> j() {
        return this.holderNameState;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final j getHolderNameUIState() {
        return this.holderNameUIState;
    }

    public final List<InstallmentModel> l() {
        return this.installmentOptions;
    }

    public final FieldState<InstallmentModel> m() {
        return this.installmentState;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Integer getKcpBirthDateOrTaxNumberHint() {
        return this.kcpBirthDateOrTaxNumberHint;
    }

    public final FieldState<String> o() {
        return this.kcpBirthDateOrTaxNumberState;
    }

    public final FieldState<String> p() {
        return this.kcpCardPasswordState;
    }

    public final FieldState<String> q() {
        return this.securityCodeState;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final boolean getShouldStorePaymentMethod() {
        return this.shouldStorePaymentMethod;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final boolean getShowStorePaymentField() {
        return this.showStorePaymentField;
    }

    public final FieldState<String> t() {
        return this.socialSecurityNumberState;
    }

    public String toString() {
        return "CardOutputData(cardNumberState=" + this.cardNumberState + ", expiryDateState=" + this.expiryDateState + ", securityCodeState=" + this.securityCodeState + ", holderNameState=" + this.holderNameState + ", socialSecurityNumberState=" + this.socialSecurityNumberState + ", kcpBirthDateOrTaxNumberState=" + this.kcpBirthDateOrTaxNumberState + ", kcpCardPasswordState=" + this.kcpCardPasswordState + ", addressState=" + this.addressState + ", installmentState=" + this.installmentState + ", shouldStorePaymentMethod=" + this.shouldStorePaymentMethod + ", cvcUIState=" + this.cvcUIState + ", expiryDateUIState=" + this.expiryDateUIState + ", holderNameUIState=" + this.holderNameUIState + ", showStorePaymentField=" + this.showStorePaymentField + ", detectedCardTypes=" + this.detectedCardTypes + ", isSocialSecurityNumberRequired=" + this.isSocialSecurityNumberRequired + ", isKCPAuthRequired=" + this.isKCPAuthRequired + ", addressUIState=" + this.addressUIState + ", installmentOptions=" + this.installmentOptions + ", cardBrands=" + this.cardBrands + ", dualBrandData=" + this.dualBrandData + ", kcpBirthDateOrTaxNumberHint=" + this.kcpBirthDateOrTaxNumberHint + ", isCardListVisible=" + this.isCardListVisible + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getIsCardListVisible() {
        return this.isCardListVisible;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final boolean getIsKCPAuthRequired() {
        return this.isKCPAuthRequired;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final boolean getIsSocialSecurityNumberRequired() {
        return this.isSocialSecurityNumberRequired;
    }

    public boolean x() {
        return this.cardNumberState.getValidation().a() && this.expiryDateState.getValidation().a() && this.securityCodeState.getValidation().a() && this.holderNameState.getValidation().a() && this.socialSecurityNumberState.getValidation().a() && this.kcpBirthDateOrTaxNumberState.getValidation().a() && this.kcpCardPasswordState.getValidation().a() && this.installmentState.getValidation().a() && this.addressState.l();
    }
}
