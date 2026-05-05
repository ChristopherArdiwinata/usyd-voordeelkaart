package xc;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import of.AddressInputModel;

/* JADX INFO: renamed from: xc.c, reason: from toString */
/* JADX INFO: compiled from: ACHDirectDebitInputData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0018\b\u0080\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0019\u0010\r\"\u0004\b\u001a\u0010\u0018R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001b\u0010\r\"\u0004\b\u001c\u0010\u0018R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u0014\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#\"\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lxc/c;", "", "", "bankAccountNumber", "bankLocationId", "ownerName", "Lof/a;", "address", "", "isStorePaymentMethodSwitchChecked", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lof/a;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "f", "(Ljava/lang/String;)V", "c", "g", "d", "h", "Lof/a;", "()Lof/a;", "setAddress", "(Lof/a;)V", "e", "Z", "()Z", "i", "(Z)V", "ach_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ACHDirectDebitInputData {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private String bankAccountNumber;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private String bankLocationId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private String ownerName;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private AddressInputModel address;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean isStorePaymentMethodSwitchChecked;

    public ACHDirectDebitInputData() {
        this(null, null, null, null, false, 31, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AddressInputModel getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBankAccountNumber() {
        return this.bankAccountNumber;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getBankLocationId() {
        return this.bankLocationId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getOwnerName() {
        return this.ownerName;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsStorePaymentMethodSwitchChecked() {
        return this.isStorePaymentMethodSwitchChecked;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ACHDirectDebitInputData)) {
            return false;
        }
        ACHDirectDebitInputData aCHDirectDebitInputData = (ACHDirectDebitInputData) other;
        return s.e(this.bankAccountNumber, aCHDirectDebitInputData.bankAccountNumber) && s.e(this.bankLocationId, aCHDirectDebitInputData.bankLocationId) && s.e(this.ownerName, aCHDirectDebitInputData.ownerName) && s.e(this.address, aCHDirectDebitInputData.address) && this.isStorePaymentMethodSwitchChecked == aCHDirectDebitInputData.isStorePaymentMethodSwitchChecked;
    }

    public final void f(String str) {
        s.i(str, "<set-?>");
        this.bankAccountNumber = str;
    }

    public final void g(String str) {
        s.i(str, "<set-?>");
        this.bankLocationId = str;
    }

    public final void h(String str) {
        s.i(str, "<set-?>");
        this.ownerName = str;
    }

    public int hashCode() {
        return (((((((this.bankAccountNumber.hashCode() * 31) + this.bankLocationId.hashCode()) * 31) + this.ownerName.hashCode()) * 31) + this.address.hashCode()) * 31) + Boolean.hashCode(this.isStorePaymentMethodSwitchChecked);
    }

    public final void i(boolean z11) {
        this.isStorePaymentMethodSwitchChecked = z11;
    }

    public String toString() {
        return "ACHDirectDebitInputData(bankAccountNumber=" + this.bankAccountNumber + ", bankLocationId=" + this.bankLocationId + ", ownerName=" + this.ownerName + ", address=" + this.address + ", isStorePaymentMethodSwitchChecked=" + this.isStorePaymentMethodSwitchChecked + ")";
    }

    public ACHDirectDebitInputData(String bankAccountNumber, String bankLocationId, String ownerName, AddressInputModel address, boolean z11) {
        s.i(bankAccountNumber, "bankAccountNumber");
        s.i(bankLocationId, "bankLocationId");
        s.i(ownerName, "ownerName");
        s.i(address, "address");
        this.bankAccountNumber = bankAccountNumber;
        this.bankLocationId = bankLocationId;
        this.ownerName = ownerName;
        this.address = address;
        this.isStorePaymentMethodSwitchChecked = z11;
    }

    public /* synthetic */ ACHDirectDebitInputData(String str, String str2, String str3, AddressInputModel addressInputModel, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) == 0 ? str3 : "", (i11 & 8) != 0 ? new AddressInputModel(null, null, null, null, null, null, null, null, 255, null) : addressInputModel, (i11 & 16) != 0 ? false : z11);
    }
}
