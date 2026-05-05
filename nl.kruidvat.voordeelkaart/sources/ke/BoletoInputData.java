package ke;

import com.adyen.checkout.components.core.paymentmethod.EContextPaymentMethod;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import of.AddressInputModel;

/* JADX INFO: renamed from: ke.d, reason: from toString */
/* JADX INFO: compiled from: BoletoInputData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u001a\b\u0080\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u001a\u0010\u000e\"\u0004\b\u001b\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001c\u0010\u000e\"\u0004\b\u001d\u0010\u0019R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0015\u0010 \"\u0004\b!\u0010\"R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0016\u001a\u0004\b\u001e\u0010\u000e\"\u0004\b(\u0010\u0019¨\u0006)"}, d2 = {"Lke/d;", "", "", EContextPaymentMethod.FIRST_NAME, EContextPaymentMethod.LAST_NAME, "socialSecurityNumber", "Lof/a;", "address", "", "isSendEmailSelected", EContextPaymentMethod.SHOPPER_EMAIL, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lof/a;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "g", "(Ljava/lang/String;)V", "c", "h", "e", "k", "d", "Lof/a;", "()Lof/a;", "setAddress", "(Lof/a;)V", "Z", "f", "()Z", "i", "(Z)V", "j", "boleto_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class BoletoInputData {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private String firstName;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private String lastName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private String socialSecurityNumber;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private AddressInputModel address;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean isSendEmailSelected;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private String shopperEmail;

    public BoletoInputData() {
        this(null, null, null, null, false, null, 63, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AddressInputModel getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getShopperEmail() {
        return this.shopperEmail;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getSocialSecurityNumber() {
        return this.socialSecurityNumber;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BoletoInputData)) {
            return false;
        }
        BoletoInputData boletoInputData = (BoletoInputData) other;
        return s.e(this.firstName, boletoInputData.firstName) && s.e(this.lastName, boletoInputData.lastName) && s.e(this.socialSecurityNumber, boletoInputData.socialSecurityNumber) && s.e(this.address, boletoInputData.address) && this.isSendEmailSelected == boletoInputData.isSendEmailSelected && s.e(this.shopperEmail, boletoInputData.shopperEmail);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsSendEmailSelected() {
        return this.isSendEmailSelected;
    }

    public final void g(String str) {
        s.i(str, "<set-?>");
        this.firstName = str;
    }

    public final void h(String str) {
        s.i(str, "<set-?>");
        this.lastName = str;
    }

    public int hashCode() {
        return (((((((((this.firstName.hashCode() * 31) + this.lastName.hashCode()) * 31) + this.socialSecurityNumber.hashCode()) * 31) + this.address.hashCode()) * 31) + Boolean.hashCode(this.isSendEmailSelected)) * 31) + this.shopperEmail.hashCode();
    }

    public final void i(boolean z11) {
        this.isSendEmailSelected = z11;
    }

    public final void j(String str) {
        s.i(str, "<set-?>");
        this.shopperEmail = str;
    }

    public final void k(String str) {
        s.i(str, "<set-?>");
        this.socialSecurityNumber = str;
    }

    public String toString() {
        return "BoletoInputData(firstName=" + this.firstName + ", lastName=" + this.lastName + ", socialSecurityNumber=" + this.socialSecurityNumber + ", address=" + this.address + ", isSendEmailSelected=" + this.isSendEmailSelected + ", shopperEmail=" + this.shopperEmail + ")";
    }

    public BoletoInputData(String firstName, String lastName, String socialSecurityNumber, AddressInputModel address, boolean z11, String shopperEmail) {
        s.i(firstName, "firstName");
        s.i(lastName, "lastName");
        s.i(socialSecurityNumber, "socialSecurityNumber");
        s.i(address, "address");
        s.i(shopperEmail, "shopperEmail");
        this.firstName = firstName;
        this.lastName = lastName;
        this.socialSecurityNumber = socialSecurityNumber;
        this.address = address;
        this.isSendEmailSelected = z11;
        this.shopperEmail = shopperEmail;
    }

    public /* synthetic */ BoletoInputData(String str, String str2, String str3, AddressInputModel addressInputModel, boolean z11, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? "" : str3, (i11 & 8) != 0 ? new AddressInputModel(null, null, null, null, null, null, null, null, 255, null) : addressInputModel, (i11 & 16) != 0 ? false : z11, (i11 & 32) != 0 ? "" : str4);
    }
}
