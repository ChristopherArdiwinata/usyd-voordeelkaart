package ue;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import of.AddressInputModel;
import sf.CardBrand;
import ve.InstallmentModel;

/* JADX INFO: renamed from: ue.f, reason: from toString */
/* JADX INFO: compiled from: CardInputData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b,\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0018\u00010\u000fj\u0004\u0018\u0001`\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0017\"\u0004\b!\u0010\"R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001f\u001a\u0004\b#\u0010\u0017\"\u0004\b$\u0010\"R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001f\u001a\u0004\b%\u0010\u0017\"\u0004\b&\u0010\"R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001f\u001a\u0004\b'\u0010\u0017\"\u0004\b(\u0010\"R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010\u0017\"\u0004\b+\u0010\"R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\u001f\u001a\u0004\b,\u0010\u0017\"\u0004\b-\u0010\"R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010\u001f\u001a\u0004\b.\u0010\u0017\"\u0004\b/\u0010\"R\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001f\u001a\u0004\b0\u0010\u0017\"\u0004\b1\u0010\"R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b\u001e\u00104\"\u0004\b5\u00106R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R*\u0010\u0011\u001a\n\u0018\u00010\u000fj\u0004\u0018\u0001`\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010<\u001a\u0004\b2\u0010=\"\u0004\b>\u0010?R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010@\u001a\u0004\b)\u0010A\"\u0004\bB\u0010C¨\u0006D"}, d2 = {"Lue/f;", "", "", "cardNumber", "expiryDate", "securityCode", "holderName", "socialSecurityNumber", "kcpBirthDateOrTaxNumber", "kcpCardPassword", "postalCode", "Lof/a;", "address", "", "isStorePaymentMethodSwitchChecked", "Lsf/c;", "Lcom/adyen/checkout/card/CardBrand;", "selectedCardBrand", "Lve/d0;", "installmentOption", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lof/a;ZLsf/c;Lve/d0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "l", "(Ljava/lang/String;)V", "c", "m", "h", "r", "d", "n", "e", "j", "t", "f", "p", "g", "q", "getPostalCode", "setPostalCode", "i", "Lof/a;", "()Lof/a;", "setAddress", "(Lof/a;)V", "Z", "k", "()Z", "u", "(Z)V", "Lsf/c;", "()Lsf/c;", "s", "(Lsf/c;)V", "Lve/d0;", "()Lve/d0;", "o", "(Lve/d0;)V", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CardInputData {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private String cardNumber;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private String expiryDate;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private String securityCode;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private String holderName;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private String socialSecurityNumber;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private String kcpBirthDateOrTaxNumber;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private String kcpCardPassword;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private String postalCode;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private AddressInputModel address;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean isStorePaymentMethodSwitchChecked;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private CardBrand selectedCardBrand;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private InstallmentModel installmentOption;

    public CardInputData() {
        this(null, null, null, null, null, null, null, null, null, false, null, null, 4095, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AddressInputModel getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCardNumber() {
        return this.cardNumber;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getExpiryDate() {
        return this.expiryDate;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getHolderName() {
        return this.holderName;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final InstallmentModel getInstallmentOption() {
        return this.installmentOption;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardInputData)) {
            return false;
        }
        CardInputData cardInputData = (CardInputData) other;
        return s.e(this.cardNumber, cardInputData.cardNumber) && s.e(this.expiryDate, cardInputData.expiryDate) && s.e(this.securityCode, cardInputData.securityCode) && s.e(this.holderName, cardInputData.holderName) && s.e(this.socialSecurityNumber, cardInputData.socialSecurityNumber) && s.e(this.kcpBirthDateOrTaxNumber, cardInputData.kcpBirthDateOrTaxNumber) && s.e(this.kcpCardPassword, cardInputData.kcpCardPassword) && s.e(this.postalCode, cardInputData.postalCode) && s.e(this.address, cardInputData.address) && this.isStorePaymentMethodSwitchChecked == cardInputData.isStorePaymentMethodSwitchChecked && s.e(this.selectedCardBrand, cardInputData.selectedCardBrand) && s.e(this.installmentOption, cardInputData.installmentOption);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getKcpBirthDateOrTaxNumber() {
        return this.kcpBirthDateOrTaxNumber;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getKcpCardPassword() {
        return this.kcpCardPassword;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getSecurityCode() {
        return this.securityCode;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((this.cardNumber.hashCode() * 31) + this.expiryDate.hashCode()) * 31) + this.securityCode.hashCode()) * 31) + this.holderName.hashCode()) * 31) + this.socialSecurityNumber.hashCode()) * 31) + this.kcpBirthDateOrTaxNumber.hashCode()) * 31) + this.kcpCardPassword.hashCode()) * 31) + this.postalCode.hashCode()) * 31) + this.address.hashCode()) * 31) + Boolean.hashCode(this.isStorePaymentMethodSwitchChecked)) * 31;
        CardBrand cardBrand = this.selectedCardBrand;
        int iHashCode2 = (iHashCode + (cardBrand == null ? 0 : cardBrand.hashCode())) * 31;
        InstallmentModel installmentModel = this.installmentOption;
        return iHashCode2 + (installmentModel != null ? installmentModel.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final CardBrand getSelectedCardBrand() {
        return this.selectedCardBrand;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getSocialSecurityNumber() {
        return this.socialSecurityNumber;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getIsStorePaymentMethodSwitchChecked() {
        return this.isStorePaymentMethodSwitchChecked;
    }

    public final void l(String str) {
        s.i(str, "<set-?>");
        this.cardNumber = str;
    }

    public final void m(String str) {
        s.i(str, "<set-?>");
        this.expiryDate = str;
    }

    public final void n(String str) {
        s.i(str, "<set-?>");
        this.holderName = str;
    }

    public final void o(InstallmentModel installmentModel) {
        this.installmentOption = installmentModel;
    }

    public final void p(String str) {
        s.i(str, "<set-?>");
        this.kcpBirthDateOrTaxNumber = str;
    }

    public final void q(String str) {
        s.i(str, "<set-?>");
        this.kcpCardPassword = str;
    }

    public final void r(String str) {
        s.i(str, "<set-?>");
        this.securityCode = str;
    }

    public final void s(CardBrand cardBrand) {
        this.selectedCardBrand = cardBrand;
    }

    public final void t(String str) {
        s.i(str, "<set-?>");
        this.socialSecurityNumber = str;
    }

    public String toString() {
        return "CardInputData(cardNumber=" + this.cardNumber + ", expiryDate=" + this.expiryDate + ", securityCode=" + this.securityCode + ", holderName=" + this.holderName + ", socialSecurityNumber=" + this.socialSecurityNumber + ", kcpBirthDateOrTaxNumber=" + this.kcpBirthDateOrTaxNumber + ", kcpCardPassword=" + this.kcpCardPassword + ", postalCode=" + this.postalCode + ", address=" + this.address + ", isStorePaymentMethodSwitchChecked=" + this.isStorePaymentMethodSwitchChecked + ", selectedCardBrand=" + this.selectedCardBrand + ", installmentOption=" + this.installmentOption + ")";
    }

    public final void u(boolean z11) {
        this.isStorePaymentMethodSwitchChecked = z11;
    }

    public CardInputData(String cardNumber, String expiryDate, String securityCode, String holderName, String socialSecurityNumber, String kcpBirthDateOrTaxNumber, String kcpCardPassword, String postalCode, AddressInputModel address, boolean z11, CardBrand cardBrand, InstallmentModel installmentModel) {
        s.i(cardNumber, "cardNumber");
        s.i(expiryDate, "expiryDate");
        s.i(securityCode, "securityCode");
        s.i(holderName, "holderName");
        s.i(socialSecurityNumber, "socialSecurityNumber");
        s.i(kcpBirthDateOrTaxNumber, "kcpBirthDateOrTaxNumber");
        s.i(kcpCardPassword, "kcpCardPassword");
        s.i(postalCode, "postalCode");
        s.i(address, "address");
        this.cardNumber = cardNumber;
        this.expiryDate = expiryDate;
        this.securityCode = securityCode;
        this.holderName = holderName;
        this.socialSecurityNumber = socialSecurityNumber;
        this.kcpBirthDateOrTaxNumber = kcpBirthDateOrTaxNumber;
        this.kcpCardPassword = kcpCardPassword;
        this.postalCode = postalCode;
        this.address = address;
        this.isStorePaymentMethodSwitchChecked = z11;
        this.selectedCardBrand = cardBrand;
        this.installmentOption = installmentModel;
    }

    public /* synthetic */ CardInputData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, AddressInputModel addressInputModel, boolean z11, CardBrand cardBrand, InstallmentModel installmentModel, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? "" : str3, (i11 & 8) != 0 ? "" : str4, (i11 & 16) != 0 ? "" : str5, (i11 & 32) != 0 ? "" : str6, (i11 & 64) != 0 ? "" : str7, (i11 & 128) == 0 ? str8 : "", (i11 & 256) != 0 ? new AddressInputModel(null, null, null, null, null, null, null, null, 255, null) : addressInputModel, (i11 & 512) != 0 ? false : z11, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : cardBrand, (i11 & 2048) != 0 ? null : installmentModel);
    }
}
