package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.Price;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Promotion.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001Bµ\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010!J\u0018\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0018\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b&\u0010#J\u0012\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b)\u0010(J\u0012\u0010*\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b*\u0010%J\u0012\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b+\u0010(J\u0012\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b,\u0010(J\u0012\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b-\u0010(J\u0012\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b.\u0010(J\u0018\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b/\u0010#J\u0018\u00100\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b0\u0010#J\u0012\u00101\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b1\u00102JÐ\u0001\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00042\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÆ\u0001¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b5\u0010(J\u0010\u00106\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b6\u0010\u001fJ\u001a\u00109\u001a\u00020\u00022\b\u00108\u001a\u0004\u0018\u000107HÖ\u0003¢\u0006\u0004\b9\u0010:R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010;\u001a\u0004\b<\u0010!R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010=\u001a\u0004\b>\u0010#R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010?\u001a\u0004\b@\u0010%R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010=\u001a\u0004\bA\u0010#R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010B\u001a\u0004\bC\u0010(R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010B\u001a\u0004\bD\u0010(R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010?\u001a\u0004\bE\u0010%R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010B\u001a\u0004\bF\u0010(R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010B\u001a\u0004\bG\u0010(R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010B\u001a\u0004\bH\u0010(R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010B\u001a\u0004\bI\u0010(R\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010=\u001a\u0004\bJ\u0010#R\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010=\u001a\u0004\bK\u0010#R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010L\u001a\u0004\bM\u00102¨\u0006N"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/MissedPromotion;", "Landroid/os/Parcelable;", "", "freeShippingMessage", "", "", "messages", "", "priority", "productCodes", "promoUrl", "promotionCategoryId", "promotionCode", OTUXParamsKeys.OT_UX_TITLE, "type", "rewardType", "rewardValue", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "products", "rewardProducts", "Lcom/ovolab/asw/consumer2/network/model/Price;", "remainingValueToTrigger", "<init>", "(Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/Price;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Boolean;", "component2", "()Ljava/util/List;", "component3", "()Ljava/lang/Integer;", "component4", "component5", "()Ljava/lang/String;", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "copy", "(Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/Price;)Lcom/ovolab/asw/consumer2/network/model/product/MissedPromotion;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getFreeShippingMessage", "Ljava/util/List;", "getMessages", "Ljava/lang/Integer;", "getPriority", "getProductCodes", "Ljava/lang/String;", "getPromoUrl", "getPromotionCategoryId", "getPromotionCode", "getTitle", "getType", "getRewardType", "getRewardValue", "getProducts", "getRewardProducts", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getRemainingValueToTrigger", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class MissedPromotion implements Parcelable {
    public static final Parcelable.Creator<MissedPromotion> CREATOR = new Creator();

    @SerializedName("freeShippingMessage")
    private final Boolean freeShippingMessage;

    @SerializedName("messages")
    private final List<String> messages;

    @SerializedName("priority")
    private final Integer priority;

    @SerializedName("productCodes")
    private final List<String> productCodes;

    @SerializedName("products")
    private final List<Product> products;

    @SerializedName("promoUrl")
    private final String promoUrl;

    @SerializedName("promotionCategoryId")
    private final String promotionCategoryId;

    @SerializedName("promotionCode")
    private final Integer promotionCode;

    @SerializedName("remainingValueToTrigger")
    private final Price remainingValueToTrigger;

    @SerializedName("rewardProducts")
    private final List<Product> rewardProducts;

    @SerializedName("rewardType")
    private final String rewardType;

    @SerializedName("rewardValue")
    private final String rewardValue;

    @SerializedName(OTUXParamsKeys.OT_UX_TITLE)
    private final String title;

    @SerializedName("type")
    private final String type;

    /* JADX INFO: compiled from: Promotion.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<MissedPromotion> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MissedPromotion createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            s.i(parcel, "parcel");
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            String string = parcel.readString();
            String string2 = parcel.readString();
            Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(Product.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i13 = parcel.readInt();
                arrayList2 = new ArrayList(i13);
                int i14 = 0;
                while (i14 != i13) {
                    arrayList2.add(Product.CREATOR.createFromParcel(parcel));
                    i14++;
                    i13 = i13;
                }
            }
            return new MissedPromotion(boolValueOf, arrayListCreateStringArrayList, numValueOf, arrayListCreateStringArrayList2, string, string2, numValueOf2, string3, string4, string5, string6, arrayList, arrayList2, parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MissedPromotion[] newArray(int i11) {
            return new MissedPromotion[i11];
        }
    }

    public MissedPromotion(Boolean bool, List<String> list, Integer num, List<String> list2, String str, String str2, Integer num2, String str3, String str4, String str5, String str6, List<Product> list3, List<Product> list4, Price price) {
        this.freeShippingMessage = bool;
        this.messages = list;
        this.priority = num;
        this.productCodes = list2;
        this.promoUrl = str;
        this.promotionCategoryId = str2;
        this.promotionCode = num2;
        this.title = str3;
        this.type = str4;
        this.rewardType = str5;
        this.rewardValue = str6;
        this.products = list3;
        this.rewardProducts = list4;
        this.remainingValueToTrigger = price;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getFreeShippingMessage() {
        return this.freeShippingMessage;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getRewardType() {
        return this.rewardType;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getRewardValue() {
        return this.rewardValue;
    }

    public final List<Product> component12() {
        return this.products;
    }

    public final List<Product> component13() {
        return this.rewardProducts;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Price getRemainingValueToTrigger() {
        return this.remainingValueToTrigger;
    }

    public final List<String> component2() {
        return this.messages;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getPriority() {
        return this.priority;
    }

    public final List<String> component4() {
        return this.productCodes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPromoUrl() {
        return this.promoUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPromotionCategoryId() {
        return this.promotionCategoryId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getPromotionCode() {
        return this.promotionCode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final MissedPromotion copy(Boolean freeShippingMessage, List<String> messages, Integer priority, List<String> productCodes, String promoUrl, String promotionCategoryId, Integer promotionCode, String title, String type, String rewardType, String rewardValue, List<Product> products, List<Product> rewardProducts, Price remainingValueToTrigger) {
        return new MissedPromotion(freeShippingMessage, messages, priority, productCodes, promoUrl, promotionCategoryId, promotionCode, title, type, rewardType, rewardValue, products, rewardProducts, remainingValueToTrigger);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MissedPromotion)) {
            return false;
        }
        MissedPromotion missedPromotion = (MissedPromotion) other;
        return s.e(this.freeShippingMessage, missedPromotion.freeShippingMessage) && s.e(this.messages, missedPromotion.messages) && s.e(this.priority, missedPromotion.priority) && s.e(this.productCodes, missedPromotion.productCodes) && s.e(this.promoUrl, missedPromotion.promoUrl) && s.e(this.promotionCategoryId, missedPromotion.promotionCategoryId) && s.e(this.promotionCode, missedPromotion.promotionCode) && s.e(this.title, missedPromotion.title) && s.e(this.type, missedPromotion.type) && s.e(this.rewardType, missedPromotion.rewardType) && s.e(this.rewardValue, missedPromotion.rewardValue) && s.e(this.products, missedPromotion.products) && s.e(this.rewardProducts, missedPromotion.rewardProducts) && s.e(this.remainingValueToTrigger, missedPromotion.remainingValueToTrigger);
    }

    public final Boolean getFreeShippingMessage() {
        return this.freeShippingMessage;
    }

    public final List<String> getMessages() {
        return this.messages;
    }

    public final Integer getPriority() {
        return this.priority;
    }

    public final List<String> getProductCodes() {
        return this.productCodes;
    }

    public final List<Product> getProducts() {
        return this.products;
    }

    public final String getPromoUrl() {
        return this.promoUrl;
    }

    public final String getPromotionCategoryId() {
        return this.promotionCategoryId;
    }

    public final Integer getPromotionCode() {
        return this.promotionCode;
    }

    public final Price getRemainingValueToTrigger() {
        return this.remainingValueToTrigger;
    }

    public final List<Product> getRewardProducts() {
        return this.rewardProducts;
    }

    public final String getRewardType() {
        return this.rewardType;
    }

    public final String getRewardValue() {
        return this.rewardValue;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        Boolean bool = this.freeShippingMessage;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<String> list = this.messages;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.priority;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        List<String> list2 = this.productCodes;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.promoUrl;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.promotionCategoryId;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.promotionCode;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.type;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.rewardType;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.rewardValue;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<Product> list3 = this.products;
        int iHashCode12 = (iHashCode11 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<Product> list4 = this.rewardProducts;
        int iHashCode13 = (iHashCode12 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Price price = this.remainingValueToTrigger;
        return iHashCode13 + (price != null ? price.hashCode() : 0);
    }

    public String toString() {
        return "MissedPromotion(freeShippingMessage=" + this.freeShippingMessage + ", messages=" + this.messages + ", priority=" + this.priority + ", productCodes=" + this.productCodes + ", promoUrl=" + this.promoUrl + ", promotionCategoryId=" + this.promotionCategoryId + ", promotionCode=" + this.promotionCode + ", title=" + this.title + ", type=" + this.type + ", rewardType=" + this.rewardType + ", rewardValue=" + this.rewardValue + ", products=" + this.products + ", rewardProducts=" + this.rewardProducts + ", remainingValueToTrigger=" + this.remainingValueToTrigger + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Boolean bool = this.freeShippingMessage;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeStringList(this.messages);
        Integer num = this.priority;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeStringList(this.productCodes);
        dest.writeString(this.promoUrl);
        dest.writeString(this.promotionCategoryId);
        Integer num2 = this.promotionCode;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.title);
        dest.writeString(this.type);
        dest.writeString(this.rewardType);
        dest.writeString(this.rewardValue);
        List<Product> list = this.products;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<Product> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        List<Product> list2 = this.rewardProducts;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<Product> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        Price price = this.remainingValueToTrigger;
        if (price == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price.writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ MissedPromotion(Boolean bool, List list, Integer num, List list2, String str, String str2, Integer num2, String str3, String str4, String str5, String str6, List list3, List list4, Price price, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(bool, list, num, list2, str, str2, num2, str3, str4, (i11 & 512) != 0 ? null : str5, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str6, (i11 & 2048) != 0 ? null : list3, (i11 & 4096) != 0 ? null : list4, (i11 & 8192) != 0 ? null : price);
    }
}
