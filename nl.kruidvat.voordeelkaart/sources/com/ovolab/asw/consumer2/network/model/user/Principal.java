package com.ovolab.asw.consumer2.network.model.user;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.address.Address;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Principal.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0017J@\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0017J\u0010\u0010\u001e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0013J\u001a\u0010!\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010\u0019R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b)\u0010\u0017¨\u0006*"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/Principal;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "guestAddress", "", "name", "", "newsletterSubscriber", "uid", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/address/Address;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/address/Address;", "component2", "()Ljava/lang/String;", "component3", "()Ljava/lang/Boolean;", "component4", "copy", "(Lcom/ovolab/asw/consumer2/network/model/address/Address;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/user/Principal;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "getGuestAddress", "Ljava/lang/String;", "getName", "Ljava/lang/Boolean;", "getNewsletterSubscriber", "getUid", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Principal implements Parcelable {
    public static final Parcelable.Creator<Principal> CREATOR = new Creator();

    @SerializedName("guestAddress")
    private final Address guestAddress;

    @SerializedName("name")
    private final String name;

    @SerializedName("newsletterSubscriber")
    private final Boolean newsletterSubscriber;

    @SerializedName("uid")
    private final String uid;

    /* JADX INFO: compiled from: Principal.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<Principal> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Principal createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            Boolean boolValueOf = null;
            Address addressCreateFromParcel = parcel.readInt() == 0 ? null : Address.CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new Principal(addressCreateFromParcel, string, boolValueOf, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Principal[] newArray(int i11) {
            return new Principal[i11];
        }
    }

    public Principal(Address address, String str, Boolean bool, String str2) {
        this.guestAddress = address;
        this.name = str;
        this.newsletterSubscriber = bool;
        this.uid = str2;
    }

    public static /* synthetic */ Principal copy$default(Principal principal, Address address, String str, Boolean bool, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            address = principal.guestAddress;
        }
        if ((i11 & 2) != 0) {
            str = principal.name;
        }
        if ((i11 & 4) != 0) {
            bool = principal.newsletterSubscriber;
        }
        if ((i11 & 8) != 0) {
            str2 = principal.uid;
        }
        return principal.copy(address, str, bool, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Address getGuestAddress() {
        return this.guestAddress;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getNewsletterSubscriber() {
        return this.newsletterSubscriber;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    public final Principal copy(Address guestAddress, String name, Boolean newsletterSubscriber, String uid) {
        return new Principal(guestAddress, name, newsletterSubscriber, uid);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Principal)) {
            return false;
        }
        Principal principal = (Principal) other;
        return s.e(this.guestAddress, principal.guestAddress) && s.e(this.name, principal.name) && s.e(this.newsletterSubscriber, principal.newsletterSubscriber) && s.e(this.uid, principal.uid);
    }

    public final Address getGuestAddress() {
        return this.guestAddress;
    }

    public final String getName() {
        return this.name;
    }

    public final Boolean getNewsletterSubscriber() {
        return this.newsletterSubscriber;
    }

    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        Address address = this.guestAddress;
        int iHashCode = (address == null ? 0 : address.hashCode()) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.newsletterSubscriber;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.uid;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "Principal(guestAddress=" + this.guestAddress + ", name=" + this.name + ", newsletterSubscriber=" + this.newsletterSubscriber + ", uid=" + this.uid + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Address address = this.guestAddress;
        if (address == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            address.writeToParcel(dest, flags);
        }
        dest.writeString(this.name);
        Boolean bool = this.newsletterSubscriber;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.uid);
    }
}
