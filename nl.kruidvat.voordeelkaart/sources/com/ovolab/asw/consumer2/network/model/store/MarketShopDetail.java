package com.ovolab.asw.consumer2.network.model.store;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: MarketShopDetail.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u0000\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001Bë\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0014¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0014¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010$J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010$J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010$J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010$J\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010$J\u0012\u0010*\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010$J\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010$J\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010$J\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010$J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010$J\u0012\u00101\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b1\u0010$J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010$J\u0012\u00103\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b3\u0010$J\u0012\u00104\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b4\u0010$J\u0012\u00105\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b5\u00106J\u0012\u00107\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b7\u00106J\u0012\u00108\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0004\b8\u00109Jô\u0001\u0010:\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÆ\u0001¢\u0006\u0004\b:\u0010;J\u0010\u0010<\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b<\u0010$J\u0010\u0010=\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b=\u0010\"J\u001a\u0010@\u001a\u00020\u00172\b\u0010?\u001a\u0004\u0018\u00010>HÖ\u0003¢\u0006\u0004\b@\u0010AR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010B\u001a\u0004\bC\u0010$R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010B\u001a\u0004\bD\u0010$R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010B\u001a\u0004\bE\u0010$R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010B\u001a\u0004\bF\u0010$R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010B\u001a\u0004\bG\u0010$R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010B\u001a\u0004\bH\u0010$R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010I\u001a\u0004\bJ\u0010+R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010B\u001a\u0004\bK\u0010$R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010B\u001a\u0004\bL\u0010$R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010B\u001a\u0004\bM\u0010$R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010B\u001a\u0004\bN\u0010$R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010B\u001a\u0004\bO\u0010$R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010B\u001a\u0004\bP\u0010$R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010B\u001a\u0004\bQ\u0010$R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010B\u001a\u0004\bR\u0010$R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010B\u001a\u0004\bS\u0010$R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010T\u001a\u0004\bU\u00106R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010T\u001a\u0004\bV\u00106R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010W\u001a\u0004\bX\u00109¨\u0006Y"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/store/MarketShopDetail;", "Landroid/os/Parcelable;", "", "banner", "deliveryInformation", "deliveryInfoLabel", OTUXParamsKeys.OT_UX_DESCRIPTION, "id", "logo", "", "grade", "name", "offersPageUrl", "premium", "registrationDate", "returnPolicy", "returnPolicyLabel", "shippingCountry", "shopUrlPath", "vatNumber", "", "ordersCount", "evaluationCount", "", "evaluationEnabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()Ljava/lang/Double;", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "()Ljava/lang/Integer;", "component18", "component19", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)Lcom/ovolab/asw/consumer2/network/model/store/MarketShopDetail;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBanner", "getDeliveryInformation", "getDeliveryInfoLabel", "getDescription", "getId", "getLogo", "Ljava/lang/Double;", "getGrade", "getName", "getOffersPageUrl", "getPremium", "getRegistrationDate", "getReturnPolicy", "getReturnPolicyLabel", "getShippingCountry", "getShopUrlPath", "getVatNumber", "Ljava/lang/Integer;", "getOrdersCount", "getEvaluationCount", "Ljava/lang/Boolean;", "getEvaluationEnabled", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class MarketShopDetail implements Parcelable {
    public static final Parcelable.Creator<MarketShopDetail> CREATOR = new Creator();

    @SerializedName("banner")
    private final String banner;

    @SerializedName("deliveryInfoLabel")
    private final String deliveryInfoLabel;

    @SerializedName("deliveryInformation")
    private final String deliveryInformation;

    @SerializedName(OTUXParamsKeys.OT_UX_DESCRIPTION)
    private final String description;

    @SerializedName("evaluationCount")
    private final Integer evaluationCount;

    @SerializedName("evaluationEnabled")
    private final Boolean evaluationEnabled;

    @SerializedName("grade")
    private final Double grade;

    @SerializedName("id")
    private final String id;

    @SerializedName("logo")
    private final String logo;

    @SerializedName("name")
    private final String name;

    @SerializedName("offersPageUrl")
    private final String offersPageUrl;

    @SerializedName("ordersCount")
    private final Integer ordersCount;

    @SerializedName("premium")
    private final String premium;

    @SerializedName("registrationDate")
    private final String registrationDate;

    @SerializedName("returnPolicy")
    private final String returnPolicy;

    @SerializedName("returnPolicyLabel")
    private final String returnPolicyLabel;

    @SerializedName("shippingCountry")
    private final String shippingCountry;

    @SerializedName("shopUrlPath")
    private final String shopUrlPath;

    @SerializedName("vatNumber")
    private final String vatNumber;

    /* JADX INFO: compiled from: MarketShopDetail.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<MarketShopDetail> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MarketShopDetail createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            Boolean boolValueOf = null;
            Double dValueOf = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            String string13 = parcel.readString();
            String string14 = parcel.readString();
            String string15 = parcel.readString();
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() != 0) {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new MarketShopDetail(string, string2, string3, string4, string5, string6, dValueOf, string7, string8, string9, string10, string11, string12, string13, string14, string15, numValueOf, numValueOf2, boolValueOf);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MarketShopDetail[] newArray(int i11) {
            return new MarketShopDetail[i11];
        }
    }

    public MarketShopDetail() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 524287, null);
    }

    public static /* synthetic */ MarketShopDetail copy$default(MarketShopDetail marketShopDetail, String str, String str2, String str3, String str4, String str5, String str6, Double d11, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, Integer num, Integer num2, Boolean bool, int i11, Object obj) {
        Boolean bool2;
        Integer num3;
        String str16 = (i11 & 1) != 0 ? marketShopDetail.banner : str;
        String str17 = (i11 & 2) != 0 ? marketShopDetail.deliveryInformation : str2;
        String str18 = (i11 & 4) != 0 ? marketShopDetail.deliveryInfoLabel : str3;
        String str19 = (i11 & 8) != 0 ? marketShopDetail.description : str4;
        String str20 = (i11 & 16) != 0 ? marketShopDetail.id : str5;
        String str21 = (i11 & 32) != 0 ? marketShopDetail.logo : str6;
        Double d12 = (i11 & 64) != 0 ? marketShopDetail.grade : d11;
        String str22 = (i11 & 128) != 0 ? marketShopDetail.name : str7;
        String str23 = (i11 & 256) != 0 ? marketShopDetail.offersPageUrl : str8;
        String str24 = (i11 & 512) != 0 ? marketShopDetail.premium : str9;
        String str25 = (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? marketShopDetail.registrationDate : str10;
        String str26 = (i11 & 2048) != 0 ? marketShopDetail.returnPolicy : str11;
        String str27 = (i11 & 4096) != 0 ? marketShopDetail.returnPolicyLabel : str12;
        String str28 = (i11 & 8192) != 0 ? marketShopDetail.shippingCountry : str13;
        String str29 = str16;
        String str30 = (i11 & 16384) != 0 ? marketShopDetail.shopUrlPath : str14;
        String str31 = (i11 & 32768) != 0 ? marketShopDetail.vatNumber : str15;
        Integer num4 = (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? marketShopDetail.ordersCount : num;
        Integer num5 = (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? marketShopDetail.evaluationCount : num2;
        if ((i11 & 262144) != 0) {
            num3 = num5;
            bool2 = marketShopDetail.evaluationEnabled;
        } else {
            bool2 = bool;
            num3 = num5;
        }
        return marketShopDetail.copy(str29, str17, str18, str19, str20, str21, d12, str22, str23, str24, str25, str26, str27, str28, str30, str31, num4, num3, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBanner() {
        return this.banner;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPremium() {
        return this.premium;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getRegistrationDate() {
        return this.registrationDate;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getReturnPolicy() {
        return this.returnPolicy;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getReturnPolicyLabel() {
        return this.returnPolicyLabel;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getShippingCountry() {
        return this.shippingCountry;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getShopUrlPath() {
        return this.shopUrlPath;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getVatNumber() {
        return this.vatNumber;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Integer getOrdersCount() {
        return this.ordersCount;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Integer getEvaluationCount() {
        return this.evaluationCount;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Boolean getEvaluationEnabled() {
        return this.evaluationEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeliveryInformation() {
        return this.deliveryInformation;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeliveryInfoLabel() {
        return this.deliveryInfoLabel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getGrade() {
        return this.grade;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getOffersPageUrl() {
        return this.offersPageUrl;
    }

    public final MarketShopDetail copy(String banner, String deliveryInformation, String deliveryInfoLabel, String description, String id2, String logo, Double grade, String name, String offersPageUrl, String premium, String registrationDate, String returnPolicy, String returnPolicyLabel, String shippingCountry, String shopUrlPath, String vatNumber, Integer ordersCount, Integer evaluationCount, Boolean evaluationEnabled) {
        return new MarketShopDetail(banner, deliveryInformation, deliveryInfoLabel, description, id2, logo, grade, name, offersPageUrl, premium, registrationDate, returnPolicy, returnPolicyLabel, shippingCountry, shopUrlPath, vatNumber, ordersCount, evaluationCount, evaluationEnabled);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarketShopDetail)) {
            return false;
        }
        MarketShopDetail marketShopDetail = (MarketShopDetail) other;
        return s.e(this.banner, marketShopDetail.banner) && s.e(this.deliveryInformation, marketShopDetail.deliveryInformation) && s.e(this.deliveryInfoLabel, marketShopDetail.deliveryInfoLabel) && s.e(this.description, marketShopDetail.description) && s.e(this.id, marketShopDetail.id) && s.e(this.logo, marketShopDetail.logo) && s.e(this.grade, marketShopDetail.grade) && s.e(this.name, marketShopDetail.name) && s.e(this.offersPageUrl, marketShopDetail.offersPageUrl) && s.e(this.premium, marketShopDetail.premium) && s.e(this.registrationDate, marketShopDetail.registrationDate) && s.e(this.returnPolicy, marketShopDetail.returnPolicy) && s.e(this.returnPolicyLabel, marketShopDetail.returnPolicyLabel) && s.e(this.shippingCountry, marketShopDetail.shippingCountry) && s.e(this.shopUrlPath, marketShopDetail.shopUrlPath) && s.e(this.vatNumber, marketShopDetail.vatNumber) && s.e(this.ordersCount, marketShopDetail.ordersCount) && s.e(this.evaluationCount, marketShopDetail.evaluationCount) && s.e(this.evaluationEnabled, marketShopDetail.evaluationEnabled);
    }

    public final String getBanner() {
        return this.banner;
    }

    public final String getDeliveryInfoLabel() {
        return this.deliveryInfoLabel;
    }

    public final String getDeliveryInformation() {
        return this.deliveryInformation;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Integer getEvaluationCount() {
        return this.evaluationCount;
    }

    public final Boolean getEvaluationEnabled() {
        return this.evaluationEnabled;
    }

    public final Double getGrade() {
        return this.grade;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getName() {
        return this.name;
    }

    public final String getOffersPageUrl() {
        return this.offersPageUrl;
    }

    public final Integer getOrdersCount() {
        return this.ordersCount;
    }

    public final String getPremium() {
        return this.premium;
    }

    public final String getRegistrationDate() {
        return this.registrationDate;
    }

    public final String getReturnPolicy() {
        return this.returnPolicy;
    }

    public final String getReturnPolicyLabel() {
        return this.returnPolicyLabel;
    }

    public final String getShippingCountry() {
        return this.shippingCountry;
    }

    public final String getShopUrlPath() {
        return this.shopUrlPath;
    }

    public final String getVatNumber() {
        return this.vatNumber;
    }

    public int hashCode() {
        String str = this.banner;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.deliveryInformation;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deliveryInfoLabel;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.description;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.id;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.logo;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Double d11 = this.grade;
        int iHashCode7 = (iHashCode6 + (d11 == null ? 0 : d11.hashCode())) * 31;
        String str7 = this.name;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.offersPageUrl;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.premium;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.registrationDate;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.returnPolicy;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.returnPolicyLabel;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.shippingCountry;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.shopUrlPath;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.vatNumber;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        Integer num = this.ordersCount;
        int iHashCode17 = (iHashCode16 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.evaluationCount;
        int iHashCode18 = (iHashCode17 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.evaluationEnabled;
        return iHashCode18 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "MarketShopDetail(banner=" + this.banner + ", deliveryInformation=" + this.deliveryInformation + ", deliveryInfoLabel=" + this.deliveryInfoLabel + ", description=" + this.description + ", id=" + this.id + ", logo=" + this.logo + ", grade=" + this.grade + ", name=" + this.name + ", offersPageUrl=" + this.offersPageUrl + ", premium=" + this.premium + ", registrationDate=" + this.registrationDate + ", returnPolicy=" + this.returnPolicy + ", returnPolicyLabel=" + this.returnPolicyLabel + ", shippingCountry=" + this.shippingCountry + ", shopUrlPath=" + this.shopUrlPath + ", vatNumber=" + this.vatNumber + ", ordersCount=" + this.ordersCount + ", evaluationCount=" + this.evaluationCount + ", evaluationEnabled=" + this.evaluationEnabled + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.banner);
        dest.writeString(this.deliveryInformation);
        dest.writeString(this.deliveryInfoLabel);
        dest.writeString(this.description);
        dest.writeString(this.id);
        dest.writeString(this.logo);
        Double d11 = this.grade;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
        dest.writeString(this.name);
        dest.writeString(this.offersPageUrl);
        dest.writeString(this.premium);
        dest.writeString(this.registrationDate);
        dest.writeString(this.returnPolicy);
        dest.writeString(this.returnPolicyLabel);
        dest.writeString(this.shippingCountry);
        dest.writeString(this.shopUrlPath);
        dest.writeString(this.vatNumber);
        Integer num = this.ordersCount;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.evaluationCount;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Boolean bool = this.evaluationEnabled;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }

    public MarketShopDetail(String str, String str2, String str3, String str4, String str5, String str6, Double d11, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, Integer num, Integer num2, Boolean bool) {
        this.banner = str;
        this.deliveryInformation = str2;
        this.deliveryInfoLabel = str3;
        this.description = str4;
        this.id = str5;
        this.logo = str6;
        this.grade = d11;
        this.name = str7;
        this.offersPageUrl = str8;
        this.premium = str9;
        this.registrationDate = str10;
        this.returnPolicy = str11;
        this.returnPolicyLabel = str12;
        this.shippingCountry = str13;
        this.shopUrlPath = str14;
        this.vatNumber = str15;
        this.ordersCount = num;
        this.evaluationCount = num2;
        this.evaluationEnabled = bool;
    }

    public /* synthetic */ MarketShopDetail(String str, String str2, String str3, String str4, String str5, String str6, Double d11, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, Integer num, Integer num2, Boolean bool, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? null : str5, (i11 & 32) != 0 ? null : str6, (i11 & 64) != 0 ? null : d11, (i11 & 128) != 0 ? null : str7, (i11 & 256) != 0 ? null : str8, (i11 & 512) != 0 ? null : str9, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str10, (i11 & 2048) != 0 ? null : str11, (i11 & 4096) != 0 ? null : str12, (i11 & 8192) != 0 ? null : str13, (i11 & 16384) != 0 ? null : str14, (i11 & 32768) != 0 ? null : str15, (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? null : num, (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? null : num2, (i11 & 262144) != 0 ? null : bool);
    }
}
