package com.ovolab.asw.consumer2.network.model.user;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.address.Address;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GuestUser.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J\u0010\u0010\u001c\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J`\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b#\u0010\u001dJ\u0010\u0010$\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b$\u0010\u0016J\u001a\u0010'\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0018R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b+\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b,\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b-\u0010\u0018R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b/\u0010\u001dR\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010.\u001a\u0004\b0\u0010\u001dR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00101\u001a\u0004\b2\u0010 ¨\u00063"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/GuestUser;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "contactAddress", "deliveryAddress", "fallbackAddress", "billingAddress", "", "email", "uid", "", "useDeliveryAddressAsBilling", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/address/Address;Lcom/ovolab/asw/consumer2/network/model/address/Address;Lcom/ovolab/asw/consumer2/network/model/address/Address;Lcom/ovolab/asw/consumer2/network/model/address/Address;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/address/Address;", "component2", "component3", "component4", "component5", "()Ljava/lang/String;", "component6", "component7", "()Ljava/lang/Boolean;", "copy", "(Lcom/ovolab/asw/consumer2/network/model/address/Address;Lcom/ovolab/asw/consumer2/network/model/address/Address;Lcom/ovolab/asw/consumer2/network/model/address/Address;Lcom/ovolab/asw/consumer2/network/model/address/Address;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/ovolab/asw/consumer2/network/model/user/GuestUser;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "getContactAddress", "getDeliveryAddress", "getFallbackAddress", "getBillingAddress", "Ljava/lang/String;", "getEmail", "getUid", "Ljava/lang/Boolean;", "getUseDeliveryAddressAsBilling", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GuestUser implements Parcelable {
    public static final Parcelable.Creator<GuestUser> CREATOR = new Creator();

    @SerializedName("billingAddress")
    private final Address billingAddress;

    @SerializedName("contactAddress")
    private final Address contactAddress;

    @SerializedName("deliveryAddress")
    private final Address deliveryAddress;

    @SerializedName("email")
    private final String email;

    @SerializedName("fallbackAddress")
    private final Address fallbackAddress;

    @SerializedName("uid")
    private final String uid;

    @SerializedName("useDeliveryAddressAsBilling")
    private final Boolean useDeliveryAddressAsBilling;

    /* JADX INFO: compiled from: GuestUser.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<GuestUser> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GuestUser createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            Boolean boolValueOf = null;
            Address addressCreateFromParcel = parcel.readInt() == 0 ? null : Address.CREATOR.createFromParcel(parcel);
            Address addressCreateFromParcel2 = parcel.readInt() == 0 ? null : Address.CREATOR.createFromParcel(parcel);
            Address addressCreateFromParcel3 = parcel.readInt() == 0 ? null : Address.CREATOR.createFromParcel(parcel);
            Address addressCreateFromParcel4 = parcel.readInt() == 0 ? null : Address.CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() != 0) {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new GuestUser(addressCreateFromParcel, addressCreateFromParcel2, addressCreateFromParcel3, addressCreateFromParcel4, string, string2, boolValueOf);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GuestUser[] newArray(int i11) {
            return new GuestUser[i11];
        }
    }

    public GuestUser(Address address, Address address2, Address address3, Address address4, String email, String uid, Boolean bool) {
        s.i(email, "email");
        s.i(uid, "uid");
        this.contactAddress = address;
        this.deliveryAddress = address2;
        this.fallbackAddress = address3;
        this.billingAddress = address4;
        this.email = email;
        this.uid = uid;
        this.useDeliveryAddressAsBilling = bool;
    }

    public static /* synthetic */ GuestUser copy$default(GuestUser guestUser, Address address, Address address2, Address address3, Address address4, String str, String str2, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            address = guestUser.contactAddress;
        }
        if ((i11 & 2) != 0) {
            address2 = guestUser.deliveryAddress;
        }
        if ((i11 & 4) != 0) {
            address3 = guestUser.fallbackAddress;
        }
        if ((i11 & 8) != 0) {
            address4 = guestUser.billingAddress;
        }
        if ((i11 & 16) != 0) {
            str = guestUser.email;
        }
        if ((i11 & 32) != 0) {
            str2 = guestUser.uid;
        }
        if ((i11 & 64) != 0) {
            bool = guestUser.useDeliveryAddressAsBilling;
        }
        String str3 = str2;
        Boolean bool2 = bool;
        String str4 = str;
        Address address5 = address3;
        return guestUser.copy(address, address2, address5, address4, str4, str3, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Address getContactAddress() {
        return this.contactAddress;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Address getDeliveryAddress() {
        return this.deliveryAddress;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Address getFallbackAddress() {
        return this.fallbackAddress;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Address getBillingAddress() {
        return this.billingAddress;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getUseDeliveryAddressAsBilling() {
        return this.useDeliveryAddressAsBilling;
    }

    public final GuestUser copy(Address contactAddress, Address deliveryAddress, Address fallbackAddress, Address billingAddress, String email, String uid, Boolean useDeliveryAddressAsBilling) {
        s.i(email, "email");
        s.i(uid, "uid");
        return new GuestUser(contactAddress, deliveryAddress, fallbackAddress, billingAddress, email, uid, useDeliveryAddressAsBilling);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestUser)) {
            return false;
        }
        GuestUser guestUser = (GuestUser) other;
        return s.e(this.contactAddress, guestUser.contactAddress) && s.e(this.deliveryAddress, guestUser.deliveryAddress) && s.e(this.fallbackAddress, guestUser.fallbackAddress) && s.e(this.billingAddress, guestUser.billingAddress) && s.e(this.email, guestUser.email) && s.e(this.uid, guestUser.uid) && s.e(this.useDeliveryAddressAsBilling, guestUser.useDeliveryAddressAsBilling);
    }

    public final Address getBillingAddress() {
        return this.billingAddress;
    }

    public final Address getContactAddress() {
        return this.contactAddress;
    }

    public final Address getDeliveryAddress() {
        return this.deliveryAddress;
    }

    public final String getEmail() {
        return this.email;
    }

    public final Address getFallbackAddress() {
        return this.fallbackAddress;
    }

    public final String getUid() {
        return this.uid;
    }

    public final Boolean getUseDeliveryAddressAsBilling() {
        return this.useDeliveryAddressAsBilling;
    }

    public int hashCode() {
        Address address = this.contactAddress;
        int iHashCode = (address == null ? 0 : address.hashCode()) * 31;
        Address address2 = this.deliveryAddress;
        int iHashCode2 = (iHashCode + (address2 == null ? 0 : address2.hashCode())) * 31;
        Address address3 = this.fallbackAddress;
        int iHashCode3 = (iHashCode2 + (address3 == null ? 0 : address3.hashCode())) * 31;
        Address address4 = this.billingAddress;
        int iHashCode4 = (((((iHashCode3 + (address4 == null ? 0 : address4.hashCode())) * 31) + this.email.hashCode()) * 31) + this.uid.hashCode()) * 31;
        Boolean bool = this.useDeliveryAddressAsBilling;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "GuestUser(contactAddress=" + this.contactAddress + ", deliveryAddress=" + this.deliveryAddress + ", fallbackAddress=" + this.fallbackAddress + ", billingAddress=" + this.billingAddress + ", email=" + this.email + ", uid=" + this.uid + ", useDeliveryAddressAsBilling=" + this.useDeliveryAddressAsBilling + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Address address = this.contactAddress;
        if (address == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            address.writeToParcel(dest, flags);
        }
        Address address2 = this.deliveryAddress;
        if (address2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            address2.writeToParcel(dest, flags);
        }
        Address address3 = this.fallbackAddress;
        if (address3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            address3.writeToParcel(dest, flags);
        }
        Address address4 = this.billingAddress;
        if (address4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            address4.writeToParcel(dest, flags);
        }
        dest.writeString(this.email);
        dest.writeString(this.uid);
        Boolean bool = this.useDeliveryAddressAsBilling;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }

    public /* synthetic */ GuestUser(Address address, Address address2, Address address3, Address address4, String str, String str2, Boolean bool, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : address, (i11 & 2) != 0 ? null : address2, (i11 & 4) != 0 ? null : address3, (i11 & 8) != 0 ? null : address4, str, (i11 & 32) != 0 ? str : str2, (i11 & 64) != 0 ? null : bool);
    }
}
