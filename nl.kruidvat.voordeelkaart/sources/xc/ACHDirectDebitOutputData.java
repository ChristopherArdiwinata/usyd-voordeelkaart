package xc;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import of.FieldState;
import of.o;
import pl.AddressOutputData;

/* JADX INFO: renamed from: xc.d, reason: from toString */
/* JADX INFO: compiled from: ACHDirectDebitOutputData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0080\b\u0018\u00002\u00020\u0001BQ\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\"\u0010\u001c\"\u0004\b#\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010$\u001a\u0004\b\u0019\u0010%R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\"\u0010&\u001a\u0004\b\u001f\u0010'R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b+\u0010)\u001a\u0004\b+\u0010*R\u0014\u0010-\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010*¨\u0006."}, d2 = {"Lxc/d;", "Lof/o;", "Lof/l;", "", "bankAccountNumber", "bankLocationId", "ownerName", "Lpl/f;", "addressState", "Lol/b;", "addressUIState", "", "shouldStorePaymentMethod", "showStorePaymentField", "<init>", "(Lof/l;Lof/l;Lof/l;Lpl/f;Lol/b;ZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lof/l;", "c", "()Lof/l;", "setBankAccountNumber", "(Lof/l;)V", "b", "d", "setBankLocationId", "e", "setOwnerName", "Lpl/f;", "()Lpl/f;", "Lol/b;", "()Lol/b;", "f", "Z", "()Z", "g", "h", "isValid", "ach_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ACHDirectDebitOutputData implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private FieldState<String> bankAccountNumber;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private FieldState<String> bankLocationId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private FieldState<String> ownerName;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final AddressOutputData addressState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final ol.b addressUIState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean shouldStorePaymentMethod;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showStorePaymentField;

    public ACHDirectDebitOutputData(FieldState<String> bankAccountNumber, FieldState<String> bankLocationId, FieldState<String> ownerName, AddressOutputData addressState, ol.b addressUIState, boolean z11, boolean z12) {
        s.i(bankAccountNumber, "bankAccountNumber");
        s.i(bankLocationId, "bankLocationId");
        s.i(ownerName, "ownerName");
        s.i(addressState, "addressState");
        s.i(addressUIState, "addressUIState");
        this.bankAccountNumber = bankAccountNumber;
        this.bankLocationId = bankLocationId;
        this.ownerName = ownerName;
        this.addressState = addressState;
        this.addressUIState = addressUIState;
        this.shouldStorePaymentMethod = z11;
        this.showStorePaymentField = z12;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AddressOutputData getAddressState() {
        return this.addressState;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ol.b getAddressUIState() {
        return this.addressUIState;
    }

    public final FieldState<String> c() {
        return this.bankAccountNumber;
    }

    public final FieldState<String> d() {
        return this.bankLocationId;
    }

    public final FieldState<String> e() {
        return this.ownerName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ACHDirectDebitOutputData)) {
            return false;
        }
        ACHDirectDebitOutputData aCHDirectDebitOutputData = (ACHDirectDebitOutputData) other;
        return s.e(this.bankAccountNumber, aCHDirectDebitOutputData.bankAccountNumber) && s.e(this.bankLocationId, aCHDirectDebitOutputData.bankLocationId) && s.e(this.ownerName, aCHDirectDebitOutputData.ownerName) && s.e(this.addressState, aCHDirectDebitOutputData.addressState) && this.addressUIState == aCHDirectDebitOutputData.addressUIState && this.shouldStorePaymentMethod == aCHDirectDebitOutputData.shouldStorePaymentMethod && this.showStorePaymentField == aCHDirectDebitOutputData.showStorePaymentField;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getShouldStorePaymentMethod() {
        return this.shouldStorePaymentMethod;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getShowStorePaymentField() {
        return this.showStorePaymentField;
    }

    public boolean h() {
        return this.bankAccountNumber.getValidation().a() && this.bankLocationId.getValidation().a() && this.ownerName.getValidation().a() && this.addressState.l();
    }

    public int hashCode() {
        return (((((((((((this.bankAccountNumber.hashCode() * 31) + this.bankLocationId.hashCode()) * 31) + this.ownerName.hashCode()) * 31) + this.addressState.hashCode()) * 31) + this.addressUIState.hashCode()) * 31) + Boolean.hashCode(this.shouldStorePaymentMethod)) * 31) + Boolean.hashCode(this.showStorePaymentField);
    }

    public String toString() {
        return "ACHDirectDebitOutputData(bankAccountNumber=" + this.bankAccountNumber + ", bankLocationId=" + this.bankLocationId + ", ownerName=" + this.ownerName + ", addressState=" + this.addressState + ", addressUIState=" + this.addressUIState + ", shouldStorePaymentMethod=" + this.shouldStorePaymentMethod + ", showStorePaymentField=" + this.showStorePaymentField + ")";
    }
}
