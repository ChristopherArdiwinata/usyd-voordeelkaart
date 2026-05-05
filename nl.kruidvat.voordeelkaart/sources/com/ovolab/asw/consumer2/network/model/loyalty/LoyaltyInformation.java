package com.ovolab.asw.consumer2.network.model.loyalty;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.Price;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: LoyaltyInformation.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0000\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001Bã\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010 \u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0018¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0018¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010%J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010%J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010%J\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010%J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010%J\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010%J\u0012\u0010,\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b.\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010%J\u0012\u00101\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b1\u0010%J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010%J\u0012\u00103\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b3\u0010-J\u0012\u00104\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b4\u0010%J\u0012\u00105\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b5\u00106J\u0018\u00107\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b7\u00108J\u0012\u00109\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b9\u0010-J\u0012\u0010:\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\b:\u0010;Jî\u0001\u0010<\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÆ\u0001¢\u0006\u0004\b<\u0010=J\u0010\u0010>\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b>\u0010%J\u0010\u0010?\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b?\u0010#J\u001a\u0010B\u001a\u00020\n2\b\u0010A\u001a\u0004\u0018\u00010@HÖ\u0003¢\u0006\u0004\bB\u0010CR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010D\u001a\u0004\bE\u0010%R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010D\u001a\u0004\bF\u0010%R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010D\u001a\u0004\bG\u0010%R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010D\u001a\u0004\bH\u0010%R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010D\u001a\u0004\bI\u0010%R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010D\u001a\u0004\bJ\u0010%R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010D\u001a\u0004\bK\u0010%R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010L\u001a\u0004\b\u000b\u0010-R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010M\u001a\u0004\bN\u0010/R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010D\u001a\u0004\bO\u0010%R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010D\u001a\u0004\bP\u0010%R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010D\u001a\u0004\bQ\u0010%R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010L\u001a\u0004\bR\u0010-R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010D\u001a\u0004\bS\u0010%R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010T\u001a\u0004\bU\u00106R\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010V\u001a\u0004\bW\u00108R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010L\u001a\u0004\bX\u0010-R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010Y\u001a\u0004\bZ\u0010;¨\u0006["}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyInformation;", "Landroid/os/Parcelable;", "", "activationCode", "cardNumber", "explicitLongCardNumber", "fullCardNumber", "cardSegmentType", "cardStatus", "cardType", "", "isPrimaryCardConflict", "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyOption;", "loyaltyOptions", "memberNumber", "memberStartDate", "pinCode", "pinCodeRequired", "pointsBalance", "Lcom/ovolab/asw/consumer2/network/model/Price;", "pointsBalanceAmount", "", "registeredPromotions", "vipStatusFlag", "", "missingPoints", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyOption;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "()Ljava/lang/Boolean;", "component9", "()Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyOption;", "component10", "component11", "component12", "component13", "component14", "component15", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "component16", "()Ljava/util/List;", "component17", "component18", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyOption;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Integer;)Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyInformation;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getActivationCode", "getCardNumber", "getExplicitLongCardNumber", "getFullCardNumber", "getCardSegmentType", "getCardStatus", "getCardType", "Ljava/lang/Boolean;", "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyOption;", "getLoyaltyOptions", "getMemberNumber", "getMemberStartDate", "getPinCode", "getPinCodeRequired", "getPointsBalance", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getPointsBalanceAmount", "Ljava/util/List;", "getRegisteredPromotions", "getVipStatusFlag", "Ljava/lang/Integer;", "getMissingPoints", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class LoyaltyInformation implements Parcelable {
    public static final Parcelable.Creator<LoyaltyInformation> CREATOR = new Creator();

    @SerializedName("activationCode")
    private final String activationCode;

    @SerializedName("cardNumber")
    private final String cardNumber;

    @SerializedName("cardSegmentType")
    private final String cardSegmentType;

    @SerializedName("cardStatus")
    private final String cardStatus;

    @SerializedName("cardType")
    private final String cardType;

    @SerializedName("explicitLongCardNumber")
    private final String explicitLongCardNumber;

    @SerializedName("fullCardNumber")
    private final String fullCardNumber;

    @SerializedName("isPrimaryCardConflict")
    private final Boolean isPrimaryCardConflict;

    @SerializedName("loyaltyOptions")
    private final LoyaltyOption loyaltyOptions;

    @SerializedName("memberNumber")
    private final String memberNumber;

    @SerializedName("memberStartDate")
    private final String memberStartDate;

    @SerializedName("missingPoints")
    private final Integer missingPoints;

    @SerializedName("pinCode")
    private final String pinCode;

    @SerializedName("pinCodeRequired")
    private final Boolean pinCodeRequired;

    @SerializedName("pointsBalance")
    private final String pointsBalance;

    @SerializedName("pointsBalanceAmount")
    private final Price pointsBalanceAmount;

    @SerializedName("registeredPromotions")
    private final List<String> registeredPromotions;

    @SerializedName("vipStatusFlag")
    private final Boolean vipStatusFlag;

    /* JADX INFO: compiled from: LoyaltyInformation.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<LoyaltyInformation> {
        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Parcelable.Creator
        public final LoyaltyInformation createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Price price;
            Boolean boolValueOf3;
            s.i(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            LoyaltyOption loyaltyOptionCreateFromParcel = parcel.readInt() == 0 ? null : LoyaltyOption.CREATOR.createFromParcel(parcel);
            String string8 = parcel.readString();
            boolean z11 = true;
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
                price = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
                price = null;
            }
            String string11 = parcel.readString();
            Price priceCreateFromParcel = parcel.readInt() == 0 ? price : Price.CREATOR.createFromParcel(parcel);
            Price price2 = price;
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            if (parcel.readInt() == 0) {
                boolValueOf3 = price2;
            } else {
                if (parcel.readInt() == 0) {
                    z11 = false;
                }
                boolValueOf3 = Boolean.valueOf(z11);
            }
            Integer numValueOf = price2;
            if (parcel.readInt() != 0) {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new LoyaltyInformation(string, string2, string3, string4, string5, string6, string7, boolValueOf, loyaltyOptionCreateFromParcel, string8, string9, string10, boolValueOf2, string11, priceCreateFromParcel, arrayListCreateStringArrayList, boolValueOf3, numValueOf);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LoyaltyInformation[] newArray(int i11) {
            return new LoyaltyInformation[i11];
        }
    }

    public LoyaltyInformation(String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, LoyaltyOption loyaltyOption, String str8, String str9, String str10, Boolean bool2, String str11, Price price, List<String> list, Boolean bool3, Integer num) {
        this.activationCode = str;
        this.cardNumber = str2;
        this.explicitLongCardNumber = str3;
        this.fullCardNumber = str4;
        this.cardSegmentType = str5;
        this.cardStatus = str6;
        this.cardType = str7;
        this.isPrimaryCardConflict = bool;
        this.loyaltyOptions = loyaltyOption;
        this.memberNumber = str8;
        this.memberStartDate = str9;
        this.pinCode = str10;
        this.pinCodeRequired = bool2;
        this.pointsBalance = str11;
        this.pointsBalanceAmount = price;
        this.registeredPromotions = list;
        this.vipStatusFlag = bool3;
        this.missingPoints = num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LoyaltyInformation copy$default(LoyaltyInformation loyaltyInformation, String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, LoyaltyOption loyaltyOption, String str8, String str9, String str10, Boolean bool2, String str11, Price price, List list, Boolean bool3, Integer num, int i11, Object obj) {
        Integer num2;
        Boolean bool4;
        String str12 = (i11 & 1) != 0 ? loyaltyInformation.activationCode : str;
        String str13 = (i11 & 2) != 0 ? loyaltyInformation.cardNumber : str2;
        String str14 = (i11 & 4) != 0 ? loyaltyInformation.explicitLongCardNumber : str3;
        String str15 = (i11 & 8) != 0 ? loyaltyInformation.fullCardNumber : str4;
        String str16 = (i11 & 16) != 0 ? loyaltyInformation.cardSegmentType : str5;
        String str17 = (i11 & 32) != 0 ? loyaltyInformation.cardStatus : str6;
        String str18 = (i11 & 64) != 0 ? loyaltyInformation.cardType : str7;
        Boolean bool5 = (i11 & 128) != 0 ? loyaltyInformation.isPrimaryCardConflict : bool;
        LoyaltyOption loyaltyOption2 = (i11 & 256) != 0 ? loyaltyInformation.loyaltyOptions : loyaltyOption;
        String str19 = (i11 & 512) != 0 ? loyaltyInformation.memberNumber : str8;
        String str20 = (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? loyaltyInformation.memberStartDate : str9;
        String str21 = (i11 & 2048) != 0 ? loyaltyInformation.pinCode : str10;
        Boolean bool6 = (i11 & 4096) != 0 ? loyaltyInformation.pinCodeRequired : bool2;
        String str22 = (i11 & 8192) != 0 ? loyaltyInformation.pointsBalance : str11;
        String str23 = str12;
        Price price2 = (i11 & 16384) != 0 ? loyaltyInformation.pointsBalanceAmount : price;
        List list2 = (i11 & 32768) != 0 ? loyaltyInformation.registeredPromotions : list;
        Boolean bool7 = (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? loyaltyInformation.vipStatusFlag : bool3;
        if ((i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0) {
            bool4 = bool7;
            num2 = loyaltyInformation.missingPoints;
        } else {
            num2 = num;
            bool4 = bool7;
        }
        return loyaltyInformation.copy(str23, str13, str14, str15, str16, str17, str18, bool5, loyaltyOption2, str19, str20, str21, bool6, str22, price2, list2, bool4, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getActivationCode() {
        return this.activationCode;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getMemberNumber() {
        return this.memberNumber;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getMemberStartDate() {
        return this.memberStartDate;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getPinCode() {
        return this.pinCode;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Boolean getPinCodeRequired() {
        return this.pinCodeRequired;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getPointsBalance() {
        return this.pointsBalance;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Price getPointsBalanceAmount() {
        return this.pointsBalanceAmount;
    }

    public final List<String> component16() {
        return this.registeredPromotions;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Boolean getVipStatusFlag() {
        return this.vipStatusFlag;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Integer getMissingPoints() {
        return this.missingPoints;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCardNumber() {
        return this.cardNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExplicitLongCardNumber() {
        return this.explicitLongCardNumber;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFullCardNumber() {
        return this.fullCardNumber;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCardSegmentType() {
        return this.cardSegmentType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCardStatus() {
        return this.cardStatus;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCardType() {
        return this.cardType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getIsPrimaryCardConflict() {
        return this.isPrimaryCardConflict;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final LoyaltyOption getLoyaltyOptions() {
        return this.loyaltyOptions;
    }

    public final LoyaltyInformation copy(String activationCode, String cardNumber, String explicitLongCardNumber, String fullCardNumber, String cardSegmentType, String cardStatus, String cardType, Boolean isPrimaryCardConflict, LoyaltyOption loyaltyOptions, String memberNumber, String memberStartDate, String pinCode, Boolean pinCodeRequired, String pointsBalance, Price pointsBalanceAmount, List<String> registeredPromotions, Boolean vipStatusFlag, Integer missingPoints) {
        return new LoyaltyInformation(activationCode, cardNumber, explicitLongCardNumber, fullCardNumber, cardSegmentType, cardStatus, cardType, isPrimaryCardConflict, loyaltyOptions, memberNumber, memberStartDate, pinCode, pinCodeRequired, pointsBalance, pointsBalanceAmount, registeredPromotions, vipStatusFlag, missingPoints);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoyaltyInformation)) {
            return false;
        }
        LoyaltyInformation loyaltyInformation = (LoyaltyInformation) other;
        return s.e(this.activationCode, loyaltyInformation.activationCode) && s.e(this.cardNumber, loyaltyInformation.cardNumber) && s.e(this.explicitLongCardNumber, loyaltyInformation.explicitLongCardNumber) && s.e(this.fullCardNumber, loyaltyInformation.fullCardNumber) && s.e(this.cardSegmentType, loyaltyInformation.cardSegmentType) && s.e(this.cardStatus, loyaltyInformation.cardStatus) && s.e(this.cardType, loyaltyInformation.cardType) && s.e(this.isPrimaryCardConflict, loyaltyInformation.isPrimaryCardConflict) && this.loyaltyOptions == loyaltyInformation.loyaltyOptions && s.e(this.memberNumber, loyaltyInformation.memberNumber) && s.e(this.memberStartDate, loyaltyInformation.memberStartDate) && s.e(this.pinCode, loyaltyInformation.pinCode) && s.e(this.pinCodeRequired, loyaltyInformation.pinCodeRequired) && s.e(this.pointsBalance, loyaltyInformation.pointsBalance) && s.e(this.pointsBalanceAmount, loyaltyInformation.pointsBalanceAmount) && s.e(this.registeredPromotions, loyaltyInformation.registeredPromotions) && s.e(this.vipStatusFlag, loyaltyInformation.vipStatusFlag) && s.e(this.missingPoints, loyaltyInformation.missingPoints);
    }

    public final String getActivationCode() {
        return this.activationCode;
    }

    public final String getCardNumber() {
        return this.cardNumber;
    }

    public final String getCardSegmentType() {
        return this.cardSegmentType;
    }

    public final String getCardStatus() {
        return this.cardStatus;
    }

    public final String getCardType() {
        return this.cardType;
    }

    public final String getExplicitLongCardNumber() {
        return this.explicitLongCardNumber;
    }

    public final String getFullCardNumber() {
        return this.fullCardNumber;
    }

    public final LoyaltyOption getLoyaltyOptions() {
        return this.loyaltyOptions;
    }

    public final String getMemberNumber() {
        return this.memberNumber;
    }

    public final String getMemberStartDate() {
        return this.memberStartDate;
    }

    public final Integer getMissingPoints() {
        return this.missingPoints;
    }

    public final String getPinCode() {
        return this.pinCode;
    }

    public final Boolean getPinCodeRequired() {
        return this.pinCodeRequired;
    }

    public final String getPointsBalance() {
        return this.pointsBalance;
    }

    public final Price getPointsBalanceAmount() {
        return this.pointsBalanceAmount;
    }

    public final List<String> getRegisteredPromotions() {
        return this.registeredPromotions;
    }

    public final Boolean getVipStatusFlag() {
        return this.vipStatusFlag;
    }

    public int hashCode() {
        String str = this.activationCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cardNumber;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.explicitLongCardNumber;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.fullCardNumber;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.cardSegmentType;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.cardStatus;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.cardType;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool = this.isPrimaryCardConflict;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        LoyaltyOption loyaltyOption = this.loyaltyOptions;
        int iHashCode9 = (iHashCode8 + (loyaltyOption == null ? 0 : loyaltyOption.hashCode())) * 31;
        String str8 = this.memberNumber;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.memberStartDate;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.pinCode;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Boolean bool2 = this.pinCodeRequired;
        int iHashCode13 = (iHashCode12 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str11 = this.pointsBalance;
        int iHashCode14 = (iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Price price = this.pointsBalanceAmount;
        int iHashCode15 = (iHashCode14 + (price == null ? 0 : price.hashCode())) * 31;
        List<String> list = this.registeredPromotions;
        int iHashCode16 = (iHashCode15 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool3 = this.vipStatusFlag;
        int iHashCode17 = (iHashCode16 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num = this.missingPoints;
        return iHashCode17 + (num != null ? num.hashCode() : 0);
    }

    public final Boolean isPrimaryCardConflict() {
        return this.isPrimaryCardConflict;
    }

    public String toString() {
        return "LoyaltyInformation(activationCode=" + this.activationCode + ", cardNumber=" + this.cardNumber + ", explicitLongCardNumber=" + this.explicitLongCardNumber + ", fullCardNumber=" + this.fullCardNumber + ", cardSegmentType=" + this.cardSegmentType + ", cardStatus=" + this.cardStatus + ", cardType=" + this.cardType + ", isPrimaryCardConflict=" + this.isPrimaryCardConflict + ", loyaltyOptions=" + this.loyaltyOptions + ", memberNumber=" + this.memberNumber + ", memberStartDate=" + this.memberStartDate + ", pinCode=" + this.pinCode + ", pinCodeRequired=" + this.pinCodeRequired + ", pointsBalance=" + this.pointsBalance + ", pointsBalanceAmount=" + this.pointsBalanceAmount + ", registeredPromotions=" + this.registeredPromotions + ", vipStatusFlag=" + this.vipStatusFlag + ", missingPoints=" + this.missingPoints + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.activationCode);
        dest.writeString(this.cardNumber);
        dest.writeString(this.explicitLongCardNumber);
        dest.writeString(this.fullCardNumber);
        dest.writeString(this.cardSegmentType);
        dest.writeString(this.cardStatus);
        dest.writeString(this.cardType);
        Boolean bool = this.isPrimaryCardConflict;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        LoyaltyOption loyaltyOption = this.loyaltyOptions;
        if (loyaltyOption == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            loyaltyOption.writeToParcel(dest, flags);
        }
        dest.writeString(this.memberNumber);
        dest.writeString(this.memberStartDate);
        dest.writeString(this.pinCode);
        Boolean bool2 = this.pinCodeRequired;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.pointsBalance);
        Price price = this.pointsBalanceAmount;
        if (price == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price.writeToParcel(dest, flags);
        }
        dest.writeStringList(this.registeredPromotions);
        Boolean bool3 = this.vipStatusFlag;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Integer num = this.missingPoints;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
    }

    public /* synthetic */ LoyaltyInformation(String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, LoyaltyOption loyaltyOption, String str8, String str9, String str10, Boolean bool2, String str11, Price price, List list, Boolean bool3, Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? null : str5, (i11 & 32) != 0 ? null : str6, (i11 & 64) != 0 ? null : str7, (i11 & 128) != 0 ? null : bool, (i11 & 256) != 0 ? null : loyaltyOption, (i11 & 512) != 0 ? null : str8, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str9, (i11 & 2048) != 0 ? null : str10, (i11 & 4096) != 0 ? null : bool2, (i11 & 8192) != 0 ? null : str11, (i11 & 16384) != 0 ? null : price, (32768 & i11) != 0 ? null : list, (65536 & i11) != 0 ? null : bool3, (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? null : num);
    }
}
