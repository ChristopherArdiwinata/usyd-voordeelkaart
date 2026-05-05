package pl;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import of.AddressInputModel;

/* JADX INFO: renamed from: pl.d, reason: from toString */
/* JADX INFO: compiled from: AddressLookupInputData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\t\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lpl/d;", "", "", "query", "Lof/a;", "selectedAddress", "<init>", "(Ljava/lang/String;Lof/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "(Ljava/lang/String;)V", "b", "Lof/a;", "()Lof/a;", "setSelectedAddress", "(Lof/a;)V", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class AddressLookupInputData {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private String query;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private AddressInputModel selectedAddress;

    public AddressLookupInputData(String query, AddressInputModel selectedAddress) {
        s.i(query, "query");
        s.i(selectedAddress, "selectedAddress");
        this.query = query;
        this.selectedAddress = selectedAddress;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getQuery() {
        return this.query;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final AddressInputModel getSelectedAddress() {
        return this.selectedAddress;
    }

    public final void c(String str) {
        s.i(str, "<set-?>");
        this.query = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressLookupInputData)) {
            return false;
        }
        AddressLookupInputData addressLookupInputData = (AddressLookupInputData) other;
        return s.e(this.query, addressLookupInputData.query) && s.e(this.selectedAddress, addressLookupInputData.selectedAddress);
    }

    public int hashCode() {
        return (this.query.hashCode() * 31) + this.selectedAddress.hashCode();
    }

    public String toString() {
        return "AddressLookupInputData(query=" + this.query + ", selectedAddress=" + this.selectedAddress + ")";
    }

    public /* synthetic */ AddressLookupInputData(String str, AddressInputModel addressInputModel, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? new AddressInputModel(null, null, null, null, null, null, null, null, 255, null) : addressInputModel);
    }
}
