package com.ovolab.asw.consumer2.network.model.social;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.checkout.components.core.paymentmethod.EContextPaymentMethod;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.address.Address;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyInformation;
import com.ovolab.asw.consumer2.network.model.order.OrderProceed;
import com.ovolab.asw.consumer2.network.model.user.PersonalInformation;
import com.ovolab.asw.consumer2.network.model.user.PreferencesInformation;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: SocialData.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001B¯\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u001c¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b+\u0010&J\u0012\u0010,\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b.\u0010&J\u0012\u0010/\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b/\u0010&J\u0012\u00100\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b2\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b4\u00105J\u0012\u00106\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b6\u0010&J\u0012\u00107\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b7\u0010&J\u0012\u00108\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b8\u0010&J¸\u0001\u00109\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b9\u0010:J\u0010\u0010;\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b;\u0010&J\u0010\u0010<\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b<\u0010\"J\u001a\u0010?\u001a\u00020\b2\b\u0010>\u001a\u0004\u0018\u00010=HÖ\u0003¢\u0006\u0004\b?\u0010@R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010A\u001a\u0004\bB\u0010$R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010C\u001a\u0004\bD\u0010&R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010E\u001a\u0004\bF\u0010(R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010G\u001a\u0004\b\t\u0010*R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010C\u001a\u0004\bH\u0010&R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010I\u001a\u0004\bJ\u0010-R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010C\u001a\u0004\bK\u0010&R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010C\u001a\u0004\bL\u0010&R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010M\u001a\u0004\bN\u00101R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010O\u001a\u0004\bP\u00103R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010Q\u001a\u0004\bR\u00105R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010C\u001a\u0004\bS\u0010&R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010C\u001a\u0004\bT\u0010&R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010C\u001a\u0004\bU\u0010&¨\u0006V"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/social/SocialData;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "defaultAddress", "", EContextPaymentMethod.FIRST_NAME, "Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$GDPRInfo;", "gdprServiceInformation", "", "isDlrRegistered", EContextPaymentMethod.LAST_NAME, "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyInformation;", "loyaltyInformation", "password", "passwordConfirm", "Lcom/ovolab/asw/consumer2/network/model/user/PersonalInformation;", "personalInformation", "Lcom/ovolab/asw/consumer2/network/model/user/PreferencesInformation;", "preferencesInformation", "Lcom/ovolab/asw/consumer2/network/model/social/SocialProfile;", "socialProfile", "titleCode", "uid", "uidConfirm", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/address/Address;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$GDPRInfo;Ljava/lang/Boolean;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyInformation;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/user/PersonalInformation;Lcom/ovolab/asw/consumer2/network/model/user/PreferencesInformation;Lcom/ovolab/asw/consumer2/network/model/social/SocialProfile;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/address/Address;", "component2", "()Ljava/lang/String;", "component3", "()Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$GDPRInfo;", "component4", "()Ljava/lang/Boolean;", "component5", "component6", "()Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyInformation;", "component7", "component8", "component9", "()Lcom/ovolab/asw/consumer2/network/model/user/PersonalInformation;", "component10", "()Lcom/ovolab/asw/consumer2/network/model/user/PreferencesInformation;", "component11", "()Lcom/ovolab/asw/consumer2/network/model/social/SocialProfile;", "component12", "component13", "component14", "copy", "(Lcom/ovolab/asw/consumer2/network/model/address/Address;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$GDPRInfo;Ljava/lang/Boolean;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyInformation;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/user/PersonalInformation;Lcom/ovolab/asw/consumer2/network/model/user/PreferencesInformation;Lcom/ovolab/asw/consumer2/network/model/social/SocialProfile;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/social/SocialData;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "getDefaultAddress", "Ljava/lang/String;", "getFirstName", "Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$GDPRInfo;", "getGdprServiceInformation", "Ljava/lang/Boolean;", "getLastName", "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyInformation;", "getLoyaltyInformation", "getPassword", "getPasswordConfirm", "Lcom/ovolab/asw/consumer2/network/model/user/PersonalInformation;", "getPersonalInformation", "Lcom/ovolab/asw/consumer2/network/model/user/PreferencesInformation;", "getPreferencesInformation", "Lcom/ovolab/asw/consumer2/network/model/social/SocialProfile;", "getSocialProfile", "getTitleCode", "getUid", "getUidConfirm", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class SocialData implements Parcelable {
    public static final Parcelable.Creator<SocialData> CREATOR = new Creator();

    @SerializedName("defaultAddress")
    private final Address defaultAddress;

    @SerializedName(EContextPaymentMethod.FIRST_NAME)
    private final String firstName;

    @SerializedName("gdprServiceInformation")
    private final OrderProceed.GDPRInfo gdprServiceInformation;

    @SerializedName("isDlrRegistered")
    private final Boolean isDlrRegistered;

    @SerializedName(EContextPaymentMethod.LAST_NAME)
    private final String lastName;

    @SerializedName("loyaltyInformation")
    private final LoyaltyInformation loyaltyInformation;

    @SerializedName("password")
    private final String password;

    @SerializedName("passwordConfirm")
    private final String passwordConfirm;

    @SerializedName("personalInformation")
    private final PersonalInformation personalInformation;

    @SerializedName("preferencesInformation")
    private final PreferencesInformation preferencesInformation;

    @SerializedName("socialProfile")
    private final SocialProfile socialProfile;

    @SerializedName("titleCode")
    private final String titleCode;

    @SerializedName("uid")
    private final String uid;

    @SerializedName("uidConfirm")
    private final String uidConfirm;

    /* JADX INFO: compiled from: SocialData.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<SocialData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SocialData createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            s.i(parcel, "parcel");
            Address addressCreateFromParcel = parcel.readInt() == 0 ? null : Address.CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            OrderProceed.GDPRInfo gDPRInfoCreateFromParcel = parcel.readInt() == 0 ? null : OrderProceed.GDPRInfo.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new SocialData(addressCreateFromParcel, string, gDPRInfoCreateFromParcel, boolValueOf, parcel.readString(), parcel.readInt() == 0 ? null : LoyaltyInformation.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : PersonalInformation.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : PreferencesInformation.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? SocialProfile.CREATOR.createFromParcel(parcel) : null, parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SocialData[] newArray(int i11) {
            return new SocialData[i11];
        }
    }

    public SocialData() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Address getDefaultAddress() {
        return this.defaultAddress;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final PreferencesInformation getPreferencesInformation() {
        return this.preferencesInformation;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final SocialProfile getSocialProfile() {
        return this.socialProfile;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getTitleCode() {
        return this.titleCode;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getUidConfirm() {
        return this.uidConfirm;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrderProceed.GDPRInfo getGdprServiceInformation() {
        return this.gdprServiceInformation;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsDlrRegistered() {
        return this.isDlrRegistered;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LoyaltyInformation getLoyaltyInformation() {
        return this.loyaltyInformation;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPassword() {
        return this.password;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPasswordConfirm() {
        return this.passwordConfirm;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final PersonalInformation getPersonalInformation() {
        return this.personalInformation;
    }

    public final SocialData copy(Address defaultAddress, String firstName, OrderProceed.GDPRInfo gdprServiceInformation, Boolean isDlrRegistered, String lastName, LoyaltyInformation loyaltyInformation, String password, String passwordConfirm, PersonalInformation personalInformation, PreferencesInformation preferencesInformation, SocialProfile socialProfile, String titleCode, String uid, String uidConfirm) {
        return new SocialData(defaultAddress, firstName, gdprServiceInformation, isDlrRegistered, lastName, loyaltyInformation, password, passwordConfirm, personalInformation, preferencesInformation, socialProfile, titleCode, uid, uidConfirm);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialData)) {
            return false;
        }
        SocialData socialData = (SocialData) other;
        return s.e(this.defaultAddress, socialData.defaultAddress) && s.e(this.firstName, socialData.firstName) && s.e(this.gdprServiceInformation, socialData.gdprServiceInformation) && s.e(this.isDlrRegistered, socialData.isDlrRegistered) && s.e(this.lastName, socialData.lastName) && s.e(this.loyaltyInformation, socialData.loyaltyInformation) && s.e(this.password, socialData.password) && s.e(this.passwordConfirm, socialData.passwordConfirm) && s.e(this.personalInformation, socialData.personalInformation) && s.e(this.preferencesInformation, socialData.preferencesInformation) && s.e(this.socialProfile, socialData.socialProfile) && s.e(this.titleCode, socialData.titleCode) && s.e(this.uid, socialData.uid) && s.e(this.uidConfirm, socialData.uidConfirm);
    }

    public final Address getDefaultAddress() {
        return this.defaultAddress;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final OrderProceed.GDPRInfo getGdprServiceInformation() {
        return this.gdprServiceInformation;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final LoyaltyInformation getLoyaltyInformation() {
        return this.loyaltyInformation;
    }

    public final String getPassword() {
        return this.password;
    }

    public final String getPasswordConfirm() {
        return this.passwordConfirm;
    }

    public final PersonalInformation getPersonalInformation() {
        return this.personalInformation;
    }

    public final PreferencesInformation getPreferencesInformation() {
        return this.preferencesInformation;
    }

    public final SocialProfile getSocialProfile() {
        return this.socialProfile;
    }

    public final String getTitleCode() {
        return this.titleCode;
    }

    public final String getUid() {
        return this.uid;
    }

    public final String getUidConfirm() {
        return this.uidConfirm;
    }

    public int hashCode() {
        Address address = this.defaultAddress;
        int iHashCode = (address == null ? 0 : address.hashCode()) * 31;
        String str = this.firstName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        OrderProceed.GDPRInfo gDPRInfo = this.gdprServiceInformation;
        int iHashCode3 = (iHashCode2 + (gDPRInfo == null ? 0 : gDPRInfo.hashCode())) * 31;
        Boolean bool = this.isDlrRegistered;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.lastName;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        LoyaltyInformation loyaltyInformation = this.loyaltyInformation;
        int iHashCode6 = (iHashCode5 + (loyaltyInformation == null ? 0 : loyaltyInformation.hashCode())) * 31;
        String str3 = this.password;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.passwordConfirm;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        PersonalInformation personalInformation = this.personalInformation;
        int iHashCode9 = (iHashCode8 + (personalInformation == null ? 0 : personalInformation.hashCode())) * 31;
        PreferencesInformation preferencesInformation = this.preferencesInformation;
        int iHashCode10 = (iHashCode9 + (preferencesInformation == null ? 0 : preferencesInformation.hashCode())) * 31;
        SocialProfile socialProfile = this.socialProfile;
        int iHashCode11 = (iHashCode10 + (socialProfile == null ? 0 : socialProfile.hashCode())) * 31;
        String str5 = this.titleCode;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.uid;
        int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.uidConfirm;
        return iHashCode13 + (str7 != null ? str7.hashCode() : 0);
    }

    public final Boolean isDlrRegistered() {
        return this.isDlrRegistered;
    }

    public String toString() {
        return "SocialData(defaultAddress=" + this.defaultAddress + ", firstName=" + this.firstName + ", gdprServiceInformation=" + this.gdprServiceInformation + ", isDlrRegistered=" + this.isDlrRegistered + ", lastName=" + this.lastName + ", loyaltyInformation=" + this.loyaltyInformation + ", password=" + this.password + ", passwordConfirm=" + this.passwordConfirm + ", personalInformation=" + this.personalInformation + ", preferencesInformation=" + this.preferencesInformation + ", socialProfile=" + this.socialProfile + ", titleCode=" + this.titleCode + ", uid=" + this.uid + ", uidConfirm=" + this.uidConfirm + ')';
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
        dest.writeString(this.firstName);
        OrderProceed.GDPRInfo gDPRInfo = this.gdprServiceInformation;
        if (gDPRInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            gDPRInfo.writeToParcel(dest, flags);
        }
        Boolean bool = this.isDlrRegistered;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.lastName);
        LoyaltyInformation loyaltyInformation = this.loyaltyInformation;
        if (loyaltyInformation == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            loyaltyInformation.writeToParcel(dest, flags);
        }
        dest.writeString(this.password);
        dest.writeString(this.passwordConfirm);
        PersonalInformation personalInformation = this.personalInformation;
        if (personalInformation == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            personalInformation.writeToParcel(dest, flags);
        }
        PreferencesInformation preferencesInformation = this.preferencesInformation;
        if (preferencesInformation == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            preferencesInformation.writeToParcel(dest, flags);
        }
        SocialProfile socialProfile = this.socialProfile;
        if (socialProfile == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            socialProfile.writeToParcel(dest, flags);
        }
        dest.writeString(this.titleCode);
        dest.writeString(this.uid);
        dest.writeString(this.uidConfirm);
    }

    public SocialData(Address address, String str, OrderProceed.GDPRInfo gDPRInfo, Boolean bool, String str2, LoyaltyInformation loyaltyInformation, String str3, String str4, PersonalInformation personalInformation, PreferencesInformation preferencesInformation, SocialProfile socialProfile, String str5, String str6, String str7) {
        this.defaultAddress = address;
        this.firstName = str;
        this.gdprServiceInformation = gDPRInfo;
        this.isDlrRegistered = bool;
        this.lastName = str2;
        this.loyaltyInformation = loyaltyInformation;
        this.password = str3;
        this.passwordConfirm = str4;
        this.personalInformation = personalInformation;
        this.preferencesInformation = preferencesInformation;
        this.socialProfile = socialProfile;
        this.titleCode = str5;
        this.uid = str6;
        this.uidConfirm = str7;
    }

    public /* synthetic */ SocialData(Address address, String str, OrderProceed.GDPRInfo gDPRInfo, Boolean bool, String str2, LoyaltyInformation loyaltyInformation, String str3, String str4, PersonalInformation personalInformation, PreferencesInformation preferencesInformation, SocialProfile socialProfile, String str5, String str6, String str7, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : address, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : gDPRInfo, (i11 & 8) != 0 ? null : bool, (i11 & 16) != 0 ? null : str2, (i11 & 32) != 0 ? null : loyaltyInformation, (i11 & 64) != 0 ? null : str3, (i11 & 128) != 0 ? null : str4, (i11 & 256) != 0 ? null : personalInformation, (i11 & 512) != 0 ? null : preferencesInformation, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : socialProfile, (i11 & 2048) != 0 ? null : str5, (i11 & 4096) != 0 ? null : str6, (i11 & 8192) != 0 ? null : str7);
    }
}
