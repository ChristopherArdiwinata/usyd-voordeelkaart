package com.ovolab.asw.consumer2.network.model.loyalty;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.PrivacyCommunicationChannels;
import com.ovolab.asw.consumer2.network.model.address.Address;
import com.ovolab.asw.consumer2.network.model.order.OrderProceed;
import com.ovolab.asw.consumer2.network.model.user.OfferFrequency;
import com.ovolab.asw.consumer2.network.model.user.PreferencesInformation;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: LoyaltyEnrollment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b'\u0010(Jb\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b+\u0010\"J\u0010\u0010,\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b,\u0010\u001aJ\u001a\u0010/\u001a\u00020\n2\b\u0010.\u001a\u0004\u0018\u00010-HÖ\u0003¢\u0006\u0004\b/\u00100R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00101\u001a\u0004\b2\u0010\u001cR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00103\u001a\u0004\b4\u0010\u001eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00105\u001a\u0004\b6\u0010 R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00107\u001a\u0004\b8\u0010\"R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00109\u001a\u0004\b:\u0010$R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010;\u001a\u0004\b<\u0010&R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010=\u001a\u0004\b>\u0010(¨\u0006?"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyEnrollment;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "defaultAddress", "Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$GDPRInfo;", "gdprServiceInformation", "Lcom/ovolab/asw/consumer2/network/model/user/PreferencesInformation;", "preferencesInformation", "", "pregnancyDueDate", "", "pregnant", "Lcom/ovolab/asw/consumer2/network/model/PrivacyCommunicationChannels;", "privacyCommunicationChannels", "Lcom/ovolab/asw/consumer2/network/model/user/OfferFrequency;", "receiveOffers", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/address/Address;Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$GDPRInfo;Lcom/ovolab/asw/consumer2/network/model/user/PreferencesInformation;Ljava/lang/String;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/PrivacyCommunicationChannels;Lcom/ovolab/asw/consumer2/network/model/user/OfferFrequency;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/address/Address;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$GDPRInfo;", "component3", "()Lcom/ovolab/asw/consumer2/network/model/user/PreferencesInformation;", "component4", "()Ljava/lang/String;", "component5", "()Ljava/lang/Boolean;", "component6", "()Lcom/ovolab/asw/consumer2/network/model/PrivacyCommunicationChannels;", "component7", "()Lcom/ovolab/asw/consumer2/network/model/user/OfferFrequency;", "copy", "(Lcom/ovolab/asw/consumer2/network/model/address/Address;Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$GDPRInfo;Lcom/ovolab/asw/consumer2/network/model/user/PreferencesInformation;Ljava/lang/String;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/PrivacyCommunicationChannels;Lcom/ovolab/asw/consumer2/network/model/user/OfferFrequency;)Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyEnrollment;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "getDefaultAddress", "Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$GDPRInfo;", "getGdprServiceInformation", "Lcom/ovolab/asw/consumer2/network/model/user/PreferencesInformation;", "getPreferencesInformation", "Ljava/lang/String;", "getPregnancyDueDate", "Ljava/lang/Boolean;", "getPregnant", "Lcom/ovolab/asw/consumer2/network/model/PrivacyCommunicationChannels;", "getPrivacyCommunicationChannels", "Lcom/ovolab/asw/consumer2/network/model/user/OfferFrequency;", "getReceiveOffers", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class LoyaltyEnrollment implements Parcelable {
    public static final Parcelable.Creator<LoyaltyEnrollment> CREATOR = new Creator();

    @SerializedName("defaultAddress")
    private final Address defaultAddress;

    @SerializedName("cardNumber")
    private final OrderProceed.GDPRInfo gdprServiceInformation;

    @SerializedName("loyaltyOptions")
    private final PreferencesInformation preferencesInformation;

    @SerializedName("pregnancyDueDate")
    private final String pregnancyDueDate;

    @SerializedName("pregnant")
    private final Boolean pregnant;

    @SerializedName("privacyCommunicationChannels")
    private final PrivacyCommunicationChannels privacyCommunicationChannels;

    @SerializedName("receiveOffers")
    private final OfferFrequency receiveOffers;

    /* JADX INFO: compiled from: LoyaltyEnrollment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<LoyaltyEnrollment> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LoyaltyEnrollment createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            s.i(parcel, "parcel");
            Address addressCreateFromParcel = parcel.readInt() == 0 ? null : Address.CREATOR.createFromParcel(parcel);
            OrderProceed.GDPRInfo gDPRInfoCreateFromParcel = parcel.readInt() == 0 ? null : OrderProceed.GDPRInfo.CREATOR.createFromParcel(parcel);
            PreferencesInformation preferencesInformationCreateFromParcel = parcel.readInt() == 0 ? null : PreferencesInformation.CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new LoyaltyEnrollment(addressCreateFromParcel, gDPRInfoCreateFromParcel, preferencesInformationCreateFromParcel, string, boolValueOf, PrivacyCommunicationChannels.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? OfferFrequency.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LoyaltyEnrollment[] newArray(int i11) {
            return new LoyaltyEnrollment[i11];
        }
    }

    public LoyaltyEnrollment(Address address, OrderProceed.GDPRInfo gDPRInfo, PreferencesInformation preferencesInformation, String str, Boolean bool, PrivacyCommunicationChannels privacyCommunicationChannels, OfferFrequency offerFrequency) {
        s.i(privacyCommunicationChannels, "privacyCommunicationChannels");
        this.defaultAddress = address;
        this.gdprServiceInformation = gDPRInfo;
        this.preferencesInformation = preferencesInformation;
        this.pregnancyDueDate = str;
        this.pregnant = bool;
        this.privacyCommunicationChannels = privacyCommunicationChannels;
        this.receiveOffers = offerFrequency;
    }

    public static /* synthetic */ LoyaltyEnrollment copy$default(LoyaltyEnrollment loyaltyEnrollment, Address address, OrderProceed.GDPRInfo gDPRInfo, PreferencesInformation preferencesInformation, String str, Boolean bool, PrivacyCommunicationChannels privacyCommunicationChannels, OfferFrequency offerFrequency, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            address = loyaltyEnrollment.defaultAddress;
        }
        if ((i11 & 2) != 0) {
            gDPRInfo = loyaltyEnrollment.gdprServiceInformation;
        }
        if ((i11 & 4) != 0) {
            preferencesInformation = loyaltyEnrollment.preferencesInformation;
        }
        if ((i11 & 8) != 0) {
            str = loyaltyEnrollment.pregnancyDueDate;
        }
        if ((i11 & 16) != 0) {
            bool = loyaltyEnrollment.pregnant;
        }
        if ((i11 & 32) != 0) {
            privacyCommunicationChannels = loyaltyEnrollment.privacyCommunicationChannels;
        }
        if ((i11 & 64) != 0) {
            offerFrequency = loyaltyEnrollment.receiveOffers;
        }
        PrivacyCommunicationChannels privacyCommunicationChannels2 = privacyCommunicationChannels;
        OfferFrequency offerFrequency2 = offerFrequency;
        Boolean bool2 = bool;
        PreferencesInformation preferencesInformation2 = preferencesInformation;
        return loyaltyEnrollment.copy(address, gDPRInfo, preferencesInformation2, str, bool2, privacyCommunicationChannels2, offerFrequency2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Address getDefaultAddress() {
        return this.defaultAddress;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrderProceed.GDPRInfo getGdprServiceInformation() {
        return this.gdprServiceInformation;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PreferencesInformation getPreferencesInformation() {
        return this.preferencesInformation;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPregnancyDueDate() {
        return this.pregnancyDueDate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getPregnant() {
        return this.pregnant;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PrivacyCommunicationChannels getPrivacyCommunicationChannels() {
        return this.privacyCommunicationChannels;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final OfferFrequency getReceiveOffers() {
        return this.receiveOffers;
    }

    public final LoyaltyEnrollment copy(Address defaultAddress, OrderProceed.GDPRInfo gdprServiceInformation, PreferencesInformation preferencesInformation, String pregnancyDueDate, Boolean pregnant, PrivacyCommunicationChannels privacyCommunicationChannels, OfferFrequency receiveOffers) {
        s.i(privacyCommunicationChannels, "privacyCommunicationChannels");
        return new LoyaltyEnrollment(defaultAddress, gdprServiceInformation, preferencesInformation, pregnancyDueDate, pregnant, privacyCommunicationChannels, receiveOffers);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoyaltyEnrollment)) {
            return false;
        }
        LoyaltyEnrollment loyaltyEnrollment = (LoyaltyEnrollment) other;
        return s.e(this.defaultAddress, loyaltyEnrollment.defaultAddress) && s.e(this.gdprServiceInformation, loyaltyEnrollment.gdprServiceInformation) && s.e(this.preferencesInformation, loyaltyEnrollment.preferencesInformation) && s.e(this.pregnancyDueDate, loyaltyEnrollment.pregnancyDueDate) && s.e(this.pregnant, loyaltyEnrollment.pregnant) && s.e(this.privacyCommunicationChannels, loyaltyEnrollment.privacyCommunicationChannels) && this.receiveOffers == loyaltyEnrollment.receiveOffers;
    }

    public final Address getDefaultAddress() {
        return this.defaultAddress;
    }

    public final OrderProceed.GDPRInfo getGdprServiceInformation() {
        return this.gdprServiceInformation;
    }

    public final PreferencesInformation getPreferencesInformation() {
        return this.preferencesInformation;
    }

    public final String getPregnancyDueDate() {
        return this.pregnancyDueDate;
    }

    public final Boolean getPregnant() {
        return this.pregnant;
    }

    public final PrivacyCommunicationChannels getPrivacyCommunicationChannels() {
        return this.privacyCommunicationChannels;
    }

    public final OfferFrequency getReceiveOffers() {
        return this.receiveOffers;
    }

    public int hashCode() {
        Address address = this.defaultAddress;
        int iHashCode = (address == null ? 0 : address.hashCode()) * 31;
        OrderProceed.GDPRInfo gDPRInfo = this.gdprServiceInformation;
        int iHashCode2 = (iHashCode + (gDPRInfo == null ? 0 : gDPRInfo.hashCode())) * 31;
        PreferencesInformation preferencesInformation = this.preferencesInformation;
        int iHashCode3 = (iHashCode2 + (preferencesInformation == null ? 0 : preferencesInformation.hashCode())) * 31;
        String str = this.pregnancyDueDate;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.pregnant;
        int iHashCode5 = (((iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31) + this.privacyCommunicationChannels.hashCode()) * 31;
        OfferFrequency offerFrequency = this.receiveOffers;
        return iHashCode5 + (offerFrequency != null ? offerFrequency.hashCode() : 0);
    }

    public String toString() {
        return "LoyaltyEnrollment(defaultAddress=" + this.defaultAddress + ", gdprServiceInformation=" + this.gdprServiceInformation + ", preferencesInformation=" + this.preferencesInformation + ", pregnancyDueDate=" + this.pregnancyDueDate + ", pregnant=" + this.pregnant + ", privacyCommunicationChannels=" + this.privacyCommunicationChannels + ", receiveOffers=" + this.receiveOffers + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Address address = this.defaultAddress;
        if (address == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            address.writeToParcel(dest, flags);
        }
        OrderProceed.GDPRInfo gDPRInfo = this.gdprServiceInformation;
        if (gDPRInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            gDPRInfo.writeToParcel(dest, flags);
        }
        PreferencesInformation preferencesInformation = this.preferencesInformation;
        if (preferencesInformation == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            preferencesInformation.writeToParcel(dest, flags);
        }
        dest.writeString(this.pregnancyDueDate);
        Boolean bool = this.pregnant;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        this.privacyCommunicationChannels.writeToParcel(dest, flags);
        OfferFrequency offerFrequency = this.receiveOffers;
        if (offerFrequency == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            offerFrequency.writeToParcel(dest, flags);
        }
    }
}
