package com.ovolab.asw.consumer2.network.model.user;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: LoyaltyCardFromPhoneNumber.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0018J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001dJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b \u0010\u001dJp\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u0018J\u0010\u0010$\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b$\u0010\u0016J\u001a\u0010'\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0018R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b+\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b,\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b-\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b\b\u0010\u001dR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b/\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b0\u0010\u001dR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010.\u001a\u0004\b1\u0010\u001d¨\u00062"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/LoyaltyCardFromPhoneNumber;", "Landroid/os/Parcelable;", "", "activationCode", "cardNumber", "cardStatus", "cardType", "", "isPrimaryCardConflict", "pinCode", "pinCodeRequired", "vipStatusFlag", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/lang/Boolean;", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/ovolab/asw/consumer2/network/model/user/LoyaltyCardFromPhoneNumber;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getActivationCode", "getCardNumber", "getCardStatus", "getCardType", "Ljava/lang/Boolean;", "getPinCode", "getPinCodeRequired", "getVipStatusFlag", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class LoyaltyCardFromPhoneNumber implements Parcelable {
    public static final Parcelable.Creator<LoyaltyCardFromPhoneNumber> CREATOR = new Creator();

    @SerializedName("activationCode")
    private final String activationCode;

    @SerializedName("cardNumber")
    private final String cardNumber;

    @SerializedName("cardStatus")
    private final String cardStatus;

    @SerializedName("cardType")
    private final String cardType;

    @SerializedName("isPrimaryCardConflict")
    private final Boolean isPrimaryCardConflict;

    @SerializedName("pinCode")
    private final String pinCode;

    @SerializedName("pinCodeRequired")
    private final Boolean pinCodeRequired;

    @SerializedName("vipStatusFlag")
    private final Boolean vipStatusFlag;

    /* JADX INFO: compiled from: LoyaltyCardFromPhoneNumber.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<LoyaltyCardFromPhoneNumber> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LoyaltyCardFromPhoneNumber createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            s.i(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            Boolean boolValueOf3 = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() != 0) {
                boolValueOf3 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new LoyaltyCardFromPhoneNumber(string, string2, string3, string4, boolValueOf, string5, boolValueOf2, boolValueOf3);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LoyaltyCardFromPhoneNumber[] newArray(int i11) {
            return new LoyaltyCardFromPhoneNumber[i11];
        }
    }

    public LoyaltyCardFromPhoneNumber(String str, String str2, String str3, String str4, Boolean bool, String str5, Boolean bool2, Boolean bool3) {
        this.activationCode = str;
        this.cardNumber = str2;
        this.cardStatus = str3;
        this.cardType = str4;
        this.isPrimaryCardConflict = bool;
        this.pinCode = str5;
        this.pinCodeRequired = bool2;
        this.vipStatusFlag = bool3;
    }

    public static /* synthetic */ LoyaltyCardFromPhoneNumber copy$default(LoyaltyCardFromPhoneNumber loyaltyCardFromPhoneNumber, String str, String str2, String str3, String str4, Boolean bool, String str5, Boolean bool2, Boolean bool3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = loyaltyCardFromPhoneNumber.activationCode;
        }
        if ((i11 & 2) != 0) {
            str2 = loyaltyCardFromPhoneNumber.cardNumber;
        }
        if ((i11 & 4) != 0) {
            str3 = loyaltyCardFromPhoneNumber.cardStatus;
        }
        if ((i11 & 8) != 0) {
            str4 = loyaltyCardFromPhoneNumber.cardType;
        }
        if ((i11 & 16) != 0) {
            bool = loyaltyCardFromPhoneNumber.isPrimaryCardConflict;
        }
        if ((i11 & 32) != 0) {
            str5 = loyaltyCardFromPhoneNumber.pinCode;
        }
        if ((i11 & 64) != 0) {
            bool2 = loyaltyCardFromPhoneNumber.pinCodeRequired;
        }
        if ((i11 & 128) != 0) {
            bool3 = loyaltyCardFromPhoneNumber.vipStatusFlag;
        }
        Boolean bool4 = bool2;
        Boolean bool5 = bool3;
        Boolean bool6 = bool;
        String str6 = str5;
        return loyaltyCardFromPhoneNumber.copy(str, str2, str3, str4, bool6, str6, bool4, bool5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getActivationCode() {
        return this.activationCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCardNumber() {
        return this.cardNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCardStatus() {
        return this.cardStatus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCardType() {
        return this.cardType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIsPrimaryCardConflict() {
        return this.isPrimaryCardConflict;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPinCode() {
        return this.pinCode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getPinCodeRequired() {
        return this.pinCodeRequired;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getVipStatusFlag() {
        return this.vipStatusFlag;
    }

    public final LoyaltyCardFromPhoneNumber copy(String activationCode, String cardNumber, String cardStatus, String cardType, Boolean isPrimaryCardConflict, String pinCode, Boolean pinCodeRequired, Boolean vipStatusFlag) {
        return new LoyaltyCardFromPhoneNumber(activationCode, cardNumber, cardStatus, cardType, isPrimaryCardConflict, pinCode, pinCodeRequired, vipStatusFlag);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoyaltyCardFromPhoneNumber)) {
            return false;
        }
        LoyaltyCardFromPhoneNumber loyaltyCardFromPhoneNumber = (LoyaltyCardFromPhoneNumber) other;
        return s.e(this.activationCode, loyaltyCardFromPhoneNumber.activationCode) && s.e(this.cardNumber, loyaltyCardFromPhoneNumber.cardNumber) && s.e(this.cardStatus, loyaltyCardFromPhoneNumber.cardStatus) && s.e(this.cardType, loyaltyCardFromPhoneNumber.cardType) && s.e(this.isPrimaryCardConflict, loyaltyCardFromPhoneNumber.isPrimaryCardConflict) && s.e(this.pinCode, loyaltyCardFromPhoneNumber.pinCode) && s.e(this.pinCodeRequired, loyaltyCardFromPhoneNumber.pinCodeRequired) && s.e(this.vipStatusFlag, loyaltyCardFromPhoneNumber.vipStatusFlag);
    }

    public final String getActivationCode() {
        return this.activationCode;
    }

    public final String getCardNumber() {
        return this.cardNumber;
    }

    public final String getCardStatus() {
        return this.cardStatus;
    }

    public final String getCardType() {
        return this.cardType;
    }

    public final String getPinCode() {
        return this.pinCode;
    }

    public final Boolean getPinCodeRequired() {
        return this.pinCodeRequired;
    }

    public final Boolean getVipStatusFlag() {
        return this.vipStatusFlag;
    }

    public int hashCode() {
        String str = this.activationCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cardNumber;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cardStatus;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cardType;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.isPrimaryCardConflict;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.pinCode;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool2 = this.pinCodeRequired;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.vipStatusFlag;
        return iHashCode7 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final Boolean isPrimaryCardConflict() {
        return this.isPrimaryCardConflict;
    }

    public String toString() {
        return "LoyaltyCardFromPhoneNumber(activationCode=" + this.activationCode + ", cardNumber=" + this.cardNumber + ", cardStatus=" + this.cardStatus + ", cardType=" + this.cardType + ", isPrimaryCardConflict=" + this.isPrimaryCardConflict + ", pinCode=" + this.pinCode + ", pinCodeRequired=" + this.pinCodeRequired + ", vipStatusFlag=" + this.vipStatusFlag + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.activationCode);
        dest.writeString(this.cardNumber);
        dest.writeString(this.cardStatus);
        dest.writeString(this.cardType);
        Boolean bool = this.isPrimaryCardConflict;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.pinCode);
        Boolean bool2 = this.pinCodeRequired;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.vipStatusFlag;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
    }
}
