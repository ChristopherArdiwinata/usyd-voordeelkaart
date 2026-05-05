package kotlin;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.address.Address;
import kotlin.Metadata;
import x60.r;

/* JADX INFO: renamed from: ca0.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AddressExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u001f\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0006\u001a\u00020\u0003*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/address/Address;", "", "isDelivery", "", "a", "(Lcom/ovolab/asw/consumer2/network/model/address/Address;Z)Ljava/lang/String;", "c", "(Lcom/ovolab/asw/consumer2/network/model/address/Address;)Ljava/lang/String;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1420a {
    public static final String a(Address address, boolean z11) {
        if (address == null) {
            return null;
        }
        String line1 = address.getLine1();
        String line2 = address.getLine2();
        String postalCode = address.getPostalCode();
        String town = address.getTown();
        String pobox = address.getPobox();
        StringBuilder sb2 = new StringBuilder();
        if (line1 != null) {
            sb2.append(line1);
            if (z11 && line2 != null) {
                sb2.append(" " + line2);
            }
            if (z11 && pobox != null) {
                sb2.append(" " + pobox);
            }
            sb2.append("\n");
        }
        if (postalCode != null) {
            sb2.append(r.P(postalCode, ":", "", false, 4, null));
            if (town != null) {
                sb2.append(", ");
                sb2.append(town);
            }
        }
        return sb2.toString();
    }

    public static /* synthetic */ String b(Address address, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return a(address, z11);
    }

    public static final String c(Address address) {
        String lastName;
        String middleName;
        String firstName;
        StringBuilder sb2 = new StringBuilder();
        if (address != null && (firstName = address.getFirstName()) != null) {
            sb2.append(firstName);
            sb2.append(" ");
        }
        if (address != null && (middleName = address.getMiddleName()) != null) {
            sb2.append(middleName);
            sb2.append(" ");
        }
        if (address != null && (lastName = address.getLastName()) != null) {
            sb2.append(lastName);
        }
        return sb2.toString();
    }
}
