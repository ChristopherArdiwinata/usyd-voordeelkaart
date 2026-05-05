package com.ovolab.asw.consumer2.network.model.user;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.Price;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: BuyBoxOffer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u0000\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001BÕ\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\"\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0005¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0005¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010'J\u0012\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b+\u0010*J\u0012\u0010,\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b.\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010'J\u0012\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b1\u0010*J\u0012\u00102\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b2\u0010-J\u0012\u00103\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b3\u0010-J\u0012\u00104\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b4\u0010-J\u0012\u00105\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b5\u0010'J\u0012\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b6\u0010*J\u0018\u00107\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b7\u00108J\u0012\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b9\u0010*J\u0012\u0010:\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b:\u0010'J\u0012\u0010;\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b;\u0010'J\u0012\u0010<\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b<\u0010'J\u0012\u0010=\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b=\u0010'J\u0012\u0010>\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b>\u0010-J\u0086\u0002\u0010?\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b?\u0010@J\u0010\u0010A\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bA\u0010'J\u0010\u0010B\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\bB\u0010%J\u001a\u0010E\u001a\u00020\n2\b\u0010D\u001a\u0004\u0018\u00010CHÖ\u0003¢\u0006\u0004\bE\u0010FR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010G\u001a\u0004\bH\u0010'R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010G\u001a\u0004\bI\u0010'R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010J\u001a\u0004\bK\u0010*R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010J\u001a\u0004\bL\u0010*R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010M\u001a\u0004\bN\u0010-R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010O\u001a\u0004\bP\u0010/R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010G\u001a\u0004\bQ\u0010'R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010J\u001a\u0004\bR\u0010*R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010M\u001a\u0004\bS\u0010-R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010M\u001a\u0004\bT\u0010-R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010M\u001a\u0004\bU\u0010-R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010G\u001a\u0004\bV\u0010'R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010J\u001a\u0004\bW\u0010*R\"\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010X\u001a\u0004\bY\u00108R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010J\u001a\u0004\bZ\u0010*R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010G\u001a\u0004\b[\u0010'R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010G\u001a\u0004\b\\\u0010'R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010G\u001a\u0004\b]\u0010'R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010G\u001a\u0004\b^\u0010'R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010M\u001a\u0004\b_\u0010-¨\u0006`"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/Offer;", "Landroid/os/Parcelable;", "", "code", "contentUnitPrice", "", "deliveryLeadTime", "deliveryTimeEarliestDays", "Lcom/ovolab/asw/consumer2/network/model/Price;", "discountPrice", "", "giftMessagingEnabled", "id", "leadTimeToShip", "minShippingPrice", "originPrice", "price", "productCode", "quantity", "", "Lcom/ovolab/asw/consumer2/network/model/user/ShippingMethod;", "shippingMethods", "shopEvaluationCount", "shopId", "shopName", "shopUrlPath", "stateLabel", "totalPrice", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Price;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Integer;", "component4", "component5", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "component6", "()Ljava/lang/Boolean;", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "()Ljava/util/List;", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Price;)Lcom/ovolab/asw/consumer2/network/model/user/Offer;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCode", "getContentUnitPrice", "Ljava/lang/Integer;", "getDeliveryLeadTime", "getDeliveryTimeEarliestDays", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getDiscountPrice", "Ljava/lang/Boolean;", "getGiftMessagingEnabled", "getId", "getLeadTimeToShip", "getMinShippingPrice", "getOriginPrice", "getPrice", "getProductCode", "getQuantity", "Ljava/util/List;", "getShippingMethods", "getShopEvaluationCount", "getShopId", "getShopName", "getShopUrlPath", "getStateLabel", "getTotalPrice", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Offer implements Parcelable {
    public static final Parcelable.Creator<Offer> CREATOR = new Creator();

    @SerializedName("code")
    private final String code;

    @SerializedName("contentUnitPrice")
    private final String contentUnitPrice;

    @SerializedName("deliveryLeadTime")
    private final Integer deliveryLeadTime;

    @SerializedName("deliveryTimeEarliestDays")
    private final Integer deliveryTimeEarliestDays;

    @SerializedName("discountPrice")
    private final Price discountPrice;

    @SerializedName("giftMessagingEnabled")
    private final Boolean giftMessagingEnabled;

    @SerializedName("id")
    private final String id;

    @SerializedName("leadTimeToShip")
    private final Integer leadTimeToShip;

    @SerializedName("minShippingPrice")
    private final Price minShippingPrice;

    @SerializedName("originPrice")
    private final Price originPrice;

    @SerializedName("price")
    private final Price price;

    @SerializedName("productCode")
    private final String productCode;

    @SerializedName("quantity")
    private final Integer quantity;

    @SerializedName("shippingMethods")
    private final List<ShippingMethod> shippingMethods;

    @SerializedName("shopEvaluationCount")
    private final Integer shopEvaluationCount;

    @SerializedName("shopId")
    private final String shopId;

    @SerializedName("shopName")
    private final String shopName;

    @SerializedName("shopUrlPath")
    private final String shopUrlPath;

    @SerializedName("stateLabel")
    private final String stateLabel;

    @SerializedName("totalPrice")
    private final Price totalPrice;

    /* JADX INFO: compiled from: BuyBoxOffer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<Offer> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Offer createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Boolean bool;
            s.i(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Price priceCreateFromParcel = parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel);
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            String string3 = parcel.readString();
            Integer numValueOf3 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Price priceCreateFromParcel2 = parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel);
            Price priceCreateFromParcel3 = parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel);
            Price priceCreateFromParcel4 = parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel);
            String string4 = parcel.readString();
            Integer numValueOf4 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() == 0) {
                bool = boolValueOf;
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                bool = boolValueOf;
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(ShippingMethod.CREATOR.createFromParcel(parcel));
                }
            }
            return new Offer(string, string2, numValueOf, numValueOf2, priceCreateFromParcel, bool, string3, numValueOf3, priceCreateFromParcel2, priceCreateFromParcel3, priceCreateFromParcel4, string4, numValueOf4, arrayList, parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Offer[] newArray(int i11) {
            return new Offer[i11];
        }
    }

    public Offer(String str, String str2, Integer num, Integer num2, Price price, Boolean bool, String str3, Integer num3, Price price2, Price price3, Price price4, String str4, Integer num4, List<ShippingMethod> list, Integer num5, String str5, String str6, String str7, String str8, Price price5) {
        this.code = str;
        this.contentUnitPrice = str2;
        this.deliveryLeadTime = num;
        this.deliveryTimeEarliestDays = num2;
        this.discountPrice = price;
        this.giftMessagingEnabled = bool;
        this.id = str3;
        this.leadTimeToShip = num3;
        this.minShippingPrice = price2;
        this.originPrice = price3;
        this.price = price4;
        this.productCode = str4;
        this.quantity = num4;
        this.shippingMethods = list;
        this.shopEvaluationCount = num5;
        this.shopId = str5;
        this.shopName = str6;
        this.shopUrlPath = str7;
        this.stateLabel = str8;
        this.totalPrice = price5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Offer copy$default(Offer offer, String str, String str2, Integer num, Integer num2, Price price, Boolean bool, String str3, Integer num3, Price price2, Price price3, Price price4, String str4, Integer num4, List list, Integer num5, String str5, String str6, String str7, String str8, Price price5, int i11, Object obj) {
        Price price6;
        String str9;
        String str10 = (i11 & 1) != 0 ? offer.code : str;
        String str11 = (i11 & 2) != 0 ? offer.contentUnitPrice : str2;
        Integer num6 = (i11 & 4) != 0 ? offer.deliveryLeadTime : num;
        Integer num7 = (i11 & 8) != 0 ? offer.deliveryTimeEarliestDays : num2;
        Price price7 = (i11 & 16) != 0 ? offer.discountPrice : price;
        Boolean bool2 = (i11 & 32) != 0 ? offer.giftMessagingEnabled : bool;
        String str12 = (i11 & 64) != 0 ? offer.id : str3;
        Integer num8 = (i11 & 128) != 0 ? offer.leadTimeToShip : num3;
        Price price8 = (i11 & 256) != 0 ? offer.minShippingPrice : price2;
        Price price9 = (i11 & 512) != 0 ? offer.originPrice : price3;
        Price price10 = (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? offer.price : price4;
        String str13 = (i11 & 2048) != 0 ? offer.productCode : str4;
        Integer num9 = (i11 & 4096) != 0 ? offer.quantity : num4;
        List list2 = (i11 & 8192) != 0 ? offer.shippingMethods : list;
        String str14 = str10;
        Integer num10 = (i11 & 16384) != 0 ? offer.shopEvaluationCount : num5;
        String str15 = (i11 & 32768) != 0 ? offer.shopId : str5;
        String str16 = (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? offer.shopName : str6;
        String str17 = (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? offer.shopUrlPath : str7;
        String str18 = (i11 & 262144) != 0 ? offer.stateLabel : str8;
        if ((i11 & 524288) != 0) {
            str9 = str18;
            price6 = offer.totalPrice;
        } else {
            price6 = price5;
            str9 = str18;
        }
        return offer.copy(str14, str11, num6, num7, price7, bool2, str12, num8, price8, price9, price10, str13, num9, list2, num10, str15, str16, str17, str9, price6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Price getOriginPrice() {
        return this.originPrice;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Price getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getProductCode() {
        return this.productCode;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getQuantity() {
        return this.quantity;
    }

    public final List<ShippingMethod> component14() {
        return this.shippingMethods;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Integer getShopEvaluationCount() {
        return this.shopEvaluationCount;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getShopId() {
        return this.shopId;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getShopName() {
        return this.shopName;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getShopUrlPath() {
        return this.shopUrlPath;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getStateLabel() {
        return this.stateLabel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContentUnitPrice() {
        return this.contentUnitPrice;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Price getTotalPrice() {
        return this.totalPrice;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getDeliveryLeadTime() {
        return this.deliveryLeadTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getDeliveryTimeEarliestDays() {
        return this.deliveryTimeEarliestDays;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Price getDiscountPrice() {
        return this.discountPrice;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getGiftMessagingEnabled() {
        return this.giftMessagingEnabled;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getLeadTimeToShip() {
        return this.leadTimeToShip;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Price getMinShippingPrice() {
        return this.minShippingPrice;
    }

    public final Offer copy(String code, String contentUnitPrice, Integer deliveryLeadTime, Integer deliveryTimeEarliestDays, Price discountPrice, Boolean giftMessagingEnabled, String id2, Integer leadTimeToShip, Price minShippingPrice, Price originPrice, Price price, String productCode, Integer quantity, List<ShippingMethod> shippingMethods, Integer shopEvaluationCount, String shopId, String shopName, String shopUrlPath, String stateLabel, Price totalPrice) {
        return new Offer(code, contentUnitPrice, deliveryLeadTime, deliveryTimeEarliestDays, discountPrice, giftMessagingEnabled, id2, leadTimeToShip, minShippingPrice, originPrice, price, productCode, quantity, shippingMethods, shopEvaluationCount, shopId, shopName, shopUrlPath, stateLabel, totalPrice);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Offer)) {
            return false;
        }
        Offer offer = (Offer) other;
        return s.e(this.code, offer.code) && s.e(this.contentUnitPrice, offer.contentUnitPrice) && s.e(this.deliveryLeadTime, offer.deliveryLeadTime) && s.e(this.deliveryTimeEarliestDays, offer.deliveryTimeEarliestDays) && s.e(this.discountPrice, offer.discountPrice) && s.e(this.giftMessagingEnabled, offer.giftMessagingEnabled) && s.e(this.id, offer.id) && s.e(this.leadTimeToShip, offer.leadTimeToShip) && s.e(this.minShippingPrice, offer.minShippingPrice) && s.e(this.originPrice, offer.originPrice) && s.e(this.price, offer.price) && s.e(this.productCode, offer.productCode) && s.e(this.quantity, offer.quantity) && s.e(this.shippingMethods, offer.shippingMethods) && s.e(this.shopEvaluationCount, offer.shopEvaluationCount) && s.e(this.shopId, offer.shopId) && s.e(this.shopName, offer.shopName) && s.e(this.shopUrlPath, offer.shopUrlPath) && s.e(this.stateLabel, offer.stateLabel) && s.e(this.totalPrice, offer.totalPrice);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getContentUnitPrice() {
        return this.contentUnitPrice;
    }

    public final Integer getDeliveryLeadTime() {
        return this.deliveryLeadTime;
    }

    public final Integer getDeliveryTimeEarliestDays() {
        return this.deliveryTimeEarliestDays;
    }

    public final Price getDiscountPrice() {
        return this.discountPrice;
    }

    public final Boolean getGiftMessagingEnabled() {
        return this.giftMessagingEnabled;
    }

    public final String getId() {
        return this.id;
    }

    public final Integer getLeadTimeToShip() {
        return this.leadTimeToShip;
    }

    public final Price getMinShippingPrice() {
        return this.minShippingPrice;
    }

    public final Price getOriginPrice() {
        return this.originPrice;
    }

    public final Price getPrice() {
        return this.price;
    }

    public final String getProductCode() {
        return this.productCode;
    }

    public final Integer getQuantity() {
        return this.quantity;
    }

    public final List<ShippingMethod> getShippingMethods() {
        return this.shippingMethods;
    }

    public final Integer getShopEvaluationCount() {
        return this.shopEvaluationCount;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final String getShopName() {
        return this.shopName;
    }

    public final String getShopUrlPath() {
        return this.shopUrlPath;
    }

    public final String getStateLabel() {
        return this.stateLabel;
    }

    public final Price getTotalPrice() {
        return this.totalPrice;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.contentUnitPrice;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.deliveryLeadTime;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.deliveryTimeEarliestDays;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Price price = this.discountPrice;
        int iHashCode5 = (iHashCode4 + (price == null ? 0 : price.hashCode())) * 31;
        Boolean bool = this.giftMessagingEnabled;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.id;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num3 = this.leadTimeToShip;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Price price2 = this.minShippingPrice;
        int iHashCode9 = (iHashCode8 + (price2 == null ? 0 : price2.hashCode())) * 31;
        Price price3 = this.originPrice;
        int iHashCode10 = (iHashCode9 + (price3 == null ? 0 : price3.hashCode())) * 31;
        Price price4 = this.price;
        int iHashCode11 = (iHashCode10 + (price4 == null ? 0 : price4.hashCode())) * 31;
        String str4 = this.productCode;
        int iHashCode12 = (iHashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num4 = this.quantity;
        int iHashCode13 = (iHashCode12 + (num4 == null ? 0 : num4.hashCode())) * 31;
        List<ShippingMethod> list = this.shippingMethods;
        int iHashCode14 = (iHashCode13 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num5 = this.shopEvaluationCount;
        int iHashCode15 = (iHashCode14 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str5 = this.shopId;
        int iHashCode16 = (iHashCode15 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.shopName;
        int iHashCode17 = (iHashCode16 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.shopUrlPath;
        int iHashCode18 = (iHashCode17 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.stateLabel;
        int iHashCode19 = (iHashCode18 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Price price5 = this.totalPrice;
        return iHashCode19 + (price5 != null ? price5.hashCode() : 0);
    }

    public String toString() {
        return "Offer(code=" + this.code + ", contentUnitPrice=" + this.contentUnitPrice + ", deliveryLeadTime=" + this.deliveryLeadTime + ", deliveryTimeEarliestDays=" + this.deliveryTimeEarliestDays + ", discountPrice=" + this.discountPrice + ", giftMessagingEnabled=" + this.giftMessagingEnabled + ", id=" + this.id + ", leadTimeToShip=" + this.leadTimeToShip + ", minShippingPrice=" + this.minShippingPrice + ", originPrice=" + this.originPrice + ", price=" + this.price + ", productCode=" + this.productCode + ", quantity=" + this.quantity + ", shippingMethods=" + this.shippingMethods + ", shopEvaluationCount=" + this.shopEvaluationCount + ", shopId=" + this.shopId + ", shopName=" + this.shopName + ", shopUrlPath=" + this.shopUrlPath + ", stateLabel=" + this.stateLabel + ", totalPrice=" + this.totalPrice + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.code);
        dest.writeString(this.contentUnitPrice);
        Integer num = this.deliveryLeadTime;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.deliveryTimeEarliestDays;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Price price = this.discountPrice;
        if (price == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price.writeToParcel(dest, flags);
        }
        Boolean bool = this.giftMessagingEnabled;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.id);
        Integer num3 = this.leadTimeToShip;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        Price price2 = this.minShippingPrice;
        if (price2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price2.writeToParcel(dest, flags);
        }
        Price price3 = this.originPrice;
        if (price3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price3.writeToParcel(dest, flags);
        }
        Price price4 = this.price;
        if (price4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price4.writeToParcel(dest, flags);
        }
        dest.writeString(this.productCode);
        Integer num4 = this.quantity;
        if (num4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num4.intValue());
        }
        List<ShippingMethod> list = this.shippingMethods;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<ShippingMethod> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        Integer num5 = this.shopEvaluationCount;
        if (num5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num5.intValue());
        }
        dest.writeString(this.shopId);
        dest.writeString(this.shopName);
        dest.writeString(this.shopUrlPath);
        dest.writeString(this.stateLabel);
        Price price5 = this.totalPrice;
        if (price5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price5.writeToParcel(dest, flags);
        }
    }
}
